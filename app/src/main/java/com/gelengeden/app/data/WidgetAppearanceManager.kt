package com.gelengeden.app.data

import android.content.Context

/** Stores the global visual customization used by all financial widgets. */
data class WidgetAppearance(
    val backgroundColor: Int,
    val primaryColor: Int,
    val accentColor: Int,
    val fontSizeSp: Float
)

object WidgetAppearanceManager {
    private const val PREFS_NAME = "widget_appearance"
    private const val KEY_BACKGROUND = "background_color"
    private const val KEY_PRIMARY = "primary_color"
    private const val KEY_ACCENT = "accent_color"
    private const val KEY_FONT_SIZE = "font_size_sp"

    const val DEFAULT_BACKGROUND = 0xFF1565C0.toInt()
    const val DEFAULT_PRIMARY = 0xFFFFFFFF.toInt()
    const val DEFAULT_ACCENT = 0xFFFFCDD2.toInt()
    const val DEFAULT_FONT_SIZE = 12f

    fun load(context: Context): WidgetAppearance {
        val prefs = context.applicationContext
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return WidgetAppearance(
            backgroundColor = prefs.getInt(KEY_BACKGROUND, DEFAULT_BACKGROUND),
            primaryColor = prefs.getInt(KEY_PRIMARY, DEFAULT_PRIMARY),
            accentColor = prefs.getInt(KEY_ACCENT, DEFAULT_ACCENT),
            fontSizeSp = prefs.getFloat(KEY_FONT_SIZE, DEFAULT_FONT_SIZE)
        )
    }

    fun save(context: Context, appearance: WidgetAppearance) {
        context.applicationContext
            .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putInt(KEY_BACKGROUND, appearance.backgroundColor)
            .putInt(KEY_PRIMARY, appearance.primaryColor)
            .putInt(KEY_ACCENT, appearance.accentColor)
            .putFloat(KEY_FONT_SIZE, appearance.fontSizeSp)
            .apply()
    }
}
