.class public final Lcom/ninja/engine/oOOO000;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDispatchedContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n+ 2 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,317:1\n297#1,5:325\n302#1,12:331\n314#1:388\n301#1:390\n302#1,12:392\n314#1:421\n218#2,7:318\n225#2:346\n243#2,8:347\n226#2:355\n255#2:356\n256#2,2:367\n258#2:372\n228#2:373\n230#2:389\n1#3:330\n1#3:391\n1#3:422\n199#4,3:343\n202#4,14:374\n199#4,17:404\n199#4,17:423\n107#5,10:357\n118#5,2:369\n117#5:371\n*S KotlinDebug\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n*L\n282#1:325,5\n282#1:331,12\n282#1:388\n287#1:390\n287#1:392,12\n287#1:421\n282#1:318,7\n282#1:346\n282#1:347,8\n282#1:355\n282#1:356\n282#1:367,2\n282#1:372\n282#1:373\n282#1:389\n282#1:330\n287#1:391\n282#1:343,3\n282#1:374,14\n287#1:404,17\n313#1:423,17\n282#1:357,10\n282#1:369,2\n282#1:371\n*E\n"
.end annotation


# static fields
.field public static final OooO00o:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0O0:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/dx;

    .line 2
    .line 3
    const-string v1, "UNDEFINED"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/ninja/engine/oOOO000;->OooO00o:Lcom/ninja/engine/dx;

    .line 9
    .line 10
    new-instance v0, Lcom/ninja/engine/dx;

    .line 11
    .line 12
    const-string v1, "REUSABLE_CLAIMED"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/ninja/engine/oOOO000;->OooO0O0:Lcom/ninja/engine/dx;

    .line 18
    .line 19
    return-void
.end method

.method public static final synthetic OooO00o()Lcom/ninja/engine/dx;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oOOO000;->OooO00o:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final OooO0O0(Lcom/ninja/engine/oOO;Ljava/lang/Object;IZLcom/ninja/engine/oo0OO00o;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOO<",
            "*>;",
            "Ljava/lang/Object;",
            "IZ",
            "Lcom/ninja/engine/oo0OO00o<",
            "Lcom/ninja/engine/hE;",
            ">;)Z"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/Zy;->OooO00o:Lcom/ninja/engine/Zy;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Zy;->OooO0O0()Lcom/ninja/engine/oOoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/oOoO;->o000O000()Z

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    return v1

    .line 17
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/oOoO;->o000()Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    const/4 v2, 0x1

    .line 22
    if-eqz p3, :cond_1

    .line 23
    .line 24
    iput-object p1, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    .line 25
    .line 26
    iput p2, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOoO;->o0000oO0(Lcom/ninja/engine/oOOOoO;)V

    .line 29
    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oOoO;->o0000oOo(Z)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    invoke-interface {p4}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    :cond_2
    invoke-virtual {v0}, Lcom/ninja/engine/oOoO;->o000O0o()Z

    .line 40
    .line 41
    .line 42
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    if-nez p1, :cond_2

    .line 44
    .line 45
    :goto_0
    invoke-static {v2}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    .line 49
    .line 50
    .line 51
    invoke-static {v2}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    const/4 p2, 0x0

    .line 57
    :try_start_1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOOOoO;->OooO0oo(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :goto_1
    return v1

    .line 62
    :catchall_1
    move-exception p0

    .line 63
    invoke-static {v2}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    .line 67
    .line 68
    .line 69
    invoke-static {v2}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 70
    .line 71
    .line 72
    throw p0
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/oOO;Ljava/lang/Object;IZLcom/ninja/engine/oo0OO00o;ILjava/lang/Object;)Z
    .locals 1

    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 2
    .line 3
    const/4 p6, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 5
    .line 6
    const/4 p3, 0x0

    .line 7
    :cond_0
    sget-object p5, Lcom/ninja/engine/Zy;->OooO00o:Lcom/ninja/engine/Zy;

    .line 8
    .line 9
    invoke-virtual {p5}, Lcom/ninja/engine/Zy;->OooO0O0()Lcom/ninja/engine/oOoO;

    .line 10
    .line 11
    .line 12
    move-result-object p5

    .line 13
    if-eqz p3, :cond_1

    .line 14
    .line 15
    invoke-virtual {p5}, Lcom/ninja/engine/oOoO;->o000O000()Z

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    if-eqz p3, :cond_1

    .line 20
    .line 21
    return p6

    .line 22
    :cond_1
    invoke-virtual {p5}, Lcom/ninja/engine/oOoO;->o000()Z

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    const/4 v0, 0x1

    .line 27
    if-eqz p3, :cond_2

    .line 28
    .line 29
    iput-object p1, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    .line 30
    .line 31
    iput p2, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 32
    .line 33
    invoke-virtual {p5, p0}, Lcom/ninja/engine/oOoO;->o0000oO0(Lcom/ninja/engine/oOOOoO;)V

    .line 34
    .line 35
    .line 36
    const/4 p6, 0x1

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-virtual {p5, v0}, Lcom/ninja/engine/oOoO;->o0000oOo(Z)V

    .line 39
    .line 40
    .line 41
    :try_start_0
    invoke-interface {p4}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    :cond_3
    invoke-virtual {p5}, Lcom/ninja/engine/oOoO;->o000O0o()Z

    .line 45
    .line 46
    .line 47
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    if-nez p1, :cond_3

    .line 49
    .line 50
    :goto_0
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p5, v0}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    const/4 p2, 0x0

    .line 62
    :try_start_1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOOOoO;->OooO0oo(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :goto_1
    return p6

    .line 67
    :catchall_1
    move-exception p0

    .line 68
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p5, v0}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    .line 72
    .line 73
    .line 74
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 75
    .line 76
    .line 77
    throw p0
