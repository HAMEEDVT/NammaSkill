package com.nammaskill.app.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class CourseBatchRepository_Factory implements Factory<CourseBatchRepository> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  public CourseBatchRepository_Factory(Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public CourseBatchRepository get() {
    return newInstance(firestoreProvider.get());
  }

  public static CourseBatchRepository_Factory create(
      Provider<FirebaseFirestore> firestoreProvider) {
    return new CourseBatchRepository_Factory(firestoreProvider);
  }

  public static CourseBatchRepository newInstance(FirebaseFirestore firestore) {
    return new CourseBatchRepository(firestore);
  }
}
