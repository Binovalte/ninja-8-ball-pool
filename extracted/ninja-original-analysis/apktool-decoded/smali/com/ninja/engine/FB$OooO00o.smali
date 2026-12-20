.class public Lcom/ninja/engine/FB$OooO00o;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/VA$OooOO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/FB;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Landroid/view/View;

.field public final OooO0O0:Landroid/view/View;

.field public OooO0OO:[I

.field public OooO0Oo:F

.field public final OooO0o:F

.field public OooO0o0:F

.field public final OooO0oO:F

.field public OooO0oo:Z


# direct methods
.method public constructor <init>(Landroid/view/View;Landroid/view/View;FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/FB$OooO00o;->OooO00o:Landroid/view/View;

    .line 7
    .line 8
    iput p3, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0o:F

    .line 9
    .line 10
    iput p4, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0oO:F

    .line 11
    .line 12
    sget p1, Lcom/ninja/engine/Lj$OooO00o;->OooOO0O:I

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, [I

    .line 19
    .line 20
    iput-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0OO:[I

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    sget p1, Lcom/ninja/engine/Lj$OooO00o;->OooOO0O:I

    .line 25
    .line 26
    const/4 p3, 0x0

    .line 27
    invoke-virtual {p2, p1, p3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/VA;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0Oo:F

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationX(F)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    .line 9
    .line 10
    iget v0, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0o0:F

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public synthetic OooO0O0(Lcom/ninja/engine/VA;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/ZA;->OooO0O0(Lcom/ninja/engine/VA$OooOO0;Lcom/ninja/engine/VA;Z)V

    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/VA;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0oo:Z

    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0o:F

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationX(F)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    .line 12
    .line 13
    iget v0, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0oO:F

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final OooO0Oo()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0OO:[I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    new-array v0, v0, [I

    .line 7
    .line 8
    iput-object v0, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0OO:[I

    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0OO:[I

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/ninja/engine/FB$OooO00o;->OooO00o:Landroid/view/View;

    .line 18
    .line 19
    sget v1, Lcom/ninja/engine/Lj$OooO00o;->OooOO0O:I

    .line 20
    .line 21
    iget-object v2, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0OO:[I

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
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
    .locals 1
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/FB$OooO00o;->OooO0Oo()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getTranslationX()F

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0Oo:F

    .line 11
    .line 12
    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iput p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0o0:F

    .line 19
    .line 20
    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    .line 21
    .line 22
    iget v0, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0o:F

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationX(F)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    .line 28
    .line 29
    iget v0, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0oO:F

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public OooOOo0(Lcom/ninja/engine/VA;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/FB$OooO00o;->OooOo00(Lcom/ninja/engine/VA;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public OooOo00(Lcom/ninja/engine/VA;Z)V
    .locals 1
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0oo:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO00o:Landroid/view/View;

    .line 6
    .line 7
    sget p2, Lcom/ninja/engine/Lj$OooO00o;->OooOO0O:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p1, p2, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0oo:Z

    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0o:F

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationX(F)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    .line 12
    .line 13
    iget v0, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0oO:F

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1
    .param p1    # Landroid/animation/Animator;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/FB$OooO00o;->onAnimationEnd(Landroid/animation/Animator;Z)V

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
    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    iget p2, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0o:F

    invoke-virtual {p1, p2}, Landroid/view/View;->setTranslationX(F)V

    iget-object p1, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0O0:Landroid/view/View;

    iget p2, p0, Lcom/ninja/engine/FB$OooO00o;->OooO0oO:F

    invoke-virtual {p1, p2}, Landroid/view/View;->setTranslationY(F)V

    :cond_0
    return-void
.end method
