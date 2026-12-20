.class public final Lcom/ninja/engine/o0oOo00;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final synthetic OooO00o(I)Lcom/ninja/engine/o0o0OoO;
    .locals 2
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Since 1.4.0, binary compatibility with earlier versions"
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x6

    .line 3
    invoke-static {p0, v0, v0, v1, v0}, Lcom/ninja/engine/o0oOo00;->OooO0Oo(ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Lcom/ninja/engine/o0o0OoO;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final OooO0O0(ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/o0o0OoO;
    .locals 2
    .param p1    # Lcom/ninja/engine/o0Oo0oOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(I",
            "Lcom/ninja/engine/o0Oo0oOo;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TE;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Lcom/ninja/engine/o0o0OoO<",
            "TE;>;"
        }
    .end annotation

    .line 1
    const/4 v0, -0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p0, v0, :cond_6

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p0, v0, :cond_4

    .line 7
    .line 8
    if-eqz p0, :cond_2

    .line 9
    .line 10
    const v0, 0x7fffffff

    .line 11
    .line 12
    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    if-ne p0, v1, :cond_0

    .line 16
    .line 17
    sget-object v0, Lcom/ninja/engine/o0Oo0oOo;->OooOo00:Lcom/ninja/engine/o0Oo0oOo;

    .line 18
    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    new-instance p0, Lcom/ninja/engine/oO00o0o;

    .line 22
    .line 23
    invoke-direct {p0, p2}, Lcom/ninja/engine/oO00o0o;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v0, Lcom/ninja/engine/o00ooO0o;

    .line 28
    .line 29
    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/o00ooO0o;-><init>(ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oo0OO00;)V

    .line 30
    .line 31
    .line 32
    move-object p0, v0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    new-instance p0, Lcom/ninja/engine/o0OO000O;

    .line 35
    .line 36
    invoke-direct {p0, p2}, Lcom/ninja/engine/o0OO000O;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    sget-object p0, Lcom/ninja/engine/o0Oo0oOo;->OooOOoo:Lcom/ninja/engine/o0Oo0oOo;

    .line 41
    .line 42
    if-ne p1, p0, :cond_3

    .line 43
    .line 44
    new-instance p0, Lcom/ninja/engine/Cl;

    .line 45
    .line 46
    invoke-direct {p0, p2}, Lcom/ninja/engine/Cl;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    new-instance p0, Lcom/ninja/engine/o00ooO0o;

    .line 51
    .line 52
    invoke-direct {p0, v1, p1, p2}, Lcom/ninja/engine/o00ooO0o;-><init>(ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oo0OO00;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_4
    sget-object p0, Lcom/ninja/engine/o0Oo0oOo;->OooOOoo:Lcom/ninja/engine/o0Oo0oOo;

    .line 57
    .line 58
    if-ne p1, p0, :cond_5

    .line 59
    .line 60
    new-instance p0, Lcom/ninja/engine/oO00o0o;

    .line 61
    .line 62
    invoke-direct {p0, p2}, Lcom/ninja/engine/oO00o0o;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 67
    .line 68
    const-string p1, "CONFLATED capacity cannot be used with non-default onBufferOverflow"

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0

    .line 78
    :cond_6
    new-instance p0, Lcom/ninja/engine/o00ooO0o;

    .line 79
    .line 80
    sget-object v0, Lcom/ninja/engine/o0Oo0oOo;->OooOOoo:Lcom/ninja/engine/o0Oo0oOo;

    .line 81
    .line 82
    if-ne p1, v0, :cond_7

    .line 83
    .line 84
    sget-object v0, Lcom/ninja/engine/o0o0OoO;->OooO0O0:Lcom/ninja/engine/o0o0OoO$OooO0O0;

    .line 85
    .line 86
    invoke-virtual {v0}, Lcom/ninja/engine/o0o0OoO$OooO0O0;->OooO00o()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    :cond_7
    invoke-direct {p0, v1, p1, p2}, Lcom/ninja/engine/o00ooO0o;-><init>(ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oo0OO00;)V

    .line 91
    .line 92
    .line 93
    :goto_0
    return-object p0
.end method

.method public static synthetic OooO0OO(IILjava/lang/Object;)Lcom/ninja/engine/o0o0OoO;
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
    invoke-static {p0}, Lcom/ninja/engine/o0oOo00;->OooO00o(I)Lcom/ninja/engine/o0o0OoO;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic OooO0Oo(ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Lcom/ninja/engine/o0o0OoO;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p3, 0x2

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    sget-object p1, Lcom/ninja/engine/o0Oo0oOo;->OooOOoo:Lcom/ninja/engine/o0Oo0oOo;

    .line 11
    .line 12
    :cond_1
    and-int/lit8 p3, p3, 0x4

    .line 13
    .line 14
    if-eqz p3, :cond_2

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    :cond_2
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0oOo00;->OooO0O0(ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/o0o0OoO;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static final OooO0o(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;
    .locals 1
    .param p0    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/o0oOo0$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0;->OooO0o(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-object p0
.end method

.method public static final OooO0o0(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;
    .locals 1
    .param p0    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/o0oOo0$OooO0OO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0;->OooO0o(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p1, p0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0
.end method

.method public static final OooO0oO(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;
    .locals 1
    .param p0    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/o0oOo0$OooO0OO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, Lcom/ninja/engine/o0oOo0;->OooO0o(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-object p0
.end method

.method public static final OooO0oo(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;
    .locals 1
    .param p0    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/o0oOo0$OooO0OO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object p0
.end method
