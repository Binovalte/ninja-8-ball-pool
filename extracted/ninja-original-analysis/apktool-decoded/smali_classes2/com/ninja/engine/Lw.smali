.class public final Lcom/ninja/engine/Lw;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/oooO;)Lcom/ninja/engine/oO00OO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oooO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Kw;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/Kw;-><init>(Lcom/ninja/engine/oooO;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final synthetic OooO0O0(Lcom/ninja/engine/oooO;)Lcom/ninja/engine/oooO;
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "SupervisorJob"
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/Lw;->OooO00o(Lcom/ninja/engine/oooO;)Lcom/ninja/engine/oO00OO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/oooO;ILjava/lang/Object;)Lcom/ninja/engine/oO00OO;
    .locals 0

    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/Lw;->OooO00o(Lcom/ninja/engine/oooO;)Lcom/ninja/engine/oO00OO;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/oooO;ILjava/lang/Object;)Lcom/ninja/engine/oooO;
    .locals 0

    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/Lw;->OooO0O0(Lcom/ninja/engine/oooO;)Lcom/ninja/engine/oooO;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final OooO0o0(Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 2
    .param p0    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oO0o0O0;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Jw;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/Jw;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oOo00OOO;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v0, p0}, Lcom/ninja/engine/dE;->OooO0o(Lcom/ninja/engine/Oo;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-ne p0, v0, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-object p0
.end method
