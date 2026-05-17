package com.nammaskill.app.ui.course_details

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.nammaskill.app.data.remote.dto.CourseDetailsDto
import com.nammaskill.app.data.remote.dto.CourseDto
import com.nammaskill.app.data.remote.dto.ReviewDto
import com.nammaskill.app.ui.interest.InterestConfirmationDialog
import com.nammaskill.app.ui.interest.InterestState
import com.nammaskill.app.ui.interest.SuccessDialog
import com.nammaskill.app.ui.interest.InterestViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CourseDetailsScreen(
    courseId: Int,
    onNavigateBack: () -> Unit,
    onApplyClick: () -> Unit,
    viewModel: CourseDetailsViewModel = hiltViewModel(),
    interestViewModel: InterestViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val interestState by interestViewModel.state.collectAsState()
    var showInterestDialog by remember { mutableStateOf(false) }

    LaunchedEffect(courseId) {
        viewModel.loadCourseDetails(courseId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack,
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = Color.White.copy(alpha = 0.8f)
                        ),
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.Black)
                    }
                },
                actions = {
                    IconButton(
                        onClick = { },
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = Color.White.copy(alpha = 0.8f)
                        )
                    ) {
                        Icon(Icons.Outlined.BookmarkBorder, "Save", tint = Color.Black)
                    }
                    IconButton(
                        onClick = { },
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = Color.White.copy(alpha = 0.8f)
                        ),
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Icon(Icons.Outlined.Share, "Share", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        bottomBar = {
            if (state is CourseDetailsState.Success) {
                StickyBottomBar(
                    onApplyClick = onApplyClick,
                    onInterestClick = { showInterestDialog = true }
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = padding.calculateBottomPadding())
        ) {
            when (val currentState = state) {
                is CourseDetailsState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = Color(0xFF15388D)
                    )
                }
                is CourseDetailsState.Success -> {
                    CourseDetailsContent(currentState.details)
                    
                    if (showInterestDialog) {
                        InterestConfirmationDialog(
                            courseName = currentState.details.title,
                            onConfirm = {
                                interestViewModel.submitInterest(
                                    currentState.details.title,
                                    currentState.details.skillCenter
                                )
                                showInterestDialog = false
                            },
                            onDismiss = { showInterestDialog = false }
                        )
                    }
                }
                is CourseDetailsState.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.ErrorOutline, null, tint = Color.Red, modifier = Modifier.size(48.dp))
                        Spacer(Modifier.height(8.dp))
                        Text(currentState.message, color = Color.Gray)
                        Button(onClick = { viewModel.loadCourseDetails(courseId) }, Modifier.padding(top = 16.dp)) {
                            Text("Retry")
                        }
                    }
                }
            }

            // Success Dialog from InterestViewModel
            if (interestState is InterestState.Success) {
                SuccessDialog(
                    message = (interestState as InterestState.Success).message,
                    onDismiss = { interestViewModel.resetState() }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CourseDetailsContent(details: CourseDetailsDto) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        item { CourseHeader(details) }
        
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                CourseInfoCard(details)

                // Nearest Skill Center Section
                SectionTitle("Nearest Skill Center")
                NearestCenterCard(details)
                
                SectionTitle("Course Description")
                Text(
                    text = details.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    lineHeight = 22.sp
                )
                
                SectionTitle("Skills You Will Learn")
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    details.skills.forEach { skill ->
                        SkillChip(skill)
                    }
                }
                
                SectionTitle("Your Trainer")
                TrainerSection(details)
                
                SectionTitle("Required Documents")
                DocumentsSection()
                
                SectionTitle("Success Rate")
                SuccessRateSection(details)
            }
        }
        
        item {
            SectionTitle("Student Reviews", Modifier.padding(horizontal = 20.dp))
            ReviewsSection(details.reviews)
        }
        
        item {
            SectionTitle("Similar Courses", Modifier.padding(horizontal = 20.dp))
            SimilarCoursesSection(details.similarCourses)
            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
fun CourseHeader(details: CourseDetailsDto) {
    Box(modifier = Modifier.fillMaxWidth().height(300.dp)) {
        AsyncImage(
            model = "https://images.unsplash.com/photo-1581092160562-40aa08e78837?q=80&w=1000", // Placeholder
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f)),
                        startY = 300f
                    )
                )
        )
        
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp)
        ) {
            if (details.jobGuaranteed) {
                Surface(
                    color = Color(0xFF4CAF50),
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Text(
                        "JOB GUARANTEED",
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Text(
                text = details.category.uppercase(),
                color = Color(0xFFF06A14),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = details.title,
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                Icon(Icons.Default.Star, null, tint = Color(0xFFFFB400), modifier = Modifier.size(16.dp))
                Text(" 4.8 (120 reviews) • ", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                Text("${details.seats} Seats Left", color = Color(0xFFFF5252), fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun CourseInfoCard(details: CourseDetailsDto) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FB))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            InfoItem(Icons.Default.Timer, "Duration", details.duration)
            InfoDivider()
            InfoItem(Icons.Default.School, "Eligibility", details.eligibility)
            InfoDivider()
            InfoItem(Icons.Default.Payments, "Fees", details.fees)
            InfoDivider()
            InfoItem(Icons.Default.LocationOn, "Center", "${details.skillCenter}, ${details.district}")
            InfoDivider()
            InfoItem(Icons.Default.Language, "Language", details.language)
            InfoDivider()
            InfoItem(Icons.Default.Schedule, "Batch Timing", details.batchTiming)
            InfoDivider()
            InfoItem(Icons.Default.CalendarMonth, "Start Date", details.startDate)
        }
    }
}

@Composable
fun NearestCenterCard(details: CourseDetailsDto) {
    val context = androidx.compose.ui.platform.LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
        border = BorderStroke(1.dp, Color(0xFF15388D).copy(alpha = 0.2f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = Color(0xFF15388D),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = details.skillCenter,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF15388D)
                    )
                    Text(
                        text = details.centerAddress,
                        fontSize = 12.sp,
                        color = Color.DarkGray
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    val gmmIntentUri = Uri.parse("geo:0,0?q=${Uri.encode("${details.skillCenter}, ${details.centerAddress}")}")
                    val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                    mapIntent.setPackage("com.google.android.apps.maps")
                    context.startActivity(mapIntent)
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF15388D))
            ) {
                Icon(Icons.Default.Map, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("View on Google Maps")
            }
        }
    }
}

