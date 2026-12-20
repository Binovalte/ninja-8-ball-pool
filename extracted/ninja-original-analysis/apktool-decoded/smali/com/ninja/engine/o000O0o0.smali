.class public Lcom/ninja/engine/o000O0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOOOoo0O$OooO0o0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o000O0o0$OooO0o0;,
        Lcom/ninja/engine/o000O0o0$OooO0O0;,
        Lcom/ninja/engine/o000O0o0$OooO0OO;,
        Lcom/ninja/engine/o000O0o0$OooO0Oo;
    }
.end annotation


# instance fields
.field public final OooO:I

.field public final OooO00o:Lcom/ninja/engine/o000O0o0$OooO0O0;

.field public final OooO0O0:Lcom/ninja/engine/oOOOoo0O;

.field public OooO0OO:Lcom/ninja/engine/oOOOoOoO;

.field public OooO0Oo:Z

.field public OooO0o:Z

.field public OooO0o0:Landroid/graphics/drawable/Drawable;

.field public OooO0oO:Z

.field public final OooO0oo:I

.field public OooOO0:Landroid/view/View$OnClickListener;

.field public OooOO0O:Z


# direct methods
.method public constructor <init>(Landroid/app/Activity;Landroidx/appcompat/widget/Toolbar;Lcom/ninja/engine/oOOOoo0O;Lcom/ninja/engine/oOOOoOoO;II)V
    .locals 1
    .param p5    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .param p6    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0Oo:Z

    iput-boolean v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0o:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ninja/engine/o000O0o0;->OooOO0O:Z

    if-eqz p2, :cond_0

    new-instance p1, Lcom/ninja/engine/o000O0o0$OooO0o0;

    invoke-direct {p1, p2}, Lcom/ninja/engine/o000O0o0$OooO0o0;-><init>(Landroidx/appcompat/widget/Toolbar;)V

    iput-object p1, p0, Lcom/ninja/engine/o000O0o0;->OooO00o:Lcom/ninja/engine/o000O0o0$OooO0O0;

    new-instance p1, Lcom/ninja/engine/o000O0o0$OooO00o;

    invoke-direct {p1, p0}, Lcom/ninja/engine/o000O0o0$OooO00o;-><init>(Lcom/ninja/engine/o000O0o0;)V

    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/Toolbar;->setNavigationOnClickListener(Landroid/view/View$OnClickListener;)V

    goto :goto_0

    :cond_0
    instance-of p2, p1, Lcom/ninja/engine/o000O0o0$OooO0OO;

    if-eqz p2, :cond_1

    check-cast p1, Lcom/ninja/engine/o000O0o0$OooO0OO;

    invoke-interface {p1}, Lcom/ninja/engine/o000O0o0$OooO0OO;->OooOO0O()Lcom/ninja/engine/o000O0o0$OooO0O0;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/o000O0o0;->OooO00o:Lcom/ninja/engine/o000O0o0$OooO0O0;

    goto :goto_0

    :cond_1
    new-instance p2, Lcom/ninja/engine/o000O0o0$OooO0Oo;

    invoke-direct {p2, p1}, Lcom/ninja/engine/o000O0o0$OooO0Oo;-><init>(Landroid/app/Activity;)V

    iput-object p2, p0, Lcom/ninja/engine/o000O0o0;->OooO00o:Lcom/ninja/engine/o000O0o0$OooO0O0;

    :goto_0
    iput-object p3, p0, Lcom/ninja/engine/o000O0o0;->OooO0O0:Lcom/ninja/engine/oOOOoo0O;

    iput p5, p0, Lcom/ninja/engine/o000O0o0;->OooO0oo:I

    iput p6, p0, Lcom/ninja/engine/o000O0o0;->OooO:I

    if-nez p4, :cond_2

    new-instance p1, Lcom/ninja/engine/oOOOoOoO;

    iget-object p2, p0, Lcom/ninja/engine/o000O0o0;->OooO00o:Lcom/ninja/engine/o000O0o0$OooO0O0;

    invoke-interface {p2}, Lcom/ninja/engine/o000O0o0$OooO0O0;->OooO0O0()Landroid/content/Context;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/ninja/engine/oOOOoOoO;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0OO:Lcom/ninja/engine/oOOOoOoO;

    goto :goto_1

    :cond_2
    iput-object p4, p0, Lcom/ninja/engine/o000O0o0;->OooO0OO:Lcom/ninja/engine/oOOOoOoO;

    :goto_1
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0o0;->OooO0o()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0o0:Landroid/graphics/drawable/Drawable;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Lcom/ninja/engine/oOOOoo0O;II)V
    .locals 7
    .param p3    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param

    const/4 v2, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v3, p2

    move v5, p3

    move v6, p4

    .line 2
    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/o000O0o0;-><init>(Landroid/app/Activity;Landroidx/appcompat/widget/Toolbar;Lcom/ninja/engine/oOOOoo0O;Lcom/ninja/engine/oOOOoOoO;II)V

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Lcom/ninja/engine/oOOOoo0O;Landroidx/appcompat/widget/Toolbar;II)V
    .locals 7
    .param p4    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    move-object v3, p2

    move v5, p4

    move v6, p5

    .line 3
    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/o000O0o0;-><init>(Landroid/app/Activity;Landroidx/appcompat/widget/Toolbar;Lcom/ninja/engine/oOOOoo0O;Lcom/ninja/engine/oOOOoOoO;II)V

    return-void
.end method


