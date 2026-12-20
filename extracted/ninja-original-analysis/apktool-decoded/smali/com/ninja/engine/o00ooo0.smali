.class public Lcom/ninja/engine/o00ooo0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o00ooooO$OooO00o;


# static fields
.field public static final OooOO0o:Z = false

.field public static OooOOO:F = 0.001f

.field public static final OooOOO0:I = -0x1


# instance fields
.field public OooO:I

.field public OooO00o:I

.field public final OooO0O0:Lcom/ninja/engine/o00ooooO;

.field public final OooO0OO:Lcom/ninja/engine/o0o0000;

.field public OooO0Oo:I

.field public OooO0o:[I

.field public OooO0o0:Lcom/ninja/engine/bu;

.field public OooO0oO:[I

.field public OooO0oo:[F

.field public OooOO0:I

.field public OooOO0O:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/o00ooooO;Lcom/ninja/engine/o0o0000;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 6
    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    iput v1, p0, Lcom/ninja/engine/o00ooo0;->OooO0Oo:I

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    iput-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0o0:Lcom/ninja/engine/bu;

    .line 13
    .line 14
    new-array v2, v1, [I

    .line 15
    .line 16
    iput-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 17
    .line 18
    new-array v2, v1, [I

    .line 19
    .line 20
    iput-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 21
    .line 22
    new-array v1, v1, [F

    .line 23
    .line 24
    iput-object v1, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 25
    .line 26
    const/4 v1, -0x1

    .line 27
    iput v1, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 28
    .line 29
    iput v1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 30
    .line 31
    iput-boolean v0, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 32
    .line 33
    iput-object p1, p0, Lcom/ninja/engine/o00ooo0;->OooO0O0:Lcom/ninja/engine/o00ooooO;

    .line 34
    .line 35
    iput-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0OO:Lcom/ninja/engine/o0o0000;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public OooO(I)Lcom/ninja/engine/bu;
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    const/4 v2, -0x1

    .line 5
    if-eq v0, v2, :cond_1

    .line 6
    .line 7
    iget v2, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 8
    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    if-ne v1, p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/ninja/engine/o00ooo0;->OooO0OO:Lcom/ninja/engine/o0o0000;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/ninja/engine/o0o0000;->OooO0Oo:[Lcom/ninja/engine/bu;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 18
    .line 19
    aget v0, v1, v0

    .line 20
    .line 21
    aget-object p1, p1, v0

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 25
    .line 26
    aget v0, v2, v0

    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    return-object p1
.end method

.method public OooO00o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0O0(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 2
    .line 3
    aget p1, v0, p1

    .line 4
    .line 5
    return p1
.end method

.method public final OooO0OO(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 2
    .line 3
    aget p1, v0, p1

    .line 4
    .line 5
    return p1
.end method

.method public OooO0Oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o(Lcom/ninja/engine/o00ooooO;Z)F
    .locals 5

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/o00ooooO;->OooO00o:Lcom/ninja/engine/bu;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o00ooo0;->OooOOO0(Lcom/ninja/engine/bu;)F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p1, Lcom/ninja/engine/o00ooooO;->OooO00o:Lcom/ninja/engine/bu;

    .line 8
    .line 9
    invoke-virtual {p0, v1, p2}, Lcom/ninja/engine/o00ooo0;->OooOOO(Lcom/ninja/engine/bu;Z)F

    .line 10
    .line 11
    .line 12
    iget-object p1, p1, Lcom/ninja/engine/o00ooooO;->OooO0o0:Lcom/ninja/engine/o00ooooO$OooO00o;

    .line 13
    .line 14
    invoke-interface {p1}, Lcom/ninja/engine/o00ooooO$OooO00o;->OooO0Oo()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    :goto_0
    if-ge v2, v1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1, v2}, Lcom/ninja/engine/o00ooooO$OooO00o;->OooO(I)Lcom/ninja/engine/bu;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-interface {p1, v3}, Lcom/ninja/engine/o00ooooO$OooO00o;->OooOOO0(Lcom/ninja/engine/bu;)F

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    mul-float v4, v4, v0

    .line 30
    .line 31
    invoke-virtual {p0, v3, v4, p2}, Lcom/ninja/engine/o00ooo0;->OooO0oo(Lcom/ninja/engine/bu;FZ)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return v0
.end method

.method public OooO0o0()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 2
    .line 3
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 4
    .line 5
    const-string v2, "{ "

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o00ooo0;->OooO(I)Lcom/ninja/engine/bu;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 21
    .line 22
    new-instance v4, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, " = "

    .line 31
    .line 32
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o00ooo0;->OooOO0o(I)F

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v2, " "

    .line 43
    .line 44
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v3, v2}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 58
    .line 59
    const-string v1, " }"

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final OooO0oO(Lcom/ninja/engine/bu;F)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    cmpl-float v0, p2, v0

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/o00ooo0;->OooOOO(Lcom/ninja/engine/bu;Z)F

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, -0x1

    .line 15
    if-ne v0, v3, :cond_2

    .line 16
    .line 17
    iput v2, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 20
    .line 21
    aput p2, v0, v2

    .line 22
    .line 23
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 24
    .line 25
    iget v0, p1, Lcom/ninja/engine/bu;->OooOo0:I

    .line 26
    .line 27
    aput v0, p2, v2

    .line 28
    .line 29
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 30
    .line 31
    aput v3, p2, v2

    .line 32
    .line 33
    iget p2, p1, Lcom/ninja/engine/bu;->OooOooo:I

    .line 34
    .line 35
    add-int/2addr p2, v1

    .line 36
    iput p2, p1, Lcom/ninja/engine/bu;->OooOooo:I

    .line 37
    .line 38
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0O0:Lcom/ninja/engine/o00ooooO;

    .line 39
    .line 40
    invoke-virtual {p1, p2}, Lcom/ninja/engine/bu;->OooO0OO(Lcom/ninja/engine/o00ooooO;)V

    .line 41
    .line 42
    .line 43
    iget p1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 44
    .line 45
    add-int/2addr p1, v1

    .line 46
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 47
    .line 48
    iget-boolean p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 49
    .line 50
    if-nez p1, :cond_1

    .line 51
    .line 52
    iget p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 53
    .line 54
    add-int/2addr p1, v1

    .line 55
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 56
    .line 57
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 58
    .line 59
    array-length v0, p2

    .line 60
    if-lt p1, v0, :cond_1

    .line 61
    .line 62
    iput-boolean v1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 63
    .line 64
    array-length p1, p2

    .line 65
    sub-int/2addr p1, v1

    .line 66
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 67
    .line 68
    :cond_1
    return-void

    .line 69
    :cond_2
    const/4 v4, 0x0

    .line 70
    const/4 v5, -0x1

    .line 71
    :goto_0
    if-eq v0, v3, :cond_5

    .line 72
    .line 73
    iget v6, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 74
    .line 75
    if-ge v4, v6, :cond_5

    .line 76
    .line 77
    iget-object v6, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 78
    .line 79
    aget v6, v6, v0

    .line 80
    .line 81
    iget v7, p1, Lcom/ninja/engine/bu;->OooOo0:I

    .line 82
    .line 83
    if-ne v6, v7, :cond_3

    .line 84
    .line 85
    iget-object p1, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 86
    .line 87
    aput p2, p1, v0

    .line 88
    .line 89
    return-void

    .line 90
    :cond_3
    if-ge v6, v7, :cond_4

    .line 91
    .line 92
    move v5, v0

    .line 93
    :cond_4
    iget-object v6, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 94
    .line 95
    aget v0, v6, v0

    .line 96
    .line 97
    add-int/lit8 v4, v4, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_5
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 101
    .line 102
    add-int/lit8 v4, v0, 0x1

    .line 103
    .line 104
    iget-boolean v6, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 105
    .line 106
    if-eqz v6, :cond_7

    .line 107
    .line 108
    iget-object v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 109
    .line 110
    aget v6, v4, v0

    .line 111
    .line 112
    if-ne v6, v3, :cond_6

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_6
    array-length v0, v4

    .line 116
    goto :goto_1

    .line 117
    :cond_7
    move v0, v4

    .line 118
    :goto_1
    iget-object v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 119
    .line 120
    array-length v6, v4

    .line 121
    if-lt v0, v6, :cond_9

    .line 122
    .line 123
    iget v6, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 124
    .line 125
    array-length v4, v4

    .line 126
    if-ge v6, v4, :cond_9

    .line 127
    .line 128
    const/4 v4, 0x0

    .line 129
    :goto_2
    iget-object v6, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 130
    .line 131
    array-length v7, v6

    .line 132
    if-ge v4, v7, :cond_9

    .line 133
    .line 134
    aget v6, v6, v4

    .line 135
    .line 136
    if-ne v6, v3, :cond_8

    .line 137
    .line 138
    move v0, v4

    .line 139
    goto :goto_3

    .line 140
    :cond_8
    add-int/lit8 v4, v4, 0x1

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_9
    :goto_3
    iget-object v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 144
    .line 145
    array-length v6, v4

    .line 146
    if-lt v0, v6, :cond_a

    .line 147
    .line 148
    array-length v0, v4

    .line 149
    iget v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0Oo:I

    .line 150
    .line 151
    mul-int/lit8 v4, v4, 0x2

    .line 152
    .line 153
    iput v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0Oo:I

    .line 154
    .line 155
    iput-boolean v2, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 156
    .line 157
    add-int/lit8 v2, v0, -0x1

    .line 158
    .line 159
    iput v2, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 160
    .line 161
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 162
    .line 163
    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    iput-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 168
    .line 169
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 170
    .line 171
    iget v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0Oo:I

    .line 172
    .line 173
    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([II)[I

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    iput-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 178
    .line 179
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 180
    .line 181
    iget v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0Oo:I

    .line 182
    .line 183
    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([II)[I

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    iput-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 188
    .line 189
    :cond_a
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 190
    .line 191
    iget v4, p1, Lcom/ninja/engine/bu;->OooOo0:I

    .line 192
    .line 193
    aput v4, v2, v0

    .line 194
    .line 195
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 196
    .line 197
    aput p2, v2, v0

    .line 198
    .line 199
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 200
    .line 201
    if-eq v5, v3, :cond_b

    .line 202
    .line 203
    aget v2, p2, v5

    .line 204
    .line 205
    aput v2, p2, v0

    .line 206
    .line 207
    aput v0, p2, v5

    .line 208
    .line 209
    goto :goto_4

    .line 210
    :cond_b
    iget v2, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 211
    .line 212
    aput v2, p2, v0

    .line 213
    .line 214
    iput v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 215
    .line 216
    :goto_4
    iget p2, p1, Lcom/ninja/engine/bu;->OooOooo:I

    .line 217
    .line 218
    add-int/2addr p2, v1

    .line 219
    iput p2, p1, Lcom/ninja/engine/bu;->OooOooo:I

    .line 220
    .line 221
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0O0:Lcom/ninja/engine/o00ooooO;

    .line 222
    .line 223
    invoke-virtual {p1, p2}, Lcom/ninja/engine/bu;->OooO0OO(Lcom/ninja/engine/o00ooooO;)V

    .line 224
    .line 225
    .line 226
    iget p1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 227
    .line 228
    add-int/2addr p1, v1

    .line 229
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 230
    .line 231
    iget-boolean p2, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 232
    .line 233
    if-nez p2, :cond_c

    .line 234
    .line 235
    iget p2, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 236
    .line 237
    add-int/2addr p2, v1

    .line 238
    iput p2, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 239
    .line 240
    :cond_c
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 241
    .line 242
    array-length v0, p2

    .line 243
    if-lt p1, v0, :cond_d

    .line 244
    .line 245
    iput-boolean v1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 246
    .line 247
    :cond_d
    iget p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 248
    .line 249
    array-length v0, p2

    .line 250
    if-lt p1, v0, :cond_e

    .line 251
    .line 252
    iput-boolean v1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 253
    .line 254
    array-length p1, p2

    .line 255
    sub-int/2addr p1, v1

    .line 256
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 257
    .line 258
    :cond_e
    return-void
.end method

.method public OooO0oo(Lcom/ninja/engine/bu;FZ)V
    .locals 8

    .line 1
    sget v0, Lcom/ninja/engine/o00ooo0;->OooOOO:F

    .line 2
    .line 3
    neg-float v1, v0

    .line 4
    cmpl-float v1, p2, v1

    .line 5
    .line 6
    if-lez v1, :cond_0

    .line 7
    .line 8
    cmpg-float v0, p2, v0

    .line 9
    .line 10
    if-gez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, -0x1

    .line 17
    const/4 v3, 0x1

    .line 18
    if-ne v0, v2, :cond_2

    .line 19
    .line 20
    iput v1, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 21
    .line 22
    iget-object p3, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 23
    .line 24
    aput p2, p3, v1

    .line 25
    .line 26
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 27
    .line 28
    iget p3, p1, Lcom/ninja/engine/bu;->OooOo0:I

    .line 29
    .line 30
    aput p3, p2, v1

    .line 31
    .line 32
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 33
    .line 34
    aput v2, p2, v1

    .line 35
    .line 36
    iget p2, p1, Lcom/ninja/engine/bu;->OooOooo:I

    .line 37
    .line 38
    add-int/2addr p2, v3

    .line 39
    iput p2, p1, Lcom/ninja/engine/bu;->OooOooo:I

    .line 40
    .line 41
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0O0:Lcom/ninja/engine/o00ooooO;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Lcom/ninja/engine/bu;->OooO0OO(Lcom/ninja/engine/o00ooooO;)V

    .line 44
    .line 45
    .line 46
    iget p1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 47
    .line 48
    add-int/2addr p1, v3

    .line 49
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 50
    .line 51
    iget-boolean p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 52
    .line 53
    if-nez p1, :cond_1

    .line 54
    .line 55
    iget p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 56
    .line 57
    add-int/2addr p1, v3

    .line 58
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 59
    .line 60
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 61
    .line 62
    array-length p3, p2

    .line 63
    if-lt p1, p3, :cond_1

    .line 64
    .line 65
    iput-boolean v3, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 66
    .line 67
    array-length p1, p2

    .line 68
    sub-int/2addr p1, v3

    .line 69
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 70
    .line 71
    :cond_1
    return-void

    .line 72
    :cond_2
    const/4 v4, 0x0

    .line 73
    const/4 v5, -0x1

    .line 74
    :goto_0
    if-eq v0, v2, :cond_a

    .line 75
    .line 76
    iget v6, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 77
    .line 78
    if-ge v4, v6, :cond_a

    .line 79
    .line 80
    iget-object v6, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 81
    .line 82
    aget v6, v6, v0

    .line 83
    .line 84
    iget v7, p1, Lcom/ninja/engine/bu;->OooOo0:I

    .line 85
    .line 86
    if-ne v6, v7, :cond_8

    .line 87
    .line 88
    iget-object v1, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 89
    .line 90
    aget v2, v1, v0

    .line 91
    .line 92
    add-float/2addr v2, p2

    .line 93
    sget p2, Lcom/ninja/engine/o00ooo0;->OooOOO:F

    .line 94
    .line 95
    neg-float v4, p2

    .line 96
    const/4 v6, 0x0

    .line 97
    cmpl-float v4, v2, v4

    .line 98
    .line 99
    if-lez v4, :cond_3

    .line 100
    .line 101
    cmpg-float p2, v2, p2

    .line 102
    .line 103
    if-gez p2, :cond_3

    .line 104
    .line 105
    const/4 v2, 0x0

    .line 106
    :cond_3
    aput v2, v1, v0

    .line 107
    .line 108
    cmpl-float p2, v2, v6

    .line 109
    .line 110
    if-nez p2, :cond_7

    .line 111
    .line 112
    iget p2, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 113
    .line 114
    if-ne v0, p2, :cond_4

    .line 115
    .line 116
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 117
    .line 118
    aget p2, p2, v0

    .line 119
    .line 120
    iput p2, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_4
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 124
    .line 125
    aget v1, p2, v0

    .line 126
    .line 127
    aput v1, p2, v5

    .line 128
    .line 129
    :goto_1
    if-eqz p3, :cond_5

    .line 130
    .line 131
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0O0:Lcom/ninja/engine/o00ooooO;

    .line 132
    .line 133
    invoke-virtual {p1, p2}, Lcom/ninja/engine/bu;->OooOO0O(Lcom/ninja/engine/o00ooooO;)V

    .line 134
    .line 135
    .line 136
    :cond_5
    iget-boolean p2, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 137
    .line 138
    if-eqz p2, :cond_6

    .line 139
    .line 140
    iput v0, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 141
    .line 142
    :cond_6
    iget p2, p1, Lcom/ninja/engine/bu;->OooOooo:I

    .line 143
    .line 144
    sub-int/2addr p2, v3

    .line 145
    iput p2, p1, Lcom/ninja/engine/bu;->OooOooo:I

    .line 146
    .line 147
    iget p1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 148
    .line 149
    sub-int/2addr p1, v3

    .line 150
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 151
    .line 152
    :cond_7
    return-void

    .line 153
    :cond_8
    if-ge v6, v7, :cond_9

    .line 154
    .line 155
    move v5, v0

    .line 156
    :cond_9
    iget-object v6, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 157
    .line 158
    aget v0, v6, v0

    .line 159
    .line 160
    add-int/lit8 v4, v4, 0x1

    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_a
    iget p3, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 164
    .line 165
    add-int/lit8 v0, p3, 0x1

    .line 166
    .line 167
    iget-boolean v4, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 168
    .line 169
    if-eqz v4, :cond_c

    .line 170
    .line 171
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 172
    .line 173
    aget v4, v0, p3

    .line 174
    .line 175
    if-ne v4, v2, :cond_b

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_b
    array-length p3, v0

    .line 179
    goto :goto_2

    .line 180
    :cond_c
    move p3, v0

    .line 181
    :goto_2
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 182
    .line 183
    array-length v4, v0

    .line 184
    if-lt p3, v4, :cond_e

    .line 185
    .line 186
    iget v4, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 187
    .line 188
    array-length v0, v0

    .line 189
    if-ge v4, v0, :cond_e

    .line 190
    .line 191
    const/4 v0, 0x0

    .line 192
    :goto_3
    iget-object v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 193
    .line 194
    array-length v6, v4

    .line 195
    if-ge v0, v6, :cond_e

    .line 196
    .line 197
    aget v4, v4, v0

    .line 198
    .line 199
    if-ne v4, v2, :cond_d

    .line 200
    .line 201
    move p3, v0

    .line 202
    goto :goto_4

    .line 203
    :cond_d
    add-int/lit8 v0, v0, 0x1

    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_e
    :goto_4
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 207
    .line 208
    array-length v4, v0

    .line 209
    if-lt p3, v4, :cond_f

    .line 210
    .line 211
    array-length p3, v0

    .line 212
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0Oo:I

    .line 213
    .line 214
    mul-int/lit8 v0, v0, 0x2

    .line 215
    .line 216
    iput v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0Oo:I

    .line 217
    .line 218
    iput-boolean v1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 219
    .line 220
    add-int/lit8 v1, p3, -0x1

    .line 221
    .line 222
    iput v1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 223
    .line 224
    iget-object v1, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 225
    .line 226
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    iput-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 231
    .line 232
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 233
    .line 234
    iget v1, p0, Lcom/ninja/engine/o00ooo0;->OooO0Oo:I

    .line 235
    .line 236
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    iput-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 241
    .line 242
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 243
    .line 244
    iget v1, p0, Lcom/ninja/engine/o00ooo0;->OooO0Oo:I

    .line 245
    .line 246
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    iput-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 251
    .line 252
    :cond_f
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 253
    .line 254
    iget v1, p1, Lcom/ninja/engine/bu;->OooOo0:I

    .line 255
    .line 256
    aput v1, v0, p3

    .line 257
    .line 258
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 259
    .line 260
    aput p2, v0, p3

    .line 261
    .line 262
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 263
    .line 264
    if-eq v5, v2, :cond_10

    .line 265
    .line 266
    aget v0, p2, v5

    .line 267
    .line 268
    aput v0, p2, p3

    .line 269
    .line 270
    aput p3, p2, v5

    .line 271
    .line 272
    goto :goto_5

    .line 273
    :cond_10
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 274
    .line 275
    aput v0, p2, p3

    .line 276
    .line 277
    iput p3, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 278
    .line 279
    :goto_5
    iget p2, p1, Lcom/ninja/engine/bu;->OooOooo:I

    .line 280
    .line 281
    add-int/2addr p2, v3

    .line 282
    iput p2, p1, Lcom/ninja/engine/bu;->OooOooo:I

    .line 283
    .line 284
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0O0:Lcom/ninja/engine/o00ooooO;

    .line 285
    .line 286
    invoke-virtual {p1, p2}, Lcom/ninja/engine/bu;->OooO0OO(Lcom/ninja/engine/o00ooooO;)V

    .line 287
    .line 288
    .line 289
    iget p1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 290
    .line 291
    add-int/2addr p1, v3

    .line 292
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 293
    .line 294
    iget-boolean p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 295
    .line 296
    if-nez p1, :cond_11

    .line 297
    .line 298
    iget p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 299
    .line 300
    add-int/2addr p1, v3

    .line 301
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 302
    .line 303
    :cond_11
    iget p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 304
    .line 305
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 306
    .line 307
    array-length p3, p2

    .line 308
    if-lt p1, p3, :cond_12

    .line 309
    .line 310
    iput-boolean v3, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 311
    .line 312
    array-length p1, p2

    .line 313
    sub-int/2addr p1, v3

    .line 314
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 315
    .line 316
    :cond_12
    return-void
.end method

.method public OooOO0(Lcom/ninja/engine/bu;)I
    .locals 5

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-eq v0, v1, :cond_2

    .line 9
    .line 10
    iget v3, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 11
    .line 12
    if-ge v2, v3, :cond_2

    .line 13
    .line 14
    iget-object v3, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 15
    .line 16
    aget v3, v3, v0

    .line 17
    .line 18
    iget v4, p1, Lcom/ninja/engine/bu;->OooOo0:I

    .line 19
    .line 20
    if-ne v3, v4, :cond_1

    .line 21
    .line 22
    return v0

    .line 23
    :cond_1
    iget-object v3, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 24
    .line 25
    aget v0, v3, v0

    .line 26
    .line 27
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    return v1
.end method

.method public OooOO0O()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    const/4 v2, -0x1

    .line 5
    if-eq v0, v2, :cond_0

    .line 6
    .line 7
    iget v2, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 8
    .line 9
    if-ge v1, v2, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 12
    .line 13
    aget v3, v2, v0

    .line 14
    .line 15
    const/high16 v4, -0x40800000    # -1.0f

    .line 16
    .line 17
    mul-float v3, v3, v4

    .line 18
    .line 19
    aput v3, v2, v0

    .line 20
    .line 21
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 22
    .line 23
    aget v0, v2, v0

    .line 24
    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public OooOO0o(I)F
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    const/4 v2, -0x1

    .line 5
    if-eq v0, v2, :cond_1

    .line 6
    .line 7
    iget v2, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 8
    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    if-ne v1, p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 14
    .line 15
    aget p1, p1, v0

    .line 16
    .line 17
    return p1

    .line 18
    :cond_0
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 19
    .line 20
    aget v0, v2, v0

    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method public final OooOOO(Lcom/ninja/engine/bu;Z)F
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0o0:Lcom/ninja/engine/bu;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0o0:Lcom/ninja/engine/bu;

    .line 7
    .line 8
    :cond_0
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, -0x1

    .line 12
    if-ne v0, v2, :cond_1

    .line 13
    .line 14
    return v1

    .line 15
    :cond_1
    const/4 v3, 0x0

    .line 16
    const/4 v4, -0x1

    .line 17
    :goto_0
    if-eq v0, v2, :cond_6

    .line 18
    .line 19
    iget v5, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 20
    .line 21
    if-ge v3, v5, :cond_6

    .line 22
    .line 23
    iget-object v5, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 24
    .line 25
    aget v5, v5, v0

    .line 26
    .line 27
    iget v6, p1, Lcom/ninja/engine/bu;->OooOo0:I

    .line 28
    .line 29
    if-ne v5, v6, :cond_5

    .line 30
    .line 31
    iget v1, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 32
    .line 33
    if-ne v0, v1, :cond_2

    .line 34
    .line 35
    iget-object v1, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 36
    .line 37
    aget v1, v1, v0

    .line 38
    .line 39
    iput v1, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 43
    .line 44
    aget v3, v1, v0

    .line 45
    .line 46
    aput v3, v1, v4

    .line 47
    .line 48
    :goto_1
    if-eqz p2, :cond_3

    .line 49
    .line 50
    iget-object p2, p0, Lcom/ninja/engine/o00ooo0;->OooO0O0:Lcom/ninja/engine/o00ooooO;

    .line 51
    .line 52
    invoke-virtual {p1, p2}, Lcom/ninja/engine/bu;->OooOO0O(Lcom/ninja/engine/o00ooooO;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    iget p2, p1, Lcom/ninja/engine/bu;->OooOooo:I

    .line 56
    .line 57
    add-int/lit8 p2, p2, -0x1

    .line 58
    .line 59
    iput p2, p1, Lcom/ninja/engine/bu;->OooOooo:I

    .line 60
    .line 61
    iget p1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 62
    .line 63
    add-int/lit8 p1, p1, -0x1

    .line 64
    .line 65
    iput p1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 66
    .line 67
    iget-object p1, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 68
    .line 69
    aput v2, p1, v0

    .line 70
    .line 71
    iget-boolean p1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 72
    .line 73
    if-eqz p1, :cond_4

    .line 74
    .line 75
    iput v0, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 76
    .line 77
    :cond_4
    iget-object p1, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 78
    .line 79
    aget p1, p1, v0

    .line 80
    .line 81
    return p1

    .line 82
    :cond_5
    iget-object v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 83
    .line 84
    aget v4, v4, v0

    .line 85
    .line 86
    add-int/lit8 v3, v3, 0x1

    .line 87
    .line 88
    move v7, v4

    .line 89
    move v4, v0

    .line 90
    move v0, v7

    .line 91
    goto :goto_0

    .line 92
    :cond_6
    return v1
.end method

.method public final OooOOO0(Lcom/ninja/engine/bu;)F
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    const/4 v2, -0x1

    .line 5
    if-eq v0, v2, :cond_1

    .line 6
    .line 7
    iget v2, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 8
    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 12
    .line 13
    aget v2, v2, v0

    .line 14
    .line 15
    iget v3, p1, Lcom/ninja/engine/bu;->OooOo0:I

    .line 16
    .line 17
    if-ne v2, v3, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 20
    .line 21
    aget p1, p1, v0

    .line 22
    .line 23
    return p1

    .line 24
    :cond_0
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 25
    .line 26
    aget v0, v2, v0

    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    return p1
.end method

.method public OooOOOO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    mul-int/lit8 v0, v0, 0xc

    .line 5
    .line 6
    add-int/lit8 v0, v0, 0x24

    .line 7
    .line 8
    return v0
.end method

.method public OooOOOo(F)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    const/4 v2, -0x1

    .line 5
    if-eq v0, v2, :cond_0

    .line 6
    .line 7
    iget v2, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 8
    .line 9
    if-ge v1, v2, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 12
    .line 13
    aget v3, v2, v0

    .line 14
    .line 15
    div-float/2addr v3, p1

    .line 16
    aput v3, v2, v0

    .line 17
    .line 18
    iget-object v2, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 19
    .line 20
    aget v0, v2, v0

    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method public OooOOo()Lcom/ninja/engine/bu;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0o0:Lcom/ninja/engine/bu;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    const/4 v3, -0x1

    .line 10
    if-eq v0, v3, :cond_2

    .line 11
    .line 12
    iget v3, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 13
    .line 14
    if-ge v1, v3, :cond_2

    .line 15
    .line 16
    iget-object v3, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 17
    .line 18
    aget v3, v3, v0

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    cmpg-float v3, v3, v4

    .line 22
    .line 23
    if-gez v3, :cond_1

    .line 24
    .line 25
    iget-object v3, p0, Lcom/ninja/engine/o00ooo0;->OooO0OO:Lcom/ninja/engine/o0o0000;

    .line 26
    .line 27
    iget-object v3, v3, Lcom/ninja/engine/o0o0000;->OooO0Oo:[Lcom/ninja/engine/bu;

    .line 28
    .line 29
    iget-object v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 30
    .line 31
    aget v4, v4, v0

    .line 32
    .line 33
    aget-object v3, v3, v4

    .line 34
    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    iget v4, v2, Lcom/ninja/engine/bu;->OooOo0o:I

    .line 38
    .line 39
    iget v5, v3, Lcom/ninja/engine/bu;->OooOo0o:I

    .line 40
    .line 41
    if-ge v4, v5, :cond_1

    .line 42
    .line 43
    :cond_0
    move-object v2, v3

    .line 44
    :cond_1
    iget-object v3, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 45
    .line 46
    aget v0, v3, v0

    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    return-object v2

    .line 52
    :cond_3
    return-object v0
.end method

.method public OooOOo0(Lcom/ninja/engine/bu;)Z
    .locals 6

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, -0x1

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    return v1

    .line 8
    :cond_0
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-eq v0, v2, :cond_2

    .line 10
    .line 11
    iget v4, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 12
    .line 13
    if-ge v3, v4, :cond_2

    .line 14
    .line 15
    iget-object v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 16
    .line 17
    aget v4, v4, v0

    .line 18
    .line 19
    iget v5, p1, Lcom/ninja/engine/bu;->OooOo0:I

    .line 20
    .line 21
    if-ne v4, v5, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_1
    iget-object v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 26
    .line 27
    aget v0, v4, v0

    .line 28
    .line 29
    add-int/lit8 v3, v3, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    return v1
.end method

.method public final OooOOoo(I)F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 2
    .line 3
    aget p1, v0, p1

    .line 4
    .line 5
    return p1
.end method

.method public OooOo00()Z
    .locals 5

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    const/4 v3, -0x1

    .line 6
    if-eq v0, v3, :cond_1

    .line 7
    .line 8
    iget v3, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 9
    .line 10
    if-ge v2, v3, :cond_1

    .line 11
    .line 12
    iget-object v3, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 13
    .line 14
    aget v3, v3, v0

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    cmpl-float v3, v3, v4

    .line 18
    .line 19
    if-lez v3, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    iget-object v3, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 24
    .line 25
    aget v0, v3, v0

    .line 26
    .line 27
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return v1
.end method

.method public final clear()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    const/4 v3, -0x1

    .line 6
    if-eq v0, v3, :cond_1

    .line 7
    .line 8
    iget v4, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 9
    .line 10
    if-ge v2, v4, :cond_1

    .line 11
    .line 12
    iget-object v3, p0, Lcom/ninja/engine/o00ooo0;->OooO0OO:Lcom/ninja/engine/o0o0000;

    .line 13
    .line 14
    iget-object v3, v3, Lcom/ninja/engine/o0o0000;->OooO0Oo:[Lcom/ninja/engine/bu;

    .line 15
    .line 16
    iget-object v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 17
    .line 18
    aget v4, v4, v0

    .line 19
    .line 20
    aget-object v3, v3, v4

    .line 21
    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    iget-object v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0O0:Lcom/ninja/engine/o00ooooO;

    .line 25
    .line 26
    invoke-virtual {v3, v4}, Lcom/ninja/engine/bu;->OooOO0O(Lcom/ninja/engine/o00ooooO;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v3, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 30
    .line 31
    aget v0, v3, v0

    .line 32
    .line 33
    add-int/lit8 v2, v2, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iput v3, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 37
    .line 38
    iput v3, p0, Lcom/ninja/engine/o00ooo0;->OooOO0:I

    .line 39
    .line 40
    iput-boolean v1, p0, Lcom/ninja/engine/o00ooo0;->OooOO0O:Z

    .line 41
    .line 42
    iput v1, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 43
    .line 44
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget v0, p0, Lcom/ninja/engine/o00ooo0;->OooO:I

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :goto_0
    const/4 v3, -0x1

    .line 7
    if-eq v0, v3, :cond_0

    .line 8
    .line 9
    iget v3, p0, Lcom/ninja/engine/o00ooo0;->OooO00o:I

    .line 10
    .line 11
    if-ge v2, v3, :cond_0

    .line 12
    .line 13
    new-instance v3, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, " -> "

    .line 22
    .line 23
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v3, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/ninja/engine/o00ooo0;->OooO0oo:[F

    .line 39
    .line 40
    aget v1, v1, v0

    .line 41
    .line 42
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v1, " : "

    .line 46
    .line 47
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    new-instance v3, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lcom/ninja/engine/o00ooo0;->OooO0OO:Lcom/ninja/engine/o0o0000;

    .line 63
    .line 64
    iget-object v1, v1, Lcom/ninja/engine/o0o0000;->OooO0Oo:[Lcom/ninja/engine/bu;

    .line 65
    .line 66
    iget-object v4, p0, Lcom/ninja/engine/o00ooo0;->OooO0o:[I

    .line 67
    .line 68
    aget v4, v4, v0

    .line 69
    .line 70
    aget-object v1, v1, v4

    .line 71
    .line 72
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    iget-object v3, p0, Lcom/ninja/engine/o00ooo0;->OooO0oO:[I

    .line 80
    .line 81
    aget v0, v3, v0

    .line 82
    .line 83
    add-int/lit8 v2, v2, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    return-object v1
.end method
