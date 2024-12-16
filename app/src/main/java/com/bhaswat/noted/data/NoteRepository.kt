package com.bhaswat.noted.data

import kotlinx.coroutines.flow.Flow

class NoteRepository(private val noteDao: NoteDao) {
    val allNotes: Flow<List<Note>> = noteDao.getAllNotes()

    suspend fun getNoteById(id: String): Note? {
        return noteDao.getNoteById(id)
    }
//    //Insert a new note
//    suspend fun insert(note: Note) {
//        noteDao.insert(note)
//    }
//    //Delete a note
//    suspend fun delete(note: Note) {
//        noteDao.delete(note)
//    }
}