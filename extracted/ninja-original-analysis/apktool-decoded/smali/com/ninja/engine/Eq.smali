.class public Lcom/ninja/engine/Eq;
.super Lcom/ninja/engine/oOOOoOo;
.source "SourceFile"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final Oooo0O0:D

.field public static final Oooo0OO:F = 1.5f

.field public static final Oooo0o:F = 0.5f

.field public static final Oooo0o0:F = 0.25f

.field public static final Oooo0oO:F = 1.0f


# instance fields
.field public OooOo:Landroid/graphics/Path;

.field public final OooOo0:Landroid/graphics/Paint;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOo00:Landroid/graphics/Paint;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOo0O:Landroid/graphics/RectF;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOo0o:F

.field public OooOoO:F

.field public OooOoO0:F

.field public OooOoOO:F

.field public OooOoo:Z

.field public OooOoo0:F

.field public final OooOooO:I

.field public final OooOooo:I

.field public Oooo0:Z

.field public final Oooo000:I

.field public Oooo00O:Z

.field public Oooo00o:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide v0, 0x4046800000000000L    # 45.0

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    sput-wide v0, Lcom/ninja/engine/Eq;->Oooo0O0:D

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;FFF)V
    .locals 1

    .line 1
    invoke-direct {p0, p2}, Lcom/ninja/engine/oOOOoOo;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x1

    .line 5
    iput-boolean p2, p0, Lcom/ninja/engine/Eq;->OooOoo:Z

    .line 6
    .line 7
    iput-boolean p2, p0, Lcom/ninja/engine/Eq;->Oooo00O:Z

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    iput-boolean p2, p0, Lcom/ninja/engine/Eq;->Oooo0:Z

    .line 11
    .line 12
    sget v0, Lcom/ninja/engine/ak$OooO0o0;->oo0o0Oo:I

    .line 13
    .line 14
    invoke-static {p1, v0}, Lcom/ninja/engine/oO0O0oO;->OooO0oO(Landroid/content/Context;I)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, Lcom/ninja/engine/Eq;->OooOooO:I

    .line 19
    .line 20
    sget v0, Lcom/ninja/engine/ak$OooO0o0;->o0OO00O:I

    .line 21
    .line 22
    invoke-static {p1, v0}, Lcom/ninja/engine/oO0O0oO;->OooO0oO(Landroid/content/Context;I)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iput v0, p0, Lcom/ninja/engine/Eq;->OooOooo:I

    .line 27
    .line 28
    sget v0, Lcom/ninja/engine/ak$OooO0o0;->o0Oo0oo:I

    .line 29
    .line 30
    invoke-static {p1, v0}, Lcom/ninja/engine/oO0O0oO;->OooO0oO(Landroid/content/Context;I)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iput p1, p0, Lcom/ninja/engine/Eq;->Oooo000:I

    .line 35
    .line 36
    new-instance p1, Landroid/graphics/Paint;

    .line 37
    .line 38
    const/4 v0, 0x5

    .line 39
    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lcom/ninja/engine/Eq;->OooOo00:Landroid/graphics/Paint;

    .line 43
    .line 44
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 47
    .line 48
    .line 49
    invoke-static {p3}, Ljava/lang/Math;->round(F)I

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    int-to-float p3, p3

    .line 54
    iput p3, p0, Lcom/ninja/engine/Eq;->OooOo0o:F

    .line 55
    .line 56
    new-instance p3, Landroid/graphics/RectF;

    .line 57
    .line 58
    invoke-direct {p3}, Landroid/graphics/RectF;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object p3, p0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    .line 62
    .line 63
    new-instance p3, Landroid/graphics/Paint;

    .line 64
    .line 65
    invoke-direct {p3, p1}, Landroid/graphics/Paint;-><init>(Landroid/graphics/Paint;)V

    .line 66
    .line 67
    .line 68
    iput-object p3, p0, Lcom/ninja/engine/Eq;->OooOo0:Landroid/graphics/Paint;

    .line 69
    .line 70
    invoke-virtual {p3, p2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, p4, p5}, Lcom/ninja/engine/Eq;->OooOOo(FF)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public static OooO0o(FFZ)F
    .locals 6

    .line 1
    const/high16 v0, 0x3fc00000    # 1.5f

    .line 2
    .line 3
    mul-float p0, p0, v0

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    float-to-double v0, p0

    .line 8
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 9
    .line 10
    sget-wide v4, Lcom/ninja/engine/Eq;->Oooo0O0:D

    .line 11
    .line 12
    sub-double/2addr v2, v4

    .line 13
    float-to-double p0, p1

    .line 14
    mul-double v2, v2, p0

    .line 15
    .line 16
    add-double/2addr v0, v2

    .line 17
    double-to-float p0, v0

    .line 18
    :cond_0
    return p0
