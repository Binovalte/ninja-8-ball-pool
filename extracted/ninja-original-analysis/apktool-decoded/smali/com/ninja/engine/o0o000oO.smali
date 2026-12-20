.class public Lcom/ninja/engine/o0o000oO;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oo00oOOO$OooO0Oo;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Ljava/util/concurrent/Executor;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo00oOOO$OooO0Oo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oo00oOOO$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {}, Lcom/ninja/engine/o0o000oo;->OooO00o()Landroid/os/Handler;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/Pl;->OooO0O0(Landroid/os/Handler;)Ljava/util/concurrent/Executor;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/o0o000oO;-><init>(Lcom/ninja/engine/oo00oOOO$OooO0Oo;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oo00oOOO$OooO0Oo;Ljava/util/concurrent/Executor;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oo00oOOO$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0o000oO;->OooO00o:Lcom/ninja/engine/oo00oOOO$OooO0Oo;

    iput-object p2, p0, Lcom/ninja/engine/o0o000oO;->OooO0O0:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final OooO00o(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000oO;->OooO00o:Lcom/ninja/engine/oo00oOOO$OooO0Oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o0o000oO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    new-instance v2, Lcom/ninja/engine/o0o000oO$OooO0O0;

    .line 6
    .line 7
    invoke-direct {v2, p0, v0, p1}, Lcom/ninja/engine/o0o000oO$OooO0O0;-><init>(Lcom/ninja/engine/o0o000oO;Lcom/ninja/engine/oo00oOOO$OooO0Oo;I)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/oo00o00O$OooO0o0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oo00o00O$OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oo00o00O$OooO0o0;->OooO00o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lcom/ninja/engine/oo00o00O$OooO0o0;->OooO00o:Landroid/graphics/Typeface;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o000oO;->OooO0OO(Landroid/graphics/Typeface;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget p1, p1, Lcom/ninja/engine/oo00o00O$OooO0o0;->OooO0O0:I

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o000oO;->OooO00o(I)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public final OooO0OO(Landroid/graphics/Typeface;)V
    .locals 3
    .param p1    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000oO;->OooO00o:Lcom/ninja/engine/oo00oOOO$OooO0Oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o0o000oO;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    new-instance v2, Lcom/ninja/engine/o0o000oO$OooO00o;

    .line 6
    .line 7
    invoke-direct {v2, p0, v0, p1}, Lcom/ninja/engine/o0o000oO$OooO00o;-><init>(Lcom/ninja/engine/o0o000oO;Lcom/ninja/engine/oo00oOOO$OooO0Oo;Landroid/graphics/Typeface;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
