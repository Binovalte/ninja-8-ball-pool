.class public abstract Lcom/ninja/engine/oOoOO00;
.super Lcom/ninja/engine/oOoO;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oOoO;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final o000O00()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOoOO00;->o000O0O()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v1, v0, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lcom/ninja/engine/OoooO0O;->OooO0oO(Ljava/lang/Thread;)V

    .line 18
    .line 19
    .line 20
    sget-object v1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Ljava/util/concurrent/locks/LockSupport;->unpark(Ljava/lang/Thread;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public abstract o000O0O()Ljava/lang/Thread;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end method

.method public o000Oo0(JLcom/ninja/engine/oOoOO000$OooO0OO;)V
    .locals 1
    .param p3    # Lcom/ninja/engine/oOoOO000$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/oOO00OO0;->OooOoO:Lcom/ninja/engine/oOO00OO0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/oOoOO000;->o000O0oo(JLcom/ninja/engine/oOoOO000$OooO0OO;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
