.class public final Lcom/ninja/engine/Sp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Rp;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSemaphore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AtomicFU.common.kt\nkotlinx/atomicfu/AtomicFU_commonKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 6 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n+ 7 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreSegment\n+ 8 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n*L\n1#1,304:1\n1#2:305\n351#3,2:306\n371#3,4:313\n155#3,2:342\n155#3,2:381\n332#4,5:308\n71#5,2:317\n25#5,3:319\n28#5,11:329\n73#5:340\n45#5:341\n46#5,8:344\n71#5,2:356\n25#5,3:358\n28#5,11:368\n73#5:379\n45#5:380\n46#5,8:383\n106#6,7:322\n106#6,7:361\n276#7:352\n276#7:354\n268#7:355\n279#7:391\n268#7:392\n276#7:393\n19#8:353\n*S KotlinDebug\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreImpl\n*L\n155#1:306,2\n183#1:313,4\n198#1:342,2\n222#1:381,2\n170#1:308,5\n198#1:317,2\n198#1:319,3\n198#1:329,11\n198#1:340\n198#1:341\n198#1:344,8\n222#1:356,2\n222#1:358,3\n222#1:368,11\n222#1:379\n222#1:380\n222#1:383,8\n198#1:322,7\n222#1:361,7\n202#1:352\n208#1:354\n213#1:355\n227#1:391\n233#1:392\n236#1:393\n203#1:353\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooO0OO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public static final synthetic OooO0Oo:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

.field public static final synthetic OooO0o:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

.field public static final synthetic OooO0o0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public static final synthetic OooO0oO:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field public final OooO00o:I

.field public final OooO0O0:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field

