.class public final Lcom/ninja/engine/oO00o0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0Oo0OOO;


# annotations
.annotation build Lcom/ninja/engine/yb;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oO00o0o0$OooO0O0;,
        Lcom/ninja/engine/oO00o0o0$OooO0OO;,
        Lcom/ninja/engine/oO00o0o0$OooO00o;,
        Lcom/ninja/engine/oO00o0o0$OooO0Oo;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/o0Oo0OOO<",
        "TE;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nConflatedBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflatedBroadcastChannel.kt\nkotlinx/coroutines/channels/ConflatedBroadcastChannel\n+ 2 AtomicFU.common.kt\nkotlinx/atomicfu/AtomicFU_commonKt\n+ 3 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,295:1\n155#2,2:296\n155#2,2:299\n155#2,2:301\n155#2,2:304\n155#2,2:308\n18#3:298\n1#4:303\n13536#5,2:306\n13536#5,2:310\n*S KotlinDebug\n*F\n+ 1 ConflatedBroadcastChannel.kt\nkotlinx/coroutines/channels/ConflatedBroadcastChannel\n*L\n74#1:296,2\n101#1:299,2\n121#1:301,2\n160#1:304,2\n245#1:308,2\n92#1:298\n166#1:306,2\n254#1:310,2\n*E\n"
.end annotation


# static fields
.field public static final OooOOoo:Lcom/ninja/engine/oO00o0o0$OooO0O0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOo:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final synthetic OooOo0:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

