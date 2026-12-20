.class public Lcom/ninja/engine/KH$OooO0OO;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/VA$OooOO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/KH;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO00o:Landroid/view/ViewGroup;

.field public final OooO0O0:Landroid/view/View;

.field public final OooO0OO:Landroid/view/View;

.field public OooO0Oo:Z

.field public final synthetic OooO0o0:Lcom/ninja/engine/KH;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/KH;Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0o0:Lcom/ninja/engine/KH;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0Oo:Z

    .line 8
    .line 9
    iput-object p2, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO00o:Landroid/view/ViewGroup;

    .line 10
    .line 11
    iput-object p3, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0O0:Landroid/view/View;

    .line 12
    .line 13
    iput-object p4, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0OO:Landroid/view/View;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/VA;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public synthetic OooO0O0(Lcom/ninja/engine/VA;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/ZA;->OooO0O0(Lcom/ninja/engine/VA$OooOO0;Lcom/ninja/engine/VA;Z)V

    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/VA;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0Oo:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/KH$OooO0OO;->OooO0Oo()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final OooO0Oo()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0OO:Landroid/view/View;

    .line 2
    .line 3
    sget v1, Lcom/ninja/engine/Lj$OooO00o;->OooO0o0:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO00o:Landroid/view/ViewGroup;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0O0:Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0Oo:Z

    .line 22
    .line 23
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/VA;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOOOO(Lcom/ninja/engine/VA;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOOo0(Lcom/ninja/engine/VA;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1, p0}, Lcom/ninja/engine/VA;->oo0o0Oo(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public synthetic OooOo00(Lcom/ninja/engine/VA;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/ZA;->OooO00o(Lcom/ninja/engine/VA$OooOO0;Lcom/ninja/engine/VA;Z)V

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/KH$OooO0OO;->OooO0Oo()V

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;Z)V
    .locals 0
    .param p1    # Landroid/animation/Animator;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    if-nez p2, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/ninja/engine/KH$OooO0OO;->OooO0Oo()V

    :cond_0
    return-void
.end method

.method public onAnimationPause(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO00o:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0O0:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onAnimationResume(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0O0:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO00o:Landroid/view/ViewGroup;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0O0:Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/ViewGroupOverlay;->add(Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0o0:Lcom/ninja/engine/KH;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/ninja/engine/VA;->OooOOoo()V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;Z)V
    .locals 1
    .param p1    # Landroid/animation/Animator;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0OO:Landroid/view/View;

    .line 4
    .line 5
    sget p2, Lcom/ninja/engine/Lj$OooO00o;->OooO0o0:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0O0:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {p1, p2, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO00o:Landroid/view/ViewGroup;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object p2, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0O0:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/view/ViewGroupOverlay;->add(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Lcom/ninja/engine/KH$OooO0OO;->OooO0Oo:Z

    .line 25
    .line 26
    :cond_0
    return-void
.end method
