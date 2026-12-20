.class public Lcom/ninja/engine/l9;
.super Landroid/view/View;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/NG$OooOO0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/l9$OooO0o;,
        Lcom/ninja/engine/l9$OooOO0;,
        Lcom/ninja/engine/l9$OooOO0O;,
        Lcom/ninja/engine/l9$OooO0oO;,
        Lcom/ninja/engine/l9$OooO0oo;,
        Lcom/ninja/engine/l9$OooO;
    }
.end annotation


# static fields
.field public static final Ooooo0o:I = 0x5

.field public static final OooooO0:Ljava/lang/String; = "Title"

.field public static final OooooOO:I = -0x1

.field public static final OooooOo:I = 0x15e

.field public static final Oooooo:F = 10.0f

.field public static final Oooooo0:F = 2.5f

.field public static final OoooooO:F = 5.0f

.field public static final Ooooooo:I = -0x777778

.field public static final o00O0O:I = 0x0

.field public static final o00Oo0:F = 0.35f

.field public static final o00Ooo:F = 0.0f

.field public static final o00o0O:F = 1.0f

.field public static final o0OoOo0:I = -0x1

.field public static final ooOO:I = -0x10000


# instance fields
.field public final OooOOoo:Landroid/graphics/RectF;

.field public final OooOo:Landroid/animation/ValueAnimator;

.field public final OooOo0:Landroid/graphics/Rect;

.field public final OooOo00:Landroid/graphics/RectF;

.field public final OooOo0O:Landroid/graphics/Paint;

.field public final OooOo0o:Landroid/graphics/Paint;

.field public final OooOoO:Lcom/ninja/engine/l9$OooO0oO;

.field public final OooOoO0:Landroid/animation/ArgbEvaluator;

.field public OooOoOO:I

.field public OooOoo:Lcom/ninja/engine/NG;

