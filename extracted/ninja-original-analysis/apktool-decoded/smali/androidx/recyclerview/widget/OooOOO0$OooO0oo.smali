.class public Landroidx/recyclerview/widget/OooOOO0$OooO0oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# annotations
.annotation build Lcom/ninja/engine/PH;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooOOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0oo"
.end annotation


# instance fields
.field public OooO:Z

.field public final OooO00o:F

.field public final OooO0O0:F

.field public final OooO0OO:F

.field public final OooO0Oo:F

.field public final OooO0o:I

.field public final OooO0o0:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

.field public final OooO0oO:Landroid/animation/ValueAnimator;
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field

.field public final OooO0oo:I

.field public OooOO0:F

.field public OooOO0O:F

.field public OooOO0o:Z

.field public OooOOO:F

.field public OooOOO0:Z


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;IIFFFF)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOO0o:Z

    iput-boolean v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOOO0:Z

    iput p3, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0o:I

    iput p2, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0oo:I

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0o0:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iput p4, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO00o:F

    iput p5, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0O0:F

    iput p6, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0OO:F

    iput p7, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0Oo:F

    const/4 p2, 0x0

    const/4 p3, 0x2

    new-array p3, p3, [F

    fill-array-data p3, :array_0

    invoke-static {p3}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object p3

    iput-object p3, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0oO:Landroid/animation/ValueAnimator;

    new-instance p4, Landroidx/recyclerview/widget/OooOOO0$OooO0oo$OooO00o;

    invoke-direct {p4, p0}, Landroidx/recyclerview/widget/OooOOO0$OooO0oo$OooO00o;-><init>(Landroidx/recyclerview/widget/OooOOO0$OooO0oo;)V

    invoke-virtual {p3, p4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {p3, p1}, Landroid/animation/Animator;->setTarget(Ljava/lang/Object;)V

    invoke-virtual {p3, p0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0OO(F)V

    return-void

    nop

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0oO:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    return-void
.end method

.method public OooO0O0(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0oO:Landroid/animation/ValueAnimator;

    invoke-virtual {v0, p1, p2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    return-void
.end method

.method public OooO0OO(F)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOOO:F

    return-void
.end method

.method public OooO0Oo()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0o0:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->Oooo0OO(Z)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0oO:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    return-void
.end method

.method public OooO0o0()V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO00o:F

    iget v1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0OO:F

    cmpl-float v2, v0, v1

    if-nez v2, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0o0:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    move-result v0

    :goto_0
    iput v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOO0:F

    goto :goto_1

    :cond_0
    iget v2, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOOO:F

    sub-float/2addr v1, v0

    mul-float v2, v2, v1

    add-float/2addr v0, v2

    goto :goto_0

    :goto_1
    iget v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0O0:F

    iget v1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0Oo:F

    cmpl-float v2, v0, v1

    if-nez v2, :cond_1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0o0:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getTranslationY()F

    move-result v0

    :goto_2
    iput v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOO0O:F

    goto :goto_3

    :cond_1
    iget v2, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOOO:F

    sub-float/2addr v1, v0

    mul-float v2, v2, v1

    add-float/2addr v0, v2

    goto :goto_2

    :goto_3
    return-void
.end method

.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    const/high16 p1, 0x3f800000    # 1.0f

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0OO(F)V

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-boolean p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOOO0:Z

    const/4 v0, 0x1

    if-nez p1, :cond_0

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0o0:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->Oooo0OO(Z)V

    :cond_0
    iput-boolean v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooOOO0:Z

    return-void
.end method

.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 0

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    return-void
.end method
