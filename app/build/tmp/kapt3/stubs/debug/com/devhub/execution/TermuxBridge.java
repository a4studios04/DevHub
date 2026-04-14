package com.devhub.execution;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002J\u0016\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/devhub/execution/TermuxBridge;", "", "context", "Landroid/content/Context;", "outputManager", "Lcom/devhub/output/OutputManager;", "(Landroid/content/Context;Lcom/devhub/output/OutputManager;)V", "execute", "", "command", "", "workdir", "background", "", "resultKey", "resolveExecutable", "cmd", "runAndCapture", "app_debug"})
public final class TermuxBridge {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.devhub.output.OutputManager outputManager = null;
    
    @javax.inject.Inject()
    public TermuxBridge(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.devhub.output.OutputManager outputManager) {
        super();
    }
    
    /**
     * Executes a shell command in Termux.
     *
     * @param command  Full shell command string, e.g. "python /data/server.py"
     * @param workdir  Working directory inside Termux home, default is "~"
     * @param background  true = no Termux terminal session opened
     * @param resultKey  Unique key used to match the broadcast result callback
     */
    public final void execute(@org.jetbrains.annotations.NotNull()
    java.lang.String command, @org.jetbrains.annotations.NotNull()
    java.lang.String workdir, boolean background, @org.jetbrains.annotations.Nullable()
    java.lang.String resultKey) {
    }
    
    /**
     * Convenience: run a one-shot command and capture output via broadcast.
     * The TermuxOutputReceiver must be registered before calling this.
     */
    public final void runAndCapture(@org.jetbrains.annotations.NotNull()
    java.lang.String command, @org.jetbrains.annotations.NotNull()
    java.lang.String resultKey) {
    }
    
    /**
     * Map bare command names to their Termux-home binary path
     */
    private final java.lang.String resolveExecutable(java.lang.String cmd) {
        return null;
    }
}