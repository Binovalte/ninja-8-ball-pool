.class public final Lcom/ninja/engine/F8;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0O0:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0OO:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0Oo:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0o:Lcom/ninja/engine/oOOooOOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0o0:Lcom/ninja/engine/oOOooOOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/dx;

    .line 2
    .line 3
    const-string v1, "LOCK_FAIL"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/ninja/engine/F8;->OooO00o:Lcom/ninja/engine/dx;

    .line 9
    .line 10
    new-instance v0, Lcom/ninja/engine/dx;

    .line 11
    .line 12
    const-string v1, "UNLOCK_FAIL"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/ninja/engine/F8;->OooO0O0:Lcom/ninja/engine/dx;

    .line 18
    .line 19
    new-instance v0, Lcom/ninja/engine/dx;

    .line 20
    .line 21
    const-string v1, "LOCKED"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/ninja/engine/F8;->OooO0OO:Lcom/ninja/engine/dx;

    .line 27
    .line 28
    new-instance v1, Lcom/ninja/engine/dx;

    .line 29
    .line 30
    const-string v2, "UNLOCKED"

    .line 31
    .line 32
    invoke-direct {v1, v2}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v1, Lcom/ninja/engine/F8;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 36
    .line 37
    new-instance v2, Lcom/ninja/engine/oOOooOOO;

    .line 38
    .line 39
    invoke-direct {v2, v0}, Lcom/ninja/engine/oOOooOOO;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    sput-object v2, Lcom/ninja/engine/F8;->OooO0o0:Lcom/ninja/engine/oOOooOOO;

    .line 43
    .line 44
    new-instance v0, Lcom/ninja/engine/oOOooOOO;

    .line 45
    .line 46
    invoke-direct {v0, v1}, Lcom/ninja/engine/oOOooOOO;-><init>(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/ninja/engine/F8;->OooO0o:Lcom/ninja/engine/oOOooOOO;

    .line 50
    .line 51
    return-void
.end method

.method public static synthetic OooO()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final OooO00o(Z)Lcom/ninja/engine/D8;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/E8;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/E8;-><init>(Z)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static synthetic OooO0O0(ZILjava/lang/Object;)Lcom/ninja/engine/D8;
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
    invoke-static {p0}, Lcom/ninja/engine/F8;->OooO00o(Z)Lcom/ninja/engine/D8;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final synthetic OooO0OO()Lcom/ninja/engine/oOOooOOO;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/F8;->OooO0o0:Lcom/ninja/engine/oOOooOOO;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0Oo()Lcom/ninja/engine/oOOooOOO;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/F8;->OooO0o:Lcom/ninja/engine/oOOooOOO;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0o()Lcom/ninja/engine/dx;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/F8;->OooO00o:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0o0()Lcom/ninja/engine/dx;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/F8;->OooO0OO:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0oO()Lcom/ninja/engine/dx;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/F8;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0oo()Lcom/ninja/engine/dx;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/F8;->OooO0O0:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic OooOO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooOO0O()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooOO0o()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooOOO()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooOOO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final OooOOOO(Lcom/ninja/engine/D8;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .param p0    # Lcom/ninja/engine/D8;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oOo00OOO;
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
            "Lcom/ninja/engine/D8;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00o<",
            "+TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/ninja/engine/F8$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/ninja/engine/F8$OooO00o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/F8$OooO00o;->OooOoO:I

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
    iput v1, v0, Lcom/ninja/engine/F8$OooO00o;->OooOoO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/F8$OooO00o;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lcom/ninja/engine/F8$OooO00o;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/ninja/engine/F8$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/F8$OooO00o;->OooOoO:I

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
    iget-object p0, v0, Lcom/ninja/engine/F8$OooO00o;->OooOo:Ljava/lang/Object;

    .line 39
    .line 40
    move-object p2, p0

    .line 41
    check-cast p2, Lcom/ninja/engine/oo0OO00o;

    .line 42
    .line 43
    iget-object p1, v0, Lcom/ninja/engine/F8$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 44
    .line 45
    iget-object p0, v0, Lcom/ninja/engine/F8$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Lcom/ninja/engine/D8;

    .line 48
    .line 49
    invoke-static {p3}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    invoke-static {p3}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iput-object p0, v0, Lcom/ninja/engine/F8$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 65
    .line 66
    iput-object p1, v0, Lcom/ninja/engine/F8$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 67
    .line 68
    iput-object p2, v0, Lcom/ninja/engine/F8$OooO00o;->OooOo:Ljava/lang/Object;

    .line 69
    .line 70
    iput v3, v0, Lcom/ninja/engine/F8$OooO00o;->OooOoO:I

    .line 71
    .line 72
    invoke-interface {p0, p1, v0}, Lcom/ninja/engine/D8;->OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    if-ne p3, v1, :cond_3

    .line 77
    .line 78
    return-object v1

    .line 79
    :cond_3
    :goto_1
    :try_start_0
    invoke-interface {p2}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    invoke-static {v3}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 84
    .line 85
    .line 86
    invoke-interface {p0, p1}, Lcom/ninja/engine/D8;->OooO0Oo(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v3}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 90
    .line 91
    .line 92
    return-object p2

    .line 93
    :catchall_0
    move-exception p2

    .line 94
    invoke-static {v3}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 95
    .line 96
    .line 97
    invoke-interface {p0, p1}, Lcom/ninja/engine/D8;->OooO0Oo(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v3}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 101
    .line 102
    .line 103
    throw p2
.end method

.method public static final OooOOOo(Lcom/ninja/engine/D8;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/D8;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00o<",
            "+TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 3
    .line 4
    .line 5
    invoke-interface {p0, p1, p3}, Lcom/ninja/engine/D8;->OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    const/4 p3, 0x1

    .line 9
    invoke-static {p3}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    invoke-interface {p2}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    invoke-static {p3}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p0, p1}, Lcom/ninja/engine/D8;->OooO0Oo(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p3}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 23
    .line 24
    .line 25
    return-object p2

    .line 26
    :catchall_0
    move-exception p2

    .line 27
    invoke-static {p3}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p0, p1}, Lcom/ninja/engine/D8;->OooO0Oo(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p3}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 34
    .line 35
    .line 36
    throw p2
.end method

.method public static synthetic OooOOo0(Lcom/ninja/engine/D8;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oOo00OOO;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p5, 0x1

    .line 2
    and-int/2addr p4, p5

    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    const/4 p4, 0x0

    .line 7
    invoke-static {p4}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0, p1, p3}, Lcom/ninja/engine/D8;->OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-static {p5}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    invoke-interface {p2}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    invoke-static {p5}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p0, p1}, Lcom/ninja/engine/D8;->OooO0Oo(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p5}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 27
    .line 28
    .line 29
    return-object p2

    .line 30
    :catchall_0
    move-exception p2

    .line 31
    invoke-static {p5}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p0, p1}, Lcom/ninja/engine/D8;->OooO0Oo(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-static {p5}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 38
    .line 39
    .line 40
    throw p2
.end method
