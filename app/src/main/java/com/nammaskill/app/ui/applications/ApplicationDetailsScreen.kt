package com.nammaskill.app.ui.applications

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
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
import androidx.hilt.navigation.compose.hiltViewModel
import com.nammaskill.app.data.remote.dto.ApplicationDto
import com.nammaskill.app.data.remote.dto.TimelineStepDto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApplicationDetailsScreen(
    applicationId: Int,
    onNavigateBack: () -> Unit,
    onViewCourseDetails: (Int) -> Unit,
    viewModel: ApplicationViewModel = hiltViewModel()
) {
    val state by viewModel.detailsState.collectAsState()

    LaunchedEffect(applicationId) {
        viewModel.loadApplicationDetails(applicationId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Application Details", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            when (val currentState = state) {
                is ApplicationDetailsState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is ApplicationDetailsState.Success -> {
                    ApplicationDetailsContent(currentState.application, onViewCourseDetails)
                }
                is ApplicationDetailsState.Error -> {
                    Text(currentState.message, modifier = Modifier.align(Alignment.Center), color = Color.Red)
                }
            }
        }
    }
}

@Composable
fun ApplicationDetailsContent(application: ApplicationDto, onViewCourseDetails: (Int) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            ApplicationHeader(application)
        }

        item {
            SectionTitle("Application Timeline")
            ProgressTimeline(application.status)
        }

        item {
            SectionTitle("Training Details")
            TrainingDetailsCard(application)
        }

        item {
            SectionTitle("Submitted Documents")
            DocumentsList(application.submittedDocuments)
        }

        item {
            SectionTitle("Actions")
            ActionButtons(
                status = application.status,
                onViewCourse = { onViewCourseDetails(application.id) }
            )
        }
        
        item { Spacer(Modifier.height(40.dp)) }
    }
}

@Composable
fun ApplicationHeader(application: ApplicationDto) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FB))
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(application.courseTitle, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text("ID: ${application.applicationId}", color = Color(0xFF15388D), fontWeight = FontWeight.Medium)
                }
                StatusBadge(application.status)
            }
            Spacer(Modifier.height(12.dp))
            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
            Spacer(Modifier.height(12.dp))
            DetailRow(Icons.Default.LocationOn, "Center", application.skillCenter)
            DetailRow(Icons.Default.CalendarToday, "Applied On", application.appliedDate)
        }
    }
}

@Composable
fun DetailRow(icon: ImageVector, label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
        Icon(icon, null, tint = Color.Gray, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(8.dp))
        Text("$label: ", fontSize = 13.sp, color = Color.Gray)
        Text(value, fontSize = 13.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun ProgressTimeline(currentStatus: String) {
    val steps = listOf("Applied", "Verification", "Approved", "Training Started", "Completed")
    val currentIndex = when (currentStatus.lowercase()) {
        "pending" -> 0
        "under review" -> 1
        "approved" -> 2
        "training started" -> 3
        "completed" -> 4
        else -> 0
    }

    Column(modifier = Modifier.padding(start = 8.dp)) {
        steps.forEachIndexed { index, step ->
            TimelineItem(
                title = step,
                isCompleted = index <= currentIndex,
                isLast = index == steps.size - 1
            )
        }
    }
}

@Composable
fun TimelineItem(title: String, isCompleted: Boolean, isLast: Boolean) {
    Row(modifier = Modifier.height(IntrinsicSize.Min)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(if (isCompleted) Color(0xFF4CAF50) else Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                if (isCompleted) Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(12.dp))
            }
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .fillMaxHeight()
                        .background(if (isCompleted) Color(0xFF4CAF50) else Color.LightGray)
                )
            }
        }
        Spacer(Modifier.width(16.dp))
        Text(
            text = title,
            modifier = Modifier.padding(bottom = 24.dp),
            fontSize = 14.sp,
            fontWeight = if (isCompleted) FontWeight.Bold else FontWeight.Normal,
            color = if (isCompleted) Color.Black else Color.Gray
        )
    }
}

@Composable
fun TrainingDetailsCard(application: ApplicationDto) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
    ) {
        Column(Modifier.padding(16.dp)) {
            DetailItem(Icons.Default.Schedule, "Batch Start", application.batchStartDate ?: "TBA")
            DetailItem(Icons.Default.Map, "Location", application.centerAddress ?: "Main Road, Belagavi")
            DetailItem(Icons.Default.Phone, "Contact", application.contactNumber ?: "+91 9876543210")
            
            if (application.status.lowercase() == "training started" || application.status.lowercase() == "completed") {
                Spacer(Modifier.height(16.dp))
                Text("Attendance Progress", fontSize = 12.sp, color = Color.Gray)
                LinearProgressIndicator(
                    progress = application.attendanceProgress,
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                    color = Color(0xFF15388D),
                    trackColor = Color.LightGray.copy(alpha = 0.3f)
                )
                Text("${(application.attendanceProgress * 100).toInt()}%", modifier = Modifier.align(Alignment.End), fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun DetailItem(icon: ImageVector, label: String, value: String) {
    Row(Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = Color(0xFF15388D), modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(12.dp))
        Column {
            Text(label, fontSize = 11.sp, color = Color.Gray)
            Text(value, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun DocumentsList(docs: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        docs.forEach { doc ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Description, null, tint = Color.Gray, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(12.dp))
                Text(doc, fontSize = 14.sp)
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF4CAF50), modifier = Modifier.size(16.dp))
            }
        }
    }
}

@Composable
fun ActionButtons(status: String, onViewCourse: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(
            onClick = onViewCourse,
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF15388D))
        ) {
            Text("View Course Details")
        }
        
        OutlinedButton(
            onClick = { },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Default.FileDownload, null)
            Spacer(Modifier.width(8.dp))
            Text("Download Acknowledgment PDF")
        }

        if (status.lowercase() == "pending") {
            TextButton(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cancel Application", color = Color.Red)
            }
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )
}
