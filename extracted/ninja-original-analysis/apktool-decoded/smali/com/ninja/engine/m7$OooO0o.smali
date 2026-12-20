.class public Lcom/ninja/engine/m7$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/m7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0o"
.end annotation


# static fields
.field public static final OooOo0O:I = 0x10


# instance fields
.field public OooO:Landroid/graphics/Paint;

.field public OooO00o:[F

.field public OooO0O0:[I

.field public OooO0OO:[F

.field public OooO0Oo:Landroid/graphics/Path;

.field public OooO0o:Landroid/graphics/Paint;

.field public OooO0o0:Landroid/graphics/Paint;

.field public OooO0oO:Landroid/graphics/Paint;

.field public OooO0oo:Landroid/graphics/Paint;

.field public OooOO0:[F

.field public final OooOO0O:I

.field public final OooOO0o:I

.field public final OooOOO:I

.field public final OooOOO0:I

.field public final OooOOOO:I

.field public OooOOOo:Landroid/graphics/DashPathEffect;

.field public OooOOo:Landroid/graphics/Rect;

.field public OooOOo0:I

.field public OooOOoo:Z

.field public final synthetic OooOo0:Lcom/ninja/engine/m7;

.field public OooOo00:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/m7;)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0o;->OooOo0:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v0, -0x55cd

    .line 7
    .line 8
    iput v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooOO0O:I

    .line 9
    .line 10
    const v1, -0x1f8a66

    .line 11
    .line 12
    .line 13
    iput v1, p0, Lcom/ninja/engine/m7$OooO0o;->OooOO0o:I

    .line 14
    .line 15
    const v2, -0xcc5600

    .line 16
    .line 17
    .line 18
    iput v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOO0:I

    .line 19
    .line 20
    const/high16 v3, 0x77000000

    .line 21
    .line 22
    iput v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOO:I

    .line 23
    .line 24
    const/16 v3, 0xa

    .line 25
    .line 26
    iput v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOOO:I

    .line 27
    .line 28
    new-instance v3, Landroid/graphics/Rect;

    .line 29
    .line 30
    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOo:Landroid/graphics/Rect;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    iput-boolean v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOoo:Z

    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    iput v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooOo00:I

    .line 40
    .line 41
    new-instance v4, Landroid/graphics/Paint;

    .line 42
    .line 43
    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v4, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    .line 47
    .line 48
    invoke-virtual {v4, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 49
    .line 50
    .line 51
    iget-object v4, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    .line 52
    .line 53
    invoke-virtual {v4, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    .line 57
    .line 58
    const/high16 v4, 0x40000000    # 2.0f

    .line 59
    .line 60
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    .line 64
    .line 65
    sget-object v5, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 66
    .line 67
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 68
    .line 69
    .line 70
    new-instance v0, Landroid/graphics/Paint;

    .line 71
    .line 72
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o:Landroid/graphics/Paint;

    .line 76
    .line 77
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o:Landroid/graphics/Paint;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o:Landroid/graphics/Paint;

    .line 86
    .line 87
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o:Landroid/graphics/Paint;

    .line 91
    .line 92
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 93
    .line 94
    .line 95
    new-instance v0, Landroid/graphics/Paint;

    .line 96
    .line 97
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 101
    .line 102
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 106
    .line 107
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 111
    .line 112
    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 116
    .line 117
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 118
    .line 119
    .line 120
    new-instance v0, Landroid/graphics/Paint;

    .line 121
    .line 122
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 123
    .line 124
    .line 125
    iput-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 126
    .line 127
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 131
    .line 132
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 133
    .line 134
    .line 135
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 136
    .line 137
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 150
    .line 151
    const/high16 v1, 0x41400000    # 12.0f

    .line 152
    .line 153
    mul-float p1, p1, v1

    .line 154
    .line 155
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 156
    .line 157
    .line 158
    const/16 p1, 0x8

    .line 159
    .line 160
    new-array p1, p1, [F

    .line 161
    .line 162
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0o;->OooOO0:[F

    .line 163
    .line 164
    new-instance p1, Landroid/graphics/Paint;

    .line 165
    .line 166
    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 167
    .line 168
    .line 169
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0o;->OooO:Landroid/graphics/Paint;

    .line 170
    .line 171
    invoke-virtual {p1, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 172
    .line 173
    .line 174
    new-instance p1, Landroid/graphics/DashPathEffect;

    .line 175
    .line 176
    const/high16 v0, 0x41000000    # 8.0f

    .line 177
    .line 178
    const/4 v1, 0x2

    .line 179
    new-array v1, v1, [F

    .line 180
    .line 181
    fill-array-data v1, :array_0

    .line 182
    .line 183
    .line 184
    const/4 v2, 0x0

    .line 185
    invoke-direct {p1, v1, v2}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 186
    .line 187
    .line 188
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOOo:Landroid/graphics/DashPathEffect;

    .line 189
    .line 190
    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 191
    .line 192
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 193
    .line 194
    .line 195
    const/16 p1, 0x64

    .line 196
    .line 197
    new-array p1, p1, [F

    .line 198
    .line 199
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0OO:[F

    .line 200
    .line 201
    const/16 p1, 0x32

    .line 202
    .line 203
    new-array p1, p1, [I

    .line 204
    .line 205
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0O0:[I

    .line 206
    .line 207
    iget-boolean p1, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOoo:Z

    .line 208
    .line 209
    if-eqz p1, :cond_0

    .line 210
    .line 211
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    .line 212
    .line 213
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 214
    .line 215
    .line 216
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0o;->OooO:Landroid/graphics/Paint;

    .line 217
    .line 218
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 219
    .line 220
    .line 221
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o:Landroid/graphics/Paint;

    .line 222
    .line 223
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 224
    .line 225
    .line 226
    const/4 p1, 0x4

    .line 227
    iput p1, p0, Lcom/ninja/engine/m7$OooO0o;->OooOo00:I

    .line 228
    .line 229
    :cond_0
    return-void

    .line 230
    nop

    .line 231
    :array_0
    .array-data 4
        0x40800000    # 4.0f
        0x41000000    # 8.0f
    .end array-data
.end method


# virtual methods
.method public final OooO(Landroid/graphics/Canvas;FFII)V
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v7, p1

    .line 3
    .line 4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v8, ""

    .line 10
    .line 11
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    div-int/lit8 v2, p4, 0x2

    .line 15
    .line 16
    int-to-float v2, v2

    .line 17
    sub-float v2, p2, v2

    .line 18
    .line 19
    const/high16 v9, 0x42c80000    # 100.0f

    .line 20
    .line 21
    mul-float v2, v2, v9

    .line 22
    .line 23
    iget-object v3, v0, Lcom/ninja/engine/m7$OooO0o;->OooOo0:Lcom/ninja/engine/m7;

    .line 24
    .line 25
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    sub-int v3, v3, p4

    .line 30
    .line 31
    int-to-float v3, v3

    .line 32
    div-float/2addr v2, v3

    .line 33
    float-to-double v2, v2

    .line 34
    const-wide/high16 v10, 0x3fe0000000000000L    # 0.5

    .line 35
    .line 36
    add-double/2addr v2, v10

    .line 37
    double-to-int v2, v2

    .line 38
    int-to-float v2, v2

    .line 39
    div-float/2addr v2, v9

    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v2, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 48
    .line 49
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/m7$OooO0o;->OooOOO0(Ljava/lang/String;Landroid/graphics/Paint;)V

    .line 50
    .line 51
    .line 52
    const/high16 v12, 0x40000000    # 2.0f

    .line 53
    .line 54
    div-float v2, p2, v12

    .line 55
    .line 56
    iget-object v3, v0, Lcom/ninja/engine/m7$OooO0o;->OooOOo:Landroid/graphics/Rect;

    .line 57
    .line 58
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    div-int/lit8 v3, v3, 0x2

    .line 63
    .line 64
    int-to-float v3, v3

    .line 65
    sub-float/2addr v2, v3

    .line 66
    const/4 v13, 0x0

    .line 67
    add-float/2addr v2, v13

    .line 68
    const/high16 v3, 0x41a00000    # 20.0f

    .line 69
    .line 70
    sub-float v3, p3, v3

    .line 71
    .line 72
    iget-object v4, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 73
    .line 74
    invoke-virtual {v7, v1, v2, v3, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 75
    .line 76
    .line 77
    const/high16 v14, 0x3f800000    # 1.0f

    .line 78
    .line 79
    invoke-static {v13, v14}, Ljava/lang/Math;->min(FF)F

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    iget-object v6, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 84
    .line 85
    move-object/from16 v1, p1

    .line 86
    .line 87
    move/from16 v2, p2

    .line 88
    .line 89
    move/from16 v3, p3

    .line 90
    .line 91
    move/from16 v5, p3

    .line 92
    .line 93
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 94
    .line 95
    .line 96
    new-instance v1, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    div-int/lit8 v2, p5, 0x2

    .line 105
    .line 106
    int-to-float v2, v2

    .line 107
    sub-float v2, p3, v2

    .line 108
    .line 109
    mul-float v2, v2, v9

    .line 110
    .line 111
    iget-object v3, v0, Lcom/ninja/engine/m7$OooO0o;->OooOo0:Lcom/ninja/engine/m7;

    .line 112
    .line 113
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    sub-int v3, v3, p5

    .line 118
    .line 119
    int-to-float v3, v3

    .line 120
    div-float/2addr v2, v3

    .line 121
    float-to-double v2, v2

    .line 122
    add-double/2addr v2, v10

    .line 123
    double-to-int v2, v2

    .line 124
    int-to-float v2, v2

    .line 125
    div-float/2addr v2, v9

    .line 126
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    iget-object v2, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 134
    .line 135
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/m7$OooO0o;->OooOOO0(Ljava/lang/String;Landroid/graphics/Paint;)V

    .line 136
    .line 137
    .line 138
    div-float v2, p3, v12

    .line 139
    .line 140
    iget-object v3, v0, Lcom/ninja/engine/m7$OooO0o;->OooOOo:Landroid/graphics/Rect;

    .line 141
    .line 142
    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    div-int/lit8 v3, v3, 0x2

    .line 147
    .line 148
    int-to-float v3, v3

    .line 149
    sub-float/2addr v2, v3

    .line 150
    const/high16 v3, 0x40a00000    # 5.0f

    .line 151
    .line 152
    add-float v3, p2, v3

    .line 153
    .line 154
    sub-float v2, v13, v2

    .line 155
    .line 156
    iget-object v4, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 157
    .line 158
    invoke-virtual {v7, v1, v3, v2, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 159
    .line 160
    .line 161
    invoke-static {v13, v14}, Ljava/lang/Math;->max(FF)F

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    iget-object v6, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 166
    .line 167
    move-object/from16 v1, p1

    .line 168
    .line 169
    move/from16 v2, p2

    .line 170
    .line 171
    move/from16 v3, p3

    .line 172
    .line 173
    move/from16 v4, p2

    .line 174
    .line 175
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 176
    .line 177
    .line 178
    return-void
.end method

.method public OooO00o(Landroid/graphics/Canvas;Ljava/util/HashMap;II)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Ljava/util/HashMap<",
            "Landroid/view/View;",
            "Lcom/ninja/engine/Z6;",
            ">;II)V"
        }
    .end annotation

    if-eqz p2, :cond_8

    .line 1
    invoke-virtual {p2}, Ljava/util/HashMap;->size()I

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_1

    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooOo0:Lcom/ninja/engine/m7;

    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    if-nez v0, :cond_1

    and-int/lit8 v0, p4, 0x1

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0o;->OooOo0:Lcom/ninja/engine/m7;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooOo0:Lcom/ninja/engine/m7;

    invoke-static {v2}, Lcom/ninja/engine/m7;->Oooo0oO(Lcom/ninja/engine/m7;)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0o;->OooOo0:Lcom/ninja/engine/m7;

    invoke-virtual {v1}, Lcom/ninja/engine/m7;->getProgress()F

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0o;->OooOo0:Lcom/ninja/engine/m7;

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    add-int/lit8 v1, v1, -0x1e

    int-to-float v1, v1

    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    const/high16 v3, 0x41200000    # 10.0f

    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0o;->OooOo0:Lcom/ninja/engine/m7;

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    add-int/lit8 v1, v1, -0x1d

    int-to-float v1, v1

    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    const/high16 v3, 0x41300000    # 11.0f

    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    :cond_1
    invoke-virtual {p2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_2
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/Z6;

    invoke-virtual {v0}, Lcom/ninja/engine/Z6;->OooOOo0()I

    move-result v1

    const/4 v2, 0x1

    if-lez p4, :cond_3

    if-nez v1, :cond_3

    const/4 v1, 0x1

    :cond_3
    if-nez v1, :cond_4

    goto :goto_0

    :cond_4
    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0OO:[F

    iget-object v4, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0O0:[I

    invoke-virtual {v0, v3, v4}, Lcom/ninja/engine/Z6;->OooO0o0([F[I)I

    move-result v3

    iput v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOo0:I

    if-lt v1, v2, :cond_2

    div-int/lit8 v2, p3, 0x10

    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooO00o:[F

    if-eqz v3, :cond_5

    array-length v3, v3

    mul-int/lit8 v4, v2, 0x2

    if-eq v3, v4, :cond_6

    :cond_5
    mul-int/lit8 v3, v2, 0x2

    new-array v3, v3, [F

    iput-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooO00o:[F

    new-instance v3, Landroid/graphics/Path;

    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    iput-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    :cond_6
    iget v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooOo00:I

    int-to-float v4, v3

    int-to-float v3, v3

    invoke-virtual {p1, v4, v3}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    const/high16 v4, 0x77000000

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooO:Landroid/graphics/Paint;

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o:Landroid/graphics/Paint;

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooO00o:[F

    invoke-virtual {v0, v3, v2}, Lcom/ninja/engine/Z6;->OooO0o([FI)V

    iget v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOo0:I

    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/ninja/engine/m7$OooO0o;->OooO0O0(Landroid/graphics/Canvas;IILcom/ninja/engine/Z6;)V

    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    const/16 v3, -0x55cd

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o:Landroid/graphics/Paint;

    const v3, -0x1f8a66

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO:Landroid/graphics/Paint;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    const v3, -0xcc5600

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    iget v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooOo00:I

    neg-int v3, v2

    int-to-float v3, v3

    neg-int v2, v2

    int-to-float v2, v2

    invoke-virtual {p1, v3, v2}, Landroid/graphics/Canvas;->translate(FF)V

    iget v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOo0:I

    invoke-virtual {p0, p1, v1, v2, v0}, Lcom/ninja/engine/m7$OooO0o;->OooO0O0(Landroid/graphics/Canvas;IILcom/ninja/engine/Z6;)V

    const/4 v2, 0x5

    if-ne v1, v2, :cond_2

    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/m7$OooO0o;->OooOO0(Landroid/graphics/Canvas;Lcom/ninja/engine/Z6;)V

    goto/16 :goto_0

    :cond_7
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    :cond_8
    :goto_1
    return-void
.end method

.method public OooO0O0(Landroid/graphics/Canvas;IILcom/ninja/engine/Z6;)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p2, v0, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo(Landroid/graphics/Canvas;)V

    .line 5
    .line 6
    .line 7
    :cond_0
    const/4 v0, 0x2

    .line 8
    if-ne p2, v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/ninja/engine/m7$OooO0o;->OooO0oO(Landroid/graphics/Canvas;)V

    .line 11
    .line 12
    .line 13
    :cond_1
    const/4 v0, 0x3

    .line 14
    if-ne p2, v0, :cond_2

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/ninja/engine/m7$OooO0o;->OooO0o0(Landroid/graphics/Canvas;)V

    .line 17
    .line 18
    .line 19
    :cond_2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/m7$OooO0o;->OooO0OO(Landroid/graphics/Canvas;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/m7$OooO0o;->OooOO0O(Landroid/graphics/Canvas;IILcom/ninja/engine/Z6;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final OooO0OO(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO00o:[F

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawLines([FLandroid/graphics/Paint;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final OooO0Oo(Landroid/graphics/Canvas;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    iget v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOo0:I

    .line 5
    .line 6
    if-ge v0, v3, :cond_2

    .line 7
    .line 8
    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0O0:[I

    .line 9
    .line 10
    aget v3, v3, v0

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    if-ne v3, v4, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    :cond_0
    if-nez v3, :cond_1

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    if-eqz v1, :cond_3

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lcom/ninja/engine/m7$OooO0o;->OooO0oO(Landroid/graphics/Canvas;)V

    .line 25
    .line 26
    .line 27
    :cond_3
    if-eqz v2, :cond_4

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lcom/ninja/engine/m7$OooO0o;->OooO0o0(Landroid/graphics/Canvas;)V

    .line 30
    .line 31
    .line 32
    :cond_4
    return-void
.end method

.method public final OooO0o(Landroid/graphics/Canvas;FF)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0o;->OooO00o:[F

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aget v2, v1, v2

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    aget v8, v1, v3

    .line 12
    .line 13
    array-length v4, v1

    .line 14
    add-int/lit8 v4, v4, -0x2

    .line 15
    .line 16
    aget v4, v1, v4

    .line 17
    .line 18
    array-length v5, v1

    .line 19
    sub-int/2addr v5, v3

    .line 20
    aget v9, v1, v5

    .line 21
    .line 22
    invoke-static {v2, v4}, Ljava/lang/Math;->min(FF)F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-static {v8, v9}, Ljava/lang/Math;->max(FF)F

    .line 27
    .line 28
    .line 29
    move-result v10

    .line 30
    invoke-static {v2, v4}, Ljava/lang/Math;->min(FF)F

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    sub-float v3, p2, v3

    .line 35
    .line 36
    invoke-static {v8, v9}, Ljava/lang/Math;->max(FF)F

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    sub-float v11, v5, p3

    .line 41
    .line 42
    new-instance v5, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v12, ""

    .line 48
    .line 49
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const/high16 v13, 0x42c80000    # 100.0f

    .line 53
    .line 54
    mul-float v6, v3, v13

    .line 55
    .line 56
    sub-float v14, v4, v2

    .line 57
    .line 58
    invoke-static {v14}, Ljava/lang/Math;->abs(F)F

    .line 59
    .line 60
    .line 61
    move-result v14

    .line 62
    div-float/2addr v6, v14

    .line 63
    float-to-double v14, v6

    .line 64
    const-wide/high16 v16, 0x3fe0000000000000L    # 0.5

    .line 65
    .line 66
    add-double v14, v14, v16

    .line 67
    .line 68
    double-to-int v6, v14

    .line 69
    int-to-float v6, v6

    .line 70
    div-float/2addr v6, v13

    .line 71
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    iget-object v6, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 79
    .line 80
    invoke-virtual {v0, v5, v6}, Lcom/ninja/engine/m7$OooO0o;->OooOOO0(Ljava/lang/String;Landroid/graphics/Paint;)V

    .line 81
    .line 82
    .line 83
    const/high16 v14, 0x40000000    # 2.0f

    .line 84
    .line 85
    div-float/2addr v3, v14

    .line 86
    iget-object v6, v0, Lcom/ninja/engine/m7$OooO0o;->OooOOo:Landroid/graphics/Rect;

    .line 87
    .line 88
    invoke-virtual {v6}, Landroid/graphics/Rect;->width()I

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    div-int/lit8 v6, v6, 0x2

    .line 93
    .line 94
    int-to-float v6, v6

    .line 95
    sub-float/2addr v3, v6

    .line 96
    add-float/2addr v3, v1

    .line 97
    const/high16 v1, 0x41a00000    # 20.0f

    .line 98
    .line 99
    sub-float v1, p3, v1

    .line 100
    .line 101
    iget-object v6, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 102
    .line 103
    invoke-virtual {v7, v5, v3, v1, v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v2, v4}, Ljava/lang/Math;->min(FF)F

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    iget-object v6, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 111
    .line 112
    move-object/from16 v1, p1

    .line 113
    .line 114
    move/from16 v2, p2

    .line 115
    .line 116
    move/from16 v3, p3

    .line 117
    .line 118
    move/from16 v5, p3

    .line 119
    .line 120
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 121
    .line 122
    .line 123
    new-instance v1, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    mul-float v2, v11, v13

    .line 132
    .line 133
    sub-float v3, v9, v8

    .line 134
    .line 135
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    div-float/2addr v2, v3

    .line 140
    float-to-double v2, v2

    .line 141
    add-double v2, v2, v16

    .line 142
    .line 143
    double-to-int v2, v2

    .line 144
    int-to-float v2, v2

    .line 145
    div-float/2addr v2, v13

    .line 146
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    iget-object v2, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 154
    .line 155
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/m7$OooO0o;->OooOOO0(Ljava/lang/String;Landroid/graphics/Paint;)V

    .line 156
    .line 157
    .line 158
    div-float/2addr v11, v14

    .line 159
    iget-object v2, v0, Lcom/ninja/engine/m7$OooO0o;->OooOOo:Landroid/graphics/Rect;

    .line 160
    .line 161
    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    div-int/lit8 v2, v2, 0x2

    .line 166
    .line 167
    int-to-float v2, v2

    .line 168
    sub-float/2addr v11, v2

    .line 169
    const/high16 v2, 0x40a00000    # 5.0f

    .line 170
    .line 171
    add-float v2, p2, v2

    .line 172
    .line 173
    sub-float/2addr v10, v11

    .line 174
    iget-object v3, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 175
    .line 176
    invoke-virtual {v7, v1, v2, v10, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 177
    .line 178
    .line 179
    invoke-static {v8, v9}, Ljava/lang/Math;->max(FF)F

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    iget-object v6, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 184
    .line 185
    move-object/from16 v1, p1

    .line 186
    .line 187
    move/from16 v2, p2

    .line 188
    .line 189
    move/from16 v3, p3

    .line 190
    .line 191
    move/from16 v4, p2

    .line 192
    .line 193
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 194
    .line 195
    .line 196
    return-void
.end method

.method public final OooO0o0(Landroid/graphics/Canvas;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0o;->OooO00o:[F

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget v2, v1, v2

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    aget v4, v1, v3

    .line 10
    .line 11
    array-length v5, v1

    .line 12
    add-int/lit8 v5, v5, -0x2

    .line 13
    .line 14
    aget v5, v1, v5

    .line 15
    .line 16
    array-length v6, v1

    .line 17
    sub-int/2addr v6, v3

    .line 18
    aget v1, v1, v6

    .line 19
    .line 20
    invoke-static {v2, v5}, Ljava/lang/Math;->min(FF)F

    .line 21
    .line 22
    .line 23
    move-result v7

    .line 24
    invoke-static {v4, v1}, Ljava/lang/Math;->max(FF)F

    .line 25
    .line 26
    .line 27
    move-result v8

    .line 28
    invoke-static {v2, v5}, Ljava/lang/Math;->max(FF)F

    .line 29
    .line 30
    .line 31
    move-result v9

    .line 32
    invoke-static {v4, v1}, Ljava/lang/Math;->max(FF)F

    .line 33
    .line 34
    .line 35
    move-result v10

    .line 36
    iget-object v11, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 37
    .line 38
    move-object/from16 v6, p1

    .line 39
    .line 40
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v2, v5}, Ljava/lang/Math;->min(FF)F

    .line 44
    .line 45
    .line 46
    move-result v13

    .line 47
    invoke-static {v4, v1}, Ljava/lang/Math;->min(FF)F

    .line 48
    .line 49
    .line 50
    move-result v14

    .line 51
    invoke-static {v2, v5}, Ljava/lang/Math;->min(FF)F

    .line 52
    .line 53
    .line 54
    move-result v15

    .line 55
    invoke-static {v4, v1}, Ljava/lang/Math;->max(FF)F

    .line 56
    .line 57
    .line 58
    move-result v16

    .line 59
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 60
    .line 61
    move-object/from16 v12, p1

    .line 62
    .line 63
    move-object/from16 v17, v1

    .line 64
    .line 65
    invoke-virtual/range {v12 .. v17}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final OooO0oO(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO00o:[F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget v3, v0, v1

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    aget v4, v0, v1

    .line 8
    .line 9
    array-length v2, v0

    .line 10
    add-int/lit8 v2, v2, -0x2

    .line 11
    .line 12
    aget v5, v0, v2

    .line 13
    .line 14
    array-length v2, v0

    .line 15
    sub-int/2addr v2, v1

    .line 16
    aget v6, v0, v2

    .line 17
    .line 18
    iget-object v7, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 19
    .line 20
    move-object v2, p1

    .line 21
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final OooO0oo(Landroid/graphics/Canvas;FF)V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO00o:[F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget v1, v0, v1

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    aget v3, v0, v2

    .line 8
    .line 9
    array-length v4, v0

    .line 10
    add-int/lit8 v4, v4, -0x2

    .line 11
    .line 12
    aget v4, v0, v4

    .line 13
    .line 14
    array-length v5, v0

    .line 15
    sub-int/2addr v5, v2

    .line 16
    aget v0, v0, v5

    .line 17
    .line 18
    sub-float v2, v1, v4

    .line 19
    .line 20
    float-to-double v5, v2

    .line 21
    sub-float v2, v3, v0

    .line 22
    .line 23
    float-to-double v7, v2

    .line 24
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->hypot(DD)D

    .line 25
    .line 26
    .line 27
    move-result-wide v5

    .line 28
    double-to-float v2, v5

    .line 29
    sub-float v5, p2, v1

    .line 30
    .line 31
    sub-float/2addr v4, v1

    .line 32
    mul-float v5, v5, v4

    .line 33
    .line 34
    sub-float v6, p3, v3

    .line 35
    .line 36
    sub-float/2addr v0, v3

    .line 37
    mul-float v6, v6, v0

    .line 38
    .line 39
    add-float/2addr v5, v6

    .line 40
    mul-float v6, v2, v2

    .line 41
    .line 42
    div-float/2addr v5, v6

    .line 43
    mul-float v4, v4, v5

    .line 44
    .line 45
    add-float v9, v1, v4

    .line 46
    .line 47
    mul-float v5, v5, v0

    .line 48
    .line 49
    add-float v10, v3, v5

    .line 50
    .line 51
    new-instance v5, Landroid/graphics/Path;

    .line 52
    .line 53
    invoke-direct {v5}, Landroid/graphics/Path;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v5, p2, p3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v5, v9, v10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 60
    .line 61
    .line 62
    sub-float v0, v9, p2

    .line 63
    .line 64
    float-to-double v0, v0

    .line 65
    sub-float v3, v10, p3

    .line 66
    .line 67
    float-to-double v3, v3

    .line 68
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->hypot(DD)D

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    double-to-float v0, v0

    .line 73
    new-instance v1, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    const-string v3, ""

    .line 79
    .line 80
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const/high16 v3, 0x42c80000    # 100.0f

    .line 84
    .line 85
    mul-float v4, v0, v3

    .line 86
    .line 87
    div-float/2addr v4, v2

    .line 88
    float-to-int v2, v4

    .line 89
    int-to-float v2, v2

    .line 90
    div-float/2addr v2, v3

    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 99
    .line 100
    invoke-virtual {p0, v4, v1}, Lcom/ninja/engine/m7$OooO0o;->OooOOO0(Ljava/lang/String;Landroid/graphics/Paint;)V

    .line 101
    .line 102
    .line 103
    const/high16 v1, 0x40000000    # 2.0f

    .line 104
    .line 105
    div-float/2addr v0, v1

    .line 106
    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOo:Landroid/graphics/Rect;

    .line 107
    .line 108
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    div-int/lit8 v1, v1, 0x2

    .line 113
    .line 114
    int-to-float v1, v1

    .line 115
    sub-float v6, v0, v1

    .line 116
    .line 117
    const/high16 v7, -0x3e600000    # -20.0f

    .line 118
    .line 119
    iget-object v8, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oo:Landroid/graphics/Paint;

    .line 120
    .line 121
    move-object v3, p1

    .line 122
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawTextOnPath(Ljava/lang/String;Landroid/graphics/Path;FFLandroid/graphics/Paint;)V

    .line 123
    .line 124
    .line 125
    iget-object v11, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 126
    .line 127
    move-object v6, p1

    .line 128
    move v7, p2

    .line 129
    move v8, p3

    .line 130
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method public final OooOO0(Landroid/graphics/Canvas;Lcom/ninja/engine/Z6;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    const/16 v2, 0x32

    .line 9
    .line 10
    if-gt v1, v2, :cond_0

    .line 11
    .line 12
    int-to-float v3, v1

    .line 13
    int-to-float v2, v2

    .line 14
    div-float/2addr v3, v2

    .line 15
    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooOO0:[F

    .line 16
    .line 17
    invoke-virtual {p2, v3, v2, v0}, Lcom/ninja/engine/Z6;->OooO0oO(F[FI)V

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooOO0:[F

    .line 23
    .line 24
    aget v4, v3, v0

    .line 25
    .line 26
    const/4 v5, 0x1

    .line 27
    aget v3, v3, v5

    .line 28
    .line 29
    invoke-virtual {v2, v4, v3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    .line 33
    .line 34
    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooOO0:[F

    .line 35
    .line 36
    const/4 v4, 0x2

    .line 37
    aget v4, v3, v4

    .line 38
    .line 39
    const/4 v5, 0x3

    .line 40
    aget v3, v3, v5

    .line 41
    .line 42
    invoke-virtual {v2, v4, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    .line 46
    .line 47
    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooOO0:[F

    .line 48
    .line 49
    const/4 v4, 0x4

    .line 50
    aget v4, v3, v4

    .line 51
    .line 52
    const/4 v5, 0x5

    .line 53
    aget v3, v3, v5

    .line 54
    .line 55
    invoke-virtual {v2, v4, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    .line 59
    .line 60
    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0o;->OooOO0:[F

    .line 61
    .line 62
    const/4 v4, 0x6

    .line 63
    aget v4, v3, v4

    .line 64
    .line 65
    const/4 v5, 0x7

    .line 66
    aget v3, v3, v5

    .line 67
    .line 68
    invoke-virtual {v2, v4, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 69
    .line 70
    .line 71
    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    .line 72
    .line 73
    invoke-virtual {v2}, Landroid/graphics/Path;->close()V

    .line 74
    .line 75
    .line 76
    add-int/lit8 v1, v1, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    .line 80
    .line 81
    const/high16 v0, 0x44000000    # 512.0f

    .line 82
    .line 83
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 84
    .line 85
    .line 86
    const/high16 p2, 0x40000000    # 2.0f

    .line 87
    .line 88
    invoke-virtual {p1, p2, p2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 89
    .line 90
    .line 91
    iget-object p2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    .line 92
    .line 93
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    .line 94
    .line 95
    invoke-virtual {p1, p2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 96
    .line 97
    .line 98
    const/high16 p2, -0x40000000    # -2.0f

    .line 99
    .line 100
    invoke-virtual {p1, p2, p2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 101
    .line 102
    .line 103
    iget-object p2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    .line 104
    .line 105
    const/high16 v0, -0x10000

    .line 106
    .line 107
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 108
    .line 109
    .line 110
    iget-object p2, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    .line 111
    .line 112
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0o;->OooO0o0:Landroid/graphics/Paint;

    .line 113
    .line 114
    invoke-virtual {p1, p2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method public final OooOO0O(Landroid/graphics/Canvas;IILcom/ninja/engine/Z6;)V
    .locals 19

    move-object/from16 v6, p0

    move-object/from16 v7, p1

    move/from16 v8, p2

    move-object/from16 v9, p4

    .line 1
    iget-object v0, v9, Lcom/ninja/engine/Z6;->OooO0O0:Landroid/view/View;

    const/4 v10, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    iget-object v1, v9, Lcom/ninja/engine/Z6;->OooO0O0:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    move v11, v0

    move v12, v1

    goto :goto_0

    :cond_0
    const/4 v11, 0x0

    const/4 v12, 0x0

    :goto_0
    const/4 v13, 0x1

    const/4 v14, 0x1

    :goto_1
    add-int/lit8 v0, p3, -0x1

    const/4 v15, 0x2

    if-ge v14, v0, :cond_9

    const/4 v0, 0x4

    if-ne v8, v0, :cond_1

    iget-object v1, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0O0:[I

    add-int/lit8 v2, v14, -0x1

    aget v1, v1, v2

    if-nez v1, :cond_1

    goto/16 :goto_5

    :cond_1
    iget-object v1, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0OO:[F

    mul-int/lit8 v2, v14, 0x2

    aget v5, v1, v2

    add-int/2addr v2, v13

    aget v4, v1, v2

    iget-object v1, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    iget-object v1, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    const/high16 v2, 0x41200000    # 10.0f

    add-float v3, v4, v2

    invoke-virtual {v1, v5, v3}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object v1, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    add-float v3, v5, v2

    invoke-virtual {v1, v3, v4}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object v1, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    sub-float v3, v4, v2

    invoke-virtual {v1, v5, v3}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object v1, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    sub-float v2, v5, v2

    invoke-virtual {v1, v2, v4}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object v1, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    invoke-virtual {v1}, Landroid/graphics/Path;->close()V

    add-int/lit8 v1, v14, -0x1

    invoke-virtual {v9, v1}, Lcom/ninja/engine/Z6;->OooOo0o(I)Lcom/ninja/engine/n7;

    const/16 v16, 0x0

    if-ne v8, v0, :cond_5

    iget-object v0, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0O0:[I

    aget v0, v0, v1

    if-ne v0, v13, :cond_3

    sub-float v0, v5, v16

    sub-float v1, v4, v16

    invoke-virtual {v6, v7, v0, v1}, Lcom/ninja/engine/m7$OooO0o;->OooO0oo(Landroid/graphics/Canvas;FF)V

    :cond_2
    :goto_2
    move/from16 v17, v4

    move/from16 v18, v5

    goto :goto_3

    :cond_3
    if-nez v0, :cond_4

    sub-float v0, v5, v16

    sub-float v1, v4, v16

    invoke-virtual {v6, v7, v0, v1}, Lcom/ninja/engine/m7$OooO0o;->OooO0o(Landroid/graphics/Canvas;FF)V

    goto :goto_2

    :cond_4
    if-ne v0, v15, :cond_2

    sub-float v2, v5, v16

    sub-float v3, v4, v16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v17, v4

    move v4, v11

    move/from16 v18, v5

    move v5, v12

    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/m7$OooO0o;->OooO(Landroid/graphics/Canvas;FFII)V

    :goto_3
    iget-object v0, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    iget-object v1, v6, Lcom/ninja/engine/m7$OooO0o;->OooO:Landroid/graphics/Paint;

    invoke-virtual {v7, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    goto :goto_4

    :cond_5
    move/from16 v17, v4

    move/from16 v18, v5

    :goto_4
    if-ne v8, v15, :cond_6

    sub-float v5, v18, v16

    sub-float v4, v17, v16

    invoke-virtual {v6, v7, v5, v4}, Lcom/ninja/engine/m7$OooO0o;->OooO0oo(Landroid/graphics/Canvas;FF)V

    :cond_6
    const/4 v0, 0x3

    if-ne v8, v0, :cond_7

    sub-float v5, v18, v16

    sub-float v4, v17, v16

    invoke-virtual {v6, v7, v5, v4}, Lcom/ninja/engine/m7$OooO0o;->OooO0o(Landroid/graphics/Canvas;FF)V

    :cond_7
    const/4 v0, 0x6

    if-ne v8, v0, :cond_8

    sub-float v2, v18, v16

    sub-float v3, v17, v16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move v4, v11

    move v5, v12

    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/m7$OooO0o;->OooO(Landroid/graphics/Canvas;FFII)V

    :cond_8
    iget-object v0, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0Oo:Landroid/graphics/Path;

    iget-object v1, v6, Lcom/ninja/engine/m7$OooO0o;->OooO:Landroid/graphics/Paint;

    invoke-virtual {v7, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :goto_5
    add-int/lit8 v14, v14, 0x1

    goto/16 :goto_1

    :cond_9
    iget-object v0, v6, Lcom/ninja/engine/m7$OooO0o;->OooO00o:[F

    array-length v1, v0

    if-le v1, v13, :cond_a

    aget v1, v0, v10

    aget v0, v0, v13

    iget-object v2, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0o:Landroid/graphics/Paint;

    const/high16 v3, 0x41000000    # 8.0f

    invoke-virtual {v7, v1, v0, v3, v2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    iget-object v0, v6, Lcom/ninja/engine/m7$OooO0o;->OooO00o:[F

    array-length v1, v0

    sub-int/2addr v1, v15

    aget v1, v0, v1

    array-length v2, v0

    sub-int/2addr v2, v13

    aget v0, v0, v2

    iget-object v2, v6, Lcom/ninja/engine/m7$OooO0o;->OooO0o:Landroid/graphics/Paint;

    invoke-virtual {v7, v1, v0, v3, v2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    :cond_a
    return-void
.end method

.method public final OooOO0o(Landroid/graphics/Canvas;FFFF)V
    .locals 13

    .line 1
    move-object v0, p0

    .line 2
    iget-object v6, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 3
    .line 4
    move-object v1, p1

    .line 5
    move v2, p2

    .line 6
    move/from16 v3, p3

    .line 7
    .line 8
    move/from16 v4, p4

    .line 9
    .line 10
    move/from16 v5, p5

    .line 11
    .line 12
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 13
    .line 14
    .line 15
    iget-object v12, v0, Lcom/ninja/engine/m7$OooO0o;->OooO0oO:Landroid/graphics/Paint;

    .line 16
    .line 17
    move-object v7, p1

    .line 18
    move v8, p2

    .line 19
    move/from16 v9, p3

    .line 20
    .line 21
    move/from16 v10, p4

    .line 22
    .line 23
    move/from16 v11, p5

    .line 24
    .line 25
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public OooOOO0(Ljava/lang/String;Landroid/graphics/Paint;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0o;->OooOOo:Landroid/graphics/Rect;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {p2, p1, v2, v0, v1}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
