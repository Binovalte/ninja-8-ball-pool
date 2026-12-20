.class public final Lcom/bumptech/glide/OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/OooO0O0$OooO0Oo;,
        Lcom/bumptech/glide/OooO0O0$OooO0OO;,
        Lcom/bumptech/glide/OooO0O0$OooO0o0;
    }
.end annotation


# instance fields
.field public OooO:Lcom/ninja/engine/oOO0oo0$OooO00o;

.field public final OooO00o:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/ninja/engine/sB<",
            "**>;>;"
        }
    .end annotation
.end field

.field public final OooO0O0:Lcom/bumptech/glide/OooO0Oo$OooO00o;

.field public OooO0OO:Lcom/ninja/engine/oOo00OO;

.field public OooO0Oo:Lcom/ninja/engine/o0OOOo0;

.field public OooO0o:Lcom/ninja/engine/T5;

.field public OooO0o0:Lcom/ninja/engine/o00oooOO;

.field public OooO0oO:Lcom/ninja/engine/oo0o0OOO;

.field public OooO0oo:Lcom/ninja/engine/oo0o0OOO;

.field public OooOO0:Lcom/ninja/engine/W5;

.field public OooOO0O:Lcom/ninja/engine/oO0OOO0O;

.field public OooOO0o:I

.field public OooOOO:Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOOO0:Lcom/bumptech/glide/OooO00o$OooO00o;

.field public OooOOOO:Lcom/ninja/engine/oo0o0OOO;

.field public OooOOOo:Z

.field public OooOOo0:Ljava/util/List;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/Rl<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/o00ooo0o;

    invoke-direct {v0}, Lcom/ninja/engine/o00ooo0o;-><init>()V

    iput-object v0, p0, Lcom/bumptech/glide/OooO0O0;->OooO00o:Ljava/util/Map;

    new-instance v0, Lcom/bumptech/glide/OooO0Oo$OooO00o;

    invoke-direct {v0}, Lcom/bumptech/glide/OooO0Oo$OooO00o;-><init>()V

    iput-object v0, p0, Lcom/bumptech/glide/OooO0O0;->OooO0O0:Lcom/bumptech/glide/OooO0Oo$OooO00o;

    const/4 v0, 0x4

    iput v0, p0, Lcom/bumptech/glide/OooO0O0;->OooOO0o:I

    new-instance v0, Lcom/bumptech/glide/OooO0O0$OooO00o;

    invoke-direct {v0, p0}, Lcom/bumptech/glide/OooO0O0$OooO00o;-><init>(Lcom/bumptech/glide/OooO0O0;)V

    iput-object v0, p0, Lcom/bumptech/glide/OooO0O0;->OooOOO0:Lcom/bumptech/glide/OooO00o$OooO00o;

    return-void
.end method


