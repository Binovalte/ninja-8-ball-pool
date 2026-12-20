.class public Lcom/ninja/engine/HG;
.super Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Landroid/view/View;",
        ">",
        "Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public OooOOoo:Lcom/ninja/engine/IG;

.field public OooOo0:I

.field public OooOo00:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/HG;->OooOo00:I

    iput v0, p0, Lcom/ninja/engine/HG;->OooOo0:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    iput p1, p0, Lcom/ninja/engine/HG;->OooOo00:I

    iput p1, p0, Lcom/ninja/engine/HG;->OooOo0:I

    return-void
.end method


# virtual methods
.method public OooOo00(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z
    .locals 0
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;I)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/HG;->OoooO0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    new-instance p1, Lcom/ninja/engine/IG;

    .line 9
    .line 10
    invoke-direct {p1, p2}, Lcom/ninja/engine/IG;-><init>(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 14
    .line 15
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/ninja/engine/IG;->OooO0oo()V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/ninja/engine/IG;->OooO00o()V

    .line 23
    .line 24
    .line 25
    iget p1, p0, Lcom/ninja/engine/HG;->OooOo00:I

    .line 26
    .line 27
    const/4 p2, 0x0

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    iget-object p3, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 31
    .line 32
    invoke-virtual {p3, p1}, Lcom/ninja/engine/IG;->OooOO0O(I)Z

    .line 33
    .line 34
    .line 35
    iput p2, p0, Lcom/ninja/engine/HG;->OooOo00:I

    .line 36
    .line 37
    :cond_1
    iget p1, p0, Lcom/ninja/engine/HG;->OooOo0:I

    .line 38
    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    iget-object p3, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 42
    .line 43
    invoke-virtual {p3, p1}, Lcom/ninja/engine/IG;->OooOO0(I)Z

    .line 44
    .line 45
    .line 46
    iput p2, p0, Lcom/ninja/engine/HG;->OooOo0:I

    .line 47
    .line 48
    :cond_2
    const/4 p1, 0x1

    .line 49
    return p1
.end method

.method public Oooo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/IG;->OooO0o()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public Oooo0oO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/IG;->OooO0Oo()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public Oooo0oo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/IG;->OooO0o0()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public OoooO(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/IG;->OooOO0(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    iput p1, p0, Lcom/ninja/engine/HG;->OooOo0:I

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method public OoooO0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)V
    .locals 0
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;I)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p2, p3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->Oooo0oO(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OoooO00()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/IG;->OooO0oO()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public OoooO0O(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/IG;->OooO(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OoooOO0(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/IG;->OooOO0O(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    iput p1, p0, Lcom/ninja/engine/HG;->OooOo00:I

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method public o000oOoO(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/HG;->OooOOoo:Lcom/ninja/engine/IG;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/IG;->OooOO0o(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
