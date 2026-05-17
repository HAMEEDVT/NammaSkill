package com.nammaskill.app.ui.courses

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.nammaskill.app.data.local.CourseEntity
import com.nammaskill.app.ui.interest.InterestConfirmationDialog
import com.nammaskill.app.ui.interest.InterestState
import com.nammaskill.app.ui.interest.InterestViewModel
import com.nammaskill.app.ui.interest.SuccessDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoursesScreen(
    onNavigateBack: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToApplications: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onCourseClick: (Int) -> Unit,
    isSavedOnly: Boolean = false,
    viewModel: CourseViewModel = hiltViewModel(),
    interestViewModel: InterestViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()
    val interestState by interestViewModel.state.collectAsState()

    var showInterestDialog by remember { mutableStateOf<CourseEntity?>(null) }

    LaunchedEffect(isSavedOnly) {
        viewModel.setSavedOnly(isSavedOnly)
    }

    val categories = listOf(
        "All", "Electrician", "Mobile Repair", "Welding", "Sewing", 
        "Coding", "Plumbing", "Beauty & Wellness", "Marketing",
        "Commerce", "Business", "Language"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        if (isSavedOnly) "Saved Courses" else "Skill Courses", 
                        fontWeight = FontWeight.Bold
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Outlined.Notifications, "Notifications")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Outlined.FilterList, "Filter")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface, tonalElevation = 3.dp) {
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToHome,
                    icon = { Icon(Icons.Default.Home, "Home") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Search, "Courses") },
                    label = { Text("Courses") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToApplications,
                    icon = { Icon(Icons.AutoMirrored.Filled.Assignment, "Applications") },
                    label = { Text("Applications") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToProfile,
                    icon = { Icon(Icons.Default.Person, "Profile") },
                    label = { Text("Profile") }
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.White)
        ) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Search by name, district, or trade") },
                leadingIcon = { Icon(Icons.Outlined.Search, null) },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White
                ),
                singleLine = true
            )

            // Filter Chips
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 8.dp)
            ) {
                items(categories) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { viewModel.onCategorySelect(category) },
                        label = { Text(category) },
                        shape = RoundedCornerShape(20.dp)
                    )
                }
            }

            // Course List
            Box(modifier = Modifier.fillMaxSize()) {
                when (val currentState = state) {
                    is CourseListState.Loading -> {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    }
                    is CourseListState.Success -> {
                        if (currentState.courses.isEmpty()) {
                            EmptyState(modifier = Modifier.align(Alignment.Center))
                        } else {
                            LazyColumn(
                                contentPadding = PaddingValues(16.dp),
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                items(currentState.courses, key = { it.id }) { course ->
                                    CourseListItem(
                                        course = course,
                                        onClick = { onCourseClick(course.id) },
                                        onSaveClick = { 
                                            viewModel.toggleSaveCourse(course.id, !course.isSaved) 
                                        },
                                        onInterestClick = { showInterestDialog = course },
                                        onApplyClick = { /* Handled via onCourseClick or similar */ }
                                    )
                                }
                            }
                        }
                    }
                    is CourseListState.Error -> {
                        Text(
                            text = currentState.message,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }
            }

            if (showInterestDialog != null) {
                InterestConfirmationDialog(
                    courseName = showInterestDialog!!.title,
                    onConfirm = {
                        interestViewModel.submitInterest(
                            showInterestDialog!!.title,
                            showInterestDialog!!.centerName ?: "KSDC Center"
                        )
                        showInterestDialog = null
                    },
                    onDismiss = { showInterestDialog = null }
                )
            }

            if (interestState is InterestState.Success) {
                SuccessDialog(
                    message = (interestState as InterestState.Success).message,
                    onDismiss = { interestViewModel.resetState() }
                )
            }
        }
    }
}

@Composable
fun CourseListItem(
    course: CourseEntity, 
    onClick: () -> Unit,
    onSaveClick: () -> Unit = {},
    onInterestClick: () -> Unit = {},
    onApplyClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            ) {
                AsyncImage(
                    model = course.imageUrl ?: "https://images.unsplash.com/photo-1544717305-2782549b5136?auto=format&fit=crop&q=80&w=400",
                    contentDescription = course.title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            androidx.compose.ui.graphics.Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.5f)),
                                startY = 100f
                            )
                        )
                )

                Surface(
                    modifier = Modifier.align(Alignment.TopEnd).padding(12.dp),
                    color = Color(0xFF4CAF50),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "GOVT CERTIFIED",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = course.category.uppercase(),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFF06A14),
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = course.title,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    IconButton(onClick = onSaveClick) {
                        Icon(
                            imageVector = if (course.isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "Save",
                            tint = if (course.isSaved) Color(0xFF15388D) else Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AccessTime, null, tint = Color.Gray, modifier = Modifier.size(14.dp))
                    Text(text = " ${course.duration}", color = Color.Gray, fontSize = 12.sp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Icon(Icons.Default.School, null, tint = Color.Gray, modifier = Modifier.size(14.dp))
                    Text(text = " ${course.eligibility}", color = Color.Gray, fontSize = 12.sp)
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, null, tint = Color.Gray, modifier = Modifier.size(14.dp))
                    Text(text = " ${course.district} • ${course.centerName}", color = Color.Gray, fontSize = 12.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "Available Seats", color = Color.Gray, fontSize = 11.sp)
                        Text(text = "${course.seats}", color = Color(0xFFF06A14), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                    
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = onInterestClick,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF15388D)),
                            contentPadding = PaddingValues(horizontal = 12.dp)
                        ) {
                            Text("I am Interested", fontSize = 11.sp)
                        }
                        
                        Button(
                            onClick = onClick, // Navigates to details
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF15388D)),
                            contentPadding = PaddingValues(horizontal = 12.dp)
                        ) {
                            Text("Apply Now", fontSize = 11.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.SearchOff,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = Color.LightGray
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "No courses found",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )
        Text(
            text = "Try adjusting your search or filters",
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}
