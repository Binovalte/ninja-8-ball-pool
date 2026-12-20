.class public Landroidx/viewpager2/widget/ViewPager2$OooOO0o;
.super Landroidx/viewpager2/widget/ViewPager2$OooO0o0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/viewpager2/widget/ViewPager2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooOO0o"
.end annotation


# instance fields
.field public final OooO0O0:Lcom/ninja/engine/o0000o;

.field public final OooO0OO:Lcom/ninja/engine/o0000o;

.field public OooO0Oo:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

.field public final synthetic OooO0o0:Landroidx/viewpager2/widget/ViewPager2;


# direct methods
.method public constructor <init>(Landroidx/viewpager2/widget/ViewPager2;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroidx/viewpager2/widget/ViewPager2$OooO0o0;-><init>(Landroidx/viewpager2/widget/ViewPager2;Landroidx/viewpager2/widget/ViewPager2$OooO00o;)V

    new-instance p1, Landroidx/viewpager2/widget/ViewPager2$OooOO0o$OooO00o;

    invoke-direct {p1, p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o$OooO00o;-><init>(Landroidx/viewpager2/widget/ViewPager2$OooOO0o;)V

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0O0:Lcom/ninja/engine/o0000o;

    new-instance p1, Landroidx/viewpager2/widget/ViewPager2$OooOO0o$OooO0O0;

    invoke-direct {p1, p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o$OooO0O0;-><init>(Landroidx/viewpager2/widget/ViewPager2$OooOO0o;)V

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0OO:Lcom/ninja/engine/o0000o;

    return-void
.end method


# virtual methods
.method public OooO(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/o0000OOO;->o000oooO(Landroid/view/accessibility/AccessibilityNodeInfo;)Lcom/ninja/engine/o0000OOO;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooOo0(Lcom/ninja/engine/o0000OOO;)V

    invoke-virtual {p0, p1}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooOo0o(Lcom/ninja/engine/o0000OOO;)V

    return-void
.end method

.method public OooO00o()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public OooO0OO(ILandroid/os/Bundle;)Z
    .locals 0

    .line 1
    const/16 p2, 0x2000

    if-eq p1, p2, :cond_1

    const/16 p2, 0x1000

    if-ne p1, p2, :cond_0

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

.method public OooO0o(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "*>;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0Oo:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->Oooo0(Landroidx/recyclerview/widget/RecyclerView$OooOO0;)V

    :cond_0
    return-void
.end method

.method public OooO0o0(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooOoO0()V

    if-eqz p1, :cond_0

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0Oo:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$OooOO0;)V

    :cond_0
    return-void
.end method

.method public OooO0oO()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO00o()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "androidx.viewpager.widget.ViewPager"

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0
.end method

.method public OooO0oo(Landroidx/viewpager2/widget/OooO00o;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0
    .param p1    # Landroidx/viewpager2/widget/OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x2

    invoke-virtual {p2, p1}, Landroid/view/View;->setImportantForAccessibility(I)V

    new-instance p1, Landroidx/viewpager2/widget/ViewPager2$OooOO0o$OooO0OO;

    invoke-direct {p1, p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o$OooO0OO;-><init>(Landroidx/viewpager2/widget/ViewPager2$OooOO0o;)V

    iput-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0Oo:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {p1}, Landroid/view/View;->getImportantForAccessibility()I

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Landroid/view/View;->setImportantForAccessibility(I)V

    :cond_0
    return-void
.end method

.method public OooOO0O(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooOo0O(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooOOO()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooOoO0()V

    return-void
.end method

.method public OooOOO0(ILandroid/os/Bundle;)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0OO(ILandroid/os/Bundle;)Z

    move-result p2

    if-eqz p2, :cond_1

    const/16 p2, 0x2000

    const/4 v0, 0x1

    if-ne p1, p2, :cond_0

    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    move-result p1

    sub-int/2addr p1, v0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    move-result p1

    add-int/2addr p1, v0

    :goto_0
    invoke-virtual {p0, p1}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooOo(I)V

    return v0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1
.end method

.method public OooOOOo(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1
    .param p1    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setSource(Landroid/view/View;)V

    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0oO()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public OooOOo()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooOoO0()V

    return-void
.end method

.method public OooOOo0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooOoO0()V

    return-void
.end method

.method public OooOOoo()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooOoO0()V

    return-void
.end method

.method public OooOo(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->OooOO0o()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Landroidx/viewpager2/widget/ViewPager2;->OooOo00(IZ)V

    :cond_0
    return-void
.end method

.method public final OooOo0(Lcom/ninja/engine/o0000OOO;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getOrientation()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-ne v0, v2, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    move v2, v0

    .line 30
    const/4 v0, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    .line 33
    .line 34
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v0, 0x0

    .line 44
    const/4 v2, 0x0

    .line 45
    :goto_0
    invoke-static {v2, v0, v1, v1}, Lcom/ninja/engine/o0000OOO$OooO0o;->OooO0oo(IIZI)Lcom/ninja/engine/o0000OOO$OooO0o;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o0000oo0(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public OooOo00()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooOoO0()V

    return-void
.end method

.method public final OooOo0O(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 9

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getOrientation()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    .line 12
    .line 13
    iget-object v0, v0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    move v3, v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v3, 0x0

    .line 22
    :goto_0
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getOrientation()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    .line 31
    .line 32
    iget-object v0, v0, Landroidx/viewpager2/widget/ViewPager2;->OooOoO0:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    move v5, v2

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v5, 0x0

    .line 41
    :goto_1
    const/4 v7, 0x0

    .line 42
    const/4 v8, 0x0

    .line 43
    const/4 v4, 0x1

    .line 44
    const/4 v6, 0x1

    .line 45
    invoke-static/range {v3 .. v8}, Lcom/ninja/engine/o0000OOO$OooO0oO;->OooOO0(IIIIZZ)Lcom/ninja/engine/o0000OOO$OooO0oO;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o0000ooO(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final OooOo0o(Lcom/ninja/engine/o0000OOO;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_4

    .line 15
    .line 16
    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroidx/viewpager2/widget/ViewPager2;->OooOO0o()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    .line 26
    .line 27
    iget v1, v1, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    .line 28
    .line 29
    if-lez v1, :cond_2

    .line 30
    .line 31
    const/16 v1, 0x2000

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Lcom/ninja/engine/o0000OOO;->OooO00o(I)V

    .line 34
    .line 35
    .line 36
    :cond_2
    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    .line 37
    .line 38
    iget v1, v1, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    .line 39
    .line 40
    const/4 v2, 0x1

    .line 41
    sub-int/2addr v0, v2

    .line 42
    if-ge v1, v0, :cond_3

    .line 43
    .line 44
    const/16 v0, 0x1000

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->OooO00o(I)V

    .line 47
    .line 48
    .line 49
    :cond_3
    invoke-virtual {p1, v2}, Lcom/ninja/engine/o0000OOO;->oooo00o(Z)V

    .line 50
    .line 51
    .line 52
    :cond_4
    :goto_0
    return-void
.end method

.method public OooOoO0()V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    const v1, 0x1020048

    invoke-static {v0, v1}, Lcom/ninja/engine/jG;->o000O0Oo(Landroid/view/View;I)V

    const v2, 0x1020049

    invoke-static {v0, v2}, Lcom/ninja/engine/jG;->o000O0Oo(Landroid/view/View;I)V

    const v3, 0x1020046

    invoke-static {v0, v3}, Lcom/ninja/engine/jG;->o000O0Oo(Landroid/view/View;I)V

    const v4, 0x1020047

    invoke-static {v0, v4}, Lcom/ninja/engine/jG;->o000O0Oo(Landroid/view/View;I)V

    iget-object v5, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v5}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object v5

    if-nez v5, :cond_0

    return-void

    :cond_0
    iget-object v5, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v5}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    move-result v5

    if-nez v5, :cond_1

    return-void

    :cond_1
    iget-object v6, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v6}, Landroidx/viewpager2/widget/ViewPager2;->OooOO0o()Z

    move-result v6

    if-nez v6, :cond_2

    return-void

    :cond_2
    iget-object v6, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v6}, Landroidx/viewpager2/widget/ViewPager2;->getOrientation()I

    move-result v6

    const/4 v7, 0x0

    if-nez v6, :cond_6

    iget-object v3, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v3}, Landroidx/viewpager2/widget/ViewPager2;->OooOO0O()Z

    move-result v3

    if-eqz v3, :cond_3

    const v4, 0x1020048

    goto :goto_0

    :cond_3
    const v4, 0x1020049

    :goto_0
    if-eqz v3, :cond_4

    const v1, 0x1020049

    :cond_4
    iget-object v2, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    iget v2, v2, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    add-int/lit8 v5, v5, -0x1

    if-ge v2, v5, :cond_5

    new-instance v2, Lcom/ninja/engine/o0000OOO$OooO00o;

    invoke-direct {v2, v4, v7}, Lcom/ninja/engine/o0000OOO$OooO00o;-><init>(ILjava/lang/CharSequence;)V

    iget-object v3, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0O0:Lcom/ninja/engine/o0000o;

    invoke-static {v0, v2, v7, v3}, Lcom/ninja/engine/jG;->o000O0o0(Landroid/view/View;Lcom/ninja/engine/o0000OOO$OooO00o;Ljava/lang/CharSequence;Lcom/ninja/engine/o0000o;)V

    :cond_5
    iget-object v2, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    iget v2, v2, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    if-lez v2, :cond_8

    new-instance v2, Lcom/ninja/engine/o0000OOO$OooO00o;

    invoke-direct {v2, v1, v7}, Lcom/ninja/engine/o0000OOO$OooO00o;-><init>(ILjava/lang/CharSequence;)V

    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0OO:Lcom/ninja/engine/o0000o;

    invoke-static {v0, v2, v7, v1}, Lcom/ninja/engine/jG;->o000O0o0(Landroid/view/View;Lcom/ninja/engine/o0000OOO$OooO00o;Ljava/lang/CharSequence;Lcom/ninja/engine/o0000o;)V

    goto :goto_1

    :cond_6
    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    iget v1, v1, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    add-int/lit8 v5, v5, -0x1

    if-ge v1, v5, :cond_7

    new-instance v1, Lcom/ninja/engine/o0000OOO$OooO00o;

    invoke-direct {v1, v4, v7}, Lcom/ninja/engine/o0000OOO$OooO00o;-><init>(ILjava/lang/CharSequence;)V

    iget-object v2, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0O0:Lcom/ninja/engine/o0000o;

    invoke-static {v0, v1, v7, v2}, Lcom/ninja/engine/jG;->o000O0o0(Landroid/view/View;Lcom/ninja/engine/o0000OOO$OooO00o;Ljava/lang/CharSequence;Lcom/ninja/engine/o0000o;)V

    :cond_7
    iget-object v1, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0o0:Landroidx/viewpager2/widget/ViewPager2;

    iget v1, v1, Landroidx/viewpager2/widget/ViewPager2;->OooOo0O:I

    if-lez v1, :cond_8

    new-instance v1, Lcom/ninja/engine/o0000OOO$OooO00o;

    invoke-direct {v1, v3, v7}, Lcom/ninja/engine/o0000OOO$OooO00o;-><init>(ILjava/lang/CharSequence;)V

    iget-object v2, p0, Landroidx/viewpager2/widget/ViewPager2$OooOO0o;->OooO0OO:Lcom/ninja/engine/o0000o;

    invoke-static {v0, v1, v7, v2}, Lcom/ninja/engine/jG;->o000O0o0(Landroid/view/View;Lcom/ninja/engine/o0000OOO$OooO00o;Ljava/lang/CharSequence;Lcom/ninja/engine/o0000o;)V

    :cond_8
    :goto_1
    return-void
.end method
