package com.devhub.commands;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class CommandRepository_Factory implements Factory<CommandRepository> {
  private final Provider<Context> contextProvider;

  public CommandRepository_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public CommandRepository get() {
    return newInstance(contextProvider.get());
  }

  public static CommandRepository_Factory create(Provider<Context> contextProvider) {
    return new CommandRepository_Factory(contextProvider);
  }

  public static CommandRepository newInstance(Context context) {
    return new CommandRepository(context);
  }
}
