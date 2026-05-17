package com.nammaskill.app.ui.apply

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.app.data.repository.ApplicationRepository
import com.nammaskill.app.data.repository.CourseDetailsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ApplyViewModel @Inject constructor(
    private val appRepository: ApplicationRepository,
    private val courseRepository: CourseDetailsRepository
) : ViewModel() {
    private val _step = MutableStateFlow(1)
    val step = _step.asStateFlow()

    private val _isSubmitting = MutableStateFlow(false)
    val isSubmitting = _isSubmitting.asStateFlow()

    // Form Data
    var fullName by mutableStateOf("")
    var phoneNumber by mutableStateOf("")
    var email by mutableStateOf("")
    var address by mutableStateOf("")
    
    var highestQualification by mutableStateOf("")
    var passingYear by mutableStateOf("")
    var percentage by mutableStateOf("")
    
    var aadhaarUploaded by mutableStateOf(false)
    var marksCardUploaded by mutableStateOf(false)
    var photoUploaded by mutableStateOf(false)

    fun nextStep() { if (_step.value < 3) _step.value++ }
    fun prevStep() { if (_step.value > 1) _step.value-- }

    fun submitApplication(courseId: Int, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isSubmitting.value = true
            courseRepository.getCourseDetails(courseId).onSuccess { details ->
                appRepository.applyForCourse(
                    courseId = courseId,
                    courseTitle = details.title,
                    district = details.district,
                    skillCenter = details.skillCenter,
                    duration = details.duration,
                    personalData = mapOf("name" to fullName, "phone" to phoneNumber),
                    educationData = mapOf("qual" to highestQualification),
                    documents = listOf("Aadhaar", "Marks Card", "Photo")
                ).onSuccess {
                    onSuccess()
                }
            }
            _isSubmitting.value = false
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApplyCourseScreen(
    courseId: Int,
    onNavigateBack: () -> Unit,
    onApplicationSuccess: () -> Unit,
    viewModel: ApplyViewModel = hiltViewModel()
) {
    val step by viewModel.step.collectAsState()
    val isSubmitting by viewModel.isSubmitting.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Application Form", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        },
        bottomBar = {
            Surface(shadowElevation = 8.dp, color = Color.White) {
                Row(
                    Modifier.padding(16.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (step > 1) {
                        OutlinedButton(
                            onClick = { viewModel.prevStep() },
                            modifier = Modifier.weight(1f).height(50.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("Back") }
                    }
                    
                    Button(
                        onClick = {
                            if (step < 3) viewModel.nextStep() 
                            else viewModel.submitApplication(courseId, onApplicationSuccess)
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF15388D)),
                        enabled = !isSubmitting
                    ) {
                        if (isSubmitting) CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                        else Text(if (step == 3) "Submit Application" else "Next Step")
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp).verticalScroll(rememberScrollState())
        ) {
            StepIndicator(currentStep = step)
            Spacer(Modifier.height(32.dp))
            
            AnimatedContent(targetState = step, label = "form_steps") { currentStep ->
                when (currentStep) {
                    1 -> PersonalInfoStep(viewModel)
                    2 -> EducationStep(viewModel)
                    3 -> DocumentsStep(viewModel)
                }
            }
        }
    }
}

@Composable
fun StepIndicator(currentStep: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        StepCircle(1, "Personal", currentStep >= 1)
        Box(Modifier.weight(1f).height(2.dp).background(if (currentStep > 1) Color(0xFF4CAF50) else Color.LightGray))
        StepCircle(2, "Education", currentStep >= 2)
        Box(Modifier.weight(1f).height(2.dp).background(if (currentStep > 2) Color(0xFF4CAF50) else Color.LightGray))
        StepCircle(3, "Documents", currentStep >= 3)
    }
}

@Composable
fun StepCircle(step: Int, label: String, isActive: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier.size(32.dp).background(if (isActive) Color(0xFF4CAF50) else Color.LightGray, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            if (isActive && step < 3) Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(16.dp))
            else Text("$step", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
        Text(label, fontSize = 10.sp, color = if (isActive) Color.Black else Color.Gray, modifier = Modifier.padding(top = 4.dp))
    }
}

@Composable
fun PersonalInfoStep(viewModel: ApplyViewModel) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Personal Information", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(value = viewModel.fullName, onValueChange = { viewModel.fullName = it }, label = { Text("Full Name (as per Aadhaar)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = viewModel.phoneNumber, onValueChange = { viewModel.phoneNumber = it }, label = { Text("Mobile Number") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = viewModel.email, onValueChange = { viewModel.email = it }, label = { Text("Email Address") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = viewModel.address, onValueChange = { viewModel.address = it }, label = { Text("Permanent Address") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
    }
}

@Composable
fun EducationStep(viewModel: ApplyViewModel) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Educational Background", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(value = viewModel.highestQualification, onValueChange = { viewModel.highestQualification = it }, label = { Text("Highest Qualification (e.g. 10th, ITI)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = viewModel.passingYear, onValueChange = { viewModel.passingYear = it }, label = { Text("Year of Passing") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = viewModel.percentage, onValueChange = { viewModel.percentage = it }, label = { Text("Percentage / CGPA") }, modifier = Modifier.fillMaxWidth())
    }
}

@Composable
fun DocumentsStep(viewModel: ApplyViewModel) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Required Documents", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("Upload clear photos or PDFs of following documents:", fontSize = 14.sp, color = Color.Gray)
        
        DocumentUploadItem("Aadhaar Card Front/Back", viewModel.aadhaarUploaded) { viewModel.aadhaarUploaded = !viewModel.aadhaarUploaded }
        DocumentUploadItem("SSLC / 10th Marks Card", viewModel.marksCardUploaded) { viewModel.marksCardUploaded = !viewModel.marksCardUploaded }
        DocumentUploadItem("Passport Size Photograph", viewModel.photoUploaded) { viewModel.photoUploaded = !viewModel.photoUploaded }
    }
}

@Composable
fun DocumentUploadItem(label: String, isUploaded: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().border(1.dp, if (isUploaded) Color(0xFF4CAF50) else Color.LightGray, RoundedCornerShape(12.dp)).clickable { onClick() }.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(if (isUploaded) Icons.Default.CheckCircle else Icons.Default.CloudUpload, null, tint = if (isUploaded) Color(0xFF4CAF50) else Color(0xFF15388D))
        Spacer(Modifier.width(12.dp))
        Text(label, modifier = Modifier.weight(1f), fontSize = 14.sp)
        if (isUploaded) Text("Uploaded", color = Color(0xFF4CAF50), fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}
