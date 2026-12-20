.class public Landroidx/recyclerview/widget/OooO0oO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/recyclerview/widget/OooOOo$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/OooO0oO$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO00o:Landroidx/recyclerview/widget/OooO0o;

.field public final OooO0O0:Landroidx/recyclerview/widget/OooOooo;

.field public OooO0OO:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/recyclerview/widget/RecyclerView;",
            ">;>;"
        }
    .end annotation
.end field

.field public final OooO0Oo:Ljava/util/IdentityHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/IdentityHashMap<",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            "Landroidx/recyclerview/widget/OooOOo;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0o:Landroidx/recyclerview/widget/OooO0oO$OooO00o;

.field public OooO0o0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/OooOOo;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0oO:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0oo:Landroidx/recyclerview/widget/OooOoo0;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooO0o;Landroidx/recyclerview/widget/OooO0o$OooO00o;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0OO:Ljava/util/List;

    new-instance v0, Ljava/util/IdentityHashMap;

    invoke-direct {v0}, Ljava/util/IdentityHashMap;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0Oo:Ljava/util/IdentityHashMap;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    new-instance v0, Landroidx/recyclerview/widget/OooO0oO$OooO00o;

    invoke-direct {v0}, Landroidx/recyclerview/widget/OooO0oO$OooO00o;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o:Landroidx/recyclerview/widget/OooO0oO$OooO00o;

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0o;

    iget-boolean p1, p2, Landroidx/recyclerview/widget/OooO0o$OooO00o;->OooO00o:Z

    if-eqz p1, :cond_0

    new-instance p1, Landroidx/recyclerview/widget/OooOooo$OooO00o;

    invoke-direct {p1}, Landroidx/recyclerview/widget/OooOooo$OooO00o;-><init>()V

    :goto_0
    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0O0:Landroidx/recyclerview/widget/OooOooo;

    goto :goto_1

    :cond_0
    new-instance p1, Landroidx/recyclerview/widget/OooOooo$OooO0O0;

    invoke-direct {p1}, Landroidx/recyclerview/widget/OooOooo$OooO0O0;-><init>()V

    goto :goto_0

    :goto_1
    iget-object p1, p2, Landroidx/recyclerview/widget/OooO0o$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0oO:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    sget-object p2, Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;->OooOOoo:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    if-ne p1, p2, :cond_1

    new-instance p1, Landroidx/recyclerview/widget/OooOoo0$OooO0O0;

    invoke-direct {p1}, Landroidx/recyclerview/widget/OooOoo0$OooO0O0;-><init>()V

    :goto_2
    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0oo:Landroidx/recyclerview/widget/OooOoo0;

    goto :goto_3

    :cond_1
    sget-object p2, Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;->OooOo00:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    if-ne p1, p2, :cond_2

    new-instance p1, Landroidx/recyclerview/widget/OooOoo0$OooO00o;

    invoke-direct {p1}, Landroidx/recyclerview/widget/OooOoo0$OooO00o;-><init>()V

    goto :goto_2

    :cond_2
    sget-object p2, Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;->OooOo0:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    if-ne p1, p2, :cond_3

    new-instance p1, Landroidx/recyclerview/widget/OooOoo0$OooO0OO;

    invoke-direct {p1}, Landroidx/recyclerview/widget/OooOoo0$OooO0OO;-><init>()V

    goto :goto_2

    :goto_3
    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "unknown stable id mode"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public OooO(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual {p0, v0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooO0oo(ILandroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z

    move-result p1

    return p1
.end method

.method public OooO00o(Landroidx/recyclerview/widget/OooOOo;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO0oO;->OooOO0()V

    return-void
.end method

.method public OooO0O0(Landroidx/recyclerview/widget/OooOOo;IILjava/lang/Object;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/OooOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOOO0(Landroidx/recyclerview/widget/OooOOo;)I

    move-result p1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0o;

    add-int/2addr p2, p1

    invoke-virtual {v0, p2, p3, p4}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOOoo(IILjava/lang/Object;)V

    return-void
.end method

.method public OooO0OO(Landroidx/recyclerview/widget/OooOOo;II)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/OooOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOOO0(Landroidx/recyclerview/widget/OooOOo;)I

    move-result p1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0o;

    add-int/2addr p2, p1

    invoke-virtual {v0, p2, p3}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOOo(II)V

    return-void
.end method

.method public OooO0Oo(Landroidx/recyclerview/widget/OooOOo;II)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/OooOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOOO0(Landroidx/recyclerview/widget/OooOOo;)I

    move-result p1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0o;

    add-int/2addr p2, p1

    invoke-virtual {v0, p2, p3}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOo00(II)V

    return-void
.end method

.method public OooO0o(Landroidx/recyclerview/widget/OooOOo;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/OooOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0o;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOOO0()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO0oO;->OooOO0()V

    return-void
.end method

.method public OooO0o0(Landroidx/recyclerview/widget/OooOOo;II)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/OooOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOOO0(Landroidx/recyclerview/widget/OooOOo;)I

    move-result p1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0o;

    add-int/2addr p2, p1

    add-int/2addr p3, p1

    invoke-virtual {v0, p2, p3}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOOo0(II)V

    return-void
.end method

.method public OooO0oO(Landroidx/recyclerview/widget/OooOOo;II)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/OooOOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOOO0(Landroidx/recyclerview/widget/OooOOo;)I

    move-result p1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0o;

    add-int/2addr p2, p1

    invoke-virtual {v0, p2, p3}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOo0(II)V

    return-void
.end method

.method public OooO0oo(ILandroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;)Z"
        }
    .end annotation

    .line 1
    if-ltz p1, :cond_5

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-gt p1, v0, :cond_5

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO0oO;->OooOo()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOO0o()Z

    move-result v0

    const-string v1, "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS"

    invoke-static {v0, v1}, Lcom/ninja/engine/ih;->OooO0O0(ZLjava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOO0o()Z

    :goto_0
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/OooO0oO;->OooOOOO(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)Landroidx/recyclerview/widget/OooOOo;

    move-result-object v0

    if-eqz v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    new-instance v0, Landroidx/recyclerview/widget/OooOOo;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0O0:Landroidx/recyclerview/widget/OooOooo;

    iget-object v2, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0oo:Landroidx/recyclerview/widget/OooOoo0;

    invoke-interface {v2}, Landroidx/recyclerview/widget/OooOoo0;->OooO00o()Landroidx/recyclerview/widget/OooOoo0$OooO0Oo;

    move-result-object v2

    invoke-direct {v0, p2, p0, v1, v2}, Landroidx/recyclerview/widget/OooOOo;-><init>(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;Landroidx/recyclerview/widget/OooOOo$OooO0O0;Landroidx/recyclerview/widget/OooOooo;Landroidx/recyclerview/widget/OooOoo0$OooO0Oo;)V

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v1, p1, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0OO:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v1, :cond_2

    invoke-virtual {p2, v1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOo0o(Landroidx/recyclerview/widget/RecyclerView;)V

    goto :goto_1

    :cond_3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOOo;->OooO0O0()I

    move-result p1

    if-lez p1, :cond_4

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0o;

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/OooO0oO;->OooOOO0(Landroidx/recyclerview/widget/OooOOo;)I

    move-result p2

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooOOo;->OooO0O0()I

    move-result v0

    invoke-virtual {p1, p2, v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOo00(II)V

    :cond_4
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO0oO;->OooOO0()V

    const/4 p1, 0x1

    return p1

    :cond_5
    new-instance p2, Ljava/lang/IndexOutOfBoundsException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Index must be between 0 and "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ". Given:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final OooOO0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO0oO;->OooOO0o()Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    move-result-object v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0o;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOO0()Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    move-result-object v1

    if-eq v0, v1, :cond_0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0o;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/OooO0o;->Oooo0oO(Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;)V

    :cond_0
    return-void
.end method

.method public OooOO0O()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/OooOOo;

    iget-object v1, v1, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0Oo()Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public final OooOO0o()Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/OooOOo;

    iget-object v2, v1, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOO0()Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    move-result-object v2

    sget-object v3, Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;->OooOo0:Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    if-ne v2, v3, :cond_1

    return-object v3

    :cond_1
    sget-object v4, Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;->OooOo00:Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    if-ne v2, v4, :cond_0

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOOo;->OooO0O0()I

    move-result v1

    if-nez v1, :cond_0

    return-object v3

    :cond_2
    sget-object v0, Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    return-object v0
.end method

.method public final OooOOO(I)Landroidx/recyclerview/widget/OooO0oO$OooO00o;
    .locals 5
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o:Landroidx/recyclerview/widget/OooO0oO$OooO00o;

    iget-boolean v1, v0, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO0OO:Z

    if-eqz v1, :cond_0

    new-instance v0, Landroidx/recyclerview/widget/OooO0oO$OooO00o;

    invoke-direct {v0}, Landroidx/recyclerview/widget/OooO0oO$OooO00o;-><init>()V

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    iput-boolean v1, v0, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO0OO:Z

    :goto_0
    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move v2, p1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/recyclerview/widget/OooOOo;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooOOo;->OooO0O0()I

    move-result v4

    if-le v4, v2, :cond_1

    iput-object v3, v0, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iput v2, v0, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO0O0:I

    goto :goto_2

    :cond_1
    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooOOo;->OooO0O0()I

    move-result v3

    sub-int/2addr v2, v3

    goto :goto_1

    :cond_2
    :goto_2
    iget-object v1, v0, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    if-eqz v1, :cond_3

    return-object v0

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Cannot find wrapper for "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final OooOOO0(Landroidx/recyclerview/widget/OooOOo;)I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/OooOOo;

    if-eq v2, p1, :cond_0

    invoke-virtual {v2}, Landroidx/recyclerview/widget/OooOOo;->OooO0O0()I

    move-result v2

    add-int/2addr v1, v2

    goto :goto_0

    :cond_0
    return v1
.end method

.method public final OooOOOO(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)Landroidx/recyclerview/widget/OooOOo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;)",
            "Landroidx/recyclerview/widget/OooOOo;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOoO0(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)I

    move-result p1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/OooOOo;

    return-object p1
.end method

.method public OooOOOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ")",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0Oo:Ljava/util/IdentityHashMap;

    invoke-virtual {v0, p1}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/OooOOo;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object p1, p1, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    return-object p1
.end method

.method public OooOOo(I)J
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOOO(I)Landroidx/recyclerview/widget/OooO0oO$OooO00o;

    move-result-object p1

    iget-object v0, p1, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget v1, p1, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO0O0:I

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/OooOOo;->OooO0OO(I)J

    move-result-wide v0

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->Oooo0(Landroidx/recyclerview/widget/OooO0oO$OooO00o;)V

    return-wide v0
.end method

.method public OooOOo0()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/OooOOo;

    iget-object v2, v2, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public OooOOoo(I)I
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOOO(I)Landroidx/recyclerview/widget/OooO0oO$OooO00o;

    move-result-object p1

    iget-object v0, p1, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget v1, p1, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO0O0:I

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/OooOOo;->OooO0Oo(I)I

    move-result v0

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->Oooo0(Landroidx/recyclerview/widget/OooO0oO$OooO00o;)V

    return v0
.end method

.method public OooOo()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0oO:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    sget-object v1, Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;->OooOOoo:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOo0()I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/OooOOo;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/OooOOo;->OooO0O0()I

    move-result v2

    add-int/2addr v1, v2

    goto :goto_0

    :cond_0
    return v1
.end method

.method public OooOo00(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)I
    .locals 4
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
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0Oo:Ljava/util/IdentityHashMap;

    invoke-virtual {v0, p2}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/OooOOo;

    if-nez v0, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/OooO0oO;->OooOOO0(Landroidx/recyclerview/widget/OooOOo;)I

    move-result v1

    sub-int/2addr p3, v1

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    move-result v1

    if-ltz p3, :cond_1

    if-ge p3, v1, :cond_1

    iget-object v0, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0o(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)I

    move-result p1

    return p1

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Detected inconsistent adapter updates. The local position of the view holder maps to "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, " which is out of bounds for the adapter with size "

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:"

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, "adapter:"

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public OooOo0O(I)Landroid/util/Pair;
    .locals 3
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
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOOO(I)Landroidx/recyclerview/widget/OooO0oO$OooO00o;

    move-result-object p1

    new-instance v0, Landroid/util/Pair;

    iget-object v1, p1, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget-object v1, v1, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    iget v2, p1, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO0O0:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->Oooo0(Landroidx/recyclerview/widget/OooO0oO$OooO00o;)V

    return-object v0
.end method

.method public final OooOo0o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Landroidx/recyclerview/widget/OooOOo;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0Oo:Ljava/util/IdentityHashMap;

    invoke-virtual {v0, p1}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/OooOOo;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Cannot find wrapper for "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ", seems like it is not bound by this adapter: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final OooOoO(Landroidx/recyclerview/widget/RecyclerView;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0OO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final OooOoO0(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    iget-object v2, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/OooOOo;

    iget-object v2, v2, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    if-ne v2, p1, :cond_0

    return v1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, -0x1

    return p1
.end method

.method public OooOoOO(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOoO(Landroidx/recyclerview/widget/RecyclerView;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0OO:Ljava/util/List;

    new-instance v1, Ljava/lang/ref/WeakReference;

    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/OooOOo;

    iget-object v1, v1, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOo0o(Landroidx/recyclerview/widget/RecyclerView;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public OooOoo(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0O0:Landroidx/recyclerview/widget/OooOooo;

    invoke-interface {v0, p2}, Landroidx/recyclerview/widget/OooOooo;->OooO00o(I)Landroidx/recyclerview/widget/OooOOo;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/OooOOo;->OooO0o(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object p1

    return-object p1
.end method

.method public OooOoo0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V
    .locals 2

    .line 1
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/OooO0oO;->OooOOO(I)Landroidx/recyclerview/widget/OooO0oO$OooO00o;

    move-result-object p2

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0Oo:Ljava/util/IdentityHashMap;

    iget-object v1, p2, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    invoke-virtual {v0, p1, v1}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p2, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget v1, p2, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO0O0:I

    invoke-virtual {v0, p1, v1}, Landroidx/recyclerview/widget/OooOOo;->OooO0o0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V

    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/OooO0oO;->Oooo0(Landroidx/recyclerview/widget/OooO0oO$OooO00o;)V

    return-void
.end method

.method public OooOooO(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0OO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_2

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0OO:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0OO:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_1

    :cond_0
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, p1, :cond_1

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0OO:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_2

    :cond_1
    :goto_1
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_2
    :goto_2
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/OooOOo;

    iget-object v1, v1, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOoOO(Landroidx/recyclerview/widget/RecyclerView;)V

    goto :goto_3

    :cond_3
    return-void
.end method

.method public OooOooo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0Oo:Ljava/util/IdentityHashMap;

    invoke-virtual {v0, p1}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/OooOOo;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOoo0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z

    move-result v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0Oo:Ljava/util/IdentityHashMap;

    invoke-virtual {v1, p1}, Ljava/util/IdentityHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Cannot find wrapper for "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ", seems like it is not bound by this adapter: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final Oooo0(Landroidx/recyclerview/widget/OooO0oO$OooO00o;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-boolean v0, p1, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO0OO:Z

    const/4 v0, 0x0

    iput-object v0, p1, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    const/4 v0, -0x1

    iput v0, p1, Landroidx/recyclerview/widget/OooO0oO$OooO00o;->OooO0O0:I

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o:Landroidx/recyclerview/widget/OooO0oO$OooO00o;

    return-void
.end method

.method public Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOo0o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Landroidx/recyclerview/widget/OooOOo;

    move-result-object v0

    iget-object v0, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOoo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public Oooo00O(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOo0o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Landroidx/recyclerview/widget/OooOOo;

    move-result-object v0

    iget-object v0, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOooO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public Oooo00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0Oo:Ljava/util/IdentityHashMap;

    invoke-virtual {v0, p1}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/OooOOo;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOooo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0Oo:Ljava/util/IdentityHashMap;

    invoke-virtual {v0, p1}, Ljava/util/IdentityHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Cannot find wrapper for "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ", seems like it is not bound by this adapter: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public Oooo0O0(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooO0oO;->OooOoO0(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/OooOOo;

    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/OooO0oO;->OooOOO0(Landroidx/recyclerview/widget/OooOOo;)I

    move-result v2

    iget-object v3, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0o0:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0o;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOOo;->OooO0O0()I

    move-result v3

    invoke-virtual {v0, v2, v3}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOo0(II)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oO;->OooO0OO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v2, :cond_1

    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOoOO(Landroidx/recyclerview/widget/RecyclerView;)V

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, Landroidx/recyclerview/widget/OooOOo;->OooO00o()V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO0oO;->OooOO0()V

    const/4 p1, 0x1

    return p1
.end method
