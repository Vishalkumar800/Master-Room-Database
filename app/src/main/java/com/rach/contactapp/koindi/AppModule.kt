package com.rach.contactapp.koindi

import androidx.room.Room
import com.rach.contactapp.MainViewModel
import com.rach.contactapp.db.AppDatabases
import com.rach.contactapp.repo.ContactRepo
import com.rach.contactapp.repo.ContactRepoImp
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single {
        Room.databaseBuilder(
            context = androidContext(),
            AppDatabases::class.java,
            "contact.db"
        ).build()
    }

    single {
        get<AppDatabases>().dao()
    }

    single<ContactRepo> {
        ContactRepoImp(get())
    }

    viewModel {
        MainViewModel(get())
    }
}