.class public final Lcom/ninja/engine/o000o0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Wp;
    .locals 1
    .param p0    # Lcom/ninja/engine/oO0o0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oO0o0OO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/yb;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oO0o0O0;",
            "Lcom/ninja/engine/oO0OoO;",
            "I",
            "Lcom/ninja/engine/oO0o0OO0;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/o000o0O<",
            "TE;>;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/Wp<",
            "TE;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oO0Ooo0;->OooO0o0(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    const/4 v0, 0x6

    .line 7
    invoke-static {p2, p1, p1, v0, p1}, Lcom/ninja/engine/o0oOo00;->OooO0Oo(ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Lcom/ninja/engine/o0o0OoO;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p3}, Lcom/ninja/engine/oO0o0OO0;->OooO0o()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    new-instance p2, Lcom/ninja/engine/O00O0O00;

    .line 18
    .line 19
    invoke-direct {p2, p0, p1, p5}, Lcom/ninja/engine/O00O0O00;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/o0o0OoO;Lcom/ninja/engine/oo0OO0oo;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p2, Lcom/ninja/engine/oooo00o;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    invoke-direct {p2, p0, p1, v0}, Lcom/ninja/engine/oooo00o;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/o0o0OoO;Z)V

    .line 27
    .line 28
    .line 29
    :goto_0
    if-eqz p4, :cond_1

    .line 30
    .line 31
    invoke-virtual {p2, p4}, Lcom/ninja/engine/oooOOO0O;->OoooOo0(Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/oOOO0OO0;

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p2, p3, p2, p5}, Lcom/ninja/engine/OooOo0o;->o000Oo0O(Lcom/ninja/engine/oO0o0OO0;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V

    .line 35
    .line 36
    .line 37
    return-object p2
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Wp;
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    .line 6
    .line 7
    :cond_0
    move-object v1, p1

    .line 8
    and-int/lit8 p1, p6, 0x2

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move v2, p2

    .line 16
    :goto_0
    and-int/lit8 p1, p6, 0x4

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    sget-object p3, Lcom/ninja/engine/oO0o0OO0;->OooOOoo:Lcom/ninja/engine/oO0o0OO0;

    .line 21
    .line 22
    :cond_2
    move-object v3, p3

    .line 23
    and-int/lit8 p1, p6, 0x8

    .line 24
    .line 25
    if-eqz p1, :cond_3

    .line 26
    .line 27
    const/4 p4, 0x0

    .line 28
    :cond_3
    move-object v4, p4

    .line 29
    move-object v0, p0

    .line 30
    move-object v5, p5

    .line 31
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/o000o0O0;->OooO00o(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Wp;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method
