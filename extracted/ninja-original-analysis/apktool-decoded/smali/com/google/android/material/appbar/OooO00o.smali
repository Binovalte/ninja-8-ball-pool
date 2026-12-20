.class public Lcom/google/android/material/appbar/OooO00o;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/appbar/OooO00o$OooO0o0;,
        Lcom/google/android/material/appbar/OooO00o$OooO0Oo;,
        Lcom/google/android/material/appbar/OooO00o$OooO0OO;,
        Lcom/google/android/material/appbar/OooO00o$OooO0o;
    }
.end annotation


# static fields
.field public static final OoooOOo:I

.field public static final OoooOo0:I = 0x258

.field public static final OoooOoO:I = 0x0

.field public static final OoooOoo:I = 0x1


# instance fields
.field public OooOOoo:Z

.field public OooOo:I

.field public OooOo0:Landroid/view/ViewGroup;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOo00:I

.field public OooOo0O:Landroid/view/View;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOo0o:Landroid/view/View;

.field public OooOoO:I

.field public OooOoO0:I

.field public OooOoOO:I

.field public final OooOoo:Lcom/ninja/engine/o0ooo0o0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOoo0:Landroid/graphics/Rect;

.field public final OooOooO:Lcom/ninja/engine/oOOoo00o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOooo:Z

.field public Oooo:Lcom/google/android/material/appbar/AppBarLayout$OooO0oO;

.field public Oooo0:I

.field public Oooo000:Z

.field public Oooo00O:Landroid/graphics/drawable/Drawable;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo00o:Landroid/graphics/drawable/Drawable;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo0O0:Z

.field public Oooo0OO:Landroid/animation/ValueAnimator;

.field public final Oooo0o:Landroid/animation/TimeInterpolator;

.field public Oooo0o0:J

.field public final Oooo0oO:Landroid/animation/TimeInterpolator;

.field public Oooo0oo:I

.field public OoooO:I

.field public OoooO0:I

.field public OoooO00:I

.field public OoooO0O:Lcom/ninja/engine/mJ;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OoooOO0:Z

.field public OoooOOO:Z

