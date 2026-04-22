package com.farhanisty.noi.model.contact

enum class ContactType {
    WHATSAPP, EMAIL, TELEGRAM, OTHER
}

data class Contact (
    val id: String,
    val value: String,
    val type: ContactType
)