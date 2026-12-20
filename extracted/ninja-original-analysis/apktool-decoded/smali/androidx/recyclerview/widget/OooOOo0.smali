.class public abstract Landroidx/recyclerview/widget/OooOOo0;
.super Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "VH:",
        "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
        ">",
        "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
        "TVH;>;"
    }
.end annotation


# instance fields
.field public final OooO0Oo:Landroidx/recyclerview/widget/OooO0Oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/recyclerview/widget/OooO0Oo<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0o0:Landroidx/recyclerview/widget/OooO0Oo$OooO0O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/recyclerview/widget/OooO0Oo$OooO0O0<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooO$OooO0o;)V
    .locals 4
    .param p1    # Landroidx/recyclerview/widget/OooO$OooO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/OooO$OooO0o<",
            "TT;>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;-><init>()V

    new-instance v0, Landroidx/recyclerview/widget/OooOOo0$OooO00o;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/OooOOo0$OooO00o;-><init>(Landroidx/recyclerview/widget/OooOOo0;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOo0;->OooO0o0:Landroidx/recyclerview/widget/OooO0Oo$OooO0O0;

    new-instance v1, Landroidx/recyclerview/widget/OooO0Oo;

    new-instance v2, Landroidx/recyclerview/widget/OooO0O0;

    invoke-direct {v2, p0}, Landroidx/recyclerview/widget/OooO0O0;-><init>(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    new-instance v3, Landroidx/recyclerview/widget/OooO0OO$OooO00o;

    invoke-direct {v3, p1}, Landroidx/recyclerview/widget/OooO0OO$OooO00o;-><init>(Landroidx/recyclerview/widget/OooO$OooO0o;)V

    invoke-virtual {v3}, Landroidx/recyclerview/widget/OooO0OO$OooO00o;->OooO00o()Landroidx/recyclerview/widget/OooO0OO;

    move-result-object p1

    invoke-direct {v1, v2, p1}, Landroidx/recyclerview/widget/OooO0Oo;-><init>(Lcom/ninja/engine/O0OOO;Landroidx/recyclerview/widget/OooO0OO;)V

    iput-object v1, p0, Landroidx/recyclerview/widget/OooOOo0;->OooO0Oo:Landroidx/recyclerview/widget/OooO0Oo;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/OooO0Oo;->OooO00o(Landroidx/recyclerview/widget/OooO0Oo$OooO0O0;)V

    return-void
.end method

.method public constructor <init>(Landroidx/recyclerview/widget/OooO0OO;)V
    .locals 3
    .param p1    # Landroidx/recyclerview/widget/OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/OooO0OO<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;-><init>()V

    new-instance v0, Landroidx/recyclerview/widget/OooOOo0$OooO00o;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/OooOOo0$OooO00o;-><init>(Landroidx/recyclerview/widget/OooOOo0;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOOo0;->OooO0o0:Landroidx/recyclerview/widget/OooO0Oo$OooO0O0;

    new-instance v1, Landroidx/recyclerview/widget/OooO0Oo;

    new-instance v2, Landroidx/recyclerview/widget/OooO0O0;

    invoke-direct {v2, p0}, Landroidx/recyclerview/widget/OooO0O0;-><init>(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    invoke-direct {v1, v2, p1}, Landroidx/recyclerview/widget/OooO0Oo;-><init>(Lcom/ninja/engine/O0OOO;Landroidx/recyclerview/widget/OooO0OO;)V

    iput-object v1, p0, Landroidx/recyclerview/widget/OooOOo0;->OooO0Oo:Landroidx/recyclerview/widget/OooO0Oo;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/OooO0Oo;->OooO00o(Landroidx/recyclerview/widget/OooO0Oo$OooO0O0;)V

    return-void
.end method


# virtual methods
.method public OooO0oO()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo0;->OooO0Oo:Landroidx/recyclerview/widget/OooO0Oo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooO0Oo;->OooO0O0()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public Oooo0O0()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo0;->OooO0Oo:Landroidx/recyclerview/widget/OooO0Oo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooO0Oo;->OooO0O0()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public Oooo0OO(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo0;->OooO0Oo:Landroidx/recyclerview/widget/OooO0Oo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooO0Oo;->OooO0O0()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public Oooo0o(Ljava/util/List;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo0;->OooO0Oo:Landroidx/recyclerview/widget/OooO0Oo;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooO0Oo;->OooO0o(Ljava/util/List;)V

    return-void
.end method

.method public Oooo0o0(Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .param p1    # Ljava/util/List;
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
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public Oooo0oO(Ljava/util/List;Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;",
            "Ljava/lang/Runnable;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo0;->OooO0Oo:Landroidx/recyclerview/widget/OooO0Oo;

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/OooO0Oo;->OooO0oO(Ljava/util/List;Ljava/lang/Runnable;)V

    return-void
.end method
