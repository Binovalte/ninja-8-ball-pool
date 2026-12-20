.class public Lcom/ninja/engine/k9$OooOOO0$OooO00o;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/k9$OooOOO0;-><init>(Lcom/ninja/engine/k9$OooOOO0$OooO0O0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/k9$OooOOO0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/k9$OooOOO0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k9$OooOOO0$OooO00o;->OooO00o:Lcom/ninja/engine/k9$OooOOO0;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    invoke-virtual {p1, p0}, Landroid/animation/Animator;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/ninja/engine/k9$OooOOO0$OooO00o;->OooO00o:Lcom/ninja/engine/k9$OooOOO0;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/k9$OooOOO0;->OooO0Oo(Lcom/ninja/engine/k9$OooOOO0;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/ninja/engine/k9$OooOOO0$OooO00o;->OooO00o:Lcom/ninja/engine/k9$OooOOO0;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/ninja/engine/k9$OooOOO0;->OooO0o(Lcom/ninja/engine/k9$OooOOO0;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    xor-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    invoke-static {p1, v0}, Lcom/ninja/engine/k9$OooOOO0;->OooO0oO(Lcom/ninja/engine/k9$OooOOO0;Z)Z

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/k9$OooOOO0$OooO00o;->OooO00o:Lcom/ninja/engine/k9$OooOOO0;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {p1, v0}, Lcom/ninja/engine/k9$OooOOO0;->OooO0o0(Lcom/ninja/engine/k9$OooOOO0;Z)Z

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/k9$OooOOO0$OooO00o;->OooO00o:Lcom/ninja/engine/k9$OooOOO0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/k9$OooOOO0;->OooO0Oo(Lcom/ninja/engine/k9$OooOOO0;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/k9$OooOOO0$OooO00o;->OooO00o:Lcom/ninja/engine/k9$OooOOO0;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/ninja/engine/k9$OooOOO0;->OooO(Lcom/ninja/engine/k9$OooOOO0;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, v0}, Lcom/ninja/engine/k9$OooOOO0;->OooO0oo(Lcom/ninja/engine/k9$OooOOO0;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Landroid/animation/Animator;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
