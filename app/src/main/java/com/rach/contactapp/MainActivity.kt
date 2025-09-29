package com.rach.contactapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.rach.contactapp.model.local.AppDatabases
import com.rach.contactapp.model.repo.ContactRepoImp
import com.rach.contactapp.view.ui.HomeScreen
import com.rach.contactapp.view.ui.theme.ContactAppTheme
import com.rach.contactapp.viewModel.MainViewModel
import com.rach.contactapp.viewModel.ViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val databases = AppDatabases.invoke(this)
        val repo = ContactRepoImp(databases)
        val factory = ViewModelFactory(repo)
        val viewModel = ViewModelProvider(this , factory)[MainViewModel::class.java]
        setContent {
            ContactAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen(
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}
