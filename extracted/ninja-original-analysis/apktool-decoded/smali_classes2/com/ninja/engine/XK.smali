.class public final Lcom/ninja/engine/XK;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .param p0    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/oooOO0oo;->OooOoO(Lcom/ninja/engine/oO0OoO;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/ooooOo;->OooO0o0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    instance-of v2, v1, Lcom/ninja/engine/oOO;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    check-cast v1, Lcom/ninja/engine/oOO;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :goto_0
    if-nez v1, :cond_1

    .line 21
    .line 22
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    iget-object v2, v1, Lcom/ninja/engine/oOO;->OooOo0O:Lcom/ninja/engine/oO0Ooo;

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Lcom/ninja/engine/oO0Ooo;->o0000Oo(Lcom/ninja/engine/oO0OoO;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    sget-object v2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lcom/ninja/engine/oOO;->OooOOOO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    new-instance v2, Lcom/ninja/engine/WK;

    .line 40
    .line 41
    invoke-direct {v2}, Lcom/ninja/engine/WK;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-interface {v0, v2}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sget-object v3, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 49
    .line 50
    invoke-virtual {v1, v0, v3}, Lcom/ninja/engine/oOO;->OooOOOO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-boolean v0, v2, Lcom/ninja/engine/WK;->OooOo00:Z

    .line 54
    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    invoke-static {v1}, Lcom/ninja/engine/oOOO000;->OooO0oo(Lcom/ninja/engine/oOO;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    :cond_3
    :goto_1
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    goto :goto_2

    .line 68
    :cond_4
    move-object v0, v3

    .line 69
    :goto_2
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    if-ne v0, v1, :cond_5

    .line 74
    .line 75
    invoke-static {p0}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 76
    .line 77
    .line 78
    :cond_5
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-ne v0, p0, :cond_6

    .line 83
    .line 84
    return-object v0

    .line 85
    :cond_6
    sget-object p0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 86
    .line 87
    return-object p0
.end method
