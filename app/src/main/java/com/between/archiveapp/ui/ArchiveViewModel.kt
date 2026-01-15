package com.between.archiveapp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.between.archiveapp.data.AppDatabase
import com.between.archiveapp.data.ArchiveRepository
import com.between.archiveapp.data.ArchivedMessage
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ArchiveViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = ArchiveRepository(
        AppDatabase.getInstance(application).archivedMessageDao(),
    )

    val messages: StateFlow<List<ArchivedMessage>> = repository.observeMessages()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun clearArchive() {
        viewModelScope.launch {
            repository.clearAll()
        }
    }
}
