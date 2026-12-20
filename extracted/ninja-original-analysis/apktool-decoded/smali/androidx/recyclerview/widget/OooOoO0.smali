.class public abstract Landroidx/recyclerview/widget/OooOoO0;
.super Landroidx/recyclerview/widget/RecyclerView$OooOOoo;
.source "SourceFile"


# static fields
.field public static final OooO0Oo:F = 100.0f


# instance fields
.field public OooO00o:Landroidx/recyclerview/widget/RecyclerView;

.field public OooO0O0:Landroid/widget/Scroller;

.field public final OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooOo0;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOoo;-><init>()V

    new-instance v0, Landroidx/recyclerview/widget/OooOoO0$OooO00o;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/OooOoO0$OooO00o;-><init>(Landroidx/recyclerview/widget/OooOoO0;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooOo0;

    return-void
.end method


# virtual methods
.method public abstract OooO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;II)I
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation
.end method

.method public OooO00o(II)Z
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-object v2, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object v2

    if-nez v2, :cond_1

    return v1

    :cond_1
    iget-object v2, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getMinFlingVelocity()I

    move-result v2

    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    move-result v3

    if-gt v3, v2, :cond_2

    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result v3

    if-le v3, v2, :cond_3

    :cond_2
    invoke-virtual {p0, v0, p1, p2}, Landroidx/recyclerview/widget/OooOoO0;->OooOO0O(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;II)Z

    move-result p1

    if-eqz p1, :cond_3

    const/4 v1, 0x1

    :cond_3
    return v1
.end method

.method public OooO0O0(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOoO0;->OooO0oO()V

    :cond_1
    iput-object p1, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOoO0;->OooOO0()V

    new-instance p1, Landroid/widget/Scroller;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    invoke-direct {p1, v0, v1}, Landroid/widget/Scroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO0O0:Landroid/widget/Scroller;

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOoO0;->OooOO0o()V

    :cond_2
    return-void
.end method

.method public abstract OooO0OO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Landroid/view/View;)[I
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end method

.method public OooO0Oo(II)[I
    .locals 9
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO0O0:Landroid/widget/Scroller;

    const/high16 v7, -0x80000000

    const v8, 0x7fffffff

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/high16 v5, -0x80000000

    const v6, 0x7fffffff

    move v3, p1

    move v4, p2

    invoke-virtual/range {v0 .. v8}, Landroid/widget/Scroller;->fling(IIIIIIII)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO0O0:Landroid/widget/Scroller;

    invoke-virtual {p1}, Landroid/widget/Scroller;->getFinalX()I

    move-result p1

    iget-object p2, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO0O0:Landroid/widget/Scroller;

    invoke-virtual {p2}, Landroid/widget/Scroller;->getFinalY()I

    move-result p2

    filled-new-array {p1, p2}, [I

    move-result-object p1

    return-object p1
.end method

.method public OooO0o(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOOOO;
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    instance-of p1, p1, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO0O0;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance p1, Landroidx/recyclerview/widget/OooOoO0$OooO0O0;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p1, p0, v0}, Landroidx/recyclerview/widget/OooOoO0$OooO0O0;-><init>(Landroidx/recyclerview/widget/OooOoO0;Landroid/content/Context;)V

    return-object p1
.end method

.method public OooO0o0(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/RecyclerView$OooOoo;
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOoO0;->OooO0o(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOOOO;

    move-result-object p1

    return-object p1
.end method

.method public final OooO0oO()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooOo0;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->o000OO00(Landroidx/recyclerview/widget/RecyclerView$OooOo0;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnFlingListener(Landroidx/recyclerview/widget/RecyclerView$OooOOoo;)V

    return-void
.end method

.method public abstract OooO0oo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroid/view/View;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end method

.method public final OooOO0()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getOnFlingListener()Landroidx/recyclerview/widget/RecyclerView$OooOOoo;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooOo0;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->OooOo00(Landroidx/recyclerview/widget/RecyclerView$OooOo0;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->setOnFlingListener(Landroidx/recyclerview/widget/RecyclerView$OooOOoo;)V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "An instance of OnFlingListener already set."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final OooOO0O(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;II)Z
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO0O0;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOoO0;->OooO0o0(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/RecyclerView$OooOoo;

    move-result-object v0

    if-nez v0, :cond_1

    return v1

    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/recyclerview/widget/OooOoO0;->OooO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;II)I

    move-result p2

    const/4 p3, -0x1

    if-ne p2, p3, :cond_2

    return v1

    :cond_2
    invoke-virtual {v0, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;->OooOOo0(I)V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000oo0o(Landroidx/recyclerview/widget/RecyclerView$OooOoo;)V

    const/4 p1, 0x1

    return p1
.end method

.method public OooOO0o()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    move-result-object v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/OooOoO0;->OooO0oo(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_2

    return-void

    :cond_2
    invoke-virtual {p0, v0, v1}, Landroidx/recyclerview/widget/OooOoO0;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Landroid/view/View;)[I

    move-result-object v0

    const/4 v1, 0x0

    aget v1, v0, v1

    const/4 v2, 0x1

    if-nez v1, :cond_3

    aget v3, v0, v2

    if-eqz v3, :cond_4

    :cond_3
    iget-object v3, p0, Landroidx/recyclerview/widget/OooOoO0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView;

    aget v0, v0, v2

    invoke-virtual {v3, v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->o000o000(II)V

    :cond_4
    return-void
.end method
