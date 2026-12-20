.class public final synthetic Lcom/ninja/engine/o0O0Oo0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/app/framework/app/BActivityThread;

.field public final synthetic OooOo00:Lcom/app/framework/entity/am/ReceiverData;


# direct methods
.method public synthetic constructor <init>(Lcom/app/framework/app/BActivityThread;Lcom/app/framework/entity/am/ReceiverData;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0O0Oo0;->OooOOoo:Lcom/app/framework/app/BActivityThread;

    iput-object p2, p0, Lcom/ninja/engine/o0O0Oo0;->OooOo00:Lcom/app/framework/entity/am/ReceiverData;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0Oo0;->OooOOoo:Lcom/app/framework/app/BActivityThread;

    iget-object v1, p0, Lcom/ninja/engine/o0O0Oo0;->OooOo00:Lcom/app/framework/entity/am/ReceiverData;

    invoke-static {v0, v1}, Lcom/app/framework/app/BActivityThread;->OooO0Oo(Lcom/app/framework/app/BActivityThread;Lcom/app/framework/entity/am/ReceiverData;)V

    return-void
.end method
