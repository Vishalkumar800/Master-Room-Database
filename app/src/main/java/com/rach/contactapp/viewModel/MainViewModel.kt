package com.rach.contactapp.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rach.contactapp.model.local.ContactEntity
import com.rach.contactapp.model.repo.ContactRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class ContactState {
    object Loading : ContactState()
    object Empty : ContactState()
    data class Success(val data: List<ContactEntity>) : ContactState()
    data class Error(val errorMessage: String) : ContactState()
    data class SuccessToastMessage(val message: String) : ContactState()
}

class MainViewModel(
    private val repository: ContactRepo
) : ViewModel() {

    private val _contactData = MutableStateFlow<ContactState>(ContactState.Loading)
    val contactData: StateFlow<ContactState> = _contactData.asStateFlow()

    init {
        getAllContact()
    }

    fun addContact(contactEntity: ContactEntity) {
        performAction(
            action = {
                repository.contactInsert(contactEntity)
            },
            successMessage = "Contact Saved Successfully"
        )
    }

    fun deleteContact(contactEntity: ContactEntity) {
        performAction(
            action = {
                repository.deleteContact(contactEntity)
            },
            successMessage = "Contact Deleted Successfully"
        )
    }

    fun getAllContact() {
        viewModelScope.launch {
            _contactData.value = ContactState.Loading
            try {
                repository.getAllContact().collect { data ->
                   _contactData.value = if (data.isEmpty()){
                       ContactState.Empty
                   }else{
                       ContactState.Success(data = data)
                   }
                }
            } catch (e: Exception) {
                _contactData.value =
                    ContactState.Error(e.localizedMessage ?: "Something Went Wrong")
            }
        }
    }

    private fun performAction(
        action: suspend () -> Unit,
        successMessage: String
    ) {
        viewModelScope.launch {
            _contactData.value = ContactState.Loading
            try {
                action()
                _contactData.value = ContactState.SuccessToastMessage(successMessage)

            } catch (e: Exception) {
                _contactData.value =
                    ContactState.Error(e.localizedMessage ?: "Something Went Wrong")
            }
        }
    }

}