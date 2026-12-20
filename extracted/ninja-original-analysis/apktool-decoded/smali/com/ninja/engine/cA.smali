.class public Lcom/ninja/engine/cA;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(Ljava/lang/String;)Lcom/ninja/engine/bn;
    .locals 12

    .line 1
    new-instance v0, Lcom/ninja/engine/bn;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/bn;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    invoke-direct {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    move-object v8, v6

    .line 31
    move-object v9, v8

    .line 32
    const/4 v7, 0x0

    .line 33
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v10

    .line 37
    if-ge v4, v10, :cond_a

    .line 38
    .line 39
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    iget-object v10, v0, Lcom/ninja/engine/bn;->OooO00o:Lcom/ninja/engine/bn$OooO00o;

    .line 44
    .line 45
    invoke-virtual {v10}, Lcom/ninja/engine/bn$OooO00o;->OooO0o0()Z

    .line 46
    .line 47
    .line 48
    move-result v10

    .line 49
    if-eqz v10, :cond_1

    .line 50
    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :cond_1
    const/16 v10, 0x23

    .line 54
    .line 55
    if-ne v4, v10, :cond_2

    .line 56
    .line 57
    if-nez v7, :cond_2

    .line 58
    .line 59
    const/4 v7, 0x1

    .line 60
    goto/16 :goto_1

    .line 61
    .line 62
    :cond_2
    invoke-static {v4}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 63
    .line 64
    .line 65
    move-result v10

    .line 66
    if-nez v10, :cond_5

    .line 67
    .line 68
    if-nez v7, :cond_5

    .line 69
    .line 70
    if-nez v8, :cond_5

    .line 71
    .line 72
    sget-object v4, Lcom/ninja/engine/ooOOo00O;->OooO00o:Lcom/ninja/engine/ooOOo00O;

    .line 73
    .line 74
    new-instance v10, Lcom/ninja/engine/oO0O0Oo0;

    .line 75
    .line 76
    iget-object v11, v0, Lcom/ninja/engine/bn;->OooO00o:Lcom/ninja/engine/bn$OooO00o;

    .line 77
    .line 78
    invoke-direct {v10, v6, v2, v11}, Lcom/ninja/engine/oO0O0Oo0;-><init>(Lcom/ninja/engine/ooOOOoo;Ljava/util/concurrent/atomic/AtomicInteger;Lcom/ninja/engine/bn$OooO00o;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v4, p0, v1, v10}, Lcom/ninja/engine/ooOOo00O;->OooO00o(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;Lcom/ninja/engine/oO0O0Oo0;)Lcom/ninja/engine/ooOOOoo;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    sget-object v10, Lcom/ninja/engine/ooOOOoo;->OooO0OO:Lcom/ninja/engine/ooOOOoo;

    .line 86
    .line 87
    if-eq v4, v10, :cond_9

    .line 88
    .line 89
    invoke-virtual {v4}, Lcom/ninja/engine/ooOOOoo;->OooO0o0()Z

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    if-eqz v10, :cond_3

    .line 94
    .line 95
    move-object v8, v4

    .line 96
    goto/16 :goto_1

    .line 97
    .line 98
    :cond_3
    invoke-virtual {v4}, Lcom/ninja/engine/ooOOOoo;->OooO0o()Z

    .line 99
    .line 100
    .line 101
    move-result v10

    .line 102
    if-eqz v10, :cond_4

    .line 103
    .line 104
    invoke-virtual {v0, v4, v2}, Lcom/ninja/engine/bn;->OooO0oO(Lcom/ninja/engine/ooOOOoo;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_4
    invoke-virtual {v4}, Lcom/ninja/engine/ooOOOoo;->OooO0oO()Z

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    if-eqz v10, :cond_9

    .line 113
    .line 114
    invoke-virtual {v0, v4, v2}, Lcom/ninja/engine/bn;->OooO0o(Lcom/ninja/engine/ooOOOoo;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_5
    const/16 v10, 0xa

    .line 119
    .line 120
    if-ne v4, v10, :cond_6

    .line 121
    .line 122
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 123
    .line 124
    .line 125
    move-object v8, v6

    .line 126
    move-object v9, v8

    .line 127
    const/4 v7, 0x0

    .line 128
    goto :goto_1

    .line 129
    :cond_6
    if-nez v7, :cond_8

    .line 130
    .line 131
    if-eqz v8, :cond_8

    .line 132
    .line 133
    invoke-virtual {v8}, Lcom/ninja/engine/ooOOOoo;->OooO0o0()Z

    .line 134
    .line 135
    .line 136
    move-result v10

    .line 137
    if-eqz v10, :cond_8

    .line 138
    .line 139
    if-nez v9, :cond_8

    .line 140
    .line 141
    invoke-static {v4}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 142
    .line 143
    .line 144
    move-result v10

    .line 145
    if-nez v10, :cond_8

    .line 146
    .line 147
    sget-object v4, Lcom/ninja/engine/CF;->OooO00o:Lcom/ninja/engine/CF;

    .line 148
    .line 149
    new-instance v9, Lcom/ninja/engine/oO0O0Oo0;

    .line 150
    .line 151
    iget-object v10, v0, Lcom/ninja/engine/bn;->OooO00o:Lcom/ninja/engine/bn$OooO00o;

    .line 152
    .line 153
    invoke-direct {v9, v8, v2, v10}, Lcom/ninja/engine/oO0O0Oo0;-><init>(Lcom/ninja/engine/ooOOOoo;Ljava/util/concurrent/atomic/AtomicInteger;Lcom/ninja/engine/bn$OooO00o;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v4, p0, v1, v9}, Lcom/ninja/engine/CF;->OooO00o(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;Lcom/ninja/engine/oO0O0Oo0;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    instance-of v4, v9, Lcom/ninja/engine/bn$OooO00o;

    .line 161
    .line 162
    if-eqz v4, :cond_7

    .line 163
    .line 164
    iget-object v4, v0, Lcom/ninja/engine/bn;->OooO00o:Lcom/ninja/engine/bn$OooO00o;

    .line 165
    .line 166
    move-object v10, v9

    .line 167
    check-cast v10, Lcom/ninja/engine/bn$OooO00o;

    .line 168
    .line 169
    invoke-virtual {v4, v10}, Lcom/ninja/engine/bn$OooO00o;->OooO00o(Lcom/ninja/engine/bn$OooO00o;)V

    .line 170
    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_7
    invoke-virtual {v8}, Lcom/ninja/engine/ooOOOoo;->OooO0Oo()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    invoke-virtual {v0, v4, v9, v2}, Lcom/ninja/engine/bn;->OooO00o(Ljava/lang/String;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 178
    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_8
    if-eqz v9, :cond_9

    .line 182
    .line 183
    if-nez v7, :cond_9

    .line 184
    .line 185
    invoke-static {v4}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 186
    .line 187
    .line 188
    move-result v10

    .line 189
    if-nez v10, :cond_9

    .line 190
    .line 191
    iget-object v10, v0, Lcom/ninja/engine/bn;->OooO00o:Lcom/ninja/engine/bn$OooO00o;

    .line 192
    .line 193
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 194
    .line 195
    .line 196
    move-result v11

    .line 197
    invoke-virtual {v10, v8, v4, v11}, Lcom/ninja/engine/bn$OooO00o;->OooOO0(Lcom/ninja/engine/ooOOOoo;CI)V

    .line 198
    .line 199
    .line 200
    :cond_9
    :goto_1
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 201
    .line 202
    .line 203
    move-result v4

    .line 204
    goto/16 :goto_0

    .line 205
    .line 206
    :cond_a
    :goto_2
    return-object v0
.end method
