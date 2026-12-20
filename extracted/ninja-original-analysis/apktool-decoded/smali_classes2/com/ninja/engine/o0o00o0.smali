.class public Lcom/ninja/engine/o0o00o0;
.super Lcom/ninja/engine/oOOOoO;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0o00o00;
.implements Lcom/ninja/engine/oO0o0O;


# annotations
.annotation build Lcom/ninja/engine/ui;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/oOOOoO<",
        "TT;>;",
        "Lcom/ninja/engine/o0o00o00<",
        "TT;>;",
        "Lcom/ninja/engine/oO0o0O;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCancellableContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AtomicFU.common.kt\nkotlinx/atomicfu/AtomicFU_commonKt\n+ 4 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,593:1\n196#1,2:599\n198#1,8:602\n196#1,10:610\n1#2:594\n155#3,2:595\n155#3,2:597\n351#3,2:620\n351#3,2:622\n155#3,2:629\n155#3,2:631\n155#3,2:633\n22#4:601\n13#4:628\n57#5,2:624\n57#5,2:626\n57#5,2:635\n*S KotlinDebug\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n*L\n212#1:599,2\n212#1:602,8\n215#1:610,10\n141#1:595,2\n174#1:597,2\n236#1:620,2\n246#1:622,2\n335#1:629,2\n425#1:631,2\n460#1:633,2\n212#1:601\n310#1:628\n289#1:624,2\n299#1:626,2\n536#1:635,2\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public static final synthetic OooOoO0:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field public OooOo:Lcom/ninja/engine/oOOO0OO0;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooOo0O:Lcom/ninja/engine/oOo00OOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo00OOO<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooOo0o:Lcom/ninja/engine/oO0OoO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic _decision:I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic _state:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "_decision"

    .line 2
    .line 3
    const-class v1, Lcom/ninja/engine/o0o00o0;

    .line 4
    .line 5
    invoke-static {v1, v0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/o0o00o0;->OooOoO0:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 10
    .line 11
    const-class v0, Ljava/lang/Object;

    .line 12
    .line 13
    const-string v2, "_state"

    .line 14
    .line 15
    invoke-static {v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/ninja/engine/o0o00o0;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oOo00OOO;I)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2}, Lcom/ninja/engine/oOOOoO;-><init>(I)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o0o00o0;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 5
    .line 6
    invoke-interface {p1}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/ninja/engine/o0o00o0;->OooOo0o:Lcom/ninja/engine/oO0OoO;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput p1, p0, Lcom/ninja/engine/o0o00o0;->_decision:I

    .line 14
    .line 15
    sget-object p1, Lcom/ninja/engine/o0OoO0o;->OooOOoo:Lcom/ninja/engine/o0OoO0o;

    .line 16
    .line 17
    iput-object p1, p0, Lcom/ninja/engine/o0o00o0;->_state:Ljava/lang/Object;

    .line 18
    .line 19
    return-void
.end method

