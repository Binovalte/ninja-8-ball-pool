.class public Lcom/ninja/engine/k9$OooOOO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/k9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOOO0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/k9$OooOOO0$OooO0O0;
    }
.end annotation


# instance fields
.field public OooO:Z

.field public OooO00o:I

.field public final OooO0O0:Landroid/graphics/Bitmap;

.field public final OooO0OO:Landroid/graphics/Bitmap;

.field public final OooO0Oo:Landroid/graphics/Matrix;

.field public OooO0o:Ljava/lang/String;

.field public OooO0o0:Ljava/lang/String;

.field public OooO0oO:Ljava/lang/String;

.field public OooO0oo:F

.field public OooOO0:Z

.field public final OooOO0O:Landroid/animation/ValueAnimator;

.field public OooOO0o:F

.field public OooOOO0:F


# direct methods
.method public constructor <init>(Lcom/ninja/engine/k9$OooOOO0$OooO0O0;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Matrix;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0Oo:Landroid/graphics/Matrix;

    .line 10
    .line 11
    const-string v0, ""

    .line 12
    .line 13
    iput-object v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0o0:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0o:Ljava/lang/String;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0oO:Ljava/lang/String;

    .line 18
    .line 19
    new-instance v0, Landroid/animation/ValueAnimator;

    .line 20
    .line 21
    invoke-direct {v0}, Landroid/animation/ValueAnimator;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/ninja/engine/k9$OooOOO0$OooO0O0;->OooO00o(Lcom/ninja/engine/k9$OooOOO0$OooO0O0;)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    iput v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO00o:I

    .line 31
    .line 32
    invoke-static {p1}, Lcom/ninja/engine/k9$OooOOO0$OooO0O0;->OooO0O0(Lcom/ninja/engine/k9$OooOOO0$OooO0O0;)Landroid/graphics/Bitmap;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0O0:Landroid/graphics/Bitmap;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/ninja/engine/k9$OooOOO0$OooO0O0;->OooO0OO(Lcom/ninja/engine/k9$OooOOO0$OooO0O0;)Landroid/graphics/Bitmap;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iput-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0OO:Landroid/graphics/Bitmap;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/ninja/engine/k9$OooOOO0$OooO0O0;->OooO0Oo(Lcom/ninja/engine/k9$OooOOO0$OooO0O0;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iput-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0o0:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {p1}, Lcom/ninja/engine/k9$OooOOO0$OooO0O0;->OooO0o0(Lcom/ninja/engine/k9$OooOOO0$OooO0O0;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0o:Ljava/lang/String;

    .line 55
    .line 56
    new-instance p1, Lcom/ninja/engine/k9$OooOOO0$OooO00o;

    .line 57
    .line 58
    invoke-direct {p1, p0}, Lcom/ninja/engine/k9$OooOOO0$OooO00o;-><init>(Lcom/ninja/engine/k9$OooOOO0;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public static synthetic OooO(Lcom/ninja/engine/k9$OooOOO0;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0oO:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/k9$OooOOO0;)Landroid/animation/ValueAnimator;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/k9$OooOOO0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0oo:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/k9$OooOOO0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0oo:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/k9$OooOOO0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0o(Lcom/ninja/engine/k9$OooOOO0;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/k9$OooOOO0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooO0oO(Lcom/ninja/engine/k9$OooOOO0;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooO0oo(Lcom/ninja/engine/k9$OooOOO0;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0o:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic OooOO0(Lcom/ninja/engine/k9$OooOOO0;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0O0:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooOO0O(Lcom/ninja/engine/k9$OooOOO0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0o:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOO0o(Lcom/ninja/engine/k9$OooOOO0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0o:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooOOO(Lcom/ninja/engine/k9$OooOOO0;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOOO0:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooOOO0(Lcom/ninja/engine/k9$OooOOO0;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOOO0:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOOOO(Lcom/ninja/engine/k9$OooOOO0;)Landroid/graphics/Matrix;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0Oo:Landroid/graphics/Matrix;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooOOOo(Lcom/ninja/engine/k9$OooOOO0;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0OO:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public OooOOo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO00o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOo0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOoo()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0o0:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0o0:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public OooOo0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOo00()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 5
    .line 6
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->end()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-boolean v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO:Z

    .line 18
    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    new-array v2, v2, [F

    .line 26
    .line 27
    fill-array-data v2, :array_0

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 34
    .line 35
    sget-object v2, Lcom/ninja/engine/k9;->o000Ooo:Landroid/view/animation/Interpolator;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 41
    .line 42
    const-wide/16 v2, 0xc8

    .line 43
    .line 44
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 48
    .line 49
    const/4 v2, 0x1

    .line 50
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setRepeatMode(I)V

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 54
    .line 55
    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    nop

    .line 65
    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method public OooOo0O(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0o:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public OooOo0o(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO00o:I

    .line 2
    .line 3
    return-void
.end method

.method public OooOoO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->end()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/k9$OooOOO0;->OooOo00()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/k9$OooOOO0;->OooOoO0()V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method

.method public OooOoO0()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 5
    .line 6
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->end()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-boolean v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO:Z

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    new-array v2, v2, [F

    .line 26
    .line 27
    fill-array-data v2, :array_0

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 34
    .line 35
    sget-object v2, Lcom/ninja/engine/k9;->o000O0o:Landroid/view/animation/Interpolator;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 41
    .line 42
    const-wide/16 v2, 0xc8

    .line 43
    .line 44
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 48
    .line 49
    const/4 v2, 0x1

    .line 50
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setRepeatMode(I)V

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 54
    .line 55
    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    nop

    .line 65
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public OooOoOO(Ljava/lang/String;)V
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    iget-boolean v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO:Z

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->end()V

    .line 18
    .line 19
    .line 20
    :cond_1
    iput-object p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooO0oO:Ljava/lang/String;

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0:Z

    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 26
    .line 27
    new-array v2, v0, [F

    .line 28
    .line 29
    fill-array-data v2, :array_0

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 36
    .line 37
    const-wide/16 v2, 0x64

    .line 38
    .line 39
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->setRepeatMode(I)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/ninja/engine/k9$OooOOO0;->OooOO0O:Landroid/animation/ValueAnimator;

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    nop

    .line 59
    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method
