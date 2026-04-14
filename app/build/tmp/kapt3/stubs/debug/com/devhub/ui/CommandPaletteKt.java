package com.devhub.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001aR\u0010\t\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00102\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0010H\u0007\u001a\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0007\u00a8\u0006\u0012"}, d2 = {"CommandCard", "", "command", "Lcom/devhub/commands/Command;", "status", "Lcom/devhub/state/ProcessStatus;", "onExecute", "Lkotlin/Function0;", "onStop", "CommandPalette", "commands", "", "processes", "", "", "Lcom/devhub/state/ProcessState;", "Lkotlin/Function1;", "StatusChip", "app_debug"})
public final class CommandPaletteKt {
    
    @androidx.compose.runtime.Composable()
    public static final void CommandPalette(@org.jetbrains.annotations.NotNull()
    java.util.List<com.devhub.commands.Command> commands, @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, com.devhub.state.ProcessState> processes, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.devhub.commands.Command, kotlin.Unit> onExecute, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onStop) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CommandCard(@org.jetbrains.annotations.NotNull()
    com.devhub.commands.Command command, @org.jetbrains.annotations.NotNull()
    com.devhub.state.ProcessStatus status, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onExecute, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onStop) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void StatusChip(@org.jetbrains.annotations.NotNull()
    com.devhub.state.ProcessStatus status) {
    }
}