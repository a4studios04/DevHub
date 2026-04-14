package com.devhub.output;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class OutputManager_Factory implements Factory<OutputManager> {
  @Override
  public OutputManager get() {
    return newInstance();
  }

  public static OutputManager_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static OutputManager newInstance() {
    return new OutputManager();
  }

  private static final class InstanceHolder {
    private static final OutputManager_Factory INSTANCE = new OutputManager_Factory();
  }
}
