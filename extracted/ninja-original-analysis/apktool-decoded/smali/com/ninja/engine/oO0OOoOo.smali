.class public Lcom/ninja/engine/oO0OOoOo;
.super Lcom/ninja/engine/o0OO00oo;
.source "SourceFile"


# instance fields
.field public OooOooO:Lcom/ninja/engine/o0OO00OO;
    .annotation build Lcom/ninja/engine/Ka;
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

.field public final OooOooo:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/o0OO00oo;",
            ">;"
        }
    .end annotation
.end field

.field public Oooo0:Ljava/lang/Boolean;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final Oooo000:Landroid/graphics/RectF;

.field public final Oooo00O:Landroid/graphics/RectF;

.field public Oooo00o:Landroid/graphics/Paint;

.field public Oooo0O0:Ljava/lang/Boolean;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/k;Lcom/ninja/engine/O00O00;Ljava/util/List;Lcom/ninja/engine/e;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/k;",
            "Lcom/ninja/engine/O00O00;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/O00O00;",
            ">;",
            "Lcom/ninja/engine/e;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/o0OO00oo;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/O00O00;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Landroid/graphics/RectF;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo000:Landroid/graphics/RectF;

    .line 17
    .line 18
    new-instance v0, Landroid/graphics/RectF;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo00O:Landroid/graphics/RectF;

    .line 24
    .line 25
    new-instance v0, Landroid/graphics/Paint;

    .line 26
    .line 27
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo00o:Landroid/graphics/Paint;

    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/ninja/engine/O00O00;->OooOOoo()Lcom/ninja/engine/o00O000o;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    const/4 v0, 0x0

    .line 37
    if-eqz p2, :cond_0

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/ninja/engine/o00O000o;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iput-object p2, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooO:Lcom/ninja/engine/o0OO00OO;

    .line 44
    .line 45
    invoke-virtual {p0, p2}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 46
    .line 47
    .line 48
    iget-object p2, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooO:Lcom/ninja/engine/o0OO00OO;

    .line 49
    .line 50
    invoke-virtual {p2, p0}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iput-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooO:Lcom/ninja/engine/o0OO00OO;

    .line 55
    .line 56
    :goto_0
    new-instance p2, Lcom/ninja/engine/ooOOoO00;

    .line 57
    .line 58
    invoke-virtual {p4}, Lcom/ninja/engine/e;->OooOO0()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    invoke-direct {p2, v1}, Lcom/ninja/engine/ooOOoO00;-><init>(I)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    const/4 v2, 0x1

    .line 74
    sub-int/2addr v1, v2

    .line 75
    move-object v3, v0

    .line 76
    :goto_1
    const/4 v4, 0x0

    .line 77
    if-ltz v1, :cond_4

    .line 78
    .line 79
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    check-cast v5, Lcom/ninja/engine/O00O00;

    .line 84
    .line 85
    invoke-static {v5, p1, p4}, Lcom/ninja/engine/o0OO00oo;->OooOo0O(Lcom/ninja/engine/O00O00;Lcom/ninja/engine/k;Lcom/ninja/engine/e;)Lcom/ninja/engine/o0OO00oo;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    if-nez v6, :cond_1

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_1
    invoke-virtual {v6}, Lcom/ninja/engine/o0OO00oo;->OooOo0o()Lcom/ninja/engine/O00O00;

    .line 93
    .line 94
    .line 95
    move-result-object v7

    .line 96
    invoke-virtual {v7}, Lcom/ninja/engine/O00O00;->OooO0O0()J

    .line 97
    .line 98
    .line 99
    move-result-wide v7

    .line 100
    invoke-virtual {p2, v7, v8, v6}, Lcom/ninja/engine/ooOOoO00;->OooOo00(JLjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    if-eqz v3, :cond_2

    .line 104
    .line 105
    invoke-virtual {v3, v6}, Lcom/ninja/engine/o0OO00oo;->Oooo000(Lcom/ninja/engine/o0OO00oo;)V

    .line 106
    .line 107
    .line 108
    move-object v3, v0

    .line 109
    goto :goto_2

    .line 110
    :cond_2
    iget-object v7, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 111
    .line 112
    invoke-interface {v7, v4, v6}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    sget-object v4, Lcom/ninja/engine/oO0OOoOo$OooO00o;->OooO00o:[I

    .line 116
    .line 117
    invoke-virtual {v5}, Lcom/ninja/engine/O00O00;->OooO0o()Lcom/ninja/engine/O00O00$OooO0O0;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    aget v4, v4, v5

    .line 126
    .line 127
    if-eq v4, v2, :cond_3

    .line 128
    .line 129
    const/4 v5, 0x2

    .line 130
    if-eq v4, v5, :cond_3

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_3
    move-object v3, v6

    .line 134
    :goto_2
    add-int/lit8 v1, v1, -0x1

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_4
    :goto_3
    invoke-virtual {p2}, Lcom/ninja/engine/ooOOoO00;->OooOooO()I

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-ge v4, p1, :cond_7

    .line 142
    .line 143
    invoke-virtual {p2, v4}, Lcom/ninja/engine/ooOOoO00;->OooOOoo(I)J

    .line 144
    .line 145
    .line 146
    move-result-wide p3

    .line 147
    invoke-virtual {p2, p3, p4}, Lcom/ninja/engine/ooOOoO00;->OooOO0(J)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    check-cast p1, Lcom/ninja/engine/o0OO00oo;

    .line 152
    .line 153
    if-nez p1, :cond_5

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_5
    invoke-virtual {p1}, Lcom/ninja/engine/o0OO00oo;->OooOo0o()Lcom/ninja/engine/O00O00;

    .line 157
    .line 158
    .line 159
    move-result-object p3

    .line 160
    invoke-virtual {p3}, Lcom/ninja/engine/O00O00;->OooO0oo()J

    .line 161
    .line 162
    .line 163
    move-result-wide p3

    .line 164
    invoke-virtual {p2, p3, p4}, Lcom/ninja/engine/ooOOoO00;->OooOO0(J)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p3

    .line 168
    check-cast p3, Lcom/ninja/engine/o0OO00oo;

    .line 169
    .line 170
    if-eqz p3, :cond_6

    .line 171
    .line 172
    invoke-virtual {p1, p3}, Lcom/ninja/engine/o0OO00oo;->Oooo00o(Lcom/ninja/engine/o0OO00oo;)V

    .line 173
    .line 174
    .line 175
    :cond_6
    :goto_4
    add-int/lit8 v4, v4, 0x1

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_7
    return-void
.end method


# virtual methods
.method public OooO0OO(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/ninja/engine/o0OO00oo;->OooO0OO(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    const/4 p3, 0x1

    .line 11
    sub-int/2addr p2, p3

    .line 12
    :goto_0
    if-ltz p2, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo000:Landroid/graphics/RectF;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1, v1, v1, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/ninja/engine/o0OO00oo;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo000:Landroid/graphics/RectF;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOO0:Landroid/graphics/Matrix;

    .line 31
    .line 32
    invoke-virtual {v0, v1, v2, p3}, Lcom/ninja/engine/o0OO00oo;->OooO0OO(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo000:Landroid/graphics/RectF;

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/graphics/RectF;->union(Landroid/graphics/RectF;)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 p2, p2, -0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-void
.end method

.method public OooO0o0(Ljava/lang/Object;Lcom/ninja/engine/F;)V
    .locals 1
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
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OO00oo;->OooO0o0(Ljava/lang/Object;Lcom/ninja/engine/F;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/ninja/engine/y;->OooOoo:Ljava/lang/Float;

    .line 5
    .line 6
    if-ne p1, v0, :cond_1

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooO:Lcom/ninja/engine/o0OO00OO;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    const/4 p2, 0x0

    .line 15
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0OO00OO;->OooOOO(Lcom/ninja/engine/F;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p1, Lcom/ninja/engine/zF;

    .line 20
    .line 21
    invoke-direct {p1, p2}, Lcom/ninja/engine/zF;-><init>(Lcom/ninja/engine/F;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooO:Lcom/ninja/engine/o0OO00OO;

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooO:Lcom/ninja/engine/o0OO00OO;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method public OooOo0(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V
    .locals 6

    .line 1
    const-string v0, "CompositionLayer#draw"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo00O:Landroid/graphics/RectF;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 9
    .line 10
    invoke-virtual {v2}, Lcom/ninja/engine/O00O00;->OooOO0()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    int-to-float v2, v2

    .line 15
    iget-object v3, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 16
    .line 17
    invoke-virtual {v3}, Lcom/ninja/engine/O00O00;->OooO()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    int-to-float v3, v3

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-virtual {v1, v4, v4, v2, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo00O:Landroid/graphics/RectF;

    .line 27
    .line 28
    invoke-virtual {p2, v1}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOO:Lcom/ninja/engine/k;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/ninja/engine/k;->OoooO0O()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/16 v2, 0xff

    .line 38
    .line 39
    const/4 v3, 0x1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    iget-object v1, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-le v1, v3, :cond_0

    .line 49
    .line 50
    if-eq p3, v2, :cond_0

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const/4 v1, 0x0

    .line 55
    :goto_0
    if-eqz v1, :cond_1

    .line 56
    .line 57
    iget-object v4, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo00o:Landroid/graphics/Paint;

    .line 58
    .line 59
    invoke-virtual {v4, p3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 60
    .line 61
    .line 62
    iget-object v4, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo00O:Landroid/graphics/RectF;

    .line 63
    .line 64
    iget-object v5, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo00o:Landroid/graphics/Paint;

    .line 65
    .line 66
    invoke-static {p1, v4, v5}, Lcom/ninja/engine/jF;->OooOOO(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 71
    .line 72
    .line 73
    :goto_1
    if-eqz v1, :cond_2

    .line 74
    .line 75
    const/16 p3, 0xff

    .line 76
    .line 77
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 78
    .line 79
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    sub-int/2addr v1, v3

    .line 84
    :goto_2
    if-ltz v1, :cond_5

    .line 85
    .line 86
    iget-object v2, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo00O:Landroid/graphics/RectF;

    .line 87
    .line 88
    invoke-virtual {v2}, Landroid/graphics/RectF;->isEmpty()Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-nez v2, :cond_3

    .line 93
    .line 94
    iget-object v2, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo00O:Landroid/graphics/RectF;

    .line 95
    .line 96
    invoke-virtual {p1, v2}, Landroid/graphics/Canvas;->clipRect(Landroid/graphics/RectF;)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    goto :goto_3

    .line 101
    :cond_3
    const/4 v2, 0x1

    .line 102
    :goto_3
    if-eqz v2, :cond_4

    .line 103
    .line 104
    iget-object v2, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 105
    .line 106
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Lcom/ninja/engine/o0OO00oo;

    .line 111
    .line 112
    invoke-virtual {v2, p1, p2, p3}, Lcom/ninja/engine/o0OO00oo;->OooO0o(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V

    .line 113
    .line 114
    .line 115
    :cond_4
    add-int/lit8 v1, v1, -0x1

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_5
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 119
    .line 120
    .line 121
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method public OooOooo(Lcom/ninja/engine/oooooo0;ILjava/util/List;Lcom/ninja/engine/oooooo0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooooo0;",
            "I",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oooooo0;",
            ">;",
            "Lcom/ninja/engine/oooooo0;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/o0OO00oo;

    .line 17
    .line 18
    invoke-virtual {v1, p1, p2, p3, p4}, Lcom/ninja/engine/o0OO00oo;->OooO0oo(Lcom/ninja/engine/oooooo0;ILjava/util/List;Lcom/ninja/engine/oooooo0;)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public Oooo0(F)V
    .locals 3
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO00oo;->Oooo0(F)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooO:Lcom/ninja/engine/o0OO00OO;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOO:Lcom/ninja/engine/k;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/ninja/engine/k;->OooOo()Lcom/ninja/engine/e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lcom/ninja/engine/e;->OooO0o0()F

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const v0, 0x3c23d70a    # 0.01f

    .line 19
    .line 20
    .line 21
    add-float/2addr p1, v0

    .line 22
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/ninja/engine/O00O00;->OooO00o()Lcom/ninja/engine/e;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooOOOo()F

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iget-object v1, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooO:Lcom/ninja/engine/o0OO00OO;

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/lang/Float;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/ninja/engine/O00O00;->OooO00o()Lcom/ninja/engine/e;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v2}, Lcom/ninja/engine/e;->OooO0oo()F

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    mul-float v1, v1, v2

    .line 55
    .line 56
    sub-float/2addr v1, v0

    .line 57
    div-float p1, v1, p1

    .line 58
    .line 59
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooO:Lcom/ninja/engine/o0OO00OO;

    .line 60
    .line 61
    if-nez v0, :cond_1

    .line 62
    .line 63
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/ninja/engine/O00O00;->OooOOOo()F

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    sub-float/2addr p1, v0

    .line 70
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/ninja/engine/O00O00;->OooOo00()F

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    const/4 v1, 0x0

    .line 77
    cmpl-float v0, v0, v1

    .line 78
    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/ninja/engine/O00O00;->OooOo00()F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    div-float/2addr p1, v0

    .line 88
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 89
    .line 90
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    add-int/lit8 v0, v0, -0x1

    .line 95
    .line 96
    :goto_0
    if-ltz v0, :cond_3

    .line 97
    .line 98
    iget-object v1, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    check-cast v1, Lcom/ninja/engine/o0OO00oo;

    .line 105
    .line 106
    invoke-virtual {v1, p1}, Lcom/ninja/engine/o0OO00oo;->Oooo0(F)V

    .line 107
    .line 108
    .line 109
    add-int/lit8 v0, v0, -0x1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_3
    return-void
.end method

.method public Oooo00O(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO00oo;->Oooo00O(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/ninja/engine/o0OO00oo;

    .line 21
    .line 22
    invoke-virtual {v1, p1}, Lcom/ninja/engine/o0OO00oo;->Oooo00O(Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public Oooo0o()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo0:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->OooOoO0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    :goto_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo0:Ljava/lang/Boolean;

    .line 15
    .line 16
    return v1

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    sub-int/2addr v0, v1

    .line 24
    :goto_1
    if-ltz v0, :cond_2

    .line 25
    .line 26
    iget-object v2, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/ninja/engine/o0OO00oo;

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/ninja/engine/o0OO00oo;->OooOoO0()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo0:Ljava/lang/Boolean;

    .line 47
    .line 48
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo0:Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    return v0
.end method

.method public Oooo0o0()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo0O0:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    sub-int/2addr v0, v1

    .line 13
    :goto_0
    if-ltz v0, :cond_2

    .line 14
    .line 15
    iget-object v2, p0, Lcom/ninja/engine/oO0OOoOo;->OooOooo:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/ninja/engine/o0OO00oo;

    .line 22
    .line 23
    instance-of v3, v2, Lcom/ninja/engine/Sq;

    .line 24
    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/ninja/engine/o0OO00oo;->OooOo()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    :goto_1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo0O0:Ljava/lang/Boolean;

    .line 36
    .line 37
    return v1

    .line 38
    :cond_0
    instance-of v3, v2, Lcom/ninja/engine/oO0OOoOo;

    .line 39
    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    check-cast v2, Lcom/ninja/engine/oO0OOoOo;

    .line 43
    .line 44
    invoke-virtual {v2}, Lcom/ninja/engine/oO0OOoOo;->Oooo0o0()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 55
    .line 56
    iput-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo0O0:Ljava/lang/Boolean;

    .line 57
    .line 58
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/oO0OOoOo;->Oooo0O0:Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    return v0
.end method
