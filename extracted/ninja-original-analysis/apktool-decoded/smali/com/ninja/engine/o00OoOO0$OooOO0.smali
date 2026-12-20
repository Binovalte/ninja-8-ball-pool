.class public final Lcom/ninja/engine/o00OoOO0$OooOO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooOO0$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00OoOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooOO0"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/o00OoOO0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00OoOO0;)V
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
    iput-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0;->OooOOoo:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 0
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/o00OoOO0$OooOO0;->OooOOoo:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o00OoOO0;->o0ooOO0(Landroidx/appcompat/view/menu/OooO0o0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0OO(Landroidx/appcompat/view/menu/OooO0o0;)Z
    .locals 2
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOO0;->OooOOoo:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00OoOO0;->o0000oo()Landroid/view/Window$Callback;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/16 v1, 0x6c

    .line 10
    .line 11
    invoke-interface {v0, v1, p1}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 p1, 0x1

    .line 15
    return p1
.end method
