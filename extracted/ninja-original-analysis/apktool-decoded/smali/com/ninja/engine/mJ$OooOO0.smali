.class public Lcom/ninja/engine/mJ$OooOO0;
.super Lcom/ninja/engine/mJ$OooO;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x1d
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/mJ;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOO0"
.end annotation


# instance fields
.field public OooOOO:Lcom/ninja/engine/ooOoOoOO;

.field public OooOOOO:Lcom/ninja/engine/ooOoOoOO;

.field public OooOOOo:Lcom/ninja/engine/ooOoOoOO;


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
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/mJ$OooO;-><init>(Lcom/ninja/engine/mJ;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOO:Lcom/ninja/engine/ooOoOoOO;

    iput-object p1, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOOO:Lcom/ninja/engine/ooOoOoOO;

    iput-object p1, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOOo:Lcom/ninja/engine/ooOoOoOO;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ$OooOO0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/mJ$OooOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/mJ$OooO;-><init>(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ$OooO;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOO:Lcom/ninja/engine/ooOoOoOO;

    iput-object p1, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOOO:Lcom/ninja/engine/ooOoOoOO;

    iput-object p1, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOOo:Lcom/ninja/engine/ooOoOoOO;

    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOOO:Lcom/ninja/engine/ooOoOoOO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0oO;->OooO0OO:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/DJ;->OooO00o(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/ninja/engine/ooOoOoOO;->OooO0oO(Landroid/graphics/Insets;)Lcom/ninja/engine/ooOoOoOO;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOOO:Lcom/ninja/engine/ooOoOoOO;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOOO:Lcom/ninja/engine/ooOoOoOO;

    .line 18
    .line 19
    return-object v0
.end method

.method public OooOO0O()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOO:Lcom/ninja/engine/ooOoOoOO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0oO;->OooO0OO:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/EJ;->OooO00o(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/ninja/engine/ooOoOoOO;->OooO0oO(Landroid/graphics/Insets;)Lcom/ninja/engine/ooOoOoOO;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOO:Lcom/ninja/engine/ooOoOoOO;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOO:Lcom/ninja/engine/ooOoOoOO;

    .line 18
    .line 19
    return-object v0
.end method

.method public OooOOO(IIII)Lcom/ninja/engine/mJ;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0oO;->OooO0OO:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3, p4}, Lcom/ninja/engine/CJ;->OooO00o(Landroid/view/WindowInsets;IIII)Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lcom/ninja/engine/mJ;->Oooo0OO(Landroid/view/WindowInsets;)Lcom/ninja/engine/mJ;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public OooOOO0()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOOo:Lcom/ninja/engine/ooOoOoOO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0oO;->OooO0OO:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/BJ;->OooO00o(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/ninja/engine/ooOoOoOO;->OooO0oO(Landroid/graphics/Insets;)Lcom/ninja/engine/ooOoOoOO;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOOo:Lcom/ninja/engine/ooOoOoOO;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooOO0;->OooOOOo:Lcom/ninja/engine/ooOoOoOO;

    .line 18
    .line 19
    return-object v0
.end method

.method public OooOo0(Lcom/ninja/engine/ooOoOoOO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method
