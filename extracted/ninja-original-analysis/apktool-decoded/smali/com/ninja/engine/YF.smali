.class public Lcom/ninja/engine/YF;
.super Lcom/ninja/engine/o0o0OOOo;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/ninja/engine/dv;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/dv$OooO0Oo;->OooOo00:Lcom/ninja/engine/dv$OooO0Oo;

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/o0o0OOOo;-><init>(Lcom/ninja/engine/dv;Lcom/ninja/engine/dv$OooO0Oo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0OO0o;->o00Ooo:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, Lcom/ninja/engine/ooO0OO0o;->o00O0O:Lcom/ninja/engine/dv;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Lcom/ninja/engine/dv;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/ninja/engine/oO0OooOo;->OooOoO0()Lcom/ninja/engine/oO0OooOo;

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ooO0OO0o;->o00Ooo:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x0

    .line 34
    move-object v2, v1

    .line 35
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_6

    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    iget-object v4, p0, Lcom/ninja/engine/ooO0OO0o;->o00O0O:Lcom/ninja/engine/dv;

    .line 46
    .line 47
    invoke-virtual {v4, v3}, Lcom/ninja/engine/dv;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    if-nez v2, :cond_3

    .line 52
    .line 53
    iget-object v2, p0, Lcom/ninja/engine/oO0OooOo;->OoooO0O:Ljava/lang/Object;

    .line 54
    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    invoke-virtual {v4, v2}, Lcom/ninja/engine/oO0OooOo;->o00000O0(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :goto_2
    iget v5, p0, Lcom/ninja/engine/oO0OooOo;->OooOOOO:I

    .line 62
    .line 63
    invoke-virtual {v2, v5}, Lcom/ninja/engine/oO0OooOo;->OooooOO(I)Lcom/ninja/engine/oO0OooOo;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget v5, p0, Lcom/ninja/engine/oO0OooOo;->OooOo0:I

    .line 68
    .line 69
    invoke-virtual {v2, v5}, Lcom/ninja/engine/oO0OooOo;->Oooooo0(I)Lcom/ninja/engine/oO0OooOo;

    .line 70
    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_1
    iget-object v2, p0, Lcom/ninja/engine/oO0OooOo;->OoooO:Ljava/lang/Object;

    .line 74
    .line 75
    if-eqz v2, :cond_2

    .line 76
    .line 77
    invoke-virtual {v4, v2}, Lcom/ninja/engine/oO0OooOo;->o00000(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    goto :goto_2

    .line 82
    :cond_2
    invoke-virtual {v4}, Lcom/ninja/engine/oO0OooOo;->getKey()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    sget-object v5, Lcom/ninja/engine/dv;->OooOOOO:Ljava/lang/Integer;

    .line 91
    .line 92
    invoke-virtual {v4, v5}, Lcom/ninja/engine/oO0OooOo;->o00000O0(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0o0OOOo;->o0000Oo0(Ljava/lang/String;)F

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-virtual {v5, v6}, Lcom/ninja/engine/oO0OooOo;->OooooOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0o0OOOo;->o0000OOo(Ljava/lang/String;)F

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v5, v2}, Lcom/ninja/engine/oO0OooOo;->Oooooo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 117
    .line 118
    .line 119
    :goto_3
    move-object v2, v4

    .line 120
    :cond_3
    if-eqz v1, :cond_4

    .line 121
    .line 122
    invoke-virtual {v1}, Lcom/ninja/engine/oO0OooOo;->getKey()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-virtual {v4}, Lcom/ninja/engine/oO0OooOo;->getKey()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    invoke-virtual {v4}, Lcom/ninja/engine/oO0OooOo;->getKey()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    invoke-virtual {v1, v7}, Lcom/ninja/engine/oO0OooOo;->OooOOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    invoke-virtual {p0, v5}, Lcom/ninja/engine/o0o0OOOo;->o0000OOO(Ljava/lang/String;)F

    .line 147
    .line 148
    .line 149
    move-result v8

    .line 150
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    invoke-virtual {v7, v8}, Lcom/ninja/engine/oO0OooOo;->OooooOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    invoke-virtual {p0, v5}, Lcom/ninja/engine/o0o0OOOo;->o0000OO(Ljava/lang/String;)F

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    invoke-virtual {v7, v5}, Lcom/ninja/engine/oO0OooOo;->Oooooo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1}, Lcom/ninja/engine/oO0OooOo;->getKey()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {v4, v1}, Lcom/ninja/engine/oO0OooOo;->o00000(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {p0, v6}, Lcom/ninja/engine/o0o0OOOo;->o0000Oo0(Ljava/lang/String;)F

    .line 178
    .line 179
    .line 180
    move-result v5

    .line 181
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    invoke-virtual {v1, v5}, Lcom/ninja/engine/oO0OooOo;->OooooOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {p0, v6}, Lcom/ninja/engine/o0o0OOOo;->o0000OOo(Ljava/lang/String;)F

    .line 190
    .line 191
    .line 192
    move-result v5

    .line 193
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    invoke-virtual {v1, v5}, Lcom/ninja/engine/oO0OooOo;->Oooooo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 198
    .line 199
    .line 200
    :cond_4
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o0o0OOOo;->o0000OoO(Ljava/lang/String;)F

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    const/high16 v3, -0x40800000    # -1.0f

    .line 209
    .line 210
    cmpl-float v3, v1, v3

    .line 211
    .line 212
    if-eqz v3, :cond_5

    .line 213
    .line 214
    invoke-virtual {v4, v1}, Lcom/ninja/engine/oO0OooOo;->o0Oo0oo(F)V

    .line 215
    .line 216
    .line 217
    :cond_5
    move-object v1, v4

    .line 218
    goto/16 :goto_1

    .line 219
    .line 220
    :cond_6
    if-eqz v1, :cond_9

    .line 221
    .line 222
    iget-object v0, p0, Lcom/ninja/engine/oO0OooOo;->o000oOoO:Ljava/lang/Object;

    .line 223
    .line 224
    if-eqz v0, :cond_7

    .line 225
    .line 226
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OooOo;->OooOOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    :goto_4
    iget v1, p0, Lcom/ninja/engine/oO0OooOo;->OooOOOo:I

    .line 231
    .line 232
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO0OooOo;->OooooOO(I)Lcom/ninja/engine/oO0OooOo;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    iget v1, p0, Lcom/ninja/engine/oO0OooOo;->OooOo0O:I

    .line 237
    .line 238
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO0OooOo;->Oooooo0(I)Lcom/ninja/engine/oO0OooOo;

    .line 239
    .line 240
    .line 241
    goto :goto_5

    .line 242
    :cond_7
    iget-object v0, p0, Lcom/ninja/engine/oO0OooOo;->OoooOOO:Ljava/lang/Object;

    .line 243
    .line 244
    if-eqz v0, :cond_8

    .line 245
    .line 246
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OooOo;->OooOOo0(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    goto :goto_4

    .line 251
    :cond_8
    invoke-virtual {v1}, Lcom/ninja/engine/oO0OooOo;->getKey()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    sget-object v3, Lcom/ninja/engine/dv;->OooOOOO:Ljava/lang/Integer;

    .line 260
    .line 261
    invoke-virtual {v1, v3}, Lcom/ninja/engine/oO0OooOo;->OooOOo0(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0o0OOOo;->o0000OOO(Ljava/lang/String;)F

    .line 266
    .line 267
    .line 268
    move-result v3

    .line 269
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    invoke-virtual {v1, v3}, Lcom/ninja/engine/oO0OooOo;->OooooOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0o0OOOo;->o0000OO(Ljava/lang/String;)F

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OooOo;->Oooooo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 286
    .line 287
    .line 288
    :cond_9
    :goto_5
    if-nez v2, :cond_a

    .line 289
    .line 290
    return-void

    .line 291
    :cond_a
    iget v0, p0, Lcom/ninja/engine/o0o0OOOo;->o00ooo:F

    .line 292
    .line 293
    const/high16 v1, 0x3f000000    # 0.5f

    .line 294
    .line 295
    cmpl-float v1, v0, v1

    .line 296
    .line 297
    if-eqz v1, :cond_b

    .line 298
    .line 299
    invoke-virtual {v2, v0}, Lcom/ninja/engine/oO0OooOo;->o0000Ooo(F)Lcom/ninja/engine/oO0OooOo;

    .line 300
    .line 301
    .line 302
    :cond_b
    sget-object v0, Lcom/ninja/engine/YF$OooO00o;->OooO00o:[I

    .line 303
    .line 304
    iget-object v1, p0, Lcom/ninja/engine/o0o0OOOo;->o0ooOoO:Lcom/ninja/engine/dv$OooO00o;

    .line 305
    .line 306
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    aget v0, v0, v1

    .line 311
    .line 312
    const/4 v1, 0x1

    .line 313
    if-eq v0, v1, :cond_e

    .line 314
    .line 315
    const/4 v3, 0x2

    .line 316
    if-eq v0, v3, :cond_d

    .line 317
    .line 318
    const/4 v1, 0x3

    .line 319
    if-eq v0, v1, :cond_c

    .line 320
    .line 321
    goto :goto_6

    .line 322
    :cond_c
    invoke-virtual {v2, v3}, Lcom/ninja/engine/oO0OooOo;->o0OOO0o(I)V

    .line 323
    .line 324
    .line 325
    goto :goto_6

    .line 326
    :cond_d
    invoke-virtual {v2, v1}, Lcom/ninja/engine/oO0OooOo;->o0OOO0o(I)V

    .line 327
    .line 328
    .line 329
    goto :goto_6

    .line 330
    :cond_e
    const/4 v0, 0x0

    .line 331
    invoke-virtual {v2, v0}, Lcom/ninja/engine/oO0OooOo;->o0OOO0o(I)V

    .line 332
    .line 333
    .line 334
    :goto_6
    return-void
.end method
