.class public final Landroidx/recyclerview/widget/OooO0o;
.super Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/OooO0o$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
        "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooO0o0:Ljava/lang/String; = "ConcatAdapter"


# instance fields
.field public final OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooO0o$OooO00o;Ljava/util/List;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/OooO0o$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/OooO0o$OooO00o;",
            "Ljava/util/List<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;-><init>()V

    new-instance v0, Landroidx/recyclerview/widget/OooO0oO;

    invoke-direct {v0, p0, p1}, Landroidx/recyclerview/widget/OooO0oO;-><init>(Landroidx/recyclerview/widget/OooO0o;Landroidx/recyclerview/widget/OooO0o$OooO00o;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/OooO0o;->Oooo0OO(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z

    goto :goto_0

    :cond_0
    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOo()Z

    move-result p1

    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->Oooo00O(Z)V

    return-void
.end method

.method public varargs constructor <init>(Landroidx/recyclerview/widget/OooO0o$OooO00o;[Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/OooO0o$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # [Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/OooO0o$OooO00o;",
            "[",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/SafeVarargs;
    .end annotation

    .line 2
    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Landroidx/recyclerview/widget/OooO0o;-><init>(Landroidx/recyclerview/widget/OooO0o$OooO00o;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;>;)V"
        }
    .end annotation

    .line 3
    sget-object v0, Landroidx/recyclerview/widget/OooO0o$OooO00o;->OooO0OO:Landroidx/recyclerview/widget/OooO0o$OooO00o;

    invoke-direct {p0, v0, p1}, Landroidx/recyclerview/widget/OooO0o;-><init>(Landroidx/recyclerview/widget/OooO0o$OooO00o;Ljava/util/List;)V

    return-void
.end method

.method public varargs constructor <init>([Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V
    .locals 1
    .param p1    # [Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/SafeVarargs;
    .end annotation

    .line 4
    sget-object v0, Landroidx/recyclerview/widget/OooO0o$OooO00o;->OooO0OO:Landroidx/recyclerview/widget/OooO0o$OooO00o;

    invoke-direct {p0, v0, p1}, Landroidx/recyclerview/widget/OooO0o;-><init>(Landroidx/recyclerview/widget/OooO0o$OooO00o;[Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    return-void
.end method


# virtual methods
.method public OooO(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOOoo(I)I

    move-result p1

    return p1
.end method

.method public OooO0o(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)I
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            "I)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/recyclerview/widget/OooO0oO;->OooOo00(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)I

    move-result p1

    return p1
.end method

.method public OooO0oO()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooO0oO;->OooOo0()I

    move-result v0

    return v0
.end method

.method public OooO0oo(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOOo(I)J

    move-result-wide v0

    return-wide v0
.end method

.method public OooOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/OooO0oO;->OooOoo0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V

    return-void
.end method

.method public OooOo0o(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOoOO(Landroidx/recyclerview/widget/RecyclerView;)V

    return-void
.end method

.method public OooOoO(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
    .locals 1
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/OooO0oO;->OooOoo(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object p1

    return-object p1
.end method

.method public OooOoOO(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOooO(Landroidx/recyclerview/widget/RecyclerView;)V

    return-void
.end method

.method public OooOoo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooO0oO;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public OooOoo0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOooo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z

    move-result p1

    return p1
.end method

.method public OooOooO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooO0oO;->Oooo00O(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public OooOooo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooO0oO;->Oooo00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public Oooo00O(Z)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Calling setHasStableIds is not allowed on the ConcatAdapter. Use the Config object passed in the constructor to control this behavior"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public Oooo00o(Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Calling setStateRestorationPolicy is not allowed on the ConcatAdapter. This value is inferred from added adapters"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public Oooo0O0(ILandroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z
    .locals 1
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/OooO0oO;->OooO0oo(ILandroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z

    move-result p1

    return p1
.end method

.method public Oooo0OO(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooO(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z

    move-result p1

    return p1
.end method

.method public Oooo0o(I)Landroid/util/Pair;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Landroid/util/Pair<",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOo0O(I)Landroid/util/Pair;

    move-result-object p1

    return-object p1
.end method

.method public Oooo0o0()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooO0oO;->OooOOo0()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public Oooo0oO(Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->Oooo00o(Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;)V

    return-void
.end method

.method public Oooo0oo(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0o;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oO;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooO0oO;->Oooo0O0(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z

    move-result p1

    return p1
.end method
