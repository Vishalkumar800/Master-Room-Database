package com.rach.contactapp.repo

import com.rach.contactapp.db.AppDatabases
import com.rach.contactapp.db.ContactEntity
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