package com.farhanisty.noi.domain.usecase

import com.farhanisty.noi.model.LecturerModel
import com.farhanisty.noi.model.LecturerWithSubjectsModel
import com.farhanisty.noi.model.contact.Contact
import com.farhanisty.noi.model.contact.ContactType
import com.farhanisty.noi.ui.screen.lecturer.FilterLecturerOptions
import com.farhanisty.noi.ui.screen.subject.subjectScreenState
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class FilterLecturerUseCaseTest {
    private lateinit var filterLecturerUseCase: FilterLecturerUseCase
    private lateinit var lecturersData: List<LecturerWithSubjectsModel>

    @Before
    fun setUp() {
        filterLecturerUseCase = FilterLecturerUseCase()
        lecturersData = listOf(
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
            ),
            LecturerWithSubjectsModel(
                lecturer = LecturerModel(
                    "3",
                    "Mbahonisty",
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
        )
    }

    @Test
    fun `Given query string is blank and filter option is all, must return all lecturers`() {
        val query = ""
        val filterLecturerOption = FilterLecturerOptions.ALL

        val lecturerFilteredResults = filterLecturerUseCase.execute(
            lecturersData,
            query,
            filterLecturerOption
        )

        assertEquals(lecturersData, lecturerFilteredResults)
    }

    @Test
    fun `Given query string is blank and filter option is teached, must return 'bagus lanang'`() {
        val query = ""
        val filterLecturerOption = FilterLecturerOptions.TEACHED

        val lecturerFilteredResults = filterLecturerUseCase.execute(
            lecturersData,
            query,
            filterLecturerOption
        )

        assert(lecturerFilteredResults.size == 1)
        assertTrue(lecturersData[0] in lecturerFilteredResults)
        assertTrue(lecturersData[1] !in lecturerFilteredResults)
        assertTrue(lecturersData[2] !in lecturerFilteredResults)

    }

    @Test
    fun `Given query string 'an' and filter option is all, must return 'farhanisty' and 'bagus lanang'`() {
        val query = "an"
        val filterLecturerOption = FilterLecturerOptions.ALL

        val lecturerFilteredResults = filterLecturerUseCase.execute(
            lecturersData,
            query,
            filterLecturerOption
        )

        assert(lecturerFilteredResults.size == 2)
        assertTrue(lecturersData[2] !in lecturerFilteredResults)
        assertTrue(lecturersData[0] in lecturerFilteredResults)
        assertTrue(lecturersData[1] in lecturerFilteredResults)
    }

    @Test
    fun `Given query string 'an' and filter option is teached, must return'bagus lanang'`() {
        val query = "an"
        val filterLecturerOption = FilterLecturerOptions.TEACHED

        val lecturerFilteredResults = filterLecturerUseCase.execute(
            lecturersData,
            query,
            filterLecturerOption
        )

        assert(lecturerFilteredResults.size == 1)
        assertTrue(lecturersData[2] !in lecturerFilteredResults)
        assertTrue(lecturersData[1] !in lecturerFilteredResults)

        assertTrue(lecturersData[0] in lecturerFilteredResults)
    }

    @Test
    fun `Given query string 'farhanisty' and filter option is teached, must return empty list`() {
        val query = "farh"
        val filterLecturerOption = FilterLecturerOptions.TEACHED

        val lecturerFilteredResults = filterLecturerUseCase.execute(
            lecturersData,
            query,
            filterLecturerOption
        )

        assert(lecturerFilteredResults.isEmpty())
        assertTrue(lecturersData[2] !in lecturerFilteredResults)
        assertTrue(lecturersData[1] !in lecturerFilteredResults)

        assertTrue(lecturersData[0] !in lecturerFilteredResults)
    }

    @Test
    fun `Given query string 'ngawur' and filter option is all, must return empty list`() {
        val query = "ngawur"
        val filterLecturerOption = FilterLecturerOptions.ALL

        val lecturerFilteredResults = filterLecturerUseCase.execute(
            lecturersData,
            query,
            filterLecturerOption
        )

        assert(lecturerFilteredResults.isEmpty())
        assertTrue(lecturersData[2] !in lecturerFilteredResults)
        assertTrue(lecturersData[1] !in lecturerFilteredResults)

        assertTrue(lecturersData[0] !in lecturerFilteredResults)
    }

}