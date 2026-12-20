.class public abstract Landroidx/recyclerview/widget/OooOo;
.super Landroidx/recyclerview/widget/RecyclerView$OooOOO0;
.source "SourceFile"


# static fields
.field public static final OooOOO:Ljava/lang/String; = "SimpleItemAnimator"

.field public static final OooOOO0:Z = false


# instance fields
.field public OooOO0o:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/recyclerview/widget/OooOo;->OooOO0o:Z

    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)Z
    .locals 6
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    if-eqz p2, :cond_1

    iget v2, p2, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO00o:I

    iget v4, p3, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO00o:I

    if-ne v2, v4, :cond_0

    iget v0, p2, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    iget v1, p3, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    if-eq v0, v1, :cond_1

    :cond_0
    iget v3, p2, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    iget v5, p3, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    move-object v0, p0

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Landroidx/recyclerview/widget/OooOo;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;IIII)Z

    move-result p1

    return p1

    :cond_1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOo;->OooOooO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z

    move-result p1

    return p1
.end method

.method public OooO0O0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)Z
    .locals 7
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v3, p3, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO00o:I

    iget v4, p3, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->Oooo0oO()Z

    move-result v0

    if-eqz v0, :cond_0

    iget p4, p3, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO00o:I

    iget p3, p3, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    move v6, p3

    move v5, p4

    goto :goto_0

    :cond_0
    iget p3, p4, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO00o:I

    iget p4, p4, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    move v5, p3

    move v6, p4

    :goto_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-virtual/range {v0 .. v6}, Landroidx/recyclerview/widget/OooOo;->OooOooo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;IIII)Z

    move-result p1

    return p1
.end method

.method public OooO0OO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)Z
    .locals 6
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget v2, p2, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO00o:I

    iget v3, p2, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    iget-object p2, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    if-nez p3, :cond_0

    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    move-result v0

    :goto_0
    move v4, v0

    goto :goto_1

    :cond_0
    iget v0, p3, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO00o:I

    goto :goto_0

    :goto_1
    if-nez p3, :cond_1

    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    move-result p3

    :goto_2
    move v5, p3

    goto :goto_3

    :cond_1
    iget p3, p3, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    goto :goto_2

    :goto_3
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOoO()Z

    move-result p3

    if-nez p3, :cond_3

    if-ne v2, v4, :cond_2

    if-eq v3, v5, :cond_3

    :cond_2
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    move-result p3

    add-int/2addr p3, v4

    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    move-result v0

    add-int/2addr v0, v5

    invoke-virtual {p2, v4, v5, p3, v0}, Landroid/view/View;->layout(IIII)V

    move-object v0, p0

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Landroidx/recyclerview/widget/OooOo;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;IIII)Z

    move-result p1

    return p1

    :cond_3
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOo;->Oooo00O(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z

    move-result p1

    return p1
.end method

.method public OooO0Oo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)Z
    .locals 6
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v2, p2, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO00o:I

    iget v4, p3, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO00o:I

    if-ne v2, v4, :cond_1

    iget v0, p2, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    iget v1, p3, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOo;->Oooo0o0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    iget v3, p2, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    iget v5, p3, Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;->OooO0O0:I

    move-object v0, p0

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Landroidx/recyclerview/widget/OooOo;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;IIII)Z

    move-result p1

    return p1
.end method

.method public OooO0o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/OooOo;->OooOO0o:Z

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooOo()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public abstract OooOooO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation
.end method

.method public abstract OooOooo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;IIII)Z
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation
.end method

.method public Oooo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/recyclerview/widget/OooOo;->OooOO0o:Z

    return v0
.end method

.method public final Oooo0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOo;->OoooO0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public abstract Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;IIII)Z
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation
.end method

.method public abstract Oooo00O(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation
.end method

.method public final Oooo00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOo;->OoooO00(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0oo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public final Oooo0O0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Z)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/OooOo;->OoooO0O(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Z)V

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0oo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public final Oooo0OO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Z)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/OooOo;->OoooO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Z)V

    return-void
.end method

.method public final Oooo0o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOo;->o000oOoO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public final Oooo0o0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOo;->OoooOO0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0oo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public final Oooo0oO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOo;->OoooOOO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOO0;->OooO0oo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public final Oooo0oo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOo;->OoooOOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public OoooO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Z)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OoooO0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OoooO00(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OoooO0O(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Z)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OoooOO0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OoooOOO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OoooOOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OoooOo0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/recyclerview/widget/OooOo;->OooOO0o:Z

    return-void
.end method

.method public o000oOoO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    return-void
.end method
