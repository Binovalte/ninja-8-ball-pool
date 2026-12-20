.class public Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/utils/DexFileRecovery;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RecoveryResult"
.end annotation


# instance fields
.field public final errorMessage:Ljava/lang/String;

.field public final recoveredFilePath:Ljava/lang/String;

.field public final recoveryMethod:Ljava/lang/String;

.field public final success:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->recoveredFilePath:Ljava/lang/String;

    iput-object v0, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->recoveryMethod:Ljava/lang/String;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->success:Z

    iput-object p1, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->errorMessage:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->recoveredFilePath:Ljava/lang/String;

    iput-object p2, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->recoveryMethod:Ljava/lang/String;

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->success:Z

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->errorMessage:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 2

    iget-boolean v0, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->success:Z

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Recovery successful via "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->recoveryMethod:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->recoveredFilePath:Ljava/lang/String;

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Recovery failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/app/framework/utils/DexFileRecovery$RecoveryResult;->errorMessage:Ljava/lang/String;

    goto :goto_0
.end method
