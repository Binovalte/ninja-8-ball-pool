.class public final Lcom/ninja/engine/O0o0o;
.super Lcom/ninja/engine/ooOo00oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/ooOo00oo<",
        "Landroid/animation/ObjectAnimator;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooO:I = 0x29b

.field public static final OooOO0:I = 0x14d

.field public static final OooOO0O:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Lcom/ninja/engine/O0o0o;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public OooO0OO:Landroid/animation/ObjectAnimator;

.field public OooO0Oo:Lcom/ninja/engine/oOoo0o00;

.field public OooO0o:I

.field public final OooO0o0:Lcom/ninja/engine/o0OO0OoO;

.field public OooO0oO:Z

.field public OooO0oo:F


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/O0o0o$OooO0O0;

    .line 2
    .line 3
    const-class v1, Ljava/lang/Float;

    .line 4
    .line 5
    const-string v2, "animationFraction"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/O0o0o$OooO0O0;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/ninja/engine/O0o0o;->OooOO0O:Landroid/util/Property;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/O0o0ooo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/O0o0ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/ooOo00oo;-><init>(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput v0, p0, Lcom/ninja/engine/O0o0o;->OooO0o:I

    .line 7
    .line 8
    iput-object p1, p0, Lcom/ninja/engine/O0o0o;->OooO0o0:Lcom/ninja/engine/o0OO0OoO;

    .line 9
    .line 10
    new-instance p1, Lcom/ninja/engine/oOoo0o00;

    .line 11
    .line 12
    invoke-direct {p1}, Lcom/ninja/engine/oOoo0o00;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/ninja/engine/O0o0o;->OooO0Oo:Lcom/ninja/engine/oOoo0o00;

    .line 16
    .line 17
    return-void
.end method

.method public static synthetic OooOO0O(Lcom/ninja/engine/O0o0o;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/O0o0o;->OooO0o:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOO0o(Lcom/ninja/engine/O0o0o;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/O0o0o;->OooO0o:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooOOO(Lcom/ninja/engine/O0o0o;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/O0o0o;->OooO0oO:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooOOO0(Lcom/ninja/engine/O0o0o;)Lcom/ninja/engine/o0OO0OoO;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/O0o0o;->OooO0o0:Lcom/ninja/engine/o0OO0OoO;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooOOOO(Lcom/ninja/engine/O0o0o;)F
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/O0o0o;->OooOOOo()F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private OooOOOo()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/O0o0o;->OooO0oo:F

    .line 2
    .line 3
    return v0
.end method

.method private OooOOo0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O0o0o;->OooO0OO:Landroid/animation/ObjectAnimator;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/ninja/engine/O0o0o;->OooOO0O:Landroid/util/Property;

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    new-array v1, v1, [F

    .line 9
    .line 10
    fill-array-data v1, :array_0

    .line 11
    .line 12
    .line 13
    invoke-static {p0, v0, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/ninja/engine/O0o0o;->OooO0OO:Landroid/animation/ObjectAnimator;

    .line 18
    .line 19
    const-wide/16 v1, 0x14d

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/O0o0o;->OooO0OO:Landroid/animation/ObjectAnimator;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/ninja/engine/O0o0o;->OooO0OO:Landroid/animation/ObjectAnimator;

    .line 31
    .line 32
    const/4 v1, -0x1

    .line 33
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/ninja/engine/O0o0o;->OooO0OO:Landroid/animation/ObjectAnimator;

    .line 37
    .line 38
    new-instance v1, Lcom/ninja/engine/O0o0o$OooO00o;

    .line 39
    .line 40
    invoke-direct {v1, p0}, Lcom/ninja/engine/O0o0o$OooO00o;-><init>(Lcom/ninja/engine/O0o0o;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void

    .line 47
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private OooOOoo(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iput v2, v0, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO00o:F

    .line 12
    .line 13
    const/16 v0, 0x29b

    .line 14
    .line 15
    invoke-virtual {p0, p1, v1, v0}, Lcom/ninja/engine/ooOo00oo;->OooO0O0(III)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iget-object v0, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/ninja/engine/O0o0o;->OooO0Oo:Lcom/ninja/engine/oOoo0o00;

    .line 37
    .line 38
    invoke-virtual {v3, p1}, Lcom/ninja/engine/oOoo0o00;->getInterpolation(F)F

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    iput v3, v1, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO00o:F

    .line 43
    .line 44
    iput v3, v0, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0O0:F

    .line 45
    .line 46
    const v0, 0x3eff9dbf

    .line 47
    .line 48
    .line 49
    add-float/2addr p1, v0

    .line 50
    iget-object v0, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 57
    .line 58
    iget-object v1, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 59
    .line 60
    const/4 v2, 0x2

    .line 61
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 66
    .line 67
    iget-object v3, p0, Lcom/ninja/engine/O0o0o;->OooO0Oo:Lcom/ninja/engine/oOoo0o00;

    .line 68
    .line 69
    invoke-virtual {v3, p1}, Lcom/ninja/engine/oOoo0o00;->getInterpolation(F)F

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    iput p1, v1, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO00o:F

    .line 74
    .line 75
    iput p1, v0, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0O0:F

    .line 76
    .line 77
    iget-object p1, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 78
    .line 79
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 84
    .line 85
    const/high16 v0, 0x3f800000    # 1.0f

    .line 86
    .line 87
    iput v0, p1, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0O0:F

    .line 88
    .line 89
    return-void
.end method


# virtual methods
.method public OooO()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/O0o0o;->OooOOo0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/O0o0o;->OooO0oO()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/O0o0o;->OooO0OO:Landroid/animation/ObjectAnimator;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/animation/ObjectAnimator;->start()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O0o0o;->OooO0OO:Landroid/animation/ObjectAnimator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OooO0OO()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/O0o0o;->OooO0oO()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0O0ooO$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooO0o()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0oO()V
    .locals 5
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/O0o0o;->OooO0oO:Z

    .line 3
    .line 4
    iput v0, p0, Lcom/ninja/engine/O0o0o;->OooO0o:I

    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/ninja/engine/O0o0o;->OooO0o0:Lcom/ninja/engine/o0OO0OoO;

    .line 25
    .line 26
    iget-object v3, v2, Lcom/ninja/engine/o0OO0OoO;->OooO0OO:[I

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    aget v3, v3, v4

    .line 30
    .line 31
    iput v3, v1, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0OO:I

    .line 32
    .line 33
    iget v2, v2, Lcom/ninja/engine/o0OO0OoO;->OooO0oO:I

    .line 34
    .line 35
    div-int/lit8 v2, v2, 0x2

    .line 36
    .line 37
    iput v2, v1, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0Oo:I

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-void
.end method

.method public OooO0oo(F)V
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/O0o0o;->OooO0oo:F

    .line 2
    .line 3
    const v0, 0x43a68000    # 333.0f

    .line 4
    .line 5
    .line 6
    mul-float p1, p1, v0

    .line 7
    .line 8
    float-to-int p1, p1

    .line 9
    invoke-direct {p0, p1}, Lcom/ninja/engine/O0o0o;->OooOOoo(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/ninja/engine/O0o0o;->OooOOo()V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/ninja/engine/ooOo00oo;->OooO00o:Lcom/ninja/engine/ooOo0;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public OooOO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final OooOOo()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/O0o0o;->OooO0oO:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 13
    .line 14
    iget v0, v0, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0O0:F

    .line 15
    .line 16
    const/high16 v2, 0x3f800000    # 1.0f

    .line 17
    .line 18
    cmpg-float v0, v0, v2

    .line 19
    .line 20
    if-gez v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 38
    .line 39
    iget v2, v2, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0OO:I

    .line 40
    .line 41
    iput v2, v0, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0OO:I

    .line 42
    .line 43
    iget-object v0, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 59
    .line 60
    iget v1, v1, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0OO:I

    .line 61
    .line 62
    iput v1, v0, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0OO:I

    .line 63
    .line 64
    iget-object v0, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 65
    .line 66
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 71
    .line 72
    iget-object v1, p0, Lcom/ninja/engine/O0o0o;->OooO0o0:Lcom/ninja/engine/o0OO0OoO;

    .line 73
    .line 74
    iget-object v1, v1, Lcom/ninja/engine/o0OO0OoO;->OooO0OO:[I

    .line 75
    .line 76
    iget v3, p0, Lcom/ninja/engine/O0o0o;->OooO0o:I

    .line 77
    .line 78
    aget v1, v1, v3

    .line 79
    .line 80
    iput v1, v0, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0OO:I

    .line 81
    .line 82
    iput-boolean v2, p0, Lcom/ninja/engine/O0o0o;->OooO0oO:Z

    .line 83
    .line 84
    :cond_0
    return-void
.end method
