.class public Lcom/google/android/material/transformation/FabTransformationBehavior$OooO0OO;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/transformation/FabTransformationBehavior;->Ooooooo(Landroid/view/View;Landroid/view/View;ZZLcom/google/android/material/transformation/FabTransformationBehavior$OooO0o0;Ljava/util/List;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o0oo0oOo;

.field public final synthetic OooO0O0:Landroid/graphics/drawable/Drawable;

.field public final synthetic OooO0OO:Lcom/google/android/material/transformation/FabTransformationBehavior;


# direct methods
.method public constructor <init>(Lcom/google/android/material/transformation/FabTransformationBehavior;Lcom/ninja/engine/o0oo0oOo;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior$OooO0OO;->OooO0OO:Lcom/google/android/material/transformation/FabTransformationBehavior;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/google/android/material/transformation/FabTransformationBehavior$OooO0OO;->OooO00o:Lcom/ninja/engine/o0oo0oOo;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/google/android/material/transformation/FabTransformationBehavior$OooO0OO;->OooO0O0:Landroid/graphics/drawable/Drawable;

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
    .locals 1

    iget-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior$OooO0OO;->OooO00o:Lcom/ninja/engine/o0oo0oOo;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lcom/ninja/engine/o0oo0oOo;->setCircularRevealOverlayDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior$OooO0OO;->OooO00o:Lcom/ninja/engine/o0oo0oOo;

    iget-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior$OooO0OO;->OooO0O0:Landroid/graphics/drawable/Drawable;

    invoke-interface {p1, v0}, Lcom/ninja/engine/o0oo0oOo;->setCircularRevealOverlayDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method
