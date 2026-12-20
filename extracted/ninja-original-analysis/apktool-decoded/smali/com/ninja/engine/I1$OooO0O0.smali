.class public Lcom/ninja/engine/I1$OooO0O0;
.super Lcom/ninja/engine/pB;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/I1;->createAnimator(Landroid/view/ViewGroup;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroid/view/View;

.field public final synthetic OooO0O0:Lcom/ninja/engine/I1$OooO0OO;

.field public final synthetic OooO0OO:Landroid/view/View;

.field public final synthetic OooO0Oo:Landroid/view/View;

.field public final synthetic OooO0o0:Lcom/ninja/engine/I1;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/I1;Landroid/view/View;Lcom/ninja/engine/I1$OooO0OO;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO0o0:Lcom/ninja/engine/I1;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO00o:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO0O0:Lcom/ninja/engine/I1$OooO0OO;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO0OO:Landroid/view/View;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO0Oo:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/ninja/engine/pB;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onTransitionEnd(Landroid/transition/Transition;)V
    .locals 1
    .param p1    # Landroid/transition/Transition;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO0o0:Lcom/ninja/engine/I1;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/transition/Transition;->removeListener(Landroid/transition/Transition$TransitionListener;)Landroid/transition/Transition;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO0o0:Lcom/ninja/engine/I1;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/ninja/engine/I1;->OooO0OO(Lcom/ninja/engine/I1;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO0OO:Landroid/view/View;

    .line 16
    .line 17
    const/high16 v0, 0x3f800000    # 1.0f

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO0Oo:Landroid/view/View;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO00o:Landroid/view/View;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/ninja/engine/qH;->OooOOOO(Landroid/view/View;)Lcom/ninja/engine/MG;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object v0, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO0O0:Lcom/ninja/engine/I1$OooO0OO;

    .line 34
    .line 35
    invoke-interface {p1, v0}, Lcom/ninja/engine/MG;->OooO0O0(Landroid/graphics/drawable/Drawable;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onTransitionStart(Landroid/transition/Transition;)V
    .locals 1
    .param p1    # Landroid/transition/Transition;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO00o:Landroid/view/View;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/qH;->OooOOOO(Landroid/view/View;)Lcom/ninja/engine/MG;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO0O0:Lcom/ninja/engine/I1$OooO0OO;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lcom/ninja/engine/MG;->OooO00o(Landroid/graphics/drawable/Drawable;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO0OO:Landroid/view/View;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/ninja/engine/I1$OooO0O0;->OooO0Oo:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
