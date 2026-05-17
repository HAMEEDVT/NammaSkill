package com.nammaskill.app.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.app.data.local.UserEntity
import com.nammaskill.app.data.repository.CourseRepository
import com.nammaskill.app.data.repository.UserRepository
import com.nammaskill.app.ui.interest.InterestConfirmationDialog
import com.nammaskill.app.ui.interest.InterestViewModel
import com.nammaskill.app.ui.notification.NotificationViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

// --- Data Models ---
data class Course(val id: String, val title: String, val duration: String, val eligibility: String, val seats: Int, val district: String, val icon: ImageVector)
data class SuccessStory(
    val id: String,
    val name: String,
    val job: String,
    val salary: String,
    val message: String,
    val fullStory: String,
    val rating: Float
)
data class SkillCenter(val id: String, val name: String, val district: String, val distance: String)

// --- ViewModel ---
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val courseRepository: CourseRepository,
    private val userRepository: UserRepository
) : ViewModel() {

    val currentUser: StateFlow<UserEntity?> = userRepository.currentUser.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    val savedCoursesCount: StateFlow<Int> = courseRepository.getSavedCourses()
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val featuredCourses: StateFlow<List<Course>> = courseRepository.getAllCourses().map { entities ->
        entities.take(4).map { entity ->
            Course(
                id = entity.id.toString(),
                title = entity.title,
                duration = entity.duration,
                eligibility = entity.eligibility,
                seats = entity.seats,
                district = entity.district,
                icon = mapCategoryToIcon(entity.category)
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    init {
        viewModelScope.launch {
            courseRepository.refreshCourses()
        }
    }

    private fun mapCategoryToIcon(category: String): ImageVector {
        return when (category.lowercase()) {
            "electrician" -> Icons.Default.FlashOn
            "mobile repair" -> Icons.Default.Smartphone
            "welding" -> Icons.Default.Build
            "sewing" -> Icons.Default.ContentCut
            "coding" -> Icons.Default.Code
            "plumbing" -> Icons.Default.WaterDrop
            "beauty & wellness" -> Icons.Default.Face
            "marketing" -> Icons.Default.TrendingUp
            "commerce" -> Icons.Default.AccountBalance
            "business" -> Icons.Default.BusinessCenter
            "language" -> Icons.Default.Language
            else -> Icons.Default.School
        }
    }

    private val _successStories = MutableStateFlow(listOf(
        SuccessStory(
            "1", "Arun Kumar", "Service Engineer", "₹22,000/mo",
            "The mobile repair course gave me a new career path.",
            "I was struggling to find a steady job after 10th. The Namma-Skill mobile repair course changed everything. The 60-day practical training was intense but very helpful. Now I work at a leading service center in Bangalore and can support my family.",
            4.8f
        ),
        SuccessStory(
            "2", "Priya S", "Fashion Designer", "₹28,000/mo",
            "I started my own boutique after the tailoring program.",
            "I always had an interest in design but no formal training. This program taught me everything from basic stitching to complex garment design. With the government certification, I got a small business loan and now run my own successful boutique with 3 employees.",
            5.0f
        ),
        SuccessStory(
            "3", "Ramesh Babu", "Senior Electrician", "₹25,000/mo",
            "From daily wage worker to a certified professional.",
            "I used to work as a helper on construction sites. The Electrician training at the Skill Hub gave me the technical knowledge and safety certification I needed. Now I am a lead electrician for large residential projects.",
            4.5f
        ),
        SuccessStory(
            "4", "Deepa Patil", "Tally Accountant", "₹20,000/mo",
            "The GST course helped me secure a job in a reputed firm.",
            "Understanding GST was a challenge for me. The Tally with GST course explained things simply with real-world examples. Within a week of finishing the course, I was hired by a CA firm in Hubli.",
            4.7f
        )
    ))
    val successStories: StateFlow<List<SuccessStory>> = _successStories

    val centers: StateFlow<List<SkillCenter>> = currentUser.map { user ->
        val district = user?.district ?: "Bangalore"
        listOf(
            SkillCenter("1", "KSDC Skill Hub", district, "2.5 km"),
            SkillCenter("2", "District Training Center", district, "4.0 km")
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
}

// --- Main Screen ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onProfileClick: () -> Unit = {},
    onCourseClick: (String) -> Unit = {},
    onCategoryClick: (String) -> Unit = {},
    onApplyClick: (String) -> Unit = {},
    onNavigateToCourses: () -> Unit = {},
    onNavigateToApplications: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    onNavigateToMap: () -> Unit = {},
    onNavigateToSavedCourses: () -> Unit = {},
    onNavigateToInterestPing: () -> Unit = {},
    onNavigateToCourseBatches: () -> Unit = {},
    onNavigateToNotifications: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel(),
    interestViewModel: InterestViewModel = hiltViewModel(),
    notificationViewModel: NotificationViewModel = hiltViewModel()
) {
    val courses by viewModel.featuredCourses.collectAsState()
    val stories by viewModel.successStories.collectAsState()
    val centers by viewModel.centers.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()
    val savedCoursesCount by viewModel.savedCoursesCount.collectAsState()
    val unreadNotifState by notificationViewModel.uiState.collectAsState()
    val unreadNotifCount = if (unreadNotifState is com.nammaskill.app.ui.notification.NotificationUiState.Success) {
        (unreadNotifState as com.nammaskill.app.ui.notification.NotificationUiState.Success).notifications.count { !it.isRead }
    } else 0

    var searchQuery by remember { mutableStateOf("") }
    var selectedStory by remember { mutableStateOf<SuccessStory?>(null) }
    var showInterestDialog by remember { mutableStateOf<Course?>(null) }

    if (showInterestDialog != null) {
        InterestConfirmationDialog(
            courseName = showInterestDialog!!.title,
            onConfirm = {
                interestViewModel.submitInterest(showInterestDialog!!.title, "KSDC Main Center")
                showInterestDialog = null
            },
            onDismiss = { showInterestDialog = null }
        )
    }

    if (selectedStory != null) {
        SuccessStoryDetailDialog(
            story = selectedStory!!,
            onDismiss = { selectedStory = null }
        )
    }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface, tonalElevation = 3.dp) {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, "Home") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToCourses,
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.White),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // 1. Header & Profile
            item {
                val interestHistory by interestViewModel.interestHistory.collectAsState()
                HomeHeader(
                    userName = currentUser?.name ?: "Guest",
                    applicationCount = currentUser?.applications ?: 0,
                    savedCoursesCount = savedCoursesCount,
                    interestCount = interestHistory.size,
                    notificationCount = unreadNotifCount,
                    onSavedCoursesClick = onNavigateToSavedCourses,
                    onInterestClick = onNavigateToInterestPing,
                    onNotificationClick = onNavigateToNotifications
                )
            }

            // 2. Search Bar
            item {
                SearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it }
                )
            }

            // 3. Success Stories (New Primary Section)
            item {
                SectionHeader("Our Success Stories", showSeeAll = true)
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(stories) { story ->
                        SuccessStoryCard(story, onClick = { selectedStory = story })
                    }
                }
            }

            // 4. Featured Courses
            item {
                SectionHeader(
                    "Upcoming Batches (New)", 
                    showSeeAll = true, 
                    onSeeAllClick = onNavigateToCourseBatches
                )
                Text(
                    "Check real-time seat availability and trainer details.",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 8.dp)
                )
            }

            item {
                SectionHeader("Featured Courses", showSeeAll = true, onSeeAllClick = onNavigateToCourses)
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(courses) { course ->
                        CourseCard(
                            course = course,
                            onClick = { onCourseClick(course.id) },
                            onApplyClick = { onApplyClick(course.id) },
                            onInterestClick = { showInterestDialog = course }
                        )
                    }
                }
            }

            // 5. Course Categories
            item {
                SectionHeader("Course Categories", showSeeAll = false)
                val categoryList = listOf(
                    Triple("Electrician", Icons.Default.FlashOn, Color(0xFFE3F2FD)),
                    Triple("Mobile Repair", Icons.Default.Smartphone, Color(0xFFF1F8E9)),
                    Triple("Tailoring", Icons.Default.ContentCut, Color(0xFFFFF3E0)),
                    Triple("Coding", Icons.Default.Code, Color(0xFFF3E5F5))
                )
                
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(categoryList) { (name, icon, bgColor) ->
                        CategoryItem(
                            name = name,
                            icon = icon,
                            backgroundColor = bgColor,
                            onClick = { onCategoryClick(name) }
                        )
                    }
                }
            }

            // 6. Nearby Centers
            item {
                SectionHeader("Nearby Skill Centers", showSeeAll = true, onSeeAllClick = onNavigateToMap)
            }
            items(centers) { center ->
                SkillCenterCard(center)
            }
        }
    }
}

