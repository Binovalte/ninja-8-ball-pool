.class public abstract Lcom/ninja/engine/L6;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/L6$OooO0o0;,
        Lcom/ninja/engine/L6$OooO0oo;,
        Lcom/ninja/engine/L6$OooO0o;,
        Lcom/ninja/engine/L6$OooO0oO;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Params:",
        "Ljava/lang/Object;",
        "Progress:",
        "Ljava/lang/Object;",
        "Result:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final OooOo:Ljava/lang/String; = "AsyncTask"

.field public static final OooOoO:I = 0x80

.field public static final OooOoO0:I = 0x5

.field public static final OooOoOO:I = 0x1

.field public static final OooOoo:Ljava/util/concurrent/BlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/BlockingQueue<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field public static final OooOoo0:Ljava/util/concurrent/ThreadFactory;

.field public static final OooOooO:Ljava/util/concurrent/Executor;

.field public static final OooOooo:I = 0x1

.field public static final Oooo000:I = 0x2

.field public static Oooo00O:Lcom/ninja/engine/L6$OooO0o;

.field public static volatile Oooo00o:Ljava/util/concurrent/Executor;


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/L6$OooO0oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/L6$OooO0oo<",
            "TParams;TResult;>;"
        }
    .end annotation
.end field

.field public volatile OooOo0:Lcom/ninja/engine/L6$OooO0oO;

.field public final OooOo00:Ljava/util/concurrent/FutureTask;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/FutureTask<",
            "TResult;>;"
        }
    .end annotation
.end field

