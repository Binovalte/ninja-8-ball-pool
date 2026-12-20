.class public Lcom/ninja/engine/Cq$OooO00o;
.super Ljava/util/TimerTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Cq;->o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroid/widget/TextView;

.field public final synthetic OooOo:Landroid/widget/TextView;

.field public final synthetic OooOo0:Landroid/widget/TextView;

.field public final synthetic OooOo00:Landroid/widget/TextView;

.field public final synthetic OooOo0O:Landroid/widget/TextView;

.field public final synthetic OooOo0o:Landroid/app/ActivityManager;

.field public final synthetic OooOoO0:Lcom/ninja/engine/Cq;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Cq;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/app/ActivityManager;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOoO0:Lcom/ninja/engine/Cq;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOOoo:Landroid/widget/TextView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOo00:Landroid/widget/TextView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOo0:Landroid/widget/TextView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOo0O:Landroid/widget/TextView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOo0o:Landroid/app/ActivityManager;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOo:Landroid/widget/TextView;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/Cq$OooO00o;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/app/ActivityManager;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lcom/ninja/engine/Cq$OooO00o;->OooO0O0(Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/app/ActivityManager;Landroid/widget/TextView;)V

    return-void
.end method


# virtual methods
.method public final synthetic OooO0O0(Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/app/ActivityManager;Landroid/widget/TextView;)V
    .locals 14

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p6

    .line 3
    .line 4
    iget-object v2, v0, Lcom/ninja/engine/Cq$OooO00o;->OooOoO0:Lcom/ninja/engine/Cq;

    .line 5
    .line 6
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->OooOO0O()Lcom/ninja/engine/oo0O0000;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    add-int/lit8 v3, v3, -0x3

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 41
    .line 42
    .line 43
    move-result-wide v2

    .line 44
    iget-object v4, v0, Lcom/ninja/engine/Cq$OooO00o;->OooOoO0:Lcom/ninja/engine/Cq;

    .line 45
    .line 46
    invoke-static {v4}, Lcom/ninja/engine/Cq;->o00O00o0(Lcom/ninja/engine/Cq;)J

    .line 47
    .line 48
    .line 49
    move-result-wide v4

    .line 50
    sub-long/2addr v4, v2

    .line 51
    long-to-float v2, v4

    .line 52
    const v3, 0x47a8c000    # 86400.0f

    .line 53
    .line 54
    .line 55
    div-float v3, v2, v3

    .line 56
    .line 57
    float-to-double v6, v3

    .line 58
    invoke-static {v6, v7}, Ljava/lang/Math;->floor(D)D

    .line 59
    .line 60
    .line 61
    move-result-wide v6

    .line 62
    invoke-static {v6, v7}, Ljava/lang/Math;->abs(D)D

    .line 63
    .line 64
    .line 65
    move-result-wide v6

    .line 66
    double-to-long v6, v6

    .line 67
    const/high16 v3, 0x45610000    # 3600.0f

    .line 68
    .line 69
    div-float v3, v2, v3

    .line 70
    .line 71
    const/high16 v8, 0x41c00000    # 24.0f

    .line 72
    .line 73
    rem-float/2addr v3, v8

    .line 74
    float-to-double v8, v3

    .line 75
    invoke-static {v8, v9}, Ljava/lang/Math;->floor(D)D

    .line 76
    .line 77
    .line 78
    move-result-wide v8

    .line 79
    invoke-static {v8, v9}, Ljava/lang/Math;->abs(D)D

    .line 80
    .line 81
    .line 82
    move-result-wide v8

    .line 83
    double-to-long v8, v8

    .line 84
    const/high16 v3, 0x42700000    # 60.0f

    .line 85
    .line 86
    div-float/2addr v2, v3

    .line 87
    rem-float/2addr v2, v3

    .line 88
    float-to-double v2, v2

    .line 89
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 90
    .line 91
    .line 92
    move-result-wide v2

    .line 93
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(D)D

    .line 94
    .line 95
    .line 96
    move-result-wide v2

    .line 97
    double-to-long v2, v2

    .line 98
    const-wide/16 v10, 0x3c

    .line 99
    .line 100
    rem-long/2addr v4, v10

    .line 101
    long-to-double v4, v4

    .line 102
    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    .line 103
    .line 104
    .line 105
    move-result-wide v4

    .line 106
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    .line 107
    .line 108
    .line 109
    move-result-wide v4

    .line 110
    double-to-long v4, v4

    .line 111
    const-string v10, "0"

    .line 112
    .line 113
    const-wide/16 v11, 0xa

    .line 114
    .line 115
    cmp-long v13, v6, v11

    .line 116
    .line 117
    if-gez v13, :cond_1

    .line 118
    .line 119
    new-instance v13, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v13, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    :goto_0
    move-object v7, p1

    .line 135
    goto :goto_1

    .line 136
    :cond_1
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    goto :goto_0

    .line 141
    :goto_1
    invoke-virtual {p1, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 142
    .line 143
    .line 144
    cmp-long v6, v8, v11

    .line 145
    .line 146
    if-gez v6, :cond_2

    .line 147
    .line 148
    new-instance v6, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v6, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    :goto_2
    move-object/from16 v8, p2

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_2
    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    goto :goto_2

    .line 171
    :goto_3
    invoke-virtual {v8, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 172
    .line 173
    .line 174
    cmp-long v6, v2, v11

    .line 175
    .line 176
    if-gez v6, :cond_3

    .line 177
    .line 178
    new-instance v6, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v6, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    :goto_4
    move-object/from16 v3, p3

    .line 194
    .line 195
    goto :goto_5

    .line 196
    :cond_3
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    goto :goto_4

    .line 201
    :goto_5
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 202
    .line 203
    .line 204
    cmp-long v2, v4, v11

    .line 205
    .line 206
    if-gez v2, :cond_4

    .line 207
    .line 208
    new-instance v2, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    :goto_6
    move-object/from16 v4, p4

    .line 224
    .line 225
    goto :goto_7

    .line 226
    :cond_4
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    goto :goto_6

    .line 231
    :goto_7
    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    const-string v5, "00"

    .line 239
    .line 240
    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    if-eqz v2, :cond_6

    .line 245
    .line 246
    invoke-virtual/range {p2 .. p2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    if-eqz v2, :cond_6

    .line 255
    .line 256
    invoke-virtual/range {p3 .. p3}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    if-eqz v2, :cond_6

    .line 265
    .line 266
    invoke-virtual/range {p4 .. p4}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    if-eqz v2, :cond_6

    .line 275
    .line 276
    const-string v2, "com.miniclip.eightballpool"

    .line 277
    .line 278
    move-object/from16 v3, p5

    .line 279
    .line 280
    invoke-virtual {v3, v2}, Landroid/app/ActivityManager;->killBackgroundProcesses(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    sget-object v2, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 284
    .line 285
    if-eqz v2, :cond_5

    .line 286
    .line 287
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    const-string v3, "user-status"

    .line 292
    .line 293
    invoke-interface {v2, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 298
    .line 299
    .line 300
    :cond_5
    sget v2, Lcom/ninja/engine/Yi$OooOO0;->o0000o0O:I

    .line 301
    .line 302
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 303
    .line 304
    .line 305
    const v2, -0xadae

    .line 306
    .line 307
    .line 308
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 309
    .line 310
    .line 311
    iget-object v1, v0, Lcom/ninja/engine/Cq$OooO00o;->OooOoO0:Lcom/ninja/engine/Cq;

    .line 312
    .line 313
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    invoke-virtual {v1}, Landroid/app/Activity;->recreate()V

    .line 318
    .line 319
    .line 320
    :cond_6
    return-void
.end method

.method public run()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOoO0:Lcom/ninja/engine/Cq;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->OooOO0O()Lcom/ninja/engine/oo0O0000;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOoO0:Lcom/ninja/engine/Cq;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v3, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOOoo:Landroid/widget/TextView;

    .line 17
    .line 18
    iget-object v4, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOo00:Landroid/widget/TextView;

    .line 19
    .line 20
    iget-object v5, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOo0:Landroid/widget/TextView;

    .line 21
    .line 22
    iget-object v6, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOo0O:Landroid/widget/TextView;

    .line 23
    .line 24
    iget-object v7, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOo0o:Landroid/app/ActivityManager;

    .line 25
    .line 26
    iget-object v8, p0, Lcom/ninja/engine/Cq$OooO00o;->OooOo:Landroid/widget/TextView;

    .line 27
    .line 28
    new-instance v9, Lcom/ninja/engine/Bq;

    .line 29
    .line 30
    move-object v1, v9

    .line 31
    move-object v2, p0

    .line 32
    invoke-direct/range {v1 .. v8}, Lcom/ninja/engine/Bq;-><init>(Lcom/ninja/engine/Cq$OooO00o;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/app/ActivityManager;Landroid/widget/TextView;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v9}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
