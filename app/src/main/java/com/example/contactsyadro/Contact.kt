package com.example.contactsyadro

// модель для контакта
data class Contact(
    val id: Long,
    val name: String,
    val phoneNumber: String,
    val photoUri: String?
)
