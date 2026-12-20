.class public final Lcom/ninja/engine/oOO;
.super Lcom/ninja/engine/oOOOoO;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0o0O;
.implements Lcom/ninja/engine/oOo00OOO;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/oOOOoO<",
        "TT;>;",
        "Lcom/ninja/engine/oO0o0O;",
        "Lcom/ninja/engine/oOo00OOO<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDispatchedContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 2 AtomicFU.common.kt\nkotlinx/atomicfu/AtomicFU_commonKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n+ 5 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 6 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,317:1\n243#1,8:389\n255#1:397\n256#1,2:408\n258#1:413\n155#2,2:318\n155#2,2:320\n155#2,2:322\n155#2,2:324\n1#3:326\n1#3:332\n1#3:373\n297#4,5:327\n302#4,12:333\n314#4:367\n297#4,5:368\n302#4,12:374\n314#4:428\n199#5,3:345\n202#5,14:353\n199#5,3:386\n202#5,14:414\n95#6,5:348\n107#6,10:398\n118#6,2:410\n117#6:412\n107#6,13:429\n*S KotlinDebug\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n*L\n225#1:389,8\n226#1:397\n226#1:408,2\n226#1:413\n79#1:318,2\n105#1:320,2\n149#1:322,2\n169#1:324,2\n203#1:332\n224#1:373\n203#1:327,5\n203#1:333,12\n203#1:367\n224#1:368,5\n224#1:374,12\n224#1:428\n203#1:345,3\n203#1:353,14\n224#1:386,3\n224#1:414,14\n204#1:348,5\n226#1:398,10\n226#1:410,2\n226#1:412\n255#1:429,13\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field public OooOo:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public final OooOo0O:Lcom/ninja/engine/oO0Ooo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public final OooOo0o:Lcom/ninja/engine/oOo00OOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo00OOO<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooOoO0:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field private volatile synthetic _reusableCancellableContinuation:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-string v1, "_reusableCancellableContinuation"

    .line 4
    .line 5
    const-class v2, Lcom/ninja/engine/oOO;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/ninja/engine/oOO;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO0Ooo;Lcom/ninja/engine/oOo00OOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0Ooo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0Ooo;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/oOOOoO;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lcom/ninja/engine/oOO;->OooOo0O:Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    iput-object p2, p0, Lcom/ninja/engine/oOO;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

    .line 8
    .line 9
    invoke-static {}, Lcom/ninja/engine/oOOO000;->OooO00o()Lcom/ninja/engine/dx;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/ninja/engine/oOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Lcom/ninja/engine/Xy;->OooO0O0(Lcom/ninja/engine/oO0OoO;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/ninja/engine/oOO;->OooOoO0:Ljava/lang/Object;

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput-object p1, p0, Lcom/ninja/engine/oOO;->_reusableCancellableContinuation:Ljava/lang/Object;

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic OooOOo()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/oO0OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0O0(Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/ooOOoOOo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/ooOOoOOo;

    .line 6
    .line 7
    iget-object p1, p1, Lcom/ninja/engine/ooOOoOOo;->OooO0O0:Lcom/ninja/engine/oo0OO00;

    .line 8
    .line 9
    invoke-interface {p1, p2}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public OooO0Oo()Lcom/ninja/engine/oOo00OOO;
    .locals 0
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
    return-object p0
.end method

.method public OooOO0()Ljava/lang/Object;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/oOOO000;->OooO00o()Lcom/ninja/engine/dx;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iput-object v1, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    .line 8
    .line 9
    return-object v0
.end method

.method public final OooOO0O()V
    .locals 2

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOO;->_reusableCancellableContinuation:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oOOO000;->OooO0O0:Lcom/ninja/engine/dx;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    return-void
.end method

.method public final OooOO0o()Lcom/ninja/engine/o0o00o0;
    .locals 4
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0o00o0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/oOO;->_reusableCancellableContinuation:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lcom/ninja/engine/oOOO000;->OooO0O0:Lcom/ninja/engine/dx;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/ninja/engine/oOO;->_reusableCancellableContinuation:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_1
    instance-of v1, v0, Lcom/ninja/engine/o0o00o0;

    .line 12
    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    sget-object v1, Lcom/ninja/engine/oOO;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 16
    .line 17
    sget-object v2, Lcom/ninja/engine/oOOO000;->OooO0O0:Lcom/ninja/engine/dx;

    .line 18
    .line 19
    invoke-static {v1, p0, v0, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    check-cast v0, Lcom/ninja/engine/o0o00o0;

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_2
    sget-object v1, Lcom/ninja/engine/oOOO000;->OooO0O0:Lcom/ninja/engine/dx;

    .line 29
    .line 30
    if-eq v0, v1, :cond_0

    .line 31
    .line 32
    instance-of v1, v0, Ljava/lang/Throwable;

    .line 33
    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    new-instance v2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v3, "Inconsistent state "

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v1
.end method

.method public final OooOOOO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "TT;)V"
        }
    .end annotation

    .line 1
    iput-object p2, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    iput p2, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 5
    .line 6
    iget-object p2, p0, Lcom/ninja/engine/oOO;->OooOo0O:Lcom/ninja/engine/oO0Ooo;

    .line 7
    .line 8
    invoke-virtual {p2, p1, p0}, Lcom/ninja/engine/oO0Ooo;->o0000Oo0(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final OooOOo0()Lcom/ninja/engine/o0o00o0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0o00o0<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO;->_reusableCancellableContinuation:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/o0o00o0;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/ninja/engine/o0o00o0;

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

.method public final OooOOoo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO;->_reusableCancellableContinuation:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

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

.method public final OooOo(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)V
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/oO00OOoo;->OooO0OO(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, Lcom/ninja/engine/oOO;->OooOo0O:Lcom/ninja/engine/oO0Ooo;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/oOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO0Ooo;->o0000Oo(Lcom/ninja/engine/oO0OoO;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iput-object p2, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    .line 19
    .line 20
    iput v1, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 21
    .line 22
    iget-object p1, p0, Lcom/ninja/engine/oOO;->OooOo0O:Lcom/ninja/engine/oO0Ooo;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/ninja/engine/oOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p1, p2, p0}, Lcom/ninja/engine/oO0Ooo;->o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_4

    .line 32
    .line 33
    :cond_0
    sget-object v0, Lcom/ninja/engine/Zy;->OooO00o:Lcom/ninja/engine/Zy;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/ninja/engine/Zy;->OooO0O0()Lcom/ninja/engine/oOoO;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/ninja/engine/oOoO;->o000()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    iput-object p2, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    .line 46
    .line 47
    iput v1, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 48
    .line 49
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOoO;->o0000oO0(Lcom/ninja/engine/oOOOoO;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_4

    .line 53
    .line 54
    :cond_1
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOoO;->o0000oOo(Z)V

    .line 55
    .line 56
    .line 57
    const/4 v2, 0x0

    .line 58
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    sget-object v4, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    .line 63
    .line 64
    invoke-interface {v3, v4}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Lcom/ninja/engine/oooO;

    .line 69
    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    invoke-interface {v3}, Lcom/ninja/engine/oooO;->OooO0o0()Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-nez v4, :cond_2

    .line 77
    .line 78
    invoke-interface {v3}, Lcom/ninja/engine/oooO;->OoooO0O()Ljava/util/concurrent/CancellationException;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/oOO;->OooO0O0(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    sget-object p2, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 86
    .line 87
    invoke-static {p1}, Lcom/ninja/engine/an;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-static {p1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-interface {p0, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :catchall_0
    move-exception p1

    .line 100
    goto :goto_3

    .line 101
    :cond_2
    iget-object p2, p0, Lcom/ninja/engine/oOO;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

    .line 102
    .line 103
    iget-object v3, p0, Lcom/ninja/engine/oOO;->OooOoO0:Ljava/lang/Object;

    .line 104
    .line 105
    invoke-interface {p2}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-static {v4, v3}, Lcom/ninja/engine/Xy;->OooO0OO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    sget-object v5, Lcom/ninja/engine/Xy;->OooO00o:Lcom/ninja/engine/dx;

    .line 114
    .line 115
    if-eq v3, v5, :cond_3

    .line 116
    .line 117
    invoke-static {p2, v4, v3}, Lcom/ninja/engine/oO0Ooo0;->OooO0oO(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)Lcom/ninja/engine/cE;

    .line 118
    .line 119
    .line 120
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 121
    goto :goto_0

    .line 122
    :cond_3
    move-object p2, v2

    .line 123
    :goto_0
    :try_start_1
    iget-object v5, p0, Lcom/ninja/engine/oOO;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

    .line 124
    .line 125
    invoke-interface {v5, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 129
    .line 130
    :try_start_2
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 131
    .line 132
    .line 133
    if-eqz p2, :cond_4

    .line 134
    .line 135
    invoke-virtual {p2}, Lcom/ninja/engine/cE;->o000Oo()Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-eqz p1, :cond_5

    .line 140
    .line 141
    :cond_4
    invoke-static {v4, v3}, Lcom/ninja/engine/Xy;->OooO00o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_5
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 145
    .line 146
    .line 147
    :cond_6
    :goto_1
    invoke-virtual {v0}, Lcom/ninja/engine/oOoO;->o000O0o()Z

    .line 148
    .line 149
    .line 150
    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 151
    if-nez p1, :cond_6

    .line 152
    .line 153
    :goto_2
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    .line 157
    .line 158
    .line 159
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 160
    .line 161
    .line 162
    goto :goto_4

    .line 163
    :catchall_1
    move-exception p1

    .line 164
    :try_start_3
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 165
    .line 166
    .line 167
    if-eqz p2, :cond_7

    .line 168
    .line 169
    invoke-virtual {p2}, Lcom/ninja/engine/cE;->o000Oo()Z

    .line 170
    .line 171
    .line 172
    move-result p2

    .line 173
    if-eqz p2, :cond_8

    .line 174
    .line 175
    :cond_7
    invoke-static {v4, v3}, Lcom/ninja/engine/Xy;->OooO00o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :cond_8
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 179
    .line 180
    .line 181
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 182
    :goto_3
    :try_start_4
    invoke-virtual {p0, p1, v2}, Lcom/ninja/engine/oOOOoO;->OooO0oo(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 183
    .line 184
    .line 185
    goto :goto_2

    .line 186
    :goto_4
    return-void

    .line 187
    :catchall_2
    move-exception p1

    .line 188
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    .line 192
    .line 193
    .line 194
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 195
    .line 196
    .line 197
    throw p1
.end method

.method public final OooOo0(Ljava/lang/Throwable;)Z
    .locals 4
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOO;->_reusableCancellableContinuation:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oOOO000;->OooO0O0:Lcom/ninja/engine/dx;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    sget-object v0, Lcom/ninja/engine/oOO;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 13
    .line 14
    invoke-static {v0, p0, v1, p1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    return v3

    .line 21
    :cond_1
    instance-of v1, v0, Ljava/lang/Throwable;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    return v3

    .line 26
    :cond_2
    sget-object v1, Lcom/ninja/engine/oOO;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-static {v1, p0, v0, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    return p1
.end method

.method public OooOo00()Lcom/ninja/engine/oO0o0O;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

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
    iget-object v0, p0, Lcom/ninja/engine/oOO;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-static {p1, v1, v2, v1}, Lcom/ninja/engine/oO00OOoo;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v4, p0, Lcom/ninja/engine/oOO;->OooOo0O:Lcom/ninja/engine/oO0Ooo;

    .line 14
    .line 15
    invoke-virtual {v4, v0}, Lcom/ninja/engine/oO0Ooo;->o0000Oo(Lcom/ninja/engine/oO0OoO;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    const/4 v5, 0x0

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    iput-object v3, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    .line 23
    .line 24
    iput v5, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 25
    .line 26
    iget-object p1, p0, Lcom/ninja/engine/oOO;->OooOo0O:Lcom/ninja/engine/oO0Ooo;

    .line 27
    .line 28
    invoke-virtual {p1, v0, p0}, Lcom/ninja/engine/oO0Ooo;->o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_0
    sget-object v0, Lcom/ninja/engine/Zy;->OooO00o:Lcom/ninja/engine/Zy;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/ninja/engine/Zy;->OooO0O0()Lcom/ninja/engine/oOoO;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Lcom/ninja/engine/oOoO;->o000()Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_1

    .line 43
    .line 44
    iput-object v3, p0, Lcom/ninja/engine/oOO;->OooOo:Ljava/lang/Object;

    .line 45
    .line 46
    iput v5, p0, Lcom/ninja/engine/oOOOoO;->OooOo0:I

    .line 47
    .line 48
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOoO;->o0000oO0(Lcom/ninja/engine/oOOOoO;)V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_1
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oOoO;->o0000oOo(Z)V

    .line 53
    .line 54
    .line 55
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    iget-object v4, p0, Lcom/ninja/engine/oOO;->OooOoO0:Ljava/lang/Object;

    .line 60
    .line 61
    invoke-static {v3, v4}, Lcom/ninja/engine/Xy;->OooO0OO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    :try_start_1
    iget-object v5, p0, Lcom/ninja/engine/oOO;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

    .line 66
    .line 67
    invoke-interface {v5, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 71
    .line 72
    :try_start_2
    invoke-static {v3, v4}, Lcom/ninja/engine/Xy;->OooO00o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    invoke-virtual {v0}, Lcom/ninja/engine/oOoO;->o000O0o()Z

    .line 76
    .line 77
    .line 78
    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 79
    if-nez p1, :cond_2

    .line 80
    .line 81
    :goto_0
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :catchall_0
    move-exception p1

    .line 86
    goto :goto_1

    .line 87
    :catchall_1
    move-exception p1

    .line 88
    :try_start_3
    invoke-static {v3, v4}, Lcom/ninja/engine/Xy;->OooO00o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 92
    :goto_1
    :try_start_4
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/oOOOoO;->OooO0oo(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :goto_2
    return-void

    .line 97
    :catchall_2
    move-exception p1

    .line 98
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oOoO;->o0000o0O(Z)V

    .line 99
    .line 100
    .line 101
    throw p1
.end method

.method public final OooOo0o()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOO;->OooOO0O()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/oOO;->OooOOo0()Lcom/ninja/engine/o0o00o0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00o0;->OooOo0()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final OooOoO(Ljava/lang/Object;)V
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oOO;->OooOoO0:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {v2, v1}, Lcom/ninja/engine/Xy;->OooO0OO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v3, Lcom/ninja/engine/Xy;->OooO00o:Lcom/ninja/engine/dx;

    .line 14
    .line 15
    if-eq v1, v3, :cond_0

    .line 16
    .line 17
    invoke-static {v0, v2, v1}, Lcom/ninja/engine/oO0Ooo0;->OooO0oO(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)Lcom/ninja/engine/cE;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    const/4 v3, 0x1

    .line 24
    :try_start_0
    iget-object v4, p0, Lcom/ninja/engine/oOO;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

    .line 25
    .line 26
    invoke-interface {v4, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    invoke-static {v3}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 32
    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/ninja/engine/cE;->o000Oo()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    :cond_1
    invoke-static {v2, v1}, Lcom/ninja/engine/Xy;->OooO00o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    invoke-static {v3}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    invoke-static {v3}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 51
    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/ninja/engine/cE;->o000Oo()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    :cond_3
    invoke-static {v2, v1}, Lcom/ninja/engine/Xy;->OooO00o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    :cond_4
    invoke-static {v3}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 65
    .line 66
    .line 67
    throw p1
.end method

.method public final OooOoO0(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOO;->OooO()Lcom/ninja/engine/oO0OoO;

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
    check-cast v0, Lcom/ninja/engine/oooO;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/ninja/engine/oooO;->OooO0o0()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Lcom/ninja/engine/oooO;->OoooO0O()Ljava/util/concurrent/CancellationException;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oOO;->OooO0O0(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/ninja/engine/an;->OooO00o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-interface {p0, p1}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    return p1

    .line 43
    :cond_0
    const/4 p1, 0x0

    .line 44
    return p1
.end method

.method public final OooOoOO(Lcom/ninja/engine/o0o00o00;)Ljava/lang/Throwable;
    .locals 3
    .param p1    # Lcom/ninja/engine/o0o00o00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0o00o00<",
            "*>;)",
            "Ljava/lang/Throwable;"
        }
    .end annotation

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOO;->_reusableCancellableContinuation:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oOOO000;->OooO0O0:Lcom/ninja/engine/dx;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    sget-object v0, Lcom/ninja/engine/oOO;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 9
    .line 10
    invoke-static {v0, p0, v1, p1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    return-object v2

    .line 17
    :cond_1
    instance-of p1, v0, Ljava/lang/Throwable;

    .line 18
    .line 19
    if-eqz p1, :cond_3

    .line 20
    .line 21
    sget-object p1, Lcom/ninja/engine/oOO;->OooOoO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 22
    .line 23
    invoke-static {p1, p0, v0, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    check-cast v0, Ljava/lang/Throwable;

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    const-string v0, "Failed requirement."

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    new-instance v1, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v2, "Inconsistent state "

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p1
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
    const-string v1, "DispatchedContinuation["

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/oOO;->OooOo0O:Lcom/ninja/engine/oO0Ooo;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/ninja/engine/oOO;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

    .line 22
    .line 23
    invoke-static {v1}, Lcom/ninja/engine/oO0oooo0;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const/16 v1, 0x5d

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method
