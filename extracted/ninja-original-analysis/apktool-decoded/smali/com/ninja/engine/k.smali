.class public Lcom/ninja/engine/k;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"

# interfaces
.implements Landroid/graphics/drawable/Drawable$Callback;
.implements Landroid/graphics/drawable/Animatable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/k$OooOOoo;,
        Lcom/ninja/engine/k$OooOOo;
    }
.end annotation


# static fields
.field public static final OoooO0:I = 0x2

.field public static final OoooO00:I = 0x1

.field public static final OoooO0O:I = -0x1


# instance fields
.field public final OooOOoo:Landroid/graphics/Matrix;

.field public OooOo:Z

.field public final OooOo0:Lcom/ninja/engine/E;

.field public OooOo00:Lcom/ninja/engine/e;

.field public OooOo0O:F

.field public OooOo0o:Z

.field public final OooOoO:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/k$OooOOo;",
            ">;"
        }
    .end annotation
.end field

.field public OooOoO0:Z

.field public final OooOoOO:Landroid/animation/ValueAnimator$AnimatorUpdateListener;

.field public OooOoo:Lcom/ninja/engine/ooOOo0o0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOoo0:Lcom/ninja/engine/ooOOo0o0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOooO:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOooo:Lcom/ninja/engine/ooOOo0Oo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo:Z

.field public Oooo0:Z

.field public Oooo000:Lcom/ninja/engine/oo00Oo0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo00O:Lcom/ninja/engine/oo00Oo00;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo00o:Lcom/ninja/engine/sy;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo0O0:Lcom/ninja/engine/oO0OOoOo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo0OO:I

.field public Oooo0o:Z

.field public Oooo0o0:Z

.field public Oooo0oO:Z

.field public Oooo0oo:Z


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Matrix;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/k;->OooOOoo:Landroid/graphics/Matrix;

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/E;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/ninja/engine/E;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 17
    .line 18
    const/high16 v1, 0x3f800000    # 1.0f

    .line 19
    .line 20
    iput v1, p0, Lcom/ninja/engine/k;->OooOo0O:F

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    iput-boolean v1, p0, Lcom/ninja/engine/k;->OooOo0o:Z

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    iput-boolean v2, p0, Lcom/ninja/engine/k;->OooOo:Z

    .line 27
    .line 28
    iput-boolean v2, p0, Lcom/ninja/engine/k;->OooOoO0:Z

    .line 29
    .line 30
    new-instance v3, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v3, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 36
    .line 37
    new-instance v3, Lcom/ninja/engine/k$OooO;

    .line 38
    .line 39
    invoke-direct {v3, p0}, Lcom/ninja/engine/k$OooO;-><init>(Lcom/ninja/engine/k;)V

    .line 40
    .line 41
    .line 42
    iput-object v3, p0, Lcom/ninja/engine/k;->OooOoOO:Landroid/animation/ValueAnimator$AnimatorUpdateListener;

    .line 43
    .line 44
    const/16 v4, 0xff

    .line 45
    .line 46
    iput v4, p0, Lcom/ninja/engine/k;->Oooo0OO:I

    .line 47
    .line 48
    iput-boolean v1, p0, Lcom/ninja/engine/k;->Oooo0oo:Z

    .line 49
    .line 50
    iput-boolean v2, p0, Lcom/ninja/engine/k;->Oooo:Z

    .line 51
    .line 52
    invoke-virtual {v0, v3}, Lcom/ninja/engine/o0OoOoO;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/k;)Lcom/ninja/engine/oO0OOoOo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/k;)Lcom/ninja/engine/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/oooooo0;Ljava/lang/Object;Lcom/ninja/engine/F;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oooooo0;",
            "TT;",
            "Lcom/ninja/engine/F<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooO0oO;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/ninja/engine/k$OooO0oO;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/oooooo0;Ljava/lang/Object;Lcom/ninja/engine/F;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    sget-object v1, Lcom/ninja/engine/oooooo0;->OooO0OO:Lcom/ninja/engine/oooooo0;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    if-ne p1, v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0, p2, p3}, Lcom/ninja/engine/oO0OOoOo;->OooO0o0(Ljava/lang/Object;Lcom/ninja/engine/F;)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/oooooo0;->OooO0Oo()Lcom/ninja/engine/oooooo0O;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/ninja/engine/oooooo0;->OooO0Oo()Lcom/ninja/engine/oooooo0O;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p1, p2, p3}, Lcom/ninja/engine/oooooo0O;->OooO0o0(Ljava/lang/Object;Lcom/ninja/engine/F;)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/k;->OooooO0(Lcom/ninja/engine/oooooo0;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 v0, 0x0

    .line 44
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-ge v0, v1, :cond_3

    .line 49
    .line 50
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Lcom/ninja/engine/oooooo0;

    .line 55
    .line 56
    invoke-virtual {v1}, Lcom/ninja/engine/oooooo0;->OooO0Oo()Lcom/ninja/engine/oooooo0O;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-interface {v1, p2, p3}, Lcom/ninja/engine/oooooo0O;->OooO0o0(Ljava/lang/Object;Lcom/ninja/engine/F;)V

    .line 61
    .line 62
    .line 63
    add-int/lit8 v0, v0, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    xor-int/2addr v2, p1

    .line 71
    :goto_1
    if-eqz v2, :cond_4

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/ninja/engine/k;->invalidateSelf()V

    .line 74
    .line 75
    .line 76
    sget-object p1, Lcom/ninja/engine/y;->OooOoo:Ljava/lang/Float;

    .line 77
    .line 78
    if-ne p2, p1, :cond_4

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/ninja/engine/k;->Oooo0()F

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    invoke-virtual {p0, p1}, Lcom/ninja/engine/k;->oo0o0Oo(F)V

    .line 85
    .line 86
    .line 87
    :cond_4
    return-void
