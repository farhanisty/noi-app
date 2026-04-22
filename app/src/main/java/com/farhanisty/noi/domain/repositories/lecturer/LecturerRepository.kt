package com.farhanisty.noi.domain.repositories.lecturer

import com.farhanisty.noi.model.LecturerModel
import com.farhanisty.noi.model.LecturerWithSubjectsModel
import com.farhanisty.noi.ui.route.Screen
import kotlinx.coroutines.flow.Flow

interface LecturerRepository {
    suspend fun getLecturers(): List<LecturerWithSubjectsModel>

    suspend fun getLecturerById(id: String): LecturerWithSubjectsModel?

    suspend fun insert(lecturer: LecturerModel): LecturerModel?
}