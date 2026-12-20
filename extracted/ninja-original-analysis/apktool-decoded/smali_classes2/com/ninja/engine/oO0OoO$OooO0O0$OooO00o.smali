.class public final Lcom/ninja/engine/oO0OoO$OooO0O0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0OoO$OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# direct methods
.method public static OooO00o(Lcom/ninja/engine/oO0OoO$OooO0O0;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)Ljava/lang/Object;
    .locals 1
    .param p0    # Lcom/ninja/engine/oO0OoO$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oO0OoO$OooO0O0;",
            "TR;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TR;-",
            "Lcom/ninja/engine/oO0OoO$OooO0O0;",
            "+TR;>;)TR;"
        }
    .end annotation

    .line 1
    const-string v0, "operation"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p2, p1, p0}, Lcom/ninja/engine/oo0OO0oo;->Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0O0;Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;
    .locals 1
    .param p0    # Lcom/ninja/engine/oO0OoO$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lcom/ninja/engine/oO0OoO$OooO0O0;",
            ">(",
            "Lcom/ninja/engine/oO0OoO$OooO0O0;",
            "Lcom/ninja/engine/oO0OoO$OooO0OO<",
            "TE;>;)TE;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/ninja/engine/oO0OoO$OooO0O0;->getKey()Lcom/ninja/engine/oO0OoO$OooO0OO;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const-string p1, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get"

    .line 17
    .line 18
    invoke-static {p0, p1}, Lcom/ninja/engine/ooooo0;->OooOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    :goto_0
    return-object p0
.end method

.method public static OooO0OO(Lcom/ninja/engine/oO0OoO$OooO0O0;Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oO0OoO$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO$OooO0O0;",
            "Lcom/ninja/engine/oO0OoO$OooO0OO<",
            "*>;)",
            "Lcom/ninja/engine/oO0OoO;"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/ninja/engine/oO0OoO$OooO0O0;->getKey()Lcom/ninja/engine/oO0OoO$OooO0OO;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    sget-object p0, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    .line 17
    .line 18
    :cond_0
    return-object p0
.end method

.method public static OooO0Oo(Lcom/ninja/engine/oO0OoO$OooO0O0;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oO0OoO$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/ninja/engine/oO0OoO$OooO00o;->OooO00o(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
