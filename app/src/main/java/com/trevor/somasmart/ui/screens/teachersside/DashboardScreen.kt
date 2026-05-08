package com.trevor.somasmart.ui.screens.teachersside

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.trevor.somasmart.navigation.Routes

@Composable
fun TeacherDashboard(navController: NavHostController) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D1117))
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Good morning 🧑‍🏫", color = Color.Gray, fontSize = 14.sp)
                Text(
                    "Dr. Sarah Mitchell",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🇬🇧 Cambridge University • Mathematics", color = Color.Gray, fontSize = 12.sp)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    BadgeChip("👨‍🔬 Verified Teacher", Color(0xFF3498DB))
                    BadgeChip("🌍 Global Contributor", Color(0xFF3DDC84))
                }
            }
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(Brush.linearGradient(listOf(Color(0xFF3DDC84), Color(0xFF3498DB)))),
                contentAlignment = Alignment.Center
            ) {
                Text("S", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 24.sp)
                // Small green dot for online status
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF3DDC84))
                        .align(Alignment.BottomEnd)
                        .border(2.dp, Color(0xFF0D1117), CircleShape)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Search Bar
        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search your uploads...", color = Color.DarkGray) },
            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null, tint = Color.DarkGray) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF161B22),
                unfocusedContainerColor = Color(0xFF161B22),
                unfocusedBorderColor = Color.Transparent,
                focusedBorderColor = Color(0xFF3DDC84),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Stats Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard("24", "Uploads", Color(0xFF3498DB), Modifier.weight(1f))
            StatCard("1.4k", "Downloads", Color(0xFF3DDC84), Modifier.weight(1f))
            StatCard("4.8 ⭐", "Rating", Color(0xFFF1C40F), Modifier.weight(1f))
            StatCard("12", "Countries", Color(0xFF9B59B6), Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Upload New Paper Banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .clickable { navController.navigate(Routes.UPLOAD) },
            colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, Color(0xFF3DDC84).copy(alpha = 0.3f))
        ) {
            Row(
                modifier = Modifier.padding(20.dp).fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Upload a New Paper", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("Share with students worldwide 🌍", color = Color.Gray, fontSize = 13.sp)
                }
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color(0xFF3DDC84).copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.FileUpload, contentDescription = null, tint = Color(0xFF3DDC84))
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Weekly Analytics
        Text("DOWNLOAD ANALYTICS THIS WEEK", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Total Downloads", color = Color.White, fontSize = 14.sp)
                    Text("+127", color = Color(0xFF3DDC84), fontWeight = FontWeight.Bold, fontSize = 20.sp)
                }
                Spacer(modifier = Modifier.height(20.dp))
                // Simple Custom Bar Chart
                Row(
                    modifier = Modifier.fillMaxWidth().height(80.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    val data = listOf(0.3f, 0.5f, 0.4f, 0.6f, 0.5f, 0.8f, 1.0f)
                    val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
                    data.forEachIndexed { index, value ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .width(30.dp)
                                    .fillMaxHeight(value)
                                    .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                    .background(
                                        if (index >= 5) Color(0xFF3498DB) else Color(0xFF3DDC84).copy(alpha = 0.6f)
                                    )
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(days[index], color = Color.Gray, fontSize = 10.sp)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Top Papers Section
        Text("YOUR TOP PAPERS", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        TopPaperItem("Mathematics Pure 1", "Cambridge A-Level • 2023", "342 downloads", "4.9", "18 countries")
        Spacer(modifier = Modifier.height(12.dp))
        TopPaperItem("Statistics Paper 2", "Cambridge A-Level • 2022", "218 downloads", "4.7", "11 countries")

        Spacer(modifier = Modifier.height(32.dp))

        // Reach Section
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Your papers reached students in:", color = Color.Gray, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val flags = listOf("🇬🇧", "🇺🇸", "🇮🇳", "🇳🇬", "🇿🇦", "🇦🇺", "🇰🇪", "🇨🇦", "🇬🇭", "🇵🇰", "🇧🇩")
                    flags.take(6).forEach { flag ->
                        Text(flag, fontSize = 20.sp)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val flags = listOf("🇵🇭", "🇲🇾", "🇿🇼", "🇺🇬", "🇹🇿")
                    flags.forEach { flag ->
                        Text(flag, fontSize = 20.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(100.dp))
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
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun StatCard(value: String, label: String, color: Color, modifier: Modifier) {
    Card(
        modifier = modifier.height(80.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, color.copy(alpha = 0.3f))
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
private fun TopPaperItem(title: String, subtitle: String, downloads: String, rating: String, countries: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .border(1.dp, Color(0xFF3DDC84).copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Description, contentDescription = null, tint = Color(0xFF3DDC84))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(subtitle, color = Color.Gray, fontSize = 12.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ArrowDownward, contentDescription = null, tint = Color(0xFF3498DB), modifier = Modifier.size(12.dp))
                    Text(downloads, color = Color(0xFF3498DB), fontSize = 11.sp, modifier = Modifier.padding(start = 4.dp))
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(rating, color = Color(0xFFF1C40F), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFF1C40F), modifier = Modifier.size(14.dp))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Public, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(12.dp))
                    Text(countries, color = Color.Gray, fontSize = 10.sp, modifier = Modifier.padding(start = 4.dp))
                }
            }
        }
    }
}
