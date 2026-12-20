.class public final Landroidx/viewpager2/widget/OooO0Oo;
.super Landroidx/viewpager2/widget/ViewPager2$OooOO0;
.source "SourceFile"


# instance fields
.field public final OooO00o:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public OooO0O0:Landroidx/viewpager2/widget/ViewPager2$OooOOO0;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/LinearLayoutManager;)V
    .locals 0

    invoke-direct {p0}, Landroidx/viewpager2/widget/ViewPager2$OooOO0;-><init>()V

    iput-object p1, p0, Landroidx/viewpager2/widget/OooO0Oo;->OooO00o:Landroidx/recyclerview/widget/LinearLayoutManager;

    return-void
.end method


# virtual methods
.method public OooO00o(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0O0(IFI)V
    .locals 5

    .line 1
    const/4 p3, 0x1

    const/4 v0, 0x0

    iget-object v1, p0, Landroidx/viewpager2/widget/OooO0Oo;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2$OooOOO0;

    if-nez v1, :cond_0

    return-void

    :cond_0
    neg-float p2, p2

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Landroidx/viewpager2/widget/OooO0Oo;->OooO00o:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v2

    if-ge v1, v2, :cond_2

    iget-object v2, p0, Landroidx/viewpager2/widget/OooO0Oo;->OooO00o:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_1

    iget-object v3, p0, Landroidx/viewpager2/widget/OooO0Oo;->OooO00o:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOoO(Landroid/view/View;)I

    move-result v3

    sub-int/2addr v3, p1

    int-to-float v3, v3

    add-float/2addr v3, p2

    iget-object v4, p0, Landroidx/viewpager2/widget/OooO0Oo;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2$OooOOO0;

    invoke-interface {v4, v2, v3}, Landroidx/viewpager2/widget/ViewPager2$OooOOO0;->OooO00o(Landroid/view/View;F)V

    add-int/2addr v1, p3

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    sget-object p2, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget-object v2, p0, Landroidx/viewpager2/widget/OooO0Oo;->OooO00o:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oOoO()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x2

    new-array v3, v3, [Ljava/lang/Object;

    aput-object v1, v3, v0

    aput-object v2, v3, p3

    const-string p3, "LayoutManager returned a null child at pos %d/%d while transforming pages"

    invoke-static {p2, p3, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    return-void
.end method

.method public OooO0OO(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0Oo()Landroidx/viewpager2/widget/ViewPager2$OooOOO0;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/OooO0Oo;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2$OooOOO0;

    return-object v0
.end method

.method public OooO0o0(Landroidx/viewpager2/widget/ViewPager2$OooOOO0;)V
    .locals 0
    .param p1    # Landroidx/viewpager2/widget/ViewPager2$OooOOO0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Landroidx/viewpager2/widget/OooO0Oo;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2$OooOOO0;

    return-void
.end method
