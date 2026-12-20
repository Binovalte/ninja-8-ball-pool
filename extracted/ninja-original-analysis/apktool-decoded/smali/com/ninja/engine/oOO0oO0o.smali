.class public Lcom/ninja/engine/oOO0oO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Z = false

.field public static final OooO0O0:Z = false

.field public static OooO0OO:Lcom/ninja/engine/o0OOoooO$OooO00o; = null

.field public static final OooO0Oo:Z = true

.field public static OooO0o:I

.field public static OooO0o0:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o0OOoooO$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oOO0oO0o;->OooO0OO:Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    sput v0, Lcom/ninja/engine/oOO0oO0o;->OooO0o0:I

    .line 10
    .line 11
    sput v0, Lcom/ninja/engine/oOO0oO0o;->OooO0o:I

    .line 12
    .line 13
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

.method public static OooO(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/oO00oOO0;)V
    .locals 7

    .line 1
    invoke-virtual {p3}, Lcom/ninja/engine/oO00oOO0;->Oooooo0()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p3, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p3, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    add-int/2addr v1, v2

    .line 20
    iget-object v2, p3, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 21
    .line 22
    iget-object v2, v2, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    iget-object v3, p3, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 29
    .line 30
    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    sub-int/2addr v2, v3

    .line 35
    if-lt v2, v1, :cond_4

    .line 36
    .line 37
    invoke-virtual {p3}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-virtual {p3}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    const/16 v5, 0x8

    .line 46
    .line 47
    const/high16 v6, 0x3f000000    # 0.5f

    .line 48
    .line 49
    if-eq v4, v5, :cond_3

    .line 50
    .line 51
    iget v4, p3, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    .line 52
    .line 53
    const/4 v5, 0x2

    .line 54
    if-ne v4, v5, :cond_1

    .line 55
    .line 56
    instance-of v3, p1, Lcom/ninja/engine/oO00oOO;

    .line 57
    .line 58
    if-eqz v3, :cond_0

    .line 59
    .line 60
    :goto_0
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    goto :goto_0

    .line 70
    :goto_1
    mul-float v3, v0, v6

    .line 71
    .line 72
    int-to-float p1, p1

    .line 73
    mul-float v3, v3, p1

    .line 74
    .line 75
    float-to-int v3, v3

    .line 76
    goto :goto_2

    .line 77
    :cond_1
    if-nez v4, :cond_2

    .line 78
    .line 79
    sub-int v3, v2, v1

    .line 80
    .line 81
    :cond_2
    :goto_2
    iget p1, p3, Lcom/ninja/engine/oO00oOO0;->OooOoo:I

    .line 82
    .line 83
    invoke-static {p1, v3}, Ljava/lang/Math;->max(II)I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    iget p1, p3, Lcom/ninja/engine/oO00oOO0;->OooOooO:I

    .line 88
    .line 89
    if-lez p1, :cond_3

    .line 90
    .line 91
    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    :cond_3
    sub-int/2addr v2, v1

    .line 96
    sub-int/2addr v2, v3

    .line 97
    int-to-float p1, v2

    .line 98
    mul-float v0, v0, p1

    .line 99
    .line 100
    add-float/2addr v0, v6

    .line 101
    float-to-int p1, v0

    .line 102
    add-int/2addr v1, p1

    .line 103
    add-int/2addr v3, v1

    .line 104
    invoke-virtual {p3, v1, v3}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    .line 105
    .line 106
    .line 107
    add-int/lit8 p0, p0, 0x1

    .line 108
    .line 109
    invoke-static {p0, p3, p2}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    .line 110
    .line 111
    .line 112
    :cond_4
    return-void
.end method

.method public static OooO00o(ILcom/ninja/engine/oO00oOO0;)Z
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/ninja/engine/oO00oOO;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    :goto_0
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    sget-object v3, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 30
    .line 31
    :cond_1
    if-eqz v1, :cond_2

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sget-object v2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 38
    .line 39
    :cond_2
    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    const/4 v3, 0x0

    .line 43
    const/4 v4, 0x1

    .line 44
    if-eq p0, v1, :cond_5

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o00000()Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-nez v5, :cond_5

    .line 51
    .line 52
    sget-object v5, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 53
    .line 54
    if-eq p0, v5, :cond_5

    .line 55
    .line 56
    sget-object v5, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 57
    .line 58
    if-ne p0, v5, :cond_3

    .line 59
    .line 60
    iget v6, p1, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    .line 61
    .line 62
    if-nez v6, :cond_3

    .line 63
    .line 64
    iget v6, p1, Lcom/ninja/engine/oO00oOO0;->OooooOo:F

    .line 65
    .line 66
    cmpl-float v6, v6, v2

    .line 67
    .line 68
    if-nez v6, :cond_3

    .line 69
    .line 70
    invoke-virtual {p1, v3}, Lcom/ninja/engine/oO00oOO0;->oo000o(I)Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-nez v6, :cond_5

    .line 75
    .line 76
    :cond_3
    if-ne p0, v5, :cond_4

    .line 77
    .line 78
    iget p0, p1, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    .line 79
    .line 80
    if-ne p0, v4, :cond_4

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    invoke-virtual {p1, v3, p0}, Lcom/ninja/engine/oO00oOO0;->o0ooOO0(II)Z

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    if-eqz p0, :cond_4

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    const/4 p0, 0x0

    .line 94
    goto :goto_2

    .line 95
    :cond_5
    :goto_1
    const/4 p0, 0x1

    .line 96
    :goto_2
    if-eq v0, v1, :cond_8

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o00000O0()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-nez v1, :cond_8

    .line 103
    .line 104
    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 105
    .line 106
    if-eq v0, v1, :cond_8

    .line 107
    .line 108
    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 109
    .line 110
    if-ne v0, v1, :cond_6

    .line 111
    .line 112
    iget v5, p1, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    .line 113
    .line 114
    if-nez v5, :cond_6

    .line 115
    .line 116
    iget v5, p1, Lcom/ninja/engine/oO00oOO0;->OooooOo:F

    .line 117
    .line 118
    cmpl-float v5, v5, v2

    .line 119
    .line 120
    if-nez v5, :cond_6

    .line 121
    .line 122
    invoke-virtual {p1, v4}, Lcom/ninja/engine/oO00oOO0;->oo000o(I)Z

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    if-nez v5, :cond_8

    .line 127
    .line 128
    :cond_6
    if-ne v0, v1, :cond_7

    .line 129
    .line 130
    iget v0, p1, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    .line 131
    .line 132
    if-ne v0, v4, :cond_7

    .line 133
    .line 134
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    invoke-virtual {p1, v4, v0}, Lcom/ninja/engine/oO00oOO0;->o0ooOO0(II)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_7

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_7
    const/4 v0, 0x0

    .line 146
    goto :goto_4

    .line 147
    :cond_8
    :goto_3
    const/4 v0, 0x1

    .line 148
    :goto_4
    iget p1, p1, Lcom/ninja/engine/oO00oOO0;->OooooOo:F

    .line 149
    .line 150
    cmpl-float p1, p1, v2

    .line 151
    .line 152
    if-lez p1, :cond_a

    .line 153
    .line 154
    if-nez p0, :cond_9

    .line 155
    .line 156
    if-eqz v0, :cond_a

    .line 157
    .line 158
    :cond_9
    return v4

    .line 159
    :cond_a
    if-eqz p0, :cond_b

    .line 160
    .line 161
    if-eqz v0, :cond_b

    .line 162
    .line 163
    const/4 v3, 0x1

    .line 164
    :cond_b
    return v3
.end method

