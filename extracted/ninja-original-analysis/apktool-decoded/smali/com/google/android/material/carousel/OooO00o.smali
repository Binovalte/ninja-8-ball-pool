.class public final Lcom/google/android/material/carousel/OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static OooO([I)I
    .locals 4

    .line 1
    array-length v0, p0

    const/high16 v1, -0x80000000

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    aget v3, p0, v2

    if-le v3, v1, :cond_0

    move v1, v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return v1
.end method

.method public static OooO00o(FFI)F
    .locals 1

    .line 1
    add-int/lit8 p2, p2, -0x1

    const/4 v0, 0x0

    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    int-to-float p2, p2

    mul-float p2, p2, p1

    add-float/2addr p0, p2

    return p0
.end method

.method public static OooO0O0(FFI)F
    .locals 0

    .line 1
    if-lez p2, :cond_0

    const/high16 p2, 0x40000000    # 2.0f

    div-float/2addr p1, p2

    add-float/2addr p0, p1

    :cond_0
    return p0
.end method

.method public static OooO0OO(Landroid/content/Context;FFLcom/ninja/engine/o00oo0oO;)Lcom/google/android/material/carousel/OooO0O0;
    .locals 19
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o00oo0oO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    move/from16 v0, p1

    move/from16 v1, p2

    move-object/from16 v2, p3

    .line 1
    invoke-static/range {p0 .. p0}, Lcom/google/android/material/carousel/OooO00o;->OooO0o(Landroid/content/Context;)F

    move-result v3

    add-float/2addr v3, v0

    iget v4, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    invoke-static {v3, v4}, Ljava/lang/Math;->min(FF)F

    move-result v3

    const/high16 v4, 0x40000000    # 2.0f

    div-float v5, v3, v4

    const/4 v6, 0x0

    sub-float v7, v6, v5

    iget v8, v2, Lcom/ninja/engine/o00oo0oO;->OooO0O0:F

    iget v9, v2, Lcom/ninja/engine/o00oo0oO;->OooO0OO:I

    invoke-static {v6, v8, v9}, Lcom/google/android/material/carousel/OooO00o;->OooO0O0(FFI)F

    move-result v8

    iget v9, v2, Lcom/ninja/engine/o00oo0oO;->OooO0O0:F

    iget v10, v2, Lcom/ninja/engine/o00oo0oO;->OooO0OO:I

    int-to-float v10, v10

    div-float/2addr v10, v4

    float-to-double v10, v10

    invoke-static {v10, v11}, Ljava/lang/Math;->floor(D)D

    move-result-wide v10

    double-to-int v10, v10

    invoke-static {v8, v9, v10}, Lcom/google/android/material/carousel/OooO00o;->OooO00o(FFI)F

    move-result v9

    iget v10, v2, Lcom/ninja/engine/o00oo0oO;->OooO0O0:F

    iget v11, v2, Lcom/ninja/engine/o00oo0oO;->OooO0OO:I

    invoke-static {v6, v9, v10, v11}, Lcom/google/android/material/carousel/OooO00o;->OooOO0(FFFI)F

    move-result v6

    iget v9, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    iget v10, v2, Lcom/ninja/engine/o00oo0oO;->OooO0Oo:I

    invoke-static {v6, v9, v10}, Lcom/google/android/material/carousel/OooO00o;->OooO0O0(FFI)F

    move-result v9

    iget v10, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    iget v11, v2, Lcom/ninja/engine/o00oo0oO;->OooO0Oo:I

    int-to-float v11, v11

    div-float/2addr v11, v4

    float-to-double v11, v11

    invoke-static {v11, v12}, Ljava/lang/Math;->floor(D)D

    move-result-wide v11

    double-to-int v11, v11

    invoke-static {v9, v10, v11}, Lcom/google/android/material/carousel/OooO00o;->OooO00o(FFI)F

    move-result v10

    iget v11, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    iget v12, v2, Lcom/ninja/engine/o00oo0oO;->OooO0Oo:I

    invoke-static {v6, v10, v11, v12}, Lcom/google/android/material/carousel/OooO00o;->OooOO0(FFFI)F

    move-result v6

    iget v10, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    iget v11, v2, Lcom/ninja/engine/o00oo0oO;->OooO0oO:I

    invoke-static {v6, v10, v11}, Lcom/google/android/material/carousel/OooO00o;->OooO0O0(FFI)F

    move-result v13

    iget v10, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    iget v11, v2, Lcom/ninja/engine/o00oo0oO;->OooO0oO:I

    invoke-static {v13, v10, v11}, Lcom/google/android/material/carousel/OooO00o;->OooO00o(FFI)F

    move-result v10

    iget v11, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    iget v12, v2, Lcom/ninja/engine/o00oo0oO;->OooO0oO:I

    invoke-static {v6, v10, v11, v12}, Lcom/google/android/material/carousel/OooO00o;->OooOO0(FFFI)F

    move-result v6

    iget v10, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    iget v11, v2, Lcom/ninja/engine/o00oo0oO;->OooO0Oo:I

    invoke-static {v6, v10, v11}, Lcom/google/android/material/carousel/OooO00o;->OooO0O0(FFI)F

    move-result v10

    iget v11, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    iget v12, v2, Lcom/ninja/engine/o00oo0oO;->OooO0Oo:I

    int-to-float v12, v12

    div-float/2addr v12, v4

    float-to-double v14, v12

    invoke-static {v14, v15}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v14

    double-to-int v12, v14

    invoke-static {v10, v11, v12}, Lcom/google/android/material/carousel/OooO00o;->OooO00o(FFI)F

    move-result v11

    iget v12, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    iget v14, v2, Lcom/ninja/engine/o00oo0oO;->OooO0Oo:I

    invoke-static {v6, v11, v12, v14}, Lcom/google/android/material/carousel/OooO00o;->OooOO0(FFFI)F

    move-result v6

    iget v11, v2, Lcom/ninja/engine/o00oo0oO;->OooO0O0:F

    iget v12, v2, Lcom/ninja/engine/o00oo0oO;->OooO0OO:I

    invoke-static {v6, v11, v12}, Lcom/google/android/material/carousel/OooO00o;->OooO0O0(FFI)F

    move-result v6

    add-float/2addr v5, v1

    iget v11, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    invoke-static {v3, v11, v0}, Lcom/ninja/engine/oO0Oo;->OooO0O0(FFF)F

    move-result v11

    iget v12, v2, Lcom/ninja/engine/o00oo0oO;->OooO0O0:F

    iget v14, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    invoke-static {v12, v14, v0}, Lcom/ninja/engine/oO0Oo;->OooO0O0(FFF)F

    move-result v15

    iget v12, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    iget v14, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    invoke-static {v12, v14, v0}, Lcom/ninja/engine/oO0Oo;->OooO0O0(FFF)F

    move-result v0

    new-instance v12, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    iget v14, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    invoke-direct {v12, v14, v1}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;-><init>(FF)V

    invoke-virtual {v12, v7, v11, v3}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO00o(FFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move-result-object v1

    iget v7, v2, Lcom/ninja/engine/o00oo0oO;->OooO0OO:I

    if-lez v7, :cond_0

    iget v12, v2, Lcom/ninja/engine/o00oo0oO;->OooO0O0:F

    int-to-float v7, v7

    div-float/2addr v7, v4

    move/from16 v18, v5

    float-to-double v4, v7

    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    move-result-wide v4

    double-to-int v4, v4

    invoke-virtual {v1, v8, v15, v12, v4}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oO(FFFI)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    goto :goto_0

    :cond_0
    move/from16 v18, v5

    :goto_0
    iget v4, v2, Lcom/ninja/engine/o00oo0oO;->OooO0Oo:I

    if-lez v4, :cond_1

    iget v5, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    int-to-float v4, v4

    const/high16 v7, 0x40000000    # 2.0f

    div-float/2addr v4, v7

    float-to-double v7, v4

    invoke-static {v7, v8}, Ljava/lang/Math;->floor(D)D

    move-result-wide v7

    double-to-int v4, v7

    invoke-virtual {v1, v9, v0, v5, v4}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oO(FFFI)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    :cond_1
    iget v4, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    iget v5, v2, Lcom/ninja/engine/o00oo0oO;->OooO0oO:I

    const/16 v17, 0x1

    const/4 v14, 0x0

    move-object v12, v1

    move v7, v15

    move v15, v4

    move/from16 v16, v5

    invoke-virtual/range {v12 .. v17}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oo(FFFIZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    iget v4, v2, Lcom/ninja/engine/o00oo0oO;->OooO0Oo:I

    if-lez v4, :cond_2

    iget v5, v2, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    int-to-float v4, v4

    const/high16 v8, 0x40000000    # 2.0f

    div-float/2addr v4, v8

    float-to-double v12, v4

    invoke-static {v12, v13}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v12

    double-to-int v4, v12

    invoke-virtual {v1, v10, v0, v5, v4}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oO(FFFI)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    goto :goto_1

    :cond_2
    const/high16 v8, 0x40000000    # 2.0f

    :goto_1
    iget v0, v2, Lcom/ninja/engine/o00oo0oO;->OooO0OO:I

    if-lez v0, :cond_3

    iget v2, v2, Lcom/ninja/engine/o00oo0oO;->OooO0O0:F

    int-to-float v0, v0

    div-float/2addr v0, v8

    float-to-double v4, v0

    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v4

    double-to-int v0, v4

    invoke-virtual {v1, v6, v7, v2, v0}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oO(FFFI)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    :cond_3
    move/from16 v0, v18

    invoke-virtual {v1, v0, v11, v3}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO00o(FFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    invoke-virtual {v1}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    return-object v0
.end method

.method public static OooO0Oo(Landroid/content/Context;FFLcom/ninja/engine/o00oo0oO;I)Lcom/google/android/material/carousel/OooO0O0;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o00oo0oO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p4, v0, :cond_0

    .line 3
    .line 4
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/material/carousel/OooO00o;->OooO0OO(Landroid/content/Context;FFLcom/ninja/engine/o00oo0oO;)Lcom/google/android/material/carousel/OooO0O0;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/material/carousel/OooO00o;->OooO0o0(Landroid/content/Context;FFLcom/ninja/engine/o00oo0oO;)Lcom/google/android/material/carousel/OooO0O0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static OooO0o(Landroid/content/Context;)F
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    sget v0, Lcom/ninja/engine/ak$OooO0o;->oOooo0o:I

    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p0

    return p0
.end method

.method public static OooO0o0(Landroid/content/Context;FFLcom/ninja/engine/o00oo0oO;)Lcom/google/android/material/carousel/OooO0O0;
    .locals 12
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o00oo0oO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {p0}, Lcom/google/android/material/carousel/OooO00o;->OooO0o(Landroid/content/Context;)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    add-float/2addr p0, p1

    .line 6
    iget v0, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    .line 7
    .line 8
    invoke-static {p0, v0}, Ljava/lang/Math;->min(FF)F

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    const/high16 v0, 0x40000000    # 2.0f

    .line 13
    .line 14
    div-float v0, p0, v0

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    sub-float v2, v1, v0

    .line 18
    .line 19
    iget v3, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    .line 20
    .line 21
    iget v4, p3, Lcom/ninja/engine/o00oo0oO;->OooO0oO:I

    .line 22
    .line 23
    invoke-static {v1, v3, v4}, Lcom/google/android/material/carousel/OooO00o;->OooO0O0(FFI)F

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    iget v3, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    .line 28
    .line 29
    iget v4, p3, Lcom/ninja/engine/o00oo0oO;->OooO0oO:I

    .line 30
    .line 31
    invoke-static {v6, v3, v4}, Lcom/google/android/material/carousel/OooO00o;->OooO00o(FFI)F

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    iget v4, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    .line 36
    .line 37
    iget v5, p3, Lcom/ninja/engine/o00oo0oO;->OooO0oO:I

    .line 38
    .line 39
    invoke-static {v1, v3, v4, v5}, Lcom/google/android/material/carousel/OooO00o;->OooOO0(FFFI)F

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    iget v3, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    .line 44
    .line 45
    iget v4, p3, Lcom/ninja/engine/o00oo0oO;->OooO0Oo:I

    .line 46
    .line 47
    invoke-static {v1, v3, v4}, Lcom/google/android/material/carousel/OooO00o;->OooO0O0(FFI)F

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    iget v4, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    .line 52
    .line 53
    iget v5, p3, Lcom/ninja/engine/o00oo0oO;->OooO0Oo:I

    .line 54
    .line 55
    invoke-static {v1, v3, v4, v5}, Lcom/google/android/material/carousel/OooO00o;->OooOO0(FFFI)F

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    iget v4, p3, Lcom/ninja/engine/o00oo0oO;->OooO0O0:F

    .line 60
    .line 61
    iget v5, p3, Lcom/ninja/engine/o00oo0oO;->OooO0OO:I

    .line 62
    .line 63
    invoke-static {v1, v4, v5}, Lcom/google/android/material/carousel/OooO00o;->OooO0O0(FFI)F

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    add-float/2addr v0, p2

    .line 68
    iget v4, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    .line 69
    .line 70
    invoke-static {p0, v4, p1}, Lcom/ninja/engine/oO0Oo;->OooO0O0(FFF)F

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    iget v5, p3, Lcom/ninja/engine/o00oo0oO;->OooO0O0:F

    .line 75
    .line 76
    iget v7, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    .line 77
    .line 78
    invoke-static {v5, v7, p1}, Lcom/ninja/engine/oO0Oo;->OooO0O0(FFF)F

    .line 79
    .line 80
    .line 81
    move-result v11

    .line 82
    iget v5, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    .line 83
    .line 84
    iget v7, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    .line 85
    .line 86
    invoke-static {v5, v7, p1}, Lcom/ninja/engine/oO0Oo;->OooO0O0(FFF)F

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    new-instance v5, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    .line 91
    .line 92
    iget v7, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    .line 93
    .line 94
    invoke-direct {v5, v7, p2}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;-><init>(FF)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5, v2, v4, p0}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO00o(FFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    iget v8, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o:F

    .line 102
    .line 103
    iget v9, p3, Lcom/ninja/engine/o00oo0oO;->OooO0oO:I

    .line 104
    .line 105
    const/4 v10, 0x1

    .line 106
    const/4 v7, 0x0

    .line 107
    invoke-virtual/range {v5 .. v10}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oo(FFFIZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    iget v2, p3, Lcom/ninja/engine/o00oo0oO;->OooO0Oo:I

    .line 112
    .line 113
    if-lez v2, :cond_0

    .line 114
    .line 115
    iget v2, p3, Lcom/ninja/engine/o00oo0oO;->OooO0o0:F

    .line 116
    .line 117
    invoke-virtual {p2, v3, p1, v2}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0O0(FFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    .line 118
    .line 119
    .line 120
    :cond_0
    iget p1, p3, Lcom/ninja/engine/o00oo0oO;->OooO0OO:I

    .line 121
    .line 122
    if-lez p1, :cond_1

    .line 123
    .line 124
    iget p3, p3, Lcom/ninja/engine/o00oo0oO;->OooO0O0:F

    .line 125
    .line 126
    invoke-virtual {p2, v1, v11, p3, p1}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oO(FFFI)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    .line 127
    .line 128
    .line 129
    :cond_1
    invoke-virtual {p2, v0, v4, p0}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO00o(FFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p2}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO()Lcom/google/android/material/carousel/OooO0O0;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    return-object p0
.end method

.method public static OooO0oO(Landroid/content/Context;)F
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    sget v0, Lcom/ninja/engine/ak$OooO0o;->o00OOOo:I

    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p0

    return p0
.end method

.method public static OooO0oo(Landroid/content/Context;)F
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    sget v0, Lcom/ninja/engine/ak$OooO0o;->o00OOOoO:I

    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p0

    return p0
.end method

.method public static OooOO0(FFFI)F
    .locals 0

    .line 1
    if-lez p3, :cond_0

    const/high16 p0, 0x40000000    # 2.0f

    div-float/2addr p2, p0

    add-float/2addr p1, p2

    return p1

    :cond_0
    return p0
.end method
