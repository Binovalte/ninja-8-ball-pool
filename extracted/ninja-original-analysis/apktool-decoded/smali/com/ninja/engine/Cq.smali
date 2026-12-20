.class public Lcom/ninja/engine/Cq;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# static fields
.field public static final o00000:[Ljava/lang/String;

.field public static final o000000o:[Ljava/lang/String;


# instance fields
.field public o000000:J

.field public o000000O:Ljava/util/Timer;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const-string v5, "Hindi"

    .line 2
    .line 3
    const-string v6, "Kurdish"

    .line 4
    .line 5
    const-string v0, "English"

    .line 6
    .line 7
    const-string v1, "Arabic"

    .line 8
    .line 9
    const-string v2, "Turkish"

    .line 10
    .line 11
    const-string v3, "Chinese"

    .line 12
    .line 13
    const-string v4, "Russian"

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/ninja/engine/Cq;->o000000o:[Ljava/lang/String;

    .line 20
    .line 21
    const-string v6, "\u0939\u093f\u0928\u094d\u0926\u0940"

    .line 22
    .line 23
    const-string v7, "Kurd\u00ee"

    .line 24
    .line 25
    const-string v1, "English"

    .line 26
    .line 27
    const-string v2, "\u0627\u0644\u0639\u0631\u0628\u064a\u0629"

    .line 28
    .line 29
    const-string v3, "T\u00fcrk\u00e7e"

    .line 30
    .line 31
    const-string v4, "\u4e2d\u6587"

    .line 32
    .line 33
    const-string v5, "\u0420\u0443\u0441\u0441\u043a\u0438\u0439"

    .line 34
    .line 35
    filled-new-array/range {v1 .. v7}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lcom/ninja/engine/Cq;->o00000:[Ljava/lang/String;

    .line 40
    .line 41
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/ninja/engine/Cq;->o000000:J

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic o00O00OO(Lcom/ninja/engine/Cq;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/Cq;->o00O00oO(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic o00O00Oo(Lcom/ninja/engine/Cq;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/Cq;->oo00o(Landroid/view/View;)V

    return-void
.end method

.method public static bridge synthetic o00O00o0(Lcom/ninja/engine/Cq;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/Cq;->o000000:J

    return-wide v0
.end method

.method private synthetic o00O00oO(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Cq;->o00O0O00()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic oOO00O(Lcom/ninja/engine/Cq;Landroidx/appcompat/app/OooO00o;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/Cq;->o00O0(Landroidx/appcompat/app/OooO00o;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V

    return-void
.end method

.method private synthetic oo00o(Landroid/view/View;)V
    .locals 1

    .line 1
    :try_start_0
    sget-object p1, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/Cq;->o000000O:Ljava/util/Timer;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/util/Timer;->cancel()V

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p1, v0}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    const/high16 v0, 0x14000000

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->o00O0000(Landroid/content/Intent;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    .line 60
    :catch_0
    :cond_2
    return-void
.end method


# virtual methods
.method public o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 19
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
    move-object/from16 v8, p0

    .line 2
    .line 3
    sget v0, Lcom/ninja/engine/Yi$OooO0oO;->OooOOo:I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    move-object/from16 v2, p1

    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    invoke-virtual {v2, v0, v3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v9

    .line 14
    sget v0, Lcom/ninja/engine/Yi$OooO0o;->o0000OoO:I

    .line 15
    .line 16
    invoke-virtual {v9, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/widget/TextView;

    .line 21
    .line 22
    sget v2, Lcom/ninja/engine/Yi$OooO0o;->o0000Oo:I

    .line 23
    .line 24
    invoke-virtual {v9, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    move-object v7, v2

    .line 29
    check-cast v7, Landroid/widget/TextView;

    .line 30
    .line 31
    sget v2, Lcom/ninja/engine/Yi$OooO0o;->OooOOO:I

    .line 32
    .line 33
    invoke-virtual {v9, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    move-object v10, v2

    .line 38
    check-cast v10, Landroid/widget/Button;

    .line 39
    .line 40
    sget v2, Lcom/ninja/engine/Yi$OooO0o;->o0000OOo:I

    .line 41
    .line 42
    invoke-virtual {v9, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    sget v3, Lcom/ninja/engine/Yi$OooO0o;->o0000Oo0:I

    .line 47
    .line 48
    invoke-virtual {v9, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Landroid/widget/TextView;

    .line 53
    .line 54
    sget v4, Lcom/ninja/engine/Yi$OooO0o;->o000O0O:I

    .line 55
    .line 56
    invoke-virtual {v9, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Landroid/widget/TextView;

    .line 61
    .line 62
    sget v5, Lcom/ninja/engine/Yi$OooO0o;->o000Oo0:I

    .line 63
    .line 64
    invoke-virtual {v9, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    check-cast v5, Landroid/widget/TextView;

    .line 69
    .line 70
    sget v6, Lcom/ninja/engine/Yi$OooO0o;->o000O00:I

    .line 71
    .line 72
    invoke-virtual {v9, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    check-cast v6, Landroid/widget/TextView;

    .line 77
    .line 78
    sget v11, Lcom/ninja/engine/Yi$OooO0o;->o000O00O:I

    .line 79
    .line 80
    invoke-virtual {v9, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    check-cast v11, Landroid/widget/TextView;

    .line 85
    .line 86
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 87
    .line 88
    .line 89
    move-result-object v12

    .line 90
    invoke-static {v12}, Lcom/ninja/engine/oO000000;->OooO0O0(Landroid/content/Context;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v12

    .line 94
    const/4 v13, 0x0

    .line 95
    :goto_0
    sget-object v14, Lcom/ninja/engine/Cq;->o000000o:[Ljava/lang/String;

    .line 96
    .line 97
    array-length v15, v14

    .line 98
    if-ge v13, v15, :cond_1

    .line 99
    .line 100
    aget-object v14, v14, v13

    .line 101
    .line 102
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v14

    .line 106
    if-eqz v14, :cond_0

    .line 107
    .line 108
    move v1, v13

    .line 109
    goto :goto_1

    .line 110
    :cond_0
    add-int/lit8 v13, v13, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_1
    :goto_1
    sget-object v12, Lcom/ninja/engine/Cq;->o00000:[Ljava/lang/String;

    .line 114
    .line 115
    aget-object v1, v12, v1

    .line 116
    .line 117
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 118
    .line 119
    .line 120
    new-instance v1, Lcom/ninja/engine/yq;

    .line 121
    .line 122
    invoke-direct {v1, v8}, Lcom/ninja/engine/yq;-><init>(Lcom/ninja/engine/Cq;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 126
    .line 127
    .line 128
    :try_start_0
    sget-object v1, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 129
    .line 130
    if-eqz v1, :cond_2

    .line 131
    .line 132
    const-string v2, "username-activation"

    .line 133
    .line 134
    const-string v3, "\u2014"

    .line 135
    .line 136
    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 141
    .line 142
    .line 143
    goto :goto_2

    .line 144
    :catch_0
    nop

    .line 145
    :cond_2
    :goto_2
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->OooOOo0()Landroid/os/Bundle;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    if-eqz v0, :cond_3

    .line 150
    .line 151
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->OooOOo0()Landroid/os/Bundle;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    const-string v1, "remaining-time"

    .line 156
    .line 157
    const-wide/16 v2, 0x0

    .line 158
    .line 159
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 160
    .line 161
    .line 162
    move-result-wide v0

    .line 163
    iput-wide v0, v8, Lcom/ninja/engine/Cq;->o000000:J

    .line 164
    .line 165
    :cond_3
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    const-string v1, "activity"

    .line 170
    .line 171
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    move-object v12, v0

    .line 176
    check-cast v12, Landroid/app/ActivityManager;

    .line 177
    .line 178
    new-instance v13, Ljava/util/Timer;

    .line 179
    .line 180
    invoke-direct {v13}, Ljava/util/Timer;-><init>()V

    .line 181
    .line 182
    .line 183
    iput-object v13, v8, Lcom/ninja/engine/Cq;->o000000O:Ljava/util/Timer;

    .line 184
    .line 185
    new-instance v14, Lcom/ninja/engine/Cq$OooO00o;

    .line 186
    .line 187
    move-object v0, v14

    .line 188
    move-object/from16 v1, p0

    .line 189
    .line 190
    move-object v2, v4

    .line 191
    move-object v3, v5

    .line 192
    move-object v4, v6

    .line 193
    move-object v5, v11

    .line 194
    move-object v6, v12

    .line 195
    invoke-direct/range {v0 .. v7}, Lcom/ninja/engine/Cq$OooO00o;-><init>(Lcom/ninja/engine/Cq;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/app/ActivityManager;Landroid/widget/TextView;)V

    .line 196
    .line 197
    .line 198
    const-wide/16 v15, 0x0

    .line 199
    .line 200
    const-wide/16 v17, 0x3e8

    .line 201
    .line 202
    invoke-virtual/range {v13 .. v18}, Ljava/util/Timer;->scheduleAtFixedRate(Ljava/util/TimerTask;JJ)V

    .line 203
    .line 204
    .line 205
    new-instance v0, Lcom/ninja/engine/zq;

    .line 206
    .line 207
    invoke-direct {v0, v8}, Lcom/ninja/engine/zq;-><init>(Lcom/ninja/engine/Cq;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v10, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 211
    .line 212
    .line 213
    return-object v9
.end method

.method public o00000oo()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->o00000oo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Cq;->o000000O:Ljava/util/Timer;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/ninja/engine/Cq;->o000000O:Ljava/util/Timer;

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final synthetic o00O0(Landroidx/appcompat/app/OooO00o;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/o00OoooO;->dismiss()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lcom/ninja/engine/Cq;->o00O00o(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final o00O00o(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/oO000000;->OooO0o0(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/Cq;->o000000O:Ljava/util/Timer;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/util/Timer;->cancel()V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v0}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->o00O0000(Landroid/content/Intent;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final o00O0O00()V
    .locals 13

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget v1, Lcom/ninja/engine/Yi$OooO0oO;->OooO0o:I

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget v1, Lcom/ninja/engine/Yi$OooO0o;->o000oOoO:I

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Landroid/widget/LinearLayout;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Lcom/ninja/engine/oO000000;->OooO0O0(Landroid/content/Context;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    new-instance v3, Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-direct {v3, v4}, Landroidx/appcompat/app/OooO00o$OooO00o;-><init>(Landroid/content/Context;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, v0}, Landroidx/appcompat/app/OooO00o$OooO00o;->Oooo0o(Landroid/view/View;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v3, 0x1

    .line 46
    invoke-virtual {v0, v3}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0Oo(Z)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o()Landroidx/appcompat/app/OooO00o;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    const/4 v4, 0x0

    .line 59
    if-eqz v3, :cond_0

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    new-instance v5, Landroid/graphics/drawable/ColorDrawable;

    .line 66
    .line 67
    invoke-direct {v5, v4}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v5}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 71
    .line 72
    .line 73
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-static {v3}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    const/4 v5, 0x0

    .line 82
    :goto_0
    sget-object v6, Lcom/ninja/engine/Cq;->o000000o:[Ljava/lang/String;

    .line 83
    .line 84
    array-length v7, v6

    .line 85
    if-ge v5, v7, :cond_3

    .line 86
    .line 87
    sget v7, Lcom/ninja/engine/Yi$OooO0oO;->OooOo0:I

    .line 88
    .line 89
    invoke-virtual {v3, v7, v1, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    sget v8, Lcom/ninja/engine/Yi$OooO0o;->OoooOO0:I

    .line 94
    .line 95
    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    check-cast v8, Landroid/widget/TextView;

    .line 100
    .line 101
    sget v9, Lcom/ninja/engine/Yi$OooO0o;->OoooO:I

    .line 102
    .line 103
    invoke-virtual {v7, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    check-cast v9, Landroid/widget/TextView;

    .line 108
    .line 109
    sget v10, Lcom/ninja/engine/Yi$OooO0o;->OoooO0O:I

    .line 110
    .line 111
    invoke-virtual {v7, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v10

    .line 115
    check-cast v10, Landroid/widget/ImageView;

    .line 116
    .line 117
    sget-object v11, Lcom/ninja/engine/Cq;->o00000:[Ljava/lang/String;

    .line 118
    .line 119
    aget-object v12, v11, v5

    .line 120
    .line 121
    invoke-virtual {v8, v12}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 122
    .line 123
    .line 124
    aget-object v8, v11, v5

    .line 125
    .line 126
    aget-object v11, v6, v5

    .line 127
    .line 128
    invoke-virtual {v8, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    const/16 v11, 0x8

    .line 133
    .line 134
    if-eqz v8, :cond_1

    .line 135
    .line 136
    invoke-virtual {v9, v11}, Landroid/view/View;->setVisibility(I)V

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_1
    invoke-virtual {v9, v4}, Landroid/view/View;->setVisibility(I)V

    .line 141
    .line 142
    .line 143
    aget-object v8, v6, v5

    .line 144
    .line 145
    invoke-virtual {v9, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 146
    .line 147
    .line 148
    :goto_1
    aget-object v8, v6, v5

    .line 149
    .line 150
    invoke-virtual {v8, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    if-eqz v8, :cond_2

    .line 155
    .line 156
    const/4 v11, 0x0

    .line 157
    :cond_2
    invoke-virtual {v10, v11}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 158
    .line 159
    .line 160
    aget-object v6, v6, v5

    .line 161
    .line 162
    new-instance v8, Lcom/ninja/engine/Aq;

    .line 163
    .line 164
    invoke-direct {v8, p0, v0, v6, v2}, Lcom/ninja/engine/Aq;-><init>(Lcom/ninja/engine/Cq;Landroidx/appcompat/app/OooO00o;Ljava/lang/String;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v7, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 171
    .line 172
    .line 173
    add-int/lit8 v5, v5, 0x1

    .line 174
    .line 175
    goto :goto_0

    .line 176
    :cond_3
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    if-eqz v1, :cond_4

    .line 184
    .line 185
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->OoooO0O()Landroid/content/res/Resources;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 194
    .line 195
    int-to-float v1, v1

    .line 196
    const v2, 0x3f5c28f6    # 0.86f

    .line 197
    .line 198
    .line 199
    mul-float v1, v1, v2

    .line 200
    .line 201
    float-to-int v1, v1

    .line 202
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    const/4 v2, -0x2

    .line 207
    invoke-virtual {v0, v1, v2}, Landroid/view/Window;->setLayout(II)V

    .line 208
    .line 209
    .line 210
    :cond_4
    return-void
.end method
