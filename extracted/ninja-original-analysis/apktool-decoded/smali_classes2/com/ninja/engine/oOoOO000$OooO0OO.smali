.class public abstract Lcom/ninja/engine/oOoOO000$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements Ljava/lang/Comparable;
.implements Lcom/ninja/engine/oOOO0OO0;
.implements Lcom/ninja/engine/fz;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOoOO000;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Runnable;",
        "Ljava/lang/Comparable<",
        "Lcom/ninja/engine/oOoOO000$OooO0OO;",
        ">;",
        "Lcom/ninja/engine/oOOO0OO0;",
        "Lcom/ninja/engine/fz;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedTask\n+ 2 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,550:1\n72#2:551\n73#2,7:553\n20#3:552\n*S KotlinDebug\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase$DelayedTask\n*L\n444#1:551\n444#1:553,7\n444#1:552\n*E\n"
.end annotation


# instance fields
.field public OooOOoo:J
    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public OooOo00:I

.field private volatile _heap:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOOoo:J

    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOo00:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public OooO0OO(Lcom/ninja/engine/ez;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/ez;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ez<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->_heap:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/oOoOO00o;->OooO0O0()Lcom/ninja/engine/dx;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->_heap:Ljava/lang/Object;

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string v0, "Failed requirement."

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1
.end method

.method public final declared-synchronized OooO0Oo()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->_heap:Ljava/lang/Object;

    .line 3
    .line 4
    invoke-static {}, Lcom/ninja/engine/oOoOO00o;->OooO0O0()Lcom/ninja/engine/dx;

    .line 5
    .line 6
    .line 7
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :cond_0
    :try_start_1
    instance-of v1, v0, Lcom/ninja/engine/oOoOO000$OooO0Oo;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    check-cast v0, Lcom/ninja/engine/oOoOO000$OooO0Oo;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    :goto_0
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ez;->OooOO0O(Lcom/ninja/engine/fz;)Z

    .line 25
    .line 26
    .line 27
    :cond_2
    invoke-static {}, Lcom/ninja/engine/oOoOO00o;->OooO0O0()Lcom/ninja/engine/dx;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->_heap:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :goto_1
    monitor-exit p0

    .line 36
    throw v0
.end method

.method public OooO0o(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOo00:I

    .line 2
    .line 3
    return-void
.end method

.method public OooO0o0()Lcom/ninja/engine/ez;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/ez<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->_heap:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/ez;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/ninja/engine/ez;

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

.method public OooO0oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOo00:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0(Lcom/ninja/engine/oOoOO000$OooO0OO;)I
    .locals 4
    .param p1    # Lcom/ninja/engine/oOoOO000$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOOoo:J

    .line 2
    .line 3
    iget-wide v2, p1, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOOoo:J

    .line 4
    .line 5
    sub-long/2addr v0, v2

    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    cmp-long p1, v0, v2

    .line 9
    .line 10
    if-lez p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    if-gez p1, :cond_1

    .line 15
    .line 16
    const/4 p1, -0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    :goto_0
    return p1
.end method

.method public final declared-synchronized OooOO0O(JLcom/ninja/engine/oOoOO000$OooO0Oo;Lcom/ninja/engine/oOoOO000;)I
    .locals 7
    .param p3    # Lcom/ninja/engine/oOoOO000$OooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oOoOO000;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->_heap:Ljava/lang/Object;

    .line 3
    .line 4
    invoke-static {}, Lcom/ninja/engine/oOoOO00o;->OooO0O0()Lcom/ninja/engine/dx;

    .line 5
    .line 6
    .line 7
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    const/4 p1, 0x2

    .line 12
    return p1

    .line 13
    :cond_0
    :try_start_1
    monitor-enter p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    :try_start_2
    invoke-virtual {p3}, Lcom/ninja/engine/ez;->OooO0o()Lcom/ninja/engine/fz;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/ninja/engine/oOoOO000$OooO0OO;

    .line 19
    .line 20
    invoke-static {p4}, Lcom/ninja/engine/oOoOO000;->o000O00O(Lcom/ninja/engine/oOoOO000;)Z

    .line 21
    .line 22
    .line 23
    move-result p4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 24
    if-eqz p4, :cond_1

    .line 25
    .line 26
    :try_start_3
    monitor-exit p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 27
    monitor-exit p0

    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_4

    .line 32
    :cond_1
    const-wide/16 v1, 0x0

    .line 33
    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    :goto_0
    :try_start_4
    iput-wide p1, p3, Lcom/ninja/engine/oOoOO000$OooO0Oo;->OooO0O0:J

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :catchall_1
    move-exception p1

    .line 40
    goto :goto_3

    .line 41
    :cond_2
    iget-wide v3, v0, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOOoo:J

    .line 42
    .line 43
    sub-long v5, v3, p1

    .line 44
    .line 45
    cmp-long p4, v5, v1

    .line 46
    .line 47
    if-ltz p4, :cond_3

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    move-wide p1, v3

    .line 51
    :goto_1
    iget-wide v3, p3, Lcom/ninja/engine/oOoOO000$OooO0Oo;->OooO0O0:J

    .line 52
    .line 53
    sub-long v3, p1, v3

    .line 54
    .line 55
    cmp-long p4, v3, v1

    .line 56
    .line 57
    if-lez p4, :cond_4

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_4
    :goto_2
    iget-wide p1, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOOoo:J

    .line 61
    .line 62
    iget-wide v3, p3, Lcom/ninja/engine/oOoOO000$OooO0Oo;->OooO0O0:J

    .line 63
    .line 64
    sub-long/2addr p1, v3

    .line 65
    cmp-long p4, p1, v1

    .line 66
    .line 67
    if-gez p4, :cond_5

    .line 68
    .line 69
    iput-wide v3, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOOoo:J

    .line 70
    .line 71
    :cond_5
    invoke-virtual {p3, p0}, Lcom/ninja/engine/ez;->OooO00o(Lcom/ninja/engine/fz;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 72
    .line 73
    .line 74
    :try_start_5
    monitor-exit p3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 75
    monitor-exit p0

    .line 76
    const/4 p1, 0x0

    .line 77
    return p1

    .line 78
    :goto_3
    :try_start_6
    monitor-exit p3

    .line 79
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 80
    :goto_4
    monitor-exit p0

    .line 81
    throw p1
.end method

.method public final OooOO0o(J)Z
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOOoo:J

    .line 2
    .line 3
    sub-long/2addr p1, v0

    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    cmp-long v2, p1, v0

    .line 7
    .line 8
    if-ltz v2, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oOoOO000$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOO0(Lcom/ninja/engine/oOoOO000$OooO0OO;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3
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
    const-string v1, "Delayed[nanos="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-wide v1, p0, Lcom/ninja/engine/oOoOO000$OooO0OO;->OooOOoo:J

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x5d

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method
