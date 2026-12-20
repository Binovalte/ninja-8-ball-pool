.class public Lcom/ninja/engine/oOO0o0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOO0o0o$OooO0O0;,
        Lcom/ninja/engine/oOO0o0o$OooO00o;
    }
.end annotation


# instance fields
.field public OooO:I

.field public final OooO00o:Landroid/content/Context;

.field public final OooO0O0:Lcom/ninja/engine/oOO0o0oO;

.field public final OooO0OO:Lcom/ninja/engine/oOO0o0o$OooO0O0;

.field public final OooO0Oo:Lcom/ninja/engine/oOO0o0o$OooO00o;

.field public OooO0o:F

.field public OooO0o0:Landroid/view/VelocityTracker;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0oO:I

.field public OooO0oo:I

.field public final OooOO0:[I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/oOO0o0oO;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOO0o0oO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/ooooO0O0;

    invoke-direct {v0}, Lcom/ninja/engine/ooooO0O0;-><init>()V

    new-instance v1, Lcom/ninja/engine/oOO0o0o0;

    invoke-direct {v1}, Lcom/ninja/engine/oOO0o0o0;-><init>()V

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/ninja/engine/oOO0o0o;-><init>(Landroid/content/Context;Lcom/ninja/engine/oOO0o0oO;Lcom/ninja/engine/oOO0o0o$OooO0O0;Lcom/ninja/engine/oOO0o0o$OooO00o;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/oOO0o0oO;Lcom/ninja/engine/oOO0o0o$OooO0O0;Lcom/ninja/engine/oOO0o0o$OooO00o;)V
    .locals 2
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/oOO0o0o;->OooO0oO:I

    iput v0, p0, Lcom/ninja/engine/oOO0o0o;->OooO0oo:I

    iput v0, p0, Lcom/ninja/engine/oOO0o0o;->OooO:I

    const v0, 0x7fffffff

    const/4 v1, 0x0

    filled-new-array {v0, v1}, [I

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/oOO0o0o;->OooOO0:[I

    iput-object p1, p0, Lcom/ninja/engine/oOO0o0o;->OooO00o:Landroid/content/Context;

    iput-object p2, p0, Lcom/ninja/engine/oOO0o0o;->OooO0O0:Lcom/ninja/engine/oOO0o0oO;

    iput-object p3, p0, Lcom/ninja/engine/oOO0o0o;->OooO0OO:Lcom/ninja/engine/oOO0o0o$OooO0O0;

    iput-object p4, p0, Lcom/ninja/engine/oOO0o0o;->OooO0Oo:Lcom/ninja/engine/oOO0o0o$OooO00o;

    return-void
.end method

.method public static synthetic OooO00o(Landroid/content/Context;[ILandroid/view/MotionEvent;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/oOO0o0o;->OooO0OO(Landroid/content/Context;[ILandroid/view/MotionEvent;I)V

    return-void
.end method

.method public static synthetic OooO0O0(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;I)F
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/oOO0o0o;->OooO0o(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;I)F

    move-result p0

    return p0
.end method

.method public static OooO0OO(Landroid/content/Context;[ILandroid/view/MotionEvent;I)V
    .locals 3

    .line 1
    invoke-static {p0}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getDeviceId()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getSource()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {p0, v0, v1, p3, v2}, Lcom/ninja/engine/nG;->OooO(Landroid/content/Context;Landroid/view/ViewConfiguration;III)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    aput v1, p1, v2

    .line 19
    .line 20
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getDeviceId()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getSource()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    invoke-static {p0, v0, v1, p3, p2}, Lcom/ninja/engine/nG;->OooO0oo(Landroid/content/Context;Landroid/view/ViewConfiguration;III)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    const/4 p2, 0x1

    .line 33
    aput p0, p1, p2

    .line 34
    .line 35
    return-void
.end method

.method public static OooO0o(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;I)F
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/QF;->OooO00o(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;)V

    .line 2
    .line 3
    .line 4
    const/16 p1, 0x3e8

    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/ninja/engine/QF;->OooO0OO(Landroid/view/VelocityTracker;I)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0, p2}, Lcom/ninja/engine/QF;->OooO0o0(Landroid/view/VelocityTracker;I)F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method


# virtual methods
.method public final OooO0Oo(Landroid/view/MotionEvent;I)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getSource()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDeviceId()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget v2, p0, Lcom/ninja/engine/oOO0o0o;->OooO0oo:I

    .line 10
    .line 11
    if-ne v2, v0, :cond_1

    .line 12
    .line 13
    iget v2, p0, Lcom/ninja/engine/oOO0o0o;->OooO:I

    .line 14
    .line 15
    if-ne v2, v1, :cond_1

    .line 16
    .line 17
    iget v2, p0, Lcom/ninja/engine/oOO0o0o;->OooO0oO:I

    .line 18
    .line 19
    if-eq v2, p2, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1

    .line 24
    :cond_1
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/oOO0o0o;->OooO0OO:Lcom/ninja/engine/oOO0o0o$OooO0O0;

    .line 25
    .line 26
    iget-object v3, p0, Lcom/ninja/engine/oOO0o0o;->OooO00o:Landroid/content/Context;

    .line 27
    .line 28
    iget-object v4, p0, Lcom/ninja/engine/oOO0o0o;->OooOO0:[I

    .line 29
    .line 30
    invoke-interface {v2, v3, v4, p1, p2}, Lcom/ninja/engine/oOO0o0o$OooO0O0;->OooO00o(Landroid/content/Context;[ILandroid/view/MotionEvent;I)V

    .line 31
    .line 32
    .line 33
    iput v0, p0, Lcom/ninja/engine/oOO0o0o;->OooO0oo:I

    .line 34
    .line 35
    iput v1, p0, Lcom/ninja/engine/oOO0o0o;->OooO:I

    .line 36
    .line 37
    iput p2, p0, Lcom/ninja/engine/oOO0o0o;->OooO0oO:I

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    return p1
.end method

.method public final OooO0o0(Landroid/view/MotionEvent;I)F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0o0o;->OooO0o0:Landroid/view/VelocityTracker;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/ninja/engine/oOO0o0o;->OooO0o0:Landroid/view/VelocityTracker;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOO0o0o;->OooO0Oo:Lcom/ninja/engine/oOO0o0o$OooO00o;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/oOO0o0o;->OooO0o0:Landroid/view/VelocityTracker;

    .line 14
    .line 15
    invoke-interface {v0, v1, p1, p2}, Lcom/ninja/engine/oOO0o0o$OooO00o;->OooO00o(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;I)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public OooO0oO(Landroid/view/MotionEvent;I)V
    .locals 4
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOO0o0o;->OooO0Oo(Landroid/view/MotionEvent;I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/ninja/engine/oOO0o0o;->OooOO0:[I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aget v1, v1, v2

    .line 9
    .line 10
    const v3, 0x7fffffff

    .line 11
    .line 12
    .line 13
    if-ne v1, v3, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/ninja/engine/oOO0o0o;->OooO0o0:Landroid/view/VelocityTracker;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/VelocityTracker;->recycle()V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    iput-object p1, p0, Lcom/ninja/engine/oOO0o0o;->OooO0o0:Landroid/view/VelocityTracker;

    .line 24
    .line 25
    :cond_0
    return-void

    .line 26
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOO0o0o;->OooO0o0(Landroid/view/MotionEvent;I)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iget-object p2, p0, Lcom/ninja/engine/oOO0o0o;->OooO0O0:Lcom/ninja/engine/oOO0o0oO;

    .line 31
    .line 32
    invoke-interface {p2}, Lcom/ninja/engine/oOO0o0oO;->OooO0O0()F

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    mul-float p1, p1, p2

    .line 37
    .line 38
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    const/4 v1, 0x0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    iget v0, p0, Lcom/ninja/engine/oOO0o0o;->OooO0o:F

    .line 46
    .line 47
    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    cmpl-float v0, p2, v0

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    cmpl-float p2, p2, v1

    .line 56
    .line 57
    if-eqz p2, :cond_3

    .line 58
    .line 59
    :cond_2
    iget-object p2, p0, Lcom/ninja/engine/oOO0o0o;->OooO0O0:Lcom/ninja/engine/oOO0o0oO;

    .line 60
    .line 61
    invoke-interface {p2}, Lcom/ninja/engine/oOO0o0oO;->OooO0OO()V

    .line 62
    .line 63
    .line 64
    :cond_3
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    iget-object v0, p0, Lcom/ninja/engine/oOO0o0o;->OooOO0:[I

    .line 69
    .line 70
    aget v2, v0, v2

    .line 71
    .line 72
    int-to-float v2, v2

    .line 73
    cmpg-float p2, p2, v2

    .line 74
    .line 75
    if-gez p2, :cond_4

    .line 76
    .line 77
    return-void

    .line 78
    :cond_4
    const/4 p2, 0x1

    .line 79
    aget p2, v0, p2

    .line 80
    .line 81
    neg-int v0, p2

    .line 82
    int-to-float v0, v0

    .line 83
    int-to-float p2, p2

    .line 84
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    iget-object p2, p0, Lcom/ninja/engine/oOO0o0o;->OooO0O0:Lcom/ninja/engine/oOO0o0oO;

    .line 93
    .line 94
    invoke-interface {p2, p1}, Lcom/ninja/engine/oOO0o0oO;->OooO00o(F)Z

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    if-eqz p2, :cond_5

    .line 99
    .line 100
    move v1, p1

    .line 101
    :cond_5
    iput v1, p0, Lcom/ninja/engine/oOO0o0o;->OooO0o:F

    .line 102
    .line 103
    return-void
.end method
