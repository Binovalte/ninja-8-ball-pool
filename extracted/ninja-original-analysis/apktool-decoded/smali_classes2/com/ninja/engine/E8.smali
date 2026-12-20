.class public final Lcom/ninja/engine/E8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/D8;
.implements Lcom/ninja/engine/Lp;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/E8$OooO0o0;,
        Lcom/ninja/engine/E8$OooO0Oo;,
        Lcom/ninja/engine/E8$OooO0OO;,
        Lcom/ninja/engine/E8$OooO00o;,
        Lcom/ninja/engine/E8$OooO0O0;,
        Lcom/ninja/engine/E8$OooO0o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/D8;",
        "Lcom/ninja/engine/Lp<",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/D8;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl\n+ 2 AtomicFU.common.kt\nkotlinx/atomicfu/AtomicFU_commonKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,424:1\n155#2,2:425\n155#2,2:427\n155#2,2:433\n155#2,2:437\n155#2,2:439\n1#3:429\n332#4,3:430\n335#4,2:435\n*S KotlinDebug\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl\n*L\n146#1:425,2\n163#1:427,2\n191#1:433,2\n322#1:437,2\n353#1:439,2\n189#1:430,3\n189#1:435,2\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field volatile synthetic _state:Ljava/lang/Object;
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
    const-string v1, "_state"

    .line 4
    .line 5
    const-class v2, Lcom/ninja/engine/E8;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/ninja/engine/E8;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0OO()Lcom/ninja/engine/oOOooOOO;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0Oo()Lcom/ninja/engine/oOOooOOO;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/E8;->_state:Ljava/lang/Object;

    .line 16
    .line 17
    return-void
.end method

