package com.rach.contactapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.rach.contactapp.repo.ContactRepo

//class ViewModelFactory(
//    private val repo: ContactRepo
//): ViewModelProvider.Factory {
//    override fun <T : ViewModel> create(modelClass: Class<T>): T {
//        return MainViewModel(
//            repository = repo
//        ) as T
//    }
//}