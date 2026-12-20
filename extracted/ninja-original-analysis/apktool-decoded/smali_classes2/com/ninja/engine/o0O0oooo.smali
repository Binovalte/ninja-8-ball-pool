.class public abstract Lcom/ninja/engine/o0O0oooo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOo00OOO;
.implements Lcom/ninja/engine/oO0o0O;
.implements Ljava/io/Serializable;


# annotations
.annotation build Lcom/ninja/engine/qt;
    version = "1.3"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oOo00OOO<",
        "Ljava/lang/Object;",
        ">;",
        "Lcom/ninja/engine/oO0o0O;",
        "Ljava/io/Serializable;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oOo00OOO;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo00OOO<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o0O0oooo;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooOo00()Lcom/ninja/engine/oO0o0O;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oooo;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oO0o0O;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/ninja/engine/oO0o0O;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public final OooOo0O(Ljava/lang/Object;)V
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    move-object v0, p0

    .line 2
    :goto_0
    invoke-static {v0}, Lcom/ninja/engine/oOo000OO;->OooO0O0(Lcom/ninja/engine/oOo00OOO;)V

    .line 3
    .line 4
    .line 5
    check-cast v0, Lcom/ninja/engine/o0O0oooo;

    .line 6
    .line 7
    iget-object v1, v0, Lcom/ninja/engine/o0O0oooo;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0O0oooo;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-ne p1, v2, :cond_0

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    sget-object v2, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    goto :goto_1

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    sget-object v2, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/ninja/engine/an;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :goto_1
    invoke-virtual {v0}, Lcom/ninja/engine/o0O0oooo;->Oooo0O0()V

    .line 42
    .line 43
    .line 44
    instance-of v0, v1, Lcom/ninja/engine/o0O0oooo;

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    move-object v0, v1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-interface {v1, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public OooOoOO(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)",
            "Lcom/ninja/engine/oOo00OOO<",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "completion"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 7
    .line 8
    const-string v0, "create(Continuation) has not been overridden"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)",
            "Lcom/ninja/engine/oOo00OOO<",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p1, "completion"

    .line 2
    .line 3
    invoke-static {p2, p1}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 7
    .line 8
    const-string p2, "create(Any?;Continuation) has not been overridden"

    .line 9
    .line 10
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public final Oooo000()Lcom/ninja/engine/oOo00OOO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oOo00OOO<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oooo;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end method

.method public Oooo0O0()V
    .locals 0

    .line 1
    return-void
.end method

.method public Oooo0OO()Ljava/lang/StackTraceElement;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/oO0oooO;->OooO0o0(Lcom/ninja/engine/o0O0oooo;)Ljava/lang/StackTraceElement;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Continuation at "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oooo;->Oooo0OO()Ljava/lang/StackTraceElement;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method
