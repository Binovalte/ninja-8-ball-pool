.class public Lcom/ninja/engine/Ru;
.super Lcom/ninja/engine/o000O;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooO0o0$OooO00o;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# instance fields
.field public OooOo:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public OooOo0:Landroid/content/Context;

.field public OooOo0O:Landroidx/appcompat/widget/ActionBarContextView;

.field public OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

.field public OooOoO:Z

.field public OooOoO0:Z

.field public OooOoOO:Landroidx/appcompat/view/menu/OooO0o0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/appcompat/widget/ActionBarContextView;Lcom/ninja/engine/o000O$OooO00o;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o000O;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Ru;->OooOo0:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Ru;->OooOo0O:Landroidx/appcompat/widget/ActionBarContextView;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/Ru;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 9
    .line 10
    new-instance p1, Landroidx/appcompat/view/menu/OooO0o0;

    .line 11
    .line 12
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-direct {p1, p2}, Landroidx/appcompat/view/menu/OooO0o0;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    const/4 p2, 0x1

    .line 20
    invoke-virtual {p1, p2}, Landroidx/appcompat/view/menu/OooO0o0;->OoooOoo(I)Landroidx/appcompat/view/menu/OooO0o0;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lcom/ninja/engine/Ru;->OooOoOO:Landroidx/appcompat/view/menu/OooO0o0;

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Landroidx/appcompat/view/menu/OooO0o0;->OoooOo0(Landroidx/appcompat/view/menu/OooO0o0$OooO00o;)V

    .line 27
    .line 28
    .line 29
    iput-boolean p4, p0, Lcom/ninja/engine/Ru;->OooOoO:Z

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public OooO()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOo0O:Landroidx/appcompat/widget/ActionBarContextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarContextView;->getTitle()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO00o(Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/MenuItem;)Z
    .locals 0
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/MenuItem;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/Ru;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 2
    .line 3
    invoke-interface {p1, p0, p2}, Lcom/ninja/engine/o000O$OooO00o;->OooO0OO(Lcom/ninja/engine/o000O;Landroid/view/MenuItem;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 0
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Ru;->OooOO0O()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/Ru;->OooOo0O:Landroidx/appcompat/widget/ActionBarContextView;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/appcompat/widget/ActionBarContextView;->OooOOOO()Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0OO()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Ru;->OooOoO0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/Ru;->OooOoO0:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/ninja/engine/o000O$OooO00o;->OooO0Oo(Lcom/ninja/engine/o000O;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public OooO0Oo()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOo:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/view/View;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return-object v0
.end method

.method public OooO0o()Landroid/view/MenuInflater;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/Pw;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Ru;->OooOo0O:Landroidx/appcompat/widget/ActionBarContextView;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Lcom/ninja/engine/Pw;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public OooO0o0()Landroid/view/Menu;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOoOO:Landroidx/appcompat/view/menu/OooO0o0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOo0O:Landroidx/appcompat/widget/ActionBarContextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarContextView;->getSubtitle()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOO0O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Ru;->OooOoOO:Landroidx/appcompat/view/menu/OooO0o0;

    .line 4
    .line 5
    invoke-interface {v0, p0, v1}, Lcom/ninja/engine/o000O$OooO00o;->OooO0O0(Lcom/ninja/engine/o000O;Landroid/view/Menu;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOo0O:Landroidx/appcompat/widget/ActionBarContextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarContextView;->OooOOoo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOOO(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOo0O:Landroidx/appcompat/widget/ActionBarContextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setCustomView(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/Ru;->OooOo:Ljava/lang/ref/WeakReference;

    .line 16
    .line 17
    return-void
.end method

.method public OooOOO0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Ru;->OooOoO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOO(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOo0:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Ru;->OooOOOo(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooOOOo(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOo0O:Landroidx/appcompat/widget/ActionBarContextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setSubtitle(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOOo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOo0:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Ru;->OooOOoo(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooOOoo(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOo0O:Landroidx/appcompat/widget/ActionBarContextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setTitle(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOo0(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOo00(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o000O;->OooOo00(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Ru;->OooOo0O:Landroidx/appcompat/widget/ActionBarContextView;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setTitleOptional(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooOo0O(Landroidx/appcompat/view/menu/OooOOO0;)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOo0o(Landroidx/appcompat/view/menu/OooOOO0;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0o0;->hasVisibleItems()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    new-instance v0, Landroidx/appcompat/view/menu/OooO;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/Ru;->OooOo0O:Landroidx/appcompat/widget/ActionBarContextView;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-direct {v0, v2, p1}, Landroidx/appcompat/view/menu/OooO;-><init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO;->OooOO0o()V

    .line 21
    .line 22
    .line 23
    return v1
.end method