.method public static OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V
    .locals 16

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move/from16 v2, p3

    .line 1
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/oO00oOO0;->o0OO00O()Z

    move-result v3

    if-eqz v3, :cond_0

    return-void

    :cond_0
    sget v3, Lcom/ninja/engine/oOO0oO0o;->OooO0o0:I

    const/4 v4, 0x1

    add-int/2addr v3, v4

    sput v3, Lcom/ninja/engine/oOO0oO0o;->OooO0o0:I

    instance-of v3, v0, Lcom/ninja/engine/oO00oOO;

    if-nez v3, :cond_1

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    move-result v3

    if-eqz v3, :cond_1

    add-int/lit8 v3, p0, 0x1

    invoke-static {v3, v0}, Lcom/ninja/engine/oOO0oO0o;->OooO00o(ILcom/ninja/engine/oO00oOO0;)Z

    move-result v5

    if-eqz v5, :cond_1

    new-instance v5, Lcom/ninja/engine/o0OOoooO$OooO00o;

    invoke-direct {v5}, Lcom/ninja/engine/o0OOoooO$OooO00o;-><init>()V

    sget v6, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooOO0O:I

    invoke-static {v3, v0, v1, v5, v6}, Lcom/ninja/engine/oO00oOO;->o00O0Oo0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/o0OOoooO$OooO00o;I)Z

    :cond_1
    sget-object v3, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v0, v3}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v3

    sget-object v5, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0O:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v0, v5}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v5

    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    move-result v6

    invoke-virtual {v5}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    move-result v7

    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v8

    const/4 v9, 0x0

    const/16 v10, 0x8

    if-eqz v8, :cond_d

    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    move-result v8

    if-eqz v8, :cond_d

    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/ninja/engine/oOo00ooO;

    iget-object v12, v8, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    add-int/lit8 v13, p0, 0x1

    invoke-static {v13, v12}, Lcom/ninja/engine/oOO0oO0o;->OooO00o(ILcom/ninja/engine/oO00oOO0;)Z

    move-result v14

    invoke-virtual {v12}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    move-result v15

    if-eqz v15, :cond_2

    if-eqz v14, :cond_2

    new-instance v15, Lcom/ninja/engine/o0OOoooO$OooO00o;

    invoke-direct {v15}, Lcom/ninja/engine/o0OOoooO$OooO00o;-><init>()V

    sget v11, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooOO0O:I

    invoke-static {v13, v12, v1, v15, v11}, Lcom/ninja/engine/oO00oOO;->o00O0Oo0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/o0OOoooO$OooO00o;I)Z

    :cond_2
    iget-object v11, v12, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    if-ne v8, v11, :cond_3

    iget-object v11, v12, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object v11, v11, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v11, :cond_3

    invoke-virtual {v11}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    move-result v11

    if-nez v11, :cond_4

    :cond_3
    iget-object v11, v12, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    if-ne v8, v11, :cond_5

    iget-object v11, v12, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object v11, v11, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v11, :cond_5

    invoke-virtual {v11}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    move-result v11

    if-eqz v11, :cond_5

    :cond_4
    const/4 v11, 0x1

    goto :goto_1

    :cond_5
    const/4 v11, 0x0

    :goto_1
    invoke-virtual {v12}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v15

    sget-object v4, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v15, v4, :cond_8

    if-eqz v14, :cond_6

    goto :goto_2

    :cond_6
    invoke-virtual {v12}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v8

    if-ne v8, v4, :cond_9

    iget v4, v12, Lcom/ninja/engine/oO00oOO0;->OooOoOO:I

    if-ltz v4, :cond_9

    iget v4, v12, Lcom/ninja/engine/oO00oOO0;->OooOoO:I

    if-ltz v4, :cond_9

    invoke-virtual {v12}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    move-result v4

    if-eq v4, v10, :cond_7

    iget v4, v12, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    if-nez v4, :cond_9

    invoke-virtual {v12}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result v4

    cmpl-float v4, v4, v9

    if-nez v4, :cond_9

    :cond_7
    invoke-virtual {v12}, Lcom/ninja/engine/oO00oOO0;->o0O0O00()Z

    move-result v4

    if-nez v4, :cond_9

    invoke-virtual {v12}, Lcom/ninja/engine/oO00oOO0;->o000000O()Z

    move-result v4

    if-nez v4, :cond_9

    if-eqz v11, :cond_9

    invoke-virtual {v12}, Lcom/ninja/engine/oO00oOO0;->o0O0O00()Z

    move-result v4

    if-nez v4, :cond_9

    invoke-static {v13, v0, v1, v12, v2}, Lcom/ninja/engine/oOO0oO0o;->OooO0oO(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/oO00oOO0;Z)V

    goto :goto_3

    :cond_8
    :goto_2
    invoke-virtual {v12}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    move-result v4

    if-eqz v4, :cond_a

    :cond_9
    :goto_3
    const/4 v4, 0x1

    goto/16 :goto_0

    :cond_a
    iget-object v4, v12, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    if-ne v8, v4, :cond_b

    iget-object v14, v12, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object v14, v14, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v14, :cond_b

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v4

    add-int/2addr v4, v6

    invoke-virtual {v12}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v8

    add-int/2addr v8, v4

    invoke-virtual {v12, v4, v8}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    :goto_4
    invoke-static {v13, v12, v1, v2}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    goto :goto_3

    :cond_b
    iget-object v14, v12, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    if-ne v8, v14, :cond_c

    iget-object v4, v4, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v4, :cond_c

    invoke-virtual {v14}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v4

    sub-int v4, v6, v4

    invoke-virtual {v12}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v8

    sub-int v8, v4, v8

    invoke-virtual {v12, v8, v4}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    goto :goto_4

    :cond_c
    if-eqz v11, :cond_9

    invoke-virtual {v12}, Lcom/ninja/engine/oO00oOO0;->o0O0O00()Z

    move-result v4

    if-nez v4, :cond_9

    invoke-static {v13, v1, v12, v2}, Lcom/ninja/engine/oOO0oO0o;->OooO0o(ILcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/oO00oOO0;Z)V

    goto :goto_3

    :cond_d
    instance-of v3, v0, Lcom/ninja/engine/oo0oooOO;

    if-eqz v3, :cond_e

    return-void

    :cond_e
    invoke-virtual {v5}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v3

    if-eqz v3, :cond_1a

    invoke-virtual {v5}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    move-result v3

    if-eqz v3, :cond_1a

    invoke-virtual {v5}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_f
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v4, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    const/4 v6, 0x1

    add-int/lit8 v8, p0, 0x1

    invoke-static {v8, v5}, Lcom/ninja/engine/oOO0oO0o;->OooO00o(ILcom/ninja/engine/oO00oOO0;)Z

    move-result v11

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    move-result v12

    if-eqz v12, :cond_10

    if-eqz v11, :cond_10

    new-instance v12, Lcom/ninja/engine/o0OOoooO$OooO00o;

    invoke-direct {v12}, Lcom/ninja/engine/o0OOoooO$OooO00o;-><init>()V

    sget v13, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooOO0O:I

    invoke-static {v8, v5, v1, v12, v13}, Lcom/ninja/engine/oO00oOO;->o00O0Oo0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/o0OOoooO$OooO00o;I)Z

    :cond_10
    iget-object v12, v5, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    if-ne v4, v12, :cond_11

    iget-object v12, v5, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object v12, v12, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v12, :cond_11

    invoke-virtual {v12}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    move-result v12

    if-nez v12, :cond_12

    :cond_11
    iget-object v12, v5, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    if-ne v4, v12, :cond_13

    iget-object v12, v5, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object v12, v12, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v12, :cond_13

    invoke-virtual {v12}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    move-result v12

    if-eqz v12, :cond_13

    :cond_12
    const/4 v12, 0x1

    goto :goto_6

    :cond_13
    const/4 v12, 0x0

    :goto_6
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v13

    sget-object v14, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v13, v14, :cond_16

    if-eqz v11, :cond_14

    goto :goto_7

    :cond_14
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v4

    if-ne v4, v14, :cond_f

    iget v4, v5, Lcom/ninja/engine/oO00oOO0;->OooOoOO:I

    if-ltz v4, :cond_f

    iget v4, v5, Lcom/ninja/engine/oO00oOO0;->OooOoO:I

    if-ltz v4, :cond_f

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    move-result v4

    if-eq v4, v10, :cond_15

    iget v4, v5, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    if-nez v4, :cond_f

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result v4

    cmpl-float v4, v4, v9

    if-nez v4, :cond_f

    :cond_15
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o0O0O00()Z

    move-result v4

    if-nez v4, :cond_f

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o000000O()Z

    move-result v4

    if-nez v4, :cond_f

    if-eqz v12, :cond_f

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o0O0O00()Z

    move-result v4

    if-nez v4, :cond_f

    invoke-static {v8, v0, v1, v5, v2}, Lcom/ninja/engine/oOO0oO0o;->OooO0oO(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/oO00oOO0;Z)V

    goto/16 :goto_5

    :cond_16
    :goto_7
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    move-result v11

    if-eqz v11, :cond_17

    goto/16 :goto_5

    :cond_17
    iget-object v11, v5, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    if-ne v4, v11, :cond_18

    iget-object v13, v5, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object v13, v13, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v13, :cond_18

    invoke-virtual {v11}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v4

    add-int/2addr v4, v7

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v11

    add-int/2addr v11, v4

    invoke-virtual {v5, v4, v11}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    :goto_8
    invoke-static {v8, v5, v1, v2}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    goto/16 :goto_5

    :cond_18
    iget-object v13, v5, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    if-ne v4, v13, :cond_19

    iget-object v4, v11, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v4, :cond_19

    invoke-virtual {v13}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v4

    sub-int v4, v7, v4

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v11

    sub-int v11, v4, v11

    invoke-virtual {v5, v11, v4}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    goto :goto_8

    :cond_19
    if-eqz v12, :cond_f

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o0O0O00()Z

    move-result v4

    if-nez v4, :cond_f

    invoke-static {v8, v1, v5, v2}, Lcom/ninja/engine/oOO0oO0o;->OooO0o(ILcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/oO00oOO0;Z)V

    goto/16 :goto_5

    :cond_1a
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/oO00oOO0;->o00000oO()V

    return-void
.end method

.method public static OooO0OO(I)Ljava/lang/String;
    .locals 3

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
    :goto_0
    if-ge v1, p0, :cond_0

    .line 8
    .line 9
    const-string v2, "  "

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v2, "+-("

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p0, ") "

    .line 31
    .line 32
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method

