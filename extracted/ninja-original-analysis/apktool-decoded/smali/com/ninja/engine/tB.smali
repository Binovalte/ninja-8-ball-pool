.class public Lcom/ninja/engine/tB;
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

.method public static OooO(Lcom/ninja/engine/o0Ooo;Lcom/ninja/engine/gB;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "anchor"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "side"

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    sget-object v3, Lcom/ninja/engine/gB$OooO0O0;->OooOoo0:[Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v2, v3}, Lcom/ninja/engine/tB;->OooO00o(Ljava/lang/String;[Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const-string v3, "direction"

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    sget-object v4, Lcom/ninja/engine/gB$OooO0O0;->Oooo0o0:[Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v3, v4}, Lcom/ninja/engine/tB;->OooO00o(Ljava/lang/String;[Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const-string v4, "scale"

    .line 34
    .line 35
    invoke-virtual {v0, v4}, Lcom/ninja/engine/o0Ooo;->OoooO00(Ljava/lang/String;)F

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    const-string v5, "threshold"

    .line 40
    .line 41
    invoke-virtual {v0, v5}, Lcom/ninja/engine/o0Ooo;->OoooO00(Ljava/lang/String;)F

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    const-string v6, "maxVelocity"

    .line 46
    .line 47
    invoke-virtual {v0, v6}, Lcom/ninja/engine/o0Ooo;->OoooO00(Ljava/lang/String;)F

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    const-string v7, "maxAccel"

    .line 52
    .line 53
    invoke-virtual {v0, v7}, Lcom/ninja/engine/o0Ooo;->OoooO00(Ljava/lang/String;)F

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    const-string v8, "limitBounds"

    .line 58
    .line 59
    invoke-virtual {v0, v8}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    const-string v9, "mode"

    .line 64
    .line 65
    invoke-virtual {v0, v9}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    sget-object v10, Lcom/ninja/engine/gB$OooO0O0;->Oooo0oo:[Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {v9, v10}, Lcom/ninja/engine/tB;->OooO00o(Ljava/lang/String;[Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result v9

    .line 75
    const-string v10, "touchUp"

    .line 76
    .line 77
    invoke-virtual {v0, v10}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v10

    .line 81
    sget-object v11, Lcom/ninja/engine/gB$OooO0O0;->OoooOOo:[Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {v10, v11}, Lcom/ninja/engine/tB;->OooO00o(Ljava/lang/String;[Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    const-string v11, "springMass"

    .line 88
    .line 89
    invoke-virtual {v0, v11}, Lcom/ninja/engine/o0Ooo;->OoooO00(Ljava/lang/String;)F

    .line 90
    .line 91
    .line 92
    move-result v11

    .line 93
    const-string v12, "springStiffness"

    .line 94
    .line 95
    invoke-virtual {v0, v12}, Lcom/ninja/engine/o0Ooo;->OoooO00(Ljava/lang/String;)F

    .line 96
    .line 97
    .line 98
    move-result v12

    .line 99
    const-string v13, "springDamping"

    .line 100
    .line 101
    invoke-virtual {v0, v13}, Lcom/ninja/engine/o0Ooo;->OoooO00(Ljava/lang/String;)F

    .line 102
    .line 103
    .line 104
    move-result v13

    .line 105
    const-string v14, "stopThreshold"

    .line 106
    .line 107
    invoke-virtual {v0, v14}, Lcom/ninja/engine/o0Ooo;->OoooO00(Ljava/lang/String;)F

    .line 108
    .line 109
    .line 110
    move-result v14

    .line 111
    const-string v15, "springBoundary"

    .line 112
    .line 113
    invoke-virtual {v0, v15}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v15

    .line 117
    move/from16 v16, v14

    .line 118
    .line 119
    sget-object v14, Lcom/ninja/engine/gB$OooO0O0;->Ooooo0o:[Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {v15, v14}, Lcom/ninja/engine/tB;->OooO00o(Ljava/lang/String;[Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    move-result v14

    .line 125
    const-string v15, "around"

    .line 126
    .line 127
    invoke-virtual {v0, v15}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/gB;->OooOoO0()Lcom/ninja/engine/gB$OooO0O0;

    .line 132
    .line 133
    .line 134
    move-result-object v15

    .line 135
    invoke-virtual {v15, v1}, Lcom/ninja/engine/gB$OooO0O0;->OooO(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v15, v2}, Lcom/ninja/engine/gB$OooO0O0;->OooOO0(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v15, v3}, Lcom/ninja/engine/gB$OooO0O0;->OooOO0o(I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v15, v4}, Lcom/ninja/engine/gB$OooO0O0;->OooOOO0(F)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v15, v5}, Lcom/ninja/engine/gB$OooO0O0;->OooOOO(F)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v15, v6}, Lcom/ninja/engine/gB$OooO0O0;->OooOOo0(F)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v15, v7}, Lcom/ninja/engine/gB$OooO0O0;->OooOOOo(F)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v15, v8}, Lcom/ninja/engine/gB$OooO0O0;->OooOOOO(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v15, v9}, Lcom/ninja/engine/gB$OooO0O0;->OooOO0O(I)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v15, v10}, Lcom/ninja/engine/gB$OooO0O0;->OooOOo(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v15, v11}, Lcom/ninja/engine/gB$OooO0O0;->OooOo0O(F)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v15, v12}, Lcom/ninja/engine/gB$OooO0O0;->OooOo0o(F)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v15, v13}, Lcom/ninja/engine/gB$OooO0O0;->OooOo0(F)V

    .line 172
    .line 173
    .line 174
    move/from16 v1, v16

    .line 175
    .line 176
    invoke-virtual {v15, v1}, Lcom/ninja/engine/gB$OooO0O0;->OooOo(F)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v15, v14}, Lcom/ninja/engine/gB$OooO0O0;->OooOo00(I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v15, v0}, Lcom/ninja/engine/gB$OooO0O0;->OooOOoo(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    return-void
.end method

.method public static varargs OooO00o(Ljava/lang/String;[Ljava/lang/String;)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    array-length v2, p1

    .line 4
    if-ge v1, v2, :cond_1

    .line 5
    .line 6
    aget-object v2, p1, v1

    .line 7
    .line 8
    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    return v1

    .line 15
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    return v0
.end method

.method public static varargs OooO0O0(Lcom/ninja/engine/hC;ILjava/lang/String;[Ljava/lang/String;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p3

    .line 3
    if-ge v0, v1, :cond_1

    .line 4
    .line 5
    aget-object v1, p3, v0

    .line 6
    .line 7
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    .line 14
    .line 15
    .line 16
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    return-void
.end method

.method public static OooO0OO(Lcom/ninja/engine/o0OoooO;Lcom/ninja/engine/gB;)V
    .locals 10
    .param p0    # Lcom/ninja/engine/o0OoooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/gB;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/o0OoooOo;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/gB;->Ooooooo()V

    .line 2
    .line 3
    .line 4
    const-string v0, "pathMotionArc"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/ninja/engine/hC;

    .line 11
    .line 12
    invoke-direct {v1}, Lcom/ninja/engine/hC;-><init>()V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    const/4 v3, 0x0

    .line 17
    if-eqz v0, :cond_6

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    const/4 v5, 0x5

    .line 24
    const/4 v6, 0x4

    .line 25
    const/4 v7, 0x3

    .line 26
    const/4 v8, 0x2

    .line 27
    const/4 v9, -0x1

    .line 28
    sparse-switch v4, :sswitch_data_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :sswitch_0
    const-string v4, "below"

    .line 33
    .line 34
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v9, 0x5

    .line 42
    goto :goto_0

    .line 43
    :sswitch_1
    const-string v4, "above"

    .line 44
    .line 45
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 v9, 0x4

    .line 53
    goto :goto_0

    .line 54
    :sswitch_2
    const-string v4, "none"

    .line 55
    .line 56
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_2

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/4 v9, 0x3

    .line 64
    goto :goto_0

    .line 65
    :sswitch_3
    const-string v4, "flip"

    .line 66
    .line 67
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_3

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    const/4 v9, 0x2

    .line 75
    goto :goto_0

    .line 76
    :sswitch_4
    const-string v4, "startHorizontal"

    .line 77
    .line 78
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_4

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    const/4 v9, 0x1

    .line 86
    goto :goto_0

    .line 87
    :sswitch_5
    const-string v4, "startVertical"

    .line 88
    .line 89
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-nez v0, :cond_5

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_5
    const/4 v9, 0x0

    .line 97
    :goto_0
    const/16 v0, 0x1fd

    .line 98
    .line 99
    packed-switch v9, :pswitch_data_0

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :pswitch_0
    invoke-virtual {v1, v0, v6}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :pswitch_1
    invoke-virtual {v1, v0, v5}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :pswitch_2
    invoke-virtual {v1, v0, v3}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :pswitch_3
    invoke-virtual {v1, v0, v7}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :pswitch_4
    invoke-virtual {v1, v0, v8}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :pswitch_5
    invoke-virtual {v1, v0, v2}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    .line 124
    .line 125
    .line 126
    :goto_1
    const/4 v3, 0x1

    .line 127
    :cond_6
    const-string v0, "interpolator"

    .line 128
    .line 129
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    if-eqz v0, :cond_7

    .line 134
    .line 135
    const/16 v3, 0x2c1

    .line 136
    .line 137
    invoke-virtual {v1, v3, v0}, Lcom/ninja/engine/hC;->OooO0OO(ILjava/lang/String;)V

    .line 138
    .line 139
    .line 140
    const/4 v3, 0x1

    .line 141
    :cond_7
    const-string v0, "staggered"

    .line 142
    .line 143
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Ooo;->OoooO00(Ljava/lang/String;)F

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    if-nez v4, :cond_8

    .line 152
    .line 153
    const/16 v3, 0x2c2

    .line 154
    .line 155
    invoke-virtual {v1, v3, v0}, Lcom/ninja/engine/hC;->OooO00o(IF)V

    .line 156
    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_8
    move v2, v3

    .line 160
    :goto_2
    if-eqz v2, :cond_9

    .line 161
    .line 162
    invoke-virtual {p1, v1}, Lcom/ninja/engine/gB;->ooOO(Lcom/ninja/engine/hC;)V

    .line 163
    .line 164
    .line 165
    :cond_9
    const-string v0, "onSwipe"

    .line 166
    .line 167
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Ooo;->o000oOoO(Ljava/lang/String;)Lcom/ninja/engine/o0OoooO;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    if-eqz v0, :cond_a

    .line 172
    .line 173
    invoke-static {v0, p1}, Lcom/ninja/engine/tB;->OooO(Lcom/ninja/engine/o0Ooo;Lcom/ninja/engine/gB;)V

    .line 174
    .line 175
    .line 176
    :cond_a
    invoke-static {p0, p1}, Lcom/ninja/engine/tB;->OooO0oO(Lcom/ninja/engine/o0OoooO;Lcom/ninja/engine/gB;)V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    nop

    .line 181
    :sswitch_data_0
    .sparse-switch
        -0x6eaff208 -> :sswitch_5
        -0x3c0665da -> :sswitch_4
        0x30006d -> :sswitch_3
        0x33af38 -> :sswitch_2
        0x585239d -> :sswitch_1
        0x5948c31 -> :sswitch_0
    .end sparse-switch

    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static OooO0Oo(Lcom/ninja/engine/o0OoooO;Lcom/ninja/engine/gB;Lcom/ninja/engine/oO0Oo0o0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/o0OoooOo;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/tB;->OooO0OO(Lcom/ninja/engine/o0OoooO;Lcom/ninja/engine/gB;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO0o(Lcom/ninja/engine/o0OoooO;Lcom/ninja/engine/gB;)V
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/o0OoooOo;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    const-string v2, "target"

    invoke-virtual {v0, v2}, Lcom/ninja/engine/o0Ooo;->Oooo0O0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    move-result-object v2

    const-string v3, "frames"

    invoke-virtual {v0, v3}, Lcom/ninja/engine/o0Ooo;->Oooo0O0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    move-result-object v3

    const-string v4, "transitionEasing"

    invoke-virtual {v0, v4}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v15, "offset"

    const-string v16, "phase"

    const-string v5, "scaleX"

    const-string v6, "scaleY"

    const-string v7, "translationX"

    const-string v8, "translationY"

    const-string v9, "translationZ"

    const-string v10, "rotationX"

    const-string v11, "rotationY"

    const-string v12, "rotationZ"

    const-string v13, "alpha"

    const-string v14, "period"

    filled-new-array/range {v5 .. v16}, [Ljava/lang/String;

    move-result-object v5

    const/16 v6, 0xc

    new-array v7, v6, [I

    fill-array-data v7, :array_0

    const/4 v10, 0x1

    new-array v11, v6, [I

    fill-array-data v11, :array_1

    invoke-virtual {v3}, Lcom/ninja/engine/o0Ooo;->size()I

    move-result v12

    new-array v13, v12, [Lcom/ninja/engine/hC;

    const/4 v14, 0x0

    :goto_0
    if-ge v14, v12, :cond_0

    new-instance v15, Lcom/ninja/engine/hC;

    invoke-direct {v15}, Lcom/ninja/engine/hC;-><init>()V

    aput-object v15, v13, v14

    add-int/2addr v14, v10

    goto :goto_0

    :cond_0
    const/4 v14, 0x0

    const/4 v15, 0x0

    :goto_1
    if-ge v14, v6, :cond_2

    aget-object v9, v5, v14

    invoke-virtual {v0, v9}, Lcom/ninja/engine/o0Ooo;->Ooooo0o(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_1

    aget v9, v11, v14

    if-ne v9, v10, :cond_1

    const/4 v15, 0x1

    :cond_1
    add-int/2addr v14, v10

    goto :goto_1

    :cond_2
    const/4 v9, 0x0

    :goto_2
    if-ge v9, v6, :cond_d

    aget-object v14, v5, v9

    aget v6, v7, v9

    aget v8, v11, v9

    invoke-virtual {v0, v14}, Lcom/ninja/engine/o0Ooo;->Oooo0o0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    move-result-object v10

    move-object/from16 v17, v5

    if-eqz v10, :cond_4

    invoke-virtual {v10}, Lcom/ninja/engine/o0Ooo;->size()I

    move-result v5

    if-ne v5, v12, :cond_3

    goto :goto_3

    :cond_3
    new-instance v1, Lcom/ninja/engine/o0OoooOo;

    const-string v2, "incorrect size for $attrName array, not matching targets array!"

    invoke-direct {v1, v2, v0}, Lcom/ninja/engine/o0OoooOo;-><init>(Ljava/lang/String;Lcom/ninja/engine/o0Oooo0;)V

    throw v1

    :cond_4
    :goto_3
    if-eqz v10, :cond_a

    const/4 v5, 0x0

    :goto_4
    if-ge v5, v12, :cond_7

    invoke-virtual {v10, v5}, Lcom/ninja/engine/o0Ooo;->Oooo0oo(I)F

    move-result v14

    move-object/from16 v18, v7

    const/4 v7, 0x1

    if-ne v8, v7, :cond_5

    :goto_5
    iget-object v7, v1, Lcom/ninja/engine/gB;->OooOOo:Lcom/ninja/engine/oO0Oo0o0;

    invoke-interface {v7, v14}, Lcom/ninja/engine/oO0Oo0o0;->OooO00o(F)F

    move-result v14

    goto :goto_6

    :cond_5
    const/4 v7, 0x2

    if-ne v8, v7, :cond_6

    if-eqz v15, :cond_6

    goto :goto_5

    :cond_6
    :goto_6
    aget-object v7, v13, v5

    invoke-virtual {v7, v6, v14}, Lcom/ninja/engine/hC;->OooO00o(IF)V

    const/4 v7, 0x1

    add-int/2addr v5, v7

    move-object/from16 v7, v18

    goto :goto_4

    :cond_7
    move-object/from16 v18, v7

    :cond_8
    const/4 v7, 0x2

    :cond_9
    const/4 v10, 0x1

    goto :goto_9

    :cond_a
    move-object/from16 v18, v7

    const/4 v7, 0x1

    invoke-virtual {v0, v14}, Lcom/ninja/engine/o0Ooo;->OoooO00(Ljava/lang/String;)F

    move-result v5

    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    move-result v10

    if-nez v10, :cond_8

    if-ne v8, v7, :cond_b

    iget-object v7, v1, Lcom/ninja/engine/gB;->OooOOo:Lcom/ninja/engine/oO0Oo0o0;

    invoke-interface {v7, v5}, Lcom/ninja/engine/oO0Oo0o0;->OooO00o(F)F

    move-result v5

    const/4 v7, 0x2

    goto :goto_7

    :cond_b
    const/4 v7, 0x2

    if-ne v8, v7, :cond_c

    if-eqz v15, :cond_c

    iget-object v8, v1, Lcom/ninja/engine/gB;->OooOOo:Lcom/ninja/engine/oO0Oo0o0;

    invoke-interface {v8, v5}, Lcom/ninja/engine/oO0Oo0o0;->OooO00o(F)F

    move-result v5

    :cond_c
    :goto_7
    const/4 v8, 0x0

    :goto_8
    if-ge v8, v12, :cond_9

    aget-object v10, v13, v8

    invoke-virtual {v10, v6, v5}, Lcom/ninja/engine/hC;->OooO00o(IF)V

    const/4 v10, 0x1

    add-int/2addr v8, v10

    goto :goto_8

    :goto_9
    add-int/2addr v9, v10

    move-object/from16 v5, v17

    move-object/from16 v7, v18

    const/16 v6, 0xc

    goto :goto_2

    :cond_d
    const-string v5, "curveFit"

    invoke-virtual {v0, v5}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "easing"

    invoke-virtual {v0, v6}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "waveShape"

    invoke-virtual {v0, v7}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "customWave"

    invoke-virtual {v0, v8}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v8, 0x0

    :goto_a
    invoke-virtual {v2}, Lcom/ninja/engine/o0Ooo;->size()I

    move-result v9

    if-ge v8, v9, :cond_15

    const/4 v9, 0x0

    :goto_b
    if-ge v9, v12, :cond_14

    invoke-virtual {v2, v8}, Lcom/ninja/engine/o0Ooo;->OoooOo0(I)Ljava/lang/String;

    move-result-object v10

    aget-object v11, v13, v9

    if-eqz v5, :cond_10

    const-string v14, "linear"

    invoke-virtual {v5, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    const/16 v15, 0x191

    if-nez v14, :cond_f

    const-string v14, "spline"

    invoke-virtual {v5, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_e

    goto :goto_d

    :cond_e
    const/4 v14, 0x0

    :goto_c
    invoke-virtual {v11, v15, v14}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    goto :goto_d

    :cond_f
    const/4 v14, 0x1

    goto :goto_c

    :cond_10
    :goto_d
    const/16 v14, 0x1f5

    invoke-virtual {v11, v14, v4}, Lcom/ninja/engine/hC;->OooO0o0(ILjava/lang/String;)V

    if-eqz v6, :cond_11

    const/16 v14, 0x1a4

    invoke-virtual {v11, v14, v6}, Lcom/ninja/engine/hC;->OooO0OO(ILjava/lang/String;)V

    :cond_11
    if-eqz v7, :cond_12

    const/16 v14, 0x1a5

    invoke-virtual {v11, v14, v7}, Lcom/ninja/engine/hC;->OooO0OO(ILjava/lang/String;)V

    :cond_12
    if-eqz v0, :cond_13

    const/16 v14, 0x1a6

    invoke-virtual {v11, v14, v0}, Lcom/ninja/engine/hC;->OooO0OO(ILjava/lang/String;)V

    :cond_13
    invoke-virtual {v3, v9}, Lcom/ninja/engine/o0Ooo;->OoooO0(I)I

    move-result v14

    const/16 v15, 0x64

    invoke-virtual {v11, v15, v14}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    invoke-virtual {v1, v10, v11}, Lcom/ninja/engine/gB;->OooOOo(Ljava/lang/String;Lcom/ninja/engine/hC;)V

    const/4 v10, 0x1

    add-int/2addr v9, v10

    goto :goto_b

    :cond_14
    const/4 v10, 0x1

    add-int/2addr v8, v10

    goto :goto_a

    :cond_15
    return-void

    :array_0
    .array-data 4
        0x137
        0x138
        0x130
        0x131
        0x132
        0x134
        0x135
        0x136
        0x193
        0x1a7
        0x1a8
        0x1a9
    .end array-data

    :array_1
    .array-data 4
        0x0
        0x0
        0x1
        0x1
        0x1
        0x0
        0x0
        0x0
        0x0
        0x0
        0x2
        0x0
    .end array-data
.end method

.method public static OooO0o0(Lcom/ninja/engine/o0OoooO;Lcom/ninja/engine/gB;)V
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/o0OoooOo;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/16 v2, 0x9

    const/4 v4, 0x1

    .line 1
    const-string v5, "target"

    invoke-virtual {v0, v5}, Lcom/ninja/engine/o0Ooo;->Oooo0o0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    move-result-object v5

    if-nez v5, :cond_0

    return-void

    :cond_0
    const-string v6, "frames"

    invoke-virtual {v0, v6}, Lcom/ninja/engine/o0Ooo;->Oooo0o0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    move-result-object v6

    if-nez v6, :cond_1

    return-void

    :cond_1
    const-string v7, "transitionEasing"

    invoke-virtual {v0, v7}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v15, "rotationZ"

    const-string v16, "alpha"

    const-string v8, "scaleX"

    const-string v9, "scaleY"

    const-string v10, "translationX"

    const-string v11, "translationY"

    const-string v12, "translationZ"

    const-string v13, "rotationX"

    const-string v14, "rotationY"

    filled-new-array/range {v8 .. v16}, [Ljava/lang/String;

    move-result-object v8

    new-array v9, v2, [I

    fill-array-data v9, :array_0

    new-array v10, v2, [Z

    fill-array-data v10, :array_1

    invoke-virtual {v6}, Lcom/ninja/engine/o0Ooo;->size()I

    move-result v11

    new-array v12, v11, [Lcom/ninja/engine/hC;

    const/4 v13, 0x0

    :goto_0
    invoke-virtual {v6}, Lcom/ninja/engine/o0Ooo;->size()I

    move-result v14

    if-ge v13, v14, :cond_2

    new-instance v14, Lcom/ninja/engine/hC;

    invoke-direct {v14}, Lcom/ninja/engine/hC;-><init>()V

    aput-object v14, v12, v13

    add-int/2addr v13, v4

    goto :goto_0

    :cond_2
    const/4 v13, 0x0

    :goto_1
    if-ge v13, v2, :cond_a

    aget-object v14, v8, v13

    aget v15, v9, v13

    aget-boolean v16, v10, v13

    invoke-virtual {v0, v14}, Lcom/ninja/engine/o0Ooo;->Oooo0o0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    move-result-object v2

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Lcom/ninja/engine/o0Ooo;->size()I

    move-result v3

    if-ne v3, v11, :cond_3

    goto :goto_2

    :cond_3
    new-instance v1, Lcom/ninja/engine/o0OoooOo;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "incorrect size for "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " array, not matching targets array!"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Lcom/ninja/engine/o0OoooOo;-><init>(Ljava/lang/String;Lcom/ninja/engine/o0Oooo0;)V

    throw v1

    :cond_4
    :goto_2
    if-eqz v2, :cond_6

    const/4 v3, 0x0

    :goto_3
    if-ge v3, v11, :cond_9

    invoke-virtual {v2, v3}, Lcom/ninja/engine/o0Ooo;->Oooo0oo(I)F

    move-result v14

    if-eqz v16, :cond_5

    iget-object v4, v1, Lcom/ninja/engine/gB;->OooOOo:Lcom/ninja/engine/oO0Oo0o0;

    invoke-interface {v4, v14}, Lcom/ninja/engine/oO0Oo0o0;->OooO00o(F)F

    move-result v14

    :cond_5
    aget-object v4, v12, v3

    invoke-virtual {v4, v15, v14}, Lcom/ninja/engine/hC;->OooO00o(IF)V

    const/4 v4, 0x1

    add-int/2addr v3, v4

    goto :goto_3

    :cond_6
    invoke-virtual {v0, v14}, Lcom/ninja/engine/o0Ooo;->OoooO00(Ljava/lang/String;)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-nez v3, :cond_8

    if-eqz v16, :cond_7

    iget-object v3, v1, Lcom/ninja/engine/gB;->OooOOo:Lcom/ninja/engine/oO0Oo0o0;

    invoke-interface {v3, v2}, Lcom/ninja/engine/oO0Oo0o0;->OooO00o(F)F

    move-result v2

    :cond_7
    const/4 v3, 0x0

    :goto_4
    if-ge v3, v11, :cond_8

    aget-object v4, v12, v3

    invoke-virtual {v4, v15, v2}, Lcom/ninja/engine/hC;->OooO00o(IF)V

    const/4 v4, 0x1

    add-int/2addr v3, v4

    goto :goto_4

    :cond_8
    const/4 v4, 0x1

    :cond_9
    add-int/2addr v13, v4

    const/16 v2, 0x9

    goto :goto_1

    :cond_a
    const-string v2, "custom"

    invoke-virtual {v0, v2}, Lcom/ninja/engine/o0Ooo;->OoooOOo(Ljava/lang/String;)Lcom/ninja/engine/o0Oooo0;

    move-result-object v2

    if-eqz v2, :cond_12

    instance-of v4, v2, Lcom/ninja/engine/o0OoooO;

    if-eqz v4, :cond_12

    check-cast v2, Lcom/ninja/engine/o0OoooO;

    invoke-virtual {v2}, Lcom/ninja/engine/o0Ooo;->size()I

    move-result v4

    invoke-virtual {v6}, Lcom/ninja/engine/o0Ooo;->size()I

    move-result v8

    const/4 v9, 0x2

    new-array v9, v9, [I

    const/4 v10, 0x1

    aput v4, v9, v10

    const/4 v10, 0x0

    aput v8, v9, v10

    const-class v8, Lcom/ninja/engine/oO0oO00o;

    invoke-static {v8, v9}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, [[Lcom/ninja/engine/oO0oO00o;

    const/4 v10, 0x0

    :goto_5
    if-ge v10, v4, :cond_13

    invoke-virtual {v2, v10}, Lcom/ninja/engine/o0Ooo;->Oooo00O(I)Lcom/ninja/engine/o0Oooo0;

    move-result-object v9

    check-cast v9, Lcom/ninja/engine/o0Oooo0o;

    invoke-virtual {v9}, Lcom/ninja/engine/o0Oooo0;->OooO0o0()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v9}, Lcom/ninja/engine/o0Oooo0o;->o0OoOo0()Lcom/ninja/engine/o0Oooo0;

    move-result-object v14

    instance-of v14, v14, Lcom/ninja/engine/o0Ooo0oo;

    const-wide/16 v16, -0x1

    const/16 v3, 0x385

    if-eqz v14, :cond_10

    invoke-virtual {v9}, Lcom/ninja/engine/o0Oooo0o;->o0OoOo0()Lcom/ninja/engine/o0Oooo0;

    move-result-object v9

    check-cast v9, Lcom/ninja/engine/o0Ooo0oo;

    invoke-virtual {v9}, Lcom/ninja/engine/o0Ooo;->size()I

    move-result v14

    if-ne v14, v11, :cond_b

    if-lez v14, :cond_b

    const/4 v14, 0x0

    invoke-virtual {v9, v14}, Lcom/ninja/engine/o0Ooo;->Oooo00O(I)Lcom/ninja/engine/o0Oooo0;

    move-result-object v15

    instance-of v15, v15, Lcom/ninja/engine/o0Oooo;

    if-eqz v15, :cond_d

    const/4 v15, 0x0

    :goto_6
    if-ge v15, v11, :cond_b

    aget-object v16, v8, v15

    new-instance v14, Lcom/ninja/engine/oO0oO00o;

    invoke-virtual {v9, v15}, Lcom/ninja/engine/o0Ooo;->Oooo00O(I)Lcom/ninja/engine/o0Oooo0;

    move-result-object v17

    move-object/from16 v18, v2

    invoke-virtual/range {v17 .. v17}, Lcom/ninja/engine/o0Oooo0;->OooOO0()F

    move-result v2

    invoke-direct {v14, v13, v3, v2}, Lcom/ninja/engine/oO0oO00o;-><init>(Ljava/lang/String;IF)V

    aput-object v14, v16, v10

    const/4 v2, 0x1

    add-int/2addr v15, v2

    move-object/from16 v2, v18

    const/4 v14, 0x0

    goto :goto_6

    :cond_b
    move-object/from16 v18, v2

    :cond_c
    move/from16 v19, v4

    goto :goto_a

    :cond_d
    move-object/from16 v18, v2

    const/4 v2, 0x0

    :goto_7
    if-ge v2, v11, :cond_c

    invoke-virtual {v9, v2}, Lcom/ninja/engine/o0Ooo;->Oooo00O(I)Lcom/ninja/engine/o0Oooo0;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ninja/engine/o0Oooo0;->OooO0o0()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/ninja/engine/oO00oO0o;->OooO0oo(Ljava/lang/String;)J

    move-result-wide v14

    cmp-long v3, v14, v16

    if-eqz v3, :cond_e

    aget-object v3, v8, v2

    move/from16 v19, v4

    new-instance v4, Lcom/ninja/engine/oO0oO00o;

    long-to-int v15, v14

    const/16 v14, 0x386

    invoke-direct {v4, v13, v14, v15}, Lcom/ninja/engine/oO0oO00o;-><init>(Ljava/lang/String;II)V

    aput-object v4, v3, v10

    :goto_8
    const/4 v3, 0x1

    goto :goto_9

    :cond_e
    move/from16 v19, v4

    goto :goto_8

    :goto_9
    add-int/2addr v2, v3

    move/from16 v4, v19

    goto :goto_7

    :cond_f
    :goto_a
    const/4 v3, 0x1

    goto :goto_d

    :cond_10
    move-object/from16 v18, v2

    move/from16 v19, v4

    invoke-virtual {v9}, Lcom/ninja/engine/o0Oooo0o;->o0OoOo0()Lcom/ninja/engine/o0Oooo0;

    move-result-object v2

    instance-of v4, v2, Lcom/ninja/engine/o0Oooo;

    if-eqz v4, :cond_11

    invoke-virtual {v2}, Lcom/ninja/engine/o0Oooo0;->OooOO0()F

    move-result v2

    const/4 v4, 0x0

    :goto_b
    if-ge v4, v11, :cond_f

    aget-object v9, v8, v4

    new-instance v14, Lcom/ninja/engine/oO0oO00o;

    invoke-direct {v14, v13, v3, v2}, Lcom/ninja/engine/oO0oO00o;-><init>(Ljava/lang/String;IF)V

    aput-object v14, v9, v10

    const/4 v9, 0x1

    add-int/2addr v4, v9

    goto :goto_b

    :cond_11
    invoke-virtual {v2}, Lcom/ninja/engine/o0Oooo0;->OooO0o0()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/oO00oO0o;->OooO0oo(Ljava/lang/String;)J

    move-result-wide v2

    cmp-long v4, v2, v16

    if-eqz v4, :cond_f

    const/4 v4, 0x0

    :goto_c
    if-ge v4, v11, :cond_f

    aget-object v9, v8, v4

    new-instance v14, Lcom/ninja/engine/oO0oO00o;

    long-to-int v15, v2

    move-wide/from16 v16, v2

    const/16 v2, 0x386

    invoke-direct {v14, v13, v2, v15}, Lcom/ninja/engine/oO0oO00o;-><init>(Ljava/lang/String;II)V

    aput-object v14, v9, v10

    const/4 v3, 0x1

    add-int/2addr v4, v3

    move-wide/from16 v2, v16

    goto :goto_c

    :goto_d
    add-int/2addr v10, v3

    move-object/from16 v2, v18

    move/from16 v4, v19

    goto/16 :goto_5

    :cond_12
    const/4 v8, 0x0

    :cond_13
    const-string v2, "curveFit"

    invoke-virtual {v0, v2}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v10, 0x0

    :goto_e
    invoke-virtual {v5}, Lcom/ninja/engine/o0Ooo;->size()I

    move-result v2

    if-ge v10, v2, :cond_17

    const/4 v2, 0x0

    :goto_f
    if-ge v2, v11, :cond_16

    invoke-virtual {v5, v10}, Lcom/ninja/engine/o0Ooo;->OoooOo0(I)Ljava/lang/String;

    move-result-object v3

    aget-object v4, v12, v2

    if-eqz v0, :cond_14

    const-string v9, "spline"

    const-string v13, "linear"

    filled-new-array {v9, v13}, [Ljava/lang/String;

    move-result-object v9

    invoke-static {v0, v9}, Lcom/ninja/engine/tB;->OooO00o(Ljava/lang/String;[Ljava/lang/String;)I

    move-result v9

    const/16 v13, 0x1fc

    invoke-virtual {v4, v13, v9}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    :cond_14
    const/16 v9, 0x1f5

    invoke-virtual {v4, v9, v7}, Lcom/ninja/engine/hC;->OooO0o0(ILjava/lang/String;)V

    invoke-virtual {v6, v2}, Lcom/ninja/engine/o0Ooo;->OoooO0(I)I

    move-result v9

    const/16 v13, 0x64

    invoke-virtual {v4, v13, v9}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    if-eqz v8, :cond_15

    aget-object v9, v8, v2

    goto :goto_10

    :cond_15
    const/4 v9, 0x0

    :goto_10
    invoke-virtual {v1, v3, v4, v9}, Lcom/ninja/engine/gB;->OooOOo0(Ljava/lang/String;Lcom/ninja/engine/hC;[Lcom/ninja/engine/oO0oO00o;)V

    const/4 v3, 0x1

    add-int/2addr v2, v3

    goto :goto_f

    :cond_16
    const/4 v3, 0x1

    add-int/2addr v10, v3

    goto :goto_e

    :cond_17
    return-void

    :array_0
    .array-data 4
        0x137
        0x138
        0x130
        0x131
        0x132
        0x134
        0x135
        0x136
        0x12f
    .end array-data

    :array_1
    .array-data 1
        0x0t
        0x0t
        0x1t
        0x1t
        0x1t
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public static OooO0oO(Lcom/ninja/engine/o0OoooO;Lcom/ninja/engine/gB;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/o0OoooOo;
        }
    .end annotation

    .line 1
    const-string v0, "KeyFrames"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Ooo;->o000oOoO(Ljava/lang/String;)Lcom/ninja/engine/o0OoooO;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const-string v0, "KeyPositions"

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Ooo;->Oooo0o0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    invoke-virtual {v0}, Lcom/ninja/engine/o0Ooo;->size()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-ge v2, v3, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Lcom/ninja/engine/o0Ooo;->Oooo00O(I)Lcom/ninja/engine/o0Oooo0;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    instance-of v4, v3, Lcom/ninja/engine/o0OoooO;

    .line 31
    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    check-cast v3, Lcom/ninja/engine/o0OoooO;

    .line 35
    .line 36
    invoke-static {v3, p1}, Lcom/ninja/engine/tB;->OooO0oo(Lcom/ninja/engine/o0OoooO;Lcom/ninja/engine/gB;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const-string v0, "KeyAttributes"

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Ooo;->Oooo0o0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    :goto_1
    invoke-virtual {v0}, Lcom/ninja/engine/o0Ooo;->size()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-ge v2, v3, :cond_4

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Lcom/ninja/engine/o0Ooo;->Oooo00O(I)Lcom/ninja/engine/o0Oooo0;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    instance-of v4, v3, Lcom/ninja/engine/o0OoooO;

    .line 62
    .line 63
    if-eqz v4, :cond_3

    .line 64
    .line 65
    check-cast v3, Lcom/ninja/engine/o0OoooO;

    .line 66
    .line 67
    invoke-static {v3, p1}, Lcom/ninja/engine/tB;->OooO0o0(Lcom/ninja/engine/o0OoooO;Lcom/ninja/engine/gB;)V

    .line 68
    .line 69
    .line 70
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    const-string v0, "KeyCycles"

    .line 74
    .line 75
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Ooo;->Oooo0o0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-eqz p0, :cond_6

    .line 80
    .line 81
    :goto_2
    invoke-virtual {p0}, Lcom/ninja/engine/o0Ooo;->size()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-ge v1, v0, :cond_6

    .line 86
    .line 87
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o0Ooo;->Oooo00O(I)Lcom/ninja/engine/o0Oooo0;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    instance-of v2, v0, Lcom/ninja/engine/o0OoooO;

    .line 92
    .line 93
    if-eqz v2, :cond_5

    .line 94
    .line 95
    check-cast v0, Lcom/ninja/engine/o0OoooO;

    .line 96
    .line 97
    invoke-static {v0, p1}, Lcom/ninja/engine/tB;->OooO0o(Lcom/ninja/engine/o0OoooO;Lcom/ninja/engine/gB;)V

    .line 98
    .line 99
    .line 100
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_6
    return-void
.end method

.method public static OooO0oo(Lcom/ninja/engine/o0OoooO;Lcom/ninja/engine/gB;)V
    .locals 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/o0OoooOo;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/hC;

    .line 4
    .line 5
    invoke-direct {v1}, Lcom/ninja/engine/hC;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "target"

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Lcom/ninja/engine/o0Ooo;->Oooo0O0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, "frames"

    .line 15
    .line 16
    invoke-virtual {v0, v3}, Lcom/ninja/engine/o0Ooo;->Oooo0O0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    const-string v4, "percentX"

    .line 21
    .line 22
    invoke-virtual {v0, v4}, Lcom/ninja/engine/o0Ooo;->Oooo0o0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    const-string v5, "percentY"

    .line 27
    .line 28
    invoke-virtual {v0, v5}, Lcom/ninja/engine/o0Ooo;->Oooo0o0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    const-string v6, "percentWidth"

    .line 33
    .line 34
    invoke-virtual {v0, v6}, Lcom/ninja/engine/o0Ooo;->Oooo0o0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    const-string v7, "percentHeight"

    .line 39
    .line 40
    invoke-virtual {v0, v7}, Lcom/ninja/engine/o0Ooo;->Oooo0o0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo0oo;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    const-string v8, "pathMotionArc"

    .line 45
    .line 46
    invoke-virtual {v0, v8}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    const-string v9, "transitionEasing"

    .line 51
    .line 52
    invoke-virtual {v0, v9}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    const-string v10, "curveFit"

    .line 57
    .line 58
    invoke-virtual {v0, v10}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v10

    .line 62
    const-string v11, "type"

    .line 63
    .line 64
    invoke-virtual {v0, v11}, Lcom/ninja/engine/o0Ooo;->Ooooo00(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const-string v11, "parentRelative"

    .line 69
    .line 70
    if-nez v0, :cond_0

    .line 71
    .line 72
    move-object v0, v11

    .line 73
    :cond_0
    if-eqz v4, :cond_1

    .line 74
    .line 75
    invoke-virtual {v3}, Lcom/ninja/engine/o0Ooo;->size()I

    .line 76
    .line 77
    .line 78
    move-result v12

    .line 79
    invoke-virtual {v4}, Lcom/ninja/engine/o0Ooo;->size()I

    .line 80
    .line 81
    .line 82
    move-result v13

    .line 83
    if-eq v12, v13, :cond_1

    .line 84
    .line 85
    return-void

    .line 86
    :cond_1
    if-eqz v5, :cond_2

    .line 87
    .line 88
    invoke-virtual {v3}, Lcom/ninja/engine/o0Ooo;->size()I

    .line 89
    .line 90
    .line 91
    move-result v12

    .line 92
    invoke-virtual {v5}, Lcom/ninja/engine/o0Ooo;->size()I

    .line 93
    .line 94
    .line 95
    move-result v13

    .line 96
    if-eq v12, v13, :cond_2

    .line 97
    .line 98
    return-void

    .line 99
    :cond_2
    const/4 v13, 0x0

    .line 100
    :goto_0
    invoke-virtual {v2}, Lcom/ninja/engine/o0Ooo;->size()I

    .line 101
    .line 102
    .line 103
    move-result v14

    .line 104
    if-ge v13, v14, :cond_6

    .line 105
    .line 106
    invoke-virtual {v2, v13}, Lcom/ninja/engine/o0Ooo;->OoooOo0(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v14

    .line 110
    const-string v15, "deltaRelative"

    .line 111
    .line 112
    const-string v12, "pathRelative"

    .line 113
    .line 114
    filled-new-array {v15, v12, v11}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v12

    .line 118
    invoke-static {v0, v12}, Lcom/ninja/engine/tB;->OooO00o(Ljava/lang/String;[Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result v12

    .line 122
    invoke-virtual {v1}, Lcom/ninja/engine/hC;->OooO0oo()V

    .line 123
    .line 124
    .line 125
    const/16 v15, 0x1fe

    .line 126
    .line 127
    invoke-virtual {v1, v15, v12}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    .line 128
    .line 129
    .line 130
    if-eqz v10, :cond_3

    .line 131
    .line 132
    const-string v12, "spline"

    .line 133
    .line 134
    const-string v15, "linear"

    .line 135
    .line 136
    filled-new-array {v12, v15}, [Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v12

    .line 140
    const/16 v15, 0x1fc

    .line 141
    .line 142
    invoke-static {v1, v15, v10, v12}, Lcom/ninja/engine/tB;->OooO0O0(Lcom/ninja/engine/hC;ILjava/lang/String;[Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    :cond_3
    const/16 v12, 0x1f5

    .line 146
    .line 147
    invoke-virtual {v1, v12, v9}, Lcom/ninja/engine/hC;->OooO0o0(ILjava/lang/String;)V

    .line 148
    .line 149
    .line 150
    if-eqz v8, :cond_4

    .line 151
    .line 152
    const-string v19, "below"

    .line 153
    .line 154
    const-string v20, "above"

    .line 155
    .line 156
    const-string v15, "none"

    .line 157
    .line 158
    const-string v16, "startVertical"

    .line 159
    .line 160
    const-string v17, "startHorizontal"

    .line 161
    .line 162
    const-string v18, "flip"

    .line 163
    .line 164
    filled-new-array/range {v15 .. v20}, [Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v12

    .line 168
    const/16 v15, 0x1fd

    .line 169
    .line 170
    invoke-static {v1, v15, v8, v12}, Lcom/ninja/engine/tB;->OooO0O0(Lcom/ninja/engine/hC;ILjava/lang/String;[Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    :cond_4
    const/4 v12, 0x0

    .line 174
    :goto_1
    invoke-virtual {v3}, Lcom/ninja/engine/o0Ooo;->size()I

    .line 175
    .line 176
    .line 177
    move-result v15

    .line 178
    if-ge v12, v15, :cond_5

    .line 179
    .line 180
    invoke-virtual {v3, v12}, Lcom/ninja/engine/o0Ooo;->OoooO0(I)I

    .line 181
    .line 182
    .line 183
    move-result v15

    .line 184
    move-object/from16 v16, v0

    .line 185
    .line 186
    const/16 v0, 0x64

    .line 187
    .line 188
    invoke-virtual {v1, v0, v15}, Lcom/ninja/engine/hC;->OooO0O0(II)V

    .line 189
    .line 190
    .line 191
    const/16 v0, 0x1fa

    .line 192
    .line 193
    invoke-static {v1, v0, v4, v12}, Lcom/ninja/engine/tB;->OooOO0(Lcom/ninja/engine/hC;ILcom/ninja/engine/o0Ooo0oo;I)V

    .line 194
    .line 195
    .line 196
    const/16 v0, 0x1fb

    .line 197
    .line 198
    invoke-static {v1, v0, v5, v12}, Lcom/ninja/engine/tB;->OooOO0(Lcom/ninja/engine/hC;ILcom/ninja/engine/o0Ooo0oo;I)V

    .line 199
    .line 200
    .line 201
    const/16 v0, 0x1f7

    .line 202
    .line 203
    invoke-static {v1, v0, v6, v12}, Lcom/ninja/engine/tB;->OooOO0(Lcom/ninja/engine/hC;ILcom/ninja/engine/o0Ooo0oo;I)V

    .line 204
    .line 205
    .line 206
    const/16 v0, 0x1f8

    .line 207
    .line 208
    invoke-static {v1, v0, v7, v12}, Lcom/ninja/engine/tB;->OooOO0(Lcom/ninja/engine/hC;ILcom/ninja/engine/o0Ooo0oo;I)V

    .line 209
    .line 210
    .line 211
    move-object/from16 v0, p1

    .line 212
    .line 213
    invoke-virtual {v0, v14, v1}, Lcom/ninja/engine/gB;->OooOo00(Ljava/lang/String;Lcom/ninja/engine/hC;)V

    .line 214
    .line 215
    .line 216
    add-int/lit8 v12, v12, 0x1

    .line 217
    .line 218
    move-object/from16 v0, v16

    .line 219
    .line 220
    goto :goto_1

    .line 221
    :cond_5
    move-object/from16 v16, v0

    .line 222
    .line 223
    move-object/from16 v0, p1

    .line 224
    .line 225
    add-int/lit8 v13, v13, 0x1

    .line 226
    .line 227
    move-object/from16 v0, v16

    .line 228
    .line 229
    goto/16 :goto_0

    .line 230
    .line 231
    :cond_6
    return-void
.end method

.method public static OooOO0(Lcom/ninja/engine/hC;ILcom/ninja/engine/o0Ooo0oo;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/o0OoooOo;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2, p3}, Lcom/ninja/engine/o0Ooo;->Oooo0oo(I)F

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/hC;->OooO00o(IF)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
