.class public final synthetic Lcom/ninja/engine/ooO0oo00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/ooO0oo0o;

.field public final synthetic OooO0O0:Landroid/view/animation/AccelerateDecelerateInterpolator;

.field public final synthetic OooO0OO:F

.field public final synthetic OooO0Oo:F


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/ooO0oo0o;Landroid/view/animation/AccelerateDecelerateInterpolator;FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ooO0oo00;->OooO00o:Lcom/ninja/engine/ooO0oo0o;

    iput-object p2, p0, Lcom/ninja/engine/ooO0oo00;->OooO0O0:Landroid/view/animation/AccelerateDecelerateInterpolator;

    iput p3, p0, Lcom/ninja/engine/ooO0oo00;->OooO0OO:F

    iput p4, p0, Lcom/ninja/engine/ooO0oo00;->OooO0Oo:F

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0oo00;->OooO00o:Lcom/ninja/engine/ooO0oo0o;

    iget-object v1, p0, Lcom/ninja/engine/ooO0oo00;->OooO0O0:Landroid/view/animation/AccelerateDecelerateInterpolator;

    iget v2, p0, Lcom/ninja/engine/ooO0oo00;->OooO0OO:F

    iget v3, p0, Lcom/ninja/engine/ooO0oo00;->OooO0Oo:F

    invoke-static {v0, v1, v2, v3, p1}, Lcom/ninja/engine/ooO0oo0o;->oOO00O(Lcom/ninja/engine/ooO0oo0o;Landroid/view/animation/AccelerateDecelerateInterpolator;FFLandroid/animation/ValueAnimator;)V

    return-void
.end method
