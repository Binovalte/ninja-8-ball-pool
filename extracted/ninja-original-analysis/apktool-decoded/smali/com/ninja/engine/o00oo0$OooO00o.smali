.class public Lcom/ninja/engine/o00oo0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00oo0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# static fields
.field public static final OooOOoo:Ljava/lang/String; = "Arc"

.field public static final OooOo0:D = 0.001

.field public static OooOo00:[D


# instance fields
.field public OooO:D

.field public OooO00o:[D

.field public OooO0O0:D

.field public OooO0OO:D

.field public OooO0Oo:D

.field public OooO0o:D

.field public OooO0o0:D

.field public OooO0oO:D

.field public OooO0oo:D

.field public OooOO0:D

.field public OooOO0O:D

.field public OooOO0o:D

.field public OooOOO:D

.field public OooOOO0:D

.field public OooOOOO:D

.field public OooOOOo:D

.field public OooOOo:Z

.field public OooOOo0:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x5b

    .line 2
    .line 3
    new-array v0, v0, [D

    .line 4
    .line 5
    sput-object v0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOo00:[D

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(IDDDDDD)V
    .locals 19

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    move/from16 v0, p1

    .line 4
    .line 5
    move-wide/from16 v1, p2

    .line 6
    .line 7
    move-wide/from16 v3, p4

    .line 8
    .line 9
    move-wide/from16 v5, p6

    .line 10
    .line 11
    move-wide/from16 v7, p8

    .line 12
    .line 13
    move-wide/from16 v10, p10

    .line 14
    .line 15
    move-wide/from16 v12, p12

    .line 16
    .line 17
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    const/4 v14, 0x0

    .line 21
    iput-boolean v14, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    .line 22
    .line 23
    sub-double v14, v10, v5

    .line 24
    .line 25
    sub-double v10, v12, v7

    .line 26
    .line 27
    const/4 v12, 0x1

    .line 28
    if-eq v0, v12, :cond_3

    .line 29
    .line 30
    const/4 v13, 0x4

    .line 31
    const-wide/16 v17, 0x0

    .line 32
    .line 33
    if-eq v0, v13, :cond_2

    .line 34
    .line 35
    const/4 v13, 0x5

    .line 36
    if-eq v0, v13, :cond_1

    .line 37
    .line 38
    const/4 v13, 0x0

    .line 39
    :cond_0
    :goto_0
    iput-boolean v13, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo0:Z

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    const/4 v13, 0x0

    .line 43
    cmpg-double v16, v10, v17

    .line 44
    .line 45
    if-gez v16, :cond_0

    .line 46
    .line 47
    :goto_1
    const/4 v13, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 v13, 0x0

    .line 50
    cmpl-double v16, v10, v17

    .line 51
    .line 52
    if-lez v16, :cond_0

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    iput-boolean v12, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo0:Z

    .line 56
    .line 57
    :goto_2
    iput-wide v1, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    .line 58
    .line 59
    iput-wide v3, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 60
    .line 61
    const-wide/high16 v16, 0x3ff0000000000000L    # 1.0

    .line 62
    .line 63
    sub-double v1, v3, v1

    .line 64
    .line 65
    div-double v1, v16, v1

    .line 66
    .line 67
    iput-wide v1, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO:D

    .line 68
    .line 69
    const/4 v1, 0x3

    .line 70
    if-ne v1, v0, :cond_4

    .line 71
    .line 72
    iput-boolean v12, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    .line 73
    .line 74
    :cond_4
    iget-boolean v0, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    .line 75
    .line 76
    if-nez v0, :cond_a

    .line 77
    .line 78
    invoke-static {v14, v15}, Ljava/lang/Math;->abs(D)D

    .line 79
    .line 80
    .line 81
    move-result-wide v0

    .line 82
    const-wide v2, 0x3f50624dd2f1a9fcL    # 0.001

    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    cmpg-double v4, v0, v2

    .line 88
    .line 89
    if-ltz v4, :cond_a

    .line 90
    .line 91
    invoke-static {v10, v11}, Ljava/lang/Math;->abs(D)D

    .line 92
    .line 93
    .line 94
    move-result-wide v0

    .line 95
    cmpg-double v4, v0, v2

    .line 96
    .line 97
    if-gez v4, :cond_5

    .line 98
    .line 99
    goto :goto_7

    .line 100
    :cond_5
    const/16 v0, 0x65

    .line 101
    .line 102
    new-array v0, v0, [D

    .line 103
    .line 104
    iput-object v0, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO00o:[D

    .line 105
    .line 106
    iget-boolean v0, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo0:Z

    .line 107
    .line 108
    const/4 v1, -0x1

    .line 109
    if-eqz v0, :cond_6

    .line 110
    .line 111
    const/4 v2, -0x1

    .line 112
    goto :goto_3

    .line 113
    :cond_6
    const/4 v2, 0x1

    .line 114
    :goto_3
    int-to-double v2, v2

    .line 115
    mul-double v14, v14, v2

    .line 116
    .line 117
    iput-wide v14, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0:D

    .line 118
    .line 119
    if-eqz v0, :cond_7

    .line 120
    .line 121
    goto :goto_4

    .line 122
    :cond_7
    const/4 v12, -0x1

    .line 123
    :goto_4
    int-to-double v1, v12

    .line 124
    mul-double v10, v10, v1

    .line 125
    .line 126
    iput-wide v10, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O:D

    .line 127
    .line 128
    if-eqz v0, :cond_8

    .line 129
    .line 130
    move-wide/from16 v1, p10

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_8
    move-wide v1, v5

    .line 134
    :goto_5
    iput-wide v1, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0o:D

    .line 135
    .line 136
    if-eqz v0, :cond_9

    .line 137
    .line 138
    move-wide v0, v7

    .line 139
    goto :goto_6

    .line 140
    :cond_9
    move-wide/from16 v0, p12

    .line 141
    .line 142
    :goto_6
    iput-wide v0, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOO0:D

    .line 143
    .line 144
    move-object/from16 v0, p0

    .line 145
    .line 146
    move-wide/from16 v1, p6

    .line 147
    .line 148
    move-wide/from16 v3, p8

    .line 149
    .line 150
    move-wide/from16 v5, p10

    .line 151
    .line 152
    move-wide/from16 v7, p12

    .line 153
    .line 154
    invoke-virtual/range {v0 .. v8}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO00o(DDDD)V

    .line 155
    .line 156
    .line 157
    iget-wide v0, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0O0:D

    .line 158
    .line 159
    iget-wide v2, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO:D

    .line 160
    .line 161
    mul-double v0, v0, v2

    .line 162
    .line 163
    iput-wide v0, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOO:D

    .line 164
    .line 165
    return-void

    .line 166
    :cond_a
    :goto_7
    iput-boolean v12, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    .line 167
    .line 168
    iput-wide v5, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o0:D

    .line 169
    .line 170
    move-wide/from16 v0, p10

    .line 171
    .line 172
    move-wide v2, v10

    .line 173
    iput-wide v0, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o:D

    .line 174
    .line 175
    iput-wide v7, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oO:D

    .line 176
    .line 177
    move-wide/from16 v0, p12

    .line 178
    .line 179
    iput-wide v0, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oo:D

    .line 180
    .line 181
    invoke-static {v2, v3, v14, v15}, Ljava/lang/Math;->hypot(DD)D

    .line 182
    .line 183
    .line 184
    move-result-wide v0

    .line 185
    iput-wide v0, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0O0:D

    .line 186
    .line 187
    iget-wide v4, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO:D

    .line 188
    .line 189
    mul-double v0, v0, v4

    .line 190
    .line 191
    iput-wide v0, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOO:D

    .line 192
    .line 193
    iget-wide v0, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 194
    .line 195
    iget-wide v4, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    .line 196
    .line 197
    sub-double v6, v0, v4

    .line 198
    .line 199
    div-double/2addr v14, v6

    .line 200
    iput-wide v14, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0o:D

    .line 201
    .line 202
    sub-double/2addr v0, v4

    .line 203
    div-double v10, v2, v0

    .line 204
    .line 205
    iput-wide v10, v9, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOO0:D

    .line 206
    .line 207
    return-void
.end method


# virtual methods
.method public OooO()D
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOO0:D

    .line 2
    .line 3
    iget-wide v2, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O:D

    .line 4
    .line 5
    iget-wide v4, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOOo:D

    .line 6
    .line 7
    mul-double v2, v2, v4

    .line 8
    .line 9
    add-double/2addr v0, v2

    .line 10
    return-wide v0
.end method

.method public final OooO00o(DDDD)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sub-double v1, p5, p1

    .line 4
    .line 5
    sub-double v3, p3, p7

    .line 6
    .line 7
    const/4 v8, 0x0

    .line 8
    const-wide/16 v9, 0x0

    .line 9
    .line 10
    const-wide/16 v11, 0x0

    .line 11
    .line 12
    const-wide/16 v13, 0x0

    .line 13
    .line 14
    :goto_0
    sget-object v15, Lcom/ninja/engine/o00oo0$OooO00o;->OooOo00:[D

    .line 15
    .line 16
    array-length v7, v15

    .line 17
    if-ge v8, v7, :cond_1

    .line 18
    .line 19
    const-wide v16, 0x4056800000000000L    # 90.0

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    int-to-double v5, v8

    .line 25
    mul-double v5, v5, v16

    .line 26
    .line 27
    array-length v7, v15

    .line 28
    add-int/lit8 v7, v7, -0x1

    .line 29
    .line 30
    move-wide/from16 p4, v9

    .line 31
    .line 32
    int-to-double v9, v7

    .line 33
    div-double/2addr v5, v9

    .line 34
    invoke-static {v5, v6}, Ljava/lang/Math;->toRadians(D)D

    .line 35
    .line 36
    .line 37
    move-result-wide v5

    .line 38
    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    .line 39
    .line 40
    .line 41
    move-result-wide v9

    .line 42
    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    .line 43
    .line 44
    .line 45
    move-result-wide v5

    .line 46
    mul-double v9, v9, v1

    .line 47
    .line 48
    mul-double v5, v5, v3

    .line 49
    .line 50
    if-lez v8, :cond_0

    .line 51
    .line 52
    sub-double v11, v9, v11

    .line 53
    .line 54
    sub-double v13, v5, v13

    .line 55
    .line 56
    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->hypot(DD)D

    .line 57
    .line 58
    .line 59
    move-result-wide v11

    .line 60
    move-wide/from16 v13, p4

    .line 61
    .line 62
    add-double/2addr v11, v13

    .line 63
    sget-object v7, Lcom/ninja/engine/o00oo0$OooO00o;->OooOo00:[D

    .line 64
    .line 65
    aput-wide v11, v7, v8

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_0
    move-wide/from16 v13, p4

    .line 69
    .line 70
    move-wide v11, v13

    .line 71
    :goto_1
    add-int/lit8 v8, v8, 0x1

    .line 72
    .line 73
    move-wide v13, v5

    .line 74
    move-wide/from16 v18, v9

    .line 75
    .line 76
    move-wide v9, v11

    .line 77
    move-wide/from16 v11, v18

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    move-wide v13, v9

    .line 81
    iput-wide v13, v0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0O0:D

    .line 82
    .line 83
    const/4 v1, 0x0

    .line 84
    :goto_2
    sget-object v2, Lcom/ninja/engine/o00oo0$OooO00o;->OooOo00:[D

    .line 85
    .line 86
    array-length v3, v2

    .line 87
    if-ge v1, v3, :cond_2

    .line 88
    .line 89
    aget-wide v3, v2, v1

    .line 90
    .line 91
    div-double/2addr v3, v13

    .line 92
    aput-wide v3, v2, v1

    .line 93
    .line 94
    add-int/lit8 v1, v1, 0x1

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_2
    const/4 v7, 0x0

    .line 98
    :goto_3
    iget-object v1, v0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO00o:[D

    .line 99
    .line 100
    array-length v2, v1

    .line 101
    if-ge v7, v2, :cond_5

    .line 102
    .line 103
    int-to-double v2, v7

    .line 104
    array-length v1, v1

    .line 105
    add-int/lit8 v1, v1, -0x1

    .line 106
    .line 107
    int-to-double v4, v1

    .line 108
    div-double/2addr v2, v4

    .line 109
    sget-object v1, Lcom/ninja/engine/o00oo0$OooO00o;->OooOo00:[D

    .line 110
    .line 111
    invoke-static {v1, v2, v3}, Ljava/util/Arrays;->binarySearch([DD)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-ltz v1, :cond_3

    .line 116
    .line 117
    iget-object v2, v0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO00o:[D

    .line 118
    .line 119
    int-to-double v3, v1

    .line 120
    sget-object v1, Lcom/ninja/engine/o00oo0$OooO00o;->OooOo00:[D

    .line 121
    .line 122
    array-length v1, v1

    .line 123
    add-int/lit8 v1, v1, -0x1

    .line 124
    .line 125
    int-to-double v5, v1

    .line 126
    div-double/2addr v3, v5

    .line 127
    aput-wide v3, v2, v7

    .line 128
    .line 129
    const-wide/16 v4, 0x0

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_3
    const/4 v4, -0x1

    .line 133
    if-ne v1, v4, :cond_4

    .line 134
    .line 135
    iget-object v1, v0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO00o:[D

    .line 136
    .line 137
    const-wide/16 v4, 0x0

    .line 138
    .line 139
    aput-wide v4, v1, v7

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_4
    const-wide/16 v4, 0x0

    .line 143
    .line 144
    neg-int v1, v1

    .line 145
    add-int/lit8 v6, v1, -0x2

    .line 146
    .line 147
    add-int/lit8 v1, v1, -0x1

    .line 148
    .line 149
    int-to-double v8, v6

    .line 150
    sget-object v10, Lcom/ninja/engine/o00oo0$OooO00o;->OooOo00:[D

    .line 151
    .line 152
    aget-wide v11, v10, v6

    .line 153
    .line 154
    sub-double/2addr v2, v11

    .line 155
    aget-wide v13, v10, v1

    .line 156
    .line 157
    sub-double/2addr v13, v11

    .line 158
    div-double/2addr v2, v13

    .line 159
    add-double/2addr v8, v2

    .line 160
    array-length v1, v10

    .line 161
    add-int/lit8 v1, v1, -0x1

    .line 162
    .line 163
    int-to-double v1, v1

    .line 164
    div-double/2addr v8, v1

    .line 165
    iget-object v1, v0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO00o:[D

    .line 166
    .line 167
    aput-wide v8, v1, v7

    .line 168
    .line 169
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_5
    return-void
.end method

.method public OooO0O0()D
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0:D

    .line 2
    .line 3
    iget-wide v2, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOOo:D

    .line 4
    .line 5
    mul-double v0, v0, v2

    .line 6
    .line 7
    iget-wide v2, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O:D

    .line 8
    .line 9
    neg-double v2, v2

    .line 10
    iget-wide v4, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOOO:D

    .line 11
    .line 12
    mul-double v2, v2, v4

    .line 13
    .line 14
    iget-wide v4, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOO:D

    .line 15
    .line 16
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->hypot(DD)D

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    div-double/2addr v4, v2

    .line 21
    iget-boolean v2, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo0:Z

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    neg-double v0, v0

    .line 26
    :cond_0
    mul-double v0, v0, v4

    .line 27
    .line 28
    return-wide v0
.end method

.method public OooO0OO()D
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0:D

    .line 2
    .line 3
    iget-wide v2, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOOo:D

    .line 4
    .line 5
    mul-double v0, v0, v2

    .line 6
    .line 7
    iget-wide v2, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O:D

    .line 8
    .line 9
    neg-double v2, v2

    .line 10
    iget-wide v4, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOOO:D

    .line 11
    .line 12
    mul-double v2, v2, v4

    .line 13
    .line 14
    iget-wide v4, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOO:D

    .line 15
    .line 16
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->hypot(DD)D

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    div-double/2addr v4, v0

    .line 21
    iget-boolean v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo0:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    neg-double v0, v2

    .line 26
    mul-double v0, v0, v4

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    mul-double v0, v2, v4

    .line 30
    .line 31
    :goto_0
    return-wide v0
.end method

.method public OooO0Oo(D)D
    .locals 0

    .line 1
    iget-wide p1, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0o:D

    .line 2
    .line 3
    return-wide p1
.end method

.method public OooO0o(D)D
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    .line 2
    .line 3
    sub-double/2addr p1, v0

    .line 4
    iget-wide v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO:D

    .line 5
    .line 6
    mul-double p1, p1, v0

    .line 7
    .line 8
    iget-wide v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o0:D

    .line 9
    .line 10
    iget-wide v2, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o:D

    .line 11
    .line 12
    sub-double/2addr v2, v0

    .line 13
    mul-double p1, p1, v2

    .line 14
    .line 15
    add-double/2addr v0, p1

    .line 16
    return-wide v0
.end method

.method public OooO0o0(D)D
    .locals 0

    .line 1
    iget-wide p1, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOO0:D

    .line 2
    .line 3
    return-wide p1
.end method

.method public OooO0oO(D)D
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    .line 2
    .line 3
    sub-double/2addr p1, v0

    .line 4
    iget-wide v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO:D

    .line 5
    .line 6
    mul-double p1, p1, v0

    .line 7
    .line 8
    iget-wide v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oO:D

    .line 9
    .line 10
    iget-wide v2, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oo:D

    .line 11
    .line 12
    sub-double/2addr v2, v0

    .line 13
    mul-double p1, p1, v2

    .line 14
    .line 15
    add-double/2addr v0, p1

    .line 16
    return-wide v0
.end method

.method public OooO0oo()D
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0o:D

    .line 2
    .line 3
    iget-wide v2, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0:D

    .line 4
    .line 5
    iget-wide v4, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOOO:D

    .line 6
    .line 7
    mul-double v2, v2, v4

    .line 8
    .line 9
    add-double/2addr v0, v2

    .line 10
    return-wide v0
.end method

.method public OooOO0(D)D
    .locals 6

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmpg-double v2, p1, v0

    .line 4
    .line 5
    if-gtz v2, :cond_0

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 9
    .line 10
    cmpl-double v2, p1, v0

    .line 11
    .line 12
    if-ltz v2, :cond_1

    .line 13
    .line 14
    return-wide v0

    .line 15
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO00o:[D

    .line 16
    .line 17
    array-length v1, v0

    .line 18
    add-int/lit8 v1, v1, -0x1

    .line 19
    .line 20
    int-to-double v1, v1

    .line 21
    mul-double p1, p1, v1

    .line 22
    .line 23
    double-to-int v1, p1

    .line 24
    int-to-double v2, v1

    .line 25
    sub-double/2addr p1, v2

    .line 26
    aget-wide v2, v0, v1

    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    aget-wide v4, v0, v1

    .line 31
    .line 32
    sub-double/2addr v4, v2

    .line 33
    mul-double p1, p1, v4

    .line 34
    .line 35
    add-double/2addr v2, p1

    .line 36
    return-wide v2
.end method

.method public OooOO0O(D)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-wide v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 6
    .line 7
    sub-double/2addr v0, p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-wide v0, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    .line 10
    .line 11
    sub-double v0, p1, v0

    .line 12
    .line 13
    :goto_0
    iget-wide p1, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO:D

    .line 14
    .line 15
    mul-double v0, v0, p1

    .line 16
    .line 17
    const-wide p1, 0x3ff921fb54442d18L    # 1.5707963267948966

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0(D)D

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    mul-double v0, v0, p1

    .line 27
    .line 28
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide p1

    .line 32
    iput-wide p1, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOOO:D

    .line 33
    .line 34
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 35
    .line 36
    .line 37
    move-result-wide p1

    .line 38
    iput-wide p1, p0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOOo:D

    .line 39
    .line 40
    return-void
.end method
