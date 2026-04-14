package com.devhub.ui.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0010J\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0019R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00180\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"Lcom/devhub/ui/viewmodel/MainViewModel;", "Landroidx/lifecycle/ViewModel;", "commandManager", "Lcom/devhub/commands/CommandManager;", "executionManager", "Lcom/devhub/execution/ExecutionManager;", "stateManager", "Lcom/devhub/state/StateManager;", "outputManager", "Lcom/devhub/output/OutputManager;", "(Lcom/devhub/commands/CommandManager;Lcom/devhub/execution/ExecutionManager;Lcom/devhub/state/StateManager;Lcom/devhub/output/OutputManager;)V", "_logs", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/devhub/output/LogLine;", "commands", "Lcom/devhub/commands/Command;", "getCommands", "()Ljava/util/List;", "logs", "Lkotlinx/coroutines/flow/StateFlow;", "getLogs", "()Lkotlinx/coroutines/flow/StateFlow;", "processes", "", "", "Lcom/devhub/state/ProcessState;", "getProcesses", "clearLogs", "", "execute", "command", "stop", "commandId", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class MainViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.devhub.commands.CommandManager commandManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.devhub.execution.ExecutionManager executionManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.devhub.state.StateManager stateManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.devhub.output.OutputManager outputManager = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.devhub.commands.Command> commands = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.Map<java.lang.String, com.devhub.state.ProcessState>> processes = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.devhub.output.LogLine>> _logs = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.devhub.output.LogLine>> logs = null;
    
    @javax.inject.Inject()
    public MainViewModel(@org.jetbrains.annotations.NotNull()
    com.devhub.commands.CommandManager commandManager, @org.jetbrains.annotations.NotNull()
    com.devhub.execution.ExecutionManager executionManager, @org.jetbrains.annotations.NotNull()
    com.devhub.state.StateManager stateManager, @org.jetbrains.annotations.NotNull()
    com.devhub.output.OutputManager outputManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.devhub.commands.Command> getCommands() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.Map<java.lang.String, com.devhub.state.ProcessState>> getProcesses() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.devhub.output.LogLine>> getLogs() {
        return null;
    }
    
    public final void execute(@org.jetbrains.annotations.NotNull()
    com.devhub.commands.Command command) {
    }
    
    public final void stop(@org.jetbrains.annotations.NotNull()
    java.lang.String commandId) {
    }
    
    public final void clearLogs() {
    }
}