.class public Landroidx/appcompat/view/menu/OooOOO0;
.super Landroidx/appcompat/view/menu/OooO0o0;
.source "SourceFile"

# interfaces
.implements Landroid/view/SubMenu;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# instance fields
.field public OoooO0:Landroidx/appcompat/view/menu/OooO0oo;

.field public OoooO00:Landroidx/appcompat/view/menu/OooO0o0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/view/menu/OooO0oo;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/appcompat/view/menu/OooO0o0;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    iput-object p3, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO0:Landroidx/appcompat/view/menu/OooO0oo;

    return-void
.end method


# virtual methods
.method public OooO(Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/MenuItem;)Z
    .locals 1
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/MenuItem;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/appcompat/view/menu/OooO0o0;->OooO(Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/MenuItem;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0, p1, p2}, Landroidx/appcompat/view/menu/OooO0o0;->OooO(Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/MenuItem;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public OooO0oO(Landroidx/appcompat/view/menu/OooO0oo;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0oO(Landroidx/appcompat/view/menu/OooO0oo;)Z

    move-result p1

    return p1
.end method

.method public OooOOO(Landroidx/appcompat/view/menu/OooO0oo;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->OooOOO(Landroidx/appcompat/view/menu/OooO0oo;)Z

    move-result p1

    return p1
.end method

.method public OooOo0o()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO0:Landroidx/appcompat/view/menu/OooO0oo;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0oo;->getItemId()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    const/4 v0, 0x0

    return-object v0

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-super {p0}, Landroidx/appcompat/view/menu/OooO0o0;->OooOo0o()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ":"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public Oooo00O()Landroidx/appcompat/view/menu/OooO0o0;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo00O()Landroidx/appcompat/view/menu/OooO0o0;

    move-result-object v0

    return-object v0
.end method

.method public Oooo0O0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo0O0()Z

    move-result v0

    return v0
.end method

.method public Oooo0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo0OO()Z

    move-result v0

    return v0
.end method

.method public Oooo0o0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo0o0()Z

    move-result v0

    return v0
.end method

.method public OoooOo0(Landroidx/appcompat/view/menu/OooO0o0$OooO00o;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->OoooOo0(Landroidx/appcompat/view/menu/OooO0o0$OooO00o;)V

    return-void
.end method

.method public getItem()Landroid/view/MenuItem;
    .locals 1

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO0:Landroidx/appcompat/view/menu/OooO0oo;

    return-object v0
.end method

.method public o00Ooo()Landroid/view/Menu;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    return-object v0
.end method

.method public o0OoOo0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->o0OoOo0(Z)V

    return-void
.end method

.method public setGroupDividerEnabled(Z)V
    .locals 1

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->setGroupDividerEnabled(Z)V

    return-void
.end method

.method public setHeaderIcon(I)Landroid/view/SubMenu;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->Ooooo0o(I)Landroidx/appcompat/view/menu/OooO0o0;

    move-result-object p1

    check-cast p1, Landroid/view/SubMenu;

    return-object p1
.end method

.method public setHeaderIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/SubMenu;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->OooooO0(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/view/menu/OooO0o0;

    move-result-object p1

    check-cast p1, Landroid/view/SubMenu;

    return-object p1
.end method

.method public setHeaderTitle(I)Landroid/view/SubMenu;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->OooooOo(I)Landroidx/appcompat/view/menu/OooO0o0;

    move-result-object p1

    check-cast p1, Landroid/view/SubMenu;

    return-object p1
.end method

.method public setHeaderTitle(Ljava/lang/CharSequence;)Landroid/view/SubMenu;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->Oooooo0(Ljava/lang/CharSequence;)Landroidx/appcompat/view/menu/OooO0o0;

    move-result-object p1

    check-cast p1, Landroid/view/SubMenu;

    return-object p1
.end method

.method public setHeaderView(Landroid/view/View;)Landroid/view/SubMenu;
    .locals 0

    invoke-super {p0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->Oooooo(Landroid/view/View;)Landroidx/appcompat/view/menu/OooO0o0;

    move-result-object p1

    check-cast p1, Landroid/view/SubMenu;

    return-object p1
.end method

.method public setIcon(I)Landroid/view/SubMenu;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO0:Landroidx/appcompat/view/menu/OooO0oo;

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0oo;->setIcon(I)Landroid/view/MenuItem;

    return-object p0
.end method

.method public setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/SubMenu;
    .locals 1

    .line 2
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO0:Landroidx/appcompat/view/menu/OooO0oo;

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0oo;->setIcon(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;

    return-object p0
.end method

.method public setQwertyMode(Z)V
    .locals 1

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOOO0;->OoooO00:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->setQwertyMode(Z)V

    return-void
.end method
