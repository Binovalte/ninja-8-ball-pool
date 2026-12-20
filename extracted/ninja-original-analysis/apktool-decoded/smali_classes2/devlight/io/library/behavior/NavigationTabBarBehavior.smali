.class public Ldevlight/io/library/behavior/NavigationTabBarBehavior;
.super Lcom/ninja/engine/ZF;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/ZF<",
        "Lcom/ninja/engine/k9;",
        ">;"
    }
.end annotation


# static fields
.field public static final Oooo0:I = 0x12c

.field public static final Oooo00o:Landroid/view/animation/Interpolator;


# instance fields
.field public OooOo:Landroid/animation/ObjectAnimator;

.field public OooOo0o:Lcom/ninja/engine/SG;

.field public OooOoO:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

.field public OooOoO0:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

.field public OooOoOO:I

.field public OooOoo:F

.field public OooOoo0:F

.field public OooOooO:F

.field public OooOooo:Z

.field public Oooo000:Z

.field public Oooo00O:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ninja/engine/o0O0OO0o;

    invoke-direct {v0}, Lcom/ninja/engine/o0O0OO0o;-><init>()V

    sput-object v0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Oooo00o:Landroid/view/animation/Interpolator;

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 1

    invoke-direct {p0}, Lcom/ninja/engine/ZF;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoOO:I

    const/4 v0, 0x0

    iput v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoo0:F

    iput v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoo:F

    iput v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOooO:F

    iput-boolean p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Oooo00O:Z

    return-void
.end method

.method public static synthetic OoooO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)F
    .locals 0

    .line 1
    iget p0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoo0:F

    return p0
.end method

.method public static synthetic OoooO0O(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoO0:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    return-object p0
.end method

.method public static synthetic OoooOO0(Ldevlight/io/library/behavior/NavigationTabBarBehavior;F)F
    .locals 0

    .line 1
    iput p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoo0:F

    return p1
.end method

.method public static synthetic OoooOOO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)F
    .locals 0

    .line 1
    iget p0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoo:F

    return p0
.end method

.method public static synthetic OoooOOo(Ldevlight/io/library/behavior/NavigationTabBarBehavior;F)F
    .locals 0

    .line 1
    iput p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoo:F

    return p1
.end method

.method public static synthetic OoooOo0(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)F
    .locals 0

    .line 1
    iget p0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOooO:F

    return p0
.end method

.method public static Ooooo0o(Lcom/ninja/engine/k9;)Ldevlight/io/library/behavior/NavigationTabBarBehavior;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o()Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    instance-of v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    check-cast p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    const-string v0, "The view is not associated with NavigationTabBarBehavior"

    .line 25
    .line 26
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 31
    .line 32
    const-string v0, "The view is not a child of CoordinatorLayout"

    .line 33
    .line 34
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0
.end method

.method public static Oooooo0(Landroid/view/View;I)Landroid/animation/ObjectAnimator;
    .locals 3

    .line 1
    sget-object v0, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    int-to-float p1, p1

    const/4 v1, 0x1

    new-array v1, v1, [F

    const/4 v2, 0x0

    aput p1, v1, v2

    invoke-static {p0, v0, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;
    .locals 0

    .line 1
    iget-object p0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoO:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    return-object p0
.end method


# virtual methods
.method public bridge synthetic OooOOO0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z
    .locals 0

    .line 1
    check-cast p2, Lcom/ninja/engine/k9;

    invoke-virtual {p0, p1, p2, p3}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooooOo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/ninja/engine/k9;Landroid/view/View;)Z

    move-result p1

    return p1
.end method

.method public bridge synthetic OooOOOo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z
    .locals 0

    .line 1
    check-cast p2, Lcom/ninja/engine/k9;

    invoke-virtual {p0, p1, p2, p3}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Oooooo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/ninja/engine/k9;Landroid/view/View;)Z

    move-result p1

    return p1
.end method

.method public bridge synthetic OooOOo0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/ninja/engine/k9;

    invoke-virtual {p0, p1, p2, p3}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooooO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/ninja/engine/k9;Landroid/view/View;)V

    return-void
.end method

.method public bridge synthetic OooOo00(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z
    .locals 0

    .line 1
    check-cast p2, Lcom/ninja/engine/k9;

    invoke-virtual {p0, p1, p2, p3}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Ooooooo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/ninja/engine/k9;I)Z

    move-result p1

    return p1
