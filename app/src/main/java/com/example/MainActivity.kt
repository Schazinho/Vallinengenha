package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.local.VallimDatabase
import com.example.data.repository.QuoteRepository
import com.example.ui.VallimApp
import com.example.ui.VallimViewModel
import com.example.ui.VallimViewModelFactory
import com.example.ui.theme.VallimTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    val database = VallimDatabase.getInstance(applicationContext)
    val quoteRepository = QuoteRepository(database.quoteRequestDao())
    val factory = VallimViewModelFactory(quoteRepository)

    setContent {
      VallimTheme {
        val viewModel: VallimViewModel = viewModel(factory = factory)
        VallimApp(viewModel = viewModel)
      }
    }
  }
}
