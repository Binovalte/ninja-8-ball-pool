.class public final synthetic Lcom/ninja/engine/oo0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/appbar/AppBarLayout;

.field public final synthetic OooO0O0:Lcom/ninja/engine/j5;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/appbar/AppBarLayout;Lcom/ninja/engine/j5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oo0O;->OooO00o:Lcom/google/android/material/appbar/AppBarLayout;

    iput-object p2, p0, Lcom/ninja/engine/oo0O;->OooO0O0:Lcom/ninja/engine/j5;

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O;->OooO00o:Lcom/google/android/material/appbar/AppBarLayout;

    iget-object v1, p0, Lcom/ninja/engine/oo0O;->OooO0O0:Lcom/ninja/engine/j5;

    invoke-static {v0, v1, p1}, Lcom/google/android/material/appbar/AppBarLayout;->OooO00o(Lcom/google/android/material/appbar/AppBarLayout;Lcom/ninja/engine/j5;Landroid/animation/ValueAnimator;)V

    return-void
.end method
