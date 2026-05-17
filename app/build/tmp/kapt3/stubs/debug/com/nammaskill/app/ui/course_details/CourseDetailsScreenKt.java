package com.nammaskill.app.ui.course_details;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a@\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007\u001a\u0010\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0010\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\b\u0010\u0010\u001a\u00020\u0001H\u0007\u001a\b\u0010\u0011\u001a\u00020\u0001H\u0007\u001a \u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0007\u001a\u0010\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0016\u0010\u0019\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0007\u001a\u001a\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00162\b\b\u0002\u0010\u001f\u001a\u00020 H\u0007\u001a\u0016\u0010!\u001a\u00020\u00012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001bH\u0007\u001a\u0010\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u0016H\u0007\u001a*\u0010&\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\'\u001a\u00020(H\u0007\u001a&\u0010)\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007\u001a\u0010\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0010\u0010,\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u00a8\u0006-"}, d2 = {"CourseDetailsContent", "", "details", "Lcom/nammaskill/app/data/remote/dto/CourseDetailsDto;", "CourseDetailsScreen", "courseId", "", "onNavigateBack", "Lkotlin/Function0;", "onApplyClick", "viewModel", "Lcom/nammaskill/app/ui/course_details/CourseDetailsViewModel;", "interestViewModel", "Lcom/nammaskill/app/ui/interest/InterestViewModel;", "CourseHeader", "CourseInfoCard", "DocumentsSection", "InfoDivider", "InfoItem", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "value", "NearestCenterCard", "ReviewsSection", "reviews", "", "Lcom/nammaskill/app/data/remote/dto/ReviewDto;", "SectionTitle", "title", "modifier", "Landroidx/compose/ui/Modifier;", "SimilarCoursesSection", "courses", "Lcom/nammaskill/app/data/remote/dto/CourseDto;", "SkillChip", "skill", "StatCard", "isWide", "", "StickyBottomBar", "onInterestClick", "SuccessRateSection", "TrainerSection", "app_debug"})
public final class CourseDetailsScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class, androidx.compose.foundation.layout.ExperimentalLayoutApi.class})
    @androidx.compose.runtime.Composable()
    public static final void CourseDetailsScreen(int courseId, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onApplyClick, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.ui.course_details.CourseDetailsViewModel viewModel, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.ui.interest.InterestViewModel interestViewModel) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.foundation.layout.ExperimentalLayoutApi.class})
    @androidx.compose.runtime.Composable()
    public static final void CourseDetailsContent(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.dto.CourseDetailsDto details) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CourseHeader(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.dto.CourseDetailsDto details) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CourseInfoCard(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.dto.CourseDetailsDto details) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void NearestCenterCard(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.dto.CourseDetailsDto details) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void InfoItem(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.vector.ImageVector icon, @org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void InfoDivider() {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void SkillChip(@org.jetbrains.annotations.NotNull()
    java.lang.String skill) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void TrainerSection(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.dto.CourseDetailsDto details) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void DocumentsSection() {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void SuccessRateSection(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.dto.CourseDetailsDto details) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void StatCard(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier, @org.jetbrains.annotations.NotNull()
    java.lang.String value, @org.jetbrains.annotations.NotNull()
    java.lang.String label, boolean isWide) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ReviewsSection(@org.jetbrains.annotations.NotNull()
    java.util.List<com.nammaskill.app.data.remote.dto.ReviewDto> reviews) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void SimilarCoursesSection(@org.jetbrains.annotations.NotNull()
    java.util.List<com.nammaskill.app.data.remote.dto.CourseDto> courses) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void StickyBottomBar(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onApplyClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onInterestClick) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void SectionTitle(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
}