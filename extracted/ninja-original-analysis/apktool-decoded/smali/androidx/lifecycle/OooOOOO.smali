.class public final Landroidx/lifecycle/OooOOOO;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO00o(Landroidx/lifecycle/OooO0oo;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .param p0    # Landroidx/lifecycle/OooO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "whenCreated has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withCreated for non-suspending work that needs to run only once when the Lifecycle changes."
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/OooO0oo;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oO0o0O0;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 2
    .line 3
    invoke-static {p0, v0, p1, p2}, Landroidx/lifecycle/OooOOOO;->OooO0oO(Landroidx/lifecycle/OooO0oo;Landroidx/lifecycle/OooO0oo$OooO0O0;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final OooO0O0(Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p0    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "whenCreated has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withCreated for non-suspending work that needs to run only once when the Lifecycle changes."
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/O0O000O;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oO0o0O0;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1, p2}, Landroidx/lifecycle/OooOOOO;->OooO00o(Landroidx/lifecycle/OooO0oo;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static final OooO0OO(Landroidx/lifecycle/OooO0oo;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .param p0    # Landroidx/lifecycle/OooO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "whenResumed has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withResumed for non-suspending work that needs to run only once when the Lifecycle changes."
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/OooO0oo;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oO0o0O0;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 2
    .line 3
    invoke-static {p0, v0, p1, p2}, Landroidx/lifecycle/OooOOOO;->OooO0oO(Landroidx/lifecycle/OooO0oo;Landroidx/lifecycle/OooO0oo$OooO0O0;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final OooO0Oo(Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p0    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "whenResumed has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withResumed for non-suspending work that needs to run only once when the Lifecycle changes."
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/O0O000O;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oO0o0O0;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1, p2}, Landroidx/lifecycle/OooOOOO;->OooO0OO(Landroidx/lifecycle/OooO0oo;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static final OooO0o(Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p0    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "whenStarted has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withStarted for non-suspending work that needs to run only once when the Lifecycle changes."
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/O0O000O;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oO0o0O0;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1, p2}, Landroidx/lifecycle/OooOOOO;->OooO0o0(Landroidx/lifecycle/OooO0oo;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static final OooO0o0(Landroidx/lifecycle/OooO0oo;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .param p0    # Landroidx/lifecycle/OooO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "whenStarted has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withStarted for non-suspending work that needs to run only once when the Lifecycle changes."
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/OooO0oo;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oO0o0O0;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0O:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 2
    .line 3
    invoke-static {p0, v0, p1, p2}, Landroidx/lifecycle/OooOOOO;->OooO0oO(Landroidx/lifecycle/OooO0oo;Landroidx/lifecycle/OooO0oo$OooO0O0;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final OooO0oO(Landroidx/lifecycle/OooO0oo;Landroidx/lifecycle/OooO0oo$OooO0O0;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
    .param p0    # Landroidx/lifecycle/OooO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "whenStateAtLeast has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withStateAtLeast for non-suspending work that needs to run only once when the Lifecycle changes."
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/OooO0oo;",
            "Landroidx/lifecycle/OooO0oo$OooO0O0;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oO0o0O0;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)",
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
    new-instance v1, Landroidx/lifecycle/OooOOOO$OooO00o;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, p1, p2, v2}, Landroidx/lifecycle/OooOOOO$OooO00o;-><init>(Landroidx/lifecycle/OooO0oo;Landroidx/lifecycle/OooO0oo$OooO0O0;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1, p3}, Lcom/ninja/engine/o0OoO0Oo;->OooO0oo(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