.method public static OooO0Oo(ILcom/ninja/engine/o0O0oOoo;Lcom/ninja/engine/o0OOoooO$OooO0O0;IZ)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/o0O0oOoo;->o000ooO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    add-int/lit8 p0, p0, 0x1

    .line 8
    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    invoke-static {p0, p1, p2, p4}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    :goto_0
    return-void
.end method

.method public static OooO0o(ILcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/oO00oOO0;Z)V
    .locals 6

    .line 1
    invoke-virtual {p2}, Lcom/ninja/engine/oO00oOO0;->OooOooo()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p2, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p2, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 14
    .line 15
    iget-object v2, v2, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iget-object v3, p2, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    add-int/2addr v3, v1

    .line 28
    iget-object v4, p2, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 29
    .line 30
    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    sub-int v4, v2, v4

    .line 35
    .line 36
    const/high16 v5, 0x3f000000    # 0.5f

    .line 37
    .line 38
    if-ne v1, v2, :cond_0

    .line 39
    .line 40
    const/high16 v0, 0x3f000000    # 0.5f

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move v1, v3

    .line 44
    move v2, v4

    .line 45
    :goto_0
    invoke-virtual {p2}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    sub-int v4, v2, v1

    .line 50
    .line 51
    sub-int/2addr v4, v3

    .line 52
    if-le v1, v2, :cond_1

    .line 53
    .line 54
    sub-int v4, v1, v2

    .line 55
    .line 56
    sub-int/2addr v4, v3

    .line 57
    :cond_1
    if-lez v4, :cond_2

    .line 58
    .line 59
    int-to-float v4, v4

    .line 60
    mul-float v0, v0, v4

    .line 61
    .line 62
    add-float/2addr v0, v5

    .line 63
    :goto_1
    float-to-int v0, v0

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    int-to-float v4, v4

    .line 66
    mul-float v0, v0, v4

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :goto_2
    add-int/2addr v0, v1

    .line 70
    add-int v4, v0, v3

    .line 71
    .line 72
    if-le v1, v2, :cond_3

    .line 73
    .line 74
    sub-int v4, v0, v3

    .line 75
    .line 76
    :cond_3
    invoke-virtual {p2, v0, v4}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    .line 77
    .line 78
    .line 79
    add-int/lit8 p0, p0, 0x1

    .line 80
    .line 81
    invoke-static {p0, p2, p1, p3}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public static OooO0o0(Lcom/ninja/engine/oO00oOO;Lcom/ninja/engine/o0O0OOo0;IILcom/ninja/engine/o0o0OOOO;ZZZ)Z
    .locals 20

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p7, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    if-nez p2, :cond_1

    .line 6
    .line 7
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO0;->o00000()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_2

    .line 12
    .line 13
    return v0

    .line 14
    :cond_1
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO0;->o00000O0()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_2

    .line 19
    .line 20
    return v0

    .line 21
    :cond_2
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->o00O0OO()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-virtual/range {p4 .. p4}, Lcom/ninja/engine/o0o0OOOO;->OooO0OO()Lcom/ninja/engine/oO00oOO0;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual/range {p4 .. p4}, Lcom/ninja/engine/o0o0OOOO;->OooO0oO()Lcom/ninja/engine/oO00oOO0;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual/range {p4 .. p4}, Lcom/ninja/engine/o0o0OOOO;->OooO0o0()Lcom/ninja/engine/oO00oOO0;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual/range {p4 .. p4}, Lcom/ninja/engine/o0o0OOOO;->OooO()Lcom/ninja/engine/oO00oOO0;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual/range {p4 .. p4}, Lcom/ninja/engine/o0o0OOOO;->OooO0o()Lcom/ninja/engine/oO00oOO0;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    iget-object v7, v2, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 46
    .line 47
    aget-object v7, v7, p3

    .line 48
    .line 49
    iget-object v3, v3, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 50
    .line 51
    add-int/lit8 v8, p3, 0x1

    .line 52
    .line 53
    aget-object v3, v3, v8

    .line 54
    .line 55
    iget-object v9, v7, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 56
    .line 57
    if-eqz v9, :cond_23

    .line 58
    .line 59
    iget-object v10, v3, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 60
    .line 61
    if-nez v10, :cond_3

    .line 62
    .line 63
    goto/16 :goto_10

    .line 64
    .line 65
    :cond_3
    invoke-virtual {v9}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    .line 66
    .line 67
    .line 68
    move-result v9

    .line 69
    if-eqz v9, :cond_23

    .line 70
    .line 71
    iget-object v9, v3, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 72
    .line 73
    invoke-virtual {v9}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    .line 74
    .line 75
    .line 76
    move-result v9

    .line 77
    if-nez v9, :cond_4

    .line 78
    .line 79
    goto/16 :goto_10

    .line 80
    .line 81
    :cond_4
    if-eqz v4, :cond_23

    .line 82
    .line 83
    if-nez v5, :cond_5

    .line 84
    .line 85
    goto/16 :goto_10

    .line 86
    .line 87
    :cond_5
    iget-object v7, v7, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 88
    .line 89
    invoke-virtual {v7}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    iget-object v9, v4, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 94
    .line 95
    aget-object v9, v9, p3

    .line 96
    .line 97
    invoke-virtual {v9}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    add-int/2addr v7, v9

    .line 102
    iget-object v3, v3, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 103
    .line 104
    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    iget-object v9, v5, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 109
    .line 110
    aget-object v9, v9, v8

    .line 111
    .line 112
    invoke-virtual {v9}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 113
    .line 114
    .line 115
    move-result v9

    .line 116
    sub-int/2addr v3, v9

    .line 117
    sub-int v9, v3, v7

    .line 118
    .line 119
    if-gtz v9, :cond_6

    .line 120
    .line 121
    return v0

    .line 122
    :cond_6
    new-instance v10, Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 123
    .line 124
    invoke-direct {v10}, Lcom/ninja/engine/o0OOoooO$OooO00o;-><init>()V

    .line 125
    .line 126
    .line 127
    move-object v13, v2

    .line 128
    const/4 v11, 0x0

    .line 129
    const/4 v12, 0x0

    .line 130
    const/4 v14, 0x0

    .line 131
    const/4 v15, 0x0

    .line 132
    :goto_0
    const/16 v17, 0x0

    .line 133
    .line 134
    const/4 v0, 0x1

    .line 135
    if-nez v11, :cond_f

    .line 136
    .line 137
    invoke-static {v0, v13}, Lcom/ninja/engine/oOO0oO0o;->OooO00o(ILcom/ninja/engine/oO00oOO0;)Z

    .line 138
    .line 139
    .line 140
    move-result v18

    .line 141
    const/16 v16, 0x0

    .line 142
    .line 143
    if-nez v18, :cond_7

    .line 144
    .line 145
    return v16

    .line 146
    :cond_7
    iget-object v0, v13, Lcom/ninja/engine/oO00oOO0;->Ooooo00:[Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 147
    .line 148
    aget-object v0, v0, p2

    .line 149
    .line 150
    move-object/from16 v18, v2

    .line 151
    .line 152
    sget-object v2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 153
    .line 154
    if-ne v0, v2, :cond_8

    .line 155
    .line 156
    return v16

    .line 157
    :cond_8
    invoke-virtual {v13}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-eqz v0, :cond_9

    .line 162
    .line 163
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->oo00o()Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    sget v2, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooOO0O:I

    .line 168
    .line 169
    move/from16 v19, v11

    .line 170
    .line 171
    const/4 v11, 0x1

    .line 172
    invoke-static {v11, v13, v0, v10, v2}, Lcom/ninja/engine/oO00oOO;->o00O0Oo0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/o0OOoooO$OooO00o;I)Z

    .line 173
    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_9
    move/from16 v19, v11

    .line 177
    .line 178
    :goto_1
    iget-object v0, v13, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 179
    .line 180
    aget-object v0, v0, p3

    .line 181
    .line 182
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    add-int/2addr v15, v0

    .line 187
    if-nez p2, :cond_a

    .line 188
    .line 189
    invoke-virtual {v13}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    :goto_2
    add-int/2addr v15, v0

    .line 194
    goto :goto_3

    .line 195
    :cond_a
    invoke-virtual {v13}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    goto :goto_2

    .line 200
    :goto_3
    iget-object v0, v13, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 201
    .line 202
    aget-object v0, v0, v8

    .line 203
    .line 204
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    add-int/2addr v15, v0

    .line 209
    add-int/lit8 v14, v14, 0x1

    .line 210
    .line 211
    invoke-virtual {v13}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    const/16 v2, 0x8

    .line 216
    .line 217
    if-eq v0, v2, :cond_b

    .line 218
    .line 219
    add-int/lit8 v12, v12, 0x1

    .line 220
    .line 221
    :cond_b
    iget-object v0, v13, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 222
    .line 223
    aget-object v0, v0, v8

    .line 224
    .line 225
    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 226
    .line 227
    if-eqz v0, :cond_d

    .line 228
    .line 229
    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 230
    .line 231
    iget-object v2, v0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 232
    .line 233
    aget-object v2, v2, p3

    .line 234
    .line 235
    iget-object v2, v2, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 236
    .line 237
    if-eqz v2, :cond_d

    .line 238
    .line 239
    iget-object v2, v2, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 240
    .line 241
    if-eq v2, v13, :cond_c

    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_c
    move-object/from16 v17, v0

    .line 245
    .line 246
    :cond_d
    :goto_4
    if-eqz v17, :cond_e

    .line 247
    .line 248
    move-object/from16 v13, v17

    .line 249
    .line 250
    move/from16 v11, v19

    .line 251
    .line 252
    goto :goto_5

    .line 253
    :cond_e
    const/4 v11, 0x1

    .line 254
    :goto_5
    move-object/from16 v2, v18

    .line 255
    .line 256
    goto :goto_0

    .line 257
    :cond_f
    move-object/from16 v18, v2

    .line 258
    .line 259
    const/4 v0, 0x0

    .line 260
    if-nez v12, :cond_10

    .line 261
    .line 262
    return v0

    .line 263
    :cond_10
    if-eq v12, v14, :cond_11

    .line 264
    .line 265
    return v0

    .line 266
    :cond_11
    if-ge v9, v15, :cond_12

    .line 267
    .line 268
    return v0

    .line 269
    :cond_12
    sub-int/2addr v9, v15

    .line 270
    const/4 v0, 0x2

    .line 271
    if-eqz p5, :cond_14

    .line 272
    .line 273
    add-int/lit8 v2, v12, 0x1

    .line 274
    .line 275
    div-int/2addr v9, v2

    .line 276
    :cond_13
    const/4 v2, 0x1

    .line 277
    goto :goto_6

    .line 278
    :cond_14
    if-eqz p6, :cond_13

    .line 279
    .line 280
    if-le v12, v0, :cond_13

    .line 281
    .line 282
    div-int/2addr v9, v12

    .line 283
    const/4 v2, 0x1

    .line 284
    sub-int/2addr v9, v2

    .line 285
    :goto_6
    if-ne v12, v2, :cond_17

    .line 286
    .line 287
    if-nez p2, :cond_15

    .line 288
    .line 289
    invoke-virtual {v6}, Lcom/ninja/engine/oO00oOO0;->OooOooo()F

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    goto :goto_7

    .line 294
    :cond_15
    invoke-virtual {v6}, Lcom/ninja/engine/oO00oOO0;->Oooooo0()F

    .line 295
    .line 296
    .line 297
    move-result v0

    .line 298
    :goto_7
    const/high16 v2, 0x3f000000    # 0.5f

    .line 299
    .line 300
    int-to-float v3, v7

    .line 301
    add-float/2addr v3, v2

    .line 302
    int-to-float v2, v9

    .line 303
    mul-float v2, v2, v0

    .line 304
    .line 305
    add-float/2addr v3, v2

    .line 306
    float-to-int v0, v3

    .line 307
    if-nez p2, :cond_16

    .line 308
    .line 309
    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 310
    .line 311
    .line 312
    move-result v2

    .line 313
    add-int/2addr v2, v0

    .line 314
    invoke-virtual {v4, v0, v2}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    .line 315
    .line 316
    .line 317
    goto :goto_8

    .line 318
    :cond_16
    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    add-int/2addr v2, v0

    .line 323
    invoke-virtual {v4, v0, v2}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    .line 324
    .line 325
    .line 326
    :goto_8
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->oo00o()Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    const/4 v2, 0x1

    .line 331
    invoke-static {v2, v4, v0, v1}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    .line 332
    .line 333
    .line 334
    return v2

    .line 335
    :cond_17
    if-eqz p5, :cond_1e

    .line 336
    .line 337
    add-int/2addr v7, v9

    .line 338
    move-object/from16 v0, v18

    .line 339
    .line 340
    const/4 v3, 0x0

    .line 341
    :goto_9
    if-nez v3, :cond_22

    .line 342
    .line 343
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    .line 344
    .line 345
    .line 346
    move-result v4

    .line 347
    const/16 v5, 0x8

    .line 348
    .line 349
    if-ne v4, v5, :cond_19

    .line 350
    .line 351
    if-nez p2, :cond_18

    .line 352
    .line 353
    invoke-virtual {v0, v7, v7}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    .line 354
    .line 355
    .line 356
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->oo00o()Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 357
    .line 358
    .line 359
    move-result-object v4

    .line 360
    invoke-static {v2, v0, v4, v1}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    .line 361
    .line 362
    .line 363
    goto :goto_a

    .line 364
    :cond_18
    invoke-virtual {v0, v7, v7}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    .line 365
    .line 366
    .line 367
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->oo00o()Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 368
    .line 369
    .line 370
    move-result-object v4

    .line 371
    invoke-static {v2, v0, v4}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    .line 372
    .line 373
    .line 374
    :goto_a
    move-object/from16 v2, p1

    .line 375
    .line 376
    const/4 v4, 0x0

    .line 377
    goto :goto_d

    .line 378
    :cond_19
    iget-object v2, v0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 379
    .line 380
    aget-object v2, v2, p3

    .line 381
    .line 382
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 383
    .line 384
    .line 385
    move-result v2

    .line 386
    add-int/2addr v7, v2

    .line 387
    if-nez p2, :cond_1a

    .line 388
    .line 389
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 390
    .line 391
    .line 392
    move-result v2

    .line 393
    add-int/2addr v2, v7

    .line 394
    invoke-virtual {v0, v7, v2}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    .line 395
    .line 396
    .line 397
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->oo00o()Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    const/4 v4, 0x1

    .line 402
    invoke-static {v4, v0, v2, v1}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    .line 403
    .line 404
    .line 405
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 406
    .line 407
    .line 408
    move-result v2

    .line 409
    :goto_b
    add-int/2addr v7, v2

    .line 410
    goto :goto_c

    .line 411
    :cond_1a
    const/4 v4, 0x1

    .line 412
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 413
    .line 414
    .line 415
    move-result v2

    .line 416
    add-int/2addr v2, v7

    .line 417
    invoke-virtual {v0, v7, v2}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    .line 418
    .line 419
    .line 420
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->oo00o()Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 421
    .line 422
    .line 423
    move-result-object v2

    .line 424
    invoke-static {v4, v0, v2}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    goto :goto_b

    .line 432
    :goto_c
    iget-object v2, v0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 433
    .line 434
    aget-object v2, v2, v8

    .line 435
    .line 436
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 437
    .line 438
    .line 439
    move-result v2

    .line 440
    add-int/2addr v7, v2

    .line 441
    add-int/2addr v7, v9

    .line 442
    goto :goto_a

    .line 443
    :goto_d
    invoke-virtual {v0, v2, v4}, Lcom/ninja/engine/oO00oOO0;->OooO0oO(Lcom/ninja/engine/o0O0OOo0;Z)V

    .line 444
    .line 445
    .line 446
    iget-object v4, v0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 447
    .line 448
    aget-object v4, v4, v8

    .line 449
    .line 450
    iget-object v4, v4, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 451
    .line 452
    if-eqz v4, :cond_1b

    .line 453
    .line 454
    iget-object v4, v4, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 455
    .line 456
    iget-object v6, v4, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 457
    .line 458
    aget-object v6, v6, p3

    .line 459
    .line 460
    iget-object v6, v6, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 461
    .line 462
    if-eqz v6, :cond_1b

    .line 463
    .line 464
    iget-object v6, v6, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 465
    .line 466
    if-eq v6, v0, :cond_1c

    .line 467
    .line 468
    :cond_1b
    move-object/from16 v4, v17

    .line 469
    .line 470
    :cond_1c
    if-eqz v4, :cond_1d

    .line 471
    .line 472
    move-object v0, v4

    .line 473
    goto :goto_e

    .line 474
    :cond_1d
    const/4 v3, 0x1

    .line 475
    :goto_e
    const/4 v2, 0x1

    .line 476
    goto/16 :goto_9

    .line 477
    .line 478
    :cond_1e
    if-eqz p6, :cond_21

    .line 479
    .line 480
    if-ne v12, v0, :cond_20

    .line 481
    .line 482
    if-nez p2, :cond_1f

    .line 483
    .line 484
    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 485
    .line 486
    .line 487
    move-result v0

    .line 488
    add-int/2addr v0, v7

    .line 489
    invoke-virtual {v4, v7, v0}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    .line 490
    .line 491
    .line 492
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 493
    .line 494
    .line 495
    move-result v0

    .line 496
    sub-int v0, v3, v0

    .line 497
    .line 498
    invoke-virtual {v5, v0, v3}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    .line 499
    .line 500
    .line 501
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->oo00o()Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    const/4 v2, 0x1

    .line 506
    invoke-static {v2, v4, v0, v1}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    .line 507
    .line 508
    .line 509
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->oo00o()Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    invoke-static {v2, v5, v0, v1}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    .line 514
    .line 515
    .line 516
    goto :goto_f

    .line 517
    :cond_1f
    const/4 v2, 0x1

    .line 518
    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 519
    .line 520
    .line 521
    move-result v0

    .line 522
    add-int/2addr v0, v7

    .line 523
    invoke-virtual {v4, v7, v0}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    sub-int v0, v3, v0

    .line 531
    .line 532
    invoke-virtual {v5, v0, v3}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    .line 533
    .line 534
    .line 535
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->oo00o()Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 536
    .line 537
    .line 538
    move-result-object v0

    .line 539
    invoke-static {v2, v4, v0}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    .line 540
    .line 541
    .line 542
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->oo00o()Lcom/ninja/engine/o0OOoooO$OooO0O0;

    .line 543
    .line 544
    .line 545
    move-result-object v0

    .line 546
    invoke-static {v2, v5, v0}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    .line 547
    .line 548
    .line 549
    :goto_f
    return v2

    .line 550
    :cond_20
    const/4 v0, 0x0

    .line 551
    return v0

    .line 552
    :cond_21
    const/4 v2, 0x1

    .line 553
    :cond_22
    return v2

    .line 554
    :cond_23
    :goto_10
    return v0
