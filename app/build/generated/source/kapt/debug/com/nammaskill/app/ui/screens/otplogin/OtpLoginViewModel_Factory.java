package com.nammaskill.app.ui.screens.otplogin;

import com.google.firebase.auth.FirebaseAuth;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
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
public final class OtpLoginViewModel_Factory implements Factory<OtpLoginViewModel> {
  private final Provider<FirebaseAuth> authProvider;

  public OtpLoginViewModel_Factory(Provider<FirebaseAuth> authProvider) {
    this.authProvider = authProvider;
  }

  @Override
  public OtpLoginViewModel get() {
    return newInstance(authProvider.get());
  }

  public static OtpLoginViewModel_Factory create(Provider<FirebaseAuth> authProvider) {
    return new OtpLoginViewModel_Factory(authProvider);
  }

  public static OtpLoginViewModel newInstance(FirebaseAuth auth) {
    return new OtpLoginViewModel(auth);
  }
}