.end method

.method public bridge synthetic OooOoO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;IIII)V
    .locals 0

    .line 1
    check-cast p2, Lcom/ninja/engine/k9;

    invoke-virtual/range {p0 .. p7}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o0OoOo0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/ninja/engine/k9;Landroid/view/View;IIII)V

    return-void
.end method

.method public Oooo()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic Oooo00o(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;I)Z
    .locals 0

    .line 1
    check-cast p2, Lcom/ninja/engine/k9;

    invoke-virtual/range {p0 .. p5}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->ooOO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/ninja/engine/k9;Landroid/view/View;Landroid/view/View;I)Z

    move-result p1

    return p1
.end method

.method public bridge synthetic Oooo0oO()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/ZF;->Oooo0oO()I

    move-result v0

    return v0
.end method

.method public bridge synthetic Oooo0oo()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/ZF;->Oooo0oo()I

    move-result v0

    return v0
.end method

.method public OoooO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public OoooO00()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public final OoooOoO(Lcom/ninja/engine/k9;IZZ)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Oooo00O:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p4}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOoo(Lcom/ninja/engine/k9;Z)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOo0o:Lcom/ninja/engine/SG;

    .line 12
    .line 13
    int-to-float p2, p2

    .line 14
    invoke-virtual {p1, p2}, Lcom/ninja/engine/SG;->OooOoo0(F)Lcom/ninja/engine/SG;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lcom/ninja/engine/SG;->OooOoO0()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final OoooOoo(Lcom/ninja/engine/k9;Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOo0o:Lcom/ninja/engine/SG;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    const-wide/16 v3, 0x12c

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/jG;->OooO0oO(Landroid/view/View;)Lcom/ninja/engine/SG;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOo0o:Lcom/ninja/engine/SG;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    move-wide v1, v3

    .line 18
    :cond_0
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/SG;->OooOOoo(J)Lcom/ninja/engine/SG;

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOo0o:Lcom/ninja/engine/SG;

    .line 22
    .line 23
    new-instance v0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;-><init>(Ldevlight/io/library/behavior/NavigationTabBarBehavior;Lcom/ninja/engine/k9;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, v0}, Lcom/ninja/engine/SG;->OooOo(Lcom/ninja/engine/WG;)Lcom/ninja/engine/SG;

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOo0o:Lcom/ninja/engine/SG;

    .line 32
    .line 33
    sget-object p2, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Oooo00o:Landroid/view/animation/Interpolator;

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Lcom/ninja/engine/SG;->OooOo00(Landroid/view/animation/Interpolator;)Lcom/ninja/engine/SG;

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    if-eqz p2, :cond_2

    .line 40
    .line 41
    move-wide v1, v3

    .line 42
    :cond_2
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/SG;->OooOOoo(J)Lcom/ninja/engine/SG;

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOo0o:Lcom/ninja/engine/SG;

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/ninja/engine/SG;->OooO0Oo()V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method

.method public final Ooooo00(Lcom/ninja/engine/k9;IZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOo:Landroid/animation/ObjectAnimator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-static {p1, p2}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Oooooo0(Landroid/view/View;I)Landroid/animation/ObjectAnimator;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    iput-object p2, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOo:Landroid/animation/ObjectAnimator;

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    const-wide/16 v0, 0x12c

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const-wide/16 v0, 0x0

    .line 20
    .line 21
    :goto_0
    invoke-virtual {p2, v0, v1}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOo:Landroid/animation/ObjectAnimator;

    .line 25
    .line 26
    sget-object p3, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Oooo00o:Landroid/view/animation/Interpolator;

    .line 27
    .line 28
    invoke-virtual {p2, p3}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOo:Landroid/animation/ObjectAnimator;

    .line 32
    .line 33
    new-instance p3, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;

    .line 34
    .line 35
    invoke-direct {p3, p0, p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;-><init>(Ldevlight/io/library/behavior/NavigationTabBarBehavior;Lcom/ninja/engine/k9;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, p3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final OooooO0(Lcom/ninja/engine/k9;I)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Oooo00O:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, -0x1

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-ne p2, v0, :cond_1

    .line 10
    .line 11
    iget-boolean v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOooo:Z

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iput-boolean v2, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOooo:Z

    .line 16
    .line 17
    invoke-virtual {p0, p1, v2, v2, v1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOoO(Lcom/ninja/engine/k9;IZZ)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    if-ne p2, v1, :cond_2

    .line 22
    .line 23
    iget-boolean p2, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOooo:Z

    .line 24
    .line 25
    if-nez p2, :cond_2

    .line 26
    .line 27
    iput-boolean v1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOooo:Z

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    invoke-virtual {p0, p1, p2, v2, v1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOoO(Lcom/ninja/engine/k9;IZZ)V

    .line 34
    .line 35
    .line 36
    :cond_2
    :goto_0
    return-void
.end method

.method public OooooOO(Lcom/ninja/engine/k9;IZ)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOooo:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOooo:Z

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, v0, p3}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOoO(Lcom/ninja/engine/k9;IZZ)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public OooooOo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/ninja/engine/k9;Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p2, p3}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o00o0O(Lcom/ninja/engine/k9;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p3}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o00Ooo(Landroid/view/View;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1, p2, p3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOOO0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public Oooooo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/ninja/engine/k9;Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOOOo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public OoooooO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/ninja/engine/k9;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOOo0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Ooooooo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/ninja/engine/k9;I)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOo00(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public o00O0O(Lcom/ninja/engine/k9;Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOooo:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOooo:Z

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {p0, p1, v0, v1, p2}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOoO(Lcom/ninja/engine/k9;IZZ)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public o00Oo0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Oooo00O:Z

    return-void
.end method

.method public final o00Ooo(Landroid/view/View;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    instance-of v0, p1, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    iput-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoO:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    iget-boolean v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Oooo000:Z

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Oooo000:Z

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    iget p1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    int-to-float p1, p1

    iput p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOooO:F

    :cond_0
    return-void
.end method

.method public final o00o0O(Lcom/ninja/engine/k9;Landroid/view/View;)V
    .locals 4

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    instance-of v0, p2, Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    move-object v0, p2

    .line 8
    check-cast v0, Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 9
    .line 10
    iput-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoO0:Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    .line 11
    .line 12
    new-instance v1, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0OO;

    .line 13
    .line 14
    invoke-direct {v1, p0, p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0OO;-><init>(Ldevlight/io/library/behavior/NavigationTabBarBehavior;Lcom/ninja/engine/k9;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 18
    .line 19
    .line 20
    iget v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoOO:I

    .line 21
    .line 22
    const/4 v1, -0x1

    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooOoOO:I

    .line 30
    .line 31
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/k9;->getBarHeight()F

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    sub-float/2addr v0, v1

    .line 40
    float-to-int v0, v0

    .line 41
    invoke-virtual {p1}, Landroid/view/View;->bringToFront()V

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    invoke-virtual {p2, p1}, Landroid/view/View;->setStateListAnimator(Landroid/animation/StateListAnimator;)V

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    invoke-virtual {p2, p1}, Landroid/view/View;->setElevation(F)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    instance-of p1, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 57
    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 65
    .line 66
    iget v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 67
    .line 68
    iget v2, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 69
    .line 70
    iget v3, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 71
    .line 72
    invoke-virtual {p1, v1, v2, v3, v0}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2}, Landroid/view/View;->requestLayout()V

    .line 76
    .line 77
    .line 78
    :cond_1
    return-void
.end method

.method public o0OoOo0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/ninja/engine/k9;Landroid/view/View;IIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p7}, Lcom/ninja/engine/ZF;->OooOoO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;IIII)V

    .line 2
    .line 3
    .line 4
    if-gez p5, :cond_0

    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    :goto_0
    invoke-virtual {p0, p2, p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OooooO0(Lcom/ninja/engine/k9;I)V

    .line 8
    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    if-lez p5, :cond_1

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    :goto_1
    return-void
.end method

.method public ooOO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/ninja/engine/k9;Landroid/view/View;Landroid/view/View;I)Z
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p5, v0, :cond_1

    .line 3
    .line 4
    invoke-super/range {p0 .. p5}, Lcom/ninja/engine/ZF;->Oooo00o(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;I)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    goto :goto_1

    .line 13
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 14
    :goto_1
    return p1
.end method