.end method

.method public OooO0o(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OoOoO;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oO(Landroid/animation/Animator$AnimatorPauseListener;)V
    .locals 1
    .annotation build Lcom/ninja/engine/am;
        api = 0x13
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/animation/Animator;->addPauseListener(Landroid/animation/Animator$AnimatorPauseListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oo(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OoOoO;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0(Lcom/ninja/engine/oooooo0;Ljava/lang/Object;Lcom/ninja/engine/mt;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oooooo0;",
            "TT;",
            "Lcom/ninja/engine/mt<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/k$OooO0oo;

    .line 2
    .line 3
    invoke-direct {v0, p0, p3}, Lcom/ninja/engine/k$OooO0oo;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/mt;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/k;->OooO(Lcom/ninja/engine/oooooo0;Ljava/lang/Object;Lcom/ninja/engine/F;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final OooOO0O()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/k;->OooOo0o:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/ninja/engine/k;->OooOo:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    :goto_1
    return v0
.end method

.method public final OooOO0o(Landroid/graphics/Rect;)F
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    int-to-float p1, p1

    .line 11
    div-float/2addr v0, p1

    .line 12
    return v0
.end method

.method public final OooOOO()V
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0OOoOo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/ninja/engine/O00O0000;->OooO0O0(Lcom/ninja/engine/e;)Lcom/ninja/engine/O00O00;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/ninja/engine/e;->OooOO0()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 16
    .line 17
    invoke-direct {v0, p0, v1, v2, v3}, Lcom/ninja/engine/oO0OOoOo;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/O00O00;Ljava/util/List;Lcom/ninja/engine/e;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 21
    .line 22
    iget-boolean v1, p0, Lcom/ninja/engine/k;->Oooo0o:Z

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO0OOoOo;->Oooo00O(Z)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public final OooOOO0()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v2}, Landroid/graphics/Rect;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p0, v2}, Lcom/ninja/engine/k;->OooOO0o(Landroid/graphics/Rect;)F

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooO0O0()Landroid/graphics/Rect;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0}, Lcom/ninja/engine/k;->OooOO0o(Landroid/graphics/Rect;)F

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    cmpl-float v0, v2, v0

    .line 34
    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v1, 0x0

    .line 39
    :cond_2
    :goto_0
    return v1
.end method

.method public OooOOOO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/E;->cancel()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooOOOo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/E;->isRunning()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/E;->cancel()V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/ninja/engine/k;->OooOoo:Lcom/ninja/engine/ooOOo0o0;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooO()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/ninja/engine/k;->invalidateSelf()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final OooOOo(Landroid/graphics/Canvas;)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOOO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/k;->OooOOoo(Landroid/graphics/Canvas;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/k;->OooOo00(Landroid/graphics/Canvas;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public OooOOo0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/k;->Oooo0oo:Z

    .line 3
    .line 4
    return-void
.end method

.method public final OooOOoo(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    int-to-float v1, v1

    .line 15
    iget-object v2, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/ninja/engine/e;->OooO0O0()Landroid/graphics/Rect;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    int-to-float v2, v2

    .line 26
    div-float/2addr v1, v2

    .line 27
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    int-to-float v2, v2

    .line 32
    iget-object v3, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 33
    .line 34
    invoke-virtual {v3}, Lcom/ninja/engine/e;->OooO0O0()Landroid/graphics/Rect;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    int-to-float v3, v3

    .line 43
    div-float/2addr v2, v3

    .line 44
    iget-boolean v3, p0, Lcom/ninja/engine/k;->Oooo0oo:Z

    .line 45
    .line 46
    const/4 v4, -0x1

    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    const/high16 v5, 0x3f800000    # 1.0f

    .line 54
    .line 55
    cmpg-float v6, v3, v5

    .line 56
    .line 57
    if-gez v6, :cond_1

    .line 58
    .line 59
    div-float v6, v5, v3

    .line 60
    .line 61
    div-float/2addr v1, v6

    .line 62
    div-float/2addr v2, v6

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    const/high16 v6, 0x3f800000    # 1.0f

    .line 65
    .line 66
    :goto_0
    cmpl-float v5, v6, v5

    .line 67
    .line 68
    if-lez v5, :cond_2

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    int-to-float v5, v5

    .line 79
    const/high16 v7, 0x40000000    # 2.0f

    .line 80
    .line 81
    div-float/2addr v5, v7

    .line 82
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    int-to-float v0, v0

    .line 87
    div-float/2addr v0, v7

    .line 88
    mul-float v7, v5, v3

    .line 89
    .line 90
    mul-float v3, v3, v0

    .line 91
    .line 92
    sub-float/2addr v5, v7

    .line 93
    sub-float/2addr v0, v3

    .line 94
    invoke-virtual {p1, v5, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v6, v6, v7, v3}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 98
    .line 99
    .line 100
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOOoo:Landroid/graphics/Matrix;

    .line 101
    .line 102
    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOOoo:Landroid/graphics/Matrix;

    .line 106
    .line 107
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 111
    .line 112
    iget-object v1, p0, Lcom/ninja/engine/k;->OooOOoo:Landroid/graphics/Matrix;

    .line 113
    .line 114
    iget v2, p0, Lcom/ninja/engine/k;->Oooo0OO:I

    .line 115
    .line 116
    invoke-virtual {v0, p1, v1, v2}, Lcom/ninja/engine/o0OO00oo;->OooO0o(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V

    .line 117
    .line 118
    .line 119
    if-lez v4, :cond_3

    .line 120
    .line 121
    invoke-virtual {p1, v4}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 122
    .line 123
    .line 124
    :cond_3
    return-void
.end method

.method public OooOo()Lcom/ninja/engine/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo0(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/k;->Oooo0:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/ninja/engine/k;->Oooo0:Z

    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOOO()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public final OooOo00(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lcom/ninja/engine/k;->OooOo0O:F

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/ninja/engine/k;->Oooo000(Landroid/graphics/Canvas;)F

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/high16 v2, 0x3f800000    # 1.0f

    .line 13
    .line 14
    cmpl-float v3, v0, v1

    .line 15
    .line 16
    if-lez v3, :cond_1

    .line 17
    .line 18
    iget v0, p0, Lcom/ninja/engine/k;->OooOo0O:F

    .line 19
    .line 20
    div-float/2addr v0, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move v1, v0

    .line 23
    const/high16 v0, 0x3f800000    # 1.0f

    .line 24
    .line 25
    :goto_0
    cmpl-float v2, v0, v2

    .line 26
    .line 27
    if-lez v2, :cond_2

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    iget-object v3, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 34
    .line 35
    invoke-virtual {v3}, Lcom/ninja/engine/e;->OooO0O0()Landroid/graphics/Rect;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    int-to-float v3, v3

    .line 44
    const/high16 v4, 0x40000000    # 2.0f

    .line 45
    .line 46
    div-float/2addr v3, v4

    .line 47
    iget-object v5, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 48
    .line 49
    invoke-virtual {v5}, Lcom/ninja/engine/e;->OooO0O0()Landroid/graphics/Rect;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-virtual {v5}, Landroid/graphics/Rect;->height()I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    int-to-float v5, v5

    .line 58
    div-float/2addr v5, v4

    .line 59
    mul-float v4, v3, v1

    .line 60
    .line 61
    mul-float v6, v5, v1

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/ninja/engine/k;->Oooo0o0()F

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    mul-float v7, v7, v3

    .line 68
    .line 69
    sub-float/2addr v7, v4

    .line 70
    invoke-virtual {p0}, Lcom/ninja/engine/k;->Oooo0o0()F

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    mul-float v3, v3, v5

    .line 75
    .line 76
    sub-float/2addr v3, v6

    .line 77
    invoke-virtual {p1, v7, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v0, v0, v4, v6}, Landroid/graphics/Canvas;->scale(FFFF)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    const/4 v2, -0x1

    .line 85
    :goto_1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOOoo:Landroid/graphics/Matrix;

    .line 86
    .line 87
    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOOoo:Landroid/graphics/Matrix;

    .line 91
    .line 92
    invoke-virtual {v0, v1, v1}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 96
    .line 97
    iget-object v1, p0, Lcom/ninja/engine/k;->OooOOoo:Landroid/graphics/Matrix;

    .line 98
    .line 99
    iget v3, p0, Lcom/ninja/engine/k;->Oooo0OO:I

    .line 100
    .line 101
    invoke-virtual {v0, p1, v1, v3}, Lcom/ninja/engine/o0OO00oo;->OooO0o(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V

    .line 102
    .line 103
    .line 104
    if-lez v2, :cond_3

    .line 105
    .line 106
    invoke-virtual {p1, v2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 107
    .line 108
    .line 109
    :cond_3
    return-void
.end method

.method public OooOo0O()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/k;->Oooo0:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOo0o()V
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooOO0()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final OooOoO()Lcom/ninja/engine/oo00Oo0;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo000:Lcom/ninja/engine/oo00Oo0;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    new-instance v0, Lcom/ninja/engine/oo00Oo0;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, Lcom/ninja/engine/k;->Oooo00O:Lcom/ninja/engine/oo00Oo00;

    .line 20
    .line 21
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/oo00Oo0;-><init>(Landroid/graphics/drawable/Drawable$Callback;Lcom/ninja/engine/oo00Oo00;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/ninja/engine/k;->Oooo000:Lcom/ninja/engine/oo00Oo0;

    .line 25
    .line 26
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo000:Lcom/ninja/engine/oo00Oo0;

    .line 27
    .line 28
    return-object v0
.end method

.method public final OooOoO0()Landroid/content/Context;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    instance-of v2, v0, Landroid/view/View;

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    check-cast v0, Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_1
    return-object v1
.end method

.method public OooOoOO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooOOOO()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    float-to-int v0, v0

    .line 8
    return v0
.end method

.method public final OooOoo()Lcom/ninja/engine/ooOOo0o0;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoo0:Lcom/ninja/engine/ooOOo0o0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoo:Lcom/ninja/engine/ooOOo0o0;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOoO0()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v0, v2}, Lcom/ninja/engine/ooOOo0o0;->OooO0O0(Landroid/content/Context;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    iput-object v1, p0, Lcom/ninja/engine/k;->OooOoo:Lcom/ninja/engine/ooOOo0o0;

    .line 29
    .line 30
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoo:Lcom/ninja/engine/ooOOo0o0;

    .line 31
    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    new-instance v0, Lcom/ninja/engine/ooOOo0o0;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iget-object v2, p0, Lcom/ninja/engine/k;->OooOooO:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v3, p0, Lcom/ninja/engine/k;->OooOooo:Lcom/ninja/engine/ooOOo0Oo;

    .line 43
    .line 44
    iget-object v4, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 45
    .line 46
    invoke-virtual {v4}, Lcom/ninja/engine/e;->OooO()Ljava/util/Map;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/ninja/engine/ooOOo0o0;-><init>(Landroid/graphics/drawable/Drawable$Callback;Ljava/lang/String;Lcom/ninja/engine/ooOOo0Oo;Ljava/util/Map;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lcom/ninja/engine/k;->OooOoo:Lcom/ninja/engine/ooOOo0o0;

    .line 54
    .line 55
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoo:Lcom/ninja/engine/ooOOo0o0;

    .line 56
    .line 57
    return-object v0
.end method

.method public OooOoo0(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOoo()Lcom/ninja/engine/ooOOo0o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/ooOOo0o0;->OooO00o(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public OooOooO()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOooO:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOooo()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooOOo0()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Oooo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OOoOo;->Oooo0o0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public Oooo0()F
    .locals 1
    .annotation build Lcom/ninja/engine/oo000OO;
        from = 0.0
        to = 1.0
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooOOO()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final Oooo000(Landroid/graphics/Canvas;)F
    .locals 2
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    iget-object v1, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/ninja/engine/e;->OooO0O0()Landroid/graphics/Rect;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    int-to-float v1, v1

    .line 17
    div-float/2addr v0, v1

    .line 18
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    int-to-float p1, p1

    .line 23
    iget-object v1, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/ninja/engine/e;->OooO0O0()Landroid/graphics/Rect;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    int-to-float v1, v1

    .line 34
    div-float/2addr p1, v1

    .line 35
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    return p1
.end method

.method public Oooo00O()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooOOoo()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Oooo00o()Lcom/ninja/engine/Rf;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooOOO()Lcom/ninja/engine/Rf;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public Oooo0O0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->getRepeatCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Oooo0OO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->getRepeatMode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Oooo0o()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooOo00()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Oooo0o0()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/k;->OooOo0O:F

    .line 2
    .line 3
    return v0
.end method

.method public Oooo0oO()Lcom/ninja/engine/sy;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo00o:Lcom/ninja/engine/sy;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo0oo(Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Typeface;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOoO()Lcom/ninja/engine/oo00Oo0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oo00Oo0;->OooO0O0(Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public OoooO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->getRepeatCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return v0
.end method

.method public OoooO0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/E;->isRunning()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OoooO00()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OOoOo;->Oooo0o()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public OoooO0O()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/k;->Oooo0oO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OoooOO0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/k;->Oooo0:Z

    .line 2
    .line 3
    return v0
.end method

.method public OoooOOO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooOo0O()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OoooOOo()V
    .locals 2
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooOO0;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/ninja/engine/k$OooOO0;-><init>(Lcom/ninja/engine/k;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOO0O()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/ninja/engine/k;->Oooo0O0()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooOo0o()V

    .line 31
    .line 32
    .line 33
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOO0O()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_4

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/ninja/engine/k;->Oooo0o()F

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    const/4 v1, 0x0

    .line 44
    cmpg-float v0, v0, v1

    .line 45
    .line 46
    if-gez v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/ninja/engine/k;->Oooo00O()F

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOooo()F

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    :goto_0
    float-to-int v0, v0

    .line 58
    invoke-virtual {p0, v0}, Lcom/ninja/engine/k;->Ooooooo(I)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooOO0()V

    .line 64
    .line 65
    .line 66
    :cond_4
    return-void
.end method

.method public OoooOo0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0OoOoO;->removeAllListeners()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OoooOoO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0OoOoO;->removeAllUpdateListeners()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/k;->OooOoOO:Landroid/animation/ValueAnimator$AnimatorUpdateListener;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0OoOoO;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public OoooOoo(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OoOoO;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Ooooo00(Landroid/animation/Animator$AnimatorPauseListener;)V
    .locals 1
    .annotation build Lcom/ninja/engine/am;
        api = 0x13
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/animation/Animator;->removePauseListener(Landroid/animation/Animator$AnimatorPauseListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Ooooo0o(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OoOoO;->removeUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooooO0(Lcom/ninja/engine/oooooo0;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooooo0;",
            ")",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oooooo0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string p1, "Cannot resolve KeyPath. Composition is not set yet."

    .line 6
    .line 7
    invoke-static {p1}, Lcom/ninja/engine/oOO00oo0;->OooO0o0(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 21
    .line 22
    new-instance v2, Lcom/ninja/engine/oooooo0;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    new-array v4, v3, [Ljava/lang/String;

    .line 26
    .line 27
    invoke-direct {v2, v4}, Lcom/ninja/engine/oooooo0;-><init>([Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p1, v3, v0, v2}, Lcom/ninja/engine/o0OO00oo;->OooO0oo(Lcom/ninja/engine/oooooo0;ILjava/util/List;Lcom/ninja/engine/oooooo0;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public OooooOO()V
    .locals 2
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooOO0O;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/ninja/engine/k$OooOO0O;-><init>(Lcom/ninja/engine/k;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOO0O()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/ninja/engine/k;->Oooo0O0()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooOoo0()V

    .line 31
    .line 32
    .line 33
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOO0O()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_4

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/ninja/engine/k;->Oooo0o()F

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    const/4 v1, 0x0

    .line 44
    cmpg-float v0, v0, v1

    .line 45
    .line 46
    if-gez v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/ninja/engine/k;->Oooo00O()F

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOooo()F

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    :goto_0
    float-to-int v0, v0

    .line 58
    invoke-virtual {p0, v0}, Lcom/ninja/engine/k;->Ooooooo(I)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooOO0()V

    .line 64
    .line 65
    .line 66
    :cond_4
    return-void
.end method

.method public OooooOo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/E;->OooOoo()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooooo(Lcom/ninja/engine/e;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iput-boolean v1, p0, Lcom/ninja/engine/k;->Oooo:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOOOo()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOOO()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/ninja/engine/E;->OooOooO(Lcom/ninja/engine/e;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/ninja/engine/E;->getAnimatedFraction()F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-virtual {p0, v0}, Lcom/ninja/engine/k;->oo0o0Oo(F)V

    .line 29
    .line 30
    .line 31
    iget v0, p0, Lcom/ninja/engine/k;->OooOo0O:F

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lcom/ninja/engine/k;->o000000O(F)V

    .line 34
    .line 35
    .line 36
    new-instance v0, Ljava/util/ArrayList;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Lcom/ninja/engine/k$OooOOo;

    .line 58
    .line 59
    if-eqz v1, :cond_1

    .line 60
    .line 61
    invoke-interface {v1, p1}, Lcom/ninja/engine/k$OooOOo;->OooO00o(Lcom/ninja/engine/e;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 71
    .line 72
    .line 73
    iget-boolean v0, p0, Lcom/ninja/engine/k;->Oooo0o0:Z

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Lcom/ninja/engine/e;->OooOo(Z)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    instance-of v0, p1, Landroid/widget/ImageView;

    .line 83
    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    check-cast p1, Landroid/widget/ImageView;

    .line 87
    .line 88
    const/4 v0, 0x0

    .line 89
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 93
    .line 94
    .line 95
    :cond_3
    const/4 p1, 0x1

    .line 96
    return p1
.end method

.method public Oooooo0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/k;->Oooo0oO:Z

    .line 2
    .line 3
    return-void
.end method

.method public OoooooO(Lcom/ninja/engine/oo00Oo00;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k;->Oooo00O:Lcom/ninja/engine/oo00Oo00;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo000:Lcom/ninja/engine/oo00Oo0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo00Oo0;->OooO0Oo(Lcom/ninja/engine/oo00Oo00;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public Ooooooo(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooO0o0;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/k$OooO0o0;-><init>(Lcom/ninja/engine/k;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 17
    .line 18
    int-to-float p1, p1

    .line 19
    invoke-virtual {v0, p1}, Lcom/ninja/engine/E;->OooOooo(F)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 2
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/k;->Oooo:Z

    .line 3
    .line 4
    const-string v0, "Drawable#draw"

    .line 5
    .line 6
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/ninja/engine/k;->OooOoO0:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/k;->OooOOo(Landroid/graphics/Canvas;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    const-string v1, "Lottie crashed in draw!"

    .line 19
    .line 20
    invoke-static {v1, p1}, Lcom/ninja/engine/oOO00oo0;->OooO0OO(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/k;->OooOOo(Landroid/graphics/Canvas;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public getAlpha()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/k;->Oooo0OO:I

    .line 2
    .line 3
    return v0
.end method

.method public getIntrinsicHeight()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooO0O0()Landroid/graphics/Rect;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    int-to-float v0, v0

    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/k;->Oooo0o0()F

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    mul-float v0, v0, v1

    .line 21
    .line 22
    float-to-int v0, v0

    .line 23
    :goto_0
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooO0O0()Landroid/graphics/Rect;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    int-to-float v0, v0

    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/k;->Oooo0o0()F

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    mul-float v0, v0, v1

    .line 21
    .line 22
    float-to-int v0, v0

    .line 23
    :goto_0
    return v0
.end method

.method public getOpacity()I
    .locals 1

    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method public invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-interface {p1, p0}, Landroid/graphics/drawable/Drawable$Callback;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public invalidateSelf()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/k;->Oooo:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/k;->Oooo:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {v0, p0}, Landroid/graphics/drawable/Drawable$Callback;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public isRunning()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OoooO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public o00000(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput-boolean p1, p0, Lcom/ninja/engine/k;->OooOo0o:Z

    .line 6
    .line 7
    return-void
.end method

.method public o000000(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/k;->OooOoO0:Z

    .line 2
    .line 3
    return-void
.end method

.method public o000000O(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/k;->OooOo0O:F

    .line 2
    .line 3
    return-void
.end method

.method public o000000o(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/E;->Oooo0(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o00000O(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 1
    .param p2    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOoo()Lcom/ninja/engine/ooOOo0o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context."

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/oOO00oo0;->OooO0o0(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/ooOOo0o0;->OooO0o0(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/k;->invalidateSelf()V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public o00000O0(Lcom/ninja/engine/sy;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k;->Oooo00o:Lcom/ninja/engine/sy;

    .line 2
    .line 3
    return-void
.end method

.method public o00000OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo00o:Lcom/ninja/engine/sy;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooO0OO()Lcom/ninja/engine/ku;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/ku;->Oooo000()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-lez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public o000OOo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/E;->setRepeatMode(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o000oOoO(Z)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public o00O0O(Lcom/ninja/engine/ooOOo0o0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/ooOOo0o0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k;->OooOoo0:Lcom/ninja/engine/ooOOo0o0;

    .line 2
    .line 3
    return-void
.end method

.method public o00Oo0(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k;->OooOooO:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public o00Ooo(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooOOO;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/k$OooOOO;-><init>(Lcom/ninja/engine/k;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 17
    .line 18
    int-to-float p1, p1

    .line 19
    const v1, 0x3f7d70a4    # 0.99f

    .line 20
    .line 21
    .line 22
    add-float/2addr p1, v1

    .line 23
    invoke-virtual {v0, p1}, Lcom/ninja/engine/E;->Oooo000(F)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public o00o0O(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooOOo0;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/k$OooOOo0;-><init>(Lcom/ninja/engine/k;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/T0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget p1, v0, Lcom/ninja/engine/T0;->OooO0O0:F

    .line 23
    .line 24
    iget v0, v0, Lcom/ninja/engine/T0;->OooO0OO:F

    .line 25
    .line 26
    add-float/2addr p1, v0

    .line 27
    float-to-int p1, p1

    .line 28
    invoke-virtual {p0, p1}, Lcom/ninja/engine/k;->o00Ooo(I)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    new-instance v1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v2, "Cannot find marker with name "

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p1, "."

    .line 48
    .line 49
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v0
.end method

.method public o00oO0O(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooO0O0;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/ninja/engine/k$OooO0O0;-><init>(Lcom/ninja/engine/k;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/T0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "."

    .line 21
    .line 22
    const-string v2, "Cannot find marker with name "

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    iget p1, v0, Lcom/ninja/engine/T0;->OooO0O0:F

    .line 27
    .line 28
    float-to-int p1, p1

    .line 29
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 30
    .line 31
    invoke-virtual {v0, p2}, Lcom/ninja/engine/e;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/T0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget p2, v0, Lcom/ninja/engine/T0;->OooO0O0:F

    .line 38
    .line 39
    if-eqz p3, :cond_1

    .line 40
    .line 41
    const/high16 p3, 0x3f800000    # 1.0f

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 p3, 0x0

    .line 45
    :goto_0
    add-float/2addr p2, p3

    .line 46
    float-to-int p2, p2

    .line 47
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/k;->oo000o(II)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 52
    .line 53
    new-instance p3, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p1

    .line 75
    :cond_3
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 76
    .line 77
    new-instance p3, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw p2
.end method

.method public o00oO0o(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooO00o;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/k$OooO00o;-><init>(Lcom/ninja/engine/k;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/T0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget p1, v0, Lcom/ninja/engine/T0;->OooO0O0:F

    .line 23
    .line 24
    float-to-int p1, p1

    .line 25
    iget v0, v0, Lcom/ninja/engine/T0;->OooO0OO:F

    .line 26
    .line 27
    float-to-int v0, v0

    .line 28
    add-int/2addr v0, p1

    .line 29
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/k;->oo000o(II)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 34
    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v2, "Cannot find marker with name "

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string p1, "."

    .line 49
    .line 50
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0
.end method

.method public o00ooo(F)V
    .locals 2
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooOOOO;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/k$OooOOOO;-><init>(Lcom/ninja/engine/k;F)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooOOOo()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/ninja/engine/e;->OooO0o()F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-static {v0, v1, p1}, Lcom/ninja/engine/A6;->OooOO0O(FFF)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    float-to-int p1, p1

    .line 31
    invoke-virtual {p0, p1}, Lcom/ninja/engine/k;->o00Ooo(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public o0O0O00(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0OO00O(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/k;->Oooo0o0:Z

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e;->OooOo(Z)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public o0OOO0o(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooOOO0;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/k$OooOOO0;-><init>(Lcom/ninja/engine/k;F)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooOOOo()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/ninja/engine/e;->OooO0o()F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-static {v0, v1, p1}, Lcom/ninja/engine/A6;->OooOO0O(FFF)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    float-to-int p1, p1

    .line 31
    invoke-virtual {p0, p1}, Lcom/ninja/engine/k;->o0ooOOo(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public o0Oo0oo(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/k;->Oooo0o:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/ninja/engine/k;->Oooo0o:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/k;->Oooo0O0:Lcom/ninja/engine/oO0OOoOo;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO0OOoOo;->Oooo00O(Z)V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public o0OoOo0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/k;->OooOo:Z

    .line 2
    .line 3
    return-void
.end method

.method public o0ooOO0(FF)V
    .locals 2
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p2    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooO0Oo;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1, p2}, Lcom/ninja/engine/k$OooO0Oo;-><init>(Lcom/ninja/engine/k;FF)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooOOOo()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/ninja/engine/e;->OooO0o()F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-static {v0, v1, p1}, Lcom/ninja/engine/A6;->OooOO0O(FFF)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    float-to-int p1, p1

    .line 31
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooOOOo()F

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget-object v1, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/ninja/engine/e;->OooO0o()F

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-static {v0, v1, p2}, Lcom/ninja/engine/A6;->OooOO0O(FFF)F

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    float-to-int p2, p2

    .line 48
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/k;->oo000o(II)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public o0ooOOo(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooOO0o;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/k$OooOO0o;-><init>(Lcom/ninja/engine/k;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lcom/ninja/engine/E;->Oooo00o(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public o0ooOoO(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooOOOo;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/k$OooOOOo;-><init>(Lcom/ninja/engine/k;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/T0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget p1, v0, Lcom/ninja/engine/T0;->OooO0O0:F

    .line 23
    .line 24
    float-to-int p1, p1

    .line 25
    invoke-virtual {p0, p1}, Lcom/ninja/engine/k;->o0ooOOo(I)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 30
    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v2, "Cannot find marker with name "

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p1, "."

    .line 45
    .line 46
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw v0
.end method

.method public oo000o(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooO0OO;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1, p2}, Lcom/ninja/engine/k$OooO0OO;-><init>(Lcom/ninja/engine/k;II)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 17
    .line 18
    int-to-float p1, p1

    .line 19
    int-to-float p2, p2

    .line 20
    const v1, 0x3f7d70a4    # 0.99f

    .line 21
    .line 22
    .line 23
    add-float/2addr p2, v1

    .line 24
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/E;->Oooo00O(FF)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public oo0o0Oo(F)V
    .locals 4
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoO:Ljava/util/ArrayList;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/k$OooO0o;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/k$OooO0o;-><init>(Lcom/ninja/engine/k;F)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const-string v0, "Drawable#setProgress"

    .line 17
    .line 18
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/ninja/engine/k;->OooOo0:Lcom/ninja/engine/E;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/ninja/engine/e;->OooOOOo()F

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    iget-object v3, p0, Lcom/ninja/engine/k;->OooOo00:Lcom/ninja/engine/e;

    .line 30
    .line 31
    invoke-virtual {v3}, Lcom/ninja/engine/e;->OooO0o()F

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-static {v2, v3, p1}, Lcom/ninja/engine/A6;->OooOO0O(FFF)F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-virtual {v1, p1}, Lcom/ninja/engine/E;->OooOooo(F)V

    .line 40
    .line 41
    .line 42
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public ooOO(Lcom/ninja/engine/ooOOo0Oo;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k;->OooOooo:Lcom/ninja/engine/ooOOo0Oo;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/k;->OooOoo:Lcom/ninja/engine/ooOOo0o0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/ooOOo0o0;->OooO0Oo(Lcom/ninja/engine/ooOOo0Oo;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-interface {p1, p0, p2, p3, p4}, Landroid/graphics/drawable/Drawable$Callback;->scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setAlpha(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/k;->Oooo0OO:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/k;->invalidateSelf()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0
    .param p1    # Landroid/graphics/ColorFilter;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const-string p1, "Use addColorFilter instead."

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/oOO00oo0;->OooO0o0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public start()V
    .locals 2
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/view/View;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->isInEditMode()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OoooOOo()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public stop()V
    .locals 0
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/k;->OooOo0o()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-interface {p1, p0, p2}, Landroid/graphics/drawable/Drawable$Callback;->unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
