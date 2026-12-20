.class public final Lcom/ninja/engine/o00ooO0$OooO00o;
.super Lcom/ninja/engine/OooOo00;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Vk;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00ooO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OooOo00<",
        "TE;>;",
        "Lcom/ninja/engine/Vk<",
        "TE;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nArrayBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayBroadcastChannel.kt\nkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber\n+ 2 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,385:1\n17#2:386\n17#2:388\n17#2:389\n1#3:387\n*S KotlinDebug\n*F\n+ 1 ArrayBroadcastChannel.kt\nkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber\n*L\n233#1:386\n283#1:388\n312#1:389\n*E\n"
.end annotation


# instance fields
.field public final OooOo0O:Lcom/ninja/engine/o00ooO0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o00ooO0<",
            "TE;>;"
        }
    .end annotation
.end field

.field public final OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic _subHead:J
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00ooO0;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/o00ooO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o00ooO0<",
            "TE;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/OooOo00;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0O:Lcom/ninja/engine/o00ooO0;

    .line 6
    .line 7
    new-instance p1, Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    .line 9
    invoke-direct {p1}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 13
    .line 14
    const-wide/16 v0, 0x0

    .line 15
    .line 16
    iput-wide v0, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->_subHead:J

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public OooOooo()Z
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v1, "Should not be used"

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    throw v0
.end method

.method public Oooo000()Z
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v1, "Should not be used"

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    throw v0
.end method

