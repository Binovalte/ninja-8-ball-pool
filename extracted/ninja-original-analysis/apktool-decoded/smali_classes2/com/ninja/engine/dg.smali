.class public final Lcom/ninja/engine/dg;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/dg$OooO0O0;,
        Lcom/ninja/engine/dg$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO00o:J

.field public final OooO0O0:Lcom/ninja/engine/o0Oo0Oo;

.field public OooO0OO:Z

.field public OooO0Oo:Z

.field public final OooO0o:Lcom/ninja/engine/du;

.field public final OooO0o0:Lcom/ninja/engine/xt;

.field public OooO0oO:Lcom/ninja/engine/xt;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(J)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/o0Oo0Oo;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/ninja/engine/o0Oo0Oo;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/dg;->OooO0O0:Lcom/ninja/engine/o0Oo0Oo;

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/dg$OooO00o;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/ninja/engine/dg$OooO00o;-><init>(Lcom/ninja/engine/dg;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/dg;->OooO0o0:Lcom/ninja/engine/xt;

    .line 17
    .line 18
    new-instance v0, Lcom/ninja/engine/dg$OooO0O0;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/ninja/engine/dg$OooO0O0;-><init>(Lcom/ninja/engine/dg;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/ninja/engine/dg;->OooO0o:Lcom/ninja/engine/du;

    .line 24
    .line 25
    const-wide/16 v0, 0x1

    .line 26
    .line 27
    cmp-long v2, p1, v0

    .line 28
    .line 29
    if-ltz v2, :cond_0

    .line 30
    .line 31
    iput-wide p1, p0, Lcom/ninja/engine/dg;->OooO00o:J

    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 35
    .line 36
    new-instance v1, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v2, "maxBufferSize < 1: "

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw v0
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/dg;)Lcom/ninja/engine/xt;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/dg;->OooO0oO:Lcom/ninja/engine/xt;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public OooO0O0(Lcom/ninja/engine/xt;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/dg;->OooO0O0:Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/dg;->OooO0oO:Lcom/ninja/engine/xt;

    .line 5
    .line 6
    if-nez v1, :cond_2

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/dg;->OooO0O0:Lcom/ninja/engine/o0Oo0Oo;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/ninja/engine/o0Oo0Oo;->Oooo00O()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iput-boolean v2, p0, Lcom/ninja/engine/dg;->OooO0Oo:Z

    .line 18
    .line 19
    iput-object p1, p0, Lcom/ninja/engine/dg;->OooO0oO:Lcom/ninja/engine/xt;

    .line 20
    .line 21
    monitor-exit v0

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_2

    .line 25
    :cond_0
    iget-boolean v1, p0, Lcom/ninja/engine/dg;->OooO0OO:Z

    .line 26
    .line 27
    new-instance v3, Lcom/ninja/engine/o0Oo0Oo;

    .line 28
    .line 29
    invoke-direct {v3}, Lcom/ninja/engine/o0Oo0Oo;-><init>()V

    .line 30
    .line 31
    .line 32
    iget-object v4, p0, Lcom/ninja/engine/dg;->OooO0O0:Lcom/ninja/engine/o0Oo0Oo;

    .line 33
    .line 34
    iget-wide v5, v4, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 35
    .line 36
    invoke-virtual {v3, v4, v5, v6}, Lcom/ninja/engine/o0Oo0Oo;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 37
    .line 38
    .line 39
    iget-object v4, p0, Lcom/ninja/engine/dg;->OooO0O0:Lcom/ninja/engine/o0Oo0Oo;

    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/lang/Object;->notifyAll()V

    .line 42
    .line 43
    .line 44
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    :try_start_1
    iget-wide v4, v3, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 46
    .line 47
    invoke-interface {p1, v3, v4, v5}, Lcom/ninja/engine/xt;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 48
    .line 49
    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    invoke-interface {p1}, Lcom/ninja/engine/xt;->close()V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_1
    move-exception p1

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    invoke-interface {p1}, Lcom/ninja/engine/xt;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :goto_1
    iget-object v1, p0, Lcom/ninja/engine/dg;->OooO0O0:Lcom/ninja/engine/o0Oo0Oo;

    .line 63
    .line 64
    monitor-enter v1

    .line 65
    :try_start_2
    iput-boolean v2, p0, Lcom/ninja/engine/dg;->OooO0Oo:Z

    .line 66
    .line 67
    iget-object v0, p0, Lcom/ninja/engine/dg;->OooO0O0:Lcom/ninja/engine/o0Oo0Oo;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 70
    .line 71
    .line 72
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 73
    throw p1

    .line 74
    :catchall_2
    move-exception p1

    .line 75
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 76
    throw p1

    .line 77
    :cond_2
    :try_start_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    const-string v1, "sink already folded"

    .line 80
    .line 81
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1

    .line 85
    :goto_2
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 86
    throw p1
.end method

.method public final OooO0OO()Lcom/ninja/engine/xt;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dg;->OooO0o0:Lcom/ninja/engine/xt;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0Oo()Lcom/ninja/engine/du;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dg;->OooO0o:Lcom/ninja/engine/du;

    .line 2
    .line 3
    return-object v0
.end method
