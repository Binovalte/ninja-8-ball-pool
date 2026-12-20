.class public Lcom/ninja/engine/I1$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/I1;->createAnimator(Landroid/view/ViewGroup;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/I1$OooO0OO;

.field public final synthetic OooO0O0:Lcom/ninja/engine/I1;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/I1;Lcom/ninja/engine/I1$OooO0OO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/I1$OooO00o;->OooO0O0:Lcom/ninja/engine/I1;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/I1$OooO00o;->OooO00o:Lcom/ninja/engine/I1$OooO0OO;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/I1$OooO00o;->OooO00o:Lcom/ninja/engine/I1$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {v0, p1}, Lcom/ninja/engine/I1$OooO0OO;->OooO00o(Lcom/ninja/engine/I1$OooO0OO;F)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
