.class public final Lcom/ninja/engine/oO0o000o$OooO0OO;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0o000o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCoroutineScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n+ 2 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler\n+ 3 AtomicFU.common.kt\nkotlinx/atomicfu/AtomicFU_commonKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Tasks.kt\nkotlinx/coroutines/scheduling/Task\n+ 6 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,981:1\n287#2:982\n288#2:985\n275#2:986\n289#2,4:987\n294#2:991\n284#2,2:994\n270#2:997\n279#2:998\n273#2:999\n270#2:1000\n468#3,2:983\n1#4:992\n82#5:993\n20#6:996\n*S KotlinDebug\n*F\n+ 1 CoroutineScheduler.kt\nkotlinx/coroutines/scheduling/CoroutineScheduler$Worker\n*L\n645#1:982\n645#1:985\n645#1:986\n645#1:987,4\n659#1:991\n764#1:994,2\n812#1:997\n838#1:998\n838#1:999\n908#1:1000\n645#1:983,2\n747#1:993\n808#1:996\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooOoO:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/dK;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public OooOo:Z
    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public OooOo0:J

.field public OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public OooOo0O:J

.field public OooOo0o:I

.field public final synthetic OooOoO0:Lcom/ninja/engine/oO0o000o;

.field private volatile indexInArray:I

.field private volatile nextParkedWorker:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field volatile synthetic workerCtl:I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/ninja/engine/oO0o000o$OooO0OO;

    .line 2
    .line 3
    const-string v1, "workerCtl"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO0o000o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Ljava/lang/Thread;->setDaemon(Z)V

    new-instance p1, Lcom/ninja/engine/dK;

    invoke-direct {p1}, Lcom/ninja/engine/dK;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOoo:Lcom/ninja/engine/dK;

    sget-object p1, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOo0O:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    iput-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    const/4 p1, 0x0

    iput p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->workerCtl:I

    sget-object p1, Lcom/ninja/engine/oO0o000o;->OooOooO:Lcom/ninja/engine/dx;

    iput-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->nextParkedWorker:Ljava/lang/Object;

    sget-object p1, Lcom/ninja/engine/vk;->OooOOoo:Lcom/ninja/engine/vk$OooO00o;

    invoke-virtual {p1}, Lcom/ninja/engine/vk$OooO00o;->OooOO0o()I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0o:I

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO0o000o;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/oO0o000o$OooO0OO;-><init>(Lcom/ninja/engine/oO0o000o;)V

    invoke-virtual {p0, p2}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOOo(I)V

    return-void
.end method

