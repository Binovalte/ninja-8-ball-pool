.class public final Lcom/ninja/engine/JA;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/oooOooO0;
    name = "Transformations"
.end annotation


# direct methods
.method public static final OooO00o(Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;
    .locals 3
    .param p0    # Landroidx/lifecycle/LiveData;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "distinctUntilChanged"
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<X:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/LiveData<",
            "TX;>;)",
            "Landroidx/lifecycle/LiveData<",
            "TX;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/S5;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/ninja/engine/S5;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/ninja/engine/gl$OooO00o;

    .line 12
    .line 13
    invoke-direct {v1}, Lcom/ninja/engine/gl$OooO00o;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    iput-boolean v2, v1, Lcom/ninja/engine/gl$OooO00o;->OooOOoo:Z

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/lifecycle/LiveData;->OooOO0()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/lifecycle/LiveData;->OooO0o()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0, v2}, Lcom/ninja/engine/c8;->OooOOo(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    iput-boolean v2, v1, Lcom/ninja/engine/gl$OooO00o;->OooOOoo:Z

    .line 34
    .line 35
    :cond_0
    new-instance v2, Lcom/ninja/engine/JA$OooO00o;

    .line 36
    .line 37
    invoke-direct {v2, v0, v1}, Lcom/ninja/engine/JA$OooO00o;-><init>(Lcom/ninja/engine/S5;Lcom/ninja/engine/gl$OooO00o;)V

    .line 38
    .line 39
    .line 40
    new-instance v1, Lcom/ninja/engine/JA$OooO0Oo;

    .line 41
    .line 42
    invoke-direct {v1, v2}, Lcom/ninja/engine/JA$OooO0Oo;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p0, v1}, Lcom/ninja/engine/S5;->OooOOoo(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V

    .line 46
    .line 47
    .line 48
    return-object v0
.end method

.method public static final OooO0O0(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oo0OO00;)Landroidx/lifecycle/LiveData;
    .locals 2
    .param p0    # Landroidx/lifecycle/LiveData;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "map"
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<X:",
            "Ljava/lang/Object;",
            "Y:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/LiveData<",
            "TX;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "TX;TY;>;)",
            "Landroidx/lifecycle/LiveData<",
            "TY;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "transform"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/S5;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/ninja/engine/S5;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lcom/ninja/engine/JA$OooO0O0;

    .line 17
    .line 18
    invoke-direct {v1, v0, p1}, Lcom/ninja/engine/JA$OooO0O0;-><init>(Lcom/ninja/engine/S5;Lcom/ninja/engine/oo0OO00;)V

    .line 19
    .line 20
    .line 21
    new-instance p1, Lcom/ninja/engine/JA$OooO0Oo;

    .line 22
    .line 23
    invoke-direct {p1, v1}, Lcom/ninja/engine/JA$OooO0Oo;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/S5;->OooOOoo(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public static final synthetic OooO0OO(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oo0OOo0;)Landroidx/lifecycle/LiveData;
    .locals 2
    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Use kotlin functions, instead of outdated arch core Functions"
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "map"
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mapFunction"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/S5;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/ninja/engine/S5;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lcom/ninja/engine/JA$OooO0OO;

    .line 17
    .line 18
    invoke-direct {v1, v0, p1}, Lcom/ninja/engine/JA$OooO0OO;-><init>(Lcom/ninja/engine/S5;Lcom/ninja/engine/oo0OOo0;)V

    .line 19
    .line 20
    .line 21
    new-instance p1, Lcom/ninja/engine/JA$OooO0Oo;

    .line 22
    .line 23
    invoke-direct {p1, v1}, Lcom/ninja/engine/JA$OooO0Oo;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/S5;->OooOOoo(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public static final OooO0Oo(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oo0OO00;)Landroidx/lifecycle/LiveData;
    .locals 2
    .param p0    # Landroidx/lifecycle/LiveData;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "switchMap"
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<X:",
            "Ljava/lang/Object;",
            "Y:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/LiveData<",
            "TX;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "TX;",
            "Landroidx/lifecycle/LiveData<",
            "TY;>;>;)",
            "Landroidx/lifecycle/LiveData<",
            "TY;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "transform"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/S5;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/ninja/engine/S5;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lcom/ninja/engine/JA$OooO0o0;

    .line 17
    .line 18
    invoke-direct {v1, p1, v0}, Lcom/ninja/engine/JA$OooO0o0;-><init>(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/S5;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0, v1}, Lcom/ninja/engine/S5;->OooOOoo(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public static final synthetic OooO0o0(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oo0OOo0;)Landroidx/lifecycle/LiveData;
    .locals 2
    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Use kotlin functions, instead of outdated arch core Functions"
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "switchMap"
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "switchMapFunction"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/S5;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/ninja/engine/S5;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lcom/ninja/engine/JA$OooO0o;

    .line 17
    .line 18
    invoke-direct {v1, p1, v0}, Lcom/ninja/engine/JA$OooO0o;-><init>(Lcom/ninja/engine/oo0OOo0;Lcom/ninja/engine/S5;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0, v1}, Lcom/ninja/engine/S5;->OooOOoo(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