.method public static final synthetic OooO0oO(Lcom/ninja/engine/E8;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/E8;->OooO(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final OooO(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/ninja/engine/ooooOo;->OooO0o0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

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
    new-instance v1, Lcom/ninja/engine/E8$OooO00o;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1, v0}, Lcom/ninja/engine/E8$OooO00o;-><init>(Lcom/ninja/engine/E8;Ljava/lang/Object;Lcom/ninja/engine/o0o00o00;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/E8;->_state:Ljava/lang/Object;

    .line 15
    .line 16
    instance-of v3, v2, Lcom/ninja/engine/oOOooOOO;

    .line 17
    .line 18
    if-eqz v3, :cond_3

    .line 19
    .line 20
    move-object v3, v2

    .line 21
    check-cast v3, Lcom/ninja/engine/oOOooOOO;

    .line 22
    .line 23
    iget-object v4, v3, Lcom/ninja/engine/oOOooOOO;->OooO00o:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0oO()Lcom/ninja/engine/dx;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    if-eq v4, v5, :cond_1

    .line 30
    .line 31
    sget-object v4, Lcom/ninja/engine/E8;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 32
    .line 33
    new-instance v5, Lcom/ninja/engine/E8$OooO0Oo;

    .line 34
    .line 35
    iget-object v3, v3, Lcom/ninja/engine/oOOooOOO;->OooO00o:Ljava/lang/Object;

    .line 36
    .line 37
    invoke-direct {v5, v3}, Lcom/ninja/engine/E8$OooO0Oo;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v4, p0, v2, v5}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    if-nez p1, :cond_2

    .line 45
    .line 46
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0OO()Lcom/ninja/engine/oOOooOOO;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    new-instance v3, Lcom/ninja/engine/oOOooOOO;

    .line 52
    .line 53
    invoke-direct {v3, p1}, Lcom/ninja/engine/oOOooOOO;-><init>(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :goto_1
    sget-object v4, Lcom/ninja/engine/E8;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 57
    .line 58
    invoke-static {v4, p0, v2, v3}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_0

    .line 63
    .line 64
    sget-object v1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 65
    .line 66
    new-instance v2, Lcom/ninja/engine/E8$OooO0oO;

    .line 67
    .line 68
    invoke-direct {v2, p0, p1}, Lcom/ninja/engine/E8$OooO0oO;-><init>(Lcom/ninja/engine/E8;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v0, v1, v2}, Lcom/ninja/engine/o0o00o00;->OoooO0(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)V

    .line 72
    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_3
    instance-of v3, v2, Lcom/ninja/engine/E8$OooO0Oo;

    .line 76
    .line 77
    if-eqz v3, :cond_9

    .line 78
    .line 79
    move-object v3, v2

    .line 80
    check-cast v3, Lcom/ninja/engine/E8$OooO0Oo;

    .line 81
    .line 82
    iget-object v4, v3, Lcom/ninja/engine/E8$OooO0Oo;->owner:Ljava/lang/Object;

    .line 83
    .line 84
    if-eq v4, p1, :cond_8

    .line 85
    .line 86
    invoke-virtual {v3, v1}, Lcom/ninja/engine/OoO00;->o0ooOoO(Lcom/ninja/engine/OoO00;)V

    .line 87
    .line 88
    .line 89
    iget-object v3, p0, Lcom/ninja/engine/E8;->_state:Ljava/lang/Object;

    .line 90
    .line 91
    if-eq v3, v2, :cond_5

    .line 92
    .line 93
    invoke-virtual {v1}, Lcom/ninja/engine/E8$OooO0OO;->o0000OO0()Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-nez v2, :cond_4

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_4
    new-instance v1, Lcom/ninja/engine/E8$OooO00o;

    .line 101
    .line 102
    invoke-direct {v1, p0, p1, v0}, Lcom/ninja/engine/E8$OooO00o;-><init>(Lcom/ninja/engine/E8;Ljava/lang/Object;Lcom/ninja/engine/o0o00o00;)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_5
    :goto_2
    invoke-static {v0, v1}, Lcom/ninja/engine/o0o00o;->OooO0OO(Lcom/ninja/engine/o0o00o00;Lcom/ninja/engine/OoO00;)V

    .line 107
    .line 108
    .line 109
    :goto_3
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00o0;->OooOoO()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    if-ne p1, v0, :cond_6

    .line 118
    .line 119
    invoke-static {p2}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 120
    .line 121
    .line 122
    :cond_6
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    if-ne p1, p2, :cond_7

    .line 127
    .line 128
    return-object p1

    .line 129
    :cond_7
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 130
    .line 131
    return-object p1

    .line 132
    :cond_8
    new-instance p2, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    const-string v0, "Already locked by "

    .line 138
    .line 139
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 150
    .line 151
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    throw p2

    .line 159
    :cond_9
    instance-of v3, v2, Lcom/ninja/engine/kc;

    .line 160
    .line 161
    if-eqz v3, :cond_a

    .line 162
    .line 163
    check-cast v2, Lcom/ninja/engine/kc;

    .line 164
    .line 165
    invoke-virtual {v2, p0}, Lcom/ninja/engine/kc;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 171
    .line 172
    new-instance p2, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 175
    .line 176
    .line 177
    const-string v0, "Illegal state "

    .line 178
    .line 179
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p2

    .line 189
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p2

    .line 193
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    throw p1
.end method

.method public OooO00o(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/E8;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oOOooOOO;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_3

    .line 7
    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, Lcom/ninja/engine/oOOooOOO;

    .line 10
    .line 11
    iget-object v1, v1, Lcom/ninja/engine/oOOooOOO;->OooO00o:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0oO()Lcom/ninja/engine/dx;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-eq v1, v3, :cond_1

    .line 18
    .line 19
    return v2

    .line 20
    :cond_1
    if-nez p1, :cond_2

    .line 21
    .line 22
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0OO()Lcom/ninja/engine/oOOooOOO;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    new-instance v1, Lcom/ninja/engine/oOOooOOO;

    .line 28
    .line 29
    invoke-direct {v1, p1}, Lcom/ninja/engine/oOOooOOO;-><init>(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :goto_1
    sget-object v2, Lcom/ninja/engine/E8;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 33
    .line 34
    invoke-static {v2, p0, v0, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    return p1

    .line 42
    :cond_3
    instance-of v1, v0, Lcom/ninja/engine/E8$OooO0Oo;

    .line 43
    .line 44
    if-eqz v1, :cond_5

    .line 45
    .line 46
    check-cast v0, Lcom/ninja/engine/E8$OooO0Oo;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/ninja/engine/E8$OooO0Oo;->owner:Ljava/lang/Object;

    .line 49
    .line 50
    if-eq v0, p1, :cond_4

    .line 51
    .line 52
    return v2

    .line 53
    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v1, "Already locked by "

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw v0

    .line 80
    :cond_5
    instance-of v1, v0, Lcom/ninja/engine/kc;

    .line 81
    .line 82
    if-eqz v1, :cond_6

    .line 83
    .line 84
    check-cast v0, Lcom/ninja/engine/kc;

    .line 85
    .line 86
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kc;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    new-instance v1, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v2, "Illegal state "

    .line 98
    .line 99
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p1
.end method

.method public OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/E8;->OooO00o(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/E8;->OooO(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-ne p1, p2, :cond_1

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 22
    .line 23
    return-object p1
.end method

.method public OooO0OO()Z
    .locals 4

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/E8;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oOOooOOO;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    check-cast v0, Lcom/ninja/engine/oOOooOOO;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/ninja/engine/oOOooOOO;->OooO00o:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0oO()Lcom/ninja/engine/dx;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_1
    return v2

    .line 21
    :cond_1
    instance-of v1, v0, Lcom/ninja/engine/E8$OooO0Oo;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    return v2

    .line 26
    :cond_2
    instance-of v1, v0, Lcom/ninja/engine/kc;

    .line 27
    .line 28
    if-eqz v1, :cond_3

    .line 29
    .line 30
    check-cast v0, Lcom/ninja/engine/kc;

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kc;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    new-instance v2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v3, "Illegal state "

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v1
.end method

.method public OooO0Oo(Ljava/lang/Object;)V
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/E8;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oOOooOOO;

    .line 4
    .line 5
    const-string v2, " but expected "

    .line 6
    .line 7
    const-string v3, "Mutex is locked by "

    .line 8
    .line 9
    if-eqz v1, :cond_4

    .line 10
    .line 11
    move-object v1, v0

    .line 12
    check-cast v1, Lcom/ninja/engine/oOOooOOO;

    .line 13
    .line 14
    if-nez p1, :cond_2

    .line 15
    .line 16
    iget-object v1, v1, Lcom/ninja/engine/oOOooOOO;->OooO00o:Ljava/lang/Object;

    .line 17
    .line 18
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0oO()Lcom/ninja/engine/dx;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eq v1, v2, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v0, "Mutex is not locked"

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1

    .line 37
    :cond_2
    iget-object v4, v1, Lcom/ninja/engine/oOOooOOO;->OooO00o:Ljava/lang/Object;

    .line 38
    .line 39
    if-ne v4, p1, :cond_3

    .line 40
    .line 41
    :goto_1
    sget-object v1, Lcom/ninja/engine/E8;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 42
    .line 43
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0Oo()Lcom/ninja/engine/oOOooOOO;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-static {v1, p0, v0, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    return-void

    .line 54
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v1, v1, Lcom/ninja/engine/oOOooOOO;->OooO00o:Ljava/lang/Object;

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw v0

    .line 87
    :cond_4
    instance-of v1, v0, Lcom/ninja/engine/kc;

    .line 88
    .line 89
    if-eqz v1, :cond_5

    .line 90
    .line 91
    check-cast v0, Lcom/ninja/engine/kc;

    .line 92
    .line 93
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kc;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_5
    instance-of v1, v0, Lcom/ninja/engine/E8$OooO0Oo;

    .line 98
    .line 99
    if-eqz v1, :cond_a

    .line 100
    .line 101
    if-eqz p1, :cond_7

    .line 102
    .line 103
    move-object v1, v0

    .line 104
    check-cast v1, Lcom/ninja/engine/E8$OooO0Oo;

    .line 105
    .line 106
    iget-object v4, v1, Lcom/ninja/engine/E8$OooO0Oo;->owner:Ljava/lang/Object;

    .line 107
    .line 108
    if-ne v4, p1, :cond_6

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    iget-object v1, v1, Lcom/ninja/engine/E8$OooO0Oo;->owner:Ljava/lang/Object;

    .line 120
    .line 121
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 135
    .line 136
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw v0

    .line 144
    :cond_7
    :goto_2
    move-object v1, v0

    .line 145
    check-cast v1, Lcom/ninja/engine/E8$OooO0Oo;

    .line 146
    .line 147
    invoke-virtual {v1}, Lcom/ninja/engine/OoO00;->o0000oo()Lcom/ninja/engine/OoO00;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    if-nez v2, :cond_8

    .line 152
    .line 153
    new-instance v2, Lcom/ninja/engine/E8$OooO0o;

    .line 154
    .line 155
    invoke-direct {v2, v1}, Lcom/ninja/engine/E8$OooO0o;-><init>(Lcom/ninja/engine/E8$OooO0Oo;)V

    .line 156
    .line 157
    .line 158
    sget-object v1, Lcom/ninja/engine/E8;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 159
    .line 160
    invoke-static {v1, p0, v0, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-eqz v0, :cond_0

    .line 165
    .line 166
    invoke-virtual {v2, p0}, Lcom/ninja/engine/o0O00OoO;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    if-nez v0, :cond_0

    .line 171
    .line 172
    return-void

    .line 173
    :cond_8
    check-cast v2, Lcom/ninja/engine/E8$OooO0OO;

    .line 174
    .line 175
    invoke-virtual {v2}, Lcom/ninja/engine/E8$OooO0OO;->o0000OO()Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_0

    .line 180
    .line 181
    iget-object p1, v2, Lcom/ninja/engine/E8$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 182
    .line 183
    if-nez p1, :cond_9

    .line 184
    .line 185
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0o0()Lcom/ninja/engine/dx;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    :cond_9
    iput-object p1, v1, Lcom/ninja/engine/E8$OooO0Oo;->owner:Ljava/lang/Object;

    .line 190
    .line 191
    invoke-virtual {v2}, Lcom/ninja/engine/E8$OooO0OO;->o0000O()V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 196
    .line 197
    new-instance v1, Ljava/lang/StringBuilder;

    .line 198
    .line 199
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 200
    .line 201
    .line 202
    const-string v2, "Illegal state "

    .line 203
    .line 204
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    throw p1
.end method

.method public OooO0o()Lcom/ninja/engine/Lp;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Lp<",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/D8;",
            ">;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public OooO0o0(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/E8;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oOOooOOO;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    check-cast v0, Lcom/ninja/engine/oOOooOOO;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/ninja/engine/oOOooOOO;->OooO00o:Ljava/lang/Object;

    .line 12
    .line 13
    if-ne v0, p1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v2, 0x0

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    instance-of v1, v0, Lcom/ninja/engine/E8$OooO0Oo;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    check-cast v0, Lcom/ninja/engine/E8$OooO0Oo;

    .line 23
    .line 24
    iget-object v0, v0, Lcom/ninja/engine/E8$OooO0Oo;->owner:Ljava/lang/Object;

    .line 25
    .line 26
    if-ne v0, p1, :cond_0

    .line 27
    .line 28
    :goto_0
    return v2
.end method

.method public final OooO0oo()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/E8;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/E8$OooO0Oo;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/ninja/engine/E8$OooO0Oo;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/OOo;->o0000OO0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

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

.method public OooOo(Lcom/ninja/engine/Mp;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 4
    .param p1    # Lcom/ninja/engine/Mp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Mp<",
            "-TR;>;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/D8;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    invoke-interface {p1}, Lcom/ninja/engine/Mp;->Oooo0O0()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/E8;->_state:Ljava/lang/Object;

    instance-of v1, v0, Lcom/ninja/engine/oOOooOOO;

    if-eqz v1, :cond_6

    move-object v1, v0

    check-cast v1, Lcom/ninja/engine/oOOooOOO;

    iget-object v2, v1, Lcom/ninja/engine/oOOooOOO;->OooO00o:Ljava/lang/Object;

    invoke-static {}, Lcom/ninja/engine/F8;->OooO0oO()Lcom/ninja/engine/dx;

    move-result-object v3

    if-eq v2, v3, :cond_2

    sget-object v2, Lcom/ninja/engine/E8;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    new-instance v3, Lcom/ninja/engine/E8$OooO0Oo;

    iget-object v1, v1, Lcom/ninja/engine/oOOooOOO;->OooO00o:Ljava/lang/Object;

    invoke-direct {v3, v1}, Lcom/ninja/engine/E8$OooO0Oo;-><init>(Ljava/lang/Object;)V

    invoke-static {v2, p0, v0, v3}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    new-instance v0, Lcom/ninja/engine/E8$OooO0o0;

    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/E8$OooO0o0;-><init>(Lcom/ninja/engine/E8;Ljava/lang/Object;)V

    invoke-interface {p1, v0}, Lcom/ninja/engine/Mp;->OooOO0o(Lcom/ninja/engine/o0O00OO;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_3

    invoke-interface {p1}, Lcom/ninja/engine/Mp;->Oooo()Lcom/ninja/engine/oOo00OOO;

    move-result-object p1

    invoke-static {p3, p0, p1}, Lcom/ninja/engine/dE;->OooO0Oo(Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V

    return-void

    :cond_3
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0Oo()Ljava/lang/Object;

    move-result-object v1

    if-ne v0, v1, :cond_4

    return-void

    :cond_4
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0o()Lcom/ninja/engine/dx;

    move-result-object v1

    if-eq v0, v1, :cond_0

    sget-object v1, Lcom/ninja/engine/o0oO0Ooo;->OooO0O0:Ljava/lang/Object;

    if-ne v0, v1, :cond_5

    goto :goto_0

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "performAtomicTrySelect(TryLockDesc) returned "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    instance-of v1, v0, Lcom/ninja/engine/E8$OooO0Oo;

    if-eqz v1, :cond_9

    move-object v1, v0

    check-cast v1, Lcom/ninja/engine/E8$OooO0Oo;

    iget-object v2, v1, Lcom/ninja/engine/E8$OooO0Oo;->owner:Ljava/lang/Object;

    if-eq v2, p2, :cond_8

    new-instance v2, Lcom/ninja/engine/E8$OooO0O0;

    invoke-direct {v2, p0, p2, p1, p3}, Lcom/ninja/engine/E8$OooO0O0;-><init>(Lcom/ninja/engine/E8;Ljava/lang/Object;Lcom/ninja/engine/Mp;Lcom/ninja/engine/oo0OO0oo;)V

    invoke-virtual {v1, v2}, Lcom/ninja/engine/OoO00;->o0ooOoO(Lcom/ninja/engine/OoO00;)V

    iget-object v1, p0, Lcom/ninja/engine/E8;->_state:Ljava/lang/Object;

    if-eq v1, v0, :cond_7

    invoke-virtual {v2}, Lcom/ninja/engine/E8$OooO0OO;->o0000OO0()Z

    move-result v0

    if-nez v0, :cond_0

    :cond_7
    invoke-interface {p1, v2}, Lcom/ninja/engine/Mp;->OooOoOO(Lcom/ninja/engine/oOOO0OO0;)V

    return-void

    :cond_8
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Already locked by "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_9
    instance-of v1, v0, Lcom/ninja/engine/kc;

    if-eqz v1, :cond_a

    check-cast v0, Lcom/ninja/engine/kc;

    invoke-virtual {v0, p0}, Lcom/ninja/engine/kc;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_0

    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Illegal state "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/E8;->_state:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/oOOooOOO;

    .line 4
    .line 5
    const/16 v2, 0x5d

    .line 6
    .line 7
    const-string v3, "Mutex["

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    check-cast v0, Lcom/ninja/engine/oOOooOOO;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/ninja/engine/oOOooOOO;->OooO00o:Ljava/lang/Object;

    .line 22
    .line 23
    :goto_1
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0

    .line 34
    :cond_0
    instance-of v1, v0, Lcom/ninja/engine/kc;

    .line 35
    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    check-cast v0, Lcom/ninja/engine/kc;

    .line 39
    .line 40
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kc;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    instance-of v1, v0, Lcom/ninja/engine/E8$OooO0Oo;

    .line 45
    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    new-instance v1, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    check-cast v0, Lcom/ninja/engine/E8$OooO0Oo;

    .line 57
    .line 58
    iget-object v0, v0, Lcom/ninja/engine/E8$OooO0Oo;->owner:Ljava/lang/Object;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    new-instance v2, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v3, "Illegal state "

    .line 69
    .line 70
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw v1
.end method
