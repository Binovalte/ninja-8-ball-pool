.class public final Lcom/ninja/engine/o0O0O0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0O0O0Oo$OooO0O0;,
        Lcom/ninja/engine/o0O0O0Oo$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,127:1\n314#2,9:128\n323#2,2:141\n13#3:137\n19#3:140\n13536#4,2:138\n*S KotlinDebug\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll\n*L\n71#1:128,9\n71#1:141,2\n78#1:137\n90#1:140\n83#1:138,2\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooO0O0:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field public final OooO00o:[Lcom/ninja/engine/oOO0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/ninja/engine/oOO0<",
            "TT;>;"
        }
    .end annotation
.end field

.field volatile synthetic notCompletedCount:I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/ninja/engine/o0O0O0Oo;

    .line 2
    .line 3
    const-string v1, "notCompletedCount"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/o0O0O0Oo;->OooO0O0:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>([Lcom/ninja/engine/oOO0;)V
    .locals 0
    .param p1    # [Lcom/ninja/engine/oOO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/ninja/engine/oOO0<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o0O0O0Oo;->OooO00o:[Lcom/ninja/engine/oOO0;

    .line 5
    .line 6
    array-length p1, p1

    .line 7
    iput p1, p0, Lcom/ninja/engine/o0O0O0Oo;->notCompletedCount:I

    .line 8
    .line 9
    return-void
.end method

.method public static final synthetic OooO00o(Lcom/ninja/engine/o0O0O0Oo;)[Lcom/ninja/engine/oOO0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o0O0O0Oo;->OooO00o:[Lcom/ninja/engine/oOO0;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final OooO0O0(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 7
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/util/List<",
            "+TT;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0o00o0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/ooooOo;->OooO0o0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/o0o00o0;-><init>(Lcom/ninja/engine/oOo00OOO;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00o0;->OoooO()V

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Lcom/ninja/engine/o0O0O0Oo;->OooO00o(Lcom/ninja/engine/o0O0O0Oo;)[Lcom/ninja/engine/oOO0;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    array-length v1, v1

    .line 19
    new-array v2, v1, [Lcom/ninja/engine/o0O0O0Oo$OooO00o;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    :goto_0
    if-ge v4, v1, :cond_0

    .line 24
    .line 25
    invoke-static {p0}, Lcom/ninja/engine/o0O0O0Oo;->OooO00o(Lcom/ninja/engine/o0O0O0Oo;)[Lcom/ninja/engine/oOO0;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    aget-object v5, v5, v4

    .line 30
    .line 31
    invoke-interface {v5}, Lcom/ninja/engine/oooO;->start()Z

    .line 32
    .line 33
    .line 34
    new-instance v6, Lcom/ninja/engine/o0O0O0Oo$OooO00o;

    .line 35
    .line 36
    invoke-direct {v6, p0, v0}, Lcom/ninja/engine/o0O0O0Oo$OooO00o;-><init>(Lcom/ninja/engine/o0O0O0Oo;Lcom/ninja/engine/o0o00o00;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v5, v6}, Lcom/ninja/engine/oooO;->OoooOo0(Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/oOOO0OO0;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v6, v5}, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->o0000Oo(Lcom/ninja/engine/oOOO0OO0;)V

    .line 44
    .line 45
    .line 46
    sget-object v5, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 47
    .line 48
    aput-object v6, v2, v4

    .line 49
    .line 50
    add-int/lit8 v4, v4, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    new-instance v4, Lcom/ninja/engine/o0O0O0Oo$OooO0O0;

    .line 54
    .line 55
    invoke-direct {v4, p0, v2}, Lcom/ninja/engine/o0O0O0Oo$OooO0O0;-><init>(Lcom/ninja/engine/o0O0O0Oo;[Lcom/ninja/engine/o0O0O0Oo$OooO00o;)V

    .line 56
    .line 57
    .line 58
    :goto_1
    if-ge v3, v1, :cond_1

    .line 59
    .line 60
    aget-object v5, v2, v3

    .line 61
    .line 62
    invoke-virtual {v5, v4}, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->o0000Oo0(Lcom/ninja/engine/o0O0O0Oo$OooO0O0;)V

    .line 63
    .line 64
    .line 65
    add-int/lit8 v3, v3, 0x1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    invoke-interface {v0}, Lcom/ninja/engine/o0o00o00;->OooOOO0()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_2

    .line 73
    .line 74
    invoke-virtual {v4}, Lcom/ninja/engine/o0O0O0Oo$OooO0O0;->OooO0Oo()V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_2
    invoke-interface {v0, v4}, Lcom/ninja/engine/o0o00o00;->OooOOO(Lcom/ninja/engine/oo0OO00;)V

    .line 79
    .line 80
    .line 81
    :goto_2
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00o0;->OooOoO()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    if-ne v0, v1, :cond_3

    .line 90
    .line 91
    invoke-static {p1}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    return-object v0
.end method
