package com.bhaswat.noted.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.bhaswat.noted.data.Note
import com.bhaswat.noted.data.NoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class NoteViewModel(private val repository: NoteRepository) : ViewModel() {
    val allNotes: Flow<List<Note>> = repository.allNotes

    fun getNoteById(id: String): Note? {
        var note: Note? = null
        viewModelScope.launch {
            note = repository.getNoteById(id)
        }
        return note
    }

//    fun insert(note: Note) {
//        viewModelScope.launch {
//            repository.insert(note)
//        }
//    }
//
//    fun delete(note: Note) {
//        viewModelScope.launch {
//            repository.delete(note)
//        }
//    }
}

