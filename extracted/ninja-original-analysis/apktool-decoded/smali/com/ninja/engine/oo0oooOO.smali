.class public Lcom/ninja/engine/oo0oooOO;
.super Lcom/ninja/engine/oO00oOO0;
.source "SourceFile"


# static fields
.field public static final o000OOoO:I = 0x0

.field public static final o000Oo:I = 0x2

.field public static final o000Oo00:I = 0x1

.field public static final o000Oo0O:I = 0x0

.field public static final o000Oo0o:I = 0x1

.field public static final o000OoOO:I = -0x1


# instance fields
.field public o000O:I

.field public o000O0oO:F

.field public o000O0oo:I

.field public o000OO00:Z

.field public o000OO0o:I

.field public o000OOO:I

.field public o000OOo0:Z

.field public o0OoO0o:Lcom/ninja/engine/oOo00ooO;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oO00oOO0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oO:F

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 10
    .line 11
    iput v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/ninja/engine/oo0oooOO;->o000OO00:Z

    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput v0, p0, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 22
    .line 23
    iput v0, p0, Lcom/ninja/engine/oo0oooOO;->o000OOO:I

    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/oO00oOO0;->OoooOoO:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/ninja/engine/oO00oOO0;->OoooOoO:Ljava/util/ArrayList;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 38
    .line 39
    array-length v1, v1

    .line 40
    :goto_0
    if-ge v0, v1, :cond_0

    .line 41
    .line 42
    iget-object v2, p0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 43
    .line 44
    iget-object v3, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 45
    .line 46
    aput-object v3, v2, v0

    .line 47
    .line 48
    add-int/lit8 v0, v0, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    return-void
.end method


# virtual methods
.method public OooO0oO(Lcom/ninja/engine/o0O0OOo0;Z)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    check-cast p2, Lcom/ninja/engine/oO00oOO;

    .line 6
    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 11
    .line 12
    invoke-virtual {p2, v0}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0O:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 17
    .line 18
    invoke-virtual {p2, v1}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v2, p0, Lcom/ninja/engine/oO00oOO0;->Ooooo0o:Lcom/ninja/engine/oO00oOO0;

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    const/4 v4, 0x0

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 29
    .line 30
    aget-object v2, v2, v4

    .line 31
    .line 32
    sget-object v5, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 33
    .line 34
    if-ne v2, v5, :cond_1

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v2, 0x0

    .line 39
    :goto_0
    iget v5, p0, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 40
    .line 41
    if-nez v5, :cond_3

    .line 42
    .line 43
    sget-object v0, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 44
    .line 45
    invoke-virtual {p2, v0}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sget-object v1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 50
    .line 51
    invoke-virtual {p2, v1}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iget-object p2, p0, Lcom/ninja/engine/oO00oOO0;->Ooooo0o:Lcom/ninja/engine/oO00oOO0;

    .line 56
    .line 57
    if-eqz p2, :cond_2

    .line 58
    .line 59
    iget-object p2, p2, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 60
    .line 61
    aget-object p2, p2, v3

    .line 62
    .line 63
    sget-object v2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 64
    .line 65
    if-ne p2, v2, :cond_2

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    const/4 v3, 0x0

    .line 69
    :goto_1
    move v2, v3

    .line 70
    :cond_3
    iget-boolean p2, p0, Lcom/ninja/engine/oo0oooOO;->o000OOo0:Z

    .line 71
    .line 72
    const/4 v3, -0x1

    .line 73
    const/4 v5, 0x5

    .line 74
    if-eqz p2, :cond_6

    .line 75
    .line 76
    iget-object p2, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 77
    .line 78
    invoke-virtual {p2}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    if-eqz p2, :cond_6

    .line 83
    .line 84
    iget-object p2, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    iget-object v6, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 91
    .line 92
    invoke-virtual {v6}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    invoke-virtual {p1, p2, v6}, Lcom/ninja/engine/o0O0OOo0;->OooO0o(Lcom/ninja/engine/bu;I)V

    .line 97
    .line 98
    .line 99
    iget v6, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 100
    .line 101
    if-eq v6, v3, :cond_4

    .line 102
    .line 103
    if-eqz v2, :cond_5

    .line 104
    .line 105
    invoke-virtual {p1, v1}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {p1, v0, p2, v4, v5}, Lcom/ninja/engine/o0O0OOo0;->OooO0oo(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)V

    .line 110
    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    iget v6, p0, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 114
    .line 115
    if-eq v6, v3, :cond_5

    .line 116
    .line 117
    if-eqz v2, :cond_5

    .line 118
    .line 119
    invoke-virtual {p1, v1}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {p1, p2, v0, v4, v5}, Lcom/ninja/engine/o0O0OOo0;->OooO0oo(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, v1, p2, v4, v5}, Lcom/ninja/engine/o0O0OOo0;->OooO0oo(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)V

    .line 131
    .line 132
    .line 133
    :cond_5
    :goto_2
    iput-boolean v4, p0, Lcom/ninja/engine/oo0oooOO;->o000OOo0:Z

    .line 134
    .line 135
    return-void

    .line 136
    :cond_6
    iget p2, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 137
    .line 138
    const/16 v6, 0x8

    .line 139
    .line 140
    if-eq p2, v3, :cond_7

    .line 141
    .line 142
    iget-object p2, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 143
    .line 144
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    iget v3, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 153
    .line 154
    invoke-virtual {p1, p2, v0, v3, v6}, Lcom/ninja/engine/o0O0OOo0;->OooO0o0(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)Lcom/ninja/engine/o00ooooO;

    .line 155
    .line 156
    .line 157
    if-eqz v2, :cond_9

    .line 158
    .line 159
    invoke-virtual {p1, v1}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {p1, v0, p2, v4, v5}, Lcom/ninja/engine/o0O0OOo0;->OooO0oo(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)V

    .line 164
    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_7
    iget p2, p0, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 168
    .line 169
    if-eq p2, v3, :cond_8

    .line 170
    .line 171
    iget-object p2, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 172
    .line 173
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    .line 174
    .line 175
    .line 176
    move-result-object p2

    .line 177
    invoke-virtual {p1, v1}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    iget v3, p0, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 182
    .line 183
    neg-int v3, v3

    .line 184
    invoke-virtual {p1, p2, v1, v3, v6}, Lcom/ninja/engine/o0O0OOo0;->OooO0o0(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)Lcom/ninja/engine/o00ooooO;

    .line 185
    .line 186
    .line 187
    if-eqz v2, :cond_9

    .line 188
    .line 189
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    invoke-virtual {p1, p2, v0, v4, v5}, Lcom/ninja/engine/o0O0OOo0;->OooO0oo(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p1, v1, p2, v4, v5}, Lcom/ninja/engine/o0O0OOo0;->OooO0oo(Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;II)V

    .line 197
    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_8
    iget p2, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oO:F

    .line 201
    .line 202
    const/high16 v0, -0x40800000    # -1.0f

    .line 203
    .line 204
    cmpl-float p2, p2, v0

    .line 205
    .line 206
    if-eqz p2, :cond_9

    .line 207
    .line 208
    iget-object p2, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 209
    .line 210
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    invoke-virtual {p1, v1}, Lcom/ninja/engine/o0O0OOo0;->OooOOoo(Ljava/lang/Object;)Lcom/ninja/engine/bu;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    iget v1, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oO:F

    .line 219
    .line 220
    invoke-static {p1, p2, v0, v1}, Lcom/ninja/engine/o0O0OOo0;->OooOo0(Lcom/ninja/engine/o0O0OOo0;Lcom/ninja/engine/bu;Lcom/ninja/engine/bu;F)Lcom/ninja/engine/o00ooooO;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0O0OOo0;->OooO0Oo(Lcom/ninja/engine/o00ooooO;)V

    .line 225
    .line 226
    .line 227
    :cond_9
    :goto_3
    return-void
