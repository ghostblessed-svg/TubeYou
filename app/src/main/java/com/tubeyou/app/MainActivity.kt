
package com.tubeyou.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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

private val Purple = Color(0xFF9B4DFF)
private val Black = Color(0xFF08070D)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TubeYouApp()
        }
    }
}

@Composable
fun TubeYouApp() {
    var liked by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf("Главная") }

    Scaffold(
        containerColor = Black,
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF100C18))
                    .navigationBarsPadding()
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listOf("Главная", "Поиск", "Подписки", "Профиль").forEach { tab ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable {
                            selectedTab = tab
                        }
                    ) {
                        Text(
                            text = when (tab) {
                                "Главная" -> "⌂"
                                "Поиск" -> "⌕"
                                "Подписки" -> "▣"
                                else -> "●"
                            },
                            color = if (selectedTab == tab) Purple
                                    else Color.Gray,
                            fontSize = 25.sp
                        )
                        Text(
                            text = tab,
                            color = if (selectedTab == tab) Purple
                                    else Color.Gray,
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "TubeYou",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )

                Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                    Text("Подписки", color = Color.Gray, fontSize = 14.sp)
                    Text("Для вас", color = Purple, fontSize = 14.sp,
                        fontWeight = FontWeight.Bold)
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xFF32134F),
                                Color(0xFF160D24),
                                Color(0xFF08070D)
                            )
                        )
                    )
            ) {
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(30.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("▶", color = Purple, fontSize = 65.sp)
                    Spacer(Modifier.height(15.dp))
                    Text(
                        "TubeYou",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Твоя видеолента начинается здесь",
                        color = Color.LightGray,
                        fontSize = 13.sp
                    )
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(22.dp)
                ) {
                    Text(
                        if (liked) "♥" else "♡",
                        color = if (liked) Purple else Color.White,
                        fontSize = 32.sp,
                        modifier = Modifier.clickable {
                            liked = !liked
                        }
                    )
                    Text("●", color = Color.White, fontSize = 25.sp)
                    Text("➤", color = Color.White, fontSize = 27.sp)
                    Text("•••", color = Color.White, fontSize = 22.sp)
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(18.dp)
                ) {
                    Text(
                        "@tubeyou",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                    Spacer(Modifier.height(5.dp))
                    Text(
                        "Добро пожаловать в TubeYou 💜",
                        color = Color.LightGray,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}