.end method

.method public static synthetic OooO0Oo()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final OooO0o(Lcom/ninja/engine/oOo00OOO;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)V
    .locals 6
    .param p0    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooO0000;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/oOO;

    if-eqz v0, :cond_8

    check-cast p0, Lcom/ninja/engine/oOO;

    invoke-static {p1, p2}, Lcom/ninja/engine/oO00OOoo;->OooO0OO(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;

    move-result-object p2

    iget-object v0, p0, Lcom/ninja/engine/oOO;->OooOo0O:Lcom/ninja/engine/oO0Ooo;

    invoke-virtual {p0}, Lcom/ninja/engine/oOO;->OooO()Lcom/ninja/engine/oO0OoO;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO0Ooo;->o0000Oo(Lcom/ninja/engine/oO0OoO;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iput-object p2, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    iput v1, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    iget-object p1, p0, Lcom/ninja/engine/oOO;->OooOo0O:Lcom/ninja/engine/oO0Ooo;

    invoke-virtual {p0}, Lcom/ninja/engine/oOO;->OooO()Lcom/ninja/engine/oO0OoO;

    move-result-object p2

    invoke-virtual {p1, p2, p0}, Lcom/ninja/engine/oO0Ooo;->o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    goto/16 :goto_4

    :cond_0
    sget-object v0, Lcom/ninja/engine/Zy;->OooO00o:Lcom/ninja/engine/Zy;

    invoke-virtual {v0}, Lcom/ninja/engine/Zy;->OooO0O0()Lcom/ninja/engine/oOoO;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/oOoO;->o000()Z

    move-result v2

    if-eqz v2, :cond_1

    iput-object p2, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    iput v1, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOoO;->o0000oO0(Lcom/ninja/engine/oOOOoO;)V

    goto/16 :goto_4

    :cond_1
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOoO;->o0000oOo(Z)V

    const/4 v2, 0x0

    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOO;->OooO()Lcom/ninja/engine/oO0OoO;

    move-result-object v3

    sget-object v4, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    invoke-interface {v3, v4}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/oooO;

    if-eqz v3, :cond_2

    invoke-interface {v3}, Lcom/ninja/engine/oooO;->OooO0o0()Z

    move-result v4

    if-nez v4, :cond_2

    invoke-interface {v3}, Lcom/ninja/engine/oooO;->OoooO0O()Ljava/util/concurrent/CancellationException;

    move-result-object p1

    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/oOO;->OooO0O0(Ljava/lang/Object;Ljava/lang/Throwable;)V

    sget-object p2, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    invoke-static {p1}, Lcom/ninja/engine/an;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p0, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    iget-object p2, p0, Lcom/ninja/engine/oOO;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

    iget-object v3, p0, Lcom/ninja/engine/oOO;->OooOoO0:Ljava/lang/Object;

    invoke-interface {p2}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    move-result-object v4

    invoke-static {v4, v3}, Lcom/ninja/engine/Xy;->OooO0OO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    sget-object v5, Lcom/ninja/engine/Xy;->OooO00o:Lcom/ninja/engine/dx;

    if-eq v3, v5, :cond_3

    invoke-static {p2, v4, v3}, Lcom/ninja/engine/oO0Ooo0;->OooO0oO(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)Lcom/ninja/engine/cE;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_3
    move-object p2, v2

    :goto_0
    :try_start_1
    iget-object v5, p0, Lcom/ninja/engine/oOO;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

    invoke-interface {v5, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz p2, :cond_4

    :try_start_2
    invoke-virtual {p2}, Lcom/ninja/engine/cE;->o000Oo()Z

    move-result p1

    if-eqz p1, :cond_5

    :cond_4
    invoke-static {v4, v3}, Lcom/ninja/engine/Xy;->OooO00o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    :cond_5
    :goto_1
    invoke-virtual {v0}, Lcom/ninja/engine/oOoO;->o000O0o()Z

    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez p1, :cond_5

    :goto_2
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    goto :goto_4

    :catchall_1
    move-exception p1

    if-eqz p2, :cond_6

    :try_start_3
    invoke-virtual {p2}, Lcom/ninja/engine/cE;->o000Oo()Z

    move-result p2

    if-eqz p2, :cond_7

    :cond_6
    invoke-static {v4, v3}, Lcom/ninja/engine/Xy;->OooO00o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    :cond_7
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_3
    :try_start_4
    invoke-virtual {p0, p1, v2}, Lcom/ninja/engine/oOOOoO;->OooO0oo(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception p0

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    throw p0

    :cond_8
    invoke-interface {p0, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    :goto_4
    return-void
.end method

.method public static synthetic OooO0o0()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooO0oO(Lcom/ninja/engine/oOo00OOO;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/oOOO000;->OooO0o(Lcom/ninja/engine/oOo00OOO;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final OooO0oo(Lcom/ninja/engine/oOO;)Z
    .locals 5
    .param p0    # Lcom/ninja/engine/oOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)Z"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/Zy;->OooO00o:Lcom/ninja/engine/Zy;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/ninja/engine/Zy;->OooO0O0()Lcom/ninja/engine/oOoO;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/ninja/engine/oOoO;->o000O000()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    invoke-virtual {v1}, Lcom/ninja/engine/oOoO;->o000()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v4, 0x1

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    iput-object v0, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    .line 25
    .line 26
    iput v4, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 27
    .line 28
    invoke-virtual {v1, p0}, Lcom/ninja/engine/oOoO;->o0000oO0(Lcom/ninja/engine/oOOOoO;)V

    .line 29
    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-virtual {v1, v4}, Lcom/ninja/engine/oOoO;->o0000oOo(Z)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOoO;->run()V

    .line 37
    .line 38
    .line 39
    :cond_2
    invoke-virtual {v1}, Lcom/ninja/engine/oOoO;->o000O0o()Z

    .line 40
    .line 41
    .line 42
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    :goto_0
    invoke-virtual {v1, v4}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    const/4 v2, 0x0

    .line 51
    :try_start_1
    invoke-virtual {p0, v0, v2}, Lcom/ninja/engine/oOOOoO;->OooO0oo(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :goto_1
    return v3

    .line 56
    :catchall_1
    move-exception p0

    .line 57
    invoke-virtual {v1, v4}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    .line 58
    .line 59
    .line 60
    throw p0
.end method
