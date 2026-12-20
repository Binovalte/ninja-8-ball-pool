.class public Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/WG;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOoo(Lcom/ninja/engine/k9;Z)V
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
    iput-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    .line 2
    .line 3
    iput-object p2, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO00o:Lcom/ninja/engine/k9;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/view/View;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {v0}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooO0O(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {v0}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooO0O(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v0, :cond_0

    iget-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    iget-object v1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO00o:Lcom/ninja/engine/k9;

    invoke-virtual {v1}, Lcom/ninja/engine/k9;->getBarHeight()F

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    move-result v2

    sub-float/2addr v1, v2

    invoke-static {v0, v1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOO0(Ldevlight/io/library/behavior/NavigationTabBarBehavior;F)F

    iget-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {v0}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooO0O(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v3, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iget-object v4, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {v4}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)F

    move-result v4

    float-to-int v4, v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    iget-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {v0}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooO0O(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/snackbar/Snackbar$SnackbarLayout;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    :cond_0
    iget-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {v0}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {v0}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    instance-of v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v0, :cond_1

    iget-object v0, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {v0}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    iget-object v1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {v1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOo0(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)F

    move-result v2

    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    move-result p1

    sub-float/2addr v2, p1

    invoke-static {v1, v2}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOOo(Ldevlight/io/library/behavior/NavigationTabBarBehavior;F)F

    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iget-object v3, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {v3}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOOO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)F

    move-result v3

    float-to-int v3, v3

    invoke-virtual {v0, p1, v1, v2, v3}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO00o;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    :cond_1
    return-void
.end method
