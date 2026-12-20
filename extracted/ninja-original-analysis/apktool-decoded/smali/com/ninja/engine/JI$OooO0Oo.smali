.class public Lcom/ninja/engine/JI$OooO0Oo;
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

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/JI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0Oo"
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

.field public final OooOo0:Landroid/content/Context;

.field public final OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

.field public OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

.field public final synthetic OooOoO0:Lcom/ninja/engine/JI;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/JI;Landroid/content/Context;Lcom/ninja/engine/o000O$OooO00o;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/o000O;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 9
    .line 10
    new-instance p1, Landroidx/appcompat/view/menu/OooO0o0;

    .line 11
    .line 12
    invoke-direct {p1, p2}, Landroidx/appcompat/view/menu/OooO0o0;-><init>(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    const/4 p2, 0x1

    .line 16
    invoke-virtual {p1, p2}, Landroidx/appcompat/view/menu/OooO0o0;->OoooOoo(I)Landroidx/appcompat/view/menu/OooO0o0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Landroidx/appcompat/view/menu/OooO0o0;->OoooOo0(Landroidx/appcompat/view/menu/OooO0o0$OooO00o;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public OooO()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarContextView;->getTitle()Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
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
    iget-object p1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p0, p2}, Lcom/ninja/engine/o000O$OooO00o;->OooO0OO(Lcom/ninja/engine/o000O;Landroid/view/MenuItem;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 0
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/JI$OooO0Oo;->OooOO0O()V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroidx/appcompat/widget/ActionBarContextView;->OooOOOO()Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public OooO0OO()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/JI;->OooOo0O:Lcom/ninja/engine/JI$OooO0Oo;

    .line 4
    .line 5
    if-eq v1, p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-boolean v1, v0, Lcom/ninja/engine/JI;->OooOooO:Z

    .line 9
    .line 10
    iget-boolean v0, v0, Lcom/ninja/engine/JI;->OooOooo:Z

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-static {v1, v0, v2}, Lcom/ninja/engine/JI;->o000000o(ZZZ)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 20
    .line 21
    iput-object p0, v0, Lcom/ninja/engine/JI;->OooOo0o:Lcom/ninja/engine/o000O;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 24
    .line 25
    iput-object v1, v0, Lcom/ninja/engine/JI;->OooOo:Lcom/ninja/engine/o000O$OooO00o;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 29
    .line 30
    invoke-interface {v0, p0}, Lcom/ninja/engine/o000O$OooO00o;->OooO0Oo(Lcom/ninja/engine/o000O;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Lcom/ninja/engine/JI;->o000000O(Z)V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 42
    .line 43
    iget-object v1, v1, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 44
    .line 45
    invoke-virtual {v1}, Landroidx/appcompat/widget/ActionBarContextView;->OooOOOo()V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 49
    .line 50
    iget-object v2, v1, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 51
    .line 52
    iget-boolean v1, v1, Lcom/ninja/engine/JI;->Oooo0O0:Z

    .line 53
    .line 54
    invoke-virtual {v2, v1}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setHideOnContentScrollEnabled(Z)V

    .line 55
    .line 56
    .line 57
    iget-object v1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 58
    .line 59
    iput-object v0, v1, Lcom/ninja/engine/JI;->OooOo0O:Lcom/ninja/engine/JI$OooO0Oo;

    .line 60
    .line 61
    return-void
.end method

.method public OooO0Oo()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo:Ljava/lang/ref/WeakReference;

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
    iget-object v1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/Pw;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public OooO0o0()Landroid/view/Menu;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarContextView;->getSubtitle()Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooOO0O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooOo0O:Lcom/ninja/engine/JI$OooO0Oo;

    .line 4
    .line 5
    if-eq v0, p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->o00Oo0()V

    .line 11
    .line 12
    .line 13
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

    .line 16
    .line 17
    invoke-interface {v0, p0, v1}, Lcom/ninja/engine/o000O$OooO00o;->OooO0O0(Lcom/ninja/engine/o000O;Landroid/view/Menu;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->o00O0O()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    iget-object v1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

    .line 28
    .line 29
    invoke-virtual {v1}, Landroidx/appcompat/view/menu/OooO0o0;->o00O0O()V

    .line 30
    .line 31
    .line 32
    throw v0
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarContextView;->OooOOoo()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooOOO(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setCustomView(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo:Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    return-void
.end method

.method public OooOOOO(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI$OooO0Oo;->OooOOOo(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public OooOOOo(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setSubtitle(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOOo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooO:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/JI$OooO0Oo;->OooOOoo(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public OooOOoo(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setTitle(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOo(Landroidx/appcompat/view/menu/OooOOO0;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0o0;->hasVisibleItems()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    return v1

    .line 15
    :cond_1
    new-instance v0, Landroidx/appcompat/view/menu/OooO;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/ninja/engine/JI;->OooOoOO()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-direct {v0, v2, p1}, Landroidx/appcompat/view/menu/OooO;-><init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO;->OooOO0o()V

    .line 27
    .line 28
    .line 29
    return v1
.end method

.method public OooOo0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->o00Oo0()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0o:Lcom/ninja/engine/o000O$OooO00o;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

    .line 9
    .line 10
    invoke-interface {v0, p0, v1}, Lcom/ninja/engine/o000O$OooO00o;->OooO00o(Lcom/ninja/engine/o000O;Landroid/view/Menu;)Z

    .line 11
    .line 12
    .line 13
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object v1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroidx/appcompat/view/menu/OooO0o0;->o00O0O()V

    .line 17
    .line 18
    .line 19
    return v0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    iget-object v1, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

    .line 22
    .line 23
    invoke-virtual {v1}, Landroidx/appcompat/view/menu/OooO0o0;->o00O0O()V

    .line 24
    .line 25
    .line 26
    throw v0
.end method

.method public OooOo00(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o000O;->OooOo00(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/JI$OooO0Oo;->OooOoO0:Lcom/ninja/engine/JI;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/ninja/engine/JI;->OooOOOO:Landroidx/appcompat/widget/ActionBarContextView;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setTitleOptional(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooOo0O(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOo0o(Landroidx/appcompat/view/menu/OooOOO0;)V
    .locals 0

    .line 1
    return-void
.end method
