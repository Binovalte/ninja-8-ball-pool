.class public Lcom/ninja/engine/S5;
.super Lcom/ninja/engine/c8;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/S5$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/c8<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public OooOOO0:Lcom/ninja/engine/bo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/bo<",
            "Landroidx/lifecycle/LiveData<",
            "*>;",
            "Lcom/ninja/engine/S5$OooO00o<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/c8;-><init>()V

    new-instance v0, Lcom/ninja/engine/bo;

    invoke-direct {v0}, Lcom/ninja/engine/bo;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/S5;->OooOOO0:Lcom/ninja/engine/bo;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/c8;-><init>(Ljava/lang/Object;)V

    new-instance p1, Lcom/ninja/engine/bo;

    invoke-direct {p1}, Lcom/ninja/engine/bo;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/S5;->OooOOO0:Lcom/ninja/engine/bo;

    return-void
.end method


# virtual methods
.method public OooOOO()V
    .locals 2
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/S5;->OooOOO0:Lcom/ninja/engine/bo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/bo;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/util/Map$Entry;

    .line 18
    .line 19
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/ninja/engine/S5$OooO00o;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/ninja/engine/S5$OooO00o;->OooO0OO()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method

.method public OooOOO0()V
    .locals 2
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/S5;->OooOOO0:Lcom/ninja/engine/bo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/bo;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/util/Map$Entry;

    .line 18
    .line 19
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/ninja/engine/S5$OooO00o;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/ninja/engine/S5$OooO00o;->OooO00o()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method

.method public OooOOoo(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V
    .locals 2
    .param p1    # Landroidx/lifecycle/LiveData;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/xb;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<S:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/LiveData<",
            "TS;>;",
            "Lcom/ninja/engine/xb<",
            "-TS;>;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    new-instance v0, Lcom/ninja/engine/S5$OooO00o;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/S5$OooO00o;-><init>(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/S5;->OooOOO0:Lcom/ninja/engine/bo;

    .line 9
    .line 10
    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/bo;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/ninja/engine/S5$OooO00o;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object v1, p1, Lcom/ninja/engine/S5$OooO00o;->OooO0O0:Lcom/ninja/engine/xb;

    .line 19
    .line 20
    if-ne v1, p2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 24
    .line 25
    const-string p2, "This source was already added with the different observer"

    .line 26
    .line 27
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 32
    .line 33
    return-void

    .line 34
    :cond_2
    invoke-virtual {p0}, Landroidx/lifecycle/LiveData;->OooO0oo()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_3

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/ninja/engine/S5$OooO00o;->OooO00o()V

    .line 41
    .line 42
    .line 43
    :cond_3
    return-void

    .line 44
    :cond_4
    new-instance p1, Ljava/lang/NullPointerException;

    .line 45
    .line 46
    const-string p2, "source cannot be null"

    .line 47
    .line 48
    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p1
.end method

.method public OooOo00(Landroidx/lifecycle/LiveData;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/LiveData;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<S:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/LiveData<",
            "TS;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/S5;->OooOOO0:Lcom/ninja/engine/bo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/bo;->OooO0oo(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/S5$OooO00o;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/S5$OooO00o;->OooO0OO()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