.field public final OooOo0O:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final OooOo0o:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v7, Lcom/ninja/engine/L6$OooO00o;

    .line 2
    .line 3
    invoke-direct {v7}, Lcom/ninja/engine/L6$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v7, Lcom/ninja/engine/L6;->OooOoo0:Ljava/util/concurrent/ThreadFactory;

    .line 7
    .line 8
    new-instance v6, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 9
    .line 10
    const/16 v0, 0xa

    .line 11
    .line 12
    invoke-direct {v6, v0}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v6, Lcom/ninja/engine/L6;->OooOoo:Ljava/util/concurrent/BlockingQueue;

    .line 16
    .line 17
    new-instance v8, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 18
    .line 19
    const-wide/16 v3, 0x1

    .line 20
    .line 21
    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 22
    .line 23
    const/4 v1, 0x5

    .line 24
    const/16 v2, 0x80

    .line 25
    .line 26
    move-object v0, v8

    .line 27
    invoke-direct/range {v0 .. v7}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 28
    .line 29
    .line 30
    sput-object v8, Lcom/ninja/engine/L6;->OooOooO:Ljava/util/concurrent/Executor;

    .line 31
    .line 32
    sput-object v8, Lcom/ninja/engine/L6;->Oooo00o:Ljava/util/concurrent/Executor;

    .line 33
    .line 34
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/ninja/engine/L6$OooO0oO;->OooOOoo:Lcom/ninja/engine/L6$OooO0oO;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/ninja/engine/L6;->OooOo0:Lcom/ninja/engine/L6$OooO0oO;

    .line 7
    .line 8
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/ninja/engine/L6;->OooOo0O:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/ninja/engine/L6;->OooOo0o:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 21
    .line 22
    new-instance v0, Lcom/ninja/engine/L6$OooO0O0;

    .line 23
    .line 24
    invoke-direct {v0, p0}, Lcom/ninja/engine/L6$OooO0O0;-><init>(Lcom/ninja/engine/L6;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/ninja/engine/L6;->OooOOoo:Lcom/ninja/engine/L6$OooO0oo;

    .line 28
    .line 29
    new-instance v1, Lcom/ninja/engine/L6$OooO0OO;

    .line 30
    .line 31
    invoke-direct {v1, p0, v0}, Lcom/ninja/engine/L6$OooO0OO;-><init>(Lcom/ninja/engine/L6;Ljava/util/concurrent/Callable;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/ninja/engine/L6;->OooOo00:Ljava/util/concurrent/FutureTask;

    .line 35
    .line 36
    return-void
.end method

.method public static OooO()Landroid/os/Handler;
    .locals 2

    .line 1
    const-class v0, Lcom/ninja/engine/L6;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/ninja/engine/L6;->Oooo00O:Lcom/ninja/engine/L6$OooO0o;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lcom/ninja/engine/L6$OooO0o;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/ninja/engine/L6$OooO0o;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lcom/ninja/engine/L6;->Oooo00O:Lcom/ninja/engine/L6$OooO0o;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    sget-object v1, Lcom/ninja/engine/L6;->Oooo00O:Lcom/ninja/engine/L6$OooO0o;

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object v1

    .line 22
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v1
.end method

.method public static OooO0Oo(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/L6;->Oooo00o:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static OooOo00(Ljava/util/concurrent/Executor;)V
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    sput-object p0, Lcom/ninja/engine/L6;->Oooo00o:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final OooO00o(Z)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/L6;->OooOo0O:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/L6;->OooOo00:Ljava/util/concurrent/FutureTask;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/concurrent/FutureTask;->cancel(Z)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public varargs abstract OooO0O0([Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TParams;)TResult;"
        }
    .end annotation
.end method

.method public final varargs OooO0OO([Ljava/lang/Object;)Lcom/ninja/engine/L6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TParams;)",
            "Lcom/ninja/engine/L6<",
            "TParams;TProgress;TResult;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/L6;->Oooo00o:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/L6;->OooO0o0(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Lcom/ninja/engine/L6;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0o(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TResult;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/L6;->OooOO0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/L6;->OooOOO0(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/L6;->OooOOO(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    sget-object p1, Lcom/ninja/engine/L6$OooO0oO;->OooOo0:Lcom/ninja/engine/L6$OooO0oO;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/ninja/engine/L6;->OooOo0:Lcom/ninja/engine/L6$OooO0oO;

    .line 17
    .line 18
    return-void
.end method

.method public final varargs OooO0o0(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Lcom/ninja/engine/L6;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "[TParams;)",
            "Lcom/ninja/engine/L6<",
            "TParams;TProgress;TResult;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/L6;->OooOo0:Lcom/ninja/engine/L6$OooO0oO;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/L6$OooO0oO;->OooOOoo:Lcom/ninja/engine/L6$OooO0oO;

    .line 4
    .line 5
    if-eq v0, v1, :cond_2

    .line 6
    .line 7
    sget-object p1, Lcom/ninja/engine/L6$OooO0Oo;->OooO00o:[I

    .line 8
    .line 9
    iget-object p2, p0, Lcom/ninja/engine/L6;->OooOo0:Lcom/ninja/engine/L6$OooO0oO;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    aget p1, p1, p2

    .line 16
    .line 17
    const/4 p2, 0x1

    .line 18
    if-eq p1, p2, :cond_1

    .line 19
    .line 20
    const/4 p2, 0x2

    .line 21
    if-eq p1, p2, :cond_0

    .line 22
    .line 23
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string p2, "We should never reach this state"

    .line 26
    .line 27
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    const-string p2, "Cannot execute task: the task has already been executed (a task can be executed only once)"

    .line 34
    .line 35
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    const-string p2, "Cannot execute task: the task is already running."

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :cond_2
    sget-object v0, Lcom/ninja/engine/L6$OooO0oO;->OooOo00:Lcom/ninja/engine/L6$OooO0oO;

    .line 48
    .line 49
    iput-object v0, p0, Lcom/ninja/engine/L6;->OooOo0:Lcom/ninja/engine/L6$OooO0oO;

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/ninja/engine/L6;->OooOOOO()V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/ninja/engine/L6;->OooOOoo:Lcom/ninja/engine/L6$OooO0oo;

    .line 55
    .line 56
    iput-object p2, v0, Lcom/ninja/engine/L6$OooO0oo;->OooO00o:[Ljava/lang/Object;

    .line 57
    .line 58
    iget-object p2, p0, Lcom/ninja/engine/L6;->OooOo00:Ljava/util/concurrent/FutureTask;

    .line 59
    .line 60
    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 61
    .line 62
    .line 63
    return-object p0
.end method

.method public final OooO0oO()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TResult;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/L6;->OooOo00:Ljava/util/concurrent/FutureTask;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final OooO0oo(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TResult;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/L6;->OooOo00:Ljava/util/concurrent/FutureTask;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Ljava/util/concurrent/FutureTask;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final OooOO0()Lcom/ninja/engine/L6$OooO0oO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/L6;->OooOo0:Lcom/ninja/engine/L6$OooO0oO;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooOO0O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/L6;->OooOo0O:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOO0o()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOOO(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TResult;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OooOOO0(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TResult;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/L6;->OooOO0o()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooOOOO()V
    .locals 0

    .line 1
    return-void
.end method

.method public varargs OooOOOo([Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TProgress;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OooOOo(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TResult;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/L6;->OooOo0o:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/L6;->OooOOo0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public OooOOo0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TResult;)TResult;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/L6;->OooO()Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/ninja/engine/L6$OooO0o0;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    new-array v3, v2, [Ljava/lang/Object;

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    aput-object p1, v3, v4

    .line 12
    .line 13
    invoke-direct {v1, p0, v3}, Lcom/ninja/engine/L6$OooO0o0;-><init>(Lcom/ninja/engine/L6;[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v2, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 21
    .line 22
    .line 23
    return-object p1
.end method

.method public final varargs OooOOoo([Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TProgress;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/L6;->OooOO0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/ninja/engine/L6;->OooO()Landroid/os/Handler;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/ninja/engine/L6$OooO0o0;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/L6$OooO0o0;-><init>(Lcom/ninja/engine/L6;[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x2

    .line 17
    invoke-virtual {v0, p1, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
