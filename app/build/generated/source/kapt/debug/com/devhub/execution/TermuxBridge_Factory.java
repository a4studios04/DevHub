package com.devhub.execution;

import android.content.Context;
import com.devhub.output.OutputManager;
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
public final class TermuxBridge_Factory implements Factory<TermuxBridge> {
  private final Provider<Context> contextProvider;

  private final Provider<OutputManager> outputManagerProvider;

  public TermuxBridge_Factory(Provider<Context> contextProvider,
      Provider<OutputManager> outputManagerProvider) {
    this.contextProvider = contextProvider;
    this.outputManagerProvider = outputManagerProvider;
  }

  @Override
  public TermuxBridge get() {
    return newInstance(contextProvider.get(), outputManagerProvider.get());
  }

  public static TermuxBridge_Factory create(Provider<Context> contextProvider,
      Provider<OutputManager> outputManagerProvider) {
    return new TermuxBridge_Factory(contextProvider, outputManagerProvider);
  }

  public static TermuxBridge newInstance(Context context, OutputManager outputManager) {
    return new TermuxBridge(context, outputManager);
  }
}
