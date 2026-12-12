
package com.romen.rajuai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RajuAIApp()
        }
    }
}

@Composable
fun RajuAIApp() {
    var message by remember { mutableStateOf("আমি রাজু। কীভাবে সাহায্য করব?") }

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF080D20),
                            Color(0xFF17133A),
                            Color(0xFF090D1C)
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(22.dp),
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "RAJU AI",
                    color = Color.White,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "তোমার ব্যক্তিগত AI সহকারী",
                    color = Color(0xFFB8C8FF),
                    fontSize = 17.sp
                )

                Text(
                    text = "রাজু",
                    color = Color(0xFF80D8FF),
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold
                )

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF252B50)
                    )
                ) {
                    Text(
                        text = message,
                        color = Color.White,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(20.dp)
                    )
                }

                Button(
                    onClick = {
                        message = "আমি রাজু। ভয়েস সহকারীর পরবর্তী ধাপ তৈরি হচ্ছে।"
                    },
                    shape = RoundedCornerShape(30.dp)
                ) {
                    Text("শুরু করো")
                }
            }
        }
    }
}
