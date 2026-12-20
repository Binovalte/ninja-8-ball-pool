.class public final Lcom/google/android/material/carousel/OooO0Oo;
.super Lcom/ninja/engine/oO0Oo;
.source "SourceFile"


# static fields
.field public static final OooO0OO:F = 0.85f


# direct methods
.method public constructor <init>()V
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    invoke-direct {p0}, Lcom/ninja/engine/oO0Oo;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0o()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public OooO0oO(Lcom/ninja/engine/o0o0O0OO;Landroid/view/View;)Lcom/google/android/material/carousel/OooO0O0;
    .locals 10
    .param p1    # Lcom/ninja/engine/o0o0O0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/ninja/engine/o0o0O0OO;->OooO0oO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Lcom/ninja/engine/o0o0O0OO;->OooO00o()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :goto_0
    int-to-float v0, v0

    .line 12
    move v4, v0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-interface {p1}, Lcom/ninja/engine/o0o0O0OO;->OooO0O0()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :goto_1
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    .line 24
    .line 25
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 26
    .line 27
    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 28
    .line 29
    add-int/2addr v1, v2

    .line 30
    int-to-float v1, v1

    .line 31
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    int-to-float v2, v2

    .line 36
    invoke-interface {p1}, Lcom/ninja/engine/o0o0O0OO;->OooO0oO()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 43
    .line 44
    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 45
    .line 46
    add-int/2addr v1, v0

    .line 47
    int-to-float v0, v1

    .line 48
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    int-to-float v2, v1

    .line 53
    move v3, v0

    .line 54
    goto :goto_2

    .line 55
    :cond_1
    move v3, v1

    .line 56
    :goto_2
    add-float v5, v2, v3

    .line 57
    .line 58
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0}, Lcom/google/android/material/carousel/OooO00o;->OooO0o(Landroid/content/Context;)F

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    add-float/2addr v0, v3

    .line 67
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-static {v1}, Lcom/google/android/material/carousel/OooO00o;->OooO0o(Landroid/content/Context;)F

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    add-float v9, v1, v3

    .line 76
    .line 77
    div-float v1, v4, v5

    .line 78
    .line 79
    float-to-double v1, v1

    .line 80
    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    .line 81
    .line 82
    .line 83
    move-result-wide v1

    .line 84
    double-to-int v1, v1

    .line 85
    const/4 v2, 0x1

    .line 86
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    int-to-float v1, v6

    .line 91
    mul-float v1, v1, v5

    .line 92
    .line 93
    sub-float v1, v4, v1

    .line 94
    .line 95
    invoke-interface {p1}, Lcom/ninja/engine/o0o0O0OO;->OooO0o0()I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-ne p1, v2, :cond_2

    .line 100
    .line 101
    const/high16 p1, 0x40000000    # 2.0f

    .line 102
    .line 103
    div-float v8, v1, p1

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/ninja/engine/oO0Oo;->OooO0Oo()F

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    add-float/2addr p1, v3

    .line 110
    const/high16 p2, 0x40400000    # 3.0f

    .line 111
    .line 112
    mul-float p2, p2, v8

    .line 113
    .line 114
    invoke-static {p2, v5}, Ljava/lang/Math;->min(FF)F

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    invoke-static {p2, p1}, Ljava/lang/Math;->max(FF)F

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    move-object v1, p0

    .line 123
    move v2, v4

    .line 124
    move v4, v5

    .line 125
    move v5, v6

    .line 126
    move v6, p1

    .line 127
    move v7, v9

    .line 128
    invoke-virtual/range {v1 .. v8}, Lcom/google/android/material/carousel/OooO0Oo;->OooOO0o(FFFIFFF)Lcom/google/android/material/carousel/OooO0O0;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    return-object p1

    .line 133
    :cond_2
    const/4 p1, 0x0

    .line 134
    cmpl-float p1, v1, p1

    .line 135
    .line 136
    if-lez p1, :cond_3

    .line 137
    .line 138
    const/4 v8, 0x1

    .line 139
    goto :goto_3

    .line 140
    :cond_3
    const/4 p1, 0x0

    .line 141
    const/4 v8, 0x0

    .line 142
    :goto_3
    invoke-virtual {p0, v0, v5, v1}, Lcom/google/android/material/carousel/OooO0Oo;->OooOO0O(FFF)F

    .line 143
    .line 144
    .line 145
    move-result v7

    .line 146
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    move-object v1, p0

    .line 151
    invoke-virtual/range {v1 .. v9}, Lcom/google/android/material/carousel/OooO0Oo;->OooOOO0(Landroid/content/Context;FFFIFIF)Lcom/google/android/material/carousel/OooO0O0;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    return-object p1
.end method

