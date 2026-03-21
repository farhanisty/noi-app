package com.farhanisty.noi.ui.screen.subject

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.farhanisty.noi.ui.theme.NoiTheme
import com.farhanisty.noi.ui.theme.Pink
import com.farhanisty.noi.ui.theme.dark
import com.farhanisty.noi.ui.theme.light

@Composable
fun Subject(modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBarWithButton()
        }
    ) { innerPadding ->
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier=modifier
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
                        fontSize = 48.sp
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
                        "12 Mata Kuliah",
                        fontFamily = FontFamily(Font(R.font.poppins_extralight)),
                        letterSpacing = -(0.05.em),
                        fontSize = 12.sp
                    )
                }

            }

            items(3) {
                SubjectCard("PPKN", Color(0xFFF4C2E7), Color(0xFFFFDDF6))
            }
        }
    }


}

@Composable
fun DarkOutlinedButton(text: String ,onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        contentPadding = PaddingValues(
            horizontal = 12.dp,
            vertical = 0.dp
        ),
    ) {
        Text(
            text,
            fontFamily = FontFamily(Font(R.font.poppins_medium)),
            fontSize = 12.sp,
            color = dark
        )
    }
}

@Composable
fun SearchBar(value: String, placeholder: String, setValue: (String) -> Unit) {
    BasicTextField(
        value = value,
        onValueChange = setValue,
        decorationBox = { innerTextField ->
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, dark, RoundedCornerShape(16.dp))
                    .padding(8.dp)
            ) {
                innerTextField()

                if(value.isBlank()) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            tint = Color(0xFF676C72),
                            modifier=Modifier
                                .size(20.dp)
                        )

                        Text(
                            placeholder,
                            fontFamily = FontFamily(Font(R.font.poppins_regular)),
                            fontSize = 16.sp,
                            letterSpacing = -(0.06.em),
                            color = Color(0xFF676C72)
                        )
                    }
                }
            }
        },
        modifier = Modifier
            .fillMaxWidth()
    )
}

@Composable
fun SubjectCard(subjectName: String, primaryColor: Color, hintColor: Color) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(primaryColor)
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                subjectName,
                fontFamily = FontFamily(Font(R.font.poppins_medium)),
                fontSize = 36.sp,
                letterSpacing = -(0.05.em),
            )

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    "Heriyanto S.Kom",
                    fontFamily = FontFamily(Font(R.font.poppins_extralight)),
                    fontSize = 12.sp,
                )

                Text(
                    "Patt 2 2B",
                    fontFamily = FontFamily(Font(R.font.poppins_light)),
                    fontSize = 12.sp,
                )
            }
        }
        HorizontalDivider(
            thickness = 2.dp,
            color = hintColor,
            modifier = Modifier
                .padding(vertical = 8.dp)
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    "3 SKS",
                    fontFamily = FontFamily(Font(R.font.poppins_light)),
                    fontSize = 12.sp,
                    color = dark
                )

                Text(
                    "Senin",
                    fontFamily = FontFamily(Font(R.font.poppins_medium)),
                    fontSize = 24.sp,
                    letterSpacing = 0.04.em,
                    color = dark
                )
            }

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(
                        "Mulai",
                        fontFamily = FontFamily(Font(R.font.poppins_light)),
                        fontSize = 12.sp,
                        color = dark
                    )

                    Text(
                        "07.00",
                        fontFamily = FontFamily(Font(R.font.poppins_medium)),
                        fontSize = 24.sp,
                        color = dark
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(1000.dp))
                        .background(hintColor)
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        "3 Jam 20 Menit",
                        fontFamily = FontFamily(Font(R.font.poppins_medium)),
                        fontSize = 12.sp,
                        color = dark
                    )
                }

                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        "Selesai",
                        fontFamily = FontFamily(Font(R.font.poppins_light)),
                        fontSize = 12.sp,
                        color = dark
                    )

                    Text(
                        "10.00",
                        fontFamily = FontFamily(Font(R.font.poppins_medium)),
                        fontSize = 24.sp,
                        color = dark
                    )
                }
            }
        }
    }
}

@Composable
fun TopAppBarWithButton(modifier: Modifier = Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 24.dp)
    ) {
        Icon(
            Icons.Default.Menu,
            contentDescription = null,
            modifier= Modifier
                .size(24.dp),
            tint = dark
        )

        DarkOutlinedButton("Tambah Matkul") { }
    }
}

@Composable
fun PrimaryButton(text: String ,onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        border = BorderStroke(0.dp, dark),
        shape = RoundedCornerShape(12.dp),
        contentPadding = PaddingValues(
            horizontal = 12.dp,
            vertical = 0.dp
        ),
        colors = ButtonColors(
            contentColor = Pink,
            containerColor = Pink,
            disabledContentColor = Pink,
            disabledContainerColor = Pink
        )
    ) {
        Text(
            text,
            fontFamily = FontFamily(Font(R.font.poppins_bold)),
            fontSize = 12.sp,
            color = light
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SubjectPreview() {
    NoiTheme {
        Scaffold { padding ->
            Subject()
        }
    }
}