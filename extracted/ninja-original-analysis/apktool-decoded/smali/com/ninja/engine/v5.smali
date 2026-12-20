.class public abstract Lcom/ninja/engine/v5;
.super Lcom/ninja/engine/KH;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<P::",
        "Lcom/ninja/engine/MH;",
        ">",
        "Lcom/ninja/engine/KH;"
    }
.end annotation


# instance fields
.field public final o000000:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/MH;",
            ">;"
        }
    .end annotation
.end field

.field public o000OOo:Lcom/ninja/engine/MH;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final o0O0O00:Lcom/ninja/engine/MH;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TP;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/MH;Lcom/ninja/engine/MH;)V
    .locals 1
    .param p2    # Lcom/ninja/engine/MH;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TP;",
            "Lcom/ninja/engine/MH;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/KH;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/v5;->o000000:Ljava/util/List;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/ninja/engine/v5;->o0O0O00:Lcom/ninja/engine/MH;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/ninja/engine/v5;->o000OOo:Lcom/ninja/engine/MH;

    .line 14
    .line 15
    return-void
.end method

.method public static o0000OoO(Ljava/util/List;Lcom/ninja/engine/MH;Landroid/view/ViewGroup;Landroid/view/View;Z)V
    .locals 0
    .param p1    # Lcom/ninja/engine/MH;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/animation/Animator;",
            ">;",
            "Lcom/ninja/engine/MH;",
            "Landroid/view/ViewGroup;",
            "Landroid/view/View;",
            "Z)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    if-eqz p4, :cond_1

    .line 5
    .line 6
    invoke-interface {p1, p2, p3}, Lcom/ninja/engine/MH;->OooO00o(Landroid/view/ViewGroup;Landroid/view/View;)Landroid/animation/Animator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    goto :goto_0

    .line 11
    :cond_1
    invoke-interface {p1, p2, p3}, Lcom/ninja/engine/MH;->OooO0O0(Landroid/view/ViewGroup;Landroid/view/View;)Landroid/animation/Animator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    if-eqz p1, :cond_2

    .line 16
    .line 17
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    :cond_2
    return-void
.end method


# virtual methods
.method public o000(Lcom/ninja/engine/MH;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/MH;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/v5;->o000OOo:Lcom/ninja/engine/MH;

    .line 2
    .line 3
    return-void
.end method

.method public o0000OO0(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;
    .locals 0

    .line 1
    const/4 p3, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/v5;->o0000o0O(Landroid/view/ViewGroup;Landroid/view/View;Z)Landroid/animation/Animator;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public o0000OOO(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;
    .locals 0

    .line 1
    const/4 p3, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/v5;->o0000o0O(Landroid/view/ViewGroup;Landroid/view/View;Z)Landroid/animation/Animator;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public o0000Oo(Lcom/ninja/engine/MH;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/MH;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/v5;->o000000:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0000o(Z)I
    .locals 0
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public o0000o0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/v5;->o000000:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o0000o0O(Landroid/view/ViewGroup;Landroid/view/View;Z)Landroid/animation/Animator;
    .locals 4
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/v5;->o0O0O00:Lcom/ninja/engine/MH;

    .line 12
    .line 13
    invoke-static {v1, v2, p1, p2, p3}, Lcom/ninja/engine/v5;->o0000OoO(Ljava/util/List;Lcom/ninja/engine/MH;Landroid/view/ViewGroup;Landroid/view/View;Z)V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lcom/ninja/engine/v5;->o000OOo:Lcom/ninja/engine/MH;

    .line 17
    .line 18
    invoke-static {v1, v2, p1, p2, p3}, Lcom/ninja/engine/v5;->o0000OoO(Ljava/util/List;Lcom/ninja/engine/MH;Landroid/view/ViewGroup;Landroid/view/View;Z)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lcom/ninja/engine/v5;->o000000:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Lcom/ninja/engine/MH;

    .line 38
    .line 39
    invoke-static {v1, v3, p1, p2, p3}, Lcom/ninja/engine/v5;->o0000OoO(Ljava/util/List;Lcom/ninja/engine/MH;Landroid/view/ViewGroup;Landroid/view/View;Z)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p0, p1, p3}, Lcom/ninja/engine/v5;->o0000oo0(Landroid/content/Context;Z)V

    .line 48
    .line 49
    .line 50
    invoke-static {v0, v1}, Lcom/ninja/engine/o00OO00O;->OooO00o(Landroid/animation/AnimatorSet;Ljava/util/List;)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method

.method public o0000o0o(Z)Landroid/animation/TimeInterpolator;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object p1, Lcom/ninja/engine/o00O0oOo;->OooO0O0:Landroid/animation/TimeInterpolator;

    .line 2
    .line 3
    return-object p1
.end method

.method public o0000oO0(Z)I
    .locals 0
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public o0000oOO()Lcom/ninja/engine/MH;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TP;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/v5;->o0O0O00:Lcom/ninja/engine/MH;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0000oOo()Lcom/ninja/engine/MH;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/v5;->o000OOo:Lcom/ninja/engine/MH;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o0000oo0(Landroid/content/Context;Z)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/v5;->o0000o(Z)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/BB;->OooOOoo(Lcom/ninja/engine/VA;Landroid/content/Context;I)Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lcom/ninja/engine/v5;->o0000oO0(Z)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0, p2}, Lcom/ninja/engine/v5;->o0000o0o(Z)Landroid/animation/TimeInterpolator;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-static {p0, p1, v0, p2}, Lcom/ninja/engine/BB;->OooOo00(Lcom/ninja/engine/VA;Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public o0000ooO(Lcom/ninja/engine/MH;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/MH;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/v5;->o000000:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public o0OoOo0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
