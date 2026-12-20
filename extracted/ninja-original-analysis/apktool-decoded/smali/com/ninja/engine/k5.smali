.class public Lcom/ninja/engine/k5;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(I)Lcom/ninja/engine/oO0OoO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/ninja/engine/k5;->OooO0O0()Lcom/ninja/engine/oO0OoO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance p0, Lcom/ninja/engine/oO0oO0O0;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/ninja/engine/oO0oO0O0;-><init>()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    new-instance p0, Lcom/ninja/engine/zn;

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/ninja/engine/zn;-><init>()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public static OooO0O0()Lcom/ninja/engine/oO0OoO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/zn;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/zn;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooO0OO()Lcom/ninja/engine/oOOoOoO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOOoOoO0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOOoOoO0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooO0Oo(Landroid/view/View;F)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/ninja/engine/j5;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/ninja/engine/j5;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j5;->o00Ooo(F)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public static OooO0o(Landroid/view/View;Lcom/ninja/engine/j5;)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/j5;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/j5;->Ooooo0o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/ninja/engine/qH;->OooOOOo(Landroid/view/View;)F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    invoke-virtual {p1, p0}, Lcom/ninja/engine/j5;->o00oO0O(F)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public static OooO0o0(Landroid/view/View;)V
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/ninja/engine/j5;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/ninja/engine/j5;

    .line 10
    .line 11
    invoke-static {p0, v0}, Lcom/ninja/engine/k5;->OooO0o(Landroid/view/View;Lcom/ninja/engine/j5;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
