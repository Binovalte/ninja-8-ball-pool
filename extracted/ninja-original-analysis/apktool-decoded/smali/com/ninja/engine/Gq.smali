.class public Lcom/ninja/engine/Gq;
.super Landroid/view/ViewGroup;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Gq$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nShadowView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShadowView.kt\ncom/loopeer/shadow/ShadowView\n*L\n1#1,482:1\n*E\n"
.end annotation


# instance fields
.field public final OooOOoo:I

.field public final OooOo:Landroid/graphics/Rect;

.field public OooOo0:I

.field public OooOo00:I

.field public OooOo0O:Landroid/graphics/drawable/Drawable;

.field public final OooOo0o:Landroid/graphics/Rect;

.field public OooOoO:Z

.field public OooOoO0:I

.field public OooOoOO:Z

.field public OooOoo:I

.field public final OooOoo0:Landroid/graphics/Paint;

.field public OooOooO:I

.field public OooOooo:I

.field public Oooo:I

.field public Oooo0:F

.field public Oooo000:F

.field public Oooo00O:F

.field public Oooo00o:F

.field public Oooo0O0:F

.field public Oooo0OO:F

.field public Oooo0o:I

.field public Oooo0o0:F

.field public Oooo0oO:I

.field public Oooo0oo:I

