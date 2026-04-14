package com.devhub.commands;

@kotlinx.serialization.Serializable()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\b"}, d2 = {"Lcom/devhub/commands/PreCheckType;", "", "(Ljava/lang/String;I)V", "PROCESS_RUNNING", "PROCESS_NOT_RUNNING", "FILE_EXISTS", "PORT_OPEN", "Companion", "app_debug"})
public enum PreCheckType {
    /*public static final*/ PROCESS_RUNNING /* = new PROCESS_RUNNING() */,
    /*public static final*/ PROCESS_NOT_RUNNING /* = new PROCESS_NOT_RUNNING() */,
    /*public static final*/ FILE_EXISTS /* = new FILE_EXISTS() */,
    /*public static final*/ PORT_OPEN /* = new PORT_OPEN() */;
    @org.jetbrains.annotations.NotNull()
    public static final com.devhub.commands.PreCheckType.Companion Companion = null;
    
    PreCheckType() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.devhub.commands.PreCheckType> getEntries() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u00c6\u0001\u00a8\u0006\u0006"}, d2 = {"Lcom/devhub/commands/PreCheckType$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/devhub/commands/PreCheckType;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.serialization.KSerializer<com.devhub.commands.PreCheckType> serializer() {
            return null;
        }
    }
}