.class public Lcom/ninja/engine/view/widgets/EnergyRingsView;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field private angle:F

.field private animator:Landroid/animation/ValueAnimator;

.field private cx:F

.field private cy:F

.field private final density:F

.field private final inner:Landroid/graphics/Paint;

.field private final mInner:Landroid/graphics/Matrix;

.field private final mOuter:Landroid/graphics/Matrix;

.field private final outer:Landroid/graphics/Paint;

.field private periodMs:J

.field private rInner:F

.field private rOuter:F

.field private shInner:Landroid/graphics/SweepGradient;

.field private shOuter:Landroid/graphics/SweepGradient;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->outer:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->inner:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->mOuter:Landroid/graphics/Matrix;

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->mInner:Landroid/graphics/Matrix;

    const-wide/16 v0, 0x3e80

    iput-wide v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->periodMs:J

    invoke-static {p1}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->d(Landroid/content/Context;)F

    move-result v0

    iput v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->density:F

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->init(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->outer:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->inner:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->mOuter:Landroid/graphics/Matrix;

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->mInner:Landroid/graphics/Matrix;

    const-wide/16 v0, 0x3e80

    iput-wide v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->periodMs:J

    invoke-static {p1}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->d(Landroid/content/Context;)F

    move-result v0

    iput v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->density:F

    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->init(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p3, Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-direct {p3, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p3, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->outer:Landroid/graphics/Paint;

    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p3, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->inner:Landroid/graphics/Paint;

    new-instance p3, Landroid/graphics/Matrix;

    invoke-direct {p3}, Landroid/graphics/Matrix;-><init>()V

    iput-object p3, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->mOuter:Landroid/graphics/Matrix;

    new-instance p3, Landroid/graphics/Matrix;

    invoke-direct {p3}, Landroid/graphics/Matrix;-><init>()V

    iput-object p3, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->mInner:Landroid/graphics/Matrix;

    const-wide/16 v0, 0x3e80

    iput-wide v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->periodMs:J

    invoke-static {p1}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->d(Landroid/content/Context;)F

    move-result p3

    iput p3, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->density:F

    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->init(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/view/widgets/EnergyRingsView;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->lambda$start$0(Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method private static d(Landroid/content/Context;)F
    .locals 0

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    return p0
.end method

.method private dp(F)F
    .locals 1

    iget v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->density:F

    mul-float p1, p1, v0

    return p1
.end method

.method private init(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->outer:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->outer:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->outer:Landroid/graphics/Paint;

    const/high16 v3, 0x40200000    # 2.5f

    invoke-direct {p0, v3}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->dp(F)F

    move-result v4

    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->inner:Landroid/graphics/Paint;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->inner:Landroid/graphics/Paint;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->inner:Landroid/graphics/Paint;

    invoke-direct {p0, v3}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->dp(F)F

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    if-eqz p2, :cond_0

    sget-object v0, Lcom/ninja/engine/Yi$OooOO0o;->OooO00o:[I

    const/4 v1, 0x0

    invoke-virtual {p1, p2, v0, v1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/ninja/engine/Yi$OooOO0o;->OooO0O0:I

    iget-wide v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->periodMs:J

    long-to-int v1, v0

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    int-to-long v0, p2

    iput-wide v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->periodMs:J

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_0
    return-void
.end method

.method private synthetic lambda$start$0(Landroid/animation/ValueAnimator;)V
    .locals 0

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iput p1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->angle:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method private start()V
    .locals 3

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->animator:Landroid/animation/ValueAnimator;

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->animator:Landroid/animation/ValueAnimator;

    iget-wide v1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->periodMs:J

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->animator:Landroid/animation/ValueAnimator;

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->animator:Landroid/animation/ValueAnimator;

    new-instance v1, Landroid/view/animation/LinearInterpolator;

    invoke-direct {v1}, Landroid/view/animation/LinearInterpolator;-><init>()V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->animator:Landroid/animation/ValueAnimator;

    new-instance v1, Lcom/ninja/engine/oOo00O;

    invoke-direct {v1, p0}, Lcom/ninja/engine/oOo00O;-><init>(Lcom/ninja/engine/view/widgets/EnergyRingsView;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->animator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    :cond_1
    :goto_0
    return-void

    :array_0
    .array-data 4
        0x0
        0x43b40000    # 360.0f
    .end array-data
.end method

.method private stop()V
    .locals 1

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->animator:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->animator:Landroid/animation/ValueAnimator;

    :cond_0
    return-void
.end method


# virtual methods
.method public onAttachedToWindow()V
    .locals 0

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    invoke-direct {p0}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->start()V

    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 0

    invoke-direct {p0}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->stop()V

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 4

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->shOuter:Landroid/graphics/SweepGradient;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->mOuter:Landroid/graphics/Matrix;

    iget v1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->angle:F

    iget v2, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cx:F

    iget v3, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cy:F

    invoke-virtual {v0, v1, v2, v3}, Landroid/graphics/Matrix;->setRotate(FFF)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->shOuter:Landroid/graphics/SweepGradient;

    iget-object v1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->mOuter:Landroid/graphics/Matrix;

    invoke-virtual {v0, v1}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->outer:Landroid/graphics/Paint;

    iget-object v1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->shOuter:Landroid/graphics/SweepGradient;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    iget v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cx:F

    iget v1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cy:F

    iget v2, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->rOuter:F

    iget-object v3, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->outer:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->mInner:Landroid/graphics/Matrix;

    iget v1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->angle:F

    neg-float v1, v1

    const v2, 0x3faccccd    # 1.35f

    mul-float v1, v1, v2

    iget v2, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cx:F

    iget v3, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cy:F

    invoke-virtual {v0, v1, v2, v3}, Landroid/graphics/Matrix;->setRotate(FFF)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->shInner:Landroid/graphics/SweepGradient;

    iget-object v1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->mInner:Landroid/graphics/Matrix;

    invoke-virtual {v0, v1}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->inner:Landroid/graphics/Paint;

    iget-object v1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->shInner:Landroid/graphics/SweepGradient;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    iget v0, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cx:F

    iget v1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cy:F

    iget v2, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->rInner:F

    iget-object v3, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->inner:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 2

    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    int-to-float p1, p1

    const/high16 p3, 0x40000000    # 2.0f

    div-float/2addr p1, p3

    iput p1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cx:F

    int-to-float p2, p2

    div-float/2addr p2, p3

    iput p2, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cy:F

    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    move-result p1

    const/high16 p2, 0x40400000    # 3.0f

    invoke-direct {p0, p2}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->dp(F)F

    move-result p2

    sub-float/2addr p1, p2

    iput p1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->rOuter:F

    const/high16 p2, 0x41300000    # 11.0f

    invoke-direct {p0, p2}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->dp(F)F

    move-result p2

    sub-float/2addr p1, p2

    iput p1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->rInner:F

    new-instance p1, Landroid/graphics/SweepGradient;

    iget p2, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cx:F

    iget p3, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cy:F

    const p4, -0x33cc1e01    # -4.7155196E7f

    const v0, 0x668a5cff

    const v1, 0x33e1ff

    filled-new-array {v1, p4, v1, v0, v1}, [I

    move-result-object p4

    const/4 v0, 0x5

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-direct {p1, p2, p3, p4, v0}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->shOuter:Landroid/graphics/SweepGradient;

    iget-object p2, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->outer:Landroid/graphics/Paint;

    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    new-instance p1, Landroid/graphics/SweepGradient;

    iget p2, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cx:F

    iget p3, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->cy:F

    const p4, -0x4c75a301

    const v0, -0x7fcc1e01

    const v1, 0x8a5cff

    filled-new-array {v1, p4, v0, v1}, [I

    move-result-object p4

    const/4 v0, 0x4

    new-array v0, v0, [F

    fill-array-data v0, :array_1

    invoke-direct {p1, p2, p3, p4, v0}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->shInner:Landroid/graphics/SweepGradient;

    iget-object p2, p0, Lcom/ninja/engine/view/widgets/EnergyRingsView;->inner:Landroid/graphics/Paint;

    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    return-void

    :array_0
    .array-data 4
        0x0
        0x3e23d70a    # 0.16f
        0x3ecccccd    # 0.4f
        0x3f3851ec    # 0.72f
        0x3f800000    # 1.0f
    .end array-data

    :array_1
    .array-data 4
        0x0
        0x3eae147b    # 0.34f
        0x3f19999a    # 0.6f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    invoke-super {p0, p1, p2}, Landroid/view/View;->onVisibilityChanged(Landroid/view/View;I)V

    if-nez p2, :cond_0

    invoke-direct {p0}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->start()V

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Lcom/ninja/engine/view/widgets/EnergyRingsView;->stop()V

    :goto_0
    return-void
.end method
