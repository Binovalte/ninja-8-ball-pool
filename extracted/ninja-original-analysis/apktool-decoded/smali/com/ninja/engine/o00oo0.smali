.class public Lcom/ninja/engine/o00oo0;
.super Lcom/ninja/engine/oO0o0ooo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o00oo0$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO:I = 0x3

.field public static final OooO0oO:I = 0x1

.field public static final OooO0oo:I = 0x2

.field public static final OooOO0:I = 0x4

.field public static final OooOO0O:I = 0x5

.field public static final OooOO0o:I = 0x0

.field public static final OooOOO:I = 0x2

.field public static final OooOOO0:I = 0x1

.field public static final OooOOOO:I = 0x3

.field public static final OooOOOo:I = 0x4

.field public static final OooOOo0:I = 0x5


# instance fields
.field public final OooO0Oo:[D

.field public OooO0o:Z

.field public OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;


# direct methods
.method public constructor <init>([I[D[[D)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-direct/range {p0 .. p0}, Lcom/ninja/engine/oO0o0ooo;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    iput-boolean v2, v0, Lcom/ninja/engine/o00oo0;->OooO0o:Z

    .line 10
    .line 11
    iput-object v1, v0, Lcom/ninja/engine/o00oo0;->OooO0Oo:[D

    .line 12
    .line 13
    array-length v3, v1

    .line 14
    sub-int/2addr v3, v2

    .line 15
    new-array v3, v3, [Lcom/ninja/engine/o00oo0$OooO00o;

    .line 16
    .line 17
    iput-object v3, v0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x1

    .line 22
    const/4 v6, 0x1

    .line 23
    :goto_0
    iget-object v7, v0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 24
    .line 25
    array-length v8, v7

    .line 26
    if-ge v4, v8, :cond_7

    .line 27
    .line 28
    aget v8, p1, v4

    .line 29
    .line 30
    const/4 v9, 0x3

    .line 31
    if-eqz v8, :cond_6

    .line 32
    .line 33
    if-eq v8, v2, :cond_5

    .line 34
    .line 35
    const/4 v10, 0x2

    .line 36
    if-eq v8, v10, :cond_4

    .line 37
    .line 38
    if-eq v8, v9, :cond_2

    .line 39
    .line 40
    const/4 v9, 0x4

    .line 41
    if-eq v8, v9, :cond_1

    .line 42
    .line 43
    const/4 v9, 0x5

    .line 44
    if-eq v8, v9, :cond_0

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_0
    const/4 v6, 0x5

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    const/4 v6, 0x4

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    if-ne v5, v2, :cond_3

    .line 52
    .line 53
    const/4 v5, 0x2

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const/4 v5, 0x1

    .line 56
    :goto_1
    move v6, v5

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/4 v5, 0x2

    .line 59
    const/4 v6, 0x2

    .line 60
    goto :goto_2

    .line 61
    :cond_5
    const/4 v5, 0x1

    .line 62
    const/4 v6, 0x1

    .line 63
    goto :goto_2

    .line 64
    :cond_6
    const/4 v6, 0x3

    .line 65
    :goto_2
    new-instance v22, Lcom/ninja/engine/o00oo0$OooO00o;

    .line 66
    .line 67
    aget-wide v10, v1, v4

    .line 68
    .line 69
    add-int/lit8 v23, v4, 0x1

    .line 70
    .line 71
    aget-wide v12, v1, v23

    .line 72
    .line 73
    aget-object v8, p3, v4

    .line 74
    .line 75
    aget-wide v14, v8, v3

    .line 76
    .line 77
    aget-wide v16, v8, v2

    .line 78
    .line 79
    aget-object v8, p3, v23

    .line 80
    .line 81
    aget-wide v18, v8, v3

    .line 82
    .line 83
    aget-wide v20, v8, v2

    .line 84
    .line 85
    move-object/from16 v8, v22

    .line 86
    .line 87
    move v9, v6

    .line 88
    invoke-direct/range {v8 .. v21}, Lcom/ninja/engine/o00oo0$OooO00o;-><init>(IDDDDDD)V

    .line 89
    .line 90
    .line 91
    aput-object v22, v7, v4

    .line 92
    .line 93
    move/from16 v4, v23

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_7
    return-void
.end method


# virtual methods
.method public OooO0OO(DI)D
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 7
    .line 8
    aget-object v2, v0, v1

    .line 9
    .line 10
    iget-wide v3, v2, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    .line 11
    .line 12
    cmpg-double v5, p1, v3

    .line 13
    .line 14
    if-gez v5, :cond_3

    .line 15
    .line 16
    sub-double/2addr p1, v3

    .line 17
    iget-boolean v0, v2, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    if-nez p3, :cond_0

    .line 22
    .line 23
    invoke-virtual {v2, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o(D)D

    .line 24
    .line 25
    .line 26
    move-result-wide v5

    .line 27
    iget-object p3, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 28
    .line 29
    aget-object p3, p3, v1

    .line 30
    .line 31
    invoke-virtual {p3, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo(D)D

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    :goto_0
    mul-double p1, p1, v0

    .line 36
    .line 37
    add-double/2addr v5, p1

    .line 38
    return-wide v5

    .line 39
    :cond_0
    invoke-virtual {v2, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oO(D)D

    .line 40
    .line 41
    .line 42
    move-result-wide v5

    .line 43
    iget-object p3, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 44
    .line 45
    aget-object p3, p3, v1

    .line 46
    .line 47
    invoke-virtual {p3, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o0(D)D

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {v2, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O(D)V

    .line 53
    .line 54
    .line 55
    if-nez p3, :cond_2

    .line 56
    .line 57
    iget-object p3, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 58
    .line 59
    aget-object p3, p3, v1

    .line 60
    .line 61
    invoke-virtual {p3}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oo()D

    .line 62
    .line 63
    .line 64
    move-result-wide v2

    .line 65
    iget-object p3, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 66
    .line 67
    aget-object p3, p3, v1

    .line 68
    .line 69
    invoke-virtual {p3}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0O0()D

    .line 70
    .line 71
    .line 72
    move-result-wide v0

    .line 73
    :goto_1
    mul-double p1, p1, v0

    .line 74
    .line 75
    add-double/2addr v2, p1

    .line 76
    return-wide v2

    .line 77
    :cond_2
    iget-object p3, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 78
    .line 79
    aget-object p3, p3, v1

    .line 80
    .line 81
    invoke-virtual {p3}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO()D

    .line 82
    .line 83
    .line 84
    move-result-wide v2

    .line 85
    iget-object p3, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 86
    .line 87
    aget-object p3, p3, v1

    .line 88
    .line 89
    invoke-virtual {p3}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO()D

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    goto :goto_1

    .line 94
    :cond_3
    array-length v2, v0

    .line 95
    add-int/lit8 v2, v2, -0x1

    .line 96
    .line 97
    aget-object v2, v0, v2

    .line 98
    .line 99
    iget-wide v2, v2, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 100
    .line 101
    cmpl-double v4, p1, v2

    .line 102
    .line 103
    if-lez v4, :cond_7

    .line 104
    .line 105
    array-length v1, v0

    .line 106
    add-int/lit8 v1, v1, -0x1

    .line 107
    .line 108
    aget-object v1, v0, v1

    .line 109
    .line 110
    iget-wide v1, v1, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 111
    .line 112
    sub-double/2addr p1, v1

    .line 113
    array-length v3, v0

    .line 114
    add-int/lit8 v3, v3, -0x1

    .line 115
    .line 116
    if-nez p3, :cond_4

    .line 117
    .line 118
    aget-object p3, v0, v3

    .line 119
    .line 120
    invoke-virtual {p3, v1, v2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o(D)D

    .line 121
    .line 122
    .line 123
    move-result-wide v4

    .line 124
    iget-object p3, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 125
    .line 126
    aget-object p3, p3, v3

    .line 127
    .line 128
    invoke-virtual {p3, v1, v2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo(D)D

    .line 129
    .line 130
    .line 131
    move-result-wide v0

    .line 132
    :goto_2
    mul-double p1, p1, v0

    .line 133
    .line 134
    add-double/2addr v4, p1

    .line 135
    return-wide v4

    .line 136
    :cond_4
    aget-object p3, v0, v3

    .line 137
    .line 138
    invoke-virtual {p3, v1, v2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oO(D)D

    .line 139
    .line 140
    .line 141
    move-result-wide v4

    .line 142
    iget-object p3, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 143
    .line 144
    aget-object p3, p3, v3

    .line 145
    .line 146
    invoke-virtual {p3, v1, v2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o0(D)D

    .line 147
    .line 148
    .line 149
    move-result-wide v0

    .line 150
    goto :goto_2

    .line 151
    :cond_5
    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 152
    .line 153
    aget-object v2, v0, v1

    .line 154
    .line 155
    iget-wide v2, v2, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    .line 156
    .line 157
    cmpg-double v4, p1, v2

    .line 158
    .line 159
    if-gez v4, :cond_6

    .line 160
    .line 161
    move-wide p1, v2

    .line 162
    goto :goto_3

    .line 163
    :cond_6
    array-length v2, v0

    .line 164
    add-int/lit8 v2, v2, -0x1

    .line 165
    .line 166
    aget-object v2, v0, v2

    .line 167
    .line 168
    iget-wide v2, v2, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 169
    .line 170
    cmpl-double v4, p1, v2

    .line 171
    .line 172
    if-lez v4, :cond_7

    .line 173
    .line 174
    array-length p1, v0

    .line 175
    add-int/lit8 p1, p1, -0x1

    .line 176
    .line 177
    aget-object p1, v0, p1

    .line 178
    .line 179
    iget-wide p1, p1, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 180
    .line 181
    :cond_7
    :goto_3
    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 182
    .line 183
    array-length v2, v0

    .line 184
    if-ge v1, v2, :cond_c

    .line 185
    .line 186
    aget-object v0, v0, v1

    .line 187
    .line 188
    iget-wide v2, v0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 189
    .line 190
    cmpg-double v4, p1, v2

    .line 191
    .line 192
    if-gtz v4, :cond_b

    .line 193
    .line 194
    iget-boolean v2, v0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    .line 195
    .line 196
    if-eqz v2, :cond_9

    .line 197
    .line 198
    if-nez p3, :cond_8

    .line 199
    .line 200
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o(D)D

    .line 201
    .line 202
    .line 203
    move-result-wide p1

    .line 204
    return-wide p1

    .line 205
    :cond_8
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oO(D)D

    .line 206
    .line 207
    .line 208
    move-result-wide p1

    .line 209
    return-wide p1

    .line 210
    :cond_9
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O(D)V

    .line 211
    .line 212
    .line 213
    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 214
    .line 215
    if-nez p3, :cond_a

    .line 216
    .line 217
    aget-object p1, p1, v1

    .line 218
    .line 219
    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oo()D

    .line 220
    .line 221
    .line 222
    move-result-wide p1

    .line 223
    return-wide p1

    .line 224
    :cond_a
    aget-object p1, p1, v1

    .line 225
    .line 226
    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO()D

    .line 227
    .line 228
    .line 229
    move-result-wide p1

    .line 230
    return-wide p1

    .line 231
    :cond_b
    add-int/lit8 v1, v1, 0x1

    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_c
    const-wide/high16 p1, 0x7ff8000000000000L    # Double.NaN

    .line 235
    .line 236
    return-wide p1
.end method

.method public OooO0Oo(D[D)V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o:Z

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v3, v0, v1

    iget-wide v4, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    cmpg-double v6, p1, v4

    if-gez v6, :cond_1

    sub-double/2addr p1, v4

    iget-boolean v0, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    if-eqz v0, :cond_0

    invoke-virtual {v3, v4, v5}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o(D)D

    move-result-wide v6

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0, v4, v5}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo(D)D

    move-result-wide v8

    mul-double v8, v8, p1

    add-double/2addr v6, v8

    aput-wide v6, p3, v1

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0, v4, v5}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oO(D)D

    move-result-wide v6

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0, v4, v5}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o0(D)D

    move-result-wide v0

    mul-double p1, p1, v0

    add-double/2addr v6, p1

    aput-wide v6, p3, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v3, v4, v5}, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O(D)V

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oo()D

    move-result-wide v3

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0O0()D

    move-result-wide v5

    mul-double v5, v5, p1

    add-double/2addr v3, v5

    aput-wide v3, p3, v1

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO()D

    move-result-wide v3

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO()D

    move-result-wide v0

    mul-double p1, p1, v0

    add-double/2addr v3, p1

    aput-wide v3, p3, v2

    :goto_0
    return-void

    :cond_1
    array-length v3, v0

    sub-int/2addr v3, v2

    aget-object v3, v0, v3

    iget-wide v3, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    cmpl-double v5, p1, v3

    if-lez v5, :cond_5

    array-length v3, v0

    sub-int/2addr v3, v2

    aget-object v3, v0, v3

    iget-wide v3, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    sub-double v5, p1, v3

    array-length v7, v0

    sub-int/2addr v7, v2

    aget-object v0, v0, v7

    iget-boolean v8, v0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    if-eqz v8, :cond_2

    invoke-virtual {v0, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o(D)D

    move-result-wide p1

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v7

    invoke-virtual {v0, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo(D)D

    move-result-wide v8

    mul-double v8, v8, v5

    add-double/2addr p1, v8

    aput-wide p1, p3, v1

    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object p1, p1, v7

    invoke-virtual {p1, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oO(D)D

    move-result-wide p1

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v7

    invoke-virtual {v0, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o0(D)D

    move-result-wide v0

    mul-double v5, v5, v0

    add-double/2addr p1, v5

    aput-wide p1, p3, v2

    goto :goto_1

    :cond_2
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O(D)V

    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object p1, p1, v7

    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oo()D

    move-result-wide p1

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v7

    invoke-virtual {v0}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0O0()D

    move-result-wide v3

    mul-double v3, v3, v5

    add-double/2addr p1, v3

    aput-wide p1, p3, v1

    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object p1, p1, v7

    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO()D

    move-result-wide p1

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v7

    invoke-virtual {v0}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO()D

    move-result-wide v0

    mul-double v5, v5, v0

    add-double/2addr p1, v5

    aput-wide p1, p3, v2

    :goto_1
    return-void

    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v3, v0, v1

    iget-wide v3, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    cmpg-double v5, p1, v3

    if-gez v5, :cond_4

    move-wide p1, v3

    :cond_4
    array-length v3, v0

    sub-int/2addr v3, v2

    aget-object v3, v0, v3

    iget-wide v3, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    cmpl-double v5, p1, v3

    if-lez v5, :cond_5

    array-length p1, v0

    sub-int/2addr p1, v2

    aget-object p1, v0, p1

    iget-wide p1, p1, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    :cond_5
    const/4 v0, 0x0

    :goto_2
    iget-object v3, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    array-length v4, v3

    if-ge v0, v4, :cond_8

    aget-object v3, v3, v0

    iget-wide v4, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    cmpg-double v6, p1, v4

    if-gtz v6, :cond_7

    iget-boolean v4, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    if-eqz v4, :cond_6

    invoke-virtual {v3, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o(D)D

    move-result-wide v3

    aput-wide v3, p3, v1

    iget-object v1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v1, v0

    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oO(D)D

    move-result-wide p1

    aput-wide p1, p3, v2

    return-void

    :cond_6
    invoke-virtual {v3, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O(D)V

    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object p1, p1, v0

    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oo()D

    move-result-wide p1

    aput-wide p1, p3, v1

    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object p1, p1, v0

    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO()D

    move-result-wide p1

    aput-wide p1, p3, v2

    return-void

    :cond_7
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_8
    return-void
.end method

.method public OooO0o(DI)D
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v2, v0, v1

    .line 5
    .line 6
    iget-wide v2, v2, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    .line 7
    .line 8
    cmpg-double v4, p1, v2

    .line 9
    .line 10
    if-gez v4, :cond_0

    .line 11
    .line 12
    move-wide p1, v2

    .line 13
    :cond_0
    array-length v2, v0

    .line 14
    add-int/lit8 v2, v2, -0x1

    .line 15
    .line 16
    aget-object v2, v0, v2

    .line 17
    .line 18
    iget-wide v2, v2, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 19
    .line 20
    cmpl-double v4, p1, v2

    .line 21
    .line 22
    if-lez v4, :cond_1

    .line 23
    .line 24
    array-length p1, v0

    .line 25
    add-int/lit8 p1, p1, -0x1

    .line 26
    .line 27
    aget-object p1, v0, p1

    .line 28
    .line 29
    iget-wide p1, p1, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 30
    .line 31
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 32
    .line 33
    array-length v2, v0

    .line 34
    if-ge v1, v2, :cond_6

    .line 35
    .line 36
    aget-object v0, v0, v1

    .line 37
    .line 38
    iget-wide v2, v0, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 39
    .line 40
    cmpg-double v4, p1, v2

    .line 41
    .line 42
    if-gtz v4, :cond_5

    .line 43
    .line 44
    iget-boolean v2, v0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    .line 45
    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    if-nez p3, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo(D)D

    .line 51
    .line 52
    .line 53
    move-result-wide p1

    .line 54
    return-wide p1

    .line 55
    :cond_2
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o0(D)D

    .line 56
    .line 57
    .line 58
    move-result-wide p1

    .line 59
    return-wide p1

    .line 60
    :cond_3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O(D)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 64
    .line 65
    if-nez p3, :cond_4

    .line 66
    .line 67
    aget-object p1, p1, v1

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0O0()D

    .line 70
    .line 71
    .line 72
    move-result-wide p1

    .line 73
    return-wide p1

    .line 74
    :cond_4
    aget-object p1, p1, v1

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO()D

    .line 77
    .line 78
    .line 79
    move-result-wide p1

    .line 80
    return-wide p1

    .line 81
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_6
    const-wide/high16 p1, 0x7ff8000000000000L    # Double.NaN

    .line 85
    .line 86
    return-wide p1
.end method

.method public OooO0o0(D[F)V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o:Z

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v3, v0, v1

    iget-wide v4, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    cmpg-double v6, p1, v4

    if-gez v6, :cond_1

    sub-double/2addr p1, v4

    iget-boolean v0, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    if-eqz v0, :cond_0

    invoke-virtual {v3, v4, v5}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o(D)D

    move-result-wide v6

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0, v4, v5}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo(D)D

    move-result-wide v8

    mul-double v8, v8, p1

    add-double/2addr v6, v8

    double-to-float v0, v6

    aput v0, p3, v1

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0, v4, v5}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oO(D)D

    move-result-wide v6

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0, v4, v5}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o0(D)D

    move-result-wide v0

    mul-double p1, p1, v0

    add-double/2addr v6, p1

    double-to-float p1, v6

    aput p1, p3, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v3, v4, v5}, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O(D)V

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oo()D

    move-result-wide v3

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0O0()D

    move-result-wide v5

    mul-double v5, v5, p1

    add-double/2addr v3, v5

    double-to-float v0, v3

    aput v0, p3, v1

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO()D

    move-result-wide v3

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v1

    invoke-virtual {v0}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO()D

    move-result-wide v0

    mul-double p1, p1, v0

    add-double/2addr v3, p1

    double-to-float p1, v3

    aput p1, p3, v2

    :goto_0
    return-void

    :cond_1
    array-length v3, v0

    sub-int/2addr v3, v2

    aget-object v3, v0, v3

    iget-wide v3, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    cmpl-double v5, p1, v3

    if-lez v5, :cond_5

    array-length v3, v0

    sub-int/2addr v3, v2

    aget-object v3, v0, v3

    iget-wide v3, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    sub-double v5, p1, v3

    array-length v7, v0

    sub-int/2addr v7, v2

    aget-object v0, v0, v7

    iget-boolean v8, v0, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    if-eqz v8, :cond_2

    invoke-virtual {v0, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o(D)D

    move-result-wide p1

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v7

    invoke-virtual {v0, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo(D)D

    move-result-wide v8

    mul-double v8, v8, v5

    add-double/2addr p1, v8

    double-to-float p1, p1

    aput p1, p3, v1

    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object p1, p1, v7

    invoke-virtual {p1, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oO(D)D

    move-result-wide p1

    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v0, v7

    invoke-virtual {v0, v3, v4}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o0(D)D

    move-result-wide v0

    mul-double v5, v5, v0

    add-double/2addr p1, v5

    double-to-float p1, p1

    aput p1, p3, v2

    goto :goto_1

    :cond_2
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O(D)V

    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object p1, p1, v7

    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oo()D

    move-result-wide p1

    double-to-float p1, p1

    aput p1, p3, v1

    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object p1, p1, v7

    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO()D

    move-result-wide p1

    double-to-float p1, p1

    aput p1, p3, v2

    :goto_1
    return-void

    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v3, v0, v1

    iget-wide v3, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    cmpg-double v5, p1, v3

    if-gez v5, :cond_4

    move-wide p1, v3

    goto :goto_2

    :cond_4
    array-length v3, v0

    sub-int/2addr v3, v2

    aget-object v3, v0, v3

    iget-wide v3, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    cmpl-double v5, p1, v3

    if-lez v5, :cond_5

    array-length p1, v0

    sub-int/2addr p1, v2

    aget-object p1, v0, p1

    iget-wide p1, p1, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    :cond_5
    :goto_2
    const/4 v0, 0x0

    :goto_3
    iget-object v3, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    array-length v4, v3

    if-ge v0, v4, :cond_8

    aget-object v3, v3, v0

    iget-wide v4, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    cmpg-double v6, p1, v4

    if-gtz v6, :cond_7

    iget-boolean v4, v3, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    if-eqz v4, :cond_6

    invoke-virtual {v3, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o(D)D

    move-result-wide v3

    double-to-float v3, v3

    aput v3, p3, v1

    iget-object v1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object v0, v1, v0

    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oO(D)D

    move-result-wide p1

    double-to-float p1, p1

    aput p1, p3, v2

    return-void

    :cond_6
    invoke-virtual {v3, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O(D)V

    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object p1, p1, v0

    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0oo()D

    move-result-wide p1

    double-to-float p1, p1

    aput p1, p3, v1

    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    aget-object p1, p1, v0

    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO()D

    move-result-wide p1

    double-to-float p1, p1

    aput p1, p3, v2

    return-void

    :cond_7
    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    :cond_8
    return-void
.end method

.method public OooO0oO(D[D)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v2, v0, v1

    .line 5
    .line 6
    iget-wide v2, v2, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO:D

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    cmpg-double v5, p1, v2

    .line 10
    .line 11
    if-gez v5, :cond_0

    .line 12
    .line 13
    move-wide p1, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    array-length v2, v0

    .line 16
    sub-int/2addr v2, v4

    .line 17
    aget-object v2, v0, v2

    .line 18
    .line 19
    iget-wide v2, v2, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 20
    .line 21
    cmpl-double v5, p1, v2

    .line 22
    .line 23
    if-lez v5, :cond_1

    .line 24
    .line 25
    array-length p1, v0

    .line 26
    sub-int/2addr p1, v4

    .line 27
    aget-object p1, v0, p1

    .line 28
    .line 29
    iget-wide p1, p1, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 30
    .line 31
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 32
    :goto_1
    iget-object v2, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 33
    .line 34
    array-length v3, v2

    .line 35
    if-ge v0, v3, :cond_4

    .line 36
    .line 37
    aget-object v2, v2, v0

    .line 38
    .line 39
    iget-wide v5, v2, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo:D

    .line 40
    .line 41
    cmpg-double v3, p1, v5

    .line 42
    .line 43
    if-gtz v3, :cond_3

    .line 44
    .line 45
    iget-boolean v3, v2, Lcom/ninja/engine/o00oo0$OooO00o;->OooOOo:Z

    .line 46
    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    invoke-virtual {v2, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0Oo(D)D

    .line 50
    .line 51
    .line 52
    move-result-wide v2

    .line 53
    aput-wide v2, p3, v1

    .line 54
    .line 55
    iget-object v1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 56
    .line 57
    aget-object v0, v1, v0

    .line 58
    .line 59
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0o0(D)D

    .line 60
    .line 61
    .line 62
    move-result-wide p1

    .line 63
    aput-wide p1, p3, v4

    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    invoke-virtual {v2, p1, p2}, Lcom/ninja/engine/o00oo0$OooO00o;->OooOO0O(D)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 70
    .line 71
    aget-object p1, p1, v0

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0O0()D

    .line 74
    .line 75
    .line 76
    move-result-wide p1

    .line 77
    aput-wide p1, p3, v1

    .line 78
    .line 79
    iget-object p1, p0, Lcom/ninja/engine/o00oo0;->OooO0o0:[Lcom/ninja/engine/o00oo0$OooO00o;

    .line 80
    .line 81
    aget-object p1, p1, v0

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/ninja/engine/o00oo0$OooO00o;->OooO0OO()D

    .line 84
    .line 85
    .line 86
    move-result-wide p1

    .line 87
    aput-wide p1, p3, v4

    .line 88
    .line 89
    return-void

    .line 90
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    return-void
.end method

.method public OooO0oo()[D
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00oo0;->OooO0Oo:[D

    .line 2
    .line 3
    return-object v0
.end method
