.class public Lcom/google/android/material/behavior/SwipeDismissBehavior;
.super Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0Oo;,
        Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0OO;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Landroid/view/View;",
        ">",
        "Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO<",
        "TV;>;"
    }
.end annotation


# static fields
.field public static final OooOooO:I = 0x0

.field public static final OooOooo:I = 0x1

.field public static final Oooo0:I = 0x2

.field public static final Oooo000:I = 0x2

.field public static final Oooo00O:I = 0x0

.field public static final Oooo00o:I = 0x1

.field public static final Oooo0O0:F = 0.5f

.field public static final Oooo0OO:F = 0.0f

.field public static final Oooo0o0:F = 0.5f


# instance fields
.field public OooOOoo:Lcom/ninja/engine/oG;

.field public OooOo:Z

.field public OooOo0:Z

.field public OooOo00:Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0OO;

.field public OooOo0O:Z

.field public OooOo0o:F

.field public OooOoO:F

.field public OooOoO0:I

.field public OooOoOO:F

.field public final OooOoo:Lcom/ninja/engine/oG$OooO0OO;

.field public OooOoo0:F


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo0o:F

    const/4 v1, 0x2

    iput v1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOoO0:I

    const/high16 v1, 0x3f000000    # 0.5f

    iput v1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOoO:F

    iput v0, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOoOO:F

    iput v1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOoo0:F

    new-instance v0, Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO00o;

    invoke-direct {v0, p0}, Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO00o;-><init>(Lcom/google/android/material/behavior/SwipeDismissBehavior;)V

    iput-object v0, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOoo:Lcom/ninja/engine/oG$OooO0OO;

    return-void
.end method

.method public static Oooo(FFF)F
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Math;->max(FF)F

    move-result p0

    invoke-static {p0, p2}, Ljava/lang/Math;->min(FF)F

    move-result p0

    return p0
.end method

