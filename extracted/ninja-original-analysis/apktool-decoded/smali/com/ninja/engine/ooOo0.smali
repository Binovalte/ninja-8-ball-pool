.class public final Lcom/ninja/engine/ooOo0;
.super Lcom/ninja/engine/oOOOoOo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lcom/ninja/engine/o0OO0OoO;",
        ">",
        "Lcom/ninja/engine/oOOOoOo0;"
    }
.end annotation


# instance fields
.field public Oooo0O0:Lcom/ninja/engine/oOOOooO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOOOooO<",
            "TS;>;"
        }
    .end annotation
.end field

.field public Oooo0OO:Lcom/ninja/engine/ooOo00oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/ooOo00oo<",
            "Landroid/animation/ObjectAnimator;",
            ">;"
        }
    .end annotation
.end field

.field public Oooo0o0:Landroid/graphics/drawable/Drawable;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/o0OO0OoO;Lcom/ninja/engine/oOOOooO;Lcom/ninja/engine/ooOo00oo;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0OO0OoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oOOOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/ooOo00oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/o0OO0OoO;",
            "Lcom/ninja/engine/oOOOooO<",
            "TS;>;",
            "Lcom/ninja/engine/ooOo00oo<",
            "Landroid/animation/ObjectAnimator;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/oOOOoOo0;-><init>(Landroid/content/Context;Lcom/ninja/engine/o0OO0OoO;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p3}, Lcom/ninja/engine/ooOo0;->Oooo00o(Lcom/ninja/engine/oOOOooO;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p4}, Lcom/ninja/engine/ooOo0;->Oooo00O(Lcom/ninja/engine/ooOo00oo;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static OooOoO(Landroid/content/Context;Lcom/ninja/engine/o0oo0OOo;Lcom/ninja/engine/o0oo0O;)Lcom/ninja/engine/ooOo0;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/o0oo0OOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0oo0O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/o0oo0OOo;",
            "Lcom/ninja/engine/o0oo0O;",
            ")",
            "Lcom/ninja/engine/ooOo0<",
            "Lcom/ninja/engine/o0oo0OOo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooOo0;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/o0oo0OO;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lcom/ninja/engine/o0oo0OO;-><init>(Lcom/ninja/engine/o0oo0OOo;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, p0, p1, p2, v1}, Lcom/ninja/engine/ooOo0;-><init>(Landroid/content/Context;Lcom/ninja/engine/o0OO0OoO;Lcom/ninja/engine/oOOOooO;Lcom/ninja/engine/ooOo00oo;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget p1, Lcom/ninja/engine/ak$OooO0oO;->o0000oO0:I

    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/MF;->OooO0o0(Landroid/content/res/Resources;ILandroid/content/res/Resources$Theme;)Lcom/ninja/engine/MF;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ooOo0;->Oooo0(Landroid/graphics/drawable/Drawable;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public static OooOoO0(Landroid/content/Context;Lcom/ninja/engine/o0oo0OOo;)Lcom/ninja/engine/ooOo0;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/o0oo0OOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/o0oo0OOo;",
            ")",
            "Lcom/ninja/engine/ooOo0<",
            "Lcom/ninja/engine/o0oo0OOo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oo0O;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0oo0O;-><init>(Lcom/ninja/engine/o0oo0OOo;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/ooOo0;->OooOoO(Landroid/content/Context;Lcom/ninja/engine/o0oo0OOo;Lcom/ninja/engine/o0oo0O;)Lcom/ninja/engine/ooOo0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static OooOoOO(Landroid/content/Context;Lcom/ninja/engine/O0o0ooo;)Lcom/ninja/engine/ooOo0;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/O0o0ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/O0o0ooo;",
            ")",
            "Lcom/ninja/engine/ooOo0<",
            "Lcom/ninja/engine/O0o0ooo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0O00OOo;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0O00OOo;-><init>(Lcom/ninja/engine/O0o0ooo;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/ooOo0;->OooOoo0(Landroid/content/Context;Lcom/ninja/engine/O0o0ooo;Lcom/ninja/engine/o0O00OOo;)Lcom/ninja/engine/ooOo0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static OooOoo0(Landroid/content/Context;Lcom/ninja/engine/O0o0ooo;Lcom/ninja/engine/o0O00OOo;)Lcom/ninja/engine/ooOo0;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/O0o0ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0O00OOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/O0o0ooo;",
            "Lcom/ninja/engine/o0O00OOo;",
            ")",
            "Lcom/ninja/engine/ooOo0<",
            "Lcom/ninja/engine/O0o0ooo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooOo0;

    .line 2
    .line 3
    iget v1, p1, Lcom/ninja/engine/O0o0ooo;->OooO0oo:I

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/O0o0o;

    .line 8
    .line 9
    invoke-direct {v1, p1}, Lcom/ninja/engine/O0o0o;-><init>(Lcom/ninja/engine/O0o0ooo;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v1, Lcom/ninja/engine/O0O0O0;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/O0O0O0;-><init>(Landroid/content/Context;Lcom/ninja/engine/O0o0ooo;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-direct {v0, p0, p1, p2, v1}, Lcom/ninja/engine/ooOo0;-><init>(Landroid/content/Context;Lcom/ninja/engine/o0OO0OoO;Lcom/ninja/engine/oOOOooO;Lcom/ninja/engine/ooOo00oo;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method


# virtual methods
.method public bridge synthetic OooO0O0(Lcom/ninja/engine/o0O0ooO$OooO00o;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/o0O0ooO$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOOOoOo0;->OooO0O0(Lcom/ninja/engine/o0O0ooO$OooO00o;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic OooO0OO()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->OooO0OO()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0O0ooO$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOOOoOo0;->OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic OooOOO()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->OooOOO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic OooOOO0()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->OooOOO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic OooOOOO()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->OooOOOO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public OooOo(ZZZ)Z
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/ninja/engine/oOOOoOo0;->OooOo(ZZZ)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/ooOo0;->Oooo000()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/ooOo0;->Oooo0o0:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/ooOo0;->isRunning()Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-nez p2, :cond_1

    .line 25
    .line 26
    iget-object p2, p0, Lcom/ninja/engine/ooOo0;->Oooo0OO:Lcom/ninja/engine/ooOo00oo;

    .line 27
    .line 28
    invoke-virtual {p2}, Lcom/ninja/engine/ooOo00oo;->OooO00o()V

    .line 29
    .line 30
    .line 31
    :cond_1
    if-eqz p1, :cond_3

    .line 32
    .line 33
    if-nez p3, :cond_2

    .line 34
    .line 35
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 36
    .line 37
    const/16 p2, 0x16

    .line 38
    .line 39
    if-gt p1, p2, :cond_3

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/ninja/engine/ooOo0;->Oooo000()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_3

    .line 46
    .line 47
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/ooOo0;->Oooo0OO:Lcom/ninja/engine/ooOo00oo;

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/ninja/engine/ooOo00oo;->OooO()V

    .line 50
    .line 51
    .line 52
    :cond_3
    return v0
.end method

.method public bridge synthetic OooOo0o(ZZZ)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/ninja/engine/oOOOoOo0;->OooOo0o(ZZZ)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public OooOoo()Lcom/ninja/engine/ooOo00oo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/ooOo00oo<",
            "Landroid/animation/ObjectAnimator;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOo0;->Oooo0OO:Lcom/ninja/engine/ooOo00oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOooO()Lcom/ninja/engine/oOOOooO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oOOOooO<",
            "TS;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOo0;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOooo()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOo0;->Oooo0o0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo0(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ooOo0;->Oooo0o0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-void
.end method

.method public final Oooo000()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOoOo0;->OooOo0:Lcom/ninja/engine/o00O0oo;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v2, p0, Lcom/ninja/engine/oOOOoOo0;->OooOOoo:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v0, v2}, Lcom/ninja/engine/o00O0oo;->OooO00o(Landroid/content/ContentResolver;)F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x0

    .line 17
    cmpl-float v0, v0, v2

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    :cond_0
    return v1
.end method

.method public Oooo00O(Lcom/ninja/engine/ooOo00oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/ooOo00oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooOo00oo<",
            "Landroid/animation/ObjectAnimator;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ooOo0;->Oooo0OO:Lcom/ninja/engine/ooOo00oo;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lcom/ninja/engine/ooOo00oo;->OooO0o0(Lcom/ninja/engine/ooOo0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo00o(Lcom/ninja/engine/oOOOooO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOOOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOOOooO<",
            "TS;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ooOo0;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 2
    .line 3
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 12
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/graphics/Rect;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_6

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_6

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/ooOo0;->Oooo000()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lcom/ninja/engine/ooOo0;->Oooo0o0:Landroid/graphics/drawable/Drawable;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v0, v2}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/ninja/engine/ooOo0;->Oooo0o0:Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/ninja/engine/oOOOoOo0;->OooOo00:Lcom/ninja/engine/o0OO0OoO;

    .line 51
    .line 52
    iget-object v2, v2, Lcom/ninja/engine/o0OO0OoO;->OooO0OO:[I

    .line 53
    .line 54
    aget v1, v2, v1

    .line 55
    .line 56
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOOOoO;->OooOOO(Landroid/graphics/drawable/Drawable;I)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/ninja/engine/ooOo0;->Oooo0o0:Landroid/graphics/drawable/Drawable;

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 66
    .line 67
    .line 68
    iget-object v2, p0, Lcom/ninja/engine/ooOo0;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 69
    .line 70
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOoOo0;->OooOO0O()F

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    invoke-virtual {p0}, Lcom/ninja/engine/ooOo0;->OooOOOO()Z

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    invoke-virtual {p0}, Lcom/ninja/engine/ooOo0;->OooOOO()Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    move-object v3, p1

    .line 87
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/oOOOooO;->OooO0oO(Landroid/graphics/Canvas;Landroid/graphics/Rect;FZZ)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/ninja/engine/oOOOoOo0;->OooOo00:Lcom/ninja/engine/o0OO0OoO;

    .line 91
    .line 92
    iget v0, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0oO:I

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/ninja/engine/ooOo0;->getAlpha()I

    .line 95
    .line 96
    .line 97
    move-result v10

    .line 98
    if-nez v0, :cond_2

    .line 99
    .line 100
    iget-object v2, p0, Lcom/ninja/engine/ooOo0;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 101
    .line 102
    iget-object v4, p0, Lcom/ninja/engine/oOOOoOo0;->OooOooo:Landroid/graphics/Paint;

    .line 103
    .line 104
    iget-object v3, p0, Lcom/ninja/engine/oOOOoOo0;->OooOo00:Lcom/ninja/engine/o0OO0OoO;

    .line 105
    .line 106
    iget v7, v3, Lcom/ninja/engine/o0OO0OoO;->OooO0Oo:I

    .line 107
    .line 108
    const/4 v9, 0x0

    .line 109
    const/4 v5, 0x0

    .line 110
    const/high16 v6, 0x3f800000    # 1.0f

    .line 111
    .line 112
    move-object v3, p1

    .line 113
    move v8, v10

    .line 114
    :goto_0
    invoke-virtual/range {v2 .. v9}, Lcom/ninja/engine/oOOOooO;->OooO0Oo(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_2
    iget-object v2, p0, Lcom/ninja/engine/ooOo0;->Oooo0OO:Lcom/ninja/engine/ooOo00oo;

    .line 119
    .line 120
    iget-object v2, v2, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 121
    .line 122
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    check-cast v2, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 127
    .line 128
    iget-object v3, p0, Lcom/ninja/engine/ooOo0;->Oooo0OO:Lcom/ninja/engine/ooOo00oo;

    .line 129
    .line 130
    iget-object v3, v3, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 131
    .line 132
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    add-int/lit8 v4, v4, -0x1

    .line 137
    .line 138
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    move-object v11, v3

    .line 143
    check-cast v11, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 144
    .line 145
    iget-object v3, p0, Lcom/ninja/engine/ooOo0;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 146
    .line 147
    instance-of v4, v3, Lcom/ninja/engine/o0O00OOo;

    .line 148
    .line 149
    if-eqz v4, :cond_3

    .line 150
    .line 151
    iget-object v4, p0, Lcom/ninja/engine/oOOOoOo0;->OooOooo:Landroid/graphics/Paint;

    .line 152
    .line 153
    iget v6, v2, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO00o:F

    .line 154
    .line 155
    iget-object v2, p0, Lcom/ninja/engine/oOOOoOo0;->OooOo00:Lcom/ninja/engine/o0OO0OoO;

    .line 156
    .line 157
    iget v7, v2, Lcom/ninja/engine/o0OO0OoO;->OooO0Oo:I

    .line 158
    .line 159
    const/4 v5, 0x0

    .line 160
    move-object v2, v3

    .line 161
    move-object v3, p1

    .line 162
    move v8, v10

    .line 163
    move v9, v0

    .line 164
    invoke-virtual/range {v2 .. v9}, Lcom/ninja/engine/oOOOooO;->OooO0Oo(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 165
    .line 166
    .line 167
    iget-object v2, p0, Lcom/ninja/engine/ooOo0;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 168
    .line 169
    iget-object v4, p0, Lcom/ninja/engine/oOOOoOo0;->OooOooo:Landroid/graphics/Paint;

    .line 170
    .line 171
    iget v5, v11, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0O0:F

    .line 172
    .line 173
    iget-object v3, p0, Lcom/ninja/engine/oOOOoOo0;->OooOo00:Lcom/ninja/engine/o0OO0OoO;

    .line 174
    .line 175
    iget v7, v3, Lcom/ninja/engine/o0OO0OoO;->OooO0Oo:I

    .line 176
    .line 177
    const/high16 v6, 0x3f800000    # 1.0f

    .line 178
    .line 179
    move-object v3, p1

    .line 180
    goto :goto_0

    .line 181
    :cond_3
    iget-object v4, p0, Lcom/ninja/engine/oOOOoOo0;->OooOooo:Landroid/graphics/Paint;

    .line 182
    .line 183
    iget v5, v11, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0O0:F

    .line 184
    .line 185
    iget v2, v2, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO00o:F

    .line 186
    .line 187
    const/high16 v6, 0x3f800000    # 1.0f

    .line 188
    .line 189
    add-float/2addr v6, v2

    .line 190
    iget-object v2, p0, Lcom/ninja/engine/oOOOoOo0;->OooOo00:Lcom/ninja/engine/o0OO0OoO;

    .line 191
    .line 192
    iget v7, v2, Lcom/ninja/engine/o0OO0OoO;->OooO0Oo:I

    .line 193
    .line 194
    const/4 v10, 0x0

    .line 195
    move-object v2, v3

    .line 196
    move-object v3, p1

    .line 197
    move v8, v10

    .line 198
    move v9, v0

    .line 199
    goto :goto_0

    .line 200
    :goto_1
    iget-object v2, p0, Lcom/ninja/engine/ooOo0;->Oooo0OO:Lcom/ninja/engine/ooOo00oo;

    .line 201
    .line 202
    iget-object v2, v2, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 203
    .line 204
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-ge v1, v2, :cond_5

    .line 209
    .line 210
    iget-object v2, p0, Lcom/ninja/engine/ooOo0;->Oooo0OO:Lcom/ninja/engine/ooOo00oo;

    .line 211
    .line 212
    iget-object v2, v2, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 213
    .line 214
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    check-cast v2, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 219
    .line 220
    iget-object v3, p0, Lcom/ninja/engine/ooOo0;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 221
    .line 222
    iget-object v4, p0, Lcom/ninja/engine/oOOOoOo0;->OooOooo:Landroid/graphics/Paint;

    .line 223
    .line 224
    invoke-virtual {p0}, Lcom/ninja/engine/ooOo0;->getAlpha()I

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    invoke-virtual {v3, p1, v4, v2, v5}, Lcom/ninja/engine/oOOOooO;->OooO0OO(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/ninja/engine/oOOOooO$OooO00o;I)V

    .line 229
    .line 230
    .line 231
    if-lez v1, :cond_4

    .line 232
    .line 233
    if-lez v0, :cond_4

    .line 234
    .line 235
    iget-object v3, p0, Lcom/ninja/engine/ooOo0;->Oooo0OO:Lcom/ninja/engine/ooOo00oo;

    .line 236
    .line 237
    iget-object v3, v3, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 238
    .line 239
    add-int/lit8 v4, v1, -0x1

    .line 240
    .line 241
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    check-cast v3, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 246
    .line 247
    iget-object v4, p0, Lcom/ninja/engine/ooOo0;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 248
    .line 249
    iget-object v5, p0, Lcom/ninja/engine/oOOOoOo0;->OooOooo:Landroid/graphics/Paint;

    .line 250
    .line 251
    iget v6, v3, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0O0:F

    .line 252
    .line 253
    iget v7, v2, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO00o:F

    .line 254
    .line 255
    iget-object v2, p0, Lcom/ninja/engine/oOOOoOo0;->OooOo00:Lcom/ninja/engine/o0OO0OoO;

    .line 256
    .line 257
    iget v8, v2, Lcom/ninja/engine/o0OO0OoO;->OooO0Oo:I

    .line 258
    .line 259
    move-object v2, v4

    .line 260
    move-object v3, p1

    .line 261
    move-object v4, v5

    .line 262
    move v5, v6

    .line 263
    move v6, v7

    .line 264
    move v7, v8

    .line 265
    move v8, v10

    .line 266
    move v9, v0

    .line 267
    invoke-virtual/range {v2 .. v9}, Lcom/ninja/engine/oOOOooO;->OooO0Oo(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 268
    .line 269
    .line 270
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 271
    .line 272
    goto :goto_1

    .line 273
    :cond_5
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 274
    .line 275
    .line 276
    :cond_6
    :goto_2
    return-void
.end method

.method public bridge synthetic getAlpha()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->getAlpha()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getIntrinsicHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOo0;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOooO;->OooO0o0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOo0;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOooO;->OooO0o()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic getOpacity()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->getOpacity()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic isRunning()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->isRunning()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic setAlpha(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOOOoOo0;->setAlpha(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0
    .param p1    # Landroid/graphics/ColorFilter;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOOOoOo0;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setVisible(ZZ)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/oOOOoOo0;->setVisible(ZZ)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic start()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->start()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic stop()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->stop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
