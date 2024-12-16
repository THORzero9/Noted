package com.bhaswat.noted.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bhaswat.noted.data.Note
import com.bhaswat.noted.viewmodel.NoteViewModel

@Composable
fun NoteListScreen(viewModel: NoteViewModel , onNoteClick: (Note) -> Unit) {
    val notes = viewModel.allNotes.collectAsState(initial = emptyList())

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(notes.value) { note ->
            NoteItem(note = note, onClick = { onNoteClick(note) })
        }
    }
}
