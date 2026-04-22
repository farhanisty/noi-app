package com.farhanisty.noi.di

import com.farhanisty.noi.domain.repositories.lecturer.FakeLecturerRepository
import com.farhanisty.noi.domain.repositories.lecturer.LecturerRepository
import com.farhanisty.noi.domain.usecase.FilterLecturerUseCase
import com.farhanisty.noi.ui.screen.lecturer.LecturerViewModel
import com.farhanisty.noi.ui.screen.lecturer.create.CreateLecturerViewModel
import com.farhanisty.noi.ui.screen.subject.SubjectViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single {
        FilterLecturerUseCase()
    }

    single<LecturerRepository> {
        FakeLecturerRepository()
    }

    viewModel { SubjectViewModel() }
    viewModel { LecturerViewModel(get(), get()) }
    viewModel { CreateLecturerViewModel(get()) }
}