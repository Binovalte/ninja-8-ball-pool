.class public Lcom/ninja/engine/oo000o0O;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oo000o0O$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOooo:I = 0xd

.field public static final Oooo000:I = 0x96


# instance fields
.field public OooOOoo:F

.field public OooOo:J

.field public OooOo0:F

.field public OooOo00:F

.field public OooOo0O:F

.field public OooOo0o:Lcom/ninja/engine/g0;

.field public OooOoO:I

.field public OooOoO0:Lcom/ninja/engine/oo000o0O$OooO0O0;

.field public OooOoOO:I

.field public OooOoo:Z

.field public OooOoo0:I

.field public OooOooO:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/oo000o0O;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/oo000o0O;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/ninja/engine/oo000o0O;->OooOoo:Z

    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0O;->OooO0o()V

    return-void
.end method

.method public static bridge synthetic OooO00o(Lcom/ninja/engine/oo000o0O;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/ninja/engine/oo000o0O;->OooOoo:Z

    return p0
.end method

.method public static bridge synthetic OooO0O0(Lcom/ninja/engine/oo000o0O;FF)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo000o0O;->OooOO0(FF)V

    return-void
.end method


# virtual methods
.method public final OooO(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getY()F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/ninja/engine/oo000o0O;->OooOooO:F

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final OooO0OO(Landroid/view/MotionEvent;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/ninja/engine/oo000o0O;->OooOo0:F

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getY()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/ninja/engine/oo000o0O;->OooOo0O:F

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lcom/ninja/engine/oo000o0O;->OooOOoo:F

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput p1, p0, Lcom/ninja/engine/oo000o0O;->OooOo00:F

    .line 24
    .line 25
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    iput-wide v0, p0, Lcom/ninja/engine/oo000o0O;->OooOo:J

    .line 30
    .line 31
    return-void
.end method

.method public final OooO0Oo()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/ninja/engine/oo000o0O;->OooOooO:F

    .line 3
    .line 4
    return-void
.end method

.method public final OooO0o()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oo000o0O$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oo000o0O$OooO0O0;-><init>(Lcom/ninja/engine/oo000o0O;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/ninja/engine/oo000o0O;->OooOoO0:Lcom/ninja/engine/oo000o0O$OooO0O0;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lcom/ninja/engine/rx;->OooO0OO(Landroid/content/Context;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput v0, p0, Lcom/ninja/engine/oo000o0O;->OooOoo0:I

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public OooO0o0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo000o0O;->OooOo0o:Lcom/ninja/engine/g0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/ninja/engine/g0;->OooO0O0(Lcom/ninja/engine/oo000o0O;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OooO0oO()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo000o0O;->OooOoO:I

    .line 2
    .line 3
    div-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getX()F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    int-to-float v0, v0

    .line 10
    cmpg-float v0, v1, v0

    .line 11
    .line 12
    if-gez v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    iput-boolean v0, p0, Lcom/ninja/engine/oo000o0O;->OooOoo:Z

    .line 18
    .line 19
    return v0
.end method

.method public OooO0oo()Z
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/ninja/engine/oo000o0O;->OooOo:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0x96

    .line 9
    .line 10
    cmp-long v4, v0, v2

    .line 11
    .line 12
    if-gez v4, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    return v0
.end method

.method public final OooOO0(FF)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-float/2addr v0, p1

    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->setX(F)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getY()F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    add-float/2addr p1, p2

    .line 14
    invoke-virtual {p0, p1}, Landroid/view/View;->setY(F)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooOO0O()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0O;->OooO0oO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/oo000o0O;->OooOO0o(ZZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooOO0o(ZZ)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/high16 p1, 0x41500000    # 13.0f

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget p1, p0, Lcom/ninja/engine/oo000o0O;->OooOoO:I

    .line 7
    .line 8
    add-int/lit8 p1, p1, -0xd

    .line 9
    .line 10
    int-to-float p1, p1

    .line 11
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getY()F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    iget p2, p0, Lcom/ninja/engine/oo000o0O;->OooOooO:F

    .line 19
    .line 20
    cmpl-float v2, p2, v1

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0O;->OooO0Oo()V

    .line 25
    .line 26
    .line 27
    move v0, p2

    .line 28
    :cond_1
    iget-object p2, p0, Lcom/ninja/engine/oo000o0O;->OooOoO0:Lcom/ninja/engine/oo000o0O$OooO0O0;

    .line 29
    .line 30
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget v1, p0, Lcom/ninja/engine/oo000o0O;->OooOoOO:I

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    sub-int/2addr v1, v2

    .line 41
    int-to-float v1, v1

    .line 42
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-virtual {p2, p1, v0}, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooO0O0(FF)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public OooOOO()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/ViewGroup;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    sub-int/2addr v1, v2

    .line 18
    iput v1, p0, Lcom/ninja/engine/oo000o0O;->OooOoO:I

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p0, Lcom/ninja/engine/oo000o0O;->OooOoOO:I

    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public OooOOO0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo000o0O;->OooOo0o:Lcom/ninja/engine/g0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/ninja/engine/g0;->OooO00o(Lcom/ninja/engine/oo000o0O;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final OooOOOO(Landroid/view/MotionEvent;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo000o0O;->OooOo0:F

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-float/2addr v0, v1

    .line 8
    iget v1, p0, Lcom/ninja/engine/oo000o0O;->OooOOoo:F

    .line 9
    .line 10
    sub-float/2addr v0, v1

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/View;->setX(F)V

    .line 12
    .line 13
    .line 14
    iget v0, p0, Lcom/ninja/engine/oo000o0O;->OooOo0O:F

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    add-float/2addr v0, p1

    .line 21
    iget p1, p0, Lcom/ninja/engine/oo000o0O;->OooOo00:F

    .line 22
    .line 23
    sub-float/2addr v0, p1

    .line 24
    iget p1, p0, Lcom/ninja/engine/oo000o0O;->OooOoo0:I

    .line 25
    .line 26
    int-to-float v1, p1

    .line 27
    cmpg-float v1, v0, v1

    .line 28
    .line 29
    if-gez v1, :cond_0

    .line 30
    .line 31
    int-to-float v0, p1

    .line 32
    :cond_0
    iget p1, p0, Lcom/ninja/engine/oo000o0O;->OooOoOO:I

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    sub-int/2addr p1, v1

    .line 39
    int-to-float p1, p1

    .line 40
    cmpl-float p1, v0, p1

    .line 41
    .line 42
    if-lez p1, :cond_1

    .line 43
    .line 44
    iget p1, p0, Lcom/ninja/engine/oo000o0O;->OooOoOO:I

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    sub-int/2addr p1, v0

    .line 51
    int-to-float v0, p1

    .line 52
    :cond_1
    invoke-virtual {p0, v0}, Landroid/view/View;->setY(F)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo000o0O;->OooO(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/view/ViewGroup;

    .line 26
    .line 27
    new-instance v1, Lcom/ninja/engine/oo000o0O$OooO00o;

    .line 28
    .line 29
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/oo000o0O$OooO00o;-><init>(Lcom/ninja/engine/oo000o0O;Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    if-eq v0, v2, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo000o0O;->OooOOOO(Landroid/view/MotionEvent;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0O;->OooO0Oo()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0O;->OooOO0O()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0O;->OooO0oo()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_4

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0O;->OooO0o0()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo000o0O;->OooO0OO(Landroid/view/MotionEvent;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0O;->OooOOO()V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/ninja/engine/oo000o0O;->OooOoO0:Lcom/ninja/engine/oo000o0O$OooO0O0;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooO00o(Lcom/ninja/engine/oo000o0O$OooO0O0;)V

    .line 47
    .line 48
    .line 49
    :cond_4
    :goto_0
    return v1
.end method

.method public setMagnetViewListener(Lcom/ninja/engine/g0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo000o0O;->OooOo0o:Lcom/ninja/engine/g0;

    .line 2
    .line 3
    return-void
.end method
