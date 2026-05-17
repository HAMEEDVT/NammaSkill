package com.nammaskill.app.ui.applications;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a$\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0007\u001a<\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0007\u001a \u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0007\u001a \u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0007\u001a\u0016\u0010\u0018\u001a\u00020\u00012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u001aH\u0007\u001a\u0010\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0003H\u0007\u001a\u0010\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u0003H\u0007\u001a \u0010\u001f\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0007\u001a\u0010\u0010#\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0007\u00a8\u0006$"}, d2 = {"ActionButtons", "", "status", "", "onViewCourse", "Lkotlin/Function0;", "ApplicationDetailsContent", "application", "Lcom/nammaskill/app/data/remote/dto/ApplicationDto;", "onViewCourseDetails", "Lkotlin/Function1;", "", "ApplicationDetailsScreen", "applicationId", "onNavigateBack", "viewModel", "Lcom/nammaskill/app/ui/applications/ApplicationViewModel;", "ApplicationHeader", "DetailItem", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "value", "DetailRow", "DocumentsList", "docs", "", "ProgressTimeline", "currentStatus", "SectionTitle", "title", "TimelineItem", "isCompleted", "", "isLast", "TrainingDetailsCard", "app_debug"})
public final class ApplicationDetailsScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void ApplicationDetailsScreen(int applicationId, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onViewCourseDetails, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.ui.applications.ApplicationViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ApplicationDetailsContent(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.dto.ApplicationDto application, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onViewCourseDetails) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ApplicationHeader(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.dto.ApplicationDto application) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void DetailRow(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.vector.ImageVector icon, @org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ProgressTimeline(@org.jetbrains.annotations.NotNull()
    java.lang.String currentStatus) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void TimelineItem(@org.jetbrains.annotations.NotNull()
    java.lang.String title, boolean isCompleted, boolean isLast) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void TrainingDetailsCard(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.dto.ApplicationDto application) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void DetailItem(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.vector.ImageVector icon, @org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void DocumentsList(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> docs) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ActionButtons(@org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onViewCourse) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void SectionTitle(@org.jetbrains.annotations.NotNull()
    java.lang.String title) {
    }
}