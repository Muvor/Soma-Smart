package com.trevor.somasmart.ui.screens.teachersside

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.FactCheck
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.trevor.somasmart.navigation.Routes

@Composable
fun TeacherProfileScreen(navController: NavHostController) {
    val scrollState = rememberScrollState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D1117))
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Edit Profile Icon at top right
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
            IconButton(
                onClick = { navController.navigate(Routes.EDIT_PROFILE) },
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFF161B22), RoundedCornerShape(10.dp))
                    .border(1.dp, Color.Gray.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
            ) {
                Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.Gray, modifier = Modifier.size(18.dp))
            }
        }

        // Profile Picture
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(listOf(Color(0xFF3DDC84), Color(0xFF3498DB)))),
            contentAlignment = Alignment.Center
        ) {
            Text("S", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 40.sp)
            // Online status badge
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF3DDC84))
                    .align(Alignment.BottomEnd)
                    .border(3.dp, Color(0xFF0D1117), CircleShape)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Dr. Sarah Mitchell",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("🇬🇧 Cambridge University • Mathematics", color = Color.Gray, fontSize = 13.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            BadgeChip("✓ Verified Teacher", Color(0xFF3498DB))
            BadgeChip("🌍 Global Contributor", Color(0xFF3DDC84))
        }
        
        Text(
            "Member since January 2023",
            color = Color.DarkGray,
            fontSize = 11.sp,
            modifier = Modifier.padding(top = 8.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Stats Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ProfileStatCard("24", "Uploads", Color(0xFF3498DB), Modifier.weight(1f))
            ProfileStatCard("1.4k", "Downloads", Color(0xFF3DDC84), Modifier.weight(1f))
            ProfileStatCard("4.8⭐", "Rating", Color(0xFFF1C40F), Modifier.weight(1f))
            ProfileStatCard("12", "Countries", Color(0xFF9B59B6), Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Reach Section
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("STUDENTS REACHED IN", color = Color.Gray, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    val flags = listOf("🇬🇧", "🇺🇸", "🇮🇳", "🇳🇬", "🇿🇦", "🇦🇺", "🇰🇪", "🇨🇦", "🇬🇭", "🇵🇰")
                    flags.forEach { flag ->
                        Text(flag, fontSize = 20.sp)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("🇧🇩", fontSize = 20.sp)
                    Text("🇵🇭", fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("12 countries and counting 🌍", color = Color(0xFF3498DB), fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Achievements Section
        Column(modifier = Modifier.fillMaxWidth()) {
            Text("ACHIEVEMENTS", color = Color.Gray, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                AchievementIcon(Icons.Default.Star, "Top\nTeacher", Color(0xFF3498DB))
                AchievementIcon(Icons.Default.Public, "Global\nReach", Color(0xFF3DDC84))
                AchievementIcon(Icons.Default.EmojiEvents, "1000+\nDownloads", Color(0xFFF1C40F))
                AchievementIcon(Icons.Default.Diamond, "Premium\nContent", Color(0xFF9B59B6))
                AchievementIcon(Icons.AutoMirrored.Filled.FactCheck, "Verified\nExpert", Color(0xFF3DDC84))
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Menu Items
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF161B22), RoundedCornerShape(20.dp))
                .padding(vertical = 8.dp)
        ) {
            ProfileMenuItem(Icons.Default.PersonOutline, "Edit Profile") {
                navController.navigate(Routes.EDIT_PROFILE)
            }
            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color.DarkGray.copy(alpha = 0.3f))
            ProfileMenuItem(Icons.Default.FolderOpen, "My Uploads", trailingText = "24") {
                navController.navigate(Routes.MY_PAPERS)
            }
            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color.DarkGray.copy(alpha = 0.3f))
            ProfileMenuItem(Icons.Default.BarChart, "Download Analytics") {
                // navController.navigate(Routes.ANALYTICS)
            }
            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color.DarkGray.copy(alpha = 0.3f))
            ProfileMenuItem(Icons.Default.NotificationsNone, "Notifications", trailingText = "3", isNotification = true) {
                // navController.navigate(Routes.NOTIFICATIONS)
            }
            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color.DarkGray.copy(alpha = 0.3f))
            ProfileMenuItem(Icons.Default.Info, "Settings") {
                // navController.navigate(Routes.SETTINGS)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Log Out Button
        Button(
            onClick = {
                // Handle Log Out
                navController.navigate(Routes.LOGIN) {
                    popUpTo(0)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .border(1.dp, Color(0xFFE74C3C).copy(alpha = 0.3f), RoundedCornerShape(12.dp)),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE74C3C).copy(alpha = 0.1f)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, tint = Color(0xFFE74C3C), modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Log Out", color = Color(0xFFE74C3C), fontWeight = FontWeight.Bold)
            }
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
private fun BadgeChip(text: String, color: Color) {
    Surface(
        color = color.copy(alpha = 0.1f),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, color.copy(alpha = 0.3f))
    ) {
        Text(
            text = text,
            color = color,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun ProfileStatCard(value: String, label: String, color: Color, modifier: Modifier) {
    Card(
        modifier = modifier.height(75.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, color.copy(alpha = 0.2f))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(value, color = color, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(label, color = Color.Gray, fontSize = 10.sp)
        }
    }
}

@Composable
private fun AchievementIcon(icon: ImageVector, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(65.dp)) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(Color(0xFF161B22), RoundedCornerShape(12.dp))
                .border(1.dp, color.copy(alpha = 0.3f), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            label, 
            color = Color.Gray, 
            fontSize = 9.sp, 
            textAlign = TextAlign.Center, 
            lineHeight = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun ProfileMenuItem(
    icon: ImageVector, 
    label: String, 
    trailingText: String? = null, 
    isNotification: Boolean = false,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Color(0xFF3498DB), modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(label, color = Color.White, modifier = Modifier.weight(1f), fontSize = 15.sp)
        
        if (trailingText != null) {
            Surface(
                color = if (isNotification) Color(0xFFE74C3C).copy(alpha = 0.2f) else Color(0xFF3DDC84).copy(alpha = 0.1f),
                shape = CircleShape
            ) {
                Text(
                    trailingText,
                    color = if (isNotification) Color(0xFFE74C3C) else Color(0xFF3DDC84),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }
        
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.DarkGray, modifier = Modifier.size(20.dp))
    }
}
