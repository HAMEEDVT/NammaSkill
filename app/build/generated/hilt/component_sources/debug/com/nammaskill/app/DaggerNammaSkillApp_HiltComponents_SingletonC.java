package com.nammaskill.app;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.nammaskill.app.data.local.AppDatabase;
import com.nammaskill.app.data.local.ApplicationDao;
import com.nammaskill.app.data.local.CourseDao;
import com.nammaskill.app.data.local.FavoriteTradeManager;
import com.nammaskill.app.data.local.InterestDao;
import com.nammaskill.app.data.local.NotificationDao;
import com.nammaskill.app.data.local.UserDao;
import com.nammaskill.app.data.remote.api.ApplicationApi;
import com.nammaskill.app.data.remote.api.CenterApi;
import com.nammaskill.app.data.remote.api.CourseApi;
import com.nammaskill.app.data.remote.api.CourseDetailsApi;
import com.nammaskill.app.data.remote.api.InterestApi;
import com.nammaskill.app.data.remote.api.ProfileApi;
import com.nammaskill.app.data.repository.ApplicationRepository;
import com.nammaskill.app.data.repository.CenterRepository;
import com.nammaskill.app.data.repository.CourseBatchRepository;
import com.nammaskill.app.data.repository.CourseDetailsRepository;
import com.nammaskill.app.data.repository.CourseRepository;
import com.nammaskill.app.data.repository.InterestRepository;
import com.nammaskill.app.data.repository.NotificationRepository;
import com.nammaskill.app.data.repository.ProfileRepository;
import com.nammaskill.app.data.repository.UserRepository;
import com.nammaskill.app.di.AppModule_ProvideAppDatabaseFactory;
import com.nammaskill.app.di.AppModule_ProvideApplicationDaoFactory;
import com.nammaskill.app.di.AppModule_ProvideApplicationRepositoryFactory;
import com.nammaskill.app.di.AppModule_ProvideCenterRepositoryFactory;
import com.nammaskill.app.di.AppModule_ProvideCourseDaoFactory;
import com.nammaskill.app.di.AppModule_ProvideCourseRepositoryFactory;
import com.nammaskill.app.di.AppModule_ProvideFusedLocationProviderClientFactory;
import com.nammaskill.app.di.AppModule_ProvideInterestApiFactory;
import com.nammaskill.app.di.AppModule_ProvideInterestDaoFactory;
import com.nammaskill.app.di.AppModule_ProvideInterestRepositoryFactory;
import com.nammaskill.app.di.AppModule_ProvideNotificationDaoFactory;
import com.nammaskill.app.di.AppModule_ProvideNotificationRepositoryFactory;
import com.nammaskill.app.di.AppModule_ProvideUserDaoFactory;
import com.nammaskill.app.di.AppModule_ProvideUserRepositoryFactory;
import com.nammaskill.app.di.FirebaseModule_ProvideFirestoreFactory;
import com.nammaskill.app.di.NetworkModule_ProvideApplicationApiFactory;
import com.nammaskill.app.di.NetworkModule_ProvideCenterApiFactory;
import com.nammaskill.app.di.NetworkModule_ProvideCourseApiFactory;
import com.nammaskill.app.di.NetworkModule_ProvideCourseDetailsApiFactory;
import com.nammaskill.app.di.NetworkModule_ProvideFirebaseAuthFactory;
import com.nammaskill.app.di.NetworkModule_ProvideProfileApiFactory;
import com.nammaskill.app.di.NetworkModule_ProvideRetrofitFactory;
import com.nammaskill.app.service.MyFirebaseMessagingService;
import com.nammaskill.app.service.MyFirebaseMessagingService_MembersInjector;
import com.nammaskill.app.ui.applications.ApplicationViewModel;
import com.nammaskill.app.ui.applications.ApplicationViewModel_HiltModules;
import com.nammaskill.app.ui.apply.ApplyViewModel;
import com.nammaskill.app.ui.apply.ApplyViewModel_HiltModules;
import com.nammaskill.app.ui.course_batch.CourseBatchViewModel;
import com.nammaskill.app.ui.course_batch.CourseBatchViewModel_HiltModules;
import com.nammaskill.app.ui.course_details.CourseDetailsViewModel;
import com.nammaskill.app.ui.course_details.CourseDetailsViewModel_HiltModules;
import com.nammaskill.app.ui.courses.CourseViewModel;
import com.nammaskill.app.ui.courses.CourseViewModel_HiltModules;
import com.nammaskill.app.ui.home.HomeViewModel_HiltModules;
import com.nammaskill.app.ui.interest.InterestViewModel;
import com.nammaskill.app.ui.interest.InterestViewModel_HiltModules;
import com.nammaskill.app.ui.notification.NotificationViewModel;
import com.nammaskill.app.ui.notification.NotificationViewModel_HiltModules;
import com.nammaskill.app.ui.profile.ProfileViewModel_HiltModules;
import com.nammaskill.app.ui.screens.courses.CourseListViewModel;
import com.nammaskill.app.ui.screens.courses.CourseListViewModel_HiltModules;
import com.nammaskill.app.ui.screens.forgotpassword.ForgotPasswordViewModel;
import com.nammaskill.app.ui.screens.forgotpassword.ForgotPasswordViewModel_HiltModules;
import com.nammaskill.app.ui.screens.forgotpassword.ResetPasswordViewModel;
import com.nammaskill.app.ui.screens.forgotpassword.ResetPasswordViewModel_HiltModules;
import com.nammaskill.app.ui.screens.home.HomeViewModel;
import com.nammaskill.app.ui.screens.login.LoginViewModel;
import com.nammaskill.app.ui.screens.login.LoginViewModel_HiltModules;
import com.nammaskill.app.ui.screens.map.CenterMapViewModel;
import com.nammaskill.app.ui.screens.map.CenterMapViewModel_HiltModules;
import com.nammaskill.app.ui.screens.otplogin.OtpLoginViewModel;
import com.nammaskill.app.ui.screens.otplogin.OtpLoginViewModel_HiltModules;
import com.nammaskill.app.ui.screens.profile.ProfileViewModel;
import com.nammaskill.app.ui.screens.signup.SignupViewModel;
import com.nammaskill.app.ui.screens.signup.SignupViewModel_HiltModules;
import com.nammaskill.app.ui.screens.splash.SplashViewModel;
import com.nammaskill.app.ui.screens.splash.SplashViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import retrofit2.Retrofit;

