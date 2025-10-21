package com.example.bible.ui.screen.homeScreen

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bible.data.local.model.Versiculo
import com.example.bible.data.local.repository.VersesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.app.Application
import androidx.lifecycle.AndroidViewModel

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = VersesRepository(application)

    private val _verseOfTheDay = MutableStateFlow<Versiculo?>(null)
    // teste no log
    val verseOfTheDay: StateFlow<Versiculo?> = _verseOfTheDay

    init {
        println("✅ [DEBUG] Iniciando HomeViewModel...")
        viewModelScope.launch {
            _verseOfTheDay.value = repository.getVerseOfTheDay()
            println("✅ [DEBUG] versiculo: ${_verseOfTheDay.value}")
        }
    }
}