.class public final Lcom/ninja/engine/oO0oooOO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oO0oooOO$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,603:1\n154#1,2:627\n156#1,4:630\n161#1,6:635\n154#1,2:641\n156#1,4:644\n161#1,6:649\n1#2:604\n1#2:629\n1#2:643\n764#3:605\n855#3,2:606\n1206#3,2:608\n1236#3,4:610\n1849#3,2:658\n348#3,7:666\n1813#3,8:673\n602#4:614\n602#4:634\n602#4:648\n602#4:655\n1290#4,2:656\n37#5:615\n36#5,3:616\n37#5:619\n36#5,3:620\n37#5:623\n36#5,3:624\n1620#6,6:660\n1728#6,6:681\n*S KotlinDebug\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n249#1:627,2\n249#1:630,4\n249#1:635,6\n256#1:641,2\n256#1:644,4\n256#1:649,6\n249#1:629\n256#1:643\n114#1:605\n114#1:606,2\n115#1:608,2\n115#1:610,4\n310#1:658,2\n419#1:666,7\n504#1:673,8\n159#1:614\n249#1:634\n256#1:648\n290#1:655\n291#1:656,2\n215#1:615\n215#1:616,3\n216#1:619\n216#1:620,3\n217#1:623\n217#1:624,3\n358#1:660,6\n554#1:681,6\n*E\n"
.end annotation


# static fields
.field public static OooO:Z = false

.field public static final OooO00o:Lcom/ninja/engine/oO0oooOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0O0:Ljava/lang/String; = "Coroutine creation stacktrace"
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0OO:Ljava/text/SimpleDateFormat;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static OooO0Oo:Ljava/lang/Thread;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public static final synthetic OooO0o:Lcom/ninja/engine/oOo00oo0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0o0:Lcom/ninja/engine/oO00o0O;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO00o0O<",
            "Lcom/ninja/engine/oO0oooOO$OooO00o<",
            "*>;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic OooO0oO:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

.field public static final OooO0oo:Ljava/util/concurrent/locks/ReentrantReadWriteLock;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static OooOO0:Z

.field public static final OooOO0O:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "Ljava/lang/Boolean;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field

.field public static final OooOO0o:Lcom/ninja/engine/oO00o0O;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO00o0O<",
            "Lcom/ninja/engine/oO0o0O;",
            "Lcom/ninja/engine/oO0ooOO0;",
            ">;"
        }
    .end annotation
.end field

