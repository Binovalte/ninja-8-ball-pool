.class public final Lcom/ninja/engine/de$OooO00o;
.super Lcom/ninja/engine/Xm;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,177:1\n45#2,15:178\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n*L\n98#1:178,15\n*E\n"
    }
.end annotation

.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlin.io.path.PathTreeWalk$bfsIterator$1"
    f = "PathTreeWalk.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x0,
        0x1,
        0x1,
        0x1
    }
    l = {
        0xb8,
        0xbe
    }
    m = "invokeSuspend"
    n = {
        "$this$iterator",
        "queue",
        "entriesReader",
        "pathNode",
        "this_$iv",
        "path$iv",
        "$this$iterator",
        "queue",
        "entriesReader"
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$4",
        "L$5",
        "L$0",
        "L$1",
        "L$2"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/de;->OooO0oO()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Xm;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/dq<",
        "-",
        "Ljava/nio/file/Path;",
        ">;",
        "Lcom/ninja/engine/oOo00OOO<",
        "-",
        "Lcom/ninja/engine/hE;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,177:1\n45#2,15:178\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n*L\n98#1:178,15\n*E\n"
.end annotation


# instance fields
.field public OooOo:Ljava/lang/Object;

.field public OooOo0:Ljava/lang/Object;

.field public OooOo0O:Ljava/lang/Object;

.field public OooOo0o:Ljava/lang/Object;

.field public OooOoO:I

.field public OooOoO0:Ljava/lang/Object;

.field public synthetic OooOoOO:Ljava/lang/Object;

.field public final synthetic OooOoo0:Lcom/ninja/engine/de;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/de;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/de;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/de$OooO00o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/de$OooO00o;->OooOoo0:Lcom/ninja/engine/de;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/Xm;-><init>(ILcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)",
            "Lcom/ninja/engine/oOo00OOO<",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/de$OooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/de$OooO00o;->OooOoo0:Lcom/ninja/engine/de;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lcom/ninja/engine/de$OooO00o;-><init>(Lcom/ninja/engine/de;Lcom/ninja/engine/oOo00OOO;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/ninja/engine/de$OooO00o;->OooOoOO:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/ninja/engine/de$OooO00o;->OooOoO:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v4, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/ninja/engine/de$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Lcom/ninja/engine/oOO0oOoo;

    .line 19
    .line 20
    iget-object v5, p0, Lcom/ninja/engine/de$OooO00o;->OooOo0:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v5, Lcom/ninja/engine/o00ooOO0;

    .line 23
    .line 24
    iget-object v6, p0, Lcom/ninja/engine/de$OooO00o;->OooOoOO:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v6, Lcom/ninja/engine/dq;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 35
    .line 36
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/de$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 41
    .line 42
    invoke-static {v1}, Lcom/ninja/engine/oOO0oOOo;->OooO00o(Ljava/lang/Object;)Ljava/nio/file/Path;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iget-object v5, p0, Lcom/ninja/engine/de$OooO00o;->OooOo:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v5, Lcom/ninja/engine/de;

    .line 49
    .line 50
    iget-object v6, p0, Lcom/ninja/engine/de$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v6, Lcom/ninja/engine/Md;

    .line 53
    .line 54
    iget-object v7, p0, Lcom/ninja/engine/de$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v7, Lcom/ninja/engine/oOO0oOoo;

    .line 57
    .line 58
    iget-object v8, p0, Lcom/ninja/engine/de$OooO00o;->OooOo0:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v8, Lcom/ninja/engine/o00ooOO0;

    .line 61
    .line 62
    iget-object v9, p0, Lcom/ninja/engine/de$OooO00o;->OooOoOO:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v9, Lcom/ninja/engine/dq;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :cond_2
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/ninja/engine/de$OooO00o;->OooOoOO:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p1, Lcom/ninja/engine/dq;

    .line 77
    .line 78
    new-instance v1, Lcom/ninja/engine/o00ooOO0;

    .line 79
    .line 80
    invoke-direct {v1}, Lcom/ninja/engine/o00ooOO0;-><init>()V

    .line 81
    .line 82
    .line 83
    new-instance v5, Lcom/ninja/engine/oOO0oOoo;

    .line 84
    .line 85
    iget-object v6, p0, Lcom/ninja/engine/de$OooO00o;->OooOoo0:Lcom/ninja/engine/de;

    .line 86
    .line 87
    invoke-static {v6}, Lcom/ninja/engine/de;->OooO0OO(Lcom/ninja/engine/de;)Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    invoke-direct {v5, v6}, Lcom/ninja/engine/oOO0oOoo;-><init>(Z)V

    .line 92
    .line 93
    .line 94
    new-instance v6, Lcom/ninja/engine/Md;

    .line 95
    .line 96
    iget-object v7, p0, Lcom/ninja/engine/de$OooO00o;->OooOoo0:Lcom/ninja/engine/de;

    .line 97
    .line 98
    invoke-static {v7}, Lcom/ninja/engine/de;->OooO0o(Lcom/ninja/engine/de;)Ljava/nio/file/Path;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    iget-object v8, p0, Lcom/ninja/engine/de$OooO00o;->OooOoo0:Lcom/ninja/engine/de;

    .line 103
    .line 104
    invoke-static {v8}, Lcom/ninja/engine/de;->OooO0o(Lcom/ninja/engine/de;)Ljava/nio/file/Path;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    iget-object v9, p0, Lcom/ninja/engine/de$OooO00o;->OooOoo0:Lcom/ninja/engine/de;

    .line 109
    .line 110
    invoke-static {v9}, Lcom/ninja/engine/de;->OooO0o0(Lcom/ninja/engine/de;)[Ljava/nio/file/LinkOption;

    .line 111
    .line 112
    .line 113
    move-result-object v9

    .line 114
    invoke-static {v8, v9}, Lcom/ninja/engine/he;->OooO0O0(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    invoke-direct {v6, v7, v8, v3}, Lcom/ninja/engine/Md;-><init>(Ljava/nio/file/Path;Ljava/lang/Object;Lcom/ninja/engine/Md;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v6}, Lcom/ninja/engine/o00ooOO0;->addLast(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    move-object v6, p1

    .line 125
    move-object v11, v5

    .line 126
    move-object v5, v1

    .line 127
    move-object v1, v11

    .line 128
    :cond_3
    :goto_0
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    xor-int/2addr p1, v4

    .line 133
    if-eqz p1, :cond_8

    .line 134
    .line 135
    invoke-virtual {v5}, Lcom/ninja/engine/o00ooOO0;->removeFirst()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    check-cast p1, Lcom/ninja/engine/Md;

    .line 140
    .line 141
    iget-object v7, p0, Lcom/ninja/engine/de$OooO00o;->OooOoo0:Lcom/ninja/engine/de;

    .line 142
    .line 143
    invoke-virtual {p1}, Lcom/ninja/engine/Md;->OooO0Oo()Ljava/nio/file/Path;

    .line 144
    .line 145
    .line 146
    move-result-object v8

    .line 147
    invoke-static {v7}, Lcom/ninja/engine/de;->OooO0o0(Lcom/ninja/engine/de;)[Ljava/nio/file/LinkOption;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    array-length v10, v9

    .line 152
    invoke-static {v9, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    check-cast v9, [Ljava/nio/file/LinkOption;

    .line 157
    .line 158
    array-length v10, v9

    .line 159
    invoke-static {v9, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    check-cast v9, [Ljava/nio/file/LinkOption;

    .line 164
    .line 165
    invoke-static {v8, v9}, Lcom/ninja/engine/oOO00;->OooO00o(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 166
    .line 167
    .line 168
    move-result v9

    .line 169
    if-eqz v9, :cond_7

    .line 170
    .line 171
    invoke-static {p1}, Lcom/ninja/engine/he;->OooO00o(Lcom/ninja/engine/Md;)Z

    .line 172
    .line 173
    .line 174
    move-result v9

    .line 175
    if-nez v9, :cond_6

    .line 176
    .line 177
    invoke-static {v7}, Lcom/ninja/engine/de;->OooO0Oo(Lcom/ninja/engine/de;)Z

    .line 178
    .line 179
    .line 180
    move-result v9

    .line 181
    if-eqz v9, :cond_5

    .line 182
    .line 183
    iput-object v6, p0, Lcom/ninja/engine/de$OooO00o;->OooOoOO:Ljava/lang/Object;

    .line 184
    .line 185
    iput-object v5, p0, Lcom/ninja/engine/de$OooO00o;->OooOo0:Ljava/lang/Object;

    .line 186
    .line 187
    iput-object v1, p0, Lcom/ninja/engine/de$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 188
    .line 189
    iput-object p1, p0, Lcom/ninja/engine/de$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 190
    .line 191
    iput-object v7, p0, Lcom/ninja/engine/de$OooO00o;->OooOo:Ljava/lang/Object;

    .line 192
    .line 193
    iput-object v8, p0, Lcom/ninja/engine/de$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 194
    .line 195
    iput v4, p0, Lcom/ninja/engine/de$OooO00o;->OooOoO:I

    .line 196
    .line 197
    invoke-virtual {v6, v8, p0}, Lcom/ninja/engine/dq;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v9

    .line 201
    if-ne v9, v0, :cond_4

    .line 202
    .line 203
    return-object v0

    .line 204
    :cond_4
    move-object v9, v6

    .line 205
    move-object v6, p1

    .line 206
    move-object v11, v7

    .line 207
    move-object v7, v1

    .line 208
    move-object v1, v8

    .line 209
    move-object v8, v5

    .line 210
    move-object v5, v11

    .line 211
    :goto_1
    move-object p1, v6

    .line 212
    move-object v6, v9

    .line 213
    move-object v11, v8

    .line 214
    move-object v8, v1

    .line 215
    move-object v1, v7

    .line 216
    move-object v7, v5

    .line 217
    move-object v5, v11

    .line 218
    :cond_5
    invoke-static {v7}, Lcom/ninja/engine/de;->OooO0o0(Lcom/ninja/engine/de;)[Ljava/nio/file/LinkOption;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    array-length v9, v7

    .line 223
    invoke-static {v7, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v7

    .line 227
    check-cast v7, [Ljava/nio/file/LinkOption;

    .line 228
    .line 229
    array-length v9, v7

    .line 230
    invoke-static {v7, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v7

    .line 234
    check-cast v7, [Ljava/nio/file/LinkOption;

    .line 235
    .line 236
    invoke-static {v8, v7}, Lcom/ninja/engine/oOO00;->OooO00o(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    if-eqz v7, :cond_3

    .line 241
    .line 242
    invoke-virtual {v1, p1}, Lcom/ninja/engine/oOO0oOoo;->OooO0OO(Lcom/ninja/engine/Md;)Ljava/util/List;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    check-cast p1, Ljava/util/Collection;

    .line 247
    .line 248
    invoke-virtual {v5, p1}, Lcom/ninja/engine/o00ooOO0;->addAll(Ljava/util/Collection;)Z

    .line 249
    .line 250
    .line 251
    goto :goto_0

    .line 252
    :cond_6
    invoke-static {}, Lcom/ninja/engine/ce;->OooO00o()V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    invoke-static {p1}, Lcom/ninja/engine/be;->OooO00o(Ljava/lang/String;)Ljava/nio/file/FileSystemLoopException;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    throw p1

    .line 264
    :cond_7
    new-array p1, v4, [Ljava/nio/file/LinkOption;

    .line 265
    .line 266
    const/4 v7, 0x0

    .line 267
    invoke-static {}, Lcom/ninja/engine/oOO00O00;->OooO00o()Ljava/nio/file/LinkOption;

    .line 268
    .line 269
    .line 270
    move-result-object v9

    .line 271
    aput-object v9, p1, v7

    .line 272
    .line 273
    invoke-static {p1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    check-cast p1, [Ljava/nio/file/LinkOption;

    .line 278
    .line 279
    invoke-static {v8, p1}, Lcom/ninja/engine/ae;->OooO00o(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 280
    .line 281
    .line 282
    move-result p1

    .line 283
    if-eqz p1, :cond_3

    .line 284
    .line 285
    iput-object v6, p0, Lcom/ninja/engine/de$OooO00o;->OooOoOO:Ljava/lang/Object;

    .line 286
    .line 287
    iput-object v5, p0, Lcom/ninja/engine/de$OooO00o;->OooOo0:Ljava/lang/Object;

    .line 288
    .line 289
    iput-object v1, p0, Lcom/ninja/engine/de$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 290
    .line 291
    iput-object v3, p0, Lcom/ninja/engine/de$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v3, p0, Lcom/ninja/engine/de$OooO00o;->OooOo:Ljava/lang/Object;

    .line 294
    .line 295
    iput-object v3, p0, Lcom/ninja/engine/de$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 296
    .line 297
    iput v2, p0, Lcom/ninja/engine/de$OooO00o;->OooOoO:I

    .line 298
    .line 299
    invoke-virtual {v6, v8, p0}, Lcom/ninja/engine/dq;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    if-ne p1, v0, :cond_3

    .line 304
    .line 305
    return-object v0

    .line 306
    :cond_8
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 307
    .line 308
    return-object p1
.end method

.method public final Oooo0oo(Lcom/ninja/engine/dq;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/dq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/dq<",
            "-",
            "Ljava/nio/file/Path;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/de$OooO00o;->OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/de$OooO00o;

    .line 6
    .line 7
    sget-object p2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/ninja/engine/de$OooO00o;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/dq;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oOo00OOO;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/de$OooO00o;->Oooo0oo(Lcom/ninja/engine/dq;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