.end method

.method public OooO0oo()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public OooOOO(Lcom/ninja/engine/oO00oOO0;Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO00oOO0;",
            "Ljava/util/HashMap<",
            "Lcom/ninja/engine/oO00oOO0;",
            "Lcom/ninja/engine/oO00oOO0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/oO00oOO0;->OooOOO(Lcom/ninja/engine/oO00oOO0;Ljava/util/HashMap;)V

    .line 2
    .line 3
    .line 4
    check-cast p1, Lcom/ninja/engine/oo0oooOO;

    .line 5
    .line 6
    iget p2, p1, Lcom/ninja/engine/oo0oooOO;->o000O0oO:F

    .line 7
    .line 8
    iput p2, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oO:F

    .line 9
    .line 10
    iget p2, p1, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 11
    .line 12
    iput p2, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 13
    .line 14
    iget p2, p1, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 15
    .line 16
    iput p2, p0, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 17
    .line 18
    iget-boolean p2, p1, Lcom/ninja/engine/oo0oooOO;->o000OO00:Z

    .line 19
    .line 20
    iput-boolean p2, p0, Lcom/ninja/engine/oo0oooOO;->o000OO00:Z

    .line 21
    .line 22
    iget p1, p1, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0oooOO;->o00O00Oo(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;
    .locals 2

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0oooOO$OooO00o;->OooO00o:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq p1, v1, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-eq p1, v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget p1, p0, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 23
    .line 24
    if-nez p1, :cond_2

    .line 25
    .line 26
    iget-object p1, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_1
    iget p1, p0, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 30
    .line 31
    if-ne p1, v0, :cond_2

    .line 32
    .line 33
    iget-object p1, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 34
    .line 35
    return-object p1

    .line 36
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 37
    return-object p1
.end method

.method public OooooOo()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Guideline"

    .line 2
    .line 3
    return-object v0
.end method

.method public o00()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00Ooo()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00o0O()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :cond_0
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oo0oooOO;->o00O000o(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public o00000()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oo0oooOO;->o000OOo0:Z

    .line 2
    .line 3
    return v0
.end method

.method public o00000O0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oo0oooOO;->o000OOo0:Z

    .line 2
    .line 3
    return v0
.end method

.method public o000oo()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/oo0oooOO;->o0O0ooO()V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oO:F

    .line 11
    .line 12
    const/high16 v2, -0x40800000    # -1.0f

    .line 13
    .line 14
    cmpl-float v0, v0, v2

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/oo0oooOO;->o00O0000()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 23
    .line 24
    if-eq v0, v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/ninja/engine/oo0oooOO;->o00()V

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    return-void
.end method

.method public o000oo0o(Lcom/ninja/engine/o0O0OOo0;Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0O0OOo0;->Oooo0o(Ljava/lang/Object;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget p2, p0, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    const/4 v1, 0x0

    .line 18
    if-ne p2, v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oOO0;->o000oOoo(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oO00oOO0;->o000oo00(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oOO0;->o000O0O0(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oO00oOO0;->o000o0o(I)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oO00oOO0;->o000oOoo(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oOO0;->o000oo00(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO00oOO0;->o000o0o(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v1}, Lcom/ninja/engine/oO00oOO0;->o000O0O0(I)V

    .line 59
    .line 60
    .line 61
    :goto_0
    return-void
.end method

.method public o000ooO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000OOO:I

    .line 2
    .line 3
    return v0
.end method

.method public o000ooO0()Lcom/ninja/engine/oOo00ooO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 2
    .line 3
    return-object v0
.end method

.method public o000ooOO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 2
    .line 3
    return v0
.end method

.method public o000ooo()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oO:F

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    cmpl-float v0, v0, v1

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :cond_1
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 19
    .line 20
    if-eq v0, v1, :cond_2

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    return v0

    .line 24
    :cond_2
    return v1
.end method

.method public o000ooo0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 2
    .line 3
    return v0
.end method

.method public o000oooO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 2
    .line 3
    return v0
.end method

.method public o000oooo()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oO:F

    .line 2
    .line 3
    return v0
.end method

.method public o00O00(I)V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    if-le p1, v0, :cond_0

    .line 3
    .line 4
    const/high16 v1, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v1, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oO:F

    .line 7
    .line 8
    iput v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 9
    .line 10
    iput p1, p0, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public o00O000(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOo00ooO;->OooOoOO(I)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/ninja/engine/oo0oooOO;->o000OOo0:Z

    .line 8
    .line 9
    return-void
.end method

.method public o00O0000()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00Ooo()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sub-int/2addr v0, v1

    .line 14
    iget v1, p0, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00o0O()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    sub-int/2addr v0, v1

    .line 31
    :cond_0
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oo0oooOO;->o00O00(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public o00O000o(I)V
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    if-le p1, v0, :cond_0

    .line 3
    .line 4
    const/high16 v1, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v1, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oO:F

    .line 7
    .line 8
    iput p1, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 9
    .line 10
    iput v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public o00O00O(F)V
    .locals 1

    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oO:F

    .line 8
    .line 9
    const/4 p1, -0x1

    .line 10
    iput p1, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 11
    .line 12
    iput p1, p0, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public o00O00OO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oo0oooOO;->o000OOO:I

    .line 2
    .line 3
    return-void
.end method

.method public o00O00Oo(I)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/oO00oOO0;->OoooOoO:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 11
    .line 12
    .line 13
    iget p1, p0, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-ne p1, v0, :cond_1

    .line 17
    .line 18
    iget-object p1, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 19
    .line 20
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :goto_1
    iget-object p1, p0, Lcom/ninja/engine/oO00oOO0;->OoooOoO:Ljava/util/ArrayList;

    .line 27
    .line 28
    iget-object v0, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 34
    .line 35
    array-length p1, p1

    .line 36
    const/4 v0, 0x0

    .line 37
    :goto_2
    if-ge v0, p1, :cond_2

    .line 38
    .line 39
    iget-object v1, p0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 40
    .line 41
    iget-object v2, p0, Lcom/ninja/engine/oo0oooOO;->o0OoO0o:Lcom/ninja/engine/oOo00ooO;

    .line 42
    .line 43
    aput-object v2, v1, v0

    .line 44
    .line 45
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    return-void
.end method

.method public o00oOoo()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oO:F

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    cmpl-float v0, v0, v1

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O0oo:I

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    iget v0, p0, Lcom/ninja/engine/oo0oooOO;->o000O:I

    .line 15
    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    return v0
.end method

.method public o0O0ooO()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00Ooo()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    int-to-float v1, v1

    .line 15
    div-float/2addr v0, v1

    .line 16
    iget v1, p0, Lcom/ninja/engine/oo0oooOO;->o000OO0o:I

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00o0O()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    int-to-float v0, v0

    .line 25
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    int-to-float v1, v1

    .line 34
    div-float/2addr v0, v1

    .line 35
    :cond_0
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oo0oooOO;->o00O00O(F)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public oOO00O(I)V
    .locals 1

    .line 1
    int-to-float p1, p1

    .line 2
    const/high16 v0, 0x42c80000    # 100.0f

    .line 3
    .line 4
    div-float/2addr p1, v0

    .line 5
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0oooOO;->o00O00O(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
