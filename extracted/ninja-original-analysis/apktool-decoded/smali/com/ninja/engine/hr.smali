.class public Lcom/ninja/engine/hr;
.super Lcom/ninja/engine/o00o0;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/cr;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/hr$OooO00o;
    }
.end annotation


# static fields
.field public static final Oooo0oO:I

.field public static final Oooo0oo:I = -0x80000000


# instance fields
.field public final OooOo:Landroid/graphics/RectF;

.field public final OooOo0O:Lcom/ninja/engine/Jq;

.field public final OooOo0o:Landroid/graphics/RectF;

.field public final OooOoO:Landroid/graphics/Paint;

.field public final OooOoO0:Landroid/graphics/Paint;

.field public final OooOoOO:Landroid/graphics/Path;

.field public OooOoo:Lcom/ninja/engine/j5;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOoo0:Landroid/content/res/ColorStateList;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOooO:Lcom/ninja/engine/Iq;

.field public OooOooo:F
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation
.end field

.field public Oooo0:I
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation
.end field

.field public Oooo000:Landroid/graphics/Path;

.field public Oooo00O:I
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation
.end field

.field public Oooo00o:I
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation
.end field

.field public Oooo0O0:I
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation
.end field

.field public Oooo0OO:I
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation
.end field

.field public Oooo0o:Z

