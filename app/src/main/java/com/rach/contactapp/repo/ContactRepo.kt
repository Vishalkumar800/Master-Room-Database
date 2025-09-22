package com.rach.contactapp.repo

import com.rach.contactapp.db.ContactEntity
import kotlinx.coroutines.flow.Flow

interface ContactRepo {
    suspend fun contactInsert(contactEntity: ContactEntity)

    suspend fun deleteContact(contactEntity: ContactEntity)

    fun getAllContact(): Flow<List<ContactEntity>>
}