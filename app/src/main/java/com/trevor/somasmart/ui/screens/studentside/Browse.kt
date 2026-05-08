package com.trevor.somasmart.ui.screens.studentside

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.FileDownload
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.trevor.somasmart.navigation.Routes

data class BrowsePaper(
    val id: String,
    val title: String,
    val subtitle: String,
    val examBoard: String,
    val year: String,
    val format: String,
    val size: String,
    val countryTag: String,
    val countryFlag: String?,
    val level: String,
    val accentColor: Color
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BrowsePapers(navController: NavHostController, parentNavController: NavHostController) {
    val scrollState = rememberScrollState()
    var searchQuery by remember { mutableStateOf("") }
    var selectedLevel by remember { mutableStateOf("All") }
    var selectedCurriculum by remember { mutableStateOf("A-Levels") }

    val mockPapers = listOf(
        BrowsePaper("1", "Mathematics Pure 1", "Cambridge A-Level", "Cambridge", "2023", "PDF", "3.2MB", "UK", "🇬🇧", "A-Level", Color(0xFF3DDC84)),
        BrowsePaper("2", "ACCA F3 Financial Accounting", "Professional", "ACCA Global", "2023", "PDF", "4.1MB", "Global", "🌍", "Professional", Color(0xFFE67E22)),
        BrowsePaper("3", "Organic Chemistry Final", "University", "MIT", "2022", "PDF", "2.8MB", "US", "🇺🇸", "University", Color(0xFF3498DB)),
        BrowsePaper("4", "Python for Data Science", "Short Course", "Coursera", "2023", "PDF", "1.5MB", "Global", "🌍", "Short Course", Color(0xFF9B59B6))
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Browse Papers", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("🌍", fontSize = 18.sp)
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier
                            .padding(8.dp)
                            .size(40.dp)
                            .border(1.dp, Color.Gray.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBackIos, contentDescription = "Back", tint = Color(0xFF3DDC84), modifier = Modifier.size(16.dp))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF0D1117))
            )
        },
        containerColor = Color(0xFF0D1117)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search any subject, curriculum, year...", color = Color.DarkGray, fontSize = 14.sp) },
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

            // Level Filter
            Text("LEVEL", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val levels = listOf("All", "🧑‍🎓 High School", "🎓 University", "🏛️ Professional", "⚡ Short Course")
                for (level in levels) {
                    val cleanLevel = if (level == "All") "All" else level.split(" ").last()
                    LevelChip(
                        text = level,
                        isSelected = selectedLevel.contains(cleanLevel),
                        onClick = { selectedLevel = level }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Curriculum Filter
            Text("CURRICULUM", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val curriculums = listOf("🇬🇧 A-Levels", "🇺🇸 SAT/AP", "🌍 IB", "🇿🇦 Matric", "🇮🇳 CBSE", "🇳🇬 WAEC")
                for (curr in curriculums) {
                    val cleanCurr = curr.split(" ").last()
                    CurriculumChip(
                        text = curr,
                        isSelected = selectedCurriculum.contains(cleanCurr),
                        onClick = { selectedCurriculum = curr }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("1,240+ papers available worldwide", color = Color.Gray, fontSize = 12.sp)

            Spacer(modifier = Modifier.height(16.dp))

            // Papers List
            mockPapers.forEach { paper ->
                BrowsePaperCard(paper) {
                    parentNavController.navigate(Routes.viewer(paper.id))
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
private fun LevelChip(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        color = if (isSelected) Color(0xFF1B3D2F) else Color(0xFF161B22),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, if (isSelected) Color(0xFF3DDC84) else Color.Transparent)
    ) {
        Text(
            text = text,
            color = if (isSelected) Color(0xFF3DDC84) else Color.Gray,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun CurriculumChip(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        color = if (isSelected) Color(0xFF1B2B34) else Color(0xFF161B22),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, if (isSelected) Color(0xFF3498DB) else Color.Gray.copy(alpha = 0.2f))
    ) {
        Text(
            text = text,
            color = if (isSelected) Color(0xFF3498DB) else Color.LightGray,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun BrowsePaperCard(paper: BrowsePaper, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color.Gray.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon Box
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .border(1.dp, paper.accentColor.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Description,
                    contentDescription = null,
                    tint = paper.accentColor,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = paper.title,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
                Text(
                    text = "${paper.examBoard} • ${paper.year} • ${paper.format} • ${paper.size}",
                    color = Color.Gray,
                    fontSize = 11.sp
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    // Country Tag
                    MiniTag(
                        text = "${paper.countryFlag ?: ""} ${paper.countryTag}",
                        contentColor = Color(0xFF3498DB),
                        containerColor = Color(0xFF1B2B34)
                    )
                    // Level Tag
                    MiniTag(
                        text = paper.level,
                        contentColor = Color(0xFF3DDC84),
                        containerColor = Color(0xFF1B3D2F)
                    )
                    // Year Tag
                    MiniTag(
                        text = paper.year,
                        contentColor = Color.Gray,
                        containerColor = Color.DarkGray.copy(alpha = 0.3f)
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Download Button
            IconButton(
                onClick = { /* Handle Download */ },
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFF3DDC84), RoundedCornerShape(10.dp))
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowDownward,
                    contentDescription = "Download",
                    tint = Color.Black,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun MiniTag(text: String, contentColor: Color, containerColor: Color) {
    Surface(
        color = containerColor,
        shape = RoundedCornerShape(4.dp)
    ) {
        Text(
            text = text,
            color = contentColor,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
