package com.devhub.state;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006J\u001a\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006J\u0016\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006J\u000e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006J(\u0010\u0019\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0016\u0010\u001a\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001bH\u0002R \u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u001c"}, d2 = {"Lcom/devhub/state/StateManager;", "", "()V", "_processes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "Lcom/devhub/state/ProcessState;", "processes", "Lkotlinx/coroutines/flow/StateFlow;", "getProcesses", "()Lkotlinx/coroutines/flow/StateFlow;", "clear", "", "id", "getStatus", "Lcom/devhub/state/ProcessStatus;", "isRunning", "", "markError", "markRunning", "pid", "markStarting", "name", "markStopped", "update", "transform", "Lkotlin/Function1;", "app_debug"})
public final class StateManager {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.Map<java.lang.String, com.devhub.state.ProcessState>> _processes = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.Map<java.lang.String, com.devhub.state.ProcessState>> processes = null;
    
    @javax.inject.Inject()
    public StateManager() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.Map<java.lang.String, com.devhub.state.ProcessState>> getProcesses() {
        return null;
    }
    
    public final void markStarting(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String name) {
    }
    
    public final void markRunning(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    java.lang.String pid) {
    }
    
    public final void markStopped(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void markError(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final boolean isRunning(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.devhub.state.ProcessStatus getStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
        return null;
    }
    
    public final void clear(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    private final void update(java.lang.String id, kotlin.jvm.functions.Function1<? super com.devhub.state.ProcessState, com.devhub.state.ProcessState> transform) {
    }
}