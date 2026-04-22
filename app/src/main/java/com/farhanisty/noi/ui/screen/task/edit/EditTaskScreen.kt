package com.farhanisty.noi.ui.screen.task.edit

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.farhanisty.noi.ui.components.NumberPicker
import com.farhanisty.noi.ui.components.SimpleSubjectCard
import com.farhanisty.noi.ui.components.buttons.AncentButton
import com.farhanisty.noi.ui.components.buttons.DarkOutlinedButton
import com.farhanisty.noi.ui.components.buttons.PrimaryButton
import com.farhanisty.noi.ui.route.Screen
import com.farhanisty.noi.ui.screen.subject.subjectScreenState
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.dark

@Composable
fun EditTaskScreen(navHostController: NavHostController, modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(16.dp)
            ) {
                Icon(
                    Icons.Default.Close,
                    contentDescription = null,
                    modifier = Modifier
                        .clickable(enabled = true) {
                            navHostController.popBackStack()
                        }
                )

                DarkOutlinedButton(
                    text = "Hapus Tugas"
                ) {
                    navHostController.navigate(Screen.Task.route)
                }
            }
        }
    ) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Text(
                "Kelola Tugas",
                fontFamily = FontFamily(Font(R.font.poppins_bold)),
                letterSpacing = -(0.05.em),
                fontSize = 48.sp,
                color = dark
            )

            Column {
                TextField(
                    value = "",
                    placeholder = {
                        Text(
                            "Nama Tugas",
                            color = Color(0x99676C72),
                            fontFamily = FontFamily(Font(R.font.poppins_medium)),
                            fontSize = 12.sp
                        )
                    },
                    onValueChange = {},
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                )

                TextField(
                    value = "",
                    placeholder = {
                        Text(
                            "Link Pengumpulan(Opsional)",
                            color = Color(0x99676C72),
                            fontFamily = FontFamily(Font(R.font.poppins_medium)),
                            fontSize = 12.sp
                        )
                    },
                    onValueChange = {},
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        disabledContainerColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    "Mata Kuliah",
                    fontFamily = FontFamily(Font(R.font.poppins_medium)),
                    fontSize = 12.sp,
                    color = dark
                )

                SimpleSubjectCard(
                    subjectModel = subjectScreenState.subjects[0].subject
                )
            }

            Text(
                "Deadline",
                fontFamily = FontFamily(Font(R.font.poppins_medium)),
                fontSize = 12.sp,
                color = Color.Red
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Text(
                        "Tanggal",
                        fontFamily = FontFamily(Font(R.font.poppins_medium)),
                        fontSize = 12.sp,
                        color = dark
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            "Kamis, 22 Mei 2026",
                            fontFamily = FontFamily(Font(R.font.poppins_medium)),
                            fontSize = 12.sp,
                            color = dark
                        )
                        Icon(
                            Icons.Default.DateRange,
                            contentDescription = null
                        )
                    }
                }

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    DarkOutlinedButton("1 Hari")
                    DarkOutlinedButton("3 Hari")
                    DarkOutlinedButton("1 Minggu")
                    DarkOutlinedButton("2 Minggu")
                    DarkOutlinedButton("Hari Matkul")
                    AncentButton("Malam Sebelum Matkul")
                }
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Text(
                        "Waktu",
                        fontFamily = FontFamily(Font(R.font.poppins_medium)),
                        fontSize = 12.sp,
                        color = dark
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        var hour by remember { mutableStateOf(0) }
                        var minute by remember { mutableStateOf(0) }

                        NumberPicker(
                            range = 0..23,
                            selected = hour,
                            onSelectedChange = { hour = it }
                        )

                        NumberPicker(
                            range = 0..59,
                            selected = minute,
                            onSelectedChange = { minute = it }
                        )
                    }

                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    DarkOutlinedButton("10:00 WIB")
                    DarkOutlinedButton("22:00 WIB")
                    AncentButton("23:59 WIB")
                }
            }

            PrimaryButton(
                "Simpan Tugas",
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                navHostController.popBackStack()
            }
        }
    }
}

@Preview
@Composable
private fun EditTaskScreenPreview() {
    val navHostController = rememberNavController()

    NoiTheme {
        EditTaskScreen(navHostController)
    }
}