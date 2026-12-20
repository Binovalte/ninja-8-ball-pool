.class public final Lcom/ninja/engine/Y4;
.super Lcom/ninja/engine/v5;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/v5<",
        "Lcom/ninja/engine/ro;",
        ">;"
    }
.end annotation


# static fields
.field public static final o000000o:F = 0.85f


# instance fields
.field public final o000000O:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/Y4;->o000O000(Z)Lcom/ninja/engine/ro;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/ninja/engine/Y4;->o000OoO()Lcom/ninja/engine/MH;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, v0, v1}, Lcom/ninja/engine/v5;-><init>(Lcom/ninja/engine/MH;Lcom/ninja/engine/MH;)V

    .line 10
    .line 11
    .line 12
    iput-boolean p1, p0, Lcom/ninja/engine/Y4;->o000000O:Z

    .line 13
    .line 14
    return-void
.end method

.method public static o000O000(Z)Lcom/ninja/engine/ro;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/ro;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/ro;-><init>(Z)V

    .line 4
    .line 5
    .line 6
    const p0, 0x3f59999a    # 0.85f

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ro;->OooOOO0(F)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ro;->OooOO0o(F)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public static o000OoO()Lcom/ninja/engine/MH;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoo0O0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOoo0O0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public bridge synthetic o000(Lcom/ninja/engine/MH;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/MH;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/v5;->o000(Lcom/ninja/engine/MH;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic o0000OO0(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/ninja/engine/v5;->o0000OO0(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000OOO(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/ninja/engine/v5;->o0000OOO(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000Oo(Lcom/ninja/engine/MH;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/MH;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/v5;->o0000Oo(Lcom/ninja/engine/MH;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic o0000o0()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/v5;->o0000o0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic o0000oOO()Lcom/ninja/engine/MH;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/v5;->o0000oOO()Lcom/ninja/engine/MH;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o0000oOo()Lcom/ninja/engine/MH;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/v5;->o0000oOo()Lcom/ninja/engine/MH;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o0000ooO(Lcom/ninja/engine/MH;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/MH;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/v5;->o0000ooO(Lcom/ninja/engine/MH;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public o000O0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Y4;->o000000O:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic o0OoOo0()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/v5;->o0OoOo0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method