.field public OooOoo0:[Ljava/lang/String;

.field public OooOooO:Lcom/ninja/engine/NG$OooOO0;

.field public OooOooo:I

.field public Oooo:F

.field public Oooo0:F

.field public Oooo000:Lcom/ninja/engine/l9$OooO0o;

.field public Oooo00O:Landroid/animation/Animator$AnimatorListener;

.field public Oooo00o:F

.field public Oooo0O0:Lcom/ninja/engine/l9$OooOO0O;

.field public Oooo0OO:Lcom/ninja/engine/l9$OooOO0;

.field public Oooo0o:F

.field public Oooo0o0:F

.field public Oooo0oO:I

.field public Oooo0oo:I

.field public OoooO:F

.field public OoooO0:F

.field public OoooO00:F

.field public OoooO0O:F

.field public OoooOO0:Z

.field public OoooOOO:Z

.field public OoooOOo:Z

.field public OoooOo0:Z

.field public OoooOoO:I

.field public OoooOoo:I

.field public Ooooo00:Landroid/graphics/Typeface;

.field public o000oOoO:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/l9;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/l9;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 6

    .line 3
    const-string v0, "Title"

    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p3, Landroid/graphics/RectF;

    invoke-direct {p3}, Landroid/graphics/RectF;-><init>()V

    iput-object p3, p0, Lcom/ninja/engine/l9;->OooOOoo:Landroid/graphics/RectF;

    new-instance p3, Landroid/graphics/RectF;

    invoke-direct {p3}, Landroid/graphics/RectF;-><init>()V

    iput-object p3, p0, Lcom/ninja/engine/l9;->OooOo00:Landroid/graphics/RectF;

    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, Lcom/ninja/engine/l9;->OooOo0:Landroid/graphics/Rect;

    new-instance p3, Lcom/ninja/engine/l9$OooO00o;

    const/4 v1, 0x5

    invoke-direct {p3, p0, v1}, Lcom/ninja/engine/l9$OooO00o;-><init>(Lcom/ninja/engine/l9;I)V

    iput-object p3, p0, Lcom/ninja/engine/l9;->OooOo0O:Landroid/graphics/Paint;

    new-instance p3, Lcom/ninja/engine/l9$OooO0O0;

    invoke-direct {p3, p0, v1}, Lcom/ninja/engine/l9$OooO0O0;-><init>(Lcom/ninja/engine/l9;I)V

    iput-object p3, p0, Lcom/ninja/engine/l9;->OooOo0o:Landroid/graphics/Paint;

    new-instance p3, Landroid/animation/ValueAnimator;

    invoke-direct {p3}, Landroid/animation/ValueAnimator;-><init>()V

    iput-object p3, p0, Lcom/ninja/engine/l9;->OooOo:Landroid/animation/ValueAnimator;

    new-instance p3, Landroid/animation/ArgbEvaluator;

    invoke-direct {p3}, Landroid/animation/ArgbEvaluator;-><init>()V

    iput-object p3, p0, Lcom/ninja/engine/l9;->OooOoO0:Landroid/animation/ArgbEvaluator;

    new-instance p3, Lcom/ninja/engine/l9$OooO0oO;

    const/4 v2, 0x0

    invoke-direct {p3, v2}, Lcom/ninja/engine/l9$OooO0oO;-><init>(Lcom/ninja/engine/l9$OooO00o;)V

    iput-object p3, p0, Lcom/ninja/engine/l9;->OooOoO:Lcom/ninja/engine/l9$OooO0oO;

    const/4 p3, -0x1

    iput p3, p0, Lcom/ninja/engine/l9;->Oooo0oO:I

    iput p3, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    const/4 v3, 0x0

    invoke-virtual {p0, v3}, Landroid/view/View;->setWillNotDraw(Z)V

    const/4 v4, 0x1

    invoke-static {p0, v4, v2}, Lcom/ninja/engine/jG;->o000oOoo(Landroid/view/View;ILandroid/graphics/Paint;)V

    invoke-virtual {p0, v4, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    sget-object v5, Lcom/ninja/engine/Zj$OooOO0o;->o000o00o:[I

    invoke-virtual {p1, p2, v5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    :try_start_0
    sget p2, Lcom/ninja/engine/Zj$OooOO0o;->o000o0O:I

    const/high16 v5, -0x10000

    invoke-virtual {p1, p2, v5}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/l9;->setStripColor(I)V

    sget p2, Lcom/ninja/engine/Zj$OooOO0o;->o000o0oO:I

    const/4 v5, 0x0

    invoke-virtual {p1, p2, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/l9;->setTitleSize(F)V

    sget p2, Lcom/ninja/engine/Zj$OooOO0o;->o000oo0:I

    const/high16 v5, 0x41200000    # 10.0f

    invoke-virtual {p1, p2, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/l9;->setStripWeight(F)V

    sget p2, Lcom/ninja/engine/Zj$OooOO0o;->o000o0Oo:I

    const/high16 v5, 0x40200000    # 2.5f

    invoke-virtual {p1, p2, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/l9;->setStripFactor(F)V

    sget p2, Lcom/ninja/engine/Zj$OooOO0o;->o000oOoo:I

    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-direct {p0, p2}, Lcom/ninja/engine/l9;->setStripType(I)V

    sget p2, Lcom/ninja/engine/Zj$OooOO0o;->o000o0o0:I

    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    invoke-direct {p0, p2}, Lcom/ninja/engine/l9;->setStripGravity(I)V

    sget p2, Lcom/ninja/engine/Zj$OooOO0o;->o000oo00:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/l9;->setTypeface(Ljava/lang/String;)V

    sget p2, Lcom/ninja/engine/Zj$OooOO0o;->o000o0o:I

    const v5, -0x777778

    invoke-virtual {p1, p2, v5}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/l9;->setInactiveColor(I)V

    sget p2, Lcom/ninja/engine/Zj$OooOO0o;->oooo00o:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/l9;->setActiveColor(I)V

    sget p2, Lcom/ninja/engine/Zj$OooOO0o;->o000o0O0:I

    const/16 p3, 0x15e

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/l9;->setAnimationDuration(I)V

    sget p2, Lcom/ninja/engine/Zj$OooOO0o;->o000o0OO:I

    const/high16 p3, 0x40a00000    # 5.0f

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/l9;->setCornersRadius(F)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    sget p2, Lcom/ninja/engine/Zj$OooOO0o;->o000o0oo:I

    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3, p2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_0
    if-nez v2, :cond_2

    :try_start_2
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result p2

    if-eqz p2, :cond_1

    new-instance p2, Ljava/util/Random;

    invoke-direct {p2}, Ljava/util/Random;-><init>()V

    invoke-virtual {p2, v1}, Ljava/util/Random;->nextInt(I)I

    move-result p2

    add-int/2addr p2, v4

    new-array v2, p2, [Ljava/lang/String;

    invoke-static {v2, v0}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_6

    :cond_1
    new-array v2, v3, [Ljava/lang/String;

    :cond_2
    :goto_1
    invoke-virtual {p0, v2}, Lcom/ninja/engine/l9;->setTitles([Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_3

    :catchall_1
    move-exception p2

    goto :goto_4

    :catch_0
    move-exception p2

    :try_start_3
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result p2

    if-eqz p2, :cond_3

    new-instance p2, Ljava/util/Random;

    invoke-direct {p2}, Ljava/util/Random;-><init>()V

    invoke-virtual {p2, v1}, Ljava/util/Random;->nextInt(I)I

    move-result p2

    add-int/2addr p2, v4

    new-array p2, p2, [Ljava/lang/String;

    invoke-static {p2, v0}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    new-array p2, v3, [Ljava/lang/String;

    :goto_2
    invoke-virtual {p0, p2}, Lcom/ninja/engine/l9;->setTitles([Ljava/lang/String;)V

    :goto_3
    iget-object p2, p0, Lcom/ninja/engine/l9;->OooOo:Landroid/animation/ValueAnimator;

    const/4 p3, 0x2

    new-array p3, p3, [F

    fill-array-data p3, :array_0

    invoke-virtual {p2, p3}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    iget-object p2, p0, Lcom/ninja/engine/l9;->OooOo:Landroid/animation/ValueAnimator;

    new-instance p3, Landroid/view/animation/LinearInterpolator;

    invoke-direct {p3}, Landroid/view/animation/LinearInterpolator;-><init>()V

    invoke-virtual {p2, p3}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object p2, p0, Lcom/ninja/engine/l9;->OooOo:Landroid/animation/ValueAnimator;

    new-instance p3, Lcom/ninja/engine/l9$OooO0OO;

    invoke-direct {p3, p0}, Lcom/ninja/engine/l9$OooO0OO;-><init>(Lcom/ninja/engine/l9;)V

    invoke-virtual {p2, p3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void

    :goto_4
    :try_start_5
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result p3

    if-eqz p3, :cond_4

    new-instance p3, Ljava/util/Random;

    invoke-direct {p3}, Ljava/util/Random;-><init>()V

    invoke-virtual {p3, v1}, Ljava/util/Random;->nextInt(I)I

    move-result p3

    add-int/2addr p3, v4

    new-array p3, p3, [Ljava/lang/String;

    invoke-static {p3, v0}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_5

    :cond_4
    new-array p3, v3, [Ljava/lang/String;

    :goto_5
    invoke-virtual {p0, p3}, Lcom/ninja/engine/l9;->setTitles([Ljava/lang/String;)V

    throw p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_6
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    throw p2

    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public static synthetic OooO(Lcom/ninja/engine/l9;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/l9;->OooOoOO:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/l9;F)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/l9;->OooOOo0(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooO0o(Lcom/ninja/engine/l9;)[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/l9;->OooOoo0:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/l9;)Lcom/ninja/engine/l9$OooO0o;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/l9;->Oooo000:Lcom/ninja/engine/l9$OooO0o;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0oO(Lcom/ninja/engine/l9;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0oo(Lcom/ninja/engine/l9;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/ninja/engine/l9;->OoooOO0:Z

    .line 2
    .line 3
    return p0
.end method

.method private OooOO0O()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private OooOO0o()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    const-class v0, Lcom/ninja/engine/NG;

    .line 7
    .line 8
    const-string v1, "OooOoo0"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Lcom/ninja/engine/l9$OooO0oo;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-direct {v1, p0, v2}, Lcom/ninja/engine/l9$OooO0oo;-><init>(Lcom/ninja/engine/l9;Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 28
    .line 29
    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method

.method private OooOOo0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lcom/ninja/engine/l9;->Oooo:F

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/l9;->OoooO00:F

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/l9;->OooOoO:Lcom/ninja/engine/l9$OooO0oO;

    .line 6
    .line 7
    iget-boolean v2, p0, Lcom/ninja/engine/l9;->o000oOoO:Z

    .line 8
    .line 9
    invoke-virtual {v1, p1, v2}, Lcom/ninja/engine/l9$OooO0oO;->OooO0O0(FZ)F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget v2, p0, Lcom/ninja/engine/l9;->OoooO0:F

    .line 14
    .line 15
    iget v3, p0, Lcom/ninja/engine/l9;->OoooO00:F

    .line 16
    .line 17
    sub-float/2addr v2, v3

    .line 18
    mul-float v1, v1, v2

    .line 19
    .line 20
    add-float/2addr v0, v1

    .line 21
    iput v0, p0, Lcom/ninja/engine/l9;->OoooO0O:F

    .line 22
    .line 23
    iget-object v0, p0, Lcom/ninja/engine/l9;->Oooo0O0:Lcom/ninja/engine/l9$OooOO0O;

    .line 24
    .line 25
    sget-object v1, Lcom/ninja/engine/l9$OooOO0O;->OooOOoo:Lcom/ninja/engine/l9$OooOO0O;

    .line 26
    .line 27
    if-ne v0, v1, :cond_0

    .line 28
    .line 29
    iget v0, p0, Lcom/ninja/engine/l9;->Oooo00o:F

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget v0, p0, Lcom/ninja/engine/l9;->Oooo0o0:F

    .line 33
    .line 34
    :goto_0
    add-float/2addr v3, v0

    .line 35
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOoO:Lcom/ninja/engine/l9$OooO0oO;

    .line 36
    .line 37
    iget-boolean v1, p0, Lcom/ninja/engine/l9;->o000oOoO:Z

    .line 38
    .line 39
    xor-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/l9$OooO0oO;->OooO0O0(FZ)F

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    iget v0, p0, Lcom/ninja/engine/l9;->OoooO0:F

    .line 46
    .line 47
    iget v1, p0, Lcom/ninja/engine/l9;->OoooO00:F

    .line 48
    .line 49
    sub-float/2addr v0, v1

    .line 50
    mul-float p1, p1, v0

    .line 51
    .line 52
    add-float/2addr v3, p1

    .line 53
    iput v3, p0, Lcom/ninja/engine/l9;->OoooO:F

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method private setStripGravity(I)V
    .locals 1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    .line 1
    sget-object p1, Lcom/ninja/engine/l9$OooOO0;->OooOOoo:Lcom/ninja/engine/l9$OooOO0;

    :goto_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/l9;->setStripGravity(Lcom/ninja/engine/l9$OooOO0;)V

    goto :goto_1

    :cond_0
    sget-object p1, Lcom/ninja/engine/l9$OooOO0;->OooOo00:Lcom/ninja/engine/l9$OooOO0;

    goto :goto_0

    :goto_1
    return-void
.end method

.method private setStripType(I)V
    .locals 1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    .line 1
    sget-object p1, Lcom/ninja/engine/l9$OooOO0O;->OooOOoo:Lcom/ninja/engine/l9$OooOO0O;

    :goto_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/l9;->setStripType(Lcom/ninja/engine/l9$OooOO0O;)V

    goto :goto_1

    :cond_0
    sget-object p1, Lcom/ninja/engine/l9$OooOO0O;->OooOo00:Lcom/ninja/engine/l9$OooOO0O;

    goto :goto_0

    :goto_1
    return-void
.end method


# virtual methods
.method public OooO00o(IFI)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOooO:Lcom/ninja/engine/NG$OooOO0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/ninja/engine/NG$OooOO0;->OooO00o(IFI)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-boolean p3, p0, Lcom/ninja/engine/l9;->OoooOo0:Z

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez p3, :cond_3

    .line 13
    .line 14
    iget p3, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 15
    .line 16
    if-ge p1, p3, :cond_1

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v2, 0x0

    .line 21
    :goto_0
    iput-boolean v2, p0, Lcom/ninja/engine/l9;->o000oOoO:Z

    .line 22
    .line 23
    iput p3, p0, Lcom/ninja/engine/l9;->Oooo0oO:I

    .line 24
    .line 25
    iput p1, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 26
    .line 27
    int-to-float p1, p1

    .line 28
    iget p3, p0, Lcom/ninja/engine/l9;->Oooo00o:F

    .line 29
    .line 30
    mul-float p1, p1, p3

    .line 31
    .line 32
    iget-object v2, p0, Lcom/ninja/engine/l9;->Oooo0O0:Lcom/ninja/engine/l9$OooOO0O;

    .line 33
    .line 34
    sget-object v3, Lcom/ninja/engine/l9$OooOO0O;->OooOo00:Lcom/ninja/engine/l9$OooOO0O;

    .line 35
    .line 36
    if-ne v2, v3, :cond_2

    .line 37
    .line 38
    const/high16 v2, 0x3f000000    # 0.5f

    .line 39
    .line 40
    mul-float v2, v2, p3

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    const/4 v2, 0x0

    .line 44
    :goto_1
    add-float/2addr p1, v2

    .line 45
    iput p1, p0, Lcom/ninja/engine/l9;->OoooO00:F

    .line 46
    .line 47
    add-float/2addr p1, p3

    .line 48
    iput p1, p0, Lcom/ninja/engine/l9;->OoooO0:F

    .line 49
    .line 50
    invoke-direct {p0, p2}, Lcom/ninja/engine/l9;->OooOOo0(F)V

    .line 51
    .line 52
    .line 53
    :cond_3
    iget-object p1, p0, Lcom/ninja/engine/l9;->OooOo:Landroid/animation/ValueAnimator;

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_4

    .line 60
    .line 61
    iget-boolean p1, p0, Lcom/ninja/engine/l9;->OoooOo0:Z

    .line 62
    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    iput v0, p0, Lcom/ninja/engine/l9;->Oooo:F

    .line 66
    .line 67
    iput-boolean v1, p0, Lcom/ninja/engine/l9;->OoooOo0:Z

    .line 68
    .line 69
    :cond_4
    return-void
.end method

.method public OooO0O0(I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/ninja/engine/l9;->OooOooo:I

    .line 2
    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOooO:Lcom/ninja/engine/NG$OooOO0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v1, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lcom/ninja/engine/NG$OooOO0;->OooO0OO(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/l9;->OoooOO0:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/l9;->Oooo000:Lcom/ninja/engine/l9$OooO0o;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v1, p0, Lcom/ninja/engine/l9;->OooOoo0:[Ljava/lang/String;

    .line 23
    .line 24
    iget v2, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 25
    .line 26
    aget-object v1, v1, v2

    .line 27
    .line 28
    invoke-interface {v0, v1, v2}, Lcom/ninja/engine/l9$OooO0o;->OooO0O0(Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOooO:Lcom/ninja/engine/NG$OooOO0;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-interface {v0, p1}, Lcom/ninja/engine/NG$OooOO0;->OooO0O0(I)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method public OooO0OO(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOO0()V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/ninja/engine/l9;->Oooo0oO:I

    .line 3
    .line 4
    iput v0, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 5
    .line 6
    const/high16 v0, -0x40800000    # -1.0f

    .line 7
    .line 8
    iget v1, p0, Lcom/ninja/engine/l9;->Oooo00o:F

    .line 9
    .line 10
    mul-float v1, v1, v0

    .line 11
    .line 12
    iput v1, p0, Lcom/ninja/engine/l9;->OoooO00:F

    .line 13
    .line 14
    iput v1, p0, Lcom/ninja/engine/l9;->OoooO0:F

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-direct {p0, v0}, Lcom/ninja/engine/l9;->OooOOo0(F)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public OooOOO(Lcom/ninja/engine/NG;I)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/l9;->setViewPager(Lcom/ninja/engine/NG;)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/ninja/engine/l9;->OoooOO0:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/NG;->OoooO0O(IZ)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public OooOOO0(IZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOo:Landroid/animation/ValueAnimator;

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
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOoo0:[Ljava/lang/String;

    .line 11
    .line 12
    array-length v1, v0

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    iget v1, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 17
    .line 18
    const/4 v2, -0x1

    .line 19
    const/4 v3, 0x1

    .line 20
    if-ne v1, v2, :cond_2

    .line 21
    .line 22
    const/4 p2, 0x1

    .line 23
    :cond_2
    if-ne p1, v1, :cond_3

    .line 24
    .line 25
    return-void

    .line 26
    :cond_3
    array-length v0, v0

    .line 27
    sub-int/2addr v0, v3

    .line 28
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget v1, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 38
    .line 39
    if-ge p1, v1, :cond_4

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    :cond_4
    iput-boolean v0, p0, Lcom/ninja/engine/l9;->o000oOoO:Z

    .line 43
    .line 44
    iput v1, p0, Lcom/ninja/engine/l9;->Oooo0oO:I

    .line 45
    .line 46
    iput p1, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 47
    .line 48
    iput-boolean v3, p0, Lcom/ninja/engine/l9;->OoooOo0:Z

    .line 49
    .line 50
    iget-boolean v0, p0, Lcom/ninja/engine/l9;->OoooOO0:Z

    .line 51
    .line 52
    if-eqz v0, :cond_6

    .line 53
    .line 54
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 55
    .line 56
    if-eqz v0, :cond_5

    .line 57
    .line 58
    xor-int/lit8 v1, p2, 0x1

    .line 59
    .line 60
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/NG;->OoooO0O(IZ)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string p2, "ViewPager is null."

    .line 67
    .line 68
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p1

    .line 72
    :cond_6
    :goto_0
    iget p1, p0, Lcom/ninja/engine/l9;->OoooO0O:F

    .line 73
    .line 74
    iput p1, p0, Lcom/ninja/engine/l9;->OoooO00:F

    .line 75
    .line 76
    iget p1, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 77
    .line 78
    int-to-float p1, p1

    .line 79
    iget v0, p0, Lcom/ninja/engine/l9;->Oooo00o:F

    .line 80
    .line 81
    mul-float p1, p1, v0

    .line 82
    .line 83
    iget-object v1, p0, Lcom/ninja/engine/l9;->Oooo0O0:Lcom/ninja/engine/l9$OooOO0O;

    .line 84
    .line 85
    sget-object v2, Lcom/ninja/engine/l9$OooOO0O;->OooOo00:Lcom/ninja/engine/l9$OooOO0O;

    .line 86
    .line 87
    const/4 v3, 0x0

    .line 88
    if-ne v1, v2, :cond_7

    .line 89
    .line 90
    const/high16 v1, 0x3f000000    # 0.5f

    .line 91
    .line 92
    mul-float v0, v0, v1

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_7
    const/4 v0, 0x0

    .line 96
    :goto_1
    add-float/2addr p1, v0

    .line 97
    iput p1, p0, Lcom/ninja/engine/l9;->OoooO0:F

    .line 98
    .line 99
    if-eqz p2, :cond_9

    .line 100
    .line 101
    const/high16 p1, 0x3f800000    # 1.0f

    .line 102
    .line 103
    invoke-direct {p0, p1}, Lcom/ninja/engine/l9;->OooOOo0(F)V

    .line 104
    .line 105
    .line 106
    iget-boolean p1, p0, Lcom/ninja/engine/l9;->OoooOO0:Z

    .line 107
    .line 108
    if-eqz p1, :cond_a

    .line 109
    .line 110
    iget-object p1, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/ninja/engine/NG;->OooOoo0()Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-nez p1, :cond_8

    .line 117
    .line 118
    iget-object p1, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/ninja/engine/NG;->OooO0o0()Z

    .line 121
    .line 122
    .line 123
    :cond_8
    iget-object p1, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 124
    .line 125
    invoke-virtual {p1}, Lcom/ninja/engine/NG;->OooOoo0()Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    if-eqz p1, :cond_a

    .line 130
    .line 131
    iget-object p1, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 132
    .line 133
    invoke-virtual {p1, v3}, Lcom/ninja/engine/NG;->OooOo00(F)V

    .line 134
    .line 135
    .line 136
    iget-object p1, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 137
    .line 138
    invoke-virtual {p1}, Lcom/ninja/engine/NG;->OooOOo()V

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_9
    iget-object p1, p0, Lcom/ninja/engine/l9;->OooOo:Landroid/animation/ValueAnimator;

    .line 143
    .line 144
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 145
    .line 146
    .line 147
    :cond_a
    :goto_2
    return-void
.end method

.method public final OooOOOO(F)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOo0o:Landroid/graphics/Paint;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/l9;->OooOoO0:Landroid/animation/ArgbEvaluator;

    .line 4
    .line 5
    iget v2, p0, Lcom/ninja/engine/l9;->OoooOoO:I

    .line 6
    .line 7
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget v3, p0, Lcom/ninja/engine/l9;->OoooOoo:I

    .line 12
    .line 13
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v1, p1, v2, v3}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/lang/Integer;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final OooOOOo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOo0o:Landroid/graphics/Paint;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/l9;->OoooOoO:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final OooOOo(F)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOo0o:Landroid/graphics/Paint;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/l9;->OooOoO0:Landroid/animation/ArgbEvaluator;

    .line 4
    .line 5
    iget v2, p0, Lcom/ninja/engine/l9;->OoooOoo:I

    .line 6
    .line 7
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget v3, p0, Lcom/ninja/engine/l9;->OoooOoO:I

    .line 12
    .line 13
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v1, p1, v2, v3}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/lang/Integer;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public getActiveColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/l9;->OoooOoo:I

    .line 2
    .line 3
    return v0
.end method

.method public getAnimationDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/l9;->OooOoOO:I

    .line 2
    .line 3
    return v0
.end method

.method public getCornersRadius()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/l9;->Oooo0o:F

    .line 2
    .line 3
    return v0
.end method

.method public getInactiveColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/l9;->OoooOoO:I

    .line 2
    .line 3
    return v0
.end method

.method public getOnTabStripSelectedIndexListener()Lcom/ninja/engine/l9$OooO0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->Oooo000:Lcom/ninja/engine/l9$OooO0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStripColor()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOo0O:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getStripFactor()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOoO:Lcom/ninja/engine/l9$OooO0oO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/l9$OooO0oO;->OooO00o()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getStripGravity()Lcom/ninja/engine/l9$OooOO0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->Oooo0OO:Lcom/ninja/engine/l9$OooOO0;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStripType()Lcom/ninja/engine/l9$OooOO0O;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->Oooo0O0:Lcom/ninja/engine/l9$OooOO0O;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTabIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 2
    .line 3
    return v0
.end method

.method public getTitleSize()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/l9;->Oooo0:F

    .line 2
    .line 3
    return v0
.end method

.method public getTitles()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOoo0:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTypeface()Landroid/graphics/Typeface;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->Ooooo00:Landroid/graphics/Typeface;

    .line 2
    .line 3
    return-object v0
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 5
    .line 6
    .line 7
    iget p1, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/l9;->OooOO0()V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lcom/ninja/engine/l9$OooO0o0;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/l9$OooO0o0;-><init>(Lcom/ninja/engine/l9;I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOo00:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/l9;->OoooO0O:F

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/l9;->Oooo0O0:Lcom/ninja/engine/l9$OooOO0O;

    .line 6
    .line 7
    sget-object v3, Lcom/ninja/engine/l9$OooOO0O;->OooOo00:Lcom/ninja/engine/l9$OooOO0O;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/high16 v5, 0x3f000000    # 0.5f

    .line 11
    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    iget v2, p0, Lcom/ninja/engine/l9;->Oooo0o0:F

    .line 15
    .line 16
    mul-float v2, v2, v5

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    sub-float/2addr v1, v2

    .line 21
    iget-object v2, p0, Lcom/ninja/engine/l9;->Oooo0OO:Lcom/ninja/engine/l9$OooOO0;

    .line 22
    .line 23
    sget-object v6, Lcom/ninja/engine/l9$OooOO0;->OooOOoo:Lcom/ninja/engine/l9$OooOO0;

    .line 24
    .line 25
    if-ne v2, v6, :cond_1

    .line 26
    .line 27
    iget-object v2, p0, Lcom/ninja/engine/l9;->OooOOoo:Landroid/graphics/RectF;

    .line 28
    .line 29
    invoke-virtual {v2}, Landroid/graphics/RectF;->height()F

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    iget v7, p0, Lcom/ninja/engine/l9;->Oooo0o0:F

    .line 34
    .line 35
    sub-float/2addr v2, v7

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v2, 0x0

    .line 38
    :goto_1
    iget v7, p0, Lcom/ninja/engine/l9;->OoooO:F

    .line 39
    .line 40
    iget-object v8, p0, Lcom/ninja/engine/l9;->Oooo0O0:Lcom/ninja/engine/l9$OooOO0O;

    .line 41
    .line 42
    if-ne v8, v3, :cond_2

    .line 43
    .line 44
    iget v3, p0, Lcom/ninja/engine/l9;->Oooo0o0:F

    .line 45
    .line 46
    mul-float v3, v3, v5

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/4 v3, 0x0

    .line 50
    :goto_2
    sub-float/2addr v7, v3

    .line 51
    iget-object v3, p0, Lcom/ninja/engine/l9;->Oooo0OO:Lcom/ninja/engine/l9$OooOO0;

    .line 52
    .line 53
    if-ne v3, v6, :cond_3

    .line 54
    .line 55
    iget-object v3, p0, Lcom/ninja/engine/l9;->OooOOoo:Landroid/graphics/RectF;

    .line 56
    .line 57
    invoke-virtual {v3}, Landroid/graphics/RectF;->height()F

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    goto :goto_3

    .line 62
    :cond_3
    iget v3, p0, Lcom/ninja/engine/l9;->Oooo0o0:F

    .line 63
    .line 64
    :goto_3
    invoke-virtual {v0, v1, v2, v7, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 65
    .line 66
    .line 67
    iget v0, p0, Lcom/ninja/engine/l9;->Oooo0o:F

    .line 68
    .line 69
    cmpl-float v1, v0, v4

    .line 70
    .line 71
    if-nez v1, :cond_4

    .line 72
    .line 73
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOo00:Landroid/graphics/RectF;

    .line 74
    .line 75
    iget-object v1, p0, Lcom/ninja/engine/l9;->OooOo0O:Landroid/graphics/Paint;

    .line 76
    .line 77
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 78
    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_4
    iget-object v1, p0, Lcom/ninja/engine/l9;->OooOo00:Landroid/graphics/RectF;

    .line 82
    .line 83
    iget-object v2, p0, Lcom/ninja/engine/l9;->OooOo0O:Landroid/graphics/Paint;

    .line 84
    .line 85
    invoke-virtual {p1, v1, v0, v0, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 86
    .line 87
    .line 88
    :goto_4
    const/4 v0, 0x0

    .line 89
    const/4 v1, 0x0

    .line 90
    :goto_5
    iget-object v2, p0, Lcom/ninja/engine/l9;->OooOoo0:[Ljava/lang/String;

    .line 91
    .line 92
    array-length v3, v2

    .line 93
    if-ge v1, v3, :cond_c

    .line 94
    .line 95
    aget-object v2, v2, v1

    .line 96
    .line 97
    iget v3, p0, Lcom/ninja/engine/l9;->Oooo00o:F

    .line 98
    .line 99
    int-to-float v6, v1

    .line 100
    mul-float v6, v6, v3

    .line 101
    .line 102
    mul-float v3, v3, v5

    .line 103
    .line 104
    add-float/2addr v6, v3

    .line 105
    iget-object v3, p0, Lcom/ninja/engine/l9;->OooOo0o:Landroid/graphics/Paint;

    .line 106
    .line 107
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    iget-object v8, p0, Lcom/ninja/engine/l9;->OooOo0:Landroid/graphics/Rect;

    .line 112
    .line 113
    invoke-virtual {v3, v2, v0, v7, v8}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 114
    .line 115
    .line 116
    iget-object v3, p0, Lcom/ninja/engine/l9;->OooOOoo:Landroid/graphics/RectF;

    .line 117
    .line 118
    invoke-virtual {v3}, Landroid/graphics/RectF;->height()F

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    iget v7, p0, Lcom/ninja/engine/l9;->Oooo0o0:F

    .line 123
    .line 124
    sub-float/2addr v3, v7

    .line 125
    mul-float v3, v3, v5

    .line 126
    .line 127
    iget-object v7, p0, Lcom/ninja/engine/l9;->OooOo0:Landroid/graphics/Rect;

    .line 128
    .line 129
    invoke-virtual {v7}, Landroid/graphics/Rect;->height()I

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    int-to-float v7, v7

    .line 134
    mul-float v7, v7, v5

    .line 135
    .line 136
    add-float/2addr v3, v7

    .line 137
    iget-object v7, p0, Lcom/ninja/engine/l9;->OooOo0:Landroid/graphics/Rect;

    .line 138
    .line 139
    iget v7, v7, Landroid/graphics/Rect;->bottom:I

    .line 140
    .line 141
    int-to-float v7, v7

    .line 142
    sub-float/2addr v3, v7

    .line 143
    iget-object v7, p0, Lcom/ninja/engine/l9;->OooOoO:Lcom/ninja/engine/l9$OooO0oO;

    .line 144
    .line 145
    iget v8, p0, Lcom/ninja/engine/l9;->Oooo:F

    .line 146
    .line 147
    const/4 v9, 0x1

    .line 148
    invoke-virtual {v7, v8, v9}, Lcom/ninja/engine/l9$OooO0oO;->OooO0O0(FZ)F

    .line 149
    .line 150
    .line 151
    move-result v7

    .line 152
    iget-object v8, p0, Lcom/ninja/engine/l9;->OooOoO:Lcom/ninja/engine/l9$OooO0oO;

    .line 153
    .line 154
    iget v9, p0, Lcom/ninja/engine/l9;->Oooo:F

    .line 155
    .line 156
    invoke-virtual {v8, v9, v0}, Lcom/ninja/engine/l9$OooO0oO;->OooO0O0(FZ)F

    .line 157
    .line 158
    .line 159
    move-result v8

    .line 160
    iget-boolean v9, p0, Lcom/ninja/engine/l9;->OoooOo0:Z

    .line 161
    .line 162
    if-eqz v9, :cond_7

    .line 163
    .line 164
    iget v9, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 165
    .line 166
    if-ne v9, v1, :cond_5

    .line 167
    .line 168
    :goto_6
    invoke-virtual {p0, v7}, Lcom/ninja/engine/l9;->OooOOOO(F)V

    .line 169
    .line 170
    .line 171
    goto :goto_9

    .line 172
    :cond_5
    iget v7, p0, Lcom/ninja/engine/l9;->Oooo0oO:I

    .line 173
    .line 174
    if-ne v7, v1, :cond_6

    .line 175
    .line 176
    :goto_7
    invoke-virtual {p0, v8}, Lcom/ninja/engine/l9;->OooOOo(F)V

    .line 177
    .line 178
    .line 179
    goto :goto_9

    .line 180
    :cond_6
    :goto_8
    invoke-virtual {p0}, Lcom/ninja/engine/l9;->OooOOOo()V

    .line 181
    .line 182
    .line 183
    goto :goto_9

    .line 184
    :cond_7
    iget v9, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 185
    .line 186
    if-eq v1, v9, :cond_8

    .line 187
    .line 188
    add-int/lit8 v10, v9, 0x1

    .line 189
    .line 190
    if-eq v1, v10, :cond_8

    .line 191
    .line 192
    goto :goto_8

    .line 193
    :cond_8
    add-int/lit8 v10, v9, 0x1

    .line 194
    .line 195
    if-ne v1, v10, :cond_9

    .line 196
    .line 197
    goto :goto_6

    .line 198
    :cond_9
    if-ne v1, v9, :cond_a

    .line 199
    .line 200
    goto :goto_7

    .line 201
    :cond_a
    :goto_9
    iget-object v7, p0, Lcom/ninja/engine/l9;->Oooo0OO:Lcom/ninja/engine/l9$OooOO0;

    .line 202
    .line 203
    sget-object v8, Lcom/ninja/engine/l9$OooOO0;->OooOo00:Lcom/ninja/engine/l9$OooOO0;

    .line 204
    .line 205
    if-ne v7, v8, :cond_b

    .line 206
    .line 207
    iget v7, p0, Lcom/ninja/engine/l9;->Oooo0o0:F

    .line 208
    .line 209
    goto :goto_a

    .line 210
    :cond_b
    const/4 v7, 0x0

    .line 211
    :goto_a
    add-float/2addr v3, v7

    .line 212
    iget-object v7, p0, Lcom/ninja/engine/l9;->OooOo0o:Landroid/graphics/Paint;

    .line 213
    .line 214
    invoke-virtual {p1, v2, v6, v3, v7}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 215
    .line 216
    .line 217
    add-int/lit8 v1, v1, 0x1

    .line 218
    .line 219
    goto/16 :goto_5

    .line 220
    .line 221
    :cond_c
    return-void
.end method

.method public onMeasure(II)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "DrawAllocation"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    int-to-float p1, p1

    .line 9
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    int-to-float p2, p2

    .line 14
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOOoo:Landroid/graphics/RectF;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1, v1, p1, p2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOoo0:[Ljava/lang/String;

    .line 21
    .line 22
    array-length v2, v0

    .line 23
    if-eqz v2, :cond_5

    .line 24
    .line 25
    cmpl-float v2, p1, v1

    .line 26
    .line 27
    if-eqz v2, :cond_5

    .line 28
    .line 29
    cmpl-float v2, p2, v1

    .line 30
    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    array-length v0, v0

    .line 35
    int-to-float v0, v0

    .line 36
    div-float/2addr p1, v0

    .line 37
    iput p1, p0, Lcom/ninja/engine/l9;->Oooo00o:F

    .line 38
    .line 39
    iget p1, p0, Lcom/ninja/engine/l9;->Oooo0:F

    .line 40
    .line 41
    float-to-int p1, p1

    .line 42
    if-nez p1, :cond_1

    .line 43
    .line 44
    iget p1, p0, Lcom/ninja/engine/l9;->Oooo0o0:F

    .line 45
    .line 46
    sub-float/2addr p2, p1

    .line 47
    const p1, 0x3eb33333    # 0.35f

    .line 48
    .line 49
    .line 50
    mul-float p2, p2, p1

    .line 51
    .line 52
    invoke-virtual {p0, p2}, Lcom/ninja/engine/l9;->setTitleSize(F)V

    .line 53
    .line 54
    .line 55
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_2

    .line 60
    .line 61
    iget-boolean p1, p0, Lcom/ninja/engine/l9;->OoooOO0:Z

    .line 62
    .line 63
    if-nez p1, :cond_5

    .line 64
    .line 65
    :cond_2
    const/4 p1, 0x1

    .line 66
    iput-boolean p1, p0, Lcom/ninja/engine/l9;->OoooOo0:Z

    .line 67
    .line 68
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    new-instance p1, Ljava/util/Random;

    .line 75
    .line 76
    invoke-direct {p1}, Ljava/util/Random;-><init>()V

    .line 77
    .line 78
    .line 79
    iget-object p2, p0, Lcom/ninja/engine/l9;->OooOoo0:[Ljava/lang/String;

    .line 80
    .line 81
    array-length p2, p2

    .line 82
    invoke-virtual {p1, p2}, Ljava/util/Random;->nextInt(I)I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    iput p1, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 87
    .line 88
    :cond_3
    iget p1, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 89
    .line 90
    int-to-float p1, p1

    .line 91
    iget p2, p0, Lcom/ninja/engine/l9;->Oooo00o:F

    .line 92
    .line 93
    mul-float p1, p1, p2

    .line 94
    .line 95
    iget-object v0, p0, Lcom/ninja/engine/l9;->Oooo0O0:Lcom/ninja/engine/l9$OooOO0O;

    .line 96
    .line 97
    sget-object v2, Lcom/ninja/engine/l9$OooOO0O;->OooOo00:Lcom/ninja/engine/l9$OooOO0O;

    .line 98
    .line 99
    if-ne v0, v2, :cond_4

    .line 100
    .line 101
    const/high16 v0, 0x3f000000    # 0.5f

    .line 102
    .line 103
    mul-float v1, p2, v0

    .line 104
    .line 105
    :cond_4
    add-float/2addr p1, v1

    .line 106
    iput p1, p0, Lcom/ninja/engine/l9;->OoooO00:F

    .line 107
    .line 108
    iput p1, p0, Lcom/ninja/engine/l9;->OoooO0:F

    .line 109
    .line 110
    const/high16 p1, 0x3f800000    # 1.0f

    .line 111
    .line 112
    invoke-direct {p0, p1}, Lcom/ninja/engine/l9;->OooOOo0(F)V

    .line 113
    .line 114
    .line 115
    :cond_5
    :goto_0
    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/ninja/engine/l9$OooO;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/AbsSavedState;->getSuperState()Landroid/os/Parcelable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Lcom/ninja/engine/l9$OooO;->OooO00o(Lcom/ninja/engine/l9$OooO;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/ninja/engine/l9$OooO;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Lcom/ninja/engine/l9$OooO;-><init>(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 11
    .line 12
    invoke-static {v1, v0}, Lcom/ninja/engine/l9$OooO;->OooO0O0(Lcom/ninja/engine/l9$OooO;I)I

    .line 13
    .line 14
    .line 15
    return-object v1
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOo:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget v0, p0, Lcom/ninja/engine/l9;->OooOooo:I

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz v0, :cond_6

    .line 22
    .line 23
    if-eq v0, v1, :cond_4

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    if-eq v0, v3, :cond_2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    iget-boolean v0, p0, Lcom/ninja/engine/l9;->OoooOOo:Z

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iget v2, p0, Lcom/ninja/engine/l9;->Oooo00o:F

    .line 40
    .line 41
    div-float/2addr p1, v2

    .line 42
    float-to-int p1, p1

    .line 43
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/NG;->OoooO0O(IZ)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    iget-boolean v0, p0, Lcom/ninja/engine/l9;->OoooOOO:Z

    .line 48
    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_4
    iget-boolean v0, p0, Lcom/ninja/engine/l9;->OoooOOO:Z

    .line 53
    .line 54
    if-eqz v0, :cond_5

    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    iget v0, p0, Lcom/ninja/engine/l9;->Oooo00o:F

    .line 61
    .line 62
    div-float/2addr p1, v0

    .line 63
    float-to-int p1, p1

    .line 64
    invoke-virtual {p0, p1}, Lcom/ninja/engine/l9;->setTabIndex(I)V

    .line 65
    .line 66
    .line 67
    :cond_5
    :goto_0
    iput-boolean v2, p0, Lcom/ninja/engine/l9;->OoooOOo:Z

    .line 68
    .line 69
    iput-boolean v2, p0, Lcom/ninja/engine/l9;->OoooOOO:Z

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_6
    iput-boolean v1, p0, Lcom/ninja/engine/l9;->OoooOOO:Z

    .line 73
    .line 74
    iget-boolean v0, p0, Lcom/ninja/engine/l9;->OoooOO0:Z

    .line 75
    .line 76
    if-nez v0, :cond_7

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    iget v0, p0, Lcom/ninja/engine/l9;->Oooo00o:F

    .line 84
    .line 85
    div-float/2addr p1, v0

    .line 86
    float-to-int p1, p1

    .line 87
    iget v0, p0, Lcom/ninja/engine/l9;->Oooo0oo:I

    .line 88
    .line 89
    if-ne p1, v0, :cond_8

    .line 90
    .line 91
    const/4 v2, 0x1

    .line 92
    :cond_8
    iput-boolean v2, p0, Lcom/ninja/engine/l9;->OoooOOo:Z

    .line 93
    .line 94
    :goto_1
    return v1
.end method

.method public setActiveColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/l9;->OoooOoo:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setAnimationDuration(I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/ninja/engine/l9;->OooOoOO:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOo:Landroid/animation/ValueAnimator;

    .line 4
    .line 5
    int-to-long v1, p1

    .line 6
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/ninja/engine/l9;->OooOO0o()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setCornersRadius(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/l9;->Oooo0o:F

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setInactiveColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/l9;->OoooOoO:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setOnPageChangeListener(Lcom/ninja/engine/NG$OooOO0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/l9;->OooOooO:Lcom/ninja/engine/NG$OooOO0;

    .line 2
    .line 3
    return-void
.end method

.method public setOnTabStripSelectedIndexListener(Lcom/ninja/engine/l9$OooO0o;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/l9;->Oooo000:Lcom/ninja/engine/l9$OooO0o;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/l9;->Oooo00O:Landroid/animation/Animator$AnimatorListener;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    new-instance p1, Lcom/ninja/engine/l9$OooO0Oo;

    .line 8
    .line 9
    invoke-direct {p1, p0}, Lcom/ninja/engine/l9$OooO0Oo;-><init>(Lcom/ninja/engine/l9;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/ninja/engine/l9;->Oooo00O:Landroid/animation/Animator$AnimatorListener;

    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/l9;->OooOo:Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/l9;->Oooo00O:Landroid/animation/Animator$AnimatorListener;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/animation/Animator;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/ninja/engine/l9;->OooOo:Landroid/animation/ValueAnimator;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/ninja/engine/l9;->Oooo00O:Landroid/animation/Animator$AnimatorListener;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public setStripColor(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOo0O:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setStripFactor(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOoO:Lcom/ninja/engine/l9$OooO0oO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/l9$OooO0oO;->OooO0OO(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setStripGravity(Lcom/ninja/engine/l9$OooOO0;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/ninja/engine/l9;->Oooo0OO:Lcom/ninja/engine/l9$OooOO0;

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setStripType(Lcom/ninja/engine/l9$OooOO0O;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/ninja/engine/l9;->Oooo0O0:Lcom/ninja/engine/l9$OooOO0O;

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setStripWeight(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/l9;->Oooo0o0:F

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setTabIndex(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/l9;->OooOOO0(IZ)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public setTitleSize(F)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/ninja/engine/l9;->Oooo0:F

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOo0o:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public varargs setTitles([I)V
    .locals 4

    .line 1
    array-length v0, p1

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    :goto_0
    array-length v2, p1

    if-ge v1, v2, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    aget v3, p1, v1

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v0}, Lcom/ninja/engine/l9;->setTitles([Ljava/lang/String;)V

    return-void
.end method

.method public varargs setTitles([Ljava/lang/String;)V
    .locals 2

    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_0

    aget-object v1, p1, v0

    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v1

    aput-object v1, p1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    iput-object p1, p0, Lcom/ninja/engine/l9;->OooOoo0:[Ljava/lang/String;

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setTypeface(Landroid/graphics/Typeface;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/l9;->Ooooo00:Landroid/graphics/Typeface;

    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOo0o:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    return-void
.end method

.method public setTypeface(Ljava/lang/String;)V
    .locals 2

    .line 2
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    invoke-static {v0, p1}, Landroid/graphics/Typeface;->createFromAsset(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroid/graphics/Typeface;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    sget-object v0, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    move-object p1, v0

    :goto_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/l9;->setTypeface(Landroid/graphics/Typeface;)V

    return-void
.end method

.method public setViewPager(Lcom/ninja/engine/NG;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lcom/ninja/engine/l9;->OoooOO0:Z

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Lcom/ninja/engine/NG;->setOnPageChangeListener(Lcom/ninja/engine/NG$OooOO0;)V

    .line 22
    .line 23
    .line 24
    :cond_2
    invoke-virtual {p1}, Lcom/ninja/engine/NG;->getAdapter()Lcom/ninja/engine/fd;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    iput-boolean v0, p0, Lcom/ninja/engine/l9;->OoooOO0:Z

    .line 32
    .line 33
    iput-object p1, p0, Lcom/ninja/engine/l9;->OooOoo:Lcom/ninja/engine/NG;

    .line 34
    .line 35
    invoke-virtual {p1, p0}, Lcom/ninja/engine/NG;->OooO0OO(Lcom/ninja/engine/NG$OooOO0;)V

    .line 36
    .line 37
    .line 38
    invoke-direct {p0}, Lcom/ninja/engine/l9;->OooOO0o()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->postInvalidate()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string v0, "ViewPager does not provide adapter instance."

    .line 48
    .line 49
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p1
.end method
