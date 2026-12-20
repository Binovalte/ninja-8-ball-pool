.class public Lcom/ninja/engine/ooOOOoo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ooOOOoo$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0OO:Lcom/ninja/engine/ooOOOoo;

.field public static final OooO0Oo:Ljava/lang/String; = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890_-"


# instance fields
.field public final OooO00o:Ljava/lang/String;

.field public final OooO0O0:Lcom/ninja/engine/ooOOOoo$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/ooOOOoo;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/ooOOOoo;-><init>(Ljava/lang/String;Lcom/ninja/engine/ooOOOoo$OooO00o;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/ninja/engine/ooOOOoo;->OooO0OO:Lcom/ninja/engine/ooOOOoo;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/ninja/engine/ooOOOoo$OooO00o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/ooOOOoo;->OooO00o:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/ooOOOoo;->OooO0O0:Lcom/ninja/engine/ooOOOoo$OooO00o;

    .line 7
    .line 8
    return-void
.end method

.method public static OooO(Ljava/lang/String;Lcom/ninja/engine/oO0O0Oo0;)Z
    .locals 12

    .line 1
    const-string v0, "]"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    sub-int/2addr v1, v2

    .line 13
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/16 v4, 0x2e

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eq v3, v4, :cond_0

    .line 35
    .line 36
    const-string v3, "."

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    :cond_0
    const/4 v0, 0x0

    .line 45
    :cond_1
    if-nez v0, :cond_2

    .line 46
    .line 47
    iget-object v0, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0OO:Lcom/ninja/engine/bn$OooO00o;

    .line 48
    .line 49
    iget-object p1, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/bn$OooO00o;->OooO0oo(Ljava/lang/String;I)V

    .line 56
    .line 57
    .line 58
    return v5

    .line 59
    :cond_2
    const/4 v3, 0x0

    .line 60
    const/4 v6, 0x0

    .line 61
    const/4 v7, 0x1

    .line 62
    const/4 v8, 0x0

    .line 63
    const/4 v9, 0x1

    .line 64
    :goto_0
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    if-ge v3, v10, :cond_d

    .line 69
    .line 70
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    if-nez v0, :cond_3

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_3
    invoke-static {v10}, Lcom/ninja/engine/O00000;->OooO00o(C)Z

    .line 78
    .line 79
    .line 80
    move-result v11

    .line 81
    if-eqz v11, :cond_7

    .line 82
    .line 83
    if-nez v7, :cond_5

    .line 84
    .line 85
    :cond_4
    const/4 v0, 0x0

    .line 86
    goto :goto_3

    .line 87
    :cond_5
    if-eqz v6, :cond_6

    .line 88
    .line 89
    add-int/lit8 v10, v3, -0x1

    .line 90
    .line 91
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 92
    .line 93
    .line 94
    move-result v10

    .line 95
    const/16 v11, 0x5c

    .line 96
    .line 97
    if-eq v10, v11, :cond_6

    .line 98
    .line 99
    const/4 v7, 0x0

    .line 100
    :goto_1
    const/4 v8, 0x1

    .line 101
    const/4 v9, 0x0

    .line 102
    goto :goto_3

    .line 103
    :cond_6
    if-nez v6, :cond_c

    .line 104
    .line 105
    const/4 v6, 0x1

    .line 106
    const/4 v7, 0x1

    .line 107
    goto :goto_3

    .line 108
    :cond_7
    if-eqz v6, :cond_8

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_8
    if-ne v10, v4, :cond_a

    .line 112
    .line 113
    if-eqz v8, :cond_9

    .line 114
    .line 115
    const/4 v7, 0x1

    .line 116
    const/4 v8, 0x0

    .line 117
    :goto_2
    const/4 v9, 0x1

    .line 118
    goto :goto_3

    .line 119
    :cond_9
    iget-object v0, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0OO:Lcom/ninja/engine/bn$OooO00o;

    .line 120
    .line 121
    iget-object p1, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 122
    .line 123
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/bn$OooO00o;->OooO0Oo(Ljava/lang/String;I)V

    .line 128
    .line 129
    .line 130
    return v5

    .line 131
    :cond_a
    invoke-static {v10}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 132
    .line 133
    .line 134
    move-result v11

    .line 135
    if-eqz v11, :cond_b

    .line 136
    .line 137
    add-int/lit8 v10, v3, -0x1

    .line 138
    .line 139
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    invoke-static {v10}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 144
    .line 145
    .line 146
    move-result v11

    .line 147
    if-nez v11, :cond_c

    .line 148
    .line 149
    if-eq v10, v4, :cond_c

    .line 150
    .line 151
    const/4 v7, 0x1

    .line 152
    goto :goto_1

    .line 153
    :cond_b
    if-eqz v9, :cond_4

    .line 154
    .line 155
    const-string v11, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890_-"

    .line 156
    .line 157
    invoke-virtual {v11, v10}, Ljava/lang/String;->indexOf(I)I

    .line 158
    .line 159
    .line 160
    move-result v10

    .line 161
    const/4 v11, -0x1

    .line 162
    if-le v10, v11, :cond_4

    .line 163
    .line 164
    const/4 v7, 0x0

    .line 165
    const/4 v8, 0x1

    .line 166
    goto :goto_2

    .line 167
    :cond_c
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_d
    :goto_4
    if-nez v0, :cond_e

    .line 171
    .line 172
    iget-object v0, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0OO:Lcom/ninja/engine/bn$OooO00o;

    .line 173
    .line 174
    iget-object p1, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 175
    .line 176
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/bn$OooO00o;->OooO0oo(Ljava/lang/String;I)V

    .line 181
    .line 182
    .line 183
    return v5

    .line 184
    :cond_e
    return v2
.end method

.method public static OooO00o(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-ge v1, v3, :cond_4

    .line 13
    .line 14
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/16 v4, 0x22

    .line 19
    .line 20
    if-ne v3, v4, :cond_1

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    add-int/lit8 v5, v1, -0x1

    .line 25
    .line 26
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    const/16 v6, 0x5c

    .line 31
    .line 32
    if-eq v5, v6, :cond_1

    .line 33
    .line 34
    :cond_0
    xor-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    if-nez v2, :cond_2

    .line 41
    .line 42
    invoke-static {v3}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-nez v4, :cond_3

    .line 47
    .line 48
    :cond_2
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_4
    sget-object p0, Lcom/ninja/engine/ew;->OooO00o:Lcom/ninja/engine/ew;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p0, v0}, Lcom/ninja/engine/ew;->OooO0oo(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method

.method public static OooO0O0(Ljava/lang/String;Lcom/ninja/engine/oO0O0Oo0;)Lcom/ninja/engine/ooOOOoo;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "[["

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/ninja/engine/ooOOOoo$OooO00o;->OooOo0:Lcom/ninja/engine/ooOOOoo$OooO00o;

    .line 14
    .line 15
    invoke-static {p0, p1}, Lcom/ninja/engine/ooOOOoo;->OooOO0(Ljava/lang/String;Lcom/ninja/engine/oO0O0Oo0;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-string v0, "["

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    sget-object v0, Lcom/ninja/engine/ooOOOoo$OooO00o;->OooOo00:Lcom/ninja/engine/ooOOOoo$OooO00o;

    .line 29
    .line 30
    invoke-static {p0, p1}, Lcom/ninja/engine/ooOOOoo;->OooO(Ljava/lang/String;Lcom/ninja/engine/oO0O0Oo0;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    sget-object v0, Lcom/ninja/engine/ooOOOoo$OooO00o;->OooOOoo:Lcom/ninja/engine/ooOOOoo$OooO00o;

    .line 36
    .line 37
    invoke-static {p0, p1}, Lcom/ninja/engine/ooOOOoo;->OooO0oo(Ljava/lang/String;Lcom/ninja/engine/oO0O0Oo0;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    :goto_0
    if-nez p1, :cond_2

    .line 42
    .line 43
    sget-object p0, Lcom/ninja/engine/ooOOOoo;->OooO0OO:Lcom/ninja/engine/ooOOOoo;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    new-instance p1, Lcom/ninja/engine/ooOOOoo;

    .line 47
    .line 48
    invoke-static {p0}, Lcom/ninja/engine/ooOOOoo;->OooO00o(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-direct {p1, p0, v0}, Lcom/ninja/engine/ooOOOoo;-><init>(Ljava/lang/String;Lcom/ninja/engine/ooOOOoo$OooO00o;)V

    .line 53
    .line 54
    .line 55
    return-object p1
.end method

.method public static OooO0oo(Ljava/lang/String;Lcom/ninja/engine/oO0O0Oo0;)Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    :goto_0
    iget-object v0, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0OO:Lcom/ninja/engine/bn$OooO00o;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/bn$OooO00o;->OooO0oO(Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    return v1

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-ge v0, v3, :cond_5

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/16 v4, 0x22

    .line 37
    .line 38
    if-ne v3, v4, :cond_3

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    add-int/lit8 v4, v0, -0x1

    .line 43
    .line 44
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    const/16 v5, 0x5c

    .line 49
    .line 50
    if-eq v4, v5, :cond_3

    .line 51
    .line 52
    :cond_1
    if-nez v2, :cond_2

    .line 53
    .line 54
    if-lez v0, :cond_2

    .line 55
    .line 56
    add-int/lit8 v3, v0, -0x1

    .line 57
    .line 58
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    const/16 v4, 0x2e

    .line 63
    .line 64
    if-eq v3, v4, :cond_2

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    xor-int/lit8 v2, v2, 0x1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    if-nez v2, :cond_4

    .line 71
    .line 72
    const-string v4, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890_-"

    .line 73
    .line 74
    invoke-virtual {v4, v3}, Ljava/lang/String;->indexOf(I)I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    const/4 v4, -0x1

    .line 79
    if-ne v3, v4, :cond_4

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_4
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_5
    const/4 p0, 0x1

    .line 86
    return p0
.end method

.method public static OooOO0(Ljava/lang/String;Lcom/ninja/engine/oO0O0Oo0;)Z
    .locals 13

    .line 1
    const-string v0, "]]"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x2

    .line 12
    sub-int/2addr v1, v2

    .line 13
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/16 v3, 0x2e

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eq v2, v3, :cond_0

    .line 35
    .line 36
    const-string v2, "."

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    :cond_0
    const/4 v0, 0x0

    .line 45
    :cond_1
    if-nez v0, :cond_2

    .line 46
    .line 47
    iget-object v0, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0OO:Lcom/ninja/engine/bn$OooO00o;

    .line 48
    .line 49
    iget-object p1, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/bn$OooO00o;->OooO(Ljava/lang/String;I)V

    .line 56
    .line 57
    .line 58
    return v4

    .line 59
    :cond_2
    const/4 v2, 0x1

    .line 60
    const/4 v5, 0x0

    .line 61
    const/4 v6, 0x0

    .line 62
    const/4 v7, 0x1

    .line 63
    const/4 v8, 0x0

    .line 64
    const/4 v9, 0x1

    .line 65
    :goto_0
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 66
    .line 67
    .line 68
    move-result v10

    .line 69
    if-ge v5, v10, :cond_d

    .line 70
    .line 71
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    if-nez v0, :cond_3

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_3
    const/16 v11, 0x22

    .line 79
    .line 80
    if-ne v10, v11, :cond_7

    .line 81
    .line 82
    if-nez v7, :cond_5

    .line 83
    .line 84
    :cond_4
    const/4 v0, 0x0

    .line 85
    goto :goto_3

    .line 86
    :cond_5
    if-eqz v6, :cond_6

    .line 87
    .line 88
    add-int/lit8 v10, v5, -0x1

    .line 89
    .line 90
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 91
    .line 92
    .line 93
    move-result v10

    .line 94
    const/16 v11, 0x5c

    .line 95
    .line 96
    if-eq v10, v11, :cond_6

    .line 97
    .line 98
    const/4 v7, 0x0

    .line 99
    :goto_1
    const/4 v8, 0x1

    .line 100
    const/4 v9, 0x0

    .line 101
    goto :goto_3

    .line 102
    :cond_6
    if-nez v6, :cond_c

    .line 103
    .line 104
    const/4 v6, 0x1

    .line 105
    const/4 v7, 0x1

    .line 106
    goto :goto_3

    .line 107
    :cond_7
    if-eqz v6, :cond_8

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_8
    if-ne v10, v3, :cond_a

    .line 111
    .line 112
    if-eqz v8, :cond_9

    .line 113
    .line 114
    const/4 v7, 0x1

    .line 115
    const/4 v8, 0x0

    .line 116
    :goto_2
    const/4 v9, 0x1

    .line 117
    goto :goto_3

    .line 118
    :cond_9
    iget-object v0, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0OO:Lcom/ninja/engine/bn$OooO00o;

    .line 119
    .line 120
    iget-object p1, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 121
    .line 122
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/bn$OooO00o;->OooO0Oo(Ljava/lang/String;I)V

    .line 127
    .line 128
    .line 129
    return v4

    .line 130
    :cond_a
    invoke-static {v10}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 131
    .line 132
    .line 133
    move-result v12

    .line 134
    if-eqz v12, :cond_b

    .line 135
    .line 136
    add-int/lit8 v10, v5, -0x1

    .line 137
    .line 138
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 139
    .line 140
    .line 141
    move-result v10

    .line 142
    invoke-static {v10}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 143
    .line 144
    .line 145
    move-result v12

    .line 146
    if-nez v12, :cond_c

    .line 147
    .line 148
    if-eq v10, v3, :cond_c

    .line 149
    .line 150
    if-eq v10, v11, :cond_c

    .line 151
    .line 152
    const/4 v7, 0x1

    .line 153
    goto :goto_1

    .line 154
    :cond_b
    if-eqz v9, :cond_4

    .line 155
    .line 156
    const-string v11, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890_-"

    .line 157
    .line 158
    invoke-virtual {v11, v10}, Ljava/lang/String;->indexOf(I)I

    .line 159
    .line 160
    .line 161
    move-result v10

    .line 162
    const/4 v11, -0x1

    .line 163
    if-le v10, v11, :cond_4

    .line 164
    .line 165
    const/4 v7, 0x0

    .line 166
    const/4 v8, 0x1

    .line 167
    goto :goto_2

    .line 168
    :cond_c
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 169
    .line 170
    goto :goto_0

    .line 171
    :cond_d
    :goto_4
    if-nez v0, :cond_e

    .line 172
    .line 173
    iget-object v0, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0OO:Lcom/ninja/engine/bn$OooO00o;

    .line 174
    .line 175
    iget-object p1, p1, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 176
    .line 177
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/bn$OooO00o;->OooO(Ljava/lang/String;I)V

    .line 182
    .line 183
    .line 184
    return v4

    .line 185
    :cond_e
    return v2
.end method


# virtual methods
.method public OooO0OO()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooOOOoo;->OooO0o0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/ooOOOoo;->OooO00o:Ljava/lang/String;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/ooOOOoo;->OooO0o()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/ooOOOoo;->OooO00o:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x1

    .line 23
    :goto_0
    sub-int/2addr v1, v2

    .line 24
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0

    .line 29
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/ooOOOoo;->OooO00o:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    const/4 v2, 0x2

    .line 36
    goto :goto_0
.end method

.method public OooO0Oo()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOOoo;->OooO00o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOOoo;->OooO0O0:Lcom/ninja/engine/ooOOOoo$OooO00o;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/ooOOOoo$OooO00o;->OooOo00:Lcom/ninja/engine/ooOOOoo$OooO00o;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooO0o0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOOoo;->OooO0O0:Lcom/ninja/engine/ooOOOoo$OooO00o;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/ooOOOoo$OooO00o;->OooOOoo:Lcom/ninja/engine/ooOOOoo$OooO00o;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooO0oO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOOoo;->OooO0O0:Lcom/ninja/engine/ooOOOoo$OooO00o;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/ooOOOoo$OooO00o;->OooOo0:Lcom/ninja/engine/ooOOOoo$OooO00o;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method
