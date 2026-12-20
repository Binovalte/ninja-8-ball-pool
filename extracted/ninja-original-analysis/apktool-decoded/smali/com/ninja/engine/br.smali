.class public final Lcom/ninja/engine/br;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/br;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/br;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/br;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/br;->OooO00o:Lcom/ninja/engine/br;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic OooO0OO(Lcom/ninja/engine/br;FFFFFFZZZZILjava/lang/Object;)Landroid/graphics/Path;
    .locals 14
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    move/from16 v0, p11

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x40

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const/4 v10, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move/from16 v10, p7

    .line 11
    .line 12
    :goto_0
    and-int/lit16 v1, v0, 0x80

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    const/4 v11, 0x1

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move/from16 v11, p8

    .line 19
    .line 20
    :goto_1
    and-int/lit16 v1, v0, 0x100

    .line 21
    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    const/4 v12, 0x1

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    move/from16 v12, p9

    .line 27
    .line 28
    :goto_2
    and-int/lit16 v0, v0, 0x200

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    const/4 v13, 0x1

    .line 33
    goto :goto_3

    .line 34
    :cond_3
    move/from16 v13, p10

    .line 35
    .line 36
    :goto_3
    move-object v3, p0

    .line 37
    move v4, p1

    .line 38
    move/from16 v5, p2

    .line 39
    .line 40
    move/from16 v6, p3

    .line 41
    .line 42
    move/from16 v7, p4

    .line 43
    .line 44
    move/from16 v8, p5

    .line 45
    .line 46
    move/from16 v9, p6

    .line 47
    .line 48
    invoke-virtual/range {v3 .. v13}, Lcom/ninja/engine/br;->OooO0O0(FFFFFFZZZZ)Landroid/graphics/Path;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    return-object v0
.end method