@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class DaggerNammaSkillApp_HiltComponents_SingletonC {
  private DaggerNammaSkillApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public NammaSkillApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements NammaSkillApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public NammaSkillApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements NammaSkillApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public NammaSkillApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements NammaSkillApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public NammaSkillApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements NammaSkillApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public NammaSkillApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements NammaSkillApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public NammaSkillApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements NammaSkillApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public NammaSkillApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements NammaSkillApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public NammaSkillApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends NammaSkillApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends NammaSkillApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends NammaSkillApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends NammaSkillApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>builderWithExpectedSize(19).put(LazyClassKeyProvider.com_nammaskill_app_ui_applications_ApplicationViewModel, ApplicationViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_apply_ApplyViewModel, ApplyViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_map_CenterMapViewModel, CenterMapViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_course_batch_CourseBatchViewModel, CourseBatchViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_course_details_CourseDetailsViewModel, CourseDetailsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_courses_CourseListViewModel, CourseListViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_courses_CourseViewModel, CourseViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_forgotpassword_ForgotPasswordViewModel, ForgotPasswordViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_home_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_home_HomeViewModel, com.nammaskill.app.ui.screens.home.HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_interest_InterestViewModel, InterestViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_login_LoginViewModel, LoginViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_notification_NotificationViewModel, NotificationViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_otplogin_OtpLoginViewModel, OtpLoginViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_profile_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_profile_ProfileViewModel, com.nammaskill.app.ui.screens.profile.ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_forgotpassword_ResetPasswordViewModel, ResetPasswordViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_signup_SignupViewModel, SignupViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_splash_SplashViewModel, SplashViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_nammaskill_app_ui_screens_login_LoginViewModel = "com.nammaskill.app.ui.screens.login.LoginViewModel";

      static String com_nammaskill_app_ui_screens_profile_ProfileViewModel = "com.nammaskill.app.ui.screens.profile.ProfileViewModel";

      static String com_nammaskill_app_ui_profile_ProfileViewModel = "com.nammaskill.app.ui.profile.ProfileViewModel";

      static String com_nammaskill_app_ui_notification_NotificationViewModel = "com.nammaskill.app.ui.notification.NotificationViewModel";

      static String com_nammaskill_app_ui_screens_splash_SplashViewModel = "com.nammaskill.app.ui.screens.splash.SplashViewModel";

      static String com_nammaskill_app_ui_screens_otplogin_OtpLoginViewModel = "com.nammaskill.app.ui.screens.otplogin.OtpLoginViewModel";

      static String com_nammaskill_app_ui_applications_ApplicationViewModel = "com.nammaskill.app.ui.applications.ApplicationViewModel";

      static String com_nammaskill_app_ui_apply_ApplyViewModel = "com.nammaskill.app.ui.apply.ApplyViewModel";

      static String com_nammaskill_app_ui_screens_forgotpassword_ForgotPasswordViewModel = "com.nammaskill.app.ui.screens.forgotpassword.ForgotPasswordViewModel";

      static String com_nammaskill_app_ui_screens_home_HomeViewModel = "com.nammaskill.app.ui.screens.home.HomeViewModel";

      static String com_nammaskill_app_ui_screens_forgotpassword_ResetPasswordViewModel = "com.nammaskill.app.ui.screens.forgotpassword.ResetPasswordViewModel";

      static String com_nammaskill_app_ui_screens_signup_SignupViewModel = "com.nammaskill.app.ui.screens.signup.SignupViewModel";

      static String com_nammaskill_app_ui_home_HomeViewModel = "com.nammaskill.app.ui.home.HomeViewModel";

      static String com_nammaskill_app_ui_courses_CourseViewModel = "com.nammaskill.app.ui.courses.CourseViewModel";

      static String com_nammaskill_app_ui_course_details_CourseDetailsViewModel = "com.nammaskill.app.ui.course_details.CourseDetailsViewModel";

      static String com_nammaskill_app_ui_course_batch_CourseBatchViewModel = "com.nammaskill.app.ui.course_batch.CourseBatchViewModel";

      static String com_nammaskill_app_ui_interest_InterestViewModel = "com.nammaskill.app.ui.interest.InterestViewModel";

      static String com_nammaskill_app_ui_screens_courses_CourseListViewModel = "com.nammaskill.app.ui.screens.courses.CourseListViewModel";

      static String com_nammaskill_app_ui_screens_map_CenterMapViewModel = "com.nammaskill.app.ui.screens.map.CenterMapViewModel";

      @KeepFieldType
      LoginViewModel com_nammaskill_app_ui_screens_login_LoginViewModel2;

      @KeepFieldType
      ProfileViewModel com_nammaskill_app_ui_screens_profile_ProfileViewModel2;

      @KeepFieldType
      com.nammaskill.app.ui.profile.ProfileViewModel com_nammaskill_app_ui_profile_ProfileViewModel2;

      @KeepFieldType
      NotificationViewModel com_nammaskill_app_ui_notification_NotificationViewModel2;

      @KeepFieldType
      SplashViewModel com_nammaskill_app_ui_screens_splash_SplashViewModel2;

      @KeepFieldType
      OtpLoginViewModel com_nammaskill_app_ui_screens_otplogin_OtpLoginViewModel2;

      @KeepFieldType
      ApplicationViewModel com_nammaskill_app_ui_applications_ApplicationViewModel2;

      @KeepFieldType
      ApplyViewModel com_nammaskill_app_ui_apply_ApplyViewModel2;

      @KeepFieldType
      ForgotPasswordViewModel com_nammaskill_app_ui_screens_forgotpassword_ForgotPasswordViewModel2;

      @KeepFieldType
      HomeViewModel com_nammaskill_app_ui_screens_home_HomeViewModel2;

      @KeepFieldType
      ResetPasswordViewModel com_nammaskill_app_ui_screens_forgotpassword_ResetPasswordViewModel2;

      @KeepFieldType
      SignupViewModel com_nammaskill_app_ui_screens_signup_SignupViewModel2;

      @KeepFieldType
      com.nammaskill.app.ui.home.HomeViewModel com_nammaskill_app_ui_home_HomeViewModel2;

      @KeepFieldType
      CourseViewModel com_nammaskill_app_ui_courses_CourseViewModel2;

      @KeepFieldType
      CourseDetailsViewModel com_nammaskill_app_ui_course_details_CourseDetailsViewModel2;

      @KeepFieldType
      CourseBatchViewModel com_nammaskill_app_ui_course_batch_CourseBatchViewModel2;

      @KeepFieldType
      InterestViewModel com_nammaskill_app_ui_interest_InterestViewModel2;

      @KeepFieldType
      CourseListViewModel com_nammaskill_app_ui_screens_courses_CourseListViewModel2;

      @KeepFieldType
      CenterMapViewModel com_nammaskill_app_ui_screens_map_CenterMapViewModel2;
    }
  }

  private static final class ViewModelCImpl extends NammaSkillApp_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<ApplicationViewModel> applicationViewModelProvider;

    private Provider<ApplyViewModel> applyViewModelProvider;

    private Provider<CenterMapViewModel> centerMapViewModelProvider;

    private Provider<CourseBatchViewModel> courseBatchViewModelProvider;

    private Provider<CourseDetailsViewModel> courseDetailsViewModelProvider;

    private Provider<CourseListViewModel> courseListViewModelProvider;

    private Provider<CourseViewModel> courseViewModelProvider;

    private Provider<ForgotPasswordViewModel> forgotPasswordViewModelProvider;

    private Provider<com.nammaskill.app.ui.home.HomeViewModel> homeViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider2;

    private Provider<InterestViewModel> interestViewModelProvider;

    private Provider<LoginViewModel> loginViewModelProvider;

    private Provider<NotificationViewModel> notificationViewModelProvider;

    private Provider<OtpLoginViewModel> otpLoginViewModelProvider;

    private Provider<com.nammaskill.app.ui.profile.ProfileViewModel> profileViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider2;

    private Provider<ResetPasswordViewModel> resetPasswordViewModelProvider;

    private Provider<SignupViewModel> signupViewModelProvider;

    private Provider<SplashViewModel> splashViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private CourseDetailsRepository courseDetailsRepository() {
      return new CourseDetailsRepository(singletonCImpl.provideCourseDetailsApiProvider.get());
    }

    private ProfileRepository profileRepository() {
      return new ProfileRepository(singletonCImpl.provideProfileApiProvider.get(), singletonCImpl.provideUserDaoProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.applicationViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.applyViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.centerMapViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.courseBatchViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.courseDetailsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.courseListViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.courseViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.forgotPasswordViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.homeViewModelProvider2 = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.interestViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.loginViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
      this.notificationViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 12);
      this.otpLoginViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 13);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 14);
      this.profileViewModelProvider2 = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 15);
      this.resetPasswordViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 16);
      this.signupViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 17);
      this.splashViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 18);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(19).put(LazyClassKeyProvider.com_nammaskill_app_ui_applications_ApplicationViewModel, ((Provider) applicationViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_apply_ApplyViewModel, ((Provider) applyViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_map_CenterMapViewModel, ((Provider) centerMapViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_course_batch_CourseBatchViewModel, ((Provider) courseBatchViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_course_details_CourseDetailsViewModel, ((Provider) courseDetailsViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_courses_CourseListViewModel, ((Provider) courseListViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_courses_CourseViewModel, ((Provider) courseViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_forgotpassword_ForgotPasswordViewModel, ((Provider) forgotPasswordViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_home_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_home_HomeViewModel, ((Provider) homeViewModelProvider2)).put(LazyClassKeyProvider.com_nammaskill_app_ui_interest_InterestViewModel, ((Provider) interestViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_login_LoginViewModel, ((Provider) loginViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_notification_NotificationViewModel, ((Provider) notificationViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_otplogin_OtpLoginViewModel, ((Provider) otpLoginViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_profile_ProfileViewModel, ((Provider) profileViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_profile_ProfileViewModel, ((Provider) profileViewModelProvider2)).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_forgotpassword_ResetPasswordViewModel, ((Provider) resetPasswordViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_signup_SignupViewModel, ((Provider) signupViewModelProvider)).put(LazyClassKeyProvider.com_nammaskill_app_ui_screens_splash_SplashViewModel, ((Provider) splashViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_nammaskill_app_ui_notification_NotificationViewModel = "com.nammaskill.app.ui.notification.NotificationViewModel";

      static String com_nammaskill_app_ui_profile_ProfileViewModel = "com.nammaskill.app.ui.profile.ProfileViewModel";

      static String com_nammaskill_app_ui_screens_profile_ProfileViewModel = "com.nammaskill.app.ui.screens.profile.ProfileViewModel";

      static String com_nammaskill_app_ui_screens_map_CenterMapViewModel = "com.nammaskill.app.ui.screens.map.CenterMapViewModel";

      static String com_nammaskill_app_ui_course_batch_CourseBatchViewModel = "com.nammaskill.app.ui.course_batch.CourseBatchViewModel";

      static String com_nammaskill_app_ui_screens_signup_SignupViewModel = "com.nammaskill.app.ui.screens.signup.SignupViewModel";

      static String com_nammaskill_app_ui_screens_login_LoginViewModel = "com.nammaskill.app.ui.screens.login.LoginViewModel";

      static String com_nammaskill_app_ui_applications_ApplicationViewModel = "com.nammaskill.app.ui.applications.ApplicationViewModel";

      static String com_nammaskill_app_ui_screens_forgotpassword_ForgotPasswordViewModel = "com.nammaskill.app.ui.screens.forgotpassword.ForgotPasswordViewModel";

      static String com_nammaskill_app_ui_screens_courses_CourseListViewModel = "com.nammaskill.app.ui.screens.courses.CourseListViewModel";

      static String com_nammaskill_app_ui_screens_splash_SplashViewModel = "com.nammaskill.app.ui.screens.splash.SplashViewModel";

      static String com_nammaskill_app_ui_screens_forgotpassword_ResetPasswordViewModel = "com.nammaskill.app.ui.screens.forgotpassword.ResetPasswordViewModel";

      static String com_nammaskill_app_ui_course_details_CourseDetailsViewModel = "com.nammaskill.app.ui.course_details.CourseDetailsViewModel";

      static String com_nammaskill_app_ui_interest_InterestViewModel = "com.nammaskill.app.ui.interest.InterestViewModel";

      static String com_nammaskill_app_ui_courses_CourseViewModel = "com.nammaskill.app.ui.courses.CourseViewModel";

      static String com_nammaskill_app_ui_screens_home_HomeViewModel = "com.nammaskill.app.ui.screens.home.HomeViewModel";

      static String com_nammaskill_app_ui_apply_ApplyViewModel = "com.nammaskill.app.ui.apply.ApplyViewModel";

      static String com_nammaskill_app_ui_screens_otplogin_OtpLoginViewModel = "com.nammaskill.app.ui.screens.otplogin.OtpLoginViewModel";

      static String com_nammaskill_app_ui_home_HomeViewModel = "com.nammaskill.app.ui.home.HomeViewModel";

      @KeepFieldType
      NotificationViewModel com_nammaskill_app_ui_notification_NotificationViewModel2;

      @KeepFieldType
      com.nammaskill.app.ui.profile.ProfileViewModel com_nammaskill_app_ui_profile_ProfileViewModel2;

      @KeepFieldType
      ProfileViewModel com_nammaskill_app_ui_screens_profile_ProfileViewModel2;

      @KeepFieldType
      CenterMapViewModel com_nammaskill_app_ui_screens_map_CenterMapViewModel2;

      @KeepFieldType
      CourseBatchViewModel com_nammaskill_app_ui_course_batch_CourseBatchViewModel2;

      @KeepFieldType
      SignupViewModel com_nammaskill_app_ui_screens_signup_SignupViewModel2;

      @KeepFieldType
      LoginViewModel com_nammaskill_app_ui_screens_login_LoginViewModel2;

      @KeepFieldType
      ApplicationViewModel com_nammaskill_app_ui_applications_ApplicationViewModel2;

      @KeepFieldType
      ForgotPasswordViewModel com_nammaskill_app_ui_screens_forgotpassword_ForgotPasswordViewModel2;

      @KeepFieldType
      CourseListViewModel com_nammaskill_app_ui_screens_courses_CourseListViewModel2;

      @KeepFieldType
      SplashViewModel com_nammaskill_app_ui_screens_splash_SplashViewModel2;

      @KeepFieldType
      ResetPasswordViewModel com_nammaskill_app_ui_screens_forgotpassword_ResetPasswordViewModel2;

      @KeepFieldType
      CourseDetailsViewModel com_nammaskill_app_ui_course_details_CourseDetailsViewModel2;

      @KeepFieldType
      InterestViewModel com_nammaskill_app_ui_interest_InterestViewModel2;

      @KeepFieldType
      CourseViewModel com_nammaskill_app_ui_courses_CourseViewModel2;

      @KeepFieldType
      HomeViewModel com_nammaskill_app_ui_screens_home_HomeViewModel2;

      @KeepFieldType
      ApplyViewModel com_nammaskill_app_ui_apply_ApplyViewModel2;

      @KeepFieldType
      OtpLoginViewModel com_nammaskill_app_ui_screens_otplogin_OtpLoginViewModel2;

      @KeepFieldType
      com.nammaskill.app.ui.home.HomeViewModel com_nammaskill_app_ui_home_HomeViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.nammaskill.app.ui.applications.ApplicationViewModel 
          return (T) new ApplicationViewModel(singletonCImpl.provideApplicationRepositoryProvider.get());

          case 1: // com.nammaskill.app.ui.apply.ApplyViewModel 
          return (T) new ApplyViewModel(singletonCImpl.provideApplicationRepositoryProvider.get(), viewModelCImpl.courseDetailsRepository());

          case 2: // com.nammaskill.app.ui.screens.map.CenterMapViewModel 
          return (T) new CenterMapViewModel(singletonCImpl.provideCenterRepositoryProvider.get(), singletonCImpl.provideFusedLocationProviderClientProvider.get());

          case 3: // com.nammaskill.app.ui.course_batch.CourseBatchViewModel 
          return (T) new CourseBatchViewModel(singletonCImpl.courseBatchRepositoryProvider.get());

          case 4: // com.nammaskill.app.ui.course_details.CourseDetailsViewModel 
          return (T) new CourseDetailsViewModel(viewModelCImpl.courseDetailsRepository());

          case 5: // com.nammaskill.app.ui.screens.courses.CourseListViewModel 
          return (T) new CourseListViewModel(singletonCImpl.provideCourseRepositoryProvider.get());

          case 6: // com.nammaskill.app.ui.courses.CourseViewModel 
          return (T) new CourseViewModel(singletonCImpl.provideCourseRepositoryProvider.get(), viewModelCImpl.savedStateHandle);

          case 7: // com.nammaskill.app.ui.screens.forgotpassword.ForgotPasswordViewModel 
          return (T) new ForgotPasswordViewModel(singletonCImpl.provideUserRepositoryProvider.get());

          case 8: // com.nammaskill.app.ui.home.HomeViewModel 
          return (T) new com.nammaskill.app.ui.home.HomeViewModel(singletonCImpl.provideCourseRepositoryProvider.get(), singletonCImpl.provideUserRepositoryProvider.get());

          case 9: // com.nammaskill.app.ui.screens.home.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.provideUserRepositoryProvider.get(), singletonCImpl.provideCourseRepositoryProvider.get());

          case 10: // com.nammaskill.app.ui.interest.InterestViewModel 
          return (T) new InterestViewModel(singletonCImpl.provideInterestRepositoryProvider.get());

          case 11: // com.nammaskill.app.ui.screens.login.LoginViewModel 
          return (T) new LoginViewModel(singletonCImpl.provideUserRepositoryProvider.get());

          case 12: // com.nammaskill.app.ui.notification.NotificationViewModel 
          return (T) new NotificationViewModel(singletonCImpl.provideNotificationRepositoryProvider.get(), singletonCImpl.favoriteTradeManagerProvider.get());

          case 13: // com.nammaskill.app.ui.screens.otplogin.OtpLoginViewModel 
          return (T) new OtpLoginViewModel(singletonCImpl.provideFirebaseAuthProvider.get());

          case 14: // com.nammaskill.app.ui.profile.ProfileViewModel 
          return (T) new com.nammaskill.app.ui.profile.ProfileViewModel(viewModelCImpl.profileRepository(), singletonCImpl.provideUserRepositoryProvider.get());

          case 15: // com.nammaskill.app.ui.screens.profile.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.provideUserRepositoryProvider.get());

          case 16: // com.nammaskill.app.ui.screens.forgotpassword.ResetPasswordViewModel 
          return (T) new ResetPasswordViewModel(singletonCImpl.provideUserRepositoryProvider.get());

          case 17: // com.nammaskill.app.ui.screens.signup.SignupViewModel 
          return (T) new SignupViewModel(singletonCImpl.provideUserRepositoryProvider.get());

          case 18: // com.nammaskill.app.ui.screens.splash.SplashViewModel 
          return (T) new SplashViewModel(singletonCImpl.provideUserRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends NammaSkillApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends NammaSkillApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }

    @Override
    public void injectMyFirebaseMessagingService(
        MyFirebaseMessagingService myFirebaseMessagingService) {
      injectMyFirebaseMessagingService2(myFirebaseMessagingService);
    }

    @CanIgnoreReturnValue
    private MyFirebaseMessagingService injectMyFirebaseMessagingService2(
        MyFirebaseMessagingService instance) {
      MyFirebaseMessagingService_MembersInjector.injectRepository(instance, singletonCImpl.provideNotificationRepositoryProvider.get());
      return instance;
    }
  }

  private static final class SingletonCImpl extends NammaSkillApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<ApplicationApi> provideApplicationApiProvider;

    private Provider<AppDatabase> provideAppDatabaseProvider;

    private Provider<ApplicationDao> provideApplicationDaoProvider;

    private Provider<UserDao> provideUserDaoProvider;

    private Provider<ApplicationRepository> provideApplicationRepositoryProvider;

    private Provider<CourseDetailsApi> provideCourseDetailsApiProvider;

    private Provider<CenterApi> provideCenterApiProvider;

    private Provider<CenterRepository> provideCenterRepositoryProvider;

    private Provider<FusedLocationProviderClient> provideFusedLocationProviderClientProvider;

    private Provider<FirebaseFirestore> provideFirestoreProvider;

    private Provider<CourseBatchRepository> courseBatchRepositoryProvider;

    private Provider<CourseApi> provideCourseApiProvider;

    private Provider<CourseDao> provideCourseDaoProvider;

    private Provider<CourseRepository> provideCourseRepositoryProvider;

    private Provider<UserRepository> provideUserRepositoryProvider;

    private Provider<InterestApi> provideInterestApiProvider;

    private Provider<InterestDao> provideInterestDaoProvider;

    private Provider<InterestRepository> provideInterestRepositoryProvider;

    private Provider<NotificationDao> provideNotificationDaoProvider;

    private Provider<FavoriteTradeManager> favoriteTradeManagerProvider;

    private Provider<NotificationRepository> provideNotificationRepositoryProvider;

    private Provider<FirebaseAuth> provideFirebaseAuthProvider;

    private Provider<ProfileApi> provideProfileApiProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 2));
      this.provideApplicationApiProvider = DoubleCheck.provider(new SwitchingProvider<ApplicationApi>(singletonCImpl, 1));
      this.provideAppDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 4));
      this.provideApplicationDaoProvider = DoubleCheck.provider(new SwitchingProvider<ApplicationDao>(singletonCImpl, 3));
      this.provideUserDaoProvider = DoubleCheck.provider(new SwitchingProvider<UserDao>(singletonCImpl, 5));
      this.provideApplicationRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ApplicationRepository>(singletonCImpl, 0));
      this.provideCourseDetailsApiProvider = DoubleCheck.provider(new SwitchingProvider<CourseDetailsApi>(singletonCImpl, 6));
      this.provideCenterApiProvider = DoubleCheck.provider(new SwitchingProvider<CenterApi>(singletonCImpl, 8));
      this.provideCenterRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<CenterRepository>(singletonCImpl, 7));
      this.provideFusedLocationProviderClientProvider = DoubleCheck.provider(new SwitchingProvider<FusedLocationProviderClient>(singletonCImpl, 9));
      this.provideFirestoreProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFirestore>(singletonCImpl, 11));
      this.courseBatchRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<CourseBatchRepository>(singletonCImpl, 10));
      this.provideCourseApiProvider = DoubleCheck.provider(new SwitchingProvider<CourseApi>(singletonCImpl, 13));
      this.provideCourseDaoProvider = DoubleCheck.provider(new SwitchingProvider<CourseDao>(singletonCImpl, 14));
      this.provideCourseRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<CourseRepository>(singletonCImpl, 12));
      this.provideUserRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<UserRepository>(singletonCImpl, 15));
      this.provideInterestApiProvider = DoubleCheck.provider(new SwitchingProvider<InterestApi>(singletonCImpl, 17));
      this.provideInterestDaoProvider = DoubleCheck.provider(new SwitchingProvider<InterestDao>(singletonCImpl, 18));
      this.provideInterestRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<InterestRepository>(singletonCImpl, 16));
      this.provideNotificationDaoProvider = DoubleCheck.provider(new SwitchingProvider<NotificationDao>(singletonCImpl, 20));
      this.favoriteTradeManagerProvider = DoubleCheck.provider(new SwitchingProvider<FavoriteTradeManager>(singletonCImpl, 21));
      this.provideNotificationRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<NotificationRepository>(singletonCImpl, 19));
      this.provideFirebaseAuthProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseAuth>(singletonCImpl, 22));
      this.provideProfileApiProvider = DoubleCheck.provider(new SwitchingProvider<ProfileApi>(singletonCImpl, 23));
    }

    @Override
    public void injectNammaSkillApp(NammaSkillApp nammaSkillApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.nammaskill.app.data.repository.ApplicationRepository 
          return (T) AppModule_ProvideApplicationRepositoryFactory.provideApplicationRepository(singletonCImpl.provideApplicationApiProvider.get(), singletonCImpl.provideApplicationDaoProvider.get(), singletonCImpl.provideUserDaoProvider.get());

          case 1: // com.nammaskill.app.data.remote.api.ApplicationApi 
          return (T) NetworkModule_ProvideApplicationApiFactory.provideApplicationApi(singletonCImpl.provideRetrofitProvider.get());

          case 2: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit();

          case 3: // com.nammaskill.app.data.local.ApplicationDao 
          return (T) AppModule_ProvideApplicationDaoFactory.provideApplicationDao(singletonCImpl.provideAppDatabaseProvider.get());

          case 4: // com.nammaskill.app.data.local.AppDatabase 
          return (T) AppModule_ProvideAppDatabaseFactory.provideAppDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 5: // com.nammaskill.app.data.local.UserDao 
          return (T) AppModule_ProvideUserDaoFactory.provideUserDao(singletonCImpl.provideAppDatabaseProvider.get());

          case 6: // com.nammaskill.app.data.remote.api.CourseDetailsApi 
          return (T) NetworkModule_ProvideCourseDetailsApiFactory.provideCourseDetailsApi(singletonCImpl.provideRetrofitProvider.get());

          case 7: // com.nammaskill.app.data.repository.CenterRepository 
          return (T) AppModule_ProvideCenterRepositoryFactory.provideCenterRepository(singletonCImpl.provideCenterApiProvider.get());

          case 8: // com.nammaskill.app.data.remote.api.CenterApi 
          return (T) NetworkModule_ProvideCenterApiFactory.provideCenterApi(singletonCImpl.provideRetrofitProvider.get());

          case 9: // com.google.android.gms.location.FusedLocationProviderClient 
          return (T) AppModule_ProvideFusedLocationProviderClientFactory.provideFusedLocationProviderClient(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 10: // com.nammaskill.app.data.repository.CourseBatchRepository 
          return (T) new CourseBatchRepository(singletonCImpl.provideFirestoreProvider.get());

          case 11: // com.google.firebase.firestore.FirebaseFirestore 
          return (T) FirebaseModule_ProvideFirestoreFactory.provideFirestore();

          case 12: // com.nammaskill.app.data.repository.CourseRepository 
          return (T) AppModule_ProvideCourseRepositoryFactory.provideCourseRepository(singletonCImpl.provideCourseApiProvider.get(), singletonCImpl.provideCourseDaoProvider.get());

          case 13: // com.nammaskill.app.data.remote.api.CourseApi 
          return (T) NetworkModule_ProvideCourseApiFactory.provideCourseApi(singletonCImpl.provideRetrofitProvider.get());

          case 14: // com.nammaskill.app.data.local.CourseDao 
          return (T) AppModule_ProvideCourseDaoFactory.provideCourseDao(singletonCImpl.provideAppDatabaseProvider.get());

          case 15: // com.nammaskill.app.data.repository.UserRepository 
          return (T) AppModule_ProvideUserRepositoryFactory.provideUserRepository(singletonCImpl.provideUserDaoProvider.get());

          case 16: // com.nammaskill.app.data.repository.InterestRepository 
          return (T) AppModule_ProvideInterestRepositoryFactory.provideInterestRepository(singletonCImpl.provideInterestApiProvider.get(), singletonCImpl.provideInterestDaoProvider.get(), singletonCImpl.provideUserDaoProvider.get());

          case 17: // com.nammaskill.app.data.remote.api.InterestApi 
          return (T) AppModule_ProvideInterestApiFactory.provideInterestApi(singletonCImpl.provideRetrofitProvider.get());

          case 18: // com.nammaskill.app.data.local.InterestDao 
          return (T) AppModule_ProvideInterestDaoFactory.provideInterestDao(singletonCImpl.provideAppDatabaseProvider.get());

          case 19: // com.nammaskill.app.data.repository.NotificationRepository 
          return (T) AppModule_ProvideNotificationRepositoryFactory.provideNotificationRepository(singletonCImpl.provideNotificationDaoProvider.get(), singletonCImpl.provideFirestoreProvider.get(), singletonCImpl.favoriteTradeManagerProvider.get());

          case 20: // com.nammaskill.app.data.local.NotificationDao 
          return (T) AppModule_ProvideNotificationDaoFactory.provideNotificationDao(singletonCImpl.provideAppDatabaseProvider.get());

          case 21: // com.nammaskill.app.data.local.FavoriteTradeManager 
          return (T) new FavoriteTradeManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 22: // com.google.firebase.auth.FirebaseAuth 
          return (T) NetworkModule_ProvideFirebaseAuthFactory.provideFirebaseAuth();

          case 23: // com.nammaskill.app.data.remote.api.ProfileApi 
          return (T) NetworkModule_ProvideProfileApiFactory.provideProfileApi(singletonCImpl.provideRetrofitProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
