.class public final Lcom/ninja/engine/nA$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooO0o0$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/nA;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/nA;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/nA;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/nA$OooO0Oo;->OooOOoo:Lcom/ninja/engine/nA;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/MenuItem;)Z
    .locals 0
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/MenuItem;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 4
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nA$OooO0Oo;->OooOOoo:Lcom/ninja/engine/nA;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooO0o0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x6c

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/nA$OooO0Oo;->OooOOoo:Lcom/ninja/engine/nA;

    .line 14
    .line 15
    iget-object v0, v0, Lcom/ninja/engine/nA;->OooOO0:Landroid/view/Window$Callback;

    .line 16
    .line 17
    invoke-interface {v0, v1, p1}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nA$OooO0Oo;->OooOOoo:Lcom/ninja/engine/nA;

    .line 22
    .line 23
    iget-object v0, v0, Lcom/ninja/engine/nA;->OooOO0:Landroid/view/Window$Callback;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-interface {v0, v2, v3, p1}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/ninja/engine/nA$OooO0Oo;->OooOOoo:Lcom/ninja/engine/nA;

    .line 34
    .line 35
    iget-object v0, v0, Lcom/ninja/engine/nA;->OooOO0:Landroid/view/Window$Callback;

    .line 36
    .line 37
    invoke-interface {v0, v1, p1}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
.end method
