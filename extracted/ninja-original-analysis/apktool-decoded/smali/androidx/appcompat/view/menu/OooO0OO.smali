.class public Landroidx/appcompat/view/menu/OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooOO0;
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/appcompat/view/menu/OooO0OO$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOoo:Ljava/lang/String; = "ListMenuPresenter"

.field public static final OooOooO:Ljava/lang/String; = "android:menu:list"


# instance fields
.field public OooOOoo:Landroid/content/Context;

.field public OooOo:I

.field public OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

.field public OooOo00:Landroid/view/LayoutInflater;

.field public OooOo0O:Landroidx/appcompat/view/menu/ExpandedMenuView;

.field public OooOo0o:I

.field public OooOoO:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

.field public OooOoO0:I

.field public OooOoOO:Landroidx/appcompat/view/menu/OooO0OO$OooO00o;

.field public OooOoo0:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoO0:I

    iput p2, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    invoke-direct {p0, p2, v0}, Landroidx/appcompat/view/menu/OooO0OO;-><init>(II)V

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOOoo:Landroid/content/Context;

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo00:Landroid/view/LayoutInflater;

    return-void
.end method


# virtual methods
.method public OooO(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo:I

    if-eqz v0, :cond_0

    new-instance v0, Landroid/view/ContextThemeWrapper;

    iget v1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo:I

    invoke-direct {v0, p1, v1}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOOoo:Landroid/content/Context;

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo00:Landroid/view/LayoutInflater;

    goto :goto_1

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOOoo:Landroid/content/Context;

    if-eqz v0, :cond_1

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOOoo:Landroid/content/Context;

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo00:Landroid/view/LayoutInflater;

    if-nez v0, :cond_1

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    goto :goto_0

    :cond_1
    :goto_1
    iput-object p2, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoOO:Landroidx/appcompat/view/menu/OooO0OO$OooO00o;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0OO$OooO00o;->notifyDataSetChanged()V

    :cond_2
    return-void
.end method

.method public OooO00o()Landroid/widget/ListAdapter;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoOO:Landroidx/appcompat/view/menu/OooO0OO$OooO00o;

    if-nez v0, :cond_0

    new-instance v0, Landroidx/appcompat/view/menu/OooO0OO$OooO00o;

    invoke-direct {v0, p0}, Landroidx/appcompat/view/menu/OooO0OO$OooO00o;-><init>(Landroidx/appcompat/view/menu/OooO0OO;)V

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoOO:Landroidx/appcompat/view/menu/OooO0OO$OooO00o;

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoOO:Landroidx/appcompat/view/menu/OooO0OO$OooO00o;

    return-object v0
.end method

.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoO:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V

    :cond_0
    return-void
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0o:I

    return v0
.end method

.method public OooO0Oo(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoOO:Landroidx/appcompat/view/menu/OooO0OO$OooO00o;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0OO$OooO00o;->notifyDataSetChanged()V

    :cond_0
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
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoO:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    return-void
.end method

.method public OooOO0(Landroid/os/Parcelable;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/os/Bundle;

    invoke-virtual {p0, p1}, Landroidx/appcompat/view/menu/OooO0OO;->OooOO0O(Landroid/os/Bundle;)V

    return-void
.end method

.method public OooOO0O(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "android:menu:list"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0O:Landroidx/appcompat/view/menu/ExpandedMenuView;

    invoke-virtual {v0, p1}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    :cond_0
    return-void
.end method

.method public OooOO0o(Landroidx/appcompat/view/menu/OooOOO0;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0o0;->hasVisibleItems()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    new-instance v0, Landroidx/appcompat/view/menu/OooO0o;

    invoke-direct {v0, p1}, Landroidx/appcompat/view/menu/OooO0o;-><init>(Landroidx/appcompat/view/menu/OooO0o0;)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/appcompat/view/menu/OooO0o;->OooO0o0(Landroid/os/IBinder;)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoO:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0OO(Landroidx/appcompat/view/menu/OooO0o0;)Z

    :cond_1
    const/4 p1, 0x1

    return p1
.end method

.method public OooOOO()Landroid/os/Parcelable;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0O:Landroidx/appcompat/view/menu/ExpandedMenuView;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {p0, v0}, Landroidx/appcompat/view/menu/OooO0OO;->OooOOOO(Landroid/os/Bundle;)V

    return-object v0
.end method

.method public OooOOO0(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/OooOO0O;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0O:Landroidx/appcompat/view/menu/ExpandedMenuView;

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo00:Landroid/view/LayoutInflater;

    sget v1, Lcom/ninja/engine/yj$OooOO0;->OooOOO:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/view/menu/ExpandedMenuView;

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0O:Landroidx/appcompat/view/menu/ExpandedMenuView;

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoOO:Landroidx/appcompat/view/menu/OooO0OO$OooO00o;

    if-nez p1, :cond_0

    new-instance p1, Landroidx/appcompat/view/menu/OooO0OO$OooO00o;

    invoke-direct {p1, p0}, Landroidx/appcompat/view/menu/OooO0OO$OooO00o;-><init>(Landroidx/appcompat/view/menu/OooO0OO;)V

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoOO:Landroidx/appcompat/view/menu/OooO0OO$OooO00o;

    :cond_0
    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0O:Landroidx/appcompat/view/menu/ExpandedMenuView;

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoOO:Landroidx/appcompat/view/menu/OooO0OO$OooO00o;

    invoke-virtual {p1, v0}, Landroid/widget/AbsListView;->setAdapter(Landroid/widget/ListAdapter;)V

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0O:Landroidx/appcompat/view/menu/ExpandedMenuView;

    invoke-virtual {p1, p0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    :cond_1
    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0O:Landroidx/appcompat/view/menu/ExpandedMenuView;

    return-object p1
.end method

.method public OooOOOO(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0O:Landroidx/appcompat/view/menu/ExpandedMenuView;

    if-eqz v1, :cond_0

    invoke-virtual {v1, v0}, Landroid/view/View;->saveHierarchyState(Landroid/util/SparseArray;)V

    :cond_0
    const-string v1, "android:menu:list"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    return-void
.end method

.method public OooOOOo(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoo0:I

    return-void
.end method

.method public OooOOo0(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0o:I

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0O:Landroidx/appcompat/view/menu/ExpandedMenuView;

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroidx/appcompat/view/menu/OooO0OO;->OooO0Oo(Z)V

    :cond_0
    return-void
.end method

.method public getId()I
    .locals 1

    iget v0, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoo0:I

    return v0
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    iget-object p2, p0, Landroidx/appcompat/view/menu/OooO0OO;->OooOoOO:Landroidx/appcompat/view/menu/OooO0OO$OooO00o;

    invoke-virtual {p2, p3}, Landroidx/appcompat/view/menu/OooO0OO$OooO00o;->OooO0O0(I)Landroidx/appcompat/view/menu/OooO0oo;

    move-result-object p2

    const/4 p3, 0x0

    invoke-virtual {p1, p2, p0, p3}, Landroidx/appcompat/view/menu/OooO0o0;->OoooO00(Landroid/view/MenuItem;Landroidx/appcompat/view/menu/OooOO0;I)Z

    return-void
.end method
