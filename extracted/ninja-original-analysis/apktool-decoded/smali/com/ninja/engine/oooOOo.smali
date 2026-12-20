.class public final Lcom/ninja/engine/oooOOo;
.super Lcom/ninja/engine/oooOOOoo;
.source "SourceFile"


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/o0Oo00O;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0Oo00O<",
            "Ljava/lang/String;",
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

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/o0Oo00O;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/ninja/engine/o0Oo00O;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o()Lcom/ninja/engine/oooOOOoo;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOo;->OooOoo()Lcom/ninja/engine/oooOOo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public OooOo(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oooOOo;->OooOoo0(Ljava/lang/Object;)Lcom/ninja/engine/oooOOOoo;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oooOOo;->OooOo0o(Ljava/lang/String;Lcom/ninja/engine/oooOOOoo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOo0o(Ljava/lang/String;Lcom/ninja/engine/oooOOOoo;)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    sget-object p2, Lcom/ninja/engine/oooOOo0o;->OooOOoo:Lcom/ninja/engine/oooOOo0o;

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o0Oo00O;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooOoO(Ljava/lang/String;Ljava/lang/Number;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oooOOo;->OooOoo0(Ljava/lang/Object;)Lcom/ninja/engine/oooOOOoo;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oooOOo;->OooOo0o(Ljava/lang/String;Lcom/ninja/engine/oooOOOoo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOoO0(Ljava/lang/String;Ljava/lang/Character;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oooOOo;->OooOoo0(Ljava/lang/Object;)Lcom/ninja/engine/oooOOOoo;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oooOOo;->OooOo0o(Ljava/lang/String;Lcom/ninja/engine/oooOOOoo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOoOO(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oooOOo;->OooOoo0(Ljava/lang/Object;)Lcom/ninja/engine/oooOOOoo;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oooOOo;->OooOo0o(Ljava/lang/String;Lcom/ninja/engine/oooOOOoo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOoo()Lcom/ninja/engine/oooOOo;
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/oooOOo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oooOOo;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/ninja/engine/o0Oo00O;->entrySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/util/Map$Entry;

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/lang/String;

    .line 33
    .line 34
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Lcom/ninja/engine/oooOOOoo;

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/ninja/engine/oooOOOoo;->OooO00o()Lcom/ninja/engine/oooOOOoo;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v0, v3, v2}, Lcom/ninja/engine/oooOOo;->OooOo0o(Ljava/lang/String;Lcom/ninja/engine/oooOOOoo;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-object v0
.end method

.method public final OooOoo0(Ljava/lang/Object;)Lcom/ninja/engine/oooOOOoo;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/ninja/engine/oooOOo0o;->OooOOoo:Lcom/ninja/engine/oooOOo0o;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Lcom/ninja/engine/oooOOoOo;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lcom/ninja/engine/oooOOoOo;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    move-object p1, v0

    .line 12
    :goto_0
    return-object p1
.end method

.method public OooOooO()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/oooOOOoo;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo00O;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOooo(Ljava/lang/String;)Lcom/ninja/engine/oooOOOoo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo00O;->get(Ljava/lang/Object;)Ljava/lang/Object;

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

.method public Oooo0(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo00O;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public Oooo000(Ljava/lang/String;)Lcom/ninja/engine/oooOOOOo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo00O;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/oooOOOOo;

    .line 8
    .line 9
    return-object p1
.end method

.method public Oooo00O(Ljava/lang/String;)Lcom/ninja/engine/oooOOo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo00O;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/oooOOo;

    .line 8
    .line 9
    return-object p1
.end method

.method public Oooo00o(Ljava/lang/String;)Lcom/ninja/engine/oooOOoOo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo00O;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/oooOOoOo;

    .line 8
    .line 9
    return-object p1
.end method

.method public Oooo0O0()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo00O;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Oooo0OO(Ljava/lang/String;)Lcom/ninja/engine/oooOOOoo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo00O;->remove(Ljava/lang/Object;)Ljava/lang/Object;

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
    instance-of v0, p1, Lcom/ninja/engine/oooOOo;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lcom/ninja/engine/oooOOo;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOOo;->OooOOoo:Lcom/ninja/engine/o0Oo00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo00O;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
