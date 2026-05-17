package com.nammaskill.app.ui.course_batch;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a,\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a\"\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007\u001a4\u0010\u000e\u001a\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007\u001a\u0012\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\rH\u0007\u001a\u001a\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007\u001a\b\u0010\u0016\u001a\u00020\u0001H\u0007\u001a\b\u0010\u0017\u001a\u00020\u0001H\u0007\u00a8\u0006\u0018"}, d2 = {"BatchCard", "", "batch", "Lcom/nammaskill/app/data/model/CourseBatch;", "onApplyClick", "Lkotlin/Function0;", "onInterestClick", "BatchInfoIcon", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "text", "", "modifier", "Landroidx/compose/ui/Modifier;", "CourseBatchScreen", "onNavigateBack", "Lkotlin/Function1;", "viewModel", "Lcom/nammaskill/app/ui/course_batch/CourseBatchViewModel;", "EmptyBatchState", "ErrorState", "message", "ShimmerBatchItem", "ShimmerBatchList", "app_debug"})
public final class CourseBatchScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void CourseBatchScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.nammaskill.app.data.model.CourseBatch, kotlin.Unit> onInterestClick, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.ui.course_batch.CourseBatchViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void BatchCard(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.model.CourseBatch batch, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onApplyClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onInterestClick) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void BatchInfoIcon(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.vector.ImageVector icon, @org.jetbrains.annotations.NotNull()
    java.lang.String text, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ShimmerBatchList() {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ShimmerBatchItem() {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void EmptyBatchState(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ErrorState(@org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
}