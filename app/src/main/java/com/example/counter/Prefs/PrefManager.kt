package com.example.counter.Prefs

import android.content.Context
import android.content.SharedPreferences
import com.example.counter.util.PrefsKeys

class PrefManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("counter_prefs", Context.MODE_PRIVATE)

    fun saveCounter(value: Int) {
        prefs.edit().putInt(PrefsKeys.COUNTER_VALUE, value).apply()
    }

    fun getCounter(): Int {
        return prefs.getInt(PrefsKeys.COUNTER_VALUE, 0)
    }
}