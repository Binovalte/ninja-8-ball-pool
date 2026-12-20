.class public final Lcom/ninja/engine/oO00o0O;
.super Lcom/ninja/engine/Oooo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oO00o0O$OooO00o;,
        Lcom/ninja/engine/oO00o0O$OooO0O0;,
        Lcom/ninja/engine/oO00o0O$OooO0OO;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Oooo0<",
        "TK;TV;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nConcurrentWeakMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentWeakMap.kt\nkotlinx/coroutines/debug/internal/ConcurrentWeakMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1#2:285\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooOo00:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field public final OooOOoo:Ljava/lang/ref/ReferenceQueue;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/ReferenceQueue<",
            "TK;>;"
        }
    .end annotation
.end field

.field private volatile synthetic _size:I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field volatile synthetic core:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/ninja/engine/oO00o0O;

    .line 2
    .line 3
    const-string v1, "_size"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/oO00o0O;->OooOo00:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 1
    invoke-direct {p0, v2, v0, v1}, Lcom/ninja/engine/oO00o0O;-><init>(ZILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/Oooo0;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/oO00o0O;->_size:I

    new-instance v0, Lcom/ninja/engine/oO00o0O$OooO00o;

    const/16 v1, 0x10

    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/oO00o0O$OooO00o;-><init>(Lcom/ninja/engine/oO00o0O;I)V

    iput-object v0, p0, Lcom/ninja/engine/oO00o0O;->core:Ljava/lang/Object;

    if-eqz p1, :cond_0

    new-instance p1, Ljava/lang/ref/ReferenceQueue;

    invoke-direct {p1}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/oO00o0O;->OooOOoo:Ljava/lang/ref/ReferenceQueue;

    return-void
.end method

.method public synthetic constructor <init>(ZILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Lcom/ninja/engine/oO00o0O;-><init>(Z)V

    return-void
.end method

.method public static final synthetic OooO0oO(Lcom/ninja/engine/oO00o0O;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO00o0O;->OooOO0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic OooO0oo(Lcom/ninja/engine/oO00o0O;)Ljava/lang/ref/ReferenceQueue;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oO00o0O;->OooOOoo:Ljava/lang/ref/ReferenceQueue;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final OooO(Lcom/ninja/engine/ooO00oo0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooO00oo0<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00o0O;->core:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/oO00o0O$OooO00o;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO00o0O$OooO00o;->OooO0O0(Lcom/ninja/engine/ooO00oo0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooO00o()Ljava/util/Set;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oO00o0O$OooO0OO;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oO00o0O$OooO0Oo;->OooOo00:Lcom/ninja/engine/oO00o0O$OooO0Oo;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/oO00o0O$OooO0OO;-><init>(Lcom/ninja/engine/oO00o0O;Lcom/ninja/engine/oo0OO0oo;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public OooO0O0()Ljava/util/Set;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "TK;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oO00o0O$OooO0OO;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oO00o0O$OooO0o0;->OooOo00:Lcom/ninja/engine/oO00o0O$OooO0o0;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/oO00o0O$OooO0OO;-><init>(Lcom/ninja/engine/oO00o0O;Lcom/ninja/engine/oo0OO0oo;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO00o0O;->_size:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooOO0()V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oO00o0O;->OooOo00:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->decrementAndGet(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final declared-synchronized OooOO0O(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oO00o0O;->core:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v0, Lcom/ninja/engine/oO00o0O$OooO00o;

    .line 5
    .line 6
    :goto_0
    const/4 v5, 0x4

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v1, v0

    .line 10
    move-object v2, p1

    .line 11
    move-object v3, p2

    .line 12
    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/oO00o0O$OooO00o;->OooO0oO(Lcom/ninja/engine/oO00o0O$OooO00o;Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/ooO00oo0;ILjava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {}, Lcom/ninja/engine/oO0OOOOo;->OooO00o()Lcom/ninja/engine/dx;

    .line 17
    .line 18
    .line 19
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    if-eq v1, v2, :cond_0

    .line 21
    .line 22
    monitor-exit p0

    .line 23
    return-object v1

    .line 24
    :cond_0
    :try_start_1
    invoke-virtual {v0}, Lcom/ninja/engine/oO00o0O$OooO00o;->OooO0oo()Lcom/ninja/engine/oO00o0O$OooO00o;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/ninja/engine/oO00o0O;->core:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    monitor-exit p0

    .line 33
    throw p1
.end method

.method public final OooOO0o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00o0O;->OooOOoo:Ljava/lang/ref/ReferenceQueue;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    :goto_0
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oO00o0O;->OooOOoo:Ljava/lang/ref/ReferenceQueue;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/ReferenceQueue;->remove()Ljava/lang/ref/Reference;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast v0, Lcom/ninja/engine/ooO00oo0;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO00o0O;->OooO(Lcom/ninja/engine/ooO00oo0;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v0, Ljava/lang/NullPointerException;

    .line 20
    .line 21
    const-string v1, "null cannot be cast to non-null type kotlinx.coroutines.debug.internal.HashedWeakRef<*>"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    const-string v1, "Must be created with weakRefQueue = true"

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v0
.end method

.method public clear()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0;->keySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oO00o0O;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oO00o0O;->core:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/ninja/engine/oO00o0O$OooO00o;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO00o0O$OooO00o;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00o0O;->core:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lcom/ninja/engine/oO00o0O$OooO00o;

    .line 5
    .line 6
    const/4 v5, 0x4

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v2, p1

    .line 10
    move-object v3, p2

    .line 11
    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/oO00o0O$OooO00o;->OooO0oO(Lcom/ninja/engine/oO00o0O$OooO00o;Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/ooO00oo0;ILjava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Lcom/ninja/engine/oO0OOOOo;->OooO00o()Lcom/ninja/engine/dx;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oO00o0O;->OooOO0O(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_0
    if-nez v0, :cond_1

    .line 26
    .line 27
    sget-object p1, Lcom/ninja/engine/oO00o0O;->OooOo00:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 28
    .line 29
    invoke-virtual {p1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->incrementAndGet(Ljava/lang/Object;)I

    .line 30
    .line 31
    .line 32
    :cond_1
    return-object v0
.end method

.method public remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/oO00o0O;->core:Ljava/lang/Object;

    .line 6
    .line 7
    move-object v2, v1

    .line 8
    check-cast v2, Lcom/ninja/engine/oO00o0O$OooO00o;

    .line 9
    .line 10
    const/4 v6, 0x4

    .line 11
    const/4 v7, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    move-object v3, p1

    .line 15
    invoke-static/range {v2 .. v7}, Lcom/ninja/engine/oO00o0O$OooO00o;->OooO0oO(Lcom/ninja/engine/oO00o0O$OooO00o;Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/ooO00oo0;ILjava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {}, Lcom/ninja/engine/oO0OOOOo;->OooO00o()Lcom/ninja/engine/dx;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-ne v1, v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oO00o0O;->OooOO0O(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :cond_1
    if-eqz v1, :cond_2

    .line 30
    .line 31
    sget-object p1, Lcom/ninja/engine/oO00o0O;->OooOo00:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 32
    .line 33
    invoke-virtual {p1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->decrementAndGet(Ljava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    :cond_2
    return-object v1
.end method
