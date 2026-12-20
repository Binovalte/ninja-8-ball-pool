.class public Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;
.super Lcom/ninja/engine/OoooOOo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->Ooooooo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0Oo:Lcom/google/android/material/appbar/AppBarLayout;

.field public final synthetic OooO0o:Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;

.field public final synthetic OooO0o0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;


# direct methods
.method public constructor <init>(Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;Lcom/google/android/material/appbar/AppBarLayout;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0o:Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;

    iput-object p2, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0Oo:Lcom/google/android/material/appbar/AppBarLayout;

    iput-object p3, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0o0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    invoke-direct {p0}, Lcom/ninja/engine/OoooOOo;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 3
    .param p2    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/OoooOOo;->OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V

    .line 2
    .line 3
    .line 4
    const-class p1, Landroid/widget/ScrollView;

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o0000oOO(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0Oo:Lcom/google/android/material/appbar/AppBarLayout;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/google/android/material/appbar/AppBarLayout;->getTotalScrollRange()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0o:Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0o0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 25
    .line 26
    invoke-static {p1, v0}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->Oooooo0(Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0o:Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0Oo:Lcom/google/android/material/appbar/AppBarLayout;

    .line 36
    .line 37
    invoke-static {v0, v1}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->Oooooo(Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;Lcom/google/android/material/appbar/AppBarLayout;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0o:Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->Ooooo00()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iget-object v1, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0Oo:Lcom/google/android/material/appbar/AppBarLayout;

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/google/android/material/appbar/AppBarLayout;->getTotalScrollRange()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    neg-int v1, v1

    .line 57
    const/4 v2, 0x1

    .line 58
    if-eq v0, v1, :cond_3

    .line 59
    .line 60
    sget-object v0, Lcom/ninja/engine/o0000OOO$OooO00o;->OooOOo:Lcom/ninja/engine/o0000OOO$OooO00o;

    .line 61
    .line 62
    invoke-virtual {p2, v0}, Lcom/ninja/engine/o0000OOO;->OooO0O0(Lcom/ninja/engine/o0000OOO$OooO00o;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, v2}, Lcom/ninja/engine/o0000OOO;->oooo00o(Z)V

    .line 66
    .line 67
    .line 68
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0o:Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;

    .line 69
    .line 70
    invoke-virtual {v0}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->Ooooo00()I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    const/4 v0, -0x1

    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->canScrollVertically(I)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    iget-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0Oo:Lcom/google/android/material/appbar/AppBarLayout;

    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/google/android/material/appbar/AppBarLayout;->getDownNestedPreScrollRange()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    neg-int p1, p1

    .line 90
    if-eqz p1, :cond_5

    .line 91
    .line 92
    :cond_4
    sget-object p1, Lcom/ninja/engine/o0000OOO$OooO00o;->OooOOoo:Lcom/ninja/engine/o0000OOO$OooO00o;

    .line 93
    .line 94
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->OooO0O0(Lcom/ninja/engine/o0000OOO$OooO00o;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, v2}, Lcom/ninja/engine/o0000OOO;->oooo00o(Z)V

    .line 98
    .line 99
    .line 100
    :cond_5
    return-void
.end method

.method public OooOO0(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 11

    .line 1
    const/16 v0, 0x1000

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne p2, v0, :cond_0

    iget-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0Oo:Lcom/google/android/material/appbar/AppBarLayout;

    invoke-virtual {p1, v2}, Lcom/google/android/material/appbar/AppBarLayout;->setExpanded(Z)V

    return v1

    :cond_0
    const/16 v0, 0x2000

    if-ne p2, v0, :cond_3

    iget-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0o:Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;

    invoke-virtual {p1}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->Ooooo00()I

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0o:Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;

    iget-object p2, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0o0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    invoke-static {p1, p2}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->Oooooo0(Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)Landroid/view/View;

    move-result-object v6

    const/4 p1, -0x1

    invoke-virtual {v6, p1}, Landroid/view/View;->canScrollVertically(I)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0Oo:Lcom/google/android/material/appbar/AppBarLayout;

    invoke-virtual {p1}, Lcom/google/android/material/appbar/AppBarLayout;->getDownNestedPreScrollRange()I

    move-result p1

    neg-int v8, p1

    if-eqz v8, :cond_2

    iget-object v3, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0o:Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;

    iget-object v4, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0o0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    iget-object v5, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0Oo:Lcom/google/android/material/appbar/AppBarLayout;

    filled-new-array {v2, v2}, [I

    move-result-object v9

    const/4 v10, 0x1

    const/4 v7, 0x0

    invoke-virtual/range {v3 .. v10}, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior;->o000OOo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Landroid/view/View;II[II)V

    return v1

    :cond_1
    iget-object p1, p0, Lcom/google/android/material/appbar/AppBarLayout$BaseBehavior$OooO0O0;->OooO0Oo:Lcom/google/android/material/appbar/AppBarLayout;

    invoke-virtual {p1, v1}, Lcom/google/android/material/appbar/AppBarLayout;->setExpanded(Z)V

    return v1

    :cond_2
    return v2

    :cond_3
    invoke-super {p0, p1, p2, p3}, Lcom/ninja/engine/OoooOOo;->OooOO0(Landroid/view/View;ILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method
