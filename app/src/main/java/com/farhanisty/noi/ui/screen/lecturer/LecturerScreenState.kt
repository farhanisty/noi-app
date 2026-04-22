package com.farhanisty.noi.ui.screen.lecturer

import androidx.compose.material3.DrawerValue
import com.farhanisty.noi.model.LecturerModel
import com.farhanisty.noi.model.LecturerWithSubjectsModel
import com.farhanisty.noi.model.contact.Contact
import com.farhanisty.noi.model.contact.ContactType
import com.farhanisty.noi.ui.core.UiState
import com.farhanisty.noi.ui.screen.subject.subjectScreenState

enum class FilterLecturerOptions(val label: String){
    ALL("Semua"),
    TEACHED("Hanya yang mengajar")
}

data class LecturerScreenState(
    val lecturers: List<LecturerWithSubjectsModel>,
    val visibleLecturers: List<LecturerWithSubjectsModel> = lecturers,
    var searchQuery: String = "",
    val filterLecturerList: List<FilterLecturerOptions> = FilterLecturerOptions.entries,
    var activeFilter: FilterLecturerOptions = FilterLecturerOptions.ALL,
    var isDrawerOpen: Boolean = false,
    val uiState: UiState<List<LecturerWithSubjectsModel>> = UiState.Loading
)

val lecturerScreenState = LecturerScreenState(
    lecturers = listOf(
        LecturerWithSubjectsModel(
            lecturer = LecturerModel(
                "1",
                "Bagus Lanang M.KOM",
                "94341834738523",
                listOf(
                    Contact(
                        "1",
                        "088225357849",
                        ContactType.TELEGRAM
                    )
                )
            ),
            subjects = listOf(subjectScreenState.subjects[0].subject)
        ),
        LecturerWithSubjectsModel(
            lecturer = LecturerModel(
                "2",
                "Farhanisty",
                "94341834738523",
                listOf(
                    Contact(
                        "1",
                        "088225357849",
                        ContactType.TELEGRAM
                    )
                )
            )
        )
    ),
    activeFilter = FilterLecturerOptions.ALL
)


