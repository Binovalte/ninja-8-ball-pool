.class public Lcom/ninja/engine/Tq$OooO0OO;
.super Lcom/ninja/engine/Tq$OooOO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Tq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

.field public final OooO0Oo:Lcom/ninja/engine/Tq$OooO0oO;

.field public final OooO0o:F

.field public final OooO0o0:F


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Tq$OooO0oO;Lcom/ninja/engine/Tq$OooO0oO;FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Tq$OooOO0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0Oo:Lcom/ninja/engine/Tq$OooO0oO;

    .line 7
    .line 8
    iput p3, p0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0o0:F

    .line 9
    .line 10
    iput p4, p0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0o:F

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/graphics/Matrix;Lcom/ninja/engine/Fq;ILandroid/graphics/Canvas;)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v10, p2

    move/from16 v11, p3

    move-object/from16 v12, p4

    .line 1
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/Tq$OooO0OO;->OooO0o0()F

    move-result v8

    const/4 v13, 0x0

    cmpl-float v2, v8, v13

    if-lez v2, :cond_0

    return-void

    :cond_0
    iget-object v2, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    invoke-static {v2}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0O0(Lcom/ninja/engine/Tq$OooO0oO;)F

    move-result v2

    iget v3, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0o0:F

    sub-float/2addr v2, v3

    float-to-double v2, v2

    iget-object v4, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    invoke-static {v4}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0Oo(Lcom/ninja/engine/Tq$OooO0oO;)F

    move-result v4

    iget v5, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0o:F

    sub-float/2addr v4, v5

    float-to-double v4, v4

    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide v2

    iget-object v4, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0Oo:Lcom/ninja/engine/Tq$OooO0oO;

    invoke-static {v4}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0O0(Lcom/ninja/engine/Tq$OooO0oO;)F

    move-result v4

    iget-object v5, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    invoke-static {v5}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0O0(Lcom/ninja/engine/Tq$OooO0oO;)F

    move-result v5

    sub-float/2addr v4, v5

    float-to-double v4, v4

    iget-object v6, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0Oo:Lcom/ninja/engine/Tq$OooO0oO;

    invoke-static {v6}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0Oo(Lcom/ninja/engine/Tq$OooO0oO;)F

    move-result v6

    iget-object v7, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    invoke-static {v7}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0Oo(Lcom/ninja/engine/Tq$OooO0oO;)F

    move-result v7

    sub-float/2addr v6, v7

    float-to-double v6, v6

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide v14

    int-to-double v4, v11

    invoke-static {v2, v3, v14, v15}, Ljava/lang/Math;->min(DD)D

    move-result-wide v6

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->min(DD)D

    move-result-wide v4

    double-to-float v4, v4

    float-to-double v5, v4

    neg-float v7, v8

    const/high16 v9, 0x40000000    # 2.0f

    div-float/2addr v7, v9

    float-to-double v9, v7

    invoke-static {v9, v10}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Math;->tan(D)D

    move-result-wide v9

    mul-double v9, v9, v5

    cmpl-double v7, v2, v9

    if-lez v7, :cond_1

    new-instance v7, Landroid/graphics/RectF;

    sub-double/2addr v2, v9

    double-to-float v2, v2

    invoke-direct {v7, v13, v13, v2, v13}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object v2, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    invoke-virtual {v2, v1}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    iget-object v2, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    iget v3, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0o0:F

    iget v13, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0o:F

    invoke-virtual {v2, v3, v13}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    iget-object v2, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/Tq$OooO0OO;->OooO0Oo()F

    move-result v3

    invoke-virtual {v2, v3}, Landroid/graphics/Matrix;->preRotate(F)Z

    iget-object v2, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    move-object/from16 v13, p2

    invoke-virtual {v13, v12, v2, v7, v11}, Lcom/ninja/engine/Fq;->OooO0O0(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Landroid/graphics/RectF;I)V

    goto :goto_0

    :cond_1
    move-object/from16 v13, p2

    :goto_0
    new-instance v7, Landroid/graphics/RectF;

    const/high16 v2, 0x40000000    # 2.0f

    mul-float v2, v2, v4

    const/4 v3, 0x0

    invoke-direct {v7, v3, v3, v2, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object v3, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    invoke-virtual {v3, v1}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    iget-object v3, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    iget-object v11, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    invoke-static {v11}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0O0(Lcom/ninja/engine/Tq$OooO0oO;)F

    move-result v11

    iget-object v12, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    invoke-static {v12}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0Oo(Lcom/ninja/engine/Tq$OooO0oO;)F

    move-result v12

    invoke-virtual {v3, v11, v12}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    iget-object v3, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/Tq$OooO0OO;->OooO0Oo()F

    move-result v11

    invoke-virtual {v3, v11}, Landroid/graphics/Matrix;->preRotate(F)Z

    iget-object v3, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    neg-double v11, v9

    sub-double/2addr v11, v5

    double-to-float v11, v11

    const/high16 v12, -0x40000000    # -2.0f

    mul-float v12, v12, v4

    invoke-virtual {v3, v11, v12}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    iget-object v11, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    float-to-int v12, v4

    add-double/2addr v5, v9

    double-to-float v3, v5

    const/4 v4, 0x2

    new-array v6, v4, [F

    const/4 v4, 0x0

    aput v3, v6, v4

    const/4 v3, 0x1

    aput v2, v6, v3

    const/high16 v16, 0x43e10000    # 450.0f

    move-object/from16 v2, p2

    move-object/from16 v3, p4

    move-object v4, v11

    move-object v5, v7

    move-object v11, v6

    move v6, v12

    move/from16 v7, v16

    move-wide v12, v9

    move-object v9, v11

    invoke-virtual/range {v2 .. v9}, Lcom/ninja/engine/Fq;->OooO0OO(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Landroid/graphics/RectF;IFF[F)V

    cmpl-double v2, v14, v12

    if-lez v2, :cond_2

    new-instance v2, Landroid/graphics/RectF;

    sub-double/2addr v14, v12

    double-to-float v3, v14

    const/4 v4, 0x0

    invoke-direct {v2, v4, v4, v3, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object v3, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    invoke-virtual {v3, v1}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    iget-object v1, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    iget-object v3, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    invoke-static {v3}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0O0(Lcom/ninja/engine/Tq$OooO0oO;)F

    move-result v3

    iget-object v4, v0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    invoke-static {v4}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0Oo(Lcom/ninja/engine/Tq$OooO0oO;)F

    move-result v4

    invoke-virtual {v1, v3, v4}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    iget-object v1, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO()F

    move-result v3

    invoke-virtual {v1, v3}, Landroid/graphics/Matrix;->preRotate(F)Z

    iget-object v1, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    double-to-float v3, v12

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v4}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    iget-object v1, v0, Lcom/ninja/engine/Tq$OooOO0;->OooO00o:Landroid/graphics/Matrix;

    move-object/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    invoke-virtual {v3, v5, v1, v2, v4}, Lcom/ninja/engine/Fq;->OooO0O0(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Landroid/graphics/RectF;I)V

    :cond_2
    return-void
.end method

.method public OooO0OO()F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0Oo:Lcom/ninja/engine/Tq$OooO0oO;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0Oo(Lcom/ninja/engine/Tq$OooO0oO;)F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0Oo(Lcom/ninja/engine/Tq$OooO0oO;)F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sub-float/2addr v0, v1

    .line 14
    iget-object v1, p0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0Oo:Lcom/ninja/engine/Tq$OooO0oO;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0O0(Lcom/ninja/engine/Tq$OooO0oO;)F

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget-object v2, p0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    .line 21
    .line 22
    invoke-static {v2}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0O0(Lcom/ninja/engine/Tq$OooO0oO;)F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    sub-float/2addr v1, v2

    .line 27
    div-float/2addr v0, v1

    .line 28
    float-to-double v0, v0

    .line 29
    invoke-static {v0, v1}, Ljava/lang/Math;->atan(D)D

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    invoke-static {v0, v1}, Ljava/lang/Math;->toDegrees(D)D

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    double-to-float v0, v0

    .line 38
    return v0
.end method

.method public OooO0Oo()F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0Oo(Lcom/ninja/engine/Tq$OooO0oO;)F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0o:F

    .line 8
    .line 9
    sub-float/2addr v0, v1

    .line 10
    iget-object v1, p0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO:Lcom/ninja/engine/Tq$OooO0oO;

    .line 11
    .line 12
    invoke-static {v1}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0O0(Lcom/ninja/engine/Tq$OooO0oO;)F

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget v2, p0, Lcom/ninja/engine/Tq$OooO0OO;->OooO0o0:F

    .line 17
    .line 18
    sub-float/2addr v1, v2

    .line 19
    div-float/2addr v0, v1

    .line 20
    float-to-double v0, v0

    .line 21
    invoke-static {v0, v1}, Ljava/lang/Math;->atan(D)D

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    invoke-static {v0, v1}, Ljava/lang/Math;->toDegrees(D)D

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    double-to-float v0, v0

    .line 30
    return v0
.end method

.method public OooO0o0()F
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0OO;->OooO0Oo()F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-float/2addr v0, v1

    .line 10
    const/high16 v1, 0x43b40000    # 360.0f

    .line 11
    .line 12
    add-float/2addr v0, v1

    .line 13
    rem-float/2addr v0, v1

    .line 14
    const/high16 v2, 0x43340000    # 180.0f

    .line 15
    .line 16
    cmpg-float v2, v0, v2

    .line 17
    .line 18
    if-gtz v2, :cond_0

    .line 19
    .line 20
    return v0

    .line 21
    :cond_0
    sub-float/2addr v0, v1

    .line 22
    return v0
.end method
