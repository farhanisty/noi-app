package com.farhanisty.noi.ui.screen.subject

import androidx.compose.ui.graphics.Color
import com.farhanisty.noi.model.SubjectModel

data class SubjectState(
    val subject: SubjectModel,
    val color: Color,
    val hintColor: Color
)

data class SubjectScreenState(
    val subjects: List<SubjectState>
)