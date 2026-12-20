.class public final synthetic Lcom/ninja/engine/o0oOo0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,479:1\n80#2,11:480\n80#2,11:491\n80#2,11:502\n80#2,11:513\n103#2:524\n80#2,6:525\n104#2:531\n90#2:532\n105#2:533\n86#2,4:534\n80#2,11:538\n103#2:549\n80#2,6:550\n104#2,2:556\n90#2:558\n86#2,4:559\n80#2,11:563\n80#2,11:574\n80#2,11:585\n103#2:596\n80#2,6:597\n104#2,2:603\n90#2:605\n86#2,4:606\n103#2:610\n80#2,6:611\n104#2,2:617\n90#2:619\n86#2,4:620\n103#2:624\n80#2,6:625\n104#2,2:631\n90#2:633\n86#2,4:634\n103#2:638\n80#2,6:639\n104#2,2:645\n90#2:647\n86#2,4:648\n103#2:652\n80#2,6:653\n104#2,2:659\n90#2:661\n86#2,4:662\n80#2,11:666\n103#2:677\n80#2,6:678\n104#2,2:684\n90#2:686\n86#2,4:687\n80#2,11:691\n80#2,11:702\n80#2,11:713\n*S KotlinDebug\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt\n*L\n34#1:480,11\n49#1:491,11\n63#1:502,11\n73#1:513,11\n84#1:524\n84#1:525,6\n84#1:531\n84#1:532\n84#1:533\n84#1:534,4\n95#1:538,11\n110#1:549\n110#1:550,6\n110#1:556,2\n110#1:558\n110#1:559,4\n121#1:563,11\n134#1:574,11\n147#1:585,11\n232#1:596\n232#1:597,6\n232#1:603,2\n232#1:605\n232#1:606,4\n241#1:610\n241#1:611,6\n241#1:617,2\n241#1:619\n241#1:620,4\n277#1:624\n277#1:625,6\n277#1:631,2\n277#1:633\n277#1:634,4\n285#1:638\n285#1:639,6\n285#1:645,2\n285#1:647\n285#1:648,4\n298#1:652\n298#1:653,6\n298#1:659,2\n298#1:661\n298#1:662,4\n403#1:666,11\n411#1:677\n411#1:678,6\n411#1:684,2\n411#1:686\n411#1:687,4\n418#1:691,11\n432#1:702,11\n446#1:713,11\n*E\n"
.end annotation


