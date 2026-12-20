.class public abstract Lcom/ninja/engine/o0OO00oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOOOooO0;
.implements Lcom/ninja/engine/o0OO00OO$OooO0O0;
.implements Lcom/ninja/engine/oooooo0O;


# static fields
.field public static final OooOoO:I = 0x2

.field public static final OooOoOO:I = 0x10

.field public static final OooOoo:I = 0x13

.field public static final OooOoo0:I = 0x1


# instance fields
.field public final OooO:Landroid/graphics/RectF;

.field public final OooO00o:Landroid/graphics/Path;

.field public final OooO0O0:Landroid/graphics/Matrix;

.field public final OooO0OO:Landroid/graphics/Paint;

.field public final OooO0Oo:Landroid/graphics/Paint;

.field public final OooO0o:Landroid/graphics/Paint;

.field public final OooO0o0:Landroid/graphics/Paint;

.field public final OooO0oO:Landroid/graphics/Paint;

.field public final OooO0oo:Landroid/graphics/RectF;

.field public final OooOO0:Landroid/graphics/RectF;

.field public final OooOO0O:Landroid/graphics/RectF;

.field public final OooOO0o:Ljava/lang/String;

.field public final OooOOO:Lcom/ninja/engine/k;

.field public final OooOOO0:Landroid/graphics/Matrix;

.field public final OooOOOO:Lcom/ninja/engine/O00O00;

.field public OooOOOo:Lcom/ninja/engine/Y0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOOo:Lcom/ninja/engine/o0OO00oo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOOo0:Lcom/ninja/engine/oo0000OO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOOoo:Lcom/ninja/engine/o0OO00oo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOo:Z

.field public final OooOo0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/o0OO00OO<",
            "**>;>;"
        }
    .end annotation
.end field

.field public OooOo00:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/o0OO00oo;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOo0O:Lcom/ninja/engine/DA;

.field public OooOo0o:Z

.field public OooOoO0:Landroid/graphics/Paint;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/k;Lcom/ninja/engine/O00O00;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Path;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 10
    .line 11
    new-instance v0, Landroid/graphics/Matrix;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 17
    .line 18
    new-instance v0, Lcom/ninja/engine/O000o0oO;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-direct {v0, v1}, Lcom/ninja/engine/O000o0oO;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 25
    .line 26
    new-instance v0, Lcom/ninja/engine/O000o0oO;

    .line 27
    .line 28
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/O000o0oO;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0Oo:Landroid/graphics/Paint;

    .line 34
    .line 35
    new-instance v0, Lcom/ninja/engine/O000o0oO;

    .line 36
    .line 37
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->DST_OUT:Landroid/graphics/PorterDuff$Mode;

    .line 38
    .line 39
    invoke-direct {v0, v1, v3}, Lcom/ninja/engine/O000o0oO;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0o0:Landroid/graphics/Paint;

    .line 43
    .line 44
    new-instance v0, Lcom/ninja/engine/O000o0oO;

    .line 45
    .line 46
    invoke-direct {v0, v1}, Lcom/ninja/engine/O000o0oO;-><init>(I)V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0o:Landroid/graphics/Paint;

    .line 50
    .line 51
    new-instance v4, Lcom/ninja/engine/O000o0oO;

    .line 52
    .line 53
    sget-object v5, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    .line 54
    .line 55
    invoke-direct {v4, v5}, Lcom/ninja/engine/O000o0oO;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 56
    .line 57
    .line 58
    iput-object v4, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oO:Landroid/graphics/Paint;

    .line 59
    .line 60
    new-instance v4, Landroid/graphics/RectF;

    .line 61
    .line 62
    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object v4, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 66
    .line 67
    new-instance v4, Landroid/graphics/RectF;

    .line 68
    .line 69
    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object v4, p0, Lcom/ninja/engine/o0OO00oo;->OooO:Landroid/graphics/RectF;

    .line 73
    .line 74
    new-instance v4, Landroid/graphics/RectF;

    .line 75
    .line 76
    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object v4, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0:Landroid/graphics/RectF;

    .line 80
    .line 81
    new-instance v4, Landroid/graphics/RectF;

    .line 82
    .line 83
    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object v4, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0O:Landroid/graphics/RectF;

    .line 87
    .line 88
    new-instance v4, Landroid/graphics/Matrix;

    .line 89
    .line 90
    invoke-direct {v4}, Landroid/graphics/Matrix;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object v4, p0, Lcom/ninja/engine/o0OO00oo;->OooOOO0:Landroid/graphics/Matrix;

    .line 94
    .line 95
    new-instance v4, Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v4, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0:Ljava/util/List;

    .line 101
    .line 102
    iput-boolean v1, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0o:Z

    .line 103
    .line 104
    iput-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOO:Lcom/ninja/engine/k;

    .line 105
    .line 106
    iput-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 107
    .line 108
    new-instance p1, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2}, Lcom/ninja/engine/O00O00;->OooO0oO()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v1, "#draw"

    .line 121
    .line 122
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    iput-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0o:Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {p2}, Lcom/ninja/engine/O00O00;->OooO0o()Lcom/ninja/engine/O00O00$OooO0O0;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    sget-object v1, Lcom/ninja/engine/O00O00$OooO0O0;->OooOo0:Lcom/ninja/engine/O00O00$OooO0O0;

    .line 136
    .line 137
    if-ne p1, v1, :cond_0

    .line 138
    .line 139
    new-instance p1, Landroid/graphics/PorterDuffXfermode;

    .line 140
    .line 141
    invoke-direct {p1, v3}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 142
    .line 143
    .line 144
    :goto_0
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_0
    new-instance p1, Landroid/graphics/PorterDuffXfermode;

    .line 149
    .line 150
    invoke-direct {p1, v2}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :goto_1
    invoke-virtual {p2}, Lcom/ninja/engine/O00O00;->OooOo0()Lcom/ninja/engine/o00O0O0;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {p1}, Lcom/ninja/engine/o00O0O0;->OooO0O0()Lcom/ninja/engine/DA;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    iput-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0O:Lcom/ninja/engine/DA;

    .line 163
    .line 164
    invoke-virtual {p1, p0}, Lcom/ninja/engine/DA;->OooO0O0(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p2}, Lcom/ninja/engine/O00O00;->OooO0o0()Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    if-eqz p1, :cond_2

    .line 172
    .line 173
    invoke-virtual {p2}, Lcom/ninja/engine/O00O00;->OooO0o0()Ljava/util/List;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    if-nez p1, :cond_2

    .line 182
    .line 183
    new-instance p1, Lcom/ninja/engine/Y0;

    .line 184
    .line 185
    invoke-virtual {p2}, Lcom/ninja/engine/O00O00;->OooO0o0()Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object p2

    .line 189
    invoke-direct {p1, p2}, Lcom/ninja/engine/Y0;-><init>(Ljava/util/List;)V

    .line 190
    .line 191
    .line 192
    iput-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 193
    .line 194
    invoke-virtual {p1}, Lcom/ninja/engine/Y0;->OooO00o()Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 203
    .line 204
    .line 205
    move-result p2

    .line 206
    if-eqz p2, :cond_1

    .line 207
    .line 208
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    check-cast p2, Lcom/ninja/engine/o0OO00OO;

    .line 213
    .line 214
    invoke-virtual {p2, p0}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 215
    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 219
    .line 220
    invoke-virtual {p1}, Lcom/ninja/engine/Y0;->OooO0OO()Ljava/util/List;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 229
    .line 230
    .line 231
    move-result p2

    .line 232
    if-eqz p2, :cond_2

    .line 233
    .line 234
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p2

    .line 238
    check-cast p2, Lcom/ninja/engine/o0OO00OO;

    .line 239
    .line 240
    invoke-virtual {p0, p2}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p2, p0}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 244
    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->Oooo0OO()V

    .line 248
    .line 249
    .line 250
    return-void
