.class public final Lcom/ninja/engine/If;
.super Lcom/ninja/engine/oO0Ooo;
.source "SourceFile"


# instance fields
.field public final OooOo0:Lcom/ninja/engine/oOO0oooo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oO0Ooo;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/oOO0oooo;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/ninja/engine/oOO0oooo;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/If;->OooOo0:Lcom/ninja/engine/oOO0oooo;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/If;->OooOo0:Lcom/ninja/engine/oOO0oooo;

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oOO0oooo;->OooO0OO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public o0000Oo(Lcom/ninja/engine/oO0OoO;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0o0()Lcom/ninja/engine/n0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/n0;->o0000o0O()Lcom/ninja/engine/n0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO0Ooo;->o0000Oo(Lcom/ninja/engine/oO0OoO;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 v0, 0x1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    return v0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/If;->OooOo0:Lcom/ninja/engine/oOO0oooo;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/ninja/engine/oOO0oooo;->OooO0O0()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    xor-int/2addr p1, v0

    .line 29
    return p1
.end method