.field public OoooO00:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    .line 1
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/Gq;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    .line 2
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/Gq;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const v0, 0x800033

    iput v0, p0, Lcom/ninja/engine/Gq;->OooOOoo:I

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/Gq;->OooOo00:I

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, p0, Lcom/ninja/engine/Gq;->OooOo0o:Landroid/graphics/Rect;

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, p0, Lcom/ninja/engine/Gq;->OooOo:Landroid/graphics/Rect;

    const/16 v1, 0x77

    iput v1, p0, Lcom/ninja/engine/Gq;->OooOoO0:I

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/ninja/engine/Gq;->OooOoO:Z

    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    iput-object v2, p0, Lcom/ninja/engine/Gq;->OooOoo0:Landroid/graphics/Paint;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    sget-object v4, Lcom/ninja/engine/ek$OooOO0o;->o00ooOo:[I

    const/4 v5, 0x0

    invoke-virtual {v3, p2, v4, p3, v5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    sget p3, Lcom/ninja/engine/ek$OooOO0o;->o00oooOo:I

    if-nez p1, :cond_0

    invoke-static {}, Lcom/ninja/engine/ooooo0;->Oooo0o0()V

    :cond_0
    sget v3, Lcom/ninja/engine/ek$OooO0Oo;->o0ooOOo:I

    invoke-static {p1, v3}, Lcom/ninja/engine/oO0O0oO;->OooO0oO(Landroid/content/Context;I)I

    move-result v3

    invoke-virtual {p2, p3, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/ninja/engine/Gq;->setShadowColor(I)V

    sget p3, Lcom/ninja/engine/ek$OooOO0o;->o00oooOO:I

    sget v3, Lcom/ninja/engine/ek$OooO0Oo;->o0ooOoO:I

    invoke-static {p1, v3}, Lcom/ninja/engine/oO0O0oO;->OooO0oO(Landroid/content/Context;I)I

    move-result p1

    invoke-virtual {p2, p3, p1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setForegroundColor(I)V

    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o00ooOoo:I

    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setBackgroundClr(I)V

    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o00oooo0:I

    const/4 p3, 0x0

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setShadowDx(F)V

    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o00oooo:I

    const/high16 p3, 0x3f800000    # 1.0f

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setShadowDy(F)V

    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o0O0000o:I

    iget p3, p0, Lcom/ninja/engine/Gq;->OooOo0:I

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    int-to-float p1, p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setShadowRadius(F)V

    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o00ooOoO:I

    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setForeground(Landroid/graphics/drawable/Drawable;)V

    :cond_1
    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o00ooooO:I

    iget p3, p0, Lcom/ninja/engine/Gq;->OooOo00:I

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    if-ltz p1, :cond_2

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setShadowMarginTop(I)V

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setShadowMarginLeft(I)V

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setShadowMarginRight(I)V

    :goto_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setShadowMarginBottom(I)V

    goto :goto_1

    :cond_2
    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o0O0000O:I

    iget p3, p0, Lcom/ninja/engine/Gq;->OooOo0:I

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setShadowMarginTop(I)V

    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o0:I

    iget p3, p0, Lcom/ninja/engine/Gq;->OooOo0:I

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setShadowMarginLeft(I)V

    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o0O00000:I

    iget p3, p0, Lcom/ninja/engine/Gq;->OooOo0:I

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setShadowMarginRight(I)V

    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o00ooooo:I

    iget p3, p0, Lcom/ninja/engine/Gq;->OooOo0:I

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    goto :goto_0

    :goto_1
    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o00ooo00:I

    iget p3, p0, Lcom/ninja/engine/Gq;->OooOo00:I

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    int-to-float p1, p1

    int-to-float p3, v5

    cmpl-float p3, p1, p3

    if-ltz p3, :cond_3

    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0:F

    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0O0:F

    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0OO:F

    :goto_2
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0o0:F

    goto :goto_3

    :cond_3
    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o00ooo0o:I

    iget p3, p0, Lcom/ninja/engine/Gq;->OooOo0:I

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0:F

    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o00oooO:I

    iget p3, p0, Lcom/ninja/engine/Gq;->OooOo0:I

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0O0:F

    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o00ooo0:I

    iget p3, p0, Lcom/ninja/engine/Gq;->OooOo0:I

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0OO:F

    sget p1, Lcom/ninja/engine/ek$OooOO0o;->o00ooo0O:I

    iget p3, p0, Lcom/ninja/engine/Gq;->OooOo0:I

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    int-to-float p1, p1

    goto :goto_2

    :goto_3
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    iget p1, p0, Lcom/ninja/engine/Gq;->OooOooo:I

    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    const/4 p1, 0x0

    invoke-virtual {p0, v1, p1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    invoke-virtual {p0, v5}, Landroid/view/View;->setWillNotDraw(Z)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/ninja/engine/oOO000oo;)V
    .locals 0
    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 4
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/Gq;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method private final getPaddingBottomWithForeground()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final getPaddingTopWithForeground()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private final getShadowMarginMax()F
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo0oO:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/Gq;->Oooo0o:I

    .line 4
    .line 5
    iget v2, p0, Lcom/ninja/engine/Gq;->Oooo0oo:I

    .line 6
    .line 7
    iget v3, p0, Lcom/ninja/engine/Gq;->Oooo:I

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [I

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lcom/ninja/engine/o0OoOoOo;->o000oo00([I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    int-to-float v0, v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    return v0
.end method


# virtual methods
.method public final OooO()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Gq;->getShadowRadius()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/ninja/engine/Gq;->Oooo00O:F

    .line 6
    .line 7
    iget v2, p0, Lcom/ninja/engine/Gq;->Oooo00o:F

    .line 8
    .line 9
    iget v3, p0, Lcom/ninja/engine/Gq;->OooOoo:I

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/ninja/engine/Gq;->OooOO0(FFFI)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OoooO00:Ljava/util/HashMap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OooO0O0(I)Landroid/view/View;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OoooO00:Ljava/util/HashMap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/Gq;->OoooO00:Ljava/util/HashMap;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OoooO00:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/view/View;

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/ninja/engine/Gq;->OoooO00:Ljava/util/HashMap;

    .line 31
    .line 32
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    :cond_1
    return-object v0
.end method

.method public final OooO0OO(Landroid/graphics/Canvas;)V
    .locals 7
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/ninja/engine/Gq;->OooOoOO:Z

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput-boolean v1, p0, Lcom/ninja/engine/Gq;->OooOoOO:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getRight()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    sub-int/2addr v2, v3

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    sub-int/2addr v3, v4

    .line 30
    iget-boolean v4, p0, Lcom/ninja/engine/Gq;->OooOoO:Z

    .line 31
    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    iget-object v4, p0, Lcom/ninja/engine/Gq;->OooOo0o:Landroid/graphics/Rect;

    .line 35
    .line 36
    invoke-virtual {v4, v1, v1, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/Gq;->OooOo0o:Landroid/graphics/Rect;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    sub-int/2addr v2, v6

    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    sub-int/2addr v3, v6

    .line 60
    invoke-virtual {v1, v4, v5, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 61
    .line 62
    .line 63
    :goto_0
    iget v1, p0, Lcom/ninja/engine/Gq;->OooOoO0:I

    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    iget-object v4, p0, Lcom/ninja/engine/Gq;->OooOo0o:Landroid/graphics/Rect;

    .line 74
    .line 75
    iget-object v5, p0, Lcom/ninja/engine/Gq;->OooOo:Landroid/graphics/Rect;

    .line 76
    .line 77
    invoke-static {v1, v2, v3, v4, v5}, Landroid/view/Gravity;->apply(IIILandroid/graphics/Rect;Landroid/graphics/Rect;)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lcom/ninja/engine/Gq;->OooOo:Landroid/graphics/Rect;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 86
    .line 87
    .line 88
    :cond_2
    return-void
.end method

.method public OooO0Oo(Landroid/util/AttributeSet;)Lcom/ninja/engine/Gq$OooO00o;
    .locals 3
    .param p1    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "attrs"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/Gq$OooO00o;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "context"

    .line 13
    .line 14
    invoke-static {v1, v2}, Lcom/ninja/engine/ooooo0;->OooO0oo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/Gq$OooO00o;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final OooO0o(FFFF)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0:F

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/Gq;->Oooo0O0:F

    .line 4
    .line 5
    iput p3, p0, Lcom/ninja/engine/Gq;->Oooo0o0:F

    .line 6
    .line 7
    iput p4, p0, Lcom/ninja/engine/Gq;->Oooo0OO:F

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final OooO0o0(IIIIZ)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/Gq;->getPaddingLeftWithForeground()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    sub-int v3, p3, p1

    .line 12
    .line 13
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/Gq;->getPaddingRightWithForeground()I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    sub-int/2addr v3, v4

    .line 18
    invoke-direct/range {p0 .. p0}, Lcom/ninja/engine/Gq;->getPaddingTopWithForeground()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    sub-int v5, p4, p2

    .line 23
    .line 24
    invoke-direct/range {p0 .. p0}, Lcom/ninja/engine/Gq;->getPaddingBottomWithForeground()I

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    sub-int/2addr v5, v6

    .line 29
    const/4 v6, 0x1

    .line 30
    sub-int/2addr v1, v6

    .line 31
    if-ltz v1, :cond_a

    .line 32
    .line 33
    const/4 v7, 0x0

    .line 34
    const/4 v8, 0x0

    .line 35
    :goto_0
    invoke-virtual {v0, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    const-string v10, "child"

    .line 40
    .line 41
    invoke-static {v9, v10}, Lcom/ninja/engine/ooooo0;->OooO0oo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v9}, Landroid/view/View;->getVisibility()I

    .line 45
    .line 46
    .line 47
    move-result v10

    .line 48
    const/16 v11, 0x8

    .line 49
    .line 50
    if-eq v10, v11, :cond_9

    .line 51
    .line 52
    invoke-virtual {v9}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 53
    .line 54
    .line 55
    move-result-object v10

    .line 56
    if-eqz v10, :cond_8

    .line 57
    .line 58
    check-cast v10, Lcom/ninja/engine/Gq$OooO00o;

    .line 59
    .line 60
    invoke-virtual {v9}, Landroid/view/View;->getMeasuredWidth()I

    .line 61
    .line 62
    .line 63
    move-result v11

    .line 64
    invoke-virtual {v9}, Landroid/view/View;->getMeasuredHeight()I

    .line 65
    .line 66
    .line 67
    move-result v12

    .line 68
    invoke-virtual {v10}, Lcom/ninja/engine/Gq$OooO00o;->OooO0O0()I

    .line 69
    .line 70
    .line 71
    move-result v13

    .line 72
    const/4 v14, -0x1

    .line 73
    if-ne v13, v14, :cond_0

    .line 74
    .line 75
    iget v13, v0, Lcom/ninja/engine/Gq;->OooOOoo:I

    .line 76
    .line 77
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getLayoutDirection()I

    .line 78
    .line 79
    .line 80
    move-result v14

    .line 81
    invoke-static {v13, v14}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 82
    .line 83
    .line 84
    move-result v14

    .line 85
    and-int/lit8 v13, v13, 0x70

    .line 86
    .line 87
    and-int/lit8 v14, v14, 0x7

    .line 88
    .line 89
    if-eq v14, v6, :cond_4

    .line 90
    .line 91
    const/4 v15, 0x3

    .line 92
    if-eq v14, v15, :cond_1

    .line 93
    .line 94
    const/4 v15, 0x5

    .line 95
    if-eq v14, v15, :cond_2

    .line 96
    .line 97
    :cond_1
    iget v14, v10, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 98
    .line 99
    add-int/2addr v14, v2

    .line 100
    iget v15, v0, Lcom/ninja/engine/Gq;->Oooo0oO:I

    .line 101
    .line 102
    add-int/2addr v14, v15

    .line 103
    goto :goto_2

    .line 104
    :cond_2
    if-nez p5, :cond_3

    .line 105
    .line 106
    sub-int v14, v3, v11

    .line 107
    .line 108
    iget v15, v10, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 109
    .line 110
    sub-int/2addr v14, v15

    .line 111
    goto :goto_1

    .line 112
    :cond_3
    const/4 v14, 0x0

    .line 113
    goto :goto_2

    .line 114
    :cond_4
    sub-int v14, v3, v2

    .line 115
    .line 116
    sub-int/2addr v14, v11

    .line 117
    div-int/lit8 v14, v14, 0x2

    .line 118
    .line 119
    add-int/2addr v14, v2

    .line 120
    iget v15, v10, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 121
    .line 122
    add-int/2addr v14, v15

    .line 123
    iget v15, v10, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 124
    .line 125
    sub-int/2addr v14, v15

    .line 126
    iget v15, v0, Lcom/ninja/engine/Gq;->Oooo0oO:I

    .line 127
    .line 128
    add-int/2addr v14, v15

    .line 129
    :goto_1
    iget v15, v0, Lcom/ninja/engine/Gq;->Oooo0oo:I

    .line 130
    .line 131
    sub-int/2addr v14, v15

    .line 132
    :goto_2
    const/16 v15, 0x10

    .line 133
    .line 134
    if-eq v13, v15, :cond_7

    .line 135
    .line 136
    const/16 v15, 0x30

    .line 137
    .line 138
    if-eq v13, v15, :cond_5

    .line 139
    .line 140
    const/16 v15, 0x50

    .line 141
    .line 142
    if-eq v13, v15, :cond_6

    .line 143
    .line 144
    :cond_5
    iget v10, v10, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 145
    .line 146
    add-int/2addr v10, v4

    .line 147
    iget v13, v0, Lcom/ninja/engine/Gq;->Oooo0o:I

    .line 148
    .line 149
    add-int/2addr v10, v13

    .line 150
    goto :goto_4

    .line 151
    :cond_6
    sub-int v13, v5, v12

    .line 152
    .line 153
    iget v10, v10, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 154
    .line 155
    sub-int/2addr v13, v10

    .line 156
    :goto_3
    iget v10, v0, Lcom/ninja/engine/Gq;->Oooo:I

    .line 157
    .line 158
    sub-int v10, v13, v10

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_7
    sub-int v13, v5, v4

    .line 162
    .line 163
    sub-int/2addr v13, v12

    .line 164
    div-int/lit8 v13, v13, 0x2

    .line 165
    .line 166
    add-int/2addr v13, v4

    .line 167
    iget v15, v10, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 168
    .line 169
    add-int/2addr v13, v15

    .line 170
    iget v10, v10, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 171
    .line 172
    sub-int/2addr v13, v10

    .line 173
    iget v10, v0, Lcom/ninja/engine/Gq;->Oooo0o:I

    .line 174
    .line 175
    add-int/2addr v13, v10

    .line 176
    goto :goto_3

    .line 177
    :goto_4
    add-int/2addr v11, v14

    .line 178
    add-int/2addr v12, v10

    .line 179
    invoke-virtual {v9, v14, v10, v11, v12}, Landroid/view/View;->layout(IIII)V

    .line 180
    .line 181
    .line 182
    goto :goto_5

    .line 183
    :cond_8
    new-instance v1, Lcom/ninja/engine/WB;

    .line 184
    .line 185
    const-string v2, "null cannot be cast to non-null type com.loopeer.shadow.ShadowView.LayoutParams"

    .line 186
    .line 187
    invoke-direct {v1, v2}, Lcom/ninja/engine/WB;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw v1

    .line 191
    :cond_9
    :goto_5
    if-eq v8, v1, :cond_a

    .line 192
    .line 193
    add-int/lit8 v8, v8, 0x1

    .line 194
    .line 195
    goto/16 :goto_0

    .line 196
    .line 197
    :cond_a
    return-void
.end method

.method public final OooO0oO(IIII)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->setShadowMarginLeft(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/ninja/engine/Gq;->setShadowMarginTop(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p3}, Lcom/ninja/engine/Gq;->setShadowMarginRight(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p4}, Lcom/ninja/engine/Gq;->setShadowMarginBottom(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final OooO0oo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    check-cast v0, Landroid/graphics/drawable/RippleDrawable;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lcom/ninja/engine/Gq;->OooOooO:I

    .line 8
    .line 9
    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/RippleDrawable;->setColor(Landroid/content/res/ColorStateList;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final OooOO0(FFFI)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OooOoo0:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 1
    .param p1    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of p1, p1, Lcom/ninja/engine/Gq$OooO00o;

    .line 7
    .line 8
    return p1
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 11
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->draw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    sget-object v2, Lcom/ninja/engine/br;->OooO00o:Lcom/ninja/engine/br;

    .line 18
    .line 19
    iget v3, p0, Lcom/ninja/engine/Gq;->Oooo0oO:I

    .line 20
    .line 21
    int-to-float v3, v3

    .line 22
    iget v4, p0, Lcom/ninja/engine/Gq;->Oooo0o:I

    .line 23
    .line 24
    int-to-float v4, v4

    .line 25
    iget v5, p0, Lcom/ninja/engine/Gq;->Oooo0oo:I

    .line 26
    .line 27
    sub-int/2addr v0, v5

    .line 28
    int-to-float v5, v0

    .line 29
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo:I

    .line 30
    .line 31
    sub-int/2addr v1, v0

    .line 32
    int-to-float v6, v1

    .line 33
    iget v7, p0, Lcom/ninja/engine/Gq;->Oooo0:F

    .line 34
    .line 35
    iget v8, p0, Lcom/ninja/engine/Gq;->Oooo0O0:F

    .line 36
    .line 37
    iget v9, p0, Lcom/ninja/engine/Gq;->Oooo0o0:F

    .line 38
    .line 39
    iget v10, p0, Lcom/ninja/engine/Gq;->Oooo0OO:F

    .line 40
    .line 41
    invoke-virtual/range {v2 .. v10}, Lcom/ninja/engine/br;->OooO00o(FFFFFFFF)Landroid/graphics/Path;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->OooO0OO(Landroid/graphics/Canvas;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public drawableHotspotChanged(FF)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->drawableHotspotChanged(FF)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public drawableStateChanged()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->drawableStateChanged()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Gq;->OooO0Oo(Landroid/util/AttributeSet;)Lcom/ninja/engine/Gq$OooO00o;

    move-result-object p1

    return-object p1
.end method

.method public generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1
    .param p1    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 2
    const-string v0, "lp"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/ninja/engine/Gq$OooO00o;

    invoke-direct {v0, p1}, Lcom/ninja/engine/Gq$OooO00o;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-class v0, Landroid/widget/FrameLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "FrameLayout::class.java.name"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooO0oo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final getBackgroundClr()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->OooOooo:I

    .line 2
    .line 3
    return v0
.end method

.method public final getCornerRadiusBL()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo0OO:F

    .line 2
    .line 3
    return v0
.end method

.method public final getCornerRadiusBR()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo0o0:F

    .line 2
    .line 3
    return v0
.end method

.method public final getCornerRadiusTL()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo0:F

    .line 2
    .line 3
    return v0
.end method

.method public final getCornerRadiusTR()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo0O0:F

    .line 2
    .line 3
    return v0
.end method

.method public getForeground()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getForegroundColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->OooOooO:I

    .line 2
    .line 3
    return v0
.end method

.method public getForegroundGravity()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->OooOoO0:I

    .line 2
    .line 3
    return v0
.end method

.method public final getPaddingLeftWithForeground()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final getPaddingRightWithForeground()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final getShadowColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->OooOoo:I

    .line 2
    .line 3
    return v0
.end method

.method public final getShadowDx()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo00O:F

    .line 2
    .line 3
    return v0
.end method

.method public final getShadowDy()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo00o:F

    .line 2
    .line 3
    return v0
.end method

.method public final getShadowMarginBottom()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo:I

    .line 2
    .line 3
    return v0
.end method

.method public final getShadowMarginLeft()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo0oO:I

    .line 2
    .line 3
    return v0
.end method

.method public final getShadowMarginRight()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo0oo:I

    .line 2
    .line 3
    return v0
.end method

.method public final getShadowMarginTop()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo0o:I

    .line 2
    .line 3
    return v0
.end method

.method public final getShadowRadius()F
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo000:F

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/Gq;->getShadowMarginMax()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    cmpl-float v0, v0, v1

    .line 8
    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/ninja/engine/Gq;->getShadowMarginMax()F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    cmpg-float v0, v0, v1

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-direct {p0}, Lcom/ninja/engine/Gq;->getShadowMarginMax()F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo000:F

    .line 26
    .line 27
    :goto_0
    return v0
.end method

.method public jumpDrawablesToCurrentState()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->jumpDrawablesToCurrentState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->jumpToCurrentState()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 11
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    sget-object v2, Lcom/ninja/engine/br;->OooO00o:Lcom/ninja/engine/br;

    .line 15
    .line 16
    iget v3, p0, Lcom/ninja/engine/Gq;->Oooo0oO:I

    .line 17
    .line 18
    int-to-float v3, v3

    .line 19
    iget v4, p0, Lcom/ninja/engine/Gq;->Oooo0o:I

    .line 20
    .line 21
    int-to-float v4, v4

    .line 22
    iget v5, p0, Lcom/ninja/engine/Gq;->Oooo0oo:I

    .line 23
    .line 24
    sub-int/2addr v0, v5

    .line 25
    int-to-float v5, v0

    .line 26
    iget v0, p0, Lcom/ninja/engine/Gq;->Oooo:I

    .line 27
    .line 28
    sub-int/2addr v1, v0

    .line 29
    int-to-float v6, v1

    .line 30
    iget v7, p0, Lcom/ninja/engine/Gq;->Oooo0:F

    .line 31
    .line 32
    iget v8, p0, Lcom/ninja/engine/Gq;->Oooo0O0:F

    .line 33
    .line 34
    iget v9, p0, Lcom/ninja/engine/Gq;->Oooo0o0:F

    .line 35
    .line 36
    iget v10, p0, Lcom/ninja/engine/Gq;->Oooo0OO:F

    .line 37
    .line 38
    invoke-virtual/range {v2 .. v10}, Lcom/ninja/engine/br;->OooO00o(FFFFFFFF)Landroid/graphics/Path;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object v1, p0, Lcom/ninja/engine/Gq;->OooOoo0:Landroid/graphics/Paint;

    .line 43
    .line 44
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 48
    .line 49
    .line 50
    :cond_0
    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 6

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v1, p2

    .line 4
    move v2, p3

    .line 5
    move v3, p4

    .line 6
    move v4, p5

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/Gq;->OooO0o0(IIIIZ)V

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iput-boolean p1, p0, Lcom/ninja/engine/Gq;->OooOoOO:Z

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onMeasure(II)V
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Landroid/view/View;->getDefaultSize(II)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-static {v0, p2}, Landroid/view/View;->getDefaultSize(II)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    invoke-virtual {p0, v1, v2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget v1, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    const/4 v3, -0x1

    .line 21
    if-ne v1, v3, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    iget v4, v4, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 31
    .line 32
    if-ne v4, v3, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v2, 0x0

    .line 36
    :goto_1
    const/high16 v3, 0x40000000    # 2.0f

    .line 37
    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    iget v5, p0, Lcom/ninja/engine/Gq;->Oooo0oo:I

    .line 45
    .line 46
    sub-int/2addr v4, v5

    .line 47
    iget v5, p0, Lcom/ninja/engine/Gq;->Oooo0oO:I

    .line 48
    .line 49
    sub-int/2addr v4, v5

    .line 50
    invoke-static {v4, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    move v4, p1

    .line 56
    :goto_2
    if-eqz v2, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    iget v6, p0, Lcom/ninja/engine/Gq;->Oooo0o:I

    .line 63
    .line 64
    sub-int/2addr v5, v6

    .line 65
    iget v6, p0, Lcom/ninja/engine/Gq;->Oooo:I

    .line 66
    .line 67
    sub-int/2addr v5, v6

    .line 68
    invoke-static {v5, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    goto :goto_3

    .line 73
    :cond_3
    move v3, p2

    .line 74
    :goto_3
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v11

    .line 78
    const-string v5, "child"

    .line 79
    .line 80
    invoke-static {v11, v5}, Lcom/ninja/engine/ooooo0;->OooO0oo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v11}, Landroid/view/View;->getVisibility()I

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    const/16 v6, 0x8

    .line 88
    .line 89
    if-eq v5, v6, :cond_7

    .line 90
    .line 91
    const/4 v8, 0x0

    .line 92
    const/4 v10, 0x0

    .line 93
    move-object v5, p0

    .line 94
    move-object v6, v11

    .line 95
    move v7, v4

    .line 96
    move v9, v3

    .line 97
    invoke-virtual/range {v5 .. v10}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v11}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    if-eqz v5, :cond_6

    .line 105
    .line 106
    check-cast v5, Lcom/ninja/engine/Gq$OooO00o;

    .line 107
    .line 108
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredWidth()I

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    if-eqz v1, :cond_4

    .line 113
    .line 114
    :goto_4
    iget v7, v5, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 115
    .line 116
    add-int/2addr v6, v7

    .line 117
    iget v7, v5, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 118
    .line 119
    add-int/2addr v6, v7

    .line 120
    invoke-static {v0, v6}, Ljava/lang/Math;->max(II)I

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    goto :goto_5

    .line 125
    :cond_4
    iget v7, p0, Lcom/ninja/engine/Gq;->Oooo0oO:I

    .line 126
    .line 127
    add-int/2addr v6, v7

    .line 128
    iget v7, p0, Lcom/ninja/engine/Gq;->Oooo0oo:I

    .line 129
    .line 130
    add-int/2addr v6, v7

    .line 131
    goto :goto_4

    .line 132
    :goto_5
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredHeight()I

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    if-eqz v2, :cond_5

    .line 137
    .line 138
    :goto_6
    iget v8, v5, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 139
    .line 140
    add-int/2addr v7, v8

    .line 141
    iget v5, v5, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 142
    .line 143
    add-int/2addr v7, v5

    .line 144
    invoke-static {v0, v7}, Ljava/lang/Math;->max(II)I

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    goto :goto_7

    .line 149
    :cond_5
    iget v8, p0, Lcom/ninja/engine/Gq;->Oooo0o:I

    .line 150
    .line 151
    add-int/2addr v7, v8

    .line 152
    iget v8, p0, Lcom/ninja/engine/Gq;->Oooo:I

    .line 153
    .line 154
    add-int/2addr v7, v8

    .line 155
    goto :goto_6

    .line 156
    :goto_7
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredState()I

    .line 157
    .line 158
    .line 159
    move-result v7

    .line 160
    invoke-static {v0, v7}, Landroid/view/View;->combineMeasuredStates(II)I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    move v12, v6

    .line 165
    move v6, v0

    .line 166
    move v0, v12

    .line 167
    goto :goto_8

    .line 168
    :cond_6
    new-instance p1, Lcom/ninja/engine/WB;

    .line 169
    .line 170
    const-string p2, "null cannot be cast to non-null type com.loopeer.shadow.ShadowView.LayoutParams"

    .line 171
    .line 172
    invoke-direct {p1, p2}, Lcom/ninja/engine/WB;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw p1

    .line 176
    :cond_7
    const/4 v5, 0x0

    .line 177
    const/4 v6, 0x0

    .line 178
    :goto_8
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 179
    .line 180
    .line 181
    move-result v7

    .line 182
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 183
    .line 184
    .line 185
    move-result v8

    .line 186
    add-int/2addr v7, v8

    .line 187
    add-int/2addr v0, v7

    .line 188
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 189
    .line 190
    .line 191
    move-result v7

    .line 192
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 193
    .line 194
    .line 195
    move-result v8

    .line 196
    add-int/2addr v7, v8

    .line 197
    add-int/2addr v5, v7

    .line 198
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 199
    .line 200
    .line 201
    move-result v7

    .line 202
    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    .line 207
    .line 208
    .line 209
    move-result v7

    .line 210
    invoke-static {v0, v7}, Ljava/lang/Math;->max(II)I

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    invoke-virtual {p0}, Lcom/ninja/engine/Gq;->getForeground()Landroid/graphics/drawable/Drawable;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    if-eqz v7, :cond_8

    .line 219
    .line 220
    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->getMinimumHeight()I

    .line 221
    .line 222
    .line 223
    move-result v8

    .line 224
    invoke-static {v5, v8}, Ljava/lang/Math;->max(II)I

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->getMinimumWidth()I

    .line 229
    .line 230
    .line 231
    move-result v7

    .line 232
    invoke-static {v0, v7}, Ljava/lang/Math;->max(II)I

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    :cond_8
    if-eqz v1, :cond_9

    .line 237
    .line 238
    goto :goto_9

    .line 239
    :cond_9
    move p1, v4

    .line 240
    :goto_9
    invoke-static {v0, p1, v6}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    if-eqz v2, :cond_a

    .line 245
    .line 246
    goto :goto_a

    .line 247
    :cond_a
    move p2, v3

    .line 248
    :goto_a
    shl-int/lit8 v0, v6, 0x10

    .line 249
    .line 250
    invoke-static {v5, p2, v0}, Landroid/view/View;->resolveSizeAndState(III)I

    .line 251
    .line 252
    .line 253
    move-result p2

    .line 254
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 255
    .line 256
    .line 257
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/ninja/engine/Gq;->OooOoOO:Z

    .line 6
    .line 7
    return-void
.end method

.method public final setBackgroundClr(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->OooOooo:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setCornerRadiusBL(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0OO:F

    .line 2
    .line 3
    return-void
.end method

.method public final setCornerRadiusBR(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0o0:F

    .line 2
    .line 3
    return-void
.end method

.method public final setCornerRadiusTL(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0:F

    .line 2
    .line 3
    return-void
.end method

.method public final setCornerRadiusTR(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0O0:F

    .line 2
    .line 3
    return-void
.end method

.method public setForeground(Landroid/graphics/drawable/Drawable;)V
    .locals 2
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/view/View;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 14
    .line 15
    .line 16
    :cond_1
    iput-object p1, p0, Lcom/ninja/engine/Gq;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/Gq;->OooO0oo()V

    .line 19
    .line 20
    .line 21
    if-eqz p1, :cond_3

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 41
    .line 42
    .line 43
    :cond_2
    iget v0, p0, Lcom/ninja/engine/Gq;->OooOoO0:I

    .line 44
    .line 45
    const/16 v1, 0x77

    .line 46
    .line 47
    if-ne v0, v1, :cond_3

    .line 48
    .line 49
    new-instance v0, Landroid/graphics/Rect;

    .line 50
    .line 51
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 55
    .line 56
    .line 57
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final setForegroundColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->OooOooO:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/Gq;->OooO0oo()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setForegroundGravity(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq;->OooOoO0:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_3

    .line 4
    .line 5
    const v0, 0x800007

    .line 6
    .line 7
    .line 8
    and-int/2addr v0, p1

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const v0, 0x800003

    .line 12
    .line 13
    .line 14
    or-int/2addr p1, v0

    .line 15
    :cond_0
    and-int/lit8 v0, p1, 0x70

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    or-int/lit8 p1, p1, 0x30

    .line 20
    .line 21
    :cond_1
    iput p1, p0, Lcom/ninja/engine/Gq;->OooOoO0:I

    .line 22
    .line 23
    const/16 v0, 0x77

    .line 24
    .line 25
    if-ne p1, v0, :cond_2

    .line 26
    .line 27
    iget-object p1, p0, Lcom/ninja/engine/Gq;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    new-instance p1, Landroid/graphics/Rect;

    .line 32
    .line 33
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 44
    .line 45
    .line 46
    :cond_3
    return-void
.end method

.method public final setShadowColor(I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->OooOoo:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/Gq;->getShadowRadius()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/ninja/engine/Gq;->Oooo00O:F

    .line 8
    .line 9
    iget v2, p0, Lcom/ninja/engine/Gq;->Oooo00o:F

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, v2, p1}, Lcom/ninja/engine/Gq;->OooOO0(FFFI)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setShadowDx(F)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo00O:F

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/Gq;->getShadowRadius()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/ninja/engine/Gq;->Oooo00o:F

    .line 8
    .line 9
    iget v2, p0, Lcom/ninja/engine/Gq;->OooOoo:I

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1, v1, v2}, Lcom/ninja/engine/Gq;->OooOO0(FFFI)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setShadowDy(F)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo00o:F

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/Gq;->getShadowRadius()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/ninja/engine/Gq;->Oooo00O:F

    .line 8
    .line 9
    iget v2, p0, Lcom/ninja/engine/Gq;->OooOoo:I

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, p1, v2}, Lcom/ninja/engine/Gq;->OooOO0(FFFI)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setShadowMarginBottom(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/Gq;->OooO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setShadowMarginLeft(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0oO:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/Gq;->OooO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setShadowMarginRight(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0oo:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/Gq;->OooO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setShadowMarginTop(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo0o:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/Gq;->OooO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setShadowRadius(F)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Gq;->getShadowMarginMax()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    cmpl-float v0, p1, v0

    .line 6
    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/ninja/engine/Gq;->getShadowMarginMax()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    cmpg-float v0, v0, v1

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/ninja/engine/Gq;->getShadowMarginMax()F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, p1

    .line 24
    :goto_0
    iput p1, p0, Lcom/ninja/engine/Gq;->Oooo000:F

    .line 25
    .line 26
    iget p1, p0, Lcom/ninja/engine/Gq;->Oooo00O:F

    .line 27
    .line 28
    iget v1, p0, Lcom/ninja/engine/Gq;->Oooo00o:F

    .line 29
    .line 30
    iget v2, p0, Lcom/ninja/engine/Gq;->OooOoo:I

    .line 31
    .line 32
    invoke-virtual {p0, v0, p1, v1, v2}, Lcom/ninja/engine/Gq;->OooOO0(FFFI)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public shouldDelayChildPressedState()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "who"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/Gq;->OooOo0O:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 20
    :goto_1
    return p1
.end method
