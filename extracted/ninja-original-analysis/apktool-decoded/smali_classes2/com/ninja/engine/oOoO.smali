.class public abstract Lcom/ninja/engine/oOoO;
.super Lcom/ninja/engine/oO0Ooo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoop\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,550:1\n1#2:551\n*E\n"
.end annotation


# instance fields
.field public OooOo0:J

.field public OooOo0O:Z

.field public OooOo0o:Lcom/ninja/engine/o00oooOo;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o00oooOo<",
            "Lcom/ninja/engine/oOOOoO<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oO0Ooo;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o0000o0o(Lcom/ninja/engine/oOoO;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p3, :cond_1

    .line 2
    .line 3
    and-int/lit8 p2, p2, 0x1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: decrementUseCount"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method public static synthetic o0000oo0(Lcom/ninja/engine/oOoO;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p3, :cond_1

    .line 2
    .line 3
    and-int/lit8 p2, p2, 0x1

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoO;->o0000oOo(Z)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: incrementUseCount"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method


# virtual methods
.method public final OooO0o0()Z
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/oOoO;->OooOo0:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-lez v4, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public final o000()Z
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/oOoO;->OooOo0:J

    .line 2
    .line 3
    const/4 v2, 0x1

    .line 4
    invoke-virtual {p0, v2}, Lcom/ninja/engine/oOoO;->o0000o(Z)J

    .line 5
    .line 6
    .line 7
    move-result-wide v3

    .line 8
    cmp-long v5, v0, v3

    .line 9
    .line 10
    if-ltz v5, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_0
    return v2
.end method

.method public final o0000OoO(I)Lcom/ninja/engine/oO0Ooo;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/o0O00O00;->OooO00o(I)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final o0000o(Z)J
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-wide v0, 0x100000000L

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-wide/16 v0, 0x1

    .line 10
    .line 11
    :goto_0
    return-wide v0
.end method

.method public final o0000o0O(Z)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/oOoO;->OooOo0:J

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoO;->o0000o(Z)J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    sub-long/2addr v0, v2

    .line 8
    iput-wide v0, p0, Lcom/ninja/engine/oOoO;->OooOo0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    cmp-long p1, v0, v2

    .line 13
    .line 14
    if-lez p1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-boolean p1, p0, Lcom/ninja/engine/oOoO;->OooOo0O:Z

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/ninja/engine/oOoO;->shutdown()V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public final o0000oO0(Lcom/ninja/engine/oOOOoO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOOOoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOOOoO<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoO;->OooOo0o:Lcom/ninja/engine/o00oooOo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/o00oooOo;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/o00oooOo;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/oOoO;->OooOo0o:Lcom/ninja/engine/o00oooOo;

    .line 11
    .line 12
    :cond_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00oooOo;->OooO00o(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public o0000oOO()J
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoO;->OooOo0o:Lcom/ninja/engine/o00oooOo;

    .line 2
    .line 3
    const-wide v1, 0x7fffffffffffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-wide v1

    .line 11
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/o00oooOo;->OooO0Oo()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const-wide/16 v1, 0x0

    .line 19
    .line 20
    :goto_0
    return-wide v1
.end method

.method public final o0000oOo(Z)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/oOoO;->OooOo0:J

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoO;->o0000o(Z)J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    add-long/2addr v0, v2

    .line 8
    iput-wide v0, p0, Lcom/ninja/engine/oOoO;->OooOo0:J

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Lcom/ninja/engine/oOoO;->OooOo0O:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public o0000ooO()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOoO;->o000O000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final o000O000()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoO;->OooOo0o:Lcom/ninja/engine/o00oooOo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/o00oooOo;->OooO0Oo()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    :goto_0
    return v0
.end method

.method public final o000O0o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoO;->OooOo0o:Lcom/ninja/engine/o00oooOo;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/o00oooOo;->OooO0o0()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/ninja/engine/oOOOoO;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOoO;->run()V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    return v0
.end method

.method public o000OoO()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOoO;->o000O0o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-wide v0, 0x7fffffffffffffffL

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    return-wide v0

    .line 13
    :cond_0
    const-wide/16 v0, 0x0

    .line 14
    .line 15
    return-wide v0
.end method

.method public o000Ooo()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public shutdown()V
    .locals 0

    .line 1
    return-void
.end method
