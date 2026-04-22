package com.farhanisty.noi.domain.repositories.lecturer

import com.farhanisty.noi.model.LecturerModel
import com.farhanisty.noi.model.LecturerWithSubjectsModel
import com.farhanisty.noi.ui.screen.lecturer.lecturerScreenState
import kotlinx.coroutines.delay

class FakeLecturerRepository: LecturerRepository {
    private val lecturers = lecturerScreenState.lecturers

    override suspend fun getLecturers(): List<LecturerWithSubjectsModel> {
        delay(2000)
        return lecturers
    }

    override suspend fun getLecturerById(id: String): LecturerWithSubjectsModel? {
        delay(2000)
        return lecturers.firstOrNull { it.lecturer.id == id }
    }

    override suspend fun insert(lecturer: LecturerModel): LecturerModel? {
        delay(2000)

        val resultLecturer = lecturer.copy(
            id = "1"
        )

        return resultLecturer
    }
}