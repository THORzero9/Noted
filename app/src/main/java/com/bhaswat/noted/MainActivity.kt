package com.bhaswat.noted

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bhaswat.noted.data.AppDatabase
import com.bhaswat.noted.data.NoteRepository
import com.bhaswat.noted.ui.navigation.SetupNavGraph
import com.bhaswat.noted.ui.screens.NoteDetailScreen
import com.bhaswat.noted.ui.screens.NoteListScreen
import com.bhaswat.noted.ui.theme.NotedTheme
import com.bhaswat.noted.viewmodel.NoteViewModel
import com.bhaswat.noted.viewmodel.NoteViewModelFactory

class MainActivity : ComponentActivity() {
    private val noteViewModel: NoteViewModel by viewModels {
        NoteViewModelFactory( NoteRepository(AppDatabase.getDatabase(applicationContext).noteDao()) )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NotedTheme {
                val navController = rememberNavController()

                // Directly calling SetupNavGraph to display screens
                SetupNavGraph(navController = navController, noteViewModel = noteViewModel)
                }
            }
        }
    }