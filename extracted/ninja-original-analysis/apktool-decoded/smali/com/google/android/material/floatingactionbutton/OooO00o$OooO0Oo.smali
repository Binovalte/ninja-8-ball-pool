.class public Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/floatingactionbutton/OooO00o;->OooOO0(FFFII)Landroid/animation/AnimatorSet;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO:Lcom/google/android/material/floatingactionbutton/OooO00o;

.field public final synthetic OooO00o:F

.field public final synthetic OooO0O0:F

.field public final synthetic OooO0OO:F

.field public final synthetic OooO0Oo:F

.field public final synthetic OooO0o:F

.field public final synthetic OooO0o0:F

.field public final synthetic OooO0oO:F

.field public final synthetic OooO0oo:Landroid/graphics/Matrix;


# direct methods
.method public constructor <init>(Lcom/google/android/material/floatingactionbutton/OooO00o;FFFFFFFLandroid/graphics/Matrix;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO:Lcom/google/android/material/floatingactionbutton/OooO00o;

    iput p2, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO00o:F

    iput p3, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0O0:F

    iput p4, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0OO:F

    iput p5, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0Oo:F

    iput p6, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0o0:F

    iput p7, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0o:F

    iput p8, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0oO:F

    iput-object p9, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0oo:Landroid/graphics/Matrix;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 5

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO:Lcom/google/android/material/floatingactionbutton/OooO00o;

    iget-object v0, v0, Lcom/google/android/material/floatingactionbutton/OooO00o;->OooOo0o:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    iget v1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO00o:F

    iget v2, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0O0:F

    const/4 v3, 0x0

    const v4, 0x3e4ccccd    # 0.2f

    invoke-static {v1, v2, v3, v4, p1}, Lcom/ninja/engine/o00O0oOo;->OooO0O0(FFFFF)F

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO:Lcom/google/android/material/floatingactionbutton/OooO00o;

    iget-object v0, v0, Lcom/google/android/material/floatingactionbutton/OooO00o;->OooOo0o:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    iget v1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0OO:F

    iget v2, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0Oo:F

    invoke-static {v1, v2, p1}, Lcom/ninja/engine/o00O0oOo;->OooO00o(FFF)F

    move-result v1

    invoke-virtual {v0, v1}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->setScaleX(F)V

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO:Lcom/google/android/material/floatingactionbutton/OooO00o;

    iget-object v0, v0, Lcom/google/android/material/floatingactionbutton/OooO00o;->OooOo0o:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    iget v1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0o0:F

    iget v2, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0Oo:F

    invoke-static {v1, v2, p1}, Lcom/ninja/engine/o00O0oOo;->OooO00o(FFF)F

    move-result v1

    invoke-virtual {v0, v1}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->setScaleY(F)V

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO:Lcom/google/android/material/floatingactionbutton/OooO00o;

    iget v1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0o:F

    iget v2, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0oO:F

    invoke-static {v1, v2, p1}, Lcom/ninja/engine/o00O0oOo;->OooO00o(FFF)F

    move-result v1

    invoke-static {v0, v1}, Lcom/google/android/material/floatingactionbutton/OooO00o;->OooO0OO(Lcom/google/android/material/floatingactionbutton/OooO00o;F)F

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO:Lcom/google/android/material/floatingactionbutton/OooO00o;

    iget v1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0o:F

    iget v2, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0oO:F

    invoke-static {v1, v2, p1}, Lcom/ninja/engine/o00O0oOo;->OooO00o(FFF)F

    move-result p1

    iget-object v1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0oo:Landroid/graphics/Matrix;

    invoke-static {v0, p1, v1}, Lcom/google/android/material/floatingactionbutton/OooO00o;->OooO0Oo(Lcom/google/android/material/floatingactionbutton/OooO00o;FLandroid/graphics/Matrix;)V

    iget-object p1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO:Lcom/google/android/material/floatingactionbutton/OooO00o;

    iget-object p1, p1, Lcom/google/android/material/floatingactionbutton/OooO00o;->OooOo0o:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO0Oo;->OooO0oo:Landroid/graphics/Matrix;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageMatrix(Landroid/graphics/Matrix;)V

    return-void
.end method
