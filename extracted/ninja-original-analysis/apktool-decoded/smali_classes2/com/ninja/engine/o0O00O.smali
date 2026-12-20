.class public Lcom/ninja/engine/o0O00O;
.super Lcom/ninja/engine/Iz;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0O00O$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooO:J

.field public static final OooO0oo:I = 0x10000

.field public static final OooOO0:J

.field public static OooOO0O:Lcom/ninja/engine/o0O00O;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# instance fields
.field public OooO0o:Lcom/ninja/engine/o0O00O;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public OooO0o0:Z

.field public OooO0oO:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    const-wide/16 v1, 0x3c

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    sput-wide v0, Lcom/ninja/engine/o0O00O;->OooO:J

    .line 10
    .line 11
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 12
    .line 13
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    sput-wide v0, Lcom/ninja/engine/o0O00O;->OooOO0:J

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Iz;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooOO0o()Lcom/ninja/engine/o0O00O;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o0O00O;->OooOO0O:Lcom/ninja/engine/o0O00O;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 4
    .line 5
    const-class v1, Lcom/ninja/engine/o0O00O;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 9
    .line 10
    .line 11
    move-result-wide v3

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    sget-wide v5, Lcom/ninja/engine/o0O00O;->OooO:J

    .line 15
    .line 16
    invoke-virtual {v1, v5, v6}, Ljava/lang/Object;->wait(J)V

    .line 17
    .line 18
    .line 19
    sget-object v0, Lcom/ninja/engine/o0O00O;->OooOO0O:Lcom/ninja/engine/o0O00O;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    sub-long/2addr v0, v3

    .line 30
    sget-wide v3, Lcom/ninja/engine/o0O00O;->OooOO0:J

    .line 31
    .line 32
    cmp-long v5, v0, v3

    .line 33
    .line 34
    if-ltz v5, :cond_0

    .line 35
    .line 36
    sget-object v2, Lcom/ninja/engine/o0O00O;->OooOO0O:Lcom/ninja/engine/o0O00O;

    .line 37
    .line 38
    :cond_0
    return-object v2

    .line 39
    :cond_1
    invoke-virtual {v0, v3, v4}, Lcom/ninja/engine/o0O00O;->OooOOoo(J)J

    .line 40
    .line 41
    .line 42
    move-result-wide v3

    .line 43
    const-wide/16 v5, 0x0

    .line 44
    .line 45
    cmp-long v7, v3, v5

    .line 46
    .line 47
    if-lez v7, :cond_2

    .line 48
    .line 49
    const-wide/32 v5, 0xf4240

    .line 50
    .line 51
    .line 52
    div-long v7, v3, v5

    .line 53
    .line 54
    mul-long v5, v5, v7

    .line 55
    .line 56
    sub-long/2addr v3, v5

    .line 57
    long-to-int v0, v3

    .line 58
    invoke-virtual {v1, v7, v8, v0}, Ljava/lang/Object;->wait(JI)V

    .line 59
    .line 60
    .line 61
    return-object v2

    .line 62
    :cond_2
    sget-object v1, Lcom/ninja/engine/o0O00O;->OooOO0O:Lcom/ninja/engine/o0O00O;

    .line 63
    .line 64
    iget-object v3, v0, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 65
    .line 66
    iput-object v3, v1, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 67
    .line 68
    iput-object v2, v0, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 69
    .line 70
    return-object v0
.end method

.method public static declared-synchronized OooOOO0(Lcom/ninja/engine/o0O00O;)Z
    .locals 3

    .line 1
    const-class v0, Lcom/ninja/engine/o0O00O;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/ninja/engine/o0O00O;->OooOO0O:Lcom/ninja/engine/o0O00O;

    .line 5
    .line 6
    :goto_0
    if-eqz v1, :cond_1

    .line 7
    .line 8
    iget-object v2, v1, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 9
    .line 10
    if-ne v2, p0, :cond_0

    .line 11
    .line 12
    iget-object v2, p0, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 13
    .line 14
    iput-object v2, v1, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-object v1, p0, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    monitor-exit v0

    .line 20
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    move-object v1, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    monitor-exit v0

    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :goto_1
    monitor-exit v0

    .line 30
    throw p0
.end method

