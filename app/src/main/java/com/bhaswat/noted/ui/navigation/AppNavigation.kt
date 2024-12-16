package com.bhaswat.noted.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.bhaswat.noted.ui.screens.NoteDetailScreen
import com.bhaswat.noted.ui.screens.NoteListScreen
import com.bhaswat.noted.viewmodel.NoteViewModel

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    noteViewModel: NoteViewModel // Pass the ViewModel here
) {
    NavHost(
        navController = navController,
        startDestination = "noteListScreen"
    ) {
        composable("noteListScreen") {
            // Pass the noteViewModel to the NoteListScreen
            NoteListScreen(viewModel = noteViewModel, onNoteClick = { note ->
                navController.navigate("noteDetailScreen/${note.id}")
            })
        }
        composable("noteDetailScreen/{noteId}") { backStackEntry ->
            val noteId = backStackEntry.arguments?.getString("noteId")
            noteId?.let {
                // Pass the noteViewModel to the NoteDetailScreen
                NoteDetailScreen(noteId = it, noteViewModel = noteViewModel, onBack = {
                    navController.popBackStack()
                })
            }
        }
    }
}