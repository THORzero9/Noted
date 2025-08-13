package com.bhaswat.noted.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.bhaswat.noted.ui.screens.NoteDetailScreen
import com.bhaswat.noted.ui.screens.NoteListScreen
import com.bhaswat.noted.viewmodel.NoteViewModel

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    noteViewModel: NoteViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "noteList"
    ) {
        composable("noteList") {
            NoteListScreen(
                viewModel = noteViewModel,
                onNoteClick = { note ->
                    navController.navigate("noteDetail/${note.id}")
                },
                onAddNoteClick = {
                    navController.navigate("noteDetail/new")
                }
            )
        }
        composable(
            "noteDetail/{noteId}",
            arguments = listOf(navArgument("noteId") { })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getString("noteId")
            NoteDetailScreen(
                noteId = if (noteId == "new") null else noteId,
                noteViewModel = noteViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}