.end method

.method public static synthetic OooO(Lcom/ninja/engine/o0OO00oo;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO00oo;->Oooo0O0(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/o0OO00oo;)Lcom/ninja/engine/oo0000OO;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo0:Lcom/ninja/engine/oo0000OO;

    .line 2
    .line 3
    return-object p0
.end method

.method public static OooOo0O(Lcom/ninja/engine/O00O00;Lcom/ninja/engine/k;Lcom/ninja/engine/e;)Lcom/ninja/engine/o0OO00oo;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o0OO00oo$OooO0O0;->OooO00o:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/O00O00;->OooO0Oo()Lcom/ninja/engine/O00O00$OooO00o;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    aget v0, v0, v1

    .line 12
    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    new-instance p1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string p2, "Unknown layer type "

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/ninja/engine/O00O00;->OooO0Oo()Lcom/ninja/engine/O00O00$OooO00o;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0}, Lcom/ninja/engine/oOO00oo0;->OooO0o0(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    return-object p0

    .line 42
    :pswitch_0
    new-instance p2, Lcom/ninja/engine/Iy;

    .line 43
    .line 44
    invoke-direct {p2, p1, p0}, Lcom/ninja/engine/Iy;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/O00O00;)V

    .line 45
    .line 46
    .line 47
    return-object p2

    .line 48
    :pswitch_1
    new-instance p2, Lcom/ninja/engine/Ha;

    .line 49
    .line 50
    invoke-direct {p2, p1, p0}, Lcom/ninja/engine/Ha;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/O00O00;)V

    .line 51
    .line 52
    .line 53
    return-object p2

    .line 54
    :pswitch_2
    new-instance p2, Lcom/ninja/engine/ooOOoo00;

    .line 55
    .line 56
    invoke-direct {p2, p1, p0}, Lcom/ninja/engine/ooOOoo00;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/O00O00;)V

    .line 57
    .line 58
    .line 59
    return-object p2

    .line 60
    :pswitch_3
    new-instance p2, Lcom/ninja/engine/au;

    .line 61
    .line 62
    invoke-direct {p2, p1, p0}, Lcom/ninja/engine/au;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/O00O00;)V

    .line 63
    .line 64
    .line 65
    return-object p2

    .line 66
    :pswitch_4
    new-instance v0, Lcom/ninja/engine/oO0OOoOo;

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/ninja/engine/O00O00;->OooOO0O()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {p2, v1}, Lcom/ninja/engine/e;->OooOOOO(Ljava/lang/String;)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-direct {v0, p1, p0, v1, p2}, Lcom/ninja/engine/oO0OOoOo;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/O00O00;Ljava/util/List;Lcom/ninja/engine/e;)V

    .line 77
    .line 78
    .line 79
    return-object v0

    .line 80
    :pswitch_5
    new-instance p2, Lcom/ninja/engine/Sq;

    .line 81
    .line 82
    invoke-direct {p2, p1, p0}, Lcom/ninja/engine/Sq;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/O00O00;)V

    .line 83
    .line 84
    .line 85
    return-object p2

    .line 86
    nop

    .line 87
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public OooO00o()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->OooOoo0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooO0O0(Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oO00ooO0;",
            ">;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oO00ooO0;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OooO0OO(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 1
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0, v0, v0, v0}, Landroid/graphics/RectF;->set(FFFF)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->OooOOoo()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOO0:Landroid/graphics/Matrix;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 13
    .line 14
    .line 15
    if-eqz p3, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOo00:Ljava/util/List;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    add-int/lit8 p1, p1, -0x1

    .line 26
    .line 27
    :goto_0
    if-ltz p1, :cond_1

    .line 28
    .line 29
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOO0:Landroid/graphics/Matrix;

    .line 30
    .line 31
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooOo00:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    check-cast p3, Lcom/ninja/engine/o0OO00oo;

    .line 38
    .line 39
    iget-object p3, p3, Lcom/ninja/engine/o0OO00oo;->OooOo0O:Lcom/ninja/engine/DA;

    .line 40
    .line 41
    invoke-virtual {p3}, Lcom/ninja/engine/DA;->OooO0o()Landroid/graphics/Matrix;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    invoke-virtual {p2, p3}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 46
    .line 47
    .line 48
    add-int/lit8 p1, p1, -0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOoo:Lcom/ninja/engine/o0OO00oo;

    .line 52
    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOO0:Landroid/graphics/Matrix;

    .line 56
    .line 57
    iget-object p1, p1, Lcom/ninja/engine/o0OO00oo;->OooOo0O:Lcom/ninja/engine/DA;

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/ninja/engine/DA;->OooO0o()Landroid/graphics/Matrix;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p2, p1}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 64
    .line 65
    .line 66
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOO0:Landroid/graphics/Matrix;

    .line 67
    .line 68
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0O:Lcom/ninja/engine/DA;

    .line 69
    .line 70
    invoke-virtual {p2}, Lcom/ninja/engine/DA;->OooO0o()Landroid/graphics/Matrix;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {p1, p2}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public OooO0o(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0o:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0o:Z

    .line 7
    .line 8
    if-eqz v0, :cond_9

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/ninja/engine/O00O00;->OooOo0O()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto/16 :goto_2

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->OooOOoo()V

    .line 21
    .line 22
    .line 23
    const-string v0, "Layer#parentMatrix"

    .line 24
    .line 25
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/graphics/Matrix;->reset()V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 34
    .line 35
    invoke-virtual {v1, p2}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooOo00:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    add-int/lit8 v1, v1, -0x1

    .line 45
    .line 46
    :goto_0
    if-ltz v1, :cond_1

    .line 47
    .line 48
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 49
    .line 50
    iget-object v3, p0, Lcom/ninja/engine/o0OO00oo;->OooOo00:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Lcom/ninja/engine/o0OO00oo;

    .line 57
    .line 58
    iget-object v3, v3, Lcom/ninja/engine/o0OO00oo;->OooOo0O:Lcom/ninja/engine/DA;

    .line 59
    .line 60
    invoke-virtual {v3}, Lcom/ninja/engine/DA;->OooO0o()Landroid/graphics/Matrix;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v2, v3}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 65
    .line 66
    .line 67
    add-int/lit8 v1, v1, -0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0O:Lcom/ninja/engine/DA;

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/ninja/engine/DA;->OooO0oo()Lcom/ninja/engine/o0OO00OO;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-nez v0, :cond_2

    .line 80
    .line 81
    const/16 v0, 0x64

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0O:Lcom/ninja/engine/DA;

    .line 85
    .line 86
    invoke-virtual {v0}, Lcom/ninja/engine/DA;->OooO0oo()Lcom/ninja/engine/o0OO00OO;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Ljava/lang/Integer;

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    :goto_1
    int-to-float p3, p3

    .line 101
    const/high16 v1, 0x437f0000    # 255.0f

    .line 102
    .line 103
    div-float/2addr p3, v1

    .line 104
    int-to-float v0, v0

    .line 105
    mul-float p3, p3, v0

    .line 106
    .line 107
    const/high16 v0, 0x42c80000    # 100.0f

    .line 108
    .line 109
    div-float/2addr p3, v0

    .line 110
    mul-float p3, p3, v1

    .line 111
    .line 112
    float-to-int p3, p3

    .line 113
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->OooOoO0()Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    const-string v1, "Layer#drawLayer"

    .line 118
    .line 119
    if-nez v0, :cond_3

    .line 120
    .line 121
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->OooOo()Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_3

    .line 126
    .line 127
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 128
    .line 129
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0O:Lcom/ninja/engine/DA;

    .line 130
    .line 131
    invoke-virtual {v0}, Lcom/ninja/engine/DA;->OooO0o()Landroid/graphics/Matrix;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {p2, v0}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 136
    .line 137
    .line 138
    invoke-static {v1}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 142
    .line 143
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/o0OO00oo;->OooOo0(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V

    .line 144
    .line 145
    .line 146
    invoke-static {v1}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0o:Ljava/lang/String;

    .line 150
    .line 151
    invoke-static {p1}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO00oo;->OooOoo(F)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_3
    const-string v0, "Layer#computeBounds"

    .line 160
    .line 161
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 165
    .line 166
    iget-object v3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 167
    .line 168
    const/4 v4, 0x0

    .line 169
    invoke-virtual {p0, v2, v3, v4}, Lcom/ninja/engine/o0OO00oo;->OooO0OO(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 170
    .line 171
    .line 172
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 173
    .line 174
    invoke-virtual {p0, v2, p2}, Lcom/ninja/engine/o0OO00oo;->OooOoOO(Landroid/graphics/RectF;Landroid/graphics/Matrix;)V

    .line 175
    .line 176
    .line 177
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 178
    .line 179
    iget-object v3, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0O:Lcom/ninja/engine/DA;

    .line 180
    .line 181
    invoke-virtual {v3}, Lcom/ninja/engine/DA;->OooO0o()Landroid/graphics/Matrix;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-virtual {v2, v3}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 186
    .line 187
    .line 188
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 189
    .line 190
    iget-object v3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 191
    .line 192
    invoke-virtual {p0, v2, v3}, Lcom/ninja/engine/o0OO00oo;->OooOoO(Landroid/graphics/RectF;Landroid/graphics/Matrix;)V

    .line 193
    .line 194
    .line 195
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 196
    .line 197
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getWidth()I

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    int-to-float v3, v3

    .line 202
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getHeight()I

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    int-to-float v4, v4

    .line 207
    const/4 v5, 0x0

    .line 208
    invoke-virtual {v2, v5, v5, v3, v4}, Landroid/graphics/RectF;->intersect(FFFF)Z

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    if-nez v2, :cond_4

    .line 213
    .line 214
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 215
    .line 216
    invoke-virtual {v2, v5, v5, v5, v5}, Landroid/graphics/RectF;->set(FFFF)V

    .line 217
    .line 218
    .line 219
    :cond_4
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 220
    .line 221
    .line 222
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 223
    .line 224
    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    const/high16 v2, 0x3f800000    # 1.0f

    .line 229
    .line 230
    cmpl-float v0, v0, v2

    .line 231
    .line 232
    if-ltz v0, :cond_7

    .line 233
    .line 234
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 235
    .line 236
    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    .line 237
    .line 238
    .line 239
    move-result v0

    .line 240
    cmpl-float v0, v0, v2

    .line 241
    .line 242
    if-ltz v0, :cond_7

    .line 243
    .line 244
    const-string v0, "Layer#saveLayer"

    .line 245
    .line 246
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 250
    .line 251
    const/16 v3, 0xff

    .line 252
    .line 253
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 254
    .line 255
    .line 256
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 257
    .line 258
    iget-object v3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 259
    .line 260
    invoke-static {p1, v2, v3}, Lcom/ninja/engine/jF;->OooOOO(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 261
    .line 262
    .line 263
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 264
    .line 265
    .line 266
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO00oo;->OooOo00(Landroid/graphics/Canvas;)V

    .line 267
    .line 268
    .line 269
    invoke-static {v1}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 273
    .line 274
    invoke-virtual {p0, p1, v2, p3}, Lcom/ninja/engine/o0OO00oo;->OooOo0(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V

    .line 275
    .line 276
    .line 277
    invoke-static {v1}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 278
    .line 279
    .line 280
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->OooOo()Z

    .line 281
    .line 282
    .line 283
    move-result v1

    .line 284
    if-eqz v1, :cond_5

    .line 285
    .line 286
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooO0O0:Landroid/graphics/Matrix;

    .line 287
    .line 288
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/o0OO00oo;->OooOOOo(Landroid/graphics/Canvas;Landroid/graphics/Matrix;)V

    .line 289
    .line 290
    .line 291
    :cond_5
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->OooOoO0()Z

    .line 292
    .line 293
    .line 294
    move-result v1

    .line 295
    const-string v2, "Layer#restoreLayer"

    .line 296
    .line 297
    if-eqz v1, :cond_6

    .line 298
    .line 299
    const-string v1, "Layer#drawMatte"

    .line 300
    .line 301
    invoke-static {v1}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    iget-object v3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 308
    .line 309
    iget-object v4, p0, Lcom/ninja/engine/o0OO00oo;->OooO0o:Landroid/graphics/Paint;

    .line 310
    .line 311
    const/16 v5, 0x13

    .line 312
    .line 313
    invoke-static {p1, v3, v4, v5}, Lcom/ninja/engine/jF;->OooOOOO(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;I)V

    .line 314
    .line 315
    .line 316
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 317
    .line 318
    .line 319
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO00oo;->OooOo00(Landroid/graphics/Canvas;)V

    .line 320
    .line 321
    .line 322
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo:Lcom/ninja/engine/o0OO00oo;

    .line 323
    .line 324
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/o0OO00oo;->OooO0o(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V

    .line 325
    .line 326
    .line 327
    invoke-static {v2}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 331
    .line 332
    .line 333
    invoke-static {v2}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 334
    .line 335
    .line 336
    invoke-static {v1}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 337
    .line 338
    .line 339
    :cond_6
    invoke-static {v2}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 343
    .line 344
    .line 345
    invoke-static {v2}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 346
    .line 347
    .line 348
    :cond_7
    iget-boolean p2, p0, Lcom/ninja/engine/o0OO00oo;->OooOo:Z

    .line 349
    .line 350
    if-eqz p2, :cond_8

    .line 351
    .line 352
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooOoO0:Landroid/graphics/Paint;

    .line 353
    .line 354
    if-eqz p2, :cond_8

    .line 355
    .line 356
    sget-object p3, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 357
    .line 358
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 359
    .line 360
    .line 361
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooOoO0:Landroid/graphics/Paint;

    .line 362
    .line 363
    const p3, -0x3d7fd

    .line 364
    .line 365
    .line 366
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 367
    .line 368
    .line 369
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooOoO0:Landroid/graphics/Paint;

    .line 370
    .line 371
    const/high16 p3, 0x40800000    # 4.0f

    .line 372
    .line 373
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 374
    .line 375
    .line 376
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 377
    .line 378
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooOoO0:Landroid/graphics/Paint;

    .line 379
    .line 380
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 381
    .line 382
    .line 383
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooOoO0:Landroid/graphics/Paint;

    .line 384
    .line 385
    sget-object p3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 386
    .line 387
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 388
    .line 389
    .line 390
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooOoO0:Landroid/graphics/Paint;

    .line 391
    .line 392
    const p3, 0x50ebebeb

    .line 393
    .line 394
    .line 395
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 396
    .line 397
    .line 398
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 399
    .line 400
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooOoO0:Landroid/graphics/Paint;

    .line 401
    .line 402
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 403
    .line 404
    .line 405
    :cond_8
    iget-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0o:Ljava/lang/String;

    .line 406
    .line 407
    invoke-static {p1}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 408
    .line 409
    .line 410
    move-result p1

    .line 411
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO00oo;->OooOoo(F)V

    .line 412
    .line 413
    .line 414
    return-void

    .line 415
    :cond_9
    :goto_2
    iget-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0o:Ljava/lang/String;

    .line 416
    .line 417
    invoke-static {p1}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 418
    .line 419
    .line 420
    return-void
.end method

.method public OooO0o0(Ljava/lang/Object;Lcom/ninja/engine/F;)V
    .locals 1
    .param p2    # Lcom/ninja/engine/F;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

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
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0O:Lcom/ninja/engine/DA;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/DA;->OooO0OO(Ljava/lang/Object;Lcom/ninja/engine/F;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oo(Lcom/ninja/engine/oooooo0;ILjava/util/List;Lcom/ninja/engine/oooooo0;)V
    .locals 3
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
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo:Lcom/ninja/engine/o0OO00oo;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO00oo;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p4, v0}, Lcom/ninja/engine/oooooo0;->OooO00o(Ljava/lang/String;)Lcom/ninja/engine/oooooo0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo:Lcom/ninja/engine/o0OO00oo;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/ninja/engine/o0OO00oo;->getName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p1, v1, p2}, Lcom/ninja/engine/oooooo0;->OooO0OO(Ljava/lang/String;I)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo:Lcom/ninja/engine/o0OO00oo;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oooooo0;->OooOO0(Lcom/ninja/engine/oooooo0O;)Lcom/ninja/engine/oooooo0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {p3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->getName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1, v1, p2}, Lcom/ninja/engine/oooooo0;->OooO(Ljava/lang/String;I)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo:Lcom/ninja/engine/o0OO00oo;

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/ninja/engine/o0OO00oo;->getName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {p1, v1, p2}, Lcom/ninja/engine/oooooo0;->OooO0o0(Ljava/lang/String;I)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    add-int/2addr v1, p2

    .line 55
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo:Lcom/ninja/engine/o0OO00oo;

    .line 56
    .line 57
    invoke-virtual {v2, p1, v1, p3, v0}, Lcom/ninja/engine/o0OO00oo;->OooOooo(Lcom/ninja/engine/oooooo0;ILjava/util/List;Lcom/ninja/engine/oooooo0;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->getName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p1, v0, p2}, Lcom/ninja/engine/oooooo0;->OooO0oo(Ljava/lang/String;I)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_2

    .line 69
    .line 70
    return-void

    .line 71
    :cond_2
    const-string v0, "__container"

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->getName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_3

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->getName()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p4, v0}, Lcom/ninja/engine/oooooo0;->OooO00o(Ljava/lang/String;)Lcom/ninja/engine/oooooo0;

    .line 88
    .line 89
    .line 90
    move-result-object p4

    .line 91
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->getName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {p1, v0, p2}, Lcom/ninja/engine/oooooo0;->OooO0OO(Ljava/lang/String;I)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    invoke-virtual {p4, p0}, Lcom/ninja/engine/oooooo0;->OooOO0(Lcom/ninja/engine/oooooo0O;)Lcom/ninja/engine/oooooo0;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    :cond_3
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->getName()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {p1, v0, p2}, Lcom/ninja/engine/oooooo0;->OooO(Ljava/lang/String;I)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_4

    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->getName()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {p1, v0, p2}, Lcom/ninja/engine/oooooo0;->OooO0o0(Ljava/lang/String;I)I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    add-int/2addr p2, v0

    .line 127
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o0OO00oo;->OooOooo(Lcom/ninja/engine/oooooo0;ILjava/util/List;Lcom/ninja/engine/oooooo0;)V

    .line 128
    .line 129
    .line 130
    :cond_4
    return-void
.end method

.method public OooOO0(Lcom/ninja/engine/o0OO00OO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0OO00OO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OO00OO<",
            "**>;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final OooOO0O(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lcom/ninja/engine/V0;Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Matrix;",
            "Lcom/ninja/engine/V0;",
            "Lcom/ninja/engine/o0OO00OO<",
            "Lcom/ninja/engine/Lq;",
            "Landroid/graphics/Path;",
            ">;",
            "Lcom/ninja/engine/o0OO00OO<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p4}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    check-cast p3, Landroid/graphics/Path;

    .line 6
    .line 7
    iget-object p4, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 8
    .line 9
    invoke-virtual {p4, p3}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 10
    .line 11
    .line 12
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 13
    .line 14
    invoke-virtual {p3, p2}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 15
    .line 16
    .line 17
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 18
    .line 19
    invoke-virtual {p5}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    check-cast p3, Ljava/lang/Integer;

    .line 24
    .line 25
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    int-to-float p3, p3

    .line 30
    const p4, 0x40233333    # 2.55f

    .line 31
    .line 32
    .line 33
    mul-float p3, p3, p4

    .line 34
    .line 35
    float-to-int p3, p3

    .line 36
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 37
    .line 38
    .line 39
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 40
    .line 41
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 42
    .line 43
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final OooOO0o(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lcom/ninja/engine/V0;Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Matrix;",
            "Lcom/ninja/engine/V0;",
            "Lcom/ninja/engine/o0OO00OO<",
            "Lcom/ninja/engine/Lq;",
            "Landroid/graphics/Path;",
            ">;",
            "Lcom/ninja/engine/o0OO00OO<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0Oo:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-static {p1, p3, v0}, Lcom/ninja/engine/jF;->OooOOO(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p4}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    check-cast p3, Landroid/graphics/Path;

    .line 13
    .line 14
    iget-object p4, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 15
    .line 16
    invoke-virtual {p4, p3}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 17
    .line 18
    .line 19
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 20
    .line 21
    invoke-virtual {p3, p2}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 25
    .line 26
    invoke-virtual {p5}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    check-cast p3, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    int-to-float p3, p3

    .line 37
    const p4, 0x40233333    # 2.55f

    .line 38
    .line 39
    .line 40
    mul-float p3, p3, p4

    .line 41
    .line 42
    float-to-int p3, p3

    .line 43
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 44
    .line 45
    .line 46
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 47
    .line 48
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 49
    .line 50
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final OooOOO(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lcom/ninja/engine/V0;Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Matrix;",
            "Lcom/ninja/engine/V0;",
            "Lcom/ninja/engine/o0OO00OO<",
            "Lcom/ninja/engine/Lq;",
            "Landroid/graphics/Path;",
            ">;",
            "Lcom/ninja/engine/o0OO00OO<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0Oo:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-static {p1, p3, v0}, Lcom/ninja/engine/jF;->OooOOO(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 6
    .line 7
    .line 8
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 11
    .line 12
    invoke-virtual {p1, p3, v0}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 13
    .line 14
    .line 15
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0o0:Landroid/graphics/Paint;

    .line 16
    .line 17
    invoke-virtual {p5}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p5

    .line 21
    check-cast p5, Ljava/lang/Integer;

    .line 22
    .line 23
    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p5

    .line 27
    int-to-float p5, p5

    .line 28
    const v0, 0x40233333    # 2.55f

    .line 29
    .line 30
    .line 31
    mul-float p5, p5, v0

    .line 32
    .line 33
    float-to-int p5, p5

    .line 34
    invoke-virtual {p3, p5}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p4}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    check-cast p3, Landroid/graphics/Path;

    .line 42
    .line 43
    iget-object p4, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 44
    .line 45
    invoke-virtual {p4, p3}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 46
    .line 47
    .line 48
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 49
    .line 50
    invoke-virtual {p3, p2}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 54
    .line 55
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0o0:Landroid/graphics/Paint;

    .line 56
    .line 57
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final OooOOO0(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lcom/ninja/engine/V0;Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Matrix;",
            "Lcom/ninja/engine/V0;",
            "Lcom/ninja/engine/o0OO00OO<",
            "Lcom/ninja/engine/Lq;",
            "Landroid/graphics/Path;",
            ">;",
            "Lcom/ninja/engine/o0OO00OO<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-static {p1, p3, v0}, Lcom/ninja/engine/jF;->OooOOO(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 6
    .line 7
    .line 8
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 11
    .line 12
    invoke-virtual {p1, p3, v0}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p4}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    check-cast p3, Landroid/graphics/Path;

    .line 20
    .line 21
    iget-object p4, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 22
    .line 23
    invoke-virtual {p4, p3}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 24
    .line 25
    .line 26
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 27
    .line 28
    invoke-virtual {p3, p2}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 32
    .line 33
    invoke-virtual {p5}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    check-cast p3, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    int-to-float p3, p3

    .line 44
    const p4, 0x40233333    # 2.55f

    .line 45
    .line 46
    .line 47
    mul-float p3, p3, p4

    .line 48
    .line 49
    float-to-int p3, p3

    .line 50
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 54
    .line 55
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0o0:Landroid/graphics/Paint;

    .line 56
    .line 57
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final OooOOOO(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lcom/ninja/engine/V0;Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Matrix;",
            "Lcom/ninja/engine/V0;",
            "Lcom/ninja/engine/o0OO00OO<",
            "Lcom/ninja/engine/Lq;",
            "Landroid/graphics/Path;",
            ">;",
            "Lcom/ninja/engine/o0OO00OO<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0o0:Landroid/graphics/Paint;

    .line 4
    .line 5
    invoke-static {p1, p3, v0}, Lcom/ninja/engine/jF;->OooOOO(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 6
    .line 7
    .line 8
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 11
    .line 12
    invoke-virtual {p1, p3, v0}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 13
    .line 14
    .line 15
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0o0:Landroid/graphics/Paint;

    .line 16
    .line 17
    invoke-virtual {p5}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p5

    .line 21
    check-cast p5, Ljava/lang/Integer;

    .line 22
    .line 23
    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p5

    .line 27
    int-to-float p5, p5

    .line 28
    const v0, 0x40233333    # 2.55f

    .line 29
    .line 30
    .line 31
    mul-float p5, p5, v0

    .line 32
    .line 33
    float-to-int p5, p5

    .line 34
    invoke-virtual {p3, p5}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p4}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    check-cast p3, Landroid/graphics/Path;

    .line 42
    .line 43
    iget-object p4, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 44
    .line 45
    invoke-virtual {p4, p3}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 46
    .line 47
    .line 48
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 49
    .line 50
    invoke-virtual {p3, p2}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 54
    .line 55
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0o0:Landroid/graphics/Paint;

    .line 56
    .line 57
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final OooOOOo(Landroid/graphics/Canvas;Landroid/graphics/Matrix;)V
    .locals 8

    .line 1
    const-string v0, "Layer#saveLayer"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0Oo:Landroid/graphics/Paint;

    .line 9
    .line 10
    const/16 v3, 0x13

    .line 11
    .line 12
    invoke-static {p1, v1, v2, v3}, Lcom/ninja/engine/jF;->OooOOOO(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;I)V

    .line 13
    .line 14
    .line 15
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v2, 0x1c

    .line 18
    .line 19
    if-ge v1, v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO00oo;->OooOo00(Landroid/graphics/Canvas;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/ninja/engine/Y0;->OooO0O0()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-ge v0, v1, :cond_a

    .line 39
    .line 40
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/ninja/engine/Y0;->OooO0O0()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    move-object v5, v1

    .line 51
    check-cast v5, Lcom/ninja/engine/V0;

    .line 52
    .line 53
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/ninja/engine/Y0;->OooO00o()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    move-object v6, v1

    .line 64
    check-cast v6, Lcom/ninja/engine/o0OO00OO;

    .line 65
    .line 66
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 67
    .line 68
    invoke-virtual {v1}, Lcom/ninja/engine/Y0;->OooO0OO()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    move-object v7, v1

    .line 77
    check-cast v7, Lcom/ninja/engine/o0OO00OO;

    .line 78
    .line 79
    sget-object v1, Lcom/ninja/engine/o0OO00oo$OooO0O0;->OooO0O0:[I

    .line 80
    .line 81
    invoke-virtual {v5}, Lcom/ninja/engine/V0;->OooO00o()Lcom/ninja/engine/V0$OooO00o;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    aget v1, v1, v2

    .line 90
    .line 91
    const/16 v2, 0xff

    .line 92
    .line 93
    const/4 v3, 0x1

    .line 94
    if-eq v1, v3, :cond_8

    .line 95
    .line 96
    const/4 v3, 0x2

    .line 97
    if-eq v1, v3, :cond_5

    .line 98
    .line 99
    const/4 v2, 0x3

    .line 100
    if-eq v1, v2, :cond_3

    .line 101
    .line 102
    const/4 v2, 0x4

    .line 103
    if-eq v1, v2, :cond_1

    .line 104
    .line 105
    goto/16 :goto_1

    .line 106
    .line 107
    :cond_1
    invoke-virtual {v5}, Lcom/ninja/engine/V0;->OooO0Oo()Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    move-object v2, p0

    .line 112
    move-object v3, p1

    .line 113
    move-object v4, p2

    .line 114
    if-eqz v1, :cond_2

    .line 115
    .line 116
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/o0OO00oo;->OooOOO0(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lcom/ninja/engine/V0;Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_2
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/o0OO00oo;->OooOO0O(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lcom/ninja/engine/V0;Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_3
    invoke-virtual {v5}, Lcom/ninja/engine/V0;->OooO0Oo()Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    move-object v2, p0

    .line 129
    move-object v3, p1

    .line 130
    move-object v4, p2

    .line 131
    if-eqz v1, :cond_4

    .line 132
    .line 133
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/o0OO00oo;->OooOOO(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lcom/ninja/engine/V0;Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_4
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/o0OO00oo;->OooOO0o(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lcom/ninja/engine/V0;Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_5
    if-nez v0, :cond_6

    .line 142
    .line 143
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 144
    .line 145
    const/high16 v3, -0x1000000

    .line 146
    .line 147
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 148
    .line 149
    .line 150
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 151
    .line 152
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 153
    .line 154
    .line 155
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 156
    .line 157
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 158
    .line 159
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 160
    .line 161
    .line 162
    :cond_6
    invoke-virtual {v5}, Lcom/ninja/engine/V0;->OooO0Oo()Z

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    move-object v2, p0

    .line 167
    move-object v3, p1

    .line 168
    move-object v4, p2

    .line 169
    if-eqz v1, :cond_7

    .line 170
    .line 171
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/o0OO00oo;->OooOOOO(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lcom/ninja/engine/V0;Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V

    .line 172
    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_7
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/o0OO00oo;->OooOOo0(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lcom/ninja/engine/V0;Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V

    .line 176
    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_8
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->OooOOo()Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_9

    .line 184
    .line 185
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 186
    .line 187
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 188
    .line 189
    .line 190
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 191
    .line 192
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooO0OO:Landroid/graphics/Paint;

    .line 193
    .line 194
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 195
    .line 196
    .line 197
    :cond_9
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 198
    .line 199
    goto/16 :goto_0

    .line 200
    .line 201
    :cond_a
    const-string p2, "Layer#restoreLayer"

    .line 202
    .line 203
    invoke-static {p2}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 207
    .line 208
    .line 209
    invoke-static {p2}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 210
    .line 211
    .line 212
    return-void
.end method

.method public final OooOOo()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Y0;->OooO00o()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    return v1

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/ninja/engine/Y0;->OooO0O0()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ge v0, v2, :cond_2

    .line 27
    .line 28
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/ninja/engine/Y0;->OooO0O0()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Lcom/ninja/engine/V0;

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/ninja/engine/V0;->OooO00o()Lcom/ninja/engine/V0$OooO00o;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    sget-object v3, Lcom/ninja/engine/V0$OooO00o;->OooOo0O:Lcom/ninja/engine/V0$OooO00o;

    .line 45
    .line 46
    if-eq v2, v3, :cond_1

    .line 47
    .line 48
    return v1

    .line 49
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 v0, 0x1

    .line 53
    return v0
.end method

.method public final OooOOo0(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lcom/ninja/engine/V0;Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Matrix;",
            "Lcom/ninja/engine/V0;",
            "Lcom/ninja/engine/o0OO00OO<",
            "Lcom/ninja/engine/Lq;",
            "Landroid/graphics/Path;",
            ">;",
            "Lcom/ninja/engine/o0OO00OO<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p4}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    check-cast p3, Landroid/graphics/Path;

    .line 6
    .line 7
    iget-object p4, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 8
    .line 9
    invoke-virtual {p4, p3}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 10
    .line 11
    .line 12
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 13
    .line 14
    invoke-virtual {p3, p2}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 15
    .line 16
    .line 17
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 18
    .line 19
    iget-object p3, p0, Lcom/ninja/engine/o0OO00oo;->OooO0o0:Landroid/graphics/Paint;

    .line 20
    .line 21
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final OooOOoo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo00:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOoo:Lcom/ninja/engine/o0OO00oo;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo00:Ljava/util/List;

    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo00:Ljava/util/List;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOoo:Lcom/ninja/engine/o0OO00oo;

    .line 25
    .line 26
    :goto_0
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooOo00:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    iget-object v0, v0, Lcom/ninja/engine/o0OO00oo;->OooOOoo:Lcom/ninja/engine/o0OO00oo;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    return-void
.end method

.method public OooOo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/Y0;->OooO00o()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return v0
.end method

.method public abstract OooOo0(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V
.end method

.method public final OooOo00(Landroid/graphics/Canvas;)V
    .locals 10

    .line 1
    const-string v0, "Layer#clearLayer"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO00o(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oo:Landroid/graphics/RectF;

    .line 7
    .line 8
    iget v2, v1, Landroid/graphics/RectF;->left:F

    .line 9
    .line 10
    const/high16 v3, 0x3f800000    # 1.0f

    .line 11
    .line 12
    sub-float v5, v2, v3

    .line 13
    .line 14
    iget v2, v1, Landroid/graphics/RectF;->top:F

    .line 15
    .line 16
    sub-float v6, v2, v3

    .line 17
    .line 18
    iget v2, v1, Landroid/graphics/RectF;->right:F

    .line 19
    .line 20
    add-float v7, v2, v3

    .line 21
    .line 22
    iget v1, v1, Landroid/graphics/RectF;->bottom:F

    .line 23
    .line 24
    add-float v8, v1, v3

    .line 25
    .line 26
    iget-object v9, p0, Lcom/ninja/engine/o0OO00oo;->OooO0oO:Landroid/graphics/Paint;

    .line 27
    .line 28
    move-object v4, p1

    .line 29
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO0O0(Ljava/lang/String;)F

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public OooOo0o()Lcom/ninja/engine/O00O00;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooOoO(Landroid/graphics/RectF;Landroid/graphics/Matrix;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooO:Landroid/graphics/RectF;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, v1, v1, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->OooOo()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/Y0;->OooO0O0()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_0
    if-ge v3, v0, :cond_5

    .line 27
    .line 28
    iget-object v4, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 29
    .line 30
    invoke-virtual {v4}, Lcom/ninja/engine/Y0;->OooO0O0()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    check-cast v4, Lcom/ninja/engine/V0;

    .line 39
    .line 40
    iget-object v5, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 41
    .line 42
    invoke-virtual {v5}, Lcom/ninja/engine/Y0;->OooO00o()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    check-cast v5, Lcom/ninja/engine/o0OO00OO;

    .line 51
    .line 52
    invoke-virtual {v5}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    check-cast v5, Landroid/graphics/Path;

    .line 57
    .line 58
    iget-object v6, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 59
    .line 60
    invoke-virtual {v6, v5}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 61
    .line 62
    .line 63
    iget-object v5, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 64
    .line 65
    invoke-virtual {v5, p2}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 66
    .line 67
    .line 68
    sget-object v5, Lcom/ninja/engine/o0OO00oo$OooO0O0;->OooO0O0:[I

    .line 69
    .line 70
    invoke-virtual {v4}, Lcom/ninja/engine/V0;->OooO00o()Lcom/ninja/engine/V0$OooO00o;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    aget v5, v5, v6

    .line 79
    .line 80
    const/4 v6, 0x1

    .line 81
    if-eq v5, v6, :cond_4

    .line 82
    .line 83
    const/4 v6, 0x2

    .line 84
    if-eq v5, v6, :cond_4

    .line 85
    .line 86
    const/4 v6, 0x3

    .line 87
    if-eq v5, v6, :cond_1

    .line 88
    .line 89
    const/4 v6, 0x4

    .line 90
    if-eq v5, v6, :cond_1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_1
    invoke-virtual {v4}, Lcom/ninja/engine/V0;->OooO0Oo()Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_2

    .line 98
    .line 99
    return-void

    .line 100
    :cond_2
    :goto_1
    iget-object v4, p0, Lcom/ninja/engine/o0OO00oo;->OooO00o:Landroid/graphics/Path;

    .line 101
    .line 102
    iget-object v5, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0O:Landroid/graphics/RectF;

    .line 103
    .line 104
    invoke-virtual {v4, v5, v2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 105
    .line 106
    .line 107
    iget-object v4, p0, Lcom/ninja/engine/o0OO00oo;->OooO:Landroid/graphics/RectF;

    .line 108
    .line 109
    if-nez v3, :cond_3

    .line 110
    .line 111
    iget-object v5, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0O:Landroid/graphics/RectF;

    .line 112
    .line 113
    invoke-virtual {v4, v5}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_3
    iget v5, v4, Landroid/graphics/RectF;->left:F

    .line 118
    .line 119
    iget-object v6, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0O:Landroid/graphics/RectF;

    .line 120
    .line 121
    iget v6, v6, Landroid/graphics/RectF;->left:F

    .line 122
    .line 123
    invoke-static {v5, v6}, Ljava/lang/Math;->min(FF)F

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    iget-object v6, p0, Lcom/ninja/engine/o0OO00oo;->OooO:Landroid/graphics/RectF;

    .line 128
    .line 129
    iget v6, v6, Landroid/graphics/RectF;->top:F

    .line 130
    .line 131
    iget-object v7, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0O:Landroid/graphics/RectF;

    .line 132
    .line 133
    iget v7, v7, Landroid/graphics/RectF;->top:F

    .line 134
    .line 135
    invoke-static {v6, v7}, Ljava/lang/Math;->min(FF)F

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    iget-object v7, p0, Lcom/ninja/engine/o0OO00oo;->OooO:Landroid/graphics/RectF;

    .line 140
    .line 141
    iget v7, v7, Landroid/graphics/RectF;->right:F

    .line 142
    .line 143
    iget-object v8, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0O:Landroid/graphics/RectF;

    .line 144
    .line 145
    iget v8, v8, Landroid/graphics/RectF;->right:F

    .line 146
    .line 147
    invoke-static {v7, v8}, Ljava/lang/Math;->max(FF)F

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    iget-object v8, p0, Lcom/ninja/engine/o0OO00oo;->OooO:Landroid/graphics/RectF;

    .line 152
    .line 153
    iget v8, v8, Landroid/graphics/RectF;->bottom:F

    .line 154
    .line 155
    iget-object v9, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0O:Landroid/graphics/RectF;

    .line 156
    .line 157
    iget v9, v9, Landroid/graphics/RectF;->bottom:F

    .line 158
    .line 159
    invoke-static {v8, v9}, Ljava/lang/Math;->max(FF)F

    .line 160
    .line 161
    .line 162
    move-result v8

    .line 163
    invoke-virtual {v4, v5, v6, v7, v8}, Landroid/graphics/RectF;->set(FFFF)V

    .line 164
    .line 165
    .line 166
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_4
    return-void

    .line 171
    :cond_5
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooO:Landroid/graphics/RectF;

    .line 172
    .line 173
    invoke-virtual {p1, p2}, Landroid/graphics/RectF;->intersect(Landroid/graphics/RectF;)Z

    .line 174
    .line 175
    .line 176
    move-result p2

    .line 177
    if-nez p2, :cond_6

    .line 178
    .line 179
    invoke-virtual {p1, v1, v1, v1, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 180
    .line 181
    .line 182
    :cond_6
    return-void
.end method

.method public OooOoO0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo:Lcom/ninja/engine/o0OO00oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public final OooOoOO(Landroid/graphics/RectF;Landroid/graphics/Matrix;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->OooOoO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/O00O00;->OooO0o()Lcom/ninja/engine/O00O00$OooO0O0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Lcom/ninja/engine/O00O00$OooO0O0;->OooOo0:Lcom/ninja/engine/O00O00$OooO0O0;

    .line 15
    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0:Landroid/graphics/RectF;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {v0, v1, v1, v1, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo:Lcom/ninja/engine/o0OO00oo;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0:Landroid/graphics/RectF;

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    invoke-virtual {v0, v2, p2, v3}, Lcom/ninja/engine/o0OO00oo;->OooO0OO(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 31
    .line 32
    .line 33
    iget-object p2, p0, Lcom/ninja/engine/o0OO00oo;->OooOO0:Landroid/graphics/RectF;

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Landroid/graphics/RectF;->intersect(Landroid/graphics/RectF;)Z

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    if-nez p2, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1, v1, v1, v1, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void
.end method

.method public final OooOoo(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->OooOo()Lcom/ninja/engine/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/e;->OooOOO()Lcom/ninja/engine/Rf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/ninja/engine/O00O00;->OooO0oO()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1, p1}, Lcom/ninja/engine/Rf;->OooO0o0(Ljava/lang/String;F)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final OooOoo0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOO:Lcom/ninja/engine/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/k;->invalidateSelf()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOooO(Lcom/ninja/engine/o0OO00OO;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OO00OO<",
            "**>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOooo(Lcom/ninja/engine/oooooo0;ILjava/util/List;Lcom/ninja/engine/oooooo0;)V
    .locals 0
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
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0O:Lcom/ninja/engine/DA;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/DA;->OooOO0(F)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 13
    .line 14
    invoke-virtual {v2}, Lcom/ninja/engine/Y0;->OooO00o()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-ge v0, v2, :cond_0

    .line 23
    .line 24
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOo:Lcom/ninja/engine/Y0;

    .line 25
    .line 26
    invoke-virtual {v2}, Lcom/ninja/engine/Y0;->OooO00o()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Lcom/ninja/engine/o0OO00OO;

    .line 35
    .line 36
    invoke-virtual {v2, p1}, Lcom/ninja/engine/o0OO00OO;->OooOOO0(F)V

    .line 37
    .line 38
    .line 39
    add-int/lit8 v0, v0, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/ninja/engine/O00O00;->OooOo00()F

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/4 v2, 0x0

    .line 49
    cmpl-float v0, v0, v2

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/ninja/engine/O00O00;->OooOo00()F

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    div-float/2addr p1, v0

    .line 60
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo0:Lcom/ninja/engine/oo0000OO;

    .line 61
    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 65
    .line 66
    invoke-virtual {v2}, Lcom/ninja/engine/O00O00;->OooOo00()F

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    div-float v2, p1, v2

    .line 71
    .line 72
    invoke-virtual {v0, v2}, Lcom/ninja/engine/o0OO00OO;->OooOOO0(F)V

    .line 73
    .line 74
    .line 75
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo:Lcom/ninja/engine/o0OO00oo;

    .line 76
    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    iget-object v0, v0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 80
    .line 81
    invoke-virtual {v0}, Lcom/ninja/engine/O00O00;->OooOo00()F

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo:Lcom/ninja/engine/o0OO00oo;

    .line 86
    .line 87
    mul-float v0, v0, p1

    .line 88
    .line 89
    invoke-virtual {v2, v0}, Lcom/ninja/engine/o0OO00oo;->Oooo0(F)V

    .line 90
    .line 91
    .line 92
    :cond_3
    :goto_1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0:Ljava/util/List;

    .line 93
    .line 94
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-ge v1, v0, :cond_4

    .line 99
    .line 100
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0:Ljava/util/List;

    .line 101
    .line 102
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Lcom/ninja/engine/o0OO00OO;

    .line 107
    .line 108
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OO00OO;->OooOOO0(F)V

    .line 109
    .line 110
    .line 111
    add-int/lit8 v1, v1, 0x1

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_4
    return-void
.end method

.method public Oooo000(Lcom/ninja/engine/o0OO00oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0OO00oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo:Lcom/ninja/engine/o0OO00oo;

    .line 2
    .line 3
    return-void
.end method

.method public Oooo00O(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOoO0:Landroid/graphics/Paint;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/O000o0oO;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/ninja/engine/O000o0oO;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOoO0:Landroid/graphics/Paint;

    .line 13
    .line 14
    :cond_0
    iput-boolean p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOo:Z

    .line 15
    .line 16
    return-void
.end method

.method public Oooo00o(Lcom/ninja/engine/o0OO00oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0OO00oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOOoo:Lcom/ninja/engine/o0OO00oo;

    .line 2
    .line 3
    return-void
.end method

.method public final Oooo0O0(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0o:Z

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/ninja/engine/o0OO00oo;->OooOo0o:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00oo;->OooOoo0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final Oooo0OO()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O00O00;->OooO0OO()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    new-instance v0, Lcom/ninja/engine/oo0000OO;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/ninja/engine/O00O00;->OooO0OO()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-direct {v0, v2}, Lcom/ninja/engine/oo0000OO;-><init>(Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo0:Lcom/ninja/engine/oo0000OO;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO00OO;->OooOO0o()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo0:Lcom/ninja/engine/oo0000OO;

    .line 31
    .line 32
    new-instance v2, Lcom/ninja/engine/o0OO00oo$OooO00o;

    .line 33
    .line 34
    invoke-direct {v2, p0}, Lcom/ninja/engine/o0OO00oo$OooO00o;-><init>(Lcom/ninja/engine/o0OO00oo;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v2}, Lcom/ninja/engine/o0OO00OO;->OooO00o(Lcom/ninja/engine/o0OO00OO$OooO0O0;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo0:Lcom/ninja/engine/oo0000OO;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO00OO;->OooO0oo()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Ljava/lang/Float;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    const/high16 v2, 0x3f800000    # 1.0f

    .line 53
    .line 54
    cmpl-float v0, v0, v2

    .line 55
    .line 56
    if-nez v0, :cond_0

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    const/4 v1, 0x0

    .line 60
    :goto_0
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o0OO00oo;->Oooo0O0(Z)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOo0:Lcom/ninja/engine/oo0000OO;

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0OO00oo;->OooOO0(Lcom/ninja/engine/o0OO00OO;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o0OO00oo;->Oooo0O0(Z)V

    .line 70
    .line 71
    .line 72
    :goto_1
    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOOO:Lcom/ninja/engine/O00O00;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O00O00;->OooO0oO()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
