.class public Lcom/ninja/engine/o0o0OoOo;
.super Lcom/ninja/engine/OooOo0o;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0o0OoO;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OooOo0o<",
        "Lcom/ninja/engine/hE;",
        ">;",
        "Lcom/ninja/engine/o0o0OoO<",
        "TE;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nChannelCoroutine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelCoroutine.kt\nkotlinx/coroutines/channels/ChannelCoroutine\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,41:1\n702#2,2:42\n702#2,2:44\n702#2,2:46\n*S KotlinDebug\n*F\n+ 1 ChannelCoroutine.kt\nkotlinx/coroutines/channels/ChannelCoroutine\n*L\n21#1:42,2\n26#1:44,2\n32#1:46,2\n*E\n"
.end annotation


# instance fields
.field public final OooOo0:Lcom/ninja/engine/o0o0OoO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0o0OoO<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/o0o0OoO;ZZ)V
    .locals 0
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
            "TE;>;ZZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p3, p4}, Lcom/ninja/engine/OooOo0o;-><init>(Lcom/ninja/engine/oO0OoO;ZZ)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final synthetic OooO0OO(Ljava/lang/Throwable;)Z
    .locals 2
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
    .end annotation

    .line 1
    new-instance p1, Lcom/ninja/engine/oooOooOO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/oooOOO0O;->OoooOoo(Lcom/ninja/engine/oooOOO0O;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {p1, v0, v1, p0}, Lcom/ninja/engine/oooOooOO;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lcom/ninja/engine/oooO;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o0OoOo;->o0ooOO0(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    return p1
.end method

.method public final OooO0Oo(Ljava/util/concurrent/CancellationException;)V
    .locals 2
    .param p1    # Ljava/util/concurrent/CancellationException;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOO0O;->isCancelled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-nez p1, :cond_1

    .line 9
    .line 10
    new-instance p1, Lcom/ninja/engine/oooOooOO;

    .line 11
    .line 12
    invoke-static {p0}, Lcom/ninja/engine/oooOOO0O;->OoooOoo(Lcom/ninja/engine/oooOOO0O;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {p1, v0, v1, p0}, Lcom/ninja/engine/oooOooOO;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lcom/ninja/engine/oooO;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o0OoOo;->o0ooOO0(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public OooO0o(Ljava/lang/Object;)Z
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Deprecated in the favour of \'trySend\' method"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "trySend(element).isSuccess"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/Wp;->OooO0o(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0oO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Vk;->OooO0oO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final OooO0oo()Lcom/ninja/engine/o0o0OoO;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0o0OoO<",
            "TE;>;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public OooOOOO(Lcom/ninja/engine/oo0OO00;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOoOo0O;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/Wp;->OooOOOO(Lcom/ninja/engine/oo0OO00;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOOo0()Lcom/ninja/engine/Kp;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Kp<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Vk;->OooOOo0()Lcom/ninja/engine/Kp;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOo0()Lcom/ninja/engine/Kp;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Kp<",
            "Lcom/ninja/engine/o0oOo0<",
            "TE;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Vk;->OooOo0()Lcom/ninja/engine/Kp;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOo0o()Lcom/ninja/engine/Kp;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Kp<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Vk;->OooOo0o()Lcom/ninja/engine/Kp;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOoO()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Vk;->OooOoO()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOoo(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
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
            "Lcom/ninja/engine/o0oOo0<",
            "+TE;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/Vk;->OooOoo(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public OooOooO(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/G;
    .end annotation

    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Deprecated in favor of \'receiveCatching\'. Please note that the provided replacement does not rethrow channel\'s close cause as \'receiveOrNull\' did, for the detailed replacement please refer to the \'receiveOrNull\' documentation"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "receiveCatching().getOrNull()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TE;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/Vk;->OooOooO(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public Oooo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Wp;->Oooo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Oooo00O()Lcom/ninja/engine/Lp;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Lp<",
            "TE;",
            "Lcom/ninja/engine/Wp<",
            "TE;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Wp;->Oooo00O()Lcom/ninja/engine/Lp;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Oooo00o(Ljava/lang/Throwable;)Z
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/Wp;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public Oooo0oO()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Deprecated in the favour of \'tryReceive\'. Please note that the provided replacement does not rethrow channel\'s close cause as \'poll\' did, for the precise replacement please refer to the \'poll\' documentation"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "tryReceive().getOrNull()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Vk;->Oooo0oO()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Oooo0oo(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/Wp;->Oooo0oo(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OoooO00(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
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
            "-TE;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/Vk;->OoooO00(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OoooOOo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/Wp;->OoooOOo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public synthetic cancel()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/oooOooOO;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/oooOOO0O;->OoooOoo(Lcom/ninja/engine/oooOOO0O;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, v2, p0}, Lcom/ninja/engine/oooOooOO;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lcom/ninja/engine/oooO;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0o0OoOo;->o0ooOO0(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Vk;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public iterator()Lcom/ninja/engine/o0oOOooo;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0oOOooo<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Vk;->iterator()Lcom/ninja/engine/o0oOOooo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final o000Oo0o()Lcom/ninja/engine/o0o0OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0o0OoO<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0ooOO0(Ljava/lang/Throwable;)V
    .locals 2
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {p0, p1, v0, v1, v0}, Lcom/ninja/engine/oooOOO0O;->o000O0o0(Lcom/ninja/engine/oooOOO0O;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/concurrent/CancellationException;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o0o0OoOo;->OooOo0:Lcom/ninja/engine/o0o0OoO;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lcom/ninja/engine/Vk;->OooO0Oo(Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oooOOO0O;->ooOO(Ljava/lang/Throwable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method
