.class public final Lcom/ninja/engine/X4;
.super Lcom/ninja/engine/u5;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x15
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/u5<",
        "Lcom/ninja/engine/qo;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo0o:F = 0.85f


# instance fields
.field public final OooOo0O:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/X4;->OooOo00(Z)Lcom/ninja/engine/qo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/ninja/engine/X4;->OooOo0()Lcom/ninja/engine/LH;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, v0, v1}, Lcom/ninja/engine/u5;-><init>(Lcom/ninja/engine/LH;Lcom/ninja/engine/LH;)V

    .line 10
    .line 11
    .line 12
    iput-boolean p1, p0, Lcom/ninja/engine/X4;->OooOo0O:Z

    .line 13
    .line 14
    return-void
.end method

.method public static OooOo0()Lcom/ninja/engine/LH;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoo0O00;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOoo0O00;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooOo00(Z)Lcom/ninja/engine/qo;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/qo;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/qo;-><init>(Z)V

    .line 4
    .line 5
    .line 6
    const p0, 0x3f59999a    # 0.85f

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p0}, Lcom/ninja/engine/qo;->OooOOO0(F)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p0}, Lcom/ninja/engine/qo;->OooOO0o(F)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method


# virtual methods
.method public bridge synthetic OooO0OO(Lcom/ninja/engine/LH;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/LH;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/u5;->OooO0OO(Lcom/ninja/engine/LH;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic OooO0o0()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/u5;->OooO0o0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic OooOOO()Lcom/ninja/engine/LH;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/u5;->OooOOO()Lcom/ninja/engine/LH;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOOOO()Lcom/ninja/engine/LH;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/u5;->OooOOOO()Lcom/ninja/engine/LH;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOOo0(Lcom/ninja/engine/LH;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/LH;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/u5;->OooOOo0(Lcom/ninja/engine/LH;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic OooOOoo(Lcom/ninja/engine/LH;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/LH;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/u5;->OooOOoo(Lcom/ninja/engine/LH;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooOo0O()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/X4;->OooOo0O:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic onAppear(Landroid/view/ViewGroup;Landroid/view/View;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/ninja/engine/u5;->onAppear(Landroid/view/ViewGroup;Landroid/view/View;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic onDisappear(Landroid/view/ViewGroup;Landroid/view/View;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/ninja/engine/u5;->onDisappear(Landroid/view/ViewGroup;Landroid/view/View;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
