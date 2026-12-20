.class public final Lcom/ninja/engine/OoooO;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static OooO00o:Lcom/ninja/engine/OoooO0O;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final OooO(Ljava/lang/Thread;)V
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lcom/ninja/engine/OoooO0O;->OooO0oO(Ljava/lang/Thread;)V

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-static {p0}, Ljava/util/concurrent/locks/LockSupport;->unpark(Ljava/lang/Thread;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public static final OooO00o()J
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/OoooO0O;->OooO00o()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    :goto_0
    return-wide v0
.end method

.method public static final OooO0O0()Lcom/ninja/engine/OoooO0O;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/OoooO;->OooO00o:Lcom/ninja/engine/OoooO0O;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final OooO0OO()J
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/OoooO0O;->OooO0O0()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    :goto_0
    return-wide v0
.end method

.method public static final OooO0Oo(Ljava/lang/Object;J)V
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p0, p1, p2}, Lcom/ninja/engine/OoooO0O;->OooO0OO(Ljava/lang/Object;J)V

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-static {p0, p1, p2}, Ljava/util/concurrent/locks/LockSupport;->parkNanos(Ljava/lang/Object;J)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public static final OooO0o(Lcom/ninja/engine/OoooO0O;)V
    .locals 0
    .param p0    # Lcom/ninja/engine/OoooO0O;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    sput-object p0, Lcom/ninja/engine/OoooO;->OooO00o:Lcom/ninja/engine/OoooO0O;

    .line 2
    .line 3
    return-void
.end method

.method public static final OooO0o0()V
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/OoooO0O;->OooO0Oo()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public static final OooO0oO()V
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/OoooO0O;->OooO0o0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public static final OooO0oo()V
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/OoooO0O;->OooO0o()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public static final OooOO0()V
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/OoooO0O;->OooO0oo()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public static final OooOO0O(Ljava/lang/Runnable;)Ljava/lang/Runnable;
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lcom/ninja/engine/OoooO0O;->OooO(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object p0, v0

    .line 15
    :cond_1
    :goto_0
    return-object p0
.end method