.method private final OooOooO()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOOO00;->OooO0Oo(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 10
    .line 11
    check-cast v0, Lcom/ninja/engine/oOO;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/ninja/engine/oOO;->OooOOoo()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    return v0
.end method

.method public static synthetic Oooo0oo(Lcom/ninja/engine/o0o00o0;Ljava/lang/Object;ILcom/ninja/engine/oo0OO00;ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p5, :cond_1

    .line 2
    .line 3
    and-int/lit8 p4, p4, 0x4

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/o0o00o0;->Oooo0oO(Ljava/lang/Object;ILcom/ninja/engine/oo0OO00;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: resumeImpl"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method private final OoooO00()Z
    .locals 4

    .line 1
    :cond_0
    iget v0, p0, Lcom/ninja/engine/o0o00o0;->_decision:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    if-ne v0, v2, :cond_1

    .line 8
    .line 9
    return v1

    .line 10
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v1, "Already resumed"

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :cond_2
    sget-object v0, Lcom/ninja/engine/o0o00o0;->OooOoO0:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    invoke-virtual {v0, p0, v1, v3}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    return v2
.end method

.method private final OoooOO0()Z
    .locals 3

    .line 1
    :cond_0
    iget v0, p0, Lcom/ninja/engine/o0o00o0;->_decision:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-ne v0, v2, :cond_1

    .line 8
    .line 9
    return v1

    .line 10
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v1, "Already suspended"

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :cond_2
    sget-object v0, Lcom/ninja/engine/o0o00o0;->OooOoO0:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    invoke-virtual {v0, p0, v1, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    return v2
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/oO0OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->OooOo0o:Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0(Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 10
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/o0o00o0;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v0, p1, Lcom/ninja/engine/ia;

    .line 4
    .line 5
    if-nez v0, :cond_4

    .line 6
    .line 7
    instance-of v0, p1, Lcom/ninja/engine/oOo00Oo0;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    instance-of v0, p1, Lcom/ninja/engine/oO00OOO;

    .line 13
    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    move-object v0, p1

    .line 17
    check-cast v0, Lcom/ninja/engine/oO00OOO;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/oO00OOO;->OooO0oo()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    xor-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    const/16 v7, 0xf

    .line 28
    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    move-object v1, v0

    .line 35
    move-object v6, p2

    .line 36
    invoke-static/range {v1 .. v8}, Lcom/ninja/engine/oO00OOO;->OooO0oO(Lcom/ninja/engine/oO00OOO;Ljava/lang/Object;Lcom/ninja/engine/o0o00OOO;Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Ljava/lang/Throwable;ILjava/lang/Object;)Lcom/ninja/engine/oO00OOO;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    sget-object v2, Lcom/ninja/engine/o0o00o0;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 41
    .line 42
    invoke-static {v2, p0, p1, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    invoke-virtual {v0, p0, p2}, Lcom/ninja/engine/oO00OOO;->OooO(Lcom/ninja/engine/o0o00o0;Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p2, "Must be called at most once"

    .line 55
    .line 56
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p1

    .line 64
    :cond_3
    sget-object v8, Lcom/ninja/engine/o0o00o0;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 65
    .line 66
    new-instance v9, Lcom/ninja/engine/oO00OOO;

    .line 67
    .line 68
    const/16 v6, 0xe

    .line 69
    .line 70
    const/4 v7, 0x0

    .line 71
    const/4 v2, 0x0

    .line 72
    const/4 v3, 0x0

    .line 73
    const/4 v4, 0x0

    .line 74
    move-object v0, v9

    .line 75
    move-object v1, p1

    .line 76
    move-object v5, p2

    .line 77
    invoke-direct/range {v0 .. v7}, Lcom/ninja/engine/oO00OOO;-><init>(Ljava/lang/Object;Lcom/ninja/engine/o0o00OOO;Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Ljava/lang/Throwable;ILcom/ninja/engine/oOO000oo;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v8, p0, p1, v9}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_0

    .line 85
    .line 86
    return-void

    .line 87
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 88
    .line 89
    const-string p2, "Not completed"

    .line 90
    .line 91
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw p1
.end method

.method public OooO0OO(Ljava/lang/Throwable;)Z
    .locals 4
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/ia;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_1
    new-instance v1, Lcom/ninja/engine/o0o00oo;

    .line 10
    .line 11
    instance-of v2, v0, Lcom/ninja/engine/o0o00OOO;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1, v2}, Lcom/ninja/engine/o0o00oo;-><init>(Lcom/ninja/engine/oOo00OOO;Ljava/lang/Throwable;Z)V

    .line 14
    .line 15
    .line 16
    sget-object v3, Lcom/ninja/engine/o0o00o0;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 17
    .line 18
    invoke-static {v3, p0, v0, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    check-cast v0, Lcom/ninja/engine/o0o00OOO;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/4 v0, 0x0

    .line 30
    :goto_0
    if-eqz v0, :cond_3

    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/o0o00o0;->OooOO0o(Lcom/ninja/engine/o0o00OOO;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :cond_3
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOo0o()V

    .line 36
    .line 37
    .line 38
    iget p1, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o00o0;->OooOo(I)V

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x1

    .line 44
    return p1
.end method

.method public final OooO0Oo()Lcom/ninja/engine/oOo00OOO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oOo00OOO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o(Ljava/lang/Object;)Ljava/lang/Throwable;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOOOoO;->OooO0o(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return-object p1
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOoOO()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/ninja/engine/ia;

    .line 6
    .line 7
    return v0
.end method

.method public OooO0oO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oO00OOO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/oO00OOO;

    .line 6
    .line 7
    iget-object p1, p1, Lcom/ninja/engine/oO00OOO;->OooO00o:Ljava/lang/Object;

    .line 8
    .line 9
    :cond_0
    return-object p1
.end method

.method public OooOO0()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOoOO()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final OooOO0O(Ljava/lang/Object;)Ljava/lang/Void;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Already resumed, but proposed with update "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0
.end method

.method public final OooOO0o(Lcom/ninja/engine/o0o00OOO;Ljava/lang/Throwable;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/o0o00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    :try_start_0
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0o00OOo;->OooO0OO(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catchall_0
    move-exception p1

    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    new-instance v0, Lcom/ninja/engine/oO0oOOO0;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "Exception in invokeOnCancellation handler for "

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/oO0oOOO0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p2, v0}, Lcom/ninja/engine/oO0o0000;->OooO0O0(Lcom/ninja/engine/oO0OoO;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public OooOOO(Lcom/ninja/engine/oo0OO00;)V
    .locals 11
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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o00o0;->OooOooo(Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/o0o00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object v8

    .line 5
    :cond_0
    :goto_0
    iget-object v9, p0, Lcom/ninja/engine/o0o00o0;->_state:Ljava/lang/Object;

    .line 6
    .line 7
    instance-of v0, v9, Lcom/ninja/engine/o0OoO0o;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    sget-object v0, Lcom/ninja/engine/o0o00o0;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    invoke-static {v0, p0, v9, v8}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    instance-of v0, v9, Lcom/ninja/engine/o0o00OOO;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0, p1, v9}, Lcom/ninja/engine/o0o00o0;->Oooo000(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    instance-of v0, v9, Lcom/ninja/engine/oOo00Oo0;

    .line 29
    .line 30
    if-eqz v0, :cond_7

    .line 31
    .line 32
    move-object v0, v9

    .line 33
    check-cast v0, Lcom/ninja/engine/oOo00Oo0;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00Oo0;->OooO0O0()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_3

    .line 40
    .line 41
    invoke-virtual {p0, p1, v9}, Lcom/ninja/engine/o0o00o0;->Oooo000(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :cond_3
    instance-of v1, v9, Lcom/ninja/engine/o0o00oo;

    .line 45
    .line 46
    if-eqz v1, :cond_6

    .line 47
    .line 48
    instance-of v1, v9, Lcom/ninja/engine/oOo00Oo0;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_4
    move-object v0, v2

    .line 55
    :goto_1
    if-eqz v0, :cond_5

    .line 56
    .line 57
    iget-object v2, v0, Lcom/ninja/engine/oOo00Oo0;->OooO00o:Ljava/lang/Throwable;

    .line 58
    .line 59
    :cond_5
    invoke-virtual {p0, p1, v2}, Lcom/ninja/engine/o0o00o0;->OooOOOO(Lcom/ninja/engine/oo0OO00;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    :cond_6
    return-void

    .line 63
    :cond_7
    instance-of v0, v9, Lcom/ninja/engine/oO00OOO;

    .line 64
    .line 65
    if-eqz v0, :cond_b

    .line 66
    .line 67
    move-object v0, v9

    .line 68
    check-cast v0, Lcom/ninja/engine/oO00OOO;

    .line 69
    .line 70
    iget-object v1, v0, Lcom/ninja/engine/oO00OOO;->OooO0O0:Lcom/ninja/engine/o0o00OOO;

    .line 71
    .line 72
    if-eqz v1, :cond_8

    .line 73
    .line 74
    invoke-virtual {p0, p1, v9}, Lcom/ninja/engine/o0o00o0;->Oooo000(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_8
    instance-of v1, v8, Lcom/ninja/engine/o0OOO00;

    .line 78
    .line 79
    if-eqz v1, :cond_9

    .line 80
    .line 81
    return-void

    .line 82
    :cond_9
    invoke-virtual {v0}, Lcom/ninja/engine/oO00OOO;->OooO0oo()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_a

    .line 87
    .line 88
    iget-object v0, v0, Lcom/ninja/engine/oO00OOO;->OooO0o0:Ljava/lang/Throwable;

    .line 89
    .line 90
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o0o00o0;->OooOOOO(Lcom/ninja/engine/oo0OO00;Ljava/lang/Throwable;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_a
    const/16 v6, 0x1d

    .line 95
    .line 96
    const/4 v7, 0x0

    .line 97
    const/4 v1, 0x0

    .line 98
    const/4 v3, 0x0

    .line 99
    const/4 v4, 0x0

    .line 100
    const/4 v5, 0x0

    .line 101
    move-object v2, v8

    .line 102
    invoke-static/range {v0 .. v7}, Lcom/ninja/engine/oO00OOO;->OooO0oO(Lcom/ninja/engine/oO00OOO;Ljava/lang/Object;Lcom/ninja/engine/o0o00OOO;Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Ljava/lang/Throwable;ILjava/lang/Object;)Lcom/ninja/engine/oO00OOO;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    sget-object v1, Lcom/ninja/engine/o0o00o0;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 107
    .line 108
    invoke-static {v1, p0, v9, v0}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_0

    .line 113
    .line 114
    return-void

    .line 115
    :cond_b
    instance-of v0, v8, Lcom/ninja/engine/o0OOO00;

    .line 116
    .line 117
    if-eqz v0, :cond_c

    .line 118
    .line 119
    return-void

    .line 120
    :cond_c
    new-instance v10, Lcom/ninja/engine/oO00OOO;

    .line 121
    .line 122
    const/16 v6, 0x1c

    .line 123
    .line 124
    const/4 v7, 0x0

    .line 125
    const/4 v3, 0x0

    .line 126
    const/4 v4, 0x0

    .line 127
    const/4 v5, 0x0

    .line 128
    move-object v0, v10

    .line 129
    move-object v1, v9

    .line 130
    move-object v2, v8

    .line 131
    invoke-direct/range {v0 .. v7}, Lcom/ninja/engine/oO00OOO;-><init>(Ljava/lang/Object;Lcom/ninja/engine/o0o00OOO;Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Ljava/lang/Throwable;ILcom/ninja/engine/oOO000oo;)V

    .line 132
    .line 133
    .line 134
    sget-object v0, Lcom/ninja/engine/o0o00o0;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 135
    .line 136
    invoke-static {v0, p0, v9, v10}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_0

    .line 141
    .line 142
    return-void
.end method

.method public OooOOO0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOoOO()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/ninja/engine/ia;

    .line 6
    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    return v0
.end method

.method public final OooOOOO(Lcom/ninja/engine/oo0OO00;Ljava/lang/Throwable;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1, p2}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catchall_0
    move-exception p1

    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    new-instance v0, Lcom/ninja/engine/oO0oOOO0;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "Exception in invokeOnCancellation handler for "

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/oO0oOOO0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p2, v0}, Lcom/ninja/engine/oO0o0000;->OooO0O0(Lcom/ninja/engine/oO0OoO;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public OooOOOo(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/o0o00o0;->OoooO0O(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/dx;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final OooOOo(Lcom/ninja/engine/oo0OO00;Ljava/lang/Throwable;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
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
            ">;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1, p2}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catchall_0
    move-exception p1

    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    new-instance v0, Lcom/ninja/engine/oO0oOOO0;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "Exception in resume onCancellation handler for "

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/oO0oOOO0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p2, v0}, Lcom/ninja/engine/oO0o0000;->OooO0O0(Lcom/ninja/engine/oO0OoO;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public final OooOOo0(Lcom/ninja/engine/oo0OO00o;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00o<",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catchall_0
    move-exception p1

    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/ninja/engine/oO0oOOO0;

    .line 11
    .line 12
    new-instance v2, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v3, "Exception in invokeOnCancellation handler for "

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-direct {v1, v2, p1}, Lcom/ninja/engine/oO0oOOO0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0, v1}, Lcom/ninja/engine/oO0o0000;->OooO0O0(Lcom/ninja/engine/oO0OoO;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public final OooOOoo(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0o00o0;->OooOooO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 10
    .line 11
    check-cast v0, Lcom/ninja/engine/oOO;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOO;->OooOo0(Ljava/lang/Throwable;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public final OooOo(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0o00o0;->OoooO00()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/oOOO00;->OooO00o(Lcom/ninja/engine/oOOOoO;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final OooOo0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->OooOo:Lcom/ninja/engine/oOOO0OO0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0}, Lcom/ninja/engine/oOOO0OO0;->OooO0Oo()V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/ninja/engine/ba;->OooOOoo:Lcom/ninja/engine/ba;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/ninja/engine/o0o00o0;->OooOo:Lcom/ninja/engine/oOOO0OO0;

    .line 12
    .line 13
    return-void
.end method

.method public OooOo00()Lcom/ninja/engine/oO0o0O;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oO0o0O;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/ninja/engine/oO0o0O;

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

.method public OooOo0O(Ljava/lang/Object;)V
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-static {p1, p0}, Lcom/ninja/engine/oO00OOoo;->OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/o0o00o00;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    iget v2, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 6
    .line 7
    const/4 v4, 0x4

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    move-object v0, p0

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/o0o00o0;->Oooo0oo(Lcom/ninja/engine/o0o00o0;Ljava/lang/Object;ILcom/ninja/engine/oo0OO00;ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final OooOo0o()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0o00o0;->OooOooO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOo0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final OooOoO()Ljava/lang/Object;
    .locals 3
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0o00o0;->OooOooO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-direct {p0}, Lcom/ninja/engine/o0o00o0;->OoooOO0()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/o0o00o0;->OooOo:Lcom/ninja/engine/oOOO0OO0;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOoo()Lcom/ninja/engine/oOOO0OO0;

    .line 16
    .line 17
    .line 18
    :cond_0
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->Oooo0O0()V

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    :cond_2
    if-eqz v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->Oooo0O0()V

    .line 31
    .line 32
    .line 33
    :cond_3
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOoOO()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    instance-of v1, v0, Lcom/ninja/engine/oOo00Oo0;

    .line 38
    .line 39
    if-nez v1, :cond_6

    .line 40
    .line 41
    iget v1, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 42
    .line 43
    invoke-static {v1}, Lcom/ninja/engine/oOOO00;->OooO0OO(I)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_5

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    sget-object v2, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    .line 54
    .line 55
    invoke-interface {v1, v2}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Lcom/ninja/engine/oooO;

    .line 60
    .line 61
    if-eqz v1, :cond_5

    .line 62
    .line 63
    invoke-interface {v1}, Lcom/ninja/engine/oooO;->OooO0o0()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_4

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    invoke-interface {v1}, Lcom/ninja/engine/oooO;->OoooO0O()Ljava/util/concurrent/CancellationException;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0o00o0;->OooO0O0(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    throw v1

    .line 78
    :cond_5
    :goto_0
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0o00o0;->OooO0oO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    return-object v0

    .line 83
    :cond_6
    check-cast v0, Lcom/ninja/engine/oOo00Oo0;

    .line 84
    .line 85
    iget-object v0, v0, Lcom/ninja/engine/oOo00Oo0;->OooO00o:Ljava/lang/Throwable;

    .line 86
    .line 87
    throw v0
.end method

.method public OooOoO0(Lcom/ninja/engine/oooO;)Ljava/lang/Throwable;
    .locals 0
    .param p1    # Lcom/ninja/engine/oooO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/ninja/engine/oooO;->OoooO0O()Ljava/util/concurrent/CancellationException;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final OooOoOO()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooOoo()Lcom/ninja/engine/oOOO0OO0;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    move-object v1, v0

    .line 12
    check-cast v1, Lcom/ninja/engine/oooO;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    return-object v0

    .line 18
    :cond_0
    new-instance v4, Lcom/ninja/engine/o0oo00O0;

    .line 19
    .line 20
    invoke-direct {v4, p0}, Lcom/ninja/engine/o0oo00O0;-><init>(Lcom/ninja/engine/o0o00o0;)V

    .line 21
    .line 22
    .line 23
    const/4 v5, 0x2

    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v2, 0x1

    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/oooO$OooO00o;->OooO0o(Lcom/ninja/engine/oooO;ZZLcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Lcom/ninja/engine/oOOO0OO0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/ninja/engine/o0o00o0;->OooOo:Lcom/ninja/engine/oOOO0OO0;

    .line 32
    .line 33
    return-object v0
.end method

.method public final OooOoo0()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOoOO()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/ninja/engine/ia;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const-string v0, "Active"

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    instance-of v0, v0, Lcom/ninja/engine/o0o00oo;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const-string v0, "Cancelled"

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const-string v0, "Completed"

    .line 20
    .line 21
    :goto_0
    return-object v0
.end method

.method public final OooOooo(Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/o0o00OOO;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Lcom/ninja/engine/o0o00OOO;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0o00OOO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/o0o00OOO;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Lcom/ninja/engine/oooO00Oo;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lcom/ninja/engine/oooO00Oo;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 11
    .line 12
    .line 13
    move-object p1, v0

    .line 14
    :goto_0
    return-object p1
.end method

.method public final Oooo(Lcom/ninja/engine/ia;Ljava/lang/Object;ILcom/ninja/engine/oo0OO00;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ia;",
            "Ljava/lang/Object;",
            "I",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oOo00Oo0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    invoke-static {p3}, Lcom/ninja/engine/oOOO00;->OooO0OO(I)Z

    .line 7
    .line 8
    .line 9
    move-result p3

    .line 10
    if-nez p3, :cond_1

    .line 11
    .line 12
    if-nez p5, :cond_1

    .line 13
    .line 14
    goto :goto_2

    .line 15
    :cond_1
    if-nez p4, :cond_3

    .line 16
    .line 17
    instance-of p3, p1, Lcom/ninja/engine/o0o00OOO;

    .line 18
    .line 19
    if-eqz p3, :cond_2

    .line 20
    .line 21
    instance-of p3, p1, Lcom/ninja/engine/o0OOO00;

    .line 22
    .line 23
    if-eqz p3, :cond_3

    .line 24
    .line 25
    :cond_2
    if-eqz p5, :cond_5

    .line 26
    .line 27
    :cond_3
    new-instance p3, Lcom/ninja/engine/oO00OOO;

    .line 28
    .line 29
    instance-of v0, p1, Lcom/ninja/engine/o0o00OOO;

    .line 30
    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    check-cast p1, Lcom/ninja/engine/o0o00OOO;

    .line 34
    .line 35
    :goto_0
    move-object v2, p1

    .line 36
    goto :goto_1

    .line 37
    :cond_4
    const/4 p1, 0x0

    .line 38
    goto :goto_0

    .line 39
    :goto_1
    const/16 v6, 0x10

    .line 40
    .line 41
    const/4 v7, 0x0

    .line 42
    const/4 v5, 0x0

    .line 43
    move-object v0, p3

    .line 44
    move-object v1, p2

    .line 45
    move-object v3, p4

    .line 46
    move-object v4, p5

    .line 47
    invoke-direct/range {v0 .. v7}, Lcom/ninja/engine/oO00OOO;-><init>(Ljava/lang/Object;Lcom/ninja/engine/o0o00OOO;Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Ljava/lang/Throwable;ILcom/ninja/engine/oOO000oo;)V

    .line 48
    .line 49
    .line 50
    move-object p2, p3

    .line 51
    :cond_5
    :goto_2
    return-object p2
.end method

.method public Oooo0(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;
    .locals 0
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/o0o00o0;->OoooO0O(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/dx;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final Oooo000(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "It\'s prohibited to register multiple handlers, tried to register "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p1, ", already has "

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v0
.end method

.method public Oooo00O()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "CancellableContinuation"

    .line 2
    .line 3
    return-object v0
.end method

.method public final Oooo00o(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o00o0;->OooOOoo(Ljava/lang/Throwable;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o00o0;->OooO0OO(Ljava/lang/Throwable;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOo0o()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final Oooo0O0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oOO;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/ninja/engine/oOO;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-eqz v0, :cond_2

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOO;->OooOoOO(Lcom/ninja/engine/o0o00o00;)Ljava/lang/Throwable;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOo0()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0o00o0;->OooO0OO(Ljava/lang/Throwable;)Z

    .line 24
    .line 25
    .line 26
    :cond_2
    :goto_1
    return-void
.end method

.method public Oooo0OO()Ljava/lang/StackTraceElement;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public Oooo0o(Ljava/lang/Throwable;)Ljava/lang/Object;
    .locals 4
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOo00Oo0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {v0, p1, v1, v2, v3}, Lcom/ninja/engine/oOo00Oo0;-><init>(Ljava/lang/Throwable;ZILcom/ninja/engine/oOO000oo;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0, v3, v3}, Lcom/ninja/engine/o0o00o0;->OoooO0O(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/dx;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final Oooo0o0()Z
    .locals 3
    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "resetStateReusable"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oO00OOO;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    check-cast v0, Lcom/ninja/engine/oO00OOO;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/ninja/engine/oO00OOO;->OooO0Oo:Ljava/lang/Object;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOo0()V

    .line 15
    .line 16
    .line 17
    return v2

    .line 18
    :cond_0
    iput v2, p0, Lcom/ninja/engine/o0o00o0;->_decision:I

    .line 19
    .line 20
    sget-object v0, Lcom/ninja/engine/o0OoO0o;->OooOOoo:Lcom/ninja/engine/o0OoO0o;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/ninja/engine/o0o00o0;->_state:Ljava/lang/Object;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    return v0
.end method

.method public final Oooo0oO(Ljava/lang/Object;ILcom/ninja/engine/oo0OO00;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "I",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/ia;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    move-object v3, v0

    .line 8
    check-cast v3, Lcom/ninja/engine/ia;

    .line 9
    .line 10
    const/4 v7, 0x0

    .line 11
    move-object v2, p0

    .line 12
    move-object v4, p1

    .line 13
    move v5, p2

    .line 14
    move-object v6, p3

    .line 15
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/o0o00o0;->Oooo(Lcom/ninja/engine/ia;Ljava/lang/Object;ILcom/ninja/engine/oo0OO00;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, Lcom/ninja/engine/o0o00o0;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 20
    .line 21
    invoke-static {v2, p0, v0, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOo0o()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p2}, Lcom/ninja/engine/o0o00o0;->OooOo(I)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    instance-of p2, v0, Lcom/ninja/engine/o0o00oo;

    .line 35
    .line 36
    if-eqz p2, :cond_3

    .line 37
    .line 38
    check-cast v0, Lcom/ninja/engine/o0o00oo;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00oo;->OooO0OO()Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-eqz p2, :cond_3

    .line 45
    .line 46
    if-eqz p3, :cond_2

    .line 47
    .line 48
    iget-object p1, v0, Lcom/ninja/engine/oOo00Oo0;->OooO00o:Ljava/lang/Throwable;

    .line 49
    .line 50
    invoke-virtual {p0, p3, p1}, Lcom/ninja/engine/o0o00o0;->OooOOo(Lcom/ninja/engine/oo0OO00;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void

    .line 54
    :cond_3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o00o0;->OooOO0O(Ljava/lang/Object;)Ljava/lang/Void;

    .line 55
    .line 56
    .line 57
    new-instance p1, Lcom/ninja/engine/O000000O;

    .line 58
    .line 59
    invoke-direct {p1}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 60
    .line 61
    .line 62
    throw p1
.end method

.method public OoooO()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOoo()Lcom/ninja/engine/oOOO0OO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOOO0()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Lcom/ninja/engine/oOOO0OO0;->OooO0Oo()V

    .line 15
    .line 16
    .line 17
    sget-object v0, Lcom/ninja/engine/ba;->OooOOoo:Lcom/ninja/engine/ba;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/ninja/engine/o0o00o0;->OooOo:Lcom/ninja/engine/oOOO0OO0;

    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public OoooO0(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)V
    .locals 1
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/ninja/engine/o0o00o0;->Oooo0oO(Ljava/lang/Object;ILcom/ninja/engine/oo0OO00;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OoooO0O(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/dx;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Lcom/ninja/engine/dx;"
        }
    .end annotation

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/ia;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    move-object v3, v0

    .line 8
    check-cast v3, Lcom/ninja/engine/ia;

    .line 9
    .line 10
    iget v5, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 11
    .line 12
    move-object v2, p0

    .line 13
    move-object v4, p1

    .line 14
    move-object v6, p3

    .line 15
    move-object v7, p2

    .line 16
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/o0o00o0;->Oooo(Lcom/ninja/engine/ia;Ljava/lang/Object;ILcom/ninja/engine/oo0OO00;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    sget-object v2, Lcom/ninja/engine/o0o00o0;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 21
    .line 22
    invoke-static {v2, p0, v0, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOo0o()V

    .line 29
    .line 30
    .line 31
    sget-object p1, Lcom/ninja/engine/o0o00o0O;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_1
    instance-of p1, v0, Lcom/ninja/engine/oO00OOO;

    .line 35
    .line 36
    const/4 p3, 0x0

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    if-eqz p2, :cond_2

    .line 40
    .line 41
    check-cast v0, Lcom/ninja/engine/oO00OOO;

    .line 42
    .line 43
    iget-object p1, v0, Lcom/ninja/engine/oO00OOO;->OooO0Oo:Ljava/lang/Object;

    .line 44
    .line 45
    if-ne p1, p2, :cond_2

    .line 46
    .line 47
    sget-object p3, Lcom/ninja/engine/o0o00o0O;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 48
    .line 49
    :cond_2
    return-object p3
.end method

.method public Oooooo0(Lcom/ninja/engine/oO0Ooo;Ljava/lang/Object;)V
    .locals 6
    .param p1    # Lcom/ninja/engine/oO0Ooo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0Ooo;",
            "TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oOO;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    check-cast v0, Lcom/ninja/engine/oOO;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v2

    .line 12
    :goto_0
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v2, v0, Lcom/ninja/engine/oOO;->OooOo0O:Lcom/ninja/engine/oO0Ooo;

    .line 15
    .line 16
    :cond_1
    if-ne v2, p1, :cond_2

    .line 17
    .line 18
    const/4 p1, 0x4

    .line 19
    const/4 v2, 0x4

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    iget p1, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 22
    .line 23
    move v2, p1

    .line 24
    :goto_1
    const/4 v4, 0x4

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    move-object v0, p0

    .line 28
    move-object v1, p2

    .line 29
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/o0o00o0;->Oooo0oo(Lcom/ninja/engine/o0o00o0;Ljava/lang/Object;ILcom/ninja/engine/oo0OO00;ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public isCancelled()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOoOO()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/ninja/engine/o0o00oo;

    .line 6
    .line 7
    return v0
.end method

.method public o00O0O(Lcom/ninja/engine/oO0Ooo;Ljava/lang/Throwable;)V
    .locals 9
    .param p1    # Lcom/ninja/engine/oO0Ooo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o00o0;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oOO;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    check-cast v0, Lcom/ninja/engine/oOO;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v2

    .line 12
    :goto_0
    new-instance v4, Lcom/ninja/engine/oOo00Oo0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v3, 0x2

    .line 16
    invoke-direct {v4, p2, v1, v3, v2}, Lcom/ninja/engine/oOo00Oo0;-><init>(Ljava/lang/Throwable;ZILcom/ninja/engine/oOO000oo;)V

    .line 17
    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v2, v0, Lcom/ninja/engine/oOO;->OooOo0O:Lcom/ninja/engine/oO0Ooo;

    .line 22
    .line 23
    :cond_1
    if-ne v2, p1, :cond_2

    .line 24
    .line 25
    const/4 p1, 0x4

    .line 26
    const/4 v5, 0x4

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    iget p1, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 29
    .line 30
    move v5, p1

    .line 31
    :goto_1
    const/4 v7, 0x4

    .line 32
    const/4 v8, 0x0

    .line 33
    const/4 v6, 0x0

    .line 34
    move-object v3, p0

    .line 35
    invoke-static/range {v3 .. v8}, Lcom/ninja/engine/o0o00o0;->Oooo0oo(Lcom/ninja/engine/o0o00o0;Ljava/lang/Object;ILcom/ninja/engine/oo0OO00;ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public o00oO0O(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget p1, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o00o0;->OooOo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public toString()Ljava/lang/String;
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
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->Oooo00O()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 v1, 0x28

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/ninja/engine/o0o00o0;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/ninja/engine/oO0oooo0;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, "){"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/ninja/engine/o0o00o0;->OooOoo0()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v1, "}@"

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-static {p0}, Lcom/ninja/engine/oO0oooo0;->OooO0O0(Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method
