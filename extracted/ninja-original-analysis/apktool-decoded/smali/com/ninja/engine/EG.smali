.class public final Lcom/ninja/engine/EG;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/oooOooO0;
    name = "ViewModelProviderGetKt"
.end annotation


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/GG;)Lcom/ninja/engine/oO0o0o0;
    .locals 1
    .param p0    # Lcom/ninja/engine/GG;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Landroidx/lifecycle/OooO0oO;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Landroidx/lifecycle/OooO0oO;

    .line 11
    .line 12
    invoke-interface {p0}, Landroidx/lifecycle/OooO0oO;->OooOOO()Lcom/ninja/engine/oO0o0o0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object p0, Lcom/ninja/engine/oO0o0o0$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0o0o0$OooO00o;

    .line 18
    .line 19
    :goto_0
    return-object p0
.end method

.method public static final synthetic OooO0O0(Landroidx/lifecycle/OooOo0O;)Lcom/ninja/engine/zG;
    .locals 2
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<VM:",
            "Lcom/ninja/engine/zG;",
            ">(",
            "Landroidx/lifecycle/OooOo0O;",
            ")TVM;"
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
    const/4 v0, 0x4

    .line 7
    const-string v1, "VM"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOoO0(ILjava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-class v0, Lcom/ninja/engine/zG;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroidx/lifecycle/OooOo0O;->OooO00o(Ljava/lang/Class;)Lcom/ninja/engine/zG;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
