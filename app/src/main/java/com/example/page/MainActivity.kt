package com.example.page

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.page.ui.theme.PageTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PageTheme {
                Screen()
            }
        }
    }
}

@Composable
fun Screen() {
    var text by remember { mutableStateOf("") }

    // 聊天訊息列表
    val messages = remember {
        mutableStateListOf("Sentio")
    }

    // LazyColumn 捲動狀態
    val listState = rememberLazyListState()

    // Drawer 狀態與 Coroutine
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()

    // 聊天紀錄標題（可之後改成動態存取）
    val chatHistoryTitles = listOf(
        "聊天紀錄1",
        "聊天紀錄2",

    )

    // 每次訊息更新後自動捲到底部
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    // ✅ Drawer 必須包住 Scaffold
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            Column(
                modifier = Modifier
                    .width(300.dp)
                    .fillMaxHeight()
                    .background(Color(0xFFF7F7F7))
                    .padding(16.dp)
            ) {
                // 🔹 功能選單區
                Spacer(modifier = Modifier.height(40.dp))
                Text(
                    text = "功能選單",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                Divider(color = Color(0xFFCCCCCC))
                Spacer(modifier = Modifier.height(16.dp))

                Text("新聊天", fontSize = 16.sp, color = Color(0xFF444444))
                Spacer(modifier = Modifier.height(8.dp))
                Text("搜尋聊天", fontSize = 16.sp, color = Color(0xFF444444))
                Spacer(modifier = Modifier.height(16.dp))

                Divider(color = Color(0xFFCCCCCC))
                Spacer(modifier = Modifier.height(16.dp))

                // 🔹 聊天紀錄區
                Text(
                    text = "聊天紀錄",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // 只顯示標題
                chatHistoryTitles.forEach { title ->
                    Text(
                        text = title,
                        fontSize = 15.sp,
                        color = Color(0xFF555555),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                // 這裡可加入：載入該聊天紀錄的邏輯
                            }
                            .padding(vertical = 8.dp)
                    )
                }
            }
        }
    ) {
        Scaffold(
            // 🟦 上方 TopBar
            topBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF1976D2))
                        .statusBarsPadding()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            coroutineScope.launch { drawerState.open() }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "開啟選單",
                            tint = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "ConversationID",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            },

            // 🟩 底部輸入欄
            bottomBar = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF8F8F8)) // 柔和灰底（底部整體）
                        .padding(bottom = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        modifier = Modifier
                            .background(Color.White, shape = RoundedCornerShape(32.dp)) // 🔹 圓角白底
                            .shadow(
                                elevation = 6.dp,
                                shape = RoundedCornerShape(32.dp),
                                clip = false
                            ) // 🔹 陰影效果
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextField(
                            value = text,
                            onValueChange = { text = it },
                            placeholder = { Text("輸入訊息...") },
                            modifier = Modifier
                                .width(300.dp)
                                .height(56.dp),
                            singleLine = true,
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        IconButton(
                            onClick = {
                                if (text.isNotBlank()) {
                                    messages.add("我：$text")
                                    text = ""
                                }
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .background(Color(0xFF1976D2), shape = CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Send,
                                contentDescription = "發送",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }

        ) { innerPadding ->
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(Color(0xFFF5F5F5)),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(messages.size) { index ->
                    val message = messages[index]
                    val isUser = message.startsWith("我：")

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = if (isUser)
                            Arrangement.End else Arrangement.Start
                    ) {
                        Box(
                            modifier = Modifier
                                .background(
                                    if (isUser) Color(0xFFDCF8C6) else Color.LightGray,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(12.dp)
                        ) {
                            Text(text = message, color = Color.Black)
                        }
                    }
                }
            }
        }
    }
}