.field volatile synthetic _availablePermits:I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic deqIdx:J
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic enqIdx:J
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic head:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic tail:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "head"

    .line 2
    .line 3
    const-class v1, Lcom/ninja/engine/Sp;

    .line 4
    .line 5
    const-class v2, Ljava/lang/Object;

    .line 6
    .line 7
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/ninja/engine/Sp;->OooO0OO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    const-string v0, "deqIdx"

    .line 14
    .line 15
    invoke-static {v1, v0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/ninja/engine/Sp;->OooO0Oo:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 20
    .line 21
    const-string v0, "tail"

    .line 22
    .line 23
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/ninja/engine/Sp;->OooO0o0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 28
    .line 29
    const-string v0, "enqIdx"

    .line 30
    .line 31
    invoke-static {v1, v0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/ninja/engine/Sp;->OooO0o:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 36
    .line 37
    const-string v0, "_availablePermits"

    .line 38
    .line 39
    invoke-static {v1, v0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lcom/ninja/engine/Sp;->OooO0oO:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 44
    .line 45
    return-void
.end method

.method public constructor <init>(II)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/ninja/engine/Sp;->OooO00o:I

    .line 5
    .line 6
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    iput-wide v0, p0, Lcom/ninja/engine/Sp;->deqIdx:J

    .line 9
    .line 10
    iput-wide v0, p0, Lcom/ninja/engine/Sp;->enqIdx:J

    .line 11
    .line 12
    if-lez p1, :cond_1

    .line 13
    .line 14
    if-ltz p2, :cond_0

    .line 15
    .line 16
    if-gt p2, p1, :cond_0

    .line 17
    .line 18
    new-instance v2, Lcom/ninja/engine/Up;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x2

    .line 22
    invoke-direct {v2, v0, v1, v3, v4}, Lcom/ninja/engine/Up;-><init>(JLcom/ninja/engine/Up;I)V

    .line 23
    .line 24
    .line 25
    iput-object v2, p0, Lcom/ninja/engine/Sp;->head:Ljava/lang/Object;

    .line 26
    .line 27
    iput-object v2, p0, Lcom/ninja/engine/Sp;->tail:Ljava/lang/Object;

    .line 28
    .line 29
    sub-int/2addr p1, p2

    .line 30
    iput p1, p0, Lcom/ninja/engine/Sp;->_availablePermits:I

    .line 31
    .line 32
    new-instance p1, Lcom/ninja/engine/Sp$OooO00o;

    .line 33
    .line 34
    invoke-direct {p1, p0}, Lcom/ninja/engine/Sp$OooO00o;-><init>(Lcom/ninja/engine/Sp;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/ninja/engine/Sp;->OooO0O0:Lcom/ninja/engine/oo0OO00;

    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v0, "The number of acquired permits should be in 0.."

    .line 46
    .line 47
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p2

    .line 67
    :cond_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v0, "Semaphore should have at least 1 permit, but had "

    .line 73
    .line 74
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 85
    .line 86
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw p2
.end method

.method public static final synthetic OooO0o(Lcom/ninja/engine/Sp;Lcom/ninja/engine/o0o00o00;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sp;->OooO(Lcom/ninja/engine/o0o00o00;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic OooO0o0(Lcom/ninja/engine/Sp;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sp;->OooO0oo(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic OooO0oO(Lcom/ninja/engine/Sp;)Lcom/ninja/engine/oo0OO00;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/Sp;->OooO0O0:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final OooO(Lcom/ninja/engine/o0o00o00;)Z
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Sp;->tail:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/Up;

    .line 4
    .line 5
    sget-object v1, Lcom/ninja/engine/Sp;->OooO0o:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 6
    .line 7
    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-static {}, Lcom/ninja/engine/Tp;->OooO0oo()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    int-to-long v3, v3

    .line 16
    div-long v3, v1, v3

    .line 17
    .line 18
    :goto_0
    move-object v5, v0

    .line 19
    :cond_0
    :goto_1
    invoke-virtual {v5}, Lcom/ninja/engine/Cp;->OooOOOO()J

    .line 20
    .line 21
    .line 22
    move-result-wide v6

    .line 23
    cmp-long v8, v6, v3

    .line 24
    .line 25
    if-ltz v8, :cond_2

    .line 26
    .line 27
    invoke-virtual {v5}, Lcom/ninja/engine/Cp;->OooO0oO()Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-eqz v6, :cond_1

    .line 32
    .line 33
    goto :goto_3

    .line 34
    :cond_1
    :goto_2
    invoke-static {v5}, Lcom/ninja/engine/Dp;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    goto :goto_4

    .line 39
    :cond_2
    :goto_3
    invoke-static {v5}, Lcom/ninja/engine/oO0OOOoo;->OooO00o(Lcom/ninja/engine/oO0OOOoo;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    invoke-static {}, Lcom/ninja/engine/oO00o0;->OooO00o()Lcom/ninja/engine/dx;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    if-ne v6, v7, :cond_a

    .line 48
    .line 49
    invoke-static {}, Lcom/ninja/engine/oO00o0;->OooO00o()Lcom/ninja/engine/dx;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    goto :goto_2

    .line 54
    :goto_4
    invoke-static {v5}, Lcom/ninja/engine/Dp;->OooO0oo(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    if-nez v6, :cond_7

    .line 59
    .line 60
    invoke-static {v5}, Lcom/ninja/engine/Dp;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/Cp;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    :cond_3
    :goto_5
    iget-object v7, p0, Lcom/ninja/engine/Sp;->tail:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v7, Lcom/ninja/engine/Cp;

    .line 67
    .line 68
    invoke-virtual {v7}, Lcom/ninja/engine/Cp;->OooOOOO()J

    .line 69
    .line 70
    .line 71
    move-result-wide v8

    .line 72
    invoke-virtual {v6}, Lcom/ninja/engine/Cp;->OooOOOO()J

    .line 73
    .line 74
    .line 75
    move-result-wide v10

    .line 76
    cmp-long v12, v8, v10

    .line 77
    .line 78
    if-ltz v12, :cond_4

    .line 79
    .line 80
    goto :goto_6

    .line 81
    :cond_4
    invoke-virtual {v6}, Lcom/ninja/engine/Cp;->OooOOo()Z

    .line 82
    .line 83
    .line 84
    move-result v8

    .line 85
    if-nez v8, :cond_5

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_5
    sget-object v8, Lcom/ninja/engine/Sp;->OooO0o0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 89
    .line 90
    invoke-static {v8, p0, v7, v6}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    if-eqz v8, :cond_6

    .line 95
    .line 96
    invoke-virtual {v7}, Lcom/ninja/engine/Cp;->OooOOO()Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_7

    .line 101
    .line 102
    invoke-virtual {v7}, Lcom/ninja/engine/oO0OOOoo;->OooOO0o()V

    .line 103
    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_6
    invoke-virtual {v6}, Lcom/ninja/engine/Cp;->OooOOO()Z

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    if-eqz v7, :cond_3

    .line 111
    .line 112
    invoke-virtual {v6}, Lcom/ninja/engine/oO0OOOoo;->OooOO0o()V

    .line 113
    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_7
    :goto_6
    invoke-static {v5}, Lcom/ninja/engine/Dp;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/Cp;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Lcom/ninja/engine/Up;

    .line 121
    .line 122
    invoke-static {}, Lcom/ninja/engine/Tp;->OooO0oo()I

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    int-to-long v3, v3

    .line 127
    rem-long/2addr v1, v3

    .line 128
    long-to-int v2, v1

    .line 129
    iget-object v1, v0, Lcom/ninja/engine/Up;->OooO0o0:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 130
    .line 131
    const/4 v3, 0x0

    .line 132
    invoke-static {v1, v2, v3, p1}, Lcom/ninja/engine/oO00o0O0;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceArray;ILjava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    const/4 v3, 0x1

    .line 137
    if-eqz v1, :cond_8

    .line 138
    .line 139
    new-instance v1, Lcom/ninja/engine/o0o00Oo0;

    .line 140
    .line 141
    invoke-direct {v1, v0, v2}, Lcom/ninja/engine/o0o00Oo0;-><init>(Lcom/ninja/engine/Up;I)V

    .line 142
    .line 143
    .line 144
    invoke-interface {p1, v1}, Lcom/ninja/engine/o0o00o00;->OooOOO(Lcom/ninja/engine/oo0OO00;)V

    .line 145
    .line 146
    .line 147
    return v3

    .line 148
    :cond_8
    invoke-static {}, Lcom/ninja/engine/Tp;->OooO0oO()Lcom/ninja/engine/dx;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-static {}, Lcom/ninja/engine/Tp;->OooO()Lcom/ninja/engine/dx;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    iget-object v0, v0, Lcom/ninja/engine/Up;->OooO0o0:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 157
    .line 158
    invoke-static {v0, v2, v1, v4}, Lcom/ninja/engine/oO00o0O0;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceArray;ILjava/lang/Object;Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_9

    .line 163
    .line 164
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 165
    .line 166
    iget-object v1, p0, Lcom/ninja/engine/Sp;->OooO0O0:Lcom/ninja/engine/oo0OO00;

    .line 167
    .line 168
    invoke-interface {p1, v0, v1}, Lcom/ninja/engine/o0o00o00;->OoooO0(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)V

    .line 169
    .line 170
    .line 171
    return v3

    .line 172
    :cond_9
    const/4 p1, 0x0

    .line 173
    return p1

    .line 174
    :cond_a
    check-cast v6, Lcom/ninja/engine/oO0OOOoo;

    .line 175
    .line 176
    check-cast v6, Lcom/ninja/engine/Cp;

    .line 177
    .line 178
    if-eqz v6, :cond_c

    .line 179
    .line 180
    :cond_b
    :goto_7
    move-object v5, v6

    .line 181
    goto/16 :goto_1

    .line 182
    .line 183
    :cond_c
    invoke-virtual {v5}, Lcom/ninja/engine/Cp;->OooOOOO()J

    .line 184
    .line 185
    .line 186
    move-result-wide v6

    .line 187
    const-wide/16 v8, 0x1

    .line 188
    .line 189
    add-long/2addr v6, v8

    .line 190
    move-object v8, v5

    .line 191
    check-cast v8, Lcom/ninja/engine/Up;

    .line 192
    .line 193
    invoke-static {v6, v7, v8}, Lcom/ninja/engine/Tp;->OooO0OO(JLcom/ninja/engine/Up;)Lcom/ninja/engine/Up;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    invoke-virtual {v5, v6}, Lcom/ninja/engine/oO0OOOoo;->OooOOO0(Lcom/ninja/engine/oO0OOOoo;)Z

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    if-eqz v7, :cond_0

    .line 202
    .line 203
    invoke-virtual {v5}, Lcom/ninja/engine/Cp;->OooO0oO()Z

    .line 204
    .line 205
    .line 206
    move-result v7

    .line 207
    if-eqz v7, :cond_b

    .line 208
    .line 209
    invoke-virtual {v5}, Lcom/ninja/engine/oO0OOOoo;->OooOO0o()V

    .line 210
    .line 211
    .line 212
    goto :goto_7
.end method

.method public OooO00o()V
    .locals 3

    .line 1
    :cond_0
    iget v0, p0, Lcom/ninja/engine/Sp;->_availablePermits:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/Sp;->OooO00o:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_2

    .line 6
    .line 7
    add-int/lit8 v1, v0, 0x1

    .line 8
    .line 9
    sget-object v2, Lcom/ninja/engine/Sp;->OooO0oO:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 10
    .line 11
    invoke-virtual {v2, p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    if-ltz v0, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/Sp;->OooOO0O()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v1, "The number of released permits cannot be greater than "

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget v1, p0, Lcom/ninja/engine/Sp;->OooO00o:I

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v1
.end method

.method public OooO0O0()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/Sp;->_availablePermits:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public OooO0OO(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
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
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/Sp;->OooO0oO:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->getAndDecrement(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sp;->OooO0oo(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 24
    .line 25
    return-object p1
.end method

.method public OooO0Oo()Z
    .locals 3

    .line 1
    :cond_0
    iget v0, p0, Lcom/ninja/engine/Sp;->_availablePermits:I

    .line 2
    .line 3
    if-gtz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_1
    sget-object v1, Lcom/ninja/engine/Sp;->OooO0oO:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 8
    .line 9
    add-int/lit8 v2, v0, -0x1

    .line 10
    .line 11
    invoke-virtual {v1, p0, v0, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0
.end method

.method public final OooO0oo(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/ooooOo;->OooO0o0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/o0o00o;->OooO0O0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/o0o00o0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-static {p0, v0}, Lcom/ninja/engine/Sp;->OooO0o(Lcom/ninja/engine/Sp;Lcom/ninja/engine/o0o00o00;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    sget-object v1, Lcom/ninja/engine/Sp;->OooO0oO:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 16
    .line 17
    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->getAndDecrement(Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-lez v1, :cond_0

    .line 22
    .line 23
    sget-object v1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 24
    .line 25
    invoke-static {p0}, Lcom/ninja/engine/Sp;->OooO0oO(Lcom/ninja/engine/Sp;)Lcom/ninja/engine/oo0OO00;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v0, v1, v2}, Lcom/ninja/engine/o0o00o00;->OoooO0(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00o0;->OooOoO()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-ne v0, v1, :cond_2

    .line 41
    .line 42
    invoke-static {p1}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne v0, p1, :cond_3

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_3
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 53
    .line 54
    return-object p1
.end method

.method public final OooOO0(Lcom/ninja/engine/o0o00o00;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)Z"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lcom/ninja/engine/Sp;->OooO0O0:Lcom/ninja/engine/oo0OO00;

    .line 5
    .line 6
    invoke-interface {p1, v0, v1, v2}, Lcom/ninja/engine/o0o00o00;->Oooo0(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_0
    invoke-interface {p1, v0}, Lcom/ninja/engine/o0o00o00;->o00oO0O(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    return p1
.end method

.method public final OooOO0O()Z
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Sp;->head:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/Up;

    .line 4
    .line 5
    sget-object v1, Lcom/ninja/engine/Sp;->OooO0Oo:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 6
    .line 7
    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-static {}, Lcom/ninja/engine/Tp;->OooO0oo()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    int-to-long v3, v3

    .line 16
    div-long v3, v1, v3

    .line 17
    .line 18
    :goto_0
    move-object v5, v0

    .line 19
    :cond_0
    :goto_1
    invoke-virtual {v5}, Lcom/ninja/engine/Cp;->OooOOOO()J

    .line 20
    .line 21
    .line 22
    move-result-wide v6

    .line 23
    cmp-long v8, v6, v3

    .line 24
    .line 25
    if-ltz v8, :cond_2

    .line 26
    .line 27
    invoke-virtual {v5}, Lcom/ninja/engine/Cp;->OooO0oO()Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-eqz v6, :cond_1

    .line 32
    .line 33
    goto :goto_3

    .line 34
    :cond_1
    :goto_2
    invoke-static {v5}, Lcom/ninja/engine/Dp;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    goto :goto_4

    .line 39
    :cond_2
    :goto_3
    invoke-static {v5}, Lcom/ninja/engine/oO0OOOoo;->OooO00o(Lcom/ninja/engine/oO0OOOoo;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    invoke-static {}, Lcom/ninja/engine/oO00o0;->OooO00o()Lcom/ninja/engine/dx;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    if-ne v6, v7, :cond_d

    .line 48
    .line 49
    invoke-static {}, Lcom/ninja/engine/oO00o0;->OooO00o()Lcom/ninja/engine/dx;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    goto :goto_2

    .line 54
    :goto_4
    invoke-static {v5}, Lcom/ninja/engine/Dp;->OooO0oo(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    if-nez v6, :cond_7

    .line 59
    .line 60
    invoke-static {v5}, Lcom/ninja/engine/Dp;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/Cp;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    :cond_3
    :goto_5
    iget-object v7, p0, Lcom/ninja/engine/Sp;->head:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v7, Lcom/ninja/engine/Cp;

    .line 67
    .line 68
    invoke-virtual {v7}, Lcom/ninja/engine/Cp;->OooOOOO()J

    .line 69
    .line 70
    .line 71
    move-result-wide v8

    .line 72
    invoke-virtual {v6}, Lcom/ninja/engine/Cp;->OooOOOO()J

    .line 73
    .line 74
    .line 75
    move-result-wide v10

    .line 76
    cmp-long v12, v8, v10

    .line 77
    .line 78
    if-ltz v12, :cond_4

    .line 79
    .line 80
    goto :goto_6

    .line 81
    :cond_4
    invoke-virtual {v6}, Lcom/ninja/engine/Cp;->OooOOo()Z

    .line 82
    .line 83
    .line 84
    move-result v8

    .line 85
    if-nez v8, :cond_5

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_5
    sget-object v8, Lcom/ninja/engine/Sp;->OooO0OO:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 89
    .line 90
    invoke-static {v8, p0, v7, v6}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    if-eqz v8, :cond_6

    .line 95
    .line 96
    invoke-virtual {v7}, Lcom/ninja/engine/Cp;->OooOOO()Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_7

    .line 101
    .line 102
    invoke-virtual {v7}, Lcom/ninja/engine/oO0OOOoo;->OooOO0o()V

    .line 103
    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_6
    invoke-virtual {v6}, Lcom/ninja/engine/Cp;->OooOOO()Z

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    if-eqz v7, :cond_3

    .line 111
    .line 112
    invoke-virtual {v6}, Lcom/ninja/engine/oO0OOOoo;->OooOO0o()V

    .line 113
    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_7
    :goto_6
    invoke-static {v5}, Lcom/ninja/engine/Dp;->OooO0o(Ljava/lang/Object;)Lcom/ninja/engine/Cp;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Lcom/ninja/engine/Up;

    .line 121
    .line 122
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OOOoo;->OooO0O0()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Lcom/ninja/engine/Cp;->OooOOOO()J

    .line 126
    .line 127
    .line 128
    move-result-wide v5

    .line 129
    const/4 v7, 0x0

    .line 130
    cmp-long v8, v5, v3

    .line 131
    .line 132
    if-lez v8, :cond_8

    .line 133
    .line 134
    return v7

    .line 135
    :cond_8
    invoke-static {}, Lcom/ninja/engine/Tp;->OooO0oo()I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    int-to-long v3, v3

    .line 140
    rem-long/2addr v1, v3

    .line 141
    long-to-int v2, v1

    .line 142
    invoke-static {}, Lcom/ninja/engine/Tp;->OooO0oO()Lcom/ninja/engine/dx;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    iget-object v3, v0, Lcom/ninja/engine/Up;->OooO0o0:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 147
    .line 148
    invoke-virtual {v3, v2, v1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->getAndSet(ILjava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    if-nez v1, :cond_b

    .line 153
    .line 154
    invoke-static {}, Lcom/ninja/engine/Tp;->OooO0o()I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    :goto_7
    const/4 v3, 0x1

    .line 159
    if-ge v7, v1, :cond_a

    .line 160
    .line 161
    iget-object v4, v0, Lcom/ninja/engine/Up;->OooO0o0:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 162
    .line 163
    invoke-virtual {v4, v2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    invoke-static {}, Lcom/ninja/engine/Tp;->OooO()Lcom/ninja/engine/dx;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    if-ne v4, v5, :cond_9

    .line 172
    .line 173
    return v3

    .line 174
    :cond_9
    add-int/lit8 v7, v7, 0x1

    .line 175
    .line 176
    goto :goto_7

    .line 177
    :cond_a
    invoke-static {}, Lcom/ninja/engine/Tp;->OooO0oO()Lcom/ninja/engine/dx;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-static {}, Lcom/ninja/engine/Tp;->OooO0Oo()Lcom/ninja/engine/dx;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    iget-object v0, v0, Lcom/ninja/engine/Up;->OooO0o0:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 186
    .line 187
    invoke-static {v0, v2, v1, v4}, Lcom/ninja/engine/oO00o0O0;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceArray;ILjava/lang/Object;Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    xor-int/2addr v0, v3

    .line 192
    return v0

    .line 193
    :cond_b
    invoke-static {}, Lcom/ninja/engine/Tp;->OooO0o0()Lcom/ninja/engine/dx;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    if-ne v1, v0, :cond_c

    .line 198
    .line 199
    return v7

    .line 200
    :cond_c
    check-cast v1, Lcom/ninja/engine/o0o00o00;

    .line 201
    .line 202
    invoke-virtual {p0, v1}, Lcom/ninja/engine/Sp;->OooOO0(Lcom/ninja/engine/o0o00o00;)Z

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    return v0

    .line 207
    :cond_d
    check-cast v6, Lcom/ninja/engine/oO0OOOoo;

    .line 208
    .line 209
    check-cast v6, Lcom/ninja/engine/Cp;

    .line 210
    .line 211
    if-eqz v6, :cond_f

    .line 212
    .line 213
    :cond_e
    :goto_8
    move-object v5, v6

    .line 214
    goto/16 :goto_1

    .line 215
    .line 216
    :cond_f
    invoke-virtual {v5}, Lcom/ninja/engine/Cp;->OooOOOO()J

    .line 217
    .line 218
    .line 219
    move-result-wide v6

    .line 220
    const-wide/16 v8, 0x1

    .line 221
    .line 222
    add-long/2addr v6, v8

    .line 223
    move-object v8, v5

    .line 224
    check-cast v8, Lcom/ninja/engine/Up;

    .line 225
    .line 226
    invoke-static {v6, v7, v8}, Lcom/ninja/engine/Tp;->OooO0OO(JLcom/ninja/engine/Up;)Lcom/ninja/engine/Up;

    .line 227
    .line 228
    .line 229
    move-result-object v6

    .line 230
    invoke-virtual {v5, v6}, Lcom/ninja/engine/oO0OOOoo;->OooOOO0(Lcom/ninja/engine/oO0OOOoo;)Z

    .line 231
    .line 232
    .line 233
    move-result v7

    .line 234
    if-eqz v7, :cond_0

    .line 235
    .line 236
    invoke-virtual {v5}, Lcom/ninja/engine/Cp;->OooO0oO()Z

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    if-eqz v7, :cond_e

    .line 241
    .line 242
    invoke-virtual {v5}, Lcom/ninja/engine/oO0OOOoo;->OooOO0o()V

    .line 243
    .line 244
    .line 245
    goto :goto_8
.end method
