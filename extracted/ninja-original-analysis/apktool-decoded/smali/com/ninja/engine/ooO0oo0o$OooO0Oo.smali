.class public Lcom/ninja/engine/ooO0oo0o$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Ob;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/ooO0oo0o;->o00OoOo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroid/view/View;

.field public final synthetic OooO0O0:Ljava/io/File;

.field public final synthetic OooO0OO:Landroid/widget/Button;

.field public final synthetic OooO0Oo:Lcom/ninja/engine/ooO0oo0o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ooO0oo0o;Landroid/view/View;Ljava/io/File;Landroid/widget/Button;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO00o:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0O0:Ljava/io/File;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0OO:Landroid/widget/Button;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic OooO0OO(Landroid/view/View;Landroid/widget/Button;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0o(Landroid/view/View;Landroid/widget/Button;)V

    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/ooO0oo0o$OooO0Oo;Landroid/view/View;Ljava/io/File;Landroid/widget/Button;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0o0(Landroid/view/View;Ljava/io/File;Landroid/widget/Button;)V

    return-void
.end method

.method public static synthetic OooO0o(Landroid/view/View;Landroid/widget/Button;)V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 4
    .line 5
    .line 6
    sget p0, Lcom/ninja/engine/Yi$OooOO0;->OooOoo0:I

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(I)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    invoke-virtual {p1, p0}, Landroid/view/View;->setClickable(Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p0}, Landroid/view/View;->setEnabled(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oOoO0ooO;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/ninja/engine/ooO0oo0o;->o00O0oO(Lcom/ninja/engine/ooO0oo0o;)Landroid/os/Handler;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO00o:Landroid/view/View;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0OO:Landroid/widget/Button;

    .line 19
    .line 20
    new-instance v2, Lcom/ninja/engine/ooO0ooO;

    .line 21
    .line 22
    invoke-direct {v2, v0, v1}, Lcom/ninja/engine/ooO0ooO;-><init>(Landroid/view/View;Landroid/widget/Button;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public OooO0O0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/ninja/engine/ooO0oo0o;->o00O0oO(Lcom/ninja/engine/ooO0oo0o;)Landroid/os/Handler;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO00o:Landroid/view/View;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0O0:Ljava/io/File;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0OO:Landroid/widget/Button;

    .line 21
    .line 22
    new-instance v4, Lcom/ninja/engine/ooOO000o;

    .line 23
    .line 24
    invoke-direct {v4, p0, v1, v2, v3}, Lcom/ninja/engine/ooOO000o;-><init>(Lcom/ninja/engine/ooO0oo0o$OooO0Oo;Landroid/view/View;Ljava/io/File;Landroid/widget/Button;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final synthetic OooO0o0(Landroid/view/View;Ljava/io/File;Landroid/widget/Button;)V
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lcom/ninja/engine/ooO0o0;->OooO00o(Landroid/content/pm/PackageManager;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    iget-object p2, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 24
    .line 25
    new-instance v0, Landroid/content/Intent;

    .line 26
    .line 27
    const-string v1, "android.settings.MANAGE_UNKNOWN_APP_SOURCES"

    .line 28
    .line 29
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v3, "package:"

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v3, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 40
    .line 41
    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    invoke-virtual {p2, v0}, Landroidx/fragment/app/Fragment;->o00O0000(Landroid/content/Intent;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :catchall_0
    move-exception p2

    .line 68
    goto :goto_4

    .line 69
    :catch_0
    move-exception p2

    .line 70
    goto :goto_2

    .line 71
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 72
    .line 73
    const-string v1, "android.intent.action.INSTALL_PACKAGE"

    .line 74
    .line 75
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 79
    .line 80
    .line 81
    const/high16 v1, 0x4000000

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 84
    .line 85
    .line 86
    const-string v1, "android.intent.extra.NOT_UNKNOWN_SOURCE"

    .line 87
    .line 88
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 89
    .line 90
    .line 91
    iget-object v1, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 92
    .line 93
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    new-instance v2, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    iget-object v3, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 103
    .line 104
    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v3, ".provider"

    .line 116
    .line 117
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-static {v1, v2, p2}, Landroidx/core/content/FileProvider;->OooO0oo(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;)Landroid/net/Uri;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    invoke-virtual {v0, p2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 129
    .line 130
    .line 131
    iget-object p2, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :goto_1
    invoke-virtual {p3, p1}, Landroid/view/View;->setClickable(Z)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p3, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 138
    .line 139
    .line 140
    goto :goto_3

    .line 141
    :goto_2
    :try_start_1
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 142
    .line 143
    const-string v1, "Install APK error"

    .line 144
    .line 145
    invoke-static {v0, v1, p2}, Lcom/ninja/engine/ooO0oo0o;->o00O0oOO(Lcom/ninja/engine/ooO0oo0o;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 146
    .line 147
    .line 148
    iget-object p2, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 149
    .line 150
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->OooOOoo()Landroid/content/Context;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/ooO0oo0o;

    .line 155
    .line 156
    sget v1, Lcom/ninja/engine/Yi$OooOO0;->o0000OoO:I

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->OoooOoO(I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    const/4 v1, 0x0

    .line 163
    invoke-static {p2, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    invoke-virtual {p2}, Landroid/widget/Toast;->show()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :goto_3
    return-void

    .line 172
    :goto_4
    invoke-virtual {p3, p1}, Landroid/view/View;->setClickable(Z)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p3, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 176
    .line 177
    .line 178
    throw p2
.end method
