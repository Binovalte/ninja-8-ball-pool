.class public Lcom/ninja/engine/o0o0O0oo$OooO00o;
.super Landroidx/recyclerview/widget/OooOOOO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0o0O0oo;->OooO0o0(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/RecyclerView$OooOoo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOo:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

.field public final synthetic OooOoO0:Lcom/ninja/engine/o0o0O0oo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0o0O0oo;Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0o0O0oo$OooO00o;->OooOoO0:Lcom/ninja/engine/o0o0O0oo;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/ninja/engine/o0o0O0oo$OooO00o;->OooOo:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    .line 4
    .line 5
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/OooOOOO;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooOOOo(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;)V
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/o0o0O0oo$OooO00o;->OooOoO0:Lcom/ninja/engine/o0o0O0oo;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/ninja/engine/o0o0O0oo;->OooOOO0(Lcom/ninja/engine/o0o0O0oo;)Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/ninja/engine/o0o0O0oo$OooO00o;->OooOoO0:Lcom/ninja/engine/o0o0O0oo;

    .line 10
    .line 11
    invoke-static {p2}, Lcom/ninja/engine/o0o0O0oo;->OooOOO0(Lcom/ninja/engine/o0o0O0oo;)Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-static {p2, v0, p1, v1}, Lcom/ninja/engine/o0o0O0oo;->OooOOO(Lcom/ninja/engine/o0o0O0oo;Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Landroid/view/View;Z)[I

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const/4 p2, 0x0

    .line 25
    aget p2, p1, p2

    .line 26
    .line 27
    aget p1, p1, v1

    .line 28
    .line 29
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/OooOOOO;->OooOo(I)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-lez v0, :cond_0

    .line 46
    .line 47
    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOO0:Landroid/view/animation/DecelerateInterpolator;

    .line 48
    .line 49
    invoke-virtual {p3, p2, p1, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooOO0o(IIILandroid/view/animation/Interpolator;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    return-void
.end method

.method public OooOo0o(Landroid/util/DisplayMetrics;)F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0O0oo$OooO00o;->OooOo:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOo00()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget p1, p1, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 8
    .line 9
    int-to-float p1, p1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/high16 v0, 0x42480000    # 50.0f

    .line 13
    .line 14
    :goto_0
    div-float/2addr v0, p1

    .line 15
    return v0

    .line 16
    :cond_0
    const/high16 v0, 0x42c80000    # 100.0f

    .line 17
    .line 18
    goto :goto_0
.end method