.field private static volatile installations:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0oooOO;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oO0oooOO;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 7
    .line 8
    new-instance v1, Ljava/text/SimpleDateFormat;

    .line 9
    .line 10
    const-string v2, "yyyy/MM/dd HH:mm:ss"

    .line 11
    .line 12
    invoke-direct {v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sput-object v1, Lcom/ninja/engine/oO0oooOO;->OooO0OO:Ljava/text/SimpleDateFormat;

    .line 16
    .line 17
    new-instance v1, Lcom/ninja/engine/oO00o0O;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x1

    .line 22
    invoke-direct {v1, v3, v4, v2}, Lcom/ninja/engine/oO00o0O;-><init>(ZILcom/ninja/engine/oOO000oo;)V

    .line 23
    .line 24
    .line 25
    sput-object v1, Lcom/ninja/engine/oO0oooOO;->OooO0o0:Lcom/ninja/engine/oO00o0O;

    .line 26
    .line 27
    new-instance v1, Lcom/ninja/engine/oOo00oo0;

    .line 28
    .line 29
    const-wide/16 v2, 0x0

    .line 30
    .line 31
    invoke-direct {v1, v2, v3}, Lcom/ninja/engine/oOo00oo0;-><init>(J)V

    .line 32
    .line 33
    .line 34
    sput-object v1, Lcom/ninja/engine/oO0oooOO;->OooO0o:Lcom/ninja/engine/oOo00oo0;

    .line 35
    .line 36
    new-instance v1, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v1, Lcom/ninja/engine/oO0oooOO;->OooO0oo:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 42
    .line 43
    sput-boolean v4, Lcom/ninja/engine/oO0oooOO;->OooO:Z

    .line 44
    .line 45
    sput-boolean v4, Lcom/ninja/engine/oO0oooOO;->OooOO0:Z

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/ninja/engine/oO0oooOO;->OooOo00()Lcom/ninja/engine/oo0OO00;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lcom/ninja/engine/oO0oooOO;->OooOO0O:Lcom/ninja/engine/oo0OO00;

    .line 52
    .line 53
    new-instance v0, Lcom/ninja/engine/oO00o0O;

    .line 54
    .line 55
    invoke-direct {v0, v4}, Lcom/ninja/engine/oO00o0O;-><init>(Z)V

    .line 56
    .line 57
    .line 58
    sput-object v0, Lcom/ninja/engine/oO0oooOO;->OooOO0o:Lcom/ninja/engine/oO00o0O;

    .line 59
    .line 60
    const-class v0, Lcom/ninja/engine/oOo00oo0;

    .line 61
    .line 62
    const-string v1, "sequenceNumber"

    .line 63
    .line 64
    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    sput-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0oO:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 69
    .line 70
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic OooO00o()Lcom/ninja/engine/oO00o0O;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooOO0o:Lcom/ninja/engine/oO00o0O;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0O0(Lcom/ninja/engine/oO0oooOO;Lcom/ninja/engine/oO0oooOO$OooO00o;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0oooOO;->OooOoO0(Lcom/ninja/engine/oO0oooOO$OooO00o;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic OooO0OO(Lcom/ninja/engine/oO0oooOO;Lcom/ninja/engine/oO0oooOO$OooO00o;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0oooOO;->OooOooo(Lcom/ninja/engine/oO0oooOO$OooO00o;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooOOoo(Lcom/ninja/engine/oooO;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final OooO(Lcom/ninja/engine/oo0OO0oo;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oO0oooOO$OooO00o<",
            "*>;-",
            "Lcom/ninja/engine/oO0OoO;",
            "+TR;>;)",
            "Ljava/util/List<",
            "TR;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0oo:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getWriteHoldCount()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getReadHoldCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    const/4 v4, 0x0

    .line 21
    :goto_1
    if-ge v4, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v4, v4, 0x1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    .line 34
    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    :try_start_0
    sget-object v5, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 38
    .line 39
    invoke-virtual {v5}, Lcom/ninja/engine/oO0oooOO;->OooOoO()Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_3

    .line 44
    .line 45
    invoke-virtual {v5}, Lcom/ninja/engine/oO0oooOO;->OooOOo0()Ljava/util/Set;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-static {v5}, Lcom/ninja/engine/o0oooOo0;->o000O0o0(Ljava/lang/Iterable;)Lcom/ninja/engine/bq;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    new-instance v6, Lcom/ninja/engine/oO0oooOO$OooO0Oo;

    .line 54
    .line 55
    invoke-direct {v6}, Lcom/ninja/engine/oO0oooOO$OooO0Oo;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-static {v5, v6}, Lcom/ninja/engine/eq;->o00O0O0(Lcom/ninja/engine/bq;Ljava/util/Comparator;)Lcom/ninja/engine/bq;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    new-instance v6, Lcom/ninja/engine/oO0oooOO$OooO0OO;

    .line 63
    .line 64
    invoke-direct {v6, p1}, Lcom/ninja/engine/oO0oooOO$OooO0OO;-><init>(Lcom/ninja/engine/oo0OO0oo;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v5, v6}, Lcom/ninja/engine/eq;->o000OoO(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-static {p1}, Lcom/ninja/engine/eq;->o00O0o(Lcom/ninja/engine/bq;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    invoke-static {v4}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 76
    .line 77
    .line 78
    :goto_2
    if-ge v3, v2, :cond_2

    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 81
    .line 82
    .line 83
    add-int/lit8 v3, v3, 0x1

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_2
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 87
    .line 88
    .line 89
    invoke-static {v4}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 90
    .line 91
    .line 92
    return-object p1

    .line 93
    :catchall_0
    move-exception p1

    .line 94
    goto :goto_3

    .line 95
    :cond_3
    :try_start_1
    const-string p1, "Debug probes are not installed"

    .line 96
    .line 97
    new-instance v5, Ljava/lang/IllegalStateException;

    .line 98
    .line 99
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-direct {v5, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    :goto_3
    invoke-static {v4}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 108
    .line 109
    .line 110
    :goto_4
    if-ge v3, v2, :cond_4

    .line 111
    .line 112
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 113
    .line 114
    .line 115
    add-int/lit8 v3, v3, 0x1

    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_4
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 119
    .line 120
    .line 121
    invoke-static {v4}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 122
    .line 123
    .line 124
    throw p1
.end method

.method public final OooO0Oo(Lcom/ninja/engine/oooO;Ljava/util/Map;Ljava/lang/StringBuilder;Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooO;",
            "Ljava/util/Map<",
            "Lcom/ninja/engine/oooO;",
            "Lcom/ninja/engine/oO0ooOO0;",
            ">;",
            "Ljava/lang/StringBuilder;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oO0ooOO0;

    .line 6
    .line 7
    const/16 v1, 0x9

    .line 8
    .line 9
    const/16 v2, 0xa

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    instance-of v0, p1, Lcom/ninja/engine/Oo;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0oooOO;->OooOOo(Lcom/ninja/engine/oooO;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    new-instance v0, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p4

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/oO0ooOO0;->OooO0oo()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-static {v3}, Lcom/ninja/engine/o0oooOo0;->o00O00oO(Ljava/util/List;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    check-cast v3, Ljava/lang/StackTraceElement;

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/ninja/engine/oO0ooOO0;->OooO0oO()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    new-instance v4, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0oooOO;->OooOOo(Lcom/ninja/engine/oooO;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v5, ", continuation is "

    .line 88
    .line 89
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v0, " at line "

    .line 96
    .line 97
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    new-instance v0, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_1
    :goto_1
    invoke-interface {p1}, Lcom/ninja/engine/oooO;->OooOoOO()Lcom/ninja/engine/bq;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-interface {p1}, Lcom/ninja/engine/bq;->iterator()Ljava/util/Iterator;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_2

    .line 132
    .line 133
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Lcom/ninja/engine/oooO;

    .line 138
    .line 139
    invoke-virtual {p0, v0, p2, p3, p4}, Lcom/ninja/engine/oO0oooOO;->OooO0Oo(Lcom/ninja/engine/oooO;Ljava/util/Map;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_2
    return-void
.end method

.method public final OooO0o(Ljava/io/PrintStream;)V
    .locals 1
    .param p1    # Ljava/io/PrintStream;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO0oooOO;->OooOO0(Ljava/io/PrintStream;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    monitor-exit p1

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    monitor-exit p1

    .line 13
    throw v0
.end method

.method public final OooO0o0(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/Pu;)Lcom/ninja/engine/oOo00OOO;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;",
            "Lcom/ninja/engine/Pu;",
            ")",
            "Lcom/ninja/engine/oOo00OOO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oooOO;->OooOoO()Z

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
    new-instance v0, Lcom/ninja/engine/oO0ooOO0;

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lcom/ninja/engine/oO0oooOO;->OooO0oO:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 15
    .line 16
    sget-object v3, Lcom/ninja/engine/oO0oooOO;->OooO0o:Lcom/ninja/engine/oOo00oo0;

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->incrementAndGet(Ljava/lang/Object;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    invoke-direct {v0, v1, p2, v2, v3}, Lcom/ninja/engine/oO0ooOO0;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/Pu;J)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Lcom/ninja/engine/oO0oooOO$OooO00o;

    .line 26
    .line 27
    invoke-direct {v1, p1, v0, p2}, Lcom/ninja/engine/oO0oooOO$OooO00o;-><init>(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oO0ooOO0;Lcom/ninja/engine/oO0o0O;)V

    .line 28
    .line 29
    .line 30
    sget-object p1, Lcom/ninja/engine/oO0oooOO;->OooO0o0:Lcom/ninja/engine/oO00o0O;

    .line 31
    .line 32
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 33
    .line 34
    invoke-interface {p1, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oooOO;->OooOoO()Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-nez p2, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/ninja/engine/oO00o0O;->clear()V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-object v1
.end method

.method public final OooO0oO()Ljava/util/List;
    .locals 6
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oO0ooO;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0oo:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getWriteHoldCount()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getReadHoldCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    const/4 v4, 0x0

    .line 21
    :goto_1
    if-ge v4, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v4, v4, 0x1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    .line 34
    .line 35
    .line 36
    :try_start_0
    sget-object v4, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 37
    .line 38
    invoke-virtual {v4}, Lcom/ninja/engine/oO0oooOO;->OooOoO()Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_3

    .line 43
    .line 44
    invoke-virtual {v4}, Lcom/ninja/engine/oO0oooOO;->OooOOo0()Ljava/util/Set;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-static {v4}, Lcom/ninja/engine/o0oooOo0;->o000O0o0(Ljava/lang/Iterable;)Lcom/ninja/engine/bq;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    new-instance v5, Lcom/ninja/engine/oO0oooOO$OooO0Oo;

    .line 53
    .line 54
    invoke-direct {v5}, Lcom/ninja/engine/oO0oooOO$OooO0Oo;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-static {v4, v5}, Lcom/ninja/engine/eq;->o00O0O0(Lcom/ninja/engine/bq;Ljava/util/Comparator;)Lcom/ninja/engine/bq;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    new-instance v5, Lcom/ninja/engine/oO0oooOO$OooO0O0;

    .line 62
    .line 63
    invoke-direct {v5}, Lcom/ninja/engine/oO0oooOO$OooO0O0;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-static {v4, v5}, Lcom/ninja/engine/eq;->o000OoO(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-static {v4}, Lcom/ninja/engine/eq;->o00O0o(Lcom/ninja/engine/bq;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    :goto_2
    if-ge v3, v2, :cond_2

    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 77
    .line 78
    .line 79
    add-int/lit8 v3, v3, 0x1

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 83
    .line 84
    .line 85
    return-object v4

    .line 86
    :catchall_0
    move-exception v4

    .line 87
    goto :goto_3

    .line 88
    :cond_3
    :try_start_1
    const-string v4, "Debug probes are not installed"

    .line 89
    .line 90
    new-instance v5, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-direct {v5, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 100
    :goto_3
    if-ge v3, v2, :cond_4

    .line 101
    .line 102
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 103
    .line 104
    .line 105
    add-int/lit8 v3, v3, 0x1

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_4
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 109
    .line 110
    .line 111
    throw v4
.end method

.method public final OooO0oo()[Ljava/lang/Object;
    .locals 14
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oooOO;->OooO0oO()Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    new-instance v3, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    .line 14
    .line 15
    new-instance v4, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    .line 19
    .line 20
    new-instance v5, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v5, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-eqz v6, :cond_3

    .line 34
    .line 35
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    check-cast v6, Lcom/ninja/engine/oO0ooO;

    .line 40
    .line 41
    invoke-virtual {v6}, Lcom/ninja/engine/oO0ooO;->OooO00o()Lcom/ninja/engine/oO0OoO;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    sget-object v8, Lcom/ninja/engine/ooOOoOoo;->OooOo0:Lcom/ninja/engine/ooOOoOoo$OooO00o;

    .line 46
    .line 47
    invoke-interface {v7, v8}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    check-cast v8, Lcom/ninja/engine/ooOOoOoo;

    .line 52
    .line 53
    const/4 v9, 0x0

    .line 54
    if-eqz v8, :cond_0

    .line 55
    .line 56
    invoke-virtual {v8}, Lcom/ninja/engine/ooOOoOoo;->o0000OoO()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    if-eqz v8, :cond_0

    .line 61
    .line 62
    invoke-virtual {p0, v8}, Lcom/ninja/engine/oO0oooOO;->Oooo(Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    goto :goto_1

    .line 67
    :cond_0
    move-object v8, v9

    .line 68
    :goto_1
    sget-object v10, Lcom/ninja/engine/oO0Ooo;->OooOo00:Lcom/ninja/engine/oO0Ooo$OooO00o;

    .line 69
    .line 70
    invoke-interface {v7, v10}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 71
    .line 72
    .line 73
    move-result-object v10

    .line 74
    check-cast v10, Lcom/ninja/engine/oO0Ooo;

    .line 75
    .line 76
    if-eqz v10, :cond_1

    .line 77
    .line 78
    invoke-virtual {p0, v10}, Lcom/ninja/engine/oO0oooOO;->Oooo(Ljava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    goto :goto_2

    .line 83
    :cond_1
    move-object v10, v9

    .line 84
    :goto_2
    new-instance v11, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    const-string v12, "\n                {\n                    \"name\": "

    .line 90
    .line 91
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v8, ",\n                    \"id\": "

    .line 98
    .line 99
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    sget-object v8, Lcom/ninja/engine/oO0o000;->OooOo0:Lcom/ninja/engine/oO0o000$OooO00o;

    .line 103
    .line 104
    invoke-interface {v7, v8}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    check-cast v7, Lcom/ninja/engine/oO0o000;

    .line 109
    .line 110
    if-eqz v7, :cond_2

    .line 111
    .line 112
    invoke-virtual {v7}, Lcom/ninja/engine/oO0o000;->o0000OoO()J

    .line 113
    .line 114
    .line 115
    move-result-wide v7

    .line 116
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    :cond_2
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v7, ",\n                    \"dispatcher\": "

    .line 124
    .line 125
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v7, ",\n                    \"sequenceNumber\": "

    .line 132
    .line 133
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v6}, Lcom/ninja/engine/oO0ooO;->OooO0o()J

    .line 137
    .line 138
    .line 139
    move-result-wide v7

    .line 140
    invoke-virtual {v11, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v7, ",\n                    \"state\": \""

    .line 144
    .line 145
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v6}, Lcom/ninja/engine/oO0ooO;->OooO0oO()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    const-string v7, "\"\n                } \n                "

    .line 156
    .line 157
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    invoke-static {v7}, Lcom/ninja/engine/gw;->OooOOOo(Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    invoke-virtual {v6}, Lcom/ninja/engine/oO0ooO;->OooO0Oo()Lcom/ninja/engine/oO0o0O;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    invoke-virtual {v6}, Lcom/ninja/engine/oO0ooO;->OooO0o0()Ljava/lang/Thread;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    goto/16 :goto_0

    .line 186
    .line 187
    :cond_3
    new-instance v2, Ljava/lang/StringBuilder;

    .line 188
    .line 189
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 190
    .line 191
    .line 192
    const/16 v6, 0x5b

    .line 193
    .line 194
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    const/16 v12, 0x3f

    .line 198
    .line 199
    const/4 v13, 0x0

    .line 200
    const/4 v6, 0x0

    .line 201
    const/4 v7, 0x0

    .line 202
    const/4 v8, 0x0

    .line 203
    const/4 v9, 0x0

    .line 204
    const/4 v10, 0x0

    .line 205
    const/4 v11, 0x0

    .line 206
    invoke-static/range {v5 .. v13}, Lcom/ninja/engine/o0oooOo0;->o00OO00o(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v5

    .line 210
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    const/16 v5, 0x5d

    .line 214
    .line 215
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    new-array v5, v0, [Ljava/lang/Thread;

    .line 223
    .line 224
    invoke-interface {v3, v5}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    const-string v5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"

    .line 229
    .line 230
    if-eqz v3, :cond_6

    .line 231
    .line 232
    new-array v6, v0, [Lcom/ninja/engine/oO0o0O;

    .line 233
    .line 234
    invoke-interface {v4, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v4

    .line 238
    if-eqz v4, :cond_5

    .line 239
    .line 240
    check-cast v1, Ljava/util/Collection;

    .line 241
    .line 242
    new-array v6, v0, [Lcom/ninja/engine/oO0ooO;

    .line 243
    .line 244
    invoke-interface {v1, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    if-eqz v1, :cond_4

    .line 249
    .line 250
    const/4 v5, 0x4

    .line 251
    new-array v5, v5, [Ljava/lang/Object;

    .line 252
    .line 253
    aput-object v2, v5, v0

    .line 254
    .line 255
    const/4 v0, 0x1

    .line 256
    aput-object v3, v5, v0

    .line 257
    .line 258
    const/4 v0, 0x2

    .line 259
    aput-object v4, v5, v0

    .line 260
    .line 261
    const/4 v0, 0x3

    .line 262
    aput-object v1, v5, v0

    .line 263
    .line 264
    return-object v5

    .line 265
    :cond_4
    new-instance v0, Ljava/lang/NullPointerException;

    .line 266
    .line 267
    invoke-direct {v0, v5}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    throw v0

    .line 271
    :cond_5
    new-instance v0, Ljava/lang/NullPointerException;

    .line 272
    .line 273
    invoke-direct {v0, v5}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    throw v0

    .line 277
    :cond_6
    new-instance v0, Ljava/lang/NullPointerException;

    .line 278
    .line 279
    invoke-direct {v0, v5}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    throw v0
.end method

.method public final OooOO0(Ljava/io/PrintStream;)V
    .locals 13

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0oo:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getWriteHoldCount()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getReadHoldCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    const/4 v4, 0x0

    .line 21
    :goto_1
    if-ge v4, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v4, v4, 0x1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    .line 34
    .line 35
    .line 36
    :try_start_0
    sget-object v4, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 37
    .line 38
    invoke-virtual {v4}, Lcom/ninja/engine/oO0oooOO;->OooOoO()Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_6

    .line 43
    .line 44
    new-instance v5, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v6, "Coroutines dump "

    .line 50
    .line 51
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    sget-object v6, Lcom/ninja/engine/oO0oooOO;->OooO0OO:Ljava/text/SimpleDateFormat;

    .line 55
    .line 56
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 57
    .line 58
    .line 59
    move-result-wide v7

    .line 60
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    invoke-virtual {v6, v7}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-virtual {p1, v5}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4}, Lcom/ninja/engine/oO0oooOO;->OooOOo0()Ljava/util/Set;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-static {v4}, Lcom/ninja/engine/o0oooOo0;->o000O0o0(Ljava/lang/Iterable;)Lcom/ninja/engine/bq;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    sget-object v5, Lcom/ninja/engine/oO0oooOO$OooO0o0;->OooOo00:Lcom/ninja/engine/oO0oooOO$OooO0o0;

    .line 87
    .line 88
    invoke-static {v4, v5}, Lcom/ninja/engine/eq;->o00o0O(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    new-instance v5, Lcom/ninja/engine/oO0oooOO$OooO0o;

    .line 93
    .line 94
    invoke-direct {v5}, Lcom/ninja/engine/oO0oooOO$OooO0o;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-static {v4, v5}, Lcom/ninja/engine/eq;->o00O0O0(Lcom/ninja/engine/bq;Ljava/util/Comparator;)Lcom/ninja/engine/bq;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-interface {v4}, Lcom/ninja/engine/bq;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-eqz v5, :cond_4

    .line 110
    .line 111
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    check-cast v5, Lcom/ninja/engine/oO0oooOO$OooO00o;

    .line 116
    .line 117
    iget-object v6, v5, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOo00:Lcom/ninja/engine/oO0ooOO0;

    .line 118
    .line 119
    invoke-virtual {v6}, Lcom/ninja/engine/oO0ooOO0;->OooO0oo()Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    sget-object v8, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 124
    .line 125
    invoke-virtual {v6}, Lcom/ninja/engine/oO0ooOO0;->OooO0oO()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    iget-object v10, v6, Lcom/ninja/engine/oO0ooOO0;->OooO0o0:Ljava/lang/Thread;

    .line 130
    .line 131
    invoke-virtual {v8, v9, v10, v7}, Lcom/ninja/engine/oO0oooOO;->OooOOO(Ljava/lang/String;Ljava/lang/Thread;Ljava/util/List;)Ljava/util/List;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    invoke-virtual {v6}, Lcom/ninja/engine/oO0ooOO0;->OooO0oO()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v10

    .line 139
    const-string v11, "RUNNING"

    .line 140
    .line 141
    invoke-static {v10, v11}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v10

    .line 145
    if-eqz v10, :cond_2

    .line 146
    .line 147
    if-ne v9, v7, :cond_2

    .line 148
    .line 149
    new-instance v10, Ljava/lang/StringBuilder;

    .line 150
    .line 151
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v6}, Lcom/ninja/engine/oO0ooOO0;->OooO0oO()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v11

    .line 158
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const-string v11, " (Last suspension stacktrace, not an actual stacktrace)"

    .line 162
    .line 163
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v10

    .line 170
    goto :goto_3

    .line 171
    :catchall_0
    move-exception p1

    .line 172
    goto :goto_5

    .line 173
    :cond_2
    invoke-virtual {v6}, Lcom/ninja/engine/oO0ooOO0;->OooO0oO()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v10

    .line 177
    :goto_3
    new-instance v11, Ljava/lang/StringBuilder;

    .line 178
    .line 179
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 180
    .line 181
    .line 182
    const-string v12, "\n\nCoroutine "

    .line 183
    .line 184
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    iget-object v5, v5, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 188
    .line 189
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    const-string v5, ", state: "

    .line 193
    .line 194
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    invoke-virtual {p1, v5}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    if-eqz v5, :cond_3

    .line 212
    .line 213
    new-instance v5, Ljava/lang/StringBuilder;

    .line 214
    .line 215
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 216
    .line 217
    .line 218
    const-string v7, "\n\tat "

    .line 219
    .line 220
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    const-string v7, "Coroutine creation stacktrace"

    .line 224
    .line 225
    invoke-static {v7}, Lcom/ninja/engine/Qu;->OooO0Oo(Ljava/lang/String;)Ljava/lang/StackTraceElement;

    .line 226
    .line 227
    .line 228
    move-result-object v7

    .line 229
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    invoke-virtual {p1, v5}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v6}, Lcom/ninja/engine/oO0ooOO0;->OooO0o0()Ljava/util/List;

    .line 240
    .line 241
    .line 242
    move-result-object v5

    .line 243
    invoke-virtual {v8, p1, v5}, Lcom/ninja/engine/oO0oooOO;->OooOooO(Ljava/io/PrintStream;Ljava/util/List;)V

    .line 244
    .line 245
    .line 246
    goto/16 :goto_2

    .line 247
    .line 248
    :cond_3
    invoke-virtual {v8, p1, v9}, Lcom/ninja/engine/oO0oooOO;->OooOooO(Ljava/io/PrintStream;Ljava/util/List;)V

    .line 249
    .line 250
    .line 251
    goto/16 :goto_2

    .line 252
    .line 253
    :cond_4
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 254
    .line 255
    :goto_4
    if-ge v3, v2, :cond_5

    .line 256
    .line 257
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 258
    .line 259
    .line 260
    add-int/lit8 v3, v3, 0x1

    .line 261
    .line 262
    goto :goto_4

    .line 263
    :cond_5
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 264
    .line 265
    .line 266
    return-void

    .line 267
    :cond_6
    :try_start_1
    const-string p1, "Debug probes are not installed"

    .line 268
    .line 269
    new-instance v4, Ljava/lang/IllegalStateException;

    .line 270
    .line 271
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-direct {v4, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    throw v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 279
    :goto_5
    if-ge v3, v2, :cond_7

    .line 280
    .line 281
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 282
    .line 283
    .line 284
    add-int/lit8 v3, v3, 0x1

    .line 285
    .line 286
    goto :goto_5

    .line 287
    :cond_7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 288
    .line 289
    .line 290
    throw p1
.end method

.method public final OooOO0O()Ljava/util/List;
    .locals 6
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oOo00o00;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0oo:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getWriteHoldCount()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getReadHoldCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    const/4 v4, 0x0

    .line 21
    :goto_1
    if-ge v4, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v4, v4, 0x1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    .line 34
    .line 35
    .line 36
    :try_start_0
    sget-object v4, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 37
    .line 38
    invoke-virtual {v4}, Lcom/ninja/engine/oO0oooOO;->OooOoO()Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_3

    .line 43
    .line 44
    invoke-virtual {v4}, Lcom/ninja/engine/oO0oooOO;->OooOOo0()Ljava/util/Set;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-static {v4}, Lcom/ninja/engine/o0oooOo0;->o000O0o0(Ljava/lang/Iterable;)Lcom/ninja/engine/bq;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    new-instance v5, Lcom/ninja/engine/oO0oooOO$OooO0Oo;

    .line 53
    .line 54
    invoke-direct {v5}, Lcom/ninja/engine/oO0oooOO$OooO0Oo;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-static {v4, v5}, Lcom/ninja/engine/eq;->o00O0O0(Lcom/ninja/engine/bq;Ljava/util/Comparator;)Lcom/ninja/engine/bq;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    new-instance v5, Lcom/ninja/engine/oO0oooOO$OooO0oO;

    .line 62
    .line 63
    invoke-direct {v5}, Lcom/ninja/engine/oO0oooOO$OooO0oO;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-static {v4, v5}, Lcom/ninja/engine/eq;->o000OoO(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-static {v4}, Lcom/ninja/engine/eq;->o00O0o(Lcom/ninja/engine/bq;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    :goto_2
    if-ge v3, v2, :cond_2

    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 77
    .line 78
    .line 79
    add-int/lit8 v3, v3, 0x1

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 83
    .line 84
    .line 85
    return-object v4

    .line 86
    :catchall_0
    move-exception v4

    .line 87
    goto :goto_3

    .line 88
    :cond_3
    :try_start_1
    const-string v4, "Debug probes are not installed"

    .line 89
    .line 90
    new-instance v5, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-direct {v5, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 100
    :goto_3
    if-ge v3, v2, :cond_4

    .line 101
    .line 102
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 103
    .line 104
    .line 105
    add-int/lit8 v3, v3, 0x1

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_4
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 109
    .line 110
    .line 111
    throw v4
.end method

.method public final OooOO0o(Lcom/ninja/engine/oO0ooO;Ljava/util/List;)Ljava/util/List;
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0ooO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0ooO;",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oO0ooO;->OooO0oO()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/oO0ooO;->OooO0o0()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, v0, p1, p2}, Lcom/ninja/engine/oO0oooOO;->OooOOO(Ljava/lang/String;Ljava/lang/Thread;Ljava/util/List;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final OooOOO(Ljava/lang/String;Ljava/lang/Thread;Ljava/util/List;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Thread;",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "RUNNING"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    if-nez p2, :cond_0

    goto/16 :goto_5

    :cond_0
    :try_start_0
    sget-object p1, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    invoke-virtual {p2}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    sget-object p2, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    invoke-static {p1}, Lcom/ninja/engine/an;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :goto_0
    invoke-static {p1}, Lcom/ninja/engine/Zm;->OooO(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    const/4 p1, 0x0

    :cond_1
    check-cast p1, [Ljava/lang/StackTraceElement;

    if-nez p1, :cond_2

    return-object p3

    :cond_2
    array-length p2, p1

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_1
    const/4 v2, -0x1

    if-ge v1, p2, :cond_4

    aget-object v3, p1, v1

    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    move-result-object v4

    const-string v5, "kotlin.coroutines.jvm.internal.BaseContinuationImpl"

    invoke-static {v4, v5}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    move-result-object v4

    const-string v5, "resumeWith"

    invoke-static {v4, v5}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "ContinuationImpl.kt"

    invoke-static {v3, v4}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_2

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_4
    const/4 v1, -0x1

    :goto_2
    invoke-virtual {p0, v1, p1, p3}, Lcom/ninja/engine/oO0oooOO;->OooOOOO(I[Ljava/lang/StackTraceElement;Ljava/util/List;)Lcom/ninja/engine/kd;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ninja/engine/kd;->OooO00o()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-virtual {p2}, Lcom/ninja/engine/kd;->OooO0O0()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    if-ne v3, v2, :cond_5

    return-object p3

    :cond_5
    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result v2

    add-int/2addr v2, v1

    sub-int/2addr v2, v3

    add-int/lit8 v2, v2, -0x1

    sub-int/2addr v2, p2

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(I)V

    sub-int/2addr v1, p2

    :goto_3
    if-ge v0, v1, :cond_6

    aget-object p2, p1, v0

    invoke-interface {v4, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    :cond_6
    add-int/lit8 v3, v3, 0x1

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result p1

    :goto_4
    if-ge v3, p1, :cond_7

    invoke-interface {p3, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    invoke-interface {v4, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_7
    return-object v4

    :cond_8
    :goto_5
    return-object p3
.end method

.method public final OooOOO0(Lcom/ninja/engine/oO0ooO;)Ljava/lang/String;
    .locals 9
    .param p1    # Lcom/ninja/engine/oO0ooO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oO0ooO;->OooO0oo()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oO0oooOO;->OooOO0o(Lcom/ninja/engine/oO0ooO;Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/StackTraceElement;

    .line 29
    .line 30
    new-instance v2, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v3, "\n                {\n                    \"declaringClass\": \""

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v3, "\",\n                    \"methodName\": \""

    .line 48
    .line 49
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v3, "\",\n                    \"fileName\": "

    .line 60
    .line 61
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    if-eqz v3, :cond_0

    .line 69
    .line 70
    invoke-virtual {p0, v3}, Lcom/ninja/engine/oO0oooOO;->Oooo(Ljava/lang/Object;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    goto :goto_1

    .line 75
    :cond_0
    const/4 v3, 0x0

    .line 76
    :goto_1
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v3, ",\n                    \"lineNumber\": "

    .line 80
    .line 81
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v1, "\n                }\n                "

    .line 92
    .line 93
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-static {v1}, Lcom/ninja/engine/gw;->OooOOOo(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const/16 v1, 0x5b

    .line 114
    .line 115
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const/16 v7, 0x3f

    .line 119
    .line 120
    const/4 v8, 0x0

    .line 121
    const/4 v1, 0x0

    .line 122
    const/4 v2, 0x0

    .line 123
    const/4 v3, 0x0

    .line 124
    const/4 v4, 0x0

    .line 125
    const/4 v5, 0x0

    .line 126
    const/4 v6, 0x0

    .line 127
    invoke-static/range {v0 .. v8}, Lcom/ninja/engine/o0oooOo0;->o00OO00o(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const/16 v0, 0x5d

    .line 135
    .line 136
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    return-object p1
.end method

.method public final OooOOOO(I[Ljava/lang/StackTraceElement;Ljava/util/List;)Lcom/ninja/engine/kd;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I[",
            "Ljava/lang/StackTraceElement;",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;)",
            "Lcom/ninja/engine/kd<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    const/4 v2, -0x1

    .line 4
    const/4 v3, 0x3

    .line 5
    if-ge v1, v3, :cond_1

    .line 6
    .line 7
    sget-object v3, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 8
    .line 9
    add-int/lit8 v4, p1, -0x1

    .line 10
    .line 11
    sub-int/2addr v4, v1

    .line 12
    invoke-virtual {v3, v4, p2, p3}, Lcom/ninja/engine/oO0oooOO;->OooOOOo(I[Ljava/lang/StackTraceElement;Ljava/util/List;)I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eq v3, v2, :cond_0

    .line 17
    .line 18
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    :goto_1
    invoke-static {p1, p2}, Lcom/ninja/engine/MB;->OooO00o(Ljava/lang/Object;Ljava/lang/Object;)Lcom/ninja/engine/kd;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    goto :goto_1
.end method

.method public final OooOOOo(I[Ljava/lang/StackTraceElement;Ljava/util/List;)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I[",
            "Ljava/lang/StackTraceElement;",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-static {p2, p1}, Lcom/ninja/engine/o0OoOoOo;->o0oooO0([Ljava/lang/Object;I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/StackTraceElement;

    .line 6
    .line 7
    const/4 p2, -0x1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return p2

    .line 11
    :cond_0
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/lang/StackTraceElement;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-static {v2, v3}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-static {v2, v3}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-static {v1, v2}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_1

    .line 69
    .line 70
    move p2, v0

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    :goto_1
    return p2
.end method

.method public final OooOOo(Lcom/ninja/engine/oooO;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oooOOO0O;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/oooOOO0O;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOO0O;->o000O0oO()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    return-object p1
.end method

.method public final OooOOo0()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/ninja/engine/oO0oooOO$OooO00o<",
            "*>;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0o0:Lcom/ninja/engine/oO00o0O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Oooo0;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final OooOo()V
    .locals 6

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0oo:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getWriteHoldCount()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getReadHoldCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    const/4 v4, 0x0

    .line 21
    :goto_1
    if-ge v4, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v4, v4, 0x1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    .line 34
    .line 35
    .line 36
    :try_start_0
    sget v4, Lcom/ninja/engine/oO0oooOO;->installations:I

    .line 37
    .line 38
    const/4 v5, 0x1

    .line 39
    add-int/2addr v4, v5

    .line 40
    sput v4, Lcom/ninja/engine/oO0oooOO;->installations:I

    .line 41
    .line 42
    sget v4, Lcom/ninja/engine/oO0oooOO;->installations:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    if-le v4, v5, :cond_3

    .line 45
    .line 46
    :goto_2
    if-ge v3, v2, :cond_2

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 49
    .line 50
    .line 51
    add-int/lit8 v3, v3, 0x1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    :try_start_1
    sget-object v4, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 59
    .line 60
    invoke-virtual {v4}, Lcom/ninja/engine/oO0oooOO;->Oooo0o()V

    .line 61
    .line 62
    .line 63
    sget-object v4, Lcom/ninja/engine/o000oOoo;->OooO00o:Lcom/ninja/engine/o000oOoo;

    .line 64
    .line 65
    invoke-virtual {v4}, Lcom/ninja/engine/o000oOoo;->OooO00o()Z

    .line 66
    .line 67
    .line 68
    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    if-eqz v4, :cond_5

    .line 70
    .line 71
    :goto_3
    if-ge v3, v2, :cond_4

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 74
    .line 75
    .line 76
    add-int/lit8 v3, v3, 0x1

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_4
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_5
    :try_start_2
    sget-object v4, Lcom/ninja/engine/oO0oooOO;->OooOO0O:Lcom/ninja/engine/oo0OO00;

    .line 84
    .line 85
    if-eqz v4, :cond_6

    .line 86
    .line 87
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 88
    .line 89
    invoke-interface {v4, v5}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    goto :goto_4

    .line 93
    :catchall_0
    move-exception v4

    .line 94
    goto :goto_6

    .line 95
    :cond_6
    :goto_4
    sget-object v4, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 96
    .line 97
    :goto_5
    if-ge v3, v2, :cond_7

    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 100
    .line 101
    .line 102
    add-int/lit8 v3, v3, 0x1

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :goto_6
    if-ge v3, v2, :cond_8

    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 112
    .line 113
    .line 114
    add-int/lit8 v3, v3, 0x1

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_8
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 118
    .line 119
    .line 120
    throw v4
.end method

.method public final OooOo0()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/ninja/engine/oO0oooOO;->OooOO0:Z

    .line 2
    .line 3
    return v0
.end method

.method public final OooOo00()Lcom/ninja/engine/oo0OO00;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0OO00<",
            "Ljava/lang/Boolean;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 3
    .line 4
    const-string v1, "kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach"

    .line 5
    .line 6
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Class;->getConstructors()[Ljava/lang/reflect/Constructor;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    aget-object v1, v1, v2

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-static {v1, v2}, Lcom/ninja/engine/YB;->OooOOo0(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/ninja/engine/oo0OO00;

    .line 29
    .line 30
    invoke-static {v1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    goto :goto_1

    .line 35
    :catchall_0
    move-exception v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v1, Ljava/lang/NullPointerException;

    .line 38
    .line 39
    const-string v2, "null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>"

    .line 40
    .line 41
    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    :goto_0
    sget-object v2, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 46
    .line 47
    invoke-static {v1}, Lcom/ninja/engine/an;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :goto_1
    invoke-static {v1}, Lcom/ninja/engine/Zm;->OooO(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_1

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_1
    move-object v0, v1

    .line 63
    :goto_2
    check-cast v0, Lcom/ninja/engine/oo0OO00;

    .line 64
    .line 65
    return-object v0
.end method

.method public final OooOo0O()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/ninja/engine/oO0oooOO;->OooO:Z

    .line 2
    .line 3
    return v0
.end method

.method public final OooOo0o(Lcom/ninja/engine/oooO;)Ljava/lang/String;
    .locals 9
    .param p1    # Lcom/ninja/engine/oooO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0oo:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getWriteHoldCount()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getReadHoldCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    const/4 v4, 0x0

    .line 21
    :goto_1
    if-ge v4, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v4, v4, 0x1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    .line 34
    .line 35
    .line 36
    :try_start_0
    sget-object v4, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 37
    .line 38
    invoke-virtual {v4}, Lcom/ninja/engine/oO0oooOO;->OooOoO()Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_6

    .line 43
    .line 44
    invoke-virtual {v4}, Lcom/ninja/engine/oO0oooOO;->OooOOo0()Ljava/util/Set;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    new-instance v5, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    :cond_2
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-eqz v6, :cond_3

    .line 62
    .line 63
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    move-object v7, v6

    .line 68
    check-cast v7, Lcom/ninja/engine/oO0oooOO$OooO00o;

    .line 69
    .line 70
    iget-object v7, v7, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 71
    .line 72
    invoke-interface {v7}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    sget-object v8, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    .line 77
    .line 78
    invoke-interface {v7, v8}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    if-eqz v7, :cond_2

    .line 83
    .line 84
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    goto :goto_5

    .line 90
    :cond_3
    const/16 v4, 0xa

    .line 91
    .line 92
    invoke-static {v5, v4}, Lcom/ninja/engine/o0oooOo0;->Ooooo00(Ljava/lang/Iterable;I)I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    invoke-static {v4}, Lcom/ninja/engine/J0;->OooOO0(I)I

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    const/16 v6, 0x10

    .line 101
    .line 102
    invoke-static {v4, v6}, Lcom/ninja/engine/Ck;->OooOo0(II)I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 107
    .line 108
    invoke-direct {v6, v4}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-eqz v5, :cond_4

    .line 120
    .line 121
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    move-object v7, v5

    .line 126
    check-cast v7, Lcom/ninja/engine/oO0oooOO$OooO00o;

    .line 127
    .line 128
    iget-object v7, v7, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOOoo:Lcom/ninja/engine/oOo00OOO;

    .line 129
    .line 130
    invoke-interface {v7}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    invoke-static {v7}, Lcom/ninja/engine/oooOO0oo;->OooOoo0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oooO;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    check-cast v5, Lcom/ninja/engine/oO0oooOO$OooO00o;

    .line 139
    .line 140
    iget-object v5, v5, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOo00:Lcom/ninja/engine/oO0ooOO0;

    .line 141
    .line 142
    invoke-interface {v6, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_4
    new-instance v4, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 149
    .line 150
    .line 151
    sget-object v5, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 152
    .line 153
    const-string v7, ""

    .line 154
    .line 155
    invoke-virtual {v5, p1, v6, v4, v7}, Lcom/ninja/engine/oO0oooOO;->OooO0Oo(Lcom/ninja/engine/oooO;Ljava/util/Map;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    const-string v4, "StringBuilder().apply(builderAction).toString()"

    .line 163
    .line 164
    invoke-static {p1, v4}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 165
    .line 166
    .line 167
    :goto_4
    if-ge v3, v2, :cond_5

    .line 168
    .line 169
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 170
    .line 171
    .line 172
    add-int/lit8 v3, v3, 0x1

    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_5
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 176
    .line 177
    .line 178
    return-object p1

    .line 179
    :cond_6
    :try_start_1
    const-string p1, "Debug probes are not installed"

    .line 180
    .line 181
    new-instance v4, Ljava/lang/IllegalStateException;

    .line 182
    .line 183
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-direct {v4, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 191
    :goto_5
    if-ge v3, v2, :cond_7

    .line 192
    .line 193
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 194
    .line 195
    .line 196
    add-int/lit8 v3, v3, 0x1

    .line 197
    .line 198
    goto :goto_5

    .line 199
    :cond_7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 200
    .line 201
    .line 202
    throw p1
.end method

.method public final OooOoO()Z
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/oO0oooOO;->installations:I

    .line 2
    .line 3
    if-lez v0, :cond_0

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

.method public final OooOoO0(Lcom/ninja/engine/oO0oooOO$OooO00o;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0oooOO$OooO00o<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOo00:Lcom/ninja/engine/oO0ooOO0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oO0ooOO0;->OooO0OO()Lcom/ninja/engine/oO0OoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    sget-object v2, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    .line 11
    .line 12
    invoke-interface {v0, v2}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/ninja/engine/oooO;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {v0}, Lcom/ninja/engine/oooO;->OooOOO0()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    return v1

    .line 28
    :cond_1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0o0:Lcom/ninja/engine/oO00o0O;

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO00o0O;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_2
    :goto_0
    return v1
.end method

.method public final OooOoOO(Ljava/lang/StackTraceElement;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x2

    .line 6
    const/4 v1, 0x0

    .line 7
    const-string v2, "kotlinx.coroutines"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-static {p1, v2, v3, v0, v1}, Lcom/ninja/engine/gw;->o000oooo(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final OooOoo(Lcom/ninja/engine/oO0o0O;)Lcom/ninja/engine/oO0oooOO$OooO00o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0o0O;",
            ")",
            "Lcom/ninja/engine/oO0oooOO$OooO00o<",
            "*>;"
        }
    .end annotation

    .line 1
    :goto_0
    instance-of v0, p1, Lcom/ninja/engine/oO0oooOO$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/oO0oooOO$OooO00o;

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-interface {p1}, Lcom/ninja/engine/oO0o0O;->OooOo00()Lcom/ninja/engine/oO0o0O;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 p1, 0x0

    .line 16
    :goto_1
    return-object p1
.end method

.method public final OooOoo0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oO0oooOO$OooO00o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)",
            "Lcom/ninja/engine/oO0oooOO$OooO00o<",
            "*>;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oO0o0O;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lcom/ninja/engine/oO0o0O;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p1, v1

    .line 10
    :goto_0
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0oooOO;->OooOoo(Lcom/ninja/engine/oO0o0O;)Lcom/ninja/engine/oO0oooOO$OooO00o;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :cond_1
    return-object v1
.end method

.method public final OooOooO(Ljava/io/PrintStream;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/PrintStream;",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;)V"
        }
    .end annotation

    .line 1
    check-cast p2, Ljava/lang/Iterable;

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/StackTraceElement;

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "\n\tat "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-void
.end method

.method public final OooOooo(Lcom/ninja/engine/oO0oooOO$OooO00o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0oooOO$OooO00o<",
            "*>;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0o0:Lcom/ninja/engine/oO00o0O;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO00o0O;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOo00:Lcom/ninja/engine/oO0ooOO0;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/ninja/engine/oO0ooOO0;->OooO0o()Lcom/ninja/engine/oO0o0O;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0oooOO;->Oooo0(Lcom/ninja/engine/oO0o0O;)Lcom/ninja/engine/oO0o0O;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooOO0o:Lcom/ninja/engine/oO00o0O;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO00o0O;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method public final Oooo(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x22

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final Oooo0(Lcom/ninja/engine/oO0o0O;)Lcom/ninja/engine/oO0o0O;
    .locals 1

    .line 1
    :cond_0
    invoke-interface {p1}, Lcom/ninja/engine/oO0o0O;->OooOo00()Lcom/ninja/engine/oO0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_1
    invoke-interface {p1}, Lcom/ninja/engine/oO0o0O;->Oooo0OO()Ljava/lang/StackTraceElement;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-object p1
.end method

.method public final Oooo000(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)",
            "Lcom/ninja/engine/oOo00OOO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oooOO;->OooOoO()Z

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0oooOO;->OooOoo0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oO0oooOO$OooO00o;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_1
    sget-boolean v0, Lcom/ninja/engine/oO0oooOO;->OooOO0:Z

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    new-instance v0, Ljava/lang/Exception;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO0oooOO;->Oooo0O0(Ljava/lang/Throwable;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO0oooOO;->Oooo0oo(Ljava/util/List;)Lcom/ninja/engine/Pu;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 v0, 0x0

    .line 34
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oO0oooOO;->OooO0o0(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/Pu;)Lcom/ninja/engine/oOo00OOO;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public final Oooo00O(Lcom/ninja/engine/oOo00OOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "RUNNING"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oO0oooOO;->OoooO0O(Lcom/ninja/engine/oOo00OOO;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Oooo00o(Lcom/ninja/engine/oOo00OOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "SUSPENDED"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oO0oooOO;->OoooO0O(Lcom/ninja/engine/oOo00OOO;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Oooo0O0(Ljava/lang/Throwable;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Throwable;",
            ">(TT;)",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    array-length v0, p1

    .line 6
    array-length v1, p1

    .line 7
    const/4 v2, -0x1

    .line 8
    add-int/2addr v1, v2

    .line 9
    if-ltz v1, :cond_2

    .line 10
    .line 11
    :goto_0
    add-int/lit8 v3, v1, -0x1

    .line 12
    .line 13
    aget-object v4, p1, v1

    .line 14
    .line 15
    invoke-virtual {v4}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const-string v5, "kotlin.coroutines.jvm.internal.DebugProbesKt"

    .line 20
    .line 21
    invoke-static {v4, v5}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    move v2, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    if-gez v3, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v1, v3

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    :goto_1
    sget-boolean v1, Lcom/ninja/engine/oO0oooOO;->OooO:Z

    .line 35
    .line 36
    const-string v3, "Coroutine creation stacktrace"

    .line 37
    .line 38
    if-nez v1, :cond_5

    .line 39
    .line 40
    sub-int/2addr v0, v2

    .line 41
    new-instance v1, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 44
    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    :goto_2
    if-ge v4, v0, :cond_4

    .line 48
    .line 49
    if-nez v4, :cond_3

    .line 50
    .line 51
    invoke-static {v3}, Lcom/ninja/engine/Qu;->OooO0Oo(Ljava/lang/String;)Ljava/lang/StackTraceElement;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    add-int v5, v4, v2

    .line 57
    .line 58
    aget-object v5, p1, v5

    .line 59
    .line 60
    :goto_3
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    add-int/lit8 v4, v4, 0x1

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    return-object v1

    .line 67
    :cond_5
    new-instance v1, Ljava/util/ArrayList;

    .line 68
    .line 69
    sub-int v4, v0, v2

    .line 70
    .line 71
    add-int/lit8 v4, v4, 0x1

    .line 72
    .line 73
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 74
    .line 75
    .line 76
    invoke-static {v3}, Lcom/ninja/engine/Qu;->OooO0Oo(Ljava/lang/String;)Ljava/lang/StackTraceElement;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 84
    .line 85
    :goto_5
    if-ge v2, v0, :cond_a

    .line 86
    .line 87
    aget-object v3, p1, v2

    .line 88
    .line 89
    invoke-virtual {p0, v3}, Lcom/ninja/engine/oO0oooOO;->OooOoOO(Ljava/lang/StackTraceElement;)Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-eqz v3, :cond_9

    .line 94
    .line 95
    aget-object v3, p1, v2

    .line 96
    .line 97
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    add-int/lit8 v3, v2, 0x1

    .line 101
    .line 102
    :goto_6
    if-ge v3, v0, :cond_6

    .line 103
    .line 104
    aget-object v4, p1, v3

    .line 105
    .line 106
    invoke-virtual {p0, v4}, Lcom/ninja/engine/oO0oooOO;->OooOoOO(Ljava/lang/StackTraceElement;)Z

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    if-eqz v4, :cond_6

    .line 111
    .line 112
    add-int/lit8 v3, v3, 0x1

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_6
    add-int/lit8 v4, v3, -0x1

    .line 116
    .line 117
    move v5, v4

    .line 118
    :goto_7
    if-le v5, v2, :cond_7

    .line 119
    .line 120
    aget-object v6, p1, v5

    .line 121
    .line 122
    invoke-virtual {v6}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    if-nez v6, :cond_7

    .line 127
    .line 128
    add-int/lit8 v5, v5, -0x1

    .line 129
    .line 130
    goto :goto_7

    .line 131
    :cond_7
    if-le v5, v2, :cond_8

    .line 132
    .line 133
    if-ge v5, v4, :cond_8

    .line 134
    .line 135
    aget-object v2, p1, v5

    .line 136
    .line 137
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    :cond_8
    aget-object v2, p1, v4

    .line 141
    .line 142
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move v2, v3

    .line 146
    goto :goto_5

    .line 147
    :cond_9
    aget-object v3, p1, v2

    .line 148
    .line 149
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_a
    return-object v1
.end method

.method public final Oooo0OO(Z)V
    .locals 0

    .line 1
    sput-boolean p1, Lcom/ninja/engine/oO0oooOO;->OooOO0:Z

    .line 2
    .line 3
    return-void
.end method

.method public final Oooo0o()V
    .locals 8

    .line 1
    sget-object v5, Lcom/ninja/engine/oO0oooOO$OooO0oo;->OooOo00:Lcom/ninja/engine/oO0oooOO$OooO0oo;

    .line 2
    .line 3
    const/16 v6, 0x15

    .line 4
    .line 5
    const/4 v7, 0x0

    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    const-string v3, "Coroutines Debugger Cleaner"

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/jz;->OooO0OO(ZZLjava/lang/ClassLoader;Ljava/lang/String;ILcom/ninja/engine/oo0OO00o;ILjava/lang/Object;)Ljava/lang/Thread;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0Oo:Ljava/lang/Thread;

    .line 17
    .line 18
    return-void
.end method

.method public final Oooo0o0(Z)V
    .locals 0

    .line 1
    sput-boolean p1, Lcom/ninja/engine/oO0oooOO;->OooO:Z

    .line 2
    .line 3
    return-void
.end method

.method public final Oooo0oO()V
    .locals 2

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0Oo:Ljava/lang/Thread;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    sput-object v1, Lcom/ninja/engine/oO0oooOO;->OooO0Oo:Ljava/lang/Thread;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Thread;->join()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final Oooo0oo(Ljava/util/List;)Lcom/ninja/engine/Pu;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;)",
            "Lcom/ninja/engine/Pu;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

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
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-interface {p1, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/lang/StackTraceElement;

    .line 27
    .line 28
    new-instance v2, Lcom/ninja/engine/Pu;

    .line 29
    .line 30
    invoke-direct {v2, v1, v0}, Lcom/ninja/engine/Pu;-><init>(Lcom/ninja/engine/oO0o0O;Ljava/lang/StackTraceElement;)V

    .line 31
    .line 32
    .line 33
    move-object v1, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-object v1
.end method

.method public final OoooO(Lcom/ninja/engine/oO0oooOO$OooO00o;Lcom/ninja/engine/oOo00OOO;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0oooOO$OooO00o<",
            "*>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0oo:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 8
    .line 9
    .line 10
    :try_start_0
    sget-object v1, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/ninja/engine/oO0oooOO;->OooOoO()Z

    .line 13
    .line 14
    .line 15
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    :try_start_1
    iget-object p1, p1, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOo00:Lcom/ninja/engine/oO0ooOO0;

    .line 23
    .line 24
    invoke-virtual {p1, p3, p2}, Lcom/ninja/engine/oO0ooOO0;->OooOO0(Ljava/lang/String;Lcom/ninja/engine/oOo00OOO;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 35
    .line 36
    .line 37
    throw p1
.end method

.method public final OoooO0(Lcom/ninja/engine/oO0o0O;Ljava/lang/String;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0oo:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 8
    .line 9
    .line 10
    :try_start_0
    sget-object v1, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/ninja/engine/oO0oooOO;->OooOoO()Z

    .line 13
    .line 14
    .line 15
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    :try_start_1
    sget-object v2, Lcom/ninja/engine/oO0oooOO;->OooOO0o:Lcom/ninja/engine/oO00o0O;

    .line 23
    .line 24
    invoke-virtual {v2, p1}, Lcom/ninja/engine/oO00o0O;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Lcom/ninja/engine/oO0ooOO0;

    .line 29
    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-virtual {v1, p1}, Lcom/ninja/engine/oO0oooOO;->OooOoo(Lcom/ninja/engine/oO0o0O;)Lcom/ninja/engine/oO0oooOO$OooO00o;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    if-eqz v3, :cond_6

    .line 38
    .line 39
    iget-object v3, v3, Lcom/ninja/engine/oO0oooOO$OooO00o;->OooOo00:Lcom/ninja/engine/oO0ooOO0;

    .line 40
    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    invoke-virtual {v3}, Lcom/ninja/engine/oO0ooOO0;->OooO0o()Lcom/ninja/engine/oO0o0O;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    if-eqz v4, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1, v4}, Lcom/ninja/engine/oO0oooOO;->Oooo0(Lcom/ninja/engine/oO0o0O;)Lcom/ninja/engine/oO0o0O;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    const/4 v4, 0x0

    .line 58
    :goto_0
    if-eqz v4, :cond_4

    .line 59
    .line 60
    invoke-virtual {v2, v4}, Lcom/ninja/engine/oO00o0O;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    :cond_4
    :goto_1
    move-object v4, p1

    .line 64
    check-cast v4, Lcom/ninja/engine/oOo00OOO;

    .line 65
    .line 66
    invoke-virtual {v3, p2, v4}, Lcom/ninja/engine/oO0ooOO0;->OooOO0(Ljava/lang/String;Lcom/ninja/engine/oOo00OOO;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, p1}, Lcom/ninja/engine/oO0oooOO;->Oooo0(Lcom/ninja/engine/oO0o0O;)Lcom/ninja/engine/oO0o0O;

    .line 70
    .line 71
    .line 72
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    if-nez p1, :cond_5

    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_5
    :try_start_2
    invoke-interface {v2, p1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_6
    :goto_2
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :goto_3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 93
    .line 94
    .line 95
    throw p1
.end method

.method public final OoooO00()V
    .locals 6

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oooOO;->OooO0oo:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getWriteHoldCount()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getReadHoldCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    const/4 v4, 0x0

    .line 21
    :goto_1
    if-ge v4, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v4, v4, 0x1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    .line 34
    .line 35
    .line 36
    :try_start_0
    sget-object v4, Lcom/ninja/engine/oO0oooOO;->OooO00o:Lcom/ninja/engine/oO0oooOO;

    .line 37
    .line 38
    invoke-virtual {v4}, Lcom/ninja/engine/oO0oooOO;->OooOoO()Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_8

    .line 43
    .line 44
    sget v5, Lcom/ninja/engine/oO0oooOO;->installations:I

    .line 45
    .line 46
    add-int/lit8 v5, v5, -0x1

    .line 47
    .line 48
    sput v5, Lcom/ninja/engine/oO0oooOO;->installations:I

    .line 49
    .line 50
    sget v5, Lcom/ninja/engine/oO0oooOO;->installations:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    if-eqz v5, :cond_3

    .line 53
    .line 54
    :goto_2
    if-ge v3, v2, :cond_2

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 57
    .line 58
    .line 59
    add-int/lit8 v3, v3, 0x1

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    :try_start_1
    invoke-virtual {v4}, Lcom/ninja/engine/oO0oooOO;->Oooo0oO()V

    .line 67
    .line 68
    .line 69
    sget-object v4, Lcom/ninja/engine/oO0oooOO;->OooO0o0:Lcom/ninja/engine/oO00o0O;

    .line 70
    .line 71
    invoke-virtual {v4}, Lcom/ninja/engine/oO00o0O;->clear()V

    .line 72
    .line 73
    .line 74
    sget-object v4, Lcom/ninja/engine/oO0oooOO;->OooOO0o:Lcom/ninja/engine/oO00o0O;

    .line 75
    .line 76
    invoke-virtual {v4}, Lcom/ninja/engine/oO00o0O;->clear()V

    .line 77
    .line 78
    .line 79
    sget-object v4, Lcom/ninja/engine/o000oOoo;->OooO00o:Lcom/ninja/engine/o000oOoo;

    .line 80
    .line 81
    invoke-virtual {v4}, Lcom/ninja/engine/o000oOoo;->OooO00o()Z

    .line 82
    .line 83
    .line 84
    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    if-eqz v4, :cond_5

    .line 86
    .line 87
    :goto_3
    if-ge v3, v2, :cond_4

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 90
    .line 91
    .line 92
    add-int/lit8 v3, v3, 0x1

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_4
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_5
    :try_start_2
    sget-object v4, Lcom/ninja/engine/oO0oooOO;->OooOO0O:Lcom/ninja/engine/oo0OO00;

    .line 100
    .line 101
    if-eqz v4, :cond_6

    .line 102
    .line 103
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 104
    .line 105
    invoke-interface {v4, v5}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    goto :goto_4

    .line 109
    :catchall_0
    move-exception v4

    .line 110
    goto :goto_6

    .line 111
    :cond_6
    :goto_4
    sget-object v4, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 112
    .line 113
    :goto_5
    if-ge v3, v2, :cond_7

    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 116
    .line 117
    .line 118
    add-int/lit8 v3, v3, 0x1

    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_8
    :try_start_3
    const-string v4, "Agent was not installed"

    .line 126
    .line 127
    new-instance v5, Ljava/lang/IllegalStateException;

    .line 128
    .line 129
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-direct {v5, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 137
    :goto_6
    if-ge v3, v2, :cond_9

    .line 138
    .line 139
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    .line 140
    .line 141
    .line 142
    add-int/lit8 v3, v3, 0x1

    .line 143
    .line 144
    goto :goto_6

    .line 145
    :cond_9
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    .line 146
    .line 147
    .line 148
    throw v4
.end method

.method public final OoooO0O(Lcom/ninja/engine/oOo00OOO;Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oooOO;->OooOoO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const-string v0, "RUNNING"

    .line 9
    .line 10
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    sget-object v0, Lcom/ninja/engine/O0000O;->OooOoO0:Lcom/ninja/engine/O0000O;

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    const/16 v2, 0x1e

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    invoke-virtual {v0, v3, v1, v2}, Lcom/ninja/engine/O0000O;->OooOO0(III)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    instance-of v0, p1, Lcom/ninja/engine/oO0o0O;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    check-cast p1, Lcom/ninja/engine/oO0o0O;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    :goto_0
    if-nez p1, :cond_2

    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oO0oooOO;->OoooO0(Lcom/ninja/engine/oO0o0O;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0oooOO;->OooOoo0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oO0oooOO$OooO00o;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-nez v0, :cond_4

    .line 48
    .line 49
    return-void

    .line 50
    :cond_4
    invoke-virtual {p0, v0, p1, p2}, Lcom/ninja/engine/oO0oooOO;->OoooO(Lcom/ninja/engine/oO0oooOO$OooO00o;Lcom/ninja/engine/oOo00OOO;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method
