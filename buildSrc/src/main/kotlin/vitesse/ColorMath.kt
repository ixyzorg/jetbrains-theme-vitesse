package vitesse

import kotlin.math.pow
import kotlin.math.roundToInt

/**
 * Pure sRGB hex color arithmetic for deterministic, pixel-accurate translation
 * of VS Code alpha colors (e.g. #dbd7caee, #4d937550) into JetBrains UI and
 * opaque 6-digit XML Color Scheme values.
 */
object ColorMath {
    private val HEX_6 = Regex("^#?[0-9A-Fa-f]{6}$")
    private val HEX_8 = Regex("^#?[0-9A-Fa-f]{8}$")
    private val HEX_3 = Regex("^#?[0-9A-Fa-f]{3}$")

    fun normalize(hex: String): String {
        val raw = hex.trim()
        val body = raw.removePrefix("#")
        val expanded = when {
            HEX_3.matches(raw) -> "${body[0]}${body[0]}${body[1]}${body[1]}${body[2]}${body[2]}"
            HEX_6.matches(raw) || HEX_8.matches(raw) -> body
            else -> throw IllegalArgumentException("Invalid hex color: $hex")
        }
        return "#${expanded.uppercase()}"
    }

    fun isValidHex(hex: String): Boolean {
        return HEX_6.matches(hex.trim()) || HEX_8.matches(hex.trim())
    }

    fun rgb(hex: String): Triple<Int, Int, Int> {
        val norm = normalize(hex).removePrefix("#")
        val r = norm.substring(0, 2).toInt(16)
        val g = norm.substring(2, 4).toInt(16)
        val b = norm.substring(4, 6).toInt(16)
        return Triple(r, g, b)
    }

    fun alpha(hex: String): Double {
        val norm = normalize(hex).removePrefix("#")
        return if (norm.length == 8) norm.substring(6, 8).toInt(16) / 255.0 else 1.0
    }

    /**
     * Composites a possibly-translucent foreground hex over an opaque background hex,
     * returning an opaque 6-digit hex color (#RRGGBB).
     */
    fun blendOver(fgHex: String, bgHex: String): String {
        val (fr, fg, fb) = rgb(fgHex)
        val a = alpha(fgHex)
        if (a >= 0.9999) return toHex6(fr, fg, fb)
        val (br, bg, bb) = rgb(bgHex)
        val r = (fr * a + br * (1.0 - a)).roundToInt().coerceIn(0, 255)
        val g = (fg * a + bg * (1.0 - a)).roundToInt().coerceIn(0, 255)
        val b = (fb * a + bb * (1.0 - a)).roundToInt().coerceIn(0, 255)
        return toHex6(r, g, b)
    }

    /**
     * Linearly interpolates between two opaque colors: weight1 in [0.0, 1.0].
     */
    fun mix(hex1: String, hex2: String, weight1: Double): String {
        val w = weight1.coerceIn(0.0, 1.0)
        val (r1, g1, b1) = rgb(hex1)
        val (r2, g2, b2) = rgb(hex2)
        val r = (r1 * w + r2 * (1.0 - w)).roundToInt().coerceIn(0, 255)
        val g = (g1 * w + g2 * (1.0 - w)).roundToInt().coerceIn(0, 255)
        val b = (b1 * w + b2 * (1.0 - w)).roundToInt().coerceIn(0, 255)
        return toHex6(r, g, b)
    }

    fun withAlpha(hex: String, alphaHex: String): String {
        val base = normalize(hex).removePrefix("#").substring(0, 6)
        val a = alphaHex.trim().uppercase()
        require(a.length == 2 && a.all { it in '0'..'9' || it in 'A'..'F' }) {
            "Invalid 2-digit alpha hex: $alphaHex"
        }
        return "#$base$a"
    }

    fun opaque6(hex: String, fallbackBg: String): String = blendOver(hex, fallbackBg)

    fun xmlHex(hex: String, bgHex: String): String = blendOver(hex, bgHex).removePrefix("#").lowercase()

    fun toHex6(r: Int, g: Int, b: Int): String {
        return "#%02X%02X%02X".format(r.coerceIn(0, 255), g.coerceIn(0, 255), b.coerceIn(0, 255))
    }

    fun relativeLuminance(hex: String): Double {
        val (r, g, b) = rgb(hex)
        fun channel(v: Int): Double {
            val s = v / 255.0
            return if (s <= 0.03928) s / 12.92 else ((s + 0.055) / 1.055).pow(2.4)
        }
        return 0.2126 * channel(r) + 0.7152 * channel(g) + 0.0722 * channel(b)
    }

    fun contrastRatio(hex1: String, hex2: String): Double {
        val l1 = relativeLuminance(hex1)
        val l2 = relativeLuminance(hex2)
        val lighter = maxOf(l1, l2)
        val darker = minOf(l1, l2)
        return (lighter + 0.05) / (darker + 0.05)
    }
}
