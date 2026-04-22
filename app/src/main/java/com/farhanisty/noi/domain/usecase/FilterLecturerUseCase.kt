package com.farhanisty.noi.domain.usecase

import com.farhanisty.noi.ui.screen.lecturer.FilterLecturerOptions
import com.farhanisty.noi.ui.screen.lecturer.LecturerState

class FilterLecturerUseCase {
    fun execute(
        lecturers: List<LecturerState>,
        query: String,
        filter: FilterLecturerOptions
    ): List<LecturerState> {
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