.end method

.method public static OooO0oO(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/oO00oOO0;Z)V
    .locals 7

    .line 1
    invoke-virtual {p3}, Lcom/ninja/engine/oO00oOO0;->OooOooo()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p3, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p3, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    add-int/2addr v1, v2

    .line 20
    iget-object v2, p3, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 21
    .line 22
    iget-object v2, v2, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    iget-object v3, p3, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 29
    .line 30
    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    sub-int/2addr v2, v3

    .line 35
    if-lt v2, v1, :cond_4

    .line 36
    .line 37
    invoke-virtual {p3}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-virtual {p3}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    const/16 v5, 0x8

    .line 46
    .line 47
    const/high16 v6, 0x3f000000    # 0.5f

    .line 48
    .line 49
    if-eq v4, v5, :cond_3

    .line 50
    .line 51
    iget v4, p3, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    .line 52
    .line 53
    const/4 v5, 0x2

    .line 54
    if-ne v4, v5, :cond_1

    .line 55
    .line 56
    instance-of v3, p1, Lcom/ninja/engine/oO00oOO;

    .line 57
    .line 58
    if-eqz v3, :cond_0

    .line 59
    .line 60
    :goto_0
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    goto :goto_0

    .line 70
    :goto_1
    invoke-virtual {p3}, Lcom/ninja/engine/oO00oOO0;->OooOooo()F

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    mul-float v3, v3, v6

    .line 75
    .line 76
    int-to-float p1, p1

    .line 77
    mul-float v3, v3, p1

    .line 78
    .line 79
    float-to-int v3, v3

    .line 80
    goto :goto_2

    .line 81
    :cond_1
    if-nez v4, :cond_2

    .line 82
    .line 83
    sub-int v3, v2, v1

    .line 84
    .line 85
    :cond_2
    :goto_2
    iget p1, p3, Lcom/ninja/engine/oO00oOO0;->OooOoO:I

    .line 86
    .line 87
    invoke-static {p1, v3}, Ljava/lang/Math;->max(II)I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    iget p1, p3, Lcom/ninja/engine/oO00oOO0;->OooOoOO:I

    .line 92
    .line 93
    if-lez p1, :cond_3

    .line 94
    .line 95
    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    :cond_3
    sub-int/2addr v2, v1

    .line 100
    sub-int/2addr v2, v3

    .line 101
    int-to-float p1, v2

    .line 102
    mul-float v0, v0, p1

    .line 103
    .line 104
    add-float/2addr v0, v6

    .line 105
    float-to-int p1, v0

    .line 106
    add-int/2addr v1, p1

    .line 107
    add-int/2addr v3, v1

    .line 108
    invoke-virtual {p3, v1, v3}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    .line 109
    .line 110
    .line 111
    add-int/lit8 p0, p0, 0x1

    .line 112
    .line 113
    invoke-static {p0, p3, p2, p4}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    .line 114
    .line 115
    .line 116
    :cond_4
    return-void
