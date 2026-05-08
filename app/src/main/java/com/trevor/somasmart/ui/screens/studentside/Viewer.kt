package com.trevor.somasmart.ui.screens.studentside

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun PaperViewer(navController: NavHostController, paperId: String?) {
    var currentPage by remember { mutableIntStateOf(4) }
    val totalPages = 14

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D1117))
            .padding(16.dp)
    ) {
        // Toolbar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF161B22))
                    .border(1.dp, Color(0xFF3DDC84).copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                    .clickable { navController.popBackStack() },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFF3DDC84))
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Mathematics Pure 1",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Cambridge A-Level 🇬🇧 • Page $currentPage of $totalPages",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
            
            Row {
                IconButton(onClick = {}) {
                    Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray)
                }
                IconButton(onClick = {}) {
                    Icon(Icons.Default.GridView, contentDescription = null, tint = Color.Gray)
                }
                IconButton(onClick = {}) {
                    Icon(Icons.Default.Fullscreen, contentDescription = null, tint = Color.Gray)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Progress bar
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Page $currentPage of $totalPages", color = Color.Gray, fontSize = 11.sp)
                Text("${(currentPage * 100) / totalPages}%", color = Color.Gray, fontSize = 11.sp)
            }
            Spacer(modifier = Modifier.height(4.dp))
            LinearProgressIndicator(
                progress = { currentPage.toFloat() / totalPages.toFloat() },
                modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                color = Color(0xFF3DDC84),
                trackColor = Color.DarkGray
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Paper Content Area
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, Color.DarkGray)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    "CAMBRIDGE INTERNATIONAL AS & A LEVEL",
                    color = Color.Gray,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    "2023",
                    color = Color(0xFF3498DB),
                    fontSize = 12.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.End
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    "MATHEMATICS 9709",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    "Pure Mathematics 1 • Paper 1 • 1h 50min",
                    color = Color.Gray,
                    fontSize = 12.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))
                
                Text("Instructions", color = Color(0xFF3498DB), fontSize = 12.sp)
                repeat(3) {
                    Box(modifier = Modifier.padding(top = 4.dp).fillMaxWidth().height(8.dp).background(Color.DarkGray.copy(alpha = 0.3f), CircleShape))
                }

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    "1. The function f is defined by f(x) = 3x² - 12x + 7",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    "(a) Express f(x) in the form a(x + b)² + c, where a, b and c are constants.",
                    color = Color.Gray,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF0F2D24), RoundedCornerShape(12.dp))
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "f(x) = 3(x - 2)² - 5",
                        color = Color(0xFF3DDC84),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                Text("[3 marks]", color = Color.Gray, fontSize = 11.sp, modifier = Modifier.padding(top = 8.dp))

                Spacer(modifier = Modifier.height(16.dp))
                repeat(2) {
                    Box(modifier = Modifier.padding(top = 4.dp).fillMaxWidth().height(8.dp).background(Color.DarkGray.copy(alpha = 0.3f), CircleShape))
                }
                Text("[2 marks]", color = Color.Gray, fontSize = 11.sp, modifier = Modifier.padding(top = 8.dp))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Navigation buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { if (currentPage > 1) currentPage-- },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF161B22)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.width(100.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Prev", fontSize = 12.sp)
            }
            
            Text("$currentPage / $totalPages", color = Color.White, fontWeight = FontWeight.Bold)
            
            Button(
                onClick = { if (currentPage < totalPages) currentPage++ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3498DB)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.width(100.dp)
            ) {
                Text("Next", color = Color.Black, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Black)
            }
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}
