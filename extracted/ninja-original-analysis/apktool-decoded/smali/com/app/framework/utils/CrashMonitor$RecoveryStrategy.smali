.class public interface abstract Lcom/app/framework/utils/CrashMonitor$RecoveryStrategy;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/utils/CrashMonitor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "RecoveryStrategy"
.end annotation


# virtual methods
.method public abstract attemptRecovery(Lcom/app/framework/utils/CrashMonitor$CrashInfo;)Z
.end method

.method public abstract canHandle(Ljava/lang/String;Ljava/lang/String;)Z
.end method

.method public abstract getName()Ljava/lang/String;
.end method

.method public abstract getPriority()I
.end method
