.class public abstract Lcom/ninja/engine/ZF;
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
.field public OooOOoo:I

.field public OooOo0:I

.field public OooOo00:I

.field public OooOo0O:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/ninja/engine/ZF;->OooOOoo:I

    .line 6
    .line 7
    iput v0, p0, Lcom/ninja/engine/ZF;->OooOo00:I

    .line 8
    .line 9
    iput v0, p0, Lcom/ninja/engine/ZF;->OooOo0:I

    .line 10
    .line 11
    iput v0, p0, Lcom/ninja/engine/ZF;->OooOo0O:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public OooOOO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Lcom/ninja/engine/mJ;)Lcom/ninja/engine/mJ;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Lcom/ninja/engine/mJ;",
            ")",
            "Lcom/ninja/engine/mJ;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOOO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Lcom/ninja/engine/mJ;)Lcom/ninja/engine/mJ;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;II[I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/View;",
            "II[I)V"
        }
    .end annotation

    .line 1
    invoke-super/range {p0 .. p6}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;II[I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    if-lez p5, :cond_0

    .line 6
    .line 7
    iget p2, p0, Lcom/ninja/engine/ZF;->OooOo00:I

    .line 8
    .line 9
    if-gez p2, :cond_0

    .line 10
    .line 11
    iput p1, p0, Lcom/ninja/engine/ZF;->OooOo00:I

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    :goto_0
    iput p1, p0, Lcom/ninja/engine/ZF;->OooOo0O:I

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    if-gez p5, :cond_1

    .line 18
    .line 19
    iget p2, p0, Lcom/ninja/engine/ZF;->OooOo00:I

    .line 20
    .line 21
    if-lez p2, :cond_1

    .line 22
    .line 23
    iput p1, p0, Lcom/ninja/engine/ZF;->OooOo00:I

    .line 24
    .line 25
    const/4 p1, -0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    :goto_1
    iget p1, p0, Lcom/ninja/engine/ZF;->OooOo00:I

    .line 28
    .line 29
    add-int/2addr p1, p5

    .line 30
    iput p1, p0, Lcom/ninja/engine/ZF;->OooOo00:I

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/ninja/engine/ZF;->Oooo()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public OooOo0O(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;FFZ)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/View;",
            "FFZ)Z"
        }
    .end annotation

    .line 1
    invoke-super/range {p0 .. p6}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOo0O(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;FFZ)Z

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    cmpl-float p1, p5, p1

    .line 6
    .line 7
    if-lez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, -0x1

    .line 12
    :goto_0
    iput p1, p0, Lcom/ninja/engine/ZF;->OooOo0O:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/ZF;->OoooO00()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public OooOo0o(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;FF)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/View;",
            "FF)Z"
        }
    .end annotation

    .line 1
    invoke-super/range {p0 .. p5}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOo0o(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;FF)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public OooOoO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;IIII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/View;",
            "IIII)V"
        }
    .end annotation

    .line 1
    invoke-super/range {p0 .. p7}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOoO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;IIII)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    if-lez p7, :cond_0

    .line 6
    .line 7
    iget p2, p0, Lcom/ninja/engine/ZF;->OooOOoo:I

    .line 8
    .line 9
    if-gez p2, :cond_0

    .line 10
    .line 11
    iput p1, p0, Lcom/ninja/engine/ZF;->OooOOoo:I

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    :goto_0
    iput p1, p0, Lcom/ninja/engine/ZF;->OooOo0:I

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    if-gez p7, :cond_1

    .line 18
    .line 19
    iget p2, p0, Lcom/ninja/engine/ZF;->OooOOoo:I

    .line 20
    .line 21
    if-lez p2, :cond_1

    .line 22
    .line 23
    iput p1, p0, Lcom/ninja/engine/ZF;->OooOOoo:I

    .line 24
    .line 25
    const/4 p1, -0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    :goto_1
    iget p1, p0, Lcom/ninja/engine/ZF;->OooOOoo:I

    .line 28
    .line 29
    add-int/2addr p1, p7

    .line 30
    iput p1, p0, Lcom/ninja/engine/ZF;->OooOOoo:I

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/ninja/engine/ZF;->OoooO0()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public OooOoo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/View;",
            "Landroid/view/View;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-super/range {p0 .. p5}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOoo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public abstract Oooo()V
.end method

.method public Oooo00O(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;)",
            "Landroid/os/Parcelable;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->Oooo00O(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Oooo00o(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;I)Z
    .locals 0
    .annotation build Landroid/annotation/TargetApi;
        value = 0x15
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/View;",
            "Landroid/view/View;",
            "I)Z"
        }
    .end annotation

    .line 1
    and-int/lit8 p1, p5, 0x2

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    return p1
.end method

.method public Oooo0O0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->Oooo0O0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Oooo0oO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ZF;->OooOo0:I

    .line 2
    .line 3
    return v0
.end method

.method public Oooo0oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ZF;->OooOo0O:I

    .line 2
    .line 3
    return v0
.end method

.method public abstract OoooO0()V
.end method

.method public abstract OoooO00()Z
.end method
