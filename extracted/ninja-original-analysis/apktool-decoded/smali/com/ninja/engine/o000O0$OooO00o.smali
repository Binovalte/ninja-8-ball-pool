.class public Lcom/ninja/engine/o000O0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o000O0o$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o000O0;->o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o000O0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o000O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic OooO0o(I)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o000O0$OooO00o;->OooO0oO(I)V

    return-void
.end method

.method public static synthetic OooO0oO(I)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Lcom/app/framework/fake/frameworks/BUserManager;->get()Lcom/app/framework/fake/frameworks/BUserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/app/framework/fake/frameworks/BUserManager;->deleteUser(I)V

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
    const-string v1, "Deleted virtual user "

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
    const-string v1, "Failed to delete virtual user "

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
.method public OooO00o(Lcom/ninja/engine/o000O0Oo;I)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/o000O0Oo;->OooO0Oo()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/o000O0;->o00O00o(Lcom/ninja/engine/o000O0;)Lcom/ninja/engine/o000O0o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p2}, Lcom/ninja/engine/o000O0o;->OoooOoO(I)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 15
    .line 16
    invoke-static {p2}, Lcom/ninja/engine/o000O0;->o00O0(Lcom/ninja/engine/o000O0;)V

    .line 17
    .line 18
    .line 19
    new-instance p2, Ljava/lang/Thread;

    .line 20
    .line 21
    new-instance v0, Lcom/ninja/engine/o000O00O;

    .line 22
    .line 23
    invoke-direct {v0, p1}, Lcom/ninja/engine/o000O00O;-><init>(I)V

    .line 24
    .line 25
    .line 26
    const-string p1, "DeleteVirtualUser"

    .line 27
    .line 28
    invoke-direct {p2, v0, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/o000O0Oo;I)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/o000O0Oo;->OooO0Oo()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-static {p2}, Lcom/app/framework/app/GoogleSignInHelper;->setPendingUserId(I)V

    .line 6
    .line 7
    .line 8
    iget-object p2, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 9
    .line 10
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p1}, Lcom/ninja/engine/o000O0Oo;->OooO0Oo()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-static {p2, p1}, Lcom/app/framework/app/GoogleSignInHelper;->launchWebViewSignIn(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/o000O0Oo;I)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/o000O0Oo;->OooO0Oo()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/o000O0;->o00O00oO(Lcom/ninja/engine/o000O0;)Landroid/content/SharedPreferences;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "active_user_id"

    .line 16
    .line 17
    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0, p1}, Lcom/app/framework/app/GoogleSignInHelper;->setActiveUserId(Landroid/content/Context;I)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/ninja/engine/o000O0;->o00O00o(Lcom/ninja/engine/o000O0;)Lcom/ninja/engine/o000O0o;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o000O0o;->Ooooo00(I)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/ninja/engine/o000O0;->o00O0(Lcom/ninja/engine/o000O0;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/o000O0Oo;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/ninja/engine/o000O0;->o00O0O00(Lcom/ninja/engine/o000O0;Lcom/ninja/engine/o000O0Oo;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/o000O0Oo;I)V
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/ninja/engine/o000O0;->o00O00oO(Lcom/ninja/engine/o000O0;)Landroid/content/SharedPreferences;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/o000O0Oo;->OooO0Oo()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const-string v1, "active_user_id"

    .line 16
    .line 17
    invoke-interface {p2, v1, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-interface {p2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 22
    .line 23
    .line 24
    new-instance p2, Landroid/content/Intent;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-class v1, Lcom/app/framework/app/FacebookWebViewActivity;

    .line 33
    .line 34
    invoke-direct {p2, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/ninja/engine/o000O0;->oo00o(Lcom/ninja/engine/o000O0;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v1, "fb_oauth_url"

    .line 44
    .line 45
    invoke-virtual {p2, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    const-string v0, "fb_target_user_id"

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/ninja/engine/o000O0Oo;->OooO0Oo()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-virtual {p2, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/ninja/engine/o000O0$OooO00o;->OooO00o:Lcom/ninja/engine/o000O0;

    .line 58
    .line 59
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method
