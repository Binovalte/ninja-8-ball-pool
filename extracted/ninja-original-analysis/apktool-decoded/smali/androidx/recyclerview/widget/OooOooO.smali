.class public Landroidx/recyclerview/widget/OooOooO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/OooOooO$OooO00o;,
        Landroidx/recyclerview/widget/OooOooO$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO0OO:Z = false


# instance fields
.field public final OooO00o:Lcom/ninja/engine/gt;
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/gt<",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            "Landroidx/recyclerview/widget/OooOooO$OooO00o;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/ooOOoO00;
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/ooOOoO00<",
            "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/gt;

    invoke-direct {v0}, Lcom/ninja/engine/gt;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    new-instance v0, Lcom/ninja/engine/ooOOoO00;

    invoke-direct {v0}, Lcom/ninja/engine/ooOOoO00;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO0O0:Lcom/ninja/engine/ooOOoO00;

    return-void
.end method


# virtual methods
.method public OooO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/OooOooO$OooO00o;

    if-eqz p1, :cond_0

    iget p1, p1, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    and-int/lit8 p1, p1, 0x4

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public OooO00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;

    if-nez v0, :cond_0

    invoke-static {}, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0O0()Landroidx/recyclerview/widget/OooOooO$OooO00o;

    move-result-object v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget p1, v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    or-int/lit8 p1, p1, 0x2

    iput p1, v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    iput-object p2, v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    return-void
.end method

.method public OooO0O0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;

    if-nez v0, :cond_0

    invoke-static {}, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0O0()Landroidx/recyclerview/widget/OooOooO$OooO00o;

    move-result-object v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget p1, v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    or-int/lit8 p1, p1, 0x1

    iput p1, v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    return-void
.end method

.method public OooO0OO(JLandroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO0O0:Lcom/ninja/engine/ooOOoO00;

    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/ooOOoO00;->OooOo00(JLjava/lang/Object;)V

    return-void
.end method

.method public OooO0Oo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;

    if-nez v0, :cond_0

    invoke-static {}, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0O0()Landroidx/recyclerview/widget/OooOooO$OooO00o;

    move-result-object v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iput-object p2, v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    iget p1, v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    or-int/lit8 p1, p1, 0x8

    iput p1, v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    return-void
.end method

.method public OooO0o()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v0}, Lcom/ninja/engine/gt;->clear()V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO0O0:Lcom/ninja/engine/ooOOoO00;

    invoke-virtual {v0}, Lcom/ninja/engine/ooOOoO00;->OooO0Oo()V

    return-void
.end method

.method public OooO0o0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;

    if-nez v0, :cond_0

    invoke-static {}, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0O0()Landroidx/recyclerview/widget/OooOooO$OooO00o;

    move-result-object v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iput-object p2, v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    iget p1, v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    or-int/lit8 p1, p1, 0x4

    iput p1, v0, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    return-void
.end method

.method public OooO0oO(J)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO0O0:Lcom/ninja/engine/ooOOoO00;

    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/ooOOoO00;->OooOO0(J)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    return-object p1
.end method

.method public OooO0oo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/OooOooO$OooO00o;

    if-eqz p1, :cond_0

    iget p1, p1, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    const/4 v0, 0x1

    and-int/2addr p1, v0

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOO0()V
    .locals 0

    .line 1
    invoke-static {}, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o()V

    return-void
.end method

