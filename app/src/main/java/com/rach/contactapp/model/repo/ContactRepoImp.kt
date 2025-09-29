package com.rach.contactapp.model.repo

import com.rach.contactapp.model.local.AppDatabases
import com.rach.contactapp.model.local.ContactEntity
import kotlinx.coroutines.flow.Flow

class ContactRepoImp (
    private val appDatabases: AppDatabases
): ContactRepo {
    override suspend fun contactInsert(contactEntity: ContactEntity) {
        return appDatabases.dao().insert(contactEntity)
    }

    override suspend fun deleteContact(contactEntity: ContactEntity) {
        return appDatabases.dao().delete(contactEntity)
    }

    override fun getAllContact(): Flow<List<ContactEntity>> {
        return appDatabases.dao().getAllContact()
    }
}