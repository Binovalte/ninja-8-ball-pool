.class public Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0o0Oo0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public OooO00o:Z

.field public final OooO0O0:Landroid/graphics/Matrix;

.field public final OooO0OO:Z

.field public final OooO0Oo:Z

.field public final OooO0o:Lcom/ninja/engine/o0o0Oo0o$OooO0o;

.field public final OooO0o0:Landroid/view/View;

.field public final OooO0oO:Lcom/ninja/engine/o0o0Oo0o$OooO0o0;

.field public final OooO0oo:Landroid/graphics/Matrix;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/ninja/engine/o0o0Oo0o$OooO0o;Lcom/ninja/engine/o0o0Oo0o$OooO0o0;Landroid/graphics/Matrix;ZZ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Matrix;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 10
    .line 11
    iput-boolean p5, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0OO:Z

    .line 12
    .line 13
    iput-boolean p6, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0Oo:Z

    .line 14
    .line 15
    iput-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0o0:Landroid/view/View;

    .line 16
    .line 17
    iput-object p2, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0o:Lcom/ninja/engine/o0o0Oo0o$OooO0o;

    .line 18
    .line 19
    iput-object p3, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0oO:Lcom/ninja/engine/o0o0Oo0o$OooO0o0;

    .line 20
    .line 21
    iput-object p4, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0oo:Landroid/graphics/Matrix;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final OooO00o(Landroid/graphics/Matrix;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0o0:Landroid/view/View;

    .line 7
    .line 8
    sget v0, Lcom/ninja/engine/Lj$OooO00o;->OooOOO0:I

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0o:Lcom/ninja/engine/o0o0Oo0o$OooO0o;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0o0:Landroid/view/View;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0o0Oo0o$OooO0o;->OooO00o(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO00o:Z

    .line 3
    .line 4
    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO00o:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_1

    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0OO:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-boolean p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0Oo:Z

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0oo:Landroid/graphics/Matrix;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO00o(Landroid/graphics/Matrix;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0o0:Landroid/view/View;

    .line 21
    .line 22
    sget v1, Lcom/ninja/engine/Lj$OooO00o;->OooOOO0:I

    .line 23
    .line 24
    invoke-virtual {p1, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0o0:Landroid/view/View;

    .line 28
    .line 29
    sget v1, Lcom/ninja/engine/Lj$OooO00o;->OooO0OO:I

    .line 30
    .line 31
    invoke-virtual {p1, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0o0:Landroid/view/View;

    .line 35
    .line 36
    invoke-static {p1, v0}, Lcom/ninja/engine/sH;->OooO0Oo(Landroid/view/View;Landroid/graphics/Matrix;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0o:Lcom/ninja/engine/o0o0Oo0o$OooO0o;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0o0:Landroid/view/View;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0o0Oo0o$OooO0o;->OooO00o(Landroid/view/View;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public onAnimationPause(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0oO:Lcom/ninja/engine/o0o0Oo0o$OooO0o0;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/o0o0Oo0o$OooO0o0;->OooO00o()Landroid/graphics/Matrix;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO00o(Landroid/graphics/Matrix;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onAnimationResume(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0Oo;->OooO0o0:Landroid/view/View;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/o0o0Oo0o;->o0000OOO(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
