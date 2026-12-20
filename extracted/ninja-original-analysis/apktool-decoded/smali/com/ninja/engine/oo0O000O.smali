.class public Lcom/ninja/engine/oo0O000O;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oo0O000o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0O000o<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0O000o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0O000o<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 5
    .line 6
    return-void
.end method

.method public static OooO0O0(Lcom/ninja/engine/oo0O000o;)Lcom/ninja/engine/oo0O000O;
    .locals 2
    .param p0    # Lcom/ninja/engine/oo0O000o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0O000o<",
            "*>;)",
            "Lcom/ninja/engine/oo0O000O;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0O000O;

    .line 2
    .line 3
    const-string v1, "callbacks == null"

    .line 4
    .line 5
    invoke-static {p0, v1}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/ninja/engine/oo0O000o;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lcom/ninja/engine/oo0O000O;-><init>(Lcom/ninja/engine/oo0O000o;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public OooO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->Oooo0o()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooO00o(Landroidx/fragment/app/Fragment;)V
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v1, v0, v0, p1}, Landroidx/fragment/app/FragmentManager;->OooOOoo(Lcom/ninja/engine/oo0O000o;Lcom/ninja/engine/oo0O000;Landroidx/fragment/app/Fragment;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooO0OO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->Oooo000()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooO0Oo(Landroid/content/res/Configuration;)V
    .locals 2
    .param p1    # Landroid/content/res/Configuration;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/FragmentManager;->Oooo00o(Landroid/content/res/Configuration;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->Oooo0O0()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooO0o0(Landroid/view/MenuItem;)Z
    .locals 1
    .param p1    # Landroid/view/MenuItem;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/fragment/app/FragmentManager;->Oooo0(Landroid/view/MenuItem;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public OooO0oO(Landroid/view/Menu;Landroid/view/MenuInflater;)Z
    .locals 1
    .param p1    # Landroid/view/Menu;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/MenuInflater;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/fragment/app/FragmentManager;->Oooo0OO(Landroid/view/Menu;Landroid/view/MenuInflater;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public OooO0oo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->Oooo0o0()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOO0()V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Landroidx/fragment/app/FragmentManager;->Oooo0oO(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooOO0O(Z)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/FragmentManager;->Oooo0oo(ZZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooOO0o(Landroid/view/MenuItem;)Z
    .locals 1
    .param p1    # Landroid/view/MenuItem;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/fragment/app/FragmentManager;->OoooO0(Landroid/view/MenuItem;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public OooOOO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->OoooOO0()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOOO0(Landroid/view/Menu;)V
    .locals 1
    .param p1    # Landroid/view/Menu;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/fragment/app/FragmentManager;->OoooO0O(Landroid/view/Menu;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOOOO(Z)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/FragmentManager;->o000oOoO(ZZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooOOOo(Landroid/view/Menu;)Z
    .locals 1
    .param p1    # Landroid/view/Menu;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/fragment/app/FragmentManager;->OoooOOO(Landroid/view/Menu;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public OooOOo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->OoooOo0()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOOo0()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public OooOOoo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->OoooOoO()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOo(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public OooOo0()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public OooOo00()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->Ooooo00()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOo0O()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public OooOo0o()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public OooOoO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Landroidx/fragment/app/FragmentManager;->Ooooooo(Z)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public OooOoO0(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 0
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
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public OooOoOO(Ljava/lang/String;)Landroidx/fragment/app/Fragment;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/fragment/app/FragmentManager;->o00oO0O(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public OooOoo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->o0Oo0oo()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooOoo0(Ljava/util/List;)Ljava/util/List;
    .locals 0
    .param p1    # Ljava/util/List;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->o0OO00O()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public OooOooO()Landroidx/fragment/app/FragmentManager;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    return-object v0
.end method

.method public OooOooo()Lcom/ninja/engine/o0OOOO0O;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Loaders are managed separately from FragmentController, use LoaderManager.getInstance() to obtain a LoaderManager."

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public Oooo()Landroid/os/Parcelable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->o000OoOo()Landroid/os/Parcelable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public Oooo0(Landroid/os/Parcelable;Lcom/ninja/engine/oo0O00oO;)V
    .locals 1
    .param p1    # Landroid/os/Parcelable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0O00oO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/fragment/app/FragmentManager;->o000OOo0(Landroid/os/Parcelable;Lcom/ninja/engine/oo0O00oO;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Oooo000()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->o000()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Oooo00O(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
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
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->o00000Oo()Landroid/view/LayoutInflater$Factory2;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1, p2, p3, p4}, Landroid/view/LayoutInflater$Factory2;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public Oooo00o()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public Oooo0O0(Landroid/os/Parcelable;Ljava/util/List;)V
    .locals 3
    .param p1    # Landroid/os/Parcelable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Parcelable;",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    new-instance v1, Lcom/ninja/engine/oo0O00oO;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p2, v2, v2}, Lcom/ninja/engine/oo0O00oO;-><init>(Ljava/util/Collection;Ljava/util/Map;Ljava/util/Map;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/FragmentManager;->o000OOo0(Landroid/os/Parcelable;Lcom/ninja/engine/oo0O00oO;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public Oooo0OO(Lcom/ninja/engine/gt;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/gt;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/gt<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/o0OOOO0O;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public Oooo0o()Lcom/ninja/engine/gt;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/gt<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/o0OOOO0O;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public Oooo0o0(Landroid/os/Parcelable;)V
    .locals 2
    .param p1    # Landroid/os/Parcelable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/GG;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroidx/fragment/app/FragmentManager;->o000Oo0O(Landroid/os/Parcelable;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string v0, "Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you\'re still using retainNestedNonConfig()."

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public Oooo0oO()Lcom/ninja/engine/oo0O00oO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->o000Oo()Lcom/ninja/engine/oo0O00oO;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public Oooo0oo()Ljava/util/List;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O000O;->OooO00o:Lcom/ninja/engine/oo0O000o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0O000o;->OooOo0o:Landroidx/fragment/app/FragmentManager;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->o000Oo()Lcom/ninja/engine/oo0O00oO;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O00oO;->OooO0O0()Ljava/util/Collection;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    new-instance v1, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oo0O00oO;->OooO0O0()Ljava/util/Collection;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v1, 0x0

    .line 28
    :goto_0
    return-object v1
.end method
