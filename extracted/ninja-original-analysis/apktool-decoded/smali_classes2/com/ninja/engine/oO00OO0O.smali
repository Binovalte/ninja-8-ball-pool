.class public final Lcom/ninja/engine/oO00OO0O;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCompletableDeferred.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompletableDeferred.kt\nkotlinx/coroutines/CompletableDeferredKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"
.end annotation


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/oooO;)Lcom/ninja/engine/ooOOoOoO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oooO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oooO;",
            ")",
            "Lcom/ninja/engine/ooOOoOoO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0O0OOO;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oO0O0OOO;-><init>(Lcom/ninja/engine/oooO;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final OooO0O0(Ljava/lang/Object;)Lcom/ninja/engine/ooOOoOoO;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Lcom/ninja/engine/ooOOoOoO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0O0OOO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/oO0O0OOO;-><init>(Lcom/ninja/engine/oooO;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oO0O0OOO;->o0OO00O(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/oooO;ILjava/lang/Object;)Lcom/ninja/engine/ooOOoOoO;
    .locals 0

    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/oO00OO0O;->OooO00o(Lcom/ninja/engine/oooO;)Lcom/ninja/engine/ooOOoOoO;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final OooO0Oo(Lcom/ninja/engine/ooOOoOoO;Ljava/lang/Object;)Z
    .locals 1
    .param p0    # Lcom/ninja/engine/ooOOoOoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/ooOOoOoO<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/Zm;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0, p1}, Lcom/ninja/engine/ooOOoOoO;->o0OO00O(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p0, v0}, Lcom/ninja/engine/ooOOoOoO;->OooOO0O(Ljava/lang/Throwable;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    :goto_0
    return p0
.end method
