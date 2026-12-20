.class public Lcom/google/android/material/search/OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooOOOo:J = 0x12cL

.field public static final OooOOo:J = 0xfaL

.field public static final OooOOo0:J = 0x32L

.field public static final OooOOoo:J = 0x96L

.field public static final OooOo:J = 0x0L

.field public static final OooOo0:J = 0x12cL

.field public static final OooOo00:J = 0x4bL

.field public static final OooOo0O:J = 0xfaL

.field public static final OooOo0o:J = 0x2aL

.field public static final OooOoO:J = 0x0L

.field public static final OooOoO0:J = 0x53L

.field public static final OooOoOO:J = 0xfaL

.field public static final OooOoo:J = 0x15eL

.field public static final OooOoo0:F = 0.95f

.field public static final OooOooO:J = 0x96L

.field public static final OooOooo:J = 0x12cL


# instance fields
.field public final OooO:Landroid/widget/EditText;

.field public final OooO00o:Lcom/google/android/material/search/SearchView;

.field public final OooO0O0:Landroid/view/View;

.field public final OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

.field public final OooO0Oo:Landroid/widget/FrameLayout;

.field public final OooO0o:Landroidx/appcompat/widget/Toolbar;

.field public final OooO0o0:Landroid/widget/FrameLayout;

.field public final OooO0oO:Landroidx/appcompat/widget/Toolbar;

.field public final OooO0oo:Landroid/widget/TextView;

.field public final OooOO0:Landroid/widget/ImageButton;

.field public final OooOO0O:Landroid/view/View;

.field public final OooOO0o:Lcom/google/android/material/internal/TouchObserverFrameLayout;

.field public OooOOO:Landroid/animation/AnimatorSet;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooOOO0:Lcom/ninja/engine/e5;

.field public OooOOOO:Lcom/google/android/material/search/SearchBar;


