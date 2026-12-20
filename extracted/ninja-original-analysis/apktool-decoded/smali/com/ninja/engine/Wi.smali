.class public final Lcom/ninja/engine/Wi;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Wi$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO00o:I = 0xa

.field public static final OooO0O0:D = 3.0


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o([I[II)Ljava/util/Map;
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I[II)",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-instance v3, Ljava/util/Random;

    .line 7
    .line 8
    const-wide/32 v4, 0x42688

    .line 9
    .line 10
    .line 11
    invoke-direct {v3, v4, v5}, Ljava/util/Random;-><init>(J)V

    .line 12
    .line 13
    .line 14
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 15
    .line 16
    invoke-direct {v4}, Ljava/util/LinkedHashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    array-length v5, v0

    .line 20
    new-array v5, v5, [[D

    .line 21
    .line 22
    array-length v6, v0

    .line 23
    new-array v6, v6, [I

    .line 24
    .line 25
    new-instance v7, Lcom/ninja/engine/qg;

    .line 26
    .line 27
    invoke-direct {v7}, Lcom/ninja/engine/qg;-><init>()V

    .line 28
    .line 29
    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    :goto_0
    array-length v11, v0

    .line 33
    if-ge v9, v11, :cond_1

    .line 34
    .line 35
    aget v11, v0, v9

    .line 36
    .line 37
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v12

    .line 41
    invoke-interface {v4, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v12

    .line 45
    check-cast v12, Ljava/lang/Integer;

    .line 46
    .line 47
    if-nez v12, :cond_0

    .line 48
    .line 49
    invoke-interface {v7, v11}, Lcom/ninja/engine/pg;->OooO0OO(I)[D

    .line 50
    .line 51
    .line 52
    move-result-object v12

    .line 53
    aput-object v12, v5, v10

    .line 54
    .line 55
    aput v11, v6, v10

    .line 56
    .line 57
    add-int/2addr v10, v2

    .line 58
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v11

    .line 62
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v12

    .line 66
    :goto_1
    invoke-interface {v4, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_0
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result v12

    .line 78
    add-int/2addr v12, v2

    .line 79
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v12

    .line 83
    goto :goto_1

    .line 84
    :goto_2
    add-int/2addr v9, v2

    .line 85
    goto :goto_0

    .line 86
    :cond_1
    new-array v0, v10, [I

    .line 87
    .line 88
    const/4 v9, 0x0

    .line 89
    :goto_3
    if-ge v9, v10, :cond_2

    .line 90
    .line 91
    aget v11, v6, v9

    .line 92
    .line 93
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    invoke-interface {v4, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v11

    .line 101
    check-cast v11, Ljava/lang/Integer;

    .line 102
    .line 103
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result v11

    .line 107
    aput v11, v0, v9

    .line 108
    .line 109
    add-int/2addr v9, v2

    .line 110
    goto :goto_3

    .line 111
    :cond_2
    move/from16 v9, p2

    .line 112
    .line 113
    invoke-static {v9, v10}, Ljava/lang/Math;->min(II)I

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    array-length v6, v1

    .line 118
    if-eqz v6, :cond_3

    .line 119
    .line 120
    array-length v6, v1

    .line 121
    invoke-static {v4, v6}, Ljava/lang/Math;->min(II)I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    :cond_3
    new-array v6, v4, [[D

    .line 126
    .line 127
    const/4 v9, 0x0

    .line 128
    const/4 v11, 0x0

    .line 129
    :goto_4
    array-length v12, v1

    .line 130
    if-ge v9, v12, :cond_4

    .line 131
    .line 132
    aget v12, v1, v9

    .line 133
    .line 134
    invoke-interface {v7, v12}, Lcom/ninja/engine/pg;->OooO0OO(I)[D

    .line 135
    .line 136
    .line 137
    move-result-object v12

    .line 138
    aput-object v12, v6, v9

    .line 139
    .line 140
    add-int/2addr v11, v2

    .line 141
    add-int/2addr v9, v2

    .line 142
    goto :goto_4

    .line 143
    :cond_4
    sub-int v1, v4, v11

    .line 144
    .line 145
    if-lez v1, :cond_5

    .line 146
    .line 147
    const/4 v9, 0x0

    .line 148
    :goto_5
    if-ge v9, v1, :cond_5

    .line 149
    .line 150
    add-int/2addr v9, v2

    .line 151
    goto :goto_5

    .line 152
    :cond_5
    new-array v1, v10, [I

    .line 153
    .line 154
    const/4 v9, 0x0

    .line 155
    :goto_6
    if-ge v9, v10, :cond_6

    .line 156
    .line 157
    invoke-virtual {v3, v4}, Ljava/util/Random;->nextInt(I)I

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    aput v11, v1, v9

    .line 162
    .line 163
    add-int/2addr v9, v2

    .line 164
    goto :goto_6

    .line 165
    :cond_6
    new-array v3, v4, [[I

    .line 166
    .line 167
    const/4 v9, 0x0

    .line 168
    :goto_7
    if-ge v9, v4, :cond_7

    .line 169
    .line 170
    new-array v11, v4, [I

    .line 171
    .line 172
    aput-object v11, v3, v9

    .line 173
    .line 174
    add-int/2addr v9, v2

    .line 175
    goto :goto_7

    .line 176
    :cond_7
    new-array v9, v4, [[Lcom/ninja/engine/Wi$OooO00o;

    .line 177
    .line 178
    const/4 v11, 0x0

    .line 179
    :goto_8
    if-ge v11, v4, :cond_9

    .line 180
    .line 181
    new-array v12, v4, [Lcom/ninja/engine/Wi$OooO00o;

    .line 182
    .line 183
    aput-object v12, v9, v11

    .line 184
    .line 185
    const/4 v12, 0x0

    .line 186
    :goto_9
    if-ge v12, v4, :cond_8

    .line 187
    .line 188
    aget-object v13, v9, v11

    .line 189
    .line 190
    new-instance v14, Lcom/ninja/engine/Wi$OooO00o;

    .line 191
    .line 192
    invoke-direct {v14}, Lcom/ninja/engine/Wi$OooO00o;-><init>()V

    .line 193
    .line 194
    .line 195
    aput-object v14, v13, v12

    .line 196
    .line 197
    add-int/2addr v12, v2

    .line 198
    goto :goto_9

    .line 199
    :cond_8
    add-int/2addr v11, v2

    .line 200
    goto :goto_8

    .line 201
    :cond_9
    new-array v11, v4, [I

    .line 202
    .line 203
    const/4 v12, 0x0

    .line 204
    :goto_a
    const/16 v13, 0xa

    .line 205
    .line 206
    if-ge v12, v13, :cond_16

    .line 207
    .line 208
    const/4 v13, 0x0

    .line 209
    :goto_b
    if-ge v13, v4, :cond_c

    .line 210
    .line 211
    add-int/lit8 v14, v13, 0x1

    .line 212
    .line 213
    move v15, v14

    .line 214
    :goto_c
    if-ge v15, v4, :cond_a

    .line 215
    .line 216
    aget-object v8, v6, v13

    .line 217
    .line 218
    aget-object v2, v6, v15

    .line 219
    .line 220
    move-object/from16 p0, v11

    .line 221
    .line 222
    move/from16 p1, v12

    .line 223
    .line 224
    invoke-interface {v7, v8, v2}, Lcom/ninja/engine/pg;->OooO00o([D[D)D

    .line 225
    .line 226
    .line 227
    move-result-wide v11

    .line 228
    aget-object v2, v9, v15

    .line 229
    .line 230
    aget-object v2, v2, v13

    .line 231
    .line 232
    iput-wide v11, v2, Lcom/ninja/engine/Wi$OooO00o;->OooOo00:D

    .line 233
    .line 234
    iput v13, v2, Lcom/ninja/engine/Wi$OooO00o;->OooOOoo:I

    .line 235
    .line 236
    aget-object v2, v9, v13

    .line 237
    .line 238
    aget-object v2, v2, v15

    .line 239
    .line 240
    iput-wide v11, v2, Lcom/ninja/engine/Wi$OooO00o;->OooOo00:D

    .line 241
    .line 242
    iput v15, v2, Lcom/ninja/engine/Wi$OooO00o;->OooOOoo:I

    .line 243
    .line 244
    const/4 v2, 0x1

    .line 245
    add-int/2addr v15, v2

    .line 246
    move-object/from16 v11, p0

    .line 247
    .line 248
    move/from16 v12, p1

    .line 249
    .line 250
    goto :goto_c

    .line 251
    :cond_a
    move-object/from16 p0, v11

    .line 252
    .line 253
    move/from16 p1, v12

    .line 254
    .line 255
    aget-object v8, v9, v13

    .line 256
    .line 257
    invoke-static {v8}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    const/4 v8, 0x0

    .line 261
    :goto_d
    if-ge v8, v4, :cond_b

    .line 262
    .line 263
    aget-object v11, v3, v13

    .line 264
    .line 265
    aget-object v12, v9, v13

    .line 266
    .line 267
    aget-object v12, v12, v8

    .line 268
    .line 269
    iget v12, v12, Lcom/ninja/engine/Wi$OooO00o;->OooOOoo:I

    .line 270
    .line 271
    aput v12, v11, v8

    .line 272
    .line 273
    add-int/2addr v8, v2

    .line 274
    goto :goto_d

    .line 275
    :cond_b
    move-object/from16 v11, p0

    .line 276
    .line 277
    move/from16 v12, p1

    .line 278
    .line 279
    move v13, v14

    .line 280
    goto :goto_b

    .line 281
    :cond_c
    move-object/from16 p0, v11

    .line 282
    .line 283
    move/from16 p1, v12

    .line 284
    .line 285
    const/4 v2, 0x0

    .line 286
    const/4 v8, 0x0

    .line 287
    :goto_e
    if-ge v2, v10, :cond_11

    .line 288
    .line 289
    aget-object v11, v5, v2

    .line 290
    .line 291
    aget v12, v1, v2

    .line 292
    .line 293
    aget-object v13, v6, v12

    .line 294
    .line 295
    invoke-interface {v7, v11, v13}, Lcom/ninja/engine/pg;->OooO00o([D[D)D

    .line 296
    .line 297
    .line 298
    move-result-wide v13

    .line 299
    move-object/from16 v18, v3

    .line 300
    .line 301
    move-wide/from16 v19, v13

    .line 302
    .line 303
    const/4 v3, -0x1

    .line 304
    const/4 v15, 0x0

    .line 305
    :goto_f
    if-ge v15, v4, :cond_f

    .line 306
    .line 307
    aget-object v21, v9, v12

    .line 308
    .line 309
    move-object/from16 v22, v9

    .line 310
    .line 311
    aget-object v9, v21, v15

    .line 312
    .line 313
    move/from16 v21, v10

    .line 314
    .line 315
    iget-wide v9, v9, Lcom/ninja/engine/Wi$OooO00o;->OooOo00:D

    .line 316
    .line 317
    const-wide/high16 v23, 0x4010000000000000L    # 4.0

    .line 318
    .line 319
    mul-double v23, v23, v13

    .line 320
    .line 321
    cmpl-double v25, v9, v23

    .line 322
    .line 323
    if-ltz v25, :cond_d

    .line 324
    .line 325
    goto :goto_10

    .line 326
    :cond_d
    aget-object v9, v6, v15

    .line 327
    .line 328
    invoke-interface {v7, v11, v9}, Lcom/ninja/engine/pg;->OooO00o([D[D)D

    .line 329
    .line 330
    .line 331
    move-result-wide v9

    .line 332
    cmpg-double v23, v9, v19

    .line 333
    .line 334
    if-gez v23, :cond_e

    .line 335
    .line 336
    move-wide/from16 v19, v9

    .line 337
    .line 338
    move v3, v15

    .line 339
    :cond_e
    :goto_10
    const/4 v9, 0x1

    .line 340
    add-int/2addr v15, v9

    .line 341
    move/from16 v10, v21

    .line 342
    .line 343
    move-object/from16 v9, v22

    .line 344
    .line 345
    goto :goto_f

    .line 346
    :cond_f
    move-object/from16 v22, v9

    .line 347
    .line 348
    move/from16 v21, v10

    .line 349
    .line 350
    const/4 v9, 0x1

    .line 351
    const/4 v10, -0x1

    .line 352
    if-eq v3, v10, :cond_10

    .line 353
    .line 354
    invoke-static/range {v19 .. v20}, Ljava/lang/Math;->sqrt(D)D

    .line 355
    .line 356
    .line 357
    move-result-wide v10

    .line 358
    invoke-static {v13, v14}, Ljava/lang/Math;->sqrt(D)D

    .line 359
    .line 360
    .line 361
    move-result-wide v12

    .line 362
    sub-double/2addr v10, v12

    .line 363
    invoke-static {v10, v11}, Ljava/lang/Math;->abs(D)D

    .line 364
    .line 365
    .line 366
    move-result-wide v10

    .line 367
    const-wide/high16 v12, 0x4008000000000000L    # 3.0

    .line 368
    .line 369
    cmpl-double v14, v10, v12

    .line 370
    .line 371
    if-lez v14, :cond_10

    .line 372
    .line 373
    add-int/2addr v8, v9

    .line 374
    aput v3, v1, v2

    .line 375
    .line 376
    :cond_10
    add-int/2addr v2, v9

    .line 377
    move-object/from16 v3, v18

    .line 378
    .line 379
    move/from16 v10, v21

    .line 380
    .line 381
    move-object/from16 v9, v22

    .line 382
    .line 383
    goto :goto_e

    .line 384
    :cond_11
    move-object/from16 v18, v3

    .line 385
    .line 386
    move-object/from16 v22, v9

    .line 387
    .line 388
    move/from16 v21, v10

    .line 389
    .line 390
    if-nez v8, :cond_12

    .line 391
    .line 392
    if-eqz p1, :cond_12

    .line 393
    .line 394
    const/4 v14, 0x0

    .line 395
    move-object/from16 v10, p0

    .line 396
    .line 397
    goto/16 :goto_14

    .line 398
    .line 399
    :cond_12
    new-array v2, v4, [D

    .line 400
    .line 401
    new-array v3, v4, [D

    .line 402
    .line 403
    new-array v8, v4, [D

    .line 404
    .line 405
    move-object/from16 v10, p0

    .line 406
    .line 407
    const/4 v9, 0x0

    .line 408
    invoke-static {v10, v9}, Ljava/util/Arrays;->fill([II)V

    .line 409
    .line 410
    .line 411
    const/4 v11, 0x0

    .line 412
    :goto_11
    move/from16 v13, v21

    .line 413
    .line 414
    if-ge v11, v13, :cond_13

    .line 415
    .line 416
    aget v14, v1, v11

    .line 417
    .line 418
    aget-object v15, v5, v11

    .line 419
    .line 420
    aget v12, v0, v11

    .line 421
    .line 422
    aget v16, v10, v14

    .line 423
    .line 424
    add-int v16, v16, v12

    .line 425
    .line 426
    aput v16, v10, v14

    .line 427
    .line 428
    aget-wide v19, v2, v14

    .line 429
    .line 430
    aget-wide v23, v15, v9

    .line 431
    .line 432
    move-object v9, v0

    .line 433
    move-object/from16 v21, v1

    .line 434
    .line 435
    int-to-double v0, v12

    .line 436
    mul-double v23, v23, v0

    .line 437
    .line 438
    add-double v19, v19, v23

    .line 439
    .line 440
    aput-wide v19, v2, v14

    .line 441
    .line 442
    aget-wide v19, v3, v14

    .line 443
    .line 444
    const/4 v12, 0x1

    .line 445
    aget-wide v23, v15, v12

    .line 446
    .line 447
    mul-double v23, v23, v0

    .line 448
    .line 449
    add-double v19, v19, v23

    .line 450
    .line 451
    aput-wide v19, v3, v14

    .line 452
    .line 453
    aget-wide v19, v8, v14

    .line 454
    .line 455
    const/16 v17, 0x2

    .line 456
    .line 457
    aget-wide v23, v15, v17

    .line 458
    .line 459
    mul-double v23, v23, v0

    .line 460
    .line 461
    add-double v19, v19, v23

    .line 462
    .line 463
    aput-wide v19, v8, v14

    .line 464
    .line 465
    add-int/2addr v11, v12

    .line 466
    move-object v0, v9

    .line 467
    move-object/from16 v1, v21

    .line 468
    .line 469
    const/4 v9, 0x0

    .line 470
    move/from16 v21, v13

    .line 471
    .line 472
    goto :goto_11

    .line 473
    :cond_13
    move-object v9, v0

    .line 474
    move-object/from16 v21, v1

    .line 475
    .line 476
    const/4 v0, 0x0

    .line 477
    :goto_12
    if-ge v0, v4, :cond_15

    .line 478
    .line 479
    aget v1, v10, v0

    .line 480
    .line 481
    if-nez v1, :cond_14

    .line 482
    .line 483
    const/4 v1, 0x3

    .line 484
    new-array v1, v1, [D

    .line 485
    .line 486
    fill-array-data v1, :array_0

    .line 487
    .line 488
    .line 489
    aput-object v1, v6, v0

    .line 490
    .line 491
    const/4 v11, 0x1

    .line 492
    const/4 v12, 0x2

    .line 493
    const/4 v14, 0x0

    .line 494
    goto :goto_13

    .line 495
    :cond_14
    aget-wide v11, v2, v0

    .line 496
    .line 497
    int-to-double v14, v1

    .line 498
    div-double/2addr v11, v14

    .line 499
    aget-wide v19, v3, v0

    .line 500
    .line 501
    div-double v19, v19, v14

    .line 502
    .line 503
    aget-wide v23, v8, v0

    .line 504
    .line 505
    div-double v23, v23, v14

    .line 506
    .line 507
    aget-object v1, v6, v0

    .line 508
    .line 509
    const/4 v14, 0x0

    .line 510
    aput-wide v11, v1, v14

    .line 511
    .line 512
    const/4 v11, 0x1

    .line 513
    aput-wide v19, v1, v11

    .line 514
    .line 515
    const/4 v12, 0x2

    .line 516
    aput-wide v23, v1, v12

    .line 517
    .line 518
    :goto_13
    add-int/2addr v0, v11

    .line 519
    goto :goto_12

    .line 520
    :cond_15
    const/4 v11, 0x1

    .line 521
    const/4 v14, 0x0

    .line 522
    add-int/lit8 v12, p1, 0x1

    .line 523
    .line 524
    move-object v0, v9

    .line 525
    move-object v11, v10

    .line 526
    move v10, v13

    .line 527
    move-object/from16 v3, v18

    .line 528
    .line 529
    move-object/from16 v1, v21

    .line 530
    .line 531
    move-object/from16 v9, v22

    .line 532
    .line 533
    const/4 v2, 0x1

    .line 534
    goto/16 :goto_a

    .line 535
    .line 536
    :cond_16
    move-object v10, v11

    .line 537
    const/4 v14, 0x0

    .line 538
    :goto_14
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 539
    .line 540
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 541
    .line 542
    .line 543
    const/4 v8, 0x0

    .line 544
    :goto_15
    if-ge v8, v4, :cond_19

    .line 545
    .line 546
    aget v1, v10, v8

    .line 547
    .line 548
    if-nez v1, :cond_17

    .line 549
    .line 550
    :goto_16
    const/4 v1, 0x1

    .line 551
    goto :goto_17

    .line 552
    :cond_17
    aget-object v2, v6, v8

    .line 553
    .line 554
    invoke-interface {v7, v2}, Lcom/ninja/engine/pg;->OooO0O0([D)I

    .line 555
    .line 556
    .line 557
    move-result v2

    .line 558
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 559
    .line 560
    .line 561
    move-result-object v3

    .line 562
    invoke-interface {v0, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 563
    .line 564
    .line 565
    move-result v3

    .line 566
    if-eqz v3, :cond_18

    .line 567
    .line 568
    goto :goto_16

    .line 569
    :cond_18
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 570
    .line 571
    .line 572
    move-result-object v2

    .line 573
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 574
    .line 575
    .line 576
    move-result-object v1

    .line 577
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 578
    .line 579
    .line 580
    goto :goto_16

    .line 581
    :goto_17
    add-int/2addr v8, v1

    .line 582
    goto :goto_15

    .line 583
    :cond_19
    return-object v0

    .line 584
    nop

    .line 585
    :array_0
    .array-data 8
        0x0
        0x0
        0x0
    .end array-data
.end method
