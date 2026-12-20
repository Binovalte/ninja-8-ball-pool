.class public Lcom/ninja/engine/oo0ooOOo;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Z = false

.field public static final OooO0O0:Z = false

.field public static final OooO0OO:Z = true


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

.method public static OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO00oOO0;",
            "I",
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/DI;",
            ">;",
            "Lcom/ninja/engine/DI;",
            ")",
            "Lcom/ninja/engine/DI;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/oO00oOO0;->o0000oO:I

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oO00oOO0;->o0000O0:I

    .line 7
    .line 8
    :goto_0
    const/4 v1, 0x0

    .line 9
    const/4 v2, -0x1

    .line 10
    if-eq v0, v2, :cond_4

    .line 11
    .line 12
    if-eqz p3, :cond_1

    .line 13
    .line 14
    invoke-virtual {p3}, Lcom/ninja/engine/DI;->OooO0o()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eq v0, v3, :cond_4

    .line 19
    .line 20
    :cond_1
    const/4 v3, 0x0

    .line 21
    :goto_1
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-ge v3, v4, :cond_5

    .line 26
    .line 27
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Lcom/ninja/engine/DI;

    .line 32
    .line 33
    invoke-virtual {v4}, Lcom/ninja/engine/DI;->OooO0o()I

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-ne v5, v0, :cond_3

    .line 38
    .line 39
    if-eqz p3, :cond_2

    .line 40
    .line 41
    invoke-virtual {p3, p1, v4}, Lcom/ninja/engine/DI;->OooOOO0(ILcom/ninja/engine/DI;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    :cond_2
    move-object p3, v4

    .line 48
    goto :goto_2

    .line 49
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_4
    if-eq v0, v2, :cond_5

    .line 53
    .line 54
    return-object p3

    .line 55
    :cond_5
    :goto_2
    if-nez p3, :cond_9

    .line 56
    .line 57
    instance-of v0, p0, Lcom/ninja/engine/ooO0OOO0;

    .line 58
    .line 59
    if-eqz v0, :cond_7

    .line 60
    .line 61
    move-object v0, p0

    .line 62
    check-cast v0, Lcom/ninja/engine/ooO0OOO0;

    .line 63
    .line 64
    invoke-virtual {v0, p1}, Lcom/ninja/engine/ooO0OOO0;->o000ooO0(I)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eq v0, v2, :cond_7

    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    :goto_3
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-ge v2, v3, :cond_7

    .line 76
    .line 77
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Lcom/ninja/engine/DI;

    .line 82
    .line 83
    invoke-virtual {v3}, Lcom/ninja/engine/DI;->OooO0o()I

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-ne v4, v0, :cond_6

    .line 88
    .line 89
    move-object p3, v3

    .line 90
    goto :goto_4

    .line 91
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_7
    :goto_4
    if-nez p3, :cond_8

    .line 95
    .line 96
    new-instance p3, Lcom/ninja/engine/DI;

    .line 97
    .line 98
    invoke-direct {p3, p1}, Lcom/ninja/engine/DI;-><init>(I)V

    .line 99
    .line 100
    .line 101
    :cond_8
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    :cond_9
    invoke-virtual {p3, p0}, Lcom/ninja/engine/DI;->OooO00o(Lcom/ninja/engine/oO00oOO0;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_d

    .line 109
    .line 110
    instance-of v0, p0, Lcom/ninja/engine/oo0oooOO;

    .line 111
    .line 112
    if-eqz v0, :cond_b

    .line 113
    .line 114
    move-object v0, p0

    .line 115
    check-cast v0, Lcom/ninja/engine/oo0oooOO;

    .line 116
    .line 117
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oooOO;->o000ooO0()Lcom/ninja/engine/oOo00ooO;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oooOO;->o000ooOO()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_a

    .line 126
    .line 127
    const/4 v1, 0x1

    .line 128
    :cond_a
    invoke-virtual {v2, v1, p2, p3}, Lcom/ninja/engine/oOo00ooO;->OooO0Oo(ILjava/util/ArrayList;Lcom/ninja/engine/DI;)V

    .line 129
    .line 130
    .line 131
    :cond_b
    invoke-virtual {p3}, Lcom/ninja/engine/DI;->OooO0o()I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-nez p1, :cond_c

    .line 136
    .line 137
    iput v0, p0, Lcom/ninja/engine/oO00oOO0;->o0000oO:I

    .line 138
    .line 139
    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 140
    .line 141
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/oOo00ooO;->OooO0Oo(ILjava/util/ArrayList;Lcom/ninja/engine/DI;)V

    .line 142
    .line 143
    .line 144
    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 145
    .line 146
    :goto_5
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/oOo00ooO;->OooO0Oo(ILjava/util/ArrayList;Lcom/ninja/engine/DI;)V

    .line 147
    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_c
    iput v0, p0, Lcom/ninja/engine/oO00oOO0;->o0000O0:I

    .line 151
    .line 152
    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 153
    .line 154
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/oOo00ooO;->OooO0Oo(ILjava/util/ArrayList;Lcom/ninja/engine/DI;)V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooOO0:Lcom/ninja/engine/oOo00ooO;

    .line 158
    .line 159
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/oOo00ooO;->OooO0Oo(ILjava/util/ArrayList;Lcom/ninja/engine/DI;)V

    .line 160
    .line 161
    .line 162
    iget-object v0, p0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :goto_6
    iget-object p0, p0, Lcom/ninja/engine/oO00oOO0;->OoooOOo:Lcom/ninja/engine/oOo00ooO;

    .line 166
    .line 167
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/oOo00ooO;->OooO0Oo(ILjava/util/ArrayList;Lcom/ninja/engine/DI;)V

    .line 168
    .line 169
    .line 170
    :cond_d
    return-object p3
.end method

.method public static OooO0O0(Ljava/util/ArrayList;I)Lcom/ninja/engine/DI;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/DI;",
            ">;I)",
            "Lcom/ninja/engine/DI;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Lcom/ninja/engine/DI;

    .line 13
    .line 14
    invoke-virtual {v2}, Lcom/ninja/engine/DI;->OooO0o()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ne p1, v3, :cond_0

    .line 19
    .line 20
    return-object v2

    .line 21
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method

.method public static OooO0OO(Lcom/ninja/engine/oO00oOO;Lcom/ninja/engine/o0OOoooO$OooO0O0;)Z
    .locals 16

    move-object/from16 v0, p0

    .line 1
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/BI;->o000ooO0()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_2

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oO00oOO0;

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v6

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v7

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v8

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v9

    invoke-static {v6, v7, v8, v9}, Lcom/ninja/engine/oo0ooOOo;->OooO0Oo(Lcom/ninja/engine/oO00oOO0$OooO0O0;Lcom/ninja/engine/oO00oOO0$OooO0O0;Lcom/ninja/engine/oO00oOO0$OooO0O0;Lcom/ninja/engine/oO00oOO0$OooO0O0;)Z

    move-result v6

    if-nez v6, :cond_0

    return v3

    :cond_0
    instance-of v5, v5, Lcom/ninja/engine/oo000oO0;

    if-eqz v5, :cond_1

    return v3

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    iget-object v4, v0, Lcom/ninja/engine/oO00oOO;->o000OOO:Lcom/ninja/engine/x6;

    if-eqz v4, :cond_3

    iget-wide v5, v4, Lcom/ninja/engine/x6;->Oooo0o0:J

    const-wide/16 v7, 0x1

    add-long/2addr v5, v7

    iput-wide v5, v4, Lcom/ninja/engine/x6;->Oooo0o0:J

    :cond_3
    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    :goto_1
    if-ge v5, v2, :cond_13

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lcom/ninja/engine/oO00oOO0;

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v14

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v15

    invoke-virtual {v13}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v4

    invoke-virtual {v13}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v12

    invoke-static {v14, v15, v4, v12}, Lcom/ninja/engine/oo0ooOOo;->OooO0Oo(Lcom/ninja/engine/oO00oOO0$OooO0O0;Lcom/ninja/engine/oO00oOO0$OooO0O0;Lcom/ninja/engine/oO00oOO0$OooO0O0;Lcom/ninja/engine/oO00oOO0$OooO0O0;)Z

    move-result v4

    if-nez v4, :cond_4

    iget-object v4, v0, Lcom/ninja/engine/oO00oOO;->o000oOoo:Lcom/ninja/engine/o0OOoooO$OooO00o;

    sget v12, Lcom/ninja/engine/o0OOoooO$OooO00o;->OooOO0O:I

    move-object/from16 v14, p1

    invoke-static {v3, v13, v14, v4, v12}, Lcom/ninja/engine/oO00oOO;->o00O0Oo0(ILcom/ninja/engine/oO00oOO0;Lcom/ninja/engine/o0OOoooO$OooO0O0;Lcom/ninja/engine/o0OOoooO$OooO00o;I)Z

    goto :goto_2

    :cond_4
    move-object/from16 v14, p1

    :goto_2
    instance-of v4, v13, Lcom/ninja/engine/oo0oooOO;

    if-eqz v4, :cond_8

    move-object v12, v13

    check-cast v12, Lcom/ninja/engine/oo0oooOO;

    invoke-virtual {v12}, Lcom/ninja/engine/oo0oooOO;->o000ooOO()I

    move-result v15

    if-nez v15, :cond_6

    if-nez v8, :cond_5

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    :cond_5
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_6
    invoke-virtual {v12}, Lcom/ninja/engine/oo0oooOO;->o000ooOO()I

    move-result v15

    const/4 v3, 0x1

    if-ne v15, v3, :cond_8

    if-nez v6, :cond_7

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    :cond_7
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_8
    instance-of v3, v13, Lcom/ninja/engine/ooO0OOO0;

    if-eqz v3, :cond_e

    instance-of v3, v13, Lcom/ninja/engine/o0O0oOoo;

    if-eqz v3, :cond_b

    move-object v3, v13

    check-cast v3, Lcom/ninja/engine/o0O0oOoo;

    invoke-virtual {v3}, Lcom/ninja/engine/o0O0oOoo;->o000oooo()I

    move-result v12

    if-nez v12, :cond_a

    if-nez v7, :cond_9

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    :cond_9
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_a
    invoke-virtual {v3}, Lcom/ninja/engine/o0O0oOoo;->o000oooo()I

    move-result v12

    const/4 v15, 0x1

    if-ne v12, v15, :cond_e

    if-nez v9, :cond_d

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    goto :goto_3

    :cond_b
    move-object v3, v13

    check-cast v3, Lcom/ninja/engine/ooO0OOO0;

    if-nez v7, :cond_c

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    :cond_c
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-nez v9, :cond_d

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    :cond_d
    :goto_3
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_e
    iget-object v3, v13, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object v3, v3, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v3, :cond_10

    iget-object v3, v13, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object v3, v3, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v3, :cond_10

    if-nez v4, :cond_10

    instance-of v3, v13, Lcom/ninja/engine/o0O0oOoo;

    if-nez v3, :cond_10

    if-nez v10, :cond_f

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    :cond_f
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_10
    iget-object v3, v13, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object v3, v3, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v3, :cond_12

    iget-object v3, v13, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    iget-object v3, v3, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v3, :cond_12

    iget-object v3, v13, Lcom/ninja/engine/oO00oOO0;->OoooOO0:Lcom/ninja/engine/oOo00ooO;

    iget-object v3, v3, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v3, :cond_12

    if-nez v4, :cond_12

    instance-of v3, v13, Lcom/ninja/engine/o0O0oOoo;

    if-nez v3, :cond_12

    if-nez v11, :cond_11

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    :cond_11
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_12
    add-int/lit8 v5, v5, 0x1

    const/4 v3, 0x0

    goto/16 :goto_1

    :cond_13
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    if-eqz v6, :cond_14

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_14

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oo0oooOO;

    const/4 v6, 0x0

    const/4 v12, 0x0

    invoke-static {v5, v6, v3, v12}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    goto :goto_4

    :cond_14
    const/4 v6, 0x0

    const/4 v12, 0x0

    if-eqz v7, :cond_15

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_15

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/ooO0OOO0;

    invoke-static {v5, v6, v3, v12}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    move-result-object v7

    invoke-virtual {v5, v3, v6, v7}, Lcom/ninja/engine/ooO0OOO0;->o000oo(Ljava/util/ArrayList;ILcom/ninja/engine/DI;)V

    invoke-virtual {v7, v3}, Lcom/ninja/engine/DI;->OooO0OO(Ljava/util/ArrayList;)V

    const/4 v6, 0x0

    const/4 v12, 0x0

    goto :goto_5

    :cond_15
    sget-object v4, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo00:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v0, v4}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v5

    if-eqz v5, :cond_16

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_6
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_16

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static {v5, v6, v3, v7}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    goto :goto_6

    :cond_16
    sget-object v4, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0O:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v0, v4}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v5

    if-eqz v5, :cond_17

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_17

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static {v5, v6, v3, v7}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    goto :goto_7

    :cond_17
    sget-object v4, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOoO0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v0, v4}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v5

    if-eqz v5, :cond_18

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_18

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static {v5, v6, v3, v7}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    goto :goto_8

    :cond_18
    const/4 v6, 0x0

    const/4 v7, 0x0

    if-eqz v10, :cond_19

    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_19

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oO00oOO0;

    invoke-static {v5, v6, v3, v7}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    goto :goto_9

    :cond_19
    if-eqz v8, :cond_1a

    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oo0oooOO;

    const/4 v6, 0x1

    invoke-static {v5, v6, v3, v7}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    goto :goto_a

    :cond_1a
    const/4 v6, 0x1

    if-eqz v9, :cond_1b

    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_b
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/ooO0OOO0;

    invoke-static {v5, v6, v3, v7}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    move-result-object v8

    invoke-virtual {v5, v3, v6, v8}, Lcom/ninja/engine/ooO0OOO0;->o000oo(Ljava/util/ArrayList;ILcom/ninja/engine/DI;)V

    invoke-virtual {v8, v3}, Lcom/ninja/engine/DI;->OooO0OO(Ljava/util/ArrayList;)V

    const/4 v6, 0x1

    const/4 v7, 0x0

    goto :goto_b

    :cond_1b
    sget-object v4, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v0, v4}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v5

    if-eqz v5, :cond_1c

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_c
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1c

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    const/4 v6, 0x0

    const/4 v7, 0x1

    invoke-static {v5, v7, v3, v6}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    goto :goto_c

    :cond_1c
    sget-object v4, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v0, v4}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v5

    if-eqz v5, :cond_1d

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_d
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1d

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    const/4 v6, 0x0

    const/4 v7, 0x1

    invoke-static {v5, v7, v3, v6}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    goto :goto_d

    :cond_1d
    sget-object v4, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOo0o:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v0, v4}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v5

    if-eqz v5, :cond_1e

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_e
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1e

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    const/4 v6, 0x0

    const/4 v7, 0x1

    invoke-static {v5, v7, v3, v6}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    goto :goto_e

    :cond_1e
    sget-object v4, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOoO0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v0, v4}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v5

    if-eqz v5, :cond_1f

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0o0()Ljava/util/HashSet;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_f
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1f

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    const/4 v6, 0x1

    const/4 v12, 0x0

    invoke-static {v5, v6, v3, v12}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    goto :goto_f

    :cond_1f
    const/4 v6, 0x1

    const/4 v12, 0x0

    if-eqz v11, :cond_20

    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_10
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_20

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oO00oOO0;

    invoke-static {v5, v6, v3, v12}, Lcom/ninja/engine/oo0ooOOo;->OooO00o(Lcom/ninja/engine/oO00oOO0;ILjava/util/ArrayList;Lcom/ninja/engine/DI;)Lcom/ninja/engine/DI;

    goto :goto_10

    :cond_20
    const/4 v4, 0x0

    :goto_11
    if-ge v4, v2, :cond_22

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v5}, Lcom/ninja/engine/oO00oOO0;->o0000O00()Z

    move-result v6

    if-eqz v6, :cond_21

    iget v6, v5, Lcom/ninja/engine/oO00oOO0;->o0000oO:I

    invoke-static {v3, v6}, Lcom/ninja/engine/oo0ooOOo;->OooO0O0(Ljava/util/ArrayList;I)Lcom/ninja/engine/DI;

    move-result-object v6

    iget v5, v5, Lcom/ninja/engine/oO00oOO0;->o0000O0:I

    invoke-static {v3, v5}, Lcom/ninja/engine/oo0ooOOo;->OooO0O0(Ljava/util/ArrayList;I)Lcom/ninja/engine/DI;

    move-result-object v5

    if-eqz v6, :cond_21

    if-eqz v5, :cond_21

    const/4 v7, 0x0

    invoke-virtual {v6, v7, v5}, Lcom/ninja/engine/DI;->OooOOO0(ILcom/ninja/engine/DI;)V

    const/4 v7, 0x2

    invoke-virtual {v5, v7}, Lcom/ninja/engine/DI;->OooOOOO(I)V

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_21
    add-int/lit8 v4, v4, 0x1

    goto :goto_11

    :cond_22
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x1

    if-gt v1, v2, :cond_23

    const/4 v1, 0x0

    return v1

    :cond_23
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v1

    sget-object v2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v1, v2, :cond_27

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-object v2, v12

    const/4 v6, 0x0

    :cond_24
    :goto_12
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_26

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/DI;

    invoke-virtual {v4}, Lcom/ninja/engine/DI;->OooO0oO()I

    move-result v5

    const/4 v7, 0x1

    if-ne v5, v7, :cond_25

    goto :goto_12

    :cond_25
    const/4 v5, 0x0

    invoke-virtual {v4, v5}, Lcom/ninja/engine/DI;->OooOOO(Z)V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->o00O0O00()Lcom/ninja/engine/o0O0OOo0;

    move-result-object v7

    invoke-virtual {v4, v7, v5}, Lcom/ninja/engine/DI;->OooOO0o(Lcom/ninja/engine/o0O0OOo0;I)I

    move-result v7

    if-le v7, v6, :cond_24

    move-object v2, v4

    move v6, v7

    goto :goto_12

    :cond_26
    if-eqz v2, :cond_27

    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO00oOO0;->o000OO00(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    invoke-virtual {v0, v6}, Lcom/ninja/engine/oO00oOO0;->o000o0o(I)V

    const/4 v1, 0x1

    invoke-virtual {v2, v1}, Lcom/ninja/engine/DI;->OooOOO(Z)V

    goto :goto_13

    :cond_27
    move-object v2, v12

    :goto_13
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v1

    sget-object v4, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v1, v4, :cond_2b

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-object v3, v12

    const/4 v6, 0x0

    :cond_28
    :goto_14
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/DI;

    invoke-virtual {v4}, Lcom/ninja/engine/DI;->OooO0oO()I

    move-result v5

    if-nez v5, :cond_29

    goto :goto_14

    :cond_29
    const/4 v5, 0x0

    invoke-virtual {v4, v5}, Lcom/ninja/engine/DI;->OooOOO(Z)V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oO00oOO;->o00O0O00()Lcom/ninja/engine/o0O0OOo0;

    move-result-object v7

    const/4 v8, 0x1

    invoke-virtual {v4, v7, v8}, Lcom/ninja/engine/DI;->OooOO0o(Lcom/ninja/engine/o0O0OOo0;I)I

    move-result v7

    if-le v7, v6, :cond_28

    move-object v3, v4

    move v6, v7

    goto :goto_14

    :cond_2a
    const/4 v5, 0x0

    const/4 v8, 0x1

    if-eqz v3, :cond_2c

    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO00oOO0;->o000o0O(Lcom/ninja/engine/oO00oOO0$OooO0O0;)V

    invoke-virtual {v0, v6}, Lcom/ninja/engine/oO00oOO0;->o000O0O0(I)V

    invoke-virtual {v3, v8}, Lcom/ninja/engine/DI;->OooOOO(Z)V

    move-object v4, v3

    goto :goto_15

    :cond_2b
    const/4 v5, 0x0

    const/4 v8, 0x1

    :cond_2c
    move-object v4, v12

    :goto_15
    if-nez v2, :cond_2e

    if-eqz v4, :cond_2d

    goto :goto_16

    :cond_2d
    const/4 v3, 0x0

    goto :goto_17

    :cond_2e
    :goto_16
    const/4 v3, 0x1

    :goto_17
    return v3
.end method

.method public static OooO0Oo(Lcom/ninja/engine/oO00oOO0$OooO0O0;Lcom/ninja/engine/oO00oOO0$OooO0O0;Lcom/ninja/engine/oO00oOO0$OooO0O0;Lcom/ninja/engine/oO00oOO0$OooO0O0;)Z
    .locals 5

    .line 1
    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq p2, v0, :cond_1

    .line 6
    .line 7
    sget-object v3, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 8
    .line 9
    if-eq p2, v3, :cond_1

    .line 10
    .line 11
    sget-object v4, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 12
    .line 13
    if-ne p2, v4, :cond_0

    .line 14
    .line 15
    if-eq p0, v3, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    :goto_1
    if-eq p3, v0, :cond_3

    .line 22
    .line 23
    sget-object p2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo00:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 24
    .line 25
    if-eq p3, p2, :cond_3

    .line 26
    .line 27
    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 28
    .line 29
    if-ne p3, v0, :cond_2

    .line 30
    .line 31
    if-eq p1, p2, :cond_2

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    const/4 p1, 0x0

    .line 35
    goto :goto_3

    .line 36
    :cond_3
    :goto_2
    const/4 p1, 0x1

    .line 37
    :goto_3
    if-nez p0, :cond_5

    .line 38
    .line 39
    if-eqz p1, :cond_4

    .line 40
    .line 41
    goto :goto_4

    .line 42
    :cond_4
    return v2

    .line 43
    :cond_5
    :goto_4
    return v1
.end method
