.class Lcom/app/framework/BlackBoxCore$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/BlackBoxCore;->scheduleServerProcessRecovery(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/app/framework/BlackBoxCore;


# direct methods
.method public constructor <init>(Lcom/app/framework/BlackBoxCore;)V
    .locals 0

    iput-object p1, p0, Lcom/app/framework/BlackBoxCore$7;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    :try_start_0
    iget-object v0, p0, Lcom/app/framework/BlackBoxCore$7;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-static {v0}, Lcom/app/framework/BlackBoxCore;->OooOO0O(Lcom/app/framework/BlackBoxCore;)V

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore$7;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-virtual {v0}, Lcom/app/framework/BlackBoxCore;->isServerProcess()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore$7;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-static {v0}, Lcom/app/framework/BlackBoxCore;->OooO0o(Lcom/app/framework/BlackBoxCore;)Lcom/app/framework/app/configuration/ClientConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Lcom/app/framework/app/configuration/ClientConfiguration;->isEnableDaemonService()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/app/framework/core/system/DaemonService;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, v0}, Lcom/ninja/engine/o0OOo00O;->OooO00o(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_1
    :goto_1
    return-void
.end method
