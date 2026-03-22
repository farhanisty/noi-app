package com.farhanisty.noi.di

import com.farhanisty.noi.ui.screen.subject.SubjectViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel { SubjectViewModel() }
}