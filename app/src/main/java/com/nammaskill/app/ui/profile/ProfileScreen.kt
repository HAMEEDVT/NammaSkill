package com.nammaskill.app.ui.profile

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.nammaskill.app.data.local.UserEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToCourses: () -> Unit,
    onNavigateToApplications: () -> Unit,
    onNavigateBack: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val isLogoutSuccess by viewModel.isLogoutSuccess.collectAsState()

    LaunchedEffect(isLogoutSuccess) {
        if (isLogoutSuccess) {
            onNavigateToLogin()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("My Profile", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Outlined.Edit, "Edit")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Outlined.Settings, "Settings")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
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
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Person, "Profile") },
                    label = { Text("Profile") }
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.White)
        ) {
            when (val currentState = state) {
                is ProfileState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is ProfileState.Success -> {
                    ProfileContent(
                        user = currentState.user,
                        onLogout = { viewModel.logout() },
                        onNavigateToApplications = onNavigateToApplications,
                        onPhotoUpload = { uri -> viewModel.updateProfileImage(uri) },
                        onUpdateEducation = { q, c, y, p -> viewModel.updateEducation(q, c, y, p) }
                    )
                }
                is ProfileState.Error -> {
                    ErrorState(
                        message = currentState.message,
                        onRetry = { viewModel.loadProfile() },
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileContent(
    user: UserEntity,
    onLogout: () -> Unit,
    onNavigateToApplications: () -> Unit,
    onPhotoUpload: (String) -> Unit,
    onUpdateEducation: (String, String, String, String) -> Unit
) {
    var showEducationDialog by remember { mutableStateOf(false) }

    if (showEducationDialog) {
        EditEducationDialog(
            user = user,
            onDismiss = { showEducationDialog = false },
            onSave = { q, c, y, p ->
                onUpdateEducation(q, c, y, p)
                showEducationDialog = false
            }
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1. Profile Header Card
        item {
            ProfileHeaderCard(user, onPhotoUpload)
        }

        // 2. Stats Row
        item {
            StatsSection(user)
        }

        // 3. Education Section
        item {
            SectionHeaderWithAction("Educational Background", "Edit") {
                showEducationDialog = true
            }
            EducationCard(user)
        }

        // 4. Menu Sections
        item {
            SectionTitle("My Learning")
            MenuCard {
                MenuItem(Icons.AutoMirrored.Filled.LibraryBooks, "My Applications", "Track your progress", onClick = onNavigateToApplications)
                MenuItem(Icons.Default.BookmarkBorder, "Saved Courses", "Courses you liked")
                MenuItem(Icons.Default.WorkspacePremium, "Certificates", "View & Download")
            }
        }

        item {
            SectionTitle("Account Settings")
            MenuCard {
                MenuItem(Icons.Default.Lock, "Change Password")
                MenuItem(Icons.Default.Notifications, "Notifications")
                MenuItem(Icons.Default.Language, "Language", "English")
                MenuItem(Icons.Default.Shield, "Privacy Policy")
            }
        }

        item {
            Button(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Red),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 1.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.Logout, null)
                Spacer(Modifier.width(8.dp))
                Text("Logout", fontWeight = FontWeight.Bold)
            }
        }
        
        item {
            TextButton(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Delete Account", color = Color.Gray.copy(alpha = 0.6f))
            }
        }
    }
}

@Composable
fun ProfileHeaderCard(user: UserEntity, onPhotoUpload: (String) -> Unit) {
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let { onPhotoUpload(it.toString()) }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(120.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFF15388D), Color(0xFF1E4AB2))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (user.profileImage != null) {
                        AsyncImage(
                            model = user.profileImage,
                            contentDescription = "Profile Photo",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Text(
                            text = user.name.take(1).uppercase(),
                            color = Color.White,
                            fontSize = 48.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                
                Surface(
                    onClick = { launcher.launch("image/*") },
                    shape = CircleShape,
                    color = Color(0xFFF06A14),
                    tonalElevation = 4.dp,
                    modifier = Modifier.size(36.dp).offset(x = 4.dp, y = 4.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Default.CameraAlt,
                            contentDescription = "Upload Photo",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(text = user.name, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.Black, textAlign = TextAlign.Center)
            Text(text = user.email, fontSize = 14.sp, color = Color(0xFF616161), textAlign = TextAlign.Center)
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, null, tint = Color(0xFFF06A14), modifier = Modifier.size(16.dp))
                Text(text = " ${user.district}", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color.Black)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            AssistChip(
                onClick = { },
                label = { Text(user.qualification.ifEmpty { "Add Qualification" }) },
                leadingIcon = { Icon(Icons.Default.School, null, Modifier.size(18.dp)) },
                shape = RoundedCornerShape(12.dp)
            )
        }
    }
}

@Composable
fun StatsSection(user: UserEntity) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatCard(Modifier.weight(1f), "Applied", user.applications.toString(), Color(0xFF15388D))
        StatCard(Modifier.weight(1f), "Completed", user.completedCourses.toString(), Color(0xFF4CAF50))
        StatCard(Modifier.weight(1f), "Earned", "0", Color(0xFFF06A14))
    }
}

@Composable
fun StatCard(modifier: Modifier, label: String, value: String, color: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = value, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = color)
            Text(text = label, fontSize = 11.sp, color = Color.Black, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun EducationCard(user: UserEntity) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            EducationItem(Icons.Default.School, "Qualification", user.qualification.ifEmpty { "Not specified" })
            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color(0xFFF8F9FB))
            EducationItem(Icons.Default.AccountBalance, "College/School", user.collegeName.ifEmpty { "Not specified" })
            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color(0xFFF8F9FB))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    EducationItem(Icons.Default.CalendarToday, "Year", user.passingYear.ifEmpty { "-" })
                }
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    EducationItem(Icons.Default.Percent, "Percentage", user.percentage.ifEmpty { "-" })
                }
            }
        }
    }
}

