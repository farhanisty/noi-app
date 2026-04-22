package com.farhanisty.noi.model

import com.farhanisty.noi.model.contact.Contact

data class LecturerModel(
    val id: String,
    val name: String,
    val nip: String? = null,
    val contacts: List<Contact> = emptyList<Contact>()
)