# virtual methods
.method public OooO(Ljava/lang/Class;Lcom/ninja/engine/sB;)Lcom/bumptech/glide/OooO0O0;
    .locals 1
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/sB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/ninja/engine/sB<",
            "*TT;>;)",
            "Lcom/bumptech/glide/OooO0O0;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0O0;->OooO00o:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO00o(Lcom/ninja/engine/Rl;)Lcom/bumptech/glide/OooO0O0;
    .locals 1
    .param p1    # Lcom/ninja/engine/Rl;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Rl<",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/bumptech/glide/OooO0O0;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0O0;->OooOOo0:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/bumptech/glide/OooO0O0;->OooOOo0:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/OooO0O0;->OooOOo0:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public OooO0O0(Landroid/content/Context;Ljava/util/List;Lcom/ninja/engine/o00oOOo0;)Lcom/bumptech/glide/OooO00o;
    .locals 17
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oo0o0OoO;",
            ">;",
            "Lcom/ninja/engine/o00oOOo0;",
            ")",
            "Lcom/bumptech/glide/OooO00o;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0oO:Lcom/ninja/engine/oo0o0OOO;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/ninja/engine/oo0o0OOO;->OooOO0o()Lcom/ninja/engine/oo0o0OOO;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0oO:Lcom/ninja/engine/oo0o0OOO;

    .line 14
    .line 15
    :cond_0
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0oo:Lcom/ninja/engine/oo0o0OOO;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    invoke-static {}, Lcom/ninja/engine/oo0o0OOO;->OooO0oO()Lcom/ninja/engine/oo0o0OOO;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iput-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0oo:Lcom/ninja/engine/oo0o0OOO;

    .line 24
    .line 25
    :cond_1
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooOOOO:Lcom/ninja/engine/oo0o0OOO;

    .line 26
    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    invoke-static {}, Lcom/ninja/engine/oo0o0OOO;->OooO0Oo()Lcom/ninja/engine/oo0o0OOO;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooOOOO:Lcom/ninja/engine/oo0o0OOO;

    .line 34
    .line 35
    :cond_2
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooOO0:Lcom/ninja/engine/W5;

    .line 36
    .line 37
    if-nez v1, :cond_3

    .line 38
    .line 39
    new-instance v1, Lcom/ninja/engine/W5$OooO00o;

    .line 40
    .line 41
    invoke-direct {v1, v2}, Lcom/ninja/engine/W5$OooO00o;-><init>(Landroid/content/Context;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/ninja/engine/W5$OooO00o;->OooO00o()Lcom/ninja/engine/W5;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iput-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooOO0:Lcom/ninja/engine/W5;

    .line 49
    .line 50
    :cond_3
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooOO0O:Lcom/ninja/engine/oO0OOO0O;

    .line 51
    .line 52
    if-nez v1, :cond_4

    .line 53
    .line 54
    new-instance v1, Lcom/ninja/engine/oOO000oO;

    .line 55
    .line 56
    invoke-direct {v1}, Lcom/ninja/engine/oOO000oO;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooOO0O:Lcom/ninja/engine/oO0OOO0O;

    .line 60
    .line 61
    :cond_4
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0Oo:Lcom/ninja/engine/o0OOOo0;

    .line 62
    .line 63
    if-nez v1, :cond_6

    .line 64
    .line 65
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooOO0:Lcom/ninja/engine/W5;

    .line 66
    .line 67
    invoke-virtual {v1}, Lcom/ninja/engine/W5;->OooO0O0()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-lez v1, :cond_5

    .line 72
    .line 73
    new-instance v3, Lcom/ninja/engine/I;

    .line 74
    .line 75
    int-to-long v4, v1

    .line 76
    invoke-direct {v3, v4, v5}, Lcom/ninja/engine/I;-><init>(J)V

    .line 77
    .line 78
    .line 79
    iput-object v3, v0, Lcom/bumptech/glide/OooO0O0;->OooO0Oo:Lcom/ninja/engine/o0OOOo0;

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_5
    new-instance v1, Lcom/ninja/engine/o0OOOo0O;

    .line 83
    .line 84
    invoke-direct {v1}, Lcom/ninja/engine/o0OOOo0O;-><init>()V

    .line 85
    .line 86
    .line 87
    iput-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0Oo:Lcom/ninja/engine/o0OOOo0;

    .line 88
    .line 89
    :cond_6
    :goto_0
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0o0:Lcom/ninja/engine/o00oooOO;

    .line 90
    .line 91
    if-nez v1, :cond_7

    .line 92
    .line 93
    new-instance v1, Lcom/ninja/engine/H;

    .line 94
    .line 95
    iget-object v3, v0, Lcom/bumptech/glide/OooO0O0;->OooOO0:Lcom/ninja/engine/W5;

    .line 96
    .line 97
    invoke-virtual {v3}, Lcom/ninja/engine/W5;->OooO00o()I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    invoke-direct {v1, v3}, Lcom/ninja/engine/H;-><init>(I)V

    .line 102
    .line 103
    .line 104
    iput-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0o0:Lcom/ninja/engine/o00oooOO;

    .line 105
    .line 106
    :cond_7
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0o:Lcom/ninja/engine/T5;

    .line 107
    .line 108
    if-nez v1, :cond_8

    .line 109
    .line 110
    new-instance v1, Lcom/ninja/engine/Q;

    .line 111
    .line 112
    iget-object v3, v0, Lcom/bumptech/glide/OooO0O0;->OooOO0:Lcom/ninja/engine/W5;

    .line 113
    .line 114
    invoke-virtual {v3}, Lcom/ninja/engine/W5;->OooO0Oo()I

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    int-to-long v3, v3

    .line 119
    invoke-direct {v1, v3, v4}, Lcom/ninja/engine/Q;-><init>(J)V

    .line 120
    .line 121
    .line 122
    iput-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0o:Lcom/ninja/engine/T5;

    .line 123
    .line 124
    :cond_8
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO:Lcom/ninja/engine/oOO0oo0$OooO00o;

    .line 125
    .line 126
    if-nez v1, :cond_9

    .line 127
    .line 128
    new-instance v1, Lcom/ninja/engine/oooO0oo0;

    .line 129
    .line 130
    invoke-direct {v1, v2}, Lcom/ninja/engine/oooO0oo0;-><init>(Landroid/content/Context;)V

    .line 131
    .line 132
    .line 133
    iput-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO:Lcom/ninja/engine/oOO0oo0$OooO00o;

    .line 134
    .line 135
    :cond_9
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0OO:Lcom/ninja/engine/oOo00OO;

    .line 136
    .line 137
    if-nez v1, :cond_a

    .line 138
    .line 139
    new-instance v1, Lcom/ninja/engine/oOo00OO;

    .line 140
    .line 141
    iget-object v4, v0, Lcom/bumptech/glide/OooO0O0;->OooO0o:Lcom/ninja/engine/T5;

    .line 142
    .line 143
    iget-object v5, v0, Lcom/bumptech/glide/OooO0O0;->OooO:Lcom/ninja/engine/oOO0oo0$OooO00o;

    .line 144
    .line 145
    iget-object v6, v0, Lcom/bumptech/glide/OooO0O0;->OooO0oo:Lcom/ninja/engine/oo0o0OOO;

    .line 146
    .line 147
    iget-object v7, v0, Lcom/bumptech/glide/OooO0O0;->OooO0oO:Lcom/ninja/engine/oo0o0OOO;

    .line 148
    .line 149
    invoke-static {}, Lcom/ninja/engine/oo0o0OOO;->OooOOOO()Lcom/ninja/engine/oo0o0OOO;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    iget-object v9, v0, Lcom/bumptech/glide/OooO0O0;->OooOOOO:Lcom/ninja/engine/oo0o0OOO;

    .line 154
    .line 155
    iget-boolean v10, v0, Lcom/bumptech/glide/OooO0O0;->OooOOOo:Z

    .line 156
    .line 157
    move-object v3, v1

    .line 158
    invoke-direct/range {v3 .. v10}, Lcom/ninja/engine/oOo00OO;-><init>(Lcom/ninja/engine/T5;Lcom/ninja/engine/oOO0oo0$OooO00o;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Lcom/ninja/engine/oo0o0OOO;Z)V

    .line 159
    .line 160
    .line 161
    iput-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0OO:Lcom/ninja/engine/oOo00OO;

    .line 162
    .line 163
    :cond_a
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooOOo0:Ljava/util/List;

    .line 164
    .line 165
    if-nez v1, :cond_b

    .line 166
    .line 167
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    :goto_1
    iput-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooOOo0:Ljava/util/List;

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_b
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    goto :goto_1

    .line 179
    :goto_2
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooO0O0:Lcom/bumptech/glide/OooO0Oo$OooO00o;

    .line 180
    .line 181
    invoke-virtual {v1}, Lcom/bumptech/glide/OooO0Oo$OooO00o;->OooO0OO()Lcom/bumptech/glide/OooO0Oo;

    .line 182
    .line 183
    .line 184
    move-result-object v15

    .line 185
    new-instance v7, Lcom/bumptech/glide/manager/OooO0O0;

    .line 186
    .line 187
    iget-object v1, v0, Lcom/bumptech/glide/OooO0O0;->OooOOO:Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;

    .line 188
    .line 189
    invoke-direct {v7, v1}, Lcom/bumptech/glide/manager/OooO0O0;-><init>(Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;)V

    .line 190
    .line 191
    .line 192
    new-instance v16, Lcom/bumptech/glide/OooO00o;

    .line 193
    .line 194
    iget-object v3, v0, Lcom/bumptech/glide/OooO0O0;->OooO0OO:Lcom/ninja/engine/oOo00OO;

    .line 195
    .line 196
    iget-object v4, v0, Lcom/bumptech/glide/OooO0O0;->OooO0o:Lcom/ninja/engine/T5;

    .line 197
    .line 198
    iget-object v5, v0, Lcom/bumptech/glide/OooO0O0;->OooO0Oo:Lcom/ninja/engine/o0OOOo0;

    .line 199
    .line 200
    iget-object v6, v0, Lcom/bumptech/glide/OooO0O0;->OooO0o0:Lcom/ninja/engine/o00oooOO;

    .line 201
    .line 202
    iget-object v8, v0, Lcom/bumptech/glide/OooO0O0;->OooOO0O:Lcom/ninja/engine/oO0OOO0O;

    .line 203
    .line 204
    iget v9, v0, Lcom/bumptech/glide/OooO0O0;->OooOO0o:I

    .line 205
    .line 206
    iget-object v10, v0, Lcom/bumptech/glide/OooO0O0;->OooOOO0:Lcom/bumptech/glide/OooO00o$OooO00o;

    .line 207
    .line 208
    iget-object v11, v0, Lcom/bumptech/glide/OooO0O0;->OooO00o:Ljava/util/Map;

    .line 209
    .line 210
    iget-object v12, v0, Lcom/bumptech/glide/OooO0O0;->OooOOo0:Ljava/util/List;

    .line 211
    .line 212
    move-object/from16 v1, v16

    .line 213
    .line 214
    move-object/from16 v2, p1

    .line 215
    .line 216
    move-object/from16 v13, p2

    .line 217
    .line 218
    move-object/from16 v14, p3

    .line 219
    .line 220
    invoke-direct/range {v1 .. v15}, Lcom/bumptech/glide/OooO00o;-><init>(Landroid/content/Context;Lcom/ninja/engine/oOo00OO;Lcom/ninja/engine/T5;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;Lcom/bumptech/glide/manager/OooO0O0;Lcom/ninja/engine/oO0OOO0O;ILcom/bumptech/glide/OooO00o$OooO00o;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Lcom/ninja/engine/o00oOOo0;Lcom/bumptech/glide/OooO0Oo;)V

    .line 221
    .line 222
    .line 223
    return-object v16
.end method

.method public OooO0OO(Lcom/ninja/engine/oo0o0OOO;)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/oo0o0OOO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0;->OooOOOO:Lcom/ninja/engine/oo0o0OOO;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0Oo(Lcom/ninja/engine/o00oooOO;)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/o00oooOO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0;->OooO0o0:Lcom/ninja/engine/o00oooOO;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0o(Lcom/ninja/engine/oO0OOO0O;)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OOO0O;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0;->OooOO0O:Lcom/ninja/engine/oO0OOO0O;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0o0(Lcom/ninja/engine/o0OOOo0;)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/o0OOOo0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0;->OooO0Oo:Lcom/ninja/engine/o0OOOo0;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0oO(Lcom/bumptech/glide/OooO00o$OooO00o;)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .param p1    # Lcom/bumptech/glide/OooO00o$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/bumptech/glide/OooO00o$OooO00o;

    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0;->OooOOO0:Lcom/bumptech/glide/OooO00o$OooO00o;

    return-object p0
.end method

.method public OooO0oo(Lcom/ninja/engine/Vl;)Lcom/bumptech/glide/OooO0O0;
    .locals 1
    .param p1    # Lcom/ninja/engine/Vl;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/bumptech/glide/OooO0O0$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/bumptech/glide/OooO0O0$OooO0O0;-><init>(Lcom/bumptech/glide/OooO0O0;Lcom/ninja/engine/Vl;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/bumptech/glide/OooO0O0;->OooO0oO(Lcom/bumptech/glide/OooO00o$OooO00o;)Lcom/bumptech/glide/OooO0O0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public OooOO0(Z)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-object p0
.end method

.method public OooOO0O(Lcom/ninja/engine/oOO0oo0$OooO00o;)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/oOO0oo0$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0;->OooO:Lcom/ninja/engine/oOO0oo0$OooO00o;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOO0o(Lcom/ninja/engine/oo0o0OOO;)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/oo0o0OOO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0;->OooO0oo:Lcom/ninja/engine/oo0o0OOO;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOOO(Z)Lcom/bumptech/glide/OooO0O0;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0O0;->OooO0O0:Lcom/bumptech/glide/OooO0Oo$OooO00o;

    new-instance v1, Lcom/bumptech/glide/OooO0O0$OooO0OO;

    invoke-direct {v1}, Lcom/bumptech/glide/OooO0O0$OooO0OO;-><init>()V

    if-eqz p1, :cond_0

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1d

    if-lt p1, v2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {v0, v1, p1}, Lcom/bumptech/glide/OooO0Oo$OooO00o;->OooO0Oo(Lcom/bumptech/glide/OooO0Oo$OooO0O0;Z)Lcom/bumptech/glide/OooO0Oo$OooO00o;

    return-object p0
.end method

.method public OooOOO0(Lcom/ninja/engine/oOo00OO;)Lcom/bumptech/glide/OooO0O0;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0;->OooO0OO:Lcom/ninja/engine/oOo00OO;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOOOO(Z)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/bumptech/glide/OooO0O0;->OooOOOo:Z

    return-object p0
.end method

.method public OooOOOo(I)Lcom/bumptech/glide/OooO0O0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x2

    if-lt p1, v0, :cond_0

    const/4 v0, 0x6

    if-gt p1, v0, :cond_0

    iput p1, p0, Lcom/bumptech/glide/OooO0O0;->OooOO0o:I

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public OooOOo(Lcom/ninja/engine/T5;)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/T5;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0;->OooO0o:Lcom/ninja/engine/T5;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOOo0(Z)Lcom/bumptech/glide/OooO0O0;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0O0;->OooO0O0:Lcom/bumptech/glide/OooO0Oo$OooO00o;

    new-instance v1, Lcom/bumptech/glide/OooO0O0$OooO0Oo;

    invoke-direct {v1}, Lcom/bumptech/glide/OooO0O0$OooO0Oo;-><init>()V

    invoke-virtual {v0, v1, p1}, Lcom/bumptech/glide/OooO0Oo$OooO00o;->OooO0Oo(Lcom/bumptech/glide/OooO0Oo$OooO0O0;Z)Lcom/bumptech/glide/OooO0Oo$OooO00o;

    return-object p0
.end method

.method public OooOOoo(Lcom/ninja/engine/W5$OooO00o;)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/W5$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/W5$OooO00o;->OooO00o()Lcom/ninja/engine/W5;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/OooO0O0;->OooOo00(Lcom/ninja/engine/W5;)Lcom/bumptech/glide/OooO0O0;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public OooOo0(Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;)V
    .locals 0
    .param p1    # Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0;->OooOOO:Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;

    return-void
.end method

.method public OooOo00(Lcom/ninja/engine/W5;)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/W5;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0;->OooOO0:Lcom/ninja/engine/W5;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOo0O(Lcom/ninja/engine/oo0o0OOO;)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/oo0o0OOO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/OooO0O0;->OooOo0o(Lcom/ninja/engine/oo0o0OOO;)Lcom/bumptech/glide/OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOo0o(Lcom/ninja/engine/oo0o0OOO;)Lcom/bumptech/glide/OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/oo0o0OOO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0;->OooO0oO:Lcom/ninja/engine/oo0o0OOO;

    .line 2
    .line 3
    return-object p0
.end method
