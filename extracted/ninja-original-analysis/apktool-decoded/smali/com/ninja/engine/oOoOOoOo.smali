.class public final synthetic Lcom/ninja/engine/oOoOOoOo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oOoOOoo0;

.field public final synthetic OooO0O0:Landroid/graphics/Rect;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/oOoOOoo0;Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOoOOoOo;->OooO00o:Lcom/ninja/engine/oOoOOoo0;

    iput-object p2, p0, Lcom/ninja/engine/oOoOOoOo;->OooO0O0:Landroid/graphics/Rect;

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoOOoOo;->OooO00o:Lcom/ninja/engine/oOoOOoo0;

    iget-object v1, p0, Lcom/ninja/engine/oOoOOoOo;->OooO0O0:Landroid/graphics/Rect;

    invoke-static {v0, v1, p1}, Lcom/ninja/engine/oOoOOoo0;->OooO00o(Lcom/ninja/engine/oOoOOoo0;Landroid/graphics/Rect;Landroid/animation/ValueAnimator;)V

    return-void
.end method
