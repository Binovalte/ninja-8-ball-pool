.class public Lcom/ninja/engine/o0Oo0O00;
.super Lcom/ninja/engine/oOOoOoO0;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# static fields
.field public static final OooOoO:I = 0xb4

.field public static final OooOoO0:I = 0x5a

.field public static final OooOoOO:I = 0x10e

.field public static final OooOoo:F = 1.75f

.field public static final OooOoo0:I = 0xb4


# instance fields
.field public OooOOoo:F

.field public OooOo:F

.field public OooOo0:F

.field public OooOo00:F

.field public OooOo0O:F

.field public OooOo0o:F


# direct methods
.method public constructor <init>(FFF)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oOOoOoO0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v0, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo:F

    .line 7
    .line 8
    iput p1, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo00:F

    .line 9
    .line 10
    iput p2, p0, Lcom/ninja/engine/o0Oo0O00;->OooOOoo:F

    .line 11
    .line 12
    invoke-virtual {p0, p3}, Lcom/ninja/engine/o0Oo0O00;->OooOOOo(F)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput p1, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo0o:F

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public OooO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo00:F

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo(FFFLcom/ninja/engine/Tq;)V
    .locals 23
    .param p4    # Lcom/ninja/engine/Tq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v9, p4

    .line 1
    iget v2, v0, Lcom/ninja/engine/o0Oo0O00;->OooOo0:F

    const/4 v10, 0x0

    cmpl-float v3, v2, v10

    if-nez v3, :cond_0

    invoke-virtual {v9, v1, v10}, Lcom/ninja/engine/Tq;->OooOOO(FF)V

    return-void

    :cond_0
    iget v3, v0, Lcom/ninja/engine/o0Oo0O00;->OooOo00:F

    const/high16 v11, 0x40000000    # 2.0f

    mul-float v3, v3, v11

    add-float/2addr v3, v2

    div-float v12, v3, v11

    iget v3, v0, Lcom/ninja/engine/o0Oo0O00;->OooOOoo:F

    mul-float v13, p3, v3

    iget v3, v0, Lcom/ninja/engine/o0Oo0O00;->OooOo0o:F

    add-float v14, p2, v3

    iget v3, v0, Lcom/ninja/engine/o0Oo0O00;->OooOo0O:F

    mul-float v3, v3, p3

    const/high16 v4, 0x3f800000    # 1.0f

    sub-float v5, v4, p3

    mul-float v5, v5, v12

    add-float/2addr v3, v5

    div-float v5, v3, v12

    cmpl-float v4, v5, v4

    if-ltz v4, :cond_1

    invoke-virtual {v9, v1, v10}, Lcom/ninja/engine/Tq;->OooOOO(FF)V

    return-void

    :cond_1
    iget v4, v0, Lcom/ninja/engine/o0Oo0O00;->OooOo:F

    mul-float v15, v4, p3

    const/high16 v5, -0x40800000    # -1.0f

    cmpl-float v5, v4, v5

    if-eqz v5, :cond_3

    mul-float v4, v4, v11

    sub-float/2addr v4, v2

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v2

    const v4, 0x3dcccccd    # 0.1f

    cmpg-float v2, v2, v4

    if-gez v2, :cond_2

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    const/16 v16, 0x0

    goto :goto_1

    :cond_3
    :goto_0
    const/4 v2, 0x1

    const/16 v16, 0x1

    :goto_1
    if-nez v16, :cond_4

    const/high16 v2, 0x3fe00000    # 1.75f

    const/16 v17, 0x0

    goto :goto_2

    :cond_4
    move/from16 v17, v3

    const/4 v2, 0x0

    :goto_2
    add-float v3, v12, v13

    mul-float v3, v3, v3

    add-float v4, v17, v13

    mul-float v5, v4, v4

    sub-float/2addr v3, v5

    float-to-double v5, v3

    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v5

    double-to-float v3, v5

    sub-float v5, v14, v3

    add-float v18, v14, v3

    div-float/2addr v3, v4

    float-to-double v3, v3

    invoke-static {v3, v4}, Ljava/lang/Math;->atan(D)D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Math;->toDegrees(D)D

    move-result-wide v3

    double-to-float v8, v3

    const/high16 v3, 0x42b40000    # 90.0f

    sub-float/2addr v3, v8

    add-float v19, v3, v2

    invoke-virtual {v9, v5, v10}, Lcom/ninja/engine/Tq;->OooOOO(FF)V

    sub-float v3, v5, v13

    add-float/2addr v5, v13

    mul-float v20, v13, v11

    const/high16 v7, 0x43870000    # 270.0f

    const/4 v4, 0x0

    move-object/from16 v2, p4

    move/from16 v6, v20

    move/from16 v21, v8

    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/Tq;->OooO00o(FFFFFF)V

    const/high16 v2, 0x43340000    # 180.0f

    if-eqz v16, :cond_5

    sub-float v3, v14, v12

    neg-float v4, v12

    sub-float v4, v4, v17

    add-float v5, v14, v12

    sub-float v6, v12, v17

    sub-float v7, v2, v19

    mul-float v19, v19, v11

    sub-float v8, v19, v2

    :goto_3
    move-object/from16 v2, p4

    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/Tq;->OooO00o(FFFFFF)V

    goto :goto_4

    :cond_5
    iget v3, v0, Lcom/ninja/engine/o0Oo0O00;->OooOo00:F

    mul-float v16, v15, v11

    add-float v4, v3, v16

    sub-float v5, v14, v12

    add-float v6, v15, v3

    neg-float v6, v6

    add-float v7, v5, v4

    add-float v8, v3, v15

    sub-float v17, v2, v19

    mul-float v3, v19, v11

    sub-float/2addr v3, v2

    div-float v22, v3, v11

    move-object/from16 v2, p4

    move v3, v5

    move v4, v6

    move v5, v7

    move v6, v8

    move/from16 v7, v17

    move/from16 v8, v22

    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/Tq;->OooO00o(FFFFFF)V

    add-float v5, v14, v12

    iget v2, v0, Lcom/ninja/engine/o0Oo0O00;->OooOo00:F

    div-float v3, v2, v11

    add-float/2addr v3, v15

    sub-float v3, v5, v3

    add-float/2addr v2, v15

    invoke-virtual {v9, v3, v2}, Lcom/ninja/engine/Tq;->OooOOO(FF)V

    iget v2, v0, Lcom/ninja/engine/o0Oo0O00;->OooOo00:F

    add-float v16, v16, v2

    sub-float v3, v5, v16

    add-float v4, v15, v2

    neg-float v4, v4

    add-float v6, v2, v15

    const/high16 v2, -0x3d4c0000    # -90.0f

    add-float v8, v19, v2

    const/high16 v7, 0x42b40000    # 90.0f

    goto :goto_3

    :goto_4
    sub-float v3, v18, v13

    add-float v5, v18, v13

    const/high16 v2, 0x43870000    # 270.0f

    sub-float v7, v2, v21

    const/4 v4, 0x0

    move-object/from16 v2, p4

    move/from16 v6, v20

    move/from16 v8, v21

    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/Tq;->OooO00o(FFFFFF)V

    invoke-virtual {v9, v1, v10}, Lcom/ninja/engine/Tq;->OooOOO(FF)V

    return-void
.end method

.method public OooO0o()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo0O:F

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0Oo0O00;->OooOOoo:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOOO()F
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo0:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOO()F
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo0o:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOo(F)V
    .locals 1
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 3
    .line 4
    if-ltz v0, :cond_0

    .line 5
    .line 6
    iput p1, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo0O:F

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string v0, "cradleVerticalOffset must be positive."

    .line 12
    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1
.end method

.method public OooOOo0(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo:F

    .line 2
    .line 3
    return-void
.end method

.method public OooOOoo(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo00:F

    .line 2
    .line 3
    return-void
.end method

.method public OooOo0(F)V
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo0:F

    .line 2
    .line 3
    return-void
.end method

.method public OooOo00(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0Oo0O00;->OooOOoo:F

    .line 2
    .line 3
    return-void
.end method

.method public OooOo0O(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0Oo0O00;->OooOo0o:F

    .line 2
    .line 3
    return-void
.end method
