.class public Lcom/ninja/engine/o00ooO0o;
.super Lcom/ninja/engine/OooOo00;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o00ooO0o$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OooOo00<",
        "TE;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nArrayChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayChannel.kt\nkotlinx/coroutines/channels/ArrayChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n*L\n1#1,308:1\n1#2:309\n17#3:310\n17#3:311\n17#3:312\n17#3:313\n17#3:314\n17#3:315\n17#3:316\n17#3:317\n17#3:318\n*S KotlinDebug\n*F\n+ 1 ArrayChannel.kt\nkotlinx/coroutines/channels/ArrayChannel\n*L\n52#1:310\n53#1:311\n58#1:312\n90#1:313\n129#1:314\n181#1:315\n221#1:316\n277#1:317\n286#1:318\n*E\n"
.end annotation


# instance fields
.field public final OooOo:Ljava/util/concurrent/locks/ReentrantLock;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooOo0O:I

.field public final OooOo0o:Lcom/ninja/engine/o0Oo0oOo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooOoO:I

.field public OooOoO0:[Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic size:I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILcom/ninja/engine/o0Oo0oOo;Lcom/ninja/engine/oo0OO00;)V
    .locals 6
    .param p2    # Lcom/ninja/engine/o0Oo0oOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/ninja/engine/o0Oo0oOo;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TE;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p3}, Lcom/ninja/engine/OooOo00;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/ninja/engine/o00ooO0o;->OooOo0O:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/o00ooO0o;->OooOo0o:Lcom/ninja/engine/o0Oo0oOo;

    .line 7
    .line 8
    const/4 p2, 0x1

    .line 9
    if-lt p1, p2, :cond_0

    .line 10
    .line 11
    new-instance p2, Ljava/util/concurrent/locks/ReentrantLock;

    .line 12
    .line 13
    invoke-direct {p2}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lcom/ninja/engine/o00ooO0o;->OooOo:Ljava/util/concurrent/locks/ReentrantLock;

    .line 17
    .line 18
    const/16 p2, 0x8

    .line 19
    .line 20
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    new-array p1, p1, [Ljava/lang/Object;

    .line 25
    .line 26
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0OO:Lcom/ninja/engine/dx;

    .line 27
    .line 28
    const/4 v4, 0x6

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    move-object v0, p1

    .line 33
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/o0OoOoOo;->o000o00O([Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    iput p1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string p3, "ArrayChannel capacity must be at least 1, but "

    .line 48
    .line 49
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p1, " was specified"

    .line 56
    .line 57
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p2
.end method

.method private final o0ooOOo(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    if-lt p1, v1, :cond_1

    .line 5
    .line 6
    array-length v0, v0

    .line 7
    mul-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOo0O:I

    .line 10
    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    new-array v1, v0, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    if-ge v3, p1, :cond_0

    .line 20
    .line 21
    iget-object v4, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 22
    .line 23
    iget v5, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 24
    .line 25
    add-int/2addr v5, v3

    .line 26
    array-length v6, v4

    .line 27
    rem-int/2addr v5, v6

    .line 28
    aget-object v4, v4, v5

    .line 29
    .line 30
    aput-object v4, v1, v3

    .line 31
    .line 32
    add-int/lit8 v3, v3, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    sget-object v3, Lcom/ninja/engine/OooOo0;->OooO0OO:Lcom/ninja/engine/dx;

    .line 36
    .line 37
    invoke-static {v1, v3, p1, v0}, Lcom/ninja/engine/o0OoOoOo;->o000Oo0o([Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 38
    .line 39
    .line 40
    iput-object v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 41
    .line 42
    iput v2, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 43
    .line 44
    :cond_1
    return-void
.end method


# virtual methods
.method public OooO0oO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOo:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-super {p0}, Lcom/ninja/engine/OooOo00;->OooO0oO()Z

    .line 7
    .line 8
    .line 9
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 16
    .line 17
    .line 18
    throw v1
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
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOo0O:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ",size="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 v1, 0x29

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method public OooOOO0(Lcom/ninja/engine/Vp;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lcom/ninja/engine/Vp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOo:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-super {p0, p1}, Lcom/ninja/engine/Oooo0oO;->OooOOO0(Lcom/ninja/engine/Vp;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 11
    .line 12
    .line 13
    return-object p1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public final OooOooo()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final Oooo000()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOo0O:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOo0o:Lcom/ninja/engine/o0Oo0oOo;

    .line 8
    .line 9
    sget-object v1, Lcom/ninja/engine/o0Oo0oOo;->OooOOoo:Lcom/ninja/engine/o0Oo0oOo;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public Oooo0O0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOo:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 9
    .line 10
    .line 11
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 15
    .line 16
    .line 17
    return-object v2

    .line 18
    :cond_0
    :try_start_1
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o00ooO0o;->o0ooOoO(I)Lcom/ninja/engine/dx;

    .line 19
    .line 20
    .line 21
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 25
    .line 26
    .line 27
    return-object v2

    .line 28
    :cond_1
    if-nez v1, :cond_5

    .line 29
    .line 30
    :cond_2
    :try_start_2
    invoke-virtual {p0}, Lcom/ninja/engine/OooOo00;->OoooOO0()Lcom/ninja/engine/Wk;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    if-nez v2, :cond_3

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    instance-of v3, v2, Lcom/ninja/engine/o0ooOO0O;

    .line 38
    .line 39
    if-eqz v3, :cond_4

    .line 40
    .line 41
    iput v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 44
    .line 45
    .line 46
    return-object v2

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto :goto_1

    .line 49
    :cond_4
    :try_start_3
    invoke-static {v2}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-interface {v2, p1, v3}, Lcom/ninja/engine/Wk;->OoooOoO(Ljava/lang/Object;Lcom/ninja/engine/OoO00$OooO0Oo;)Lcom/ninja/engine/dx;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    iput v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 60
    .line 61
    sget-object v1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 62
    .line 63
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 64
    .line 65
    .line 66
    invoke-interface {v2, p1}, Lcom/ninja/engine/Wk;->OoooOoo(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v2}, Lcom/ninja/engine/Wk;->OooOo()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    return-object p1

    .line 74
    :cond_5
    :goto_0
    :try_start_4
    invoke-virtual {p0, v1, p1}, Lcom/ninja/engine/o00ooO0o;->o0ooOO0(ILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    sget-object p1, Lcom/ninja/engine/OooOo0;->OooO0Oo:Lcom/ninja/engine/dx;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 78
    .line 79
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 80
    .line 81
    .line 82
    return-object p1

    .line 83
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 84
    .line 85
    .line 86
    throw p1
.end method

.method public Oooo0OO(Ljava/lang/Object;Lcom/ninja/engine/Mp;)Ljava/lang/Object;
    .locals 4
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
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOo:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 9
    .line 10
    .line 11
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 15
    .line 16
    .line 17
    return-object v2

    .line 18
    :cond_0
    :try_start_1
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o00ooO0o;->o0ooOoO(I)Lcom/ninja/engine/dx;

    .line 19
    .line 20
    .line 21
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 25
    .line 26
    .line 27
    return-object v2

    .line 28
    :cond_1
    if-nez v1, :cond_6

    .line 29
    .line 30
    :cond_2
    :try_start_2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oooo0oO;->OooOO0o(Ljava/lang/Object;)Lcom/ninja/engine/Oooo0oO$OooO0Oo;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-interface {p2, v2}, Lcom/ninja/engine/Mp;->OooOO0o(Lcom/ninja/engine/o0O00OO;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    if-nez v3, :cond_3

    .line 39
    .line 40
    iput v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/ninja/engine/OoO00$OooO0o0;->OooOOOO()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    sget-object v1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 49
    .line 50
    .line 51
    invoke-static {p2}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    check-cast p2, Lcom/ninja/engine/Wk;

    .line 55
    .line 56
    invoke-interface {p2, p1}, Lcom/ninja/engine/Wk;->OoooOoo(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p2}, Lcom/ninja/engine/Wk;->OooOo()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    :try_start_3
    sget-object v2, Lcom/ninja/engine/OooOo0;->OooO0o0:Lcom/ninja/engine/dx;

    .line 67
    .line 68
    if-eq v3, v2, :cond_6

    .line 69
    .line 70
    sget-object v2, Lcom/ninja/engine/o0oO0Ooo;->OooO0O0:Ljava/lang/Object;

    .line 71
    .line 72
    if-eq v3, v2, :cond_2

    .line 73
    .line 74
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0Oo()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eq v3, p1, :cond_5

    .line 79
    .line 80
    instance-of p1, v3, Lcom/ninja/engine/o0ooOO0O;

    .line 81
    .line 82
    if-eqz p1, :cond_4

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 86
    .line 87
    new-instance p2, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v1, "performAtomicTrySelect(describeTryOffer) returned "

    .line 93
    .line 94
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p1

    .line 112
    :cond_5
    :goto_0
    iput v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 113
    .line 114
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 115
    .line 116
    .line 117
    return-object v3

    .line 118
    :cond_6
    :try_start_4
    invoke-interface {p2}, Lcom/ninja/engine/Mp;->OooOooo()Z

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    if-nez p2, :cond_7

    .line 123
    .line 124
    iput v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 125
    .line 126
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0Oo()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 130
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 131
    .line 132
    .line 133
    return-object p1

    .line 134
    :cond_7
    :try_start_5
    invoke-virtual {p0, v1, p1}, Lcom/ninja/engine/o00ooO0o;->o0ooOO0(ILjava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    sget-object p1, Lcom/ninja/engine/OooOo0;->OooO0Oo:Lcom/ninja/engine/dx;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 138
    .line 139
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 140
    .line 141
    .line 142
    return-object p1

    .line 143
    :goto_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 144
    .line 145
    .line 146
    throw p1
.end method

.method public OooooOO(Lcom/ninja/engine/Uk;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/Uk;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Uk<",
            "-TE;>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOo:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-super {p0, p1}, Lcom/ninja/engine/OooOo00;->OooooOO(Lcom/ninja/engine/Uk;)Z

    .line 7
    .line 8
    .line 9
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 11
    .line 12
    .line 13
    return p1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public final Oooooo()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final OoooooO()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public isEmpty()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOo:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/OooOo00;->Ooooooo()Z

    .line 7
    .line 8
    .line 9
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 16
    .line 17
    .line 18
    throw v1
.end method

.method public o00Ooo()Ljava/lang/Object;
    .locals 9
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOo:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v1

    .line 20
    goto :goto_3

    .line 21
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 22
    .line 23
    .line 24
    return-object v1

    .line 25
    :cond_1
    :try_start_1
    iget-object v2, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 26
    .line 27
    iget v3, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 28
    .line 29
    aget-object v4, v2, v3

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    aput-object v5, v2, v3

    .line 33
    .line 34
    add-int/lit8 v2, v1, -0x1

    .line 35
    .line 36
    iput v2, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 37
    .line 38
    sget-object v2, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

    .line 39
    .line 40
    iget v3, p0, Lcom/ninja/engine/o00ooO0o;->OooOo0O:I

    .line 41
    .line 42
    const/4 v6, 0x1

    .line 43
    const/4 v7, 0x0

    .line 44
    if-ne v1, v3, :cond_4

    .line 45
    .line 46
    move-object v3, v5

    .line 47
    :goto_1
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->o000oOoO()Lcom/ninja/engine/Vp;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    if-nez v8, :cond_2

    .line 52
    .line 53
    move-object v5, v3

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    invoke-static {v8}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v8, v5}, Lcom/ninja/engine/Vp;->o0000OOO(Lcom/ninja/engine/OoO00$OooO0Oo;)Lcom/ninja/engine/dx;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    if-eqz v3, :cond_3

    .line 63
    .line 64
    invoke-virtual {v8}, Lcom/ninja/engine/Vp;->o0000OO0()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    move-object v5, v8

    .line 69
    const/4 v7, 0x1

    .line 70
    goto :goto_2

    .line 71
    :cond_3
    invoke-virtual {v8}, Lcom/ninja/engine/Vp;->o0000OOo()V

    .line 72
    .line 73
    .line 74
    move-object v3, v8

    .line 75
    goto :goto_1

    .line 76
    :cond_4
    :goto_2
    sget-object v3, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

    .line 77
    .line 78
    if-eq v2, v3, :cond_5

    .line 79
    .line 80
    instance-of v3, v2, Lcom/ninja/engine/o0ooOO0O;

    .line 81
    .line 82
    if-nez v3, :cond_5

    .line 83
    .line 84
    iput v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 85
    .line 86
    iget-object v3, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 87
    .line 88
    iget v8, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 89
    .line 90
    add-int/2addr v8, v1

    .line 91
    array-length v1, v3

    .line 92
    rem-int/2addr v8, v1

    .line 93
    aput-object v2, v3, v8

    .line 94
    .line 95
    :cond_5
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 96
    .line 97
    add-int/2addr v1, v6

    .line 98
    iget-object v2, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 99
    .line 100
    array-length v2, v2

    .line 101
    rem-int/2addr v1, v2

    .line 102
    iput v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 103
    .line 104
    sget-object v1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 105
    .line 106
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 107
    .line 108
    .line 109
    if-eqz v7, :cond_6

    .line 110
    .line 111
    invoke-static {v5}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v5}, Lcom/ninja/engine/Vp;->o0000O()V

    .line 115
    .line 116
    .line 117
    :cond_6
    return-object v4

    .line 118
    :goto_3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 119
    .line 120
    .line 121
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
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOo:Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo0oO;->OooOOo()Lcom/ninja/engine/o0ooOO0O;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    sget-object p1, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto/16 :goto_4

    .line 21
    .line 22
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_1
    :try_start_1
    iget-object v2, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 27
    .line 28
    iget v3, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 29
    .line 30
    aget-object v4, v2, v3

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    aput-object v5, v2, v3

    .line 34
    .line 35
    add-int/lit8 v2, v1, -0x1

    .line 36
    .line 37
    iput v2, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 38
    .line 39
    sget-object v2, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

    .line 40
    .line 41
    iget v3, p0, Lcom/ninja/engine/o00ooO0o;->OooOo0O:I

    .line 42
    .line 43
    const/4 v6, 0x1

    .line 44
    if-ne v1, v3, :cond_6

    .line 45
    .line 46
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/OooOo00;->Ooooo0o()Lcom/ninja/engine/OooOo00$OooO0oO;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-interface {p1, v3}, Lcom/ninja/engine/Mp;->OooOO0o(Lcom/ninja/engine/o0O00OO;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    if-nez v7, :cond_3

    .line 55
    .line 56
    invoke-virtual {v3}, Lcom/ninja/engine/OoO00$OooO0o0;->OooOOOO()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-static {v5}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    move-object v2, v5

    .line 64
    check-cast v2, Lcom/ninja/engine/Vp;

    .line 65
    .line 66
    invoke-virtual {v2}, Lcom/ninja/engine/Vp;->o0000OO0()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    :goto_1
    const/4 v3, 0x1

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    sget-object v3, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

    .line 73
    .line 74
    if-eq v7, v3, :cond_6

    .line 75
    .line 76
    sget-object v3, Lcom/ninja/engine/o0oO0Ooo;->OooO0O0:Ljava/lang/Object;

    .line 77
    .line 78
    if-eq v7, v3, :cond_2

    .line 79
    .line 80
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0Oo()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    if-ne v7, v2, :cond_4

    .line 85
    .line 86
    iput v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 87
    .line 88
    iget-object p1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 89
    .line 90
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 91
    .line 92
    aput-object v4, p1, v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    .line 94
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 95
    .line 96
    .line 97
    return-object v7

    .line 98
    :cond_4
    :try_start_2
    instance-of v2, v7, Lcom/ninja/engine/o0ooOO0O;

    .line 99
    .line 100
    if-eqz v2, :cond_5

    .line 101
    .line 102
    move-object v2, v7

    .line 103
    move-object v5, v2

    .line 104
    goto :goto_1

    .line 105
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 106
    .line 107
    new-instance v1, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    .line 111
    .line 112
    const-string v2, "performAtomicTrySelect(describeTryOffer) returned "

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw p1

    .line 132
    :cond_6
    const/4 v3, 0x0

    .line 133
    :goto_2
    sget-object v7, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

    .line 134
    .line 135
    if-eq v2, v7, :cond_7

    .line 136
    .line 137
    instance-of v7, v2, Lcom/ninja/engine/o0ooOO0O;

    .line 138
    .line 139
    if-nez v7, :cond_7

    .line 140
    .line 141
    iput v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 142
    .line 143
    iget-object p1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 144
    .line 145
    iget v7, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 146
    .line 147
    add-int/2addr v7, v1

    .line 148
    array-length v1, p1

    .line 149
    rem-int/2addr v7, v1

    .line 150
    aput-object v2, p1, v7

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_7
    invoke-interface {p1}, Lcom/ninja/engine/Mp;->OooOooo()Z

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    if-nez p1, :cond_8

    .line 158
    .line 159
    iput v1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 160
    .line 161
    iget-object p1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 162
    .line 163
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 164
    .line 165
    aput-object v4, p1, v1

    .line 166
    .line 167
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0Oo()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 171
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 172
    .line 173
    .line 174
    return-object p1

    .line 175
    :cond_8
    :goto_3
    :try_start_3
    iget p1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 176
    .line 177
    add-int/2addr p1, v6

    .line 178
    iget-object v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 179
    .line 180
    array-length v1, v1

    .line 181
    rem-int/2addr p1, v1

    .line 182
    iput p1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 183
    .line 184
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 185
    .line 186
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 187
    .line 188
    .line 189
    if-eqz v3, :cond_9

    .line 190
    .line 191
    invoke-static {v5}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    check-cast v5, Lcom/ninja/engine/Vp;

    .line 195
    .line 196
    invoke-virtual {v5}, Lcom/ninja/engine/Vp;->o0000O()V

    .line 197
    .line 198
    .line 199
    :cond_9
    return-object v4

    .line 200
    :goto_4
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 201
    .line 202
    .line 203
    throw p1
.end method

.method public o0OoOo0(Z)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOo:Ljava/util/concurrent/locks/ReentrantLock;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget v2, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    :goto_0
    if-ge v5, v2, :cond_1

    .line 14
    .line 15
    iget-object v6, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 16
    .line 17
    iget v7, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 18
    .line 19
    aget-object v6, v6, v7

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    sget-object v7, Lcom/ninja/engine/OooOo0;->OooO0OO:Lcom/ninja/engine/dx;

    .line 24
    .line 25
    if-eq v6, v7, :cond_0

    .line 26
    .line 27
    invoke-static {v0, v6, v4}, Lcom/ninja/engine/ec;->OooO0OO(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/aE;)Lcom/ninja/engine/aE;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    goto :goto_1

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_2

    .line 34
    :cond_0
    :goto_1
    iget-object v6, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 35
    .line 36
    iget v7, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 37
    .line 38
    sget-object v8, Lcom/ninja/engine/OooOo0;->OooO0OO:Lcom/ninja/engine/dx;

    .line 39
    .line 40
    aput-object v8, v6, v7

    .line 41
    .line 42
    add-int/lit8 v7, v7, 0x1

    .line 43
    .line 44
    array-length v6, v6

    .line 45
    rem-int/2addr v7, v6

    .line 46
    iput v7, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 47
    .line 48
    add-int/lit8 v5, v5, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iput v3, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 52
    .line 53
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 56
    .line 57
    .line 58
    invoke-super {p0, p1}, Lcom/ninja/engine/OooOo00;->o0OoOo0(Z)V

    .line 59
    .line 60
    .line 61
    if-nez v4, :cond_2

    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    throw v4

    .line 65
    :goto_2
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 66
    .line 67
    .line 68
    throw p1
.end method

.method public final o0ooOO0(ILjava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOo0O:I

    .line 2
    .line 3
    if-ge p1, v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/ninja/engine/o00ooO0o;->o0ooOOo(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 9
    .line 10
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 11
    .line 12
    add-int/2addr v1, p1

    .line 13
    array-length p1, v0

    .line 14
    rem-int/2addr v1, p1

    .line 15
    aput-object p2, v0, v1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO0:[Ljava/lang/Object;

    .line 19
    .line 20
    iget v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 21
    .line 22
    array-length v2, v0

    .line 23
    rem-int v2, v1, v2

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    aput-object v3, v0, v2

    .line 27
    .line 28
    add-int/2addr p1, v1

    .line 29
    array-length v2, v0

    .line 30
    rem-int/2addr p1, v2

    .line 31
    aput-object p2, v0, p1

    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    array-length p1, v0

    .line 36
    rem-int/2addr v1, p1

    .line 37
    iput v1, p0, Lcom/ninja/engine/o00ooO0o;->OooOoO:I

    .line 38
    .line 39
    :goto_0
    return-void
.end method

.method public final o0ooOoO(I)Lcom/ninja/engine/dx;
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooO0o;->OooOo0O:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    add-int/2addr p1, v2

    .line 8
    iput p1, p0, Lcom/ninja/engine/o00ooO0o;->size:I

    .line 9
    .line 10
    return-object v1

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/o00ooO0o;->OooOo0o:Lcom/ninja/engine/o0Oo0oOo;

    .line 12
    .line 13
    sget-object v0, Lcom/ninja/engine/o00ooO0o$OooO00o;->OooO00o:[I

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    aget p1, v0, p1

    .line 20
    .line 21
    if-eq p1, v2, :cond_3

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    if-eq p1, v0, :cond_2

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    if-ne p1, v0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    new-instance p1, Lcom/ninja/engine/Y9;

    .line 31
    .line 32
    invoke-direct {p1}, Lcom/ninja/engine/Y9;-><init>()V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :cond_2
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0o0:Lcom/ninja/engine/dx;

    .line 40
    .line 41
    :goto_0
    return-object v1
.end method
