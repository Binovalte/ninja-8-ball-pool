.class public Lcom/ninja/engine/nA;
.super Lcom/ninja/engine/o000OO0O;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/nA$OooO0o0;,
        Lcom/ninja/engine/nA$OooO0OO;,
        Lcom/ninja/engine/nA$OooO0Oo;
    }
.end annotation


# instance fields
.field public final OooO:Lcom/ninja/engine/oOO000;

.field public final OooOO0:Landroid/view/Window$Callback;

.field public final OooOO0O:Lcom/ninja/engine/o00OoOO0$OooO;

.field public OooOO0o:Z

.field public OooOOO:Z

.field public OooOOO0:Z

.field public OooOOOO:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/o000OO0O$OooO0Oo;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOOOo:Ljava/lang/Runnable;

.field public final OooOOo0:Landroidx/appcompat/widget/Toolbar$OooO0oo;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/Toolbar;Ljava/lang/CharSequence;Landroid/view/Window$Callback;)V
    .locals 3
    .param p1    # Landroidx/appcompat/widget/Toolbar;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/view/Window$Callback;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o000OO0O;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/nA;->OooOOOO:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/nA$OooO00o;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/ninja/engine/nA$OooO00o;-><init>(Lcom/ninja/engine/nA;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/nA;->OooOOOo:Ljava/lang/Runnable;

    .line 17
    .line 18
    new-instance v0, Lcom/ninja/engine/nA$OooO0O0;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/ninja/engine/nA$OooO0O0;-><init>(Lcom/ninja/engine/nA;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/ninja/engine/nA;->OooOOo0:Landroidx/appcompat/widget/Toolbar$OooO0oo;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    new-instance v1, Landroidx/appcompat/widget/OooO0oO;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-direct {v1, p1, v2}, Landroidx/appcompat/widget/OooO0oO;-><init>(Landroidx/appcompat/widget/Toolbar;Z)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 35
    .line 36
    invoke-static {p3}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Landroid/view/Window$Callback;

    .line 41
    .line 42
    iput-object v2, p0, Lcom/ninja/engine/nA;->OooOO0:Landroid/view/Window$Callback;

    .line 43
    .line 44
    invoke-interface {v1, p3}, Lcom/ninja/engine/oOO000;->setWindowCallback(Landroid/view/Window$Callback;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/Toolbar;->setOnMenuItemClickListener(Landroidx/appcompat/widget/Toolbar$OooO0oo;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v1, p2}, Lcom/ninja/engine/oOO000;->setWindowTitle(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    new-instance p1, Lcom/ninja/engine/nA$OooO0o0;

    .line 54
    .line 55
    invoke-direct {p1, p0}, Lcom/ninja/engine/nA$OooO0o0;-><init>(Lcom/ninja/engine/nA;)V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, Lcom/ninja/engine/nA;->OooOO0O:Lcom/ninja/engine/o00OoOO0$OooO;

    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/o000OO0O$OooO0o;I)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p2, "Tabs are not supported in toolbar action bars"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public OooO0oO(Lcom/ninja/engine/o000OO0O$OooO0Oo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooOOOO:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oo(Lcom/ninja/engine/o000OO0O$OooO0o;)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Tabs are not supported in toolbar action bars"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public OooOO0(Lcom/ninja/engine/o000OO0O$OooO0o;IZ)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p2, "Tabs are not supported in toolbar action bars"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public OooOO0O(Lcom/ninja/engine/o000OO0O$OooO0o;Z)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p2, "Tabs are not supported in toolbar action bars"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOO0o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOOO(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/nA;->OooOOO:Z

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/ninja/engine/nA;->OooOOO:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooOOOO:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-ge v1, v0, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/nA;->OooOOOO:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/ninja/engine/o000OO0O$OooO0Oo;

    .line 24
    .line 25
    invoke-interface {v2, p1}, Lcom/ninja/engine/o000OO0O$OooO0Oo;->OooO00o(Z)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-void
.end method

.method public OooOOO0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOOoo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->collapseActionView()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public OooOOOO()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOOOo()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOOo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0oO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOOo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooO00o()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOOo0()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0()Landroid/view/ViewGroup;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/ninja/engine/jG;->OoooO(Landroid/view/View;)F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOo()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0o()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOo0()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OooOo00()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OooOo0O()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public OooOo0o()Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Tabs are not supported in toolbar action bars"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public OooOoO()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OooOoO0(I)Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Tabs are not supported in toolbar action bars"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public OooOoOO()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooO()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOoo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/ninja/engine/oOO000;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOoo0()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->getTitle()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOooO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0()Landroid/view/ViewGroup;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/nA;->OooOOOo:Ljava/lang/Runnable;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 13
    .line 14
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0()Landroid/view/ViewGroup;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/ninja/engine/nA;->OooOOOo:Ljava/lang/Runnable;

    .line 19
    .line 20
    invoke-static {v0, v1}, Lcom/ninja/engine/jG;->o000O00O(Landroid/view/View;Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    return v0
.end method

.method public Oooo(Lcom/ninja/engine/o000OO0O$OooO0o;)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Tabs are not supported in toolbar action bars"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public Oooo0(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o000OO0O;->Oooo0(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Oooo000()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooO0OO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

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

.method public Oooo00O()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o000OO0O;->Oooo00O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public Oooo00o()Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Tabs are not supported in toolbar action bars"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public Oooo0O0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0()Landroid/view/ViewGroup;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/nA;->OooOOOo:Ljava/lang/Runnable;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public Oooo0OO(ILandroid/view/KeyEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/nA;->o000000O()Landroid/view/Menu;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getDeviceId()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v2, -0x1

    .line 16
    :goto_0
    invoke-static {v2}, Landroid/view/KeyCharacterMap;->load(I)Landroid/view/KeyCharacterMap;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Landroid/view/KeyCharacterMap;->getKeyboardType()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x1

    .line 25
    if-eq v2, v3, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 v3, 0x0

    .line 29
    :goto_1
    invoke-interface {v0, v3}, Landroid/view/Menu;->setQwertyMode(Z)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v0, p1, p2, v1}, Landroid/view/Menu;->performShortcut(ILandroid/view/KeyEvent;I)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    return p1

    .line 37
    :cond_2
    return v1
.end method

.method public Oooo0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOOO0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Oooo0o0(Landroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/ninja/engine/nA;->Oooo0o()Z

    .line 9
    .line 10
    .line 11
    :cond_0
    return v0
.end method

.method public Oooo0oO()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Tabs are not supported in toolbar action bars"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public Oooo0oo(Lcom/ninja/engine/o000OO0O$OooO0Oo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooOOOO:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OoooO(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OooO0O0(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OoooO0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0()Landroid/view/ViewGroup;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/ViewGroup;->hasFocus()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return v0
.end method

.method public OoooO00(I)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Tabs are not supported in toolbar action bars"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public OoooO0O(Lcom/ninja/engine/o000OO0O$OooO0o;)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Tabs are not supported in toolbar action bars"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public OoooOO0(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooO()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 12
    .line 13
    invoke-interface {v1}, Lcom/ninja/engine/oOO000;->Oooo0()Landroid/view/ViewGroup;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, p1, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, Lcom/ninja/engine/nA;->o000oOoO(Landroid/view/View;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public OoooOOO(Landroid/view/View;Lcom/ninja/engine/o000OO0O$OooO0O0;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 7
    .line 8
    invoke-interface {p2, p1}, Lcom/ninja/engine/oOO000;->OoooO00(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OoooOOo(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public OoooOo0(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x4

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/nA;->OoooOoo(II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OoooOoO(I)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/nA;->OoooOoo(II)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public OoooOoo(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0oO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 8
    .line 9
    and-int/2addr p1, p2

    .line 10
    not-int p2, p2

    .line 11
    and-int/2addr p2, v0

    .line 12
    or-int/2addr p1, p2

    .line 13
    invoke-interface {v1, p1}, Lcom/ninja/engine/oOO000;->OooOo0(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public Ooooo00(Z)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/16 p1, 0x10

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/nA;->OoooOoo(II)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public Ooooo0o(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x2

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/nA;->OoooOoo(II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooooO0(Z)V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/16 p1, 0x8

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/nA;->OoooOoo(II)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OooooOO(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/nA;->OoooOoo(II)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public OooooOo(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->Oooo0()Landroid/view/ViewGroup;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, Lcom/ninja/engine/jG;->o000o00O(Landroid/view/View;F)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OoooooO(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->Oooo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Ooooooo(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OooOo0O(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o000000O()Landroid/view/Menu;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/nA;->OooOOO0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/nA$OooO0OO;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/ninja/engine/nA$OooO0OO;-><init>(Lcom/ninja/engine/nA;)V

    .line 10
    .line 11
    .line 12
    new-instance v2, Lcom/ninja/engine/nA$OooO0Oo;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lcom/ninja/engine/nA$OooO0Oo;-><init>(Lcom/ninja/engine/nA;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1, v2}, Lcom/ninja/engine/oOO000;->Oooo00o(Landroidx/appcompat/view/menu/OooOO0$OooO00o;Landroidx/appcompat/view/menu/OooO0o0$OooO00o;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Lcom/ninja/engine/nA;->OooOOO0:Z

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 24
    .line 25
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOoOO()Landroid/view/Menu;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public o000000o()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/nA;->o000000O()Landroid/view/Menu;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroidx/appcompat/view/menu/OooO0o0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    move-object v1, v0

    .line 11
    check-cast v1, Landroidx/appcompat/view/menu/OooO0o0;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v1, v2

    .line 15
    :goto_0
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Landroidx/appcompat/view/menu/OooO0o0;->o00Oo0()V

    .line 18
    .line 19
    .line 20
    :cond_1
    :try_start_0
    invoke-interface {v0}, Landroid/view/Menu;->clear()V

    .line 21
    .line 22
    .line 23
    iget-object v3, p0, Lcom/ninja/engine/nA;->OooOO0:Landroid/view/Window$Callback;

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-interface {v3, v4, v0}, Landroid/view/Window$Callback;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_2

    .line 31
    .line 32
    iget-object v3, p0, Lcom/ninja/engine/nA;->OooOO0:Landroid/view/Window$Callback;

    .line 33
    .line 34
    invoke-interface {v3, v4, v2, v0}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_3

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    :goto_1
    invoke-interface {v0}, Landroid/view/Menu;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    :cond_3
    if-eqz v1, :cond_4

    .line 47
    .line 48
    invoke-virtual {v1}, Landroidx/appcompat/view/menu/OooO0o0;->o00O0O()V

    .line 49
    .line 50
    .line 51
    :cond_4
    return-void

    .line 52
    :goto_2
    if-eqz v1, :cond_5

    .line 53
    .line 54
    invoke-virtual {v1}, Landroidx/appcompat/view/menu/OooO0o0;->o00O0O()V

    .line 55
    .line 56
    .line 57
    :cond_5
    throw v0
.end method

.method public o000OOo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Lcom/ninja/engine/oOO000;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public o000oOoO(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/o000OO0O$OooO0O0;

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-direct {v0, v1, v1}, Lcom/ninja/engine/o000OO0O$OooO0O0;-><init>(II)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/nA;->OoooOOO(Landroid/view/View;Lcom/ninja/engine/o000OO0O$OooO0O0;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public o00O0O(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public o00Oo0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->setIcon(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o00Ooo(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o00o0O(Landroid/widget/SpinnerAdapter;Lcom/ninja/engine/o000OO0O$OooO0o0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/V8;

    .line 4
    .line 5
    invoke-direct {v1, p2}, Lcom/ninja/engine/V8;-><init>(Lcom/ninja/engine/o000OO0O$OooO0o0;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, p1, v1}, Lcom/ninja/engine/oOO000;->Oooo0OO(Landroid/widget/SpinnerAdapter;Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public o00oO0O(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooOoo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OooOoO(I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "setSelectedNavigationIndex not valid for current navigation mode"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1
.end method

.method public o00oO0o(I)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p1, v0, :cond_0

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->Oooo000(I)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string v0, "Tabs not supported in this configuration"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public o00ooo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->setLogo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0O0O00(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->setWindowTitle(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0OO00O(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooO()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->setTitle(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public o0OOO0o(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooO()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OooOo0o(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public o0Oo0oo(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OooOo0o(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0OoOo0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->Oooo00O(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0ooOO0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public o0ooOOo(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public o0ooOoO(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public oo000o(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OooOOo(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public oo0o0Oo(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->setTitle(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public ooOO(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oOO000;->OoooOO0(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
