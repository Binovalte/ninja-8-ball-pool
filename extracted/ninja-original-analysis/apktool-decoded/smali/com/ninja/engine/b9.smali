.class public Lcom/ninja/engine/b9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooOO0;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/b9$OooO00o;
    }
.end annotation


# instance fields
.field public OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

.field public OooOo0:Z

.field public OooOo00:Lcom/ninja/engine/a9;

.field public OooOo0O:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/b9;->OooOo0:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public OooO(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p2, p0, Lcom/ninja/engine/b9;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/b9;->OooOo00:Lcom/ninja/engine/a9;

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Lcom/ninja/engine/a9;->OooO0o0(Landroidx/appcompat/view/menu/OooO0o0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooO00o(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/b9;->OooOo0O:I

    .line 2
    .line 3
    return-void
.end method

.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 0
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/a9;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/a9;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/b9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    return-void
.end method

.method public OooO0Oo(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/b9;->OooOo0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/b9;->OooOo00:Lcom/ninja/engine/a9;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/ninja/engine/a9;->OooO0OO()V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/b9;->OooOo00:Lcom/ninja/engine/a9;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/ninja/engine/a9;->OooOOoo()V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public OooO0o(Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/view/menu/OooO0oo;)Z
    .locals 0
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroidx/appcompat/view/menu/OooO0oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OooO0oO(Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/view/menu/OooO0oo;)Z
    .locals 0
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroidx/appcompat/view/menu/OooO0oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooO0oo(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V
    .locals 0
    .param p1    # Landroidx/appcompat/view/menu/OooOO0$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOO0(Landroid/os/Parcelable;)V
    .locals 2
    .param p1    # Landroid/os/Parcelable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/b9$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/b9;->OooOo00:Lcom/ninja/engine/a9;

    .line 6
    .line 7
    check-cast p1, Lcom/ninja/engine/b9$OooO00o;

    .line 8
    .line 9
    iget v1, p1, Lcom/ninja/engine/b9$OooO00o;->OooOOoo:I

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/ninja/engine/a9;->OooOOo(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/b9;->OooOo00:Lcom/ninja/engine/a9;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object p1, p1, Lcom/ninja/engine/b9$OooO00o;->OooOo00:Lcom/ninja/engine/wd;

    .line 21
    .line 22
    invoke-static {v0, p1}, Lcom/ninja/engine/o0O0oOoO;->OooO0oO(Landroid/content/Context;Lcom/ninja/engine/wd;)Landroid/util/SparseArray;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p0, Lcom/ninja/engine/b9;->OooOo00:Lcom/ninja/engine/a9;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->OooOOOo(Landroid/util/SparseArray;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public OooOO0O(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/b9;->OooOo0:Z

    .line 2
    .line 3
    return-void
.end method

.method public OooOO0o(Landroidx/appcompat/view/menu/OooOOO0;)Z
    .locals 0
    .param p1    # Landroidx/appcompat/view/menu/OooOOO0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooOOO()Landroid/os/Parcelable;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/b9$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/b9$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/b9;->OooOo00:Lcom/ninja/engine/a9;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/ninja/engine/a9;->getSelectedItemId()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iput v1, v0, Lcom/ninja/engine/b9$OooO00o;->OooOOoo:I

    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/b9;->OooOo00:Lcom/ninja/engine/a9;

    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/ninja/engine/a9;->getBadgeDrawables()Landroid/util/SparseArray;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Lcom/ninja/engine/o0O0oOoO;->OooO0oo(Landroid/util/SparseArray;)Lcom/ninja/engine/wd;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, v0, Lcom/ninja/engine/b9$OooO00o;->OooOo00:Lcom/ninja/engine/wd;

    .line 25
    .line 26
    return-object v0
.end method

.method public OooOOO0(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/OooOO0O;
    .locals 0
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/b9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    return-object p1
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/b9;->OooOo0O:I

    .line 2
    .line 3
    return v0
.end method
