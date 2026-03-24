package com.example.dermaviz.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dermaviz.ui.theme.*
import kotlinx.coroutines.launch

data class ChatMessage(val text: String, val isUser: Boolean)

@Composable
fun ChatbotScreen(navController: NavController) {

    var inputText by remember { mutableStateOf("") }
    val messages  = remember {
        mutableStateListOf(
            ChatMessage("Bonjour ! Je suis votre assistant Dermaviz. Comment puis-je vous aider aujourd'hui ? 🌿", false)
        )
    }
    val listState = rememberLazyListState()
    val scope     = rememberCoroutineScope()

    fun sendMessage() {
        val text = inputText.trim()
        if (text.isBlank()) return
        messages.add(ChatMessage(text, true))
        inputText = ""
        scope.launch {
            kotlinx.coroutines.delay(800)
            messages.add(ChatMessage("Merci pour votre question ! Je vous recommande de consulter un dermatologue pour un diagnostic précis. Je peux vous aider avec des conseils généraux sur les soins. 🧴", false))
            listState.animateScrollToItem(messages.size - 1)
        }
        scope.launch { listState.animateScrollToItem(messages.size - 1) }
    }

    Scaffold(
        containerColor = BackgroundCream,
        bottomBar      = { DermavizBottomBar(navController) }
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues)) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(colors = listOf(GradientTop, GradientCenter)),
                        shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                    )
                    .padding(horizontal = 20.dp, vertical = 20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(44.dp).clip(CircleShape).background(SoftPink), contentAlignment = Alignment.Center) {
                        Text("🤖", fontSize = 20.sp)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Chatbot IA", style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp), color = BackgroundCream)
                        Text("Assistant dermatologique", style = MaterialTheme.typography.bodySmall, color = BackgroundCream.copy(alpha = 0.6f))
                    }
                }
            }

            LazyColumn(
                state               = listState,
                modifier            = Modifier.weight(1f).padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(messages) { message -> ChatBubble(message) }
            }

            Row(
                modifier          = Modifier.fillMaxWidth().background(CardWhite).padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value         = inputText,
                    onValueChange = { inputText = it },
                    placeholder   = { Text("Posez votre question…", style = MaterialTheme.typography.bodySmall, color = BrownPrimary.copy(alpha = 0.4f)) },
                    modifier      = Modifier.weight(1f),
                    shape         = RoundedCornerShape(24.dp),
                    singleLine    = true,
                    textStyle     = MaterialTheme.typography.bodySmall.copy(color = TextDark),
                    colors        = OutlinedTextFieldDefaults.colors(focusedBorderColor = SoftPink, unfocusedBorderColor = BrownPrimary.copy(alpha = 0.2f), cursorColor = SoftPink)
                )
                Spacer(Modifier.width(10.dp))
                Box(modifier = Modifier.size(48.dp).clip(CircleShape).background(SoftPink), contentAlignment = Alignment.Center) {
                    IconButton(onClick = { sendMessage() }) {
                        Icon(Icons.Default.Send, null, tint = CardWhite, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatBubble(message: ChatMessage) {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
    ) {
        if (!message.isUser) {
            Box(modifier = Modifier.size(30.dp).clip(CircleShape).background(SoftPink.copy(alpha = 0.3f)), contentAlignment = Alignment.Center) {
                Text("🤖", fontSize = 14.sp)
            }
            Spacer(Modifier.width(8.dp))
        }
        Box(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .clip(RoundedCornerShape(
                    topStart = if (message.isUser) 18.dp else 4.dp,
                    topEnd   = if (message.isUser) 4.dp  else 18.dp,
                    bottomStart = 18.dp, bottomEnd = 18.dp
                ))
                .background(if (message.isUser) SoftPink else CardWhite)
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            Text(message.text, style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp), color = if (message.isUser) CardWhite else TextDark)
        }
    }
}