package com.farhanisty.noi.model

data class LecturerWithSubjectsModel (
    val lecturer: LecturerModel,
    val subjects: List<SubjectModel> = emptyList()
)


