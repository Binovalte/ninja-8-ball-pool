.class public Lcom/ninja/engine/oo0O0000$OooO00o;
.super Lcom/ninja/engine/oo0O000o;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Mb;
.implements Lcom/ninja/engine/dc;
.implements Lcom/ninja/engine/Sb;
.implements Lcom/ninja/engine/Vb;
.implements Lcom/ninja/engine/GG;
.implements Lcom/ninja/engine/Jb;
.implements Lcom/ninja/engine/o000o00o;
.implements Lcom/ninja/engine/jo;
.implements Lcom/ninja/engine/oo0O0;
.implements Lcom/ninja/engine/Y5;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oo0O0000;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/oo0O000o<",
        "Lcom/ninja/engine/oo0O0000;",
        ">;",
        "Lcom/ninja/engine/Mb;",
        "Lcom/ninja/engine/dc;",
        "Lcom/ninja/engine/Sb;",
        "Lcom/ninja/engine/Vb;",
        "Lcom/ninja/engine/GG;",
        "Lcom/ninja/engine/Jb;",
        "Lcom/ninja/engine/o000o00o;",
        "Lcom/ninja/engine/jo;",
        "Lcom/ninja/engine/oo0O0;",
        "Lcom/ninja/engine/Y5;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo:Lcom/ninja/engine/oo0O0000;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0O0000;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/ninja/engine/oo0O000o;-><init>(Lcom/ninja/engine/oo0O0000;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO(I)Landroid/view/View;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO00o()Landroidx/lifecycle/OooO0oo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O0000;->Oooo:Landroidx/lifecycle/OooOO0o;

    .line 4
    .line 5
    return-object v0
.end method

.method public OooO0O0(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->OooO0O0(Lcom/ninja/engine/oOo00oO0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/j6;Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO0O0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/j6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/activity/ComponentActivity;->OooO0OO(Lcom/ninja/engine/j6;Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0Oo(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V
    .locals 0
    .param p1    # Landroidx/fragment/app/FragmentManager;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo0O0000;->o00ooo(Landroidx/fragment/app/Fragment;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o0()Landroidx/activity/OnBackPressedDispatcher;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->OooO0o0()Landroidx/activity/OnBackPressedDispatcher;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0oO(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Lcom/ninja/engine/I7;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->OooO0oO(Lcom/ninja/engine/oOo00oO0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oo(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Lcom/ninja/engine/I7;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->OooO0oo(Lcom/ninja/engine/oOo00oO0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Landroid/content/res/Configuration;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->OooOO0(Lcom/ninja/engine/oOo00oO0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return v0
.end method

.method public OooOOOO(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 1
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
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/ninja/engine/oo0O0000;->dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic OooOOOo()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0O0000$OooO00o;->Oooo0o0()Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public OooOOo()Landroid/view/LayoutInflater;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public OooOOo0()Landroidx/activity/result/ActivityResultRegistry;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->OooOOo0()Landroidx/activity/result/ActivityResultRegistry;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOoo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    .line 16
    .line 17
    :goto_0
    return v0
.end method

.method public OooOo()Landroidx/savedstate/OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->OooOo()Landroidx/savedstate/OooO00o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOo0(Lcom/ninja/engine/j6;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/j6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->OooOo0(Lcom/ninja/engine/j6;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOo00()Lcom/ninja/engine/FG;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->OooOo00()Lcom/ninja/engine/FG;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOo0O(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Lcom/ninja/engine/bg;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->OooOo0O(Lcom/ninja/engine/oOo00oO0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOo0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public OooOoO0(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->OooOoO0(Lcom/ninja/engine/oOo00oO0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOoOO(Landroidx/fragment/app/Fragment;)Z
    .locals 0
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    return p1
.end method

.method public OooOoo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOoo0(Ljava/lang/String;)Z
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/o000OOo0;->OoooO(Landroid/app/Activity;Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooOooO(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Landroid/content/res/Configuration;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->OooOooO(Lcom/ninja/engine/oOo00oO0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOooo(Lcom/ninja/engine/j6;Lcom/ninja/engine/O0O000O;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/j6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/activity/ComponentActivity;->OooOooo(Lcom/ninja/engine/j6;Lcom/ninja/engine/O0O000O;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo000(Lcom/ninja/engine/j6;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/j6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->Oooo000(Lcom/ninja/engine/j6;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo00o(Lcom/ninja/engine/oOo00oO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00oO0<",
            "Lcom/ninja/engine/bg;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/activity/ComponentActivity;->Oooo00o(Lcom/ninja/engine/oOo00oO0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo0OO()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOoo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Oooo0o0()Lcom/ninja/engine/oo0O0000;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0000$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0000;

    .line 2
    .line 3
    return-object v0
.end method
