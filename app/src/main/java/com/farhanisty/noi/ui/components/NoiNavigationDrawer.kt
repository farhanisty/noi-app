package com.farhanisty.noi.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.farhanisty.noi.R
import com.farhanisty.noi.ui.route.Screen
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.dark

@Composable
fun NoiNavigationDrawer(navHostController: NavHostController, onCloseNavigation: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth(0.8f)
    ) {
        Row(
            horizontalArrangement = Arrangement.End,
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Icon(
                Icons.Default.Close,
                contentDescription = null,
                modifier = Modifier
                    .size(32.dp)
                    .clickable {
                        onCloseNavigation()
                    }
            )
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        navHostController.navigate(Screen.Home.route)
                    }
            ) {
                Divider(
                    thickness = 1.dp,
                    color = dark
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                ) {
                    Icon(
                        Icons.Default.Home,
                        contentDescription = null,
                        modifier = Modifier
                            .size(36.dp)
                    )
                    Text(
                        "Home",
                        color = dark,
                        fontSize = 32.sp,
                        fontFamily = FontFamily(Font(R.font.poppins_semibold))
                    )
                }

                Divider(
                    thickness = 1.dp,
                    color = dark
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        navHostController.navigate(Screen.Task.route)
                    }
            ) {
                Divider(
                    thickness = 1.dp,
                    color = dark
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                ) {
                    Icon(
                        Icons.Default.Home,
                        contentDescription = null,
                        modifier = Modifier
                            .size(36.dp)
                    )
                    Text(
                        "Tugas",
                        color = dark,
                        fontSize = 32.sp,
                        fontFamily = FontFamily(Font(R.font.poppins_semibold))
                    )
                }

                Divider(
                    thickness = 1.dp,
                    color = dark
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        navHostController.navigate(Screen.Subject.route)
                    }
            ) {
                Divider(
                    thickness = 1.dp,
                    color = dark
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                ) {
                    Icon(
                        Icons.Default.Home,
                        contentDescription = null,
                        modifier = Modifier
                            .size(36.dp)
                    )
                    Text(
                        "Mata Kuliah",
                        color = dark,
                        fontSize = 32.sp,
                        fontFamily = FontFamily(Font(R.font.poppins_semibold))
                    )
                }

                Divider(
                    thickness = 1.dp,
                    color = dark
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        navHostController.navigate(Screen.Lecturer.route)
                    }
            ) {
                Divider(
                    thickness = 1.dp,
                    color = dark
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                ) {
                    Icon(
                        Icons.Default.Home,
                        contentDescription = null,
                        modifier = Modifier
                            .size(36.dp)
                    )
                    Text(
                        "Dosen",
                        color = dark,
                        fontSize = 32.sp,
                        fontFamily = FontFamily(Font(R.font.poppins_semibold))
                    )
                }

                Divider(
                    thickness = 1.dp,
                    color = dark
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun NoiNavigationDrawerPreview() {
    val navController = rememberNavController()
    NoiTheme {
        Scaffold { innerPadding ->
            NoiNavigationDrawer(navController, {})
        }
    }
}