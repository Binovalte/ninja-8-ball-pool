.class public final Lcom/ninja/engine/o0oo0Ooo;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(Lcom/ninja/engine/o0oo0oOo;FFF)Landroid/animation/Animator;
    .locals 6
    .param p0    # Lcom/ninja/engine/o0oo0oOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o0oo0oOo$OooO0OO;->OooO00o:Landroid/util/Property;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0oo0oOo$OooO0O0;->OooO0O0:Landroid/animation/TypeEvaluator;

    .line 4
    .line 5
    new-instance v2, Lcom/ninja/engine/o0oo0oOo$OooO0o0;

    .line 6
    .line 7
    invoke-direct {v2, p1, p2, p3}, Lcom/ninja/engine/o0oo0oOo$OooO0o0;-><init>(FFF)V

    .line 8
    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    new-array v4, v3, [Lcom/ninja/engine/o0oo0oOo$OooO0o0;

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    aput-object v2, v4, v5

    .line 15
    .line 16
    invoke-static {p0, v0, v1, v4}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ObjectAnimator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p0}, Lcom/ninja/engine/o0oo0oOo;->getRevealInfo()Lcom/ninja/engine/o0oo0oOo$OooO0o0;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget v1, v1, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO0OO:F

    .line 27
    .line 28
    check-cast p0, Landroid/view/View;

    .line 29
    .line 30
    float-to-int p1, p1

    .line 31
    float-to-int p2, p2

    .line 32
    invoke-static {p0, p1, p2, v1, p3}, Landroid/view/ViewAnimationUtils;->createCircularReveal(Landroid/view/View;IIFF)Landroid/animation/Animator;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    new-instance p1, Landroid/animation/AnimatorSet;

    .line 37
    .line 38
    invoke-direct {p1}, Landroid/animation/AnimatorSet;-><init>()V

    .line 39
    .line 40
    .line 41
    const/4 p2, 0x2

    .line 42
    new-array p2, p2, [Landroid/animation/Animator;

    .line 43
    .line 44
    aput-object v0, p2, v5

    .line 45
    .line 46
    aput-object p0, p2, v3

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 49
    .line 50
    .line 51
    return-object p1

    .line 52
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "Caller must set a non-null RevealInfo before calling this."

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0
.end method

.method public static OooO0O0(Lcom/ninja/engine/o0oo0oOo;FFFF)Landroid/animation/Animator;
    .locals 7
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o0oo0oOo$OooO0OO;->OooO00o:Landroid/util/Property;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0oo0oOo$OooO0O0;->OooO0O0:Landroid/animation/TypeEvaluator;

    .line 4
    .line 5
    new-instance v2, Lcom/ninja/engine/o0oo0oOo$OooO0o0;

    .line 6
    .line 7
    invoke-direct {v2, p1, p2, p3}, Lcom/ninja/engine/o0oo0oOo$OooO0o0;-><init>(FFF)V

    .line 8
    .line 9
    .line 10
    new-instance v3, Lcom/ninja/engine/o0oo0oOo$OooO0o0;

    .line 11
    .line 12
    invoke-direct {v3, p1, p2, p4}, Lcom/ninja/engine/o0oo0oOo$OooO0o0;-><init>(FFF)V

    .line 13
    .line 14
    .line 15
    const/4 v4, 0x2

    .line 16
    new-array v5, v4, [Lcom/ninja/engine/o0oo0oOo$OooO0o0;

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    aput-object v2, v5, v6

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    aput-object v3, v5, v2

    .line 23
    .line 24
    invoke-static {p0, v0, v1, v5}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ObjectAnimator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast p0, Landroid/view/View;

    .line 29
    .line 30
    float-to-int p1, p1

    .line 31
    float-to-int p2, p2

    .line 32
    invoke-static {p0, p1, p2, p3, p4}, Landroid/view/ViewAnimationUtils;->createCircularReveal(Landroid/view/View;IIFF)Landroid/animation/Animator;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    new-instance p1, Landroid/animation/AnimatorSet;

    .line 37
    .line 38
    invoke-direct {p1}, Landroid/animation/AnimatorSet;-><init>()V

    .line 39
    .line 40
    .line 41
    new-array p2, v4, [Landroid/animation/Animator;

    .line 42
    .line 43
    aput-object v0, p2, v6

    .line 44
    .line 45
    aput-object p0, p2, v2

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 48
    .line 49
    .line 50
    return-object p1
.end method

.method public static OooO0OO(Lcom/ninja/engine/o0oo0oOo;)Landroid/animation/Animator$AnimatorListener;
    .locals 1
    .param p0    # Lcom/ninja/engine/o0oo0oOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oo0Ooo$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0oo0Ooo$OooO00o;-><init>(Lcom/ninja/engine/o0oo0oOo;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
