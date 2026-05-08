package com.trevor.somasmart.ui.screens.teachersside

import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun UploadPaperScreen(navController: NavHostController) {
    val scrollState = rememberScrollState()
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    // Form States
    var selectedFileUri by remember { mutableStateOf<Uri?>(null) }
    var fileName by remember { mutableStateOf("") }
    var fileSize by remember { mutableStateOf("") }
    var fileType by remember { mutableStateOf("") } // Recognized: PDF or XML
    var paperTitle by remember { mutableStateOf("") }
    var selectedEduLevel by remember { mutableStateOf("High School") }
    var curriculum by remember { mutableStateOf("Cambridge A-Levels") }
    var subject by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var country by remember { mutableStateOf("United Kingdom") }
    var description by remember { mutableStateOf("") }
    
    var isUploading by remember { mutableStateOf(false) }
    var uploadSuccess by remember { mutableStateOf(false) }

    // Dropdown States
    var curriculumExpanded by remember { mutableStateOf(false) }
    var countryExpanded by remember { mutableStateOf(false) }

    // File Picker Launcher - Auto recognizes PDF or XML
    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        uri?.let {
            selectedFileUri = it
            val cursor = context.contentResolver.query(it, null, null, null, null)
            cursor?.use { c ->
                val nameIndex = c.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                val sizeIndex = c.getColumnIndex(OpenableColumns.SIZE)
                if (c.moveToFirst()) {
                    val originalName = c.getString(nameIndex) ?: "Unknown"
                    fileName = originalName
                    val sizeBytes = c.getLong(sizeIndex)
                    fileSize = String.format(Locale.getDefault(), "%.1f MB", sizeBytes / (1024f * 1024f))
                    
                    // Automatic Recognition logic
                    fileType = when {
                        originalName.lowercase().endsWith(".xml") -> "XML"
                        originalName.lowercase().endsWith(".pdf") -> "PDF"
                        else -> "File"
                    }
                }
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Upload Paper", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("📤", fontSize = 18.sp)
                        }
                        Text("Share knowledge with the world 🌍", color = Color.Gray, fontSize = 12.sp)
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
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            // Dash Border Drop Zone
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .drawBehind {
                        val stroke = Stroke(
                            width = 2.dp.toPx(),
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(15f, 15f), 0f)
                        )
                        drawRoundRect(
                            brush = Brush.linearGradient(listOf(Color(0xFF3DDC84), Color(0xFF3498DB))),
                            style = stroke,
                            cornerRadius = CornerRadius(16.dp.toPx())
                        )
                    }
                    .clickable { 
                        filePickerLauncher.launch(arrayOf("application/pdf", "text/xml", "application/xml")) 
                    },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .background(Color(0xFF3DDC84).copy(alpha = 0.1f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.FileUpload, contentDescription = null, tint = Color(0xFF3DDC84), modifier = Modifier.size(30.dp))
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Text("Tap to select file", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("PDF or XML • Max 50MB", color = Color.Gray, fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        FileTypeChip("PDF", fileType == "PDF")
                        FileTypeChip("XML", fileType == "XML")
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // File Ready Preview Card (Matching the exact look)
            AnimatedVisibility(visible = selectedFileUri != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22).copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, Color(0xFF3DDC84).copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(Color.DarkGray.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (fileType == "PDF") Icons.Default.Description else Icons.Default.Code,
                                contentDescription = null,
                                tint = Color.Gray,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = fileName,
                                color = Color(0xFF3DDC84),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                            Text(
                                text = "$fileSize • $fileType",
                                color = Color.Gray,
                                fontSize = 12.sp
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            LinearProgressIndicator(
                                progress = { 1f },
                                modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                                color = Color(0xFF3DDC84),
                                trackColor = Color.DarkGray.copy(alpha = 0.5f)
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text("✓ Ready", color = Color(0xFF3DDC84), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Form Inputs
            SectionLabel("PAPER TITLE")
            UploadTextField(paperTitle, { paperTitle = it }, "Mathematics Pure 1 — Paper 1")

            Spacer(modifier = Modifier.height(20.dp))

            SectionLabel("EDUCATION LEVEL")
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val levels = listOf("🧑‍🎓 High School", "🎓 University", "🏛️ Professional", "⚡ Short Course")
                for (level in levels) {
                    val cleanLevel = level.split(" ").last()
                    EduLevelChip(
                        text = level,
                        isSelected = selectedEduLevel.contains(cleanLevel),
                        onClick = { selectedEduLevel = level }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            SectionLabel("CURRICULUM / EXAM BOARD")
            ExposedDropdownMenuBox(
                expanded = curriculumExpanded,
                onExpandedChange = { curriculumExpanded = it }
            ) {
                OutlinedTextField(
                    value = curriculum,
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth().menuAnchor(MenuAnchorType.PrimaryNotEditable),
                    leadingIcon = { Text("🌍", modifier = Modifier.padding(start = 12.dp), fontSize = 18.sp) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = curriculumExpanded) },
                    colors = uploadTextFieldColors(),
                    shape = RoundedCornerShape(12.dp)
                )
                ExposedDropdownMenu(
                    expanded = curriculumExpanded,
                    onDismissRequest = { curriculumExpanded = false },
                    modifier = Modifier.background(Color(0xFF161B22)).border(1.dp, Color.DarkGray, RoundedCornerShape(8.dp))
                ) {
                    val curriculums = listOf(
                        "Cambridge A-Levels", "Cambridge IGCSE", "IB Diploma", "SAT / AP", 
                        "Matric (South Africa)", "WAEC (West Africa)", "KCSE (Kenya)", 
                        "ZIMSEC (Zimbabwe)", "CBSE (India)", "ICSE (India)", "AQA", "Edexcel", "OCR"
                    )
                    curriculums.forEach { item ->
                        DropdownMenuItem(
                            text = { Text(item, color = Color.White) },
                            onClick = {
                                curriculum = item
                                curriculumExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    SectionLabel("SUBJECT")
                    UploadTextField(subject, { subject = it }, "Mathematics")
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(0.6f)) {
                    SectionLabel("YEAR")
                    UploadTextField(year, { year = it }, "2023")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            SectionLabel("COUNTRY / REGION")
            ExposedDropdownMenuBox(
                expanded = countryExpanded,
                onExpandedChange = { countryExpanded = it }
            ) {
                OutlinedTextField(
                    value = country,
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth().menuAnchor(MenuAnchorType.PrimaryNotEditable),
                    leadingIcon = { Text("📍", modifier = Modifier.padding(start = 12.dp), fontSize = 18.sp) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = countryExpanded) },
                    colors = uploadTextFieldColors(),
                    shape = RoundedCornerShape(12.dp)
                )
                ExposedDropdownMenu(
                    expanded = countryExpanded,
                    onDismissRequest = { countryExpanded = false },
                    modifier = Modifier.background(Color(0xFF161B22)).border(1.dp, Color.DarkGray, RoundedCornerShape(8.dp))
                ) {
                    val countries = Locale.getISOCountries().map { Locale("", it).displayCountry }.sorted()
                    countries.forEach { item ->
                        DropdownMenuItem(
                            text = { Text(item, color = Color.White) },
                            onClick = {
                                country = item
                                countryExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            SectionLabel("DESCRIPTION (OPTIONAL)")
            UploadTextField(
                value = description,
                onValueChange = { description = it },
                placeholder = "Add a description...",
                singleLine = false,
                modifier = Modifier.height(120.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Upload Button with Success State
            val gradient = Brush.horizontalGradient(listOf(Color(0xFF3DDC84), Color(0xFF3498DB)))
            
            Button(
                onClick = {
                    if (selectedFileUri != null && paperTitle.isNotEmpty()) {
                        scope.launch {
                            isUploading = true
                            delay(2500) // Simulate upload
                            isUploading = false
                            uploadSuccess = true
                            delay(2000)
                            uploadSuccess = false
                            navController.popBackStack()
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(gradient),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues(),
                enabled = !isUploading
            ) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    if (isUploading) {
                        CircularProgressIndicator(color = Color.Black, modifier = Modifier.size(24.dp), strokeWidth = 3.dp)
                    } else if (uploadSuccess) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color.Black, modifier = Modifier.size(24.dp))
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Upload Successful!", color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Text("Upload Paper 🚀", color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        color = Color.Gray,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
private fun UploadTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    singleLine: Boolean = true,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text(placeholder, color = Color.DarkGray, fontSize = 14.sp) },
        colors = uploadTextFieldColors(),
        shape = RoundedCornerShape(12.dp),
        singleLine = singleLine,
        textStyle = TextStyle(color = Color.White, fontSize = 15.sp)
    )
}

@Composable
private fun uploadTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = Color(0xFF161B22).copy(alpha = 0.7f),
    unfocusedContainerColor = Color(0xFF161B22).copy(alpha = 0.7f),
    focusedBorderColor = Color(0xFF3DDC84),
    unfocusedBorderColor = Color.Transparent,
    cursorColor = Color(0xFF3DDC84)
)

@Composable
private fun FileTypeChip(text: String, isSelected: Boolean) {
    Surface(
        color = if (isSelected) Color(0xFF1B3D2F) else Color.Transparent,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, if (isSelected) Color(0xFF3DDC84) else Color.Gray.copy(alpha = 0.4f))
    ) {
        Text(
            text = text,
            color = if (isSelected) Color(0xFF3DDC84) else Color.Gray,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp),
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun EduLevelChip(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        color = if (isSelected) Color(0xFF1B3D2F) else Color(0xFF161B22),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, if (isSelected) Color(0xFF3DDC84) else Color.Transparent)
    ) {
        Text(
            text = text,
            color = if (isSelected) Color(0xFF3DDC84) else Color.Gray,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
