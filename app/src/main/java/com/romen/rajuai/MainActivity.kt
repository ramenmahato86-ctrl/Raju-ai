
package com.romen.rajuai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF080D1D)
private val Panel = Color(0xFF151D35)
private val Blue = Color(0xFF4C8DFF)
private val Purple = Color(0xFF9865FF)
private val SoftText = Color(0xFFADB9D4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                RajuAIApp()
            }
        }
    }
}

@Composable
fun RajuAIApp() {
    var selectedTab by remember { mutableStateOf("Home") }
    var status by remember {
        mutableStateOf("আমি রাজু। তোমার ব্যক্তিগত AI সহকারী।")
    }

    val tabs = listOf(
        "Home", "Chat", "Tools", "Model", "Settings"
    )
    val symbols = listOf("⌂", "◉", "✦", "◎", "⚙")

    Scaffold(
        containerColor = Navy,
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF10172B),
                contentColor = Color.White
            ) {
                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = {
                            Text(
                                symbols[index],
                                fontSize = 21.sp
                            )
                        },
                        label = {
                            Text(tab, fontSize = 10.sp)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = Blue,
                            indicatorColor = Color(0xFF263B68),
                            unselectedIconColor = SoftText,
                            unselectedTextColor = SoftText
                        )
                    )
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF111B38),
                            Navy,
                            Color(0xFF101126)
                        )
                    )
                )
                .padding(padding)
        ) {
            if (selectedTab == "Home") {
                HomeScreen(
                    status = status,
                    onStart = {
                        status = "আমি রাজু! তোমার কথা শুনছি।"
                    },
                    onChat = {
                        selectedTab = "Chat"
                    }
                )
            } else {
                OtherScreen(
                    title = selectedTab,
                    onBack = { selectedTab = "Home" }
                )
            }
        }
    }
}

@Composable
fun HomeScreen(
    status: String,
    onStart: () -> Unit,
    onChat: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "RAJU AI",
                    color = Color.White,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "YOUR PERSONAL AI ASSISTANT",
                    color = SoftText,
                    fontSize = 9.sp,
                    letterSpacing = 1.5.sp
                )
            }

            Surface(
                shape = CircleShape,
                color = Color(0xFF193653),
                modifier = Modifier.size(42.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("●", color = Color(0xFF45E6B0), fontSize = 17.sp)
                }
            }
        }

        Spacer(Modifier.height(28.dp))

        Text(
            "তোমাকে স্বাগতম",
            color = SoftText,
            fontSize = 15.sp
        )

        Spacer(Modifier.height(8.dp))

        Text(
            "আমি রাজু",
            color = Color.White,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Text(
            "তোমার স্মার্ট AI সহকারী",
            color = Color(0xFFB9C9F5),
            fontSize = 15.sp
        )

        Spacer(Modifier.height(25.dp))

        Box(
            modifier = Modifier
                .size(205.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xFF344F9C),
                            Color(0xFF202C58),
                            Color.Transparent
                        )
                    ),
                    CircleShape
                )
                .border(
                    1.dp,
                    Color(0xFF536FBD),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(135.dp)
                    .background(
                        Brush.linearGradient(
                            listOf(Blue, Purple)
                        ),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "R",
                    color = Color.White,
                    fontSize = 68.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(Modifier.height(22.dp))

        Text(
            status,
            color = Color.White,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(22.dp))

        Button(
            onClick = onStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Blue
            )
        ) {
            Text(
                "🎙  রাজুর সঙ্গে কথা বলো",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(12.dp))

        OutlinedButton(
            onClick = onChat,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color.White
            )
        ) {
            Text("✉   Chat শুরু করো", fontSize = 15.sp)
        }

        Spacer(Modifier.height(26.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Quick Access",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(13.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            QuickCard("✦", "AI Tools", Modifier.weight(1f))
            QuickCard("⌘", "Phone", Modifier.weight(1f))
            QuickCard("▤", "Files", Modifier.weight(1f))
        }

        Spacer(Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Panel
            )
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    "AI STATUS",
                    color = SoftText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(9.dp))
                Text(
                    "Online AI  •  Offline AI",
                    color = Color.White,
                    fontSize = 15.sp
                )
                Spacer(Modifier.height(5.dp))
                Text(
                    "ভবিষ্যতে সংযোগ ও মডেল নির্বাচন এখানে যুক্ত হবে।",
                    color = SoftText,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(Modifier.height(18.dp))

        Text(
            "RAJU AI  •  Version 1.0",
            color = Color(0xFF7785A5),
            fontSize = 11.sp
        )

        Spacer(Modifier.height(12.dp))
    }
}

@Composable
fun QuickCard(
    symbol: String,
    title: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.height(95.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Panel
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                symbol,
                color = Blue,
                fontSize = 25.sp
            )
            Spacer(Modifier.height(6.dp))
            Text(
                title,
                color = Color.White,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun OtherScreen(
    title: String,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            title,
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        Text(
            "এই বিভাগটি পরবর্তী ধাপে তৈরি করা হবে।",
            color = SoftText,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(24.dp))

        Button(onClick = onBack) {
            Text("Home-এ ফিরে যাও")
        }
    }
}
