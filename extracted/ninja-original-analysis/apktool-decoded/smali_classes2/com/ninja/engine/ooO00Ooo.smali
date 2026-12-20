.class public final Lcom/ninja/engine/ooO00Ooo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nHandlerDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerDispatcherKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 Runnable.kt\nkotlinx/coroutines/RunnableKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n314#2,11:213\n314#2,9:224\n323#2,2:234\n17#3:233\n1#4:236\n*S KotlinDebug\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerDispatcherKt\n*L\n189#1:213,11\n194#1:224,9\n194#1:234,2\n195#1:233\n*E\n"
.end annotation


# static fields
.field public static final OooO00o:J = 0x3fffffffffffffffL

.field public static final OooO0O0:Lcom/ninja/engine/ooO0OOoO;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field private static volatile choreographer:Landroid/view/Choreographer;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 3
    .line 4
    new-instance v1, Lcom/ninja/engine/ooO00O0O;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const/4 v3, 0x1

    .line 11
    invoke-static {v2, v3}, Lcom/ninja/engine/ooO00Ooo;->OooO0Oo(Landroid/os/Looper;Z)Landroid/os/Handler;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x2

    .line 16
    invoke-direct {v1, v2, v0, v3, v0}, Lcom/ninja/engine/ooO00O0O;-><init>(Landroid/os/Handler;Ljava/lang/String;ILcom/ninja/engine/oOO000oo;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v1

    .line 25
    sget-object v2, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 26
    .line 27
    invoke-static {v1}, Lcom/ninja/engine/an;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :goto_0
    invoke-static {v1}, Lcom/ninja/engine/Zm;->OooO(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    move-object v0, v1

    .line 43
    :goto_1
    check-cast v0, Lcom/ninja/engine/ooO0OOoO;

    .line 44
    .line 45
    sput-object v0, Lcom/ninja/engine/ooO00Ooo;->OooO0O0:Lcom/ninja/engine/ooO0OOoO;

    .line 46
    .line 47
    return-void
.end method

.method public static synthetic OooO()V
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Use Dispatchers.Main instead"
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/o0o00o00;J)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/ooO00Ooo;->OooOO0O(Lcom/ninja/engine/o0o00o00;J)V

    return-void
.end method

.method public static final synthetic OooO0O0(Landroid/view/Choreographer;Lcom/ninja/engine/o0o00o00;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO00Ooo;->OooOO0(Landroid/view/Choreographer;Lcom/ninja/engine/o0o00o00;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic OooO0OO(Lcom/ninja/engine/o0o00o00;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/ooO00Ooo;->OooOO0o(Lcom/ninja/engine/o0o00o00;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final OooO0Oo(Landroid/os/Looper;Z)Landroid/os/Handler;
    .locals 8
    .param p0    # Landroid/os/Looper;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v4, 0x1c

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const-class v6, Landroid/os/Looper;

    .line 13
    .line 14
    const-class v7, Landroid/os/Handler;

    .line 15
    .line 16
    if-lt p1, v4, :cond_1

    .line 17
    .line 18
    const-string p1, "createAsync"

    .line 19
    .line 20
    new-array v0, v3, [Ljava/lang/Class;

    .line 21
    .line 22
    aput-object v6, v0, v2

    .line 23
    .line 24
    invoke-virtual {v7, p1, v0}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-array v0, v3, [Ljava/lang/Object;

    .line 29
    .line 30
    aput-object p0, v0, v2

    .line 31
    .line 32
    invoke-virtual {p1, v5, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    check-cast p0, Landroid/os/Handler;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 42
    .line 43
    const-string p1, "null cannot be cast to non-null type android.os.Handler"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_1
    :try_start_0
    new-array p1, v1, [Ljava/lang/Class;

    .line 50
    .line 51
    aput-object v6, p1, v2

    .line 52
    .line 53
    const-class v4, Landroid/os/Handler$Callback;

    .line 54
    .line 55
    aput-object v4, p1, v3

    .line 56
    .line 57
    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 58
    .line 59
    aput-object v4, p1, v0

    .line 60
    .line 61
    invoke-virtual {v7, p1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 62
    .line 63
    .line 64
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    new-array v1, v1, [Ljava/lang/Object;

    .line 66
    .line 67
    aput-object p0, v1, v2

    .line 68
    .line 69
    aput-object v5, v1, v3

    .line 70
    .line 71
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 72
    .line 73
    aput-object p0, v1, v0

    .line 74
    .line 75
    invoke-virtual {p1, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    check-cast p0, Landroid/os/Handler;

    .line 80
    .line 81
    return-object p0

    .line 82
    :catch_0
    new-instance p1, Landroid/os/Handler;

    .line 83
    .line 84
    invoke-direct {p1, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 85
    .line 86
    .line 87
    return-object p1

    .line 88
    :cond_2
    new-instance p1, Landroid/os/Handler;

    .line 89
    .line 90
    invoke-direct {p1, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 91
    .line 92
    .line 93
    return-object p1
.end method

.method public static final OooO0o(Landroid/os/Handler;)Lcom/ninja/engine/ooO0OOoO;
    .locals 2
    .param p0    # Landroid/os/Handler;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "from"
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {p0, v0, v1, v0}, Lcom/ninja/engine/ooO00Ooo;->OooO0oo(Landroid/os/Handler;Ljava/lang/String;ILjava/lang/Object;)Lcom/ninja/engine/ooO0OOoO;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final OooO0o0(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .param p0    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Long;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/ooO00Ooo;->choreographer:Landroid/view/Choreographer;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    new-instance v2, Lcom/ninja/engine/o0o00o0;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/ooooOo;->OooO0o0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-direct {v2, v3, v1}, Lcom/ninja/engine/o0o00o0;-><init>(Lcom/ninja/engine/oOo00OOO;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/ninja/engine/o0o00o0;->OoooO()V

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v2}, Lcom/ninja/engine/ooO00Ooo;->OooO0O0(Landroid/view/Choreographer;Lcom/ninja/engine/o0o00o00;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/ninja/engine/o0o00o0;->OooOoO()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-ne v0, v1, :cond_0

    .line 30
    .line 31
    invoke-static {p0}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-object v0

    .line 35
    :cond_1
    new-instance v0, Lcom/ninja/engine/o0o00o0;

    .line 36
    .line 37
    invoke-static {p0}, Lcom/ninja/engine/ooooOo;->OooO0o0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-direct {v0, v2, v1}, Lcom/ninja/engine/o0o00o0;-><init>(Lcom/ninja/engine/oOo00OOO;I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00o0;->OoooO()V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0o0()Lcom/ninja/engine/n0;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    sget-object v2, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    .line 52
    .line 53
    new-instance v3, Lcom/ninja/engine/ooO00Ooo$OooO00o;

    .line 54
    .line 55
    invoke-direct {v3, v0}, Lcom/ninja/engine/ooO00Ooo$OooO00o;-><init>(Lcom/ninja/engine/o0o00o00;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2, v3}, Lcom/ninja/engine/oO0Ooo;->o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00o0;->OooOoO()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    if-ne v0, v1, :cond_2

    .line 70
    .line 71
    invoke-static {p0}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    return-object v0
.end method

.method public static final OooO0oO(Landroid/os/Handler;Ljava/lang/String;)Lcom/ninja/engine/ooO0OOoO;
    .locals 1
    .param p0    # Landroid/os/Handler;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "from"
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00O0O;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/ooO00O0O;-><init>(Landroid/os/Handler;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static synthetic OooO0oo(Landroid/os/Handler;Ljava/lang/String;ILjava/lang/Object;)Lcom/ninja/engine/ooO0OOoO;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO00Ooo;->OooO0oO(Landroid/os/Handler;Ljava/lang/String;)Lcom/ninja/engine/ooO0OOoO;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final OooOO0(Landroid/view/Choreographer;Lcom/ninja/engine/o0o00o00;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/Choreographer;",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00O0o;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/ooO00O0o;-><init>(Lcom/ninja/engine/o0o00o00;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final OooOO0O(Lcom/ninja/engine/o0o00o00;J)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0o0()Lcom/ninja/engine/n0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p0, v0, p1}, Lcom/ninja/engine/o0o00o00;->Oooooo0(Lcom/ninja/engine/oO0Ooo;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final OooOO0o(Lcom/ninja/engine/o0o00o00;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/ooO00Ooo;->choreographer:Landroid/view/Choreographer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/ninja/engine/ooO00Ooo;->choreographer:Landroid/view/Choreographer;

    .line 13
    .line 14
    :cond_0
    invoke-static {v0, p0}, Lcom/ninja/engine/ooO00Ooo;->OooOO0(Landroid/view/Choreographer;Lcom/ninja/engine/o0o00o00;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
