.class public Lcom/ninja/engine/m7$OooO0oO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/m7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0oO"
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/oO00oOO;

.field public OooO0O0:Lcom/ninja/engine/oO00oOO;

.field public OooO0OO:Landroidx/constraintlayout/widget/OooO0o;

.field public OooO0Oo:Landroidx/constraintlayout/widget/OooO0o;

.field public OooO0o:I

.field public OooO0o0:I

.field public final synthetic OooO0oO:Lcom/ninja/engine/m7;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/m7;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/ninja/engine/oO00oOO;

    .line 7
    .line 8
    invoke-direct {p1}, Lcom/ninja/engine/oO00oOO;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 12
    .line 13
    new-instance p1, Lcom/ninja/engine/oO00oOO;

    .line 14
    .line 15
    invoke-direct {p1}, Lcom/ninja/engine/oO00oOO;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0OO:Landroidx/constraintlayout/widget/OooO0o;

    .line 22
    .line 23
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0Oo:Landroidx/constraintlayout/widget/OooO0o;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public OooO(II)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0o0:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_1

    .line 4
    .line 5
    iget p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0o:I

    .line 6
    .line 7
    if-eq p2, p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 13
    :goto_1
    return p1
.end method

.method public OooO00o()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 10
    .line 11
    iget-object v2, v2, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    .line 14
    .line 15
    .line 16
    new-instance v2, Landroid/util/SparseArray;

    .line 17
    .line 18
    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    .line 19
    .line 20
    .line 21
    new-array v3, v1, [I

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    :goto_0
    if-ge v5, v1, :cond_0

    .line 25
    .line 26
    iget-object v6, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 27
    .line 28
    invoke-virtual {v6, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    new-instance v7, Lcom/ninja/engine/Z6;

    .line 33
    .line 34
    invoke-direct {v7, v6}, Lcom/ninja/engine/Z6;-><init>(Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v6}, Landroid/view/View;->getId()I

    .line 38
    .line 39
    .line 40
    move-result v8

    .line 41
    aput v8, v3, v5

    .line 42
    .line 43
    invoke-virtual {v2, v8, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object v8, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 47
    .line 48
    iget-object v8, v8, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 49
    .line 50
    invoke-virtual {v8, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    add-int/lit8 v5, v5, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/4 v5, 0x0

    .line 57
    :goto_1
    if-ge v5, v1, :cond_7

    .line 58
    .line 59
    iget-object v6, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 60
    .line 61
    invoke-virtual {v6, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    iget-object v7, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 66
    .line 67
    iget-object v7, v7, Lcom/ninja/engine/m7;->Ooooooo:Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-virtual {v7, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    move-object v13, v7

    .line 74
    check-cast v13, Lcom/ninja/engine/Z6;

    .line 75
    .line 76
    if-nez v13, :cond_1

    .line 77
    .line 78
    goto/16 :goto_4

    .line 79
    .line 80
    :cond_1
    iget-object v7, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0OO:Landroidx/constraintlayout/widget/OooO0o;

    .line 81
    .line 82
    const-string v14, ")"

    .line 83
    .line 84
    const-string v15, " ("

    .line 85
    .line 86
    const-string v12, "no widget for  "

    .line 87
    .line 88
    if-eqz v7, :cond_4

    .line 89
    .line 90
    iget-object v7, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 91
    .line 92
    invoke-virtual {v0, v7, v6}, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO(Lcom/ninja/engine/oO00oOO;Landroid/view/View;)Lcom/ninja/engine/oO00oOO0;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    if-eqz v7, :cond_2

    .line 97
    .line 98
    iget-object v8, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 99
    .line 100
    invoke-static {v8, v7}, Lcom/ninja/engine/m7;->OoooOoO(Lcom/ninja/engine/m7;Lcom/ninja/engine/oO00oOO0;)Landroid/graphics/Rect;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    iget-object v8, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0OO:Landroidx/constraintlayout/widget/OooO0o;

    .line 105
    .line 106
    iget-object v9, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 107
    .line 108
    invoke-virtual {v9}, Landroid/view/View;->getWidth()I

    .line 109
    .line 110
    .line 111
    move-result v9

    .line 112
    iget-object v10, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 113
    .line 114
    invoke-virtual {v10}, Landroid/view/View;->getHeight()I

    .line 115
    .line 116
    .line 117
    move-result v10

    .line 118
    invoke-virtual {v13, v7, v8, v9, v10}, Lcom/ninja/engine/Z6;->OoooOOO(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/OooO0o;II)V

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_2
    iget-object v7, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 123
    .line 124
    iget v7, v7, Lcom/ninja/engine/m7;->o0ooOoO:I

    .line 125
    .line 126
    if-eqz v7, :cond_3

    .line 127
    .line 128
    new-instance v7, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-static {}, Lcom/ninja/engine/oO0ooO0o;->OooO0oO()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-static {v6}, Lcom/ninja/engine/oO0ooO0o;->OooOO0O(Landroid/view/View;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v8

    .line 147
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    invoke-virtual {v8}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    :cond_3
    :goto_2
    move-object v4, v12

    .line 168
    goto :goto_3

    .line 169
    :cond_4
    iget-object v7, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 170
    .line 171
    invoke-static {v7}, Lcom/ninja/engine/m7;->Ooooo0o(Lcom/ninja/engine/m7;)Z

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    if-eqz v7, :cond_3

    .line 176
    .line 177
    iget-object v7, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 178
    .line 179
    iget-object v7, v7, Lcom/ninja/engine/m7;->o000:Ljava/util/HashMap;

    .line 180
    .line 181
    invoke-virtual {v7, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    move-object v8, v7

    .line 186
    check-cast v8, Lcom/ninja/engine/ZG;

    .line 187
    .line 188
    iget-object v7, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 189
    .line 190
    iget v10, v7, Lcom/ninja/engine/m7;->o0000ooO:I

    .line 191
    .line 192
    invoke-static {v7}, Lcom/ninja/engine/m7;->OoooOoo(Lcom/ninja/engine/m7;)I

    .line 193
    .line 194
    .line 195
    move-result v11

    .line 196
    iget-object v7, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 197
    .line 198
    invoke-static {v7}, Lcom/ninja/engine/m7;->Ooooo00(Lcom/ninja/engine/m7;)I

    .line 199
    .line 200
    .line 201
    move-result v16

    .line 202
    move-object v7, v13

    .line 203
    move-object v9, v6

    .line 204
    move-object v4, v12

    .line 205
    move/from16 v12, v16

    .line 206
    .line 207
    invoke-virtual/range {v7 .. v12}, Lcom/ninja/engine/Z6;->OoooOOo(Lcom/ninja/engine/ZG;Landroid/view/View;III)V

    .line 208
    .line 209
    .line 210
    :goto_3
    iget-object v7, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0Oo:Landroidx/constraintlayout/widget/OooO0o;

    .line 211
    .line 212
    if-eqz v7, :cond_6

    .line 213
    .line 214
    iget-object v7, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 215
    .line 216
    invoke-virtual {v0, v7, v6}, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO(Lcom/ninja/engine/oO00oOO;Landroid/view/View;)Lcom/ninja/engine/oO00oOO0;

    .line 217
    .line 218
    .line 219
    move-result-object v7

    .line 220
    if-eqz v7, :cond_5

    .line 221
    .line 222
    iget-object v4, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 223
    .line 224
    invoke-static {v4, v7}, Lcom/ninja/engine/m7;->OoooOoO(Lcom/ninja/engine/m7;Lcom/ninja/engine/oO00oOO0;)Landroid/graphics/Rect;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    iget-object v6, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0Oo:Landroidx/constraintlayout/widget/OooO0o;

    .line 229
    .line 230
    iget-object v7, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 231
    .line 232
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 233
    .line 234
    .line 235
    move-result v7

    .line 236
    iget-object v8, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 237
    .line 238
    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    .line 239
    .line 240
    .line 241
    move-result v8

    .line 242
    invoke-virtual {v13, v4, v6, v7, v8}, Lcom/ninja/engine/Z6;->OoooO(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/OooO0o;II)V

    .line 243
    .line 244
    .line 245
    goto :goto_4

    .line 246
    :cond_5
    iget-object v7, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 247
    .line 248
    iget v7, v7, Lcom/ninja/engine/m7;->o0ooOoO:I

    .line 249
    .line 250
    if-eqz v7, :cond_6

    .line 251
    .line 252
    new-instance v7, Ljava/lang/StringBuilder;

    .line 253
    .line 254
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 255
    .line 256
    .line 257
    invoke-static {}, Lcom/ninja/engine/oO0ooO0o;->OooO0oO()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v8

    .line 261
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-static {v6}, Lcom/ninja/engine/oO0ooO0o;->OooOO0O(Landroid/view/View;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v4

    .line 285
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    :cond_6
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 292
    .line 293
    goto/16 :goto_1

    .line 294
    .line 295
    :cond_7
    const/4 v4, 0x0

    .line 296
    :goto_5
    if-ge v4, v1, :cond_9

    .line 297
    .line 298
    aget v5, v3, v4

    .line 299
    .line 300
    invoke-virtual {v2, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v5

    .line 304
    check-cast v5, Lcom/ninja/engine/Z6;

    .line 305
    .line 306
    invoke-virtual {v5}, Lcom/ninja/engine/Z6;->OooOO0O()I

    .line 307
    .line 308
    .line 309
    move-result v6

    .line 310
    const/4 v7, -0x1

    .line 311
    if-eq v6, v7, :cond_8

    .line 312
    .line 313
    invoke-virtual {v2, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v6

    .line 317
    check-cast v6, Lcom/ninja/engine/Z6;

    .line 318
    .line 319
    invoke-virtual {v5, v6}, Lcom/ninja/engine/Z6;->Ooooo00(Lcom/ninja/engine/Z6;)V

    .line 320
    .line 321
    .line 322
    :cond_8
    add-int/lit8 v4, v4, 0x1

    .line 323
    .line 324
    goto :goto_5

    .line 325
    :cond_9
    return-void
.end method

.method public final OooO0O0(II)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->getOptimizationLevel()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 8
    .line 9
    iget v2, v1, Lcom/ninja/engine/m7;->OooooOO:I

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/ninja/engine/m7;->getStartState()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-ne v2, v1, :cond_6

    .line 16
    .line 17
    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 20
    .line 21
    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0Oo:Landroidx/constraintlayout/widget/OooO0o;

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    iget v4, v3, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I

    .line 26
    .line 27
    if-nez v4, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v4, p2

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    move v4, p1

    .line 33
    :goto_1
    if-eqz v3, :cond_3

    .line 34
    .line 35
    iget v3, v3, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I

    .line 36
    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move v3, p1

    .line 41
    goto :goto_3

    .line 42
    :cond_3
    :goto_2
    move v3, p2

    .line 43
    :goto_3
    invoke-static {v1, v2, v0, v4, v3}, Lcom/ninja/engine/m7;->OoooOO0(Lcom/ninja/engine/m7;Lcom/ninja/engine/oO00oOO;III)V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0OO:Landroidx/constraintlayout/widget/OooO0o;

    .line 47
    .line 48
    if-eqz v1, :cond_e

    .line 49
    .line 50
    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 51
    .line 52
    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 53
    .line 54
    iget v1, v1, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I

    .line 55
    .line 56
    if-nez v1, :cond_4

    .line 57
    .line 58
    move v4, p1

    .line 59
    goto :goto_4

    .line 60
    :cond_4
    move v4, p2

    .line 61
    :goto_4
    if-nez v1, :cond_5

    .line 62
    .line 63
    move p1, p2

    .line 64
    :cond_5
    invoke-static {v2, v3, v0, v4, p1}, Lcom/ninja/engine/m7;->o000oOoO(Lcom/ninja/engine/m7;Lcom/ninja/engine/oO00oOO;III)V

    .line 65
    .line 66
    .line 67
    goto :goto_9

    .line 68
    :cond_6
    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0OO:Landroidx/constraintlayout/widget/OooO0o;

    .line 69
    .line 70
    if-eqz v1, :cond_9

    .line 71
    .line 72
    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 73
    .line 74
    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 75
    .line 76
    iget v1, v1, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I

    .line 77
    .line 78
    if-nez v1, :cond_7

    .line 79
    .line 80
    move v4, p1

    .line 81
    goto :goto_5

    .line 82
    :cond_7
    move v4, p2

    .line 83
    :goto_5
    if-nez v1, :cond_8

    .line 84
    .line 85
    move v1, p2

    .line 86
    goto :goto_6

    .line 87
    :cond_8
    move v1, p1

    .line 88
    :goto_6
    invoke-static {v2, v3, v0, v4, v1}, Lcom/ninja/engine/m7;->OoooOOO(Lcom/ninja/engine/m7;Lcom/ninja/engine/oO00oOO;III)V

    .line 89
    .line 90
    .line 91
    :cond_9
    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 92
    .line 93
    iget-object v2, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 94
    .line 95
    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0Oo:Landroidx/constraintlayout/widget/OooO0o;

    .line 96
    .line 97
    if-eqz v3, :cond_b

    .line 98
    .line 99
    iget v4, v3, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I

    .line 100
    .line 101
    if-nez v4, :cond_a

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_a
    move v4, p2

    .line 105
    goto :goto_8

    .line 106
    :cond_b
    :goto_7
    move v4, p1

    .line 107
    :goto_8
    if-eqz v3, :cond_c

    .line 108
    .line 109
    iget v3, v3, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I

    .line 110
    .line 111
    if-nez v3, :cond_d

    .line 112
    .line 113
    :cond_c
    move p1, p2

    .line 114
    :cond_d
    invoke-static {v1, v2, v0, v4, p1}, Lcom/ninja/engine/m7;->OoooOOo(Lcom/ninja/engine/m7;Lcom/ninja/engine/oO00oOO;III)V

    .line 115
    .line 116
    .line 117
    :cond_e
    :goto_9
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/oO00oOO;Lcom/ninja/engine/oO00oOO;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1, v1}, Lcom/ninja/engine/oO00oOO0;->OooOOO(Lcom/ninja/engine/oO00oOO0;Ljava/util/HashMap;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_5

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    .line 38
    .line 39
    instance-of v3, v2, Lcom/ninja/engine/o0O0oOoo;

    .line 40
    .line 41
    if-eqz v3, :cond_0

    .line 42
    .line 43
    new-instance v3, Lcom/ninja/engine/o0O0oOoo;

    .line 44
    .line 45
    invoke-direct {v3}, Lcom/ninja/engine/o0O0oOoo;-><init>()V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    instance-of v3, v2, Lcom/ninja/engine/oo0oooOO;

    .line 50
    .line 51
    if-eqz v3, :cond_1

    .line 52
    .line 53
    new-instance v3, Lcom/ninja/engine/oo0oooOO;

    .line 54
    .line 55
    invoke-direct {v3}, Lcom/ninja/engine/oo0oooOO;-><init>()V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    instance-of v3, v2, Lcom/ninja/engine/oo000oO0;

    .line 60
    .line 61
    if-eqz v3, :cond_2

    .line 62
    .line 63
    new-instance v3, Lcom/ninja/engine/oo000oO0;

    .line 64
    .line 65
    invoke-direct {v3}, Lcom/ninja/engine/oo000oO0;-><init>()V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    instance-of v3, v2, Lcom/ninja/engine/eg;

    .line 70
    .line 71
    if-eqz v3, :cond_3

    .line 72
    .line 73
    new-instance v3, Lcom/ninja/engine/eg;

    .line 74
    .line 75
    invoke-direct {v3}, Lcom/ninja/engine/eg;-><init>()V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    instance-of v3, v2, Lcom/ninja/engine/ooO0OO0O;

    .line 80
    .line 81
    if-eqz v3, :cond_4

    .line 82
    .line 83
    new-instance v3, Lcom/ninja/engine/ooO0OOO0;

    .line 84
    .line 85
    invoke-direct {v3}, Lcom/ninja/engine/ooO0OOO0;-><init>()V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_4
    new-instance v3, Lcom/ninja/engine/oO00oOO0;

    .line 90
    .line 91
    invoke-direct {v3}, Lcom/ninja/engine/oO00oOO0;-><init>()V

    .line 92
    .line 93
    .line 94
    :goto_1
    invoke-virtual {p2, v3}, Lcom/ninja/engine/BI;->OooO0OO(Lcom/ninja/engine/oO00oOO0;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_5
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    if-eqz p2, :cond_6

    .line 110
    .line 111
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    check-cast p2, Lcom/ninja/engine/oO00oOO0;

    .line 116
    .line 117
    invoke-virtual {v1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Lcom/ninja/engine/oO00oOO0;

    .line 122
    .line 123
    invoke-virtual {v0, p2, v1}, Lcom/ninja/engine/oO00oOO0;->OooOOO(Lcom/ninja/engine/oO00oOO0;Ljava/util/HashMap;)V

    .line 124
    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_6
    return-void
.end method

.method public final OooO0Oo(Ljava/lang/String;Lcom/ninja/engine/oO00oOO;)V
    .locals 9
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LogConditional"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/ninja/engine/oO00oOO0;->OooOo0o()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lcom/ninja/engine/oO0ooO0o;->OooOO0O(Landroid/view/View;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "  ========= "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_5

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "["

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, "] "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/oO00oOO0;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, ""

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v4, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object v6, v6, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    const-string v7, "_"

    if-eqz v6, :cond_0

    const-string v6, "T"

    goto :goto_1

    :cond_0
    move-object v6, v7

    :goto_1
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v4, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v5, :cond_1

    const-string v5, "B"

    goto :goto_2

    :cond_1
    move-object v5, v7

    :goto_2
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v4, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v5, :cond_2

    const-string v5, "L"

    goto :goto_3

    :cond_2
    move-object v5, v7

    :goto_3
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v4, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v5, :cond_3

    const-string v7, "R"

    :cond_3
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->OooOo0o()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/view/View;

    invoke-static {v6}, Lcom/ninja/engine/oO0ooO0o;->OooOO0O(Landroid/view/View;)Ljava/lang/String;

    move-result-object v7

    instance-of v8, v6, Landroid/widget/TextView;

    if-eqz v8, :cond_4

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "("

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    check-cast v6, Landroid/widget/TextView;

    invoke-virtual {v6}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v6

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, ")"

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    :cond_4
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "  "

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " done. "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method

.method public final OooO0o(Ljava/lang/String;Lcom/ninja/engine/oO00oOO0;)V
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LogConditional"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, " "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p2, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 12
    .line 13
    iget-object v1, v1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 14
    .line 15
    const-string v2, "B"

    .line 16
    .line 17
    const-string v3, "T"

    .line 18
    .line 19
    const-string v4, "__"

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v5, p2, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 32
    .line 33
    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 34
    .line 35
    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 36
    .line 37
    sget-object v6, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 38
    .line 39
    if-ne v5, v6, :cond_0

    .line 40
    .line 41
    move-object v5, v3

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object v5, v2

    .line 44
    :goto_0
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move-object v1, v4

    .line 53
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    new-instance v1, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v0, p2, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 69
    .line 70
    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 71
    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    new-instance v0, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget-object v5, p2, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 83
    .line 84
    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 85
    .line 86
    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 87
    .line 88
    sget-object v6, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 89
    .line 90
    if-ne v5, v6, :cond_2

    .line 91
    .line 92
    move-object v2, v3

    .line 93
    :cond_2
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    goto :goto_2

    .line 101
    :cond_3
    move-object v0, v4

    .line 102
    :goto_2
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    new-instance v1, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    iget-object v0, p2, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 118
    .line 119
    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 120
    .line 121
    const-string v2, "R"

    .line 122
    .line 123
    const-string v3, "L"

    .line 124
    .line 125
    if-eqz v0, :cond_5

    .line 126
    .line 127
    new-instance v0, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget-object v5, p2, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 136
    .line 137
    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 138
    .line 139
    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 140
    .line 141
    sget-object v6, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 142
    .line 143
    if-ne v5, v6, :cond_4

    .line 144
    .line 145
    move-object v5, v3

    .line 146
    goto :goto_3

    .line 147
    :cond_4
    move-object v5, v2

    .line 148
    :goto_3
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    goto :goto_4

    .line 156
    :cond_5
    move-object v0, v4

    .line 157
    :goto_4
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    new-instance v1, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    iget-object v0, p2, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 173
    .line 174
    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 175
    .line 176
    if-eqz v0, :cond_7

    .line 177
    .line 178
    new-instance v0, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    iget-object v4, p2, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 187
    .line 188
    iget-object v4, v4, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 189
    .line 190
    iget-object v4, v4, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 191
    .line 192
    sget-object v5, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 193
    .line 194
    if-ne v4, v5, :cond_6

    .line 195
    .line 196
    move-object v2, v3

    .line 197
    :cond_6
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    :cond_7
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    new-instance v1, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    const-string p1, " ---  "

    .line 223
    .line 224
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    return-void
.end method

.method public final OooO0o0(Ljava/lang/String;Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LogConditional"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, " "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOo00:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_0

    const-string v1, "SS"

    goto :goto_0

    :cond_0
    const-string v1, "__"

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOOoo:I

    const-string v3, "|__"

    if-eq v0, v2, :cond_1

    const-string v0, "|SE"

    goto :goto_1

    :cond_1
    move-object v0, v3

    :goto_1
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOo0:I

    if-eq v0, v2, :cond_2

    const-string v0, "|ES"

    goto :goto_2

    :cond_2
    move-object v0, v3

    :goto_2
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOo0O:I

    if-eq v0, v2, :cond_3

    const-string v0, "|EE"

    goto :goto_3

    :cond_3
    move-object v0, v3

    :goto_3
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooO0o0:I

    if-eq v0, v2, :cond_4

    const-string v0, "|LL"

    goto :goto_4

    :cond_4
    move-object v0, v3

    :goto_4
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooO0o:I

    if-eq v0, v2, :cond_5

    const-string v0, "|LR"

    goto :goto_5

    :cond_5
    move-object v0, v3

    :goto_5
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooO0oO:I

    if-eq v0, v2, :cond_6

    const-string v0, "|RL"

    goto :goto_6

    :cond_6
    move-object v0, v3

    :goto_6
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooO0oo:I

    if-eq v0, v2, :cond_7

    const-string v0, "|RR"

    goto :goto_7

    :cond_7
    move-object v0, v3

    :goto_7
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooO:I

    if-eq v0, v2, :cond_8

    const-string v0, "|TT"

    goto :goto_8

    :cond_8
    move-object v0, v3

    :goto_8
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOO0:I

    if-eq v0, v2, :cond_9

    const-string v0, "|TB"

    goto :goto_9

    :cond_9
    move-object v0, v3

    :goto_9
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOO0O:I

    if-eq v0, v2, :cond_a

    const-string v0, "|BT"

    goto :goto_a

    :cond_a
    move-object v0, v3

    :goto_a
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p2, p2, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooOO0o:I

    if-eq p2, v2, :cond_b

    const-string v3, "|BB"

    :cond_b
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method

.method public OooO0oO(Lcom/ninja/engine/oO00oOO;Landroid/view/View;)Lcom/ninja/engine/oO00oOO0;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOo0o()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne v0, p2, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    if-ge v1, v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/ninja/engine/oO00oOO0;

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOo0o()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-ne v3, p2, :cond_1

    .line 30
    .line 31
    return-object v2

    .line 32
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p1, 0x0

    .line 36
    return-object p1
.end method

.method public OooO0oo(Lcom/ninja/engine/oO00oOO;Landroidx/constraintlayout/widget/OooO0o;Landroidx/constraintlayout/widget/OooO0o;)V
    .locals 4

    .line 1
    iput-object p2, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0OO:Landroidx/constraintlayout/widget/OooO0o;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0Oo:Landroidx/constraintlayout/widget/OooO0o;

    .line 4
    .line 5
    new-instance p1, Lcom/ninja/engine/oO00oOO;

    .line 6
    .line 7
    invoke-direct {p1}, Lcom/ninja/engine/oO00oOO;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 11
    .line 12
    new-instance p1, Lcom/ninja/engine/oO00oOO;

    .line 13
    .line 14
    invoke-direct {p1}, Lcom/ninja/engine/oO00oOO;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 18
    .line 19
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/ninja/engine/m7;->OooooOO(Lcom/ninja/engine/m7;)Lcom/ninja/engine/oO00oOO;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO;->oo00o()Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oO00oOO;->o00O0OoO(Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/ninja/engine/m7;->OooooOo(Lcom/ninja/engine/m7;)Lcom/ninja/engine/oO00oOO;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO;->oo00o()Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oO00oOO;->o00O0OoO(Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/ninja/engine/BI;->o000ooo()V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/ninja/engine/BI;->o000ooo()V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/ninja/engine/m7;->Oooooo0(Lcom/ninja/engine/m7;)Lcom/ninja/engine/oO00oOO;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 66
    .line 67
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/m7$OooO0oO;->OooO0OO(Lcom/ninja/engine/oO00oOO;Lcom/ninja/engine/oO00oOO;)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 71
    .line 72
    invoke-static {p1}, Lcom/ninja/engine/m7;->Oooooo(Lcom/ninja/engine/m7;)Lcom/ninja/engine/oO00oOO;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 77
    .line 78
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/m7$OooO0oO;->OooO0OO(Lcom/ninja/engine/oO00oOO;Lcom/ninja/engine/oO00oOO;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 82
    .line 83
    iget p1, p1, Lcom/ninja/engine/m7;->o00Oo0:F

    .line 84
    .line 85
    float-to-double v0, p1

    .line 86
    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    .line 87
    .line 88
    cmpl-double p1, v0, v2

    .line 89
    .line 90
    if-lez p1, :cond_1

    .line 91
    .line 92
    if-eqz p2, :cond_0

    .line 93
    .line 94
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 95
    .line 96
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/m7$OooO0oO;->OooOOO0(Lcom/ninja/engine/oO00oOO;Landroidx/constraintlayout/widget/OooO0o;)V

    .line 97
    .line 98
    .line 99
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 100
    .line 101
    invoke-virtual {p0, p1, p3}, Lcom/ninja/engine/m7$OooO0oO;->OooOOO0(Lcom/ninja/engine/oO00oOO;Landroidx/constraintlayout/widget/OooO0o;)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 106
    .line 107
    invoke-virtual {p0, p1, p3}, Lcom/ninja/engine/m7$OooO0oO;->OooOOO0(Lcom/ninja/engine/oO00oOO;Landroidx/constraintlayout/widget/OooO0o;)V

    .line 108
    .line 109
    .line 110
    if-eqz p2, :cond_2

    .line 111
    .line 112
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 113
    .line 114
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/m7$OooO0oO;->OooOOO0(Lcom/ninja/engine/oO00oOO;Landroidx/constraintlayout/widget/OooO0o;)V

    .line 115
    .line 116
    .line 117
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 118
    .line 119
    iget-object p2, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 120
    .line 121
    invoke-static {p2}, Lcom/ninja/engine/m7;->OoooooO(Lcom/ninja/engine/m7;)Z

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO;->o00O0o0(Z)V

    .line 126
    .line 127
    .line 128
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 129
    .line 130
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO;->o00O0o0o()V

    .line 131
    .line 132
    .line 133
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 134
    .line 135
    iget-object p2, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 136
    .line 137
    invoke-static {p2}, Lcom/ninja/engine/m7;->Ooooooo(Lcom/ninja/engine/m7;)Z

    .line 138
    .line 139
    .line 140
    move-result p2

    .line 141
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO;->o00O0o0(Z)V

    .line 142
    .line 143
    .line 144
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO;->o00O0o0o()V

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 150
    .line 151
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    if-eqz p1, :cond_4

    .line 156
    .line 157
    iget p2, p1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 158
    .line 159
    const/4 p3, -0x2

    .line 160
    if-ne p2, p3, :cond_3

    .line 161
    .line 162
    iget-object p2, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 163
    .line 164
    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 165
    .line 166
    invoke-virtual {p2, v0}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    .line 167
    .line 168
    .line 169
    iget-object p2, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 170
    .line 171
    invoke-virtual {p2, v0}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    .line 172
    .line 173
    .line 174
    :cond_3
    iget p1, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 175
    .line 176
    if-ne p1, p3, :cond_4

    .line 177
    .line 178
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 179
    .line 180
    sget-object p2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 181
    .line 182
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    .line 183
    .line 184
    .line 185
    iget-object p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 186
    .line 187
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    .line 188
    .line 189
    .line 190
    :cond_4
    return-void
.end method

.method public OooOO0(II)V
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    iget-object v3, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 11
    .line 12
    iput v1, v3, Lcom/ninja/engine/m7;->o0000Oo:I

    .line 13
    .line 14
    iput v2, v3, Lcom/ninja/engine/m7;->o0000OoO:I

    .line 15
    .line 16
    invoke-virtual/range {p0 .. p2}, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0(II)V

    .line 17
    .line 18
    .line 19
    iget-object v3, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 20
    .line 21
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    instance-of v3, v3, Lcom/ninja/engine/m7;

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    const/4 v5, 0x0

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    const/high16 v3, 0x40000000    # 2.0f

    .line 32
    .line 33
    if-ne v1, v3, :cond_0

    .line 34
    .line 35
    if-ne v2, v3, :cond_0

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_0
    invoke-virtual/range {p0 .. p2}, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0(II)V

    .line 39
    .line 40
    .line 41
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 42
    .line 43
    iget-object v2, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 44
    .line 45
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    iput v2, v1, Lcom/ninja/engine/m7;->o0000OO:I

    .line 50
    .line 51
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 52
    .line 53
    iget-object v2, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 54
    .line 55
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    iput v2, v1, Lcom/ninja/engine/m7;->o0000OOO:I

    .line 60
    .line 61
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 62
    .line 63
    iget-object v2, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 64
    .line 65
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    iput v2, v1, Lcom/ninja/engine/m7;->o0000OOo:I

    .line 70
    .line 71
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 72
    .line 73
    iget-object v2, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 74
    .line 75
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    iput v2, v1, Lcom/ninja/engine/m7;->o0000Oo0:I

    .line 80
    .line 81
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 82
    .line 83
    iget v2, v1, Lcom/ninja/engine/m7;->o0000OO:I

    .line 84
    .line 85
    iget v3, v1, Lcom/ninja/engine/m7;->o0000OOo:I

    .line 86
    .line 87
    if-ne v2, v3, :cond_2

    .line 88
    .line 89
    iget v2, v1, Lcom/ninja/engine/m7;->o0000OOO:I

    .line 90
    .line 91
    iget v3, v1, Lcom/ninja/engine/m7;->o0000Oo0:I

    .line 92
    .line 93
    if-eq v2, v3, :cond_1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_1
    const/4 v2, 0x0

    .line 97
    goto :goto_1

    .line 98
    :cond_2
    :goto_0
    const/4 v2, 0x1

    .line 99
    :goto_1
    iput-boolean v2, v1, Lcom/ninja/engine/m7;->o0000OO0:Z

    .line 100
    .line 101
    :goto_2
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 102
    .line 103
    iget v2, v1, Lcom/ninja/engine/m7;->o0000OO:I

    .line 104
    .line 105
    iget v3, v1, Lcom/ninja/engine/m7;->o0000OOO:I

    .line 106
    .line 107
    iget v6, v1, Lcom/ninja/engine/m7;->o0000Oo:I

    .line 108
    .line 109
    const/high16 v7, -0x80000000

    .line 110
    .line 111
    if-eq v6, v7, :cond_4

    .line 112
    .line 113
    if-nez v6, :cond_3

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_3
    :goto_3
    move v11, v2

    .line 117
    goto :goto_5

    .line 118
    :cond_4
    :goto_4
    int-to-float v6, v2

    .line 119
    iget v8, v1, Lcom/ninja/engine/m7;->o0000o0:F

    .line 120
    .line 121
    iget v9, v1, Lcom/ninja/engine/m7;->o0000OOo:I

    .line 122
    .line 123
    sub-int/2addr v9, v2

    .line 124
    int-to-float v2, v9

    .line 125
    mul-float v8, v8, v2

    .line 126
    .line 127
    add-float/2addr v6, v8

    .line 128
    float-to-int v2, v6

    .line 129
    goto :goto_3

    .line 130
    :goto_5
    iget v2, v1, Lcom/ninja/engine/m7;->o0000OoO:I

    .line 131
    .line 132
    if-eq v2, v7, :cond_6

    .line 133
    .line 134
    if-nez v2, :cond_5

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_5
    :goto_6
    move v12, v3

    .line 138
    goto :goto_8

    .line 139
    :cond_6
    :goto_7
    int-to-float v2, v3

    .line 140
    iget v6, v1, Lcom/ninja/engine/m7;->o0000o0:F

    .line 141
    .line 142
    iget v1, v1, Lcom/ninja/engine/m7;->o0000Oo0:I

    .line 143
    .line 144
    sub-int/2addr v1, v3

    .line 145
    int-to-float v1, v1

    .line 146
    mul-float v6, v6, v1

    .line 147
    .line 148
    add-float/2addr v2, v6

    .line 149
    float-to-int v3, v2

    .line 150
    goto :goto_6

    .line 151
    :goto_8
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 152
    .line 153
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO;->o00O0OOO()Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-nez v1, :cond_8

    .line 158
    .line 159
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 160
    .line 161
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO;->o00O0OOO()Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-eqz v1, :cond_7

    .line 166
    .line 167
    goto :goto_9

    .line 168
    :cond_7
    const/4 v13, 0x0

    .line 169
    goto :goto_a

    .line 170
    :cond_8
    :goto_9
    const/4 v13, 0x1

    .line 171
    :goto_a
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO00o:Lcom/ninja/engine/oO00oOO;

    .line 172
    .line 173
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO;->oo0o0O0()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-nez v1, :cond_a

    .line 178
    .line 179
    iget-object v1, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    .line 180
    .line 181
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO;->oo0o0O0()Z

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    if-eqz v1, :cond_9

    .line 186
    .line 187
    goto :goto_b

    .line 188
    :cond_9
    const/4 v14, 0x0

    .line 189
    goto :goto_c

    .line 190
    :cond_a
    :goto_b
    const/4 v14, 0x1

    .line 191
    :goto_c
    iget-object v8, v0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 192
    .line 193
    move/from16 v9, p1

    .line 194
    .line 195
    move/from16 v10, p2

    .line 196
    .line 197
    invoke-static/range {v8 .. v14}, Lcom/ninja/engine/m7;->OoooO(Lcom/ninja/engine/m7;IIIIZZ)V

    .line 198
    .line 199
    .line 200
    return-void
.end method

.method public OooOO0O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/m7;->OoooO00(Lcom/ninja/engine/m7;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/ninja/engine/m7;->OoooO0(Lcom/ninja/engine/m7;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/m7$OooO0oO;->OooOO0(II)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/ninja/engine/m7;->OoooO0O(Lcom/ninja/engine/m7;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public OooOO0o(II)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0o0:I

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0o:I

    .line 4
    .line 5
    return-void
.end method

.method public final OooOOO0(Lcom/ninja/engine/oO00oOO;Landroidx/constraintlayout/widget/OooO0o;)V
    .locals 12

    .line 1
    new-instance v6, Landroid/util/SparseArray;

    invoke-direct {v6}, Landroid/util/SparseArray;-><init>()V

    new-instance v7, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;

    const/4 v0, -0x2

    invoke-direct {v7, v0, v0}, Landroidx/constraintlayout/widget/OooO0oO$OooO00o;-><init>(II)V

    invoke-virtual {v6}, Landroid/util/SparseArray;->clear()V

    const/4 v0, 0x0

    invoke-virtual {v6, v0, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual {v6, v0, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    if-eqz p2, :cond_0

    iget v0, p2, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    iget-object v1, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0O0:Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->getOptimizationLevel()I

    move-result v2

    iget-object v3, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    move-result v3

    const/high16 v4, 0x40000000    # 2.0f

    invoke-static {v3, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v3

    iget-object v5, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    move-result v5

    invoke-static {v5, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v4

    invoke-static {v0, v1, v2, v3, v4}, Lcom/ninja/engine/m7;->Oooo0oo(Lcom/ninja/engine/m7;Lcom/ninja/engine/oO00oOO;III)V

    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v8, 0x1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v1, v8}, Lcom/ninja/engine/oO00oOO0;->o0000o0o(Z)V

    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOo0o()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    invoke-virtual {v6, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_1
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    check-cast v10, Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v10}, Lcom/ninja/engine/oO00oOO0;->OooOo0o()Ljava/lang/Object;

    move-result-object v0

    move-object v11, v0

    check-cast v11, Landroid/view/View;

    invoke-virtual {v11}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual {p2, v0, v7}, Landroidx/constraintlayout/widget/OooO0o;->OooOo0(ILandroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;)V

    invoke-virtual {v11}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual {p2, v0}, Landroidx/constraintlayout/widget/OooO0o;->o0ooOOo(I)I

    move-result v0

    invoke-virtual {v10, v0}, Lcom/ninja/engine/oO00oOO0;->o000o0o(I)V

    invoke-virtual {v11}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual {p2, v0}, Landroidx/constraintlayout/widget/OooO0o;->o00Oo0(I)I

    move-result v0

    invoke-virtual {v10, v0}, Lcom/ninja/engine/oO00oOO0;->o000O0O0(I)V

    instance-of v0, v11, Landroidx/constraintlayout/widget/OooO0OO;

    if-eqz v0, :cond_2

    move-object v0, v11

    check-cast v0, Landroidx/constraintlayout/widget/OooO0OO;

    invoke-virtual {p2, v0, v10, v7, v6}, Landroidx/constraintlayout/widget/OooO0o;->OooOOoo(Landroidx/constraintlayout/widget/OooO0OO;Lcom/ninja/engine/oO00oOO0;Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;Landroid/util/SparseArray;)V

    instance-of v0, v11, Landroidx/constraintlayout/widget/OooO00o;

    if-eqz v0, :cond_2

    move-object v0, v11

    check-cast v0, Landroidx/constraintlayout/widget/OooO00o;

    invoke-virtual {v0}, Landroidx/constraintlayout/widget/OooO0OO;->Oooo0OO()V

    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    move-result v0

    invoke-virtual {v7, v0}, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->resolveLayoutDirection(I)V

    iget-object v0, p0, Lcom/ninja/engine/m7$OooO0oO;->OooO0oO:Lcom/ninja/engine/m7;

    const/4 v1, 0x0

    move-object v2, v11

    move-object v3, v10

    move-object v4, v7

    move-object v5, v6

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/m7;->Oooo(Lcom/ninja/engine/m7;ZLandroid/view/View;Lcom/ninja/engine/oO00oOO0;Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;Landroid/util/SparseArray;)V

    invoke-virtual {v11}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual {p2, v0}, Landroidx/constraintlayout/widget/OooO0o;->o0ooOO0(I)I

    move-result v0

    if-ne v0, v8, :cond_3

    invoke-virtual {v11}, Landroid/view/View;->getVisibility()I

    move-result v0

    :goto_2
    invoke-virtual {v10, v0}, Lcom/ninja/engine/oO00oOO0;->o000o0o0(I)V

    goto :goto_1

    :cond_3
    invoke-virtual {v11}, Landroid/view/View;->getId()I

    move-result v0

    invoke-virtual {p2, v0}, Landroidx/constraintlayout/widget/OooO0o;->o00oO0O(I)I

    move-result v0

    goto :goto_2

    :cond_4
    invoke-virtual {p1}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    move-result-object p2

    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_5
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oO00oOO0;

    instance-of v1, v0, Lcom/ninja/engine/JH;

    if-eqz v1, :cond_5

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOo0o()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/constraintlayout/widget/OooO0OO;

    check-cast v0, Lcom/ninja/engine/ooO0OO0O;

    invoke-virtual {v1, p1, v0, v6}, Landroidx/constraintlayout/widget/OooO0OO;->Oooo0O0(Lcom/ninja/engine/oO00oOO;Lcom/ninja/engine/ooO0OO0O;Landroid/util/SparseArray;)V

    check-cast v0, Lcom/ninja/engine/JH;

    invoke-virtual {v0}, Lcom/ninja/engine/JH;->o000ooOO()V

    goto :goto_3

    :cond_6
    return-void
.end method
