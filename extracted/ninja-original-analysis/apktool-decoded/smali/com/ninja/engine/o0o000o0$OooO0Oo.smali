.class public final Lcom/ninja/engine/o0o000o0$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0OOO000;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0o000o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/o0OOO000<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/ninja/engine/o0o000o0$OooO00o<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/Oooo0o0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Oooo0o0<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0o000o0$OooO00o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0o000o0$OooO00o<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/o0o000o0$OooO0Oo$OooO00o;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0o000o0$OooO0Oo$OooO00o;-><init>(Lcom/ninja/engine/o0o000o0$OooO0Oo;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/Oooo0o0;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOOoo:Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public OooO00o(Z)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/Oooo0o0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Oooo0o0;->cancel(Z)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0O0(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/Oooo0o0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Oooo0o0;->OooOOo0(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0OO(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/Oooo0o0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/Oooo0o0;->OooO0OO(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0Oo(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/Oooo0o0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Oooo0o0;->OooOOo(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public cancel(Z)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOOoo:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/o0o000o0$OooO00o;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/Oooo0o0;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Lcom/ninja/engine/Oooo0o0;->cancel(Z)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/o0o000o0$OooO00o;->OooO0O0()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return p1
.end method

.method public get()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/Oooo0o0;

    invoke-virtual {v0}, Lcom/ninja/engine/Oooo0o0;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 1
    .param p3    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/Oooo0o0;

    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/Oooo0o0;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public isCancelled()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/Oooo0o0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Oooo0o0;->isCancelled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isDone()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/Oooo0o0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Oooo0o0;->isDone()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/Oooo0o0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Oooo0o0;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
