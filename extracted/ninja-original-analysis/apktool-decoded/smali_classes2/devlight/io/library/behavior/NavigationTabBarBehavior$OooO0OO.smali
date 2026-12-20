.class public Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o00o0O(Lcom/ninja/engine/k9;Landroid/view/View;)V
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
    iput-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0OO;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    .line 2
    .line 3
    iput-object p2, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0OO;->OooO00o:Lcom/ninja/engine/k9;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0OO;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0OO;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    instance-of p1, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz p1, :cond_0

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0OO;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOo0(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)F

    move-result p2

    iget-object p3, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0OO;->OooO00o:Lcom/ninja/engine/k9;

    invoke-virtual {p3}, Landroid/view/View;->getTranslationY()F

    move-result p3

    sub-float/2addr p2, p3

    invoke-static {p1, p2}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOOo(Ldevlight/io/library/behavior/NavigationTabBarBehavior;F)F

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0OO;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    iget p2, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iget p3, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iget p4, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iget-object p5, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0OO;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p5}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->OoooOOO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)F

    move-result p5

    float-to-int p5, p5

    invoke-virtual {p1, p2, p3, p4, p5}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    iget-object p1, p0, Ldevlight/io/library/behavior/NavigationTabBarBehavior$OooO0OO;->OooO0O0:Ldevlight/io/library/behavior/NavigationTabBarBehavior;

    invoke-static {p1}, Ldevlight/io/library/behavior/NavigationTabBarBehavior;->o000oOoO(Ldevlight/io/library/behavior/NavigationTabBarBehavior;)Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    :cond_0
    return-void
.end method
