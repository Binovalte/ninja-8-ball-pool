.class public Lcom/ninja/engine/ooOOo00O;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/ooOOo00O;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/ooOOo00O;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/ooOOo00O;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/ooOOo00O;->OooO00o:Lcom/ninja/engine/ooOOo00O;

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
.method public OooO00o(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;Lcom/ninja/engine/oO0O0Oo0;)Lcom/ninja/engine/ooOOOoo;
    .locals 11

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    const/16 v4, 0x5b

    .line 17
    .line 18
    if-eq v1, v4, :cond_0

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    :goto_0
    if-nez v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    add-int/2addr v6, v2

    .line 34
    if-le v5, v6, :cond_1

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    add-int/2addr v5, v2

    .line 41
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-ne v5, v4, :cond_1

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/4 v4, 0x0

    .line 50
    :goto_1
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    const/4 v6, 0x0

    .line 55
    const/4 v7, 0x0

    .line 56
    const/4 v8, 0x0

    .line 57
    :goto_2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 58
    .line 59
    .line 60
    move-result v9

    .line 61
    if-ge v5, v9, :cond_d

    .line 62
    .line 63
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 64
    .line 65
    .line 66
    move-result v9

    .line 67
    invoke-static {v9}, Lcom/ninja/engine/O00000;->OooO00o(C)Z

    .line 68
    .line 69
    .line 70
    move-result v10

    .line 71
    if-eqz v10, :cond_3

    .line 72
    .line 73
    if-eqz v5, :cond_2

    .line 74
    .line 75
    add-int/lit8 v5, v5, -0x1

    .line 76
    .line 77
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    const/16 v10, 0x5c

    .line 82
    .line 83
    if-eq v5, v10, :cond_3

    .line 84
    .line 85
    :cond_2
    xor-int/lit8 v6, v6, 0x1

    .line 86
    .line 87
    :goto_3
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_3
    const/16 v5, 0xa

    .line 92
    .line 93
    if-ne v9, v5, :cond_4

    .line 94
    .line 95
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 96
    .line 97
    .line 98
    goto :goto_6

    .line 99
    :cond_4
    if-eqz v6, :cond_5

    .line 100
    .line 101
    :goto_4
    goto :goto_3

    .line 102
    :cond_5
    const/16 v5, 0x3d

    .line 103
    .line 104
    if-ne v9, v5, :cond_6

    .line 105
    .line 106
    if-eqz v1, :cond_6

    .line 107
    .line 108
    goto :goto_7

    .line 109
    :cond_6
    const/16 v5, 0x5d

    .line 110
    .line 111
    if-ne v9, v5, :cond_9

    .line 112
    .line 113
    if-nez v1, :cond_9

    .line 114
    .line 115
    if-eqz v4, :cond_7

    .line 116
    .line 117
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 118
    .line 119
    .line 120
    move-result v9

    .line 121
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 122
    .line 123
    .line 124
    move-result v10

    .line 125
    add-int/2addr v10, v2

    .line 126
    if-le v9, v10, :cond_c

    .line 127
    .line 128
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 129
    .line 130
    .line 131
    move-result v9

    .line 132
    add-int/2addr v9, v2

    .line 133
    invoke-virtual {p1, v9}, Ljava/lang/String;->charAt(I)C

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    if-ne v9, v5, :cond_c

    .line 138
    .line 139
    :cond_7
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    if-eqz v4, :cond_8

    .line 143
    .line 144
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    :cond_8
    const/4 v7, 0x1

    .line 148
    goto :goto_5

    .line 149
    :cond_9
    if-eqz v7, :cond_a

    .line 150
    .line 151
    const/16 v5, 0x23

    .line 152
    .line 153
    if-ne v9, v5, :cond_a

    .line 154
    .line 155
    const/4 v8, 0x1

    .line 156
    goto :goto_5

    .line 157
    :cond_a
    if-eqz v7, :cond_b

    .line 158
    .line 159
    invoke-static {v9}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    if-nez v5, :cond_b

    .line 164
    .line 165
    if-nez v8, :cond_b

    .line 166
    .line 167
    const/4 v2, 0x0

    .line 168
    goto :goto_7

    .line 169
    :cond_b
    if-nez v7, :cond_c

    .line 170
    .line 171
    goto :goto_4

    .line 172
    :cond_c
    :goto_5
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    goto :goto_2

    .line 177
    :cond_d
    :goto_6
    move v2, v7

    .line 178
    :goto_7
    if-nez v2, :cond_f

    .line 179
    .line 180
    iget-object p1, p3, Lcom/ninja/engine/oO0O0Oo0;->OooO0OO:Lcom/ninja/engine/bn$OooO00o;

    .line 181
    .line 182
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    iget-object p3, p3, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 187
    .line 188
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 189
    .line 190
    .line 191
    move-result p3

    .line 192
    if-eqz v1, :cond_e

    .line 193
    .line 194
    invoke-virtual {p1, p2, p3}, Lcom/ninja/engine/bn$OooO00o;->OooOOOO(Ljava/lang/String;I)V

    .line 195
    .line 196
    .line 197
    goto :goto_8

    .line 198
    :cond_e
    invoke-virtual {p1, p2, p3}, Lcom/ninja/engine/bn$OooO00o;->OooO0oO(Ljava/lang/String;I)V

    .line 199
    .line 200
    .line 201
    :goto_8
    sget-object p1, Lcom/ninja/engine/ooOOOoo;->OooO0OO:Lcom/ninja/engine/ooOOOoo;

    .line 202
    .line 203
    return-object p1

    .line 204
    :cond_f
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-static {p1, p3}, Lcom/ninja/engine/ooOOOoo;->OooO0O0(Ljava/lang/String;Lcom/ninja/engine/oO0O0Oo0;)Lcom/ninja/engine/ooOOOoo;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    return-object p1
.end method
