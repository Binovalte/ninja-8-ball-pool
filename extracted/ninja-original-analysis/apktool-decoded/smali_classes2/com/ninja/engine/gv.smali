.class public final Lcom/ninja/engine/gv;
.super Lcom/ninja/engine/Oooo;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/C8;
.implements Lcom/ninja/engine/o0o00oO0;
.implements Lcom/ninja/engine/oo0Oo000;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Oooo<",
        "Lcom/ninja/engine/iv;",
        ">;",
        "Lcom/ninja/engine/C8<",
        "TT;>;",
        "Lcom/ninja/engine/o0o00oO0<",
        "TT;>;",
        "Lcom/ninja/engine/oo0Oo000<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nStateFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowImpl\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,430:1\n18#2:431\n18#2:437\n20#3:432\n20#3:435\n13536#4,2:433\n329#5:436\n*S KotlinDebug\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowImpl\n*L\n317#1:431\n398#1:437\n326#1:432\n354#1:435\n350#1:433,2\n387#1:436\n*E\n"
.end annotation


# instance fields
.field public OooOo0o:I

.field private volatile synthetic _state:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Oooo;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/gv;->_state:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic OooOo00()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 10
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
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
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/gv$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/gv$OooO00o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoo:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoo:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/gv$OooO00o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/gv$OooO00o;-><init>(Lcom/ninja/engine/gv;Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoOO:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoo:I

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x3

    .line 35
    const/4 v5, 0x2

    .line 36
    const/4 v6, 0x1

    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    if-eq v2, v6, :cond_3

    .line 40
    .line 41
    if-eq v2, v5, :cond_2

    .line 42
    .line 43
    if-ne v2, v4, :cond_1

    .line 44
    .line 45
    iget-object p1, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoO:Ljava/lang/Object;

    .line 46
    .line 47
    iget-object v2, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v2, Lcom/ninja/engine/oooO;

    .line 50
    .line 51
    iget-object v6, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v6, Lcom/ninja/engine/iv;

    .line 54
    .line 55
    iget-object v7, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v7, Lcom/ninja/engine/oo000oo0;

    .line 58
    .line 59
    iget-object v8, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v8, Lcom/ninja/engine/gv;

    .line 62
    .line 63
    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    .line 66
    goto/16 :goto_2

    .line 67
    .line 68
    :catchall_0
    move-exception p1

    .line 69
    goto/16 :goto_5

    .line 70
    .line 71
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 74
    .line 75
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p1

    .line 79
    :cond_2
    iget-object p1, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoO:Ljava/lang/Object;

    .line 80
    .line 81
    iget-object v2, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v2, Lcom/ninja/engine/oooO;

    .line 84
    .line 85
    iget-object v6, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v6, Lcom/ninja/engine/iv;

    .line 88
    .line 89
    iget-object v7, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v7, Lcom/ninja/engine/oo000oo0;

    .line 92
    .line 93
    iget-object v8, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v8, Lcom/ninja/engine/gv;

    .line 96
    .line 97
    :try_start_1
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 98
    .line 99
    .line 100
    goto/16 :goto_4

    .line 101
    .line 102
    :cond_3
    iget-object p1, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo:Ljava/lang/Object;

    .line 103
    .line 104
    move-object v6, p1

    .line 105
    check-cast v6, Lcom/ninja/engine/iv;

    .line 106
    .line 107
    iget-object p1, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast p1, Lcom/ninja/engine/oo000oo0;

    .line 110
    .line 111
    iget-object v2, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 112
    .line 113
    move-object v8, v2

    .line 114
    check-cast v8, Lcom/ninja/engine/gv;

    .line 115
    .line 116
    :try_start_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_4
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo;->OooO()Lcom/ninja/engine/OoooO0;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    check-cast p2, Lcom/ninja/engine/iv;

    .line 128
    .line 129
    :try_start_3
    instance-of v2, p1, Lcom/ninja/engine/Cw;

    .line 130
    .line 131
    if-eqz v2, :cond_5

    .line 132
    .line 133
    move-object v2, p1

    .line 134
    check-cast v2, Lcom/ninja/engine/Cw;

    .line 135
    .line 136
    iput-object p0, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 137
    .line 138
    iput-object p1, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 139
    .line 140
    iput-object p2, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo:Ljava/lang/Object;

    .line 141
    .line 142
    iput v6, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoo:I

    .line 143
    .line 144
    invoke-virtual {v2, v0}, Lcom/ninja/engine/Cw;->OooO00o(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 148
    if-ne v2, v1, :cond_5

    .line 149
    .line 150
    return-object v1

    .line 151
    :catchall_1
    move-exception p1

    .line 152
    move-object v8, p0

    .line 153
    move-object v6, p2

    .line 154
    goto :goto_5

    .line 155
    :cond_5
    move-object v8, p0

    .line 156
    move-object v6, p2

    .line 157
    :goto_1
    :try_start_4
    invoke-interface {v0}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 158
    .line 159
    .line 160
    move-result-object p2

    .line 161
    sget-object v2, Lcom/ninja/engine/oooO;->OooOO0O:Lcom/ninja/engine/oooO$OooO0O0;

    .line 162
    .line 163
    invoke-interface {p2, v2}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    check-cast p2, Lcom/ninja/engine/oooO;

    .line 168
    .line 169
    move-object v7, p1

    .line 170
    move-object v2, p2

    .line 171
    move-object p1, v3

    .line 172
    :cond_6
    :goto_2
    iget-object p2, v8, Lcom/ninja/engine/gv;->_state:Ljava/lang/Object;

    .line 173
    .line 174
    if-eqz v2, :cond_7

    .line 175
    .line 176
    invoke-static {v2}, Lcom/ninja/engine/oooOO0oo;->OooOoOO(Lcom/ninja/engine/oooO;)V

    .line 177
    .line 178
    .line 179
    :cond_7
    if-eqz p1, :cond_8

    .line 180
    .line 181
    invoke-static {p1, p2}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v9

    .line 185
    if-nez v9, :cond_b

    .line 186
    .line 187
    :cond_8
    sget-object p1, Lcom/ninja/engine/Ia;->OooO00o:Lcom/ninja/engine/dx;

    .line 188
    .line 189
    if-ne p2, p1, :cond_9

    .line 190
    .line 191
    move-object p1, v3

    .line 192
    goto :goto_3

    .line 193
    :cond_9
    move-object p1, p2

    .line 194
    :goto_3
    iput-object v8, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 195
    .line 196
    iput-object v7, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 197
    .line 198
    iput-object v6, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo:Ljava/lang/Object;

    .line 199
    .line 200
    iput-object v2, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 201
    .line 202
    iput-object p2, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoO:Ljava/lang/Object;

    .line 203
    .line 204
    iput v5, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoo:I

    .line 205
    .line 206
    invoke-interface {v7, p1, v0}, Lcom/ninja/engine/oo000oo0;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    if-ne p1, v1, :cond_a

    .line 211
    .line 212
    return-object v1

    .line 213
    :cond_a
    move-object p1, p2

    .line 214
    :cond_b
    :goto_4
    invoke-virtual {v6}, Lcom/ninja/engine/iv;->OooO0oO()Z

    .line 215
    .line 216
    .line 217
    move-result p2

    .line 218
    if-nez p2, :cond_6

    .line 219
    .line 220
    iput-object v8, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 221
    .line 222
    iput-object v7, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 223
    .line 224
    iput-object v6, v0, Lcom/ninja/engine/gv$OooO00o;->OooOo:Ljava/lang/Object;

    .line 225
    .line 226
    iput-object v2, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 227
    .line 228
    iput-object p1, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoO:Ljava/lang/Object;

    .line 229
    .line 230
    iput v4, v0, Lcom/ninja/engine/gv$OooO00o;->OooOoo:I

    .line 231
    .line 232
    invoke-virtual {v6, v0}, Lcom/ninja/engine/iv;->OooO0Oo(Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 236
    if-ne p2, v1, :cond_6

    .line 237
    .line 238
    return-object v1

    .line 239
    :goto_5
    invoke-virtual {v8, v6}, Lcom/ninja/engine/Oooo;->OooOOO(Lcom/ninja/engine/OoooO0;)V

    .line 240
    .line 241
    .line 242
    throw p1
.end method

.method public OooO0O0()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/gv;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/o0oooOo0;->OooOO0O(Ljava/lang/Object;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooO0OO(Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0Oo0oOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "I",
            "Lcom/ninja/engine/o0Oo0oOo;",
            ")",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/hv;->OooO0Oo(Lcom/ninja/engine/fv;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/gv;->setValue(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 5
    .line 6
    return-object p1
.end method

.method public OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)Z"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/ninja/engine/Ia;->OooO00o:Lcom/ninja/engine/dx;

    .line 4
    .line 5
    :cond_0
    if-nez p2, :cond_1

    .line 6
    .line 7
    sget-object p2, Lcom/ninja/engine/Ia;->OooO00o:Lcom/ninja/engine/dx;

    .line 8
    .line 9
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/gv;->OooOo0(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public OooO0oo()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "MutableStateFlow.resetReplayCache is not supported"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public bridge synthetic OooOO0()Lcom/ninja/engine/OoooO0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/gv;->OooOOo()Lcom/ninja/engine/iv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOO0O(I)[Lcom/ninja/engine/OoooO0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/gv;->OooOOoo(I)[Lcom/ninja/engine/iv;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOO0o(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/gv;->setValue(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    return p1
.end method

.method public OooOOo()Lcom/ninja/engine/iv;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/iv;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/iv;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooOOoo(I)[Lcom/ninja/engine/iv;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-array p1, p1, [Lcom/ninja/engine/iv;

    .line 2
    .line 3
    return-object p1
.end method

.method public final OooOo0(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo;->OooOOOo()[Lcom/ninja/engine/OoooO0;

    .line 2
    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/gv;->_state:Ljava/lang/Object;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-static {v0, p1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return v1

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_3

    .line 20
    :cond_0
    :try_start_1
    invoke-static {v0, p2}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    const/4 v0, 0x1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    monitor-exit p0

    .line 28
    return v0

    .line 29
    :cond_1
    :try_start_2
    iput-object p2, p0, Lcom/ninja/engine/gv;->_state:Ljava/lang/Object;

    .line 30
    .line 31
    iget p1, p0, Lcom/ninja/engine/gv;->OooOo0o:I

    .line 32
    .line 33
    and-int/lit8 p2, p1, 0x1

    .line 34
    .line 35
    if-nez p2, :cond_5

    .line 36
    .line 37
    add-int/2addr p1, v0

    .line 38
    iput p1, p0, Lcom/ninja/engine/gv;->OooOo0o:I

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo;->OooOOOo()[Lcom/ninja/engine/OoooO0;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    sget-object v2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    .line 46
    monitor-exit p0

    .line 47
    :goto_0
    check-cast p2, [Lcom/ninja/engine/iv;

    .line 48
    .line 49
    if-eqz p2, :cond_3

    .line 50
    .line 51
    array-length v2, p2

    .line 52
    const/4 v3, 0x0

    .line 53
    :goto_1
    if-ge v3, v2, :cond_3

    .line 54
    .line 55
    aget-object v4, p2, v3

    .line 56
    .line 57
    if-eqz v4, :cond_2

    .line 58
    .line 59
    invoke-virtual {v4}, Lcom/ninja/engine/iv;->OooO0o()V

    .line 60
    .line 61
    .line 62
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    monitor-enter p0

    .line 66
    :try_start_3
    iget p2, p0, Lcom/ninja/engine/gv;->OooOo0o:I

    .line 67
    .line 68
    if-ne p2, p1, :cond_4

    .line 69
    .line 70
    add-int/2addr p1, v0

    .line 71
    iput p1, p0, Lcom/ninja/engine/gv;->OooOo0o:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 72
    .line 73
    monitor-exit p0

    .line 74
    return v0

    .line 75
    :catchall_1
    move-exception p1

    .line 76
    goto :goto_2

    .line 77
    :cond_4
    :try_start_4
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo;->OooOOOo()[Lcom/ninja/engine/OoooO0;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    sget-object v2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 82
    .line 83
    monitor-exit p0

    .line 84
    move v5, p2

    .line 85
    move-object p2, p1

    .line 86
    move p1, v5

    .line 87
    goto :goto_0

    .line 88
    :goto_2
    monitor-exit p0

    .line 89
    throw p1

    .line 90
    :cond_5
    add-int/lit8 p1, p1, 0x2

    .line 91
    .line 92
    :try_start_5
    iput p1, p0, Lcom/ninja/engine/gv;->OooOo0o:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 93
    .line 94
    monitor-exit p0

    .line 95
    return v0

    .line 96
    :goto_3
    monitor-exit p0

    .line 97
    throw p1
.end method

.method public getValue()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/Ia;->OooO00o:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/gv;->_state:Ljava/lang/Object;

    .line 4
    .line 5
    if-ne v1, v0, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    :cond_0
    return-object v1
.end method

.method public setValue(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/ninja/engine/Ia;->OooO00o:Lcom/ninja/engine/dx;

    .line 4
    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/gv;->OooOo0(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method
