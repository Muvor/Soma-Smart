package com.trevor.somasmart.ui.screens.teachersside

import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.trevor.somasmart.navigation.Routes

data class Paper(
    val id: String,
    val title: String,
    val level: String,
    val country: String,
    val countryFlag: String,
    val year: String,
    val format: String,
    val downloads: String,
    val rating: String,
    val countriesReached: Int,
    val isLive: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyPapersScreen(navController: NavHostController) {
    val scrollState = rememberScrollState()
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All (24)") }
    val context = LocalContext.current

    val papers = listOf(
        Paper("1", "Mathematics Pure 1", "Cambridge A-Level", "UK", "🇬🇧", "2023", "PDF", "342", "4.9", 18, true),
        Paper("2", "Statistics Paper 2", "Cambridge A-Level", "UK", "🇬🇧", "2022", "PDF", "218", "4.7", 11, true),
        Paper("3", "Mechanics Paper 1", "Cambridge A-Level", "UK", "🇬🇧", "2024", "PDF", "0", "0.0", 0, false),
        Paper("4", "Further Maths P3", "Cambridge A-Level", "UK", "🇬🇧", "2023", "XML", "156", "4.6", 9, true)
    )

    val filteredPapers = papers.filter {
        (searchQuery.isEmpty() || it.title.contains(searchQuery, ignoreCase = true)) &&
        (selectedFilter == "All (24)" || (selectedFilter == "Published" && it.isLive) || (selectedFilter == "Draft" && !it.isLive))
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("My Papers", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("📋", fontSize = 18.sp)
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier
                            .padding(start = 16.dp)
                            .size(40.dp)
                            .border(1.dp, Color.Gray.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBackIos,
                            contentDescription = "Back",
                            tint = Color(0xFF3DDC84),
                            modifier = Modifier.size(16.dp).padding(start = 4.dp)
                        )
                    }
                },
                actions = {
                    Button(
                        onClick = { navController.navigate(Routes.UPLOAD) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .height(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Brush.horizontalGradient(listOf(Color(0xFF3DDC84), Color(0xFF3498DB))))
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                            Text("Upload", color = Color.Black, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF0D1117))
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

            // Stats Summary Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SmallStatCard("24", "Total Papers", Color(0xFF3498DB), Modifier.weight(1f))
                SmallStatCard("1.4k", "Total Downloads", Color(0xFF3DDC84), Modifier.weight(1f))
                SmallStatCard("22", "Published", Color(0xFFF1C40F), Modifier.weight(1f))
                SmallStatCard("2", "Draft", Color(0xFFE74C3C), Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Filter Chips
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val filters = listOf("All (24)", "Published", "Draft", "Most Downloaded")
                filters.forEach { filter ->
                    val isSelected = selectedFilter == filter
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedFilter = filter },
                        label = { Text(filter, fontSize = 12.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = Color.Transparent,
                            labelColor = Color.Gray,
                            selectedContainerColor = Color(0xFF1B2B34),
                            selectedLabelColor = Color(0xFF3498DB)
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = Color.Gray.copy(alpha = 0.3f),
                            selectedBorderColor = Color(0xFF3498DB),
                            borderWidth = 1.dp
                        ),
                        shape = RoundedCornerShape(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Papers List
            filteredPapers.forEach { paper ->
                PaperManageCard(paper) { action ->
                    Toast.makeText(context, action, Toast.LENGTH_SHORT).show()
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
private fun SmallStatCard(value: String, label: String, color: Color, modifier: Modifier) {
    Card(
        modifier = modifier.height(70.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, color.copy(alpha = 0.2f))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(value, color = color, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text(label, color = Color.Gray, fontSize = 9.sp, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        }
    }
}

@Composable
private fun PaperManageCard(paper: Paper, onAction: (String) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, Color.Gray.copy(alpha = 0.1f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Icon
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .border(1.dp, if(paper.isLive) Color(0xFF3DDC84).copy(alpha = 0.4f) else Color(0xFFF1C40F).copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if(paper.format == "PDF") Icons.Default.Description else Icons.Default.Code,
                        contentDescription = null,
                        tint = if(paper.isLive) Color(0xFF3DDC84) else Color(0xFFF1C40F),
                        modifier = Modifier.size(24.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(paper.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        StatusBadge(paper.isLive)
                    }
                    Text(
                        "${paper.level} • ${paper.countryFlag} ${paper.country} • ${paper.year} • ${paper.format}",
                        color = Color.Gray,
                        fontSize = 11.sp
                    )
                    if (paper.isLive) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            StatMiniItem(Icons.Default.ArrowDownward, paper.downloads, Color(0xFF3498DB))
                            StatMiniItem(Icons.Default.Star, paper.rating, Color(0xFFF1C40F))
                            StatMiniItem(Icons.Default.Public, "${paper.countriesReached} countries", Color.Gray)
                        }
                    } else {
                        Text("Not published yet", color = Color(0xFFF1C40F).copy(alpha = 0.7f), fontSize = 11.sp, modifier = Modifier.padding(top = 4.dp))
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ActionButton(Icons.Outlined.Edit, "Edit", Color(0xFF3498DB), Modifier.weight(1f)) {
                    onAction("Edit clicked for ${paper.title}")
                }
                if (paper.isLive) {
                    ActionButton(Icons.Outlined.Visibility, "View", Color(0xFF3DDC84), Modifier.weight(1f)) {
                        onAction("View clicked for ${paper.title}")
                    }
                } else {
                    ActionButton(Icons.Default.RocketLaunch, "Publish", Color(0xFF3DDC84), Modifier.weight(1f)) {
                        onAction("Publishing ${paper.title}...")
                    }
                }
                ActionButton(Icons.Outlined.Delete, "Delete", Color(0xFFE74C3C), Modifier.weight(1f)) {
                    onAction("Delete requested for ${paper.title}")
                }
            }
        }
    }
}

@Composable
private fun StatusBadge(isLive: Boolean) {
    Surface(
        color = if (isLive) Color(0xFF1B3D2F) else Color(0xFF3D2C1B),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        ) {
            Text(
                if (isLive) "Live" else "Draft",
                color = if (isLive) Color(0xFF3DDC84) else Color(0xFFF1C40F),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
            if (isLive) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color(0xFF3DDC84), modifier = Modifier.size(10.dp).padding(start = 2.dp))
            } else {
                Text(" %", color = Color(0xFFF1C40F), fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun StatMiniItem(icon: ImageVector, text: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(12.dp))
        Text(text, color = color, fontSize = 10.sp, modifier = Modifier.padding(start = 4.dp))
    }
}

@Composable
private fun ActionButton(icon: ImageVector, text: String, color: Color, modifier: Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(36.dp),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, color.copy(alpha = 0.4f)),
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = color)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(14.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text(text, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}
