package com.trevor.somasmart.ui.screens.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SocialButton(iconText: String, onClick: () -> Unit = {}) {
    Box(
        modifier = Modifier
            .size(width = 80.dp, height = 56.dp)
            .background(Color(0xFF161B22), RoundedCornerShape(12.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        when (iconText) {
            "G" -> {
                // Approximate Google colors for the "G"
                val googleGradient = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF4285F4), // Blue
                        Color(0xFFEA4335), // Red
                        Color(0xFFFBBC05), // Yellow
                        Color(0xFF34A853)  // Green
                    )
                )
                Text(
                    text = "G",
                    style = TextStyle(brush = googleGradient),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            "f" -> {
                // Facebook Blue
                Text(
                    text = "f",
                    color = Color(0xFF1877F2),
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            "X" -> {
                // X (Twitter) - usually simple white on dark
                Text(
                    text = "X",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            else -> {
                Text(
                    text = iconText,
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
