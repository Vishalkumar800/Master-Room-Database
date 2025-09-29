package com.rach.contactapp.model.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("contactTable")
data class ContactEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String
)