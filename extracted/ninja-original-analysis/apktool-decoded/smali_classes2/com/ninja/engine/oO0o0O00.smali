.class public final Lcom/ninja/engine/oO0o0O00;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO00o(Ljava/lang/Thread;)Z
    .locals 0
    .param p0    # Ljava/lang/Thread;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "isSchedulerWorker"
    .end annotation

    .line 1
    instance-of p0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;

    .line 2
    .line 3
    return p0
.end method

.method public static final OooO0O0(Ljava/lang/Thread;)Z
    .locals 1
    .param p0    # Ljava/lang/Thread;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "mayNotBlock"
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/ninja/engine/oO0o000o$OooO0OO;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 8
    .line 9
    sget-object v0, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOOoo:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 10
    .line 11
    if-ne p0, v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    return p0
.end method
