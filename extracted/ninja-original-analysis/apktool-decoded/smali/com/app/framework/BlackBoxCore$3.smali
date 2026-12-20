.class Lcom/app/framework/BlackBoxCore$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/BlackBoxCore;->scheduleProcessRecovery(II)V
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

    iput-object p1, p0, Lcom/app/framework/BlackBoxCore$3;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    :try_start_0
    iget-object v0, p0, Lcom/app/framework/BlackBoxCore$3;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-static {v0}, Lcom/app/framework/BlackBoxCore;->OooOO0(Lcom/app/framework/BlackBoxCore;)V

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore$3;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-virtual {v0}, Lcom/app/framework/BlackBoxCore;->isMainProcess()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore$3;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-static {v0}, Lcom/app/framework/BlackBoxCore;->OooO(Lcom/app/framework/BlackBoxCore;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore$3;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-static {v0}, Lcom/app/framework/BlackBoxCore;->OooOO0o(Lcom/app/framework/BlackBoxCore;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_0
    :goto_0
    return-void
.end method
