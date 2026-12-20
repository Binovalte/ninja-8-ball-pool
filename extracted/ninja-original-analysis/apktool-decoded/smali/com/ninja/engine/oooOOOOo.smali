.class public final Lcom/ninja/engine/oooOOOOo;
.super Lcom/ninja/engine/oooOOOoo;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/oooOOOoo;",
        "Ljava/lang/Iterable<",
        "Lcom/ninja/engine/oooOOOoo;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/oooOOOoo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oooOOOoo;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/oooOOOoo;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public OooO()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/ninja/engine/oooOOOoo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOOoo;->OooO()F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public bridge synthetic OooO00o()Lcom/ninja/engine/oooOOOoo;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOOOo;->OooOooO()Lcom/ninja/engine/oooOOOOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public OooO0O0()Ljava/math/BigDecimal;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/ninja/engine/oooOOOoo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOOoo;->OooO0O0()Ljava/math/BigDecimal;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public OooO0OO()Ljava/math/BigInteger;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/ninja/engine/oooOOOoo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOOoo;->OooO0OO()Ljava/math/BigInteger;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public OooO0Oo()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/ninja/engine/oooOOOoo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOOoo;->OooO0Oo()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public OooO0o()B
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/ninja/engine/oooOOOoo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOOoo;->OooO0o()B

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public OooO0oO()C
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/ninja/engine/oooOOOoo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOOoo;->OooO0oO()C

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public OooO0oo()D
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/ninja/engine/oooOOOoo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOOoo;->OooO0oo()D

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    return-wide v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public OooOO0()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/ninja/engine/oooOOOoo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOOoo;->OooOO0()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public OooOOOO()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/ninja/engine/oooOOOoo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOOoo;->OooOOOO()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    return-wide v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public OooOOOo()Ljava/lang/Number;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/ninja/engine/oooOOOoo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOOoo;->OooOOOo()Ljava/lang/Number;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public OooOOo()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/ninja/engine/oooOOOoo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOOoo;->OooOOo()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public OooOOo0()S
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/ninja/engine/oooOOOoo;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOOoo;->OooOOo0()S

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public OooOo(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/oooOOo0o;->OooOOoo:Lcom/ninja/engine/oooOOo0o;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v1, Lcom/ninja/engine/oooOOoOo;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Lcom/ninja/engine/oooOOoOo;-><init>(Ljava/lang/Boolean;)V

    .line 11
    .line 12
    .line 13
    move-object p1, v1

    .line 14
    :goto_0
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooOo0o(Lcom/ninja/engine/oooOOOoo;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/ninja/engine/oooOOo0o;->OooOOoo:Lcom/ninja/engine/oooOOo0o;

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooOoO(Ljava/lang/Number;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/oooOOo0o;->OooOOoo:Lcom/ninja/engine/oooOOo0o;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v1, Lcom/ninja/engine/oooOOoOo;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Lcom/ninja/engine/oooOOoOo;-><init>(Ljava/lang/Number;)V

    .line 11
    .line 12
    .line 13
    move-object p1, v1

    .line 14
    :goto_0
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooOoO0(Ljava/lang/Character;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/oooOOo0o;->OooOOoo:Lcom/ninja/engine/oooOOo0o;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v1, Lcom/ninja/engine/oooOOoOo;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Lcom/ninja/engine/oooOOoOo;-><init>(Ljava/lang/Character;)V

    .line 11
    .line 12
    .line 13
    move-object p1, v1

    .line 14
    :goto_0
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooOoOO(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/oooOOo0o;->OooOOoo:Lcom/ninja/engine/oooOOo0o;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v1, Lcom/ninja/engine/oooOOoOo;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Lcom/ninja/engine/oooOOoOo;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    move-object p1, v1

    .line 14
    :goto_0
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooOoo(Lcom/ninja/engine/oooOOOoo;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooOoo0(Lcom/ninja/engine/oooOOOOo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOooO()Lcom/ninja/engine/oooOOOOo;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    new-instance v0, Lcom/ninja/engine/oooOOOOo;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {v0, v1}, Lcom/ninja/engine/oooOOOOo;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lcom/ninja/engine/oooOOOoo;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/ninja/engine/oooOOOoo;->OooO00o()Lcom/ninja/engine/oooOOOoo;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oooOOOOo;->OooOo0o(Lcom/ninja/engine/oooOOOoo;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object v0

    .line 47
    :cond_1
    new-instance v0, Lcom/ninja/engine/oooOOOOo;

    .line 48
    .line 49
    invoke-direct {v0}, Lcom/ninja/engine/oooOOOOo;-><init>()V

    .line 50
    .line 51
    .line 52
    return-object v0
.end method

.method public OooOooo(I)Lcom/ninja/engine/oooOOOoo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/oooOOOoo;

    .line 8
    .line 9
    return-object p1
.end method

.method public Oooo000(I)Lcom/ninja/engine/oooOOOoo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/oooOOOoo;

    .line 8
    .line 9
    return-object p1
.end method

.method public Oooo00O(Lcom/ninja/engine/oooOOOoo;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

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

.method public Oooo00o(ILcom/ninja/engine/oooOOOoo;)Lcom/ninja/engine/oooOOOoo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/oooOOOoo;

    .line 8
    .line 9
    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-eq p1, p0, :cond_1

    .line 2
    .line 3
    instance-of v0, p1, Lcom/ninja/engine/oooOOOOo;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lcom/ninja/engine/oooOOOOo;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {p1, v0}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 23
    :goto_1
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/ninja/engine/oooOOOoo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOOOo;->OooOOoo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
