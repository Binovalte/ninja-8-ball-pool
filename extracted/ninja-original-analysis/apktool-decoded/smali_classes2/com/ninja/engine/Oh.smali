.class public final Lcom/ninja/engine/Oh;
.super Lcom/ninja/engine/o0o0OoOo;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Ph;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/o0o0OoOo<",
        "TE;>;",
        "Lcom/ninja/engine/Ph<",
        "TE;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/o0o0OoO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0o0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "Lcom/ninja/engine/o0o0OoO<",
            "TE;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/ninja/engine/o0o0OoOo;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/o0o0OoO;ZZ)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public OooO0o0()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/OooOo0o;->OooO0o0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic OooO0oo()Lcom/ninja/engine/Wp;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0OoOo;->OooO0oo()Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public o000OOoO(Ljava/lang/Throwable;Z)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0OoOo;->o000Oo0o()Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/ninja/engine/Wp;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/OooOo0o;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-static {p2, p1}, Lcom/ninja/engine/oO0o0000;->OooO0O0(Lcom/ninja/engine/oO0OoO;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public o000Oo(Lcom/ninja/engine/hE;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/hE;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0OoOo;->o000Oo0o()Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {p1, v0, v1, v0}, Lcom/ninja/engine/Wp$OooO00o;->OooO00o(Lcom/ninja/engine/Wp;Ljava/lang/Throwable;ILjava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public bridge synthetic o000Oo00(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/hE;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oh;->o000Oo(Lcom/ninja/engine/hE;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