.end method

.method public static OooO0o0(FFZ)F
    .locals 6

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    float-to-double v0, p0

    .line 4
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 5
    .line 6
    sget-wide v4, Lcom/ninja/engine/Eq;->Oooo0O0:D

    .line 7
    .line 8
    sub-double/2addr v2, v4

    .line 9
    float-to-double p0, p1

    .line 10
    mul-double v2, v2, p0

    .line 11
    .line 12
    add-double/2addr v0, v2

    .line 13
    double-to-float p0, v0

    .line 14
    :cond_0
    return p0
.end method

.method public static OooOOoo(F)I
    .locals 2

    .line 1
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    rem-int/lit8 v0, p0, 0x2

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    add-int/lit8 p0, p0, -0x1

    .line 11
    .line 12
    :cond_0
    return p0
.end method


# virtual methods
.method public OooO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Eq;->OooOoO:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0OO(Landroid/graphics/Rect;)V
    .locals 6
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v0, p0, Lcom/ninja/engine/Eq;->OooOoO:F

    .line 2
    .line 3
    const/high16 v1, 0x3fc00000    # 1.5f

    .line 4
    .line 5
    mul-float v1, v1, v0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    .line 8
    .line 9
    iget v3, p1, Landroid/graphics/Rect;->left:I

    .line 10
    .line 11
    int-to-float v3, v3

    .line 12
    add-float/2addr v3, v0

    .line 13
    iget v4, p1, Landroid/graphics/Rect;->top:I

    .line 14
    .line 15
    int-to-float v4, v4

    .line 16
    add-float/2addr v4, v1

    .line 17
    iget v5, p1, Landroid/graphics/Rect;->right:I

    .line 18
    .line 19
    int-to-float v5, v5

    .line 20
    sub-float/2addr v5, v0

    .line 21
    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    .line 22
    .line 23
    int-to-float p1, p1

    .line 24
    sub-float/2addr p1, v1

    .line 25
    invoke-virtual {v2, v3, v4, v5, p1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOoOo;->OooO00o()Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object v0, p0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    .line 33
    .line 34
    iget v1, v0, Landroid/graphics/RectF;->left:F

    .line 35
    .line 36
    float-to-int v1, v1

    .line 37
    iget v2, v0, Landroid/graphics/RectF;->top:F

    .line 38
    .line 39
    float-to-int v2, v2

    .line 40
    iget v3, v0, Landroid/graphics/RectF;->right:F

    .line 41
    .line 42
    float-to-int v3, v3

    .line 43
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    .line 44
    .line 45
    float-to-int v0, v0

    .line 46
    invoke-virtual {p1, v1, v2, v3, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/ninja/engine/Eq;->OooO0Oo()V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final OooO0Oo()V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x0

    .line 5
    new-instance v3, Landroid/graphics/RectF;

    .line 6
    .line 7
    iget v4, v0, Lcom/ninja/engine/Eq;->OooOo0o:F

    .line 8
    .line 9
    neg-float v5, v4

    .line 10
    neg-float v6, v4

    .line 11
    invoke-direct {v3, v5, v6, v4, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 12
    .line 13
    .line 14
    new-instance v4, Landroid/graphics/RectF;

    .line 15
    .line 16
    invoke-direct {v4, v3}, Landroid/graphics/RectF;-><init>(Landroid/graphics/RectF;)V

    .line 17
    .line 18
    .line 19
    iget v5, v0, Lcom/ninja/engine/Eq;->OooOoOO:F

    .line 20
    .line 21
    neg-float v6, v5

    .line 22
    neg-float v5, v5

    .line 23
    invoke-virtual {v4, v6, v5}, Landroid/graphics/RectF;->inset(FF)V

    .line 24
    .line 25
    .line 26
    iget-object v5, v0, Lcom/ninja/engine/Eq;->OooOo:Landroid/graphics/Path;

    .line 27
    .line 28
    if-nez v5, :cond_0

    .line 29
    .line 30
    new-instance v5, Landroid/graphics/Path;

    .line 31
    .line 32
    invoke-direct {v5}, Landroid/graphics/Path;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v5, v0, Lcom/ninja/engine/Eq;->OooOo:Landroid/graphics/Path;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v5}, Landroid/graphics/Path;->reset()V

    .line 39
    .line 40
    .line 41
    :goto_0
    iget-object v5, v0, Lcom/ninja/engine/Eq;->OooOo:Landroid/graphics/Path;

    .line 42
    .line 43
    sget-object v6, Landroid/graphics/Path$FillType;->EVEN_ODD:Landroid/graphics/Path$FillType;

    .line 44
    .line 45
    invoke-virtual {v5, v6}, Landroid/graphics/Path;->setFillType(Landroid/graphics/Path$FillType;)V

    .line 46
    .line 47
    .line 48
    iget-object v5, v0, Lcom/ninja/engine/Eq;->OooOo:Landroid/graphics/Path;

    .line 49
    .line 50
    iget v6, v0, Lcom/ninja/engine/Eq;->OooOo0o:F

    .line 51
    .line 52
    neg-float v6, v6

    .line 53
    const/4 v7, 0x0

    .line 54
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Path;->moveTo(FF)V

    .line 55
    .line 56
    .line 57
    iget-object v5, v0, Lcom/ninja/engine/Eq;->OooOo:Landroid/graphics/Path;

    .line 58
    .line 59
    iget v6, v0, Lcom/ninja/engine/Eq;->OooOoOO:F

    .line 60
    .line 61
    neg-float v6, v6

    .line 62
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 63
    .line 64
    .line 65
    iget-object v5, v0, Lcom/ninja/engine/Eq;->OooOo:Landroid/graphics/Path;

    .line 66
    .line 67
    const/high16 v6, 0x43340000    # 180.0f

    .line 68
    .line 69
    const/high16 v8, 0x42b40000    # 90.0f

    .line 70
    .line 71
    invoke-virtual {v5, v4, v6, v8, v2}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FFZ)V

    .line 72
    .line 73
    .line 74
    iget-object v5, v0, Lcom/ninja/engine/Eq;->OooOo:Landroid/graphics/Path;

    .line 75
    .line 76
    const/high16 v6, 0x43870000    # 270.0f

    .line 77
    .line 78
    const/high16 v8, -0x3d4c0000    # -90.0f

    .line 79
    .line 80
    invoke-virtual {v5, v3, v6, v8, v2}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FFZ)V

    .line 81
    .line 82
    .line 83
    iget-object v5, v0, Lcom/ninja/engine/Eq;->OooOo:Landroid/graphics/Path;

    .line 84
    .line 85
    invoke-virtual {v5}, Landroid/graphics/Path;->close()V

    .line 86
    .line 87
    .line 88
    iget v5, v4, Landroid/graphics/RectF;->top:F

    .line 89
    .line 90
    neg-float v11, v5

    .line 91
    const/high16 v5, 0x3f800000    # 1.0f

    .line 92
    .line 93
    cmpl-float v6, v11, v7

    .line 94
    .line 95
    if-lez v6, :cond_1

    .line 96
    .line 97
    iget v6, v0, Lcom/ninja/engine/Eq;->OooOo0o:F

    .line 98
    .line 99
    div-float/2addr v6, v11

    .line 100
    sub-float v8, v5, v6

    .line 101
    .line 102
    const/high16 v9, 0x40000000    # 2.0f

    .line 103
    .line 104
    div-float/2addr v8, v9

    .line 105
    add-float/2addr v8, v6

    .line 106
    iget-object v15, v0, Lcom/ninja/engine/Eq;->OooOo00:Landroid/graphics/Paint;

    .line 107
    .line 108
    new-instance v14, Landroid/graphics/RadialGradient;

    .line 109
    .line 110
    iget v9, v0, Lcom/ninja/engine/Eq;->OooOooO:I

    .line 111
    .line 112
    iget v10, v0, Lcom/ninja/engine/Eq;->OooOooo:I

    .line 113
    .line 114
    iget v12, v0, Lcom/ninja/engine/Eq;->Oooo000:I

    .line 115
    .line 116
    filled-new-array {v2, v9, v10, v12}, [I

    .line 117
    .line 118
    .line 119
    move-result-object v12

    .line 120
    const/4 v9, 0x4

    .line 121
    new-array v13, v9, [F

    .line 122
    .line 123
    aput v7, v13, v2

    .line 124
    .line 125
    const/4 v7, 0x1

    .line 126
    aput v6, v13, v7

    .line 127
    .line 128
    const/4 v6, 0x2

    .line 129
    aput v8, v13, v6

    .line 130
    .line 131
    aput v5, v13, v1

    .line 132
    .line 133
    sget-object v5, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 134
    .line 135
    const/4 v9, 0x0

    .line 136
    const/4 v10, 0x0

    .line 137
    move-object v8, v14

    .line 138
    move-object v6, v14

    .line 139
    move-object v14, v5

    .line 140
    invoke-direct/range {v8 .. v14}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v15, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 144
    .line 145
    .line 146
    :cond_1
    iget-object v5, v0, Lcom/ninja/engine/Eq;->OooOo0:Landroid/graphics/Paint;

    .line 147
    .line 148
    new-instance v14, Landroid/graphics/LinearGradient;

    .line 149
    .line 150
    iget v8, v3, Landroid/graphics/RectF;->top:F

    .line 151
    .line 152
    iget v10, v4, Landroid/graphics/RectF;->top:F

    .line 153
    .line 154
    iget v3, v0, Lcom/ninja/engine/Eq;->OooOooO:I

    .line 155
    .line 156
    iget v4, v0, Lcom/ninja/engine/Eq;->OooOooo:I

    .line 157
    .line 158
    iget v6, v0, Lcom/ninja/engine/Eq;->Oooo000:I

    .line 159
    .line 160
    filled-new-array {v3, v4, v6}, [I

    .line 161
    .line 162
    .line 163
    move-result-object v11

    .line 164
    new-array v12, v1, [F

    .line 165
    .line 166
    fill-array-data v12, :array_0

    .line 167
    .line 168
    .line 169
    sget-object v13, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 170
    .line 171
    const/4 v7, 0x0

    .line 172
    const/4 v9, 0x0

    .line 173
    move-object v6, v14

    .line 174
    invoke-direct/range {v6 .. v13}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v5, v14}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 178
    .line 179
    .line 180
    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo0:Landroid/graphics/Paint;

    .line 181
    .line 182
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    nop

    .line 187
    :array_0
    .array-data 4
        0x0
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final OooO0oO(Landroid/graphics/Canvas;)V
    .locals 20
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    .line 1
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    move-result v8

    iget v1, v0, Lcom/ninja/engine/Eq;->Oooo00o:F

    iget-object v2, v0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    invoke-virtual {v2}, Landroid/graphics/RectF;->centerX()F

    move-result v2

    iget-object v3, v0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    invoke-virtual {v3}, Landroid/graphics/RectF;->centerY()F

    move-result v3

    invoke-virtual {v7, v1, v2, v3}, Landroid/graphics/Canvas;->rotate(FFF)V

    iget v9, v0, Lcom/ninja/engine/Eq;->OooOo0o:F

    neg-float v1, v9

    iget v2, v0, Lcom/ninja/engine/Eq;->OooOoOO:F

    sub-float v10, v1, v2

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    invoke-virtual {v1}, Landroid/graphics/RectF;->width()F

    move-result v1

    const/high16 v2, 0x40000000    # 2.0f

    mul-float v11, v9, v2

    sub-float/2addr v1, v11

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x0

    cmpl-float v1, v1, v4

    if-lez v1, :cond_0

    const/4 v12, 0x1

    goto :goto_0

    :cond_0
    const/4 v12, 0x0

    :goto_0
    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    invoke-virtual {v1}, Landroid/graphics/RectF;->height()F

    move-result v1

    sub-float/2addr v1, v11

    cmpl-float v1, v1, v4

    if-lez v1, :cond_1

    const/4 v13, 0x1

    goto :goto_1

    :cond_1
    const/4 v13, 0x0

    :goto_1
    iget v1, v0, Lcom/ninja/engine/Eq;->OooOoo0:F

    const/high16 v2, 0x3e800000    # 0.25f

    mul-float v2, v2, v1

    sub-float v2, v1, v2

    const/high16 v3, 0x3f000000    # 0.5f

    mul-float v3, v3, v1

    sub-float v3, v1, v3

    const/high16 v14, 0x3f800000    # 1.0f

    mul-float v4, v1, v14

    sub-float/2addr v1, v4

    add-float/2addr v3, v9

    div-float v15, v9, v3

    add-float/2addr v2, v9

    div-float v6, v9, v2

    add-float/2addr v1, v9

    div-float v5, v9, v1

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    move-result v4

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    iget v2, v1, Landroid/graphics/RectF;->left:F

    add-float/2addr v2, v9

    iget v1, v1, Landroid/graphics/RectF;->top:F

    add-float/2addr v1, v9

    invoke-virtual {v7, v2, v1}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-virtual {v7, v15, v6}, Landroid/graphics/Canvas;->scale(FF)V

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo:Landroid/graphics/Path;

    iget-object v2, v0, Lcom/ninja/engine/Eq;->OooOo00:Landroid/graphics/Paint;

    invoke-virtual {v7, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    if-eqz v12, :cond_2

    div-float v1, v14, v15

    invoke-virtual {v7, v1, v14}, Landroid/graphics/Canvas;->scale(FF)V

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    invoke-virtual {v1}, Landroid/graphics/RectF;->width()F

    move-result v1

    sub-float v16, v1, v11

    iget v1, v0, Lcom/ninja/engine/Eq;->OooOo0o:F

    neg-float v3, v1

    iget-object v2, v0, Lcom/ninja/engine/Eq;->OooOo0:Landroid/graphics/Paint;

    const/16 v17, 0x0

    move-object/from16 v1, p1

    move-object/from16 v18, v2

    move/from16 v2, v17

    move/from16 v17, v3

    move v3, v10

    move v14, v4

    move/from16 v4, v16

    move/from16 v19, v5

    move/from16 v5, v17

    move/from16 v16, v8

    move v8, v6

    move-object/from16 v6, v18

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    goto :goto_2

    :cond_2
    move v14, v4

    move/from16 v19, v5

    move/from16 v16, v8

    move v8, v6

    :goto_2
    invoke-virtual {v7, v14}, Landroid/graphics/Canvas;->restoreToCount(I)V

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    move-result v14

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    iget v2, v1, Landroid/graphics/RectF;->right:F

    sub-float/2addr v2, v9

    iget v1, v1, Landroid/graphics/RectF;->bottom:F

    sub-float/2addr v1, v9

    invoke-virtual {v7, v2, v1}, Landroid/graphics/Canvas;->translate(FF)V

    move/from16 v6, v19

    invoke-virtual {v7, v15, v6}, Landroid/graphics/Canvas;->scale(FF)V

    const/high16 v1, 0x43340000    # 180.0f

    invoke-virtual {v7, v1}, Landroid/graphics/Canvas;->rotate(F)V

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo:Landroid/graphics/Path;

    iget-object v2, v0, Lcom/ninja/engine/Eq;->OooOo00:Landroid/graphics/Paint;

    invoke-virtual {v7, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    if-eqz v12, :cond_3

    const/high16 v1, 0x3f800000    # 1.0f

    div-float v2, v1, v15

    invoke-virtual {v7, v2, v1}, Landroid/graphics/Canvas;->scale(FF)V

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    invoke-virtual {v1}, Landroid/graphics/RectF;->width()F

    move-result v1

    sub-float v4, v1, v11

    iget v1, v0, Lcom/ninja/engine/Eq;->OooOo0o:F

    neg-float v1, v1

    iget v2, v0, Lcom/ninja/engine/Eq;->OooOoOO:F

    add-float v5, v1, v2

    iget-object v12, v0, Lcom/ninja/engine/Eq;->OooOo0:Landroid/graphics/Paint;

    const/4 v2, 0x0

    move-object/from16 v1, p1

    move v3, v10

    move/from16 v17, v8

    move v8, v6

    move-object v6, v12

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    goto :goto_3

    :cond_3
    move/from16 v17, v8

    move v8, v6

    :goto_3
    invoke-virtual {v7, v14}, Landroid/graphics/Canvas;->restoreToCount(I)V

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    move-result v12

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    iget v2, v1, Landroid/graphics/RectF;->left:F

    add-float/2addr v2, v9

    iget v1, v1, Landroid/graphics/RectF;->bottom:F

    sub-float/2addr v1, v9

    invoke-virtual {v7, v2, v1}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-virtual {v7, v15, v8}, Landroid/graphics/Canvas;->scale(FF)V

    const/high16 v1, 0x43870000    # 270.0f

    invoke-virtual {v7, v1}, Landroid/graphics/Canvas;->rotate(F)V

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo:Landroid/graphics/Path;

    iget-object v2, v0, Lcom/ninja/engine/Eq;->OooOo00:Landroid/graphics/Paint;

    invoke-virtual {v7, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    if-eqz v13, :cond_4

    const/high16 v1, 0x3f800000    # 1.0f

    div-float v14, v1, v8

    invoke-virtual {v7, v14, v1}, Landroid/graphics/Canvas;->scale(FF)V

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    invoke-virtual {v1}, Landroid/graphics/RectF;->height()F

    move-result v1

    sub-float v4, v1, v11

    iget v1, v0, Lcom/ninja/engine/Eq;->OooOo0o:F

    neg-float v5, v1

    iget-object v6, v0, Lcom/ninja/engine/Eq;->OooOo0:Landroid/graphics/Paint;

    const/4 v2, 0x0

    move-object/from16 v1, p1

    move v3, v10

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    :cond_4
    invoke-virtual {v7, v12}, Landroid/graphics/Canvas;->restoreToCount(I)V

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    move-result v8

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    iget v2, v1, Landroid/graphics/RectF;->right:F

    sub-float/2addr v2, v9

    iget v1, v1, Landroid/graphics/RectF;->top:F

    add-float/2addr v1, v9

    invoke-virtual {v7, v2, v1}, Landroid/graphics/Canvas;->translate(FF)V

    move/from16 v9, v17

    invoke-virtual {v7, v15, v9}, Landroid/graphics/Canvas;->scale(FF)V

    const/high16 v1, 0x42b40000    # 90.0f

    invoke-virtual {v7, v1}, Landroid/graphics/Canvas;->rotate(F)V

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo:Landroid/graphics/Path;

    iget-object v2, v0, Lcom/ninja/engine/Eq;->OooOo00:Landroid/graphics/Paint;

    invoke-virtual {v7, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    if-eqz v13, :cond_5

    const/high16 v1, 0x3f800000    # 1.0f

    div-float v14, v1, v9

    invoke-virtual {v7, v14, v1}, Landroid/graphics/Canvas;->scale(FF)V

    iget-object v1, v0, Lcom/ninja/engine/Eq;->OooOo0O:Landroid/graphics/RectF;

    invoke-virtual {v1}, Landroid/graphics/RectF;->height()F

    move-result v1

    sub-float v4, v1, v11

    iget v1, v0, Lcom/ninja/engine/Eq;->OooOo0o:F

    neg-float v5, v1

    iget-object v6, v0, Lcom/ninja/engine/Eq;->OooOo0:Landroid/graphics/Paint;

    const/4 v2, 0x0

    move-object/from16 v1, p1

    move v3, v10

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    :cond_5
    invoke-virtual {v7, v8}, Landroid/graphics/Canvas;->restoreToCount(I)V

    move/from16 v1, v16

    invoke-virtual {v7, v1}, Landroid/graphics/Canvas;->restoreToCount(I)V

    return-void
.end method

.method public OooO0oo()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Eq;->OooOo0o:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0()F
    .locals 5

    .line 1
    iget v0, p0, Lcom/ninja/engine/Eq;->OooOoO:F

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/Eq;->OooOo0o:F

    .line 4
    .line 5
    const/high16 v2, 0x3fc00000    # 1.5f

    .line 6
    .line 7
    mul-float v3, v0, v2

    .line 8
    .line 9
    const/high16 v4, 0x40000000    # 2.0f

    .line 10
    .line 11
    div-float/2addr v3, v4

    .line 12
    add-float/2addr v1, v3

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    mul-float v0, v0, v4

    .line 18
    .line 19
    iget v1, p0, Lcom/ninja/engine/Eq;->OooOoO:F

    .line 20
    .line 21
    mul-float v1, v1, v2

    .line 22
    .line 23
    mul-float v1, v1, v4

    .line 24
    .line 25
    add-float/2addr v0, v1

    .line 26
    return v0
.end method

.method public OooOO0O()F
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/Eq;->OooOoO:F

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/Eq;->OooOo0o:F

    .line 4
    .line 5
    const/high16 v2, 0x40000000    # 2.0f

    .line 6
    .line 7
    div-float v3, v0, v2

    .line 8
    .line 9
    add-float/2addr v1, v3

    .line 10
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    mul-float v0, v0, v2

    .line 15
    .line 16
    iget v1, p0, Lcom/ninja/engine/Eq;->OooOoO:F

    .line 17
    .line 18
    mul-float v1, v1, v2

    .line 19
    .line 20
    add-float/2addr v0, v1

    .line 21
    return v0
.end method

.method public OooOO0o()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Eq;->OooOoo0:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOOO(F)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    int-to-float p1, p1

    .line 6
    iget v0, p0, Lcom/ninja/engine/Eq;->OooOo0o:F

    .line 7
    .line 8
    cmpl-float v0, v0, p1

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iput p1, p0, Lcom/ninja/engine/Eq;->OooOo0o:F

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Lcom/ninja/engine/Eq;->OooOoo:Z

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public OooOOO0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/Eq;->Oooo00O:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOOOO(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Eq;->OooOoo0:F

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/Eq;->OooOOo(FF)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOOOo(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Eq;->Oooo00o:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/Eq;->Oooo00o:F

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public OooOOo(FF)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 3
    .line 4
    if-ltz v1, :cond_3

    .line 5
    .line 6
    cmpg-float v0, p2, v0

    .line 7
    .line 8
    if-ltz v0, :cond_3

    .line 9
    .line 10
    invoke-static {p1}, Lcom/ninja/engine/Eq;->OooOOoo(F)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    int-to-float p1, p1

    .line 15
    invoke-static {p2}, Lcom/ninja/engine/Eq;->OooOOoo(F)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    int-to-float p2, p2

    .line 20
    const/4 v0, 0x1

    .line 21
    cmpl-float v1, p1, p2

    .line 22
    .line 23
    if-lez v1, :cond_1

    .line 24
    .line 25
    iget-boolean p1, p0, Lcom/ninja/engine/Eq;->Oooo0:Z

    .line 26
    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    iput-boolean v0, p0, Lcom/ninja/engine/Eq;->Oooo0:Z

    .line 30
    .line 31
    :cond_0
    move p1, p2

    .line 32
    :cond_1
    iget v1, p0, Lcom/ninja/engine/Eq;->OooOoo0:F

    .line 33
    .line 34
    cmpl-float v1, v1, p1

    .line 35
    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    iget v1, p0, Lcom/ninja/engine/Eq;->OooOoO:F

    .line 39
    .line 40
    cmpl-float v1, v1, p2

    .line 41
    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    iput p1, p0, Lcom/ninja/engine/Eq;->OooOoo0:F

    .line 46
    .line 47
    iput p2, p0, Lcom/ninja/engine/Eq;->OooOoO:F

    .line 48
    .line 49
    const/high16 v1, 0x3fc00000    # 1.5f

    .line 50
    .line 51
    mul-float p1, p1, v1

    .line 52
    .line 53
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    int-to-float p1, p1

    .line 58
    iput p1, p0, Lcom/ninja/engine/Eq;->OooOoOO:F

    .line 59
    .line 60
    iput p2, p0, Lcom/ninja/engine/Eq;->OooOoO0:F

    .line 61
    .line 62
    iput-boolean v0, p0, Lcom/ninja/engine/Eq;->OooOoo:Z

    .line 63
    .line 64
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 69
    .line 70
    const-string p2, "invalid shadow size"

    .line 71
    .line 72
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p1
.end method

.method public OooOOo0(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Eq;->OooOoO:F

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/Eq;->OooOOo(FF)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Eq;->OooOoo:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Eq;->OooO0OO(Landroid/graphics/Rect;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/ninja/engine/Eq;->OooOoo:Z

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Eq;->OooO0oO(Landroid/graphics/Canvas;)V

    .line 16
    .line 17
    .line 18
    invoke-super {p0, p1}, Lcom/ninja/engine/oOOOoOo;->draw(Landroid/graphics/Canvas;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public getOpacity()I
    .locals 1

    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method public getPadding(Landroid/graphics/Rect;)Z
    .locals 4
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v0, p0, Lcom/ninja/engine/Eq;->OooOoO:F

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/Eq;->OooOo0o:F

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/ninja/engine/Eq;->Oooo00O:Z

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/Eq;->OooO0o(FFZ)F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    float-to-double v0, v0

    .line 12
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    double-to-int v0, v0

    .line 17
    iget v1, p0, Lcom/ninja/engine/Eq;->OooOoO:F

    .line 18
    .line 19
    iget v2, p0, Lcom/ninja/engine/Eq;->OooOo0o:F

    .line 20
    .line 21
    iget-boolean v3, p0, Lcom/ninja/engine/Eq;->Oooo00O:Z

    .line 22
    .line 23
    invoke-static {v1, v2, v3}, Lcom/ninja/engine/Eq;->OooO0o0(FFZ)F

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    float-to-double v1, v1

    .line 28
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    double-to-int v1, v1

    .line 33
    invoke-virtual {p1, v1, v0, v1, v0}, Landroid/graphics/Rect;->set(IIII)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    return p1
.end method

.method public onBoundsChange(Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/ninja/engine/Eq;->OooOoo:Z

    .line 3
    .line 4
    return-void
.end method

.method public setAlpha(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOOOoOo;->setAlpha(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Eq;->OooOo00:Landroid/graphics/Paint;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/Eq;->OooOo0:Landroid/graphics/Paint;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
