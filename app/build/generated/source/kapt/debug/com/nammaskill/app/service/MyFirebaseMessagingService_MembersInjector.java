package com.nammaskill.app.service;

import com.nammaskill.app.data.repository.NotificationRepository;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class MyFirebaseMessagingService_MembersInjector implements MembersInjector<MyFirebaseMessagingService> {
  private final Provider<NotificationRepository> repositoryProvider;

  public MyFirebaseMessagingService_MembersInjector(
      Provider<NotificationRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  public static MembersInjector<MyFirebaseMessagingService> create(
      Provider<NotificationRepository> repositoryProvider) {
    return new MyFirebaseMessagingService_MembersInjector(repositoryProvider);
  }

  @Override
  public void injectMembers(MyFirebaseMessagingService instance) {
    injectRepository(instance, repositoryProvider.get());
  }

  @InjectedFieldSignature("com.nammaskill.app.service.MyFirebaseMessagingService.repository")
  public static void injectRepository(MyFirebaseMessagingService instance,
      NotificationRepository repository) {
    instance.repository = repository;
  }
}