.method public final OooOO0O(FFF)F
    .locals 2

    .line 1
    const/high16 v0, 0x3fc00000    # 1.5f

    mul-float v0, v0, p3

    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    const v0, 0x3f59999a    # 0.85f

    mul-float v0, v0, p2

    cmpl-float v1, p1, v0

    if-lez v1, :cond_0

    const p1, 0x3f99999a    # 1.2f

    mul-float p3, p3, p1

    invoke-static {v0, p3}, Ljava/lang/Math;->max(FF)F

    move-result p1

    :cond_0
    invoke-static {p2, p1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    return p1
.end method

.method public final OooOO0o(FFFIFFF)Lcom/google/android/material/carousel/OooO0O0;
    .locals 15

    .line 1
    move/from16 v0, p2

    move/from16 v3, p3

    move/from16 v6, p5

    move/from16 v1, p6

    invoke-static {v1, v3}, Ljava/lang/Math;->min(FF)F

    move-result v7

    invoke-static {v7, v3, v0}, Lcom/ninja/engine/oO0Oo;->OooO0O0(FFF)F

    move-result v8

    invoke-static {v6, v3, v0}, Lcom/ninja/engine/oO0Oo;->OooO0O0(FFF)F

    move-result v9

    const/4 v0, 0x0

    add-float v0, p7, v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float v10, v6, v1

    sub-float/2addr v0, v10

    add-float v2, v0, v10

    sub-float v4, v0, v10

    div-float v11, v7, v1

    sub-float/2addr v4, v11

    div-float v1, v3, v1

    add-float/2addr v1, v2

    move/from16 v5, p4

    int-to-float v12, v5

    mul-float v12, v12, v3

    add-float/2addr v12, v2

    new-instance v2, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move/from16 v13, p1

    invoke-direct {v2, v3, v13}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;-><init>(FF)V

    invoke-virtual {v2, v4, v8, v7}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO00o(FFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move-result-object v2

    const/4 v13, 0x0

    invoke-virtual {v2, v0, v9, v6, v13}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO(FFFZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move-result-object v0

    const/4 v14, 0x1

    const/4 v2, 0x0

    move/from16 v4, p4

    move v5, v14

    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oo(FFFIZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move-result-object v0

    add-float/2addr v10, v12

    add-float/2addr v12, v6

    invoke-virtual {v0, v10, v9, v6, v13}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO(FFFZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    add-float/2addr v12, v11

    invoke-virtual {v0, v12, v8, v7}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO00o(FFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    return-object v0
.end method

.method public final OooOOO0(Landroid/content/Context;FFFIFIF)Lcom/google/android/material/carousel/OooO0O0;
    .locals 14

    .line 1
    move/from16 v0, p2

    move/from16 v3, p4

    move/from16 v6, p6

    move/from16 v1, p8

    invoke-static {v1, v3}, Ljava/lang/Math;->min(FF)F

    move-result v7

    const/high16 v1, 0x3f000000    # 0.5f

    mul-float v1, v1, v6

    invoke-static {v7, v1}, Ljava/lang/Math;->max(FF)F

    move-result v1

    invoke-static {v1, v3, v0}, Lcom/ninja/engine/oO0Oo;->OooO0O0(FFF)F

    move-result v2

    invoke-static {v7, v3, v0}, Lcom/ninja/engine/oO0Oo;->OooO0O0(FFF)F

    move-result v8

    invoke-static {v6, v3, v0}, Lcom/ninja/engine/oO0Oo;->OooO0O0(FFF)F

    move-result v9

    const/high16 v10, 0x40000000    # 2.0f

    div-float v0, v1, v10

    const/4 v4, 0x0

    sub-float v0, v4, v0

    div-float v5, v3, v10

    move/from16 v11, p5

    int-to-float v12, v11

    mul-float v12, v12, v3

    add-float/2addr v12, v4

    new-instance v4, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move/from16 v13, p3

    invoke-direct {v4, v3, v13}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;-><init>(FF)V

    invoke-virtual {v4, v0, v2, v1}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO00o(FFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move-result-object v0

    const/4 v13, 0x1

    const/4 v2, 0x0

    move v1, v5

    move/from16 v4, p5

    move v5, v13

    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oo(FFFIZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move-result-object v0

    if-lez p7, :cond_0

    div-float v1, v6, v10

    add-float/2addr v1, v12

    add-float/2addr v12, v6

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v9, v6, v2}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO(FFFZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    :cond_0
    invoke-static {p1}, Lcom/google/android/material/carousel/OooO00o;->OooO0o(Landroid/content/Context;)F

    move-result v1

    div-float/2addr v1, v10

    add-float/2addr v12, v1

    invoke-virtual {v0, v12, v8, v7}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO00o(FFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    return-object v0
.end method
