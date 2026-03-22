package com.farhanisty.noi.ui.screen.subject

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ButtonColors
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
import com.farhanisty.noi.R
import com.farhanisty.noi.model.LecturerModel
import com.farhanisty.noi.model.SubjectModel
import com.farhanisty.noi.model.schedule.Day
import com.farhanisty.noi.model.schedule.ScheduleModel
import com.farhanisty.noi.model.schedule.TimeModel
import com.farhanisty.noi.ui.components.DarkOutlinedButton
import com.farhanisty.noi.ui.components.NoiNavigationDrawer
import com.farhanisty.noi.ui.components.PrimaryButton
import com.farhanisty.noi.ui.components.SearchBar
import com.farhanisty.noi.ui.components.SubjectCard
import com.farhanisty.noi.ui.components.TopAppBarWithButton
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.Pink
import com.farhanisty.noi.ui.theme.dark
import com.farhanisty.noi.ui.theme.light
import kotlinx.coroutines.launch

@Composable
fun SubjectScreen(subjectScreenState: SubjectScreenState) {
    var text by remember { mutableStateOf("") }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                NoiNavigationDrawer()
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
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier=Modifier
                    .padding(innerPadding)
                    .padding(horizontal = 24.dp, vertical = 12.dp)
            ) {
                item {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            "Daftar Matkul",
                            fontFamily= FontFamily(Font(R.font.poppins_bold)),
                            letterSpacing = -(0.05.em),
                            fontSize = 48.sp,
                            color = dark
                        )

                        SearchBar(text, "Cari Matkul", { text = it })

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier
                                .padding(bottom = 8.dp)
                        ) {
                            PrimaryButton("Jadwal Terdekat") { }

                            DarkOutlinedButton("Abjad") { }
                        }

                        Text(
                            "${subjectScreenState.subjects.size} Mata Kuliah",
                            fontFamily = FontFamily(Font(R.font.poppins_extralight)),
                            letterSpacing = -(0.05.em),
                            fontSize = 12.sp
                        )
                    }

                }

                items(subjectScreenState.subjects) { subject ->
                    SubjectCard(subject, Color(0xFFF4C2E7), Color(0xFFFFDDF6))
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
private fun SubjectPreview() {
    NoiTheme {
        Scaffold { padding ->
            SubjectScreen(
                SubjectScreenState(emptyList())
            )
        }
    }
}