.method public OooOO0O(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOooO;->OooOOOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method

.method public final OooOO0o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->OooO0oO(Ljava/lang/Object;)I

    move-result p1

    const/4 v0, 0x0

    if-gez p1, :cond_0

    return-object v0

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v1, p1}, Lcom/ninja/engine/gt;->OooOOO0(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/OooOooO$OooO00o;

    if-eqz v1, :cond_4

    iget v2, v1, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    and-int v3, v2, p2

    if-eqz v3, :cond_4

    not-int v0, p2

    and-int/2addr v0, v2

    iput v0, v1, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    const/4 v2, 0x4

    if-ne p2, v2, :cond_1

    iget-object p2, v1, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    goto :goto_0

    :cond_1
    const/16 v2, 0x8

    if-ne p2, v2, :cond_3

    iget-object p2, v1, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    :goto_0
    and-int/lit8 v0, v0, 0xc

    if-nez v0, :cond_2

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->OooOO0O(I)Ljava/lang/Object;

    invoke-static {v1}, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0OO(Landroidx/recyclerview/widget/OooOooO$OooO00o;)V

    :cond_2
    return-object p2

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Must provide flag PRE or POST"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    return-object v0
.end method

.method public OooOOO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x4

    invoke-virtual {p0, p1, v0}, Landroidx/recyclerview/widget/OooOooO;->OooOO0o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    move-result-object p1

    return-object p1
.end method

.method public OooOOO0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/16 v0, 0x8

    invoke-virtual {p0, p1, v0}, Landroidx/recyclerview/widget/OooOooO;->OooOO0o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    move-result-object p1

    return-object p1
.end method

.method public OooOOOO(Landroidx/recyclerview/widget/OooOooO$OooO0O0;)V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v0}, Lcom/ninja/engine/gt;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_7

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v1, v0}, Lcom/ninja/engine/gt;->OooO(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v2, v0}, Lcom/ninja/engine/gt;->OooOO0O(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/OooOooO$OooO00o;

    iget v3, v2, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    and-int/lit8 v4, v3, 0x3

    const/4 v5, 0x3

    if-ne v4, v5, :cond_0

    :goto_1
    invoke-interface {p1, v1}, Landroidx/recyclerview/widget/OooOooO$OooO0O0;->OooO00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    goto :goto_4

    :cond_0
    and-int/lit8 v4, v3, 0x1

    if-eqz v4, :cond_2

    iget-object v3, v2, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    iget-object v4, v2, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    :goto_2
    invoke-interface {p1, v1, v3, v4}, Landroidx/recyclerview/widget/OooOooO$OooO0O0;->OooO0OO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)V

    goto :goto_4

    :cond_2
    and-int/lit8 v4, v3, 0xe

    const/16 v5, 0xe

    if-ne v4, v5, :cond_3

    :goto_3
    iget-object v3, v2, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    iget-object v4, v2, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    invoke-interface {p1, v1, v3, v4}, Landroidx/recyclerview/widget/OooOooO$OooO0O0;->OooO0O0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)V

    goto :goto_4

    :cond_3
    and-int/lit8 v4, v3, 0xc

    const/16 v5, 0xc

    if-ne v4, v5, :cond_4

    iget-object v3, v2, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    iget-object v4, v2, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    invoke-interface {p1, v1, v3, v4}, Landroidx/recyclerview/widget/OooOooO$OooO0O0;->OooO0Oo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;)V

    goto :goto_4

    :cond_4
    and-int/lit8 v4, v3, 0x4

    if-eqz v4, :cond_5

    iget-object v3, v2, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/RecyclerView$OooOOO0$OooO0Oo;

    const/4 v4, 0x0

    goto :goto_2

    :cond_5
    and-int/lit8 v3, v3, 0x8

    if-eqz v3, :cond_6

    goto :goto_3

    :cond_6
    :goto_4
    invoke-static {v2}, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0OO(Landroidx/recyclerview/widget/OooOooO$OooO00o;)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_7
    return-void
.end method

.method public OooOOOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/OooOooO$OooO00o;

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget v0, p1, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    and-int/lit8 v0, v0, -0x2

    iput v0, p1, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO00o:I

    return-void
.end method

.method public OooOOo0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO0O0:Lcom/ninja/engine/ooOOoO00;

    invoke-virtual {v0}, Lcom/ninja/engine/ooOOoO00;->OooOooO()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_1

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOooO;->OooO0O0:Lcom/ninja/engine/ooOOoO00;

    invoke-virtual {v1, v0}, Lcom/ninja/engine/ooOOoO00;->OooOooo(I)Ljava/lang/Object;

    move-result-object v1

    if-ne p1, v1, :cond_0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOooO;->OooO0O0:Lcom/ninja/engine/ooOOoO00;

    invoke-virtual {v1, v0}, Lcom/ninja/engine/ooOOoO00;->OooOoO(I)V

    goto :goto_1

    :cond_0
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_1
    :goto_1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOooO;->OooO00o:Lcom/ninja/engine/gt;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/OooOooO$OooO00o;

    if-eqz p1, :cond_2

    invoke-static {p1}, Landroidx/recyclerview/widget/OooOooO$OooO00o;->OooO0OO(Landroidx/recyclerview/widget/OooOooO$OooO00o;)V

    :cond_2
    return-void
.end method
