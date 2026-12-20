.class public abstract Landroidx/appcompat/view/menu/OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooOO0;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# instance fields
.field public OooOOoo:Landroid/content/Context;

.field public OooOo:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

.field public OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

.field public OooOo00:Landroid/content/Context;

.field public OooOo0O:Landroid/view/LayoutInflater;

.field public OooOo0o:Landroid/view/LayoutInflater;

.field public OooOoO:I

.field public OooOoO0:I

.field public OooOoOO:Landroidx/appcompat/view/menu/OooOO0O;

.field public OooOoo0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOOoo:Landroid/content/Context;

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo0O:Landroid/view/LayoutInflater;

    iput p2, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOoO0:I

    iput p3, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOoO:I

    return-void
.end method


# virtual methods
.method public OooO(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo00:Landroid/content/Context;

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo0o:Landroid/view/LayoutInflater;

    iput-object p2, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    return-void
.end method

.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V

    :cond_0
    return-void
.end method

.method public OooO0OO(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOoOO:Landroidx/appcompat/view/menu/OooOO0O;

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    return-void
.end method

.method public OooO0Oo(Z)V
    .locals 9

    .line 1
    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOoOO:Landroidx/appcompat/view/menu/OooOO0O;

    check-cast p1, Landroid/view/ViewGroup;

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooOo0()V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo00o()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    if-ge v3, v2, :cond_5

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/appcompat/view/menu/OooO0oo;

    invoke-virtual {p0, v4, v5}, Landroidx/appcompat/view/menu/OooO00o;->OooOo00(ILandroidx/appcompat/view/menu/OooO0oo;)Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-virtual {p1, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    instance-of v7, v6, Landroidx/appcompat/view/menu/OooOO0O$OooO00o;

    if-eqz v7, :cond_1

    move-object v7, v6

    check-cast v7, Landroidx/appcompat/view/menu/OooOO0O$OooO00o;

    invoke-interface {v7}, Landroidx/appcompat/view/menu/OooOO0O$OooO00o;->getItemData()Landroidx/appcompat/view/menu/OooO0oo;

    move-result-object v7

    goto :goto_1

    :cond_1
    const/4 v7, 0x0

    :goto_1
    invoke-virtual {p0, v5, v6, p1}, Landroidx/appcompat/view/menu/OooO00o;->OooOOo(Landroidx/appcompat/view/menu/OooO0oo;Landroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v8

    if-eq v5, v7, :cond_2

    invoke-virtual {v8, v1}, Landroid/view/View;->setPressed(Z)V

    invoke-virtual {v8}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    :cond_2
    if-eq v8, v6, :cond_3

    invoke-virtual {p0, v8, v4}, Landroidx/appcompat/view/menu/OooO00o;->OooO0OO(Landroid/view/View;I)V

    :cond_3
    add-int/lit8 v4, v4, 0x1

    :cond_4
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_5
    move v1, v4

    :cond_6
    :goto_2
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    if-ge v1, v0, :cond_7

    invoke-virtual {p0, p1, v1}, Landroidx/appcompat/view/menu/OooO00o;->OooOOOo(Landroid/view/ViewGroup;I)Z

    move-result v0

    if-nez v0, :cond_6

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_7
    return-void
.end method

.method public OooO0o(Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/view/menu/OooO0oo;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public OooO0oO(Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/view/menu/OooO0oo;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public OooO0oo(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    return-void
.end method

.method public abstract OooOO0O(Landroidx/appcompat/view/menu/OooO0oo;Landroidx/appcompat/view/menu/OooOO0O$OooO00o;)V
.end method

.method public OooOO0o(Landroidx/appcompat/view/menu/OooOOO0;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    :goto_0
    invoke-interface {v0, p1}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0OO(Landroidx/appcompat/view/menu/OooO0o0;)Z

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public OooOOO0(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/OooOO0O;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOoOO:Landroidx/appcompat/view/menu/OooOO0O;

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo0O:Landroid/view/LayoutInflater;

    iget v1, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOoO0:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/view/menu/OooOO0O;

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOoOO:Landroidx/appcompat/view/menu/OooOO0O;

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-interface {p1, v0}, Landroidx/appcompat/view/menu/OooOO0O;->OooO0o0(Landroidx/appcompat/view/menu/OooO0o0;)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroidx/appcompat/view/menu/OooO00o;->OooO0Oo(Z)V

    :cond_0
    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOoOO:Landroidx/appcompat/view/menu/OooOO0O;

    return-object p1
.end method

.method public OooOOOO(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/OooOO0O$OooO00o;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo0O:Landroid/view/LayoutInflater;

    iget v1, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOoO:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/view/menu/OooOO0O$OooO00o;

    return-object p1
.end method

.method public OooOOOo(Landroid/view/ViewGroup;I)Z
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->removeViewAt(I)V

    const/4 p1, 0x1

    return p1
.end method

.method public OooOOo(Landroidx/appcompat/view/menu/OooO0oo;Landroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 1

    .line 1
    instance-of v0, p2, Landroidx/appcompat/view/menu/OooOO0O$OooO00o;

    if-eqz v0, :cond_0

    check-cast p2, Landroidx/appcompat/view/menu/OooOO0O$OooO00o;

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p3}, Landroidx/appcompat/view/menu/OooO00o;->OooOOOO(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/OooOO0O$OooO00o;

    move-result-object p2

    :goto_0
    invoke-virtual {p0, p1, p2}, Landroidx/appcompat/view/menu/OooO00o;->OooOO0O(Landroidx/appcompat/view/menu/OooO0oo;Landroidx/appcompat/view/menu/OooOO0O$OooO00o;)V

    check-cast p2, Landroid/view/View;

    return-object p2
.end method

.method public OooOOo0()Landroidx/appcompat/view/menu/OooOO0$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOo:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    return-object v0
.end method

.method public OooOOoo(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOoo0:I

    return-void
.end method

.method public OooOo00(ILandroidx/appcompat/view/menu/OooO0oo;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    return p1
.end method

.method public getId()I
    .locals 1

    iget v0, p0, Landroidx/appcompat/view/menu/OooO00o;->OooOoo0:I

    return v0
.end method
