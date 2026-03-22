package com.farhanisty.noi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.farhanisty.noi.ui.screen.subject.SubjectScreen
import com.farhanisty.noi.ui.screen.subject.SubjectViewModel
import com.farhanisty.noi.ui.theme.NoiTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {
    private val subjectViewModel:  SubjectViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NoiTheme {
                val state by subjectViewModel.state.collectAsState()
                SubjectScreen(state)
            }
        }
    }
}