package com.farhanisty.noi.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.farhanisty.noi.R
import com.farhanisty.noi.ui.screen.subject.SubjectState
import com.farhanisty.noi.ui.theme.dark

@Composable
fun SubjectCard(subjectState: SubjectState, primaryColor: Color, hintColor: Color) {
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
                subjectState.subject.name,
                fontFamily = FontFamily(Font(R.font.poppins_medium)),
                fontSize = 36.sp,
                letterSpacing = -(0.05.em),
                color = dark
            )

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    subjectState.subject.lecturer.name,
                    fontFamily = FontFamily(Font(R.font.poppins_extralight)),
                    fontSize = 12.sp,
                )

                Text(
                    subjectState.subject.classRoom,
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
                    "${subjectState.subject.credits} SKS",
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