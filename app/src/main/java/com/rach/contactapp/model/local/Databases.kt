package com.rach.contactapp.model.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ContactEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabases: RoomDatabase() {
    abstract fun dao() : ContactDao

    companion object{

        @Volatile
        private var instance : AppDatabases? = null

        fun invoke(context: Context): AppDatabases{
            return instance ?: synchronized(this){
                instance ?: createDatabase(context)
            }
        }

        private fun createDatabase(context: Context): AppDatabases{
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabases::class.java,
                "contact.db"
            ).build()
        }
    }
}