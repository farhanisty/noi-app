package com.farhanisty.noi.ui.screen.lecturer.create

import com.farhanisty.noi.model.LecturerModel
import com.farhanisty.noi.ui.core.SubmitFormState

data class CreateLecturerState(
    var nameInput: String = "",
    var nipInput: String = "",
    var submitState: SubmitFormState<LecturerModel> = SubmitFormState.Idle
)