@Composable
fun EducationItem(icon: ImageVector, label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(Color(0xFF15388D).copy(alpha = 0.05f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = Color(0xFF15388D), modifier = Modifier.size(16.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(label, fontSize = 11.sp, color = Color.Gray, textAlign = TextAlign.Center)
            Text(value, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.Black, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun SectionHeaderWithAction(title: String, actionLabel: String, onAction: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Center
        )
        TextButton(onClick = onAction, contentPadding = PaddingValues(0.dp)) {
            Text(actionLabel, color = Color(0xFFF06A14), fontWeight = FontWeight.Bold)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditEducationDialog(
    user: UserEntity,
    onDismiss: () -> Unit,
    onSave: (String, String, String, String) -> Unit
) {
    var qualification by remember { mutableStateOf(user.qualification) }
    var college by remember { mutableStateOf(user.collegeName) }
    var year by remember { mutableStateOf(user.passingYear) }
    var percentage by remember { mutableStateOf(user.percentage) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Update Education", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = qualification,
                    onValueChange = { qualification = it },
                    label = { Text("Qualification") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                OutlinedTextField(
                    value = college,
                    onValueChange = { college = it },
                    label = { Text("College / School Name") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = year,
                        onValueChange = { year = it },
                        label = { Text("Passing Year") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = percentage,
                        onValueChange = { percentage = it },
                        label = { Text("Percentage") },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(qualification, college, year, percentage) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF15388D))
            ) {
                Text("Save Changes")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = Color.Gray)
            }
        },
        containerColor = Color.White,
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Black,
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        textAlign = TextAlign.Center
    )
}

@Composable
fun MenuCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(vertical = 8.dp)) {
            content()
        }
    }
}

@Composable
fun MenuItem(icon: ImageVector, title: String, subtitle: String? = null, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color(0xFFF8F9FB)),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = Color(0xFF15388D), modifier = Modifier.size(20.dp))
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
            if (subtitle != null) {
                Text(text = subtitle, fontSize = 12.sp, color = Color(0xFF616161))
            }
        }
        
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = Color.LightGray, modifier = Modifier.size(20.dp))
    }
}

@Composable
fun ErrorState(message: String, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Oops! $message", color = Color.Gray)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry) {
            Text("Retry")
        }
    }
}
