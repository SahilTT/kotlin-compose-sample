package com.example.smarttodo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.smarttodo.ui.navigation.SmartToDoNavGraph
import com.example.smarttodo.ui.onboarding.OnboardingViewModel
import com.example.smarttodo.ui.theme.SmartToDoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SmartToDoTheme {
                val navController = rememberNavController()
                val onboardingViewModel: OnboardingViewModel = viewModel(factory = OnboardingViewModel.Factory)
                
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SmartToDoNavGraph(
                        navController = navController,
                        onboardingViewModel = onboardingViewModel
                    )
                }
            }
        }
    }
}