.end method

.method public static OooO0oo(ILcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/oO00oOO0;)V
    .locals 6

    .line 1
    invoke-virtual {p2}, Lcom/ninja/engine/oO00oOO0;->Oooooo0()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p2, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p2, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 14
    .line 15
    iget-object v2, v2, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iget-object v3, p2, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    add-int/2addr v3, v1

    .line 28
    iget-object v4, p2, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 29
    .line 30
    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    sub-int v4, v2, v4

    .line 35
    .line 36
    const/high16 v5, 0x3f000000    # 0.5f

    .line 37
    .line 38
    if-ne v1, v2, :cond_0

    .line 39
    .line 40
    const/high16 v0, 0x3f000000    # 0.5f

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move v1, v3

    .line 44
    move v2, v4

    .line 45
    :goto_0
    invoke-virtual {p2}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    sub-int v4, v2, v1

    .line 50
    .line 51
    sub-int/2addr v4, v3

    .line 52
    if-le v1, v2, :cond_1

    .line 53
    .line 54
    sub-int v4, v1, v2

    .line 55
    .line 56
    sub-int/2addr v4, v3

    .line 57
    :cond_1
    if-lez v4, :cond_2

    .line 58
    .line 59
    int-to-float v4, v4

    .line 60
    mul-float v0, v0, v4

    .line 61
    .line 62
    add-float/2addr v0, v5

    .line 63
    :goto_1
    float-to-int v0, v0

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    int-to-float v4, v4

    .line 66
    mul-float v0, v0, v4

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :goto_2
    add-int v4, v1, v0

    .line 70
    .line 71
    add-int v5, v4, v3

    .line 72
    .line 73
    if-le v1, v2, :cond_3

    .line 74
    .line 75
    sub-int v4, v1, v0

    .line 76
    .line 77
    sub-int v5, v4, v3

    .line 78
    .line 79
    :cond_3
    invoke-virtual {p2, v4, v5}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    .line 80
    .line 81
    .line 82
    add-int/lit8 p0, p0, 0x1

    .line 83
    .line 84
    invoke-static {p0, p2, p1}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public static OooOO0(Lcom/ninja/engine/oO00oOO;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V
    .locals 13

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v1

    const/4 v2, 0x0

    sput v2, Lcom/ninja/engine/oOO0oO0o;->OooO0o0:I

    sput v2, Lcom/ninja/engine/oOO0oO0o;->OooO0o:I

    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o000OO()V

    invoke-virtual {p0}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v4, :cond_0

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v6}, Lcom/ninja/engine/oO00oOO0;->o000OO()V

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO;->o00O0OO()Z

    move-result v5

    sget-object v6, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v0, v6, :cond_1

    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v0

    invoke-virtual {p0, v2, v0}, Lcom/ninja/engine/oO00oOO0;->o000Ooo(II)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0, v2}, Lcom/ninja/engine/oO00oOO0;->o000O0O(I)V

    :goto_1
    const/4 v0, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    :goto_2
    const/high16 v8, 0x3f000000    # 0.5f

    const/4 v9, -0x1

    const/4 v10, 0x1

    if-ge v0, v4, :cond_7

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/ninja/engine/oO00oOO0;

    instance-of v12, v11, Lcom/ninja/engine/oo0oooOO;

    if-eqz v12, :cond_5

    check-cast v11, Lcom/ninja/engine/oo0oooOO;

    invoke-virtual {v11}, Lcom/ninja/engine/oo0oooOO;->o000ooOO()I

    move-result v12

    if-ne v12, v10, :cond_6

    invoke-virtual {v11}, Lcom/ninja/engine/oo0oooOO;->o000ooo0()I

    move-result v6

    if-eq v6, v9, :cond_2

    invoke-virtual {v11}, Lcom/ninja/engine/oo0oooOO;->o000ooo0()I

    move-result v6

    :goto_3
    invoke-virtual {v11, v6}, Lcom/ninja/engine/oo0oooOO;->o00O000(I)V

    goto :goto_4

    :cond_2
    invoke-virtual {v11}, Lcom/ninja/engine/oo0oooOO;->o000oooO()I

    move-result v6

    if-eq v6, v9, :cond_3

    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00000()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v6

    invoke-virtual {v11}, Lcom/ninja/engine/oo0oooOO;->o000oooO()I

    move-result v8

    sub-int/2addr v6, v8

    goto :goto_3

    :cond_3
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00000()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-virtual {v11}, Lcom/ninja/engine/oo0oooOO;->o000oooo()F

    move-result v6

    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    move-result v9

    int-to-float v9, v9

    mul-float v6, v6, v9

    add-float/2addr v6, v8

    float-to-int v6, v6

    goto :goto_3

    :cond_4
    :goto_4
    const/4 v6, 0x1

    goto :goto_5

    :cond_5
    instance-of v8, v11, Lcom/ninja/engine/o0O0oOoo;

    if-eqz v8, :cond_6

    check-cast v11, Lcom/ninja/engine/o0O0oOoo;

    invoke-virtual {v11}, Lcom/ninja/engine/o0O0oOoo;->o000oooo()I

    move-result v8

    if-nez v8, :cond_6

    const/4 v7, 0x1

    :cond_6
    :goto_5
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_7
    if-eqz v6, :cond_9

    const/4 v0, 0x0

    :goto_6
    if-ge v0, v4, :cond_9

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ninja/engine/oO00oOO0;

    instance-of v11, v6, Lcom/ninja/engine/oo0oooOO;

    if-eqz v11, :cond_8

    check-cast v6, Lcom/ninja/engine/oo0oooOO;

    invoke-virtual {v6}, Lcom/ninja/engine/oo0oooOO;->o000ooOO()I

    move-result v11

    if-ne v11, v10, :cond_8

    invoke-static {v2, v6, p1, v5}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    :cond_8
    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    :cond_9
    invoke-static {v2, p0, p1, v5}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    if-eqz v7, :cond_b

    const/4 v0, 0x0

    :goto_7
    if-ge v0, v4, :cond_b

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ninja/engine/oO00oOO0;

    instance-of v7, v6, Lcom/ninja/engine/o0O0oOoo;

    if-eqz v7, :cond_a

    check-cast v6, Lcom/ninja/engine/o0O0oOoo;

    invoke-virtual {v6}, Lcom/ninja/engine/o0O0oOoo;->o000oooo()I

    move-result v7

    if-nez v7, :cond_a

    invoke-static {v2, v6, p1, v2, v5}, Lcom/ninja/engine/oOO0oO0o;->OooO0Oo(ILcom/ninja/engine/o0O0oOoo;Lcom/ninja/engine/o0OOoooO$OooO0O0;IZ)V

    :cond_a
    add-int/lit8 v0, v0, 0x1

    goto :goto_7

    :cond_b
    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v1, v0, :cond_c

    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v0

    invoke-virtual {p0, v2, v0}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    goto :goto_8

    :cond_c
    invoke-virtual {p0, v2}, Lcom/ninja/engine/oO00oOO0;->o000Oo0(I)V

    :goto_8
    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v6, 0x0

    :goto_9
    if-ge v0, v4, :cond_12

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ninja/engine/oO00oOO0;

    instance-of v11, v7, Lcom/ninja/engine/oo0oooOO;

    if-eqz v11, :cond_10

    check-cast v7, Lcom/ninja/engine/oo0oooOO;

    invoke-virtual {v7}, Lcom/ninja/engine/oo0oooOO;->o000ooOO()I

    move-result v11

    if-nez v11, :cond_11

    invoke-virtual {v7}, Lcom/ninja/engine/oo0oooOO;->o000ooo0()I

    move-result v1

    if-eq v1, v9, :cond_d

    invoke-virtual {v7}, Lcom/ninja/engine/oo0oooOO;->o000ooo0()I

    move-result v1

    :goto_a
    invoke-virtual {v7, v1}, Lcom/ninja/engine/oo0oooOO;->o00O000(I)V

    goto :goto_b

    :cond_d
    invoke-virtual {v7}, Lcom/ninja/engine/oo0oooOO;->o000oooO()I

    move-result v1

    if-eq v1, v9, :cond_e

    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00000O0()Z

    move-result v1

    if-eqz v1, :cond_e

    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v1

    invoke-virtual {v7}, Lcom/ninja/engine/oo0oooOO;->o000oooO()I

    move-result v11

    sub-int/2addr v1, v11

    goto :goto_a

    :cond_e
    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->o00000O0()Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-virtual {v7}, Lcom/ninja/engine/oo0oooOO;->o000oooo()F

    move-result v1

    invoke-virtual {p0}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v11

    int-to-float v11, v11

    mul-float v1, v1, v11

    add-float/2addr v1, v8

    float-to-int v1, v1

    goto :goto_a

    :cond_f
    :goto_b
    const/4 v1, 0x1

    goto :goto_c

    :cond_10
    instance-of v11, v7, Lcom/ninja/engine/o0O0oOoo;

    if-eqz v11, :cond_11

    check-cast v7, Lcom/ninja/engine/o0O0oOoo;

    invoke-virtual {v7}, Lcom/ninja/engine/o0O0oOoo;->o000oooo()I

    move-result v7

    if-ne v7, v10, :cond_11

    const/4 v6, 0x1

    :cond_11
    :goto_c
    add-int/lit8 v0, v0, 0x1

    goto :goto_9

    :cond_12
    if-eqz v1, :cond_14

    const/4 v0, 0x0

    :goto_d
    if-ge v0, v4, :cond_14

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oO00oOO0;

    instance-of v7, v1, Lcom/ninja/engine/oo0oooOO;

    if-eqz v7, :cond_13

    check-cast v1, Lcom/ninja/engine/oo0oooOO;

    invoke-virtual {v1}, Lcom/ninja/engine/oo0oooOO;->o000ooOO()I

    move-result v7

    if-nez v7, :cond_13

    invoke-static {v10, v1, p1}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    :cond_13
    add-int/lit8 v0, v0, 0x1

    goto :goto_d

    :cond_14
    invoke-static {v2, p0, p1}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    if-eqz v6, :cond_16

    const/4 p0, 0x0

    :goto_e
    if-ge p0, v4, :cond_16

    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oO00oOO0;

    instance-of v1, v0, Lcom/ninja/engine/o0O0oOoo;

    if-eqz v1, :cond_15

    check-cast v0, Lcom/ninja/engine/o0O0oOoo;

    invoke-virtual {v0}, Lcom/ninja/engine/o0O0oOoo;->o000oooo()I

    move-result v1

    if-ne v1, v10, :cond_15

    invoke-static {v2, v0, p1, v10, v5}, Lcom/ninja/engine/oOO0oO0o;->OooO0Oo(ILcom/ninja/engine/o0O0oOoo;Lcom/ninja/engine/o0OOoooO$OooO0O0;IZ)V

    :cond_15
    add-int/lit8 p0, p0, 0x1

    goto :goto_e

    :cond_16
    const/4 p0, 0x0

    :goto_f
    if-ge p0, v4, :cond_1a

    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    move-result v1

    if-eqz v1, :cond_19

    invoke-static {v2, v0}, Lcom/ninja/engine/oOO0oO0o;->OooO00o(ILcom/ninja/engine/oO00oOO0;)Z

    move-result v1

    if-eqz v1, :cond_19

    sget-object v1, Lcom/ninja/engine/oOO0oO0o;->OooO0OO:Lcom/ninja/engine/o0OOoooO$OooO00o;

    sget v6, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooOO0O:I

    invoke-static {v2, v0, p1, v1, v6}, Lcom/ninja/engine/oO00oOO;->o00O0Oo0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/o0OOoooO$OooO00o;I)Z

    instance-of v1, v0, Lcom/ninja/engine/oo0oooOO;

    if-eqz v1, :cond_18

    move-object v1, v0

    check-cast v1, Lcom/ninja/engine/oo0oooOO;

    invoke-virtual {v1}, Lcom/ninja/engine/oo0oooOO;->o000ooOO()I

    move-result v1

    if-nez v1, :cond_17

    :goto_10
    invoke-static {v2, v0, p1}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    goto :goto_11

    :cond_17
    invoke-static {v2, v0, p1, v5}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    goto :goto_11

    :cond_18
    invoke-static {v2, v0, p1, v5}, Lcom/ninja/engine/oOO0oO0o;->OooO0O0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Z)V

    goto :goto_10

    :cond_19
    :goto_11
    add-int/lit8 p0, p0, 0x1

    goto :goto_f

    :cond_1a
    return-void