# virtual methods
.method public OooO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0Oo:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO00o(Landroid/view/View;)V
    .locals 0

    .line 1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o000O0o0;->OooOOoo(F)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0o:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget p1, p0, Lcom/ninja/engine/o000O0o0;->OooO:I

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o000O0o0;->OooOO0o(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public OooO0O0(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o000O0o0;->OooOOoo(F)V

    .line 3
    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0o:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0oo:I

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o000O0o0;->OooOO0o(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public OooO0OO(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0Oo(Landroid/view/View;F)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0Oo:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/high16 p1, 0x3f800000    # 1.0f

    .line 7
    .line 8
    invoke-static {v0, p2}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o000O0o0;->OooOOoo(F)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o000O0o0;->OooOOoo(F)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public OooO0o()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO00o:Lcom/ninja/engine/o000O0o0$OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/o000O0o0$OooO0O0;->OooO0Oo()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0o0()Lcom/ninja/engine/oOOOoOoO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0OO:Lcom/ninja/engine/oOOOoOoO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()Landroid/view/View$OnClickListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooOO0:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0oO:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0o0;->OooO0o()Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0o0:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0o0;->OooOo0()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public OooOO0O(Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const v0, 0x102002c

    .line 8
    .line 9
    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    iget-boolean p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0o:Z

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0o0;->OooOo0O()V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return p1
.end method

.method public OooOO0o(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO00o:Lcom/ninja/engine/o000O0o0$OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/o000O0o0$OooO0O0;->OooO0o0(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOOO(Lcom/ninja/engine/oOOOoOoO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOOOoOoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0OO:Lcom/ninja/engine/oOOOoOoO;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0o0;->OooOo0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOOO0(Landroid/graphics/drawable/Drawable;I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o000O0o0;->OooOO0O:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO00o:Lcom/ninja/engine/o000O0o0$OooO0O0;

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/ninja/engine/o000O0o0$OooO0O0;->OooO00o()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/ninja/engine/o000O0o0;->OooOO0O:Z

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO00o:Lcom/ninja/engine/o000O0o0$OooO0O0;

    .line 17
    .line 18
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/o000O0o0$OooO0O0;->OooO0OO(Landroid/graphics/drawable/Drawable;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public OooOOOO(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0o:Z

    .line 2
    .line 3
    if-eq p1, v0, :cond_2

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0OO:Lcom/ninja/engine/oOOOoOoO;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/o000O0o0;->OooO0O0:Lcom/ninja/engine/oOOOoo0O;

    .line 10
    .line 11
    const v2, 0x800003

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oOOOoo0O;->OooOoo(I)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    iget v1, p0, Lcom/ninja/engine/o000O0o0;->OooO:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget v1, p0, Lcom/ninja/engine/o000O0o0;->OooO0oo:I

    .line 24
    .line 25
    :goto_0
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o000O0o0;->OooOOO0(Landroid/graphics/drawable/Drawable;I)V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0o0:Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    iput-boolean p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0o:Z

    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method public OooOOOo(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0Oo:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o000O0o0;->OooOOoo(F)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public OooOOo(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/o000O0o0;->OooO0o()Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0o0:Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0oO:Z

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iput-object p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0o0:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0oO:Z

    .line 17
    .line 18
    :goto_0
    iget-boolean p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0o:Z

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    iget-object p1, p0, Lcom/ninja/engine/o000O0o0;->OooO0o0:Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o000O0o0;->OooOOO0(Landroid/graphics/drawable/Drawable;I)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public OooOOo0(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0O0:Lcom/ninja/engine/oOOOoo0O;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o000O0o0;->OooOOo(Landroid/graphics/drawable/Drawable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final OooOOoo(F)V
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0OO:Lcom/ninja/engine/oOOOoOoO;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    :goto_0
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOoOoO;->OooOo0(Z)V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    cmpl-float v0, p1, v0

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0OO:Lcom/ninja/engine/oOOOoOoO;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    :goto_1
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0OO:Lcom/ninja/engine/oOOOoOoO;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOOoOoO;->OooOOoo(F)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public OooOo0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0O0:Lcom/ninja/engine/oOOOoo0O;

    .line 2
    .line 3
    const v1, 0x800003

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOoo0O;->OooOoo(I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/high16 v0, 0x3f800000    # 1.0f

    .line 13
    .line 14
    :goto_0
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o000O0o0;->OooOOoo(F)V

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    goto :goto_0

    .line 20
    :goto_1
    iget-boolean v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0o:Z

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0OO:Lcom/ninja/engine/oOOOoOoO;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/ninja/engine/o000O0o0;->OooO0O0:Lcom/ninja/engine/oOOOoo0O;

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Lcom/ninja/engine/oOOOoo0O;->OooOoo(I)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    iget v1, p0, Lcom/ninja/engine/o000O0o0;->OooO:I

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_1
    iget v1, p0, Lcom/ninja/engine/o000O0o0;->OooO0oo:I

    .line 38
    .line 39
    :goto_2
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o000O0o0;->OooOOO0(Landroid/graphics/drawable/Drawable;I)V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public OooOo00(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o000O0o0;->OooOO0:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public OooOo0O()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0O0:Lcom/ninja/engine/oOOOoo0O;

    .line 2
    .line 3
    const v1, 0x800003

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOoo0O;->OooOOo0(I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget-object v2, p0, Lcom/ninja/engine/o000O0o0;->OooO0O0:Lcom/ninja/engine/oOOOoo0O;

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Lcom/ninja/engine/oOOOoo0O;->Oooo000(I)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    if-eq v0, v2, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0O0:Lcom/ninja/engine/oOOOoo0O;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOoo0O;->OooO0Oo(I)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x1

    .line 28
    if-eq v0, v2, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/ninja/engine/o000O0o0;->OooO0O0:Lcom/ninja/engine/oOOOoo0O;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOoo0O;->Oooo0OO(I)V

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_0
    return-void
.end method
