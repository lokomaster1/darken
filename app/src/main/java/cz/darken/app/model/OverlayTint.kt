package cz.darken.app.model


data class TintPreset(val argb: Int, val strength: Int = 100) {
    val effectiveArgb: Int
        get() = OverlayTint.applyStrength(argb, strength)
}

object OverlayTint {

    const val PRESET_GRAY = "gray"
    const val PRESET_GRAPHITE = "graphite"
    const val PRESET_BURGUNDY = "burgundy"
    const val PRESET_CUSTOM = "custom"

    val presetSlots = listOf(PRESET_GRAY, PRESET_GRAPHITE, PRESET_BURGUNDY)

    val GrayArgb: Int = 0xFF000000.toInt()
    val GraphiteArgb: Int = 0xFF1A1A1A.toInt()
    val BurgundyArgb: Int = 0xFF6B2020.toInt()
    /** Warm light brown (matches 4th swatch in custom palette). */
    val AmberArgb: Int = 0xFF4A3728.toInt()
    val RedArgb: Int = 0xFF8B3030.toInt()

    fun resolveArgb(preset: String, customArgb: Int): Int = when (preset) {
        PRESET_GRAPHITE -> GraphiteArgb
        PRESET_BURGUNDY -> BurgundyArgb
        PRESET_CUSTOM -> customArgb
        else -> GrayArgb
    }

    fun parseHexColor(input: String): Int? {
        val cleaned = input.trim().removePrefix("#")
        if (cleaned.length != 6 && cleaned.length != 8) return null
        return try {
            val value = cleaned.toLong(16)
            if (cleaned.length == 6) {
                (0xFF000000 or value).toInt()
            } else {
                value.toInt()
            }
        } catch (_: NumberFormatException) {
            null
        }
    }

    /** Relative user scale: 0–99 maps uniformly to window opacity 0–0.8. */
    fun alphaForDimLevel(dimLevel: Int): Float =
        DimLevel.clamp(dimLevel) / DimLevel.MAX.toFloat() * 0.8f

    /** Mixes the tint with black without changing its alpha. */
    fun applyStrength(argb: Int, strength: Int): Int {
        val percent = strength.coerceIn(0, 100)
        val red = ((argb ushr 16 and 0xFF) * percent + 50) / 100
        val green = ((argb ushr 8 and 0xFF) * percent + 50) / 100
        val blue = ((argb and 0xFF) * percent + 50) / 100
        return (argb and 0xFF000000.toInt()) or (red shl 16) or (green shl 8) or blue
    }
}
