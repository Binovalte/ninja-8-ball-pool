.class public Landroidx/cardview/widget/CardView;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# static fields
.field public static final OooOoO:[I

.field public static final OooOoOO:Lcom/ninja/engine/o0o0O0O0;


# instance fields
.field public OooOOoo:Z

.field public final OooOo:Landroid/graphics/Rect;

.field public OooOo0:I

.field public OooOo00:Z

.field public OooOo0O:I

.field public final OooOo0o:Landroid/graphics/Rect;

.field public final OooOoO0:Lcom/ninja/engine/o0o0O0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const v0, 0x1010031

    filled-new-array {v0}, [I

    move-result-object v0

    sput-object v0, Landroidx/cardview/widget/CardView;->OooOoO:[I

    new-instance v0, Lcom/ninja/engine/o0o0O00O;

    invoke-direct {v0}, Lcom/ninja/engine/o0o0O00O;-><init>()V

    sput-object v0, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    invoke-interface {v0}, Lcom/ninja/engine/o0o0O0O0;->OooO0oo()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroidx/cardview/widget/CardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    sget v0, Lcom/ninja/engine/gk$OooO00o;->OooO0oO:I

    invoke-direct {p0, p1, p2, v0}, Landroidx/cardview/widget/CardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 9
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Landroidx/cardview/widget/CardView;->OooOo0o:Landroid/graphics/Rect;

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, p0, Landroidx/cardview/widget/CardView;->OooOo:Landroid/graphics/Rect;

    new-instance v3, Landroidx/cardview/widget/CardView$OooO00o;

    invoke-direct {v3, p0}, Landroidx/cardview/widget/CardView$OooO00o;-><init>(Landroidx/cardview/widget/CardView;)V

    iput-object v3, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    sget-object v1, Lcom/ninja/engine/gk$OooO0o0;->OooO00o:[I

    sget v2, Lcom/ninja/engine/gk$OooO0Oo;->OooO0O0:I

    invoke-virtual {p1, p2, v1, p3, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    sget p3, Lcom/ninja/engine/gk$OooO0o0;->OooO0Oo:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    const/4 v1, 0x0

    if-eqz p3, :cond_0

    sget p3, Lcom/ninja/engine/gk$OooO0o0;->OooO0Oo:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object p3

    :goto_0
    move-object v5, p3

    goto :goto_3

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p3

    sget-object v2, Landroidx/cardview/widget/CardView;->OooOoO:[I

    invoke-virtual {p3, v2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object p3

    invoke-virtual {p3, v1, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v2

    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    const/4 p3, 0x3

    new-array p3, p3, [F

    invoke-static {v2, p3}, Landroid/graphics/Color;->colorToHSV(I[F)V

    const/4 v2, 0x2

    aget p3, p3, v2

    const/high16 v2, 0x3f000000    # 0.5f

    cmpl-float p3, p3, v2

    if-lez p3, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    sget v2, Lcom/ninja/engine/gk$OooO0O0;->OooO0O0:I

    :goto_1
    invoke-virtual {p3, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result p3

    goto :goto_2

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    sget v2, Lcom/ninja/engine/gk$OooO0O0;->OooO00o:I

    goto :goto_1

    :goto_2
    invoke-static {p3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p3

    goto :goto_0

    :goto_3
    sget p3, Lcom/ninja/engine/gk$OooO0o0;->OooO0o0:I

    const/4 v2, 0x0

    invoke-virtual {p2, p3, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v6

    sget p3, Lcom/ninja/engine/gk$OooO0o0;->OooO0o:I

    invoke-virtual {p2, p3, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v7

    sget p3, Lcom/ninja/engine/gk$OooO0o0;->OooO0oO:I

    invoke-virtual {p2, p3, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p3

    sget v2, Lcom/ninja/engine/gk$OooO0o0;->OooO:I

    invoke-virtual {p2, v2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    iput-boolean v2, p0, Landroidx/cardview/widget/CardView;->OooOOoo:Z

    sget v2, Lcom/ninja/engine/gk$OooO0o0;->OooO0oo:I

    const/4 v4, 0x1

    invoke-virtual {p2, v2, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    iput-boolean v2, p0, Landroidx/cardview/widget/CardView;->OooOo00:Z

    sget v2, Lcom/ninja/engine/gk$OooO0o0;->OooOO0:I

    invoke-virtual {p2, v2, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    sget v4, Lcom/ninja/engine/gk$OooO0o0;->OooOO0o:I

    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    iput v4, v0, Landroid/graphics/Rect;->left:I

    sget v4, Lcom/ninja/engine/gk$OooO0o0;->OooOOO:I

    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    iput v4, v0, Landroid/graphics/Rect;->top:I

    sget v4, Lcom/ninja/engine/gk$OooO0o0;->OooOOO0:I

    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    iput v4, v0, Landroid/graphics/Rect;->right:I

    sget v4, Lcom/ninja/engine/gk$OooO0o0;->OooOO0O:I

    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v2

    iput v2, v0, Landroid/graphics/Rect;->bottom:I

    cmpl-float v0, v7, p3

    if-lez v0, :cond_2

    move v8, v7

    goto :goto_4

    :cond_2
    move v8, p3

    :goto_4
    sget p3, Lcom/ninja/engine/gk$OooO0o0;->OooO0O0:I

    invoke-virtual {p2, p3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Landroidx/cardview/widget/CardView;->OooOo0:I

    sget p3, Lcom/ninja/engine/gk$OooO0o0;->OooO0OO:I

    invoke-virtual {p2, p3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Landroidx/cardview/widget/CardView;->OooOo0O:I

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    sget-object v2, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    move-object v4, p1

    invoke-interface/range {v2 .. v8}, Lcom/ninja/engine/o0o0O0O0;->OooO0O0(Lcom/ninja/engine/o0o0O0;Landroid/content/Context;Landroid/content/res/ColorStateList;FFF)V

    return-void
.end method

.method public static synthetic OooO0o(Landroidx/cardview/widget/CardView;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setMinimumWidth(I)V

    return-void
.end method

.method public static synthetic OooO0o0(Landroidx/cardview/widget/CardView;IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    return-void
.end method

.method public static synthetic OooO0oO(Landroidx/cardview/widget/CardView;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setMinimumHeight(I)V

    return-void
.end method


# virtual methods
.method public OooO0oo(IIII)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/cardview/widget/CardView;->OooOo0o:Landroid/graphics/Rect;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    sget-object p1, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    iget-object p2, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {p1, p2}, Lcom/ninja/engine/o0o0O0O0;->OooOO0o(Lcom/ninja/engine/o0o0O0;)V

    return-void
.end method

.method public getCardBackgroundColor()Landroid/content/res/ColorStateList;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    sget-object v0, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    iget-object v1, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {v0, v1}, Lcom/ninja/engine/o0o0O0O0;->OooO0o(Lcom/ninja/engine/o0o0O0;)Landroid/content/res/ColorStateList;

    move-result-object v0

    return-object v0
.end method

.method public getCardElevation()F
    .locals 2

    sget-object v0, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    iget-object v1, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {v0, v1}, Lcom/ninja/engine/o0o0O0O0;->OooOO0(Lcom/ninja/engine/o0o0O0;)F

    move-result v0

    return v0
.end method

.method public getContentPaddingBottom()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    iget-object v0, p0, Landroidx/cardview/widget/CardView;->OooOo0o:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    return v0
.end method

.method public getContentPaddingLeft()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    iget-object v0, p0, Landroidx/cardview/widget/CardView;->OooOo0o:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->left:I

    return v0
.end method

.method public getContentPaddingRight()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    iget-object v0, p0, Landroidx/cardview/widget/CardView;->OooOo0o:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->right:I

    return v0
.end method

.method public getContentPaddingTop()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    iget-object v0, p0, Landroidx/cardview/widget/CardView;->OooOo0o:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->top:I

    return v0
.end method

.method public getMaxCardElevation()F
    .locals 2

    sget-object v0, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    iget-object v1, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {v0, v1}, Lcom/ninja/engine/o0o0O0O0;->OooO0oO(Lcom/ninja/engine/o0o0O0;)F

    move-result v0

    return v0
.end method

.method public getPreventCornerOverlap()Z
    .locals 1

    iget-boolean v0, p0, Landroidx/cardview/widget/CardView;->OooOo00:Z

    return v0
.end method

.method public getRadius()F
    .locals 2

    sget-object v0, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    iget-object v1, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {v0, v1}, Lcom/ninja/engine/o0o0O0O0;->OooOOO(Lcom/ninja/engine/o0o0O0;)F

    move-result v0

    return v0
.end method

.method public getUseCompatPadding()Z
    .locals 1

    iget-boolean v0, p0, Landroidx/cardview/widget/CardView;->OooOOoo:Z

    return v0
.end method

.method public onMeasure(II)V
    .locals 6

    sget-object v0, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    instance-of v1, v0, Lcom/ninja/engine/o0o0O00O;

    if-nez v1, :cond_2

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v1

    const/high16 v2, 0x40000000    # 2.0f

    const/high16 v3, -0x80000000

    if-eq v1, v3, :cond_0

    if-eq v1, v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v4, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {v0, v4}, Lcom/ninja/engine/o0o0O0O0;->OooO0Oo(Lcom/ninja/engine/o0o0O0;)F

    move-result v4

    float-to-double v4, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v4

    double-to-int v4, v4

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    invoke-static {v4, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-static {p1, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    :goto_0
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v1

    if-eq v1, v3, :cond_1

    if-eq v1, v2, :cond_1

    goto :goto_1

    :cond_1
    iget-object v2, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {v0, v2}, Lcom/ninja/engine/o0o0O0O0;->OooO0OO(Lcom/ninja/engine/o0o0O0;)F

    move-result v0

    float-to-double v2, v0

    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v2

    double-to-int v0, v2

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-static {p2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    :cond_2
    :goto_1
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    return-void
.end method

.method public setCardBackgroundColor(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    sget-object v0, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    iget-object v1, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Lcom/ninja/engine/o0o0O0O0;->OooOO0O(Lcom/ninja/engine/o0o0O0;Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setCardBackgroundColor(Landroid/content/res/ColorStateList;)V
    .locals 2
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    sget-object v0, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    iget-object v1, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {v0, v1, p1}, Lcom/ninja/engine/o0o0O0O0;->OooOO0O(Lcom/ninja/engine/o0o0O0;Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setCardElevation(F)V
    .locals 2

    sget-object v0, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    iget-object v1, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {v0, v1, p1}, Lcom/ninja/engine/o0o0O0O0;->OooO0o0(Lcom/ninja/engine/o0o0O0;F)V

    return-void
.end method

.method public setMaxCardElevation(F)V
    .locals 2

    sget-object v0, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    iget-object v1, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {v0, v1, p1}, Lcom/ninja/engine/o0o0O0O0;->OooO(Lcom/ninja/engine/o0o0O0;F)V

    return-void
.end method

.method public setMinimumHeight(I)V
    .locals 0

    iput p1, p0, Landroidx/cardview/widget/CardView;->OooOo0O:I

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setMinimumHeight(I)V

    return-void
.end method

.method public setMinimumWidth(I)V
    .locals 0

    iput p1, p0, Landroidx/cardview/widget/CardView;->OooOo0:I

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setMinimumWidth(I)V

    return-void
.end method

.method public setPadding(IIII)V
    .locals 0

    return-void
.end method

.method public setPaddingRelative(IIII)V
    .locals 0

    return-void
.end method

.method public setPreventCornerOverlap(Z)V
    .locals 1

    iget-boolean v0, p0, Landroidx/cardview/widget/CardView;->OooOo00:Z

    if-eq p1, v0, :cond_0

    iput-boolean p1, p0, Landroidx/cardview/widget/CardView;->OooOo00:Z

    sget-object p1, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    iget-object v0, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {p1, v0}, Lcom/ninja/engine/o0o0O0O0;->OooO00o(Lcom/ninja/engine/o0o0O0;)V

    :cond_0
    return-void
.end method

.method public setRadius(F)V
    .locals 2

    sget-object v0, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    iget-object v1, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {v0, v1, p1}, Lcom/ninja/engine/o0o0O0O0;->OooOOO0(Lcom/ninja/engine/o0o0O0;F)V

    return-void
.end method

.method public setUseCompatPadding(Z)V
    .locals 1

    iget-boolean v0, p0, Landroidx/cardview/widget/CardView;->OooOOoo:Z

    if-eq v0, p1, :cond_0

    iput-boolean p1, p0, Landroidx/cardview/widget/CardView;->OooOOoo:Z

    sget-object p1, Landroidx/cardview/widget/CardView;->OooOoOO:Lcom/ninja/engine/o0o0O0O0;

    iget-object v0, p0, Landroidx/cardview/widget/CardView;->OooOoO0:Lcom/ninja/engine/o0o0O0;

    invoke-interface {p1, v0}, Lcom/ninja/engine/o0o0O0O0;->OooOOOO(Lcom/ninja/engine/o0o0O0;)V

    :cond_0
    return-void
.end method
