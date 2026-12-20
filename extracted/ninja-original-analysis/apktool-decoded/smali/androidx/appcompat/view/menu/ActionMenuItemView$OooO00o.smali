.class public Landroidx/appcompat/view/menu/ActionMenuItemView$OooO00o;
.super Lcom/ninja/engine/oo00oo0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/view/menu/ActionMenuItemView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO00o"
.end annotation


# instance fields
.field public final synthetic OooOoo0:Landroidx/appcompat/view/menu/ActionMenuItemView;


# direct methods
.method public constructor <init>(Landroidx/appcompat/view/menu/ActionMenuItemView;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/view/menu/ActionMenuItemView$OooO00o;->OooOoo0:Landroidx/appcompat/view/menu/ActionMenuItemView;

    invoke-direct {p0, p1}, Lcom/ninja/engine/oo00oo0o;-><init>(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public OooO0O0()Lcom/ninja/engine/Us;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/ActionMenuItemView$OooO00o;->OooOoo0:Landroidx/appcompat/view/menu/ActionMenuItemView;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/appcompat/view/menu/ActionMenuItemView;->OooOo:Landroidx/appcompat/view/menu/ActionMenuItemView$OooO0O0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/ActionMenuItemView$OooO0O0;->OooO00o()Lcom/ninja/engine/Us;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public OooO0OO()Z
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/ActionMenuItemView$OooO00o;->OooOoo0:Landroidx/appcompat/view/menu/ActionMenuItemView;

    iget-object v1, v0, Landroidx/appcompat/view/menu/ActionMenuItemView;->OooOo0O:Landroidx/appcompat/view/menu/OooO0o0$OooO0O0;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-object v0, v0, Landroidx/appcompat/view/menu/ActionMenuItemView;->OooOOoo:Landroidx/appcompat/view/menu/OooO0oo;

    invoke-interface {v1, v0}, Landroidx/appcompat/view/menu/OooO0o0$OooO0O0;->OooO00o(Landroidx/appcompat/view/menu/OooO0oo;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/appcompat/view/menu/ActionMenuItemView$OooO00o;->OooO0O0()Lcom/ninja/engine/Us;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/ninja/engine/Us;->OooO0OO()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v2, 0x1

    :cond_0
    return v2
.end method