# direct methods
.method public constructor <init>(Lcom/google/android/material/search/SearchView;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    iget-object v0, p1, Lcom/google/android/material/search/SearchView;->OooOOoo:Landroid/view/View;

    iput-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0O0:Landroid/view/View;

    iget-object v0, p1, Lcom/google/android/material/search/SearchView;->OooOo00:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    iput-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->OooOo0o:Landroid/widget/FrameLayout;

    iput-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0Oo:Landroid/widget/FrameLayout;

    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->OooOo:Landroid/widget/FrameLayout;

    iput-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0o0:Landroid/widget/FrameLayout;

    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->OooOoO0:Lcom/google/android/material/appbar/MaterialToolbar;

    iput-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0o:Landroidx/appcompat/widget/Toolbar;

    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->OooOoO:Landroidx/appcompat/widget/Toolbar;

    iput-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0oO:Landroidx/appcompat/widget/Toolbar;

    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->OooOoOO:Landroid/widget/TextView;

    iput-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0oo:Landroid/widget/TextView;

    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->OooOoo0:Landroid/widget/EditText;

    iput-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO:Landroid/widget/EditText;

    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->OooOoo:Landroid/widget/ImageButton;

    iput-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOO0:Landroid/widget/ImageButton;

    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->OooOooO:Landroid/view/View;

    iput-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOO0O:Landroid/view/View;

    iget-object p1, p1, Lcom/google/android/material/search/SearchView;->OooOooo:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    iput-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooOO0o:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    new-instance p1, Lcom/ninja/engine/e5;

    invoke-direct {p1, v0}, Lcom/ninja/engine/e5;-><init>(Landroid/view/View;)V

    iput-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO0:Lcom/ninja/engine/e5;

    return-void
.end method

.method public static synthetic OooO(Lcom/google/android/material/search/OooO0O0;)Lcom/google/android/material/search/SearchBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    return-object p0
.end method

.method public static synthetic OooO00o(Lcom/google/android/material/search/OooO0O0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/search/OooO0O0;->OoooO0()V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/google/android/material/search/OooO0O0;FFLandroid/graphics/Rect;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/android/material/search/OooO0O0;->Oooo(FFLandroid/graphics/Rect;Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/oOOOoOoO;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/google/android/material/search/OooO0O0;->Oooo0oO(Lcom/ninja/engine/oOOOoOoO;Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/google/android/material/search/OooO0O0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/search/OooO0O0;->OoooO00()V

    return-void
.end method

.method public static synthetic OooO0o(Lcom/google/android/material/search/OooO0O0;)Lcom/google/android/material/search/SearchView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    return-object p0
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/oOoo0O;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/google/android/material/search/OooO0O0;->Oooo0oo(Lcom/ninja/engine/oOoo0O;Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method public static synthetic OooO0oO(Lcom/google/android/material/search/OooO0O0;)Lcom/google/android/material/internal/ClippableRoundedCornerLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    return-object p0
.end method

.method public static synthetic OooO0oo(Lcom/google/android/material/search/OooO0O0;F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OoooOO0(F)V

    return-void
.end method

.method public static synthetic Oooo0oO(Lcom/ninja/engine/oOOOoOoO;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOoOoO;->OooOOoo(F)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic Oooo0oo(Lcom/ninja/engine/oOoo0O;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoo0O;->OooO00o(F)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final OooOO0(Landroid/animation/AnimatorSet;)V
    .locals 8

    .line 1
    const/4 v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    iget-object v3, p0, Lcom/google/android/material/search/OooO0O0;->OooO0o:Landroidx/appcompat/widget/Toolbar;

    invoke-static {v3}, Lcom/ninja/engine/oA;->OooO0O0(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    move-result-object v3

    if-nez v3, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, v3}, Lcom/google/android/material/search/OooO0O0;->OooOoo(Landroid/view/View;)I

    move-result v4

    int-to-float v4, v4

    const/4 v5, 0x0

    new-array v6, v0, [F

    aput v4, v6, v2

    aput v5, v6, v1

    invoke-static {v6}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v4

    new-array v6, v1, [Landroid/view/View;

    aput-object v3, v6, v2

    invoke-static {v6}, Lcom/ninja/engine/H7;->OooOOO([Landroid/view/View;)Lcom/ninja/engine/H7;

    move-result-object v6

    invoke-virtual {v4, v6}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {p0}, Lcom/google/android/material/search/OooO0O0;->OooOooo()I

    move-result v6

    int-to-float v6, v6

    new-array v7, v0, [F

    aput v6, v7, v2

    aput v5, v7, v1

    invoke-static {v7}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v5

    new-array v6, v1, [Landroid/view/View;

    aput-object v3, v6, v2

    invoke-static {v6}, Lcom/ninja/engine/H7;->OooOOOo([Landroid/view/View;)Lcom/ninja/engine/H7;

    move-result-object v3

    invoke-virtual {v5, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    new-array v0, v0, [Landroid/animation/Animator;

    aput-object v4, v0, v2

    aput-object v5, v0, v1

    invoke-virtual {p1, v0}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    return-void
.end method

.method public final OooOO0O(Landroid/animation/AnimatorSet;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0o:Landroidx/appcompat/widget/Toolbar;

    invoke-static {v0}, Lcom/ninja/engine/oA;->OooO0o0(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageButton;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/oOOOOoO;->OooOOo0(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-virtual {v1}, Lcom/google/android/material/search/SearchView;->OooOoO0()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/search/OooO0O0;->OooOOO0(Landroid/animation/AnimatorSet;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/search/OooO0O0;->OooOOO(Landroid/animation/AnimatorSet;Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0, v0}, Lcom/google/android/material/search/OooO0O0;->o000oOoO(Landroid/graphics/drawable/Drawable;)V

    :goto_0
    return-void
.end method

.method public final OooOO0o(Landroid/animation/AnimatorSet;)V
    .locals 8

    .line 1
    const/4 v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    iget-object v3, p0, Lcom/google/android/material/search/OooO0O0;->OooO0o:Landroidx/appcompat/widget/Toolbar;

    invoke-static {v3}, Lcom/ninja/engine/oA;->OooO0o0(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageButton;

    move-result-object v3

    if-nez v3, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, v3}, Lcom/google/android/material/search/OooO0O0;->OooOooO(Landroid/view/View;)I

    move-result v4

    int-to-float v4, v4

    const/4 v5, 0x0

    new-array v6, v0, [F

    aput v4, v6, v2

    aput v5, v6, v1

    invoke-static {v6}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v4

    new-array v6, v1, [Landroid/view/View;

    aput-object v3, v6, v2

    invoke-static {v6}, Lcom/ninja/engine/H7;->OooOOO([Landroid/view/View;)Lcom/ninja/engine/H7;

    move-result-object v6

    invoke-virtual {v4, v6}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {p0}, Lcom/google/android/material/search/OooO0O0;->OooOooo()I

    move-result v6

    int-to-float v6, v6

    new-array v7, v0, [F

    aput v6, v7, v2

    aput v5, v7, v1

    invoke-static {v7}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v5

    new-array v6, v1, [Landroid/view/View;

    aput-object v3, v6, v2

    invoke-static {v6}, Lcom/ninja/engine/H7;->OooOOOo([Landroid/view/View;)Lcom/ninja/engine/H7;

    move-result-object v3

    invoke-virtual {v5, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    new-array v0, v0, [Landroid/animation/Animator;

    aput-object v4, v0, v2

    aput-object v5, v0, v1

    invoke-virtual {p1, v0}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    return-void
.end method

.method public final OooOOO(Landroid/animation/AnimatorSet;Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oOoo0O;

    if-eqz v0, :cond_0

    check-cast p2, Lcom/ninja/engine/oOoo0O;

    const/4 v0, 0x2

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    new-instance v1, Lcom/ninja/engine/yp;

    invoke-direct {v1, p2}, Lcom/ninja/engine/yp;-><init>(Lcom/ninja/engine/oOoo0O;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    const/4 p2, 0x1

    new-array p2, p2, [Landroid/animation/Animator;

    const/4 v1, 0x0

    aput-object v0, p2, v1

    invoke-virtual {p1, p2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    :cond_0
    return-void

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final OooOOO0(Landroid/animation/AnimatorSet;Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oOOOoOoO;

    if-eqz v0, :cond_0

    check-cast p2, Lcom/ninja/engine/oOOOoOoO;

    const/4 v0, 0x2

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    new-instance v1, Lcom/ninja/engine/wp;

    invoke-direct {v1, p2}, Lcom/ninja/engine/wp;-><init>(Lcom/ninja/engine/oOOOoOoO;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    const/4 p2, 0x1

    new-array p2, p2, [Landroid/animation/Animator;

    const/4 v1, 0x0

    aput-object v0, p2, v1

    invoke-virtual {p1, p2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    :cond_0
    return-void

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public OooOOOO()V
    .locals 2
    .annotation build Lcom/ninja/engine/am;
        value = 0x22
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO0:Lcom/ninja/engine/e5;

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/e5;->OooO0oO(Landroid/view/View;)V

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO:Landroid/animation/AnimatorSet;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lcom/ninja/engine/tp;->OooO00o(Landroid/animation/AnimatorSet;)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO:Landroid/animation/AnimatorSet;

    return-void
.end method

.method public OooOOOo()V
    .locals 4
    .annotation build Lcom/ninja/engine/am;
        value = 0x22
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/search/OooO0O0;->Oooo0o()Landroid/animation/AnimatorSet;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/up;->OooO00o(Landroid/animation/AnimatorSet;)J

    move-result-wide v0

    iget-object v2, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO0:Lcom/ninja/engine/e5;

    iget-object v3, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v2, v0, v1, v3}, Lcom/ninja/engine/e5;->OooOO0(JLandroid/view/View;)V

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO:Landroid/animation/AnimatorSet;

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/google/android/material/search/OooO0O0;->OooOo00(Z)Landroid/animation/AnimatorSet;

    move-result-object v0

    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO:Landroid/animation/AnimatorSet;

    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->resume()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO:Landroid/animation/AnimatorSet;

    return-void
.end method

.method public OooOOo()Lcom/ninja/engine/e5;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO0:Lcom/ninja/engine/e5;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooOOo0(Z)Landroid/animation/Animator;
    .locals 3

    .line 1
    const/4 v0, 0x2

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    if-eqz p1, :cond_0

    const-wide/16 v1, 0x12c

    goto :goto_0

    :cond_0
    const-wide/16 v1, 0xfa

    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    sget-object v1, Lcom/ninja/engine/o00O0oOo;->OooO0O0:Landroid/animation/TimeInterpolator;

    invoke-static {p1, v1}, Lcom/ninja/engine/kn;->OooO00o(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->OooOoo0()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0oO:Landroidx/appcompat/widget/Toolbar;

    invoke-static {p1}, Lcom/ninja/engine/oA;->OooO0O0(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    move-result-object p1

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0o:Landroidx/appcompat/widget/Toolbar;

    invoke-static {v1}, Lcom/ninja/engine/oA;->OooO0O0(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    move-result-object v1

    new-instance v2, Lcom/ninja/engine/oOooo00;

    invoke-direct {v2, p1, v1}, Lcom/ninja/engine/oOooo00;-><init>(Landroid/view/View;Landroid/view/View;)V

    invoke-virtual {v0, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    :cond_1
    return-object v0

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final OooOOoo(Z)Landroid/animation/AnimatorSet;
    .locals 3

    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    invoke-virtual {p0, v0}, Lcom/google/android/material/search/OooO0O0;->OooOO0O(Landroid/animation/AnimatorSet;)V

    if-eqz p1, :cond_0

    const-wide/16 v1, 0x12c

    goto :goto_0

    :cond_0
    const-wide/16 v1, 0xfa

    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    sget-object v1, Lcom/ninja/engine/o00O0oOo;->OooO0O0:Landroid/animation/TimeInterpolator;

    invoke-static {p1, v1}, Lcom/ninja/engine/kn;->OooO00o(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    return-object v0
.end method

.method public final OooOo(Z)Landroid/animation/Animator;
    .locals 3

    .line 1
    const/4 v0, 0x2

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    if-eqz p1, :cond_0

    const-wide/16 v1, 0x12c

    goto :goto_0

    :cond_0
    const-wide/16 v1, 0xfa

    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    sget-object v1, Lcom/ninja/engine/o00O0oOo;->OooO0O0:Landroid/animation/TimeInterpolator;

    invoke-static {p1, v1}, Lcom/ninja/engine/kn;->OooO00o(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooOO0o:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    const/4 v1, 0x1

    new-array v1, v1, [Landroid/view/View;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    invoke-static {v1}, Lcom/ninja/engine/H7;->OooO0oo([Landroid/view/View;)Lcom/ninja/engine/H7;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    return-object v0

    nop

    :array_0
    .array-data 4
        0x3f733333    # 0.95f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final OooOo0(Z)Landroid/animation/Animator;
    .locals 3

    .line 1
    const/4 v0, 0x2

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    if-eqz p1, :cond_0

    const-wide/16 v1, 0x32

    goto :goto_0

    :cond_0
    const-wide/16 v1, 0x2a

    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    if-eqz p1, :cond_1

    const-wide/16 v1, 0xfa

    goto :goto_1

    :cond_1
    const-wide/16 v1, 0x0

    :goto_1
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    sget-object v1, Lcom/ninja/engine/o00O0oOo;->OooO00o:Landroid/animation/TimeInterpolator;

    invoke-static {p1, v1}, Lcom/ninja/engine/kn;->OooO00o(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooOO0:Landroid/widget/ImageButton;

    const/4 v1, 0x1

    new-array v1, v1, [Landroid/view/View;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    invoke-static {v1}, Lcom/ninja/engine/H7;->OooO0o([Landroid/view/View;)Lcom/ninja/engine/H7;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    return-object v0

    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final OooOo00(Z)Landroid/animation/AnimatorSet;
    .locals 3

    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    invoke-virtual {p0, v0}, Lcom/google/android/material/search/OooO0O0;->OooOO0o(Landroid/animation/AnimatorSet;)V

    invoke-virtual {p0, v0}, Lcom/google/android/material/search/OooO0O0;->OooOO0(Landroid/animation/AnimatorSet;)V

    if-eqz p1, :cond_0

    const-wide/16 v1, 0x12c

    goto :goto_0

    :cond_0
    const-wide/16 v1, 0xfa

    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    sget-object v1, Lcom/ninja/engine/o00O0oOo;->OooO0O0:Landroid/animation/TimeInterpolator;

    invoke-static {p1, v1}, Lcom/ninja/engine/kn;->OooO00o(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    return-object v0
.end method

.method public final OooOo0O(Z)Landroid/animation/Animator;
    .locals 4

    .line 1
    const/4 v0, 0x2

    new-array v1, v0, [F

    fill-array-data v1, :array_0

    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v1

    if-eqz p1, :cond_0

    const-wide/16 v2, 0x96

    goto :goto_0

    :cond_0
    const-wide/16 v2, 0x53

    :goto_0
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    if-eqz p1, :cond_1

    const-wide/16 v2, 0x4b

    goto :goto_1

    :cond_1
    const-wide/16 v2, 0x0

    :goto_1
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    sget-object v2, Lcom/ninja/engine/o00O0oOo;->OooO00o:Landroid/animation/TimeInterpolator;

    invoke-static {p1, v2}, Lcom/ninja/engine/kn;->OooO00o(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooOO0O:Landroid/view/View;

    iget-object v2, p0, Lcom/google/android/material/search/OooO0O0;->OooOO0o:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    new-array v0, v0, [Landroid/view/View;

    const/4 v3, 0x0

    aput-object p1, v0, v3

    const/4 p1, 0x1

    aput-object v2, v0, p1

    invoke-static {v0}, Lcom/ninja/engine/H7;->OooO0o([Landroid/view/View;)Lcom/ninja/engine/H7;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    return-object v1

    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final OooOo0o(Z)Landroid/animation/Animator;
    .locals 5

    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OooOo0O(Z)Landroid/animation/Animator;

    move-result-object v1

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OooOoO0(Z)Landroid/animation/Animator;

    move-result-object v2

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OooOo(Z)Landroid/animation/Animator;

    move-result-object p1

    const/4 v3, 0x3

    new-array v3, v3, [Landroid/animation/Animator;

    const/4 v4, 0x0

    aput-object v1, v3, v4

    const/4 v1, 0x1

    aput-object v2, v3, v1

    const/4 v1, 0x2

    aput-object p1, v3, v1

    invoke-virtual {v0, v3}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    return-object v0
.end method

.method public final OooOoO(Z)Landroid/animation/Animator;
    .locals 2

    .line 1
    const/4 v0, 0x0

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0oO:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p0, p1, v0, v1}, Lcom/google/android/material/search/OooO0O0;->Oooo0OO(ZZLandroid/view/View;)Landroid/animation/Animator;

    move-result-object p1

    return-object p1
.end method

.method public final OooOoO0(Z)Landroid/animation/Animator;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOO0o:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v0, v0

    const v1, 0x3d4cccd0    # 0.050000012f

    mul-float v0, v0, v1

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    const/4 v1, 0x2

    new-array v1, v1, [F

    const/4 v2, 0x0

    aput v0, v1, v2

    const/4 v0, 0x0

    const/4 v3, 0x1

    aput v0, v1, v3

    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    if-eqz p1, :cond_0

    const-wide/16 v4, 0x12c

    goto :goto_0

    :cond_0
    const-wide/16 v4, 0xfa

    :goto_0
    invoke-virtual {v0, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    sget-object v1, Lcom/ninja/engine/o00O0oOo;->OooO0O0:Landroid/animation/TimeInterpolator;

    invoke-static {p1, v1}, Lcom/ninja/engine/kn;->OooO00o(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooOO0O:Landroid/view/View;

    new-array v1, v3, [Landroid/view/View;

    aput-object p1, v1, v2

    invoke-static {v1}, Lcom/ninja/engine/H7;->OooOOOo([Landroid/view/View;)Lcom/ninja/engine/H7;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    return-object v0
.end method

.method public final OooOoOO(Z)Landroid/animation/Animator;
    .locals 2

    .line 1
    const/4 v0, 0x1

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO:Landroid/widget/EditText;

    invoke-virtual {p0, p1, v0, v1}, Lcom/google/android/material/search/OooO0O0;->Oooo0OO(ZZLandroid/view/View;)Landroid/animation/Animator;

    move-result-object p1

    return-object p1
.end method

.method public final OooOoo(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-static {p1}, Lcom/ninja/engine/Q0;->OooO0O0(Landroid/view/ViewGroup$MarginLayoutParams;)I

    move-result p1

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-static {v0}, Lcom/ninja/engine/qH;->OooOOoo(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v0

    sub-int/2addr v0, p1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v1

    sub-int/2addr v0, v1

    add-int/2addr v0, p1

    :goto_0
    return v0
.end method

.method public final OooOoo0(Z)Landroid/animation/AnimatorSet;
    .locals 14

    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x2

    new-instance v3, Landroid/animation/AnimatorSet;

    invoke-direct {v3}, Landroid/animation/AnimatorSet;-><init>()V

    iget-object v4, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO:Landroid/animation/AnimatorSet;

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OooOOoo(Z)Landroid/animation/AnimatorSet;

    move-result-object v4

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OooOo00(Z)Landroid/animation/AnimatorSet;

    move-result-object v5

    new-array v6, v2, [Landroid/animation/Animator;

    aput-object v4, v6, v1

    aput-object v5, v6, v0

    invoke-virtual {v3, v6}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->Oooo00o(Z)Landroid/animation/Animator;

    move-result-object v4

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->Oooo00O(Z)Landroid/animation/Animator;

    move-result-object v5

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OooOo0(Z)Landroid/animation/Animator;

    move-result-object v6

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OooOo0o(Z)Landroid/animation/Animator;

    move-result-object v7

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->Oooo000(Z)Landroid/animation/Animator;

    move-result-object v8

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OooOoO(Z)Landroid/animation/Animator;

    move-result-object v9

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OooOOo0(Z)Landroid/animation/Animator;

    move-result-object v10

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OooOoOO(Z)Landroid/animation/Animator;

    move-result-object v11

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->Oooo0(Z)Landroid/animation/Animator;

    move-result-object v12

    const/16 v13, 0x9

    new-array v13, v13, [Landroid/animation/Animator;

    aput-object v4, v13, v1

    aput-object v5, v13, v0

    aput-object v6, v13, v2

    const/4 v0, 0x3

    aput-object v7, v13, v0

    const/4 v0, 0x4

    aput-object v8, v13, v0

    const/4 v0, 0x5

    aput-object v9, v13, v0

    const/4 v0, 0x6

    aput-object v10, v13, v0

    const/4 v0, 0x7

    aput-object v11, v13, v0

    const/16 v0, 0x8

    aput-object v12, v13, v0

    invoke-virtual {v3, v13}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    new-instance v0, Lcom/google/android/material/search/OooO0O0$OooO0o0;

    invoke-direct {v0, p0, p1}, Lcom/google/android/material/search/OooO0O0$OooO0o0;-><init>(Lcom/google/android/material/search/OooO0O0;Z)V

    invoke-virtual {v3, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    return-object v3
.end method

.method public final OooOooO(Landroid/view/View;)I
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-static {p1}, Lcom/ninja/engine/Q0;->OooO0OO(Landroid/view/ViewGroup$MarginLayoutParams;)I

    move-result p1

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-static {v0}, Lcom/ninja/engine/jG;->o00Oo0(Landroid/view/View;)I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-static {v1}, Lcom/ninja/engine/qH;->OooOOoo(Landroid/view/View;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v1

    iget-object v2, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    move-result v2

    sub-int/2addr v1, v2

    add-int/2addr v1, p1

    sub-int/2addr v1, v0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    move-result v1

    sub-int/2addr v1, p1

    add-int/2addr v1, v0

    :goto_0
    return v1
.end method

.method public final OooOooo()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0o0:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0o0:Landroid/widget/FrameLayout;

    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    move-result v1

    add-int/2addr v0, v1

    div-int/lit8 v0, v0, 0x2

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v1

    iget-object v2, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    move-result v2

    add-int/2addr v1, v2

    div-int/lit8 v1, v1, 0x2

    sub-int/2addr v1, v0

    return v1
.end method

.method public final synthetic Oooo(FFLandroid/graphics/Rect;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p4}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    move-result p4

    invoke-static {p1, p2, p4}, Lcom/ninja/engine/o00O0oOo;->OooO00o(FFF)F

    move-result p1

    iget-object p2, p0, Lcom/google/android/material/search/OooO0O0;->OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    invoke-virtual {p2, p3, p1}, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->OooO0OO(Landroid/graphics/Rect;F)V

    return-void
.end method

.method public final Oooo0(Z)Landroid/animation/Animator;
    .locals 2

    .line 1
    const/4 v0, 0x1

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0oo:Landroid/widget/TextView;

    invoke-virtual {p0, p1, v0, v1}, Lcom/google/android/material/search/OooO0O0;->Oooo0OO(ZZLandroid/view/View;)Landroid/animation/Animator;

    move-result-object p1

    return-object p1
.end method

.method public final Oooo000(Z)Landroid/animation/Animator;
    .locals 2

    .line 1
    const/4 v0, 0x0

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0Oo:Landroid/widget/FrameLayout;

    invoke-virtual {p0, p1, v0, v1}, Lcom/google/android/material/search/OooO0O0;->Oooo0OO(ZZLandroid/view/View;)Landroid/animation/Animator;

    move-result-object p1

    return-object p1
.end method

.method public final Oooo00O(Z)Landroid/animation/Animator;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO0:Lcom/ninja/engine/e5;

    invoke-virtual {v0}, Lcom/ninja/engine/e5;->OooOOO0()Landroid/graphics/Rect;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO0:Lcom/ninja/engine/e5;

    invoke-virtual {v1}, Lcom/ninja/engine/e5;->OooOO0o()Landroid/graphics/Rect;

    move-result-object v1

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-static {v0}, Lcom/ninja/engine/qH;->OooO0Oo(Landroid/view/View;)Landroid/graphics/Rect;

    move-result-object v0

    :goto_0
    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    iget-object v2, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-static {v1, v2}, Lcom/ninja/engine/qH;->OooO0OO(Landroid/view/View;Landroid/view/View;)Landroid/graphics/Rect;

    move-result-object v1

    :goto_1
    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2, v1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    iget-object v3, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v3}, Lcom/google/android/material/search/SearchBar;->getCornerSize()F

    move-result v3

    iget-object v4, p0, Lcom/google/android/material/search/OooO0O0;->OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    invoke-virtual {v4}, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->getCornerRadius()F

    move-result v4

    iget-object v5, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO0:Lcom/ninja/engine/e5;

    invoke-virtual {v5}, Lcom/ninja/engine/e5;->OooOO0O()I

    move-result v5

    int-to-float v5, v5

    invoke-static {v4, v5}, Ljava/lang/Math;->max(FF)F

    move-result v4

    new-instance v5, Lcom/ninja/engine/Yk;

    invoke-direct {v5, v2}, Lcom/ninja/engine/Yk;-><init>(Landroid/graphics/Rect;)V

    const/4 v6, 0x2

    new-array v6, v6, [Ljava/lang/Object;

    const/4 v7, 0x0

    aput-object v1, v6, v7

    const/4 v1, 0x1

    aput-object v0, v6, v1

    invoke-static {v5, v6}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    move-result-object v0

    new-instance v1, Lcom/ninja/engine/vp;

    invoke-direct {v1, p0, v3, v4, v2}, Lcom/ninja/engine/vp;-><init>(Lcom/google/android/material/search/OooO0O0;FFLandroid/graphics/Rect;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    if-eqz p1, :cond_2

    const-wide/16 v1, 0x12c

    goto :goto_2

    :cond_2
    const-wide/16 v1, 0xfa

    :goto_2
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    sget-object v1, Lcom/ninja/engine/o00O0oOo;->OooO0O0:Landroid/animation/TimeInterpolator;

    invoke-static {p1, v1}, Lcom/ninja/engine/kn;->OooO00o(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    return-object v0
.end method

.method public final Oooo00o(Z)Landroid/animation/Animator;
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    sget-object v0, Lcom/ninja/engine/o00O0oOo;->OooO00o:Landroid/animation/TimeInterpolator;

    goto :goto_0

    :cond_0
    sget-object v0, Lcom/ninja/engine/o00O0oOo;->OooO0O0:Landroid/animation/TimeInterpolator;

    :goto_0
    const/4 v1, 0x2

    new-array v1, v1, [F

    fill-array-data v1, :array_0

    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v1

    if-eqz p1, :cond_1

    const-wide/16 v2, 0x12c

    goto :goto_1

    :cond_1
    const-wide/16 v2, 0xfa

    :goto_1
    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    invoke-static {p1, v0}, Lcom/ninja/engine/kn;->OooO00o(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0O0:Landroid/view/View;

    const/4 v0, 0x1

    new-array v0, v0, [Landroid/view/View;

    const/4 v2, 0x0

    aput-object p1, v0, v2

    invoke-static {v0}, Lcom/ninja/engine/H7;->OooO0o([Landroid/view/View;)Lcom/ninja/engine/H7;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    return-object v1

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final Oooo0O0(Z)Landroid/animation/AnimatorSet;
    .locals 4

    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    invoke-virtual {p0}, Lcom/google/android/material/search/OooO0O0;->Oooo0o0()Landroid/animation/Animator;

    move-result-object v1

    const/4 v2, 0x1

    new-array v2, v2, [Landroid/animation/Animator;

    const/4 v3, 0x0

    aput-object v1, v2, v3

    invoke-virtual {v0, v2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    invoke-virtual {p0, v0}, Lcom/google/android/material/search/OooO0O0;->OooOO0O(Landroid/animation/AnimatorSet;)V

    sget-object v1, Lcom/ninja/engine/o00O0oOo;->OooO0O0:Landroid/animation/TimeInterpolator;

    invoke-static {p1, v1}, Lcom/ninja/engine/kn;->OooO00o(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    if-eqz p1, :cond_0

    const-wide/16 v1, 0x15e

    goto :goto_0

    :cond_0
    const-wide/16 v1, 0x12c

    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    return-object v0
.end method

.method public final Oooo0OO(ZZLandroid/view/View;)Landroid/animation/Animator;
    .locals 6

    .line 1
    const/4 v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz p2, :cond_0

    invoke-virtual {p0, p3}, Lcom/google/android/material/search/OooO0O0;->OooOooO(Landroid/view/View;)I

    move-result p2

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p3}, Lcom/google/android/material/search/OooO0O0;->OooOoo(Landroid/view/View;)I

    move-result p2

    :goto_0
    int-to-float p2, p2

    const/4 v3, 0x0

    new-array v4, v0, [F

    aput p2, v4, v2

    aput v3, v4, v1

    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p2

    new-array v4, v1, [Landroid/view/View;

    aput-object p3, v4, v2

    invoke-static {v4}, Lcom/ninja/engine/H7;->OooOOO([Landroid/view/View;)Lcom/ninja/engine/H7;

    move-result-object v4

    invoke-virtual {p2, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {p0}, Lcom/google/android/material/search/OooO0O0;->OooOooo()I

    move-result v4

    int-to-float v4, v4

    new-array v5, v0, [F

    aput v4, v5, v2

    aput v3, v5, v1

    invoke-static {v5}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v3

    new-array v4, v1, [Landroid/view/View;

    aput-object p3, v4, v2

    invoke-static {v4}, Lcom/ninja/engine/H7;->OooOOOo([Landroid/view/View;)Lcom/ninja/engine/H7;

    move-result-object p3

    invoke-virtual {v3, p3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    new-instance p3, Landroid/animation/AnimatorSet;

    invoke-direct {p3}, Landroid/animation/AnimatorSet;-><init>()V

    new-array v0, v0, [Landroid/animation/Animator;

    aput-object p2, v0, v2

    aput-object v3, v0, v1

    invoke-virtual {p3, v0}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    if-eqz p1, :cond_1

    const-wide/16 v0, 0x12c

    goto :goto_1

    :cond_1
    const-wide/16 v0, 0xfa

    :goto_1
    invoke-virtual {p3, v0, v1}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    sget-object p2, Lcom/ninja/engine/o00O0oOo;->OooO0O0:Landroid/animation/TimeInterpolator;

    invoke-static {p1, p2}, Lcom/ninja/engine/kn;->OooO00o(ZLandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    move-result-object p1

    invoke-virtual {p3, p1}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    return-object p3
.end method

.method public Oooo0o()Landroid/animation/AnimatorSet;
    .locals 1
    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/search/OooO0O0;->Ooooo00()Landroid/animation/AnimatorSet;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/search/OooO0O0;->Ooooo0o()Landroid/animation/AnimatorSet;

    move-result-object v0

    return-object v0
.end method

.method public final Oooo0o0()Landroid/animation/Animator;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v0, v0

    const/4 v1, 0x2

    new-array v1, v1, [F

    const/4 v2, 0x0

    aput v0, v1, v2

    const/4 v0, 0x0

    const/4 v3, 0x1

    aput v0, v1, v3

    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    new-array v3, v3, [Landroid/view/View;

    aput-object v1, v3, v2

    invoke-static {v3}, Lcom/ninja/engine/H7;->OooOOOo([Landroid/view/View;)Lcom/ninja/engine/H7;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    return-object v0
.end method

.method public final OoooO(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->OooOoo0()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0o:Landroidx/appcompat/widget/Toolbar;

    invoke-static {v0}, Lcom/ninja/engine/oA;->OooO0O0(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    :cond_0
    return-void
.end method

.method public final synthetic OoooO0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationY(F)V

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lcom/google/android/material/search/OooO0O0;->Oooo0O0(Z)Landroid/animation/AnimatorSet;

    move-result-object v0

    new-instance v1, Lcom/google/android/material/search/OooO0O0$OooO0OO;

    invoke-direct {v1, p0}, Lcom/google/android/material/search/OooO0O0$OooO0OO;-><init>(Lcom/google/android/material/search/OooO0O0;)V

    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    return-void
.end method

.method public final synthetic OoooO00()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lcom/google/android/material/search/OooO0O0;->OooOoo0(Z)Landroid/animation/AnimatorSet;

    move-result-object v0

    new-instance v1, Lcom/google/android/material/search/OooO0O0$OooO00o;

    invoke-direct {v1, p0}, Lcom/google/android/material/search/OooO0O0$OooO00o;-><init>(Lcom/google/android/material/search/OooO0O0;)V

    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    return-void
.end method

.method public OoooO0O()Lcom/ninja/engine/o0O0oOO0;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO0:Lcom/ninja/engine/e5;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o1;->OooO0OO()Lcom/ninja/engine/o0O0oOO0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final OoooOO0(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOO0:Landroid/widget/ImageButton;

    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOO0O:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOO0o:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OoooO(F)V

    return-void
.end method

.method public final OoooOOO(Landroidx/appcompat/widget/Toolbar;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/oA;->OooO0O0(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    if-ge v1, v2, :cond_0

    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroid/view/View;->setClickable(Z)V

    invoke-virtual {v2, v0}, Landroid/view/View;->setFocusable(Z)V

    invoke-virtual {v2, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public OoooOOo(Lcom/google/android/material/search/SearchBar;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    return-void
.end method

.method public final OoooOo0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0oO:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->getMenu()Landroid/view/Menu;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroid/view/Menu;->clear()V

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v0}, Lcom/google/android/material/search/SearchBar;->getMenuResId()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->OooOoo0()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0oO:Landroidx/appcompat/widget/Toolbar;

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v1}, Lcom/google/android/material/search/SearchBar;->getMenuResId()I

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/Toolbar;->OooOoO(I)V

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0oO:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p0, v0}, Lcom/google/android/material/search/OooO0O0;->OoooOOO(Landroidx/appcompat/widget/Toolbar;)V

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0oO:Landroidx/appcompat/widget/Toolbar;

    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0oO:Landroidx/appcompat/widget/Toolbar;

    const/16 v1, 0x8

    goto :goto_0

    :goto_1
    return-void
.end method

.method public OoooOoO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/search/OooO0O0;->OooooO0()V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/search/OooO0O0;->OooooOO()V

    :goto_0
    return-void
.end method

.method public OoooOoo(Lcom/ninja/engine/o0O0oOO0;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/o0O0oOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO0:Lcom/ninja/engine/e5;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/e5;->OooOo00(Lcom/ninja/engine/o0O0oOO0;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final Ooooo00()Landroid/animation/AnimatorSet;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->OooOo()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->OooOo00()V

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/google/android/material/search/OooO0O0;->OooOoo0(Z)Landroid/animation/AnimatorSet;

    move-result-object v0

    new-instance v1, Lcom/google/android/material/search/OooO0O0$OooO0O0;

    invoke-direct {v1, p0}, Lcom/google/android/material/search/OooO0O0$OooO0O0;-><init>(Lcom/google/android/material/search/OooO0O0;)V

    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    return-object v0
.end method

.method public final Ooooo0o()Landroid/animation/AnimatorSet;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->OooOo()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->OooOo00()V

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/google/android/material/search/OooO0O0;->Oooo0O0(Z)Landroid/animation/AnimatorSet;

    move-result-object v0

    new-instance v1, Lcom/google/android/material/search/OooO0O0$OooO0Oo;

    invoke-direct {v1, p0}, Lcom/google/android/material/search/OooO0O0$OooO0Oo;-><init>(Lcom/google/android/material/search/OooO0O0;)V

    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    return-object v0
.end method

.method public final OooooO0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->OooOo()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->OoooOO0()V

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    sget-object v1, Lcom/google/android/material/search/SearchView$OooO0Oo;->OooOo0:Lcom/google/android/material/search/SearchView$OooO0Oo;

    invoke-virtual {v0, v1}, Lcom/google/android/material/search/SearchView;->setTransitionState(Lcom/google/android/material/search/SearchView$OooO0Oo;)V

    invoke-virtual {p0}, Lcom/google/android/material/search/OooO0O0;->OoooOo0()V

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO:Landroid/widget/EditText;

    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    invoke-virtual {v1}, Lcom/google/android/material/search/SearchBar;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setSelection(I)V

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    new-instance v1, Lcom/ninja/engine/xp;

    invoke-direct {v1, p0}, Lcom/ninja/engine/xp;-><init>(Lcom/google/android/material/search/OooO0O0;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final OooooOO()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-virtual {v0}, Lcom/google/android/material/search/SearchView;->OooOo()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lcom/ninja/engine/zp;

    invoke-direct {v1, v0}, Lcom/ninja/engine/zp;-><init>(Lcom/google/android/material/search/SearchView;)V

    const-wide/16 v2, 0x96

    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooO0OO:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    new-instance v1, Lcom/ninja/engine/Ap;

    invoke-direct {v1, p0}, Lcom/ninja/engine/Ap;-><init>(Lcom/google/android/material/search/OooO0O0;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public OooooOo(Lcom/ninja/engine/o0O0oOO0;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/o0O0oOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x22
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/o0O0oOO0;->OooO00o()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpg-float v0, v0, v1

    .line 7
    .line 8
    if-gtz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO0:Lcom/ninja/engine/e5;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOOO:Lcom/google/android/material/search/SearchBar;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchBar;->getCornerSize()F

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {v0, p1, v1, v2}, Lcom/ninja/engine/e5;->OooOo0O(Lcom/ninja/engine/o0O0oOO0;Landroid/view/View;F)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO:Landroid/animation/AnimatorSet;

    .line 23
    .line 24
    if-nez v0, :cond_3

    .line 25
    .line 26
    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->OooOo()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->OooOo00()V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooO00o:Lcom/google/android/material/search/SearchView;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->OooOoO0()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_2

    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    const/4 p1, 0x0

    .line 49
    invoke-virtual {p0, p1}, Lcom/google/android/material/search/OooO0O0;->OooOOoo(Z)Landroid/animation/AnimatorSet;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO:Landroid/animation/AnimatorSet;

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->start()V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO:Landroid/animation/AnimatorSet;

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->pause()V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    invoke-virtual {p1}, Lcom/ninja/engine/o0O0oOO0;->OooO00o()F

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    iget-object v1, p0, Lcom/google/android/material/search/OooO0O0;->OooOOO:Landroid/animation/AnimatorSet;

    .line 69
    .line 70
    invoke-virtual {v1}, Landroid/animation/AnimatorSet;->getDuration()J

    .line 71
    .line 72
    .line 73
    move-result-wide v1

    .line 74
    long-to-float v1, v1

    .line 75
    mul-float p1, p1, v1

    .line 76
    .line 77
    float-to-long v1, p1

    .line 78
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/XA;->OooO00o(Landroid/animation/AnimatorSet;J)V

    .line 79
    .line 80
    .line 81
    :goto_0
    return-void
.end method

.method public final o000oOoO(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oOOOoOoO;

    const/high16 v1, 0x3f800000    # 1.0f

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/ninja/engine/oOOOoOoO;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOoOoO;->OooOOoo(F)V

    :cond_0
    instance-of v0, p1, Lcom/ninja/engine/oOoo0O;

    if-eqz v0, :cond_1

    check-cast p1, Lcom/ninja/engine/oOoo0O;

    invoke-virtual {p1, v1}, Lcom/ninja/engine/oOoo0O;->OooO00o(F)V

    :cond_1
    return-void
.end method
