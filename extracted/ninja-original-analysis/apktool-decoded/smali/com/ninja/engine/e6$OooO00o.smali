.class public Lcom/ninja/engine/e6$OooO00o;
.super Lcom/ninja/engine/o000OO00;
.source "SourceFile"

# interfaces
.implements Landroid/view/ActionProvider$VisibilityListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/e6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO0o:Landroid/view/ActionProvider;

.field public OooO0o0:Lcom/ninja/engine/o000OO00$OooO0O0;

.field public final synthetic OooO0oO:Lcom/ninja/engine/e6;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/e6;Landroid/content/Context;Landroid/view/ActionProvider;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0oO:Lcom/ninja/engine/e6;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/ninja/engine/o000OO00;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o:Landroid/view/ActionProvider;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic OooOOO(Lcom/ninja/engine/e6$OooO00o;)Landroid/view/ActionProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o:Landroid/view/ActionProvider;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public OooO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o:Landroid/view/ActionProvider;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ActionProvider;->refreshVisibility()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o:Landroid/view/ActionProvider;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ActionProvider;->hasSubMenu()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o:Landroid/view/ActionProvider;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ActionProvider;->isVisible()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0Oo()Landroid/view/View;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o:Landroid/view/ActionProvider;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ActionProvider;->onCreateActionView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o:Landroid/view/ActionProvider;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ActionProvider;->onPerformDefaultAction()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0o0(Landroid/view/MenuItem;)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o:Landroid/view/ActionProvider;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/ActionProvider;->onCreateActionView(Landroid/view/MenuItem;)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0oO(Landroid/view/SubMenu;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o:Landroid/view/ActionProvider;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0oO:Lcom/ninja/engine/e6;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Lcom/ninja/engine/o0OO00o;->OooO0o(Landroid/view/SubMenu;)Landroid/view/SubMenu;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Landroid/view/ActionProvider;->onPrepareSubMenu(Landroid/view/SubMenu;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OooO0oo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o:Landroid/view/ActionProvider;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ActionProvider;->overridesItemVisibility()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOO0o(Lcom/ninja/engine/o000OO00$OooO0O0;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o0:Lcom/ninja/engine/o000OO00$OooO0O0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o:Landroid/view/ActionProvider;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    move-object p1, p0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/ActionProvider;->setVisibilityListener(Landroid/view/ActionProvider$VisibilityListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onActionProviderVisibilityChanged(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e6$OooO00o;->OooO0o0:Lcom/ninja/engine/o000OO00$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/ninja/engine/o000OO00$OooO0O0;->onActionProviderVisibilityChanged(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
