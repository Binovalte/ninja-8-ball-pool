.class public Landroidx/viewpager2/widget/ViewPager2$OooO0oo;
.super Landroidx/recyclerview/widget/LinearLayoutManager;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/viewpager2/widget/ViewPager2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0oo"
.end annotation


# instance fields
.field public final synthetic Oooo0oo:Landroidx/viewpager2/widget/ViewPager2;


# direct methods
.method public constructor <init>(Landroidx/viewpager2/widget/ViewPager2;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0oo;->Oooo0oo:Landroidx/viewpager2/widget/ViewPager2;

    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public o0000o(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Lcom/ninja/engine/o0000OOO;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000o(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Lcom/ninja/engine/o0000OOO;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0oo;->Oooo0oo:Landroidx/viewpager2/widget/ViewPager2;

    .line 5
    .line 6
    iget-object p1, p1, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    .line 7
    .line 8
    invoke-virtual {p1, p3}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooOO0(Lcom/ninja/engine/o0000OOO;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public o0000oOo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0oo;->Oooo0oo:Landroidx/viewpager2/widget/ViewPager2;

    .line 2
    .line 3
    iget-object p1, p1, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    .line 4
    .line 5
    invoke-virtual {p1, p3, p4}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooOO0O(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public o000O0oo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;ILandroid/os/Bundle;)Z
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0oo;->Oooo0oo:Landroidx/viewpager2/widget/ViewPager2;

    iget-object v0, v0, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {v0, p3}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooO0O0(I)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0oo;->Oooo0oo:Landroidx/viewpager2/widget/ViewPager2;

    iget-object p1, p1, Landroidx/viewpager2/widget/ViewPager2;->Oooo0o0:Landroidx/viewpager2/widget/ViewPager2$OooO0o0;

    invoke-virtual {p1, p3}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;->OooOO0o(I)Z

    move-result p1

    return p1

    :cond_0
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000O0oo(Landroidx/recyclerview/widget/RecyclerView$OooOo;Landroidx/recyclerview/widget/RecyclerView$OooOooO;ILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method

.method public o000Ooo0(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public o000ooOO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;[I)V
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0oo;->Oooo0oo:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getOffscreenPageLimit()I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->o000ooOO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;[I)V

    return-void

    :cond_0
    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooO0oo;->Oooo0oo:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->getPageSize()I

    move-result p1

    mul-int p1, p1, v0

    const/4 v0, 0x0

    aput p1, p2, v0

    const/4 v0, 0x1

    aput p1, p2, v0

    return-void
.end method
