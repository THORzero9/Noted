package com.bhaswat.noted.data

import kotlinx.coroutines.flow.Flow

class NoteRepository(private val noteDao: NoteDao) {
    val allNotes: Flow<List<Note>> = noteDao.getAllNotes()

    suspend fun getNoteById(id: UUID): Note? {
        return noteDao.getNoteById(id)
    }
    //Insert a new note
    suspend fun insert(note: Note) {
        noteDao.insert(note)
    }

    //Update a note
    suspend fun update(note: Note) {
        noteDao.update(note)
    }

    //Delete a note
    suspend fun delete(note: Note) {
        noteDao.delete(note)
    }
}