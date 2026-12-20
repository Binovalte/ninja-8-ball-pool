.class public final Lcom/ninja/engine/oO0O0o0O;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final OooO00o:Ljava/util/Set;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/ninja/engine/Nb;",
            ">;"
        }
    .end annotation
.end field

.field public volatile OooO0O0:Landroid/content/Context;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/oO0O0o0O;->OooO00o:Ljava/util/Set;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final OooO00o(Lcom/ninja/engine/Nb;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Nb;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oO0O0o0O;->OooO0O0:Landroid/content/Context;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {p1, v0}, Lcom/ninja/engine/Nb;->OooO00o(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oO0O0o0O;->OooO00o:Ljava/util/Set;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final OooO0O0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/oO0O0o0O;->OooO0O0:Landroid/content/Context;

    .line 3
    .line 4
    return-void
.end method

.method public final OooO0OO(Landroid/content/Context;)V
    .locals 2
    .param p1    # Landroid/content/Context;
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
    iput-object p1, p0, Lcom/ninja/engine/oO0O0o0O;->OooO0O0:Landroid/content/Context;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/oO0O0o0O;->OooO00o:Ljava/util/Set;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/ninja/engine/Nb;

    .line 25
    .line 26
    invoke-interface {v1, p1}, Lcom/ninja/engine/Nb;->OooO00o(Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method

.method public final OooO0Oo()Landroid/content/Context;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0O0o0O;->OooO0O0:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0o0(Lcom/ninja/engine/Nb;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Nb;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oO0O0o0O;->OooO00o:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
