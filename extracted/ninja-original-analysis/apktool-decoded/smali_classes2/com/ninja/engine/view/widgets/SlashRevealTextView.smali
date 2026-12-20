.class public Lcom/ninja/engine/view/widgets/SlashRevealTextView;
.super Lcom/ninja/engine/o00oO000;
.source "SourceFile"


# static fields
.field private static final AUTO_START_DELAY:J = 0x334L

.field private static final BLADE_ANGLES:[F

.field private static final CHAR_MS:J = 0x26cL

.field private static final GLINT_COLOR:I = -0x75a301

.field private static final SLIDE_DP:F = 9.0f

.field private static final STAGGER_MS:J = 0x12cL


# instance fields
.field private animator:Landroid/animation/ValueAnimator;

.field private autoStartDelayMs:J

.field private final density:F

.field private elapsedMs:F

.field private final glint:Landroid/graphics/Paint;

.field private final glyphPaint:Landroid/text/TextPaint;

.field private final reveal:Landroid/view/animation/Interpolator;

.field private staggerMs:J

.field private started:Z

.field private totalMs:J

.field private uniformAngleDeg:F

.field private useUniformAngle:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x6

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    sput-object v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->BLADE_ANGLES:[F

    return-void

    nop

    :array_0
    .array-data 4
        0x41c80000    # 25.0f
        -0x3dcc0000    # -45.0f
        0x41700000    # 15.0f
        -0x3d900000    # -60.0f
        0x42200000    # 40.0f
        -0x3e100000    # -30.0f
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/view/widgets/SlashRevealTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/view/widgets/SlashRevealTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 4

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/o00oO000;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance v0, Landroid/text/TextPaint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/text/TextPaint;-><init>(I)V

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glyphPaint:Landroid/text/TextPaint;

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glint:Landroid/graphics/Paint;

    new-instance v2, Landroid/view/animation/DecelerateInterpolator;

    const v3, 0x3fcccccd    # 1.6f

    invoke-direct {v2, v3}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    iput-object v2, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->reveal:Landroid/view/animation/Interpolator;

    const-wide/16 v2, 0x334

    iput-wide v2, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->autoStartDelayMs:J

    const-wide/16 v2, 0x12c

    iput-wide v2, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->staggerMs:J

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    iput v2, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->density:F

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    sget-object v2, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    if-eqz p2, :cond_1

    sget-object v0, Lcom/ninja/engine/Yi$OooOO0o;->OooO0OO:[I

    const/4 v2, 0x0

    invoke-virtual {p1, p2, v0, p3, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/ninja/engine/Yi$OooOO0o;->OooO0o0:I

    const/16 p3, 0x334

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    int-to-long p2, p2

    iput-wide p2, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->autoStartDelayMs:J

    sget p2, Lcom/ninja/engine/Yi$OooOO0o;->OooO0Oo:I

    const/16 p3, 0x12c

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    int-to-long p2, p2

    iput-wide p2, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->staggerMs:J

    sget p2, Lcom/ninja/engine/Yi$OooOO0o;->OooO0o:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_0

    iput-boolean v1, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->useUniformAngle:Z

    sget p2, Lcom/ninja/engine/Yi$OooOO0o;->OooO0o:I

    const/4 p3, 0x0

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->uniformAngleDeg:F

    :cond_0
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_1
    return-void
.end method

.method public static synthetic OooO0oo(Lcom/ninja/engine/view/widgets/SlashRevealTextView;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->lambda$startCut$0(Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method private charProgress(I)F
    .locals 5

    iget v0, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->elapsedMs:F

    int-to-long v1, p1

    iget-wide v3, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->staggerMs:J

    mul-long v1, v1, v3

    long-to-float p1, v1

    sub-float/2addr v0, p1

    const/4 p1, 0x0

    cmpg-float v1, v0, p1

    if-gtz v1, :cond_0

    return p1

    :cond_0
    const/high16 p1, 0x441b0000    # 620.0f

    cmpl-float v1, v0, p1

    if-ltz v1, :cond_1

    const/high16 p1, 0x3f800000    # 1.0f

    return p1

    :cond_1
    div-float/2addr v0, p1

    return v0
.end method

.method private dp(F)F
    .locals 1

    iget v0, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->density:F

    mul-float p1, p1, v0

    return p1
.end method

.method private synthetic lambda$startCut$0(Landroid/animation/ValueAnimator;)V
    .locals 2

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    move-result p1

    iget-wide v0, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->totalMs:J

    long-to-float v0, v0

    mul-float p1, p1, v0

    iput p1, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->elapsedMs:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method


# virtual methods
.method public onDetachedFromWindow()V
    .locals 1

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->animator:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_0
    invoke-super {p0}, Lcom/ninja/engine/o00oO000;->onDetachedFromWindow()V

    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 28

    move-object/from16 v0, p0

    move-object/from16 v8, p1

    iget-boolean v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->started:Z

    if-nez v1, :cond_0

    return-void

    :cond_0
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/o00oO000;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v9

    if-nez v9, :cond_1

    return-void

    :cond_1
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v10

    iget-object v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glyphPaint:Landroid/text/TextPaint;

    invoke-virtual/range {p0 .. p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/text/TextPaint;->set(Landroid/text/TextPaint;)V

    iget-object v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glyphPaint:Landroid/text/TextPaint;

    const/4 v11, 0x0

    invoke-virtual {v1, v11}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    invoke-virtual/range {p0 .. p0}, Landroid/widget/TextView;->getCurrentTextColor()I

    move-result v12

    invoke-virtual/range {p0 .. p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v1

    invoke-virtual {v1}, Landroid/graphics/Paint;->getLetterSpacing()F

    move-result v1

    invoke-virtual/range {p0 .. p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v2

    invoke-virtual {v2}, Landroid/graphics/Paint;->getTextSize()F

    move-result v2

    mul-float v13, v1, v2

    add-int/lit8 v1, v9, -0x1

    int-to-float v1, v1

    mul-float v1, v1, v13

    new-array v14, v9, [F

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v9, :cond_2

    iget-object v4, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glyphPaint:Landroid/text/TextPaint;

    add-int/lit8 v5, v3, 0x1

    invoke-virtual {v4, v10, v3, v5}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;II)F

    move-result v4

    aput v4, v14, v3

    add-float/2addr v1, v4

    move v3, v5

    goto :goto_0

    :cond_2
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    move-result v3

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v4

    sub-int/2addr v3, v4

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingRight()I

    move-result v4

    sub-int/2addr v3, v4

    int-to-float v3, v3

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v4

    int-to-float v4, v4

    sub-float/2addr v3, v1

    const/high16 v15, 0x40000000    # 2.0f

    div-float/2addr v3, v15

    add-float/2addr v4, v3

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v1, v1

    div-float v7, v1, v15

    iget-object v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glyphPaint:Landroid/text/TextPaint;

    invoke-virtual {v1}, Landroid/graphics/Paint;->getFontMetrics()Landroid/graphics/Paint$FontMetrics;

    move-result-object v1

    iget v3, v1, Landroid/graphics/Paint$FontMetrics;->ascent:F

    iget v1, v1, Landroid/graphics/Paint$FontMetrics;->descent:F

    add-float v5, v3, v1

    div-float/2addr v5, v15

    sub-float v16, v7, v5

    sub-float/2addr v1, v3

    div-float/2addr v1, v15

    const v3, 0x3f8ccccd    # 1.1f

    mul-float v6, v1, v3

    const/high16 v1, 0x41100000    # 9.0f

    invoke-direct {v0, v1}, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->dp(F)F

    move-result v17

    move/from16 v18, v4

    const/4 v5, 0x0

    :goto_1
    if-ge v5, v9, :cond_6

    aget v19, v14, v5

    invoke-direct {v0, v5}, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->charProgress(I)F

    move-result v4

    cmpg-float v1, v4, v11

    if-gtz v1, :cond_3

    add-float v19, v19, v13

    add-float v18, v18, v19

    move/from16 v26, v9

    move-object/from16 v27, v10

    move/from16 v25, v12

    move/from16 v22, v13

    move-object/from16 v23, v14

    const/high16 v11, 0x40000000    # 2.0f

    move v10, v5

    move v13, v6

    move v14, v7

    goto/16 :goto_5

    :cond_3
    iget-boolean v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->useUniformAngle:Z

    if-eqz v1, :cond_4

    iget v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->uniformAngleDeg:F

    :goto_2
    move v3, v1

    goto :goto_3

    :cond_4
    sget-object v1, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->BLADE_ANGLES:[F

    array-length v2, v1

    rem-int v2, v5, v2

    aget v1, v1, v2

    goto :goto_2

    :goto_3
    iget-object v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->reveal:Landroid/view/animation/Interpolator;

    invoke-interface {v1, v4}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    move-result v1

    const v2, 0x3fcccccd    # 1.6f

    mul-float v2, v2, v4

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-static {v11, v2}, Ljava/lang/Math;->min(FF)F

    move-result v2

    div-float v20, v19, v15

    add-float v11, v18, v20

    move/from16 v22, v13

    move-object/from16 v23, v14

    float-to-double v13, v3

    invoke-static {v13, v14}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v24

    invoke-static/range {v24 .. v25}, Ljava/lang/Math;->sin(D)D

    move-result-wide v24

    move/from16 v26, v9

    move-object/from16 v27, v10

    invoke-static/range {v24 .. v25}, Ljava/lang/Math;->abs(D)D

    move-result-wide v9

    double-to-float v9, v9

    mul-float v9, v9, v6

    add-float v20, v20, v9

    invoke-direct {v0, v15}, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->dp(F)F

    move-result v9

    add-float v9, v20, v9

    neg-float v10, v9

    mul-float v9, v9, v15

    mul-float v9, v9, v1

    add-float/2addr v9, v10

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getHeight()I

    move-result v10

    int-to-float v10, v10

    add-float v10, v19, v10

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    move-result v15

    invoke-virtual {v8, v11, v7}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-virtual {v8, v3}, Landroid/graphics/Canvas;->rotate(F)V

    move/from16 v24, v4

    neg-float v4, v10

    invoke-virtual {v8, v4, v4, v9, v10}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    neg-float v4, v3

    invoke-virtual {v8, v4}, Landroid/graphics/Canvas;->rotate(F)V

    neg-float v4, v11

    neg-float v10, v7

    invoke-virtual {v8, v4, v10}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v4, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glyphPaint:Landroid/text/TextPaint;

    invoke-virtual {v4, v12}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v4, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glyphPaint:Landroid/text/TextPaint;

    const/high16 v10, 0x437f0000    # 255.0f

    mul-float v2, v2, v10

    float-to-int v2, v2

    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    const/high16 v2, 0x3f800000    # 1.0f

    sub-float v1, v2, v1

    mul-float v1, v1, v17

    invoke-static {v13, v14}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v13

    double-to-float v2, v13

    neg-float v1, v1

    float-to-double v13, v2

    move v4, v3

    invoke-static {v13, v14}, Ljava/lang/Math;->cos(D)D

    move-result-wide v2

    double-to-float v2, v2

    mul-float v2, v2, v1

    invoke-static {v13, v14}, Ljava/lang/Math;->sin(D)D

    move-result-wide v13

    double-to-float v3, v13

    mul-float v1, v1, v3

    add-int/lit8 v10, v5, 0x1

    add-float v13, v18, v2

    add-float v14, v16, v1

    iget-object v3, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glyphPaint:Landroid/text/TextPaint;

    move-object/from16 v1, p1

    move-object/from16 v2, v27

    move-object/from16 v21, v3

    move v3, v5

    move/from16 v25, v12

    move/from16 v12, v24

    move/from16 v24, v9

    move v9, v4

    move v4, v10

    move v10, v5

    move v5, v13

    move v13, v6

    move v6, v14

    move v14, v7

    move-object/from16 v7, v21

    invoke-virtual/range {v1 .. v7}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;IIFFLandroid/graphics/Paint;)V

    invoke-virtual {v8, v15}, Landroid/graphics/Canvas;->restoreToCount(I)V

    const v1, 0x3ca3d70a    # 0.02f

    cmpl-float v1, v12, v1

    if-lez v1, :cond_5

    const v1, 0x3f7ae148    # 0.98f

    cmpg-float v1, v12, v1

    if-gez v1, :cond_5

    const-wide v1, 0x400921fb54442d18L    # Math.PI

    float-to-double v3, v12

    mul-double v3, v3, v1

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v1

    double-to-float v7, v1

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    move-result v12

    invoke-virtual {v8, v11, v14}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-virtual {v8, v9}, Landroid/graphics/Canvas;->rotate(F)V

    iget-object v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glint:Landroid/graphics/Paint;

    const v2, -0x75a301

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glint:Landroid/graphics/Paint;

    const/high16 v2, 0x40c00000    # 6.0f

    invoke-direct {v0, v2}, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->dp(F)F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glint:Landroid/graphics/Paint;

    const/high16 v2, 0x42b40000    # 90.0f

    mul-float v2, v2, v7

    float-to-int v2, v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    neg-float v9, v13

    iget-object v6, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glint:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    move/from16 v2, v24

    move v3, v9

    move/from16 v4, v24

    move v5, v13

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    iget-object v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glint:Landroid/graphics/Paint;

    const/4 v2, -0x1

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glint:Landroid/graphics/Paint;

    const/high16 v11, 0x40000000    # 2.0f

    invoke-direct {v0, v11}, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->dp(F)F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v1, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glint:Landroid/graphics/Paint;

    const/high16 v2, 0x43660000    # 230.0f

    mul-float v7, v7, v2

    float-to-int v2, v7

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    iget-object v6, v0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->glint:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    move/from16 v2, v24

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    invoke-virtual {v8, v12}, Landroid/graphics/Canvas;->restoreToCount(I)V

    goto :goto_4

    :cond_5
    const/high16 v11, 0x40000000    # 2.0f

    :goto_4
    add-float v19, v19, v22

    add-float v18, v18, v19

    :goto_5
    add-int/lit8 v5, v10, 0x1

    move v6, v13

    move v7, v14

    move/from16 v13, v22

    move-object/from16 v14, v23

    move/from16 v12, v25

    move/from16 v9, v26

    move-object/from16 v10, v27

    const/4 v11, 0x0

    const/high16 v15, 0x40000000    # 2.0f

    goto/16 :goto_1

    :cond_6
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/TextView;->onSizeChanged(IIII)V

    iget-boolean p1, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->started:Z

    if-nez p1, :cond_0

    new-instance p1, Lcom/ninja/engine/Gt;

    invoke-direct {p1, p0}, Lcom/ninja/engine/Gt;-><init>(Lcom/ninja/engine/view/widgets/SlashRevealTextView;)V

    iget-wide p2, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->autoStartDelayMs:J

    invoke-virtual {p0, p1, p2, p3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    return-void
.end method

.method public startCut()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->started:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/widget/TextView;->length()I

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->started:Z

    sub-int/2addr v0, v1

    int-to-long v0, v0

    iget-wide v2, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->staggerMs:J

    mul-long v0, v0, v2

    const-wide/16 v2, 0x26c

    add-long/2addr v0, v2

    iput-wide v0, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->totalMs:J

    const/4 v0, 0x2

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->animator:Landroid/animation/ValueAnimator;

    iget-wide v1, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->totalMs:J

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->animator:Landroid/animation/ValueAnimator;

    new-instance v1, Lcom/ninja/engine/Ft;

    invoke-direct {v1, p0}, Lcom/ninja/engine/Ft;-><init>(Lcom/ninja/engine/view/widgets/SlashRevealTextView;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->animator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    return-void

    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public startCut(J)V
    .locals 1

    .line 2
    new-instance v0, Lcom/ninja/engine/Gt;

    invoke-direct {v0, p0}, Lcom/ninja/engine/Gt;-><init>(Lcom/ninja/engine/view/widgets/SlashRevealTextView;)V

    invoke-virtual {p0, v0, p1, p2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