.method public static final synthetic OooO00o(Lcom/ninja/engine/oO0o000o$OooO0OO;)Lcom/ninja/engine/oO0o000o;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final OooO()Lcom/ninja/engine/oO0o000o;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooO00o(Lcom/ninja/engine/oO0o000o$OooO0OO;)Lcom/ninja/engine/oO0o000o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final OooO0O0(I)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/oO0o000o;->OooOoo0:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 7
    .line 8
    const-wide/32 v1, -0x200000

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1, v1, v2}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->addAndGet(Ljava/lang/Object;J)J

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 15
    .line 16
    sget-object v0, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOo0o:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 17
    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    sget-object p1, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOo0O:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 21
    .line 22
    iput-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public final OooO0OO(I)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object p1, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00(Lcom/ninja/engine/oO0o000o$OooO0Oo;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/ninja/engine/oO0o000o;->Oooooo()V

    .line 15
    .line 16
    .line 17
    :cond_1
    return-void
.end method

.method public final OooO0Oo(Lcom/ninja/engine/Qx;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/Qx;->OooOo00:Lcom/ninja/engine/Rx;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Rx;->Ooooo0o()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOO0(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooO0OO(I)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Lcom/ninja/engine/oO0o000o;->OoooOo0(Lcom/ninja/engine/Qx;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooO0O0(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final OooO0o(Z)Lcom/ninja/engine/Qx;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooO0o0(Z)Lcom/ninja/engine/Qx;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOoo:Lcom/ninja/engine/dK;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/ninja/engine/dK;->OooO0oo()Lcom/ninja/engine/Qx;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_2

    .line 21
    .line 22
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/ninja/engine/oO0o000o;->OooOo:Lcom/ninja/engine/oo0o0oo;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/ninja/engine/OOO0000;->OooO0oO()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/ninja/engine/Qx;

    .line 31
    .line 32
    :cond_2
    if-nez p1, :cond_3

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0(Z)Lcom/ninja/engine/Qx;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :cond_3
    return-object p1
.end method

.method public final OooO0o0(Z)Lcom/ninja/engine/Qx;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 5
    .line 6
    iget p1, p1, Lcom/ninja/engine/oO0o000o;->OooOOoo:I

    .line 7
    .line 8
    mul-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOO0o(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOO()Lcom/ninja/engine/Qx;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    return-object v1

    .line 28
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOoo:Lcom/ninja/engine/dK;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/ninja/engine/dK;->OooO0oo()Lcom/ninja/engine/Qx;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_2
    if-nez p1, :cond_4

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOO()Lcom/ninja/engine/Qx;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_4

    .line 44
    .line 45
    return-object p1

    .line 46
    :cond_3
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOO()Lcom/ninja/engine/Qx;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_4

    .line 51
    .line 52
    return-object p1

    .line 53
    :cond_4
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0(Z)Lcom/ninja/engine/Qx;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1
.end method

.method public final OooO0oO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->indexInArray:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0oo()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->nextParkedWorker:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooOO0(I)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0:J

    .line 4
    .line 5
    iget-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 6
    .line 7
    sget-object v0, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOo0:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final OooOO0O()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->nextParkedWorker:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oO0o000o;->OooOooO:Lcom/ninja/engine/dx;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public final OooOO0o(I)I
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0o:I

    .line 2
    .line 3
    shl-int/lit8 v1, v0, 0xd

    .line 4
    .line 5
    xor-int/2addr v0, v1

    .line 6
    shr-int/lit8 v1, v0, 0x11

    .line 7
    .line 8
    xor-int/2addr v0, v1

    .line 9
    shl-int/lit8 v1, v0, 0x5

    .line 10
    .line 11
    xor-int/2addr v0, v1

    .line 12
    iput v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0o:I

    .line 13
    .line 14
    add-int/lit8 v1, p1, -0x1

    .line 15
    .line 16
    and-int v2, v1, p1

    .line 17
    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    and-int p1, v0, v1

    .line 21
    .line 22
    return p1

    .line 23
    :cond_0
    const v1, 0x7fffffff

    .line 24
    .line 25
    .line 26
    and-int/2addr v0, v1

    .line 27
    rem-int/2addr v0, p1

    .line 28
    return v0
.end method

.method public final OooOOO()Lcom/ninja/engine/Qx;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOO0o(I)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/ninja/engine/oO0o000o;->OooOo0o:Lcom/ninja/engine/oo0o0oo;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/ninja/engine/OOO0000;->OooO0oO()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/ninja/engine/Qx;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 22
    .line 23
    iget-object v0, v0, Lcom/ninja/engine/oO0o000o;->OooOo:Lcom/ninja/engine/oo0o0oo;

    .line 24
    .line 25
    :goto_0
    invoke-virtual {v0}, Lcom/ninja/engine/OOO0000;->OooO0oO()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/ninja/engine/Qx;

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 33
    .line 34
    iget-object v0, v0, Lcom/ninja/engine/oO0o000o;->OooOo:Lcom/ninja/engine/oo0o0oo;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/ninja/engine/OOO0000;->OooO0oO()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/ninja/engine/Qx;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 46
    .line 47
    iget-object v0, v0, Lcom/ninja/engine/oO0o000o;->OooOo0o:Lcom/ninja/engine/oo0o0oo;

    .line 48
    .line 49
    goto :goto_0
.end method

.method public final OooOOO0()V
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iget-object v4, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 14
    .line 15
    iget-wide v4, v4, Lcom/ninja/engine/oO0o000o;->OooOo0:J

    .line 16
    .line 17
    add-long/2addr v0, v4

    .line 18
    iput-wide v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0:J

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 21
    .line 22
    iget-wide v0, v0, Lcom/ninja/engine/oO0o000o;->OooOo0:J

    .line 23
    .line 24
    invoke-static {v0, v1}, Ljava/util/concurrent/locks/LockSupport;->parkNanos(J)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    iget-wide v4, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0:J

    .line 32
    .line 33
    sub-long/2addr v0, v4

    .line 34
    cmp-long v4, v0, v2

    .line 35
    .line 36
    if-ltz v4, :cond_1

    .line 37
    .line 38
    iput-wide v2, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0:J

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0O()V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method

.method public final OooOOOO()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/4 v1, 0x0

    .line 3
    :goto_1
    iget-object v2, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 4
    .line 5
    invoke-virtual {v2}, Lcom/ninja/engine/oO0o000o;->isTerminated()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_3

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 12
    .line 13
    sget-object v3, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOo0o:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 14
    .line 15
    if-eq v2, v3, :cond_3

    .line 16
    .line 17
    iget-boolean v2, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo:Z

    .line 18
    .line 19
    invoke-virtual {p0, v2}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooO0o(Z)Lcom/ninja/engine/Qx;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-wide/16 v3, 0x0

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    iput-wide v3, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0O:J

    .line 28
    .line 29
    invoke-virtual {p0, v2}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooO0Oo(Lcom/ninja/engine/Qx;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iput-boolean v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo:Z

    .line 34
    .line 35
    iget-wide v5, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0O:J

    .line 36
    .line 37
    cmp-long v2, v5, v3

    .line 38
    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    sget-object v1, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOo0:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00(Lcom/ninja/engine/oO0o000o$OooO0Oo;)Z

    .line 48
    .line 49
    .line 50
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 51
    .line 52
    .line 53
    iget-wide v1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0O:J

    .line 54
    .line 55
    invoke-static {v1, v2}, Ljava/util/concurrent/locks/LockSupport;->parkNanos(J)V

    .line 56
    .line 57
    .line 58
    iput-wide v3, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0O:J

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOoo()V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    sget-object v0, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOo0o:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 66
    .line 67
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00(Lcom/ninja/engine/oO0o000o$OooO0Oo;)Z

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public final OooOOOo(I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 7
    .line 8
    iget-object v1, v1, Lcom/ninja/engine/oO0o000o;->OooOo0O:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "-worker-"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    const-string v1, "TERMINATED"

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0, v0}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iput p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->indexInArray:I

    .line 38
    .line 39
    return-void
.end method

.method public final OooOOo()Z
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOOoo:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 10
    .line 11
    :cond_1
    iget-wide v5, v0, Lcom/ninja/engine/oO0o000o;->controlState:J

    .line 12
    .line 13
    const-wide v3, 0x7ffffc0000000000L

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    and-long/2addr v3, v5

    .line 19
    const/16 v1, 0x2a

    .line 20
    .line 21
    shr-long/2addr v3, v1

    .line 22
    long-to-int v1, v3

    .line 23
    if-nez v1, :cond_2

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_2
    const-wide v3, 0x40000000000L

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    sub-long v7, v5, v3

    .line 33
    .line 34
    sget-object v3, Lcom/ninja/engine/oO0o000o;->OooOoo0:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 35
    .line 36
    move-object v4, v0

    .line 37
    invoke-virtual/range {v3 .. v8}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->compareAndSet(Ljava/lang/Object;JJ)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    sget-object v0, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOOoo:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 46
    .line 47
    :goto_0
    return v2
.end method

.method public final OooOOo0(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->nextParkedWorker:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public final OooOOoo()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOO0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oO0o000o;->OoooOO0(Lcom/ninja/engine/oO0o000o$OooO0OO;)Z

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 v0, -0x1

    .line 14
    iput v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->workerCtl:I

    .line 15
    .line 16
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOO0O()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    iget v1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->workerCtl:I

    .line 23
    .line 24
    if-ne v1, v0, :cond_2

    .line 25
    .line 26
    iget-object v1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/ninja/engine/oO0o000o;->isTerminated()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_2

    .line 33
    .line 34
    iget-object v1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 35
    .line 36
    sget-object v2, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOo0o:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 37
    .line 38
    if-ne v1, v2, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    sget-object v1, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOo0:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00(Lcom/ninja/engine/oO0o000o$OooO0Oo;)Z

    .line 44
    .line 45
    .line 46
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOO0()V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    :goto_1
    return-void
.end method

.method public final OooOo0(Z)Lcom/ninja/engine/Qx;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 4
    .line 5
    iget-wide v1, v1, Lcom/ninja/engine/oO0o000o;->controlState:J

    .line 6
    .line 7
    const-wide/32 v3, 0x1fffff

    .line 8
    .line 9
    .line 10
    and-long/2addr v1, v3

    .line 11
    long-to-int v2, v1

    .line 12
    const/4 v1, 0x2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-ge v2, v1, :cond_0

    .line 15
    .line 16
    return-object v3

    .line 17
    :cond_0
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOO0o(I)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v4, v0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 22
    .line 23
    const-wide v5, 0x7fffffffffffffffL

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    const/4 v7, 0x0

    .line 29
    move-wide v8, v5

    .line 30
    :goto_0
    const-wide/16 v10, 0x0

    .line 31
    .line 32
    if-ge v7, v2, :cond_5

    .line 33
    .line 34
    const/4 v12, 0x1

    .line 35
    add-int/2addr v1, v12

    .line 36
    if-le v1, v2, :cond_1

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    :cond_1
    iget-object v12, v4, Lcom/ninja/engine/oO0o000o;->OooOoO0:Lcom/ninja/engine/tm;

    .line 40
    .line 41
    invoke-virtual {v12, v1}, Lcom/ninja/engine/tm;->OooO0O0(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v12

    .line 45
    check-cast v12, Lcom/ninja/engine/oO0o000o$OooO0OO;

    .line 46
    .line 47
    if-eqz v12, :cond_4

    .line 48
    .line 49
    if-eq v12, v0, :cond_4

    .line 50
    .line 51
    iget-object v13, v0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOoo:Lcom/ninja/engine/dK;

    .line 52
    .line 53
    iget-object v12, v12, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOoo:Lcom/ninja/engine/dK;

    .line 54
    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    invoke-virtual {v13, v12}, Lcom/ninja/engine/dK;->OooOO0O(Lcom/ninja/engine/dK;)J

    .line 58
    .line 59
    .line 60
    move-result-wide v12

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    invoke-virtual {v13, v12}, Lcom/ninja/engine/dK;->OooOO0o(Lcom/ninja/engine/dK;)J

    .line 63
    .line 64
    .line 65
    move-result-wide v12

    .line 66
    :goto_1
    const-wide/16 v14, -0x1

    .line 67
    .line 68
    cmp-long v16, v12, v14

    .line 69
    .line 70
    if-nez v16, :cond_3

    .line 71
    .line 72
    iget-object v1, v0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOoo:Lcom/ninja/engine/dK;

    .line 73
    .line 74
    invoke-virtual {v1}, Lcom/ninja/engine/dK;->OooO0oo()Lcom/ninja/engine/Qx;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    return-object v1

    .line 79
    :cond_3
    cmp-long v14, v12, v10

    .line 80
    .line 81
    if-lez v14, :cond_4

    .line 82
    .line 83
    invoke-static {v8, v9, v12, v13}, Ljava/lang/Math;->min(JJ)J

    .line 84
    .line 85
    .line 86
    move-result-wide v8

    .line 87
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_5
    cmp-long v1, v8, v5

    .line 91
    .line 92
    if-eqz v1, :cond_6

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_6
    move-wide v8, v10

    .line 96
    :goto_2
    iput-wide v8, v0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo0O:J

    .line 97
    .line 98
    return-object v3
.end method

.method public final OooOo00(Lcom/ninja/engine/oO0o000o$OooO0Oo;)Z
    .locals 6
    .param p1    # Lcom/ninja/engine/oO0o000o$OooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOOoo:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-eqz v1, :cond_1

    .line 11
    .line 12
    iget-object v2, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 13
    .line 14
    sget-object v3, Lcom/ninja/engine/oO0o000o;->OooOoo0:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 15
    .line 16
    const-wide v4, 0x40000000000L

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    invoke-virtual {v3, v2, v4, v5}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->addAndGet(Ljava/lang/Object;J)J

    .line 22
    .line 23
    .line 24
    :cond_1
    if-eq v0, p1, :cond_2

    .line 25
    .line 26
    iput-object p1, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 27
    .line 28
    :cond_2
    return v1
.end method

.method public final OooOo0O()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO0:Lcom/ninja/engine/oO0o000o;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/oO0o000o;->OooOoO0:Lcom/ninja/engine/tm;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    invoke-virtual {v0}, Lcom/ninja/engine/oO0o000o;->isTerminated()Z

    .line 7
    .line 8
    .line 9
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    monitor-exit v1

    .line 13
    return-void

    .line 14
    :cond_0
    :try_start_1
    iget-wide v2, v0, Lcom/ninja/engine/oO0o000o;->controlState:J

    .line 15
    .line 16
    const-wide/32 v4, 0x1fffff

    .line 17
    .line 18
    .line 19
    and-long/2addr v2, v4

    .line 20
    long-to-int v3, v2

    .line 21
    iget v2, v0, Lcom/ninja/engine/oO0o000o;->OooOOoo:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    if-gt v3, v2, :cond_1

    .line 24
    .line 25
    monitor-exit v1

    .line 26
    return-void

    .line 27
    :cond_1
    :try_start_2
    sget-object v2, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOoO:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 28
    .line 29
    const/4 v3, -0x1

    .line 30
    const/4 v6, 0x1

    .line 31
    invoke-virtual {v2, p0, v3, v6}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 32
    .line 33
    .line 34
    move-result v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    monitor-exit v1

    .line 38
    return-void

    .line 39
    :cond_2
    :try_start_3
    iget v2, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->indexInArray:I

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-virtual {p0, v3}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOOo(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p0, v2, v3}, Lcom/ninja/engine/oO0o000o;->o000oOoO(Lcom/ninja/engine/oO0o000o$OooO0OO;II)V

    .line 46
    .line 47
    .line 48
    sget-object v3, Lcom/ninja/engine/oO0o000o;->OooOoo0:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 49
    .line 50
    invoke-virtual {v3, v0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndDecrement(Ljava/lang/Object;)J

    .line 51
    .line 52
    .line 53
    move-result-wide v6

    .line 54
    and-long v3, v6, v4

    .line 55
    .line 56
    long-to-int v4, v3

    .line 57
    if-eq v4, v2, :cond_3

    .line 58
    .line 59
    iget-object v3, v0, Lcom/ninja/engine/oO0o000o;->OooOoO0:Lcom/ninja/engine/tm;

    .line 60
    .line 61
    invoke-virtual {v3, v4}, Lcom/ninja/engine/tm;->OooO0O0(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-static {v3}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    check-cast v3, Lcom/ninja/engine/oO0o000o$OooO0OO;

    .line 69
    .line 70
    iget-object v5, v0, Lcom/ninja/engine/oO0o000o;->OooOoO0:Lcom/ninja/engine/tm;

    .line 71
    .line 72
    invoke-virtual {v5, v2, v3}, Lcom/ninja/engine/tm;->OooO0OO(ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3, v2}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOOo(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v3, v4, v2}, Lcom/ninja/engine/oO0o000o;->o000oOoO(Lcom/ninja/engine/oO0o000o$OooO0OO;II)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    goto :goto_1

    .line 84
    :cond_3
    :goto_0
    iget-object v0, v0, Lcom/ninja/engine/oO0o000o;->OooOoO0:Lcom/ninja/engine/tm;

    .line 85
    .line 86
    const/4 v2, 0x0

    .line 87
    invoke-virtual {v0, v4, v2}, Lcom/ninja/engine/tm;->OooO0OO(ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 91
    .line 92
    monitor-exit v1

    .line 93
    sget-object v0, Lcom/ninja/engine/oO0o000o$OooO0Oo;->OooOo0o:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 94
    .line 95
    iput-object v0, p0, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0o000o$OooO0Oo;

    .line 96
    .line 97
    return-void

    .line 98
    :goto_1
    monitor-exit v1

    .line 99
    throw v0
.end method

.method public run()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o000o$OooO0OO;->OooOOOO()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
