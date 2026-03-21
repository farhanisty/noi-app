package com.farhanisty.noi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.farhanisty.noi.ui.screen.subject.Subject
import com.farhanisty.noi.ui.screen.subject.TopAppBarWithButton
import com.farhanisty.noi.ui.theme.NoiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NoiTheme {
                Scaffold(
                    topBar = {
                        TopAppBarWithButton()
                    },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Subject()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NoiTheme {
        Greeting("Android")
    }
}