package com.farhanisty.noi.ui.screen.lecturer.contact

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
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
import com.farhanisty.noi.ui.components.TopAppBarWithButton
import com.farhanisty.noi.ui.components.buttons.AncentButton
import com.farhanisty.noi.ui.components.buttons.DarkOutlinedButton
import com.farhanisty.noi.ui.components.buttons.PrimaryButton
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.dark
import kotlinx.coroutines.launch

@Composable
fun EditLecturerContactScreen(navHostController: NavHostController, modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            TopAppBarWithButton(
                icon = {
                    Icon(
                        Icons.Default.Close,
                        contentDescription = null,
                        modifier = Modifier
                            .clickable {
                                navHostController.popBackStack()
                            }
                    )
                },
                rightSide = {
                    DarkOutlinedButton("Hapus Kontak") {
                        navHostController.popBackStack()
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    "Edit Kontak",
                    fontFamily = FontFamily(Font(R.font.poppins_regular)),
                    fontSize = 14.sp,
                    color = dark
                )
                Text(
                    "Bagus Lanang M.Kom",
                    fontFamily = FontFamily(Font(R.font.poppins_bold)),
                    letterSpacing = -(0.05.em),
                    lineHeight = 50.sp,
                    fontSize = 48.sp,
                    color = dark
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AncentButton(
                    "Whatsapp"
                )

                DarkOutlinedButton(
                    "E-Mail"
                )
            }

            Column {
                TextField(
                    value = "",
                    placeholder = {
                        Text(
                            "Nomor Whatsapp",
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

            PrimaryButton(
                "Simpan Kontak",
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
private fun EditLecturerContactScreenPreview() {
    val navHostController = rememberNavController()
    NoiTheme {
        EditLecturerContactScreen(navHostController)
    }
}