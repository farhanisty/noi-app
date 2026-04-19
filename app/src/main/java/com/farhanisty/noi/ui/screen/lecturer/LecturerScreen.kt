package com.farhanisty.noi.ui.screen.lecturer

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.farhanisty.noi.R
import com.farhanisty.noi.ui.components.NoiNavigationDrawer
import com.farhanisty.noi.ui.components.SearchBar
import com.farhanisty.noi.ui.components.TopAppBarWithButton
import com.farhanisty.noi.ui.components.buttons.DarkOutlinedButton
import com.farhanisty.noi.ui.components.buttons.PrimaryButton
import com.farhanisty.noi.ui.route.Screen
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.dark
import kotlinx.coroutines.launch

@Composable
fun LecturerScreen(navHostController: NavHostController, modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val lecturers = listOf<String>(
        "Heriyanto S.Kom M.Kom",
        "Herlina Jayadianti",
        "Danang Sutawijaya",
    )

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
                TopAppBarWithButton(
                    icon = {
                        Icon(
                            Icons.Default.Menu,
                            contentDescription = null,
                            modifier= Modifier
                                .size(24.dp)
                                .clickable {
                                    scope.launch {
                                        drawerState.open()
                                    }
                                },
                            tint = dark,
                        )
                    },
                    rightSide = {
                        DarkOutlinedButton("Tambah Dosen") {
                            navHostController.navigate(Screen.CreateLecturer.route)
                        }
                    }
                )
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .padding(innerPadding),
                verticalArrangement = Arrangement.spacedBy(24.dp),
            ) {
                item {
                    Column(
                        modifier = Modifier
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            "Daftar Dosen",
                            fontFamily = FontFamily(Font(R.font.poppins_bold)),
                            letterSpacing = -(0.05.em),
                            fontSize = 48.sp,
                            color = dark
                        )

                        SearchBar(text, "Cari Dosen", { text = it })
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            PrimaryButton("Semua") { }
                            DarkOutlinedButton("Hanya yang mengajar") { }
                        }

                        Text(
                            "30 Dosen",
                            fontFamily = FontFamily(Font(R.font.poppins_extralight)),
                            letterSpacing = -(0.05.em),
                            fontSize = 12.sp
                        )
                    }
                }

                items(lecturers) { lecturer ->
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier
                            .clickable{
                                navHostController.navigate("lecturer_detail_screen/1")
                            }
                    ) {
                        Text(
                            lecturer,
                            fontFamily = FontFamily(Font(R.font.poppins_semibolditalic)),
                            fontSize = 20.sp,
                            color = dark,
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                        )
                        
                        Column(
                            modifier = Modifier
                                .padding(horizontal = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(0xFFF4C2E7))
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(12.dp)
                                        .clip(RoundedCornerShape(1000.dp))
                                        .background(Color(0xFFFFDDF6))
                                )

                                Text(
                                    "Bahasa Indonesia",
                                    fontFamily = FontFamily(Font(R.font.poppins_regular)),
                                    fontSize = 10.sp,
                                    color = dark
                                )
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(0xFFCAFFE0))
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(12.dp)
                                        .clip(RoundedCornerShape(1000.dp))
                                        .background(Color(0xFFE4FFEF))
                                )

                                Text(
                                    "PPKN",
                                    fontFamily = FontFamily(Font(R.font.poppins_regular)),
                                    fontSize = 10.sp,
                                    color = dark
                                )
                            }
                        }

                        Divider(
                            thickness = 1.dp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LecturerScreenPreview() {
    val navHostController = rememberNavController()
    NoiTheme {
        LecturerScreen(navHostController)
    }
}