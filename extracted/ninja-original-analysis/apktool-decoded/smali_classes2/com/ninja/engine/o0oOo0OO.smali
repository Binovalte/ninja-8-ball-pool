.class public final synthetic Lcom/ninja/engine/o0oOo0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nChannels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/channels/ChannelsKt__ChannelsKt\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,61:1\n507#2,6:62\n*S KotlinDebug\n*F\n+ 1 Channels.kt\nkotlinx/coroutines/channels/ChannelsKt__ChannelsKt\n*L\n37#1:62,6\n*E\n"
.end annotation


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/Wp;Ljava/lang/Object;)V
    .locals 2
    .param p0    # Lcom/ninja/engine/Wp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Deprecated in the favour of \'trySendBlocking\'. Consider handling the result of \'trySendBlocking\' explicitly and rethrow exception if necessary"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "trySendBlocking(element)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Wp<",
            "-TE;>;TE;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1}, Lcom/ninja/engine/Wp;->Oooo0oo(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/o0oOo0;->OooOOO0(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0OO$OooO00o;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, p0, p1, v1}, Lcom/ninja/engine/o0oOo0OO$OooO00o;-><init>(Lcom/ninja/engine/Wp;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    invoke-static {v1, v0, p0, v1}, Lcom/ninja/engine/o0OoO0Oo;->OooO0oO(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static final OooO0O0(Lcom/ninja/engine/Wp;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .param p0    # Lcom/ninja/engine/Wp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Wp<",
            "-TE;>;TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1}, Lcom/ninja/engine/Wp;->Oooo0oo(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/ninja/engine/o0oOo0$OooO0OO;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/ninja/engine/hE;

    .line 10
    .line 11
    sget-object p0, Lcom/ninja/engine/o0oOo0;->OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 12
    .line 13
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oOo0$OooO0O0;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oOo0OO$OooO0O0;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {v0, p0, p1, v1}, Lcom/ninja/engine/o0oOo0OO$OooO0O0;-><init>(Lcom/ninja/engine/Wp;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    invoke-static {v1, v0, p0, v1}, Lcom/ninja/engine/o0OoO0Oo;->OooO0oO(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lcom/ninja/engine/o0oOo0;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/ninja/engine/o0oOo0;->OooOOOO()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method
