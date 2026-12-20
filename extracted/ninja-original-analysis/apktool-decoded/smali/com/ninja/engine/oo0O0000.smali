.class public Lcom/ninja/engine/oo0O0000;
.super Landroidx/activity/ComponentActivity;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o000OOo0$OooO;
.implements Lcom/ninja/engine/o000OOo0$OooOO0O;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oo0O0000$OooO00o;
    }
.end annotation


# static fields
.field public static final OoooO:Ljava/lang/String; = "android:support:lifecycle"


# instance fields
.field public final Oooo:Landroidx/lifecycle/OooOO0o;

.field public final Oooo0oo:Lcom/ninja/engine/oo0O000O;

.field public OoooO0:Z

.field public OoooO00:Z

.field public OoooO0O:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    new-instance v0, Lcom/ninja/engine/oo0O0000$OooO00o;

    invoke-direct {v0, p0}, Lcom/ninja/engine/oo0O0000$OooO00o;-><init>(Lcom/ninja/engine/oo0O0000;)V

    invoke-static {v0}, Lcom/ninja/engine/oo0O000O;->OooO0O0(Lcom/ninja/engine/oo0O000o;)Lcom/ninja/engine/oo0O000O;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    new-instance v0, Landroidx/lifecycle/OooOO0o;

    invoke-direct {v0, p0}, Landroidx/lifecycle/OooOO0o;-><init>(Lcom/ninja/engine/O0O000O;)V

    iput-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo:Landroidx/lifecycle/OooOO0o;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/oo0O0000;->OoooO0O:Z

    invoke-direct {p0}, Lcom/ninja/engine/oo0O0000;->Ooooooo()V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOo0oooO;
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Landroidx/activity/ComponentActivity;-><init>(I)V

    new-instance p1, Lcom/ninja/engine/oo0O0000$OooO00o;

    invoke-direct {p1, p0}, Lcom/ninja/engine/oo0O0000$OooO00o;-><init>(Lcom/ninja/engine/oo0O0000;)V

    invoke-static {p1}, Lcom/ninja/engine/oo0O000O;->OooO0O0(Lcom/ninja/engine/oo0O000o;)Lcom/ninja/engine/oo0O000O;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    new-instance p1, Landroidx/lifecycle/OooOO0o;

    invoke-direct {p1, p0}, Landroidx/lifecycle/OooOO0o;-><init>(Lcom/ninja/engine/O0O000O;)V

    iput-object p1, p0, Lcom/ninja/engine/oo0O0000;->Oooo:Landroidx/lifecycle/OooOO0o;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/ninja/engine/oo0O0000;->OoooO0O:Z

    invoke-direct {p0}, Lcom/ninja/engine/oo0O0000;->Ooooooo()V

    return-void
.end method