.end method

.method public static OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/oO00oOO0;->o00000o0()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    sget v2, Lcom/ninja/engine/oOO0oO0o;->OooO0o:I

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    add-int/2addr v2, v3

    .line 16
    sput v2, Lcom/ninja/engine/oOO0oO0o;->OooO0o:I

    .line 17
    .line 18
    instance-of v2, v0, Lcom/ninja/engine/oO00oOO;

    .line 19
    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    add-int/lit8 v2, p0, 0x1

    .line 29
    .line 30
    invoke-static {v2, v0}, Lcom/ninja/engine/oOO0oO0o;->OooO00o(ILcom/ninja/engine/oO00oOO0;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    new-instance v4, Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 37
    .line 38
    invoke-direct {v4}, Lcom/ninja/engine/o0OOoooO$OooO00o;-><init>()V

    .line 39
    .line 40
    .line 41
    sget v5, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooOO0O:I

    .line 42
    .line 43
    invoke-static {v2, v0, v1, v4, v5}, Lcom/ninja/engine/oO00oOO;->o00O0Oo0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/o0OOoooO$OooO00o;I)Z

    .line 44
    .line 45
    .line 46
    :cond_1
    sget-object v2, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    sget-object v4, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 53
    .line 54
    invoke-virtual {v0, v4}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    const/4 v8, 0x0

    .line 71
    const/16 v9, 0x8

    .line 72
    .line 73
    if-eqz v7, :cond_d

    .line 74
    .line 75
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-eqz v7, :cond_d

    .line 80
    .line 81
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    :cond_2
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    if-eqz v7, :cond_d

    .line 94
    .line 95
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    check-cast v7, Lcom/ninja/engine/oOo00ooO;

    .line 100
    .line 101
    iget-object v11, v7, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 102
    .line 103
    add-int/lit8 v12, p0, 0x1

    .line 104
    .line 105
    invoke-static {v12, v11}, Lcom/ninja/engine/oOO0oO0o;->OooO00o(ILcom/ninja/engine/oO00oOO0;)Z

    .line 106
    .line 107
    .line 108
    move-result v13

    .line 109
    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    .line 110
    .line 111
    .line 112
    move-result v14

    .line 113
    if-eqz v14, :cond_3

    .line 114
    .line 115
    if-eqz v13, :cond_3

    .line 116
    .line 117
    new-instance v14, Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 118
    .line 119
    invoke-direct {v14}, Lcom/ninja/engine/o0OOoooO$OooO00o;-><init>()V

    .line 120
    .line 121
    .line 122
    sget v15, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooOO0O:I

    .line 123
    .line 124
    invoke-static {v12, v11, v1, v14, v15}, Lcom/ninja/engine/oO00oOO;->o00O0Oo0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/o0OOoooO$OooO00o;I)Z

    .line 125
    .line 126
    .line 127
    :cond_3
    iget-object v14, v11, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 128
    .line 129
    if-ne v7, v14, :cond_4

    .line 130
    .line 131
    iget-object v14, v11, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 132
    .line 133
    iget-object v14, v14, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 134
    .line 135
    if-eqz v14, :cond_4

    .line 136
    .line 137
    invoke-virtual {v14}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    .line 138
    .line 139
    .line 140
    move-result v14

    .line 141
    if-nez v14, :cond_5

    .line 142
    .line 143
    :cond_4
    iget-object v14, v11, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 144
    .line 145
    if-ne v7, v14, :cond_6

    .line 146
    .line 147
    iget-object v14, v11, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 148
    .line 149
    iget-object v14, v14, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 150
    .line 151
    if-eqz v14, :cond_6

    .line 152
    .line 153
    invoke-virtual {v14}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    .line 154
    .line 155
    .line 156
    move-result v14

    .line 157
    if-eqz v14, :cond_6

    .line 158
    .line 159
    :cond_5
    const/4 v14, 0x1

    .line 160
    goto :goto_1

    .line 161
    :cond_6
    const/4 v14, 0x0

    .line 162
    :goto_1
    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 163
    .line 164
    .line 165
    move-result-object v15

    .line 166
    sget-object v10, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 167
    .line 168
    if-ne v15, v10, :cond_9

    .line 169
    .line 170
    if-eqz v13, :cond_7

    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_7
    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    if-ne v7, v10, :cond_2

    .line 178
    .line 179
    iget v7, v11, Lcom/ninja/engine/oO00oOO0;->OooOooO:I

    .line 180
    .line 181
    if-ltz v7, :cond_2

    .line 182
    .line 183
    iget v7, v11, Lcom/ninja/engine/oO00oOO0;->OooOoo:I

    .line 184
    .line 185
    if-ltz v7, :cond_2

    .line 186
    .line 187
    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    .line 188
    .line 189
    .line 190
    move-result v7

    .line 191
    if-eq v7, v9, :cond_8

    .line 192
    .line 193
    iget v7, v11, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    .line 194
    .line 195
    if-nez v7, :cond_2

    .line 196
    .line 197
    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    cmpl-float v7, v7, v8

    .line 202
    .line 203
    if-nez v7, :cond_2

    .line 204
    .line 205
    :cond_8
    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->o000000()Z

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    if-nez v7, :cond_2

    .line 210
    .line 211
    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->o000000O()Z

    .line 212
    .line 213
    .line 214
    move-result v7

    .line 215
    if-nez v7, :cond_2

    .line 216
    .line 217
    if-eqz v14, :cond_2

    .line 218
    .line 219
    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->o000000()Z

    .line 220
    .line 221
    .line 222
    move-result v7

    .line 223
    if-nez v7, :cond_2

    .line 224
    .line 225
    invoke-static {v12, v0, v1, v11}, Lcom/ninja/engine/oOO0oO0o;->OooO(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/oO00oOO0;)V

    .line 226
    .line 227
    .line 228
    goto/16 :goto_0

    .line 229
    .line 230
    :cond_9
    :goto_2
    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    .line 231
    .line 232
    .line 233
    move-result v10

    .line 234
    if-eqz v10, :cond_a

    .line 235
    .line 236
    goto/16 :goto_0

    .line 237
    .line 238
    :cond_a
    iget-object v10, v11, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 239
    .line 240
    if-ne v7, v10, :cond_b

    .line 241
    .line 242
    iget-object v13, v11, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 243
    .line 244
    iget-object v13, v13, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 245
    .line 246
    if-nez v13, :cond_b

    .line 247
    .line 248
    invoke-virtual {v10}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 249
    .line 250
    .line 251
    move-result v7

    .line 252
    add-int/2addr v7, v5

    .line 253
    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 254
    .line 255
    .line 256
    move-result v10

    .line 257
    add-int/2addr v10, v7

    .line 258
    invoke-virtual {v11, v7, v10}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    .line 259
    .line 260
    .line 261
    :goto_3
    invoke-static {v12, v11, v1}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    .line 262
    .line 263
    .line 264
    goto/16 :goto_0

    .line 265
    .line 266
    :cond_b
    iget-object v13, v11, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 267
    .line 268
    if-ne v7, v13, :cond_c

    .line 269
    .line 270
    iget-object v7, v10, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 271
    .line 272
    if-nez v7, :cond_c

    .line 273
    .line 274
    invoke-virtual {v13}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 275
    .line 276
    .line 277
    move-result v7

    .line 278
    sub-int v7, v5, v7

    .line 279
    .line 280
    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 281
    .line 282
    .line 283
    move-result v10

    .line 284
    sub-int v10, v7, v10

    .line 285
    .line 286
    invoke-virtual {v11, v10, v7}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    .line 287
    .line 288
    .line 289
    goto :goto_3

    .line 290
    :cond_c
    if-eqz v14, :cond_2

    .line 291
    .line 292
    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->o000000()Z

    .line 293
    .line 294
    .line 295
    move-result v7

    .line 296
    if-nez v7, :cond_2

    .line 297
    .line 298
    invoke-static {v12, v1, v11}, Lcom/ninja/engine/oOO0oO0o;->OooO0oo(ILcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/oO00oOO0;)V

    .line 299
    .line 300
    .line 301
    goto/16 :goto_0

    .line 302
    .line 303
    :cond_d
    instance-of v2, v0, Lcom/ninja/engine/oo0oooOO;

    .line 304
    .line 305
    if-eqz v2, :cond_e

    .line 306
    .line 307
    return-void

    .line 308
    :cond_e
    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    if-eqz v2, :cond_1a

    .line 313
    .line 314
    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    if-eqz v2, :cond_1a

    .line 319
    .line 320
    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    .line 321
    .line 322
    .line 323
    move-result-object v2

    .line 324
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    :cond_f
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 329
    .line 330
    .line 331
    move-result v4

    .line 332
    if-eqz v4, :cond_1a

    .line 333
    .line 334
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v4

    .line 338
    check-cast v4, Lcom/ninja/engine/oOo00ooO;

    .line 339
    .line 340
    iget-object v5, v4, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 341
    .line 342
    add-int/lit8 v7, p0, 0x1

    .line 343
    .line 344
    invoke-static {v7, v5}, Lcom/ninja/engine/oOO0oO0o;->OooO00o(ILcom/ninja/engine/oO00oOO0;)Z

    .line 345
    .line 346
    .line 347
    move-result v10

    .line 348
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    .line 349
    .line 350
    .line 351
    move-result v11

    .line 352
    if-eqz v11, :cond_10

    .line 353
    .line 354
    if-eqz v10, :cond_10

    .line 355
    .line 356
    new-instance v11, Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 357
    .line 358
    invoke-direct {v11}, Lcom/ninja/engine/o0OOoooO$OooO00o;-><init>()V

    .line 359
    .line 360
    .line 361
    sget v12, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooOO0O:I

    .line 362
    .line 363
    invoke-static {v7, v5, v1, v11, v12}, Lcom/ninja/engine/oO00oOO;->o00O0Oo0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/o0OOoooO$OooO00o;I)Z

    .line 364
    .line 365
    .line 366
    :cond_10
    iget-object v11, v5, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 367
    .line 368
    if-ne v4, v11, :cond_11

    .line 369
    .line 370
    iget-object v11, v5, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 371
    .line 372
    iget-object v11, v11, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 373
    .line 374
    if-eqz v11, :cond_11

    .line 375
    .line 376
    invoke-virtual {v11}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    .line 377
    .line 378
    .line 379
    move-result v11

    .line 380
    if-nez v11, :cond_12

    .line 381
    .line 382
    :cond_11
    iget-object v11, v5, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 383
    .line 384
    if-ne v4, v11, :cond_13

    .line 385
    .line 386
    iget-object v11, v5, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 387
    .line 388
    iget-object v11, v11, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 389
    .line 390
    if-eqz v11, :cond_13

    .line 391
    .line 392
    invoke-virtual {v11}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    .line 393
    .line 394
    .line 395
    move-result v11

    .line 396
    if-eqz v11, :cond_13

    .line 397
    .line 398
    :cond_12
    const/4 v11, 0x1

    .line 399
    goto :goto_5

    .line 400
    :cond_13
    const/4 v11, 0x0

    .line 401
    :goto_5
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 402
    .line 403
    .line 404
    move-result-object v12

    .line 405
    sget-object v13, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 406
    .line 407
    if-ne v12, v13, :cond_16

    .line 408
    .line 409
    if-eqz v10, :cond_14

    .line 410
    .line 411
    goto :goto_6

    .line 412
    :cond_14
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 413
    .line 414
    .line 415
    move-result-object v4

    .line 416
    if-ne v4, v13, :cond_f

    .line 417
    .line 418
    iget v4, v5, Lcom/ninja/engine/oO00oOO0;->OooOooO:I

    .line 419
    .line 420
    if-ltz v4, :cond_f

    .line 421
    .line 422
    iget v4, v5, Lcom/ninja/engine/oO00oOO0;->OooOoo:I

    .line 423
    .line 424
    if-ltz v4, :cond_f

    .line 425
    .line 426
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    .line 427
    .line 428
    .line 429
    move-result v4

    .line 430
    if-eq v4, v9, :cond_15

    .line 431
    .line 432
    iget v4, v5, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    .line 433
    .line 434
    if-nez v4, :cond_f

    .line 435
    .line 436
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    .line 437
    .line 438
    .line 439
    move-result v4

    .line 440
    cmpl-float v4, v4, v8

    .line 441
    .line 442
    if-nez v4, :cond_f

    .line 443
    .line 444
    :cond_15
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o000000()Z

    .line 445
    .line 446
    .line 447
    move-result v4

    .line 448
    if-nez v4, :cond_f

    .line 449
    .line 450
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o000000O()Z

    .line 451
    .line 452
    .line 453
    move-result v4

    .line 454
    if-nez v4, :cond_f

    .line 455
    .line 456
    if-eqz v11, :cond_f

    .line 457
    .line 458
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o000000()Z

    .line 459
    .line 460
    .line 461
    move-result v4

    .line 462
    if-nez v4, :cond_f

    .line 463
    .line 464
    invoke-static {v7, v0, v1, v5}, Lcom/ninja/engine/oOO0oO0o;->OooO(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/oO00oOO0;)V

    .line 465
    .line 466
    .line 467
    goto/16 :goto_4

    .line 468
    .line 469
    :cond_16
    :goto_6
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    .line 470
    .line 471
    .line 472
    move-result v10

    .line 473
    if-eqz v10, :cond_17

    .line 474
    .line 475
    goto/16 :goto_4

    .line 476
    .line 477
    :cond_17
    iget-object v10, v5, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 478
    .line 479
    if-ne v4, v10, :cond_18

    .line 480
    .line 481
    iget-object v12, v5, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 482
    .line 483
    iget-object v12, v12, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 484
    .line 485
    if-nez v12, :cond_18

    .line 486
    .line 487
    invoke-virtual {v10}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 488
    .line 489
    .line 490
    move-result v4

    .line 491
    add-int/2addr v4, v6

    .line 492
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 493
    .line 494
    .line 495
    move-result v10

    .line 496
    add-int/2addr v10, v4

    .line 497
    invoke-virtual {v5, v4, v10}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    .line 498
    .line 499
    .line 500
    :goto_7
    invoke-static {v7, v5, v1}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V

    .line 501
    .line 502
    .line 503
    goto/16 :goto_4

    .line 504
    .line 505
    :cond_18
    iget-object v12, v5, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 506
    .line 507
    if-ne v4, v12, :cond_19

    .line 508
    .line 509
    iget-object v4, v10, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 510
    .line 511
    if-nez v4, :cond_19

    .line 512
    .line 513
    invoke-virtual {v12}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 514
    .line 515
    .line 516
    move-result v4

    .line 517
    sub-int v4, v6, v4

    .line 518
    .line 519
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    .line 520
    .line 521
    .line 522
    move-result v10

    .line 523
    sub-int v10, v4, v10

    .line 524
    .line 525
    invoke-virtual {v5, v10, v4}, Lcom/ninja/engine/oO00oOO0;->o000O00(II)V

    .line 526
    .line 527
    .line 528
    goto :goto_7

    .line 529
    :cond_19
    if-eqz v11, :cond_f

    .line 530
    .line 531
    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o000000()Z

    .line 532
    .line 533
    .line 534
    move-result v4

    .line 535
    if-nez v4, :cond_f

    .line 536
    .line 537
    invoke-static {v7, v1, v5}, Lcom/ninja/engine/oOO0oO0o;->OooO0oo(ILcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/oO00oOO0;)V

    .line 538
    .line 539
    .line 540
    goto/16 :goto_4

    .line 541
    .line 542
    :cond_1a
    sget-object v2, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 543
    .line 544
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 545
    .line 546
    .line 547
    move-result-object v2

    .line 548
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    .line 549
    .line 550
    .line 551
    move-result-object v4

    .line 552
    if-eqz v4, :cond_1f

    .line 553
    .line 554
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooOOOO()Z

    .line 555
    .line 556
    .line 557
    move-result v4

    .line 558
    if-eqz v4, :cond_1f

    .line 559
    .line 560
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0o()I

    .line 561
    .line 562
    .line 563
    move-result v4

    .line 564
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    .line 565
    .line 566
    .line 567
    move-result-object v2

    .line 568
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 569
    .line 570
    .line 571
    move-result-object v2

    .line 572
    :cond_1b
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 573
    .line 574
    .line 575
    move-result v5

    .line 576
    if-eqz v5, :cond_1f

    .line 577
    .line 578
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v5

    .line 582
    check-cast v5, Lcom/ninja/engine/oOo00ooO;

    .line 583
    .line 584
    iget-object v6, v5, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 585
    .line 586
    add-int/lit8 v7, p0, 0x1

    .line 587
    .line 588
    invoke-static {v7, v6}, Lcom/ninja/engine/oOO0oO0o;->OooO00o(ILcom/ninja/engine/oO00oOO0;)Z

    .line 589
    .line 590
    .line 591
    move-result v8

    .line 592
    invoke-virtual {v6}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    .line 593
    .line 594
    .line 595
    move-result v9

    .line 596
    if-eqz v9, :cond_1c

    .line 597
    .line 598
    if-eqz v8, :cond_1c

    .line 599
    .line 600
    new-instance v9, Lcom/ninja/engine/o0OOoooO$OooO00o;

    .line 601
    .line 602
    invoke-direct {v9}, Lcom/ninja/engine/o0OOoooO$OooO00o;-><init>()V

    .line 603
    .line 604
    .line 605
    sget v10, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooOO0O:I

    .line 606
    .line 607
    invoke-static {v7, v6, v1, v9, v10}, Lcom/ninja/engine/oO00oOO;->o00O0Oo0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/o0OOoooO$OooO00o;I)Z

    .line 608
    .line 609
    .line 610
    :cond_1c
    invoke-virtual {v6}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 611
    .line 612
    .line 613
    move-result-object v9

    .line 614
    sget-object v10, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 615
    .line 616
    if-ne v9, v10, :cond_1d

    .line 617
    .line 618
    if-eqz v8, :cond_1b

    .line 619
    .line 620
    :cond_1d
    invoke-virtual {v6}, Lcom/ninja/engine/oO00oOO0;->o000000o()Z

    .line 621
    .line 622
    .line 623
    move-result v8

    .line 624
    if-eqz v8, :cond_1e

    .line 625
    .line 626
    goto :goto_8

    .line 627
    :cond_1e
    iget-object v8, v6, Lcom/ninja/engine/oO00oOO0;->OoooOO0:Lcom/ninja/engine/oOo00ooO;

    .line 628
    .line 629
    if-ne v5, v8, :cond_1b

    .line 630
    .line 631
    invoke-virtual {v5}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 632
    .line 633
    .line 634
    move-result v5

    .line 635
    add-int/2addr v5, v4

    .line 636
    invoke-virtual {v6, v5}, Lcom/ninja/engine/oO00oOO0;->o000OoO(I)V

    .line 637
    .line 638
    .line 639
    :try_start_0
    invoke-static {v7, v6, v1}, Lcom/ninja/engine/oOO0oO0o;->OooOO0O(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 640
    .line 641
    .line 642
    goto :goto_8

    .line 643
    :catchall_0
    move-exception v0

    .line 644
    move-object v1, v0

    .line 645
    throw v1

    .line 646
    :cond_1f
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/oO00oOO0;->o00000oo()V

    .line 647
    .line 648
    .line 649
    return-void
.end method
