.class public Landroidx/appcompat/widget/Toolbar$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooOO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/widget/Toolbar;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0o"
.end annotation


# instance fields
.field public OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

.field public final synthetic OooOo0:Landroidx/appcompat/widget/Toolbar;

.field public OooOo00:Landroidx/appcompat/view/menu/OooO0oo;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/Toolbar;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    if-eqz p1, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo00:Landroidx/appcompat/view/menu/OooO0oo;

    if-eqz v0, :cond_0

    invoke-virtual {p1, v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0oO(Landroidx/appcompat/view/menu/OooO0oo;)Z

    :cond_0
    iput-object p2, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    return-void
.end method

.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0Oo(Z)V
    .locals 3

    .line 1
    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo00:Landroidx/appcompat/view/menu/OooO0oo;

    if-eqz p1, :cond_2

    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0o0;->size()I

    move-result p1

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p1, :cond_1

    iget-object v1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v1, v0}, Landroidx/appcompat/view/menu/OooO0o0;->getItem(I)Landroid/view/MenuItem;

    move-result-object v1

    iget-object v2, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo00:Landroidx/appcompat/view/menu/OooO0oo;

    if-ne v1, v2, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    iget-object v0, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo00:Landroidx/appcompat/view/menu/OooO0oo;

    invoke-virtual {p0, p1, v0}, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooO0o(Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/view/menu/OooO0oo;)Z

    :cond_2
    :goto_1
    return-void
.end method

.method public OooO0o(Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/view/menu/OooO0oo;)Z
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    iget-object p1, p1, Landroidx/appcompat/widget/Toolbar;->OooOoOO:Landroid/view/View;

    instance-of v0, p1, Lcom/ninja/engine/o0ooo0O;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/ninja/engine/o0ooo0O;

    invoke-interface {p1}, Lcom/ninja/engine/o0ooo0O;->OooO0oo()V

    :cond_0
    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    iget-object v0, p1, Landroidx/appcompat/widget/Toolbar;->OooOoOO:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    iget-object v0, p1, Landroidx/appcompat/widget/Toolbar;->OooOoO:Landroid/widget/ImageButton;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    const/4 v0, 0x0

    iput-object v0, p1, Landroidx/appcompat/widget/Toolbar;->OooOoOO:Landroid/view/View;

    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->OooO00o()V

    iput-object v0, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo00:Landroidx/appcompat/view/menu/OooO0oo;

    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    const/4 p1, 0x0

    invoke-virtual {p2, p1}, Landroidx/appcompat/view/menu/OooO0oo;->OooOo00(Z)V

    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->OoooOoO()V

    const/4 p1, 0x1

    return p1
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public OooO0oO(Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/view/menu/OooO0oo;)Z
    .locals 3

    .line 1
    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->OooO0oo()V

    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    iget-object p1, p1, Landroidx/appcompat/widget/Toolbar;->OooOoO:Landroid/widget/ImageButton;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    iget-object v0, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    if-eq p1, v0, :cond_1

    instance-of v1, p1, Landroid/view/ViewGroup;

    if-eqz v1, :cond_0

    check-cast p1, Landroid/view/ViewGroup;

    iget-object v0, v0, Landroidx/appcompat/widget/Toolbar;->OooOoO:Landroid/widget/ImageButton;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_0
    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    iget-object v0, p1, Landroidx/appcompat/widget/Toolbar;->OooOoO:Landroid/widget/ImageButton;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_1
    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p2}, Landroidx/appcompat/view/menu/OooO0oo;->getActionView()Landroid/view/View;

    move-result-object v0

    iput-object v0, p1, Landroidx/appcompat/widget/Toolbar;->OooOoOO:Landroid/view/View;

    iput-object p2, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo00:Landroidx/appcompat/view/menu/OooO0oo;

    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    iget-object p1, p1, Landroidx/appcompat/widget/Toolbar;->OooOoOO:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    iget-object v0, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    if-eq p1, v0, :cond_3

    instance-of v1, p1, Landroid/view/ViewGroup;

    if-eqz v1, :cond_2

    check-cast p1, Landroid/view/ViewGroup;

    iget-object v0, v0, Landroidx/appcompat/widget/Toolbar;->OooOoOO:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_2
    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->OooOOO()Landroidx/appcompat/widget/Toolbar$OooO0oO;

    move-result-object p1

    iget-object v0, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    iget v1, v0, Landroidx/appcompat/widget/Toolbar;->Oooo000:I

    and-int/lit8 v1, v1, 0x70

    const v2, 0x800003

    or-int/2addr v1, v2

    iput v1, p1, Lcom/ninja/engine/o000OO0O$OooO0O0;->OooO00o:I

    const/4 v1, 0x2

    iput v1, p1, Landroidx/appcompat/widget/Toolbar$OooO0oO;->OooO0O0:I

    iget-object v0, v0, Landroidx/appcompat/widget/Toolbar;->OooOoOO:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    iget-object v0, p1, Landroidx/appcompat/widget/Toolbar;->OooOoOO:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_3
    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->Oooo0oo()V

    iget-object p1, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    const/4 p1, 0x1

    invoke-virtual {p2, p1}, Landroidx/appcompat/view/menu/OooO0oo;->OooOo00(Z)V

    iget-object p2, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    iget-object p2, p2, Landroidx/appcompat/widget/Toolbar;->OooOoOO:Landroid/view/View;

    instance-of v0, p2, Lcom/ninja/engine/o0ooo0O;

    if-eqz v0, :cond_4

    check-cast p2, Lcom/ninja/engine/o0ooo0O;

    invoke-interface {p2}, Lcom/ninja/engine/o0ooo0O;->OooO0OO()V

    :cond_4
    iget-object p2, p0, Landroidx/appcompat/widget/Toolbar$OooO0o;->OooOo0:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p2}, Landroidx/appcompat/widget/Toolbar;->OoooOoO()V

    return p1
.end method

.method public OooO0oo(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOO0(Landroid/os/Parcelable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOO0o(Landroidx/appcompat/view/menu/OooOOO0;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public OooOOO()Landroid/os/Parcelable;
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public OooOOO0(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/OooOO0O;
    .locals 0

    .line 1
    const/4 p1, 0x0

    return-object p1
.end method

.method public getId()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
