.class public interface abstract Lcom/app/framework/utils/DexFileRecovery$RecoveryStrategy;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/utils/DexFileRecovery;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "RecoveryStrategy"
.end annotation


# virtual methods
.method public abstract attemptRecovery(Ljava/lang/String;)Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;
.end method

.method public abstract getName()Ljava/lang/String;
.end method

.method public abstract getPriority()I
.end method
