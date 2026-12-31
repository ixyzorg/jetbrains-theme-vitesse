package vitesse

import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.InputDirectory
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.TaskAction
import javax.xml.parsers.DocumentBuilderFactory

abstract class VerifyThemesTask : DefaultTask() {

    @get:InputDirectory
    abstract val themesDir: DirectoryProperty

    @get:InputFile
    abstract val pluginXmlFile: RegularFileProperty

    private val expectedVariants = listOf(
        "vitesse-dark",
        "vitesse-dark-soft",
        "vitesse-black",
        "vitesse-light",
        "vitesse-light-soft"
    )

    private val xmlHex6 = Regex("^[0-9a-f]{6}$")

    @Suppress("UNCHECKED_CAST")
    @TaskAction
    fun verify() {
        val dir = themesDir.get().asFile
        val pluginXml = pluginXmlFile.get().asFile
        val errors = mutableListOf<String>()

        // 1. Verify plugin.xml parses and registers every themeProvider
        val docBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder()
        val pluginDoc = docBuilder.parse(pluginXml)
        val providerNodes = pluginDoc.getElementsByTagName("themeProvider")
        val registeredPaths = mutableSetOf<String>()
        for (i in 0 until providerNodes.length) {
            val path = providerNodes.item(i).attributes.getNamedItem("path")?.nodeValue
            if (path != null) registeredPaths.add(path)
        }

        for (id in expectedVariants) {
            val expectedPath = "/themes/$id.theme.json"
            if (expectedPath !in registeredPaths) {
                errors.add("plugin.xml is missing <themeProvider path=\"$expectedPath\"/>")
            }

            val jsonFile = dir.resolve("$id.theme.json")
            val xmlFile = dir.resolve("$id.xml")

            if (!jsonFile.exists()) {
                errors.add("Missing generated theme file: ${jsonFile.name}")
                continue
            }
            if (!xmlFile.exists()) {
                errors.add("Missing generated scheme file: ${xmlFile.name}")
                continue
            }

            // 2. Verify .theme.json structure, Islands UI keys, and color references
            val root = MiniJson.parse(jsonFile.readText()) as Map<String, Any?>
            val parentTheme = root["parentTheme"] as? String
            val dark = root["dark"] as? Boolean
            val editorScheme = root["editorScheme"] as? String
            val colors = (root["colors"] as? Map<String, String>).orEmpty()
            val ui = (root["ui"] as? Map<String, Any?>).orEmpty()

            if (dark == true && parentTheme != "Islands Dark") {
                errors.add("${jsonFile.name}: dark theme must set parentTheme='Islands Dark', got '$parentTheme'")
            }
            if (dark == false && parentTheme != "Islands Light") {
                errors.add("${jsonFile.name}: light theme must set parentTheme='Islands Light', got '$parentTheme'")
            }
            if (editorScheme != "/themes/$id.xml") {
                errors.add("${jsonFile.name}: editorScheme mismatch '$editorScheme'")
            }
            if (ui["Islands"] != 1) {
                errors.add("${jsonFile.name}: ui.Islands must be 1")
            }
            for (requiredKey in listOf("Island", "MainWindow.background", "MainToolbar", "StatusBar", "ToolWindow", "EditorTabs", "alt")) {
                if (requiredKey !in ui) {
                    errors.add("${jsonFile.name}: missing required Islands UI key 'ui.$requiredKey'")
                }
            }

            // Validate every color in `colors` is a valid 6- or 8-digit hex
            for ((name, value) in colors) {
                if (!ColorMath.isValidHex(value)) {
                    errors.add("${jsonFile.name}: colors.$name has invalid hex '$value'")
                }
            }

            // Validate every string value inside `ui` either starts with '#' (valid hex) or exists in `colors`
            fun checkUiRefs(prefix: String, node: Any?) {
                when (node) {
                    is Map<*, *> -> node.forEach { (k, v) -> checkUiRefs("$prefix.$k", v) }
                    is String -> {
                        if (node.startsWith("#")) {
                            if (!ColorMath.isValidHex(node)) {
                                errors.add("${jsonFile.name}: $prefix has invalid hex '$node'")
                            }
                        } else if (node !in colors) {
                            errors.add("${jsonFile.name}: $prefix references unknown color '$node'")
                        }
                    }
                }
            }
            checkUiRefs("ui", ui)

            // Check WCAG text readability (fg over bg must be >= 4.5:1)
            val bgHex = colors["bg"]
            val fgHex = colors["fg"]
            if (bgHex != null && fgHex != null) {
                val ratio = ColorMath.contrastRatio(fgHex, bgHex)
                if (ratio < 4.5) {
                    errors.add("${jsonFile.name}: text contrast ratio %.2f is below 4.5:1".format(ratio))
                }
                logger.lifecycle("Verified ${jsonFile.name}: parentTheme=$parentTheme, text contrast=${"%.2f".format(ratio)}:1")
            }

            // 3. Verify .xml is well-formed and all color values are lowercase 6-digit hex WITHOUT '#'
            val schemeDoc = docBuilder.parse(xmlFile)
            val options = schemeDoc.getElementsByTagName("option")
            var colorCount = 0
            for (i in 0 until options.length) {
                val node = options.item(i)
                val nameAttr = node.attributes.getNamedItem("name")?.nodeValue ?: continue
                val valAttr = node.attributes.getNamedItem("value")?.nodeValue ?: continue
                val parentTag = node.parentNode?.nodeName
                val isColorOption = parentTag == "colors" ||
                    nameAttr in setOf("FOREGROUND", "BACKGROUND", "EFFECT_COLOR", "ERROR_STRIPE_COLOR")
                if (isColorOption) {
                    colorCount++
                    if (!xmlHex6.matches(valAttr)) {
                        errors.add("${xmlFile.name}: invalid XML color value '$valAttr' for '$nameAttr' (expected 6-digit lowercase hex without '#')")
                    }
                }
            }
            if (colorCount < 150) {
                errors.add("${xmlFile.name}: expected at least 150 color definitions, found $colorCount")
            }
        }

        if (errors.isNotEmpty()) {
            throw GradleException("Theme verification failed with ${errors.size} error(s):\n - " + errors.joinToString("\n - "))
        }
        logger.lifecycle("All ${expectedVariants.size} Vitesse Islands UI themes and color schemes verified successfully.")
    }
}
