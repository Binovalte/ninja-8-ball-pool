.class public final synthetic Lcom/ninja/engine/RG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/WG;

.field public final synthetic OooO0O0:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/WG;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/RG;->OooO00o:Lcom/ninja/engine/WG;

    iput-object p2, p0, Lcom/ninja/engine/RG;->OooO0O0:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/RG;->OooO00o:Lcom/ninja/engine/WG;

    iget-object v1, p0, Lcom/ninja/engine/RG;->OooO0O0:Landroid/view/View;

    invoke-static {v0, v1, p1}, Lcom/ninja/engine/SG;->OooO00o(Lcom/ninja/engine/WG;Landroid/view/View;Landroid/animation/ValueAnimator;)V

    return-void
.end method
