.class public Lcom/ninja/engine/sm;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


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

.method public static synthetic o00O00OO(Lcom/android/volley/VolleyError;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/sm;->o00O0O0O(Lcom/android/volley/VolleyError;)V

    return-void
.end method

.method public static synthetic o00O00Oo(Landroid/widget/TextView;Landroid/widget/TextView;Lcom/android/volley/VolleyError;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/sm;->oo0o0O0(Landroid/widget/TextView;Landroid/widget/TextView;Lcom/android/volley/VolleyError;)V

    return-void
.end method

.method public static synthetic o00O00o(Lcom/ninja/engine/sm;Lorg/json/JSONObject;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/sm;->o00O0(Lorg/json/JSONObject;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic o00O00o0(Lcom/ninja/engine/sm;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/sm;->o00O0O0o()V

    return-void
.end method

.method public static synthetic o00O00oO(Lcom/ninja/engine/sm;Ljava/lang/String;Landroidx/cardview/widget/CardView;Landroidx/cardview/widget/CardView;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/sm;->o00O0O0(Ljava/lang/String;Landroidx/cardview/widget/CardView;Landroidx/cardview/widget/CardView;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic o00O0O0O(Lcom/android/volley/VolleyError;)V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic oOO00O(Lcom/ninja/engine/sm;Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;Landroid/widget/TextView;Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lcom/ninja/engine/sm;->o00O0OO0(Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;Landroid/widget/TextView;Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic oo00o(Lcom/ninja/engine/sm;Lorg/json/JSONObject;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/sm;->o00O0O00(Lorg/json/JSONObject;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic oo0o0O0(Landroid/widget/TextView;Landroid/widget/TextView;Lcom/android/volley/VolleyError;)V
    .locals 0

    .line 1
    const/16 p2, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Landroid/view/View;->setVisibility(I)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 23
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
    sget v0, Lcom/ninja/engine/Yi$OooO0oO;->OooOOo0:I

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
    sget v1, Lcom/ninja/engine/Yi$OooO0o;->OooOo:I

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroidx/cardview/widget/CardView;

    .line 19
    .line 20
    sget v2, Lcom/ninja/engine/Yi$OooO0o;->OooOo0o:I

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroidx/cardview/widget/CardView;

    .line 27
    .line 28
    sget v3, Lcom/ninja/engine/Yi$OooO0o;->o0000OO0:I

    .line 29
    .line 30
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    move-object v10, v3

    .line 35
    check-cast v10, Landroidx/recyclerview/widget/RecyclerView;

    .line 36
    .line 37
    sget v3, Lcom/ninja/engine/Yi$OooO0o;->o000O0O0:I

    .line 38
    .line 39
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Landroid/widget/TextView;

    .line 44
    .line 45
    sget v4, Lcom/ninja/engine/Yi$OooO0o;->o000OO0O:I

    .line 46
    .line 47
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    move-object v11, v4

    .line 52
    check-cast v11, Landroid/widget/TextView;

    .line 53
    .line 54
    new-instance v4, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 55
    .line 56
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-direct {v4, v5}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v10, v4}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)V

    .line 64
    .line 65
    .line 66
    new-instance v4, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    const/4 v5, 0x1

    .line 72
    invoke-static {v5}, Lcom/ninja/engine/MainActivity;->getURL(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-static {v5}, Lcom/ninja/engine/encryption/EncryptorInstance;->TextDecryptor(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const/4 v5, 0x3

    .line 84
    invoke-static {v5}, Lcom/ninja/engine/MainActivity;->getApplicationInfo(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    invoke-static {v5}, Lcom/ninja/engine/encryption/EncryptorInstance;->TextDecryptor(Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    invoke-static {}, Lcom/ninja/engine/MainActivity;->generateTokenKey()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    invoke-static {v5}, Lcom/android/volley/toolbox/Volley;->newRequestQueue(Landroid/content/Context;)Lcom/android/volley/RequestQueue;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    new-instance v5, Lcom/ninja/engine/sm$OooO00o;

    .line 112
    .line 113
    new-instance v6, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string v8, "/upload/social-info.php"

    .line 122
    .line 123
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v15

    .line 130
    new-instance v6, Lcom/ninja/engine/om;

    .line 131
    .line 132
    move-object/from16 v8, p0

    .line 133
    .line 134
    invoke-direct {v6, v8, v4, v1, v2}, Lcom/ninja/engine/om;-><init>(Lcom/ninja/engine/sm;Ljava/lang/String;Landroidx/cardview/widget/CardView;Landroidx/cardview/widget/CardView;)V

    .line 135
    .line 136
    .line 137
    new-instance v17, Lcom/ninja/engine/pm;

    .line 138
    .line 139
    invoke-direct/range {v17 .. v17}, Lcom/ninja/engine/pm;-><init>()V

    .line 140
    .line 141
    .line 142
    const/4 v14, 0x1

    .line 143
    move-object v12, v5

    .line 144
    move-object/from16 v13, p0

    .line 145
    .line 146
    move-object/from16 v16, v6

    .line 147
    .line 148
    move-object/from16 v18, v4

    .line 149
    .line 150
    invoke-direct/range {v12 .. v18}, Lcom/ninja/engine/sm$OooO00o;-><init>(Lcom/ninja/engine/sm;ILjava/lang/String;Lcom/android/volley/Response$Listener;Lcom/android/volley/Response$ErrorListener;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v9, v5}, Lcom/android/volley/RequestQueue;->add(Lcom/android/volley/Request;)Lcom/android/volley/Request;

    .line 154
    .line 155
    .line 156
    invoke-static {}, Lcom/ninja/engine/MainActivity;->generateTokenKey()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v22

    .line 160
    new-instance v1, Lcom/ninja/engine/sm$OooO0O0;

    .line 161
    .line 162
    new-instance v2, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v4, "/upload/reseller-list.php"

    .line 171
    .line 172
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v19

    .line 179
    new-instance v20, Lcom/ninja/engine/qm;

    .line 180
    .line 181
    move-object/from16 v4, v20

    .line 182
    .line 183
    move-object/from16 v5, p0

    .line 184
    .line 185
    move-object/from16 v6, v22

    .line 186
    .line 187
    move-object v8, v3

    .line 188
    move-object v2, v9

    .line 189
    move-object v9, v11

    .line 190
    invoke-direct/range {v4 .. v10}, Lcom/ninja/engine/qm;-><init>(Lcom/ninja/engine/sm;Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;Landroid/widget/TextView;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 191
    .line 192
    .line 193
    new-instance v4, Lcom/ninja/engine/rm;

    .line 194
    .line 195
    invoke-direct {v4, v3, v11}, Lcom/ninja/engine/rm;-><init>(Landroid/widget/TextView;Landroid/widget/TextView;)V

    .line 196
    .line 197
    .line 198
    const/16 v18, 0x1

    .line 199
    .line 200
    move-object/from16 v16, v1

    .line 201
    .line 202
    move-object/from16 v17, p0

    .line 203
    .line 204
    move-object/from16 v21, v4

    .line 205
    .line 206
    invoke-direct/range {v16 .. v22}, Lcom/ninja/engine/sm$OooO0O0;-><init>(Lcom/ninja/engine/sm;ILjava/lang/String;Lcom/android/volley/Response$Listener;Lcom/android/volley/Response$ErrorListener;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v2, v1}, Lcom/android/volley/RequestQueue;->add(Lcom/android/volley/Request;)Lcom/android/volley/Request;

    .line 210
    .line 211
    .line 212
    return-object v0
.end method

.method public final synthetic o00O0(Lorg/json/JSONObject;Landroid/view/View;)V
    .locals 2

    .line 1
    :try_start_0
    new-instance p2, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v0, "android.intent.action.VIEW"

    .line 4
    .line 5
    const-string v1, "telegram"

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p2, v0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p2}, Landroidx/fragment/app/Fragment;->o00O0000(Landroid/content/Intent;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    :catch_0
    return-void
.end method

.method public final synthetic o00O0O0(Ljava/lang/String;Landroidx/cardview/widget/CardView;Landroidx/cardview/widget/CardView;Ljava/lang/String;)V
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    .line 2
    .line 3
    invoke-static {p4, p1}, Lcom/ninja/engine/encryption/EncryptorInstance;->decryptOpenSSL256bit(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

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
    move-result-object p1

    .line 15
    check-cast p1, Lorg/json/JSONObject;

    .line 16
    .line 17
    new-instance p4, Lcom/ninja/engine/mm;

    .line 18
    .line 19
    invoke-direct {p4, p0, p1}, Lcom/ninja/engine/mm;-><init>(Lcom/ninja/engine/sm;Lorg/json/JSONObject;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 23
    .line 24
    .line 25
    new-instance p2, Lcom/ninja/engine/nm;

    .line 26
    .line 27
    invoke-direct {p2, p0, p1}, Lcom/ninja/engine/nm;-><init>(Lcom/ninja/engine/sm;Lorg/json/JSONObject;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p3, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    :catch_0
    return-void
.end method

.method public final synthetic o00O0O00(Lorg/json/JSONObject;Landroid/view/View;)V
    .locals 2

    .line 1
    :try_start_0
    new-instance p2, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v0, "android.intent.action.VIEW"

    .line 4
    .line 5
    const-string v1, "technical_support"

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p2, v0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p2}, Landroidx/fragment/app/Fragment;->o00O0000(Landroid/content/Intent;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    :catch_0
    return-void
.end method

.method public final synthetic o00O0O0o()V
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
    invoke-virtual {v0}, Landroid/app/Activity;->recreate()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final synthetic o00O0OO0(Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;Landroid/widget/TextView;Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/String;)V
    .locals 19

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    const-string v4, "/"

    .line 10
    .line 11
    const-string v5, ""

    .line 12
    .line 13
    :try_start_0
    new-instance v6, Lorg/json/JSONArray;

    .line 14
    .line 15
    move-object/from16 v7, p1

    .line 16
    .line 17
    move-object/from16 v8, p6

    .line 18
    .line 19
    invoke-static {v8, v7}, Lcom/ninja/engine/encryption/EncryptorInstance;->decryptOpenSSL256bit(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    invoke-direct {v6, v7}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v7, 0x0

    .line 27
    invoke-virtual {v6, v7}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    check-cast v6, Lorg/json/JSONObject;

    .line 32
    .line 33
    const-string v8, "failed"

    .line 34
    .line 35
    const-string v9, "check-user"

    .line 36
    .line 37
    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v9

    .line 41
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v8
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    if-eqz v8, :cond_1

    .line 46
    .line 47
    :try_start_1
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->OooOO0O()Lcom/ninja/engine/oo0O0000;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    new-instance v1, Lcom/ninja/engine/lm;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 64
    .line 65
    move-object/from16 v8, p0

    .line 66
    .line 67
    :try_start_2
    invoke-direct {v1, v8}, Lcom/ninja/engine/lm;-><init>(Lcom/ninja/engine/sm;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :catch_0
    move-exception v0

    .line 75
    goto/16 :goto_5

    .line 76
    .line 77
    :catch_1
    move-exception v0

    .line 78
    move-object/from16 v8, p0

    .line 79
    .line 80
    goto/16 :goto_5

    .line 81
    .line 82
    :cond_0
    move-object/from16 v8, p0

    .line 83
    .line 84
    :goto_0
    return-void

    .line 85
    :cond_1
    move-object/from16 v8, p0

    .line 86
    .line 87
    const-string v9, "result"

    .line 88
    .line 89
    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    move-result v9

    .line 93
    const/16 v10, 0x9

    .line 94
    .line 95
    if-ne v9, v10, :cond_5

    .line 96
    .line 97
    new-instance v9, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v10, "icon_base"

    .line 109
    .line 110
    invoke-virtual {v6, v10, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v10

    .line 114
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v14

    .line 121
    new-instance v9, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v0, "image_base"

    .line 133
    .line 134
    invoke-virtual {v6, v0, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v15

    .line 145
    const-string v0, "telegram_base"

    .line 146
    .line 147
    const-string v4, "https://telegram.me/"

    .line 148
    .line 149
    invoke-virtual {v6, v0, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v16

    .line 153
    const-string v0, "whatsapp_base"

    .line 154
    .line 155
    const-string v4, "https://wa.me/"

    .line 156
    .line 157
    invoke-virtual {v6, v0, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v17

    .line 161
    const-string v0, "regions"

    .line 162
    .line 163
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    new-instance v4, Ljava/util/ArrayList;

    .line 168
    .line 169
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 170
    .line 171
    .line 172
    const/4 v6, 0x0

    .line 173
    :goto_1
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 174
    .line 175
    .line 176
    move-result v9

    .line 177
    if-ge v6, v9, :cond_3

    .line 178
    .line 179
    invoke-virtual {v0, v6}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 180
    .line 181
    .line 182
    move-result-object v9

    .line 183
    const-string v10, "name"

    .line 184
    .line 185
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v10

    .line 189
    const-string v12, "icon"

    .line 190
    .line 191
    invoke-virtual {v9, v12, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v12

    .line 195
    const-string v13, "resellers"

    .line 196
    .line 197
    invoke-virtual {v9, v13}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 198
    .line 199
    .line 200
    move-result-object v9

    .line 201
    new-instance v13, Ljava/util/ArrayList;

    .line 202
    .line 203
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 204
    .line 205
    .line 206
    :goto_2
    invoke-virtual {v9}, Lorg/json/JSONArray;->length()I

    .line 207
    .line 208
    .line 209
    move-result v11

    .line 210
    if-ge v7, v11, :cond_2

    .line 211
    .line 212
    invoke-virtual {v9, v7}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 213
    .line 214
    .line 215
    move-result-object v11

    .line 216
    move-object/from16 p2, v0

    .line 217
    .line 218
    new-instance v0, Lcom/ninja/engine/km$OooO0Oo;

    .line 219
    .line 220
    const-string v8, "un"

    .line 221
    .line 222
    invoke-virtual {v11, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v8

    .line 226
    move-object/from16 v18, v9

    .line 227
    .line 228
    const-string v9, "telegram_id"

    .line 229
    .line 230
    invoke-virtual {v11, v9, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v9

    .line 234
    const-string v3, "whatsapp_id"

    .line 235
    .line 236
    invoke-virtual {v11, v3, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    invoke-direct {v0, v8, v9, v3}, Lcom/ninja/engine/km$OooO0Oo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    invoke-interface {v13, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    add-int/lit8 v7, v7, 0x1

    .line 247
    .line 248
    move-object/from16 v8, p0

    .line 249
    .line 250
    move-object/from16 v0, p2

    .line 251
    .line 252
    move-object/from16 v3, p5

    .line 253
    .line 254
    move-object/from16 v9, v18

    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_2
    move-object/from16 p2, v0

    .line 258
    .line 259
    new-instance v0, Lcom/ninja/engine/km$OooO0OO;

    .line 260
    .line 261
    invoke-direct {v0, v10, v12, v13}, Lcom/ninja/engine/km$OooO0OO;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 262
    .line 263
    .line 264
    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    add-int/lit8 v6, v6, 0x1

    .line 268
    .line 269
    move-object/from16 v8, p0

    .line 270
    .line 271
    move-object/from16 v0, p2

    .line 272
    .line 273
    move-object/from16 v3, p5

    .line 274
    .line 275
    const/4 v7, 0x0

    .line 276
    goto :goto_1

    .line 277
    :cond_3
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    if-eqz v0, :cond_4

    .line 282
    .line 283
    const/16 v0, 0x8

    .line 284
    .line 285
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 286
    .line 287
    .line 288
    const/4 v0, 0x0

    .line 289
    :goto_3
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 290
    .line 291
    .line 292
    goto :goto_4

    .line 293
    :cond_4
    new-instance v0, Lcom/ninja/engine/km;

    .line 294
    .line 295
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 296
    .line 297
    .line 298
    move-result-object v13

    .line 299
    move-object v12, v0

    .line 300
    invoke-direct/range {v12 .. v17}, Lcom/ninja/engine/km;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    move-object/from16 v2, p5

    .line 304
    .line 305
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v0, v4}, Lcom/ninja/engine/km;->OoooO0(Ljava/util/List;)V

    .line 309
    .line 310
    .line 311
    const/16 v0, 0x8

    .line 312
    .line 313
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 314
    .line 315
    .line 316
    const/4 v0, 0x0

    .line 317
    goto :goto_3

    .line 318
    :cond_5
    const/16 v0, 0x8

    .line 319
    .line 320
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 321
    .line 322
    .line 323
    const/4 v0, 0x0

    .line 324
    goto :goto_3

    .line 325
    :goto_4
    return-void

    .line 326
    :goto_5
    new-instance v1, Ljava/lang/RuntimeException;

    .line 327
    .line 328
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 329
    .line 330
    .line 331
    throw v1
.end method
