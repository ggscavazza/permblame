package io.github.z00mggwp.permblame

import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import org.w3c.dom.Element

private const val ANDROID = "http://schemas.android.com/apk/res/android"
private const val TOOLS = "http://schemas.android.com/tools"

/** What a manifest asks for. [kind] is permission or feature. */
data class Request(val kind: String, val name: String, val detail: String = "") : Comparable<Request> {
    override fun compareTo(other: Request) = compareValuesBy(this, other, { it.kind != "permission" }, { it.name }, { it.detail })
    override fun toString() = listOf(kind, name, detail).filter { it.isNotEmpty() }.joinToString(" ")
}

/** Reads the parts of a manifest that a user or a store can see */
fun readManifest(file: File): Set<Request> {
    val factory = DocumentBuilderFactory.newInstance()
    factory.isNamespaceAware = true
    // A library decides what is in its manifest, so nothing outside of the file is loaded
    factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true)
    val root = factory.newDocumentBuilder().parse(file).documentElement
    val found = sortedSetOf<Request>()
    for (e in root.children()) {
        val name = e.getAttributeNS(ANDROID, "name")
        if (name.isEmpty() || e.getAttributeNS(TOOLS, "node") in setOf("remove", "removeAll")) continue
        when (e.localName) {
            "uses-permission", "uses-permission-sdk-23", "uses-permission-sdk-m" -> {
                val max = e.getAttributeNS(ANDROID, "maxSdkVersion")
                found += Request("permission", name, if (max.isEmpty()) "" else "up to API $max")
            }
            // Play hides the app on devices without it, unless required is false
            "uses-feature" ->
                if (e.getAttributeNS(ANDROID, "required") != "false") found += Request("feature", name)
        }
    }
    return found
}

private fun Element.children(): List<Element> = (0 until childNodes.length).mapNotNull { childNodes.item(it) as? Element }
