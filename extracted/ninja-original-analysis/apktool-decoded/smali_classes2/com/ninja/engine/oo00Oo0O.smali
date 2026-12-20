.class public final synthetic Lcom/ninja/engine/oo00Oo0O;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .param p0    # Lcom/ninja/engine/oo000oO;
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
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oo00Oo0O$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/ninja/engine/oo00Oo0O$OooO00o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/oo00Oo0O$OooO00o;->OooOo:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/ninja/engine/oo00Oo0O$OooO00o;->OooOo:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/oo00Oo0O$OooO00o;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/ninja/engine/oo00Oo0O$OooO00o;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/ninja/engine/oo00Oo0O$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/oo00Oo0O$OooO00o;->OooOo:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, Lcom/ninja/engine/oo00Oo0O$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/ninja/engine/gl$OooO0o;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance p1, Lcom/ninja/engine/gl$OooO0o;

    .line 58
    .line 59
    invoke-direct {p1}, Lcom/ninja/engine/gl$OooO0o;-><init>()V

    .line 60
    .line 61
    .line 62
    new-instance v2, Lcom/ninja/engine/oo00Oo0O$OooO0O0;

    .line 63
    .line 64
    invoke-direct {v2, p1}, Lcom/ninja/engine/oo00Oo0O$OooO0O0;-><init>(Lcom/ninja/engine/gl$OooO0o;)V

    .line 65
    .line 66
    .line 67
    iput-object p1, v0, Lcom/ninja/engine/oo00Oo0O$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 68
    .line 69
    iput v3, v0, Lcom/ninja/engine/oo00Oo0O$OooO00o;->OooOo:I

    .line 70
    .line 71
    invoke-interface {p0, v2, v0}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-ne p0, v1, :cond_3

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_3
    move-object p0, p1

    .line 79
    :goto_1
    iget p0, p0, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    .line 80
    .line 81
    invoke-static {p0}, Lcom/ninja/engine/o0oOo000;->OooO0o(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0
.end method

.method public static final OooO0O0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TT;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oo00Oo0O$OooO0OO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/oo00Oo0O$OooO0OO;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/oo00Oo0O$OooO0OO;->OooOo:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/ninja/engine/oo00Oo0O$OooO0OO;->OooOo:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/oo00Oo0O$OooO0OO;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lcom/ninja/engine/oo00Oo0O$OooO0OO;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/oo00Oo0O$OooO0OO;->OooOo0o:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/oo00Oo0O$OooO0OO;->OooOo:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, Lcom/ninja/engine/oo00Oo0O$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/ninja/engine/gl$OooO0o;

    .line 41
    .line 42
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance p2, Lcom/ninja/engine/gl$OooO0o;

    .line 58
    .line 59
    invoke-direct {p2}, Lcom/ninja/engine/gl$OooO0o;-><init>()V

    .line 60
    .line 61
    .line 62
    new-instance v2, Lcom/ninja/engine/oo00Oo0O$OooO0Oo;

    .line 63
    .line 64
    invoke-direct {v2, p1, p2}, Lcom/ninja/engine/oo00Oo0O$OooO0Oo;-><init>(Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/gl$OooO0o;)V

    .line 65
    .line 66
    .line 67
    iput-object p2, v0, Lcom/ninja/engine/oo00Oo0O$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 68
    .line 69
    iput v3, v0, Lcom/ninja/engine/oo00Oo0O$OooO0OO;->OooOo:I

    .line 70
    .line 71
    invoke-interface {p0, v2, v0}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-ne p0, v1, :cond_3

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_3
    move-object p0, p2

    .line 79
    :goto_1
    iget p0, p0, Lcom/ninja/engine/gl$OooO0o;->OooOOoo:I

    .line 80
    .line 81
    invoke-static {p0}, Lcom/ninja/engine/o0oOo000;->OooO0o(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0
.end method
