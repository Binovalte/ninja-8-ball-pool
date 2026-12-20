.class public Lcom/ninja/engine/La;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/BF;
.implements Lcom/ninja/engine/DF;


# static fields
.field public static final OooO00o:Lcom/ninja/engine/La;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/La;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/La;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/La;->OooO00o:Lcom/ninja/engine/La;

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


# virtual methods
.method public OooO00o(Ljava/lang/Object;Lcom/ninja/engine/lK;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2, p1}, Lcom/ninja/engine/lK;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/lK;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooO0O0(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;Lcom/ninja/engine/oO0O0Oo0;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual/range {p2 .. p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const-string v6, ""

    .line 15
    .line 16
    move-object v7, v6

    .line 17
    const/4 v8, 0x1

    .line 18
    const/4 v9, 0x0

    .line 19
    const/4 v10, 0x0

    .line 20
    const/4 v11, 0x0

    .line 21
    const/4 v12, 0x0

    .line 22
    :goto_0
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v13

    .line 26
    const-string v14, "float"

    .line 27
    .line 28
    const-string v15, "integer"

    .line 29
    .line 30
    const-string v5, "exponent"

    .line 31
    .line 32
    if-ge v3, v13, :cond_b

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 35
    .line 36
    .line 37
    move-result v13

    .line 38
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    add-int/lit8 v3, v3, 0x1

    .line 43
    .line 44
    if-le v4, v3, :cond_0

    .line 45
    .line 46
    const/4 v4, 0x1

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    const/4 v4, 0x0

    .line 49
    :goto_1
    invoke-static {v13}, Ljava/lang/Character;->isDigit(C)Z

    .line 50
    .line 51
    .line 52
    move-result v16

    .line 53
    if-eqz v16, :cond_2

    .line 54
    .line 55
    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_1

    .line 63
    .line 64
    move-object v7, v15

    .line 65
    const/4 v9, 0x1

    .line 66
    :cond_1
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    const/4 v5, 0x1

    .line 71
    xor-int/lit8 v10, v3, 0x1

    .line 72
    .line 73
    move v11, v4

    .line 74
    move-object/from16 v16, v6

    .line 75
    .line 76
    const/4 v8, 0x0

    .line 77
    const/4 v12, 0x1

    .line 78
    goto :goto_4

    .line 79
    :cond_2
    move-object/from16 v16, v6

    .line 80
    .line 81
    const/16 v6, 0x2b

    .line 82
    .line 83
    move-object/from16 v17, v7

    .line 84
    .line 85
    const/16 v7, 0x2d

    .line 86
    .line 87
    if-eq v13, v6, :cond_3

    .line 88
    .line 89
    if-ne v13, v7, :cond_5

    .line 90
    .line 91
    :cond_3
    if-eqz v8, :cond_5

    .line 92
    .line 93
    if-eqz v4, :cond_5

    .line 94
    .line 95
    if-ne v13, v7, :cond_4

    .line 96
    .line 97
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    :cond_4
    move-object/from16 v7, v17

    .line 101
    .line 102
    const/4 v8, 0x0

    .line 103
    :goto_2
    const/4 v12, 0x0

    .line 104
    goto :goto_4

    .line 105
    :cond_5
    const/16 v6, 0x2e

    .line 106
    .line 107
    if-ne v13, v6, :cond_6

    .line 108
    .line 109
    if-eqz v9, :cond_6

    .line 110
    .line 111
    if-eqz v4, :cond_6

    .line 112
    .line 113
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    move-object v7, v14

    .line 117
    :goto_3
    const/4 v9, 0x0

    .line 118
    const/4 v10, 0x0

    .line 119
    const/4 v11, 0x0

    .line 120
    goto :goto_2

    .line 121
    :cond_6
    const/16 v6, 0x45

    .line 122
    .line 123
    if-eq v13, v6, :cond_7

    .line 124
    .line 125
    const/16 v7, 0x65

    .line 126
    .line 127
    if-ne v13, v7, :cond_8

    .line 128
    .line 129
    :cond_7
    if-eqz v10, :cond_8

    .line 130
    .line 131
    if-eqz v4, :cond_8

    .line 132
    .line 133
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    move-object v7, v5

    .line 137
    const/4 v8, 0x1

    .line 138
    goto :goto_3

    .line 139
    :cond_8
    const/16 v6, 0x5f

    .line 140
    .line 141
    if-ne v13, v6, :cond_9

    .line 142
    .line 143
    if-eqz v11, :cond_9

    .line 144
    .line 145
    if-eqz v4, :cond_9

    .line 146
    .line 147
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    invoke-static {v3}, Ljava/lang/Character;->isDigit(C)Z

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    if-eqz v3, :cond_9

    .line 156
    .line 157
    move-object/from16 v7, v17

    .line 158
    .line 159
    const/4 v11, 0x0

    .line 160
    :goto_4
    invoke-virtual/range {p2 .. p2}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    move-object/from16 v6, v16

    .line 165
    .line 166
    goto/16 :goto_0

    .line 167
    .line 168
    :cond_9
    if-nez v12, :cond_a

    .line 169
    .line 170
    move-object/from16 v6, v16

    .line 171
    .line 172
    goto :goto_5

    .line 173
    :cond_a
    move-object/from16 v6, v17

    .line 174
    .line 175
    :goto_5
    invoke-virtual/range {p2 .. p2}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 176
    .line 177
    .line 178
    move-object v7, v6

    .line 179
    goto :goto_6

    .line 180
    :cond_b
    move-object/from16 v17, v7

    .line 181
    .line 182
    :goto_6
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-eqz v0, :cond_c

    .line 187
    .line 188
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-static {v0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    return-object v0

    .line 197
    :cond_c
    invoke-virtual {v7, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-eqz v0, :cond_d

    .line 202
    .line 203
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-static {v0}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    return-object v0

    .line 212
    :cond_d
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_e

    .line 217
    .line 218
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    const-string v1, "E"

    .line 223
    .line 224
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    const/4 v1, 0x0

    .line 229
    aget-object v1, v0, v1

    .line 230
    .line 231
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 232
    .line 233
    .line 234
    move-result-wide v1

    .line 235
    const/4 v3, 0x1

    .line 236
    aget-object v0, v0, v3

    .line 237
    .line 238
    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 239
    .line 240
    .line 241
    move-result-wide v3

    .line 242
    const-wide/high16 v5, 0x4024000000000000L    # 10.0

    .line 243
    .line 244
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 245
    .line 246
    .line 247
    move-result-wide v3

    .line 248
    mul-double v1, v1, v3

    .line 249
    .line 250
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    return-object v0

    .line 255
    :cond_e
    new-instance v0, Lcom/ninja/engine/bn$OooO00o;

    .line 256
    .line 257
    invoke-direct {v0}, Lcom/ninja/engine/bn$OooO00o;-><init>()V

    .line 258
    .line 259
    .line 260
    iget-object v3, v1, Lcom/ninja/engine/oO0O0Oo0;->OooO00o:Lcom/ninja/engine/ooOOOoo;

    .line 261
    .line 262
    invoke-virtual {v3}, Lcom/ninja/engine/ooOOOoo;->OooO0Oo()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    iget-object v1, v1, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 271
    .line 272
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    invoke-virtual {v0, v3, v2, v1}, Lcom/ninja/engine/bn$OooO00o;->OooOO0O(Ljava/lang/String;Ljava/lang/String;I)V

    .line 277
    .line 278
    .line 279
    return-object v0
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public OooO0Oo(Ljava/lang/String;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    const/16 v1, 0x2b

    .line 7
    .line 8
    if-eq p1, v1, :cond_0

    .line 9
    .line 10
    const/16 v1, 0x2d

    .line 11
    .line 12
    if-eq p1, v1, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Character;->isDigit(C)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    :cond_0
    const/4 v0, 0x1

    .line 21
    :cond_1
    return v0
.end method

.method public OooO0o0(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    const-class v0, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "number"

    .line 2
    .line 3
    return-object v0
.end method
