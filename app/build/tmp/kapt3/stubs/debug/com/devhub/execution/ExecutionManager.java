package com.devhub.execution;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J,\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u001b"}, d2 = {"Lcom/devhub/execution/ExecutionManager;", "", "termuxBridge", "Lcom/devhub/execution/TermuxBridge;", "stateManager", "Lcom/devhub/state/StateManager;", "outputManager", "Lcom/devhub/output/OutputManager;", "(Lcom/devhub/execution/TermuxBridge;Lcom/devhub/state/StateManager;Lcom/devhub/output/OutputManager;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "execute", "", "command", "Lcom/devhub/commands/Command;", "executeSimple", "executeWorkflow", "runStep", "Lkotlin/Result;", "step", "Lcom/devhub/commands/WorkflowStep;", "source", "", "runStep-0E7RQCE", "(Lcom/devhub/commands/WorkflowStep;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "commandId", "app_debug"})
public final class ExecutionManager {
    @org.jetbrains.annotations.NotNull()
    private final com.devhub.execution.TermuxBridge termuxBridge = null;
    @org.jetbrains.annotations.NotNull()
    private final com.devhub.state.StateManager stateManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.devhub.output.OutputManager outputManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope scope = null;
    
    @javax.inject.Inject()
    public ExecutionManager(@org.jetbrains.annotations.NotNull()
    com.devhub.execution.TermuxBridge termuxBridge, @org.jetbrains.annotations.NotNull()
    com.devhub.state.StateManager stateManager, @org.jetbrains.annotations.NotNull()
    com.devhub.output.OutputManager outputManager) {
        super();
    }
    
    public final void execute(@org.jetbrains.annotations.NotNull()
    com.devhub.commands.Command command) {
    }
    
    public final void stop(@org.jetbrains.annotations.NotNull()
    java.lang.String commandId) {
    }
    
    private final void executeSimple(com.devhub.commands.Command command) {
    }
    
    private final void executeWorkflow(com.devhub.commands.Command command) {
    }
}