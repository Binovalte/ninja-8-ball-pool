.class public Lcom/ninja/engine/q1$OooO0OO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/OnBackAnimationCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/q1$OooO0OO;->OooO0OO(Lcom/ninja/engine/p1;)Landroid/window/OnBackInvokedCallback;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/p1;

.field public final synthetic OooO0O0:Lcom/ninja/engine/q1$OooO0OO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/q1$OooO0OO;Lcom/ninja/engine/p1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/q1$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/q1$OooO0OO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/q1$OooO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/p1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onBackCancelled()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q1$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/q1$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/q1$OooO0O0;->OooO0Oo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/q1$OooO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/p1;

    .line 11
    .line 12
    invoke-interface {v0}, Lcom/ninja/engine/p1;->OooO0o()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onBackInvoked()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q1$OooO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/p1;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/p1;->OooO0OO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onBackProgressed(Landroid/window/BackEvent;)V
    .locals 2
    .param p1    # Landroid/window/BackEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q1$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/q1$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/q1$OooO0O0;->OooO0Oo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/q1$OooO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/p1;

    .line 11
    .line 12
    new-instance v1, Lcom/ninja/engine/o0O0oOO0;

    .line 13
    .line 14
    invoke-direct {v1, p1}, Lcom/ninja/engine/o0O0oOO0;-><init>(Landroid/window/BackEvent;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Lcom/ninja/engine/p1;->OooO0o0(Lcom/ninja/engine/o0O0oOO0;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onBackStarted(Landroid/window/BackEvent;)V
    .locals 2
    .param p1    # Landroid/window/BackEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q1$OooO0OO$OooO00o;->OooO0O0:Lcom/ninja/engine/q1$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/q1$OooO0O0;->OooO0Oo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/q1$OooO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/p1;

    .line 11
    .line 12
    new-instance v1, Lcom/ninja/engine/o0O0oOO0;

    .line 13
    .line 14
    invoke-direct {v1, p1}, Lcom/ninja/engine/o0O0oOO0;-><init>(Landroid/window/BackEvent;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Lcom/ninja/engine/p1;->OooO0oO(Lcom/ninja/engine/o0O0oOO0;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
