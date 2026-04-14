package com.devhub.commands;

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
public final class CommandManager_Factory implements Factory<CommandManager> {
  private final Provider<CommandRepository> repositoryProvider;

  private final Provider<StateManager> stateManagerProvider;

  public CommandManager_Factory(Provider<CommandRepository> repositoryProvider,
      Provider<StateManager> stateManagerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.stateManagerProvider = stateManagerProvider;
  }

  @Override
  public CommandManager get() {
    return newInstance(repositoryProvider.get(), stateManagerProvider.get());
  }

  public static CommandManager_Factory create(Provider<CommandRepository> repositoryProvider,
      Provider<StateManager> stateManagerProvider) {
    return new CommandManager_Factory(repositoryProvider, stateManagerProvider);
  }

  public static CommandManager newInstance(CommandRepository repository,
      StateManager stateManager) {
    return new CommandManager(repository, stateManager);
  }
}