.method public Oooo00o(Ljava/lang/Throwable;)Z
    .locals 3
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Oooo0oO;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0O:Lcom/ninja/engine/o00ooO0;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {v0, v2, p0, v1, v2}, Lcom/ninja/engine/o00ooO0;->o00O0O(Lcom/ninja/engine/o00ooO0;Lcom/ninja/engine/o00ooO0$OooO00o;Lcom/ninja/engine/o00ooO0$OooO00o;ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 17
    .line 18
    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0O:Lcom/ninja/engine/o00ooO0;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/ninja/engine/o00ooO0;->OoooOo0(Lcom/ninja/engine/o00ooO0;)J

    .line 22
    .line 23
    .line 24
    move-result-wide v1

    .line 25
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0Oo0oo(J)V

    .line 26
    .line 27
    .line 28
    sget-object v1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_0
    :goto_0
    return p1
.end method

.method public Oooooo()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OoooooO()Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0ooOOo()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0O:Lcom/ninja/engine/o00ooO0;

    .line 6
    .line 7
    invoke-static {v2}, Lcom/ninja/engine/o00ooO0;->OoooOo0(Lcom/ninja/engine/o00ooO0;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    cmp-long v4, v0, v2

    .line 12
    .line 13
    if-ltz v4, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return v0
.end method

.method public o00Ooo()Ljava/lang/Object;
    .locals 8
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0OOO0o()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    instance-of v2, v1, Lcom/ninja/engine/o0ooOO0O;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    sget-object v2, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

    .line 16
    .line 17
    if-eq v1, v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0ooOOo()J

    .line 20
    .line 21
    .line 22
    move-result-wide v4

    .line 23
    const-wide/16 v6, 0x1

    .line 24
    .line 25
    add-long/2addr v4, v6

    .line 26
    invoke-virtual {p0, v4, v5}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0Oo0oo(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v1

    .line 32
    goto :goto_3

    .line 33
    :cond_0
    const/4 v2, 0x0

    .line 34
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 35
    .line 36
    .line 37
    instance-of v0, v1, Lcom/ninja/engine/o0ooOO0O;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    move-object v0, v1

    .line 43
    check-cast v0, Lcom/ninja/engine/o0ooOO0O;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move-object v0, v4

    .line 47
    :goto_1
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget-object v0, v0, Lcom/ninja/engine/o0ooOO0O;->OooOo0O:Ljava/lang/Throwable;

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o00ooO0$OooO00o;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 52
    .line 53
    .line 54
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0ooOO0()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    move v3, v2

    .line 62
    :goto_2
    if-eqz v3, :cond_4

    .line 63
    .line 64
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0O:Lcom/ninja/engine/o00ooO0;

    .line 65
    .line 66
    const/4 v2, 0x3

    .line 67
    invoke-static {v0, v4, v4, v2, v4}, Lcom/ninja/engine/o00ooO0;->o00O0O(Lcom/ninja/engine/o00ooO0;Lcom/ninja/engine/o00ooO0$OooO00o;Lcom/ninja/engine/o00ooO0$OooO00o;ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_4
    return-object v1

    .line 71
    :goto_3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 72
    .line 73
    .line 74
    throw v1
.end method

.method public o00o0O(Lcom/ninja/engine/Mp;)Ljava/lang/Object;
    .locals 8
    .param p1    # Lcom/ninja/engine/Mp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Mp<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0OOO0o()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    instance-of v2, v1, Lcom/ninja/engine/o0ooOO0O;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    const/4 v4, 0x0

    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    sget-object v2, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

    .line 17
    .line 18
    if-eq v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {p1}, Lcom/ninja/engine/Mp;->OooOooo()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0Oo()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    goto :goto_3

    .line 33
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0ooOOo()J

    .line 34
    .line 35
    .line 36
    move-result-wide v4

    .line 37
    const-wide/16 v6, 0x1

    .line 38
    .line 39
    add-long/2addr v4, v6

    .line 40
    invoke-virtual {p0, v4, v5}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0Oo0oo(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    const/4 v4, 0x1

    .line 44
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 45
    .line 46
    .line 47
    instance-of p1, v1, Lcom/ninja/engine/o0ooOO0O;

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    move-object p1, v1

    .line 53
    check-cast p1, Lcom/ninja/engine/o0ooOO0O;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    move-object p1, v0

    .line 57
    :goto_1
    if-eqz p1, :cond_3

    .line 58
    .line 59
    iget-object p1, p1, Lcom/ninja/engine/o0ooOO0O;->OooOo0O:Ljava/lang/Throwable;

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o00ooO0$OooO00o;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 62
    .line 63
    .line 64
    :cond_3
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0ooOO0()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    move v3, v4

    .line 72
    :goto_2
    if-eqz v3, :cond_5

    .line 73
    .line 74
    iget-object p1, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0O:Lcom/ninja/engine/o00ooO0;

    .line 75
    .line 76
    const/4 v2, 0x3

    .line 77
    invoke-static {p1, v0, v0, v2, v0}, Lcom/ninja/engine/o00ooO0;->o00O0O(Lcom/ninja/engine/o00ooO0;Lcom/ninja/engine/o00ooO0$OooO00o;Lcom/ninja/engine/o00ooO0$OooO00o;ILjava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :cond_5
    return-object v1

    .line 81
    :goto_3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 82
    .line 83
    .line 84
    throw p1
.end method

.method public final o0OOO0o()Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0ooOOo()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0O:Lcom/ninja/engine/o00ooO0;

    .line 6
    .line 7
    invoke-virtual {v2}, Lcom/ninja/engine/Oooo0oO;->OooOOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0O:Lcom/ninja/engine/o00ooO0;

    .line 12
    .line 13
    invoke-static {v3}, Lcom/ninja/engine/o00ooO0;->OoooOo0(Lcom/ninja/engine/o00ooO0;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v3

    .line 17
    cmp-long v5, v0, v3

    .line 18
    .line 19
    if-ltz v5, :cond_1

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    sget-object v2, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

    .line 30
    .line 31
    :cond_0
    return-object v2

    .line 32
    :cond_1
    iget-object v2, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0O:Lcom/ninja/engine/o00ooO0;

    .line 33
    .line 34
    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o00ooO0;->OoooOOO(Lcom/ninja/engine/o00ooO0;J)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    return-object v1

    .line 45
    :cond_2
    return-object v0
.end method

.method public final o0Oo0oo(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->_subHead:J

    .line 2
    .line 3
    return-void
.end method

.method public final o0ooOO0()Z
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0ooOoO()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_5

    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->tryLock()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_5

    .line 16
    .line 17
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0OOO0o()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget-object v3, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    if-ne v1, v3, :cond_0

    .line 24
    .line 25
    :goto_1
    iget-object v1, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    :try_start_1
    instance-of v3, v1, Lcom/ninja/engine/o0ooOO0O;

    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    move-object v2, v1

    .line 36
    check-cast v2, Lcom/ninja/engine/o0ooOO0O;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    :goto_2
    iget-object v1, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 41
    .line 42
    .line 43
    goto :goto_4

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    goto :goto_3

    .line 46
    :cond_1
    :try_start_2
    invoke-virtual {p0}, Lcom/ninja/engine/OooOo00;->OoooOO0()Lcom/ninja/engine/Wk;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    if-nez v3, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    instance-of v4, v3, Lcom/ninja/engine/o0ooOO0O;

    .line 54
    .line 55
    if-eqz v4, :cond_3

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    invoke-interface {v3, v1, v2}, Lcom/ninja/engine/Wk;->OoooOoO(Ljava/lang/Object;Lcom/ninja/engine/OoO00$OooO0Oo;)Lcom/ninja/engine/dx;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-nez v2, :cond_4

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_4
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0ooOOo()J

    .line 66
    .line 67
    .line 68
    move-result-wide v4

    .line 69
    const-wide/16 v6, 0x1

    .line 70
    .line 71
    add-long/2addr v4, v6

    .line 72
    invoke-virtual {p0, v4, v5}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0Oo0oo(J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 78
    .line 79
    .line 80
    invoke-interface {v3, v1}, Lcom/ninja/engine/Wk;->OoooOoo(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    const/4 v0, 0x1

    .line 84
    goto :goto_0

    .line 85
    :goto_3
    iget-object v1, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 88
    .line 89
    .line 90
    throw v0

    .line 91
    :cond_5
    :goto_4
    if-eqz v2, :cond_6

    .line 92
    .line 93
    iget-object v1, v2, Lcom/ninja/engine/o0ooOO0O;->OooOo0O:Ljava/lang/Throwable;

    .line 94
    .line 95
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o00ooO0$OooO00o;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 96
    .line 97
    .line 98
    :cond_6
    return v0
.end method

.method public final o0ooOOo()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->_subHead:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final o0ooOoO()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0$OooO00o;->OoooooO()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0$OooO00o;->OooOo0O:Lcom/ninja/engine/o00ooO0;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/Oooo0oO;->OooOOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    return v1

    .line 24
    :cond_1
    const/4 v0, 0x1

    .line 25
    return v0
.end method
