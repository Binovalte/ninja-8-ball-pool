.class public final Lcom/ninja/engine/o000OO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o000OO0o$OooO0Oo;,
        Lcom/ninja/engine/o000OO0o$OooO0OO;
    }
.end annotation


# instance fields
.field public final OooO00o:Z

.field public final OooO0O0:Ljava/util/concurrent/Executor;

.field public final OooO0OO:Ljava/util/Map;
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/ninja/engine/ooooOoO;",
            "Lcom/ninja/engine/o000OO0o$OooO0Oo;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0Oo:Ljava/lang/ref/ReferenceQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/ReferenceQueue<",
            "Lcom/ninja/engine/oOo00oo<",
            "*>;>;"
        }
    .end annotation
.end field

.field public volatile OooO0o:Z

.field public OooO0o0:Lcom/ninja/engine/oOo00oo$OooO00o;

.field public volatile OooO0oO:Lcom/ninja/engine/o000OO0o$OooO0OO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Z)V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o000OO0o$OooO00o;

    invoke-direct {v0}, Lcom/ninja/engine/o000OO0o$OooO00o;-><init>()V

    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/o000OO0o;-><init>(ZLjava/util/concurrent/Executor;)V

    return-void
.end method

.method public constructor <init>(ZLjava/util/concurrent/Executor;)V
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/o000OO0o;->OooO0OO:Ljava/util/Map;

    new-instance v0, Ljava/lang/ref/ReferenceQueue;

    invoke-direct {v0}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/o000OO0o;->OooO0Oo:Ljava/lang/ref/ReferenceQueue;

    iput-boolean p1, p0, Lcom/ninja/engine/o000OO0o;->OooO00o:Z

    iput-object p2, p0, Lcom/ninja/engine/o000OO0o;->OooO0O0:Ljava/util/concurrent/Executor;

    new-instance p1, Lcom/ninja/engine/o000OO0o$OooO0O0;

    invoke-direct {p1, p0}, Lcom/ninja/engine/o000OO0o$OooO0O0;-><init>(Lcom/ninja/engine/o000OO0o;)V

    invoke-interface {p2, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method


# virtual methods
.method public declared-synchronized OooO00o(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo00oo;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            "Lcom/ninja/engine/oOo00oo<",
            "*>;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Lcom/ninja/engine/o000OO0o$OooO0Oo;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/ninja/engine/o000OO0o;->OooO0Oo:Ljava/lang/ref/ReferenceQueue;

    .line 5
    .line 6
    iget-boolean v2, p0, Lcom/ninja/engine/o000OO0o;->OooO00o:Z

    .line 7
    .line 8
    invoke-direct {v0, p1, p2, v1, v2}, Lcom/ninja/engine/o000OO0o$OooO0Oo;-><init>(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo00oo;Ljava/lang/ref/ReferenceQueue;Z)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/ninja/engine/o000OO0o;->OooO0OO:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/ninja/engine/o000OO0o$OooO0Oo;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/ninja/engine/o000OO0o$OooO0Oo;->OooO00o()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    monitor-exit p0

    .line 28
    return-void

    .line 29
    :goto_1
    monitor-exit p0

    .line 30
    throw p1
.end method

.method public OooO0O0()V
    .locals 1

    .line 1
    :cond_0
    :goto_0
    iget-boolean v0, p0, Lcom/ninja/engine/o000OO0o;->OooO0o:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o000OO0o;->OooO0Oo:Ljava/lang/ref/ReferenceQueue;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/ReferenceQueue;->remove()Ljava/lang/ref/Reference;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/ninja/engine/o000OO0o$OooO0Oo;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o000OO0o;->OooO0OO(Lcom/ninja/engine/o000OO0o$OooO0Oo;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/o000OO0o;->OooO0oO:Lcom/ninja/engine/o000OO0o$OooO0OO;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Lcom/ninja/engine/o000OO0o$OooO0OO;->OooO00o()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/o000OO0o$OooO0Oo;)V
    .locals 7
    .param p1    # Lcom/ninja/engine/o000OO0o$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o000OO0o;->OooO0OO:Ljava/util/Map;

    .line 3
    .line 4
    iget-object v1, p1, Lcom/ninja/engine/o000OO0o$OooO0Oo;->OooO00o:Lcom/ninja/engine/ooooOoO;

    .line 5
    .line 6
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    iget-boolean v0, p1, Lcom/ninja/engine/o000OO0o$OooO0Oo;->OooO0O0:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v2, p1, Lcom/ninja/engine/o000OO0o$OooO0Oo;->OooO0OO:Lcom/ninja/engine/vm;

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    new-instance v0, Lcom/ninja/engine/oOo00oo;

    .line 20
    .line 21
    iget-object v5, p1, Lcom/ninja/engine/o000OO0o$OooO0Oo;->OooO00o:Lcom/ninja/engine/ooooOoO;

    .line 22
    .line 23
    iget-object v6, p0, Lcom/ninja/engine/o000OO0o;->OooO0o0:Lcom/ninja/engine/oOo00oo$OooO00o;

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    const/4 v4, 0x0

    .line 27
    move-object v1, v0

    .line 28
    invoke-direct/range {v1 .. v6}, Lcom/ninja/engine/oOo00oo;-><init>(Lcom/ninja/engine/vm;ZZLcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo00oo$OooO00o;)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/ninja/engine/o000OO0o;->OooO0o0:Lcom/ninja/engine/oOo00oo$OooO00o;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/ninja/engine/o000OO0o$OooO0Oo;->OooO00o:Lcom/ninja/engine/ooooOoO;

    .line 34
    .line 35
    invoke-interface {v1, p1, v0}, Lcom/ninja/engine/oOo00oo$OooO00o;->OooO00o(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo00oo;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    :try_start_1
    monitor-exit p0

    .line 42
    return-void

    .line 43
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    throw p1
.end method

.method public declared-synchronized OooO0Oo(Lcom/ninja/engine/ooooOoO;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o000OO0o;->OooO0OO:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/ninja/engine/o000OO0o$OooO0Oo;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/ninja/engine/o000OO0o$OooO0Oo;->OooO00o()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :goto_1
    monitor-exit p0

    .line 21
    throw p1
.end method

.method public OooO0o(Lcom/ninja/engine/o000OO0o$OooO0OO;)V
    .locals 0
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o000OO0o;->OooO0oO:Lcom/ninja/engine/o000OO0o$OooO0OO;

    .line 2
    .line 3
    return-void
.end method

.method public declared-synchronized OooO0o0(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oOo00oo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            ")",
            "Lcom/ninja/engine/oOo00oo<",
            "*>;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o000OO0o;->OooO0OO:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/ninja/engine/o000OO0o$OooO0Oo;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    const/4 p1, 0x0

    .line 14
    return-object p1

    .line 15
    :cond_0
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/ninja/engine/oOo00oo;

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o000OO0o;->OooO0OO(Lcom/ninja/engine/o000OO0o$OooO0Oo;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    monitor-exit p0

    .line 30
    return-object v0

    .line 31
    :goto_1
    monitor-exit p0

    .line 32
    throw p1
.end method

.method public OooO0oO(Lcom/ninja/engine/oOo00oo$OooO00o;)V
    .locals 1

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    :try_start_1
    iput-object p1, p0, Lcom/ninja/engine/o000OO0o;->OooO0o0:Lcom/ninja/engine/oOo00oo$OooO00o;

    .line 4
    .line 5
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 6
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    goto :goto_0

    .line 10
    :catchall_1
    move-exception v0

    .line 11
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 12
    :try_start_4
    throw v0

    .line 13
    :goto_0
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 14
    throw v0
.end method

.method public OooO0oo()V
    .locals 2
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/o000OO0o;->OooO0o:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/o000OO0o;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    instance-of v1, v0, Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Ljava/util/concurrent/ExecutorService;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/ninja/engine/oOoOOo00;->OooO0OO(Ljava/util/concurrent/ExecutorService;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