# direct methods
.method public static synthetic OooO(Lcom/ninja/engine/Vk;ILcom/ninja/engine/oO0OoO;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->OooOOO0(Lcom/ninja/engine/Vk;ILcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final synthetic OooO00o(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0oOo0o$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooO00o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooO00o;->OooOo:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooO00o;->OooOo:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooO00o;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0oOo0o$OooO00o;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooO00o;->OooOo:I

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
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/ninja/engine/Vk;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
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
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :try_start_1
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 64
    .line 65
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooO00o;->OooOo:I

    .line 66
    .line 67
    invoke-interface {p1, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    if-ne p1, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 75
    invoke-static {p0, v0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    return-object p1

    .line 79
    :goto_2
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 80
    :catchall_1
    move-exception v0

    .line 81
    invoke-static {p0, p1}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    throw v0
.end method

.method public static final OooO0O0(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;
    .locals 1
    .param p0    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Vk<",
            "*>;)",
            "Lcom/ninja/engine/oo0OO00<",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0oOo0o$OooO0O0;-><init>(Lcom/ninja/engine/Vk;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final varargs OooO0OO([Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;
    .locals 1
    .param p0    # [Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/ninja/engine/Vk<",
            "*>;)",
            "Lcom/ninja/engine/oo0OO00<",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooO0OO;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0oOo0o$OooO0OO;-><init>([Lcom/ninja/engine/Vk;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final synthetic OooO0Oo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 6
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0oOo0o$OooO0Oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;->OooOoO:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;->OooOoO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0oOo0o$OooO0Oo;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;->OooOoO0:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;->OooOoO:I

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
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;->OooOo:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 41
    .line 42
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;->OooOo0o:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v2, Lcom/ninja/engine/Vk;

    .line 45
    .line 46
    iget-object v4, v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;->OooOo0O:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v4, Lcom/ninja/engine/gl$OooO0o;

    .line 49
    .line 50
    :try_start_0
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :catchall_0
    move-exception p0

    .line 55
    goto :goto_3

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    new-instance p1, Lcom/ninja/engine/gl$OooO0o;

    .line 68
    .line 69
    invoke-direct {p1}, Lcom/ninja/engine/gl$OooO0o;-><init>()V

    .line 70
    .line 71
    .line 72
    :try_start_1
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 73
    .line 74
    .line 75
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 76
    move-object v4, p1

    .line 77
    move-object p1, p0

    .line 78
    move-object p0, v2

    .line 79
    :goto_1
    :try_start_2
    iput-object v4, v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;->OooOo0O:Ljava/lang/Object;

    .line 80
    .line 81
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;->OooOo0o:Ljava/lang/Object;

    .line 82
    .line 83
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;->OooOo:Ljava/lang/Object;

    .line 84
    .line 85
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooO0Oo;->OooOoO:I

    .line 86
    .line 87
    invoke-interface {p0, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 91
    if-ne v2, v1, :cond_3

    .line 92
    .line 93
    return-object v1

    .line 94
    :cond_3
    move-object v5, v2

    .line 95
    move-object v2, p1

    .line 96
    move-object p1, v5

    .line 97
    :goto_2
    :try_start_3
    check-cast p1, Ljava/lang/Boolean;

    .line 98
    .line 99
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_4

    .line 104
    .line 105
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    iget p1, v4, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    .line 109
    .line 110
    add-int/2addr p1, v3

    .line 111
    iput p1, v4, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    .line 112
    .line 113
    move-object p1, v2

    .line 114
    goto :goto_1

    .line 115
    :cond_4
    sget-object p0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 116
    .line 117
    const/4 p0, 0x0

    .line 118
    invoke-static {v2, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    iget p0, v4, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    .line 122
    .line 123
    invoke-static {p0}, Lcom/ninja/engine/o0oOo000;->OooO0o(I)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    return-object p0

    .line 128
    :catchall_1
    move-exception p0

    .line 129
    move-object v2, p1

    .line 130
    goto :goto_3

    .line 131
    :catchall_2
    move-exception p1

    .line 132
    move-object v2, p0

    .line 133
    move-object p0, p1

    .line 134
    :goto_3
    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 135
    :catchall_3
    move-exception p1

    .line 136
    invoke-static {v2, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 137
    .line 138
    .line 139
    throw p1
.end method

.method public static final OooO0o(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;
    .locals 8
    .param p0    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            "K:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Vk<",
            "+TE;>;",
            "Lcom/ninja/engine/oO0OoO;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TE;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TK;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/Vk<",
            "TE;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooO0oO(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    new-instance v5, Lcom/ninja/engine/o0oOo0o$OooO0o;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v5, p0, p2, v1}, Lcom/ninja/engine/o0oOo0o$OooO0o;-><init>(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/Nh;->OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final synthetic OooO0o0(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/Vk;
    .locals 3
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooO0o0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/o0oOo0o$OooO0o0;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-static {p0, v1, v0, v2, v1}, Lcom/ninja/engine/o0oOo0O;->OooOO0o(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic OooO0oO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->OooOO0O(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final synthetic OooO0oo(Lcom/ninja/engine/Vk;ILcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/Vk;
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooO0oO(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    new-instance v5, Lcom/ninja/engine/o0oOo0o$OooO0oO;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v5, p1, p0, v1}, Lcom/ninja/engine/o0oOo0o$OooO0oO;-><init>(ILcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p2

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/Nh;->OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final synthetic OooOO0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooO0oO(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    new-instance v5, Lcom/ninja/engine/o0oOo0o$OooO0oo;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v5, p0, p2, v1}, Lcom/ninja/engine/o0oOo0o$OooO0oo;-><init>(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/Nh;->OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static synthetic OooOO0O(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->OooOOOO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final synthetic OooOO0o(Lcom/ninja/engine/Vk;ILcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 9
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/o0oOo0o$OooO;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooO;

    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOoOO:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOoOO:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooO;

    invoke-direct {v0, p2}, Lcom/ninja/engine/o0oOo0o$OooO;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOoO:Ljava/lang/Object;

    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    move-result-object v1

    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOoOO:I

    const/16 v3, 0x2e

    const-string v4, "ReceiveChannel doesn\'t contain element at index "

    const/4 v5, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v5, :cond_1

    iget p0, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOo0o:I

    iget p1, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOo0O:I

    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOoO0:Ljava/lang/Object;

    check-cast v2, Lcom/ninja/engine/o0oOOooo;

    iget-object v6, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOo:Ljava/lang/Object;

    check-cast v6, Lcom/ninja/engine/Vk;

    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p0

    goto/16 :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    if-ltz p1, :cond_6

    :try_start_1
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    move-result-object p2

    const/4 v2, 0x0

    :goto_1
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOo:Ljava/lang/Object;

    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOoO0:Ljava/lang/Object;

    iput p1, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOo0O:I

    iput v2, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOo0o:I

    iput v5, v0, Lcom/ninja/engine/o0oOo0o$OooO;->OooOoOO:I

    invoke-interface {p2, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v6, v1, :cond_3

    return-object v1

    :cond_3
    move-object v8, v6

    move-object v6, p0

    move p0, v2

    move-object v2, p2

    move-object p2, v8

    :goto_2
    :try_start_2
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_5

    invoke-interface {v2}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    move-result-object p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    add-int/lit8 v7, p0, 0x1

    if-ne p1, p0, :cond_4

    const/4 p0, 0x0

    invoke-static {v6, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    return-object p2

    :cond_4
    move-object p2, v2

    move-object p0, v6

    move v2, v7

    goto :goto_1

    :cond_5
    :try_start_3
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catchall_1
    move-exception p1

    move-object v6, p0

    move-object p0, p1

    goto :goto_3

    :cond_6
    :try_start_4
    new-instance p2, Ljava/lang/IndexOutOfBoundsException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_3
    :try_start_5
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :catchall_2
    move-exception p1

    invoke-static {v6, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static final OooOOO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;
    .locals 8
    .param p0    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Vk<",
            "+TE;>;",
            "Lcom/ninja/engine/oO0OoO;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TE;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/Vk<",
            "TE;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooO0oO(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    new-instance v5, Lcom/ninja/engine/o0oOo0o$OooOO0O;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v5, p0, p2, v1}, Lcom/ninja/engine/o0oOo0o$OooOO0O;-><init>(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/Nh;->OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final synthetic OooOOO0(Lcom/ninja/engine/Vk;ILcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/o0oOo0o$OooOO0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOO0;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOoOO:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOoOO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOO0;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lcom/ninja/engine/o0oOo0o$OooOO0;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOoO:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOoOO:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v4, 0x0

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget p0, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOo0o:I

    .line 40
    .line 41
    iget p1, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOo0O:I

    .line 42
    .line 43
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOoO0:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, Lcom/ninja/engine/o0oOOooo;

    .line 46
    .line 47
    iget-object v5, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOo:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v5, Lcom/ninja/engine/Vk;

    .line 50
    .line 51
    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    move-object v7, v2

    .line 55
    move v2, p0

    .line 56
    move-object p0, v5

    .line 57
    move-object v5, v0

    .line 58
    move-object v0, v7

    .line 59
    goto :goto_2

    .line 60
    :catchall_0
    move-exception p0

    .line 61
    goto :goto_3

    .line 62
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p0

    .line 70
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    if-gez p1, :cond_3

    .line 74
    .line 75
    invoke-static {p0, v4}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    return-object v4

    .line 79
    :cond_3
    :try_start_1
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    const/4 v2, 0x0

    .line 84
    :goto_1
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOo:Ljava/lang/Object;

    .line 85
    .line 86
    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOoO0:Ljava/lang/Object;

    .line 87
    .line 88
    iput p1, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOo0O:I

    .line 89
    .line 90
    iput v2, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOo0o:I

    .line 91
    .line 92
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOO0;->OooOoOO:I

    .line 93
    .line 94
    invoke-interface {p2, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    if-ne v5, v1, :cond_4

    .line 99
    .line 100
    return-object v1

    .line 101
    :cond_4
    move-object v7, v0

    .line 102
    move-object v0, p2

    .line 103
    move-object p2, v5

    .line 104
    move-object v5, v7

    .line 105
    :goto_2
    check-cast p2, Ljava/lang/Boolean;

    .line 106
    .line 107
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    if-eqz p2, :cond_6

    .line 112
    .line 113
    invoke-interface {v0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 117
    add-int/lit8 v6, v2, 0x1

    .line 118
    .line 119
    if-ne p1, v2, :cond_5

    .line 120
    .line 121
    invoke-static {p0, v4}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    return-object p2

    .line 125
    :cond_5
    move-object p2, v0

    .line 126
    move-object v0, v5

    .line 127
    move v2, v6

    .line 128
    goto :goto_1

    .line 129
    :catchall_1
    move-exception p1

    .line 130
    move-object v5, p0

    .line 131
    move-object p0, p1

    .line 132
    goto :goto_3

    .line 133
    :cond_6
    invoke-static {p0, v4}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 134
    .line 135
    .line 136
    return-object v4

    .line 137
    :goto_3
    :try_start_2
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 138
    :catchall_2
    move-exception p1

    .line 139
    invoke-static {v5, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 140
    .line 141
    .line 142
    throw p1
.end method

.method public static synthetic OooOOOO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->OooOOoo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final synthetic OooOOOo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/Vk;
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooO0oO(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    new-instance v5, Lcom/ninja/engine/o0oOo0o$OooOO0o;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v5, p0, p2, v1}, Lcom/ninja/engine/o0oOo0o$OooOO0o;-><init>(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/Nh;->OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final synthetic OooOOo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;
    .locals 2
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOOO0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p2, v1}, Lcom/ninja/engine/o0oOo0o$OooOOO0;-><init>(Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/o0oOo0O;->OooOOoo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic OooOOo0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OOO00;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->OooOo0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic OooOOoo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->OooOo0o(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final synthetic OooOo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 5
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0oOo0o$OooOOo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOOo;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOOo;->OooOoO0:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOOo;->OooOoO0:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOOo;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0oOo0o$OooOOo;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOOo;->OooOo:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOOo;->OooOoO0:I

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
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOOo;->OooOo0o:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 41
    .line 42
    iget-object v0, v0, Lcom/ninja/engine/o0oOo0o$OooOOo;->OooOo0O:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lcom/ninja/engine/Vk;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catchall_0
    move-exception p0

    .line 51
    goto :goto_2

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :try_start_1
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOOo;->OooOo0O:Ljava/lang/Object;

    .line 68
    .line 69
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOOo;->OooOo0o:Ljava/lang/Object;

    .line 70
    .line 71
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOOo;->OooOoO0:I

    .line 72
    .line 73
    invoke-interface {p1, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 77
    if-ne v0, v1, :cond_3

    .line 78
    .line 79
    return-object v1

    .line 80
    :cond_3
    move-object v4, v0

    .line 81
    move-object v0, p0

    .line 82
    move-object p0, p1

    .line 83
    move-object p1, v4

    .line 84
    :goto_1
    :try_start_2
    check-cast p1, Ljava/lang/Boolean;

    .line 85
    .line 86
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 87
    .line 88
    .line 89
    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 90
    const/4 v1, 0x0

    .line 91
    if-nez p1, :cond_4

    .line 92
    .line 93
    invoke-static {v0, v1}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    return-object v1

    .line 97
    :cond_4
    :try_start_3
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 101
    invoke-static {v0, v1}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    return-object p0

    .line 105
    :catchall_1
    move-exception p1

    .line 106
    move-object v0, p0

    .line 107
    move-object p0, p1

    .line 108
    :goto_2
    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 109
    :catchall_2
    move-exception p1

    .line 110
    invoke-static {v0, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 111
    .line 112
    .line 113
    throw p1
.end method

.method public static final synthetic OooOo0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/Wp;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 6
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/o0oOo0o$OooOOOo;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;

    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOoO:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOoO:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;

    invoke-direct {v0, p2}, Lcom/ninja/engine/o0oOo0o$OooOOOo;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOoO0:Ljava/lang/Object;

    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    move-result-object v1

    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOoO:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOo:Ljava/lang/Object;

    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOo0o:Ljava/lang/Object;

    check-cast p1, Lcom/ninja/engine/Vk;

    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOo0O:Ljava/lang/Object;

    check-cast v2, Lcom/ninja/engine/Wp;

    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object p2, p0

    move-object p0, p1

    move-object p1, v2

    goto :goto_2

    :catchall_0
    move-exception p0

    goto/16 :goto_4

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOo:Ljava/lang/Object;

    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOo0o:Ljava/lang/Object;

    check-cast p1, Lcom/ninja/engine/Vk;

    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOo0O:Ljava/lang/Object;

    check-cast v2, Lcom/ninja/engine/Wp;

    :try_start_1
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v5, v0

    move-object v0, p0

    move-object p0, p1

    move-object p1, v2

    :goto_1
    move-object v2, v5

    goto :goto_3

    :cond_3
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    :try_start_2
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    move-result-object p2

    :goto_2
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOo0O:Ljava/lang/Object;

    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOo0o:Ljava/lang/Object;

    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOo:Ljava/lang/Object;

    iput v4, v0, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOoO:I

    invoke-interface {p2, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_4

    return-object v1

    :cond_4
    move-object v5, v0

    move-object v0, p2

    move-object p2, v2

    goto :goto_1

    :goto_3
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_6

    invoke-interface {v0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    move-result-object p2

    if-eqz p2, :cond_5

    iput-object p1, v2, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOo0O:Ljava/lang/Object;

    iput-object p0, v2, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOo0o:Ljava/lang/Object;

    iput-object v0, v2, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOo:Ljava/lang/Object;

    iput v3, v2, Lcom/ninja/engine/o0oOo0o$OooOOOo;->OooOoO:I

    invoke-interface {p1, p2, v2}, Lcom/ninja/engine/Wp;->OoooOOo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_5

    return-object v1

    :catchall_1
    move-exception p1

    move-object v5, p1

    move-object p1, p0

    move-object p0, v5

    goto :goto_4

    :cond_5
    move-object p2, v0

    move-object v0, v2

    goto :goto_2

    :cond_6
    sget-object p2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    const/4 p2, 0x0

    invoke-static {p0, p2}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    return-object p1

    :goto_4
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    move-exception p2

    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public static final OooOo00(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/Vk;
    .locals 3
    .param p0    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Vk<",
            "+TE;>;)",
            "Lcom/ninja/engine/Vk<",
            "TE;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOOO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/o0oOo0o$OooOOO;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-static {p0, v1, v0, v2, v1}, Lcom/ninja/engine/o0oOo0O;->OooOo00(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final synthetic OooOo0O(Lcom/ninja/engine/Vk;Ljava/util/Collection;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 5
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/o0oOo0o$OooOOOO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;->OooOoO:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;->OooOoO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lcom/ninja/engine/o0oOo0o$OooOOOO;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;->OooOoO0:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;->OooOoO:I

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
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;->OooOo:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 41
    .line 42
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;->OooOo0o:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Lcom/ninja/engine/Vk;

    .line 45
    .line 46
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;->OooOo0O:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v2, Ljava/util/Collection;

    .line 49
    .line 50
    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :catchall_0
    move-exception p0

    .line 55
    goto :goto_3

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :try_start_1
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 68
    .line 69
    .line 70
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 71
    move-object v4, p1

    .line 72
    move-object p1, p0

    .line 73
    move-object p0, p2

    .line 74
    move-object p2, v4

    .line 75
    :goto_1
    :try_start_2
    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;->OooOo0O:Ljava/lang/Object;

    .line 76
    .line 77
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;->OooOo0o:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;->OooOo:Ljava/lang/Object;

    .line 80
    .line 81
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOOOO;->OooOoO:I

    .line 82
    .line 83
    invoke-interface {p0, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-ne v2, v1, :cond_3

    .line 88
    .line 89
    return-object v1

    .line 90
    :cond_3
    move-object v4, v2

    .line 91
    move-object v2, p2

    .line 92
    move-object p2, v4

    .line 93
    :goto_2
    check-cast p2, Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    if-eqz p2, :cond_5

    .line 100
    .line 101
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    if-eqz p2, :cond_4

    .line 106
    .line 107
    invoke-interface {v2, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_4
    move-object p2, v2

    .line 111
    goto :goto_1

    .line 112
    :cond_5
    sget-object p0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 113
    .line 114
    const/4 p0, 0x0

    .line 115
    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    return-object v2

    .line 119
    :catchall_1
    move-exception p1

    .line 120
    move-object v4, p1

    .line 121
    move-object p1, p0

    .line 122
    move-object p0, v4

    .line 123
    :goto_3
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 124
    :catchall_2
    move-exception p2

    .line 125
    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 126
    .line 127
    .line 128
    throw p2
.end method

.method public static final synthetic OooOo0o(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 5
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0oOo0o$OooOOo0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOOo0;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOOo0;->OooOoO0:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOOo0;->OooOoO0:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOOo0;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0oOo0o$OooOOo0;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOOo0;->OooOo:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOOo0;->OooOoO0:I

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
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOOo0;->OooOo0o:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 41
    .line 42
    iget-object v0, v0, Lcom/ninja/engine/o0oOo0o$OooOOo0;->OooOo0O:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lcom/ninja/engine/Vk;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catchall_0
    move-exception p0

    .line 51
    goto :goto_2

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :try_start_1
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOOo0;->OooOo0O:Ljava/lang/Object;

    .line 68
    .line 69
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOOo0;->OooOo0o:Ljava/lang/Object;

    .line 70
    .line 71
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOOo0;->OooOoO0:I

    .line 72
    .line 73
    invoke-interface {p1, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 77
    if-ne v0, v1, :cond_3

    .line 78
    .line 79
    return-object v1

    .line 80
    :cond_3
    move-object v4, v0

    .line 81
    move-object v0, p0

    .line 82
    move-object p0, p1

    .line 83
    move-object p1, v4

    .line 84
    :goto_1
    :try_start_2
    check-cast p1, Ljava/lang/Boolean;

    .line 85
    .line 86
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_4

    .line 91
    .line 92
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 96
    const/4 p1, 0x0

    .line 97
    invoke-static {v0, p1}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    return-object p0

    .line 101
    :cond_4
    :try_start_3
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 102
    .line 103
    const-string p1, "ReceiveChannel is empty."

    .line 104
    .line 105
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 109
    :catchall_1
    move-exception p1

    .line 110
    move-object v0, p0

    .line 111
    move-object p0, p1

    .line 112
    :goto_2
    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 113
    :catchall_2
    move-exception p1

    .line 114
    invoke-static {v0, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 115
    .line 116
    .line 117
    throw p1
.end method

.method public static synthetic OooOoO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->OooOooO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final synthetic OooOoO0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooO0oO(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    new-instance v5, Lcom/ninja/engine/o0oOo0o$OooOOoo;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v5, p0, p2, v1}, Lcom/ninja/engine/o0oOo0o$OooOOoo;-><init>(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/Nh;->OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final synthetic OooOoOO(Lcom/ninja/engine/Vk;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 7
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/o0oOo0o$OooOo00;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOo00;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOoOO:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOoOO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOo00;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lcom/ninja/engine/o0oOo0o$OooOo00;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOoO:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOoOO:I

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
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOoO0:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 41
    .line 42
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOo:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Lcom/ninja/engine/Vk;

    .line 45
    .line 46
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOo0o:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v2, Lcom/ninja/engine/gl$OooO0o;

    .line 49
    .line 50
    iget-object v4, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOo0O:Ljava/lang/Object;

    .line 51
    .line 52
    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :catchall_0
    move-exception p0

    .line 57
    goto/16 :goto_3

    .line 58
    .line 59
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    new-instance p2, Lcom/ninja/engine/gl$OooO0o;

    .line 71
    .line 72
    invoke-direct {p2}, Lcom/ninja/engine/gl$OooO0o;-><init>()V

    .line 73
    .line 74
    .line 75
    :try_start_1
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 76
    .line 77
    .line 78
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 79
    move-object v6, p1

    .line 80
    move-object p1, p0

    .line 81
    move-object p0, v2

    .line 82
    move-object v2, p2

    .line 83
    move-object p2, v6

    .line 84
    :goto_1
    :try_start_2
    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOo0O:Ljava/lang/Object;

    .line 85
    .line 86
    iput-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOo0o:Ljava/lang/Object;

    .line 87
    .line 88
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOo:Ljava/lang/Object;

    .line 89
    .line 90
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOoO0:Ljava/lang/Object;

    .line 91
    .line 92
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOo00;->OooOoOO:I

    .line 93
    .line 94
    invoke-interface {p0, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    if-ne v4, v1, :cond_3

    .line 99
    .line 100
    return-object v1

    .line 101
    :cond_3
    move-object v6, v4

    .line 102
    move-object v4, p2

    .line 103
    move-object p2, v6

    .line 104
    :goto_2
    check-cast p2, Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    const/4 v5, 0x0

    .line 111
    if-eqz p2, :cond_5

    .line 112
    .line 113
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-static {v4, p2}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    if-eqz p2, :cond_4

    .line 122
    .line 123
    iget p0, v2, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    .line 124
    .line 125
    invoke-static {p0}, Lcom/ninja/engine/o0oOo000;->OooO0o(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 129
    invoke-static {p1, v5}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 130
    .line 131
    .line 132
    return-object p0

    .line 133
    :cond_4
    :try_start_3
    iget p2, v2, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    .line 134
    .line 135
    add-int/2addr p2, v3

    .line 136
    iput p2, v2, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    .line 137
    .line 138
    move-object p2, v4

    .line 139
    goto :goto_1

    .line 140
    :cond_5
    sget-object p0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 141
    .line 142
    invoke-static {p1, v5}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 143
    .line 144
    .line 145
    const/4 p0, -0x1

    .line 146
    invoke-static {p0}, Lcom/ninja/engine/o0oOo000;->OooO0o(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0

    .line 151
    :catchall_1
    move-exception p1

    .line 152
    move-object v6, p1

    .line 153
    move-object p1, p0

    .line 154
    move-object p0, v6

    .line 155
    :goto_3
    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 156
    :catchall_2
    move-exception p2

    .line 157
    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 158
    .line 159
    .line 160
    throw p2
.end method

.method public static final synthetic OooOoo(Lcom/ninja/engine/Vk;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 7
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/o0oOo0o$OooOo0O;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;

    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOoo0:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOoo0:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;

    invoke-direct {v0, p2}, Lcom/ninja/engine/o0oOo0o$OooOo0O;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOoOO:Ljava/lang/Object;

    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    move-result-object v1

    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOoo0:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOoO:Ljava/lang/Object;

    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOoO0:Ljava/lang/Object;

    check-cast p1, Lcom/ninja/engine/Vk;

    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOo:Ljava/lang/Object;

    check-cast v2, Lcom/ninja/engine/gl$OooO0o;

    iget-object v4, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOo0o:Ljava/lang/Object;

    check-cast v4, Lcom/ninja/engine/gl$OooO0o;

    iget-object v5, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOo0O:Ljava/lang/Object;

    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p0

    goto/16 :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    new-instance p2, Lcom/ninja/engine/gl$OooO0o;

    invoke-direct {p2}, Lcom/ninja/engine/gl$OooO0o;-><init>()V

    const/4 v2, -0x1

    iput v2, p2, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    new-instance v2, Lcom/ninja/engine/gl$OooO0o;

    invoke-direct {v2}, Lcom/ninja/engine/gl$OooO0o;-><init>()V

    :try_start_1
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object v6, p1

    move-object p1, p0

    move-object p0, v4

    move-object v4, p2

    move-object p2, v6

    :goto_1
    :try_start_2
    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOo0O:Ljava/lang/Object;

    iput-object v4, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOo0o:Ljava/lang/Object;

    iput-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOo:Ljava/lang/Object;

    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOoO0:Ljava/lang/Object;

    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOoO:Ljava/lang/Object;

    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOo0O;->OooOoo0:I

    invoke-interface {p0, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v1, :cond_3

    return-object v1

    :cond_3
    move-object v6, v5

    move-object v5, p2

    move-object p2, v6

    :goto_2
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_5

    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    move-result-object p2

    invoke-static {v5, p2}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_4

    iget p2, v2, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    iput p2, v4, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    :cond_4
    iget p2, v2, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    add-int/2addr p2, v3

    iput p2, v2, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    move-object p2, v5

    goto :goto_1

    :cond_5
    sget-object p0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const/4 p0, 0x0

    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    iget p0, v4, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    invoke-static {p0}, Lcom/ninja/engine/o0oOo000;->OooO0o(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :catchall_1
    move-exception p1

    move-object v6, p1

    move-object p1, p0

    move-object p0, v6

    :goto_3
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    move-exception p2

    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public static final synthetic OooOoo0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 6
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0oOo0o$OooOo0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOo0;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOoO:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOoO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOo0;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0oOo0o$OooOo0;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOoO0:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOoO:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOo:Ljava/lang/Object;

    .line 42
    .line 43
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOo0o:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, Lcom/ninja/engine/o0oOOooo;

    .line 46
    .line 47
    iget-object v4, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOo0O:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v4, Lcom/ninja/engine/Vk;

    .line 50
    .line 51
    :try_start_0
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    goto :goto_3

    .line 55
    :catchall_0
    move-exception p0

    .line 56
    move-object v2, v4

    .line 57
    goto/16 :goto_4

    .line 58
    .line 59
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :cond_2
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOo0o:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 70
    .line 71
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOo0O:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v2, Lcom/ninja/engine/Vk;

    .line 74
    .line 75
    :try_start_1
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catchall_1
    move-exception p0

    .line 80
    goto/16 :goto_4

    .line 81
    .line 82
    :cond_3
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :try_start_2
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOo0O:Ljava/lang/Object;

    .line 90
    .line 91
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOo0o:Ljava/lang/Object;

    .line 92
    .line 93
    iput v4, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOoO:I

    .line 94
    .line 95
    invoke-interface {p1, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 99
    if-ne v2, v1, :cond_4

    .line 100
    .line 101
    return-object v1

    .line 102
    :cond_4
    move-object v5, v2

    .line 103
    move-object v2, p0

    .line 104
    move-object p0, p1

    .line 105
    move-object p1, v5

    .line 106
    :goto_1
    :try_start_3
    check-cast p1, Ljava/lang/Boolean;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_7

    .line 113
    .line 114
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 118
    move-object v5, v2

    .line 119
    move-object v2, p0

    .line 120
    move-object p0, v5

    .line 121
    :goto_2
    :try_start_4
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOo0O:Ljava/lang/Object;

    .line 122
    .line 123
    iput-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOo0o:Ljava/lang/Object;

    .line 124
    .line 125
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOo:Ljava/lang/Object;

    .line 126
    .line 127
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOo0;->OooOoO:I

    .line 128
    .line 129
    invoke-interface {v2, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 133
    if-ne v4, v1, :cond_5

    .line 134
    .line 135
    return-object v1

    .line 136
    :cond_5
    move-object v5, v4

    .line 137
    move-object v4, p0

    .line 138
    move-object p0, p1

    .line 139
    move-object p1, v5

    .line 140
    :goto_3
    :try_start_5
    check-cast p1, Ljava/lang/Boolean;

    .line 141
    .line 142
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    if-eqz p1, :cond_6

    .line 147
    .line 148
    invoke-interface {v2}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 152
    move-object p0, v4

    .line 153
    goto :goto_2

    .line 154
    :cond_6
    const/4 p1, 0x0

    .line 155
    invoke-static {v4, p1}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 156
    .line 157
    .line 158
    return-object p0

    .line 159
    :catchall_2
    move-exception p1

    .line 160
    move-object v2, p0

    .line 161
    move-object p0, p1

    .line 162
    goto :goto_4

    .line 163
    :cond_7
    :try_start_6
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 164
    .line 165
    const-string p1, "ReceiveChannel is empty."

    .line 166
    .line 167
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 171
    :goto_4
    :try_start_7
    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 172
    :catchall_3
    move-exception p1

    .line 173
    invoke-static {v2, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 174
    .line 175
    .line 176
    throw p1
.end method

.method public static final synthetic OooOooO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 7
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0oOo0o$OooOo0o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOoO:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOoO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0oOo0o$OooOo0o;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOoO0:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOoO:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    const/4 v5, 0x0

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOo:Ljava/lang/Object;

    .line 43
    .line 44
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOo0o:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, Lcom/ninja/engine/o0oOOooo;

    .line 47
    .line 48
    iget-object v4, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOo0O:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v4, Lcom/ninja/engine/Vk;

    .line 51
    .line 52
    :try_start_0
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    goto :goto_3

    .line 56
    :catchall_0
    move-exception p0

    .line 57
    move-object v2, v4

    .line 58
    goto/16 :goto_4

    .line 59
    .line 60
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0

    .line 68
    :cond_2
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOo0o:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 71
    .line 72
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOo0O:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v2, Lcom/ninja/engine/Vk;

    .line 75
    .line 76
    :try_start_1
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :catchall_1
    move-exception p0

    .line 81
    goto :goto_4

    .line 82
    :cond_3
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :try_start_2
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOo0O:Ljava/lang/Object;

    .line 90
    .line 91
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOo0o:Ljava/lang/Object;

    .line 92
    .line 93
    iput v4, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOoO:I

    .line 94
    .line 95
    invoke-interface {p1, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 99
    if-ne v2, v1, :cond_4

    .line 100
    .line 101
    return-object v1

    .line 102
    :cond_4
    move-object v6, v2

    .line 103
    move-object v2, p0

    .line 104
    move-object p0, p1

    .line 105
    move-object p1, v6

    .line 106
    :goto_1
    :try_start_3
    check-cast p1, Ljava/lang/Boolean;

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 109
    .line 110
    .line 111
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 112
    if-nez p1, :cond_5

    .line 113
    .line 114
    invoke-static {v2, v5}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 115
    .line 116
    .line 117
    return-object v5

    .line 118
    :cond_5
    :try_start_4
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 122
    move-object v6, v2

    .line 123
    move-object v2, p0

    .line 124
    move-object p0, v6

    .line 125
    :goto_2
    :try_start_5
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOo0O:Ljava/lang/Object;

    .line 126
    .line 127
    iput-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOo0o:Ljava/lang/Object;

    .line 128
    .line 129
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOo:Ljava/lang/Object;

    .line 130
    .line 131
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOo0o;->OooOoO:I

    .line 132
    .line 133
    invoke-interface {v2, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 137
    if-ne v4, v1, :cond_6

    .line 138
    .line 139
    return-object v1

    .line 140
    :cond_6
    move-object v6, v4

    .line 141
    move-object v4, p0

    .line 142
    move-object p0, p1

    .line 143
    move-object p1, v6

    .line 144
    :goto_3
    :try_start_6
    check-cast p1, Ljava/lang/Boolean;

    .line 145
    .line 146
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-eqz p1, :cond_7

    .line 151
    .line 152
    invoke-interface {v2}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 156
    move-object p0, v4

    .line 157
    goto :goto_2

    .line 158
    :cond_7
    invoke-static {v4, v5}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 159
    .line 160
    .line 161
    return-object p0

    .line 162
    :catchall_2
    move-exception p1

    .line 163
    move-object v2, p0

    .line 164
    move-object p0, p1

    .line 165
    :goto_4
    :try_start_7
    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 166
    :catchall_3
    move-exception p1

    .line 167
    invoke-static {v2, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 168
    .line 169
    .line 170
    throw p1
.end method

.method public static final OooOooo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;
    .locals 8
    .param p0    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Vk<",
            "+TE;>;",
            "Lcom/ninja/engine/oO0OoO;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TE;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/Vk<",
            "TR;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooO0oO(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    new-instance v5, Lcom/ninja/engine/o0oOo0o$OooOo;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v5, p0, p2, v1}, Lcom/ninja/engine/o0oOo0o$OooOo;-><init>(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/Nh;->OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final synthetic Oooo(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/Vk;
    .locals 3
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Left for binary compatibility"
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOoo;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/o0oOo0o$OooOoo;-><init>(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-static {p0, v1, v0, v2, v1}, Lcom/ninja/engine/o0oOo0O;->Oooo0OO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final synthetic Oooo0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/Vk;
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->Oooo0o0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/Vk;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooOoO0(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/Vk;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic Oooo000(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->Oooo0O0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final Oooo00O(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/Vk;
    .locals 8
    .param p0    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OOO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Vk<",
            "+TE;>;",
            "Lcom/ninja/engine/oO0OoO;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Ljava/lang/Integer;",
            "-TE;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/Vk<",
            "TR;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooO0oO(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    new-instance v5, Lcom/ninja/engine/o0oOo0o$OooOoO0;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v5, p0, p2, v1}, Lcom/ninja/engine/o0oOo0o$OooOoO0;-><init>(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/Nh;->OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static synthetic Oooo00o(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OOO00;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->Oooo0o0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic Oooo0O0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OOO00;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->Oooo0oO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final synthetic Oooo0OO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->Oooo0O0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooOoO0(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/Vk;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static final synthetic Oooo0o(Lcom/ninja/engine/Vk;Ljava/util/Comparator;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/o0oOo0o$OooOoO;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOoO;

    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOoOO:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOoOO:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOoO;

    invoke-direct {v0, p2}, Lcom/ninja/engine/o0oOo0o$OooOoO;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOoO:Ljava/lang/Object;

    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    move-result-object v1

    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOoOO:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOoO0:Ljava/lang/Object;

    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOo:Ljava/lang/Object;

    check-cast p1, Lcom/ninja/engine/o0oOOooo;

    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOo0o:Ljava/lang/Object;

    check-cast v2, Lcom/ninja/engine/Vk;

    iget-object v4, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOo0O:Ljava/lang/Object;

    check-cast v4, Ljava/util/Comparator;

    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v7, v0

    move-object v0, p0

    move-object p0, v2

    :goto_1
    move-object v2, v7

    goto/16 :goto_4

    :catchall_0
    move-exception p0

    move-object p1, v2

    goto/16 :goto_6

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOo:Ljava/lang/Object;

    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOo0o:Ljava/lang/Object;

    check-cast p1, Lcom/ninja/engine/Vk;

    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOo0O:Ljava/lang/Object;

    check-cast v2, Ljava/util/Comparator;

    :try_start_1
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p0

    goto/16 :goto_6

    :cond_3
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    :try_start_2
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    move-result-object p2

    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOo0O:Ljava/lang/Object;

    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOo0o:Ljava/lang/Object;

    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOo:Ljava/lang/Object;

    iput v4, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOoOO:I

    invoke-interface {p2, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-ne v2, v1, :cond_4

    return-object v1

    :cond_4
    move-object v7, p1

    move-object p1, p0

    move-object p0, p2

    move-object p2, v2

    move-object v2, v7

    :goto_2
    :try_start_3
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-nez p2, :cond_5

    invoke-static {p1, v5}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    return-object v5

    :cond_5
    :try_start_4
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    move-result-object p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    move-object v4, v2

    move-object v7, p1

    move-object p1, p0

    move-object p0, v7

    :goto_3
    :try_start_5
    iput-object v4, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOo0O:Ljava/lang/Object;

    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOo0o:Ljava/lang/Object;

    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOo:Ljava/lang/Object;

    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOoO0:Ljava/lang/Object;

    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOoO;->OooOoOO:I

    invoke-interface {p1, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_6

    return-object v1

    :cond_6
    move-object v7, v0

    move-object v0, p2

    move-object p2, v2

    goto :goto_1

    :goto_4
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_8

    invoke-interface {p1}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    move-result-object p2

    invoke-interface {v4, v0, p2}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v6
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    if-gez v6, :cond_7

    :goto_5
    move-object v0, v2

    goto :goto_3

    :cond_7
    move-object p2, v0

    goto :goto_5

    :catchall_2
    move-exception p1

    move-object v7, p1

    move-object p1, p0

    move-object p0, v7

    goto :goto_6

    :cond_8
    invoke-static {p0, v5}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    return-object v0

    :goto_6
    :try_start_6
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :catchall_3
    move-exception p2

    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public static synthetic Oooo0o0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->Oooo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final synthetic Oooo0oO(Lcom/ninja/engine/Vk;Ljava/util/Comparator;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/o0oOo0o$OooOoOO;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;

    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOoOO:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOoOO:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;

    invoke-direct {v0, p2}, Lcom/ninja/engine/o0oOo0o$OooOoOO;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOoO:Ljava/lang/Object;

    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    move-result-object v1

    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOoOO:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOoO0:Ljava/lang/Object;

    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOo:Ljava/lang/Object;

    check-cast p1, Lcom/ninja/engine/o0oOOooo;

    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOo0o:Ljava/lang/Object;

    check-cast v2, Lcom/ninja/engine/Vk;

    iget-object v4, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOo0O:Ljava/lang/Object;

    check-cast v4, Ljava/util/Comparator;

    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v7, v0

    move-object v0, p0

    move-object p0, v2

    :goto_1
    move-object v2, v7

    goto/16 :goto_4

    :catchall_0
    move-exception p0

    move-object p1, v2

    goto/16 :goto_6

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOo:Ljava/lang/Object;

    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOo0o:Ljava/lang/Object;

    check-cast p1, Lcom/ninja/engine/Vk;

    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOo0O:Ljava/lang/Object;

    check-cast v2, Ljava/util/Comparator;

    :try_start_1
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p0

    goto/16 :goto_6

    :cond_3
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    :try_start_2
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    move-result-object p2

    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOo0O:Ljava/lang/Object;

    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOo0o:Ljava/lang/Object;

    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOo:Ljava/lang/Object;

    iput v4, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOoOO:I

    invoke-interface {p2, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-ne v2, v1, :cond_4

    return-object v1

    :cond_4
    move-object v7, p1

    move-object p1, p0

    move-object p0, p2

    move-object p2, v2

    move-object v2, v7

    :goto_2
    :try_start_3
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-nez p2, :cond_5

    invoke-static {p1, v5}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    return-object v5

    :cond_5
    :try_start_4
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    move-result-object p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    move-object v4, v2

    move-object v7, p1

    move-object p1, p0

    move-object p0, v7

    :goto_3
    :try_start_5
    iput-object v4, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOo0O:Ljava/lang/Object;

    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOo0o:Ljava/lang/Object;

    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOo:Ljava/lang/Object;

    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOoO0:Ljava/lang/Object;

    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOoOO;->OooOoOO:I

    invoke-interface {p1, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_6

    return-object v1

    :cond_6
    move-object v7, v0

    move-object v0, p2

    move-object p2, v2

    goto :goto_1

    :goto_4
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_8

    invoke-interface {p1}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    move-result-object p2

    invoke-interface {v4, v0, p2}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v6
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    if-lez v6, :cond_7

    :goto_5
    move-object v0, v2

    goto :goto_3

    :cond_7
    move-object p2, v0

    goto :goto_5

    :catchall_2
    move-exception p1

    move-object v7, p1

    move-object p1, p0

    move-object p0, v7

    goto :goto_6

    :cond_8
    invoke-static {p0, v5}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    return-object v0

    :goto_6
    :try_start_6
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :catchall_3
    move-exception p2

    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public static final synthetic Oooo0oo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0oOo0o$OooOoo0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOoo0;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOoo0;->OooOo:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOoo0;->OooOo:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOoo0;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0oOo0o$OooOoo0;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOoo0;->OooOo0o:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOoo0;->OooOo:I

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
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOoo0;->OooOo0O:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/ninja/engine/Vk;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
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
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :try_start_1
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOoo0;->OooOo0O:Ljava/lang/Object;

    .line 64
    .line 65
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOoo0;->OooOo:I

    .line 66
    .line 67
    invoke-interface {p1, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    xor-int/2addr p1, v3

    .line 81
    invoke-static {p1}, Lcom/ninja/engine/o0oOo000;->OooO00o(Z)Ljava/lang/Boolean;

    .line 82
    .line 83
    .line 84
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    const/4 v0, 0x0

    .line 86
    invoke-static {p0, v0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    return-object p1

    .line 90
    :goto_2
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 91
    :catchall_1
    move-exception v0

    .line 92
    invoke-static {p0, p1}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    throw v0
.end method

.method public static synthetic OoooO(Lcom/ninja/engine/Vk;ILcom/ninja/engine/oO0OoO;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->OoooOoo(Lcom/ninja/engine/Vk;ILcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final synthetic OoooO0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 7
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0oOo0o$OooOooo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOooo;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOoO0:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOoO0:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOooo;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0oOo0o$OooOooo;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOo:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOoO0:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    const/4 v5, 0x0

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOo0o:Ljava/lang/Object;

    .line 43
    .line 44
    iget-object v0, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOo0O:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lcom/ninja/engine/Vk;

    .line 47
    .line 48
    :try_start_0
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :catchall_0
    move-exception p0

    .line 53
    move-object v2, v0

    .line 54
    goto :goto_3

    .line 55
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    .line 59
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_2
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOo0o:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 66
    .line 67
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOo0O:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v2, Lcom/ninja/engine/Vk;

    .line 70
    .line 71
    :try_start_1
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :catchall_1
    move-exception p0

    .line 76
    goto :goto_3

    .line 77
    :cond_3
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :try_start_2
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOo0O:Ljava/lang/Object;

    .line 85
    .line 86
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOo0o:Ljava/lang/Object;

    .line 87
    .line 88
    iput v4, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOoO0:I

    .line 89
    .line 90
    invoke-interface {p1, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 94
    if-ne v2, v1, :cond_4

    .line 95
    .line 96
    return-object v1

    .line 97
    :cond_4
    move-object v6, v2

    .line 98
    move-object v2, p0

    .line 99
    move-object p0, p1

    .line 100
    move-object p1, v6

    .line 101
    :goto_1
    :try_start_3
    check-cast p1, Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 107
    if-nez p1, :cond_5

    .line 108
    .line 109
    invoke-static {v2, v5}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    return-object v5

    .line 113
    :cond_5
    :try_start_4
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    iput-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOo0O:Ljava/lang/Object;

    .line 118
    .line 119
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOo0o:Ljava/lang/Object;

    .line 120
    .line 121
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOooo;->OooOoO0:I

    .line 122
    .line 123
    invoke-interface {p0, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 127
    if-ne p0, v1, :cond_6

    .line 128
    .line 129
    return-object v1

    .line 130
    :cond_6
    move-object v0, v2

    .line 131
    move-object v6, p1

    .line 132
    move-object p1, p0

    .line 133
    move-object p0, v6

    .line 134
    :goto_2
    :try_start_5
    check-cast p1, Ljava/lang/Boolean;

    .line 135
    .line 136
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 137
    .line 138
    .line 139
    move-result p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 140
    invoke-static {v0, v5}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    if-eqz p1, :cond_7

    .line 144
    .line 145
    return-object v5

    .line 146
    :cond_7
    return-object p0

    .line 147
    :catchall_2
    move-exception p1

    .line 148
    move-object v2, p0

    .line 149
    move-object p0, p1

    .line 150
    :goto_3
    :try_start_6
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 151
    :catchall_3
    move-exception p1

    .line 152
    invoke-static {v2, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 153
    .line 154
    .line 155
    throw p1
.end method

.method public static final synthetic OoooO00(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 6
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0oOo0o$OooOooO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$OooOooO;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOoO0:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOoO0:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$OooOooO;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0oOo0o$OooOooO;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOo:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOoO0:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOo0o:Ljava/lang/Object;

    .line 42
    .line 43
    iget-object v0, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOo0O:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Lcom/ninja/engine/Vk;

    .line 46
    .line 47
    :try_start_0
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    goto :goto_2

    .line 51
    :catchall_0
    move-exception p0

    .line 52
    move-object v2, v0

    .line 53
    goto/16 :goto_3

    .line 54
    .line 55
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    .line 59
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_2
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOo0o:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 66
    .line 67
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOo0O:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v2, Lcom/ninja/engine/Vk;

    .line 70
    .line 71
    :try_start_1
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :catchall_1
    move-exception p0

    .line 76
    goto :goto_3

    .line 77
    :cond_3
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :try_start_2
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOo0O:Ljava/lang/Object;

    .line 85
    .line 86
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOo0o:Ljava/lang/Object;

    .line 87
    .line 88
    iput v4, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOoO0:I

    .line 89
    .line 90
    invoke-interface {p1, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 94
    if-ne v2, v1, :cond_4

    .line 95
    .line 96
    return-object v1

    .line 97
    :cond_4
    move-object v5, v2

    .line 98
    move-object v2, p0

    .line 99
    move-object p0, p1

    .line 100
    move-object p1, v5

    .line 101
    :goto_1
    :try_start_3
    check-cast p1, Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_7

    .line 108
    .line 109
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iput-object v2, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOo0O:Ljava/lang/Object;

    .line 114
    .line 115
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOo0o:Ljava/lang/Object;

    .line 116
    .line 117
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$OooOooO;->OooOoO0:I

    .line 118
    .line 119
    invoke-interface {p0, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 123
    if-ne p0, v1, :cond_5

    .line 124
    .line 125
    return-object v1

    .line 126
    :cond_5
    move-object v0, v2

    .line 127
    move-object v5, p1

    .line 128
    move-object p1, p0

    .line 129
    move-object p0, v5

    .line 130
    :goto_2
    :try_start_4
    check-cast p1, Ljava/lang/Boolean;

    .line 131
    .line 132
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 133
    .line 134
    .line 135
    move-result p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 136
    if-nez p1, :cond_6

    .line 137
    .line 138
    const/4 p1, 0x0

    .line 139
    invoke-static {v0, p1}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 140
    .line 141
    .line 142
    return-object p0

    .line 143
    :cond_6
    :try_start_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 144
    .line 145
    const-string p1, "ReceiveChannel has more than one element."

    .line 146
    .line 147
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 151
    :cond_7
    :try_start_6
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 152
    .line 153
    const-string p1, "ReceiveChannel is empty."

    .line 154
    .line 155
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 159
    :catchall_2
    move-exception p1

    .line 160
    move-object v2, p0

    .line 161
    move-object p0, p1

    .line 162
    :goto_3
    :try_start_7
    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 163
    :catchall_3
    move-exception p1

    .line 164
    invoke-static {v2, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 165
    .line 166
    .line 167
    throw p1
.end method

.method public static final synthetic OoooO0O(Lcom/ninja/engine/Vk;ILcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/Vk;
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooO0oO(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    new-instance v5, Lcom/ninja/engine/o0oOo0o$Oooo000;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v5, p1, p0, v1}, Lcom/ninja/engine/o0oOo0o$Oooo000;-><init>(ILcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p2

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/Nh;->OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final synthetic OoooOO0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooO0oO(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    new-instance v5, Lcom/ninja/engine/o0oOo0o$Oooo00O;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v5, p0, p2, v1}, Lcom/ninja/engine/o0oOo0o$Oooo00O;-><init>(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/Nh;->OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final OoooOOO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/Wp;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 6
    .param p0    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/Wp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            "C::",
            "Lcom/ninja/engine/Wp<",
            "-TE;>;>(",
            "Lcom/ninja/engine/Vk<",
            "+TE;>;TC;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TC;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/o0oOo0o$Oooo00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOoO:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOoO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lcom/ninja/engine/o0oOo0o$Oooo00o;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOoO0:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOoO:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v4, :cond_3

    .line 38
    .line 39
    if-ne v2, v3, :cond_2

    .line 40
    .line 41
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOo:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 44
    .line 45
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOo0o:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, Lcom/ninja/engine/Vk;

    .line 48
    .line 49
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOo0O:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v2, Lcom/ninja/engine/Wp;

    .line 52
    .line 53
    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    .line 56
    :cond_1
    move-object p2, p0

    .line 57
    move-object p0, p1

    .line 58
    move-object p1, v2

    .line 59
    goto :goto_1

    .line 60
    :catchall_0
    move-exception p0

    .line 61
    goto :goto_3

    .line 62
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p0

    .line 70
    :cond_3
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOo:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 73
    .line 74
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOo0o:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p1, Lcom/ninja/engine/Vk;

    .line 77
    .line 78
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOo0O:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v2, Lcom/ninja/engine/Wp;

    .line 81
    .line 82
    :try_start_1
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_4
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :try_start_2
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    :goto_1
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOo0O:Ljava/lang/Object;

    .line 94
    .line 95
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOo0o:Ljava/lang/Object;

    .line 96
    .line 97
    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOo:Ljava/lang/Object;

    .line 98
    .line 99
    iput v4, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOoO:I

    .line 100
    .line 101
    invoke-interface {p2, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 105
    if-ne v2, v1, :cond_5

    .line 106
    .line 107
    return-object v1

    .line 108
    :cond_5
    move-object v5, p1

    .line 109
    move-object p1, p0

    .line 110
    move-object p0, p2

    .line 111
    move-object p2, v2

    .line 112
    move-object v2, v5

    .line 113
    :goto_2
    :try_start_3
    check-cast p2, Ljava/lang/Boolean;

    .line 114
    .line 115
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    if-eqz p2, :cond_6

    .line 120
    .line 121
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    iput-object v2, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOo0O:Ljava/lang/Object;

    .line 126
    .line 127
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOo0o:Ljava/lang/Object;

    .line 128
    .line 129
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOo:Ljava/lang/Object;

    .line 130
    .line 131
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$Oooo00o;->OooOoO:I

    .line 132
    .line 133
    invoke-interface {v2, p2, v0}, Lcom/ninja/engine/Wp;->OoooOOo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    if-ne p2, v1, :cond_1

    .line 138
    .line 139
    return-object v1

    .line 140
    :cond_6
    sget-object p0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 141
    .line 142
    const/4 p0, 0x0

    .line 143
    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 144
    .line 145
    .line 146
    return-object v2

    .line 147
    :catchall_1
    move-exception p1

    .line 148
    move-object v5, p1

    .line 149
    move-object p1, p0

    .line 150
    move-object p0, v5

    .line 151
    :goto_3
    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 152
    :catchall_2
    move-exception p2

    .line 153
    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    throw p2
.end method

.method public static final OoooOOo(Lcom/ninja/engine/Vk;Ljava/util/Collection;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 5
    .param p0    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/util/Collection;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            "C::",
            "Ljava/util/Collection<",
            "-TE;>;>(",
            "Lcom/ninja/engine/Vk<",
            "+TE;>;TC;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TC;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/o0oOo0o$Oooo0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$Oooo0;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$Oooo0;->OooOoO:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$Oooo0;->OooOoO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$Oooo0;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lcom/ninja/engine/o0oOo0o$Oooo0;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/o0oOo0o$Oooo0;->OooOoO0:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$Oooo0;->OooOoO:I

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
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$Oooo0;->OooOo:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 41
    .line 42
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$Oooo0;->OooOo0o:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Lcom/ninja/engine/Vk;

    .line 45
    .line 46
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$Oooo0;->OooOo0O:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v2, Ljava/util/Collection;

    .line 49
    .line 50
    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :catchall_0
    move-exception p0

    .line 55
    goto :goto_3

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :try_start_1
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 68
    .line 69
    .line 70
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 71
    move-object v4, p1

    .line 72
    move-object p1, p0

    .line 73
    move-object p0, p2

    .line 74
    move-object p2, v4

    .line 75
    :goto_1
    :try_start_2
    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$Oooo0;->OooOo0O:Ljava/lang/Object;

    .line 76
    .line 77
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$Oooo0;->OooOo0o:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$Oooo0;->OooOo:Ljava/lang/Object;

    .line 80
    .line 81
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$Oooo0;->OooOoO:I

    .line 82
    .line 83
    invoke-interface {p0, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-ne v2, v1, :cond_3

    .line 88
    .line 89
    return-object v1

    .line 90
    :cond_3
    move-object v4, v2

    .line 91
    move-object v2, p2

    .line 92
    move-object p2, v4

    .line 93
    :goto_2
    check-cast p2, Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    if-eqz p2, :cond_4

    .line 100
    .line 101
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-interface {v2, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-object p2, v2

    .line 109
    goto :goto_1

    .line 110
    :cond_4
    sget-object p0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 111
    .line 112
    const/4 p0, 0x0

    .line 113
    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 114
    .line 115
    .line 116
    return-object v2

    .line 117
    :catchall_1
    move-exception p1

    .line 118
    move-object v4, p1

    .line 119
    move-object p1, p0

    .line 120
    move-object p0, v4

    .line 121
    :goto_3
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 122
    :catchall_2
    move-exception p2

    .line 123
    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 124
    .line 125
    .line 126
    throw p2
.end method

.method public static final synthetic OoooOo0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0, p1}, Lcom/ninja/engine/o0oOo0O;->OoooooO(Lcom/ninja/engine/Vk;Ljava/util/Map;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final OoooOoO(Lcom/ninja/engine/Vk;Ljava/util/Map;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 6
    .param p0    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/util/Map;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            "M::",
            "Ljava/util/Map<",
            "-TK;-TV;>;>(",
            "Lcom/ninja/engine/Vk<",
            "+",
            "Lcom/ninja/engine/kd<",
            "+TK;+TV;>;>;TM;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TM;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/o0oOo0o$Oooo0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;->OooOoO:I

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
    iput v1, v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;->OooOoO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lcom/ninja/engine/o0oOo0o$Oooo0O0;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;->OooOoO0:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;->OooOoO:I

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
    iget-object p0, v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;->OooOo:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/ninja/engine/o0oOOooo;

    .line 41
    .line 42
    iget-object p1, v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;->OooOo0o:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Lcom/ninja/engine/Vk;

    .line 45
    .line 46
    iget-object v2, v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;->OooOo0O:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v2, Ljava/util/Map;

    .line 49
    .line 50
    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :catchall_0
    move-exception p0

    .line 55
    goto :goto_3

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :try_start_1
    invoke-interface {p0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 68
    .line 69
    .line 70
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 71
    move-object v5, p1

    .line 72
    move-object p1, p0

    .line 73
    move-object p0, p2

    .line 74
    move-object p2, v5

    .line 75
    :goto_1
    :try_start_2
    iput-object p2, v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;->OooOo0O:Ljava/lang/Object;

    .line 76
    .line 77
    iput-object p1, v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;->OooOo0o:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object p0, v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;->OooOo:Ljava/lang/Object;

    .line 80
    .line 81
    iput v3, v0, Lcom/ninja/engine/o0oOo0o$Oooo0O0;->OooOoO:I

    .line 82
    .line 83
    invoke-interface {p0, v0}, Lcom/ninja/engine/o0oOOooo;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-ne v2, v1, :cond_3

    .line 88
    .line 89
    return-object v1

    .line 90
    :cond_3
    move-object v5, v2

    .line 91
    move-object v2, p2

    .line 92
    move-object p2, v5

    .line 93
    :goto_2
    check-cast p2, Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    if-eqz p2, :cond_4

    .line 100
    .line 101
    invoke-interface {p0}, Lcom/ninja/engine/o0oOOooo;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    check-cast p2, Lcom/ninja/engine/kd;

    .line 106
    .line 107
    invoke-virtual {p2}, Lcom/ninja/engine/kd;->OooO0o0()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    invoke-virtual {p2}, Lcom/ninja/engine/kd;->OooO0o()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    invoke-interface {v2, v4, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-object p2, v2

    .line 119
    goto :goto_1

    .line 120
    :cond_4
    sget-object p0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 121
    .line 122
    const/4 p0, 0x0

    .line 123
    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 124
    .line 125
    .line 126
    return-object v2

    .line 127
    :catchall_1
    move-exception p1

    .line 128
    move-object v5, p1

    .line 129
    move-object p1, p0

    .line 130
    move-object p0, v5

    .line 131
    :goto_3
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 132
    :catchall_2
    move-exception p2

    .line 133
    invoke-static {p1, p0}, Lcom/ninja/engine/o0oOo0O;->OooO0O0(Lcom/ninja/engine/Vk;Ljava/lang/Throwable;)V

    .line 134
    .line 135
    .line 136
    throw p2
.end method

.method public static final synthetic OoooOoo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0, p1}, Lcom/ninja/engine/o0oOo0O;->OooooOo(Lcom/ninja/engine/Vk;Ljava/util/Collection;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final Ooooo00(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .param p0    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Vk<",
            "+TE;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/util/Set<",
            "TE;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0, p1}, Lcom/ninja/engine/o0oOo0O;->OooooOo(Lcom/ninja/engine/Vk;Ljava/util/Collection;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic Ooooo0o(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/o0oOo0O;->o0OoOo0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic OooooO0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/Vk;
    .locals 8
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0O;->OooO0oO(Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    new-instance v5, Lcom/ninja/engine/o0oOo0o$Oooo0OO;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v5, p0, v1}, Lcom/ninja/engine/o0oOo0o$Oooo0OO;-><init>(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oOo00OOO;)V

    .line 11
    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/Nh;->OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static synthetic OooooOO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/o0oOo0O;->o00Oo0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final synthetic OooooOo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/Vk;)Lcom/ninja/engine/Vk;
    .locals 6
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Binary compatibility"
    .end annotation

    .line 1
    sget-object v3, Lcom/ninja/engine/o0oOo0o$Oooo0o0;->OooOo00:Lcom/ninja/engine/o0oOo0o$Oooo0o0;

    .line 2
    .line 3
    const/4 v4, 0x2

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/o0oOo0O;->oo000o(Lcom/ninja/engine/Vk;Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic Oooooo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :cond_0
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/o0oOo0O;->o00ooo(Lcom/ninja/engine/Vk;Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final Oooooo0(Lcom/ninja/engine/Vk;Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;
    .locals 8
    .param p0    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/Vk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Vk<",
            "+TE;>;",
            "Lcom/ninja/engine/Vk<",
            "+TR;>;",
            "Lcom/ninja/engine/oO0OoO;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TE;-TR;+TV;>;)",
            "Lcom/ninja/engine/Vk<",
            "TV;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0ooO;->OooOOoo:Lcom/ninja/engine/oo0o0ooO;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    new-array v1, v1, [Lcom/ninja/engine/Vk;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object p0, v1, v2

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    aput-object p1, v1, v2

    .line 11
    .line 12
    invoke-static {v1}, Lcom/ninja/engine/o0oOo0O;->OooO0oo([Lcom/ninja/engine/Vk;)Lcom/ninja/engine/oo0OO00;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    new-instance v5, Lcom/ninja/engine/o0oOo0o$Oooo0o;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-direct {v5, p1, p0, p3, v1}, Lcom/ninja/engine/o0oOo0o$Oooo0o;-><init>(Lcom/ninja/engine/Vk;Lcom/ninja/engine/Vk;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 20
    .line 21
    .line 22
    const/4 v6, 0x6

    .line 23
    const/4 v7, 0x0

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    move-object v1, p2

    .line 27
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/Nh;->OooO0oO(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static synthetic o000oOoO(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0oO()Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo0O;->Ooooo0o(Lcom/ninja/engine/Vk;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
