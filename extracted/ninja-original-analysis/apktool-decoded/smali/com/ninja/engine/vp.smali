.class public final synthetic Lcom/ninja/engine/vp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/search/OooO0O0;

.field public final synthetic OooO0O0:F

.field public final synthetic OooO0OO:F

.field public final synthetic OooO0Oo:Landroid/graphics/Rect;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/search/OooO0O0;FFLandroid/graphics/Rect;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/vp;->OooO00o:Lcom/google/android/material/search/OooO0O0;

    iput p2, p0, Lcom/ninja/engine/vp;->OooO0O0:F

    iput p3, p0, Lcom/ninja/engine/vp;->OooO0OO:F

    iput-object p4, p0, Lcom/ninja/engine/vp;->OooO0Oo:Landroid/graphics/Rect;

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vp;->OooO00o:Lcom/google/android/material/search/OooO0O0;

    iget v1, p0, Lcom/ninja/engine/vp;->OooO0O0:F

    iget v2, p0, Lcom/ninja/engine/vp;->OooO0OO:F

    iget-object v3, p0, Lcom/ninja/engine/vp;->OooO0Oo:Landroid/graphics/Rect;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/google/android/material/search/OooO0O0;->OooO0O0(Lcom/google/android/material/search/OooO0O0;FFLandroid/graphics/Rect;Landroid/animation/ValueAnimator;)V

    return-void
.end method
