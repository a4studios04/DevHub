package com.devhub.ui.viewmodel;

import com.devhub.commands.CommandManager;
import com.devhub.execution.ExecutionManager;
import com.devhub.output.OutputManager;
import com.devhub.state.StateManager;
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
public final class MainViewModel_Factory implements Factory<MainViewModel> {
  private final Provider<CommandManager> commandManagerProvider;

  private final Provider<ExecutionManager> executionManagerProvider;

  private final Provider<StateManager> stateManagerProvider;

  private final Provider<OutputManager> outputManagerProvider;

  public MainViewModel_Factory(Provider<CommandManager> commandManagerProvider,
      Provider<ExecutionManager> executionManagerProvider,
      Provider<StateManager> stateManagerProvider, Provider<OutputManager> outputManagerProvider) {
    this.commandManagerProvider = commandManagerProvider;
    this.executionManagerProvider = executionManagerProvider;
    this.stateManagerProvider = stateManagerProvider;
    this.outputManagerProvider = outputManagerProvider;
  }

  @Override
  public MainViewModel get() {
    return newInstance(commandManagerProvider.get(), executionManagerProvider.get(), stateManagerProvider.get(), outputManagerProvider.get());
  }

  public static MainViewModel_Factory create(Provider<CommandManager> commandManagerProvider,
      Provider<ExecutionManager> executionManagerProvider,
      Provider<StateManager> stateManagerProvider, Provider<OutputManager> outputManagerProvider) {
    return new MainViewModel_Factory(commandManagerProvider, executionManagerProvider, stateManagerProvider, outputManagerProvider);
  }

  public static MainViewModel newInstance(CommandManager commandManager,
      ExecutionManager executionManager, StateManager stateManager, OutputManager outputManager) {
    return new MainViewModel(commandManager, executionManager, stateManager, outputManager);
  }
}
