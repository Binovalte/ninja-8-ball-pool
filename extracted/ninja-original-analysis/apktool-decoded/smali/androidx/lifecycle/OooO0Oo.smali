.class public final Landroidx/lifecycle/OooO0Oo;
.super Lcom/ninja/engine/S5;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/S5<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public OooOOO:Lcom/ninja/engine/o0OOoo0O;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OOoo0O<",
            "TT;>;"
        }
    .end annotation
.end field

.field public OooOOOO:Lcom/ninja/engine/oOOoo0O0;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;JLcom/ninja/engine/oo0OO0oo;)V
    .locals 7
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "J",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/o0ooo0O0<",
            "TT;>;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "block"

    invoke-static {p4, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/ninja/engine/S5;-><init>()V

    sget-object v0, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    invoke-interface {p1, v0}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oooO;

    invoke-static {v0}, Lcom/ninja/engine/Lw;->OooO00o(Lcom/ninja/engine/oooO;)Lcom/ninja/engine/oO00OO;

    move-result-object v0

    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0o0()Lcom/ninja/engine/n0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ninja/engine/n0;->o0000o0O()Lcom/ninja/engine/n0;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/ninja/engine/OooOo;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    move-result-object p1

    invoke-interface {p1, v0}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/oO0o0O0O;->OooO00o(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0o0O0;

    move-result-object v5

    new-instance p1, Lcom/ninja/engine/o0OOoo0O;

    new-instance v6, Landroidx/lifecycle/OooO0Oo$OooO00o;

    invoke-direct {v6, p0}, Landroidx/lifecycle/OooO0Oo$OooO00o;-><init>(Landroidx/lifecycle/OooO0Oo;)V

    move-object v0, p1

    move-object v1, p0

    move-object v2, p4

    move-wide v3, p2

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/o0OOoo0O;-><init>(Landroidx/lifecycle/OooO0Oo;Lcom/ninja/engine/oo0OO0oo;JLcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oo0OO00o;)V

    iput-object p1, p0, Landroidx/lifecycle/OooO0Oo;->OooOOO:Lcom/ninja/engine/o0OOoo0O;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oO0OoO;JLcom/ninja/engine/oo0OO0oo;ILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    .line 2
    sget-object p1, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    :cond_0
    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_1

    const-wide/16 p2, 0x1388

    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/lifecycle/OooO0Oo;-><init>(Lcom/ninja/engine/oO0OoO;JLcom/ninja/engine/oo0OO0oo;)V

    return-void
.end method

.method public static final synthetic OooOo0(Landroidx/lifecycle/OooO0Oo;Lcom/ninja/engine/o0OOoo0O;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/lifecycle/OooO0Oo;->OooOOO:Lcom/ninja/engine/o0OOoo0O;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public OooOOO()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/S5;->OooOOO()V

    iget-object v0, p0, Landroidx/lifecycle/OooO0Oo;->OooOOO:Lcom/ninja/engine/o0OOoo0O;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ninja/engine/o0OOoo0O;->OooO0oO()V

    :cond_0
    return-void
.end method

.method public OooOOO0()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/S5;->OooOOO0()V

    iget-object v0, p0, Landroidx/lifecycle/OooO0Oo;->OooOOO:Lcom/ninja/engine/o0OOoo0O;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ninja/engine/o0OOoo0O;->OooO0oo()V

    :cond_0
    return-void
.end method

.method public final OooOo0O(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .param p1    # Lcom/ninja/engine/oOo00OOO;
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
    instance-of v0, p1, Landroidx/lifecycle/OooO0Oo$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/lifecycle/OooO0Oo$OooO0O0;

    .line 7
    .line 8
    iget v1, v0, Landroidx/lifecycle/OooO0Oo$OooO0O0;->OooOoO0:I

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
    iput v1, v0, Landroidx/lifecycle/OooO0Oo$OooO0O0;->OooOoO0:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/lifecycle/OooO0Oo$OooO0O0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/lifecycle/OooO0Oo$OooO0O0;-><init>(Landroidx/lifecycle/OooO0Oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/lifecycle/OooO0Oo$OooO0O0;->OooOo0o:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Landroidx/lifecycle/OooO0Oo$OooO0O0;->OooOoO0:I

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
    iget-object v0, v0, Landroidx/lifecycle/OooO0Oo$OooO0O0;->OooOo0O:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Landroidx/lifecycle/OooO0Oo;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :cond_2
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Landroidx/lifecycle/OooO0Oo;->OooOOOO:Lcom/ninja/engine/oOOoo0O0;

    .line 58
    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    iput-object p0, v0, Landroidx/lifecycle/OooO0Oo$OooO0O0;->OooOo0O:Ljava/lang/Object;

    .line 62
    .line 63
    iput v3, v0, Landroidx/lifecycle/OooO0Oo$OooO0O0;->OooOoO0:I

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOOoo0O0;->OooO0O0(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v1, :cond_3

    .line 70
    .line 71
    return-object v1

    .line 72
    :cond_3
    move-object v0, p0

    .line 73
    :goto_1
    const/4 p1, 0x0

    .line 74
    iput-object p1, v0, Landroidx/lifecycle/OooO0Oo;->OooOOOO:Lcom/ninja/engine/oOOoo0O0;

    .line 75
    .line 76
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 77
    .line 78
    return-object p1
.end method

.method public final OooOo0o(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 5
    .param p1    # Landroidx/lifecycle/LiveData;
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
            "(",
            "Landroidx/lifecycle/LiveData<",
            "TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oOOO0OO0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Landroidx/lifecycle/OooO0Oo$OooO0OO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;

    .line 7
    .line 8
    iget v1, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOoO:I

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
    iput v1, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOoO:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/lifecycle/OooO0Oo$OooO0OO;-><init>(Landroidx/lifecycle/OooO0Oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOo:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOoO:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    iget-object p1, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Landroidx/lifecycle/OooO0Oo;

    .line 44
    .line 45
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :cond_2
    iget-object p1, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOo0o:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p1, Landroidx/lifecycle/LiveData;

    .line 60
    .line 61
    iget-object v2, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v2, Landroidx/lifecycle/OooO0Oo;

    .line 64
    .line 65
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    move-object p2, p1

    .line 69
    move-object p1, v2

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iput-object p0, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 75
    .line 76
    iput-object p1, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOo0o:Ljava/lang/Object;

    .line 77
    .line 78
    iput v4, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOoO:I

    .line 79
    .line 80
    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooO0Oo;->OooOo0O(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    if-ne p2, v1, :cond_4

    .line 85
    .line 86
    return-object v1

    .line 87
    :cond_4
    move-object p2, p1

    .line 88
    move-object p1, p0

    .line 89
    :goto_1
    iput-object p1, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 90
    .line 91
    const/4 v2, 0x0

    .line 92
    iput-object v2, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOo0o:Ljava/lang/Object;

    .line 93
    .line 94
    iput v3, v0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOoO:I

    .line 95
    .line 96
    invoke-static {p1, p2, v0}, Lcom/ninja/engine/oO0o000O;->OooO00o(Lcom/ninja/engine/S5;Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    if-ne p2, v1, :cond_5

    .line 101
    .line 102
    return-object v1

    .line 103
    :cond_5
    :goto_2
    check-cast p2, Lcom/ninja/engine/oOOoo0O0;

    .line 104
    .line 105
    iput-object p2, p1, Landroidx/lifecycle/OooO0Oo;->OooOOOO:Lcom/ninja/engine/oOOoo0O0;

    .line 106
    .line 107
    return-object p2
.end method
