package com.nammaskill.app.ui.apply;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010@\u001a\u00020AJ\u0006\u0010B\u001a\u00020AJ\u001c\u0010C\u001a\u00020A2\u0006\u0010D\u001a\u00020\u000b2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020A0FR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R+\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00148F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R+\u0010\u001b\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00148F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R+\u0010\u001f\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00148F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\"\u0010\u0013\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R+\u0010#\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00148F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b&\u0010\u0013\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\u0017\u0010\'\u001a\b\u0012\u0004\u0012\u00020\t0(\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010)R+\u0010*\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b-\u0010\u0013\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010\u0011R+\u0010.\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00148F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b1\u0010\u0013\u001a\u0004\b/\u0010\u0017\"\u0004\b0\u0010\u0019R+\u00102\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00148F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b5\u0010\u0013\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010\u0019R+\u00106\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00148F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b9\u0010\u0013\u001a\u0004\b7\u0010\u0017\"\u0004\b8\u0010\u0019R+\u0010:\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b=\u0010\u0013\u001a\u0004\b;\u0010\u000f\"\u0004\b<\u0010\u0011R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000b0(\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010)\u00a8\u0006G"}, d2 = {"Lcom/nammaskill/app/ui/apply/ApplyViewModel;", "Landroidx/lifecycle/ViewModel;", "appRepository", "Lcom/nammaskill/app/data/repository/ApplicationRepository;", "courseRepository", "Lcom/nammaskill/app/data/repository/CourseDetailsRepository;", "(Lcom/nammaskill/app/data/repository/ApplicationRepository;Lcom/nammaskill/app/data/repository/CourseDetailsRepository;)V", "_isSubmitting", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_step", "", "<set-?>", "aadhaarUploaded", "getAadhaarUploaded", "()Z", "setAadhaarUploaded", "(Z)V", "aadhaarUploaded$delegate", "Landroidx/compose/runtime/MutableState;", "", "address", "getAddress", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "address$delegate", "email", "getEmail", "setEmail", "email$delegate", "fullName", "getFullName", "setFullName", "fullName$delegate", "highestQualification", "getHighestQualification", "setHighestQualification", "highestQualification$delegate", "isSubmitting", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "marksCardUploaded", "getMarksCardUploaded", "setMarksCardUploaded", "marksCardUploaded$delegate", "passingYear", "getPassingYear", "setPassingYear", "passingYear$delegate", "percentage", "getPercentage", "setPercentage", "percentage$delegate", "phoneNumber", "getPhoneNumber", "setPhoneNumber", "phoneNumber$delegate", "photoUploaded", "getPhotoUploaded", "setPhotoUploaded", "photoUploaded$delegate", "step", "getStep", "nextStep", "", "prevStep", "submitApplication", "courseId", "onSuccess", "Lkotlin/Function0;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ApplyViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.repository.ApplicationRepository appRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.repository.CourseDetailsRepository courseRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Integer> _step = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> step = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isSubmitting = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isSubmitting = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState fullName$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState phoneNumber$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState email$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState address$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState highestQualification$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState passingYear$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState percentage$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState aadhaarUploaded$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState marksCardUploaded$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState photoUploaded$delegate = null;
    
    @javax.inject.Inject()
    public ApplyViewModel(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.repository.ApplicationRepository appRepository, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.repository.CourseDetailsRepository courseRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getStep() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isSubmitting() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getFullName() {
        return null;
    }
    
    public final void setFullName(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPhoneNumber() {
        return null;
    }
    
    public final void setPhoneNumber(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getEmail() {
        return null;
    }
    
    public final void setEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getAddress() {
        return null;
    }
    
    public final void setAddress(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getHighestQualification() {
        return null;
    }
    
    public final void setHighestQualification(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPassingYear() {
        return null;
    }
    
    public final void setPassingYear(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPercentage() {
        return null;
    }
    
    public final void setPercentage(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    public final boolean getAadhaarUploaded() {
        return false;
    }
    
    public final void setAadhaarUploaded(boolean p0) {
    }
    
    public final boolean getMarksCardUploaded() {
        return false;
    }
    
    public final void setMarksCardUploaded(boolean p0) {
    }
    
    public final boolean getPhotoUploaded() {
        return false;
    }
    
    public final void setPhotoUploaded(boolean p0) {
    }
    
    public final void nextStep() {
    }
    
    public final void prevStep() {
    }
    
    public final void submitApplication(int courseId, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onSuccess) {
    }
}