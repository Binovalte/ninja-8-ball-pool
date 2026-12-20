.class public Lcom/ninja/engine/o0ooO0o0;
.super Lcom/ninja/engine/oOo00O0;
.source "SourceFile"


# static fields
.field public static final OooOOO:I = 0x64

.field public static final OooOOOO:I = 0x96

.field public static final OooOOOo:F = 0.8f


# instance fields
.field public OooO:Landroid/widget/EditText;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0o:I

.field public final OooO0o0:I

.field public final OooO0oO:Landroid/animation/TimeInterpolator;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0oo:Landroid/animation/TimeInterpolator;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOO0:Landroid/view/View$OnClickListener;

.field public final OooOO0O:Landroid/view/View$OnFocusChangeListener;

.field public OooOO0o:Landroid/animation/AnimatorSet;

.field public OooOOO0:Landroid/animation/ValueAnimator;


# direct methods
.method public constructor <init>(Lcom/google/android/material/textfield/OooO00o;)V
    .locals 3
    .param p1    # Lcom/google/android/material/textfield/OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oOo00O0;-><init>(Lcom/google/android/material/textfield/OooO00o;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/o0ooO00O;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0ooO00O;-><init>(Lcom/ninja/engine/o0ooO0o0;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooOO0:Landroid/view/View$OnClickListener;

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/o0ooO00o;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0ooO00o;-><init>(Lcom/ninja/engine/o0ooO0o0;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooOO0O:Landroid/view/View$OnFocusChangeListener;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget v1, Lcom/ninja/engine/ak$OooO0OO;->o0oo00Oo:I

    .line 23
    .line 24
    const/16 v2, 0x64

    .line 25
    .line 26
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/v7;->OooO0o(Landroid/content/Context;II)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooO0o0:I

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sget v1, Lcom/ninja/engine/ak$OooO0OO;->o0oo00Oo:I

    .line 37
    .line 38
    const/16 v2, 0x96

    .line 39
    .line 40
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/v7;->OooO0o(Landroid/content/Context;II)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iput v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooO0o:I

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sget v1, Lcom/ninja/engine/ak$OooO0OO;->o0oo0o:I

    .line 51
    .line 52
    sget-object v2, Lcom/ninja/engine/o00O0oOo;->OooO00o:Landroid/animation/TimeInterpolator;

    .line 53
    .line 54
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/v7;->OooO0oO(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooO0oO:Landroid/animation/TimeInterpolator;

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo0O0O:I

    .line 65
    .line 66
    sget-object v1, Lcom/ninja/engine/o00O0oOo;->OooO0Oo:Landroid/animation/TimeInterpolator;

    .line 67
    .line 68
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/v7;->OooO0oO(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Lcom/ninja/engine/o0ooO0o0;->OooO0oo:Landroid/animation/TimeInterpolator;

    .line 73
    .line 74
    return-void
.end method

.method public static synthetic OooOo(Lcom/ninja/engine/o0ooO0o0;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0ooO0o0;->OooOooo(Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method public static synthetic OooOo0O(Lcom/ninja/engine/o0ooO0o0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0ooO0o0;->Oooo00O(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic OooOo0o(Lcom/ninja/engine/o0ooO0o0;Landroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0ooO0o0;->Oooo00o(Landroid/view/View;Z)V

    return-void
.end method

.method public static synthetic OooOoO(Lcom/ninja/engine/o0ooO0o0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooO0o0;->Oooo0()V

    return-void
.end method

.method public static synthetic OooOoO0(Lcom/ninja/engine/o0ooO0o0;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0ooO0o0;->Oooo000(Landroid/animation/ValueAnimator;)V

    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/text/Editable;)V
    .locals 0
    .param p1    # Landroid/text/Editable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOo00O0;->OooO0O0:Lcom/google/android/material/textfield/OooO00o;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/android/material/textfield/OooO00o;->OooOoO0()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooO0o0;->Oooo0O0()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0ooO0o0;->OooOoOO(Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOOO0;->OoooO0O:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo()I
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0oO;->o000o000:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o()Landroid/view/View$OnClickListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooOO0:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()Landroid/view/View$OnFocusChangeListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooOO0O:Landroid/view/View$OnFocusChangeListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()Landroid/view/View$OnFocusChangeListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooOO0O:Landroid/view/View$OnFocusChangeListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO(Landroid/widget/EditText;)V
    .locals 1
    .param p1    # Landroid/widget/EditText;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0ooO0o0;->OooO:Landroid/widget/EditText;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/oOo00O0;->OooO00o:Lcom/google/android/material/textfield/TextInputLayout;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooO0o0;->Oooo0O0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1, v0}, Lcom/google/android/material/textfield/TextInputLayout;->setEndIconVisible(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OooOOo0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00O0;->OooO0O0:Lcom/google/android/material/textfield/OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/textfield/OooO00o;->OooOoO0()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0ooO0o0;->OooOoOO(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public OooOOoo()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooO0o0;->OooOooO()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooOo0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooO:Landroid/widget/EditText;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lcom/ninja/engine/o0ooO0OO;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/ninja/engine/o0ooO0OO;-><init>(Lcom/ninja/engine/o0ooO0o0;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final OooOoOO(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00O0;->OooO0O0:Lcom/google/android/material/textfield/OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ne v0, p1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/o0ooO0o0;->OooOO0o:Landroid/animation/AnimatorSet;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/animation/AnimatorSet;->isRunning()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    iget-object p1, p0, Lcom/ninja/engine/o0ooO0o0;->OooOOO0:Landroid/animation/ValueAnimator;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/ninja/engine/o0ooO0o0;->OooOO0o:Landroid/animation/AnimatorSet;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->start()V

    .line 30
    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget-object p1, p0, Lcom/ninja/engine/o0ooO0o0;->OooOO0o:Landroid/animation/AnimatorSet;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->end()V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    if-nez p1, :cond_2

    .line 41
    .line 42
    iget-object p1, p0, Lcom/ninja/engine/o0ooO0o0;->OooOO0o:Landroid/animation/AnimatorSet;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->cancel()V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/ninja/engine/o0ooO0o0;->OooOOO0:Landroid/animation/ValueAnimator;

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 50
    .line 51
    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    iget-object p1, p0, Lcom/ninja/engine/o0ooO0o0;->OooOOO0:Landroid/animation/ValueAnimator;

    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->end()V

    .line 57
    .line 58
    .line 59
    :cond_2
    :goto_1
    return-void
.end method

.method public final OooOoo()Landroid/animation/ValueAnimator;
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/ninja/engine/o0ooO0o0;->OooO0oo:Landroid/animation/TimeInterpolator;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 14
    .line 15
    .line 16
    iget v1, p0, Lcom/ninja/engine/o0ooO0o0;->OooO0o:I

    .line 17
    .line 18
    int-to-long v1, v1

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 20
    .line 21
    .line 22
    new-instance v1, Lcom/ninja/engine/o0ooO0Oo;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/ninja/engine/o0ooO0Oo;-><init>(Lcom/ninja/engine/o0ooO0o0;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 28
    .line 29
    .line 30
    return-object v0

    .line 31
    :array_0
    .array-data 4
        0x3f4ccccd    # 0.8f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final varargs OooOoo0([F)Landroid/animation/ValueAnimator;
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooO0oO:Landroid/animation/TimeInterpolator;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooO0o0:I

    .line 11
    .line 12
    int-to-long v0, v0

    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 14
    .line 15
    .line 16
    new-instance v0, Lcom/ninja/engine/o0ooO0O;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0ooO0O;-><init>(Lcom/ninja/engine/o0ooO0o0;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 22
    .line 23
    .line 24
    return-object p1
.end method

.method public final OooOooO()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooO0o0;->OooOoo()Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    new-array v2, v1, [F

    .line 7
    .line 8
    fill-array-data v2, :array_0

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0ooO0o0;->OooOoo0([F)Landroid/animation/ValueAnimator;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, Landroid/animation/AnimatorSet;

    .line 16
    .line 17
    invoke-direct {v3}, Landroid/animation/AnimatorSet;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v3, p0, Lcom/ninja/engine/o0ooO0o0;->OooOO0o:Landroid/animation/AnimatorSet;

    .line 21
    .line 22
    new-array v4, v1, [Landroid/animation/Animator;

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    aput-object v0, v4, v5

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    aput-object v2, v4, v0

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooOO0o:Landroid/animation/AnimatorSet;

    .line 34
    .line 35
    new-instance v2, Lcom/ninja/engine/o0ooO0o0$OooO00o;

    .line 36
    .line 37
    invoke-direct {v2, p0}, Lcom/ninja/engine/o0ooO0o0$OooO00o;-><init>(Lcom/ninja/engine/o0ooO0o0;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 41
    .line 42
    .line 43
    new-array v0, v1, [F

    .line 44
    .line 45
    fill-array-data v0, :array_1

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0ooO0o0;->OooOoo0([F)Landroid/animation/ValueAnimator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooOOO0:Landroid/animation/ValueAnimator;

    .line 53
    .line 54
    new-instance v1, Lcom/ninja/engine/o0ooO0o0$OooO0O0;

    .line 55
    .line 56
    invoke-direct {v1, p0}, Lcom/ninja/engine/o0ooO0o0$OooO0O0;-><init>(Lcom/ninja/engine/o0ooO0o0;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    :array_1
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method public final synthetic OooOooo(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oOo00O0;->OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic Oooo0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0ooO0o0;->OooOoOO(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final synthetic Oooo000(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oOo00O0;->OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setScaleX(F)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/oOo00O0;->OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Landroid/view/View;->setScaleY(F)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final synthetic Oooo00O(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0ooO0o0;->OooO:Landroid/widget/EditText;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-interface {p1}, Landroid/text/Editable;->clear()V

    .line 13
    .line 14
    .line 15
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/oOo00O0;->OooOOo()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final synthetic Oooo00o(Landroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0ooO0o0;->Oooo0O0()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0ooO0o0;->OooOoOO(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final Oooo0O0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooO:Landroid/widget/EditText;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->hasFocus()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oOo00O0;->OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->hasFocus()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0ooO0o0;->OooO:Landroid/widget/EditText;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-lez v0, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    :goto_0
    return v0
.end method
