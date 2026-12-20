.class public Lcom/ninja/engine/oOoOo0O0;
.super Lcom/ninja/engine/oOoOOOoO;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/ui;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/scheduling/ExperimentalCoroutineDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"
.end annotation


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
.method public synthetic constructor <init>(II)V
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility for Ktor 1.0-beta"
    .end annotation

    .line 1
    sget-wide v3, Lcom/ninja/engine/cy;->OooO0o0:J

    const/16 v6, 0x8

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    invoke-direct/range {v0 .. v7}, Lcom/ninja/engine/oOoOo0O0;-><init>(IIJLjava/lang/String;ILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public synthetic constructor <init>(IIILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    .line 2
    sget p1, Lcom/ninja/engine/cy;->OooO0OO:I

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    sget p2, Lcom/ninja/engine/cy;->OooO0Oo:I

    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/oOoOo0O0;-><init>(II)V

    return-void
.end method

.method public constructor <init>(IIJLjava/lang/String;)V
    .locals 0
    .param p5    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/oOoOOOoO;-><init>()V

    iput p1, p0, Lcom/ninja/engine/oOoOo0O0;->OooOo0O:I

    iput p2, p0, Lcom/ninja/engine/oOoOo0O0;->OooOo0o:I

    iput-wide p3, p0, Lcom/ninja/engine/oOoOo0O0;->OooOo:J

    iput-object p5, p0, Lcom/ninja/engine/oOoOo0O0;->OooOoO0:Ljava/lang/String;

    invoke-virtual {p0}, Lcom/ninja/engine/oOoOo0O0;->o0000oO0()Lcom/ninja/engine/oO0o000o;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/oOoOo0O0;->OooOoO:Lcom/ninja/engine/oO0o000o;

    return-void
.end method

.method public synthetic constructor <init>(IIJLjava/lang/String;ILcom/ninja/engine/oOO000oo;)V
    .locals 6

    and-int/lit8 p6, p6, 0x8

    if-eqz p6, :cond_0

    .line 4
    const-string p5, "CoroutineScheduler"

    :cond_0
    move-object v5, p5

    move-object v0, p0

    move v1, p1

    move v2, p2

    move-wide v3, p3

    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoOo0O0;-><init>(IIJLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(IILjava/lang/String;)V
    .locals 6
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 5
    sget-wide v3, Lcom/ninja/engine/cy;->OooO0o0:J

    move-object v0, p0

    move v1, p1

    move v2, p2

    move-object v5, p3

    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoOo0O0;-><init>(IIJLjava/lang/String;)V

    return-void
.end method

.method public synthetic constructor <init>(IILjava/lang/String;ILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    .line 6
    sget p1, Lcom/ninja/engine/cy;->OooO0OO:I

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    sget p2, Lcom/ninja/engine/cy;->OooO0Oo:I

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    const-string p3, "DefaultDispatcher"

    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/oOoOo0O0;-><init>(IILjava/lang/String;)V

    return-void
.end method

.method public static synthetic o0000o(Lcom/ninja/engine/oOoOo0O0;IILjava/lang/Object;)Lcom/ninja/engine/oO0Ooo;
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
    const/16 p1, 0x10

    .line 8
    .line 9
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoOo0O0;->o0000o0o(I)Lcom/ninja/engine/oO0Ooo;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: blocking"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoOo0O0;->OooOoO:Lcom/ninja/engine/oO0o000o;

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
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOo0O0;->OooOoO:Lcom/ninja/engine/oO0o000o;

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
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catch_0
    sget-object v0, Lcom/ninja/engine/oOO00OO0;->OooOoO:Lcom/ninja/engine/oOO00OO0;

    .line 13
    .line 14
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oOoOO000;->o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    :goto_0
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
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOo0O0;->OooOoO:Lcom/ninja/engine/oO0o000o;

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
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catch_0
    sget-object v0, Lcom/ninja/engine/oOO00OO0;->OooOoO:Lcom/ninja/engine/oOO00OO0;

    .line 13
    .line 14
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oO0Ooo;->o0000Oo0(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method

.method public o0000o0O()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoOo0O0;->OooOoO:Lcom/ninja/engine/oO0o000o;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o0000o0o(I)Lcom/ninja/engine/oO0Ooo;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/ninja/engine/o0O00O0O;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-direct {v0, p0, p1, v1, v2}, Lcom/ninja/engine/o0O00O0O;-><init>(Lcom/ninja/engine/oOoOo0O0;ILjava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v1, "Expected positive parallelism level, but have "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0
.end method

.method public final o0000oO0()Lcom/ninja/engine/oO0o000o;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oO0o000o;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oOoOo0O0;->OooOo0O:I

    .line 4
    .line 5
    iget v2, p0, Lcom/ninja/engine/oOoOo0O0;->OooOo0o:I

    .line 6
    .line 7
    iget-wide v3, p0, Lcom/ninja/engine/oOoOo0O0;->OooOo:J

    .line 8
    .line 9
    iget-object v5, p0, Lcom/ninja/engine/oOoOo0O0;->OooOoO0:Ljava/lang/String;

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

.method public final o0000oOO(Ljava/lang/Runnable;Lcom/ninja/engine/Rx;Z)V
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
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOo0O0;->OooOoO:Lcom/ninja/engine/oO0o000o;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/oO0o000o;->OooOOo(Ljava/lang/Runnable;Lcom/ninja/engine/Rx;Z)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    sget-object p3, Lcom/ninja/engine/oOO00OO0;->OooOoO:Lcom/ninja/engine/oOO00OO0;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOoOo0O0;->OooOoO:Lcom/ninja/engine/oO0o000o;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oO0o000o;->OooO0o0(Ljava/lang/Runnable;Lcom/ninja/engine/Rx;)Lcom/ninja/engine/Qx;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p3, p1}, Lcom/ninja/engine/oOO00OO0;->o000OO0O(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public final o0000oOo(I)Lcom/ninja/engine/oO0Ooo;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    if-lez p1, :cond_1

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/oOoOo0O0;->OooOo0O:I

    .line 4
    .line 5
    if-gt p1, v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/o0O00O0O;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v0, p0, p1, v1, v2}, Lcom/ninja/engine/o0O00O0O;-><init>(Lcom/ninja/engine/oOoOo0O0;ILjava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v1, "Expected parallelism level lesser than core pool size ("

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v1, p0, Lcom/ninja/engine/oOoOo0O0;->OooOo0O:I

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, "), but have "

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v0

    .line 52
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v1, "Expected positive parallelism level, but have "

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lcom/ninja/engine/oO0Ooo;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "[scheduler = "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/ninja/engine/oOoOo0O0;->OooOoO:Lcom/ninja/engine/oO0o000o;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const/16 v1, 0x5d

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method
