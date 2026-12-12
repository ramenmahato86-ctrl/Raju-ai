
package com.romen.rajuai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                RajuAIHome()
            }
        }
    }
}

@Composable
fun RajuAIHome() {
    var message by remember { mutableStateOf("আমি রাজু। তোমার সহকারী!") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("রাজু AI", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(20.dp))
            Text(message)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = {
                message = "আমি রাজু! তোমাকে কীভাবে সাহায্য করব?"
            }) {
                Text("রাজুর সঙ্গে কথা বলো")
            }
        }
    }
}
