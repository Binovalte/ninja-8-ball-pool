.class public Lcom/ninja/engine/n5$OooO00o;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/n5;->OooO0oo(Lcom/ninja/engine/o0O0oOO0;ILandroid/animation/Animator$AnimatorListener;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Z

.field public final synthetic OooO0O0:I

.field public final synthetic OooO0OO:Lcom/ninja/engine/n5;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/n5;ZI)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/n5$OooO00o;->OooO0OO:Lcom/ninja/engine/n5;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/ninja/engine/n5$OooO00o;->OooO00o:Z

    .line 4
    .line 5
    iput p3, p0, Lcom/ninja/engine/n5$OooO00o;->OooO0O0:I

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/n5$OooO00o;->OooO0OO:Lcom/ninja/engine/n5;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/ninja/engine/o1;->OooO0O0:Landroid/view/View;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationX(F)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/n5$OooO00o;->OooO0OO:Lcom/ninja/engine/n5;

    .line 10
    .line 11
    iget-boolean v1, p0, Lcom/ninja/engine/n5$OooO00o;->OooO00o:Z

    .line 12
    .line 13
    iget v2, p0, Lcom/ninja/engine/n5$OooO00o;->OooO0O0:I

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1, v2}, Lcom/ninja/engine/n5;->OooOO0O(FZI)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
