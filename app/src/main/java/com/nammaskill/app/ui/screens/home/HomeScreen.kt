package com.nammaskill.app.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun HomeScreen(
    onNavigateToCourses: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    onNavigateToSavedCourses: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    // Suppress unused warning or use it if needed
    val courses = viewModel.courseList // Accessing it to mark as used
    val currentUser by viewModel.currentUser.collectAsState()
    val savedCoursesCount by viewModel.savedCoursesCount.collectAsState()
    
    Scaffold(
        bottomBar = { 
            BottomNavigationBar(
                onCoursesClick = onNavigateToCourses,
                onProfileClick = onNavigateToProfile
            ) 
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.White)
        ) {
            HeaderSection(
                userName = currentUser?.name ?: "Guest",
                district = currentUser?.district ?: "UNKNOWN",
                savedCoursesCount = savedCoursesCount,
                onSavedCoursesClick = onNavigateToSavedCourses
            )
            FeaturedCourseCard()
        }
    }
}

@Composable
fun HeaderSection(
    userName: String, 
    district: String, 
    savedCoursesCount: Int,
    onSavedCoursesClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Logo Box
        Box(
            modifier = Modifier
                .size(45.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF15388D)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "N",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Namma-Skill",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF15388D)
            )
            Text(
                text = "KARNATAKA SKILL DEVELOPMENT",
                fontSize = 11.sp,
                color = Color.Gray,
                letterSpacing = 0.5.sp,
                fontWeight = FontWeight.Medium
            )
        }

        // Saved Courses Icon with Badge
        IconButton(onClick = onSavedCoursesClick) {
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
                    tint = Color(0xFF15388D),
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = "Namaste, $userName",
                fontSize = 18.sp,
                color = Color(0xFF15388D),
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "DISTRICT: $district",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFF06A14)
            )
        }

        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = "Profile",
            modifier = Modifier.size(48.dp),
            tint = Color.LightGray
        )
    }
}

@Composable
fun FeaturedCourseCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .height(480.dp),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF15388D))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Surface(
                color = Color(0xFFF06A14),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = "MOST POPULAR",
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Advanced Solar\nPanel Technician",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 36.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Get certified by GSDC. 3-month residential program with 100% job guarantee in Green Energy.",
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 15.sp,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            InfoItem(label = "Duration", value = "90 Days")
            Spacer(modifier = Modifier.height(24.dp))
            InfoItem(label = "Eligibility", value = "10th Pass")

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { /* TODO */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .width(160.dp)
                    .height(50.dp)
            ) {
                Text(
                    text = "View Details",
                    color = Color(0xFF15388D),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Composable
fun InfoItem(label: String, value: String) {
    Column {
        Text(
            text = label,
            color = Color.White.copy(alpha = 0.7f),
            fontSize = 14.sp
        )
        Text(
            text = value,
            color = Color.White,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun BottomNavigationBar(
    onCoursesClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(16.dp, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
        color = Color.White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        NavigationBar(
            containerColor = Color.White,
            tonalElevation = 0.dp,
            modifier = Modifier.height(80.dp)
        ) {
            val items = listOf(
                NavigationItemData("HOME", Icons.Default.Home, true, {}),
                NavigationItemData("COURSES", Icons.Default.Search, false, onCoursesClick),
                NavigationItemData("CENTERS", Icons.Default.Place, false, {}),
                NavigationItemData("APPLICATIONS", Icons.Default.ListAlt, false, {}),
                NavigationItemData("PROFILE", Icons.Default.AccountCircle, false, onProfileClick)
            )

            items.forEach { item ->
                NavigationBarItem(
                    selected = item.selected,
                    onClick = item.onClick,
                    icon = { 
                        Icon(
                            imageVector = item.icon, 
                            contentDescription = item.label,
                            modifier = Modifier.size(26.dp)
                        ) 
                    },
                    label = { 
                        Text(
                            text = item.label, 
                            fontSize = 9.sp, 
                            fontWeight = FontWeight.Bold
                        ) 
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF15388D),
                        selectedTextColor = Color(0xFF15388D),
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = Color.Transparent
                    )
                )
            }
        }
    }
}

data class NavigationItemData(
    val label: String, 
    val icon: ImageVector, 
    val selected: Boolean,
    val onClick: () -> Unit = {}
)
