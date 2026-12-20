.class public Lcom/ninja/engine/o0o0Oo0$OooO0Oo;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/VA$OooOO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0o0Oo0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final OooO00o:Landroid/widget/ImageView;

.field public final OooO0O0:Landroid/graphics/Matrix;

.field public final OooO0OO:Landroid/graphics/Matrix;

.field public OooO0Oo:Z


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Landroid/graphics/Matrix;Landroid/graphics/Matrix;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0Oo:Z

    .line 6
    .line 7
    iput-object p1, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO00o:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-object p2, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 10
    .line 11
    iput-object p3, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0OO:Landroid/graphics/Matrix;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/VA;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0Oo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public synthetic OooO0O0(Lcom/ninja/engine/VA;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/ZA;->OooO0O0(Lcom/ninja/engine/VA$OooOO0;Lcom/ninja/engine/VA;Z)V

    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/VA;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public final OooO0Oo()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO00o:Landroid/widget/ImageView;

    .line 2
    .line 3
    sget v1, Lcom/ninja/engine/Lj$OooO00o;->OooO0oo:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/graphics/Matrix;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO00o:Landroid/widget/ImageView;

    .line 14
    .line 15
    invoke-static {v1, v0}, Lcom/ninja/engine/ooOOooO;->OooO00o(Landroid/widget/ImageView;Landroid/graphics/Matrix;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO00o:Landroid/widget/ImageView;

    .line 19
    .line 20
    sget v1, Lcom/ninja/engine/Lj$OooO00o;->OooO0oo:I

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final OooO0o(Landroid/graphics/Matrix;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO00o:Landroid/widget/ImageView;

    .line 2
    .line 3
    sget v1, Lcom/ninja/engine/Lj$OooO00o;->OooO0oo:I

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO00o:Landroid/widget/ImageView;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0OO:Landroid/graphics/Matrix;

    .line 11
    .line 12
    invoke-static {p1, v0}, Lcom/ninja/engine/ooOOooO;->OooO00o(Landroid/widget/ImageView;Landroid/graphics/Matrix;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/VA;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOOOO(Lcom/ninja/engine/VA;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0Oo:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0o(Landroid/graphics/Matrix;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public OooOOo0(Lcom/ninja/engine/VA;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public synthetic OooOo00(Lcom/ninja/engine/VA;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/ZA;->OooO00o(Lcom/ninja/engine/VA$OooOO0;Lcom/ninja/engine/VA;Z)V

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    const/4 p1, 0x0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0Oo:Z

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;Z)V
    .locals 0
    .param p1    # Landroid/animation/Animator;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    iput-boolean p2, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0Oo:Z

    return-void
.end method

.method public onAnimationPause(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/animation/ObjectAnimator;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/graphics/Matrix;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0o(Landroid/graphics/Matrix;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onAnimationResume(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0Oo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    const/4 p1, 0x0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0Oo:Z

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;Z)V
    .locals 0
    .param p1    # Landroid/animation/Animator;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/ninja/engine/o0o0Oo0$OooO0Oo;->OooO0Oo:Z

    return-void
.end method
