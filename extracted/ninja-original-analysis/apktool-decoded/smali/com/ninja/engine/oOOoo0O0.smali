.class public final Lcom/ninja/engine/oOOoo0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOOO0OO0;


# instance fields
.field public final OooOOoo:Landroidx/lifecycle/LiveData;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/LiveData<",
            "*>;"
        }
    .end annotation
.end field

.field public OooOo0:Z

.field public final OooOo00:Lcom/ninja/engine/S5;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/S5<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/S5;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/LiveData;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/S5;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/LiveData<",
            "*>;",
            "Lcom/ninja/engine/S5<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mediator"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/ninja/engine/oOOoo0O0;->OooOOoo:Landroidx/lifecycle/LiveData;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/ninja/engine/oOOoo0O0;->OooOo00:Lcom/ninja/engine/S5;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic OooO00o(Lcom/ninja/engine/oOOoo0O0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOOoo0O0;->OooO0OO()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final OooO0O0(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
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
    new-instance v1, Lcom/ninja/engine/oOOoo0O0$OooO0O0;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, Lcom/ninja/engine/oOOoo0O0$OooO0O0;-><init>(Lcom/ninja/engine/oOOoo0O0;Lcom/ninja/engine/oOo00OOO;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1, p1}, Lcom/ninja/engine/o0OoO0Oo;->OooO0oo(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-ne p1, v0, :cond_0

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 27
    .line 28
    return-object p1
.end method

.method public final OooO0OO()V
    .locals 2
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOOoo0O0;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/oOOoo0O0;->OooOo00:Lcom/ninja/engine/S5;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/oOOoo0O0;->OooOOoo:Landroidx/lifecycle/LiveData;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/ninja/engine/S5;->OooOo00(Landroidx/lifecycle/LiveData;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lcom/ninja/engine/oOOoo0O0;->OooOo0:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public OooO0Oo()V
    .locals 7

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
    invoke-static {v0}, Lcom/ninja/engine/oO0o0O0O;->OooO00o(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0o0O0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v4, Lcom/ninja/engine/oOOoo0O0$OooO00o;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-direct {v4, p0, v0}, Lcom/ninja/engine/oOOoo0O0$OooO00o;-><init>(Lcom/ninja/engine/oOOoo0O0;Lcom/ninja/engine/oOo00OOO;)V

    .line 17
    .line 18
    .line 19
    const/4 v5, 0x3

    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/o0OoO0Oo;->OooO0o0(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/oooO;

    .line 24
    .line 25
    .line 26
    return-void
.end method
