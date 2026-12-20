.class public Lcom/ninja/engine/o0o0OOoO$OooO0oO;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/VA$OooOO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0o0OOoO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0oO"
.end annotation


# instance fields
.field public final OooO:I

.field public final OooO00o:Landroid/view/View;

.field public final OooO0O0:Landroid/graphics/Rect;

.field public final OooO0OO:Z

.field public final OooO0Oo:Landroid/graphics/Rect;

.field public final OooO0o:I

.field public final OooO0o0:Z

.field public final OooO0oO:I

.field public final OooO0oo:I

.field public final OooOO0:I

.field public final OooOO0O:I

.field public final OooOO0o:I

.field public OooOOO:Z

.field public final OooOOO0:I


# direct methods
.method public constructor <init>(Landroid/view/View;Landroid/graphics/Rect;ZLandroid/graphics/Rect;ZIIIIIIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO00o:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0O0:Landroid/graphics/Rect;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0OO:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0Oo:Landroid/graphics/Rect;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0o0:Z

    .line 13
    .line 14
    iput p6, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0o:I

    .line 15
    .line 16
    iput p7, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0oO:I

    .line 17
    .line 18
    iput p8, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0oo:I

    .line 19
    .line 20
    iput p9, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO:I

    .line 21
    .line 22
    iput p10, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOO0:I

    .line 23
    .line 24
    iput p11, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOO0O:I

    .line 25
    .line 26
    iput p12, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOO0o:I

    .line 27
    .line 28
    iput p13, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOOO0:I

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/VA;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO00o:Landroid/view/View;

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
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO00o:Landroid/view/View;

    .line 12
    .line 13
    sget v1, Lcom/ninja/engine/Lj$OooO00o;->OooO0o:I

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO00o:Landroid/view/View;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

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
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOOO:Z

    .line 3
    .line 4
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
    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO00o:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getClipBounds()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO00o:Landroid/view/View;

    .line 8
    .line 9
    sget v1, Lcom/ninja/engine/Lj$OooO00o;->OooO0o:I

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-boolean p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0o0:Z

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0Oo:Landroid/graphics/Rect;

    .line 21
    .line 22
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO00o:Landroid/view/View;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 25
    .line 26
    .line 27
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
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->onAnimationEnd(Landroid/animation/Animator;Z)V

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;Z)V
    .locals 3

    .line 2
    iget-boolean p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOOO:Z

    if-eqz p1, :cond_0

    return-void

    :cond_0
    const/4 p1, 0x0

    if-eqz p2, :cond_2

    iget-boolean v0, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0OO:Z

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0O0:Landroid/graphics/Rect;

    goto :goto_0

    :cond_2
    iget-boolean v0, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0o0:Z

    if-eqz v0, :cond_3

    goto :goto_0

    :cond_3
    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0Oo:Landroid/graphics/Rect;

    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO00o:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO00o:Landroid/view/View;

    if-eqz p2, :cond_4

    iget p2, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0o:I

    iget v0, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0oO:I

    iget v1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0oo:I

    iget v2, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO:I

    :goto_1
    invoke-static {p1, p2, v0, v1, v2}, Lcom/ninja/engine/sH;->OooO0o0(Landroid/view/View;IIII)V

    goto :goto_2

    :cond_4
    iget p2, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOO0:I

    iget v0, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOO0O:I

    iget v1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOO0o:I

    iget v2, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOOO0:I

    goto :goto_1

    :goto_2
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->onAnimationStart(Landroid/animation/Animator;Z)V

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;Z)V
    .locals 4

    .line 2
    iget p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0oo:I

    iget v0, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0o:I

    sub-int/2addr p1, v0

    iget v0, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOO0o:I

    iget v1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOO0:I

    sub-int/2addr v0, v1

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iget v0, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO:I

    iget v1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0oO:I

    sub-int/2addr v0, v1

    iget v1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOOO0:I

    iget v2, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOO0O:I

    sub-int/2addr v1, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v0

    if-eqz p2, :cond_0

    iget v1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOO0:I

    goto :goto_0

    :cond_0
    iget v1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0o:I

    :goto_0
    if-eqz p2, :cond_1

    iget v2, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooOO0O:I

    goto :goto_1

    :cond_1
    iget v2, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0oO:I

    :goto_1
    iget-object v3, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO00o:Landroid/view/View;

    add-int/2addr p1, v1

    add-int/2addr v0, v2

    invoke-static {v3, v1, v2, p1, v0}, Lcom/ninja/engine/sH;->OooO0o0(Landroid/view/View;IIII)V

    if-eqz p2, :cond_2

    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0Oo:Landroid/graphics/Rect;

    goto :goto_2

    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO0O0:Landroid/graphics/Rect;

    :goto_2
    iget-object p2, p0, Lcom/ninja/engine/o0o0OOoO$OooO0oO;->OooO00o:Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    return-void
.end method
