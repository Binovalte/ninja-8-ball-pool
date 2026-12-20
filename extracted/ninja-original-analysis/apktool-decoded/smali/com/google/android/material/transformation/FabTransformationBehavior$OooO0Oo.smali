.class public Lcom/google/android/material/transformation/FabTransformationBehavior$OooO0Oo;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/transformation/FabTransformationBehavior;->OoooooO(Landroid/view/View;Landroid/view/View;ZZLcom/google/android/material/transformation/FabTransformationBehavior$OooO0o0;FFLjava/util/List;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o0oo0oOo;

.field public final synthetic OooO0O0:Lcom/google/android/material/transformation/FabTransformationBehavior;


# direct methods
.method public constructor <init>(Lcom/google/android/material/transformation/FabTransformationBehavior;Lcom/ninja/engine/o0oo0oOo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior$OooO0Oo;->OooO0O0:Lcom/google/android/material/transformation/FabTransformationBehavior;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/google/android/material/transformation/FabTransformationBehavior$OooO0Oo;->OooO00o:Lcom/ninja/engine/o0oo0oOo;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior$OooO0Oo;->OooO00o:Lcom/ninja/engine/o0oo0oOo;

    invoke-interface {p1}, Lcom/ninja/engine/o0oo0oOo;->getRevealInfo()Lcom/ninja/engine/o0oo0oOo$OooO0o0;

    move-result-object p1

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    iput v0, p1, Lcom/ninja/engine/o0oo0oOo$OooO0o0;->OooO0OO:F

    iget-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior$OooO0Oo;->OooO00o:Lcom/ninja/engine/o0oo0oOo;

    invoke-interface {v0, p1}, Lcom/ninja/engine/o0oo0oOo;->setRevealInfo(Lcom/ninja/engine/o0oo0oOo$OooO0o0;)V

    return-void
.end method
