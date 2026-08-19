package com.example.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.data.db.AppDatabase
import com.example.data.repository.BacRepository
import com.example.data.repository.GeminiAiTeacherProvider
import com.example.data.repository.StudyGroupRepository

class MainViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            val db = AppDatabase.getDatabase(context)
            val aiProvider = GeminiAiTeacherProvider()
            val bacRepo = BacRepository(db, aiProvider)
            val groupRepo = StudyGroupRepository(db)
            return MainViewModel(bacRepo, groupRepo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
