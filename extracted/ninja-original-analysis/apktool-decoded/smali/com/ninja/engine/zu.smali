.class public Lcom/ninja/engine/zu;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# static fields
.field public static final o000000:J = 0x1450L


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o00O00OO(Lcom/ninja/engine/zu;Ljava/lang/String;Ljava/lang/String;JLandroid/os/Handler;Lcom/android/volley/VolleyError;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lcom/ninja/engine/zu;->o00O0O00(Ljava/lang/String;Ljava/lang/String;JLandroid/os/Handler;Lcom/android/volley/VolleyError;)V

    return-void
.end method

.method public static synthetic o00O00Oo(Lcom/ninja/engine/zu;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/zu;->oo00o()V

    return-void
.end method

.method public static synthetic o00O00o(Lcom/ninja/engine/zu;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/zu;->o00O0O0O(I)V

    return-void
.end method

.method public static synthetic o00O00o0(Lcom/ninja/engine/zu;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/zu;->o00O0O0()V

    return-void
.end method

.method public static synthetic o00O00oO(Lcom/ninja/engine/zu;Ljava/lang/String;JLandroid/os/Handler;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p7}, Lcom/ninja/engine/zu;->o00O0(Ljava/lang/String;JLandroid/os/Handler;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic oOO00O(Lcom/ninja/engine/zu;JLandroid/os/Handler;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/zu;->o00O0O0o(JLandroid/os/Handler;I)V

    return-void
.end method

.method private synthetic oo00o()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    sget-object v0, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 9
    .line 10
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "user-status"

    .line 15
    .line 16
    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget v1, Lcom/ninja/engine/Yi$OooOO0;->OoooOOo:I

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->OoooOoO(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/ninja/engine/zu;->o00O0OO0()V

    .line 42
    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 20
    .param p1    # Landroid/view/LayoutInflater;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/Yi$OooO0oO;->OooOOoo:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    move-object/from16 v3, p2

    .line 7
    .line 8
    invoke-virtual {v2, v0, v3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget v2, Lcom/ninja/engine/Yi$OooO0o;->o0000oOo:I

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Landroid/widget/ImageView;

    .line 19
    .line 20
    invoke-static/range {p0 .. p0}, Lcom/bumptech/glide/OooO00o;->Oooo00o(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/Sl;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    sget v4, Lcom/ninja/engine/Yi$OooO;->OooO0O0:I

    .line 25
    .line 26
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v3, v4}, Lcom/ninja/engine/Sl;->Oooo(Ljava/lang/Integer;)Lcom/ninja/engine/Ml;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3, v2}, Lcom/ninja/engine/Ml;->o000O0Oo(Landroid/widget/ImageView;)Lcom/ninja/engine/dH;

    .line 35
    .line 36
    .line 37
    new-instance v3, Landroid/view/animation/AlphaAnimation;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    const/high16 v5, 0x3f800000    # 1.0f

    .line 41
    .line 42
    invoke-direct {v3, v4, v5}, Landroid/view/animation/AlphaAnimation;-><init>(FF)V

    .line 43
    .line 44
    .line 45
    const-wide/16 v4, 0x258

    .line 46
    .line 47
    invoke-virtual {v3, v4, v5}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2, v3}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/zu;->o00O0OO()V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 57
    .line 58
    .line 59
    move-result-wide v2

    .line 60
    new-instance v4, Landroid/os/Handler;

    .line 61
    .line 62
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-direct {v4, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 67
    .line 68
    .line 69
    sget-object v5, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 70
    .line 71
    if-nez v5, :cond_0

    .line 72
    .line 73
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    const-string v6, "configuration-app"

    .line 78
    .line 79
    invoke-virtual {v5, v6, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    sput-object v1, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 84
    .line 85
    :cond_0
    const/4 v1, 0x3

    .line 86
    const/4 v5, 0x1

    .line 87
    :try_start_0
    invoke-static {v5}, Lcom/ninja/engine/MainActivity;->getURL(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-static {v6}, Lcom/ninja/engine/encryption/EncryptorInstance;->TextDecryptor(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    invoke-static {v1}, Lcom/ninja/engine/MainActivity;->getApplicationInfo(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    invoke-static {v7}, Lcom/ninja/engine/encryption/EncryptorInstance;->TextDecryptor(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    invoke-static {v6, v7}, Lcom/ninja/engine/IT;->OooOo0o(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :catch_0
    nop

    .line 108
    :goto_0
    sget-object v6, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 109
    .line 110
    const-string v7, "username-activation"

    .line 111
    .line 112
    const/4 v8, 0x0

    .line 113
    invoke-interface {v6, v7, v8}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    if-eqz v6, :cond_2

    .line 118
    .line 119
    sget-object v6, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 120
    .line 121
    const-string v9, "password-activation"

    .line 122
    .line 123
    invoke-interface {v6, v9, v8}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    if-eqz v6, :cond_2

    .line 128
    .line 129
    sget-object v6, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 130
    .line 131
    const-string v8, "user-status"

    .line 132
    .line 133
    const-string v10, ""

    .line 134
    .line 135
    invoke-interface {v6, v8, v10}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    const-string v8, "logged-in"

    .line 140
    .line 141
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    if-eqz v6, :cond_2

    .line 146
    .line 147
    sget-object v6, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 148
    .line 149
    invoke-interface {v6, v7, v10}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v18

    .line 153
    sget-object v6, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 154
    .line 155
    invoke-interface {v6, v9, v10}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v19

    .line 159
    invoke-static {}, Lcom/ninja/engine/IT;->OooOo0O()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    if-eqz v6, :cond_1

    .line 164
    .line 165
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    if-nez v7, :cond_1

    .line 170
    .line 171
    sget-object v7, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 172
    .line 173
    invoke-interface {v7}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    const-string v8, "user-device-id"

    .line 178
    .line 179
    invoke-interface {v7, v8, v6}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    invoke-interface {v6}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 184
    .line 185
    .line 186
    :cond_1
    invoke-static {}, Lcom/ninja/engine/MainActivity;->generateTokenKey()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v17

    .line 190
    new-instance v6, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 193
    .line 194
    .line 195
    invoke-static {v5}, Lcom/ninja/engine/MainActivity;->getURL(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    invoke-static {v5}, Lcom/ninja/engine/encryption/EncryptorInstance;->TextDecryptor(Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-static {v1}, Lcom/ninja/engine/MainActivity;->getApplicationInfo(I)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-static {v1}, Lcom/ninja/engine/encryption/EncryptorInstance;->TextDecryptor(Ljava/lang/String;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    invoke-static {v5}, Lcom/android/volley/toolbox/Volley;->newRequestQueue(Landroid/content/Context;)Lcom/android/volley/RequestQueue;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    new-instance v15, Lcom/ninja/engine/zu$OooO00o;

    .line 230
    .line 231
    new-instance v6, Ljava/lang/StringBuilder;

    .line 232
    .line 233
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    const-string v1, "/upload/login-access.php"

    .line 240
    .line 241
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v14

    .line 248
    new-instance v1, Lcom/ninja/engine/su;

    .line 249
    .line 250
    move-object v6, v1

    .line 251
    move-object/from16 v7, p0

    .line 252
    .line 253
    move-object/from16 v8, v17

    .line 254
    .line 255
    move-wide v9, v2

    .line 256
    move-object v11, v4

    .line 257
    move-object/from16 v12, v18

    .line 258
    .line 259
    move-object/from16 v13, v19

    .line 260
    .line 261
    invoke-direct/range {v6 .. v13}, Lcom/ninja/engine/su;-><init>(Lcom/ninja/engine/zu;Ljava/lang/String;JLandroid/os/Handler;Ljava/lang/String;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    new-instance v16, Lcom/ninja/engine/tu;

    .line 265
    .line 266
    move-object/from16 v6, v16

    .line 267
    .line 268
    move-object/from16 v8, v18

    .line 269
    .line 270
    move-object/from16 v9, v19

    .line 271
    .line 272
    move-wide v10, v2

    .line 273
    move-object v12, v4

    .line 274
    invoke-direct/range {v6 .. v12}, Lcom/ninja/engine/tu;-><init>(Lcom/ninja/engine/zu;Ljava/lang/String;Ljava/lang/String;JLandroid/os/Handler;)V

    .line 275
    .line 276
    .line 277
    const/4 v13, 0x1

    .line 278
    move-object v11, v15

    .line 279
    move-object/from16 v12, p0

    .line 280
    .line 281
    move-object v2, v15

    .line 282
    move-object v15, v1

    .line 283
    invoke-direct/range {v11 .. v19}, Lcom/ninja/engine/zu$OooO00o;-><init>(Lcom/ninja/engine/zu;ILjava/lang/String;Lcom/android/volley/Response$Listener;Lcom/android/volley/Response$ErrorListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v5, v2}, Lcom/android/volley/RequestQueue;->add(Lcom/android/volley/Request;)Lcom/android/volley/Request;

    .line 287
    .line 288
    .line 289
    move-object/from16 v2, p0

    .line 290
    .line 291
    goto :goto_1

    .line 292
    :cond_2
    new-instance v1, Lcom/ninja/engine/uu;

    .line 293
    .line 294
    move-object/from16 v2, p0

    .line 295
    .line 296
    invoke-direct {v1, v2}, Lcom/ninja/engine/uu;-><init>(Lcom/ninja/engine/zu;)V

    .line 297
    .line 298
    .line 299
    const-wide/16 v5, 0x1450

    .line 300
    .line 301
    invoke-virtual {v4, v1, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 302
    .line 303
    .line 304
    :goto_1
    return-object v0
.end method

.method public final synthetic o00O0(Ljava/lang/String;JLandroid/os/Handler;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    .line 2
    .line 3
    invoke-static {p7, p1}, Lcom/ninja/engine/encryption/EncryptorInstance;->decryptOpenSSL256bit(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-virtual {v0, p1}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p7

    .line 15
    check-cast p7, Lorg/json/JSONObject;

    .line 16
    .line 17
    const-string v0, "geo_restricted"

    .line 18
    .line 19
    invoke-virtual {p7, v0, p1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    sub-long/2addr v0, p2

    .line 30
    const-wide/16 v2, 0x1450

    .line 31
    .line 32
    sub-long/2addr v2, v0

    .line 33
    const-wide/16 v0, 0x0

    .line 34
    .line 35
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    new-instance p1, Lcom/ninja/engine/wu;

    .line 40
    .line 41
    invoke-direct {p1, p0}, Lcom/ninja/engine/wu;-><init>(Lcom/ninja/engine/zu;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p4, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :catch_0
    :cond_0
    move-object v0, p0

    .line 49
    move-object v1, p5

    .line 50
    move-object v2, p6

    .line 51
    move-wide v3, p2

    .line 52
    move-object v5, p4

    .line 53
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/zu;->o00O0OOO(Ljava/lang/String;Ljava/lang/String;JLandroid/os/Handler;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final synthetic o00O0O0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/zu;->o00O0OO0()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic o00O0O00(Ljava/lang/String;Ljava/lang/String;JLandroid/os/Handler;Lcom/android/volley/VolleyError;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/ninja/engine/zu;->o00O0OOO(Ljava/lang/String;Ljava/lang/String;JLandroid/os/Handler;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic o00O0O0O(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    if-eq p1, v0, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x4

    .line 17
    if-eq p1, v0, :cond_1

    .line 18
    .line 19
    int-to-long v0, p1

    .line 20
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/zu;->oo0o0O0(J)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    sget-object p1, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 25
    .line 26
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string v0, "user-status"

    .line 31
    .line 32
    invoke-interface {p1, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/ninja/engine/zu;->o00O0OO0()V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method

.method public final synthetic o00O0O0o(JLandroid/os/Handler;I)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sub-long/2addr v0, p1

    .line 6
    const-wide/16 p1, 0x1450

    .line 7
    .line 8
    sub-long/2addr p1, v0

    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    new-instance v0, Lcom/ninja/engine/vu;

    .line 16
    .line 17
    invoke-direct {v0, p0, p4}, Lcom/ninja/engine/vu;-><init>(Lcom/ninja/engine/zu;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p3, v0, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final o00O0OO()V
    .locals 5

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->OooOOoo()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "splash_sound"

    .line 13
    .line 14
    const-string v3, "raw"

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v1, v2, v3, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    invoke-static {v0, v1}, Landroid/media/MediaPlayer;->create(Landroid/content/Context;I)Landroid/media/MediaPlayer;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    return-void

    .line 34
    :cond_2
    new-instance v1, Lcom/ninja/engine/xu;

    .line 35
    .line 36
    invoke-direct {v1}, Lcom/ninja/engine/xu;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/media/MediaPlayer;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->start()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    :catch_0
    return-void
.end method

.method public final o00O0OO0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O0000;->Oooooo()Landroidx/fragment/app/FragmentManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->OooOo0()Landroidx/fragment/app/OooOO0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/high16 v1, 0x10a0000

    .line 14
    .line 15
    const v2, 0x10a0001

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1, v2}, Landroidx/fragment/app/OooOO0;->Oooo0o(II)Landroidx/fragment/app/OooOO0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget v1, Lcom/ninja/engine/Yi$OooO0o;->OooOoo0:I

    .line 23
    .line 24
    new-instance v2, Lcom/ninja/engine/oOOO0000;

    .line 25
    .line 26
    invoke-direct {v2}, Lcom/ninja/engine/oOOO0000;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Landroidx/fragment/app/OooOO0;->OooOoo(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroidx/fragment/app/OooOO0;->OooOOo0()I

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final o00O0OOO(Ljava/lang/String;Ljava/lang/String;JLandroid/os/Handler;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/ZT;

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/IT;->OooOo0O()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1, p2}, Lcom/ninja/engine/ZT;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Lcom/ninja/engine/yu;

    .line 11
    .line 12
    invoke-direct {p1, p0, p3, p4, p5}, Lcom/ninja/engine/yu;-><init>(Lcom/ninja/engine/zu;JLandroid/os/Handler;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, p1}, Lcom/ninja/engine/IT;->OooOo(Lcom/ninja/engine/ZT;Lcom/ninja/engine/LT;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final oo0o0O0(J)V
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 7
    .line 8
    const-string v2, "username-activation"

    .line 9
    .line 10
    const-string v3, ""

    .line 11
    .line 12
    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget-object v1, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 20
    .line 21
    const-string v2, "password-activation"

    .line 22
    .line 23
    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    add-int/lit8 v2, v2, -0x3

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-virtual {v1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 58
    .line 59
    .line 60
    move-result-wide v1

    .line 61
    add-long/2addr p1, v1

    .line 62
    const-wide/16 v1, 0x16

    .line 63
    .line 64
    sub-long/2addr p1, v1

    .line 65
    const-string v1, "remaining-time"

    .line 66
    .line 67
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 68
    .line 69
    .line 70
    const-string p1, "check-user"

    .line 71
    .line 72
    const-string p2, "success"

    .line 73
    .line 74
    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance p1, Landroid/content/Intent;

    .line 78
    .line 79
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    const-class v1, Lcom/ninja/engine/view/main/MainActivity;

    .line 84
    .line 85
    invoke-direct {p1, p2, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v0}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->o00O0000(Landroid/content/Intent;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 99
    .line 100
    .line 101
    return-void
.end method
