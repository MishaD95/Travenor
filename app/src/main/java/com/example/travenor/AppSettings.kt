package com.example.travenor

import android.content.Context
import android.content.SharedPreferences

class AppSettings(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("AppSettingsPrefs", Context.MODE_PRIVATE)

    companion object {
        const val KEY_FLOAT_PARAM = "KEY_FLOAT_PARAM"
        const val KEY_INT_PARAM = "KEY_INT_PARAM"
    }

    fun saveParameters(floatVal: Float, intVal: Int) {
        prefs.edit()
            .putFloat(KEY_FLOAT_PARAM, floatVal)
            .putInt(KEY_INT_PARAM, intVal)
            .apply()
    }

    fun loadFloatParam(): Float = prefs.getFloat(KEY_FLOAT_PARAM, 0.0f)
    fun loadIntParam(): Int = prefs.getInt(KEY_INT_PARAM, 0)

    fun clearParameters() {
        prefs.edit().remove(KEY_FLOAT_PARAM).remove(KEY_INT_PARAM).apply()
    }
}