@Composable
fun InfoItem(icon: ImageVector, label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
        Icon(icon, null, tint = Color(0xFF15388D), modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(12.dp))
        Column {
            Text(label, fontSize = 10.sp, color = Color.Gray)
            Text(value, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
        }
    }
}

@Composable
fun InfoDivider() {
    HorizontalDivider(modifier = Modifier.padding(start = 32.dp).padding(vertical = 8.dp), color = Color.LightGray.copy(alpha = 0.3f))
}

@Composable
fun SkillChip(skill: String) {
    Surface(
        color = Color(0xFF15388D).copy(alpha = 0.08f),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.border(1.dp, Color(0xFF15388D).copy(alpha = 0.1f), RoundedCornerShape(8.dp))
    ) {
        Text(
            text = skill,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            fontSize = 12.sp,
            color = Color(0xFF15388D),
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun TrainerSection(details: CourseDetailsDto) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF8F9FB), RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        AsyncImage(
            model = details.trainerImage ?: "https://www.w3schools.com/howto/img_avatar.png",
            contentDescription = null,
            modifier = Modifier.size(50.dp).clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.width(12.dp))
        Column {
            Text(details.trainer, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text("${details.trainerQual} • ${details.trainerExp} Experience", fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun DocumentsSection() {
    val docs = listOf("Aadhaar Card", "SSLC Marks Card", "Passport Photo", "Income Certificate")
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.LightGray.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        docs.forEach { doc ->
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF4CAF50), modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(8.dp))
                Text(doc, fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun SuccessRateSection(details: CourseDetailsDto) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatCard(Modifier.weight(1f), details.studentsTrained.toString(), "Students Trained")
        StatCard(Modifier.weight(1f), details.placementRate, "Placement %")
        StatCard(Modifier.weight(1f), details.avgSalary, "Avg Salary", isWide = true)
    }
}

@Composable
fun StatCard(modifier: Modifier, value: String, label: String, isWide: Boolean = false) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color(0xFF15388D).copy(alpha = 0.05f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF15388D), textAlign = TextAlign.Center)
            Text(label, fontSize = 9.sp, color = Color.Gray, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun ReviewsSection(reviews: List<ReviewDto>) {
    if (reviews.isEmpty()) {
        Text("No reviews yet", modifier = Modifier.padding(horizontal = 20.dp), color = Color.Gray)
        return
    }
    LazyRow(
        contentPadding = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(reviews) { review ->
            Card(
                modifier = Modifier.width(280.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(
                            model = review.userImage ?: "https://www.w3schools.com/howto/img_avatar.png",
                            contentDescription = null,
                            modifier = Modifier.size(32.dp).clip(CircleShape)
                        )
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(review.userName, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Row {
                                repeat(5) { index ->
                                    Icon(
                                        Icons.Default.Star,
                                        null,
                                        tint = if (index < review.rating) Color(0xFFFFB400) else Color.LightGray,
                                        modifier = Modifier.size(12.dp)
                                    )
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(review.comment, fontSize = 12.sp, color = Color.DarkGray, maxLines = 3, overflow = TextOverflow.Ellipsis)
                }
            }
        }
    }
}

@Composable
fun SimilarCoursesSection(courses: List<CourseDto>) {
    if (courses.isEmpty()) {
        Text("No similar courses", modifier = Modifier.padding(horizontal = 20.dp), color = Color.Gray)
        return
    }
    LazyRow(
        contentPadding = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(courses) { course ->
            Card(
                modifier = Modifier.width(200.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(1.dp)
            ) {
                Column {
                    AsyncImage(
                        model = course.image_url ?: "https://images.unsplash.com/photo-1517245386807-bb43f82c33c4?q=80&w=400",
                        contentDescription = null,
                        modifier = Modifier.fillMaxWidth().height(100.dp),
                        contentScale = ContentScale.Crop
                    )
                    Column(Modifier.padding(8.dp)) {
                        Text(course.title, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1)
                        Text(course.category, fontSize = 10.sp, color = Color(0xFFF06A14))
                        Text(course.duration, fontSize = 10.sp, color = Color.Gray)
                    }
                }
            }
        }
    }
}

@Composable
fun StickyBottomBar(onApplyClick: () -> Unit, onInterestClick: () -> Unit = {}) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 16.dp,
        color = Color.White
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedIconButton(
                onClick = { },
                modifier = Modifier.size(50.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color.LightGray)
            ) {
                Icon(Icons.Default.Phone, "Contact Center", tint = Color(0xFF15388D))
            }

            OutlinedButton(
                onClick = onInterestClick,
                modifier = Modifier.weight(0.9f).height(50.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color(0xFF15388D))
            ) {
                Text("I am Interested", fontWeight = FontWeight.SemiBold, color = Color(0xFF15388D), fontSize = 12.sp, textAlign = TextAlign.Center)
            }
            
            Button(
                onClick = onApplyClick,
                modifier = Modifier.weight(1.1f).height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF15388D))
            ) {
                Text("Apply Now", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
        }
    }
}

@Composable
fun SectionTitle(title: String, modifier: Modifier = Modifier) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = modifier.padding(top = 24.dp, bottom = 12.dp)
    )
}
