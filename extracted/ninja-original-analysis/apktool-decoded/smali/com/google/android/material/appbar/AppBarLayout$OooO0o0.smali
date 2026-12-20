.class public Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;
.super Landroid/widget/LinearLayout$LayoutParams;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/appbar/AppBarLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/appbar/AppBarLayout$OooO0o0$OooO00o;,
        Lcom/google/android/material/appbar/AppBarLayout$OooO0o0$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO:I = 0x10

.field public static final OooO0Oo:I = 0x0

.field public static final OooO0o:I = 0x2

.field public static final OooO0o0:I = 0x1

.field public static final OooO0oO:I = 0x4

.field public static final OooO0oo:I = 0x8

.field public static final OooOO0:I = 0x20

.field public static final OooOO0O:I = 0x5

.field public static final OooOO0o:I = 0x11

.field public static final OooOOO:I = 0x0

.field public static final OooOOO0:I = 0xa

.field public static final OooOOOO:I = 0x1


# instance fields
.field public OooO00o:I

.field public OooO0O0:Lcom/google/android/material/appbar/AppBarLayout$OooO0OO;

.field public OooO0OO:Landroid/view/animation/Interpolator;


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 p1, 0x1

    iput p1, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    return-void
.end method

.method public constructor <init>(IIF)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    const/4 p1, 0x1

    iput p1, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    sget-object v0, Lcom/ninja/engine/ak$OooOOOO;->o00000:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    sget v0, Lcom/ninja/engine/ak$OooOOOO;->o00000O:I

    const/4 v1, 0x0

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    iput v0, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    sget v0, Lcom/ninja/engine/ak$OooOOOO;->o00000O0:I

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO0o(I)V

    sget v0, Lcom/ninja/engine/ak$OooOOOO;->o00000OO:I

    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v0

    if-eqz v0, :cond_0

    sget v0, Lcom/ninja/engine/ak$OooOOOO;->o00000OO:I

    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    invoke-static {p1, v0}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO0OO:Landroid/view/animation/Interpolator;

    :cond_0
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup$LayoutParams;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 p1, 0x1

    iput p1, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup$MarginLayoutParams;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    const/4 p1, 0x1

    iput p1, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    return-void
.end method

.method public constructor <init>(Landroid/widget/LinearLayout$LayoutParams;)V
    .locals 0
    .annotation build Lcom/ninja/engine/am;
        value = 0x13
    .end annotation

    .line 6
    invoke-direct {p0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/widget/LinearLayout$LayoutParams;)V

    const/4 p1, 0x1

    iput p1, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;)V
    .locals 1
    .param p1    # Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x13
    .end annotation

    .line 7
    invoke-direct {p0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/widget/LinearLayout$LayoutParams;)V

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    iget v0, p1, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    iput v0, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    iget-object v0, p1, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO0O0:Lcom/google/android/material/appbar/AppBarLayout$OooO0OO;

    iput-object v0, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO0O0:Lcom/google/android/material/appbar/AppBarLayout$OooO0OO;

    iget-object p1, p1, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO0OO:Landroid/view/animation/Interpolator;

    iput-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO0OO:Landroid/view/animation/Interpolator;

    return-void
.end method


# virtual methods
.method public OooO(Landroid/view/animation/Interpolator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO0OO:Landroid/view/animation/Interpolator;

    return-void
.end method

.method public final OooO00o(I)Lcom/google/android/material/appbar/AppBarLayout$OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance p1, Lcom/google/android/material/appbar/AppBarLayout$OooO0Oo;

    invoke-direct {p1}, Lcom/google/android/material/appbar/AppBarLayout$OooO0Oo;-><init>()V

    return-object p1
.end method

.method public OooO0O0()Lcom/google/android/material/appbar/AppBarLayout$OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO0O0:Lcom/google/android/material/appbar/AppBarLayout$OooO0OO;

    return-object v0
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    return v0
.end method

.method public OooO0Oo()Landroid/view/animation/Interpolator;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO0OO:Landroid/view/animation/Interpolator;

    return-object v0
.end method

.method public OooO0o(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o(I)Lcom/google/android/material/appbar/AppBarLayout$OooO0OO;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO0O0:Lcom/google/android/material/appbar/AppBarLayout$OooO0OO;

    return-void
.end method

.method public OooO0o0()Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    and-int/lit8 v0, v0, 0xa

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    return v2
.end method

.method public OooO0oO(Lcom/google/android/material/appbar/AppBarLayout$OooO0OO;)V
    .locals 0
    .param p1    # Lcom/google/android/material/appbar/AppBarLayout$OooO0OO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO0O0:Lcom/google/android/material/appbar/AppBarLayout$OooO0OO;

    return-void
.end method

.method public OooO0oo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/material/appbar/AppBarLayout$OooO0o0;->OooO00o:I

    return-void
.end method
