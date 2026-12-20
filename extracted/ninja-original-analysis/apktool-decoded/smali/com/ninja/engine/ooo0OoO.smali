.class public Lcom/ninja/engine/ooo0OoO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/OooO0oO;
.implements Lcom/ninja/engine/jo;
.implements Lcom/ninja/engine/GG;


# instance fields
.field public final OooOOoo:Landroidx/fragment/app/Fragment;

.field public OooOo0:Landroidx/lifecycle/OooOo0O$OooO0O0;

.field public final OooOo00:Lcom/ninja/engine/FG;

.field public OooOo0O:Landroidx/lifecycle/OooOO0o;

.field public OooOo0o:Lcom/ninja/engine/io;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/Fragment;Lcom/ninja/engine/FG;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/FG;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0O:Landroidx/lifecycle/OooOO0o;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0o:Lcom/ninja/engine/io;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/ooo0OoO;->OooOOoo:Landroidx/fragment/app/Fragment;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/ninja/engine/ooo0OoO;->OooOo00:Lcom/ninja/engine/FG;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public OooO00o()Landroidx/lifecycle/OooO0oo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooo0OoO;->OooO0OO()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0O:Landroidx/lifecycle/OooOO0o;

    .line 5
    .line 6
    return-object v0
.end method

.method public OooO0O0(Landroidx/lifecycle/OooO0oo$OooO00o;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/OooO0oo$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0O:Landroidx/lifecycle/OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0OO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0O:Landroidx/lifecycle/OooOO0o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/OooOO0o;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Landroidx/lifecycle/OooOO0o;-><init>(Lcom/ninja/engine/O0O000O;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0O:Landroidx/lifecycle/OooOO0o;

    .line 11
    .line 12
    invoke-static {p0}, Lcom/ninja/engine/io;->OooO00o(Lcom/ninja/engine/jo;)Lcom/ninja/engine/io;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0o:Lcom/ninja/engine/io;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/ninja/engine/io;->OooO0OO()V

    .line 19
    .line 20
    .line 21
    invoke-static {p0}, Landroidx/lifecycle/OooOOoo;->OooO0OO(Lcom/ninja/engine/jo;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public OooO0Oo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0O:Landroidx/lifecycle/OooOO0o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public OooO0o(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0o:Lcom/ninja/engine/io;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/io;->OooO0Oo(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oO(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0o:Lcom/ninja/engine/io;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/io;->OooO0o0(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0O:Landroidx/lifecycle/OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/lifecycle/OooOO0o;->OooOOoo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOOO()Lcom/ninja/engine/oO0o0o0;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOOoo:Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->o000OoOO()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    instance-of v1, v0, Landroid/app/Application;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    check-cast v0, Landroid/app/Application;

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    check-cast v0, Landroid/content/ContextWrapper;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_1
    new-instance v1, Lcom/ninja/engine/O7;

    .line 31
    .line 32
    invoke-direct {v1}, Lcom/ninja/engine/O7;-><init>()V

    .line 33
    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    sget-object v2, Landroidx/lifecycle/OooOo0O$OooO00o;->OooO:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 38
    .line 39
    invoke-virtual {v1, v2, v0}, Lcom/ninja/engine/O7;->OooO0OO(Lcom/ninja/engine/oO0o0o0$OooO0O0;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    sget-object v0, Landroidx/lifecycle/OooOOoo;->OooO0OO:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 43
    .line 44
    invoke-virtual {v1, v0, p0}, Lcom/ninja/engine/O7;->OooO0OO(Lcom/ninja/engine/oO0o0o0$OooO0O0;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    sget-object v0, Landroidx/lifecycle/OooOOoo;->OooO0Oo:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 48
    .line 49
    invoke-virtual {v1, v0, p0}, Lcom/ninja/engine/O7;->OooO0OO(Lcom/ninja/engine/oO0o0o0$OooO0O0;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOOoo:Landroidx/fragment/app/Fragment;

    .line 53
    .line 54
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->OooOOo0()Landroid/os/Bundle;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    sget-object v0, Landroidx/lifecycle/OooOOoo;->OooO0o0:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 61
    .line 62
    iget-object v2, p0, Lcom/ninja/engine/ooo0OoO;->OooOOoo:Landroidx/fragment/app/Fragment;

    .line 63
    .line 64
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->OooOOo0()Landroid/os/Bundle;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v0, v2}, Lcom/ninja/engine/O7;->OooO0OO(Lcom/ninja/engine/oO0o0o0$OooO0O0;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    return-object v1
.end method

.method public OooOOO0()Landroidx/lifecycle/OooOo0O$OooO0O0;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOOoo:Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->OooOOO0()Landroidx/lifecycle/OooOo0O$OooO0O0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/ooo0OoO;->OooOOoo:Landroidx/fragment/app/Fragment;

    .line 8
    .line 9
    iget-object v1, v1, Landroidx/fragment/app/Fragment;->o00Oo0:Landroidx/lifecycle/OooOo0O$OooO0O0;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    iput-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0:Landroidx/lifecycle/OooOo0O$OooO0O0;

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0:Landroidx/lifecycle/OooOo0O$OooO0O0;

    .line 21
    .line 22
    if-nez v0, :cond_3

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOOoo:Landroidx/fragment/app/Fragment;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->o000OoOO()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    instance-of v1, v0, Landroid/app/Application;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    check-cast v0, Landroid/app/Application;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    check-cast v0, Landroid/content/ContextWrapper;

    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 v0, 0x0

    .line 53
    :goto_1
    new-instance v1, Landroidx/lifecycle/OooOo00;

    .line 54
    .line 55
    iget-object v2, p0, Lcom/ninja/engine/ooo0OoO;->OooOOoo:Landroidx/fragment/app/Fragment;

    .line 56
    .line 57
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->OooOOo0()Landroid/os/Bundle;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-direct {v1, v0, p0, v2}, Landroidx/lifecycle/OooOo00;-><init>(Landroid/app/Application;Lcom/ninja/engine/jo;Landroid/os/Bundle;)V

    .line 62
    .line 63
    .line 64
    iput-object v1, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0:Landroidx/lifecycle/OooOo0O$OooO0O0;

    .line 65
    .line 66
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0:Landroidx/lifecycle/OooOo0O$OooO0O0;

    .line 67
    .line 68
    return-object v0
.end method

.method public OooOo()Landroidx/savedstate/OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooo0OoO;->OooO0OO()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo0o:Lcom/ninja/engine/io;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/io;->OooO0O0()Landroidx/savedstate/OooO00o;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public OooOo00()Lcom/ninja/engine/FG;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooo0OoO;->OooO0OO()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/ooo0OoO;->OooOo00:Lcom/ninja/engine/FG;

    .line 5
    .line 6
    return-object v0
.end method
