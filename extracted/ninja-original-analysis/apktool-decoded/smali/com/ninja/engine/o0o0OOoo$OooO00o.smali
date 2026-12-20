.class public Lcom/ninja/engine/o0o0OOoo$OooO00o;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/VA$OooOO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0o0OOoo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Landroid/graphics/Rect;

.field public final OooO0O0:Landroid/graphics/Rect;

.field public final OooO0OO:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroid/graphics/Rect;Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO0OO:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO00o:Landroid/graphics/Rect;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO0O0:Landroid/graphics/Rect;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/VA;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO0OO:Landroid/view/View;

    .line 2
    .line 3
    sget v0, Lcom/ninja/engine/Lj$OooO00o;->OooO0o:I

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Landroid/graphics/Rect;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO0OO:Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO0OO:Landroid/view/View;

    .line 17
    .line 18
    sget v0, Lcom/ninja/engine/Lj$OooO00o;->OooO0o:I

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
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
    .locals 2
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO0OO:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getClipBounds()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/ninja/engine/o0o0OOoo;->o0OOO0o:Landroid/graphics/Rect;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO0OO:Landroid/view/View;

    .line 12
    .line 13
    sget v1, Lcom/ninja/engine/Lj$OooO00o;->OooO0o:I

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO0OO:Landroid/view/View;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO0O0:Landroid/graphics/Rect;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public OooOOo0(Lcom/ninja/engine/VA;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public synthetic OooOo00(Lcom/ninja/engine/VA;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/ZA;->OooO00o(Lcom/ninja/engine/VA$OooOO0;Lcom/ninja/engine/VA;Z)V

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o0o0OOoo$OooO00o;->onAnimationEnd(Landroid/animation/Animator;Z)V

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;Z)V
    .locals 0

    .line 2
    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO0OO:Landroid/view/View;

    if-nez p2, :cond_0

    iget-object p2, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO0O0:Landroid/graphics/Rect;

    :goto_0
    invoke-virtual {p1, p2}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    goto :goto_1

    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/o0o0OOoo$OooO00o;->OooO00o:Landroid/graphics/Rect;

    goto :goto_0

    :goto_1
    return-void
.end method
