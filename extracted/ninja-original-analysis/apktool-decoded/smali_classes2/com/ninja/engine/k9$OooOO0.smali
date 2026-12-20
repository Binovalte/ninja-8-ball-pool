.class public Lcom/ninja/engine/k9$OooOO0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/k9;->setOnTabBarSelectedIndexListener(Lcom/ninja/engine/k9$OooOOO;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/k9;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/k9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k9$OooOO0;->OooO00o:Lcom/ninja/engine/k9;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k9$OooOO0;->OooO00o:Lcom/ninja/engine/k9;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/ninja/engine/k9;->o0O0O00:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1, p0}, Landroid/animation/Animator;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/ninja/engine/k9$OooOO0;->OooO00o:Lcom/ninja/engine/k9;

    .line 15
    .line 16
    iget-object v0, p1, Lcom/ninja/engine/k9;->OoooOoO:Lcom/ninja/engine/k9$OooOOO;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v1, p1, Lcom/ninja/engine/k9;->o000oOoO:Ljava/util/List;

    .line 21
    .line 22
    iget p1, p1, Lcom/ninja/engine/k9;->o00o0O:I

    .line 23
    .line 24
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/ninja/engine/k9$OooOOO0;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/ninja/engine/k9$OooOO0;->OooO00o:Lcom/ninja/engine/k9;

    .line 31
    .line 32
    iget v1, v1, Lcom/ninja/engine/k9;->o00o0O:I

    .line 33
    .line 34
    invoke-interface {v0, p1, v1}, Lcom/ninja/engine/k9$OooOOO;->OooO0O0(Lcom/ninja/engine/k9$OooOOO0;I)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k9$OooOO0;->OooO00o:Lcom/ninja/engine/k9;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/k9;->OoooOoO:Lcom/ninja/engine/k9$OooOOO;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v2, v0, Lcom/ninja/engine/k9;->o000oOoO:Ljava/util/List;

    .line 8
    .line 9
    iget v0, v0, Lcom/ninja/engine/k9;->o00o0O:I

    .line 10
    .line 11
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/ninja/engine/k9$OooOOO0;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/k9$OooOO0;->OooO00o:Lcom/ninja/engine/k9;

    .line 18
    .line 19
    iget v2, v2, Lcom/ninja/engine/k9;->o00o0O:I

    .line 20
    .line 21
    invoke-interface {v1, v0, v2}, Lcom/ninja/engine/k9$OooOOO;->OooO00o(Lcom/ninja/engine/k9$OooOOO0;I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-virtual {p1, p0}, Landroid/animation/Animator;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
