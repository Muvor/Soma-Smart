package com.trevor.somasmart.ui.screens.studentside

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.trevor.somasmart.navigation.Routes

data class BookData(
    val id: String,
    val title: String,
    val color: Color,
    val flag: String? = null
)

@Composable
fun MyBookshelf(navController: NavHostController, parentNavController: NavHostController) {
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
                Text(
                    text = "My Bookshelf 📚",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Your downloaded papers from around the world 🌍",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
            Surface(
                color = Color(0xFF161B22),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "18 Papers",
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Cambridge Shelf
        ShelfSection(
            title = "🇬🇧 CAMBRIDGE A-LEVELS",
            books = listOf(
                BookData("math_p1", "Maths P1", Color(0xFF3DDC84), "🇬🇧"),
                BookData("phys_p2", "Physics P2", Color(0xFF3498DB), null),
                BookData("chem_p1", "Chem P1", Color(0xFFE74C3C), null),
                BookData("bio_p3", "Bio P3", Color(0xFF9B59B6), null),
                BookData("math_p3", "Maths P3", Color(0xFF2ECC71), null)
            ),
            onBookClick = { id -> parentNavController.navigate(Routes.viewer(id)) }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // University Shelf
        ShelfSection(
            title = "🎓 UNIVERSITY COURSES",
            books = listOf(
                BookData("calc_1", "Calculus I", Color(0xFFF1C40F), "🇺🇸"),
                BookData("ds_1", "Data Sci", Color(0xFF3498DB), null),
                BookData("org_chem", "Org Chem", Color(0xFFE67E22), "🇮🇳"),
                BookData("law_101", "Law 101", Color(0xFF9B59B6), "🇬🇧")
            ),
            onBookClick = { id -> parentNavController.navigate(Routes.viewer(id)) }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Professional Shelf
        ShelfSection(
            title = "🏛️ PROFESSIONAL & SHORT COURSES",
            books = listOf(
                BookData("acca_f3", "ACCA F3", Color(0xFFE67E22), "🌍"),
                BookData("python", "Python", Color(0xFF9B59B6), null),
                BookData("cfa_l1", "CFA L1", Color(0xFF3498DB), "🌍"),
                BookData("aws_cloud", "AWS Cloud", Color(0xFF2ECC71), null)
            ),
            onBookClick = { id -> parentNavController.navigate(Routes.viewer(id)) }
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Storage Usage Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22)),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, Color.Gray.copy(alpha = 0.1f))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Storage used", color = Color.Gray, fontSize = 14.sp)
                    Text(
                        "38.4 MB / 500 MB",
                        color = Color(0xFF3DDC84),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                LinearProgressIndicator(
                    progress = { 0.076f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = Color(0xFF3DDC84),
                    trackColor = Color.DarkGray.copy(alpha = 0.5f)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Papers from 🇬🇧 🇺🇸 🇮🇳 🌍 and more",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
fun ShelfSection(title: String, books: List<BookData>, onBookClick: (String) -> Unit) {
    Column {
        Text(
            text = title,
            color = Color(0xFFF39C12).copy(alpha = 0.8f),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(12.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF161B22), Color(0xFF0D1117))
                    ),
                    RoundedCornerShape(12.dp)
                )
                .border(1.dp, Color(0xFFF39C12).copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                .padding(bottom = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                books.forEach { book ->
                    BookItem(book, onBookClick)
                }
            }
            // Shelf floor
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFFF39C12).copy(alpha = 0.6f), Color(0xFFE67E22).copy(alpha = 0.4f))
                        )
                    )
            )
        }
    }
}

@Composable
fun BookItem(book: BookData, onBookClick: (String) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(42.dp)
            .clickable { onBookClick(book.id) }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(95.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(book.color, book.color.copy(alpha = 0.7f))
                    ),
                    RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp)
                )
                .padding(4.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = book.title,
                color = Color.White,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.graphicsLayer(rotationZ = -90f),
                maxLines = 1
            )
            
            if (book.flag != null) {
                Text(
                    text = book.flag,
                    fontSize = 10.sp,
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 4.dp)
                )
            }
        }
    }
}