.field public o000oOoO:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget v0, Lcom/ninja/engine/ak$OooOOO;->o0oooO00:I

    sput v0, Lcom/google/android/material/appbar/OooO00o;->OoooOOo:I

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

    invoke-direct {p0, p1, v0}, Lcom/google/android/material/appbar/OooO00o;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o00O:I

    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/appbar/OooO00o;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 10
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    sget v4, Lcom/google/android/material/appbar/OooO00o;->OoooOOo:I

    invoke-static {p1, p2, p3, v4}, Lcom/ninja/engine/s5;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOOoo:Z

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo0:Landroid/graphics/Rect;

    const/4 v6, -0x1

    iput v6, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0oo:I

    const/4 v7, 0x0

    iput v7, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO:I

    iput v7, p0, Lcom/google/android/material/appbar/OooO00o;->o000oOoO:I

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v8

    new-instance v9, Lcom/ninja/engine/o0ooo0o0;

    invoke-direct {v9, p0}, Lcom/ninja/engine/o0ooo0o0;-><init>(Landroid/view/View;)V

    iput-object v9, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    sget-object v0, Lcom/ninja/engine/o00O0oOo;->OooO0o0:Landroid/animation/TimeInterpolator;

    invoke-virtual {v9, v0}, Lcom/ninja/engine/o0ooo0o0;->o00000oO(Landroid/animation/TimeInterpolator;)V

    invoke-virtual {v9, v7}, Lcom/ninja/engine/o0ooo0o0;->o00000OO(Z)V

    new-instance v0, Lcom/ninja/engine/oOOoo00o;

    invoke-direct {v0, v8}, Lcom/ninja/engine/oOOoo00o;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooO:Lcom/ninja/engine/oOOoo00o;

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->o0O0o0o0:[I

    new-array v5, v7, [I

    move-object v0, v8

    move-object v1, p2

    move v3, p3

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object p2

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oo0O:I

    const v0, 0x800053

    invoke-virtual {p2, p3, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p3

    invoke-virtual {v9, p3}, Lcom/ninja/engine/o0ooo0o0;->o0ooOoO(I)V

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0o0o:I

    const v0, 0x800013

    invoke-virtual {p2, p3, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p3

    invoke-virtual {v9, p3}, Lcom/ninja/engine/o0ooo0o0;->ooOO(I)V

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oooOO0:I

    invoke-virtual {p2, p3, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoOO:I

    iput p3, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO:I

    iput p3, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO0:I

    iput p3, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo:I

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oO0o:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_0

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oO0o:I

    invoke-virtual {p2, p3, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo:I

    :cond_0
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oO0O:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_1

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oO0O:I

    invoke-virtual {p2, p3, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO:I

    :cond_1
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oO:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_2

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oO:I

    invoke-virtual {p2, p3, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO0:I

    :cond_2
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oO0:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_3

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oO0:I

    invoke-virtual {p2, p3, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoOO:I

    :cond_3
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oo:I

    invoke-virtual {p2, p3, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    iput-boolean p3, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooo:Z

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oOoo:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    move-result-object p3

    invoke-virtual {p0, p3}, Lcom/google/android/material/appbar/OooO00o;->setTitle(Ljava/lang/CharSequence;)V

    sget p3, Lcom/ninja/engine/ak$OooOOO;->o0O0oOO:I

    invoke-virtual {v9, p3}, Lcom/ninja/engine/o0ooo0o0;->o00oO0O(I)V

    sget p3, Lcom/ninja/engine/yj$OooOO0o;->o00OO00o:I

    invoke-virtual {v9, p3}, Lcom/ninja/engine/o0ooo0o0;->OoooooO(I)V

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oOO0:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_4

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oOO0:I

    invoke-virtual {p2, p3, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    invoke-virtual {v9, p3}, Lcom/ninja/engine/o0ooo0o0;->o00oO0O(I)V

    :cond_4
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0oOo0O0:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_5

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0oOo0O0:I

    invoke-virtual {p2, p3, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    invoke-virtual {v9, p3}, Lcom/ninja/engine/o0ooo0o0;->OoooooO(I)V

    :cond_5
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0ooOO:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_6

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0ooOO:I

    invoke-virtual {p2, p3, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/google/android/material/appbar/OooO00o;->OooO0O0(I)Landroid/text/TextUtils$TruncateAt;

    move-result-object p3

    invoke-virtual {p0, p3}, Lcom/google/android/material/appbar/OooO00o;->setTitleEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    :cond_6
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oOO:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_7

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oOO:I

    invoke-static {v8, p2, p3}, Lcom/ninja/engine/i5;->OooO00o(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object p3

    invoke-virtual {v9, p3}, Lcom/ninja/engine/o0ooo0o0;->o0ooOOo(Landroid/content/res/ColorStateList;)V

    :cond_7
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0o0oO:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_8

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0o0oO:I

    invoke-static {v8, p2, p3}, Lcom/ninja/engine/i5;->OooO00o(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object p3

    invoke-virtual {v9, p3}, Lcom/ninja/engine/o0ooo0o0;->o0OoOo0(Landroid/content/res/ColorStateList;)V

    :cond_8
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oOo:I

    invoke-virtual {p2, p3, v6}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0oo:I

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oOo0:I

    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_9

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0oOo0:I

    invoke-virtual {p2, p3, p1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    invoke-virtual {v9, p1}, Lcom/ninja/engine/o0ooo0o0;->o00000O0(I)V

    :cond_9
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o0O0ooO0:I

    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p1

    if-eqz p1, :cond_a

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o0O0ooO0:I

    invoke-virtual {p2, p1, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    invoke-static {v8, p1}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    move-result-object p1

    invoke-virtual {v9, p1}, Lcom/ninja/engine/o0ooo0o0;->o00000O(Landroid/animation/TimeInterpolator;)V

    :cond_a
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oo0oOOo:I

    const/16 p3, 0x258

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    int-to-long v0, p1

    iput-wide v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0o0:J

    sget p1, Lcom/ninja/engine/ak$OooO0OO;->o0oo0OOO:I

    sget-object p3, Lcom/ninja/engine/o00O0oOo;->OooO0OO:Landroid/animation/TimeInterpolator;

    invoke-static {v8, p1, p3}, Lcom/ninja/engine/v7;->OooO0oO(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0o:Landroid/animation/TimeInterpolator;

    sget p1, Lcom/ninja/engine/ak$OooO0OO;->o0oo0OOO:I

    sget-object p3, Lcom/ninja/engine/o00O0oOo;->OooO0Oo:Landroid/animation/TimeInterpolator;

    invoke-static {v8, p1, p3}, Lcom/ninja/engine/v7;->OooO0oO(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0oO:Landroid/animation/TimeInterpolator;

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o0O0o0oo:I

    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/OooO00o;->setContentScrim(Landroid/graphics/drawable/Drawable;)V

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o0O0oOoO:I

    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/OooO00o;->setStatusBarScrim(Landroid/graphics/drawable/Drawable;)V

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o0O0oo0:I

    invoke-virtual {p2, p1, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/OooO00o;->setTitleCollapseMode(I)V

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o0O0ooo0:I

    invoke-virtual {p2, p1, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    iput p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo00:I

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o0O0oOOO:I

    invoke-virtual {p2, p1, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    iput-boolean p1, p0, Lcom/google/android/material/appbar/OooO00o;->OoooOO0:Z

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o0O0oo00:I

    invoke-virtual {p2, p1, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    iput-boolean p1, p0, Lcom/google/android/material/appbar/OooO00o;->OoooOOO:Z

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0, v7}, Landroid/view/View;->setWillNotDraw(Z)V

    new-instance p1, Lcom/google/android/material/appbar/OooO00o$OooO00o;

    invoke-direct {p1, p0}, Lcom/google/android/material/appbar/OooO00o$OooO00o;-><init>(Lcom/google/android/material/appbar/OooO00o;)V

    invoke-static {p0, p1}, Lcom/ninja/engine/jG;->o000oo0o(Landroid/view/View;Lcom/ninja/engine/Fb;)V

    return-void
.end method

.method public static OooO0oo(Landroid/view/View;)I
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    move-result p0

    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    add-int/2addr p0, v1

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr p0, v0

    return p0

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    move-result p0

    return p0
.end method

.method public static OooOO0(Landroid/view/View;)Ljava/lang/CharSequence;
    .locals 1

    .line 1
    instance-of v0, p0, Landroidx/appcompat/widget/Toolbar;

    if-eqz v0, :cond_0

    check-cast p0, Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p0}, Landroidx/appcompat/widget/Toolbar;->getTitle()Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0

    :cond_0
    instance-of v0, p0, Landroid/widget/Toolbar;

    if-eqz v0, :cond_1

    check-cast p0, Landroid/widget/Toolbar;

    invoke-virtual {p0}, Landroid/widget/Toolbar;->getTitle()Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static OooOO0O(Landroid/view/View;)Lcom/ninja/engine/IG;
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0oo;->o0O00:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/IG;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/IG;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/ninja/engine/IG;-><init>(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    sget v1, Lcom/ninja/engine/ak$OooO0oo;->o0O00:I

    .line 17
    .line 18
    invoke-virtual {p0, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-object v0
.end method

.method public static OooOOo0(Landroid/view/View;)Z
    .locals 1

    .line 1
    instance-of v0, p0, Landroidx/appcompat/widget/Toolbar;

    if-nez v0, :cond_1

    instance-of p0, p0, Landroid/widget/Toolbar;

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method private getDefaultContentScrimColorForTitleCollapseFadeMode()I
    .locals 2
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget v1, Lcom/ninja/engine/ak$OooO0OO;->o00OoOOo:I

    invoke-static {v0, v1}, Lcom/ninja/engine/H1;->OooOO0o(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v0

    return v0

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Lcom/ninja/engine/ak$OooO0o;->o0000O00:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooO:Lcom/ninja/engine/oOOoo00o;

    invoke-virtual {v1, v0}, Lcom/ninja/engine/oOOoo00o;->OooO0oO(F)I

    move-result v0

    return v0
.end method


# virtual methods
.method public final OooO(Landroid/view/View;)I
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Lcom/google/android/material/appbar/OooO00o;->OooOO0O(Landroid/view/View;)Lcom/ninja/engine/IG;

    move-result-object v0

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/appbar/OooO00o$OooO0OO;

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    invoke-virtual {v0}, Lcom/ninja/engine/IG;->OooO0OO()I

    move-result v0

    sub-int/2addr v2, v0

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    sub-int/2addr v2, p1

    iget p1, v1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    sub-int/2addr v2, p1

    return v2
.end method

.method public final OooO00o(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooO0Oo()V

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0OO:Landroid/animation/ValueAnimator;

    if-nez v0, :cond_1

    new-instance v0, Landroid/animation/ValueAnimator;

    invoke-direct {v0}, Landroid/animation/ValueAnimator;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0OO:Landroid/animation/ValueAnimator;

    iget v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    if-le p1, v1, :cond_0

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0o:Landroid/animation/TimeInterpolator;

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0oO:Landroid/animation/TimeInterpolator;

    :goto_0
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0OO:Landroid/animation/ValueAnimator;

    new-instance v1, Lcom/google/android/material/appbar/OooO00o$OooO0O0;

    invoke-direct {v1, p0}, Lcom/google/android/material/appbar/OooO00o$OooO0O0;-><init>(Lcom/google/android/material/appbar/OooO00o;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0OO:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0OO:Landroid/animation/ValueAnimator;

    iget-wide v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0o0:J

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0OO:Landroid/animation/ValueAnimator;

    iget v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    filled-new-array {v1, p1}, [I

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setIntValues([I)V

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0OO:Landroid/animation/ValueAnimator;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    return-void
.end method

.method public final OooO0O0(I)Landroid/text/TextUtils$TruncateAt;
    .locals 1

    .line 1
    if-eqz p1, :cond_2

    const/4 v0, 0x1

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    sget-object p1, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    return-object p1

    :cond_0
    sget-object p1, Landroid/text/TextUtils$TruncateAt;->MARQUEE:Landroid/text/TextUtils$TruncateAt;

    return-object p1

    :cond_1
    sget-object p1, Landroid/text/TextUtils$TruncateAt;->MIDDLE:Landroid/text/TextUtils$TruncateAt;

    return-object p1

    :cond_2
    sget-object p1, Landroid/text/TextUtils$TruncateAt;->START:Landroid/text/TextUtils$TruncateAt;

    return-object p1
.end method

.method public final OooO0OO(Lcom/google/android/material/appbar/AppBarLayout;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooOOOO()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/google/android/material/appbar/AppBarLayout;->setLiftOnScroll(Z)V

    :cond_0
    return-void
.end method

.method public final OooO0Oo()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOOoo:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    iput-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0O:Landroid/view/View;

    iget v1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo00:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1

    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    iput-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    if-eqz v1, :cond_1

    invoke-virtual {p0, v1}, Lcom/google/android/material/appbar/OooO00o;->OooO0o0(Landroid/view/View;)Landroid/view/View;

    move-result-object v1

    iput-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0O:Landroid/view/View;

    :cond_1
    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    const/4 v2, 0x0

    if-nez v1, :cond_4

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_3

    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    invoke-static {v4}, Lcom/google/android/material/appbar/OooO00o;->OooOOo0(Landroid/view/View;)Z

    move-result v5

    if-eqz v5, :cond_2

    move-object v0, v4

    check-cast v0, Landroid/view/ViewGroup;

    goto :goto_1

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    iput-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    :cond_4
    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooOoO()V

    iput-boolean v2, p0, Lcom/google/android/material/appbar/OooO00o;->OooOOoo:Z

    return-void
.end method

.method public OooO0o()Lcom/google/android/material/appbar/OooO00o$OooO0OO;
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/material/appbar/OooO00o$OooO0OO;

    const/4 v1, -0x1

    invoke-direct {v0, v1, v1}, Lcom/google/android/material/appbar/OooO00o$OooO0OO;-><init>(II)V

    return-object v0
.end method

.method public final OooO0o0(Landroid/view/View;)Landroid/view/View;
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    :goto_0
    if-eq v0, p0, :cond_1

    if-eqz v0, :cond_1

    instance-of v1, v0, Landroid/view/View;

    if-eqz v1, :cond_0

    move-object p1, v0

    check-cast p1, Landroid/view/View;

    :cond_0
    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_0

    :cond_1
    return-object p1
.end method

.method public OooO0oO(Landroid/view/ViewGroup$LayoutParams;)Landroid/widget/FrameLayout$LayoutParams;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/material/appbar/OooO00o$OooO0OO;

    invoke-direct {v0, p1}, Lcom/google/android/material/appbar/OooO00o$OooO0OO;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public OooOO0o()Z
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->OoooOOO:Z

    return v0
.end method

.method public OooOOO()Z
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->OoooOOO()Z

    move-result v0

    return v0
.end method

.method public OooOOO0()Z
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->OoooOO0:Z

    return v0
.end method

.method public final OooOOOO()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO0:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public OooOOOo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooo:Z

    return v0
.end method

.method public final OooOOo(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0O:Landroid/view/View;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    if-ne v0, p0, :cond_0

    goto :goto_1

    :cond_0
    if-ne p1, v0, :cond_2

    :goto_0
    const/4 v1, 0x1

    goto :goto_2

    :cond_1
    :goto_1
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    :goto_2
    return v1
.end method

.method public OooOOoo(Lcom/ninja/engine/mJ;)Lcom/ninja/engine/mJ;
    .locals 2
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/jG;->OoooOOO(Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO0O:Lcom/ninja/engine/mJ;

    .line 11
    .line 12
    invoke-static {v1, v0}, Lcom/ninja/engine/vb;->OooO00o(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    iput-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO0O:Lcom/ninja/engine/mJ;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/mJ;->OooO0OO()Lcom/ninja/engine/mJ;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final OooOo(Landroid/graphics/drawable/Drawable;II)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    invoke-virtual {p0, p1, v0, p2, p3}, Lcom/google/android/material/appbar/OooO00o;->OooOoO0(Landroid/graphics/drawable/Drawable;Landroid/view/View;II)V

    return-void
.end method

.method public OooOo0(ZZ)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0O0:Z

    if-eq v0, p1, :cond_3

    const/4 v0, 0x0

    const/16 v1, 0xff

    if-eqz p2, :cond_1

    if-eqz p1, :cond_0

    const/16 v0, 0xff

    :cond_0
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/OooO00o;->OooO00o(I)V

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_2

    const/16 v0, 0xff

    :cond_2
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/OooO00o;->setScrimAlpha(I)V

    :goto_0
    iput-boolean p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0O0:Z

    :cond_3
    return-void
.end method

.method public OooOo00(IIII)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo:I

    iput p2, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO0:I

    iput p3, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO:I

    iput p4, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoOO:I

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public final OooOo0O(Z)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0O:Landroid/view/View;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    :goto_0
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/OooO00o;->OooO(Landroid/view/View;)I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0o:Landroid/view/View;

    iget-object v2, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo0:Landroid/graphics/Rect;

    invoke-static {p0, v1, v2}, Lcom/ninja/engine/oOO0OO0O;->OooO00o(Landroid/view/ViewGroup;Landroid/view/View;Landroid/graphics/Rect;)V

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    instance-of v2, v1, Landroidx/appcompat/widget/Toolbar;

    if-eqz v2, :cond_1

    check-cast v1, Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v1}, Landroidx/appcompat/widget/Toolbar;->getTitleMarginStart()I

    move-result v2

    invoke-virtual {v1}, Landroidx/appcompat/widget/Toolbar;->getTitleMarginEnd()I

    move-result v3

    invoke-virtual {v1}, Landroidx/appcompat/widget/Toolbar;->getTitleMarginTop()I

    move-result v4

    invoke-virtual {v1}, Landroidx/appcompat/widget/Toolbar;->getTitleMarginBottom()I

    move-result v1

    goto :goto_1

    :cond_1
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x18

    if-lt v2, v3, :cond_2

    instance-of v2, v1, Landroid/widget/Toolbar;

    if-eqz v2, :cond_2

    check-cast v1, Landroid/widget/Toolbar;

    invoke-static {v1}, Lcom/ninja/engine/o0ooo0o;->OooO00o(Landroid/widget/Toolbar;)I

    move-result v2

    invoke-static {v1}, Lcom/ninja/engine/o0ooo0oo;->OooO00o(Landroid/widget/Toolbar;)I

    move-result v3

    invoke-static {v1}, Lcom/ninja/engine/o0oooO00;->OooO00o(Landroid/widget/Toolbar;)I

    move-result v4

    invoke-static {v1}, Lcom/ninja/engine/o0oooO0;->OooO00o(Landroid/widget/Toolbar;)I

    move-result v1

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_1
    iget-object v5, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    iget-object v6, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo0:Landroid/graphics/Rect;

    iget v7, v6, Landroid/graphics/Rect;->left:I

    if-eqz p1, :cond_3

    move v8, v3

    goto :goto_2

    :cond_3
    move v8, v2

    :goto_2
    add-int/2addr v7, v8

    iget v8, v6, Landroid/graphics/Rect;->top:I

    add-int/2addr v8, v0

    add-int/2addr v8, v4

    iget v4, v6, Landroid/graphics/Rect;->right:I

    if-eqz p1, :cond_4

    goto :goto_3

    :cond_4
    move v2, v3

    :goto_3
    sub-int/2addr v4, v2

    iget p1, v6, Landroid/graphics/Rect;->bottom:I

    add-int/2addr p1, v0

    sub-int/2addr p1, v1

    invoke-virtual {v5, v7, v8, v4, p1}, Lcom/ninja/engine/o0ooo0o0;->Oooooo0(IIII)V

    return-void
.end method

.method public final OooOo0o()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->getTitle()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final OooOoO()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooo:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0o:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/view/ViewGroup;

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0o:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooo:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0o:Landroid/view/View;

    if-nez v0, :cond_1

    new-instance v0, Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0o:Landroid/view/View;

    :cond_1
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0o:Landroid/view/View;

    const/4 v2, -0x1

    invoke-virtual {v0, v1, v2, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    :cond_2
    return-void
.end method

.method public final OooOoO0(Landroid/graphics/drawable/Drawable;Landroid/view/View;II)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooOOOO()Z

    move-result v0

    if-eqz v0, :cond_0

    if-eqz p2, :cond_0

    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooo:Z

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    move-result p4

    :cond_0
    const/4 p2, 0x0

    invoke-virtual {p1, p2, p2, p3, p4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    return-void
.end method

.method public final OooOoOO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_2

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    iget v1, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO00:I

    add-int/2addr v0, v1

    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->getScrimVisibleHeightTrigger()I

    move-result v1

    if-ge v0, v1, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/OooO00o;->setScrimsShown(Z)V

    :cond_2
    return-void
.end method

.method public final OooOoo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooo:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->Oooo()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    invoke-static {v0}, Lcom/google/android/material/appbar/OooO00o;->OooOO0(Landroid/view/View;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/OooO00o;->setTitle(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public final OooOoo0(IIIIZ)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooo:Z

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0o:Landroid/view/View;

    if-eqz v0, :cond_5

    invoke-static {v0}, Lcom/ninja/engine/jG;->o0000oo(Landroid/view/View;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo000:Z

    if-nez v0, :cond_1

    if-eqz p5, :cond_5

    :cond_1
    invoke-static {p0}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    move-result v0

    if-ne v0, v2, :cond_2

    const/4 v1, 0x1

    :cond_2
    invoke-virtual {p0, v1}, Lcom/google/android/material/appbar/OooO00o;->OooOo0O(Z)V

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    if-eqz v1, :cond_3

    iget v2, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO:I

    goto :goto_1

    :cond_3
    iget v2, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo:I

    :goto_1
    iget-object v3, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo0:Landroid/graphics/Rect;

    iget v3, v3, Landroid/graphics/Rect;->top:I

    iget v4, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO0:I

    add-int/2addr v3, v4

    sub-int/2addr p3, p1

    if-eqz v1, :cond_4

    iget p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo:I

    goto :goto_2

    :cond_4
    iget p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO:I

    :goto_2
    sub-int/2addr p3, p1

    sub-int/2addr p4, p2

    iget p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoOO:I

    sub-int/2addr p4, p1

    invoke-virtual {v0, v2, v3, p3, p4}, Lcom/ninja/engine/o0ooo0o0;->o00ooo(IIII)V

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {p1, p5}, Lcom/ninja/engine/o0ooo0o0;->OooooO0(Z)V

    :cond_5
    return-void
.end method

.method public checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    instance-of p1, p1, Lcom/google/android/material/appbar/OooO00o$OooO0OO;

    return p1
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 6
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->draw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooO0Oo()V

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    iget v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    if-lez v1, :cond_0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iget v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooo:Z

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo000:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_1

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    if-lez v0, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooOOOO()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->Oooo00O()F

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v1}, Lcom/ninja/engine/o0ooo0o0;->Oooo00o()F

    move-result v1

    cmpg-float v0, v0, v1

    if-gez v0, :cond_1

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v1

    sget-object v2, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->clipRect(Landroid/graphics/Rect;Landroid/graphics/Region$Op;)Z

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v1, p1}, Lcom/ninja/engine/o0ooo0o0;->OooOO0o(Landroid/graphics/Canvas;)V

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->OooOO0o(Landroid/graphics/Canvas;)V

    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_4

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    if-lez v0, :cond_4

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO0O:Lcom/ninja/engine/mJ;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/ninja/engine/mJ;->OooOOo()I

    move-result v0

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    :goto_1
    if-lez v0, :cond_4

    iget-object v2, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    iget v3, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO00:I

    neg-int v3, v3

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v4

    iget v5, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO00:I

    sub-int/2addr v0, v5

    invoke-virtual {v2, v1, v3, v4, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iget v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    :cond_4
    return-void
.end method

.method public drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z
    .locals 5

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    if-lez v0, :cond_0

    invoke-virtual {p0, p2}, Lcom/google/android/material/appbar/OooO00o;->OooOOo(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v3

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v4

    invoke-virtual {p0, v0, p2, v3, v4}, Lcom/google/android/material/appbar/OooO00o;->OooOoO0(Landroid/graphics/drawable/Drawable;Landroid/view/View;II)V

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iget v3, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    invoke-virtual {v0, v3}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z

    move-result p1

    if-nez p1, :cond_2

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :cond_2
    :goto_1
    return v1
.end method

.method public drawableStateChanged()V
    .locals 4

    invoke-super {p0}, Landroid/widget/FrameLayout;->drawableStateChanged()V

    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v2, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    move-result v2

    or-int/2addr v1, v2

    :cond_1
    iget-object v2, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    if-eqz v2, :cond_2

    invoke-virtual {v2, v0}, Lcom/ninja/engine/o0ooo0o0;->o00000Oo([I)Z

    move-result v0

    or-int/2addr v1, v0

    :cond_2
    if-eqz v1, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_3
    return-void
.end method

.method public bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooO0o()Lcom/google/android/material/appbar/OooO00o$OooO0OO;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic generateDefaultLayoutParams()Landroid/widget/FrameLayout$LayoutParams;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooO0o()Lcom/google/android/material/appbar/OooO00o$OooO0OO;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/OooO00o;->generateLayoutParams(Landroid/util/AttributeSet;)Landroid/widget/FrameLayout$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/OooO00o;->OooO0oO(Landroid/view/ViewGroup$LayoutParams;)Landroid/widget/FrameLayout$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public generateLayoutParams(Landroid/util/AttributeSet;)Landroid/widget/FrameLayout$LayoutParams;
    .locals 2

    .line 3
    new-instance v0, Lcom/google/android/material/appbar/OooO00o$OooO0OO;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lcom/google/android/material/appbar/OooO00o$OooO0OO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public getCollapsedTitleGravity()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->OooOOo0()I

    move-result v0

    return v0
.end method

.method public getCollapsedTitleTextSize()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->OooOo0()F

    move-result v0

    return v0
.end method

.method public getCollapsedTitleTypeface()Landroid/graphics/Typeface;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->OooOo0O()Landroid/graphics/Typeface;

    move-result-object v0

    return-object v0
.end method

.method public getContentScrim()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public getExpandedTitleGravity()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->OooOoo()I

    move-result v0

    return v0
.end method

.method public getExpandedTitleMarginBottom()I
    .locals 1

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoOO:I

    return v0
.end method

.method public getExpandedTitleMarginEnd()I
    .locals 1

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO:I

    return v0
.end method

.method public getExpandedTitleMarginStart()I
    .locals 1

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo:I

    return v0
.end method

.method public getExpandedTitleMarginTop()I
    .locals 1

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO0:I

    return v0
.end method

.method public getExpandedTitleTextSize()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->OooOooo()F

    move-result v0

    return v0
.end method

.method public getExpandedTitleTypeface()Landroid/graphics/Typeface;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->Oooo000()Landroid/graphics/Typeface;

    move-result-object v0

    return-object v0
.end method

.method public getHyphenationFrequency()I
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->Oooo0()I

    move-result v0

    return v0
.end method

.method public getLineCount()I
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->Oooo0O0()I

    move-result v0

    return v0
.end method

.method public getLineSpacingAdd()F
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->Oooo0OO()F

    move-result v0

    return v0
.end method

.method public getLineSpacingMultiplier()F
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->Oooo0o0()F

    move-result v0

    return v0
.end method

.method public getMaxLines()I
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->Oooo0o()I

    move-result v0

    return v0
.end method

.method public getScrimAlpha()I
    .locals 1

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    return v0
.end method

.method public getScrimAnimationDuration()J
    .locals 2

    iget-wide v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0o0:J

    return-wide v0
.end method

.method public getScrimVisibleHeightTrigger()I
    .locals 2

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0oo:I

    if-ltz v0, :cond_0

    iget v1, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO:I

    add-int/2addr v0, v1

    iget v1, p0, Lcom/google/android/material/appbar/OooO00o;->o000oOoO:I

    add-int/2addr v0, v1

    return v0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO0O:Lcom/ninja/engine/mJ;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/ninja/engine/mJ;->OooOOo()I

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    invoke-static {p0}, Lcom/ninja/engine/jG;->Oooooo(Landroid/view/View;)I

    move-result v1

    if-lez v1, :cond_2

    mul-int/lit8 v1, v1, 0x2

    add-int/2addr v1, v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    return v0

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    div-int/lit8 v0, v0, 0x3

    return v0
.end method

.method public getStatusBarScrim()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public getTitle()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooo:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->Oooo()Ljava/lang/CharSequence;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getTitleCollapseMode()I
    .locals 1

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO0:I

    return v0
.end method

.method public getTitlePositionInterpolator()Landroid/animation/TimeInterpolator;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->Oooo0oo()Landroid/animation/TimeInterpolator;

    move-result-object v0

    return-object v0
.end method

.method public getTitleTextEllipsize()Landroid/text/TextUtils$TruncateAt;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0ooo0o0;->OoooO0O()Landroid/text/TextUtils$TruncateAt;

    move-result-object v0

    return-object v0
.end method

.method public onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Lcom/google/android/material/appbar/AppBarLayout;

    if-eqz v1, :cond_1

    check-cast v0, Lcom/google/android/material/appbar/AppBarLayout;

    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/OooO00o;->OooO0OO(Lcom/google/android/material/appbar/AppBarLayout;)V

    invoke-static {v0}, Lcom/ninja/engine/jG;->OoooOOO(Landroid/view/View;)Z

    move-result v1

    invoke-static {p0, v1}, Lcom/ninja/engine/jG;->o000o00o(Landroid/view/View;Z)V

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo:Lcom/google/android/material/appbar/AppBarLayout$OooO0oO;

    if-nez v1, :cond_0

    new-instance v1, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;

    invoke-direct {v1, p0}, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;-><init>(Lcom/google/android/material/appbar/OooO00o;)V

    iput-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo:Lcom/google/android/material/appbar/AppBarLayout$OooO0oO;

    :cond_0
    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo:Lcom/google/android/material/appbar/AppBarLayout$OooO0oO;

    invoke-virtual {v0, v1}, Lcom/google/android/material/appbar/AppBarLayout;->OooO0o0(Lcom/google/android/material/appbar/AppBarLayout$OooO0oO;)V

    invoke-static {p0}, Lcom/ninja/engine/jG;->o000O0oO(Landroid/view/View;)V

    :cond_1
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1
    .param p1    # Landroid/content/res/Configuration;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->OoooOoo(Landroid/content/res/Configuration;)V

    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo:Lcom/google/android/material/appbar/AppBarLayout$OooO0oO;

    if-eqz v1, :cond_0

    instance-of v2, v0, Lcom/google/android/material/appbar/AppBarLayout;

    if-eqz v2, :cond_0

    check-cast v0, Lcom/google/android/material/appbar/AppBarLayout;

    invoke-virtual {v0, v1}, Lcom/google/android/material/appbar/AppBarLayout;->OooOoo0(Lcom/google/android/material/appbar/AppBarLayout$OooO0oO;)V

    :cond_0
    invoke-super {p0}, Landroid/widget/FrameLayout;->onDetachedFromWindow()V

    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 8

    invoke-super/range {p0 .. p5}, Landroid/widget/FrameLayout;->onLayout(ZIIII)V

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO0O:Lcom/ninja/engine/mJ;

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lcom/ninja/engine/mJ;->OooOOo()I

    move-result p1

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-static {v3}, Lcom/ninja/engine/jG;->OoooOOO(Landroid/view/View;)Z

    move-result v4

    if-nez v4, :cond_0

    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    move-result v4

    if-ge v4, p1, :cond_0

    invoke-static {v3, p1}, Lcom/ninja/engine/jG;->o0000oOO(Landroid/view/View;I)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p1

    const/4 v1, 0x0

    :goto_1
    if-ge v1, p1, :cond_2

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-static {v2}, Lcom/google/android/material/appbar/OooO00o;->OooOO0O(Landroid/view/View;)Lcom/ninja/engine/IG;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ninja/engine/IG;->OooO0oo()V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    const/4 v7, 0x0

    move-object v2, p0

    move v3, p2

    move v4, p3

    move v5, p4

    move v6, p5

    invoke-virtual/range {v2 .. v7}, Lcom/google/android/material/appbar/OooO00o;->OooOoo0(IIIIZ)V

    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooOoo()V

    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooOoOO()V

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p1

    :goto_2
    if-ge v0, p1, :cond_3

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p2

    invoke-static {p2}, Lcom/google/android/material/appbar/OooO00o;->OooOO0O(Landroid/view/View;)Lcom/ninja/engine/IG;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ninja/engine/IG;->OooO00o()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_3
    return-void
.end method

.method public onMeasure(II)V
    .locals 8

    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooO0Oo()V

    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result p2

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO0O:Lcom/ninja/engine/mJ;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ninja/engine/mJ;->OooOOo()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/high16 v1, 0x40000000    # 2.0f

    if-eqz p2, :cond_1

    iget-boolean p2, p0, Lcom/google/android/material/appbar/OooO00o;->OoooOO0:Z

    if-eqz p2, :cond_2

    :cond_1
    if-lez v0, :cond_2

    iput v0, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO:I

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    move-result p2

    add-int/2addr p2, v0

    invoke-static {p2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    :cond_2
    iget-boolean p2, p0, Lcom/google/android/material/appbar/OooO00o;->OoooOOO:Z

    if-eqz p2, :cond_3

    iget-object p2, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {p2}, Lcom/ninja/engine/o0ooo0o0;->Oooo0o()I

    move-result p2

    const/4 v0, 0x1

    if-le p2, v0, :cond_3

    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooOoo()V

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v5

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    move-result v6

    const/4 v7, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v2, p0

    invoke-virtual/range {v2 .. v7}, Lcom/google/android/material/appbar/OooO00o;->OooOoo0(IIIIZ)V

    iget-object p2, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {p2}, Lcom/ninja/engine/o0ooo0o0;->OooOoO()I

    move-result p2

    if-le p2, v0, :cond_3

    iget-object v2, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v2}, Lcom/ninja/engine/o0ooo0o0;->OooOoo0()F

    move-result v2

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    sub-int/2addr p2, v0

    mul-int v2, v2, p2

    iput v2, p0, Lcom/google/android/material/appbar/OooO00o;->o000oOoO:I

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    move-result p2

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->o000oOoO:I

    add-int/2addr p2, v0

    invoke-static {p2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    :cond_3
    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    if-eqz p1, :cond_6

    iget-object p2, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0O:Landroid/view/View;

    if-eqz p2, :cond_5

    if-ne p2, p0, :cond_4

    goto :goto_2

    :cond_4
    invoke-static {p2}, Lcom/google/android/material/appbar/OooO00o;->OooO0oo(Landroid/view/View;)I

    move-result p1

    :goto_1
    invoke-virtual {p0, p1}, Landroid/view/View;->setMinimumHeight(I)V

    goto :goto_3

    :cond_5
    :goto_2
    invoke-static {p1}, Lcom/google/android/material/appbar/OooO00o;->OooO0oo(Landroid/view/View;)I

    move-result p1

    goto :goto_1

    :cond_6
    :goto_3
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->onSizeChanged(IIII)V

    iget-object p3, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    if-eqz p3, :cond_0

    invoke-virtual {p0, p3, p1, p2}, Lcom/google/android/material/appbar/OooO00o;->OooOo(Landroid/graphics/drawable/Drawable;II)V

    :cond_0
    return-void
.end method

.method public setCollapsedTitleGravity(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->ooOO(I)V

    return-void
.end method

.method public setCollapsedTitleTextAppearance(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->OoooooO(I)V

    return-void
.end method

.method public setCollapsedTitleTextColor(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/OooO00o;->setCollapsedTitleTextColor(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setCollapsedTitleTextColor(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o0OoOo0(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setCollapsedTitleTextSize(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o00O0O(F)V

    return-void
.end method

.method public setCollapsedTitleTypeface(Landroid/graphics/Typeface;)V
    .locals 1
    .param p1    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o00Oo0(Landroid/graphics/Typeface;)V

    return-void
.end method

.method public setContentScrim(Landroid/graphics/drawable/Drawable;)V
    .locals 2
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    if-eq v0, p1, :cond_3

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    :cond_1
    iput-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    invoke-virtual {p0, v1, p1, v0}, Lcom/google/android/material/appbar/OooO00o;->OooOo(Landroid/graphics/drawable/Drawable;II)V

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p1, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    :cond_2
    invoke-static {p0}, Lcom/ninja/engine/jG;->o000Oo0(Landroid/view/View;)V

    :cond_3
    return-void
.end method

.method public setContentScrimColor(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v0, p1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/OooO00o;->setContentScrim(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setContentScrimResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/oO0O0oO;->OooOO0o(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/OooO00o;->setContentScrim(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setExpandedTitleColor(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/OooO00o;->setExpandedTitleTextColor(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setExpandedTitleGravity(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o0ooOoO(I)V

    return-void
.end method

.method public setExpandedTitleMarginBottom(I)V
    .locals 0

    iput p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoOO:I

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setExpandedTitleMarginEnd(I)V
    .locals 0

    iput p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO:I

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setExpandedTitleMarginStart(I)V
    .locals 0

    iput p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo:I

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setExpandedTitleMarginTop(I)V
    .locals 0

    iput p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoO0:I

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setExpandedTitleTextAppearance(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o00oO0O(I)V

    return-void
.end method

.method public setExpandedTitleTextColor(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o0ooOOo(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setExpandedTitleTextSize(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o0OOO0o(F)V

    return-void
.end method

.method public setExpandedTitleTypeface(Landroid/graphics/Typeface;)V
    .locals 1
    .param p1    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o0Oo0oo(Landroid/graphics/Typeface;)V

    return-void
.end method

.method public setExtraMultilineHeightEnabled(Z)V
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    iput-boolean p1, p0, Lcom/google/android/material/appbar/OooO00o;->OoooOOO:Z

    return-void
.end method

.method public setForceApplySystemWindowInsetTop(Z)V
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    iput-boolean p1, p0, Lcom/google/android/material/appbar/OooO00o;->OoooOO0:Z

    return-void
.end method

.method public setHyphenationFrequency(I)V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o000000(I)V

    return-void
.end method

.method public setLineSpacingAdd(F)V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o000000o(F)V

    return-void
.end method

.method public setLineSpacingMultiplier(F)V
    .locals 1
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o00000(F)V

    return-void
.end method

.method public setMaxLines(I)V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o00000O0(I)V

    return-void
.end method

.method public setRtlTextDirectionHeuristicsEnabled(Z)V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o00000OO(Z)V

    return-void
.end method

.method public setScrimAlpha(I)V
    .locals 1

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    if-eq p1, v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOo0:Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lcom/ninja/engine/jG;->o000Oo0(Landroid/view/View;)V

    :cond_0
    iput p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    invoke-static {p0}, Lcom/ninja/engine/jG;->o000Oo0(Landroid/view/View;)V

    :cond_1
    return-void
.end method

.method public setScrimAnimationDuration(J)V
    .locals 0
    .param p1    # J
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    iput-wide p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0o0:J

    return-void
.end method

.method public setScrimVisibleHeightTrigger(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0oo:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0oo:I

    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooOoOO()V

    :cond_0
    return-void
.end method

.method public setScrimsShown(Z)V
    .locals 1

    invoke-static {p0}, Lcom/ninja/engine/jG;->o0000OO(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/appbar/OooO00o;->OooOo0(ZZ)V

    return-void
.end method

.method public setStaticLayoutBuilderConfigurer(Lcom/google/android/material/appbar/OooO00o$OooO0o0;)V
    .locals 1
    .param p1    # Lcom/google/android/material/appbar/OooO00o$OooO0o0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o00000o0(Lcom/ninja/engine/tv;)V

    return-void
.end method

.method public setStatusBarScrim(Landroid/graphics/drawable/Drawable;)V
    .locals 2
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    if-eq v0, p1, :cond_5

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    :cond_1
    iput-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->isStateful()Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    :cond_2
    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    invoke-static {p0}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    move-result v0

    invoke-static {p1, v0}, Lcom/ninja/engine/oOOOOoO;->OooOOO0(Landroid/graphics/drawable/Drawable;I)Z

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_3

    const/4 v0, 0x1

    goto :goto_0

    :cond_3
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p1, v0, v1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p1, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    iget v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo0:I

    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    :cond_4
    invoke-static {p0}, Lcom/ninja/engine/jG;->o000Oo0(Landroid/view/View;)V

    :cond_5
    return-void
.end method

.method public setStatusBarScrimColor(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v0, p1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/OooO00o;->setStatusBarScrim(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setStatusBarScrimResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/oO0O0oO;->OooOO0o(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/OooO00o;->setStatusBarScrim(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o0000Ooo(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooOo0o()V

    return-void
.end method

.method public setTitleCollapseMode(I)V
    .locals 2

    iput p1, p0, Lcom/google/android/material/appbar/OooO00o;->OoooO0:I

    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooOOOO()Z

    move-result p1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o0O0O00(Z)V

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Lcom/google/android/material/appbar/AppBarLayout;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/google/android/material/appbar/AppBarLayout;

    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/OooO00o;->OooO0OO(Lcom/google/android/material/appbar/AppBarLayout;)V

    :cond_0
    if-eqz p1, :cond_1

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    if-nez p1, :cond_1

    invoke-direct {p0}, Lcom/google/android/material/appbar/OooO00o;->getDefaultContentScrimColorForTitleCollapseFadeMode()I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/OooO00o;->setContentScrimColor(I)V

    :cond_1
    return-void
.end method

.method public setTitleEllipsize(Landroid/text/TextUtils$TruncateAt;)V
    .locals 1
    .param p1    # Landroid/text/TextUtils$TruncateAt;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o00000oo(Landroid/text/TextUtils$TruncateAt;)V

    return-void
.end method

.method public setTitleEnabled(Z)V
    .locals 1

    iget-boolean v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooo:Z

    if-eq p1, v0, :cond_0

    iput-boolean p1, p0, Lcom/google/android/material/appbar/OooO00o;->OooOooo:Z

    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooOo0o()V

    invoke-virtual {p0}, Lcom/google/android/material/appbar/OooO00o;->OooOoO()V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_0
    return-void
.end method

.method public setTitlePositionInterpolator(Landroid/animation/TimeInterpolator;)V
    .locals 1
    .param p1    # Landroid/animation/TimeInterpolator;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o00000O(Landroid/animation/TimeInterpolator;)V

    return-void
.end method

.method public setVisibility(I)V
    .locals 2

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    const/4 v0, 0x0

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v1

    if-eq v1, p1, :cond_1

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1, p1, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    :cond_1
    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v1

    if-eq v1, p1, :cond_2

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1, p1, v0}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    :cond_2
    return-void
.end method

.method public verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00O:Landroid/graphics/drawable/Drawable;

    if-eq p1, v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    if-ne p1, v0, :cond_0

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
