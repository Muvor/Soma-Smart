package com.trevor.somasmart.ui.screens.studentside

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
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
import com.google.firebase.auth.FirebaseAuth
import com.trevor.somasmart.navigation.Routes

@Composable
fun ProfileScreen(parentNavController: NavHostController) {
    val scrollState = rememberScrollState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D1117))
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.Gray, modifier = Modifier.size(20.dp))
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
            Text("A", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 40.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Alex Johnson",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("🇬🇧 United Kingdom", color = Color.Gray, fontSize = 14.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Box(modifier = Modifier.size(4.dp).clip(CircleShape).background(Color.Gray))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Cambridge A-Levels", color = Color.Gray, fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Surface(
                color = Color(0xFF1B3D2F),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    "● Active Learner",
                    color = Color(0xFF3DDC84),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Surface(
                color = Color(0xFF3D2C1B),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    "🔥 5 Day Streak",
                    color = Color(0xFFE67E22),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Stats Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ProfileStat("18", "Downloaded")
            ProfileStat("6", "Subjects")
            ProfileStat("52", "Days Active")
            ProfileStat("3", "Countries")
        }

        Spacer(modifier = Modifier.height(32.dp))

        // My Curriculum Section
        Column(modifier = Modifier.fillMaxWidth()) {
            Text("MY CURRICULUM", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            CurriculumItem("🇬🇧", "Cambridge A-Levels", "Year 13 • Mathematics, Physics, Chemistry", true)
            Spacer(modifier = Modifier.height(12.dp))
            CurriculumItem("🌍", "ACCA Professional", "Global • Financial Accounting", false)
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Achievements Section
        Column(modifier = Modifier.fillMaxWidth()) {
            Text("ACHIEVEMENTS", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AchievementBadge("⭐", Color(0xFF3DDC84), "Global Learner")
                AchievementBadge("🌍", Color(0xFF3498DB), "Multi-Curriculum")
                AchievementBadge("🔥", Color(0xFFE67E22), "5-Day Streak")
                AchievementBadge("⚡", Color(0xFFF1C40F), "Power Reader")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Menu Items
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF161B22), RoundedCornerShape(16.dp))
                .padding(vertical = 8.dp)
        ) {
            ProfileMenuItem(Icons.Default.Person, "Edit Profile", Color(0xFF3DDC84))
            ProfileMenuItem(Icons.Default.Public, "My Curriculums", Color(0xFF3498DB))
            ProfileMenuItem(Icons.AutoMirrored.Filled.LibraryBooks, "My Downloads", Color(0xFF9B59B6), trailingText = "18")
            ProfileMenuItem(Icons.Default.Settings, "Settings & Language", Color(0xFFF1C40F))
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Log Out Button
        Button(
            onClick = {
                FirebaseAuth.getInstance().signOut()
                parentNavController.navigate(Routes.LOGIN) {
                    popUpTo(0)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .border(1.dp, Color(0xFFE74C3C).copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, tint = Color(0xFFE74C3C))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Log Out", color = Color(0xFFE74C3C), fontWeight = FontWeight.Bold)
            }
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
private fun ProfileStat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text(label, color = Color.Gray, fontSize = 10.sp)
    }
}

@Composable
private fun CurriculumItem(icon: String, title: String, subtitle: String, isPrimary: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF161B22), RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(icon, fontSize = 24.sp)
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(subtitle, color = Color.Gray, fontSize = 11.sp)
        }
        Surface(
            color = if (isPrimary) Color(0xFF1B3D2F) else Color(0xFF1B2B34),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                if (isPrimary) "Primary" else "Secondary",
                color = if (isPrimary) Color(0xFF3DDC84) else Color(0xFF3498DB),
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun AchievementBadge(icon: String, color: Color, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(70.dp)) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .border(1.dp, color.copy(alpha = 0.5f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, fontSize = 20.sp)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, color = Color.Gray, fontSize = 9.sp, textAlign = TextAlign.Center)
    }
}

@Composable
private fun ProfileMenuItem(icon: ImageVector, label: String, iconColor: Color, trailingText: String? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = iconColor.copy(alpha = 0.5f), modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(label, color = Color.White, modifier = Modifier.weight(1f), fontSize = 14.sp)
        if (trailingText != null) {
            Surface(
                color = Color(0xFF1B2B34),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    trailingText,
                    color = Color(0xFF3498DB),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.DarkGray)
    }
}
