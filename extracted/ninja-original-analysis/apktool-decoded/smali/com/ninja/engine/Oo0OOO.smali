.class public final synthetic Lcom/ninja/engine/Oo0OOO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/OO0O00O$OooOOO;

.field public final synthetic OooOo0:I

.field public final synthetic OooOo00:Ljava/util/concurrent/Executor;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/OO0O00O$OooOOO;Ljava/util/concurrent/Executor;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/Oo0OOO;->OooOOoo:Lcom/ninja/engine/OO0O00O$OooOOO;

    iput-object p2, p0, Lcom/ninja/engine/Oo0OOO;->OooOo00:Ljava/util/concurrent/Executor;

    iput p3, p0, Lcom/ninja/engine/Oo0OOO;->OooOo0:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oo0OOO;->OooOOoo:Lcom/ninja/engine/OO0O00O$OooOOO;

    iget-object v1, p0, Lcom/ninja/engine/Oo0OOO;->OooOo00:Ljava/util/concurrent/Executor;

    iget v2, p0, Lcom/ninja/engine/Oo0OOO;->OooOo0:I

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/OO0O00O$OooOOO;->OooO0O0(Lcom/ninja/engine/OO0O00O$OooOOO;Ljava/util/concurrent/Executor;I)V

    return-void
.end method
