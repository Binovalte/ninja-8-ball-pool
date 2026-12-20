.class public Lcom/ninja/engine/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    const-string v9, "chars"

    .line 2
    .line 3
    const-string v10, "markers"

    .line 4
    .line 5
    const-string v0, "w"

    .line 6
    .line 7
    const-string v1, "h"

    .line 8
    .line 9
    const-string v2, "ip"

    .line 10
    .line 11
    const-string v3, "op"

    .line 12
    .line 13
    const-string v4, "fr"

    .line 14
    .line 15
    const-string v5, "v"

    .line 16
    .line 17
    const-string v6, "layers"

    .line 18
    .line 19
    const-string v7, "assets"

    .line 20
    .line 21
    const-string v8, "fonts"

    .line 22
    .line 23
    filled-new-array/range {v0 .. v10}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lcom/ninja/engine/oooOOoo0$OooO00o;->OooO00o([Ljava/lang/String;)Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/ninja/engine/i;->OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 32
    .line 33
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

.method public static OooO00o(Lcom/ninja/engine/oooOOoo0;)Lcom/ninja/engine/e;
    .locals 24
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/jF;->OooO0o0()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    new-instance v8, Lcom/ninja/engine/ooOOoO00;

    .line 8
    .line 9
    invoke-direct {v8}, Lcom/ninja/engine/ooOOoO00;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v7, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v9, Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v10, Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v12, Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v13, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v11, Lcom/ninja/engine/ku;

    .line 38
    .line 39
    invoke-direct {v11}, Lcom/ninja/engine/ku;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v14, Lcom/ninja/engine/e;

    .line 43
    .line 44
    invoke-direct {v14}, Lcom/ninja/engine/e;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0OO()V

    .line 48
    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    const/4 v2, 0x0

    .line 52
    const/4 v4, 0x0

    .line 53
    const/4 v5, 0x0

    .line 54
    const/4 v6, 0x0

    .line 55
    const/4 v15, 0x0

    .line 56
    :goto_0
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    .line 57
    .line 58
    .line 59
    move-result v16

    .line 60
    if-eqz v16, :cond_1

    .line 61
    .line 62
    sget-object v3, Lcom/ninja/engine/i;->OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 63
    .line 64
    invoke-virtual {v0, v3}, Lcom/ninja/engine/oooOOoo0;->Oooo0O0(Lcom/ninja/engine/oooOOoo0$OooO00o;)I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    packed-switch v3, :pswitch_data_0

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :pswitch_0
    invoke-static {v0, v14, v7, v8}, Lcom/ninja/engine/i;->OooO0O0(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;Ljava/util/List;Lcom/ninja/engine/ooOOoO00;)V

    .line 73
    .line 74
    .line 75
    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OoooO0O()V

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :pswitch_1
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOoo()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    const-string v0, "\\."

    .line 84
    .line 85
    invoke-virtual {v3, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const/4 v3, 0x0

    .line 90
    aget-object v17, v0, v3

    .line 91
    .line 92
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v18

    .line 96
    const/4 v3, 0x1

    .line 97
    aget-object v3, v0, v3

    .line 98
    .line 99
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result v19

    .line 103
    const/4 v3, 0x2

    .line 104
    aget-object v0, v0, v3

    .line 105
    .line 106
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 107
    .line 108
    .line 109
    move-result v20

    .line 110
    const/16 v22, 0x4

    .line 111
    .line 112
    const/16 v23, 0x0

    .line 113
    .line 114
    const/16 v21, 0x4

    .line 115
    .line 116
    invoke-static/range {v18 .. v23}, Lcom/ninja/engine/jF;->OooOO0(IIIIII)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-nez v0, :cond_0

    .line 121
    .line 122
    const-string v0, "Lottie only supports bodymovin >= 4.4.0"

    .line 123
    .line 124
    invoke-virtual {v14, v0}, Lcom/ninja/engine/e;->OooO00o(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    :cond_0
    :goto_2
    move-object/from16 v0, p0

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :pswitch_2
    move-object v0, v12

    .line 131
    move-object/from16 v17, v13

    .line 132
    .line 133
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0o()D

    .line 134
    .line 135
    .line 136
    move-result-wide v12

    .line 137
    double-to-float v6, v12

    .line 138
    :goto_3
    move-object v12, v0

    .line 139
    move-object/from16 v13, v17

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :pswitch_3
    move-object v0, v12

    .line 143
    move-object/from16 v17, v13

    .line 144
    .line 145
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0o()D

    .line 146
    .line 147
    .line 148
    move-result-wide v12

    .line 149
    double-to-float v3, v12

    .line 150
    const v5, 0x3c23d70a    # 0.01f

    .line 151
    .line 152
    .line 153
    sub-float v5, v3, v5

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :pswitch_4
    move-object v0, v12

    .line 157
    move-object/from16 v17, v13

    .line 158
    .line 159
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0o()D

    .line 160
    .line 161
    .line 162
    move-result-wide v3

    .line 163
    double-to-float v4, v3

    .line 164
    goto :goto_2

    .line 165
    :pswitch_5
    move-object v0, v12

    .line 166
    move-object/from16 v17, v13

    .line 167
    .line 168
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    .line 169
    .line 170
    .line 171
    move-result v15

    .line 172
    goto :goto_2

    .line 173
    :pswitch_6
    move-object v0, v12

    .line 174
    move-object/from16 v17, v13

    .line 175
    .line 176
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    goto :goto_2

    .line 181
    :cond_1
    move-object v0, v12

    .line 182
    move-object/from16 v17, v13

    .line 183
    .line 184
    int-to-float v2, v2

    .line 185
    mul-float v2, v2, v1

    .line 186
    .line 187
    float-to-int v2, v2

    .line 188
    int-to-float v3, v15

    .line 189
    mul-float v3, v3, v1

    .line 190
    .line 191
    float-to-int v1, v3

    .line 192
    new-instance v3, Landroid/graphics/Rect;

    .line 193
    .line 194
    const/4 v12, 0x0

    .line 195
    invoke-direct {v3, v12, v12, v2, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 196
    .line 197
    .line 198
    move-object v2, v14

    .line 199
    move-object v12, v0

    .line 200
    invoke-virtual/range {v2 .. v13}, Lcom/ninja/engine/e;->OooOo0(Landroid/graphics/Rect;FFFLjava/util/List;Lcom/ninja/engine/ooOOoO00;Ljava/util/Map;Ljava/util/Map;Lcom/ninja/engine/ku;Ljava/util/Map;Ljava/util/List;)V

    .line 201
    .line 202
    .line 203
    return-object v14

    .line 204
    nop

    .line 205
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static OooO0O0(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;Ljava/util/List;Lcom/ninja/engine/ooOOoO00;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooOOoo0;",
            "Lcom/ninja/engine/e;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/O00O00;",
            ">;",
            "Lcom/ninja/engine/ooOOoO00<",
            "Lcom/ninja/engine/O00O00;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOoo0;->OooO0O0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/O00O0000;->OooO00o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/O00O00;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/ninja/engine/O00O00;->OooO0Oo()Lcom/ninja/engine/O00O00$OooO00o;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget-object v3, Lcom/ninja/engine/O00O00$OooO00o;->OooOo0:Lcom/ninja/engine/O00O00$OooO00o;

    .line 20
    .line 21
    if-ne v2, v3, :cond_1

    .line 22
    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    :cond_1
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/ninja/engine/O00O00;->OooO0O0()J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    invoke-virtual {p3, v2, v3, v1}, Lcom/ninja/engine/ooOOoO00;->OooOo00(JLjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const/4 v1, 0x4

    .line 36
    if-le v0, v1, :cond_0

    .line 37
    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v2, "You have "

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers."

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v1}, Lcom/ninja/engine/oOO00oo0;->OooO0o0(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOoo0;->OooO0Oo()V

    .line 65
    .line 66
    .line 67
    return-void
.end method
