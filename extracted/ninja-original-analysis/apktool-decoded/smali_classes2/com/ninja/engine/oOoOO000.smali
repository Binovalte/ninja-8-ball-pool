.class public abstract Lcom/ninja/engine/oOoOO000;
.super Lcom/ninja/engine/oOoOO00;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOO0O00O;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOoOO000$OooO0OO;,
        Lcom/ninja/engine/oOoOO000$OooO00o;,
        Lcom/ninja/engine/oOoOO000$OooO0O0;,
        Lcom/ninja/engine/oOoOO000$OooO0Oo;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n+ 2 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 EventLoop.kt\nkotlinx/coroutines/EventLoopKt\n+ 5 AtomicFU.common.kt\nkotlinx/atomicfu/AtomicFU_commonKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,550:1\n60#2:551\n61#2,7:553\n20#3:552\n50#4:560\n155#5,2:561\n155#5,2:563\n155#5,2:566\n1#6:565\n*S KotlinDebug\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n*L\n273#1:551\n273#1:553,7\n273#1:552\n284#1:560\n303#1:561,2\n330#1:563,2\n348#1:566,2\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooOo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public static final synthetic OooOoO0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile synthetic _delayed:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic _isCompleted:I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic _queue:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "_queue"

    .line 2
    .line 3
    const-class v1, Lcom/ninja/engine/oOoOO000;

    .line 4
    .line 5
    const-class v2, Ljava/lang/Object;

    .line 6
    .line 7
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/ninja/engine/oOoOO000;->OooOo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    const-string v0, "_delayed"

    .line 14
    .line 15
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/ninja/engine/oOoOO000;->OooOoO0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oOoOO00;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/ninja/engine/oOoOO000;->_queue:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/ninja/engine/oOoOO000;->_delayed:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/ninja/engine/oOoOO000;->_isCompleted:I

    .line 11
    .line 12
    return-void
.end method

