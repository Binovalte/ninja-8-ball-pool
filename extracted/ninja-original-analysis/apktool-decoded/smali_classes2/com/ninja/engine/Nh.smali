.class public final Lcom/ninja/engine/Nh;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nProduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Produce.kt\nkotlinx/coroutines/channels/ProduceKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,151:1\n1#2:152\n314#3,11:153\n*S KotlinDebug\n*F\n+ 1 Produce.kt\nkotlinx/coroutines/channels/ProduceKt\n*L\n48#1:153,11\n*E\n"
.end annotation


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/Ph;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .param p0    # Lcom/ninja/engine/Ph;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00o;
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
            "(",
            "Lcom/ninja/engine/Ph<",
            "*>;",
            "Lcom/ninja/engine/oo0OO00o<",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/Nh$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/Nh$OooO00o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/Nh$OooO00o;->OooOoO0:I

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
    iput v1, v0, Lcom/ninja/engine/Nh$OooO00o;->OooOoO0:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/Nh$OooO00o;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lcom/ninja/engine/Nh$OooO00o;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/Nh$OooO00o;->OooOo:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/Nh$OooO00o;->OooOoO0:I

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
    iget-object p0, v0, Lcom/ninja/engine/Nh$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 39
    .line 40
    move-object p1, p0

    .line 41
    check-cast p1, Lcom/ninja/engine/oo0OO00o;

    .line 42
    .line 43
    iget-object p0, v0, Lcom/ninja/engine/Nh$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Lcom/ninja/engine/Ph;

    .line 46
    .line 47
    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :catchall_0
    move-exception p0

    .line 52
    goto :goto_2

    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v0}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    sget-object v2, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    .line 69
    .line 70
    invoke-interface {p2, v2}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    if-ne p2, p0, :cond_5

    .line 75
    .line 76
    :try_start_1
    iput-object p0, v0, Lcom/ninja/engine/Nh$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 77
    .line 78
    iput-object p1, v0, Lcom/ninja/engine/Nh$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 79
    .line 80
    iput v3, v0, Lcom/ninja/engine/Nh$OooO00o;->OooOoO0:I

    .line 81
    .line 82
    new-instance p2, Lcom/ninja/engine/o0o00o0;

    .line 83
    .line 84
    invoke-static {v0}, Lcom/ninja/engine/ooooOo;->OooO0o0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-direct {p2, v2, v3}, Lcom/ninja/engine/o0o00o0;-><init>(Lcom/ninja/engine/oOo00OOO;I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2}, Lcom/ninja/engine/o0o00o0;->OoooO()V

    .line 92
    .line 93
    .line 94
    new-instance v2, Lcom/ninja/engine/Nh$OooO0OO;

    .line 95
    .line 96
    invoke-direct {v2, p2}, Lcom/ninja/engine/Nh$OooO0OO;-><init>(Lcom/ninja/engine/o0o00o00;)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p0, v2}, Lcom/ninja/engine/Wp;->OooOOOO(Lcom/ninja/engine/oo0OO00;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2}, Lcom/ninja/engine/o0o00o0;->OooOoO()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    if-ne p0, p2, :cond_3

    .line 111
    .line 112
    invoke-static {v0}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 113
    .line 114
    .line 115
    :cond_3
    if-ne p0, v1, :cond_4

    .line 116
    .line 117
    return-object v1

    .line 118
    :cond_4
    :goto_1
    invoke-interface {p1}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    sget-object p0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 122
    .line 123
    return-object p0

    .line 124
    :goto_2
    invoke-interface {p1}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    throw p0

    .line 128
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 129
    .line 130
    const-string p1, "awaitClose() can only be invoked from the producer context"

    .line 131
    .line 132
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/Ph;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oOo00OOO;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/Nh$OooO0O0;->OooOo00:Lcom/ninja/engine/Nh$OooO0O0;

    .line 6
    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/Nh;->OooO00o(Lcom/ninja/engine/Ph;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final OooO0OO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;
    .locals 2
    .param p0    # Lcom/ninja/engine/oO0o0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0Oo0oOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oO0o0OO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p6    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation

        .annotation build Lcom/ninja/engine/o0ooOOO0;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oO0o0O0;",
            "Lcom/ninja/engine/oO0OoO;",
            "I",
            "Lcom/ninja/engine/o0Oo0oOo;",
            "Lcom/ninja/engine/oO0o0OO0;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/Ph<",
            "-TE;>;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/Vk<",
            "TE;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    invoke-static {p2, p3, v0, v1, v0}, Lcom/ninja/engine/o0oOo00;->OooO0Oo(ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Lcom/ninja/engine/o0o0OoO;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/oO0Ooo0;->OooO0o0(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance p1, Lcom/ninja/engine/Oh;

    .line 12
    .line 13
    invoke-direct {p1, p0, p2}, Lcom/ninja/engine/Oh;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/o0o0OoO;)V

    .line 14
    .line 15
    .line 16
    if-eqz p5, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1, p5}, Lcom/ninja/engine/oooOOO0O;->OoooOo0(Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/oOOO0OO0;

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {p1, p4, p1, p6}, Lcom/ninja/engine/OooOo0o;->o000Oo0O(Lcom/ninja/engine/oO0o0OO0;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V

    .line 22
    .line 23
    .line 24
    return-object p1
.end method

.method public static final OooO0Oo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;
    .locals 7
    .param p0    # Lcom/ninja/engine/oO0o0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oO0o0OO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation

        .annotation build Lcom/ninja/engine/o0ooOOO0;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooO0000;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oO0o0O0;",
            "Lcom/ninja/engine/oO0OoO;",
            "I",
            "Lcom/ninja/engine/oO0o0OO0;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/Ph<",
            "-TE;>;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/Vk<",
            "TE;>;"
        }
    .end annotation

    .line 1
    sget-object v3, Lcom/ninja/engine/o0Oo0oOo;->OooOOoo:Lcom/ninja/engine/o0Oo0oOo;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move v2, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/Nh;->OooO0OO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic OooO0o(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 7

    .line 1
    and-int/lit8 p8, p7, 0x1

    .line 2
    .line 3
    if-eqz p8, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    .line 6
    .line 7
    :cond_0
    move-object v1, p1

    .line 8
    and-int/lit8 p1, p7, 0x2

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move v2, p2

    .line 16
    :goto_0
    and-int/lit8 p1, p7, 0x4

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    sget-object p3, Lcom/ninja/engine/o0Oo0oOo;->OooOOoo:Lcom/ninja/engine/o0Oo0oOo;

    .line 21
    .line 22
    :cond_2
    move-object v3, p3

    .line 23
    and-int/lit8 p1, p7, 0x8

    .line 24
    .line 25
    if-eqz p1, :cond_3

    .line 26
    .line 27
    sget-object p4, Lcom/ninja/engine/oO0o0OO0;->OooOOoo:Lcom/ninja/engine/oO0o0OO0;

    .line 28
    .line 29
    :cond_3
    move-object v4, p4

    .line 30
    and-int/lit8 p1, p7, 0x10

    .line 31
    .line 32
    if-eqz p1, :cond_4

    .line 33
    .line 34
    const/4 p5, 0x0

    .line 35
    :cond_4
    move-object v5, p5

    .line 36
    move-object v0, p0

    .line 37
    move-object v6, p6

    .line 38
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/Nh;->OooO0OO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public static final OooO0o0(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;
    .locals 7
    .param p0    # Lcom/ninja/engine/oO0o0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation

        .annotation build Lcom/ninja/engine/o0ooOOO0;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oOoOo0O;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oO0o0O0;",
            "Lcom/ninja/engine/oO0OoO;",
            "I",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/Ph<",
            "-TE;>;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/Vk<",
            "TE;>;"
        }
    .end annotation

    .line 1
    sget-object v3, Lcom/ninja/engine/o0Oo0oOo;->OooOOoo:Lcom/ninja/engine/o0Oo0oOo;

    .line 2
    .line 3
    sget-object v4, Lcom/ninja/engine/oO0o0OO0;->OooOOoo:Lcom/ninja/engine/oO0o0OO0;

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move v2, p2

    .line 9
    move-object v6, p3

    .line 10
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/Nh;->OooO0OO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static synthetic OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    .line 6
    .line 7
    :cond_0
    move-object v1, p1

    .line 8
    and-int/lit8 p1, p6, 0x2

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move v2, p2

    .line 16
    :goto_0
    and-int/lit8 p1, p6, 0x4

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    sget-object p3, Lcom/ninja/engine/oO0o0OO0;->OooOOoo:Lcom/ninja/engine/oO0o0OO0;

    .line 21
    .line 22
    :cond_2
    move-object v3, p3

    .line 23
    and-int/lit8 p1, p6, 0x8

    .line 24
    .line 25
    if-eqz p1, :cond_3

    .line 26
    .line 27
    const/4 p4, 0x0

    .line 28
    :cond_3
    move-object v4, p4

    .line 29
    move-object v0, p0

    .line 30
    move-object v5, p5

    .line 31
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Nh;->OooO0Oo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static synthetic OooO0oo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/Nh;->OooO0o0(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
