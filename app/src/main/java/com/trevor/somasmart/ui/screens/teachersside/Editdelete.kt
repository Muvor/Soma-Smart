package com.trevor.somasmart.ui.screens.teachersside

import android.net.Uri
import android.provider.OpenableColumns
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.trevor.somasmart.navigation.Routes
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun EditDeletePaperScreen(navController: NavHostController, paperId: String?) {
    val scrollState = rememberScrollState()
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    // Mock initial data based on paperId
    // In a real app, you would fetch this from Firestore/ViewModel
    var fileName by remember { mutableStateOf("mathematics_p1_2023.pdf") }
    var fileSize by remember { mutableStateOf("3.2 MB") }
    var fileType by remember { mutableStateOf("PDF") }
    var uploadDate by remember { mutableStateOf("Jan 15, 2024") }
    var downloads by remember { mutableStateOf("342") }
    var rating by remember { mutableStateOf("4.9") }

    var paperTitle by remember { mutableStateOf("Mathematics Pure 1 — Paper 1") }
    var selectedEduLevel by remember { mutableStateOf("High School") }
    var curriculum by remember { mutableStateOf("Cambridge A-Levels") }
    var subject by remember { mutableStateOf("Mathematics") }
    var year by remember { mutableStateOf("2023") }
    var description by remember { mutableStateOf("Cambridge International AS & A Level Mathematics 9709 Pure Mathematics 1 Paper 2023") }
    var isVisible by remember { mutableStateOf(true) }

    var curriculumExpanded by remember { mutableStateOf(false) }
    var isSaving by remember { mutableStateOf(false) }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        uri?.let {
            val cursor = context.contentResolver.query(it, null, null, null, null)
            cursor?.use { c ->
                val nameIndex = c.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                val sizeIndex = c.getColumnIndex(OpenableColumns.SIZE)
                if (c.moveToFirst()) {
                    fileName = c.getString(nameIndex) ?: "Unknown"
                    val sizeBytes = c.getLong(sizeIndex)
                    fileSize = String.format(Locale.getDefault(), "%.1f MB", sizeBytes / (1024f * 1024f))
                    fileType = if (fileName.lowercase().endsWith(".xml")) "XML" else "PDF"
                    Toast.makeText(context, "File replaced", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Edit Paper ✏️", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("Update your paper details", color = Color.Gray, fontSize = 12.sp)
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
                .padding(20.dp)
        ) {
            // Current File Info Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22).copy(alpha = 0.4f)),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, Color(0xFF3DDC84).copy(alpha = 0.5f))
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
                            tint = Color(0xFF3DDC84),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(fileName, color = Color(0xFF3DDC84), fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                        Text("$fileSize • Uploaded $uploadDate", color = Color.Gray, fontSize = 11.sp)
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                            Icon(Icons.Default.ArrowDownward, null, tint = Color(0xFF3498DB), modifier = Modifier.size(12.dp))
                            Text("$downloads downloads", color = Color(0xFF3498DB), fontSize = 11.sp, modifier = Modifier.padding(start = 4.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Icon(Icons.Default.Star, null, tint = Color(0xFFF1C40F), modifier = Modifier.size(12.dp))
                            Text(rating, color = Color(0xFFF1C40F), fontSize = 11.sp, modifier = Modifier.padding(start = 4.dp))
                        }
                    }
                    OutlinedButton(
                        onClick = { filePickerLauncher.launch(arrayOf("application/pdf", "text/xml")) },
                        modifier = Modifier.height(32.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Color(0xFF3498DB)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF3498DB))
                    ) {
                        Text("Replace", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            SectionLabel("PAPER TITLE")
            UploadTextField(paperTitle, { paperTitle = it }, "Enter title")

            Spacer(modifier = Modifier.height(20.dp))

            SectionLabel("EDUCATION LEVEL")
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val levels = listOf("🧑‍🎓 High School", "🎓 University", "🏛️ Professional", "⚡ Short Course")
                levels.forEach { level ->
                    val cleanLevel = level.split(" ").last()
                    EduLevelChip(
                        text = level,
                        isSelected = selectedEduLevel.contains(cleanLevel),
                        onClick = { selectedEduLevel = level }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            SectionLabel("CURRICULUM")
            ExposedDropdownMenuBox(
                expanded = curriculumExpanded,
                onExpandedChange = { curriculumExpanded = it }
            ) {
                OutlinedTextField(
                    value = curriculum,
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth().menuAnchor(MenuAnchorType.PrimaryNotEditable),
                    leadingIcon = { Text("🇬🇧", modifier = Modifier.padding(start = 12.dp)) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = curriculumExpanded) },
                    colors = uploadTextFieldColors(),
                    shape = RoundedCornerShape(12.dp)
                )
                ExposedDropdownMenu(
                    expanded = curriculumExpanded,
                    onDismissRequest = { curriculumExpanded = false },
                    modifier = Modifier.background(Color(0xFF161B22))
                ) {
                    listOf("Cambridge A-Levels", "IB Diploma", "SAT / AP", "KCSE").forEach { item ->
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

            SectionLabel("DESCRIPTION")
            UploadTextField(description, { description = it }, "Description", singleLine = false, modifier = Modifier.height(120.dp))

            Spacer(modifier = Modifier.height(24.dp))

            // Visibility Switch
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF161B22).copy(alpha = 0.4f)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Paper Visibility", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("Visible to all students globally", color = Color.Gray, fontSize = 11.sp)
                    }
                    Switch(
                        checked = isVisible,
                        onCheckedChange = { isVisible = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = Color(0xFF3DDC84),
                            uncheckedThumbColor = Color.Gray,
                            uncheckedTrackColor = Color.DarkGray
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {
                        scope.launch {
                            isSaving = true
                            delay(1500)
                            isSaving = false
                            Toast.makeText(context, "Changes saved!", Toast.LENGTH_SHORT).show()
                            navController.popBackStack()
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Brush.horizontalGradient(listOf(Color(0xFF3DDC84), Color(0xFF3498DB)))),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    enabled = !isSaving
                ) {
                    if (isSaving) {
                        CircularProgressIndicator(color = Color.Black, modifier = Modifier.size(20.dp))
                    } else {
                        Text("Save Changes ✓", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }

                OutlinedButton(
                    onClick = { navController.navigate(Routes.viewer(paperId ?: "1")) },
                    modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color(0xFF3498DB)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF3498DB))
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Preview", fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.Default.Visibility, null, modifier = Modifier.size(18.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Danger Zone
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE74C3C).copy(alpha = 0.05f)),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, Color(0xFFE74C3C).copy(alpha = 0.2f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Warning, null, tint = Color(0xFFF1C40F), modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("DANGER ZONE", color = Color(0xFFF1C40F), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        "Deleting this paper is permanent. All $downloads student downloads will lose access.",
                        color = Color.Gray,
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    OutlinedButton(
                        onClick = {
                            // Show confirmation dialog logic here
                            Toast.makeText(context, "Paper deleted", Toast.LENGTH_SHORT).show()
                            navController.popBackStack()
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, Color(0xFFE74C3C)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFE74C3C))
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Delete, null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Delete This Paper", fontWeight = FontWeight.Bold)
                        }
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
        fontSize = 11.sp,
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
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
