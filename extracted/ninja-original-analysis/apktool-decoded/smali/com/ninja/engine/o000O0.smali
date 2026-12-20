.class public Lcom/ninja/engine/o000O0;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# static fields
.field public static final o00000:Ljava/lang/String; = "AccountFragment"

.field public static final o00000O:Ljava/lang/String; = "account_list"

.field public static final o00000O0:Ljava/lang/String; = "ninja_accounts"

.field public static final o00000OO:Ljava/lang/String; = "active_index"

.field public static final o00000Oo:Ljava/lang/String; = "active_user_id"

.field public static final o00000o0:Ljava/lang/String; = "165073083517174"

.field public static final o0000Ooo:Ljava/lang/String; = "fbconnect://cct.com.miniclip.eightballpool"


# instance fields
.field public o000000:Lcom/ninja/engine/o000O0o;

.field public o000000O:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/o000O0Oo;",
            ">;"
        }
    .end annotation
.end field

.field public o000000o:Landroid/content/SharedPreferences;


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

.method public static bridge synthetic o00O0(Lcom/ninja/engine/o000O0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0;->oo0oOO0()V

    return-void
.end method

.method public static synthetic o00O00OO(Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/o000O0;->o00O0OOo(Landroid/app/AlertDialog;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic o00O00Oo(Lcom/ninja/engine/o000O0;Landroid/widget/EditText;ILandroid/app/AlertDialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o000O0;->o00O0OOO(Landroid/widget/EditText;ILandroid/app/AlertDialog;Landroid/view/View;)V

    return-void
.end method

.method public static bridge synthetic o00O00o(Lcom/ninja/engine/o000O0;)Lcom/ninja/engine/o000O0o;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o000O0;->o000000:Lcom/ninja/engine/o000O0o;

    return-object p0
.end method

.method public static synthetic o00O00o0(I)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o000O0;->oo0o0O0(I)V

    return-void
.end method

.method public static bridge synthetic o00O00oO(Lcom/ninja/engine/o000O0;)Landroid/content/SharedPreferences;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o000O0;->o000000o:Landroid/content/SharedPreferences;

    return-object p0
.end method

.method public static bridge synthetic o00O0O00(Lcom/ninja/engine/o000O0;Lcom/ninja/engine/o000O0Oo;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o000O0;->o00O0Oo(Lcom/ninja/engine/o000O0Oo;I)V

    return-void
.end method

.method public static synthetic o00O0OOo(Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic oOO00O(Lcom/ninja/engine/o000O0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o000O0;->o00O0OO(Landroid/view/View;)V

    return-void
.end method

.method public static bridge synthetic oo00o(Lcom/ninja/engine/o000O0;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0;->o00O0O0()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic oo0o0O0(I)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Lcom/app/framework/fake/frameworks/BUserManager;->get()Lcom/app/framework/fake/frameworks/BUserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/app/framework/fake/frameworks/BUserManager;->createUser(I)Lcom/app/framework/core/system/user/BUserInfo;

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "Created virtual user "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v1, "Failed to create virtual user "

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method


# virtual methods
.method public o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4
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
    sget p3, Lcom/ninja/engine/Yi$OooO0oO;->OooOOO0:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    sget p2, Lcom/ninja/engine/Yi$OooO0o;->o0000O:I

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 15
    .line 16
    sget p3, Lcom/ninja/engine/Yi$OooO0o;->OooO0o0:I

    .line 17
    .line 18
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "ninja_accounts"

    .line 27
    .line 28
    invoke-virtual {v1, v2, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/ninja/engine/o000O0;->o000000o:Landroid/content/SharedPreferences;

    .line 33
    .line 34
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)V

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x2

    .line 47
    invoke-virtual {p2, v0}, Landroid/view/View;->setOverScrollMode(I)V

    .line 48
    .line 49
    .line 50
    new-instance v0, Lcom/ninja/engine/o000O0o;

    .line 51
    .line 52
    invoke-direct {v0}, Lcom/ninja/engine/o000O0o;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lcom/ninja/engine/o000O0;->o000000:Lcom/ninja/engine/o000O0o;

    .line 56
    .line 57
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    .line 58
    .line 59
    .line 60
    iget-object p2, p0, Lcom/ninja/engine/o000O0;->o000000:Lcom/ninja/engine/o000O0o;

    .line 61
    .line 62
    new-instance v0, Lcom/ninja/engine/o000O0$OooO00o;

    .line 63
    .line 64
    invoke-direct {v0, p0}, Lcom/ninja/engine/o000O0$OooO00o;-><init>(Lcom/ninja/engine/o000O0;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, v0}, Lcom/ninja/engine/o000O0o;->OooooOO(Lcom/ninja/engine/o000O0o$OooO0O0;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0;->o00O0Oo0()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    iput-object p2, p0, Lcom/ninja/engine/o000O0;->o000000O:Ljava/util/List;

    .line 75
    .line 76
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    if-eqz p2, :cond_0

    .line 81
    .line 82
    iget-object p2, p0, Lcom/ninja/engine/o000O0;->o000000O:Ljava/util/List;

    .line 83
    .line 84
    new-instance v0, Lcom/ninja/engine/o000O0Oo;

    .line 85
    .line 86
    const/4 v1, 0x1

    .line 87
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o000O0;->o00O0O0O(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    const-string v2, "\u2014"

    .line 92
    .line 93
    const-string v3, "Google"

    .line 94
    .line 95
    invoke-direct {v0, v3, v1, v2}, Lcom/ninja/engine/o000O0Oo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/o000O0;->o000000:Lcom/ninja/engine/o000O0o;

    .line 102
    .line 103
    iget-object v0, p0, Lcom/ninja/engine/o000O0;->o000000O:Ljava/util/List;

    .line 104
    .line 105
    invoke-virtual {p2, v0}, Lcom/ninja/engine/o000O0o;->Ooooo0o(Ljava/util/List;)V

    .line 106
    .line 107
    .line 108
    iget-object p2, p0, Lcom/ninja/engine/o000O0;->o000000o:Landroid/content/SharedPreferences;

    .line 109
    .line 110
    const-string v0, "active_index"

    .line 111
    .line 112
    const/4 v1, -0x1

    .line 113
    invoke-interface {p2, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    if-ltz p2, :cond_1

    .line 118
    .line 119
    iget-object v0, p0, Lcom/ninja/engine/o000O0;->o000000O:Ljava/util/List;

    .line 120
    .line 121
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-ge p2, v0, :cond_1

    .line 126
    .line 127
    iget-object v0, p0, Lcom/ninja/engine/o000O0;->o000000O:Ljava/util/List;

    .line 128
    .line 129
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Lcom/ninja/engine/o000O0Oo;

    .line 134
    .line 135
    invoke-virtual {v0}, Lcom/ninja/engine/o000O0Oo;->OooO0Oo()I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    iget-object v1, p0, Lcom/ninja/engine/o000O0;->o000000:Lcom/ninja/engine/o000O0o;

    .line 140
    .line 141
    invoke-virtual {v1, p2}, Lcom/ninja/engine/o000O0o;->Ooooo00(I)V

    .line 142
    .line 143
    .line 144
    iget-object p2, p0, Lcom/ninja/engine/o000O0;->o000000o:Landroid/content/SharedPreferences;

    .line 145
    .line 146
    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    const-string v1, "active_user_id"

    .line 151
    .line 152
    invoke-interface {p2, v1, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    invoke-interface {p2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    invoke-static {p2, v0}, Lcom/app/framework/app/GoogleSignInHelper;->setActiveUserId(Landroid/content/Context;I)V

    .line 164
    .line 165
    .line 166
    :cond_1
    new-instance p2, Lcom/ninja/engine/o000O0O;

    .line 167
    .line 168
    invoke-direct {p2, p0}, Lcom/ninja/engine/o000O0O;-><init>(Lcom/ninja/engine/o000O0;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p3, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 172
    .line 173
    .line 174
    return-object p1
.end method

.method public final o00O0O0()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "https://www.facebook.com/dialog/oauth?client_id=165073083517174&redirect_uri="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "fbconnect://cct.com.miniclip.eightballpool"

    .line 12
    .line 13
    invoke-static {v1}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, "&scope=public_profile,email&response_type=token,signed_request,graph_domain&sdk=android"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public final o00O0O0O(I)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Profile "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final o00O0O0o()I
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000O0;->o000000:Lcom/ninja/engine/o000O0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o000O0o;->OoooO00()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_3

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lcom/ninja/engine/o000O0Oo;

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/ninja/engine/o000O0Oo;->OooO0O0()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const-string v4, "Profile "

    .line 30
    .line 31
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    const/16 v5, 0x8

    .line 36
    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const-string v4, "Account "

    .line 41
    .line 42
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const/4 v5, 0x0

    .line 50
    :goto_1
    if-lez v5, :cond_0

    .line 51
    .line 52
    :try_start_0
    invoke-virtual {v3, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    if-le v3, v2, :cond_0

    .line 65
    .line 66
    move v2, v3

    .line 67
    goto :goto_0

    .line 68
    :catch_0
    nop

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 71
    .line 72
    return v2
.end method

.method public final synthetic o00O0OO(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0;->o00O0O0o()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0;->o00O0OO0()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    new-instance v1, Lcom/ninja/engine/o000O0Oo;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o000O0;->o00O0O0O(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v2, "\u2014"

    .line 16
    .line 17
    const-string v3, "Google"

    .line 18
    .line 19
    invoke-direct {v1, v3, p1, v2, v0}, Lcom/ninja/engine/o000O0Oo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/ninja/engine/o000O0;->o000000:Lcom/ninja/engine/o000O0o;

    .line 23
    .line 24
    invoke-virtual {p1, v1}, Lcom/ninja/engine/o000O0o;->Oooo(Lcom/ninja/engine/o000O0Oo;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0;->oo0oOO0()V

    .line 28
    .line 29
    .line 30
    new-instance p1, Ljava/lang/Thread;

    .line 31
    .line 32
    new-instance v1, Lcom/ninja/engine/o000Ooo;

    .line 33
    .line 34
    invoke-direct {v1, v0}, Lcom/ninja/engine/o000Ooo;-><init>(I)V

    .line 35
    .line 36
    .line 37
    const-string v0, "CreateVirtualUser"

    .line 38
    .line 39
    invoke-direct {p1, v1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final o00O0OO0()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000O0;->o000000:Lcom/ninja/engine/o000O0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o000O0o;->OoooO00()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, -0x1

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/ninja/engine/o000O0Oo;

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/ninja/engine/o000O0Oo;->OooO0Oo()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-le v3, v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/ninja/engine/o000O0Oo;->OooO0Oo()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    return v1
.end method

.method public final synthetic o00O0OOO(Landroid/widget/EditText;ILandroid/app/AlertDialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    if-nez p4, :cond_0

    .line 18
    .line 19
    iget-object p4, p0, Lcom/ninja/engine/o000O0;->o000000:Lcom/ninja/engine/o000O0o;

    .line 20
    .line 21
    invoke-virtual {p4, p2, p1}, Lcom/ninja/engine/o000O0o;->OoooOoo(ILjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0;->oo0oOO0()V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p3}, Landroid/app/Dialog;->dismiss()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final o00O0Oo(Lcom/ninja/engine/o000O0Oo;I)V
    .locals 6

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
    sget v1, Lcom/ninja/engine/Yi$OooO0oO;->OooO:I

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
    sget v1, Lcom/ninja/engine/Yi$OooO0o;->OooOoOO:I

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Landroid/widget/EditText;

    .line 23
    .line 24
    sget v2, Lcom/ninja/engine/Yi$OooO0o;->OooOOOo:I

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/google/android/material/button/MaterialButton;

    .line 31
    .line 32
    sget v3, Lcom/ninja/engine/Yi$OooO0o;->OooO0o:I

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Lcom/google/android/material/button/MaterialButton;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/ninja/engine/o000O0Oo;->OooO0O0()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-virtual {v1, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 56
    .line 57
    .line 58
    new-instance p1, Landroid/app/AlertDialog$Builder;

    .line 59
    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-direct {p1, v4}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const/4 v0, 0x1

    .line 72
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    if-eqz v0, :cond_0

    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    new-instance v4, Landroid/graphics/drawable/ColorDrawable;

    .line 91
    .line 92
    const/4 v5, 0x0

    .line 93
    invoke-direct {v4, v5}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v4}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 97
    .line 98
    .line 99
    :cond_0
    new-instance v0, Lcom/ninja/engine/o000Oo0;

    .line 100
    .line 101
    invoke-direct {v0, p0, v1, p2, p1}, Lcom/ninja/engine/o000Oo0;-><init>(Lcom/ninja/engine/o000O0;Landroid/widget/EditText;ILandroid/app/AlertDialog;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 105
    .line 106
    .line 107
    new-instance p2, Lcom/ninja/engine/o000O00;

    .line 108
    .line 109
    invoke-direct {p2, p1}, Lcom/ninja/engine/o000O00;-><init>(Landroid/app/AlertDialog;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method public final o00O0Oo0()Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ninja/engine/o000O0Oo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/o000O0;->o000000o:Landroid/content/SharedPreferences;

    .line 7
    .line 8
    const-string v2, "account_list"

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
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    :try_start_0
    new-instance v2, Lorg/json/JSONArray;

    .line 24
    .line 25
    invoke-direct {v2, v1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    :goto_0
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-ge v1, v3, :cond_1

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    new-instance v4, Lcom/ninja/engine/o000O0Oo;

    .line 40
    .line 41
    const-string v5, "platform"

    .line 42
    .line 43
    const-string v6, "Google"

    .line 44
    .line 45
    invoke-virtual {v3, v5, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    const-string v6, "name"

    .line 50
    .line 51
    add-int/lit8 v7, v1, 0x1

    .line 52
    .line 53
    invoke-virtual {p0, v7}, Lcom/ninja/engine/o000O0;->o00O0O0O(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    invoke-virtual {v3, v6, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    const-string v8, "id"

    .line 62
    .line 63
    const-string v9, "\u2014"

    .line 64
    .line 65
    invoke-virtual {v3, v8, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    const-string v9, "userId"

    .line 70
    .line 71
    invoke-virtual {v3, v9, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-direct {v4, v5, v6, v8, v1}, Lcom/ninja/engine/o000O0Oo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    .line 81
    move v1, v7

    .line 82
    goto :goto_0

    .line 83
    :catch_0
    move-exception v1

    .line 84
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 85
    .line 86
    .line 87
    :cond_1
    return-object v0
.end method

.method public final oo0oOO0()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000O0;->o000000:Lcom/ninja/engine/o000O0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o000O0o;->OoooO00()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lorg/json/JSONArray;

    .line 8
    .line 9
    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/ninja/engine/o000O0Oo;

    .line 27
    .line 28
    new-instance v3, Lorg/json/JSONObject;

    .line 29
    .line 30
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 31
    .line 32
    .line 33
    :try_start_0
    const-string v4, "platform"

    .line 34
    .line 35
    invoke-virtual {v2}, Lcom/ninja/engine/o000O0Oo;->OooO0OO()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 40
    .line 41
    .line 42
    const-string v4, "name"

    .line 43
    .line 44
    invoke-virtual {v2}, Lcom/ninja/engine/o000O0Oo;->OooO0O0()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 49
    .line 50
    .line 51
    const-string v4, "id"

    .line 52
    .line 53
    invoke-virtual {v2}, Lcom/ninja/engine/o000O0Oo;->OooO00o()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 58
    .line 59
    .line 60
    const-string v4, "userId"

    .line 61
    .line 62
    invoke-virtual {v2}, Lcom/ninja/engine/o000O0Oo;->OooO0Oo()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual {v3, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :catch_0
    move-exception v2

    .line 71
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 72
    .line 73
    .line 74
    :goto_1
    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o000O0;->o000000o:Landroid/content/SharedPreferences;

    .line 79
    .line 80
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const-string v2, "account_list"

    .line 85
    .line 86
    invoke-virtual {v1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iget-object v1, p0, Lcom/ninja/engine/o000O0;->o000000:Lcom/ninja/engine/o000O0o;

    .line 95
    .line 96
    invoke-virtual {v1}, Lcom/ninja/engine/o000O0o;->OoooO0()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    const-string v2, "active_index"

    .line 101
    .line 102
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 107
    .line 108
    .line 109
    return-void
.end method
