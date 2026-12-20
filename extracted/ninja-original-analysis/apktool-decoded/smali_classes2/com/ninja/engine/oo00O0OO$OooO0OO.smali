.class public final Lcom/ninja/engine/oo00O0OO$OooO0OO;
.super Lcom/ninja/engine/Zw;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OOO00;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1"
    f = "Delay.kt"
    i = {
        0x0,
        0x0,
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x1
    }
    l = {
        0xde,
        0x163
    }
    m = "invokeSuspend"
    n = {
        "downstream",
        "values",
        "lastValue",
        "timeoutMillis",
        "downstream",
        "values",
        "lastValue",
        "timeoutMillis"
    }
    s = {
        "L$0",
        "L$1",
        "L$2",
        "L$3",
        "L$0",
        "L$1",
        "L$2",
        "L$3"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00O0OO;->OooO0o0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/oo000oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Zw;",
        "Lcom/ninja/engine/oo0OOO00<",
        "Lcom/ninja/engine/oO0o0O0;",
        "Lcom/ninja/engine/oo000oo0<",
        "-TT;>;",
        "Lcom/ninja/engine/oOo00OOO<",
        "-",
        "Lcom/ninja/engine/hE;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,348:1\n18#2:349\n18#2:351\n1#3:350\n199#4,11:352\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n*L\n219#1:349\n222#1:351\n229#1:352,11\n*E\n"
.end annotation


# instance fields
.field public OooOo:Ljava/lang/Object;

.field public OooOo0o:Ljava/lang/Object;

.field public synthetic OooOoO:Ljava/lang/Object;

.field public OooOoO0:I

.field public synthetic OooOoOO:Ljava/lang/Object;

.field public final synthetic OooOoo:Lcom/ninja/engine/oo000oO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOoo0:Lcom/ninja/engine/oo0OO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "TT;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;",
            "Ljava/lang/Long;",
            ">;",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oo00O0OO$OooO0OO;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoo0:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoo:Lcom/ninja/engine/oo000oO;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1, p3}, Lcom/ninja/engine/Zw;-><init>(ILcom/ninja/engine/oOo00OOO;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic OooOo0o(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oO0o0O0;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oo000oo0;

    .line 4
    .line 5
    check-cast p3, Lcom/ninja/engine/oOo00OOO;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/oo00O0OO$OooO0OO;->Oooo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final Oooo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
    .param p1    # Lcom/ninja/engine/oO0o0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0o0O0;",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00O0OO$OooO0OO;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoo0:Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoo:Lcom/ninja/engine/oo000oO;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p3}, Lcom/ninja/engine/oo00O0OO$OooO0OO;-><init>(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oOo00OOO;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoO:Ljava/lang/Object;

    .line 11
    .line 12
    iput-object p2, v0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoOO:Ljava/lang/Object;

    .line 13
    .line 14
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo00O0OO$OooO0OO;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoO0:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    if-eq v1, v3, :cond_2

    .line 13
    .line 14
    if-ne v1, v2, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOo:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, Lcom/ninja/engine/gl$OooO0oO;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOo0o:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, Lcom/ninja/engine/gl$OooO0oo;

    .line 23
    .line 24
    iget-object v5, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoOO:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v5, Lcom/ninja/engine/Vk;

    .line 27
    .line 28
    iget-object v6, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoO:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v6, Lcom/ninja/engine/oo000oo0;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    move-object v7, v6

    .line 36
    move-object v6, v5

    .line 37
    move-object v5, v1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 42
    .line 43
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOo:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v1, Lcom/ninja/engine/gl$OooO0oO;

    .line 50
    .line 51
    iget-object v5, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOo0o:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v5, Lcom/ninja/engine/gl$OooO0oo;

    .line 54
    .line 55
    iget-object v6, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoOO:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v6, Lcom/ninja/engine/Vk;

    .line 58
    .line 59
    iget-object v7, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoO:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v7, Lcom/ninja/engine/oo000oo0;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoO:Ljava/lang/Object;

    .line 71
    .line 72
    move-object v5, p1

    .line 73
    check-cast v5, Lcom/ninja/engine/oO0o0O0;

    .line 74
    .line 75
    iget-object p1, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoOO:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p1, Lcom/ninja/engine/oo000oo0;

    .line 78
    .line 79
    new-instance v8, Lcom/ninja/engine/oo00O0OO$OooO0OO$OooO0OO;

    .line 80
    .line 81
    iget-object v1, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoo:Lcom/ninja/engine/oo000oO;

    .line 82
    .line 83
    invoke-direct {v8, v1, v4}, Lcom/ninja/engine/oo00O0OO$OooO0OO$OooO0OO;-><init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oOo00OOO;)V

    .line 84
    .line 85
    .line 86
    const/4 v9, 0x3

    .line 87
    const/4 v10, 0x0

    .line 88
    const/4 v6, 0x0

    .line 89
    const/4 v7, 0x0

    .line 90
    invoke-static/range {v5 .. v10}, Lcom/ninja/engine/Nh;->OooO0oo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/Vk;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    new-instance v5, Lcom/ninja/engine/gl$OooO0oo;

    .line 95
    .line 96
    invoke-direct {v5}, Lcom/ninja/engine/gl$OooO0oo;-><init>()V

    .line 97
    .line 98
    .line 99
    move-object v7, p1

    .line 100
    move-object v6, v1

    .line 101
    :goto_0
    iget-object p1, v5, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 102
    .line 103
    sget-object v1, Lcom/ninja/engine/Ia;->OooO0OO:Lcom/ninja/engine/dx;

    .line 104
    .line 105
    if-eq p1, v1, :cond_b

    .line 106
    .line 107
    new-instance v1, Lcom/ninja/engine/gl$OooO0oO;

    .line 108
    .line 109
    invoke-direct {v1}, Lcom/ninja/engine/gl$OooO0oO;-><init>()V

    .line 110
    .line 111
    .line 112
    iget-object p1, v5, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 113
    .line 114
    if-eqz p1, :cond_7

    .line 115
    .line 116
    iget-object v8, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoo0:Lcom/ninja/engine/oo0OO00;

    .line 117
    .line 118
    sget-object v9, Lcom/ninja/engine/Ia;->OooO00o:Lcom/ninja/engine/dx;

    .line 119
    .line 120
    if-ne p1, v9, :cond_4

    .line 121
    .line 122
    move-object p1, v4

    .line 123
    :cond_4
    invoke-interface {v8, p1}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    check-cast p1, Ljava/lang/Number;

    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 130
    .line 131
    .line 132
    move-result-wide v10

    .line 133
    iput-wide v10, v1, Lcom/ninja/engine/gl$OooO0oO;->OooOOoo:J

    .line 134
    .line 135
    const-wide/16 v12, 0x0

    .line 136
    .line 137
    cmp-long p1, v10, v12

    .line 138
    .line 139
    if-ltz p1, :cond_8

    .line 140
    .line 141
    cmp-long p1, v10, v12

    .line 142
    .line 143
    if-nez p1, :cond_7

    .line 144
    .line 145
    iget-object p1, v5, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 146
    .line 147
    if-ne p1, v9, :cond_5

    .line 148
    .line 149
    move-object p1, v4

    .line 150
    :cond_5
    iput-object v7, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoO:Ljava/lang/Object;

    .line 151
    .line 152
    iput-object v6, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoOO:Ljava/lang/Object;

    .line 153
    .line 154
    iput-object v5, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOo0o:Ljava/lang/Object;

    .line 155
    .line 156
    iput-object v1, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOo:Ljava/lang/Object;

    .line 157
    .line 158
    iput v3, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoO0:I

    .line 159
    .line 160
    invoke-interface {v7, p1, p0}, Lcom/ninja/engine/oo000oo0;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    if-ne p1, v0, :cond_6

    .line 165
    .line 166
    return-object v0

    .line 167
    :cond_6
    :goto_1
    iput-object v4, v5, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 168
    .line 169
    :cond_7
    move-object p1, v1

    .line 170
    move-object v1, v5

    .line 171
    move-object v5, v6

    .line 172
    move-object v6, v7

    .line 173
    goto :goto_2

    .line 174
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 175
    .line 176
    const-string v0, "Debounce timeout should not be negative"

    .line 177
    .line 178
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw p1

    .line 186
    :goto_2
    iput-object v6, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoO:Ljava/lang/Object;

    .line 187
    .line 188
    iput-object v5, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoOO:Ljava/lang/Object;

    .line 189
    .line 190
    iput-object v1, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOo0o:Ljava/lang/Object;

    .line 191
    .line 192
    iput-object p1, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOo:Ljava/lang/Object;

    .line 193
    .line 194
    iput v2, p0, Lcom/ninja/engine/oo00O0OO$OooO0OO;->OooOoO0:I

    .line 195
    .line 196
    new-instance v7, Lcom/ninja/engine/Ip;

    .line 197
    .line 198
    invoke-direct {v7, p0}, Lcom/ninja/engine/Ip;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 199
    .line 200
    .line 201
    :try_start_0
    iget-object v8, v1, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 202
    .line 203
    if-eqz v8, :cond_9

    .line 204
    .line 205
    iget-wide v8, p1, Lcom/ninja/engine/gl$OooO0oO;->OooOOoo:J

    .line 206
    .line 207
    new-instance p1, Lcom/ninja/engine/oo00O0OO$OooO0OO$OooO00o;

    .line 208
    .line 209
    invoke-direct {p1, v6, v1, v4}, Lcom/ninja/engine/oo00O0OO$OooO0OO$OooO00o;-><init>(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/gl$OooO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 210
    .line 211
    .line 212
    invoke-interface {v7, v8, v9, p1}, Lcom/ninja/engine/Hp;->OooooOo(JLcom/ninja/engine/oo0OO00;)V

    .line 213
    .line 214
    .line 215
    goto :goto_3

    .line 216
    :catchall_0
    move-exception p1

    .line 217
    goto :goto_4

    .line 218
    :cond_9
    :goto_3
    invoke-interface {v5}, Lcom/ninja/engine/Vk;->OooOo0()Lcom/ninja/engine/Kp;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    new-instance v8, Lcom/ninja/engine/oo00O0OO$OooO0OO$OooO0O0;

    .line 223
    .line 224
    invoke-direct {v8, v1, v6, v4}, Lcom/ninja/engine/oo00O0OO$OooO0OO$OooO0O0;-><init>(Lcom/ninja/engine/gl$OooO0oo;Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)V

    .line 225
    .line 226
    .line 227
    invoke-interface {v7, p1, v8}, Lcom/ninja/engine/Hp;->OooO0oo(Lcom/ninja/engine/Kp;Lcom/ninja/engine/oo0OO0oo;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 228
    .line 229
    .line 230
    goto :goto_5

    .line 231
    :goto_4
    invoke-virtual {v7, p1}, Lcom/ninja/engine/Ip;->o0000o0O(Ljava/lang/Throwable;)V

    .line 232
    .line 233
    .line 234
    :goto_5
    invoke-virtual {v7}, Lcom/ninja/engine/Ip;->o0000o0()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    if-ne p1, v7, :cond_a

    .line 243
    .line 244
    invoke-static {p0}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 245
    .line 246
    .line 247
    :cond_a
    if-ne p1, v0, :cond_0

    .line 248
    .line 249
    return-object v0

    .line 250
    :cond_b
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 251
    .line 252
    return-object p1
.end method
