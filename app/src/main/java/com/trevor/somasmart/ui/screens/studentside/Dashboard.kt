package com.trevor.somasmart.ui.screens.studentside

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FileDownload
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Dashboard(navController: NavHostController, parentNavController: NavHostController) {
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
                Text("Good morning 🔥", color = Color.Gray, fontSize = 14.sp)
                Text(
                    "Alex Johnson",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("A-Levels • Year 13 • United Kingdom", color = Color.Gray, fontSize = 12.sp)
                }
                Row(modifier = Modifier.padding(top = 8.dp)) {
                    Surface(
                        color = Color(0xFF1B2B34),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            "A-Levels",
                            color = Color(0xFF3498DB),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            fontSize = 10.sp
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        color = Color(0xFF1B3D2F),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            "📚 6 Subjects",
                            color = Color(0xFF3DDC84),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            fontSize = 10.sp
                        )
                    }
                }
            }
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(Brush.linearGradient(listOf(Color(0xFF3DDC84), Color(0xFF3498DB)))),
                contentAlignment = Alignment.Center
            ) {
                Text("A", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Search Bar
        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search any course, subject, exam...", color = Color.DarkGray) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.DarkGray) },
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
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StatItem("18", "Downloaded", Color(0xFF3DDC84))
            StatItem("6", "Subjects", Color(0xFF3498DB))
            StatItem("4", "This week", Color(0xFFF1C40F))
            StatItem("5", "Day streak", Color(0xFFE67E22))
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Continue Studying
        Text("CONTINUE STUDYING", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Mathematics Pure 1", color = Color.White, fontWeight = FontWeight.Bold)
                    Text("A-Levels • Cambridge • 2023", color = Color.Gray, fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        LinearProgressIndicator(
                            progress = { 0.72f },
                            modifier = Modifier.weight(1f).height(6.dp).clip(CircleShape),
                            color = Color(0xFF3DDC84),
                            trackColor = Color.DarkGray
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("72%", color = Color.Gray, fontSize = 12.sp)
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                IconButton(
                    onClick = { parentNavController.navigate(Routes.viewer("math_p1")) },
                    modifier = Modifier.background(Color(0xFF3DDC84).copy(alpha = 0.2f), CircleShape)
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color(0xFF3DDC84))
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Browse by Level
        Text("BROWSE BY LEVEL", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            LevelCard(
                "High School",
                "A-Levels, IB, SAT, Matric...",
                Color(0xFF3DDC84),
                Modifier.weight(1f),
                "🏫"
            )
            Spacer(modifier = Modifier.width(12.dp))
            LevelCard(
                "University",
                "BSc, BA, BEng, LLB, MBBS...",
                Color(0xFF3498DB),
                Modifier.weight(1f),
                "🎓"
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            LevelCard(
                "Professional",
                "CPA, CFA, ACCA, Bar Exam...",
                Color(0xFF9B59B6),
                Modifier.weight(1f),
                "🏛️"
            )
            Spacer(modifier = Modifier.width(12.dp))
            LevelCard(
                "Short Courses",
                "Bootcamps, Certifications...",
                Color(0xFFF1C40F),
                Modifier.weight(1f),
                "⚡"
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Recently Added
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("RECENTLY ADDED", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text("See All", color = Color(0xFF3DDC84), fontSize = 12.sp)
        }
        Spacer(modifier = Modifier.height(12.dp))
        PaperListItem("Physics A2 Paper 4", "Cambridge A-Level • 2023 • PDF", "🇬🇧", Color(0xFF3DDC84))
        Spacer(modifier = Modifier.height(8.dp))
        PaperListItem("Calculus I Final Exam", "University • MIT OpenCourse • 2022 • PDF", "🇺🇸", Color(0xFF3498DB))
        Spacer(modifier = Modifier.height(8.dp))
        PaperListItem("ACCA F3 Financial Accounting", "Professional • ACCA • PDF", "🌍", Color(0xFFE67E22))

        Spacer(modifier = Modifier.height(32.dp))

        // Popular Curriculums
        Text("POPULAR CURRICULUMS", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))
        val curriculums = listOf("A-Levels", "SAT / AP", "IB", "Matric", "CBSE", "WAEC", "KCSE", "HSC")
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (name in curriculums) {
                SuggestionChip(
                    onClick = {},
                    label = { Text(name, fontSize = 12.sp) },
                    colors = SuggestionChipDefaults.suggestionChipColors(
                        containerColor = Color(0xFF161B22),
                        labelColor = Color.LightGray
                    ),
                    border = BorderStroke(1.dp, Color.DarkGray),
                    shape = RoundedCornerShape(16.dp)
                )
            }
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
private fun StatItem(value: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text(label, color = Color.Gray, fontSize = 10.sp)
        Box(modifier = Modifier.padding(top = 4.dp).width(20.dp).height(2.dp).background(color))
    }
}

@Composable
private fun LevelCard(title: String, subtitle: String, accentColor: Color, modifier: Modifier, icon: String) {
    Card(
        modifier = modifier.height(120.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.3f))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(icon, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(subtitle, color = Color.Gray, fontSize = 10.sp, lineHeight = 14.sp)
        }
    }
}

@Composable
fun PaperListItem(title: String, subtitle: String, flag: String, accentColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .border(1.dp, accentColor.copy(alpha = 0.5f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Outlined.FileDownload, contentDescription = null, tint = accentColor, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(flag, fontSize = 12.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(subtitle, color = Color.Gray, fontSize = 11.sp)
                }
            }
            IconButton(onClick = {}) {
                Icon(Icons.Outlined.FileDownload, contentDescription = null, tint = Color.Gray)
            }
        }
    }
}
