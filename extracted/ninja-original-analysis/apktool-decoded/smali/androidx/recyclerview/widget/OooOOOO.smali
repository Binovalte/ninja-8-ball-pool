.class public Landroidx/recyclerview/widget/OooOOOO;
.super Landroidx/recyclerview/widget/RecyclerView$OooOoo;
.source "SourceFile"


# static fields
.field public static final OooOOo:F = 25.0f

.field public static final OooOOo0:Z = false

.field public static final OooOOoo:I = 0x2710

.field public static final OooOo0:I = 0x1

.field public static final OooOo00:I = -0x1

.field public static final OooOo0O:I = 0x0

.field public static final OooOo0o:F = 1.2f


# instance fields
.field public final OooO:Landroid/view/animation/LinearInterpolator;

.field public final OooOO0:Landroid/view/animation/DecelerateInterpolator;

.field public OooOO0O:Landroid/graphics/PointF;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation
.end field

.field public final OooOO0o:Landroid/util/DisplayMetrics;

.field public OooOOO:F

.field public OooOOO0:Z

.field public OooOOOO:I

.field public OooOOOo:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;-><init>()V

    new-instance v0, Landroid/view/animation/LinearInterpolator;

    invoke-direct {v0}, Landroid/view/animation/LinearInterpolator;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooO:Landroid/view/animation/LinearInterpolator;

    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOO0:Landroid/view/animation/DecelerateInterpolator;

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOO0:Z

    iput v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOO:I

    iput v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOo:I

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOO0o:Landroid/util/DisplayMetrics;

    return-void
.end method