// --- Reusable Components ---

@Composable
fun HomeHeader(
    userName: String, 
    applicationCount: Int, 
    savedCoursesCount: Int,
    interestCount: Int,
    notificationCount: Int,
    onSavedCoursesClick: () -> Unit,
    onInterestClick: () -> Unit,
    onNotificationClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Hello, $userName!",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF15388D)
            )
            if (applicationCount > 0) {
                Text(
                    text = "$applicationCount Active Applications",
                    fontSize = 12.sp,
                    color = Color(0xFF4CAF50),
                    fontWeight = FontWeight.Bold
                )
            } else {
                Text(
                    text = "Welcome to Namma-Skill",
                    fontSize = 14.sp,
                    color = Color(0xFF757575)
                )
            }
        }
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Notification Icon with Badge
            IconButton(
                onClick = onNotificationClick,
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFF4CAF50).copy(alpha = 0.1f), CircleShape)
            ) {
                BadgedBox(
                    badge = {
                        if (notificationCount > 0) {
                            Badge(
                                containerColor = Color(0xFF4CAF50),
                                contentColor = Color.White
                            ) {
                                Text(text = notificationCount.toString())
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notifications",
                        tint = Color(0xFF4CAF50),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Interest Ping Icon with Badge
            IconButton(
                onClick = onInterestClick,
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFF15388D).copy(alpha = 0.1f), CircleShape)
            ) {
                BadgedBox(
                    badge = {
                        if (interestCount > 0) {
                            Badge(
                                containerColor = Color(0xFF15388D),
                                contentColor = Color.White
                            ) {
                                Text(text = interestCount.toString())
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = "Interest Pings",
                        tint = Color(0xFF15388D),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Saved Courses Icon with Badge
            IconButton(
                onClick = onSavedCoursesClick,
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFFF06A14).copy(alpha = 0.1f), CircleShape)
            ) {
                BadgedBox(
                    badge = {
                        if (savedCoursesCount > 0) {
                            Badge(
                                containerColor = Color(0xFFF06A14),
                                contentColor = Color.White
                            ) {
                                Text(text = savedCoursesCount.toString())
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.BookmarkBorder,
                        contentDescription = "Saved Courses",
                        tint = Color(0xFFF06A14),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(query: String, onQueryChange: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        placeholder = { Text("Search skill courses", color = Color.Gray) },
        leadingIcon = { Icon(Icons.Outlined.Search, "Search", tint = Color(0xFF15388D)) },
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White,
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = Color(0xFF15388D)
        ),
        singleLine = true
    )
}

@Composable
fun SectionHeader(title: String, showSeeAll: Boolean = false, onSeeAllClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF15388D)
        )
        if (showSeeAll) {
            TextButton(onClick = onSeeAllClick) {
                Text("See All", color = Color(0xFFF06A14), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun CategoryItem(name: String, icon: ImageVector, backgroundColor: Color, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(Color(0xFFF8F9FB), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = name, tint = Color(0xFF15388D))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = name, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color.DarkGray)
    }
}

@Composable
fun CourseCard(
    course: Course, 
    onClick: () -> Unit, 
    onApplyClick: () -> Unit,
    onInterestClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .width(260.dp)
            .height(380.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF15388D), Color(0xFF1E4AB2))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = course.icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(60.dp))
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp),
                    color = Color(0xFF4CAF50),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "GOVT CERTIFIED",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = Color.White,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = course.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = Color(0xFF15388D),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AccessTime, null, tint = Color(0xFF757575), modifier = Modifier.size(14.dp))
                    Text(text = " ${course.duration}", color = Color(0xFF757575), fontSize = 12.sp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Icon(Icons.Default.School, null, tint = Color(0xFF757575), modifier = Modifier.size(14.dp))
                    Text(text = " ${course.eligibility}", color = Color(0xFF757575), fontSize = 12.sp)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, null, tint = Color(0xFF757575), modifier = Modifier.size(14.dp))
                    Text(text = " ${course.district}", color = Color(0xFF757575), fontSize = 12.sp)
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                OutlinedButton(
                    onClick = onInterestClick,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF15388D))
                ) {
                    Text("I am Interested", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.weight(1f))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "Available Seats", color = Color(0xFF757575), fontSize = 11.sp)
                        Text(text = "${course.seats}", color = Color(0xFFF06A14), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                    Button(
                        onClick = onApplyClick,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00FF00)),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text("Apply Now", fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun SuccessStoryCard(story: SuccessStory, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(280.dp)
            .height(160.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF15388D).copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, null, tint = Color(0xFF15388D), modifier = Modifier.size(40.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = story.name, fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.weight(1f))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, null, tint = Color(0xFFFFB400), modifier = Modifier.size(14.dp))
                        Text(text = " ${story.rating}", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Text(text = story.job, color = Color(0xFF4CAF50), fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                Text(text = story.salary, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color(0xFF15388D))
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = story.message,
                    fontSize = 11.sp,
                    color = Color.Gray,
                    lineHeight = 15.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun SuccessStoryDetailDialog(story: SuccessStory, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close", color = Color(0xFF15388D))
            }
        },
        title = {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF15388D).copy(alpha = 0.1f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, null, tint = Color(0xFF15388D), modifier = Modifier.size(32.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(story.name, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Text(story.job, color = Color(0xFF4CAF50), fontSize = 14.sp)
                    }
                }
            }
        },
        text = {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 8.dp)) {
                    repeat(5) { index ->
                        Icon(
                            Icons.Default.Star,
                            null,
                            tint = if (index < story.rating.toInt()) Color(0xFFFFB400) else Color.LightGray,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Text(" (${story.rating})", fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 4.dp))
                }
                
                Surface(
                    color = Color(0xFF15388D).copy(alpha = 0.05f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Current Salary", fontSize = 12.sp, color = Color.Gray)
                        Text(story.salary, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF15388D))
                    }
                }
                
                Text(
                    text = story.fullStory,
                    fontSize = 14.sp,
                    lineHeight = 22.sp,
                    color = Color.DarkGray
                )
            }
        },
        shape = RoundedCornerShape(24.dp),
        containerColor = Color.White
    )
}

@Composable
fun SkillCenterCard(center: SkillCenter) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = center.name, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF15388D))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, null, tint = Color.Gray, modifier = Modifier.size(14.dp))
                    Text(text = " ${center.district} • ${center.distance}", color = Color.Gray, fontSize = 12.sp)
                }
            }
            Button(
                onClick = { },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF8F9FB), contentColor = Color(0xFF15388D)),
                contentPadding = PaddingValues(horizontal = 12.dp)
            ) {
                Icon(Icons.Default.Phone, null, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Contact", fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}
