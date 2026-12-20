.class Lcom/app/framework/core/system/BProcessManagerService$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/IBinder$DeathRecipient;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/core/system/BProcessManagerService;->attachClientL(Lcom/app/framework/core/system/ProcessRecord;Landroid/os/IBinder;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/app/framework/core/system/BProcessManagerService;

.field final synthetic val$app:Lcom/app/framework/core/system/ProcessRecord;

.field final synthetic val$appThread:Landroid/os/IBinder;


# direct methods
.method public constructor <init>(Lcom/app/framework/core/system/BProcessManagerService;Lcom/app/framework/core/system/ProcessRecord;Landroid/os/IBinder;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/app/framework/core/system/BProcessManagerService$1;->this$0:Lcom/app/framework/core/system/BProcessManagerService;

    iput-object p2, p0, Lcom/app/framework/core/system/BProcessManagerService$1;->val$app:Lcom/app/framework/core/system/ProcessRecord;

    iput-object p3, p0, Lcom/app/framework/core/system/BProcessManagerService$1;->val$appThread:Landroid/os/IBinder;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public binderDied()V
    .locals 2

    iget-object v0, p0, Lcom/app/framework/core/system/BProcessManagerService$1;->val$app:Lcom/app/framework/core/system/ProcessRecord;

    iget-object v0, v0, Lcom/app/framework/core/system/ProcessRecord;->processName:Ljava/lang/String;

    iget-object v0, p0, Lcom/app/framework/core/system/BProcessManagerService$1;->val$appThread:Landroid/os/IBinder;

    const/4 v1, 0x0

    invoke-interface {v0, p0, v1}, Landroid/os/IBinder;->unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z

    iget-object v0, p0, Lcom/app/framework/core/system/BProcessManagerService$1;->this$0:Lcom/app/framework/core/system/BProcessManagerService;

    iget-object v1, p0, Lcom/app/framework/core/system/BProcessManagerService$1;->val$app:Lcom/app/framework/core/system/ProcessRecord;

    invoke-virtual {v0, v1}, Lcom/app/framework/core/system/BProcessManagerService;->onProcessDie(Lcom/app/framework/core/system/ProcessRecord;)V

    return-void
.end method
