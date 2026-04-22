package com.farhanisty.noi.ui.screen.lecturer

import com.farhanisty.noi.model.LecturerModel
import com.farhanisty.noi.model.SubjectModel
import com.farhanisty.noi.model.contact.Contact
import com.farhanisty.noi.model.contact.ContactType
import com.farhanisty.noi.ui.screen.subject.subjectScreenState

enum class FilterLecturerOptions(val label: String){
    ALL("Semua"),
    TEACHED("Hanya yang mengajar")
}

data class LecturerState (
    val lecturer: LecturerModel,
    val subjects: List<SubjectModel> = emptyList()
)

data class LecturerScreenState(
    val lecturers: List<LecturerState>,
    val visibleLecturers: List<LecturerState> = lecturers,
    var searchQuery: String = "",
    val filterLecturerList: List<FilterLecturerOptions> = FilterLecturerOptions.entries,
    var activeFilter: FilterLecturerOptions = FilterLecturerOptions.ALL
)

val lecturerScreenState = LecturerScreenState(
    lecturers = listOf(
        LecturerState(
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
        LecturerState(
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


