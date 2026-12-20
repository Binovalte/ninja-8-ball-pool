.class public Lcom/ninja/engine/Ta;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Lcom/ninja/engine/rQ;",
        "Ljava/lang/Integer;",
        "Lcom/ninja/engine/ic;",
        ">;"
    }
.end annotation


# instance fields
.field public OooO00o:Z

.field public OooO0O0:Lcom/ninja/engine/rQ;

.field public OooO0OO:Landroid/app/ProgressDialog;

.field public OooO0Oo:Lcom/ninja/engine/iQ;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/rQ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/iQ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/Ta;->OooO00o:Z

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Ta;->OooO0o(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o(Z)Lcom/ninja/engine/Ta;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/Ta;->OooO00o:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final OooO0O0()Lcom/ninja/engine/ic;
    .locals 10
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    :try_start_0
    iget-boolean v3, p0, Lcom/ninja/engine/Ta;->OooO00o:Z

    .line 9
    .line 10
    if-eqz v3, :cond_0

    .line 11
    .line 12
    iget-object v3, p0, Lcom/ninja/engine/Ta;->OooO0O0:Lcom/ninja/engine/rQ;

    .line 13
    .line 14
    iget-object v3, v3, Lcom/ninja/engine/rQ;->OooO0O0:Ljava/net/URL;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    new-instance v4, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v5, "URI: "

    .line 26
    .line 27
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {p0, v3}, Lcom/ninja/engine/Ta;->OooO0oO(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    goto/16 :goto_b

    .line 43
    .line 44
    :catch_0
    nop

    .line 45
    move-object v3, v2

    .line 46
    goto/16 :goto_c

    .line 47
    .line 48
    :cond_0
    :goto_0
    iget-object v3, p0, Lcom/ninja/engine/Ta;->OooO0O0:Lcom/ninja/engine/rQ;

    .line 49
    .line 50
    iget-object v3, v3, Lcom/ninja/engine/rQ;->OooO0O0:Ljava/net/URL;

    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Ljavax/net/ssl/HttpsURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    :try_start_1
    iget-object v4, p0, Lcom/ninja/engine/Ta;->OooO0O0:Lcom/ninja/engine/rQ;

    .line 59
    .line 60
    iget-object v4, v4, Lcom/ninja/engine/rQ;->OooO0Oo:Lcom/ninja/engine/rQ$OooO00o;

    .line 61
    .line 62
    sget-object v5, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 63
    .line 64
    const-string v6, "GET"

    .line 65
    .line 66
    const-string v7, "POST"

    .line 67
    .line 68
    if-ne v4, v5, :cond_1

    .line 69
    .line 70
    move-object v4, v7

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    move-object v4, v6

    .line 73
    :goto_1
    :try_start_2
    invoke-virtual {v3, v4}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-boolean v4, p0, Lcom/ninja/engine/Ta;->OooO00o:Z

    .line 77
    .line 78
    if-eqz v4, :cond_3

    .line 79
    .line 80
    iget-object v4, p0, Lcom/ninja/engine/Ta;->OooO0O0:Lcom/ninja/engine/rQ;

    .line 81
    .line 82
    iget-object v4, v4, Lcom/ninja/engine/rQ;->OooO0Oo:Lcom/ninja/engine/rQ$OooO00o;

    .line 83
    .line 84
    if-ne v4, v5, :cond_2

    .line 85
    .line 86
    move-object v6, v7

    .line 87
    :cond_2
    new-instance v4, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v5, "Method: "

    .line 93
    .line 94
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    invoke-virtual {p0, v4}, Lcom/ninja/engine/Ta;->OooO0oO(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    goto :goto_2

    .line 108
    :catchall_1
    move-exception v0

    .line 109
    move-object v2, v3

    .line 110
    goto/16 :goto_b

    .line 111
    .line 112
    :catch_1
    nop

    .line 113
    goto/16 :goto_c

    .line 114
    .line 115
    :cond_3
    :goto_2
    const/16 v4, 0x7530

    .line 116
    .line 117
    invoke-virtual {v3, v4}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v3, v4}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 121
    .line 122
    .line 123
    const/4 v4, 0x1

    .line 124
    invoke-virtual {v3, v4}, Ljava/net/URLConnection;->setDoInput(Z)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v3, v4}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v3}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    new-instance v6, Ljava/io/BufferedWriter;

    .line 135
    .line 136
    new-instance v7, Ljava/io/OutputStreamWriter;

    .line 137
    .line 138
    sget-object v8, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 139
    .line 140
    invoke-direct {v7, v5, v8}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    .line 141
    .line 142
    .line 143
    invoke-direct {v6, v7}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    .line 144
    .line 145
    .line 146
    iget-object v7, p0, Lcom/ninja/engine/Ta;->OooO0O0:Lcom/ninja/engine/rQ;

    .line 147
    .line 148
    iget-object v7, v7, Lcom/ninja/engine/rQ;->OooO0OO:Lcom/ninja/engine/XP;

    .line 149
    .line 150
    invoke-virtual {p0, v7}, Lcom/ninja/engine/Ta;->OooO0Oo(Ljava/util/Map;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    iget-boolean v8, p0, Lcom/ninja/engine/Ta;->OooO00o:Z

    .line 155
    .line 156
    if-eqz v8, :cond_4

    .line 157
    .line 158
    new-instance v8, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    const-string v9, "Params: "

    .line 164
    .line 165
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    invoke-virtual {p0, v8}, Lcom/ninja/engine/Ta;->OooO0oO(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    :cond_4
    invoke-virtual {v6, v7}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v6}, Ljava/io/BufferedWriter;->flush()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v6}, Ljava/io/BufferedWriter;->close()V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v5}, Ljava/io/OutputStream;->close()V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 191
    .line 192
    .line 193
    move-result v5
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 194
    :try_start_3
    iget-boolean v6, p0, Lcom/ninja/engine/Ta;->OooO00o:Z

    .line 195
    .line 196
    if-eqz v6, :cond_5

    .line 197
    .line 198
    new-instance v6, Ljava/lang/StringBuilder;

    .line 199
    .line 200
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 201
    .line 202
    .line 203
    const-string v7, "RCode: "

    .line 204
    .line 205
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    invoke-virtual {p0, v6}, Lcom/ninja/engine/Ta;->OooO0oO(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 216
    .line 217
    .line 218
    goto :goto_3

    .line 219
    :catch_2
    nop

    .line 220
    move v1, v5

    .line 221
    goto/16 :goto_c

    .line 222
    .line 223
    :cond_5
    :goto_3
    const/16 v6, 0xc8

    .line 224
    .line 225
    const-string v7, "\n"

    .line 226
    .line 227
    const/4 v8, 0x0

    .line 228
    if-ne v5, v6, :cond_a

    .line 229
    .line 230
    :try_start_4
    const-string v6, "X-xCode"

    .line 231
    .line 232
    invoke-virtual {v3, v6, v1}, Ljava/net/URLConnection;->getHeaderFieldInt(Ljava/lang/String;I)I

    .line 233
    .line 234
    .line 235
    move-result v6
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 236
    if-eq v6, v1, :cond_7

    .line 237
    .line 238
    :try_start_5
    iget-boolean v1, p0, Lcom/ninja/engine/Ta;->OooO00o:Z

    .line 239
    .line 240
    if-eqz v1, :cond_6

    .line 241
    .line 242
    new-instance v1, Ljava/lang/StringBuilder;

    .line 243
    .line 244
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 245
    .line 246
    .line 247
    const-string v5, "xCode: "

    .line 248
    .line 249
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    invoke-virtual {p0, v1}, Lcom/ninja/engine/Ta;->OooO0oO(Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 260
    .line 261
    .line 262
    goto :goto_4

    .line 263
    :catch_3
    nop

    .line 264
    move v1, v6

    .line 265
    goto :goto_c

    .line 266
    :cond_6
    :goto_4
    move v1, v6

    .line 267
    goto :goto_5

    .line 268
    :cond_7
    move v1, v5

    .line 269
    :goto_5
    :try_start_6
    invoke-virtual {v3}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    new-instance v6, Ljava/io/BufferedReader;

    .line 274
    .line 275
    new-instance v9, Ljava/io/InputStreamReader;

    .line 276
    .line 277
    invoke-direct {v9, v5}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 278
    .line 279
    .line 280
    invoke-direct {v6, v9}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 281
    .line 282
    .line 283
    :goto_6
    invoke-virtual {v6}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    if-eqz v5, :cond_9

    .line 288
    .line 289
    if-eqz v4, :cond_8

    .line 290
    .line 291
    const/4 v4, 0x0

    .line 292
    goto :goto_7

    .line 293
    :cond_8
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    :goto_7
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 297
    .line 298
    .line 299
    goto :goto_6

    .line 300
    :cond_9
    move v5, v1

    .line 301
    goto :goto_a

    .line 302
    :cond_a
    :try_start_7
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    new-instance v6, Ljava/io/BufferedReader;

    .line 307
    .line 308
    new-instance v9, Ljava/io/InputStreamReader;

    .line 309
    .line 310
    invoke-direct {v9, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 311
    .line 312
    .line 313
    invoke-direct {v6, v9}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 314
    .line 315
    .line 316
    :goto_8
    invoke-virtual {v6}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    if-eqz v1, :cond_c

    .line 321
    .line 322
    if-eqz v4, :cond_b

    .line 323
    .line 324
    const/4 v4, 0x0

    .line 325
    goto :goto_9

    .line 326
    :cond_b
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    :goto_9
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 330
    .line 331
    .line 332
    goto :goto_8

    .line 333
    :cond_c
    :goto_a
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 334
    .line 335
    .line 336
    goto :goto_d

    .line 337
    :goto_b
    if-eqz v2, :cond_d

    .line 338
    .line 339
    invoke-virtual {v2}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 340
    .line 341
    .line 342
    :cond_d
    throw v0

    .line 343
    :goto_c
    if-eqz v3, :cond_e

    .line 344
    .line 345
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 346
    .line 347
    .line 348
    :cond_e
    move v5, v1

    .line 349
    :goto_d
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->trimToSize()V

    .line 350
    .line 351
    .line 352
    iget-boolean v1, p0, Lcom/ninja/engine/Ta;->OooO00o:Z

    .line 353
    .line 354
    if-eqz v1, :cond_f

    .line 355
    .line 356
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    new-instance v3, Ljava/lang/StringBuilder;

    .line 361
    .line 362
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 363
    .line 364
    .line 365
    const-string v4, "Body: "

    .line 366
    .line 367
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    invoke-virtual {p0, v1}, Lcom/ninja/engine/Ta;->OooO0oO(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    :cond_f
    new-instance v1, Lcom/ninja/engine/ic;

    .line 381
    .line 382
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    invoke-direct {v1, v5, v2, v0}, Lcom/ninja/engine/ic;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    return-object v1
.end method

.method public varargs OooO0OO([Lcom/ninja/engine/rQ;)Lcom/ninja/engine/ic;
    .locals 0
    .param p1    # [Lcom/ninja/engine/rQ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Ta;->OooO0O0()Lcom/ninja/engine/ic;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final OooO0Oo(Ljava/util/Map;)Ljava/lang/String;
    .locals 5
    .param p1    # Ljava/util/Map;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, ""

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v1, 0x1

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Ljava/util/Map$Entry;

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const-string v3, "&"

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    :goto_1
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/lang/String;

    .line 46
    .line 47
    const-string v4, "UTF-8"

    .line 48
    .line 49
    invoke-static {v3, v4}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v3, "="

    .line 57
    .line 58
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {v2, v4}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1
.end method

.method public final OooO0o(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Ta;->OooO0O0:Lcom/ninja/engine/rQ;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/Ta;->OooO0Oo:Lcom/ninja/engine/iQ;

    .line 4
    .line 5
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/ic;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/ic;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onPostExecute(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Ta;->OooO0Oo:Lcom/ninja/engine/iQ;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Lcom/ninja/engine/iQ;->OooO00o(Lcom/ninja/engine/ic;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/Ta;->OooO0OO:Landroid/app/ProgressDialog;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/app/Dialog;->cancel()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final OooO0oO(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # [Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    check-cast p1, [Lcom/ninja/engine/rQ;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Ta;->OooO0OO([Lcom/ninja/engine/rQ;)Lcom/ninja/engine/ic;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/ic;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Ta;->OooO0o0(Lcom/ninja/engine/ic;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPreExecute()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/os/AsyncTask;->onPreExecute()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Ta;->OooO0O0:Lcom/ninja/engine/rQ;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/ninja/engine/rQ;->OooO00o:Landroid/content/Context;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Landroid/app/ProgressDialog;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/Ta;->OooO0O0:Lcom/ninja/engine/rQ;

    .line 13
    .line 14
    iget-object v1, v1, Lcom/ninja/engine/rQ;->OooO00o:Landroid/content/Context;

    .line 15
    .line 16
    invoke-direct {v0, v1}, Landroid/app/ProgressDialog;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/ninja/engine/Ta;->OooO0OO:Landroid/app/ProgressDialog;

    .line 20
    .line 21
    const-string v1, "Connecting..."

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setTitle(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/ninja/engine/Ta;->OooO0OO:Landroid/app/ProgressDialog;

    .line 27
    .line 28
    const-string v1, "Connecting, please wait..."

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/ninja/engine/Ta;->OooO0OO:Landroid/app/ProgressDialog;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-virtual {v0, v1}, Landroid/app/ProgressDialog;->setIndeterminate(Z)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/ninja/engine/Ta;->OooO0OO:Landroid/app/ProgressDialog;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/ninja/engine/Ta;->OooO0OO:Landroid/app/ProgressDialog;

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method
