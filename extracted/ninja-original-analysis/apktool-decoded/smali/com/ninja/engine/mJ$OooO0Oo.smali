.class public Lcom/ninja/engine/mJ$OooO0Oo;
.super Lcom/ninja/engine/mJ$OooO0o;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    api = 0x1d
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/mJ;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final OooO0OO:Landroid/view/WindowInsets$Builder;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/mJ$OooO0o;-><init>()V

    invoke-static {}, Lcom/ninja/engine/vJ;->OooO00o()Landroid/view/WindowInsets$Builder;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/mJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsets$Builder;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/mJ;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/mJ$OooO0o;-><init>(Lcom/ninja/engine/mJ;)V

    invoke-virtual {p1}, Lcom/ninja/engine/mJ;->Oooo0O0()Landroid/view/WindowInsets;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, Lcom/ninja/engine/uJ;->OooO00o(Landroid/view/WindowInsets;)Landroid/view/WindowInsets$Builder;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/ninja/engine/vJ;->OooO00o()Landroid/view/WindowInsets$Builder;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/mJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsets$Builder;

    return-void
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/ooOoOoOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/ooOoOoOO;->OooO0oo()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Lcom/ninja/engine/nJ;->OooO00o(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooO0O0()Lcom/ninja/engine/mJ;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooO0o;->OooO00o()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsets$Builder;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/ninja/engine/qJ;->OooO00o(Landroid/view/WindowInsets$Builder;)Landroid/view/WindowInsets;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lcom/ninja/engine/mJ;->Oooo0OO(Landroid/view/WindowInsets;)Lcom/ninja/engine/mJ;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/ninja/engine/mJ$OooO0o;->OooO0O0:[Lcom/ninja/engine/ooOoOoOO;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/ninja/engine/mJ;->Oooo000([Lcom/ninja/engine/ooOoOoOO;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public OooO0OO(Lcom/ninja/engine/oOOO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOOO0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/oOOO0;->OooO()Landroid/view/DisplayCutout;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    invoke-static {v0, p1}, Lcom/ninja/engine/tJ;->OooO00o(Landroid/view/WindowInsets$Builder;Landroid/view/DisplayCutout;)Landroid/view/WindowInsets$Builder;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public OooO0o(Lcom/ninja/engine/ooOoOoOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/ooOoOoOO;->OooO0oo()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Lcom/ninja/engine/rJ;->OooO00o(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooO0oO(Lcom/ninja/engine/ooOoOoOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/ooOoOoOO;->OooO0oo()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Lcom/ninja/engine/oJ;->OooO00o(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooO0oo(Lcom/ninja/engine/ooOoOoOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/ooOoOoOO;->OooO0oo()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Lcom/ninja/engine/pJ;->OooO00o(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooOO0(Lcom/ninja/engine/ooOoOoOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/ooOoOoOO;->OooO0oo()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Lcom/ninja/engine/sJ;->OooO00o(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 8
    .line 9
    .line 10
    return-void
.end method
