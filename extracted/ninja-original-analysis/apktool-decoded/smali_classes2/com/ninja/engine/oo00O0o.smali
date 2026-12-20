.class public final synthetic Lcom/ninja/engine/oo00O0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nErrors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,224:1\n106#2:225\n106#2:227\n1#3:226\n167#4:228\n*S KotlinDebug\n*F\n+ 1 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n58#1:225\n132#1:227\n221#1:228\n*E\n"
.end annotation


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OOO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;-",
            "Ljava/lang/Throwable;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00O0o$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oo00O0o$OooO00o;-><init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final OooO0O0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oo00O0o$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/oo00O0o$OooO0O0;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/oo00O0o$OooO0O0;->OooOo:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/ninja/engine/oo00O0o$OooO0O0;->OooOo:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/oo00O0o$OooO0O0;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lcom/ninja/engine/oo00O0o$OooO0O0;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/oo00O0o$OooO0O0;->OooOo0o:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/oo00O0o$OooO0O0;->OooOo:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, Lcom/ninja/engine/oo00O0o$OooO0O0;->OooOo0O:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/ninja/engine/gl$OooO0oo;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto :goto_2

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    new-instance p2, Lcom/ninja/engine/gl$OooO0oo;

    .line 60
    .line 61
    invoke-direct {p2}, Lcom/ninja/engine/gl$OooO0oo;-><init>()V

    .line 62
    .line 63
    .line 64
    :try_start_1
    new-instance v2, Lcom/ninja/engine/oo00O0o$OooO0OO;

    .line 65
    .line 66
    invoke-direct {v2, p1, p2}, Lcom/ninja/engine/oo00O0o$OooO0OO;-><init>(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/gl$OooO0oo;)V

    .line 67
    .line 68
    .line 69
    iput-object p2, v0, Lcom/ninja/engine/oo00O0o$OooO0O0;->OooOo0O:Ljava/lang/Object;

    .line 70
    .line 71
    iput v3, v0, Lcom/ninja/engine/oo00O0o$OooO0O0;->OooOo:I

    .line 72
    .line 73
    invoke-interface {p0, v2, v0}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 77
    if-ne p0, v1, :cond_3

    .line 78
    .line 79
    return-object v1

    .line 80
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 81
    return-object p0

    .line 82
    :catchall_1
    move-exception p1

    .line 83
    move-object p0, p2

    .line 84
    :goto_2
    iget-object p0, p0, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast p0, Ljava/lang/Throwable;

    .line 87
    .line 88
    invoke-static {p1, p0}, Lcom/ninja/engine/oo00O0o;->OooO0Oo(Ljava/lang/Throwable;Ljava/lang/Throwable;)Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    if-nez p2, :cond_6

    .line 93
    .line 94
    invoke-interface {v0}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-static {p1, p2}, Lcom/ninja/engine/oo00O0o;->OooO0OO(Ljava/lang/Throwable;Lcom/ninja/engine/oO0OoO;)Z

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    if-nez p2, :cond_6

    .line 103
    .line 104
    if-nez p0, :cond_4

    .line 105
    .line 106
    return-object p1

    .line 107
    :cond_4
    instance-of p2, p1, Ljava/util/concurrent/CancellationException;

    .line 108
    .line 109
    if-eqz p2, :cond_5

    .line 110
    .line 111
    invoke-static {p0, p1}, Lcom/ninja/engine/oOoOOO;->OooO00o(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 112
    .line 113
    .line 114
    throw p0

    .line 115
    :cond_5
    invoke-static {p1, p0}, Lcom/ninja/engine/oOoOOO;->OooO00o(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    throw p1

    .line 119
    :cond_6
    throw p1
.end method

.method public static final OooO0OO(Ljava/lang/Throwable;Lcom/ninja/engine/oO0OoO;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/oooO;

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/ninja/engine/oooO;->isCancelled()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {p1}, Lcom/ninja/engine/oooO;->OoooO0O()Ljava/util/concurrent/CancellationException;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {p0, p1}, Lcom/ninja/engine/oo00O0o;->OooO0Oo(Ljava/lang/Throwable;Ljava/lang/Throwable;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0

    .line 27
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public static final OooO0Oo(Ljava/lang/Throwable;Ljava/lang/Throwable;)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {p1, p0}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    :goto_0
    return p0
.end method

.method public static synthetic OooO0o(Lcom/ninja/engine/oo000oO;JLcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/oo000oO;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const-wide p1, 0x7fffffffffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 11
    .line 12
    if-eqz p4, :cond_1

    .line 13
    .line 14
    new-instance p3, Lcom/ninja/engine/oo00O0o$OooO0Oo;

    .line 15
    .line 16
    const/4 p4, 0x0

    .line 17
    invoke-direct {p3, p4}, Lcom/ninja/engine/oo00O0o$OooO0Oo;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/oo00O00o;->o000O00O(Lcom/ninja/engine/oo000oO;JLcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static final OooO0o0(Lcom/ninja/engine/oo000oO;JLcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;
    .locals 3
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;J",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/lang/Throwable;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-lez v2, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/oo00O0o$OooO0o0;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, p1, p2, p3, v1}, Lcom/ninja/engine/oo00O0o$OooO0o0;-><init>(JLcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p0, v0}, Lcom/ninja/engine/oo00O00o;->o000O0Oo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOOo;)Lcom/ninja/engine/oo000oO;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string p3, "Expected positive amount of retries, but had "

    .line 24
    .line 25
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1
.end method

.method public static final OooO0oO(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOOo;)Lcom/ninja/engine/oo000oO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OOOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OOOo<",
            "-",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;-",
            "Ljava/lang/Throwable;",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00O0o$OooO0o;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oo00O0o$OooO0o;-><init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOOo;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
