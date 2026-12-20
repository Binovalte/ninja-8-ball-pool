.class Lcom/app/framework/BlackBoxCore$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/BlackBoxCore;->scheduleDelayedServerRetry(Landroid/content/Intent;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/app/framework/BlackBoxCore;

.field final synthetic val$intent:Landroid/content/Intent;


# direct methods
.method public constructor <init>(Lcom/app/framework/BlackBoxCore;Landroid/content/Intent;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/app/framework/BlackBoxCore$9;->this$0:Lcom/app/framework/BlackBoxCore;

    iput-object p2, p0, Lcom/app/framework/BlackBoxCore$9;->val$intent:Landroid/content/Intent;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    :try_start_0
    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lcom/app/framework/BlackBoxCore$9;->val$intent:Landroid/content/Intent;

    invoke-static {v0, v1}, Lcom/ninja/engine/o0OOo00O;->OooO00o(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lcom/app/framework/BlackBoxCore$9;->val$intent:Landroid/content/Intent;

    invoke-virtual {v0, v1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore$9;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-static {v0}, Lcom/app/framework/BlackBoxCore;->OooOOO0(Lcom/app/framework/BlackBoxCore;)V

    :goto_1
    return-void
.end method
