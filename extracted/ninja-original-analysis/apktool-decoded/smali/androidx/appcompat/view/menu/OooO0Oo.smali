.class public Landroidx/appcompat/view/menu/OooO0Oo;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# instance fields
.field public OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

.field public final OooOo:I

.field public OooOo0:Z

.field public OooOo00:I

.field public final OooOo0O:Z

.field public final OooOo0o:Landroid/view/LayoutInflater;


# direct methods
.method public constructor <init>(Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/LayoutInflater;ZI)V
    .locals 1

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo00:I

    iput-boolean p3, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo0O:Z

    iput-object p2, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo0o:Landroid/view/LayoutInflater;

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    iput p4, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo:I

    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0Oo;->OooO00o()V

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooOoO0()Landroidx/appcompat/view/menu/OooO0oo;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v1}, Landroidx/appcompat/view/menu/OooO0o0;->OooOoo()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/appcompat/view/menu/OooO0oo;

    if-ne v4, v0, :cond_0

    iput v3, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo00:I

    return-void

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, -0x1

    iput v0, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo00:I

    return-void
.end method

.method public OooO0O0()Landroidx/appcompat/view/menu/OooO0o0;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    return-object v0
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo0:Z

    return v0
.end method

.method public OooO0Oo(I)Landroidx/appcompat/view/menu/OooO0oo;
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo0O:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooOoo()Ljava/util/ArrayList;

    move-result-object v0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo00o()Ljava/util/ArrayList;

    move-result-object v0

    :goto_0
    iget v1, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo00:I

    if-ltz v1, :cond_1

    if-lt p1, v1, :cond_1

    add-int/lit8 p1, p1, 0x1

    :cond_1
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/view/menu/OooO0oo;

    return-object p1
.end method

.method public OooO0o0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo0:Z

    return-void
.end method

.method public getCount()I
    .locals 2

    iget-boolean v0, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo0O:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooOoo()Ljava/util/ArrayList;

    move-result-object v0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo00o()Ljava/util/ArrayList;

    move-result-object v0

    :goto_0
    iget v1, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo00:I

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-gez v1, :cond_1

    return v0

    :cond_1
    add-int/lit8 v0, v0, -0x1

    return v0
.end method

.method public bridge synthetic getItem(I)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    invoke-virtual {p0, p1}, Landroidx/appcompat/view/menu/OooO0Oo;->OooO0Oo(I)Landroidx/appcompat/view/menu/OooO0oo;

    move-result-object p1

    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 5

    const/4 v0, 0x0

    if-nez p2, :cond_0

    iget-object p2, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo0o:Landroid/view/LayoutInflater;

    iget v1, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo:I

    invoke-virtual {p2, v1, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    :cond_0
    invoke-virtual {p0, p1}, Landroidx/appcompat/view/menu/OooO0Oo;->OooO0Oo(I)Landroidx/appcompat/view/menu/OooO0oo;

    move-result-object p3

    invoke-virtual {p3}, Landroidx/appcompat/view/menu/OooO0oo;->getGroupId()I

    move-result p3

    add-int/lit8 v1, p1, -0x1

    if-ltz v1, :cond_1

    invoke-virtual {p0, v1}, Landroidx/appcompat/view/menu/OooO0Oo;->OooO0Oo(I)Landroidx/appcompat/view/menu/OooO0oo;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/appcompat/view/menu/OooO0oo;->getGroupId()I

    move-result v1

    goto :goto_0

    :cond_1
    move v1, p3

    :goto_0
    move-object v2, p2

    check-cast v2, Landroidx/appcompat/view/menu/ListMenuItemView;

    iget-object v3, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOOoo:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v3}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo0O0()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    if-eq p3, v1, :cond_2

    const/4 p3, 0x1

    goto :goto_1

    :cond_2
    const/4 p3, 0x0

    :goto_1
    invoke-virtual {v2, p3}, Landroidx/appcompat/view/menu/ListMenuItemView;->setGroupDividerEnabled(Z)V

    move-object p3, p2

    check-cast p3, Landroidx/appcompat/view/menu/OooOO0O$OooO00o;

    iget-boolean v1, p0, Landroidx/appcompat/view/menu/OooO0Oo;->OooOo0:Z

    if-eqz v1, :cond_3

    invoke-virtual {v2, v4}, Landroidx/appcompat/view/menu/ListMenuItemView;->setForceShowIcon(Z)V

    :cond_3
    invoke-virtual {p0, p1}, Landroidx/appcompat/view/menu/OooO0Oo;->OooO0Oo(I)Landroidx/appcompat/view/menu/OooO0oo;

    move-result-object p1

    invoke-interface {p3, p1, v0}, Landroidx/appcompat/view/menu/OooOO0O$OooO00o;->OooO0oO(Landroidx/appcompat/view/menu/OooO0oo;I)V

    return-object p2
.end method

.method public notifyDataSetChanged()V
    .locals 0

    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0Oo;->OooO00o()V

    invoke-super {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    return-void
.end method
