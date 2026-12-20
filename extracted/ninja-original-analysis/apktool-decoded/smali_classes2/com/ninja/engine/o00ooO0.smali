.class public final Lcom/ninja/engine/o00ooO0;
.super Lcom/ninja/engine/Oooo0oO;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0Oo0OOO;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o00ooO0$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Oooo0oO<",
        "TE;>;",
        "Lcom/ninja/engine/o0Oo0OOO<",
        "TE;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nArrayBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayBroadcastChannel.kt\nkotlinx/coroutines/channels/ArrayBroadcastChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n*L\n1#1,385:1\n1#2:386\n17#3:387\n17#3:388\n17#3:389\n*S KotlinDebug\n*F\n+ 1 ArrayBroadcastChannel.kt\nkotlinx/coroutines/channels/ArrayBroadcastChannel\n*L\n100#1:387\n117#1:388\n152#1:389\n*E\n"
.end annotation


# instance fields
.field public final OooOo:[Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooOo0O:I

.field public final OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooOoO0:Ljava/util/List;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/o00ooO0$OooO00o<",
            "TE;>;>;"
        }
    .end annotation
.end field

.field private volatile synthetic _head:J
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic _size:I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic _tail:J
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/Oooo0oO;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 3
    .line 4
    .line 5
    iput p1, p0, Lcom/ninja/engine/o00ooO0;->OooOo0O:I

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-lt p1, v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/ninja/engine/o00ooO0;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 16
    .line 17
    new-array p1, p1, [Ljava/lang/Object;

    .line 18
    .line 19
    iput-object p1, p0, Lcom/ninja/engine/o00ooO0;->OooOo:[Ljava/lang/Object;

    .line 20
    .line 21
    const-wide/16 v0, 0x0

    .line 22
    .line 23
    iput-wide v0, p0, Lcom/ninja/engine/o00ooO0;->_head:J

    .line 24
    .line 25
    iput-wide v0, p0, Lcom/ninja/engine/o00ooO0;->_tail:J

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    iput p1, p0, Lcom/ninja/engine/o00ooO0;->_size:I

    .line 29
    .line 30
    invoke-static {}, Lcom/ninja/engine/ooOOo0;->OooO0Oo()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/ninja/engine/o00ooO0;->OooOoO0:Ljava/util/List;

    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v1, "ArrayBroadcastChannel capacity must be at least 1, but "

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string p1, " was specified"

    .line 51
    .line 52
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw v0
.end method

.method public static final synthetic OoooOOO(Lcom/ninja/engine/o00ooO0;J)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o00ooO0;->Ooooo0o(J)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic OoooOo0(Lcom/ninja/engine/o00ooO0;)J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0;->Oooooo()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method private final OooooOo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooO0;->_size:I

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic Oooooo0()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic o00O0O(Lcom/ninja/engine/o00ooO0;Lcom/ninja/engine/o00ooO0$OooO00o;Lcom/ninja/engine/o00ooO0$OooO00o;ILjava/lang/Object;)V
    .locals 1

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    move-object p2, v0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o00ooO0;->ooOO(Lcom/ninja/engine/o00ooO0$OooO00o;Lcom/ninja/engine/o00ooO0$OooO00o;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public synthetic OooO0OO(Ljava/lang/Throwable;)Z
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o00ooO0;->OoooOoO(Ljava/lang/Throwable;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public OooO0Oo(Ljava/util/concurrent/CancellationException;)V
    .locals 0
    .param p1    # Ljava/util/concurrent/CancellationException;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o00ooO0;->OoooOoO(Ljava/lang/Throwable;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooOOO()Ljava/lang/String;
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
    const-string v1, "(buffer:capacity="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/o00ooO0;->OooOo:[Ljava/lang/Object;

    .line 12
    .line 13
    array-length v1, v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, ",size="

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/ninja/engine/o00ooO0;->OooooOo()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const/16 v1, 0x29

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0
.end method

.method public OooOooo()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public Oooo000()Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o00ooO0;->OooooOo()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/ninja/engine/o00ooO0;->OooOo0O:I

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public Oooo00o(Ljava/lang/Throwable;)Z
    .locals 0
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
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0;->OoooOoo()V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1
.end method

.method public Oooo0O0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 7
    .line 8
    .line 9
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 13
    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_0
    :try_start_1
    invoke-direct {p0}, Lcom/ninja/engine/o00ooO0;->OooooOo()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget v2, p0, Lcom/ninja/engine/o00ooO0;->OooOo0O:I

    .line 21
    .line 22
    if-lt v1, v2, :cond_1

    .line 23
    .line 24
    sget-object p1, Lcom/ninja/engine/OooOo0;->OooO0o0:Lcom/ninja/engine/dx;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 27
    .line 28
    .line 29
    return-object p1

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :try_start_2
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0;->Oooooo()J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    iget-object v4, p0, Lcom/ninja/engine/o00ooO0;->OooOo:[Ljava/lang/Object;

    .line 37
    .line 38
    iget v5, p0, Lcom/ninja/engine/o00ooO0;->OooOo0O:I

    .line 39
    .line 40
    int-to-long v5, v5

    .line 41
    rem-long v5, v2, v5

    .line 42
    .line 43
    long-to-int v6, v5

    .line 44
    aput-object p1, v4, v6

    .line 45
    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o00ooO0;->Ooooooo(I)V

    .line 49
    .line 50
    .line 51
    const-wide/16 v4, 0x1

    .line 52
    .line 53
    add-long/2addr v2, v4

    .line 54
    invoke-virtual {p0, v2, v3}, Lcom/ninja/engine/o00ooO0;->o0OoOo0(J)V

    .line 55
    .line 56
    .line 57
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0;->OoooOoo()V

    .line 63
    .line 64
    .line 65
    sget-object p1, Lcom/ninja/engine/OooOo0;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 66
    .line 67
    return-object p1

    .line 68
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 69
    .line 70
    .line 71
    throw p1
.end method

.method public Oooo0OO(Ljava/lang/Object;Lcom/ninja/engine/Mp;)Ljava/lang/Object;
    .locals 6
    .param p2    # Lcom/ninja/engine/Mp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/Mp<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 7
    .line 8
    .line 9
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 13
    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_0
    :try_start_1
    invoke-direct {p0}, Lcom/ninja/engine/o00ooO0;->OooooOo()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget v2, p0, Lcom/ninja/engine/o00ooO0;->OooOo0O:I

    .line 21
    .line 22
    if-lt v1, v2, :cond_1

    .line 23
    .line 24
    sget-object p1, Lcom/ninja/engine/OooOo0;->OooO0o0:Lcom/ninja/engine/dx;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 27
    .line 28
    .line 29
    return-object p1

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :try_start_2
    invoke-interface {p2}, Lcom/ninja/engine/Mp;->OooOooo()Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-nez p2, :cond_2

    .line 37
    .line 38
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0Oo()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 42
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 43
    .line 44
    .line 45
    return-object p1

    .line 46
    :cond_2
    :try_start_3
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0;->Oooooo()J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    iget-object p2, p0, Lcom/ninja/engine/o00ooO0;->OooOo:[Ljava/lang/Object;

    .line 51
    .line 52
    iget v4, p0, Lcom/ninja/engine/o00ooO0;->OooOo0O:I

    .line 53
    .line 54
    int-to-long v4, v4

    .line 55
    rem-long v4, v2, v4

    .line 56
    .line 57
    long-to-int v5, v4

    .line 58
    aput-object p1, p2, v5

    .line 59
    .line 60
    add-int/lit8 v1, v1, 0x1

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o00ooO0;->Ooooooo(I)V

    .line 63
    .line 64
    .line 65
    const-wide/16 p1, 0x1

    .line 66
    .line 67
    add-long/2addr v2, p1

    .line 68
    invoke-virtual {p0, v2, v3}, Lcom/ninja/engine/o00ooO0;->o0OoOo0(J)V

    .line 69
    .line 70
    .line 71
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 72
    .line 73
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0;->OoooOoo()V

    .line 77
    .line 78
    .line 79
    sget-object p1, Lcom/ninja/engine/OooOo0;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 80
    .line 81
    return-object p1

    .line 82
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 83
    .line 84
    .line 85
    throw p1
.end method

.method public Oooo0o0()Lcom/ninja/engine/Vk;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Vk<",
            "TE;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00ooO0$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o00ooO0$OooO00o;-><init>(Lcom/ninja/engine/o00ooO0;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-static {p0, v0, v1, v2, v1}, Lcom/ninja/engine/o00ooO0;->o00O0O(Lcom/ninja/engine/o00ooO0;Lcom/ninja/engine/o00ooO0$OooO00o;Lcom/ninja/engine/o00ooO0$OooO00o;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final OoooOoO(Ljava/lang/Throwable;)Z
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o00ooO0;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/ninja/engine/o00ooO0;->OooOoO0:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/ninja/engine/o00ooO0$OooO00o;

    .line 22
    .line 23
    invoke-virtual {v2, p1}, Lcom/ninja/engine/OooOo00;->Ooooo00(Ljava/lang/Throwable;)Z

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return v0
.end method

.method public final OoooOoo()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0;->OooOoO0:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lcom/ninja/engine/o00ooO0$OooO00o;

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0ooOO0()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x1

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    :cond_0
    const/4 v2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    if-nez v1, :cond_2

    .line 32
    .line 33
    if-nez v2, :cond_3

    .line 34
    .line 35
    :cond_2
    const/4 v0, 0x3

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-static {p0, v1, v1, v0, v1}, Lcom/ninja/engine/o00ooO0;->o00O0O(Lcom/ninja/engine/o00ooO0;Lcom/ninja/engine/o00ooO0$OooO00o;Lcom/ninja/engine/o00ooO0$OooO00o;ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :cond_3
    return-void
.end method

.method public final Ooooo00()J
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0;->OooOoO0:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-wide v1, 0x7fffffffffffffffL

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Lcom/ninja/engine/o00ooO0$OooO00o;

    .line 23
    .line 24
    invoke-virtual {v3}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0ooOOo()J

    .line 25
    .line 26
    .line 27
    move-result-wide v3

    .line 28
    invoke-static {v1, v2, v3, v4}, Lcom/ninja/engine/Ck;->OooOoo(JJ)J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-wide v1
.end method

.method public final Ooooo0o(J)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0;->OooOo:[Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o00ooO0;->OooOo0O:I

    .line 4
    .line 5
    int-to-long v1, v1

    .line 6
    rem-long/2addr p1, v1

    .line 7
    long-to-int p2, p1

    .line 8
    aget-object p1, v0, p2

    .line 9
    .line 10
    return-object p1
.end method

.method public final OooooO0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooO0;->OooOo0O:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooooOO()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o00ooO0;->_head:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final Oooooo()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o00ooO0;->_tail:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final OoooooO(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/ninja/engine/o00ooO0;->_head:J

    .line 2
    .line 3
    return-void
.end method

.method public final Ooooooo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/o00ooO0;->_size:I

    .line 2
    .line 3
    return-void
.end method

.method public final o0OoOo0(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/ninja/engine/o00ooO0;->_tail:J

    .line 2
    .line 3
    return-void
.end method

.method public final ooOO(Lcom/ninja/engine/o00ooO0$OooO00o;Lcom/ninja/engine/o00ooO0$OooO00o;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o00ooO0$OooO00o<",
            "TE;>;",
            "Lcom/ninja/engine/o00ooO0$OooO00o<",
            "TE;>;)V"
        }
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0;->OooOo0o:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0;->Oooooo()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    invoke-virtual {p1, v1, v2}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0Oo0oo(J)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/o00ooO0;->OooOoO0:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Lcom/ninja/engine/o00ooO0;->OooOoO0:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :cond_0
    if-eqz p2, :cond_1

    .line 36
    .line 37
    :try_start_1
    iget-object p1, p0, Lcom/ninja/engine/o00ooO0;->OooOoO0:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {p1, p2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0;->OooooOO()J

    .line 43
    .line 44
    .line 45
    move-result-wide v1

    .line 46
    invoke-virtual {p2}, Lcom/ninja/engine/o00ooO0$OooO00o;->o0ooOOo()J

    .line 47
    .line 48
    .line 49
    move-result-wide p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    cmp-long v3, v1, p1

    .line 51
    .line 52
    if-eqz v3, :cond_1

    .line 53
    .line 54
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    :try_start_2
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0;->Ooooo00()J

    .line 59
    .line 60
    .line 61
    move-result-wide p1

    .line 62
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0;->Oooooo()J

    .line 63
    .line 64
    .line 65
    move-result-wide v1

    .line 66
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0;->OooooOO()J

    .line 67
    .line 68
    .line 69
    move-result-wide v3

    .line 70
    invoke-static {p1, p2, v1, v2}, Lcom/ninja/engine/Ck;->OooOoo(JJ)J

    .line 71
    .line 72
    .line 73
    move-result-wide p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 74
    cmp-long v5, p1, v3

    .line 75
    .line 76
    if-gtz v5, :cond_2

    .line 77
    .line 78
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_2
    :try_start_3
    invoke-direct {p0}, Lcom/ninja/engine/o00ooO0;->OooooOo()I

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    :goto_1
    cmp-long v6, v3, p1

    .line 87
    .line 88
    if-gez v6, :cond_7

    .line 89
    .line 90
    iget-object v6, p0, Lcom/ninja/engine/o00ooO0;->OooOo:[Ljava/lang/Object;

    .line 91
    .line 92
    iget v7, p0, Lcom/ninja/engine/o00ooO0;->OooOo0O:I

    .line 93
    .line 94
    int-to-long v8, v7

    .line 95
    rem-long v8, v3, v8

    .line 96
    .line 97
    long-to-int v9, v8

    .line 98
    const/4 v8, 0x0

    .line 99
    aput-object v8, v6, v9

    .line 100
    .line 101
    if-lt v5, v7, :cond_3

    .line 102
    .line 103
    const/4 v6, 0x1

    .line 104
    goto :goto_2

    .line 105
    :cond_3
    const/4 v6, 0x0

    .line 106
    :goto_2
    const-wide/16 v9, 0x1

    .line 107
    .line 108
    add-long/2addr v3, v9

    .line 109
    invoke-virtual {p0, v3, v4}, Lcom/ninja/engine/o00ooO0;->OoooooO(J)V

    .line 110
    .line 111
    .line 112
    add-int/lit8 v7, v5, -0x1

    .line 113
    .line 114
    invoke-virtual {p0, v7}, Lcom/ninja/engine/o00ooO0;->Ooooooo(I)V

    .line 115
    .line 116
    .line 117
    if-eqz v6, :cond_6

    .line 118
    .line 119
    :cond_4
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->o000oOoO()Lcom/ninja/engine/Vp;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    if-nez v6, :cond_5

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_5
    instance-of v11, v6, Lcom/ninja/engine/o0ooOO0O;

    .line 127
    .line 128
    if-nez v11, :cond_6

    .line 129
    .line 130
    invoke-static {v6}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v6, v8}, Lcom/ninja/engine/Vp;->o0000OOO(Lcom/ninja/engine/OoO00$OooO0Oo;)Lcom/ninja/engine/dx;

    .line 134
    .line 135
    .line 136
    move-result-object v11

    .line 137
    if-eqz v11, :cond_4

    .line 138
    .line 139
    iget-object p1, p0, Lcom/ninja/engine/o00ooO0;->OooOo:[Ljava/lang/Object;

    .line 140
    .line 141
    iget p2, p0, Lcom/ninja/engine/o00ooO0;->OooOo0O:I

    .line 142
    .line 143
    int-to-long v3, p2

    .line 144
    rem-long v3, v1, v3

    .line 145
    .line 146
    long-to-int p2, v3

    .line 147
    invoke-virtual {v6}, Lcom/ninja/engine/Vp;->o0000OO0()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    aput-object v3, p1, p2

    .line 152
    .line 153
    invoke-virtual {p0, v5}, Lcom/ninja/engine/o00ooO0;->Ooooooo(I)V

    .line 154
    .line 155
    .line 156
    add-long/2addr v1, v9

    .line 157
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/o00ooO0;->o0OoOo0(J)V

    .line 158
    .line 159
    .line 160
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 161
    .line 162
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v6}, Lcom/ninja/engine/Vp;->o0000O()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Lcom/ninja/engine/o00ooO0;->OoooOoo()V

    .line 169
    .line 170
    .line 171
    move-object p1, v8

    .line 172
    move-object p2, p1

    .line 173
    goto/16 :goto_0

    .line 174
    .line 175
    :cond_6
    :goto_3
    move v5, v7

    .line 176
    goto :goto_1

    .line 177
    :cond_7
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :goto_4
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 182
    .line 183
    .line 184
    throw p1
.end method
