.class public final Lcom/ninja/engine/oO0o000O;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:J = 0x1388L


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/S5;Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
    .param p0    # Lcom/ninja/engine/S5;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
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
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/S5<",
            "TT;>;",
            "Landroidx/lifecycle/LiveData<",
            "TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oOOoo0O0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0o0()Lcom/ninja/engine/n0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/n0;->o0000o0O()Lcom/ninja/engine/n0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/ninja/engine/oO0o000O$OooO00o;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, p1, v2}, Lcom/ninja/engine/oO0o000O$OooO00o;-><init>(Lcom/ninja/engine/S5;Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oOo00OOO;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1, p2}, Lcom/ninja/engine/o0OoO0Oo;->OooO0oo(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static final OooO0O0(Lcom/ninja/engine/oO0OoO;JLcom/ninja/engine/oo0OO0oo;)Landroidx/lifecycle/LiveData;
    .locals 1
    .param p0    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO0oo;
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
            ">;)",
            "Landroidx/lifecycle/LiveData<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroidx/lifecycle/OooO0Oo;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Landroidx/lifecycle/OooO0Oo;-><init>(Lcom/ninja/engine/oO0OoO;JLcom/ninja/engine/oo0OO0oo;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static final OooO0OO(Lcom/ninja/engine/oO0OoO;Ljava/time/Duration;Lcom/ninja/engine/oo0OO0oo;)Landroidx/lifecycle/LiveData;
    .locals 3
    .param p0    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/time/Duration;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x1a
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oO0OoO;",
            "Ljava/time/Duration;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/o0ooo0O0<",
            "TT;>;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Landroidx/lifecycle/LiveData<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "timeout"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "block"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Landroidx/lifecycle/OooO0Oo;

    .line 17
    .line 18
    sget-object v1, Lcom/ninja/engine/o00OO0o0;->OooO00o:Lcom/ninja/engine/o00OO0o0;

    .line 19
    .line 20
    invoke-virtual {v1, p1}, Lcom/ninja/engine/o00OO0o0;->OooO00o(Ljava/time/Duration;)J

    .line 21
    .line 22
    .line 23
    move-result-wide v1

    .line 24
    invoke-direct {v0, p0, v1, v2, p2}, Landroidx/lifecycle/OooO0Oo;-><init>(Lcom/ninja/engine/oO0OoO;JLcom/ninja/engine/oo0OO0oo;)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/oO0OoO;JLcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Landroidx/lifecycle/LiveData;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    const-wide/16 p1, 0x1388

    .line 12
    .line 13
    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/oO0o000O;->OooO0O0(Lcom/ninja/engine/oO0OoO;JLcom/ninja/engine/oo0OO0oo;)Landroidx/lifecycle/LiveData;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/oO0OoO;Ljava/time/Duration;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Landroidx/lifecycle/LiveData;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    .line 6
    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/oO0o000O;->OooO0OO(Lcom/ninja/engine/oO0OoO;Ljava/time/Duration;Lcom/ninja/engine/oo0OO0oo;)Landroidx/lifecycle/LiveData;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
