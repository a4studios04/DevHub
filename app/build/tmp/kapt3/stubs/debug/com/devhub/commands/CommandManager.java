package com.devhub.commands;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/devhub/commands/CommandManager;", "", "repository", "Lcom/devhub/commands/CommandRepository;", "stateManager", "Lcom/devhub/state/StateManager;", "(Lcom/devhub/commands/CommandRepository;Lcom/devhub/state/StateManager;)V", "json", "Lkotlinx/serialization/json/Json;", "evaluatePreCheck", "Lcom/devhub/commands/CommandManager$CheckResult;", "check", "Lcom/devhub/commands/PreCheck;", "getAllCommands", "", "Lcom/devhub/commands/Command;", "getByCategory", "category", "", "resolve", "Lcom/devhub/commands/CommandResolveResult;", "commandId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CheckResult", "app_debug"})
public final class CommandManager {
    @org.jetbrains.annotations.NotNull()
    private final com.devhub.commands.CommandRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.devhub.state.StateManager stateManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.serialization.json.Json json = null;
    
    @javax.inject.Inject()
    public CommandManager(@org.jetbrains.annotations.NotNull()
    com.devhub.commands.CommandRepository repository, @org.jetbrains.annotations.NotNull()
    com.devhub.state.StateManager stateManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.devhub.commands.Command> getAllCommands() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.devhub.commands.Command> getByCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String category) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object resolve(@org.jetbrains.annotations.NotNull()
    java.lang.String commandId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.devhub.commands.CommandResolveResult> $completion) {
        return null;
    }
    
    private final com.devhub.commands.CommandManager.CheckResult evaluatePreCheck(com.devhub.commands.PreCheck check) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2 = {"Lcom/devhub/commands/CommandManager$CheckResult;", "", "passed", "", "reason", "", "(ZLjava/lang/String;)V", "getPassed", "()Z", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
    static final class CheckResult {
        private final boolean passed = false;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String reason = null;
        
        public CheckResult(boolean passed, @org.jetbrains.annotations.NotNull()
        java.lang.String reason) {
            super();
        }
        
        public final boolean getPassed() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getReason() {
            return null;
        }
        
        public final boolean component1() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.devhub.commands.CommandManager.CheckResult copy(boolean passed, @org.jetbrains.annotations.NotNull()
        java.lang.String reason) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}