.method public static synthetic Oooo0oO(Lcom/google/android/material/behavior/SwipeDismissBehavior;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo0O:Z

    return p1
.end method

.method public static OoooO00(III)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    move-result p0

    invoke-static {p0, p2}, Ljava/lang/Math;->min(II)I

    move-result p0

    return p0
.end method

.method public static OoooO0O(FFF)F
    .locals 0

    .line 1
    sub-float/2addr p2, p0

    sub-float/2addr p1, p0

    div-float/2addr p2, p1

    return p2
.end method


# virtual methods
.method public OooOOoo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 4
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/MotionEvent;",
            ")Z"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo0:Z

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    if-eq v1, v2, :cond_0

    const/4 p2, 0x3

    if-eq v1, p2, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v3, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo0:Z

    goto :goto_0

    :cond_1
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    float-to-int v0, v0

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    float-to-int v1, v1

    invoke-virtual {p1, p2, v0, v1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->Oooo00O(Landroid/view/View;II)Z

    move-result v0

    iput-boolean v0, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo0:Z

    :goto_0
    if-eqz v0, :cond_3

    invoke-virtual {p0, p1}, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OoooO0(Landroid/view/ViewGroup;)V

    iget-boolean p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo0O:Z

    if-nez p1, :cond_2

    iget-object p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOOoo:Lcom/ninja/engine/oG;

    invoke-virtual {p1, p3}, Lcom/ninja/engine/oG;->OoooOOO(Landroid/view/MotionEvent;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    :goto_1
    return v2

    :cond_3
    return v3
.end method

.method public OooOo00(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z
    .locals 0
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;I)Z"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOo00(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z

    move-result p1

    invoke-static {p2}, Lcom/ninja/engine/jG;->OoooOOo(Landroid/view/View;)I

    move-result p3

    if-nez p3, :cond_0

    const/4 p3, 0x1

    invoke-static {p2, p3}, Lcom/ninja/engine/jG;->o000o0O(Landroid/view/View;I)V

    invoke-virtual {p0, p2}, Lcom/google/android/material/behavior/SwipeDismissBehavior;->Ooooo00(Landroid/view/View;)V

    :cond_0
    return p1
.end method

.method public Oooo0o0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/MotionEvent;",
            ")Z"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOOoo:Lcom/ninja/engine/oG;

    if-eqz p1, :cond_2

    iget-boolean p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo0O:Z

    if-eqz p1, :cond_0

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    const/4 p2, 0x3

    if-eq p1, p2, :cond_1

    :cond_0
    iget-object p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOOoo:Lcom/ninja/engine/oG;

    invoke-virtual {p1, p3}, Lcom/ninja/engine/oG;->Oooo0o(Landroid/view/MotionEvent;)V

    :cond_1
    const/4 p1, 0x1

    return p1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public Oooo0oo(Landroid/view/View;)Z
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x1

    return p1
.end method

.method public OoooO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOOoo:Lcom/ninja/engine/oG;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ninja/engine/oG;->Oooo000()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final OoooO0(Landroid/view/ViewGroup;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOOoo:Lcom/ninja/engine/oG;

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo:Z

    if-eqz v0, :cond_0

    iget v0, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo0o:F

    iget-object v1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOoo:Lcom/ninja/engine/oG$OooO0OO;

    invoke-static {p1, v0, v1}, Lcom/ninja/engine/oG;->OooOOOo(Landroid/view/ViewGroup;FLcom/ninja/engine/oG$OooO0OO;)Lcom/ninja/engine/oG;

    move-result-object p1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOoo:Lcom/ninja/engine/oG$OooO0OO;

    invoke-static {p1, v0}, Lcom/ninja/engine/oG;->OooOOo0(Landroid/view/ViewGroup;Lcom/ninja/engine/oG$OooO0OO;)Lcom/ninja/engine/oG;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOOoo:Lcom/ninja/engine/oG;

    :cond_1
    return-void
.end method

.method public OoooOO0()Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo00:Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0OO;

    return-object v0
.end method

.method public OoooOOO(F)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, p1, v1}, Lcom/google/android/material/behavior/SwipeDismissBehavior;->Oooo(FFF)F

    move-result p1

    iput p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOoo0:F

    return-void
.end method

.method public OoooOOo(Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0OO;)V
    .locals 0
    .param p1    # Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0OO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo00:Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0OO;

    return-void
.end method

.method public OoooOo0(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo0o:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo:Z

    return-void
.end method

.method public OoooOoO(F)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, p1, v1}, Lcom/google/android/material/behavior/SwipeDismissBehavior;->Oooo(FFF)F

    move-result p1

    iput p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOoOO:F

    return-void
.end method

.method public OoooOoo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOoO0:I

    return-void
.end method

.method public final Ooooo00(Landroid/view/View;)V
    .locals 3

    .line 1
    const/high16 v0, 0x100000

    invoke-static {p1, v0}, Lcom/ninja/engine/jG;->o000O0Oo(Landroid/view/View;I)V

    invoke-virtual {p0, p1}, Lcom/google/android/material/behavior/SwipeDismissBehavior;->Oooo0oo(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/ninja/engine/o0000OOO$OooO00o;->OooOoO:Lcom/ninja/engine/o0000OOO$OooO00o;

    new-instance v1, Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0O0;

    invoke-direct {v1, p0}, Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0O0;-><init>(Lcom/google/android/material/behavior/SwipeDismissBehavior;)V

    const/4 v2, 0x0

    invoke-static {p1, v0, v2, v1}, Lcom/ninja/engine/jG;->o000O0o0(Landroid/view/View;Lcom/ninja/engine/o0000OOO$OooO00o;Ljava/lang/CharSequence;Lcom/ninja/engine/o0000o;)V

    :cond_0
    return-void
.end method

.method public o000oOoO(F)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, p1, v1}, Lcom/google/android/material/behavior/SwipeDismissBehavior;->Oooo(FFF)F

    move-result p1

    iput p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOoO:F

    return-void
.end method
