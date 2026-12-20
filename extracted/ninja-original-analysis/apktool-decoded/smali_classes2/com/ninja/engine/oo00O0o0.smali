.class public final synthetic Lcom/ninja/engine/oo00O0o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 3 Exceptions.kt\nkotlinx/coroutines/ExceptionsKt\n*L\n1#1,222:1\n106#2:223\n106#2:224\n106#2:225\n106#2:226\n75#3:227\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n50#1:223\n76#1:224\n146#1:225\n181#1:226\n218#1:227\n*E\n"
.end annotation


# direct methods
.method public static final synthetic OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oo0OOO00;Ljava/lang/Throwable;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/oo00O0o0;->OooO0OO(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oo0OOO00;Ljava/lang/Throwable;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final OooO0O0(Lcom/ninja/engine/oo000oo0;)V
    .locals 1
    .param p0    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "*>;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/kz;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    check-cast p0, Lcom/ninja/engine/kz;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/ninja/engine/kz;->OooOOoo:Ljava/lang/Throwable;

    .line 9
    .line 10
    throw p0
.end method

.method public static final OooO0OO(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oo0OOO00;Ljava/lang/Throwable;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;",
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
            ">;",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/ninja/engine/oo00O0o0$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/ninja/engine/oo00O0o0$OooO00o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/oo00O0o0$OooO00o;->OooOo:I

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
    iput v1, v0, Lcom/ninja/engine/oo00O0o0$OooO00o;->OooOo:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/oo00O0o0$OooO00o;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lcom/ninja/engine/oo00O0o0$OooO00o;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/ninja/engine/oo00O0o0$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/oo00O0o0$OooO00o;->OooOo:I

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
    iget-object p0, v0, Lcom/ninja/engine/oo00O0o0$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 39
    .line 40
    move-object p2, p0

    .line 41
    check-cast p2, Ljava/lang/Throwable;

    .line 42
    .line 43
    :try_start_0
    invoke-static {p3}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :catchall_0
    move-exception p0

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    invoke-static {p3}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :try_start_1
    iput-object p2, v0, Lcom/ninja/engine/oo00O0o0$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 61
    .line 62
    iput v3, v0, Lcom/ninja/engine/oo00O0o0$OooO00o;->OooOo:I

    .line 63
    .line 64
    invoke-interface {p1, p0, p2, v0}, Lcom/ninja/engine/oo0OOO00;->OooOo0o(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    if-ne p0, v1, :cond_3

    .line 69
    .line 70
    return-object v1

    .line 71
    :cond_3
    :goto_1
    sget-object p0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 72
    .line 73
    return-object p0

    .line 74
    :goto_2
    if-eqz p2, :cond_4

    .line 75
    .line 76
    if-eq p2, p0, :cond_4

    .line 77
    .line 78
    invoke-static {p0, p2}, Lcom/ninja/engine/oOoOOO;->OooO00o(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    :cond_4
    throw p0
.end method

.method public static final OooO0Oo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;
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
    new-instance v0, Lcom/ninja/engine/oo00O0o0$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oo00O0o0$OooO0O0;-><init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final OooO0o(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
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
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;-",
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
    new-instance v0, Lcom/ninja/engine/oo00O0o0$OooO0o0;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lcom/ninja/engine/oo00O0o0$OooO0o0;-><init>(Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo000oO;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final OooO0o0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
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
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;-",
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
    new-instance v0, Lcom/ninja/engine/oo00O0o0$OooO0OO;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oo00O0o0$OooO0OO;-><init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final OooO0oO(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;
    .locals 2
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OOO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation

        .annotation build Lcom/ninja/engine/o0ooOOO0;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Lcom/ninja/engine/oo000oo0<",
            "-TR;>;-TT;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TR;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00O0o0$OooO0o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lcom/ninja/engine/oo00O0o0$OooO0o;-><init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/oo00O00o;->o00000O(Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final OooO0oo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OOO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation

        .annotation build Lcom/ninja/engine/o0ooOOO0;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Lcom/ninja/engine/oo000oo0<",
            "-TR;>;-TT;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TR;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00O0o0$OooO0oO;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oo00O0o0$OooO0oO;-><init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
