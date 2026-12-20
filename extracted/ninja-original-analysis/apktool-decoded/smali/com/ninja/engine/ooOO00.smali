.class public Lcom/ninja/engine/ooOO00;
.super Lcom/ninja/engine/o0o0OOOo;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/ninja/engine/dv;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/dv$OooO0Oo;->OooOOoo:Lcom/ninja/engine/dv$OooO0Oo;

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
    invoke-virtual {v1}, Lcom/ninja/engine/oO0OooOo;->OooOo()Lcom/ninja/engine/oO0OooOo;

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
    if-eqz v3, :cond_8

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
    if-nez v2, :cond_5

    .line 52
    .line 53
    iget-object v2, p0, Lcom/ninja/engine/oO0OooOo;->Oooo0oo:Ljava/lang/Object;

    .line 54
    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    invoke-virtual {v4, v2}, Lcom/ninja/engine/oO0OooOo;->o000000(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :goto_2
    iget v5, p0, Lcom/ninja/engine/oO0OooOo;->OooOOO0:I

    .line 62
    .line 63
    invoke-virtual {v2, v5}, Lcom/ninja/engine/oO0OooOo;->OooooOO(I)Lcom/ninja/engine/oO0OooOo;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget v5, p0, Lcom/ninja/engine/oO0OooOo;->OooOOoo:I

    .line 68
    .line 69
    :goto_3
    invoke-virtual {v2, v5}, Lcom/ninja/engine/oO0OooOo;->Oooooo0(I)Lcom/ninja/engine/oO0OooOo;

    .line 70
    .line 71
    .line 72
    goto :goto_5

    .line 73
    :cond_1
    iget-object v2, p0, Lcom/ninja/engine/oO0OooOo;->Oooo:Ljava/lang/Object;

    .line 74
    .line 75
    if-eqz v2, :cond_2

    .line 76
    .line 77
    invoke-virtual {v4, v2}, Lcom/ninja/engine/oO0OooOo;->o000OOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    goto :goto_2

    .line 82
    :cond_2
    iget-object v2, p0, Lcom/ninja/engine/oO0OooOo;->Oooo0OO:Ljava/lang/Object;

    .line 83
    .line 84
    if-eqz v2, :cond_3

    .line 85
    .line 86
    invoke-virtual {v4, v2}, Lcom/ninja/engine/oO0OooOo;->o000000(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    :goto_4
    iget v5, p0, Lcom/ninja/engine/oO0OooOo;->OooOO0O:I

    .line 91
    .line 92
    invoke-virtual {v2, v5}, Lcom/ninja/engine/oO0OooOo;->OooooOO(I)Lcom/ninja/engine/oO0OooOo;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    iget v5, p0, Lcom/ninja/engine/oO0OooOo;->OooOOo0:I

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_3
    iget-object v2, p0, Lcom/ninja/engine/oO0OooOo;->Oooo0o0:Ljava/lang/Object;

    .line 100
    .line 101
    if-eqz v2, :cond_4

    .line 102
    .line 103
    invoke-virtual {v4, v2}, Lcom/ninja/engine/oO0OooOo;->o000OOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    goto :goto_4

    .line 108
    :cond_4
    invoke-virtual {v4}, Lcom/ninja/engine/oO0OooOo;->getKey()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    sget-object v5, Lcom/ninja/engine/dv;->OooOOOO:Ljava/lang/Integer;

    .line 117
    .line 118
    invoke-virtual {v4, v5}, Lcom/ninja/engine/oO0OooOo;->o000000(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0o0OOOo;->o0000Oo0(Ljava/lang/String;)F

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    invoke-virtual {v5, v6}, Lcom/ninja/engine/oO0OooOo;->OooooOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0o0OOOo;->o0000OOo(Ljava/lang/String;)F

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {v5, v2}, Lcom/ninja/engine/oO0OooOo;->Oooooo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 143
    .line 144
    .line 145
    :goto_5
    move-object v2, v4

    .line 146
    :cond_5
    if-eqz v1, :cond_6

    .line 147
    .line 148
    invoke-virtual {v1}, Lcom/ninja/engine/oO0OooOo;->getKey()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    invoke-virtual {v4}, Lcom/ninja/engine/oO0OooOo;->getKey()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    invoke-virtual {v4}, Lcom/ninja/engine/oO0OooOo;->getKey()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    invoke-virtual {v1, v7}, Lcom/ninja/engine/oO0OooOo;->OooOooO(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 169
    .line 170
    .line 171
    move-result-object v7

    .line 172
    invoke-virtual {p0, v5}, Lcom/ninja/engine/o0o0OOOo;->o0000OOO(Ljava/lang/String;)F

    .line 173
    .line 174
    .line 175
    move-result v8

    .line 176
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    invoke-virtual {v7, v8}, Lcom/ninja/engine/oO0OooOo;->OooooOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    invoke-virtual {p0, v5}, Lcom/ninja/engine/o0o0OOOo;->o0000OO(Ljava/lang/String;)F

    .line 185
    .line 186
    .line 187
    move-result v5

    .line 188
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    invoke-virtual {v7, v5}, Lcom/ninja/engine/oO0OooOo;->Oooooo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1}, Lcom/ninja/engine/oO0OooOo;->getKey()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v4, v1}, Lcom/ninja/engine/oO0OooOo;->o000OOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-virtual {p0, v6}, Lcom/ninja/engine/o0o0OOOo;->o0000Oo0(Ljava/lang/String;)F

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    invoke-virtual {v1, v5}, Lcom/ninja/engine/oO0OooOo;->OooooOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-virtual {p0, v6}, Lcom/ninja/engine/o0o0OOOo;->o0000OOo(Ljava/lang/String;)F

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    invoke-virtual {v1, v5}, Lcom/ninja/engine/oO0OooOo;->Oooooo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 224
    .line 225
    .line 226
    :cond_6
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o0o0OOOo;->o0000OoO(Ljava/lang/String;)F

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    const/high16 v3, -0x40800000    # -1.0f

    .line 235
    .line 236
    cmpl-float v3, v1, v3

    .line 237
    .line 238
    if-eqz v3, :cond_7

    .line 239
    .line 240
    invoke-virtual {v4, v1}, Lcom/ninja/engine/oO0OooOo;->o0ooOOo(F)V

    .line 241
    .line 242
    .line 243
    :cond_7
    move-object v1, v4

    .line 244
    goto/16 :goto_1

    .line 245
    .line 246
    :cond_8
    if-eqz v1, :cond_d

    .line 247
    .line 248
    iget-object v0, p0, Lcom/ninja/engine/oO0OooOo;->OoooO00:Ljava/lang/Object;

    .line 249
    .line 250
    if-eqz v0, :cond_9

    .line 251
    .line 252
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OooOo;->OooOooO(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    :goto_6
    iget v1, p0, Lcom/ninja/engine/oO0OooOo;->OooOOO:I

    .line 257
    .line 258
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO0OooOo;->OooooOO(I)Lcom/ninja/engine/oO0OooOo;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    iget v1, p0, Lcom/ninja/engine/oO0OooOo;->OooOo00:I

    .line 263
    .line 264
    :goto_7
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO0OooOo;->Oooooo0(I)Lcom/ninja/engine/oO0OooOo;

    .line 265
    .line 266
    .line 267
    goto :goto_9

    .line 268
    :cond_9
    iget-object v0, p0, Lcom/ninja/engine/oO0OooOo;->OoooO0:Ljava/lang/Object;

    .line 269
    .line 270
    if-eqz v0, :cond_a

    .line 271
    .line 272
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OooOo;->OooOoo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    goto :goto_6

    .line 277
    :cond_a
    iget-object v0, p0, Lcom/ninja/engine/oO0OooOo;->Oooo0o:Ljava/lang/Object;

    .line 278
    .line 279
    if-eqz v0, :cond_b

    .line 280
    .line 281
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OooOo;->OooOooO(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    :goto_8
    iget v1, p0, Lcom/ninja/engine/oO0OooOo;->OooOO0o:I

    .line 286
    .line 287
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO0OooOo;->OooooOO(I)Lcom/ninja/engine/oO0OooOo;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    iget v1, p0, Lcom/ninja/engine/oO0OooOo;->OooOOo:I

    .line 292
    .line 293
    goto :goto_7

    .line 294
    :cond_b
    iget-object v0, p0, Lcom/ninja/engine/oO0OooOo;->Oooo0oO:Ljava/lang/Object;

    .line 295
    .line 296
    if-eqz v0, :cond_c

    .line 297
    .line 298
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OooOo;->OooOoo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    goto :goto_8

    .line 303
    :cond_c
    invoke-virtual {v1}, Lcom/ninja/engine/oO0OooOo;->getKey()Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    sget-object v3, Lcom/ninja/engine/dv;->OooOOOO:Ljava/lang/Integer;

    .line 312
    .line 313
    invoke-virtual {v1, v3}, Lcom/ninja/engine/oO0OooOo;->OooOoo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0o0OOOo;->o0000OOO(Ljava/lang/String;)F

    .line 318
    .line 319
    .line 320
    move-result v3

    .line 321
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    invoke-virtual {v1, v3}, Lcom/ninja/engine/oO0OooOo;->OooooOo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0o0OOOo;->o0000OO(Ljava/lang/String;)F

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO0OooOo;->Oooooo(Ljava/lang/Object;)Lcom/ninja/engine/oO0OooOo;

    .line 338
    .line 339
    .line 340
    :cond_d
    :goto_9
    if-nez v2, :cond_e

    .line 341
    .line 342
    return-void

    .line 343
    :cond_e
    iget v0, p0, Lcom/ninja/engine/o0o0OOOo;->o00ooo:F

    .line 344
    .line 345
    const/high16 v1, 0x3f000000    # 0.5f

    .line 346
    .line 347
    cmpl-float v1, v0, v1

    .line 348
    .line 349
    if-eqz v1, :cond_f

    .line 350
    .line 351
    invoke-virtual {v2, v0}, Lcom/ninja/engine/oO0OooOo;->OoooOoo(F)Lcom/ninja/engine/oO0OooOo;

    .line 352
    .line 353
    .line 354
    :cond_f
    sget-object v0, Lcom/ninja/engine/ooOO00$OooO00o;->OooO00o:[I

    .line 355
    .line 356
    iget-object v1, p0, Lcom/ninja/engine/o0o0OOOo;->o0ooOoO:Lcom/ninja/engine/dv$OooO00o;

    .line 357
    .line 358
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    aget v0, v0, v1

    .line 363
    .line 364
    const/4 v1, 0x1

    .line 365
    if-eq v0, v1, :cond_12

    .line 366
    .line 367
    const/4 v3, 0x2

    .line 368
    if-eq v0, v3, :cond_11

    .line 369
    .line 370
    const/4 v1, 0x3

    .line 371
    if-eq v0, v1, :cond_10

    .line 372
    .line 373
    goto :goto_a

    .line 374
    :cond_10
    invoke-virtual {v2, v3}, Lcom/ninja/engine/oO0OooOo;->o0ooOO0(I)V

    .line 375
    .line 376
    .line 377
    goto :goto_a

    .line 378
    :cond_11
    invoke-virtual {v2, v1}, Lcom/ninja/engine/oO0OooOo;->o0ooOO0(I)V

    .line 379
    .line 380
    .line 381
    goto :goto_a

    .line 382
    :cond_12
    const/4 v0, 0x0

    .line 383
    invoke-virtual {v2, v0}, Lcom/ninja/engine/oO0OooOo;->o0ooOO0(I)V

    .line 384
    .line 385
    .line 386
    :goto_a
    return-void
.end method
