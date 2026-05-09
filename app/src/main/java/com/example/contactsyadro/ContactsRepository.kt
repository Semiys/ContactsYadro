package com.example.contactsyadro

import android.content.Context
import android.provider.ContactsContract
import android.database.Cursor

class ContactsRepository(private val context: Context) {

    fun getContacts(): List<Contact> {
        val contacts = mutableListOf<Contact>()
        val seenContactIds = mutableSetOf<Long>()

        val cursor: Cursor? = context.contentResolver.query(
            ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
            null,
            null,
            null,
            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " ASC"
        )

        cursor?.use {
            while (it.moveToNext()) {
                val contactId = it.getLong(
                    it.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.CONTACT_ID)
                )

                // пропускаем если уже добавили этот контакт
                if (seenContactIds.contains(contactId)) {
                    continue
                }

                val contactName = it.getString(
                    it.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
                )
                val phone = it.getString(
                    it.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.NUMBER)
                )

                val photoIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.PHOTO_URI)
                val photo = if (photoIndex >= 0) {
                    it.getString(photoIndex)
                } else {
                    null
                }

                if (!contactName.isNullOrEmpty() && !phone.isNullOrEmpty()) {
                    contacts.add(
                        Contact(
                            id = contactId,
                            name = contactName,
                            phoneNumber = phone,
                            photoUri = photo
                        )
                    )
                    seenContactIds.add(contactId)
                }
            }
        }

        return contacts
    }
}
