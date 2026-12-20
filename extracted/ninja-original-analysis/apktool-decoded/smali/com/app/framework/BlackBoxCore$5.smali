.class Lcom/app/framework/BlackBoxCore$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/BlackBoxCore;->startAnrWatchdog(Landroid/content/Context;)V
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

    iput-object p1, p0, Lcom/app/framework/BlackBoxCore$5;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore$5;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-static {v0, v1, v2}, Lcom/app/framework/BlackBoxCore;->OooO0oo(Lcom/app/framework/BlackBoxCore;J)V

    iget-object v0, p0, Lcom/app/framework/BlackBoxCore$5;->this$0:Lcom/app/framework/BlackBoxCore;

    invoke-static {v0}, Lcom/app/framework/BlackBoxCore;->OooO0oO(Lcom/app/framework/BlackBoxCore;)Landroid/os/Handler;

    move-result-object v0

    const-wide/16 v1, 0x3e8

    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
