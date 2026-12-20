.class public final synthetic Lcom/ninja/engine/Ft;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/view/widgets/SlashRevealTextView;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/view/widgets/SlashRevealTextView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/Ft;->OooO00o:Lcom/ninja/engine/view/widgets/SlashRevealTextView;

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ft;->OooO00o:Lcom/ninja/engine/view/widgets/SlashRevealTextView;

    invoke-static {v0, p1}, Lcom/ninja/engine/view/widgets/SlashRevealTextView;->OooO0oo(Lcom/ninja/engine/view/widgets/SlashRevealTextView;Landroid/animation/ValueAnimator;)V

    return-void
.end method