.method public static synthetic Ooooo0o(Lcom/ninja/engine/oo0O0000;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0O0000;->o00Oo0(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic OooooO0(Lcom/ninja/engine/oo0O0000;Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0O0000;->ooOO(Landroid/content/res/Configuration;)V

    return-void
.end method

.method public static synthetic OooooOO(Lcom/ninja/engine/oo0O0000;)Landroid/os/Bundle;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0O0000;->o0OoOo0()Landroid/os/Bundle;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic OooooOo(Lcom/ninja/engine/oo0O0000;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0O0000;->o00O0O(Landroid/content/Intent;)V

    return-void
.end method

.method private Ooooooo()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->OooOo()Landroidx/savedstate/OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/ninja/engine/oo00ooo;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/ninja/engine/oo00ooo;-><init>(Lcom/ninja/engine/oo0O0000;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "android:support:lifecycle"

    .line 11
    .line 12
    invoke-virtual {v0, v2, v1}, Landroidx/savedstate/OooO00o;->OooOO0(Ljava/lang/String;Landroidx/savedstate/OooO00o$OooO0OO;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Lcom/ninja/engine/oo00oooO;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/ninja/engine/oo00oooO;-><init>(Lcom/ninja/engine/oo0O0000;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroidx/activity/ComponentActivity;->OooOooO(Lcom/ninja/engine/oOo00oO0;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lcom/ninja/engine/oo00oooo;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lcom/ninja/engine/oo00oooo;-><init>(Lcom/ninja/engine/oo0O0000;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroidx/activity/ComponentActivity;->OooOo0o(Lcom/ninja/engine/oOo00oO0;)V

    .line 29
    .line 30
    .line 31
    new-instance v0, Lcom/ninja/engine/oo0;

    .line 32
    .line 33
    invoke-direct {v0, p0}, Lcom/ninja/engine/oo0;-><init>(Lcom/ninja/engine/oo0O0000;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroidx/activity/ComponentActivity;->OooOOo(Lcom/ninja/engine/Nb;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static o00o0O(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/OooO0oo$OooO0O0;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->o00000O()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v0, 0x0

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_4

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroidx/fragment/app/Fragment;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->OooOooo()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->OooOOo()Landroidx/fragment/app/FragmentManager;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v2, p1}, Lcom/ninja/engine/oo0O0000;->o00o0O(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/OooO0oo$OooO0O0;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    or-int/2addr v0, v2

    .line 40
    :cond_2
    iget-object v2, v1, Landroidx/fragment/app/Fragment;->ooOO:Lcom/ninja/engine/ooo0OoO;

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    if-eqz v2, :cond_3

    .line 44
    .line 45
    invoke-virtual {v2}, Lcom/ninja/engine/ooo0OoO;->OooO00o()Landroidx/lifecycle/OooO0oo;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2}, Landroidx/lifecycle/OooO0oo;->OooO0O0()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    sget-object v4, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0O:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 54
    .line 55
    invoke-virtual {v2, v4}, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooO0Oo(Landroidx/lifecycle/OooO0oo$OooO0O0;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_3

    .line 60
    .line 61
    iget-object v0, v1, Landroidx/fragment/app/Fragment;->ooOO:Lcom/ninja/engine/ooo0OoO;

    .line 62
    .line 63
    invoke-virtual {v0, p1}, Lcom/ninja/engine/ooo0OoO;->OooO0oo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    :cond_3
    iget-object v2, v1, Landroidx/fragment/app/Fragment;->o0OoOo0:Landroidx/lifecycle/OooOO0o;

    .line 68
    .line 69
    invoke-virtual {v2}, Landroidx/lifecycle/OooOO0o;->OooO0O0()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    sget-object v4, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0O:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 74
    .line 75
    invoke-virtual {v2, v4}, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooO0Oo(Landroidx/lifecycle/OooO0oo$OooO0O0;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_0

    .line 80
    .line 81
    iget-object v0, v1, Landroidx/fragment/app/Fragment;->o0OoOo0:Landroidx/lifecycle/OooOO0o;

    .line 82
    .line 83
    invoke-virtual {v0, p1}, Landroidx/lifecycle/OooOO0o;->OooOOoo(Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    .line 84
    .line 85
    .line 86
    const/4 v0, 0x1

    .line 87
    goto :goto_0

    .line 88
    :cond_4
    return v0
.end method


# virtual methods
.method public final OooO0Oo(I)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public Oooooo()Landroidx/fragment/app/FragmentManager;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->OooOooO()Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final Oooooo0(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/ninja/engine/oo0O000O;->Oooo00O(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OoooooO()Lcom/ninja/engine/o0OOOO0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o0OOOO0O;->OooO0Oo(Lcom/ninja/engine/O0O000O;)Lcom/ninja/engine/o0OOOO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/io/FileDescriptor;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Ljava/io/PrintWriter;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # [Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/app/Activity;->dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p4}, Lcom/ninja/engine/oO00OoO0;->Oooo0oO([Ljava/lang/String;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p3, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "Local FragmentActivity "

    .line 15
    .line 16
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v0, " State:"

    .line 31
    .line 32
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, "  "

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p3, v0}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v1, "mCreated="

    .line 56
    .line 57
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-boolean v1, p0, Lcom/ninja/engine/oo0O0000;->OoooO00:Z

    .line 61
    .line 62
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    .line 63
    .line 64
    .line 65
    const-string v1, " mResumed="

    .line 66
    .line 67
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iget-boolean v1, p0, Lcom/ninja/engine/oo0O0000;->OoooO0:Z

    .line 71
    .line 72
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    .line 73
    .line 74
    .line 75
    const-string v1, " mStopped="

    .line 76
    .line 77
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-boolean v1, p0, Lcom/ninja/engine/oo0O0000;->OoooO0O:Z

    .line 81
    .line 82
    invoke-virtual {p3, v1}, Ljava/io/PrintWriter;->print(Z)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    if-eqz v1, :cond_1

    .line 90
    .line 91
    invoke-static {p0}, Lcom/ninja/engine/o0OOOO0O;->OooO0Oo(Lcom/ninja/engine/O0O000O;)Lcom/ninja/engine/o0OOOO0O;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1, v0, p2, p3, p4}, Lcom/ninja/engine/o0OOOO0O;->OooO0O0(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 99
    .line 100
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->OooOooO()Landroidx/fragment/app/FragmentManager;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/fragment/app/FragmentManager;->OooooOO(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public final synthetic o00O0O(Landroid/content/Intent;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oo0O000O;->Oooo000()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic o00Oo0(Landroid/content/Context;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oo0O000O;->OooO00o(Landroidx/fragment/app/Fragment;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public o00Ooo()V
    .locals 2

    .line 1
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oo0O0000;->Oooooo()Landroidx/fragment/app/FragmentManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0O0000;->o00o0O(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/OooO0oo$OooO0O0;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void
.end method

.method public o00oO0O(Lcom/ninja/engine/jr;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/jr;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/o000OOo0;->OoooO00(Landroid/app/Activity;Lcom/ninja/engine/jr;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o00oO0o(Lcom/ninja/engine/jr;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/jr;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/o000OOo0;->Oooo(Landroid/app/Activity;Lcom/ninja/engine/jr;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o00ooo(Landroidx/fragment/app/Fragment;)V
    .locals 0
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public o0OO00O()V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o000OOo0;->Oooo0OO(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o0OOO0o()V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o000OOo0;->OooOooo(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o0Oo0oo()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic o0OoOo0()Landroid/os/Bundle;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0O0000;->o00Ooo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo:Landroidx/lifecycle/OooOO0o;

    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_STOP:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroid/os/Bundle;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public o0ooOO0(Landroidx/fragment/app/Fragment;Landroid/content/Intent;I)V
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/content/Intent;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/ninja/engine/oo0O0000;->o0ooOOo(Landroidx/fragment/app/Fragment;Landroid/content/Intent;ILandroid/os/Bundle;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public o0ooOOo(Landroidx/fragment/app/Fragment;Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/content/Intent;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param
    .param p4    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p3, v0, :cond_0

    .line 3
    .line 4
    invoke-static {p0, p2, v0, p4}, Lcom/ninja/engine/o000OOo0;->OoooOO0(Landroid/app/Activity;Landroid/content/Intent;ILandroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1, p2, p3, p4}, Landroidx/fragment/app/Fragment;->o00O000(Landroid/content/Intent;ILandroid/os/Bundle;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public o0ooOoO(Landroidx/fragment/app/Fragment;Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V
    .locals 9
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/content/IntentSender;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param
    .param p4    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p8    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/IntentSender$SendIntentException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    move v3, p3

    .line 3
    if-ne v3, v0, :cond_0

    .line 4
    .line 5
    move-object v1, p0

    .line 6
    move-object v2, p2

    .line 7
    move v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move v5, p5

    .line 10
    move v6, p6

    .line 11
    move/from16 v7, p7

    .line 12
    .line 13
    move-object/from16 v8, p8

    .line 14
    .line 15
    invoke-static/range {v1 .. v8}, Lcom/ninja/engine/o000OOo0;->o000oOoO(Landroid/app/Activity;Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual/range {p1 .. p8}, Landroidx/fragment/app/Fragment;->o00O000o(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1
    .param p3    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->Oooo000()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Landroidx/activity/ComponentActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/oo0O0000;->Oooo:Landroidx/lifecycle/OooOO0o;

    .line 5
    .line 6
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_CREATE:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/ninja/engine/oo0O000O;->OooO0o()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/oo0O0000;->Oooooo0(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/app/Activity;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0
.end method

.method public onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, p2, p3}, Lcom/ninja/engine/oo0O0000;->Oooooo0(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->OooO0oo()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo:Landroidx/lifecycle/OooOO0o;

    .line 10
    .line 11
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_DESTROY:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onMenuItemSelected(ILandroid/view/MenuItem;)Z
    .locals 1
    .param p2    # Landroid/view/MenuItem;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/activity/ComponentActivity;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 v0, 0x6

    .line 10
    if-ne p1, v0, :cond_1

    .line 11
    .line 12
    iget-object p1, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo0O000O;->OooO0o0(Landroid/view/MenuItem;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/oo0O0000;->OoooO0:Z

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->OooOOO()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo:Landroidx/lifecycle/OooOO0o;

    .line 13
    .line 14
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_PAUSE:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onPostResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPostResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/oo0O0000;->oo000o()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1
    .param p2    # [Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->Oooo000()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Landroidx/activity/ComponentActivity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->Oooo000()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/ninja/engine/oo0O0000;->OoooO0:Z

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->OooOoO()Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->Oooo000()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/ninja/engine/oo0O0000;->OoooO0O:Z

    .line 11
    .line 12
    iget-boolean v0, p0, Lcom/ninja/engine/oo0O0000;->OoooO00:Z

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Lcom/ninja/engine/oo0O0000;->OoooO00:Z

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->OooO0OO()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->OooOoO()Z

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo:Landroidx/lifecycle/OooOO0o;

    .line 30
    .line 31
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_START:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->OooOOoo()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public onStateNotSaved()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->Oooo000()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/oo0O0000;->OoooO0O:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/oo0O0000;->o00Ooo()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->OooOo00()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo:Landroidx/lifecycle/OooOO0o;

    .line 16
    .line 17
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_STOP:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public oo000o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo:Landroidx/lifecycle/OooOO0o;

    .line 2
    .line 3
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_RESUME:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooOO0o;->OooOO0o(Landroidx/lifecycle/OooO0oo$OooO00o;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O000O;->OooOOo()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public oo0o0Oo()V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o000OOo0;->OoooOOO(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic ooOO(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oo0O0000;->Oooo0oo:Lcom/ninja/engine/oo0O000O;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oo0O000O;->Oooo000()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
