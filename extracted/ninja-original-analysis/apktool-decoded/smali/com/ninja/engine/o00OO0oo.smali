.class public final synthetic Lcom/ninja/engine/o00OO0oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/appbar/AppBarLayout;

.field public final synthetic OooO0O0:Landroid/content/res/ColorStateList;

.field public final synthetic OooO0OO:Landroid/content/res/ColorStateList;

.field public final synthetic OooO0Oo:Lcom/ninja/engine/j5;

.field public final synthetic OooO0o0:Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/appbar/AppBarLayout;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Lcom/ninja/engine/j5;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o00OO0oo;->OooO00o:Lcom/google/android/material/appbar/AppBarLayout;

    iput-object p2, p0, Lcom/ninja/engine/o00OO0oo;->OooO0O0:Landroid/content/res/ColorStateList;

    iput-object p3, p0, Lcom/ninja/engine/o00OO0oo;->OooO0OO:Landroid/content/res/ColorStateList;

    iput-object p4, p0, Lcom/ninja/engine/o00OO0oo;->OooO0Oo:Lcom/ninja/engine/j5;

    iput-object p5, p0, Lcom/ninja/engine/o00OO0oo;->OooO0o0:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OO0oo;->OooO00o:Lcom/google/android/material/appbar/AppBarLayout;

    iget-object v1, p0, Lcom/ninja/engine/o00OO0oo;->OooO0O0:Landroid/content/res/ColorStateList;

    iget-object v2, p0, Lcom/ninja/engine/o00OO0oo;->OooO0OO:Landroid/content/res/ColorStateList;

    iget-object v3, p0, Lcom/ninja/engine/o00OO0oo;->OooO0Oo:Lcom/ninja/engine/j5;

    iget-object v4, p0, Lcom/ninja/engine/o00OO0oo;->OooO0o0:Ljava/lang/Integer;

    move-object v5, p1

    invoke-static/range {v0 .. v5}, Lcom/google/android/material/appbar/AppBarLayout;->OooO0O0(Lcom/google/android/material/appbar/AppBarLayout;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Lcom/ninja/engine/j5;Ljava/lang/Integer;Landroid/animation/ValueAnimator;)V

    return-void
.end method
