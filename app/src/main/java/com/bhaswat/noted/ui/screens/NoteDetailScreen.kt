package com.bhaswat.noted.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bhaswat.noted.viewmodel.NoteViewModel

@Composable
fun NoteDetailScreen(noteId: String , noteViewModel: NoteViewModel , onBack: () -> Unit) {
    // Call getNoteById on the ViewModel to fetch the note
    val note = noteViewModel.getNoteById(noteId)

    if (note != null) {
        // Display the note details
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(text = note.title, style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = note.content, style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { onBack() }) {
                Text(text = "Back")
            }
        }
    } else {
        // Show a loading state or an error message if the note is null
        Text("Loading note...")
    }
}
