.class public Lcom/ninja/engine/mJ$OooO0oo;
.super Lcom/ninja/engine/mJ$OooO0oO;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x15
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/mJ;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0oo"
.end annotation


# instance fields
.field public OooOOO0:Lcom/ninja/engine/ooOoOoOO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/mJ;Landroid/view/WindowInsets;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/WindowInsets;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/mJ$OooO0oO;-><init>(Lcom/ninja/engine/mJ;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/mJ$OooO0oo;->OooOOO0:Lcom/ninja/engine/ooOoOoOO;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ$OooO0oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/mJ$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/mJ$OooO0oO;-><init>(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ$OooO0oO;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/mJ$OooO0oo;->OooOOO0:Lcom/ninja/engine/ooOoOoOO;

    iget-object p1, p2, Lcom/ninja/engine/mJ$OooO0oo;->OooOOO0:Lcom/ninja/engine/ooOoOoOO;

    iput-object p1, p0, Lcom/ninja/engine/mJ$OooO0oo;->OooOOO0:Lcom/ninja/engine/ooOoOoOO;

    return-void
.end method


# virtual methods
.method public OooO0O0()Lcom/ninja/engine/mJ;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0oO;->OooO0OO:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeStableInsets()Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/ninja/engine/mJ;->Oooo0OO(Landroid/view/WindowInsets;)Lcom/ninja/engine/mJ;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public OooO0OO()Lcom/ninja/engine/mJ;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0oO;->OooO0OO:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeSystemWindowInsets()Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/ninja/engine/mJ;->Oooo0OO(Landroid/view/WindowInsets;)Lcom/ninja/engine/mJ;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final OooOO0()Lcom/ninja/engine/ooOoOoOO;
    .locals 4
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0oo;->OooOOO0:Lcom/ninja/engine/ooOoOoOO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0oO;->OooO0OO:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetLeft()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/ninja/engine/mJ$OooO0oO;->OooO0OO:Landroid/view/WindowInsets;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/view/WindowInsets;->getStableInsetTop()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Lcom/ninja/engine/mJ$OooO0oO;->OooO0OO:Landroid/view/WindowInsets;

    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/view/WindowInsets;->getStableInsetRight()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iget-object v3, p0, Lcom/ninja/engine/mJ$OooO0oO;->OooO0OO:Landroid/view/WindowInsets;

    .line 24
    .line 25
    invoke-virtual {v3}, Landroid/view/WindowInsets;->getStableInsetBottom()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo(IIII)Lcom/ninja/engine/ooOoOoOO;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/ninja/engine/mJ$OooO0oo;->OooOOO0:Lcom/ninja/engine/ooOoOoOO;

    .line 34
    .line 35
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0oo;->OooOOO0:Lcom/ninja/engine/ooOoOoOO;

    .line 36
    .line 37
    return-object v0
.end method

.method public OooOOOO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0oO;->OooO0OO:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/WindowInsets;->isConsumed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOo0(Lcom/ninja/engine/ooOoOoOO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/mJ$OooO0oo;->OooOOO0:Lcom/ninja/engine/ooOoOoOO;

    .line 2
    .line 3
    return-void
.end method
