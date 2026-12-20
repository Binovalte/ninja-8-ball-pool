.class public Lcom/ninja/engine/ooOoO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/BF;


# static fields
.field public static final OooO00o:Lcom/ninja/engine/ooOoO0O0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/ooOoO0O0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/ooOoO0O0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/ooOoO0O0;->OooO00o:Lcom/ninja/engine/ooOoO0O0;

    .line 7
    .line 8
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


# virtual methods
.method public OooO0O0(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;Lcom/ninja/engine/oO0O0Oo0;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v0, p3, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    new-instance v2, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v3, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v4, Lcom/ninja/engine/bn$OooO00o;

    .line 22
    .line 23
    invoke-direct {v4}, Lcom/ninja/engine/bn$OooO00o;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    const/4 v6, 0x1

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    const/4 v9, 0x1

    .line 34
    :goto_0
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 35
    .line 36
    .line 37
    move-result v10

    .line 38
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v11

    .line 42
    if-ge v10, v11, :cond_7

    .line 43
    .line 44
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v8, :cond_2

    .line 49
    .line 50
    invoke-static {v5}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 51
    .line 52
    .line 53
    move-result v10

    .line 54
    if-nez v10, :cond_2

    .line 55
    .line 56
    sget-object v5, Lcom/ninja/engine/CF;->OooO00o:Lcom/ninja/engine/CF;

    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v8

    .line 62
    invoke-static {v8, p3}, Lcom/ninja/engine/ooOOOoo;->OooO0O0(Ljava/lang/String;Lcom/ninja/engine/oO0O0Oo0;)Lcom/ninja/engine/ooOOOoo;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    invoke-virtual {p3, v8}, Lcom/ninja/engine/oO0O0Oo0;->OooO00o(Lcom/ninja/engine/ooOOOoo;)Lcom/ninja/engine/oO0O0Oo0;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    invoke-virtual {v5, p1, p2, v8}, Lcom/ninja/engine/CF;->OooO00o(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;Lcom/ninja/engine/oO0O0Oo0;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    instance-of v8, v5, Lcom/ninja/engine/bn$OooO00o;

    .line 75
    .line 76
    if-eqz v8, :cond_0

    .line 77
    .line 78
    check-cast v5, Lcom/ninja/engine/bn$OooO00o;

    .line 79
    .line 80
    invoke-virtual {v4, v5}, Lcom/ninja/engine/bn$OooO00o;->OooO00o(Lcom/ninja/engine/bn$OooO00o;)V

    .line 81
    .line 82
    .line 83
    return-object v4

    .line 84
    :cond_0
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v3, v2, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    if-eqz v5, :cond_1

    .line 97
    .line 98
    iget-object p1, p3, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    invoke-virtual {v4, v2, p1}, Lcom/ninja/engine/bn$OooO00o;->OooO0O0(Ljava/lang/String;I)V

    .line 105
    .line 106
    .line 107
    return-object v4

    .line 108
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const/4 v8, 0x0

    .line 114
    goto :goto_1

    .line 115
    :cond_2
    const/16 v10, 0x2c

    .line 116
    .line 117
    if-ne v5, v10, :cond_3

    .line 118
    .line 119
    new-instance v2, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    const/4 v8, 0x0

    .line 125
    const/4 v9, 0x1

    .line 126
    goto :goto_1

    .line 127
    :cond_3
    const/16 v10, 0x3d

    .line 128
    .line 129
    if-ne v5, v10, :cond_4

    .line 130
    .line 131
    const/4 v8, 0x1

    .line 132
    const/4 v9, 0x0

    .line 133
    goto :goto_1

    .line 134
    :cond_4
    const/16 v10, 0x7d

    .line 135
    .line 136
    if-ne v5, v10, :cond_5

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_5
    if-eqz v9, :cond_6

    .line 140
    .line 141
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    :cond_6
    :goto_1
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    goto :goto_0

    .line 149
    :cond_7
    iget-object p2, p3, Lcom/ninja/engine/oO0O0Oo0;->OooO00o:Lcom/ninja/engine/ooOOOoo;

    .line 150
    .line 151
    invoke-virtual {p2}, Lcom/ninja/engine/ooOOOoo;->OooO0Oo()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {v4, p2, p1, v0}, Lcom/ninja/engine/bn$OooO00o;->OooOOO(Ljava/lang/String;Ljava/lang/String;I)V

    .line 160
    .line 161
    .line 162
    :goto_2
    invoke-virtual {v4}, Lcom/ninja/engine/bn$OooO00o;->OooO0o0()Z

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    if-eqz p1, :cond_8

    .line 167
    .line 168
    return-object v4

    .line 169
    :cond_8
    return-object v3
.end method

.method public OooO0Oo(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "{"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
