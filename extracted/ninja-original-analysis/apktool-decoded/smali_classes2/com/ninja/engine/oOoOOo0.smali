.class public final Lcom/ninja/engine/oOoOOo0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static synthetic OooO00o()V
    .locals 0
    .annotation build Lcom/ninja/engine/oOoOo0O;
    .end annotation

    .line 1
    return-void
.end method

.method public static final OooO0O0(Lcom/ninja/engine/oO0Ooo;)Ljava/util/concurrent/Executor;
    .locals 1
    .param p0    # Lcom/ninja/engine/oO0Ooo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/oOoOOOoO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lcom/ninja/engine/oOoOOOoO;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/ninja/engine/oOoOOOoO;->o0000o0O()Ljava/util/concurrent/Executor;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    :cond_1
    new-instance v0, Lcom/ninja/engine/oOOO00O;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOOO00O;-><init>(Lcom/ninja/engine/oO0Ooo;)V

    .line 21
    .line 22
    .line 23
    :cond_2
    return-object v0
.end method

.method public static final OooO0OO(Ljava/util/concurrent/Executor;)Lcom/ninja/engine/oO0Ooo;
    .locals 1
    .param p0    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "from"
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/oOOO00O;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lcom/ninja/engine/oOOO00O;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/oOOO00O;->OooOOoo:Lcom/ninja/engine/oO0Ooo;

    .line 13
    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    :cond_1
    new-instance v0, Lcom/ninja/engine/oOooOooO;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOooOooO;-><init>(Ljava/util/concurrent/Executor;)V

    .line 19
    .line 20
    .line 21
    :cond_2
    return-object v0
.end method

.method public static final OooO0Oo(Ljava/util/concurrent/ExecutorService;)Lcom/ninja/engine/oOoOOOoO;
    .locals 1
    .param p0    # Ljava/util/concurrent/ExecutorService;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "from"
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOooOooO;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOooOooO;-><init>(Ljava/util/concurrent/Executor;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
