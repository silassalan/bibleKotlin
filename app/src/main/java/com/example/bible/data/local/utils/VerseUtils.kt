package com.example.bible.utils

import android.content.Context
import com.example.bible.data.local.model.Versiculo
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object VerseUtils {

    fun getDailyVerses(context: Context): List<Versiculo> {
        val jsonString = context.assets.open("daily_verses.json")
            .bufferedReader()
            .use { it.readText() }

        val listType = object : TypeToken<List<Versiculo>>() {}.type
        return Gson().fromJson(jsonString, listType)
    }

    fun getVerseOfTheDay(context: Context): Versiculo {
        val verses = getDailyVerses(context)
        val dayOfYear = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_YEAR)
        return verses[dayOfYear % verses.size]
    }
}
