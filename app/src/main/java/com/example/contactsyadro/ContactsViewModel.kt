package com.example.contactsyadro

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ContactsViewModel(private val repository: ContactsRepository) : ViewModel() {

    private val _contacts = MutableStateFlow<List<Contact>>(emptyList())
    val contacts: StateFlow<List<Contact>> = _contacts

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun loadContacts() {
        _isLoading.value = true

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = repository.getContacts()
                _contacts.value = result
            } catch (e: Exception) {
                _contacts.value = emptyList()
            }

            _isLoading.value = false
        }
    }
}