.method private final OooOOO0()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOoOO000;->_isCompleted:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic o000O00O(Lcom/ninja/engine/oOoOO000;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oOoOO000;->OooOOO0()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public o0000(JLcom/ninja/engine/o0o00o00;)V
    .locals 3
    .param p3    # Lcom/ninja/engine/o0o00o00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/oOoOO00o;->OooO0Oo(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    const-wide v0, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long v2, p1, v0

    .line 11
    .line 12
    if-gez v2, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/ninja/engine/OoooO0O;->OooO0O0()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    :goto_0
    new-instance v2, Lcom/ninja/engine/oOoOO000$OooO00o;

    .line 30
    .line 31
    add-long/2addr p1, v0

    .line 32
    invoke-direct {v2, p0, p1, p2, p3}, Lcom/ninja/engine/oOoOO000$OooO00o;-><init>(Lcom/ninja/engine/oOoOO000;JLcom/ninja/engine/o0o00o00;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/oOoOO000;->o000O0oo(JLcom/ninja/engine/oOoOO000$OooO0OO;)V

    .line 36
    .line 37
    .line 38
    invoke-static {p3, v2}, Lcom/ninja/engine/o0o00o;->OooO00o(Lcom/ninja/engine/o0o00o00;Lcom/ninja/engine/oOOO0OO0;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public final o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oOoOO000;->o000OO0O(Ljava/lang/Runnable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o0000oOO()J
    .locals 6

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOoO;->o0000oOO()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long v4, v0, v2

    .line 8
    .line 9
    if-nez v4, :cond_0

    .line 10
    .line 11
    return-wide v2

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000;->_queue:Ljava/lang/Object;

    .line 13
    .line 14
    const-wide v4, 0x7fffffffffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    instance-of v1, v0, Lcom/ninja/engine/oOo00000;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    check-cast v0, Lcom/ninja/engine/oOo00000;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00000;->OooO0oo()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_3

    .line 32
    .line 33
    return-wide v2

    .line 34
    :cond_1
    invoke-static {}, Lcom/ninja/engine/oOoOO00o;->OooO00o()Lcom/ninja/engine/dx;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-ne v0, v1, :cond_2

    .line 39
    .line 40
    return-wide v4

    .line 41
    :cond_2
    return-wide v2

    .line 42
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000;->_delayed:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lcom/ninja/engine/oOoOO000$OooO0Oo;

    .line 45
    .line 46
    if-eqz v0, :cond_6

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/ninja/engine/ez;->OooO()Lcom/ninja/engine/fz;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/ninja/engine/oOoOO000$OooO0OO;

    .line 53
    .line 54
    if-nez v0, :cond_4

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_4
    iget-wide v0, v0, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOOoo:J

    .line 58
    .line 59
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    if-eqz v4, :cond_5

    .line 64
    .line 65
    invoke-virtual {v4}, Lcom/ninja/engine/OoooO0O;->OooO0O0()J

    .line 66
    .line 67
    .line 68
    move-result-wide v4

    .line 69
    goto :goto_0

    .line 70
    :cond_5
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 71
    .line 72
    .line 73
    move-result-wide v4

    .line 74
    :goto_0
    sub-long/2addr v0, v4

    .line 75
    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/Ck;->OooOo0O(JJ)J

    .line 76
    .line 77
    .line 78
    move-result-wide v0

    .line 79
    return-wide v0

    .line 80
    :cond_6
    :goto_1
    return-wide v4
.end method

.method public o0000ooO()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOoO;->o000O000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000;->_delayed:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lcom/ninja/engine/oOoOO000$OooO0Oo;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/ninja/engine/ez;->OooO0oo()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000;->_queue:Ljava/lang/Object;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    :goto_0
    const/4 v1, 0x1

    .line 28
    goto :goto_1

    .line 29
    :cond_2
    instance-of v3, v0, Lcom/ninja/engine/oOo00000;

    .line 30
    .line 31
    if-eqz v3, :cond_3

    .line 32
    .line 33
    check-cast v0, Lcom/ninja/engine/oOo00000;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00000;->OooO0oo()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    goto :goto_1

    .line 40
    :cond_3
    invoke-static {}, Lcom/ninja/engine/oOoOO00o;->OooO00o()Lcom/ninja/engine/dx;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    if-ne v0, v3, :cond_4

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_4
    :goto_1
    return v1
.end method

.method public final o000O(JLcom/ninja/engine/oOoOO000$OooO0OO;)I
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oOoOO000;->OooOOO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000;->_delayed:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lcom/ninja/engine/oOoOO000$OooO0Oo;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    sget-object v0, Lcom/ninja/engine/oOoOO000;->OooOoO0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 16
    .line 17
    new-instance v1, Lcom/ninja/engine/oOoOO000$OooO0Oo;

    .line 18
    .line 19
    invoke-direct {v1, p1, p2}, Lcom/ninja/engine/oOoOO000$OooO0Oo;-><init>(J)V

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-static {v0, p0, v2, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000;->_delayed:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    check-cast v0, Lcom/ninja/engine/oOoOO000$OooO0Oo;

    .line 32
    .line 33
    :cond_1
    invoke-virtual {p3, p1, p2, v0, p0}, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOO0O(JLcom/ninja/engine/oOoOO000$OooO0Oo;Lcom/ninja/engine/oOoOO000;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    return p1
.end method

.method public final o000O0()V
    .locals 4

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000;->_queue:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lcom/ninja/engine/oOoOO000;->OooOo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {}, Lcom/ninja/engine/oOoOO00o;->OooO00o()Lcom/ninja/engine/dx;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-static {v0, p0, v1, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    instance-of v1, v0, Lcom/ninja/engine/oOo00000;

    .line 20
    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    check-cast v0, Lcom/ninja/engine/oOo00000;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00000;->OooO0Oo()Z

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_2
    invoke-static {}, Lcom/ninja/engine/oOoOO00o;->OooO00o()Lcom/ninja/engine/dx;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-ne v0, v1, :cond_3

    .line 34
    .line 35
    return-void

    .line 36
    :cond_3
    new-instance v1, Lcom/ninja/engine/oOo00000;

    .line 37
    .line 38
    const/16 v2, 0x8

    .line 39
    .line 40
    const/4 v3, 0x1

    .line 41
    invoke-direct {v1, v2, v3}, Lcom/ninja/engine/oOo00000;-><init>(IZ)V

    .line 42
    .line 43
    .line 44
    move-object v2, v0

    .line 45
    check-cast v2, Ljava/lang/Runnable;

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oOo00000;->OooO00o(Ljava/lang/Object;)I

    .line 48
    .line 49
    .line 50
    sget-object v2, Lcom/ninja/engine/oOoOO000;->OooOo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 51
    .line 52
    invoke-static {v2, p0, v0, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_0

    .line 57
    .line 58
    return-void
.end method

.method public final o000O0O0(Ljava/lang/Runnable;)Z
    .locals 5

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000;->_queue:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/oOoOO000;->OooOOO0()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    const/4 v1, 0x1

    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    sget-object v0, Lcom/ninja/engine/oOoOO000;->OooOo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {v0, p0, v2, p1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    return v1

    .line 24
    :cond_2
    instance-of v3, v0, Lcom/ninja/engine/oOo00000;

    .line 25
    .line 26
    if-eqz v3, :cond_6

    .line 27
    .line 28
    move-object v3, v0

    .line 29
    check-cast v3, Lcom/ninja/engine/oOo00000;

    .line 30
    .line 31
    invoke-virtual {v3, p1}, Lcom/ninja/engine/oOo00000;->OooO00o(Ljava/lang/Object;)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_5

    .line 36
    .line 37
    if-eq v4, v1, :cond_4

    .line 38
    .line 39
    const/4 v0, 0x2

    .line 40
    if-eq v4, v0, :cond_3

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    return v2

    .line 44
    :cond_4
    sget-object v1, Lcom/ninja/engine/oOoOO000;->OooOo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 45
    .line 46
    invoke-virtual {v3}, Lcom/ninja/engine/oOo00000;->OooOO0O()Lcom/ninja/engine/oOo00000;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-static {v1, p0, v0, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_5
    return v1

    .line 55
    :cond_6
    invoke-static {}, Lcom/ninja/engine/oOoOO00o;->OooO00o()Lcom/ninja/engine/dx;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-ne v0, v3, :cond_7

    .line 60
    .line 61
    return v2

    .line 62
    :cond_7
    new-instance v2, Lcom/ninja/engine/oOo00000;

    .line 63
    .line 64
    const/16 v3, 0x8

    .line 65
    .line 66
    invoke-direct {v2, v3, v1}, Lcom/ninja/engine/oOo00000;-><init>(IZ)V

    .line 67
    .line 68
    .line 69
    move-object v3, v0

    .line 70
    check-cast v3, Ljava/lang/Runnable;

    .line 71
    .line 72
    invoke-virtual {v2, v3}, Lcom/ninja/engine/oOo00000;->OooO00o(Ljava/lang/Object;)I

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2, p1}, Lcom/ninja/engine/oOo00000;->OooO00o(Ljava/lang/Object;)I

    .line 76
    .line 77
    .line 78
    sget-object v3, Lcom/ninja/engine/oOoOO000;->OooOo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 79
    .line 80
    invoke-static {v3, p0, v0, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_0

    .line 85
    .line 86
    return v1
.end method

.method public final o000O0Oo()Ljava/lang/Runnable;
    .locals 4

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000;->_queue:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_1
    instance-of v2, v0, Lcom/ninja/engine/oOo00000;

    .line 8
    .line 9
    if-eqz v2, :cond_3

    .line 10
    .line 11
    move-object v1, v0

    .line 12
    check-cast v1, Lcom/ninja/engine/oOo00000;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/ninja/engine/oOo00000;->OooOO0o()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    sget-object v3, Lcom/ninja/engine/oOo00000;->OooOo00:Lcom/ninja/engine/dx;

    .line 19
    .line 20
    if-eq v2, v3, :cond_2

    .line 21
    .line 22
    check-cast v2, Ljava/lang/Runnable;

    .line 23
    .line 24
    return-object v2

    .line 25
    :cond_2
    sget-object v2, Lcom/ninja/engine/oOoOO000;->OooOo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/ninja/engine/oOo00000;->OooOO0O()Lcom/ninja/engine/oOo00000;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v2, p0, v0, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_3
    invoke-static {}, Lcom/ninja/engine/oOoOO00o;->OooO00o()Lcom/ninja/engine/dx;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    if-ne v0, v2, :cond_4

    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_4
    sget-object v2, Lcom/ninja/engine/oOoOO000;->OooOo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 43
    .line 44
    invoke-static {v2, p0, v0, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    check-cast v0, Ljava/lang/Runnable;

    .line 51
    .line 52
    return-object v0
.end method

.method public final o000O0o0()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/OoooO0O;->OooO0O0()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/oOoOO000;->_delayed:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v2, Lcom/ninja/engine/oOoOO000$OooO0Oo;

    .line 19
    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/ninja/engine/ez;->OooOOO()Lcom/ninja/engine/fz;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/ninja/engine/oOoOO000$OooO0OO;

    .line 27
    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/oOoOO00;->o000Oo0(JLcom/ninja/engine/oOoOO000$OooO0OO;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    :goto_1
    return-void
.end method

.method public final o000O0oO()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/oOoOO000;->_queue:Ljava/lang/Object;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/ninja/engine/oOoOO000;->_delayed:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method

.method public final o000O0oo(JLcom/ninja/engine/oOoOO000$OooO0OO;)V
    .locals 2
    .param p3    # Lcom/ninja/engine/oOoOO000$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/oOoOO000;->o000O(JLcom/ninja/engine/oOoOO000$OooO0OO;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    const/4 p1, 0x2

    .line 11
    if-ne v0, p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p2, "unexpected result"

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1

    .line 26
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/oOoOO00;->o000Oo0(JLcom/ninja/engine/oOoOO000$OooO0OO;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    invoke-virtual {p0, p3}, Lcom/ninja/engine/oOoOO000;->o000OO0o(Lcom/ninja/engine/oOoOO000$OooO0OO;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/ninja/engine/oOoOO00;->o000O00()V

    .line 37
    .line 38
    .line 39
    :cond_3
    :goto_0
    return-void
.end method

.method public final o000OO00(JLjava/lang/Runnable;)Lcom/ninja/engine/oOOO0OO0;
    .locals 3
    .param p3    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/oOoOO00o;->OooO0Oo(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    const-wide v0, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long v2, p1, v0

    .line 11
    .line 12
    if-gez v2, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/ninja/engine/OoooO0O;->OooO0O0()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    :goto_0
    new-instance v2, Lcom/ninja/engine/oOoOO000$OooO0O0;

    .line 30
    .line 31
    add-long/2addr p1, v0

    .line 32
    invoke-direct {v2, p1, p2, p3}, Lcom/ninja/engine/oOoOO000$OooO0O0;-><init>(JLjava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/oOoOO000;->o000O0oo(JLcom/ninja/engine/oOoOO000$OooO0OO;)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    sget-object v2, Lcom/ninja/engine/ba;->OooOOoo:Lcom/ninja/engine/ba;

    .line 40
    .line 41
    :goto_1
    return-object v2
.end method

.method public o000OO0O(Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoOO000;->o000O0O0(Ljava/lang/Runnable;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/oOoOO00;->o000O00()V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    sget-object v0, Lcom/ninja/engine/oOO00OO0;->OooOoO:Lcom/ninja/engine/oOO00OO0;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOO00OO0;->o000OO0O(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public final o000OO0o(Lcom/ninja/engine/oOoOO000$OooO0OO;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000;->_delayed:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/oOoOO000$OooO0Oo;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/ez;->OooO()Lcom/ninja/engine/fz;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/ninja/engine/oOoOO000$OooO0OO;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-ne v0, p1, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    :goto_1
    return p1
.end method

.method public o000OoO()J
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOoO;->o000O0o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-wide v1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000;->_delayed:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lcom/ninja/engine/oOoOO000$OooO0Oo;

    .line 13
    .line 14
    if-eqz v0, :cond_6

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/ez;->OooO0oo()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_6

    .line 21
    .line 22
    invoke-static {}, Lcom/ninja/engine/OoooO;->OooO0O0()Lcom/ninja/engine/OoooO0O;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    invoke-virtual {v3}, Lcom/ninja/engine/OoooO0O;->OooO0O0()J

    .line 29
    .line 30
    .line 31
    move-result-wide v3

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 34
    .line 35
    .line 36
    move-result-wide v3

    .line 37
    :cond_2
    :goto_0
    monitor-enter v0

    .line 38
    :try_start_0
    invoke-virtual {v0}, Lcom/ninja/engine/ez;->OooO0o()Lcom/ninja/engine/fz;

    .line 39
    .line 40
    .line 41
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    const/4 v6, 0x0

    .line 43
    if-nez v5, :cond_4

    .line 44
    .line 45
    :cond_3
    :goto_1
    monitor-exit v0

    .line 46
    goto :goto_3

    .line 47
    :cond_4
    :try_start_1
    check-cast v5, Lcom/ninja/engine/oOoOO000$OooO0OO;

    .line 48
    .line 49
    invoke-virtual {v5, v3, v4}, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOO0o(J)Z

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    const/4 v8, 0x0

    .line 54
    if-eqz v7, :cond_5

    .line 55
    .line 56
    invoke-virtual {p0, v5}, Lcom/ninja/engine/oOoOO000;->o000O0O0(Ljava/lang/Runnable;)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    goto :goto_2

    .line 61
    :catchall_0
    move-exception v1

    .line 62
    goto :goto_4

    .line 63
    :cond_5
    const/4 v5, 0x0

    .line 64
    :goto_2
    if-eqz v5, :cond_3

    .line 65
    .line 66
    invoke-virtual {v0, v8}, Lcom/ninja/engine/ez;->OooOO0o(I)Lcom/ninja/engine/fz;

    .line 67
    .line 68
    .line 69
    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    goto :goto_1

    .line 71
    :goto_3
    check-cast v6, Lcom/ninja/engine/oOoOO000$OooO0OO;

    .line 72
    .line 73
    if-nez v6, :cond_2

    .line 74
    .line 75
    goto :goto_5

    .line 76
    :goto_4
    monitor-exit v0

    .line 77
    throw v1

    .line 78
    :cond_6
    :goto_5
    invoke-virtual {p0}, Lcom/ninja/engine/oOoOO000;->o000O0Oo()Ljava/lang/Runnable;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_7

    .line 83
    .line 84
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 85
    .line 86
    .line 87
    return-wide v1

    .line 88
    :cond_7
    invoke-virtual {p0}, Lcom/ninja/engine/oOoOO000;->o0000oOO()J

    .line 89
    .line 90
    .line 91
    move-result-wide v0

    .line 92
    return-wide v0
.end method

.method public o000oOoO(JLcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p3    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Deprecated without replacement as an internal method never intended for public use"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/oOO0O00O$OooO00o;->OooO00o(Lcom/ninja/engine/oOO0O00O;JLcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final o0OoO0o(Z)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oOoOO000;->_isCompleted:I

    .line 2
    .line 3
    return-void
.end method

.method public oo0o0Oo(JLjava/lang/Runnable;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oOOO0OO0;
    .locals 0
    .param p3    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/ninja/engine/oOO0O00O$OooO00o;->OooO0O0(Lcom/ninja/engine/oOO0O00O;JLjava/lang/Runnable;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oOOO0OO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public shutdown()V
    .locals 5

    .line 1
    sget-object v0, Lcom/ninja/engine/Zy;->OooO00o:Lcom/ninja/engine/Zy;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Zy;->OooO0OO()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oOoOO000;->o0OoO0o(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/oOoOO000;->o000O0()V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOoOO000;->o000OoO()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    const-wide/16 v2, 0x0

    .line 18
    .line 19
    cmp-long v4, v0, v2

    .line 20
    .line 21
    if-lez v4, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/oOoOO000;->o000O0o0()V

    .line 24
    .line 25
    .line 26
    return-void
.end method
