.class public final Lcom/ninja/engine/nB;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt\n*L\n1#1,69:1\n47#1,9:70\n66#1,2:79\n47#1,9:81\n66#1,2:90\n47#1,9:92\n66#1,2:101\n47#1,9:103\n66#1,2:112\n47#1,9:114\n66#1,2:123\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt\n*L\n24#1:70,9\n24#1:79,2\n29#1:81,9\n29#1:90,2\n34#1:92,9\n34#1:101,2\n39#1:103,9\n39#1:112,2\n44#1:114,9\n44#1:123,2\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt\n*L\n1#1,69:1\n47#1,9:70\n66#1,2:79\n47#1,9:81\n66#1,2:90\n47#1,9:92\n66#1,2:101\n47#1,9:103\n66#1,2:112\n47#1,9:114\n66#1,2:123\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt\n*L\n24#1:70,9\n24#1:79,2\n29#1:81,9\n29#1:90,2\n34#1:92,9\n34#1:101,2\n39#1:103,9\n39#1:112,2\n44#1:114,9\n44#1:123,2\n*E\n"
.end annotation


# direct methods
.method public static final OooO00o(Landroid/transition/Transition;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;)Landroid/transition/Transition$TransitionListener;
    .locals 7
    .param p0    # Landroid/transition/Transition;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Landroid/transition/Transition$TransitionListener;"
        }
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/nB$OooO0o;

    .line 2
    .line 3
    move-object v0, v6

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p4

    .line 6
    move-object v3, p5

    .line 7
    move-object v4, p3

    .line 8
    move-object v5, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/nB$OooO0o;-><init>(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v6}, Landroid/transition/Transition;->addListener(Landroid/transition/Transition$TransitionListener;)Landroid/transition/Transition;

    .line 13
    .line 14
    .line 15
    return-object v6
.end method

.method public static synthetic OooO0O0(Landroid/transition/Transition;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Landroid/transition/Transition$TransitionListener;
    .locals 2

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/nB$OooO00o;->OooOo00:Lcom/ninja/engine/nB$OooO00o;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 8
    .line 9
    if-eqz p7, :cond_1

    .line 10
    .line 11
    sget-object p2, Lcom/ninja/engine/nB$OooO0O0;->OooOo00:Lcom/ninja/engine/nB$OooO0O0;

    .line 12
    .line 13
    :cond_1
    move-object p7, p2

    .line 14
    and-int/lit8 p2, p6, 0x4

    .line 15
    .line 16
    if-eqz p2, :cond_2

    .line 17
    .line 18
    sget-object p3, Lcom/ninja/engine/nB$OooO0OO;->OooOo00:Lcom/ninja/engine/nB$OooO0OO;

    .line 19
    .line 20
    :cond_2
    move-object v0, p3

    .line 21
    and-int/lit8 p2, p6, 0x8

    .line 22
    .line 23
    if-eqz p2, :cond_3

    .line 24
    .line 25
    sget-object p4, Lcom/ninja/engine/nB$OooO0Oo;->OooOo00:Lcom/ninja/engine/nB$OooO0Oo;

    .line 26
    .line 27
    :cond_3
    and-int/lit8 p2, p6, 0x10

    .line 28
    .line 29
    if-eqz p2, :cond_4

    .line 30
    .line 31
    sget-object p5, Lcom/ninja/engine/nB$OooO0o0;->OooOo00:Lcom/ninja/engine/nB$OooO0o0;

    .line 32
    .line 33
    :cond_4
    new-instance v1, Lcom/ninja/engine/nB$OooO0o;

    .line 34
    .line 35
    move-object p2, v1

    .line 36
    move-object p3, p1

    .line 37
    move-object p6, v0

    .line 38
    invoke-direct/range {p2 .. p7}, Lcom/ninja/engine/nB$OooO0o;-><init>(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v1}, Landroid/transition/Transition;->addListener(Landroid/transition/Transition$TransitionListener;)Landroid/transition/Transition;

    .line 42
    .line 43
    .line 44
    return-object v1
.end method

.method public static final OooO0OO(Landroid/transition/Transition;Lcom/ninja/engine/oo0OO00;)Landroid/transition/Transition$TransitionListener;
    .locals 1
    .param p0    # Landroid/transition/Transition;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Landroid/transition/Transition$TransitionListener;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/nB$OooO0oO;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/nB$OooO0oO;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/transition/Transition;->addListener(Landroid/transition/Transition$TransitionListener;)Landroid/transition/Transition;

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static final OooO0Oo(Landroid/transition/Transition;Lcom/ninja/engine/oo0OO00;)Landroid/transition/Transition$TransitionListener;
    .locals 1
    .param p0    # Landroid/transition/Transition;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Landroid/transition/Transition$TransitionListener;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/nB$OooO0oo;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/nB$OooO0oo;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/transition/Transition;->addListener(Landroid/transition/Transition$TransitionListener;)Landroid/transition/Transition;

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static final OooO0o(Landroid/transition/Transition;Lcom/ninja/engine/oo0OO00;)Landroid/transition/Transition$TransitionListener;
    .locals 1
    .param p0    # Landroid/transition/Transition;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Landroid/transition/Transition$TransitionListener;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/nB$OooOO0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/nB$OooOO0;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/transition/Transition;->addListener(Landroid/transition/Transition$TransitionListener;)Landroid/transition/Transition;

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static final OooO0o0(Landroid/transition/Transition;Lcom/ninja/engine/oo0OO00;)Landroid/transition/Transition$TransitionListener;
    .locals 1
    .param p0    # Landroid/transition/Transition;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Landroid/transition/Transition$TransitionListener;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/nB$OooO;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/nB$OooO;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/transition/Transition;->addListener(Landroid/transition/Transition$TransitionListener;)Landroid/transition/Transition;

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static final OooO0oO(Landroid/transition/Transition;Lcom/ninja/engine/oo0OO00;)Landroid/transition/Transition$TransitionListener;
    .locals 1
    .param p0    # Landroid/transition/Transition;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/transition/Transition;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Landroid/transition/Transition$TransitionListener;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/nB$OooOO0O;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/nB$OooOO0O;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/transition/Transition;->addListener(Landroid/transition/Transition$TransitionListener;)Landroid/transition/Transition;

    .line 7
    .line 8
    .line 9
    return-object v0
.end method
