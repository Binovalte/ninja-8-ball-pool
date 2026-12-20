.class public Lcom/ninja/engine/o0oOoo00;
.super Lcom/ninja/engine/OooOo0o;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Ph;
.implements Lcom/ninja/engine/o0Oo0OOO;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OooOo0o<",
        "Lcom/ninja/engine/hE;",
        ">;",
        "Lcom/ninja/engine/Ph<",
        "TE;>;",
        "Lcom/ninja/engine/o0Oo0OOO<",
        "TE;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBroadcast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastCoroutine\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,199:1\n702#2,2:200\n702#2,2:202\n*S KotlinDebug\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastCoroutine\n*L\n149#1:200,2\n154#1:202,2\n*E\n"
.end annotation


# instance fields
.field public final OooOo0:Lcom/ninja/engine/o0Oo0OOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0Oo0OOO<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/o0Oo0OOO;Z)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0Oo0OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "Lcom/ninja/engine/o0Oo0OOO<",
            "TE;>;Z)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0, p3}, Lcom/ninja/engine/OooOo0o;-><init>(Lcom/ninja/engine/oO0OoO;ZZ)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

    .line 6
    .line 7
    sget-object p2, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    .line 8
    .line 9
    invoke-interface {p1, p2}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/ninja/engine/oooO;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oooOOO0O;->o0000OO(Lcom/ninja/engine/oooO;)V

    .line 16
    .line 17
    .line 18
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
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lcom/ninja/engine/oooOooOO;

    .line 4
    .line 5
    invoke-static {p0}, Lcom/ninja/engine/oooOOO0O;->OoooOoo(Lcom/ninja/engine/oooOOO0O;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {p1, v0, v1, p0}, Lcom/ninja/engine/oooOooOO;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lcom/ninja/engine/oooO;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oOoo00;->o0ooOO0(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1
.end method

.method public final OooO0Oo(Ljava/util/concurrent/CancellationException;)V
    .locals 2
    .param p1    # Ljava/util/concurrent/CancellationException;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lcom/ninja/engine/oooOooOO;

    .line 4
    .line 5
    invoke-static {p0}, Lcom/ninja/engine/oooOOO0O;->OoooOoo(Lcom/ninja/engine/oooOOO0O;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {p1, v0, v1, p0}, Lcom/ninja/engine/oooOooOO;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lcom/ninja/engine/oooO;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oOoo00;->o0ooOO0(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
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
    iget-object v0, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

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

.method public OooO0oo()Lcom/ninja/engine/Wp;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Wp<",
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
    iget-object v0, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/Wp;->OooOOOO(Lcom/ninja/engine/oo0OO00;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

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
    iget-object v0, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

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
    iget-object v0, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/Wp;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOO0O;->start()Z

    .line 8
    .line 9
    .line 10
    return p1
.end method

.method public Oooo0o0()Lcom/ninja/engine/Vk;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Vk<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/o0Oo0OOO;->Oooo0o0()Lcom/ninja/engine/Vk;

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
    iget-object v0, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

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
    iget-object v0, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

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

.method public o000OOoO(Ljava/lang/Throwable;Z)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/Wp;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/OooOo0o;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p2, p1}, Lcom/ninja/engine/oO0o0000;->OooO0O0(Lcom/ninja/engine/oO0OoO;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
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
    iget-object p1, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-static {p1, v0, v1, v0}, Lcom/ninja/engine/Wp$OooO00o;->OooO00o(Lcom/ninja/engine/Wp;Ljava/lang/Throwable;ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic o000Oo00(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/hE;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oOoo00;->o000Oo(Lcom/ninja/engine/hE;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o000Oo0o()Lcom/ninja/engine/o0Oo0OOO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0Oo0OOO<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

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
    iget-object v0, p0, Lcom/ninja/engine/o0oOoo00;->OooOo0:Lcom/ninja/engine/o0Oo0OOO;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lcom/ninja/engine/o0Oo0OOO;->OooO0Oo(Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oooOOO0O;->ooOO(Ljava/lang/Throwable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method
