package com.farhanisty.noi.ui.screen.lecturer.edit

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.farhanisty.noi.R
import com.farhanisty.noi.ui.components.buttons.DarkOutlinedButton
import com.farhanisty.noi.ui.components.buttons.PrimaryButton
import com.farhanisty.noi.ui.route.Screen
import com.farhanisty.noi.ui.screen.lecturer.LecturerScreen
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.dark

@Composable
fun EditLecturerScreen(navHostController: NavHostController, modifier: Modifier = Modifier) {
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
                    text = "Hapus Dosen"
                ) {
                    navHostController.navigate(Screen.Lecturer.route)
                }
            }
        }
    ) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier
                .padding(innerPadding)
                .padding(top = 24.dp)
                .padding(horizontal = 16.dp)
        ) {
            Text(
                "Kelola Dosen",
                fontFamily = FontFamily(Font(R.font.poppins_bold)),
                letterSpacing = -(0.05.em),
                fontSize = 48.sp,
                color = dark
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TextField(
                    value = "Bagoes Lanang S.Kom",
                    textStyle = TextStyle(
                        fontFamily = FontFamily(Font(R.font.poppins_medium)),
                        fontSize = 12.sp,
                        color = dark
                    ),
                    placeholder = {
                        Text(
                            "Nama Dosen",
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
                    value = "123230139",
                    textStyle = TextStyle(
                        fontFamily = FontFamily(Font(R.font.poppins_medium)),
                        fontSize = 12.sp,
                        color = dark
                    ),
                    placeholder = {
                        Text(
                            "NIP (Opsional)",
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

            PrimaryButton("Simpan Dosen",
                modifier = Modifier.fillMaxWidth()) {
                navHostController.popBackStack()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun EditLecturerScreenPreview() {
    val navHostController = rememberNavController()
    NoiTheme {
        EditLecturerScreen(navHostController)
    }
}