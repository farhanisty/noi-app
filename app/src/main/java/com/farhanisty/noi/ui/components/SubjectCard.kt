package com.farhanisty.noi.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.farhanisty.noi.R
import com.farhanisty.noi.model.SubjectModel
import com.farhanisty.noi.ui.screen.subject.SubjectState
import com.farhanisty.noi.ui.screen.subject.subjectScreenState
import com.farhanisty.noi.ui.theme.dark

@Composable
fun SubjectCard(subjectModel: SubjectModel, onSubjectClick: () -> Unit = {}) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(subjectModel.color)
            .clickable {
                onSubjectClick()
            }
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                subjectModel.name,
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
                    subjectModel.lecturer.name,
                    fontFamily = FontFamily(Font(R.font.poppins_extralight)),
                    fontSize = 12.sp,
                )

                Text(
                    subjectModel.classRoom,
                    fontFamily = FontFamily(Font(R.font.poppins_light)),
                    fontSize = 12.sp,
                )
            }
        }
        HorizontalDivider(
            thickness = 2.dp,
            color = subjectModel.hintColor,
            modifier = Modifier
                .padding(vertical = 8.dp)
        )

        BottomSubjectCard(subjectModel)
    }
}

@Composable
fun SimpleSubjectCard(subjectModel: SubjectModel, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(subjectModel.hintColor)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .clip(RoundedCornerShape(1000.dp))
                .background(subjectModel.color)
        )

        Text(
            subjectModel.name,
            fontFamily = FontFamily(Font(R.font.poppins_regular)),
            fontSize = 10.sp,
            color = dark
        )
    }
}

@Composable
fun BottomSubjectCard(subjectModel: SubjectModel) {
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
                "${subjectModel.credits} SKS",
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
                    .background(subjectModel.hintColor)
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

@Composable
fun MediumSubjectCard(subjectModel: SubjectModel, modifier: Modifier = Modifier, onClick: () -> Unit = {}) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(subjectModel.color)
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                "PPKN",
                fontFamily = FontFamily(Font(R.font.poppins_medium)),
                fontSize = 36.sp,
                color = dark,
                letterSpacing = -(0.05.em),
            )

            Text(
                "Heriyanto S.Kom",
                fontFamily = FontFamily(Font(R.font.poppins_extralight)),
                fontSize = 12.sp,
                color = dark
            )
        }
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(subjectModel.hintColor)
                .clickable(enabled = true, onClick = onClick)
        ) {
            Icon(
                Icons.Default.KeyboardArrowUp,
                contentDescription = null,
                modifier = Modifier
                    .rotate(90f)
                    .size(32.dp)
            )
        }
    }
}

@Preview
@Composable
private fun MediumSubjectCardPreview() {
    MediumSubjectCard(subjectScreenState.subjects[0].subject)
}

@Preview
@Composable
private fun SimpleSubjectCardPreview() {
    SimpleSubjectCard(subjectScreenState.subjects[0].subject)
}