.field public Oooo0o0:I
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOOO;->oO0oO0oO:I

    .line 2
    .line 3
    sput v0, Lcom/ninja/engine/hr;->Oooo0oO:I

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/ninja/engine/hr;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/hr;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 6
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    sget v0, Lcom/ninja/engine/hr;->Oooo0oO:I

    invoke-static {p1, p2, p3, v0}, Lcom/ninja/engine/s5;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/o00o0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    invoke-static {}, Lcom/ninja/engine/Jq;->OooOO0O()Lcom/ninja/engine/Jq;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/hr;->OooOo0O:Lcom/ninja/engine/Jq;

    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/hr;->OooOoOO:Landroid/graphics/Path;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/ninja/engine/hr;->Oooo0o:Z

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    iput-object v2, p0, Lcom/ninja/engine/hr;->OooOoO:Landroid/graphics/Paint;

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    const/4 v4, -0x1

    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setColor(I)V

    new-instance v4, Landroid/graphics/PorterDuffXfermode;

    sget-object v5, Landroid/graphics/PorterDuff$Mode;->DST_OUT:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v4, v5}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, p0, Lcom/ninja/engine/hr;->OooOo0o:Landroid/graphics/RectF;

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, p0, Lcom/ninja/engine/hr;->OooOo:Landroid/graphics/RectF;

    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    iput-object v2, p0, Lcom/ninja/engine/hr;->Oooo000:Landroid/graphics/Path;

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->oOooO00:[I

    invoke-virtual {v1, p2, v2, p3, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v2

    const/4 v4, 0x2

    const/4 v5, 0x0

    invoke-virtual {p0, v4, v5}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    sget v4, Lcom/ninja/engine/ak$OooOOOO;->oOooO0oo:I

    invoke-static {v1, v2, v4}, Lcom/ninja/engine/i5;->OooO00o(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object v4

    iput-object v4, p0, Lcom/ninja/engine/hr;->OooOoo0:Landroid/content/res/ColorStateList;

    sget v4, Lcom/ninja/engine/ak$OooOOOO;->oOooO:I

    invoke-virtual {v2, v4, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    int-to-float v4, v4

    iput v4, p0, Lcom/ninja/engine/hr;->OooOooo:F

    sget v4, Lcom/ninja/engine/ak$OooOOOO;->oOooO00O:I

    invoke-virtual {v2, v4, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/hr;->Oooo00O:I

    iput p1, p0, Lcom/ninja/engine/hr;->Oooo00o:I

    iput p1, p0, Lcom/ninja/engine/hr;->Oooo0:I

    iput p1, p0, Lcom/ninja/engine/hr;->Oooo0O0:I

    sget v4, Lcom/ninja/engine/ak$OooOOOO;->oOooO0O0:I

    invoke-virtual {v2, v4, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    iput v4, p0, Lcom/ninja/engine/hr;->Oooo00O:I

    sget v4, Lcom/ninja/engine/ak$OooOOOO;->oOooO0o0:I

    invoke-virtual {v2, v4, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    iput v4, p0, Lcom/ninja/engine/hr;->Oooo00o:I

    sget v4, Lcom/ninja/engine/ak$OooOOOO;->oOooO0OO:I

    invoke-virtual {v2, v4, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    iput v4, p0, Lcom/ninja/engine/hr;->Oooo0:I

    sget v4, Lcom/ninja/engine/ak$OooOOOO;->oOooO00o:I

    invoke-virtual {v2, v4, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/hr;->Oooo0O0:I

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOooO0Oo:I

    const/high16 v4, -0x80000000

    invoke-virtual {v2, p1, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/hr;->Oooo0OO:I

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOooO0:I

    invoke-virtual {v2, p1, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/hr;->Oooo0o0:I

    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/hr;->OooOoO0:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    invoke-virtual {p1, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    invoke-static {v1, p2, p3, v0}, Lcom/ninja/engine/Iq;->OooO0o0(Landroid/content/Context;Landroid/util/AttributeSet;II)Lcom/ninja/engine/Iq$OooO0O0;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/hr;->OooOooO:Lcom/ninja/engine/Iq;

    new-instance p1, Lcom/ninja/engine/hr$OooO00o;

    invoke-direct {p1, p0}, Lcom/ninja/engine/hr$OooO00o;-><init>(Lcom/ninja/engine/hr;)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    return-void
.end method

.method private OooO()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    return v1
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/hr;)Lcom/ninja/engine/Iq;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/hr;->OooOooO:Lcom/ninja/engine/Iq;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/hr;)Lcom/ninja/engine/j5;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/hr;->OooOoo:Lcom/ninja/engine/j5;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0o(Lcom/ninja/engine/hr;)Landroid/graphics/RectF;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/hr;->OooOo0o:Landroid/graphics/RectF;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/hr;Lcom/ninja/engine/j5;)Lcom/ninja/engine/j5;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/hr;->OooOoo:Lcom/ninja/engine/j5;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public final OooO0oO(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/hr;->OooOoo0:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/hr;->OooOoO0:Landroid/graphics/Paint;

    .line 7
    .line 8
    iget v1, p0, Lcom/ninja/engine/hr;->OooOooo:F

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/hr;->OooOoo0:Landroid/content/res/ColorStateList;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, Lcom/ninja/engine/hr;->OooOoo0:Landroid/content/res/ColorStateList;

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-virtual {v0, v1, v2}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget v1, p0, Lcom/ninja/engine/hr;->OooOooo:F

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    cmpl-float v1, v1, v2

    .line 33
    .line 34
    if-lez v1, :cond_1

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget-object v1, p0, Lcom/ninja/engine/hr;->OooOoO0:Landroid/graphics/Paint;

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/ninja/engine/hr;->OooOoOO:Landroid/graphics/Path;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/ninja/engine/hr;->OooOoO0:Landroid/graphics/Paint;

    .line 46
    .line 47
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method

.method public final OooO0oo()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo0OO:I

    .line 2
    .line 3
    const/high16 v1, -0x80000000

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo0o0:I

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public OooOO0(IIII)V
    .locals 5
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    iput v0, p0, Lcom/ninja/engine/hr;->Oooo0OO:I

    .line 4
    .line 5
    iput v0, p0, Lcom/ninja/engine/hr;->Oooo0o0:I

    .line 6
    .line 7
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingLeft()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lcom/ninja/engine/hr;->Oooo00O:I

    .line 12
    .line 13
    sub-int/2addr v0, v1

    .line 14
    add-int/2addr v0, p1

    .line 15
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingTop()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget v2, p0, Lcom/ninja/engine/hr;->Oooo00o:I

    .line 20
    .line 21
    sub-int/2addr v1, v2

    .line 22
    add-int/2addr v1, p2

    .line 23
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingRight()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iget v3, p0, Lcom/ninja/engine/hr;->Oooo0:I

    .line 28
    .line 29
    sub-int/2addr v2, v3

    .line 30
    add-int/2addr v2, p3

    .line 31
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingBottom()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    iget v4, p0, Lcom/ninja/engine/hr;->Oooo0O0:I

    .line 36
    .line 37
    sub-int/2addr v3, v4

    .line 38
    add-int/2addr v3, p4

    .line 39
    invoke-super {p0, v0, v1, v2, v3}, Landroid/widget/ImageView;->setPadding(IIII)V

    .line 40
    .line 41
    .line 42
    iput p1, p0, Lcom/ninja/engine/hr;->Oooo00O:I

    .line 43
    .line 44
    iput p2, p0, Lcom/ninja/engine/hr;->Oooo00o:I

    .line 45
    .line 46
    iput p3, p0, Lcom/ninja/engine/hr;->Oooo0:I

    .line 47
    .line 48
    iput p4, p0, Lcom/ninja/engine/hr;->Oooo0O0:I

    .line 49
    .line 50
    return-void
.end method

.method public OooOO0O(IIII)V
    .locals 5
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x11
    .end annotation

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingStart()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingStart()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    add-int/2addr v0, p1

    .line 11
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingTop()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget v2, p0, Lcom/ninja/engine/hr;->Oooo00o:I

    .line 16
    .line 17
    sub-int/2addr v1, v2

    .line 18
    add-int/2addr v1, p2

    .line 19
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingEnd()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingEnd()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    sub-int/2addr v2, v3

    .line 28
    add-int/2addr v2, p3

    .line 29
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingBottom()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    iget v4, p0, Lcom/ninja/engine/hr;->Oooo0O0:I

    .line 34
    .line 35
    sub-int/2addr v3, v4

    .line 36
    add-int/2addr v3, p4

    .line 37
    invoke-super {p0, v0, v1, v2, v3}, Landroid/widget/ImageView;->setPaddingRelative(IIII)V

    .line 38
    .line 39
    .line 40
    invoke-direct {p0}, Lcom/ninja/engine/hr;->OooO()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    move v0, p3

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move v0, p1

    .line 49
    :goto_0
    iput v0, p0, Lcom/ninja/engine/hr;->Oooo00O:I

    .line 50
    .line 51
    iput p2, p0, Lcom/ninja/engine/hr;->Oooo00o:I

    .line 52
    .line 53
    invoke-direct {p0}, Lcom/ninja/engine/hr;->OooO()Z

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-eqz p2, :cond_1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    move p1, p3

    .line 61
    :goto_1
    iput p1, p0, Lcom/ninja/engine/hr;->Oooo0:I

    .line 62
    .line 63
    iput p4, p0, Lcom/ninja/engine/hr;->Oooo0O0:I

    .line 64
    .line 65
    return-void
.end method

.method public final OooOO0o(II)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/hr;->OooOo0o:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getPaddingLeft()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    int-to-float v1, v1

    .line 8
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getPaddingTop()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    int-to-float v2, v2

    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getPaddingRight()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    sub-int v3, p1, v3

    .line 18
    .line 19
    int-to-float v3, v3

    .line 20
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getPaddingBottom()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    sub-int v4, p2, v4

    .line 25
    .line 26
    int-to-float v4, v4

    .line 27
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/ninja/engine/hr;->OooOo0O:Lcom/ninja/engine/Jq;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/ninja/engine/hr;->OooOooO:Lcom/ninja/engine/Iq;

    .line 33
    .line 34
    iget-object v2, p0, Lcom/ninja/engine/hr;->OooOo0o:Landroid/graphics/RectF;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/ninja/engine/hr;->OooOoOO:Landroid/graphics/Path;

    .line 37
    .line 38
    const/high16 v4, 0x3f800000    # 1.0f

    .line 39
    .line 40
    invoke-virtual {v0, v1, v4, v2, v3}, Lcom/ninja/engine/Jq;->OooO0Oo(Lcom/ninja/engine/Iq;FLandroid/graphics/RectF;Landroid/graphics/Path;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/ninja/engine/hr;->Oooo000:Landroid/graphics/Path;

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/graphics/Path;->rewind()V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/ninja/engine/hr;->Oooo000:Landroid/graphics/Path;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/ninja/engine/hr;->OooOoOO:Landroid/graphics/Path;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/ninja/engine/hr;->OooOo:Landroid/graphics/RectF;

    .line 56
    .line 57
    int-to-float p1, p1

    .line 58
    int-to-float p2, p2

    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-virtual {v0, v1, v1, p1, p2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/ninja/engine/hr;->Oooo000:Landroid/graphics/Path;

    .line 64
    .line 65
    iget-object p2, p0, Lcom/ninja/engine/hr;->OooOo:Landroid/graphics/RectF;

    .line 66
    .line 67
    sget-object v0, Landroid/graphics/Path$Direction;->CCW:Landroid/graphics/Path$Direction;

    .line 68
    .line 69
    invoke-virtual {p1, p2, v0}, Landroid/graphics/Path;->addRect(Landroid/graphics/RectF;Landroid/graphics/Path$Direction;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public getContentPaddingBottom()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public final getContentPaddingEnd()I
    .locals 2
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo0o0:I

    .line 2
    .line 3
    const/high16 v1, -0x80000000

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/ninja/engine/hr;->OooO()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo00O:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo0:I

    .line 18
    .line 19
    :goto_0
    return v0
.end method

.method public getContentPaddingLeft()I
    .locals 2
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->OooO0oo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/ninja/engine/hr;->OooO()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/high16 v1, -0x80000000

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo0o0:I

    .line 16
    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    return v0

    .line 20
    :cond_0
    invoke-direct {p0}, Lcom/ninja/engine/hr;->OooO()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo0OO:I

    .line 27
    .line 28
    if-eq v0, v1, :cond_1

    .line 29
    .line 30
    return v0

    .line 31
    :cond_1
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo00O:I

    .line 32
    .line 33
    return v0
.end method

.method public getContentPaddingRight()I
    .locals 2
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->OooO0oo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/ninja/engine/hr;->OooO()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/high16 v1, -0x80000000

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo0OO:I

    .line 16
    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    return v0

    .line 20
    :cond_0
    invoke-direct {p0}, Lcom/ninja/engine/hr;->OooO()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo0o0:I

    .line 27
    .line 28
    if-eq v0, v1, :cond_1

    .line 29
    .line 30
    return v0

    .line 31
    :cond_1
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo0:I

    .line 32
    .line 33
    return v0
.end method

.method public final getContentPaddingStart()I
    .locals 2
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo0OO:I

    .line 2
    .line 3
    const/high16 v1, -0x80000000

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/ninja/engine/hr;->OooO()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo0:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo00O:I

    .line 18
    .line 19
    :goto_0
    return v0
.end method

.method public getContentPaddingTop()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/hr;->Oooo00o:I

    .line 2
    .line 3
    return v0
.end method

.method public getPaddingBottom()I
    .locals 2
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingBottom()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingBottom()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public getPaddingEnd()I
    .locals 2
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingEnd()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingEnd()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public getPaddingLeft()I
    .locals 2
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingLeft()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public getPaddingRight()I
    .locals 2
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingRight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingRight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public getPaddingStart()I
    .locals 2
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingStart()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingStart()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public getPaddingTop()I
    .locals 2
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingTop()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingTop()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public getShapeAppearanceModel()Lcom/ninja/engine/Iq;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/hr;->OooOooO:Lcom/ninja/engine/Iq;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStrokeColor()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/hr;->OooOoo0:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStrokeWidth()F
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/hr;->OooOooo:F

    .line 2
    .line 3
    return v0
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/widget/ImageView;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/hr;->Oooo000:Landroid/graphics/Path;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/hr;->OooOoO:Landroid/graphics/Paint;

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/hr;->OooO0oO(Landroid/graphics/Canvas;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onMeasure(II)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/ImageView;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/ninja/engine/hr;->Oooo0o:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isLayoutDirectionResolved()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, Lcom/ninja/engine/hr;->Oooo0o:Z

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->isPaddingRelative()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_3

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->OooO0oo()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingLeft()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingTop()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingRight()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingBottom()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/ninja/engine/hr;->setPadding(IIII)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    :goto_0
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingStart()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingTop()I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingEnd()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-super {p0}, Landroid/widget/ImageView;->getPaddingBottom()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/ninja/engine/hr;->setPaddingRelative(IIII)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/ImageView;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/hr;->OooOO0o(II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setPadding(IIII)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/2addr p1, v0

    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingTop()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    add-int/2addr p2, v0

    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingRight()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    add-int/2addr p3, v0

    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingBottom()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    add-int/2addr p4, v0

    .line 21
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/ImageView;->setPadding(IIII)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public setPaddingRelative(IIII)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingStart()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/2addr p1, v0

    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingTop()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    add-int/2addr p2, v0

    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingEnd()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    add-int/2addr p3, v0

    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/hr;->getContentPaddingBottom()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    add-int/2addr p4, v0

    .line 21
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/ImageView;->setPaddingRelative(IIII)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public setShapeAppearanceModel(Lcom/ninja/engine/Iq;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/hr;->OooOooO:Lcom/ninja/engine/Iq;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/hr;->OooOoo:Lcom/ninja/engine/j5;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->setShapeAppearanceModel(Lcom/ninja/engine/Iq;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/hr;->OooOO0o(II)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public setStrokeColor(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/hr;->OooOoo0:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setStrokeColorResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOOoo;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/o00o0o0O;->OooO00o(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/hr;->setStrokeColor(Landroid/content/res/ColorStateList;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setStrokeWidth(F)V
    .locals 1
    .param p1    # F
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iget v0, p0, Lcom/ninja/engine/hr;->OooOooo:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/hr;->OooOooo:F

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setStrokeWidthResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    int-to-float p1, p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/ninja/engine/hr;->setStrokeWidth(F)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
