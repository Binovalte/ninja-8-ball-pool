.class public Lcom/ninja/engine/QJ$OooO0o;
.super Lcom/ninja/engine/QJ$OooO0o0;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x23
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/QJ;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o"
.end annotation


# direct methods
.method public constructor <init>(Landroid/view/Window;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V
    .locals 0
    .param p1    # Landroid/view/Window;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/QJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/St;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/QJ$OooO0o0;-><init>(Landroid/view/Window;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsetsController;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V
    .locals 0
    .param p1    # Landroid/view/WindowInsetsController;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/QJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/St;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/QJ$OooO0o0;-><init>(Landroid/view/WindowInsetsController;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V

    return-void
.end method


# virtual methods
.method public OooO0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/SJ;->OooO00o(Landroid/view/WindowInsetsController;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    and-int/lit8 v0, v0, 0x8

    .line 8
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

.method public OooO0o0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/SJ;->OooO00o(Landroid/view/WindowInsetsController;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    and-int/lit8 v0, v0, 0x10

    .line 8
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
