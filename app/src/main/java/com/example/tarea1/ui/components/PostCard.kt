package com.example.tarea1.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tarea1.model.Post

@Composable
fun PostCard(
    post: Post,
    onLikeClick: (Post) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        PostHeader(post = post)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .background(Color(0xFFB0BEC5)),
            contentAlignment = Alignment.Center
        ) {
            Text("📷 ${post.username}", color = Color.White)
        }
        PostActions(post = post, onLikeClick = { onLikeClick(post) })
        PostFooter(post = post)
        Divider(color = Color.LightGray.copy(alpha = 0.3f))
    }
}

@Composable
private fun PostHeader(post: Post) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(Color(0xFF90CAF9)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = post.username.first().uppercaseChar().toString(),
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(Modifier.width(10.dp))
        Text(
            text = post.username,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )
        Icon(Icons.Outlined.MoreVert, contentDescription = "Más opciones", tint = Color.Black)
    }
}

@Composable
private fun PostActions(post: Post, onLikeClick: () -> Unit) {
    var liked by remember { mutableStateOf(post.isLiked) }
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = { liked = !liked; onLikeClick() }) {
            Icon(
                imageVector = if (liked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                contentDescription = "Like",
                tint = if (liked) Color.Red else Color.Black,
                modifier = Modifier.size(28.dp)
            )
        }
        IconButton(onClick = {}) { Icon(Icons.Outlined.Email, "Comentar") }
        IconButton(onClick = {}) { Icon(Icons.Outlined.Send, "Enviar") }
        Spacer(Modifier.weight(1f))
        IconButton(onClick = {}) { Icon(Icons.Outlined.Star, "Guardar") }
    }
}

@Composable
private fun PostFooter(post: Post) {
    Column(modifier = Modifier.padding(horizontal = 16.dp).padding(bottom = 10.dp)) {
        Text(text = "${post.likes} Me gusta", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Spacer(Modifier.height(2.dp))
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(post.username + " ") }
                append(post.caption)
            },
            fontSize = 14.sp, maxLines = 2, overflow = TextOverflow.Ellipsis
        )
    }
}