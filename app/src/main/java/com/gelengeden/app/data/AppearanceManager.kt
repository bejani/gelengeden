package com.gelengeden.app.data

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Persists the user-selected app appearance and exposes it for immediate Compose updates. */
class AppearanceManager(context: Context) {

    enum class ThemeMode {
        SYSTEM,
        LIGHT,
        DARK
    }

    enum class ThemeStyle {
        MODERN,
        CLASSIC,
        YOUTHFUL,
        OCEAN,
        FOREST,
        SUNSET,
        ROSE,
        MONOCHROME
    }

    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val _themeMode = MutableStateFlow(readThemeMode())
    val themeMode: StateFlow<ThemeMode> = _themeMode.asStateFlow()
    private val _themeStyle = MutableStateFlow(readThemeStyle())
    val themeStyle: StateFlow<ThemeStyle> = _themeStyle.asStateFlow()

    fun setThemeMode(mode: ThemeMode) {
        prefs.edit().putString(KEY_THEME_MODE, mode.name).apply()
        _themeMode.value = mode
    }

    fun setThemeStyle(style: ThemeStyle) {
        prefs.edit().putString(KEY_THEME_STYLE, style.name).apply()
        _themeStyle.value = style
    }

    private fun readThemeMode(): ThemeMode = runCatching {
        ThemeMode.valueOf(prefs.getString(KEY_THEME_MODE, ThemeMode.SYSTEM.name).orEmpty())
    }.getOrDefault(ThemeMode.SYSTEM)

    private fun readThemeStyle(): ThemeStyle = runCatching {
        ThemeStyle.valueOf(prefs.getString(KEY_THEME_STYLE, ThemeStyle.MODERN.name).orEmpty())
    }.getOrDefault(ThemeStyle.MODERN)

    companion object {
        private const val PREFS_NAME = "gelengeden_appearance"
        private const val KEY_THEME_MODE = "theme_mode"
        private const val KEY_THEME_STYLE = "theme_style"
    }
}
