package com.farhanisty.noi.domain.usecase

import com.farhanisty.noi.model.LecturerWithSubjectsModel
import com.farhanisty.noi.ui.screen.lecturer.FilterLecturerOptions

class FilterLecturerUseCase {
    fun execute(
        lecturers: List<LecturerWithSubjectsModel>,
        query: String,
        filter: FilterLecturerOptions
    ): List<LecturerWithSubjectsModel> {
        val filteredBySearch = if(query.isBlank()) {
            lecturers
        } else {
            lecturers.filter {
                it.lecturer.name.contains(query, ignoreCase = true)
            }
        }

        return when(filter) {
            FilterLecturerOptions.ALL -> filteredBySearch
            FilterLecturerOptions.TEACHED -> {
                filteredBySearch.filter {
                    it.subjects.isNotEmpty()
                }
            }
        }
    }
}