.class public Lcom/ninja/engine/QJ$OooO0o0;
.super Lcom/ninja/engine/QJ$OooO0Oo;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x1f
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/QJ;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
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
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/QJ$OooO0Oo;-><init>(Landroid/view/Window;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V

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
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/QJ$OooO0Oo;-><init>(Landroid/view/WindowInsetsController;Lcom/ninja/engine/QJ;Lcom/ninja/engine/St;)V

    return-void
.end method


# virtual methods
.method public OooO0OO()I
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/XJ;->OooO00o(Landroid/view/WindowInsetsController;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOO0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo;->OooO0OO:Landroid/view/WindowInsetsController;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/VJ;->OooO00o(Landroid/view/WindowInsetsController;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
