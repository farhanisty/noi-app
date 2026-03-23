package com.farhanisty.noi.ui.screen.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.farhanisty.noi.ui.components.NoiNavigationDrawer
import com.farhanisty.noi.ui.components.TopAppBarWithButton
import com.farhanisty.noi.ui.route.Screen
import com.farhanisty.noi.ui.theme.NoiTheme
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(navHostController: NavHostController) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                NoiNavigationDrawer(
                    navHostController = navHostController,
                    onCloseNavigation =
                    {
                    scope.launch {
                        drawerState.close()
                    }
                })
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBarWithButton(onDrawerButtonClick = {
                    scope.launch {
                        drawerState.open()
                    }
                })
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
            ) {
                Text("Home Screen")
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    val navHostController = rememberNavController()
    NoiTheme {
        Scaffold { innerPadding ->
            HomeScreen(navHostController)
        }
    }
}