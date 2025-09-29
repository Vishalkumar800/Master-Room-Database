package com.rach.contactapp.model.repo

import com.rach.contactapp.model.local.ContactEntity
import kotlinx.coroutines.flow.Flow

interface ContactRepo {
    suspend fun contactInsert(contactEntity: ContactEntity)

    suspend fun deleteContact(contactEntity: ContactEntity)

    fun getAllContact(): Flow<List<ContactEntity>>
}