# virtual methods
.method public OooOOO()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOOO0(IILandroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;->OooO0OO()I

    move-result p3

    if-nez p3, :cond_0

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;->OooOOoo()V

    return-void

    :cond_0
    iget p3, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOO:I

    invoke-virtual {p0, p3, p1}, Landroidx/recyclerview/widget/OooOOOO;->OooOoO(II)I

    move-result p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOO:I

    iget p1, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOo:I

    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/OooOOOO;->OooOoO(II)I

    move-result p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOo:I

    iget p2, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOO:I

    if-nez p2, :cond_1

    if-nez p1, :cond_1

    invoke-virtual {p0, p4}, Landroidx/recyclerview/widget/OooOOOO;->OooOooO(Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;)V

    :cond_1
    return-void
.end method

.method public OooOOOO()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOo:I

    iput v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOO:I

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOO0O:Landroid/graphics/PointF;

    return-void
.end method

.method public OooOOOo(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$OooOooO;Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOOOO;->OooOoOO()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/OooOOOO;->OooOo0(Landroid/view/View;I)I

    move-result p2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOOOO;->OooOoo()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Landroidx/recyclerview/widget/OooOOOO;->OooOo0O(Landroid/view/View;I)I

    move-result p1

    mul-int v0, p2, p2

    mul-int v1, p1, p1

    add-int/2addr v0, v1

    int-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    double-to-int v0, v0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/OooOOOO;->OooOo(I)I

    move-result v0

    if-lez v0, :cond_0

    neg-int p2, p2

    neg-int p1, p1

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOO0:Landroid/view/animation/DecelerateInterpolator;

    invoke-virtual {p3, p2, p1, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooOO0o(IIILandroid/view/animation/Interpolator;)V

    :cond_0
    return-void
.end method

.method public OooOo(I)I
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOOOO;->OooOoO0(I)I

    move-result p1

    int-to-double v0, p1

    const-wide v2, 0x3fd57a786c22680aL    # 0.3356

    div-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-int p1, v0

    return p1
.end method

.method public OooOo0(Landroid/view/View;I)I
    .locals 10
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;->OooO0o0()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOOoo()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooooO0(Landroid/view/View;)I

    move-result v2

    iget v3, v1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    sub-int v5, v2, v3

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Oooooo0(Landroid/view/View;)I

    move-result p1

    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int v6, p1, v1

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0o()I

    move-result v7

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000()I

    move-result p1

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0O()I

    move-result v0

    sub-int v8, p1, v0

    move-object v4, p0

    move v9, p2

    invoke-virtual/range {v4 .. v9}, Landroidx/recyclerview/widget/OooOOOO;->OooOo00(IIIII)I

    move-result p1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public OooOo00(IIIII)I
    .locals 1

    .line 1
    const/4 v0, -0x1

    if-eq p5, v0, :cond_4

    if-eqz p5, :cond_1

    const/4 p1, 0x1

    if-ne p5, p1, :cond_0

    sub-int/2addr p4, p2

    return p4

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    sub-int/2addr p3, p1

    if-lez p3, :cond_2

    return p3

    :cond_2
    sub-int/2addr p4, p2

    if-gez p4, :cond_3

    return p4

    :cond_3
    const/4 p1, 0x0

    return p1

    :cond_4
    sub-int/2addr p3, p1

    return p3
.end method

.method public OooOo0O(Landroid/view/View;I)I
    .locals 10
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;->OooO0o0()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooOo00()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Oooooo(Landroid/view/View;)I

    move-result v2

    iget v3, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    sub-int v5, v2, v3

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Ooooo00(Landroid/view/View;)I

    move-result p1

    iget v1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int v6, p1, v1

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0ooOOo()I

    move-result v7

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Ooooooo()I

    move-result p1

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00ooo()I

    move-result v0

    sub-int v8, p1, v0

    move-object v4, p0

    move v9, p2

    invoke-virtual/range {v4 .. v9}, Landroidx/recyclerview/widget/OooOOOO;->OooOo00(IIIII)I

    move-result p1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public OooOo0o(Landroid/util/DisplayMetrics;)F
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    iget p1, p1, Landroid/util/DisplayMetrics;->densityDpi:I

    int-to-float p1, p1

    const/high16 v0, 0x41c80000    # 25.0f

    div-float/2addr v0, p1

    return v0
.end method

.method public final OooOoO(II)I
    .locals 0

    .line 1
    sub-int p2, p1, p2

    mul-int p1, p1, p2

    if-gtz p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    return p2
.end method

.method public OooOoO0(I)I
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result p1

    int-to-float p1, p1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOOOO;->OooOoo0()F

    move-result v0

    mul-float p1, p1, v0

    float-to-double v0, p1

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-int p1, v0

    return p1
.end method

.method public OooOoOO()I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOO0O:Landroid/graphics/PointF;

    if-eqz v0, :cond_2

    iget v0, v0, Landroid/graphics/PointF;->x:F

    const/4 v1, 0x0

    cmpl-float v2, v0, v1

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    cmpl-float v0, v0, v1

    if-lez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, -0x1

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method public OooOoo()I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOO0O:Landroid/graphics/PointF;

    if-eqz v0, :cond_2

    iget v0, v0, Landroid/graphics/PointF;->y:F

    const/4 v1, 0x0

    cmpl-float v2, v0, v1

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    cmpl-float v0, v0, v1

    if-lez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, -0x1

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method public final OooOoo0()F
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOO0:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOO0o:Landroid/util/DisplayMetrics;

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/OooOOOO;->OooOo0o(Landroid/util/DisplayMetrics;)F

    move-result v0

    iput v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOO:F

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOO0:Z

    :cond_0
    iget v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOO:F

    return v0
.end method

.method public OooOooO(Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;->OooO0o()I

    move-result v0

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;->OooO00o(I)Landroid/graphics/PointF;

    move-result-object v0

    if-eqz v0, :cond_1

    iget v1, v0, Landroid/graphics/PointF;->x:F

    const/4 v2, 0x0

    cmpl-float v1, v1, v2

    if-nez v1, :cond_0

    iget v1, v0, Landroid/graphics/PointF;->y:F

    cmpl-float v1, v1, v2

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;->OooOO0(Landroid/graphics/PointF;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOO0O:Landroid/graphics/PointF;

    iget v1, v0, Landroid/graphics/PointF;->x:F

    const v2, 0x461c4000    # 10000.0f

    mul-float v1, v1, v2

    float-to-int v1, v1

    iput v1, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOO:I

    iget v0, v0, Landroid/graphics/PointF;->y:F

    mul-float v0, v0, v2

    float-to-int v0, v0

    iput v0, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOo:I

    const/16 v0, 0x2710

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/OooOOOO;->OooOoO0(I)I

    move-result v0

    iget v1, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOO:I

    int-to-float v1, v1

    const v2, 0x3f99999a    # 1.2f

    mul-float v1, v1, v2

    float-to-int v1, v1

    iget v3, p0, Landroidx/recyclerview/widget/OooOOOO;->OooOOOo:I

    int-to-float v3, v3

    mul-float v3, v3, v2

    float-to-int v3, v3

    int-to-float v0, v0

    mul-float v0, v0, v2

    float-to-int v0, v0

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOOOO;->OooO:Landroid/view/animation/LinearInterpolator;

    invoke-virtual {p1, v1, v3, v0, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooOO0o(IIILandroid/view/animation/Interpolator;)V

    return-void

    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;->OooO0o()I

    move-result v0

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o(I)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo;->OooOOoo()V

    return-void
.end method