.method public static declared-synchronized OooOo00(Lcom/ninja/engine/o0O00O;JZ)V
    .locals 6

    .line 1
    const-class v0, Lcom/ninja/engine/o0O00O;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/ninja/engine/o0O00O;->OooOO0O:Lcom/ninja/engine/o0O00O;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lcom/ninja/engine/o0O00O;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/ninja/engine/o0O00O;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lcom/ninja/engine/o0O00O;->OooOO0O:Lcom/ninja/engine/o0O00O;

    .line 14
    .line 15
    new-instance v1, Lcom/ninja/engine/o0O00O$OooO0OO;

    .line 16
    .line 17
    invoke-direct {v1}, Lcom/ninja/engine/o0O00O$OooO0OO;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    goto :goto_5

    .line 26
    :cond_0
    :goto_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 27
    .line 28
    .line 29
    move-result-wide v1

    .line 30
    const-wide/16 v3, 0x0

    .line 31
    .line 32
    cmp-long v5, p1, v3

    .line 33
    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    if-eqz p3, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/ninja/engine/Iz;->OooO0Oo()J

    .line 39
    .line 40
    .line 41
    move-result-wide v3

    .line 42
    sub-long/2addr v3, v1

    .line 43
    invoke-static {p1, p2, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 44
    .line 45
    .line 46
    move-result-wide p1

    .line 47
    :goto_1
    add-long/2addr p1, v1

    .line 48
    iput-wide p1, p0, Lcom/ninja/engine/o0O00O;->OooO0oO:J

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_1
    if-eqz v5, :cond_2

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    if-eqz p3, :cond_6

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/ninja/engine/Iz;->OooO0Oo()J

    .line 57
    .line 58
    .line 59
    move-result-wide p1

    .line 60
    iput-wide p1, p0, Lcom/ninja/engine/o0O00O;->OooO0oO:J

    .line 61
    .line 62
    :goto_2
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/o0O00O;->OooOOoo(J)J

    .line 63
    .line 64
    .line 65
    move-result-wide p1

    .line 66
    sget-object p3, Lcom/ninja/engine/o0O00O;->OooOO0O:Lcom/ninja/engine/o0O00O;

    .line 67
    .line 68
    :goto_3
    iget-object v3, p3, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 69
    .line 70
    if-eqz v3, :cond_4

    .line 71
    .line 72
    invoke-virtual {v3, v1, v2}, Lcom/ninja/engine/o0O00O;->OooOOoo(J)J

    .line 73
    .line 74
    .line 75
    move-result-wide v3

    .line 76
    cmp-long v5, p1, v3

    .line 77
    .line 78
    if-gez v5, :cond_3

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_3
    iget-object p3, p3, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_4
    :goto_4
    iget-object p1, p3, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 85
    .line 86
    iput-object p1, p0, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 87
    .line 88
    iput-object p0, p3, Lcom/ninja/engine/o0O00O;->OooO0o:Lcom/ninja/engine/o0O00O;

    .line 89
    .line 90
    sget-object p0, Lcom/ninja/engine/o0O00O;->OooOO0O:Lcom/ninja/engine/o0O00O;

    .line 91
    .line 92
    if-ne p3, p0, :cond_5

    .line 93
    .line 94
    const-class p0, Lcom/ninja/engine/o0O00O;

    .line 95
    .line 96
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    .line 99
    :cond_5
    monitor-exit v0

    .line 100
    return-void

    .line 101
    :cond_6
    :try_start_1
    new-instance p0, Ljava/lang/AssertionError;

    .line 102
    .line 103
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 104
    .line 105
    .line 106
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    :goto_5
    monitor-exit v0

    .line 108
    throw p0
.end method


# virtual methods
.method public final OooOOO()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0O00O;->OooO0o0:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/Iz;->OooOO0()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/Iz;->OooO0o()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const-wide/16 v3, 0x0

    .line 14
    .line 15
    cmp-long v5, v0, v3

    .line 16
    .line 17
    if-nez v5, :cond_0

    .line 18
    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    const/4 v3, 0x1

    .line 23
    iput-boolean v3, p0, Lcom/ninja/engine/o0O00O;->OooO0o0:Z

    .line 24
    .line 25
    invoke-static {p0, v0, v1, v2}, Lcom/ninja/engine/o0O00O;->OooOo00(Lcom/ninja/engine/o0O00O;JZ)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string v1, "Unbalanced enter/exit"

    .line 32
    .line 33
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v0
.end method

.method public final OooOOOO(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O00O;->OooOOo0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O00O;->OooOOo(Ljava/io/IOException;)Ljava/io/IOException;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final OooOOOo(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O00O;->OooOOo0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O00O;->OooOOo(Ljava/io/IOException;)Ljava/io/IOException;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    throw p1

    .line 16
    :cond_1
    :goto_0
    return-void
.end method

.method public OooOOo(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2
    .param p1    # Ljava/io/IOException;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    new-instance v0, Ljava/io/InterruptedIOException;

    .line 2
    .line 3
    const-string v1, "timeout"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-object v0
.end method

.method public final OooOOo0()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0O00O;->OooO0o0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iput-boolean v1, p0, Lcom/ninja/engine/o0O00O;->OooO0o0:Z

    .line 8
    .line 9
    invoke-static {p0}, Lcom/ninja/engine/o0O00O;->OooOOO0(Lcom/ninja/engine/o0O00O;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final OooOOoo(J)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0O00O;->OooO0oO:J

    .line 2
    .line 3
    sub-long/2addr v0, p1

    .line 4
    return-wide v0
.end method

.method public final OooOo0(Lcom/ninja/engine/xt;)Lcom/ninja/engine/xt;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0O00O$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/o0O00O$OooO00o;-><init>(Lcom/ninja/engine/o0O00O;Lcom/ninja/engine/xt;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final OooOo0O(Lcom/ninja/engine/du;)Lcom/ninja/engine/du;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0O00O$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/o0O00O$OooO0O0;-><init>(Lcom/ninja/engine/o0O00O;Lcom/ninja/engine/du;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooOo0o()V
    .locals 0

    .line 1
    return-void
.end method
