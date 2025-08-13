package com.bhaswat.noted.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bhaswat.noted.data.Note
import com.bhaswat.noted.viewmodel.NoteViewModel
import java.util.UUID

@Composable
fun NoteDetailScreen(noteId: String?, noteViewModel: NoteViewModel, onBack: () -> Unit) {
    val noteState by noteViewModel.note.collectAsState()

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    LaunchedEffect(key1 = noteId) {
        if (noteId != null) {
            noteViewModel.getNoteById(UUID.fromString(noteId))
        }
    }

    LaunchedEffect(key1 = noteState) {
        noteState?.let {
            title = it.title
            content = it.content
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (noteId == null) "New Note" else "Edit Note") },
                actions = {
                    if (noteId != null) {
                        Button(onClick = {
                            noteState?.let {
                                noteViewModel.delete(it)
                                onBack()
                            }
                        }) {
                            Text("Delete")
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text("Content") },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    val note = noteState?.copy(
                        title = title,
                        content = content
                    ) ?: Note(
                        title = title,
                        content = content
                    )
                    if (noteId == null) {
                        noteViewModel.insert(note)
                    } else {
                        noteViewModel.update(note)
                    }
                    onBack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }
        }
    }
}
