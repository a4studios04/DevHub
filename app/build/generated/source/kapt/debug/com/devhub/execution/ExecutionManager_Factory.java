package com.devhub.execution;

import com.devhub.output.OutputManager;
import com.devhub.state.StateManager;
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
public final class ExecutionManager_Factory implements Factory<ExecutionManager> {
  private final Provider<TermuxBridge> termuxBridgeProvider;

  private final Provider<StateManager> stateManagerProvider;

  private final Provider<OutputManager> outputManagerProvider;

  public ExecutionManager_Factory(Provider<TermuxBridge> termuxBridgeProvider,
      Provider<StateManager> stateManagerProvider, Provider<OutputManager> outputManagerProvider) {
    this.termuxBridgeProvider = termuxBridgeProvider;
    this.stateManagerProvider = stateManagerProvider;
    this.outputManagerProvider = outputManagerProvider;
  }

  @Override
  public ExecutionManager get() {
    return newInstance(termuxBridgeProvider.get(), stateManagerProvider.get(), outputManagerProvider.get());
  }

  public static ExecutionManager_Factory create(Provider<TermuxBridge> termuxBridgeProvider,
      Provider<StateManager> stateManagerProvider, Provider<OutputManager> outputManagerProvider) {
    return new ExecutionManager_Factory(termuxBridgeProvider, stateManagerProvider, outputManagerProvider);
  }

  public static ExecutionManager newInstance(TermuxBridge termuxBridge, StateManager stateManager,
      OutputManager outputManager) {
    return new ExecutionManager(termuxBridge, stateManager, outputManager);
  }
}
