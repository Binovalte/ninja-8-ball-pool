.class public final synthetic Lcom/ninja/engine/oOO0o00O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic OooO00o:Landroid/view/animation/AccelerateDecelerateInterpolator;

.field public final synthetic OooO0O0:Landroid/view/View;

.field public final synthetic OooO0OO:F

.field public final synthetic OooO0Oo:F


# direct methods
.method public synthetic constructor <init>(Landroid/view/animation/AccelerateDecelerateInterpolator;Landroid/view/View;FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOO0o00O;->OooO00o:Landroid/view/animation/AccelerateDecelerateInterpolator;

    iput-object p2, p0, Lcom/ninja/engine/oOO0o00O;->OooO0O0:Landroid/view/View;

    iput p3, p0, Lcom/ninja/engine/oOO0o00O;->OooO0OO:F

    iput p4, p0, Lcom/ninja/engine/oOO0o00O;->OooO0Oo:F

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0o00O;->OooO00o:Landroid/view/animation/AccelerateDecelerateInterpolator;

    iget-object v1, p0, Lcom/ninja/engine/oOO0o00O;->OooO0O0:Landroid/view/View;

    iget v2, p0, Lcom/ninja/engine/oOO0o00O;->OooO0OO:F

    iget v3, p0, Lcom/ninja/engine/oOO0o00O;->OooO0Oo:F

    invoke-static {v0, v1, v2, v3, p1}, Lcom/ninja/engine/oOOO0000;->o00O00oO(Landroid/view/animation/AccelerateDecelerateInterpolator;Landroid/view/View;FFLandroid/animation/ValueAnimator;)V

    return-void
.end method