.field public static final synthetic OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public static final synthetic OooOo0O:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public static final OooOo0o:Lcom/ninja/engine/oO00o0o0$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooOoO0:Lcom/ninja/engine/oO00o0o0$OooO0OO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO00o0o0$OooO0OO<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private volatile synthetic _state:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic _updating:I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic onCloseHandler:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/oO00o0o0$OooO0O0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/oO00o0o0$OooO0O0;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/oO00o0o0;->OooOOoo:Lcom/ninja/engine/oO00o0o0$OooO0O0;

    .line 8
    .line 9
    new-instance v0, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Lcom/ninja/engine/oO00o0o0$OooO00o;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/ninja/engine/oO00o0o0;->OooOo0o:Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 15
    .line 16
    new-instance v0, Lcom/ninja/engine/dx;

    .line 17
    .line 18
    const-string v2, "UNDEFINED"

    .line 19
    .line 20
    invoke-direct {v0, v2}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/ninja/engine/oO00o0o0;->OooOo:Lcom/ninja/engine/dx;

    .line 24
    .line 25
    new-instance v2, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 26
    .line 27
    invoke-direct {v2, v0, v1}, Lcom/ninja/engine/oO00o0o0$OooO0OO;-><init>(Ljava/lang/Object;[Lcom/ninja/engine/oO00o0o0$OooO0Oo;)V

    .line 28
    .line 29
    .line 30
    sput-object v2, Lcom/ninja/engine/oO00o0o0;->OooOoO0:Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 31
    .line 32
    const-string v0, "_state"

    .line 33
    .line 34
    const-class v1, Lcom/ninja/engine/oO00o0o0;

    .line 35
    .line 36
    const-class v2, Ljava/lang/Object;

    .line 37
    .line 38
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sput-object v0, Lcom/ninja/engine/oO00o0o0;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 43
    .line 44
    const-string v0, "_updating"

    .line 45
    .line 46
    invoke-static {v1, v0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Lcom/ninja/engine/oO00o0o0;->OooOo0:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 51
    .line 52
    const-string v0, "onCloseHandler"

    .line 53
    .line 54
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sput-object v0, Lcom/ninja/engine/oO00o0o0;->OooOo0O:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 59
    .line 60
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lcom/ninja/engine/oO00o0o0;->OooOoO0:Lcom/ninja/engine/oO00o0o0$OooO0OO;

    iput-object v0, p0, Lcom/ninja/engine/oO00o0o0;->_state:Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/oO00o0o0;->_updating:I

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/oO00o0o0;->onCloseHandler:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/oO00o0o0;-><init>()V

    sget-object v0, Lcom/ninja/engine/oO00o0o0;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    new-instance v1, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, Lcom/ninja/engine/oO00o0o0$OooO0OO;-><init>(Ljava/lang/Object;[Lcom/ninja/engine/oO00o0o0$OooO0Oo;)V

    invoke-virtual {v0, p0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->lazySet(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method

.method public static final synthetic OooO00o(Lcom/ninja/engine/oO00o0o0;Lcom/ninja/engine/oO00o0o0$OooO0Oo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00o0o0;->OooO0oO(Lcom/ninja/engine/oO00o0o0$OooO0Oo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic OooO0O0(Lcom/ninja/engine/oO00o0o0;Lcom/ninja/engine/Mp;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/oO00o0o0;->OooOOO(Lcom/ninja/engine/Mp;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooOO0()V
    .locals 0

    .line 1
    return-void
.end method

.method private final OooOO0o(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00o0o0;->onCloseHandler:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/ninja/engine/OooOo0;->OooO0oo:Lcom/ninja/engine/dx;

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    sget-object v2, Lcom/ninja/engine/oO00o0o0;->OooOo0O:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 10
    .line 11
    invoke-static {v2, p0, v0, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-static {v0, v1}, Lcom/ninja/engine/YB;->OooOOo0(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/ninja/engine/oo0OO00;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method private final OooOOO(Lcom/ninja/engine/Mp;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Mp<",
            "-TR;>;TE;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/Wp<",
            "-TE;>;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/ninja/engine/Mp;->OooOooo()Z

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
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oO00o0o0;->OooOOO0(Ljava/lang/Object;)Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    if-eqz p2, :cond_1

    .line 13
    .line 14
    invoke-virtual {p2}, Lcom/ninja/engine/oO00o0o0$OooO00o;->OooO00o()Ljava/lang/Throwable;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-interface {p1, p2}, Lcom/ninja/engine/Mp;->OooooO0(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    invoke-interface {p1}, Lcom/ninja/engine/Mp;->Oooo()Lcom/ninja/engine/oOo00OOO;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p3, p0, p1}, Lcom/ninja/engine/dE;->OooO0Oo(Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final OooO()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00o0o0;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 4
    .line 5
    if-nez v1, :cond_2

    .line 6
    .line 7
    instance-of v1, v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    check-cast v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;->OooO00o:Ljava/lang/Object;

    .line 14
    .line 15
    sget-object v1, Lcom/ninja/engine/oO00o0o0;->OooOo:Lcom/ninja/engine/dx;

    .line 16
    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v1, "No value"

    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0

    .line 28
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    new-instance v2, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v3, "Invalid state "

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v1

    .line 55
    :cond_2
    check-cast v0, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/ninja/engine/oO00o0o0$OooO00o;->OooO0O0()Ljava/lang/Throwable;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    throw v0
.end method

.method public synthetic OooO0OO(Ljava/lang/Throwable;)Z
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo0:Lcom/ninja/engine/oOO0OO0;
        message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00o0o0;->Oooo00o(Ljava/lang/Throwable;)Z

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00o0o0;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooO0o(Ljava/lang/Object;)Z
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Deprecated in the favour of \'trySend\' method"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "trySend(element).isSuccess"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/o0Oo0OOO$OooO00o;->OooO0OO(Lcom/ninja/engine/o0Oo0OOO;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final OooO0o0([Lcom/ninja/engine/oO00o0o0$OooO0Oo;Lcom/ninja/engine/oO00o0o0$OooO0Oo;)[Lcom/ninja/engine/oO00o0o0$OooO0Oo;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/ninja/engine/oO00o0o0$OooO0Oo<",
            "TE;>;",
            "Lcom/ninja/engine/oO00o0o0$OooO0Oo<",
            "TE;>;)[",
            "Lcom/ninja/engine/oO00o0o0$OooO0Oo<",
            "TE;>;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    new-array p1, p1, [Lcom/ninja/engine/oO00o0o0$OooO0Oo;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aput-object p2, p1, v0

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-static {p1, p2}, Lcom/ninja/engine/o0OoOoOo;->o00OO([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, [Lcom/ninja/engine/oO00o0o0$OooO0Oo;

    .line 15
    .line 16
    return-object p1
.end method

.method public final OooO0oO(Lcom/ninja/engine/oO00o0o0$OooO0Oo;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO00o0o0$OooO0Oo<",
            "TE;>;)V"
        }
    .end annotation

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oO00o0o0;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    return-void

    .line 8
    :cond_1
    instance-of v1, v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 9
    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    new-instance v1, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 13
    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 16
    .line 17
    iget-object v3, v2, Lcom/ninja/engine/oO00o0o0$OooO0OO;->OooO00o:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v2, v2, Lcom/ninja/engine/oO00o0o0$OooO0OO;->OooO0O0:[Lcom/ninja/engine/oO00o0o0$OooO0Oo;

    .line 20
    .line 21
    invoke-static {v2}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v2, p1}, Lcom/ninja/engine/oO00o0o0;->OooOOOo([Lcom/ninja/engine/oO00o0o0$OooO0Oo;Lcom/ninja/engine/oO00o0o0$OooO0Oo;)[Lcom/ninja/engine/oO00o0o0$OooO0Oo;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-direct {v1, v3, v2}, Lcom/ninja/engine/oO00o0o0$OooO0OO;-><init>(Ljava/lang/Object;[Lcom/ninja/engine/oO00o0o0$OooO0Oo;)V

    .line 29
    .line 30
    .line 31
    sget-object v2, Lcom/ninja/engine/oO00o0o0;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 32
    .line 33
    invoke-static {v2, p0, v0, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    new-instance v1, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v2, "Invalid state "

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p1
.end method

.method public final OooOO0O()Ljava/lang/Object;
    .locals 4
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00o0o0;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    instance-of v1, v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    sget-object v1, Lcom/ninja/engine/oO00o0o0;->OooOo:Lcom/ninja/engine/dx;

    .line 14
    .line 15
    check-cast v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;->OooO00o:Ljava/lang/Object;

    .line 18
    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move-object v2, v0

    .line 23
    :goto_0
    return-object v2

    .line 24
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    new-instance v2, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v3, "Invalid state "

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v1
.end method

.method public final OooOOO0(Ljava/lang/Object;)Lcom/ninja/engine/oO00o0o0$OooO00o;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Lcom/ninja/engine/oO00o0o0$OooO00o;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO00o0o0;->OooOo0:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {v0, p0, v2, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/oO00o0o0;->_state:Ljava/lang/Object;

    .line 14
    .line 15
    instance-of v3, v0, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 16
    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    check-cast v0, Lcom/ninja/engine/oO00o0o0$OooO00o;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    iput v2, p0, Lcom/ninja/engine/oO00o0o0;->_updating:I

    .line 22
    .line 23
    return-object v0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :try_start_1
    instance-of v3, v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 27
    .line 28
    if-eqz v3, :cond_3

    .line 29
    .line 30
    new-instance v3, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 31
    .line 32
    move-object v4, v0

    .line 33
    check-cast v4, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 34
    .line 35
    iget-object v4, v4, Lcom/ninja/engine/oO00o0o0$OooO0OO;->OooO0O0:[Lcom/ninja/engine/oO00o0o0$OooO0Oo;

    .line 36
    .line 37
    invoke-direct {v3, p1, v4}, Lcom/ninja/engine/oO00o0o0$OooO0OO;-><init>(Ljava/lang/Object;[Lcom/ninja/engine/oO00o0o0$OooO0Oo;)V

    .line 38
    .line 39
    .line 40
    sget-object v4, Lcom/ninja/engine/oO00o0o0;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 41
    .line 42
    invoke-static {v4, p0, v0, v3}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_0

    .line 47
    .line 48
    check-cast v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 49
    .line 50
    iget-object v0, v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;->OooO0O0:[Lcom/ninja/engine/oO00o0o0$OooO0Oo;

    .line 51
    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    array-length v3, v0

    .line 55
    const/4 v4, 0x0

    .line 56
    :goto_0
    if-ge v4, v3, :cond_2

    .line 57
    .line 58
    aget-object v5, v0, v4

    .line 59
    .line 60
    invoke-virtual {v5, p1}, Lcom/ninja/engine/oO00o0o0$OooO0Oo;->Oooo0O0(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    .line 62
    .line 63
    add-int/lit8 v4, v4, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iput v2, p0, Lcom/ninja/engine/oO00o0o0;->_updating:I

    .line 67
    .line 68
    return-object v1

    .line 69
    :cond_3
    :try_start_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    new-instance v1, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    .line 75
    .line 76
    const-string v3, "Invalid state "

    .line 77
    .line 78
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 96
    :goto_1
    iput v2, p0, Lcom/ninja/engine/oO00o0o0;->_updating:I

    .line 97
    .line 98
    throw p1
.end method

.method public OooOOOO(Lcom/ninja/engine/oo0OO00;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO00o0o0;->OooOo0O:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p0, v1, p1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/oO00o0o0;->onCloseHandler:Ljava/lang/Object;

    .line 11
    .line 12
    sget-object v0, Lcom/ninja/engine/OooOo0;->OooO0oo:Lcom/ninja/engine/dx;

    .line 13
    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "Another handler was already registered and successfully invoked"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v2, "Another handler was already registered: "

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v0

    .line 47
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/oO00o0o0;->_state:Ljava/lang/Object;

    .line 48
    .line 49
    instance-of v2, v1, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 50
    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    sget-object v2, Lcom/ninja/engine/OooOo0;->OooO0oo:Lcom/ninja/engine/dx;

    .line 54
    .line 55
    invoke-static {v0, p0, p1, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    check-cast v1, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 62
    .line 63
    iget-object v0, v1, Lcom/ninja/engine/oO00o0o0$OooO00o;->OooO00o:Ljava/lang/Throwable;

    .line 64
    .line 65
    invoke-interface {p1, v0}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    :cond_2
    return-void
.end method

.method public final OooOOOo([Lcom/ninja/engine/oO00o0o0$OooO0Oo;Lcom/ninja/engine/oO00o0o0$OooO0Oo;)[Lcom/ninja/engine/oO00o0o0$OooO0Oo;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/ninja/engine/oO00o0o0$OooO0Oo<",
            "TE;>;",
            "Lcom/ninja/engine/oO00o0o0$OooO0Oo<",
            "TE;>;)[",
            "Lcom/ninja/engine/oO00o0o0$OooO0Oo<",
            "TE;>;"
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    invoke-static {p1, p2}, Lcom/ninja/engine/o0OoOoOo;->oO000OOo([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 3
    .line 4
    .line 5
    move-result p2

    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    sub-int/2addr v0, v1

    .line 12
    new-array v0, v0, [Lcom/ninja/engine/oO00o0o0$OooO0Oo;

    .line 13
    .line 14
    const/4 v6, 0x6

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    move-object v1, p1

    .line 19
    move-object v2, v0

    .line 20
    move v5, p2

    .line 21
    invoke-static/range {v1 .. v7}, Lcom/ninja/engine/o0OoOoOo;->o00000Oo([Ljava/lang/Object;[Ljava/lang/Object;IIIILjava/lang/Object;)[Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    add-int/lit8 v4, p2, 0x1

    .line 25
    .line 26
    const/16 v6, 0x8

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    move v3, p2

    .line 30
    invoke-static/range {v1 .. v7}, Lcom/ninja/engine/o0OoOoOo;->o00000Oo([Ljava/lang/Object;[Ljava/lang/Object;IIIILjava/lang/Object;)[Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public Oooo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00o0o0;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v0, v0, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 4
    .line 5
    return v0
.end method

.method public Oooo00O()Lcom/ninja/engine/Lp;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Lp<",
            "TE;",
            "Lcom/ninja/engine/Wp<",
            "TE;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oO00o0o0$OooO0o0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oO00o0o0$OooO0o0;-><init>(Lcom/ninja/engine/oO00o0o0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public Oooo00o(Ljava/lang/Throwable;)Z
    .locals 4
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oO00o0o0;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    return v2

    .line 9
    :cond_1
    instance-of v1, v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 10
    .line 11
    if-eqz v1, :cond_4

    .line 12
    .line 13
    if-nez p1, :cond_2

    .line 14
    .line 15
    sget-object v1, Lcom/ninja/engine/oO00o0o0;->OooOo0o:Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_2
    new-instance v1, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 19
    .line 20
    invoke-direct {v1, p1}, Lcom/ninja/engine/oO00o0o0$OooO00o;-><init>(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    sget-object v3, Lcom/ninja/engine/oO00o0o0;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 24
    .line 25
    invoke-static {v3, p0, v0, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    check-cast v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 32
    .line 33
    iget-object v0, v0, Lcom/ninja/engine/oO00o0o0$OooO0OO;->OooO0O0:[Lcom/ninja/engine/oO00o0o0$OooO0Oo;

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    array-length v1, v0

    .line 38
    :goto_1
    if-ge v2, v1, :cond_3

    .line 39
    .line 40
    aget-object v3, v0, v2

    .line 41
    .line 42
    invoke-virtual {v3, p1}, Lcom/ninja/engine/Oooo0oO;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 43
    .line 44
    .line 45
    add-int/lit8 v2, v2, 0x1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    invoke-direct {p0, p1}, Lcom/ninja/engine/oO00o0o0;->OooOO0o(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x1

    .line 52
    return p1

    .line 53
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    new-instance v1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v2, "Invalid state "

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p1
.end method

.method public Oooo0o0()Lcom/ninja/engine/Vk;
    .locals 5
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
    new-instance v0, Lcom/ninja/engine/oO00o0o0$OooO0Oo;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oO00o0o0$OooO0Oo;-><init>(Lcom/ninja/engine/oO00o0o0;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/oO00o0o0;->_state:Ljava/lang/Object;

    .line 7
    .line 8
    instance-of v2, v1, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 9
    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    check-cast v1, Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 13
    .line 14
    iget-object v1, v1, Lcom/ninja/engine/oO00o0o0$OooO00o;->OooO00o:Ljava/lang/Throwable;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Oooo0oO;->Oooo00o(Ljava/lang/Throwable;)Z

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    instance-of v2, v1, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 21
    .line 22
    if-eqz v2, :cond_3

    .line 23
    .line 24
    move-object v2, v1

    .line 25
    check-cast v2, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 26
    .line 27
    iget-object v3, v2, Lcom/ninja/engine/oO00o0o0$OooO0OO;->OooO00o:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v4, Lcom/ninja/engine/oO00o0o0;->OooOo:Lcom/ninja/engine/dx;

    .line 30
    .line 31
    if-eq v3, v4, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0, v3}, Lcom/ninja/engine/oO00o0o0$OooO0Oo;->Oooo0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    :cond_2
    new-instance v3, Lcom/ninja/engine/oO00o0o0$OooO0OO;

    .line 37
    .line 38
    iget-object v4, v2, Lcom/ninja/engine/oO00o0o0$OooO0OO;->OooO00o:Ljava/lang/Object;

    .line 39
    .line 40
    iget-object v2, v2, Lcom/ninja/engine/oO00o0o0$OooO0OO;->OooO0O0:[Lcom/ninja/engine/oO00o0o0$OooO0Oo;

    .line 41
    .line 42
    invoke-virtual {p0, v2, v0}, Lcom/ninja/engine/oO00o0o0;->OooO0o0([Lcom/ninja/engine/oO00o0o0$OooO0Oo;Lcom/ninja/engine/oO00o0o0$OooO0Oo;)[Lcom/ninja/engine/oO00o0o0$OooO0Oo;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-direct {v3, v4, v2}, Lcom/ninja/engine/oO00o0o0$OooO0OO;-><init>(Ljava/lang/Object;[Lcom/ninja/engine/oO00o0o0$OooO0Oo;)V

    .line 47
    .line 48
    .line 49
    sget-object v2, Lcom/ninja/engine/oO00o0o0;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 50
    .line 51
    invoke-static {v2, p0, v1, v3}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_0

    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    new-instance v2, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v3, "Invalid state "

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v0
.end method

.method public Oooo0oo(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00o0o0;->OooOOO0(Ljava/lang/Object;)Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/ninja/engine/o0oOo0;->OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/oO00o0o0$OooO00o;->OooO00o()Ljava/lang/Throwable;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0oOo0$OooO0O0;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, Lcom/ninja/engine/o0oOo0;->OooO0O0:Lcom/ninja/engine/o0oOo0$OooO0O0;

    .line 19
    .line 20
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0oOo0$OooO0O0;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public OoooOOo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00o0o0;->OooOOO0(Ljava/lang/Object;)Lcom/ninja/engine/oO00o0o0$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    return-object p1

    .line 15
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/oO00o0o0$OooO00o;->OooO00o()Ljava/lang/Throwable;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    throw p1
.end method
