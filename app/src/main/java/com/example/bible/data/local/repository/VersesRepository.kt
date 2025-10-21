package com.example.bible.data.local.repository

import android.content.Context
import com.example.bible.data.local.model.Versiculo
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.Calendar

class VersesRepository(private val context: Context) {

    private fun loadVerses(): List<Versiculo> {
        val json = context.assets.open("daily_verses.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<Versiculo>>() {}.type
        return Gson().fromJson(json, type)
    }

    fun getVerseOfTheDay(): Versiculo {
        val verses = loadVerses()
        println("Versículos carregados: ${verses.size}") // DEBUG: leitura
        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        val index = dayOfYear % verses.size
        println("Versículo do dia calculado: $verses") // DEBUG: versiculo escolhido
        return verses[index]
    }
}
