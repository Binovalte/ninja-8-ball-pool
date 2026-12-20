.class public Lcom/ninja/engine/Ao;
.super Lcom/ninja/engine/oOoOOOoO;
.source "SourceFile"


# instance fields
.field public final OooOo:J

.field public final OooOo0O:I

.field public final OooOo0o:I

.field public OooOoO:Lcom/ninja/engine/oO0o000o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooOoO0:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 8

    const/16 v6, 0xf

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v7}, Lcom/ninja/engine/Ao;-><init>(IIJLjava/lang/String;ILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public constructor <init>(IIJLjava/lang/String;)V
    .locals 0
    .param p5    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/oOoOOOoO;-><init>()V

    iput p1, p0, Lcom/ninja/engine/Ao;->OooOo0O:I

    iput p2, p0, Lcom/ninja/engine/Ao;->OooOo0o:I

    iput-wide p3, p0, Lcom/ninja/engine/Ao;->OooOo:J

    iput-object p5, p0, Lcom/ninja/engine/Ao;->OooOoO0:Ljava/lang/String;

    invoke-direct {p0}, Lcom/ninja/engine/Ao;->o0000o0o()Lcom/ninja/engine/oO0o000o;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/Ao;->OooOoO:Lcom/ninja/engine/oO0o000o;

    return-void
.end method

.method public synthetic constructor <init>(IIJLjava/lang/String;ILcom/ninja/engine/oOO000oo;)V
    .locals 3

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    .line 3
    sget p1, Lcom/ninja/engine/cy;->OooO0OO:I

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    sget p2, Lcom/ninja/engine/cy;->OooO0Oo:I

    :cond_1
    move p7, p2

    and-int/lit8 p2, p6, 0x4

    if-eqz p2, :cond_2

    sget-wide p3, Lcom/ninja/engine/cy;->OooO0o0:J

    :cond_2
    move-wide v0, p3

    and-int/lit8 p2, p6, 0x8

    if-eqz p2, :cond_3

    const-string p5, "CoroutineScheduler"

    :cond_3
    move-object v2, p5

    move-object p2, p0

    move p3, p1

    move p4, p7

    move-wide p5, v0

    move-object p7, v2

    invoke-direct/range {p2 .. p7}, Lcom/ninja/engine/Ao;-><init>(IIJLjava/lang/String;)V

    return-void
.end method

.method private final o0000o0o()Lcom/ninja/engine/oO0o000o;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oO0o000o;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/Ao;->OooOo0O:I

    .line 4
    .line 5
    iget v2, p0, Lcom/ninja/engine/Ao;->OooOo0o:I

    .line 6
    .line 7
    iget-wide v3, p0, Lcom/ninja/engine/Ao;->OooOo:J

    .line 8
    .line 9
    iget-object v5, p0, Lcom/ninja/engine/Ao;->OooOoO0:Ljava/lang/String;

    .line 10
    .line 11
    move-object v0, v6

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oO0o000o;-><init>(IIJLjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object v6
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ao;->OooOoO:Lcom/ninja/engine/oO0o000o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oO0o000o;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V
    .locals 6
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ao;->OooOoO:Lcom/ninja/engine/oO0o000o;

    .line 2
    .line 3
    const/4 v4, 0x6

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    move-object v1, p2

    .line 8
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oO0o000o;->OooOOoo(Lcom/ninja/engine/oO0o000o;Ljava/lang/Runnable;Lcom/ninja/engine/Rx;ZILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public o0000Oo0(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V
    .locals 6
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ao;->OooOoO:Lcom/ninja/engine/oO0o000o;

    .line 2
    .line 3
    const/4 v4, 0x2

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    move-object v1, p2

    .line 8
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oO0o000o;->OooOOoo(Lcom/ninja/engine/oO0o000o;Ljava/lang/Runnable;Lcom/ninja/engine/Rx;ZILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final o0000o(Ljava/lang/Runnable;Lcom/ninja/engine/Rx;Z)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Rx;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ao;->OooOoO:Lcom/ninja/engine/oO0o000o;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/oO0o000o;->OooOOo(Ljava/lang/Runnable;Lcom/ninja/engine/Rx;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0000o0O()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ao;->OooOoO:Lcom/ninja/engine/oO0o000o;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o0000oO0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Ao;->o0000oOo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final declared-synchronized o0000oOO(J)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Ao;->OooOoO:Lcom/ninja/engine/oO0o000o;

    .line 3
    .line 4
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oO0o000o;->Ooooo0o(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    monitor-exit p0

    .line 11
    throw p1
.end method

.method public final declared-synchronized o0000oOo()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Ao;->OooOoO:Lcom/ninja/engine/oO0o000o;

    .line 3
    .line 4
    const-wide/16 v1, 0x3e8

    .line 5
    .line 6
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oO0o000o;->Ooooo0o(J)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/ninja/engine/Ao;->o0000o0o()Lcom/ninja/engine/oO0o000o;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/ninja/engine/Ao;->OooOoO:Lcom/ninja/engine/oO0o000o;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    monitor-exit p0

    .line 19
    throw v0
.end method
