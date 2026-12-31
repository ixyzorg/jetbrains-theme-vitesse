package vitesse

import java.io.File

data class ResolvedVariant(
    val id: String,
    val name: String,
    val author: String,
    val isDark: Boolean,
    val parentTheme: String,
    val parentScheme: String,
    val canvasBackground: String,
    val altCanvasBackground: String,
    val altToolWindowBackground: String,
    val popupBackground: String,
    val subtleBorder: String,
    val tokens: Map<String, String>
) {
    fun raw(key: String): String = ColorMath.normalize(
        tokens[key] ?: throw IllegalArgumentException("Missing token '$key' in variant '$id'")
    )

    val bg: String get() = ColorMath.normalize(raw("background"))
    val activeBg: String get() = ColorMath.normalize(raw("activeBackground"))
    val border: String get() = ColorMath.normalize(raw("border"))
    val primary: String get() = ColorMath.normalize(raw("primary"))

    /** Pixel-accurate opaque 6-digit hex blended over editor background (for XML and opaque UI surfaces). */
    fun solid(key: String, surface: String = bg): String = ColorMath.blendOver(raw(key), surface)

    /** 6-digit lowercase hex without '#' required by JetBrains Color Scheme XML. */
    fun xml(key: String, surface: String = bg): String = ColorMath.xmlHex(raw(key), surface)

    fun xmlHex(hex: String, surface: String = bg): String = ColorMath.xmlHex(hex, surface)
}

object VitessePaletteLoader {

    @Suppress("UNCHECKED_CAST")
    fun load(file: File): List<ResolvedVariant> {
        val root = MiniJson.parse(file.readText()) as Map<String, Any?>
        val author = root["author"] as String
        val rawTokens = root["tokens"] as Map<String, List<String>>
        val rawVariants = root["variants"] as List<Map<String, Any?>>

        return rawVariants.map { v ->
            val mode = v["mode"] as String
            val isDark = when (mode) {
                "dark" -> true
                "light" -> false
                else -> throw IllegalArgumentException("Unsupported mode: $mode")
            }
            val index = if (isDark) 0 else 1
            val overrides = (v["overrides"] as? Map<String, String>).orEmpty()

            val resolved = LinkedHashMap<String, String>()
            for ((k, pair) in rawTokens) {
                require(pair.size == 2) { "Token '$k' must define [dark, light] pair" }
                resolved[k] = ColorMath.normalize(overrides[k] ?: pair[index])
            }
            for ((k, ov) in overrides) {
                if (k !in resolved) {
                    resolved[k] = ColorMath.normalize(ov)
                }
            }

            ResolvedVariant(
                id = v["id"] as String,
                name = v["name"] as String,
                author = author,
                isDark = isDark,
                parentTheme = v["parentTheme"] as String,
                parentScheme = v["parentScheme"] as String,
                canvasBackground = ColorMath.normalize(v["canvasBackground"] as String),
                altCanvasBackground = ColorMath.normalize(v["altCanvasBackground"] as String),
                altToolWindowBackground = ColorMath.normalize(v["altToolWindowBackground"] as String),
                popupBackground = ColorMath.normalize(v["popupBackground"] as String),
                subtleBorder = ColorMath.normalize(v["subtleBorder"] as String),
                tokens = resolved
            )
        }
    }
}