# virtual methods
.method public final OooO00o(FFFFFFFF)Landroid/graphics/Path;
    .locals 7
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    int-to-float v1, v1

    .line 8
    const/4 v2, 0x0

    .line 9
    cmpg-float v3, p5, v1

    .line 10
    .line 11
    if-gez v3, :cond_0

    .line 12
    .line 13
    const/4 p5, 0x0

    .line 14
    :cond_0
    cmpg-float v3, p6, v1

    .line 15
    .line 16
    if-gez v3, :cond_1

    .line 17
    .line 18
    const/4 p6, 0x0

    .line 19
    :cond_1
    cmpg-float v3, p7, v1

    .line 20
    .line 21
    if-gez v3, :cond_2

    .line 22
    .line 23
    const/4 p7, 0x0

    .line 24
    :cond_2
    cmpg-float v3, p8, v1

    .line 25
    .line 26
    if-gez v3, :cond_3

    .line 27
    .line 28
    const/4 p8, 0x0

    .line 29
    :cond_3
    sub-float v3, p3, p1

    .line 30
    .line 31
    sub-float/2addr p4, p2

    .line 32
    invoke-static {v3, p4}, Ljava/lang/Math;->min(FF)F

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    const/4 v5, 0x2

    .line 37
    int-to-float v5, v5

    .line 38
    div-float v5, v4, v5

    .line 39
    .line 40
    cmpl-float v6, p5, v5

    .line 41
    .line 42
    if-lez v6, :cond_4

    .line 43
    .line 44
    move p5, v5

    .line 45
    :cond_4
    cmpl-float v6, p6, v5

    .line 46
    .line 47
    if-lez v6, :cond_5

    .line 48
    .line 49
    move p6, v5

    .line 50
    :cond_5
    cmpl-float v6, p7, v5

    .line 51
    .line 52
    if-lez v6, :cond_6

    .line 53
    .line 54
    move p7, v5

    .line 55
    :cond_6
    cmpl-float v6, p8, v5

    .line 56
    .line 57
    if-lez v6, :cond_7

    .line 58
    .line 59
    move p8, v5

    .line 60
    :cond_7
    cmpg-float v6, p5, p6

    .line 61
    .line 62
    if-nez v6, :cond_8

    .line 63
    .line 64
    cmpg-float v6, p6, p7

    .line 65
    .line 66
    if-nez v6, :cond_8

    .line 67
    .line 68
    cmpg-float v6, p7, p8

    .line 69
    .line 70
    if-nez v6, :cond_8

    .line 71
    .line 72
    cmpg-float v5, p5, v5

    .line 73
    .line 74
    if-nez v5, :cond_8

    .line 75
    .line 76
    const/high16 p3, 0x40000000    # 2.0f

    .line 77
    .line 78
    div-float/2addr v4, p3

    .line 79
    add-float/2addr p1, v4

    .line 80
    add-float/2addr p2, v4

    .line 81
    sget-object p3, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 82
    .line 83
    invoke-virtual {v0, p1, p2, v4, p3}, Landroid/graphics/Path;->addCircle(FFFLandroid/graphics/Path$Direction;)V

    .line 84
    .line 85
    .line 86
    return-object v0

    .line 87
    :cond_8
    add-float/2addr p2, p6

    .line 88
    invoke-virtual {v0, p3, p2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 89
    .line 90
    .line 91
    cmpl-float p1, p6, v1

    .line 92
    .line 93
    if-lez p1, :cond_9

    .line 94
    .line 95
    neg-float p1, p6

    .line 96
    invoke-virtual {v0, v2, p1, p1, p1}, Landroid/graphics/Path;->rQuadTo(FFFF)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_9
    neg-float p1, p6

    .line 101
    invoke-virtual {v0, v2, p1}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, p1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 105
    .line 106
    .line 107
    :goto_0
    sub-float p1, v3, p6

    .line 108
    .line 109
    sub-float/2addr p1, p5

    .line 110
    neg-float p1, p1

    .line 111
    invoke-virtual {v0, p1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 112
    .line 113
    .line 114
    cmpl-float p1, p5, v1

    .line 115
    .line 116
    if-lez p1, :cond_a

    .line 117
    .line 118
    neg-float p1, p5

    .line 119
    invoke-virtual {v0, p1, v2, p1, p5}, Landroid/graphics/Path;->rQuadTo(FFFF)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_a
    neg-float p1, p5

    .line 124
    invoke-virtual {v0, p1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v2, p5}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 128
    .line 129
    .line 130
    :goto_1
    sub-float p1, p4, p5

    .line 131
    .line 132
    sub-float/2addr p1, p8

    .line 133
    invoke-virtual {v0, v2, p1}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 134
    .line 135
    .line 136
    cmpl-float p1, p8, v1

    .line 137
    .line 138
    if-lez p1, :cond_b

    .line 139
    .line 140
    invoke-virtual {v0, v2, p8, p8, p8}, Landroid/graphics/Path;->rQuadTo(FFFF)V

    .line 141
    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_b
    invoke-virtual {v0, v2, p8}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, p8, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 148
    .line 149
    .line 150
    :goto_2
    sub-float/2addr v3, p8

    .line 151
    sub-float/2addr v3, p7

    .line 152
    invoke-virtual {v0, v3, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 153
    .line 154
    .line 155
    cmpl-float p1, p7, v1

    .line 156
    .line 157
    if-lez p1, :cond_c

    .line 158
    .line 159
    neg-float p1, p7

    .line 160
    invoke-virtual {v0, p7, v2, p7, p1}, Landroid/graphics/Path;->rQuadTo(FFFF)V

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_c
    invoke-virtual {v0, p7, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 165
    .line 166
    .line 167
    neg-float p1, p7

    .line 168
    invoke-virtual {v0, v2, p1}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 169
    .line 170
    .line 171
    :goto_3
    sub-float/2addr p4, p7

    .line 172
    sub-float/2addr p4, p6

    .line 173
    neg-float p1, p4

    .line 174
    invoke-virtual {v0, v2, p1}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 178
    .line 179
    .line 180
    return-object v0
.end method

.method public final OooO0O0(FFFFFFZZZZ)Landroid/graphics/Path;
    .locals 5
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    int-to-float v1, v1

    .line 8
    const/4 v2, 0x0

    .line 9
    cmpg-float v3, p5, v1

    .line 10
    .line 11
    if-gez v3, :cond_0

    .line 12
    .line 13
    const/4 p5, 0x0

    .line 14
    :cond_0
    cmpg-float v1, p6, v1

    .line 15
    .line 16
    if-gez v1, :cond_1

    .line 17
    .line 18
    const/4 p6, 0x0

    .line 19
    :cond_1
    sub-float p1, p3, p1

    .line 20
    .line 21
    sub-float/2addr p4, p2

    .line 22
    const/4 v1, 0x2

    .line 23
    int-to-float v1, v1

    .line 24
    div-float v3, p1, v1

    .line 25
    .line 26
    cmpl-float v4, p5, v3

    .line 27
    .line 28
    if-lez v4, :cond_2

    .line 29
    .line 30
    move p5, v3

    .line 31
    :cond_2
    div-float v3, p4, v1

    .line 32
    .line 33
    cmpl-float v4, p6, v3

    .line 34
    .line 35
    if-lez v4, :cond_3

    .line 36
    .line 37
    move p6, v3

    .line 38
    :cond_3
    mul-float v3, v1, p5

    .line 39
    .line 40
    sub-float/2addr p1, v3

    .line 41
    mul-float v1, v1, p6

    .line 42
    .line 43
    sub-float/2addr p4, v1

    .line 44
    add-float/2addr p2, p6

    .line 45
    invoke-virtual {v0, p3, p2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 46
    .line 47
    .line 48
    neg-float p2, p6

    .line 49
    if-eqz p8, :cond_4

    .line 50
    .line 51
    neg-float p3, p5

    .line 52
    invoke-virtual {v0, v2, p2, p3, p2}, Landroid/graphics/Path;->rQuadTo(FFFF)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_4
    invoke-virtual {v0, v2, p2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 57
    .line 58
    .line 59
    neg-float p2, p5

    .line 60
    invoke-virtual {v0, p2, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 61
    .line 62
    .line 63
    :goto_0
    neg-float p2, p1

    .line 64
    invoke-virtual {v0, p2, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 65
    .line 66
    .line 67
    neg-float p2, p5

    .line 68
    if-eqz p7, :cond_5

    .line 69
    .line 70
    invoke-virtual {v0, p2, v2, p2, p6}, Landroid/graphics/Path;->rQuadTo(FFFF)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_5
    invoke-virtual {v0, p2, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v2, p6}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 78
    .line 79
    .line 80
    :goto_1
    invoke-virtual {v0, v2, p4}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 81
    .line 82
    .line 83
    if-eqz p10, :cond_6

    .line 84
    .line 85
    invoke-virtual {v0, v2, p6, p5, p6}, Landroid/graphics/Path;->rQuadTo(FFFF)V

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_6
    invoke-virtual {v0, v2, p6}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, p5, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 93
    .line 94
    .line 95
    :goto_2
    invoke-virtual {v0, p1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 96
    .line 97
    .line 98
    if-eqz p9, :cond_7

    .line 99
    .line 100
    neg-float p1, p6

    .line 101
    invoke-virtual {v0, p5, v2, p5, p1}, Landroid/graphics/Path;->rQuadTo(FFFF)V

    .line 102
    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_7
    invoke-virtual {v0, p5, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 106
    .line 107
    .line 108
    neg-float p1, p6

    .line 109
    invoke-virtual {v0, v2, p1}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 110
    .line 111
    .line 112
    :goto_3
    neg-float p1, p4

    .line 113
    invoke-virtual {v0, v2, p1}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 117
    .line 118
    .line 119
    return-object v0
.end method
