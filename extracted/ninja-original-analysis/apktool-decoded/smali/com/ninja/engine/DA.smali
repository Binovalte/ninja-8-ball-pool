.class public Lcom/ninja/engine/DA;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public OooO:Lcom/ninja/engine/o0OO00OO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO00OO<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO00o:Landroid/graphics/Matrix;

.field public final OooO0O0:Landroid/graphics/Matrix;

.field public final OooO0OO:Landroid/graphics/Matrix;

.field public final OooO0Oo:Landroid/graphics/Matrix;

.field public OooO0o:Lcom/ninja/engine/o0OO00OO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO00OO<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0o0:[F

.field public OooO0oO:Lcom/ninja/engine/o0OO00OO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO00OO<",
            "*",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0oo:Lcom/ninja/engine/o0OO00OO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO00OO<",
            "Lcom/ninja/engine/so;",
            "Lcom/ninja/engine/so;",
            ">;"
        }
    .end annotation
.end field

.field public OooOO0:Lcom/ninja/engine/o0OO00OO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO00OO<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public OooOO0O:Lcom/ninja/engine/oo0000OO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOO0o:Lcom/ninja/engine/oo0000OO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOOO:Lcom/ninja/engine/o0OO00OO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO00OO<",
            "*",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public OooOOO0:Lcom/ninja/engine/o0OO00OO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO00OO<",
            "*",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00O0O0;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Matrix;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0OO()Lcom/ninja/engine/oOO00O;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    move-object v0, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0OO()Lcom/ninja/engine/oOO00O;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/ninja/engine/oOO00O;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooO0o:Lcom/ninja/engine/o0OO00OO;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0o()Lcom/ninja/engine/o00O0O0o;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    move-object v0, v1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0o()Lcom/ninja/engine/o00O0O0o;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0}, Lcom/ninja/engine/o00O0O0o;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :goto_1
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooO0oO:Lcom/ninja/engine/o0OO00OO;

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0oo()Lcom/ninja/engine/o00O00o0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    move-object v0, v1

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0oo()Lcom/ninja/engine/o00O00o0;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Lcom/ninja/engine/o00O00o0;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    :goto_2
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooO0oo:Lcom/ninja/engine/o0OO00OO;

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0oO()Lcom/ninja/engine/o00O000o;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-nez v0, :cond_3

    .line 71
    .line 72
    move-object v0, v1

    .line 73
    goto :goto_3

    .line 74
    :cond_3
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0oO()Lcom/ninja/engine/o00O000o;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Lcom/ninja/engine/o00O000o;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    :goto_3
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooO:Lcom/ninja/engine/o0OO00OO;

    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO()Lcom/ninja/engine/o00O000o;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-nez v0, :cond_4

    .line 89
    .line 90
    move-object v0, v1

    .line 91
    goto :goto_4

    .line 92
    :cond_4
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO()Lcom/ninja/engine/o00O000o;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Lcom/ninja/engine/o00O000o;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Lcom/ninja/engine/oo0000OO;

    .line 101
    .line 102
    :goto_4
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooOO0O:Lcom/ninja/engine/oo0000OO;

    .line 103
    .line 104
    if-eqz v0, :cond_5

    .line 105
    .line 106
    new-instance v0, Landroid/graphics/Matrix;

    .line 107
    .line 108
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooO0O0:Landroid/graphics/Matrix;

    .line 112
    .line 113
    new-instance v0, Landroid/graphics/Matrix;

    .line 114
    .line 115
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 116
    .line 117
    .line 118
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooO0OO:Landroid/graphics/Matrix;

    .line 119
    .line 120
    new-instance v0, Landroid/graphics/Matrix;

    .line 121
    .line 122
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 123
    .line 124
    .line 125
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooO0Oo:Landroid/graphics/Matrix;

    .line 126
    .line 127
    const/16 v0, 0x9

    .line 128
    .line 129
    new-array v0, v0, [F

    .line 130
    .line 131
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooO0o0:[F

    .line 132
    .line 133
    goto :goto_5

    .line 134
    :cond_5
    iput-object v1, p0, Lcom/ninja/engine/DA;->OooO0O0:Landroid/graphics/Matrix;

    .line 135
    .line 136
    iput-object v1, p0, Lcom/ninja/engine/DA;->OooO0OO:Landroid/graphics/Matrix;

    .line 137
    .line 138
    iput-object v1, p0, Lcom/ninja/engine/DA;->OooO0Oo:Landroid/graphics/Matrix;

    .line 139
    .line 140
    iput-object v1, p0, Lcom/ninja/engine/DA;->OooO0o0:[F

    .line 141
    .line 142
    :goto_5
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooOO0()Lcom/ninja/engine/o00O000o;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    if-nez v0, :cond_6

    .line 147
    .line 148
    move-object v0, v1

    .line 149
    goto :goto_6

    .line 150
    :cond_6
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooOO0()Lcom/ninja/engine/o00O000o;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-virtual {v0}, Lcom/ninja/engine/o00O000o;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    check-cast v0, Lcom/ninja/engine/oo0000OO;

    .line 159
    .line 160
    :goto_6
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooOO0o:Lcom/ninja/engine/oo0000OO;

    .line 161
    .line 162
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0o0()Lcom/ninja/engine/o00O00O;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    if-eqz v0, :cond_7

    .line 167
    .line 168
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0o0()Lcom/ninja/engine/o00O00O;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v0}, Lcom/ninja/engine/o00O00O;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooOO0:Lcom/ninja/engine/o0OO00OO;

    .line 177
    .line 178
    :cond_7
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooOO0O()Lcom/ninja/engine/o00O000o;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    if-eqz v0, :cond_8

    .line 183
    .line 184
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooOO0O()Lcom/ninja/engine/o00O000o;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-virtual {v0}, Lcom/ninja/engine/o00O000o;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    iput-object v0, p0, Lcom/ninja/engine/DA;->OooOOO0:Lcom/ninja/engine/o0OO00OO;

    .line 193
    .line 194
    goto :goto_7

    .line 195
    :cond_8
    iput-object v1, p0, Lcom/ninja/engine/DA;->OooOOO0:Lcom/ninja/engine/o0OO00OO;

    .line 196
    .line 197
    :goto_7
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0Oo()Lcom/ninja/engine/o00O000o;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    if-eqz v0, :cond_9

    .line 202
    .line 203
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0Oo()Lcom/ninja/engine/o00O000o;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-virtual {p1}, Lcom/ninja/engine/o00O000o;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    iput-object p1, p0, Lcom/ninja/engine/DA;->OooOOO:Lcom/ninja/engine/o0OO00OO;

    .line 212
    .line 213
    goto :goto_8

    .line 214
    :cond_9
    iput-object v1, p0, Lcom/ninja/engine/DA;->OooOOO:Lcom/ninja/engine/o0OO00OO;

    .line 215
    .line 216
    :goto_8
    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/o0OO00OO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0OO00OO<",
            "*",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOOO0:Lcom/ninja/engine/o0OO00OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO00o(Lcom/ninja/engine/o0OO00oo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0:Lcom/ninja/engine/o0OO00OO;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOOO0:Lcom/ninja/engine/o0OO00OO;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOOO:Lcom/ninja/engine/o0OO00OO;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0o:Lcom/ninja/engine/o0OO00OO;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0oO:Lcom/ninja/engine/o0OO00OO;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0oo:Lcom/ninja/engine/o0OO00OO;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO:Lcom/ninja/engine/o0OO00OO;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0O:Lcom/ninja/engine/oo0000OO;

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0o:Lcom/ninja/engine/oo0000OO;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0:Lcom/ninja/engine/o0OO00OO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOOO0:Lcom/ninja/engine/o0OO00OO;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOOO:Lcom/ninja/engine/o0OO00OO;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 20
    .line 21
    .line 22
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0o:Lcom/ninja/engine/o0OO00OO;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 27
    .line 28
    .line 29
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0oO:Lcom/ninja/engine/o0OO00OO;

    .line 30
    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 34
    .line 35
    .line 36
    :cond_4
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0oo:Lcom/ninja/engine/o0OO00OO;

    .line 37
    .line 38
    if-eqz v0, :cond_5

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 41
    .line 42
    .line 43
    :cond_5
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO:Lcom/ninja/engine/o0OO00OO;

    .line 44
    .line 45
    if-eqz v0, :cond_6

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 48
    .line 49
    .line 50
    :cond_6
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0O:Lcom/ninja/engine/oo0000OO;

    .line 51
    .line 52
    if-eqz v0, :cond_7

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 55
    .line 56
    .line 57
    :cond_7
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0o:Lcom/ninja/engine/oo0000OO;

    .line 58
    .line 59
    if-eqz v0, :cond_8

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 62
    .line 63
    .line 64
    :cond_8
    return-void
.end method

.method public OooO0OO(Ljava/lang/Object;Lcom/ninja/engine/F;)Z
    .locals 3
    .param p2    # Lcom/ninja/engine/F;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lcom/ninja/engine/F<",
            "TT;>;)Z"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/y;->OooO0o0:Landroid/graphics/PointF;

    if-ne p1, v0, :cond_1

    iget-object p1, p0, Lcom/ninja/engine/DA;->OooO0o:Lcom/ninja/engine/o0OO00OO;

    if-nez p1, :cond_0

    new-instance p1, Lcom/ninja/engine/zF;

    new-instance v0, Landroid/graphics/PointF;

    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    invoke-direct {p1, p2, v0}, Lcom/ninja/engine/zF;-><init>(Lcom/ninja/engine/F;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/ninja/engine/DA;->OooO0o:Lcom/ninja/engine/o0OO00OO;

    goto/16 :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0OO00OO;->OooOOO(Lcom/ninja/engine/F;)V

    goto/16 :goto_1

    :cond_1
    sget-object v0, Lcom/ninja/engine/y;->OooO0o:Landroid/graphics/PointF;

    if-ne p1, v0, :cond_2

    iget-object p1, p0, Lcom/ninja/engine/DA;->OooO0oO:Lcom/ninja/engine/o0OO00OO;

    if-nez p1, :cond_0

    new-instance p1, Lcom/ninja/engine/zF;

    new-instance v0, Landroid/graphics/PointF;

    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    invoke-direct {p1, p2, v0}, Lcom/ninja/engine/zF;-><init>(Lcom/ninja/engine/F;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/ninja/engine/DA;->OooO0oO:Lcom/ninja/engine/o0OO00OO;

    goto/16 :goto_1

    :cond_2
    sget-object v0, Lcom/ninja/engine/y;->OooO0oO:Ljava/lang/Float;

    if-ne p1, v0, :cond_3

    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0oO:Lcom/ninja/engine/o0OO00OO;

    instance-of v1, v0, Lcom/ninja/engine/Bu;

    if-eqz v1, :cond_3

    check-cast v0, Lcom/ninja/engine/Bu;

    invoke-virtual {v0, p2}, Lcom/ninja/engine/Bu;->OooOOo(Lcom/ninja/engine/F;)V

    goto/16 :goto_1

    :cond_3
    sget-object v0, Lcom/ninja/engine/y;->OooO0oo:Ljava/lang/Float;

    if-ne p1, v0, :cond_4

    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0oO:Lcom/ninja/engine/o0OO00OO;

    instance-of v1, v0, Lcom/ninja/engine/Bu;

    if-eqz v1, :cond_4

    check-cast v0, Lcom/ninja/engine/Bu;

    invoke-virtual {v0, p2}, Lcom/ninja/engine/Bu;->OooOOoo(Lcom/ninja/engine/F;)V

    goto/16 :goto_1

    :cond_4
    sget-object v0, Lcom/ninja/engine/y;->OooOOO0:Lcom/ninja/engine/so;

    if-ne p1, v0, :cond_5

    iget-object p1, p0, Lcom/ninja/engine/DA;->OooO0oo:Lcom/ninja/engine/o0OO00OO;

    if-nez p1, :cond_0

    new-instance p1, Lcom/ninja/engine/zF;

    new-instance v0, Lcom/ninja/engine/so;

    invoke-direct {v0}, Lcom/ninja/engine/so;-><init>()V

    invoke-direct {p1, p2, v0}, Lcom/ninja/engine/zF;-><init>(Lcom/ninja/engine/F;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/ninja/engine/DA;->OooO0oo:Lcom/ninja/engine/o0OO00OO;

    goto/16 :goto_1

    :cond_5
    sget-object v0, Lcom/ninja/engine/y;->OooOOO:Ljava/lang/Float;

    const/4 v1, 0x0

    if-ne p1, v0, :cond_6

    iget-object p1, p0, Lcom/ninja/engine/DA;->OooO:Lcom/ninja/engine/o0OO00OO;

    if-nez p1, :cond_0

    new-instance p1, Lcom/ninja/engine/zF;

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-direct {p1, p2, v0}, Lcom/ninja/engine/zF;-><init>(Lcom/ninja/engine/F;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/ninja/engine/DA;->OooO:Lcom/ninja/engine/o0OO00OO;

    goto/16 :goto_1

    :cond_6
    sget-object v0, Lcom/ninja/engine/y;->OooO0OO:Ljava/lang/Integer;

    const/16 v2, 0x64

    if-ne p1, v0, :cond_7

    iget-object p1, p0, Lcom/ninja/engine/DA;->OooOO0:Lcom/ninja/engine/o0OO00OO;

    if-nez p1, :cond_0

    new-instance p1, Lcom/ninja/engine/zF;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p1, p2, v0}, Lcom/ninja/engine/zF;-><init>(Lcom/ninja/engine/F;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/ninja/engine/DA;->OooOO0:Lcom/ninja/engine/o0OO00OO;

    goto/16 :goto_1

    :cond_7
    sget-object v0, Lcom/ninja/engine/y;->OooOoOO:Ljava/lang/Float;

    if-ne p1, v0, :cond_9

    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOOO0:Lcom/ninja/engine/o0OO00OO;

    if-eqz v0, :cond_9

    if-nez v0, :cond_8

    new-instance p1, Lcom/ninja/engine/zF;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p1, p2, v0}, Lcom/ninja/engine/zF;-><init>(Lcom/ninja/engine/F;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/ninja/engine/DA;->OooOOO0:Lcom/ninja/engine/o0OO00OO;

    goto :goto_1

    :cond_8
    invoke-virtual {v0, p2}, Lcom/ninja/engine/o0OO00OO;->OooOOO(Lcom/ninja/engine/F;)V

    goto :goto_1

    :cond_9
    sget-object v0, Lcom/ninja/engine/y;->OooOoo0:Ljava/lang/Float;

    if-ne p1, v0, :cond_a

    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOOO:Lcom/ninja/engine/o0OO00OO;

    if-eqz v0, :cond_a

    if-nez v0, :cond_8

    new-instance p1, Lcom/ninja/engine/zF;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p1, p2, v0}, Lcom/ninja/engine/zF;-><init>(Lcom/ninja/engine/F;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/ninja/engine/DA;->OooOOO:Lcom/ninja/engine/o0OO00OO;

    goto :goto_1

    :cond_a
    sget-object v0, Lcom/ninja/engine/y;->OooOOOO:Ljava/lang/Float;

    if-ne p1, v0, :cond_c

    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0O:Lcom/ninja/engine/oo0000OO;

    if-eqz v0, :cond_c

    if-nez v0, :cond_b

    new-instance p1, Lcom/ninja/engine/oo0000OO;

    new-instance v0, Lcom/ninja/engine/O0;

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/ninja/engine/O0;-><init>(Ljava/lang/Object;)V

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-direct {p1, v0}, Lcom/ninja/engine/oo0000OO;-><init>(Ljava/util/List;)V

    iput-object p1, p0, Lcom/ninja/engine/DA;->OooOO0O:Lcom/ninja/engine/oo0000OO;

    :cond_b
    iget-object p1, p0, Lcom/ninja/engine/DA;->OooOO0O:Lcom/ninja/engine/oo0000OO;

    goto/16 :goto_0

    :cond_c
    sget-object v0, Lcom/ninja/engine/y;->OooOOOo:Ljava/lang/Float;

    if-ne p1, v0, :cond_e

    iget-object p1, p0, Lcom/ninja/engine/DA;->OooOO0o:Lcom/ninja/engine/oo0000OO;

    if-eqz p1, :cond_e

    if-nez p1, :cond_d

    new-instance p1, Lcom/ninja/engine/oo0000OO;

    new-instance v0, Lcom/ninja/engine/O0;

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/ninja/engine/O0;-><init>(Ljava/lang/Object;)V

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-direct {p1, v0}, Lcom/ninja/engine/oo0000OO;-><init>(Ljava/util/List;)V

    iput-object p1, p0, Lcom/ninja/engine/DA;->OooOO0o:Lcom/ninja/engine/oo0000OO;

    :cond_d
    iget-object p1, p0, Lcom/ninja/engine/DA;->OooOO0o:Lcom/ninja/engine/oo0000OO;

    goto/16 :goto_0

    :goto_1
    const/4 p1, 0x1

    return p1

    :cond_e
    const/4 p1, 0x0

    return p1
.end method

.method public final OooO0Oo()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/16 v1, 0x9

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/DA;->OooO0o0:[F

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput v2, v1, v0

    .line 10
    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void
.end method

.method public OooO0o()Landroid/graphics/Matrix;
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0oO:Lcom/ninja/engine/o0OO00OO;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/graphics/PointF;

    .line 16
    .line 17
    iget v2, v0, Landroid/graphics/PointF;->x:F

    .line 18
    .line 19
    cmpl-float v3, v2, v1

    .line 20
    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    iget v3, v0, Landroid/graphics/PointF;->y:F

    .line 24
    .line 25
    cmpl-float v3, v3, v1

    .line 26
    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    :cond_0
    iget-object v3, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 30
    .line 31
    iget v0, v0, Landroid/graphics/PointF;->y:F

    .line 32
    .line 33
    invoke-virtual {v3, v2, v0}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO:Lcom/ninja/engine/o0OO00OO;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    instance-of v2, v0, Lcom/ninja/engine/zF;

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Ljava/lang/Float;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    check-cast v0, Lcom/ninja/engine/oo0000OO;

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/ninja/engine/oo0000OO;->OooOOOo()F

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    :goto_0
    cmpl-float v2, v0, v1

    .line 62
    .line 63
    if-eqz v2, :cond_3

    .line 64
    .line 65
    iget-object v2, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 66
    .line 67
    invoke-virtual {v2, v0}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 68
    .line 69
    .line 70
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0O:Lcom/ninja/engine/oo0000OO;

    .line 71
    .line 72
    const/high16 v2, 0x3f800000    # 1.0f

    .line 73
    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0o:Lcom/ninja/engine/oo0000OO;

    .line 77
    .line 78
    const/high16 v3, 0x42b40000    # 90.0f

    .line 79
    .line 80
    if-nez v0, :cond_4

    .line 81
    .line 82
    const/4 v0, 0x0

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    invoke-virtual {v0}, Lcom/ninja/engine/oo0000OO;->OooOOOo()F

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    neg-float v0, v0

    .line 89
    add-float/2addr v0, v3

    .line 90
    float-to-double v4, v0

    .line 91
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 92
    .line 93
    .line 94
    move-result-wide v4

    .line 95
    invoke-static {v4, v5}, Ljava/lang/Math;->cos(D)D

    .line 96
    .line 97
    .line 98
    move-result-wide v4

    .line 99
    double-to-float v0, v4

    .line 100
    :goto_1
    iget-object v4, p0, Lcom/ninja/engine/DA;->OooOO0o:Lcom/ninja/engine/oo0000OO;

    .line 101
    .line 102
    if-nez v4, :cond_5

    .line 103
    .line 104
    const/high16 v3, 0x3f800000    # 1.0f

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_5
    invoke-virtual {v4}, Lcom/ninja/engine/oo0000OO;->OooOOOo()F

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    neg-float v4, v4

    .line 112
    add-float/2addr v4, v3

    .line 113
    float-to-double v3, v4

    .line 114
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    .line 115
    .line 116
    .line 117
    move-result-wide v3

    .line 118
    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    .line 119
    .line 120
    .line 121
    move-result-wide v3

    .line 122
    double-to-float v3, v3

    .line 123
    :goto_2
    iget-object v4, p0, Lcom/ninja/engine/DA;->OooOO0O:Lcom/ninja/engine/oo0000OO;

    .line 124
    .line 125
    invoke-virtual {v4}, Lcom/ninja/engine/oo0000OO;->OooOOOo()F

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    float-to-double v4, v4

    .line 130
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 131
    .line 132
    .line 133
    move-result-wide v4

    .line 134
    invoke-static {v4, v5}, Ljava/lang/Math;->tan(D)D

    .line 135
    .line 136
    .line 137
    move-result-wide v4

    .line 138
    double-to-float v4, v4

    .line 139
    invoke-virtual {p0}, Lcom/ninja/engine/DA;->OooO0Oo()V

    .line 140
    .line 141
    .line 142
    iget-object v5, p0, Lcom/ninja/engine/DA;->OooO0o0:[F

    .line 143
    .line 144
    const/4 v6, 0x0

    .line 145
    aput v0, v5, v6

    .line 146
    .line 147
    const/4 v7, 0x1

    .line 148
    aput v3, v5, v7

    .line 149
    .line 150
    neg-float v8, v3

    .line 151
    const/4 v9, 0x3

    .line 152
    aput v8, v5, v9

    .line 153
    .line 154
    const/4 v10, 0x4

    .line 155
    aput v0, v5, v10

    .line 156
    .line 157
    const/16 v11, 0x8

    .line 158
    .line 159
    aput v2, v5, v11

    .line 160
    .line 161
    iget-object v12, p0, Lcom/ninja/engine/DA;->OooO0O0:Landroid/graphics/Matrix;

    .line 162
    .line 163
    invoke-virtual {v12, v5}, Landroid/graphics/Matrix;->setValues([F)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/ninja/engine/DA;->OooO0Oo()V

    .line 167
    .line 168
    .line 169
    iget-object v5, p0, Lcom/ninja/engine/DA;->OooO0o0:[F

    .line 170
    .line 171
    aput v2, v5, v6

    .line 172
    .line 173
    aput v4, v5, v9

    .line 174
    .line 175
    aput v2, v5, v10

    .line 176
    .line 177
    aput v2, v5, v11

    .line 178
    .line 179
    iget-object v4, p0, Lcom/ninja/engine/DA;->OooO0OO:Landroid/graphics/Matrix;

    .line 180
    .line 181
    invoke-virtual {v4, v5}, Landroid/graphics/Matrix;->setValues([F)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0}, Lcom/ninja/engine/DA;->OooO0Oo()V

    .line 185
    .line 186
    .line 187
    iget-object v4, p0, Lcom/ninja/engine/DA;->OooO0o0:[F

    .line 188
    .line 189
    aput v0, v4, v6

    .line 190
    .line 191
    aput v8, v4, v7

    .line 192
    .line 193
    aput v3, v4, v9

    .line 194
    .line 195
    aput v0, v4, v10

    .line 196
    .line 197
    aput v2, v4, v11

    .line 198
    .line 199
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0Oo:Landroid/graphics/Matrix;

    .line 200
    .line 201
    invoke-virtual {v0, v4}, Landroid/graphics/Matrix;->setValues([F)V

    .line 202
    .line 203
    .line 204
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0OO:Landroid/graphics/Matrix;

    .line 205
    .line 206
    iget-object v3, p0, Lcom/ninja/engine/DA;->OooO0O0:Landroid/graphics/Matrix;

    .line 207
    .line 208
    invoke-virtual {v0, v3}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 209
    .line 210
    .line 211
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0Oo:Landroid/graphics/Matrix;

    .line 212
    .line 213
    iget-object v3, p0, Lcom/ninja/engine/DA;->OooO0OO:Landroid/graphics/Matrix;

    .line 214
    .line 215
    invoke-virtual {v0, v3}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 216
    .line 217
    .line 218
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 219
    .line 220
    iget-object v3, p0, Lcom/ninja/engine/DA;->OooO0Oo:Landroid/graphics/Matrix;

    .line 221
    .line 222
    invoke-virtual {v0, v3}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 223
    .line 224
    .line 225
    :cond_6
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0oo:Lcom/ninja/engine/o0OO00OO;

    .line 226
    .line 227
    if-eqz v0, :cond_8

    .line 228
    .line 229
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    check-cast v0, Lcom/ninja/engine/so;

    .line 234
    .line 235
    invoke-virtual {v0}, Lcom/ninja/engine/so;->OooO0O0()F

    .line 236
    .line 237
    .line 238
    move-result v3

    .line 239
    cmpl-float v3, v3, v2

    .line 240
    .line 241
    if-nez v3, :cond_7

    .line 242
    .line 243
    invoke-virtual {v0}, Lcom/ninja/engine/so;->OooO0OO()F

    .line 244
    .line 245
    .line 246
    move-result v3

    .line 247
    cmpl-float v2, v3, v2

    .line 248
    .line 249
    if-eqz v2, :cond_8

    .line 250
    .line 251
    :cond_7
    iget-object v2, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 252
    .line 253
    invoke-virtual {v0}, Lcom/ninja/engine/so;->OooO0O0()F

    .line 254
    .line 255
    .line 256
    move-result v3

    .line 257
    invoke-virtual {v0}, Lcom/ninja/engine/so;->OooO0OO()F

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    invoke-virtual {v2, v3, v0}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 262
    .line 263
    .line 264
    :cond_8
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0o:Lcom/ninja/engine/o0OO00OO;

    .line 265
    .line 266
    if-eqz v0, :cond_a

    .line 267
    .line 268
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    check-cast v0, Landroid/graphics/PointF;

    .line 273
    .line 274
    iget v2, v0, Landroid/graphics/PointF;->x:F

    .line 275
    .line 276
    cmpl-float v3, v2, v1

    .line 277
    .line 278
    if-nez v3, :cond_9

    .line 279
    .line 280
    iget v3, v0, Landroid/graphics/PointF;->y:F

    .line 281
    .line 282
    cmpl-float v1, v3, v1

    .line 283
    .line 284
    if-eqz v1, :cond_a

    .line 285
    .line 286
    :cond_9
    iget-object v1, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 287
    .line 288
    neg-float v2, v2

    .line 289
    iget v0, v0, Landroid/graphics/PointF;->y:F

    .line 290
    .line 291
    neg-float v0, v0

    .line 292
    invoke-virtual {v1, v2, v0}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 293
    .line 294
    .line 295
    :cond_a
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 296
    .line 297
    return-object v0
.end method

.method public OooO0o0()Lcom/ninja/engine/o0OO00OO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0OO00OO<",
            "*",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOOO:Lcom/ninja/engine/o0OO00OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO(F)Landroid/graphics/Matrix;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0oO:Lcom/ninja/engine/o0OO00OO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move-object v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/graphics/PointF;

    .line 13
    .line 14
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/DA;->OooO0oo:Lcom/ninja/engine/o0OO00OO;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    move-object v2, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {v2}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lcom/ninja/engine/so;

    .line 25
    .line 26
    :goto_1
    iget-object v3, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 27
    .line 28
    invoke-virtual {v3}, Landroid/graphics/Matrix;->reset()V

    .line 29
    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object v3, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 34
    .line 35
    iget v4, v0, Landroid/graphics/PointF;->x:F

    .line 36
    .line 37
    mul-float v4, v4, p1

    .line 38
    .line 39
    iget v0, v0, Landroid/graphics/PointF;->y:F

    .line 40
    .line 41
    mul-float v0, v0, p1

    .line 42
    .line 43
    invoke-virtual {v3, v4, v0}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 44
    .line 45
    .line 46
    :cond_2
    if-eqz v2, :cond_3

    .line 47
    .line 48
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 49
    .line 50
    invoke-virtual {v2}, Lcom/ninja/engine/so;->OooO0O0()F

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    float-to-double v3, v3

    .line 55
    float-to-double v5, p1

    .line 56
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->pow(DD)D

    .line 57
    .line 58
    .line 59
    move-result-wide v3

    .line 60
    double-to-float v3, v3

    .line 61
    invoke-virtual {v2}, Lcom/ninja/engine/so;->OooO0OO()F

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    float-to-double v7, v2

    .line 66
    invoke-static {v7, v8, v5, v6}, Ljava/lang/Math;->pow(DD)D

    .line 67
    .line 68
    .line 69
    move-result-wide v4

    .line 70
    double-to-float v2, v4

    .line 71
    invoke-virtual {v0, v3, v2}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 72
    .line 73
    .line 74
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO:Lcom/ninja/engine/o0OO00OO;

    .line 75
    .line 76
    if-eqz v0, :cond_7

    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Ljava/lang/Float;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    iget-object v2, p0, Lcom/ninja/engine/DA;->OooO0o:Lcom/ninja/engine/o0OO00OO;

    .line 89
    .line 90
    if-nez v2, :cond_4

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    invoke-virtual {v2}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Landroid/graphics/PointF;

    .line 98
    .line 99
    :goto_2
    iget-object v2, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 100
    .line 101
    mul-float v0, v0, p1

    .line 102
    .line 103
    const/4 p1, 0x0

    .line 104
    if-nez v1, :cond_5

    .line 105
    .line 106
    const/4 v3, 0x0

    .line 107
    goto :goto_3

    .line 108
    :cond_5
    iget v3, v1, Landroid/graphics/PointF;->x:F

    .line 109
    .line 110
    :goto_3
    if-nez v1, :cond_6

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_6
    iget p1, v1, Landroid/graphics/PointF;->y:F

    .line 114
    .line 115
    :goto_4
    invoke-virtual {v2, v0, v3, p1}, Landroid/graphics/Matrix;->preRotate(FFF)Z

    .line 116
    .line 117
    .line 118
    :cond_7
    iget-object p1, p0, Lcom/ninja/engine/DA;->OooO00o:Landroid/graphics/Matrix;

    .line 119
    .line 120
    return-object p1
.end method

.method public OooO0oo()Lcom/ninja/engine/o0OO00OO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0OO00OO<",
            "*",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0:Lcom/ninja/engine/o0OO00OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0:Lcom/ninja/engine/o0OO00OO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooOOO0(F)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOOO0:Lcom/ninja/engine/o0OO00OO;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooOOO0(F)V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOOO:Lcom/ninja/engine/o0OO00OO;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooOOO0(F)V

    .line 20
    .line 21
    .line 22
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0o:Lcom/ninja/engine/o0OO00OO;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooOOO0(F)V

    .line 27
    .line 28
    .line 29
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0oO:Lcom/ninja/engine/o0OO00OO;

    .line 30
    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooOOO0(F)V

    .line 34
    .line 35
    .line 36
    :cond_4
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO0oo:Lcom/ninja/engine/o0OO00OO;

    .line 37
    .line 38
    if-eqz v0, :cond_5

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooOOO0(F)V

    .line 41
    .line 42
    .line 43
    :cond_5
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooO:Lcom/ninja/engine/o0OO00OO;

    .line 44
    .line 45
    if-eqz v0, :cond_6

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooOOO0(F)V

    .line 48
    .line 49
    .line 50
    :cond_6
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0O:Lcom/ninja/engine/oo0000OO;

    .line 51
    .line 52
    if-eqz v0, :cond_7

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooOOO0(F)V

    .line 55
    .line 56
    .line 57
    :cond_7
    iget-object v0, p0, Lcom/ninja/engine/DA;->OooOO0o:Lcom/ninja/engine/oo0000OO;

    .line 58
    .line 59
    if-eqz v0, :cond_8

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooOOO0(F)V

    .line 62
    .line 63
    .line 64
    :cond_8
    return-void
.end method
