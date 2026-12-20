.class public Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldevlight/io/library/behavior/NavigationTabBarBehavior;->Ooooo00(Lcom/ninja/engine/k9;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/k9;

.field public final synthetic OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;


# direct methods
.method public constructor <init>(Ldevlight/io/library/behavior/NavigationTabBarBehavior;Lcom/ninja/engine/k9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    .line 2
    .line 3
    iput-object p2, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO00o:Lcom/ninja/engine/k9;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 4

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooO0O(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooO0O(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    instance-of p1, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz p1, :cond_0

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    iget-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO00o:Lcom/ninja/engine/k9;

    invoke-virtual {v0}, Lcom/ninja/engine/k9;->getBarHeight()F

    move-result v0

    iget-object v1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO00o:Lcom/ninja/engine/k9;

    invoke-virtual {v1}, Landroid/view/View;->getTranslationY()F

    move-result v1

    sub-float/2addr v0, v1

    invoke-static {p1, v0}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOO0(Ldevlight/io/library/behavior/NavigationTabBarBehavior;F)F

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooO0O(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    iget v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v2, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iget-object v3, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {v3}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)F

    move-result v3

    float-to-int v3, v3

    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooO0O(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    :cond_0
    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    instance-of p1, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz p1, :cond_1

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOo0(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)F

    move-result v0

    iget-object v1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO00o:Lcom/ninja/engine/k9;

    invoke-virtual {v1}, Landroid/view/View;->getTranslationY()F

    move-result v1

    sub-float/2addr v0, v1

    invoke-static {p1, v0}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOOo(Ldevlight/io/library/behavior/NavigationTabBarBehavior;F)F

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    iget v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v2, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iget-object v3, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {v3}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOOO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)F

    move-result v3

    float-to-int v3, v3

    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0O0;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    :cond_1
    return-void
.end method
