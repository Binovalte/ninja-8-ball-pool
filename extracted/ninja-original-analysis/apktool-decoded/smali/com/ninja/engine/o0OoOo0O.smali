.class public Lcom/ninja/engine/o0OoOo0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Bm;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0OoOo0O$OooO0O0;,
        Lcom/ninja/engine/o0OoOo0O$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Bm<",
        "Ljava/nio/ByteBuffer;",
        "Lcom/ninja/engine/oo0o00O0;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooO0o:Ljava/lang/String; = "BufferGifDecoder"

.field public static final OooO0oO:Lcom/ninja/engine/o0OoOo0O$OooO00o;

.field public static final OooO0oo:Lcom/ninja/engine/o0OoOo0O$OooO0O0;


# instance fields
.field public final OooO00o:Landroid/content/Context;

.field public final OooO0O0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/bumptech/glide/load/ImageHeaderParser;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/o0OoOo0O$OooO0O0;

.field public final OooO0Oo:Lcom/ninja/engine/o0OoOo0O$OooO00o;

.field public final OooO0o0:Lcom/ninja/engine/oo0o000o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0OoOo0O$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o0OoOo0O$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/o0OoOo0O;->OooO0oO:Lcom/ninja/engine/o0OoOo0O$OooO00o;

    .line 7
    .line 8
    new-instance v0, Lcom/ninja/engine/o0OoOo0O$OooO0O0;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/ninja/engine/o0OoOo0O$OooO0O0;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/ninja/engine/o0OoOo0O;->OooO0oo:Lcom/ninja/engine/o0OoOo0O$OooO0O0;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    move-result-object v0

    invoke-virtual {v0}, Lcom/bumptech/glide/OooO00o;->OooOOO()Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/ul;->OooO0oO()Ljava/util/List;

    move-result-object v0

    invoke-static {p1}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    move-result-object v1

    invoke-virtual {v1}, Lcom/bumptech/glide/OooO00o;->OooO0oo()Lcom/ninja/engine/o0OOOo0;

    move-result-object v1

    invoke-static {p1}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    move-result-object v2

    invoke-virtual {v2}, Lcom/bumptech/glide/OooO00o;->OooO0oO()Lcom/ninja/engine/o00oooOO;

    move-result-object v2

    invoke-direct {p0, p1, v0, v1, v2}, Lcom/ninja/engine/o0OoOo0O;-><init>(Landroid/content/Context;Ljava/util/List;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/List;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/bumptech/glide/load/ImageHeaderParser;",
            ">;",
            "Lcom/ninja/engine/o0OOOo0;",
            "Lcom/ninja/engine/o00oooOO;",
            ")V"
        }
    .end annotation

    .line 2
    sget-object v5, Lcom/ninja/engine/o0OoOo0O;->OooO0oo:Lcom/ninja/engine/o0OoOo0O$OooO0O0;

    sget-object v6, Lcom/ninja/engine/o0OoOo0O;->OooO0oO:Lcom/ninja/engine/o0OoOo0O$OooO00o;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/o0OoOo0O;-><init>(Landroid/content/Context;Ljava/util/List;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;Lcom/ninja/engine/o0OoOo0O$OooO0O0;Lcom/ninja/engine/o0OoOo0O$OooO00o;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/List;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;Lcom/ninja/engine/o0OoOo0O$OooO0O0;Lcom/ninja/engine/o0OoOo0O$OooO00o;)V
    .locals 0
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/bumptech/glide/load/ImageHeaderParser;",
            ">;",
            "Lcom/ninja/engine/o0OOOo0;",
            "Lcom/ninja/engine/o00oooOO;",
            "Lcom/ninja/engine/o0OoOo0O$OooO0O0;",
            "Lcom/ninja/engine/o0OoOo0O$OooO00o;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/o0OoOo0O;->OooO00o:Landroid/content/Context;

    iput-object p2, p0, Lcom/ninja/engine/o0OoOo0O;->OooO0O0:Ljava/util/List;

    iput-object p6, p0, Lcom/ninja/engine/o0OoOo0O;->OooO0Oo:Lcom/ninja/engine/o0OoOo0O$OooO00o;

    new-instance p1, Lcom/ninja/engine/oo0o000o;

    invoke-direct {p1, p3, p4}, Lcom/ninja/engine/oo0o000o;-><init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;)V

    iput-object p1, p0, Lcom/ninja/engine/o0OoOo0O;->OooO0o0:Lcom/ninja/engine/oo0o000o;

    iput-object p5, p0, Lcom/ninja/engine/o0OoOo0O;->OooO0OO:Lcom/ninja/engine/o0OoOo0O$OooO0O0;

    return-void
.end method

.method public static OooO0o0(Lcom/ninja/engine/oo0o0O00;II)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0O00;->OooO00o()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    div-int/2addr v0, p2

    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0O00;->OooO0Oo()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    div-int/2addr v1, p1

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {v0}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    :goto_0
    const/4 v1, 0x1

    .line 24
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const-string v2, "BufferGifDecoder"

    .line 29
    .line 30
    const/4 v3, 0x2

    .line 31
    invoke-static {v2, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    if-le v0, v1, :cond_1

    .line 38
    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v2, "Downsampling GIF, sampleSize: "

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v2, ", target dimens: ["

    .line 53
    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string p1, "x"

    .line 61
    .line 62
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string p2, "], actual dimens: ["

    .line 69
    .line 70
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0O00;->OooO0Oo()I

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0O00;->OooO00o()I

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string p0, "]"

    .line 91
    .line 92
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    :cond_1
    return v0
.end method


# virtual methods
.method public bridge synthetic OooO00o(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o0OoOo0O;->OooO0Oo(Ljava/nio/ByteBuffer;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/oo0o00Oo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/Bc;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0OoOo0O;->OooO0o(Ljava/nio/ByteBuffer;Lcom/ninja/engine/Bc;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final OooO0OO(Ljava/nio/ByteBuffer;IILcom/ninja/engine/oo0o0O0o;Lcom/ninja/engine/Bc;)Lcom/ninja/engine/oo0o00Oo;
    .locals 16
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "Decoded GIF from stream in "

    .line 4
    .line 5
    const-string v3, "BufferGifDecoder"

    .line 6
    .line 7
    invoke-static {}, Lcom/ninja/engine/ooo00O0;->OooO0O0()J

    .line 8
    .line 9
    .line 10
    move-result-wide v4

    .line 11
    const/4 v6, 0x2

    .line 12
    :try_start_0
    invoke-virtual/range {p4 .. p4}, Lcom/ninja/engine/oo0o0O0o;->OooO0Oo()Lcom/ninja/engine/oo0o0O00;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0O00;->OooO0O0()I

    .line 17
    .line 18
    .line 19
    move-result v7

    .line 20
    const/4 v8, 0x0

    .line 21
    if-lez v7, :cond_5

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0O00;->OooO0OO()I

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    if-eqz v7, :cond_0

    .line 28
    .line 29
    goto/16 :goto_2

    .line 30
    .line 31
    :cond_0
    sget-object v7, Lcom/ninja/engine/oo0o0o;->OooO00o:Lcom/ninja/engine/uc;

    .line 32
    .line 33
    move-object/from16 v9, p5

    .line 34
    .line 35
    invoke-virtual {v9, v7}, Lcom/ninja/engine/Bc;->OooO0OO(Lcom/ninja/engine/uc;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    sget-object v9, Lcom/ninja/engine/oO0ooooo;->OooOo00:Lcom/ninja/engine/oO0ooooo;

    .line 40
    .line 41
    if-ne v7, v9, :cond_1

    .line 42
    .line 43
    sget-object v7, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 44
    .line 45
    :goto_0
    move/from16 v13, p2

    .line 46
    .line 47
    move/from16 v14, p3

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    goto/16 :goto_3

    .line 52
    .line 53
    :cond_1
    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :goto_1
    invoke-static {v0, v13, v14}, Lcom/ninja/engine/o0OoOo0O;->OooO0o0(Lcom/ninja/engine/oo0o0O00;II)I

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    iget-object v10, v1, Lcom/ninja/engine/o0OoOo0O;->OooO0Oo:Lcom/ninja/engine/o0OoOo0O$OooO00o;

    .line 61
    .line 62
    iget-object v11, v1, Lcom/ninja/engine/o0OoOo0O;->OooO0o0:Lcom/ninja/engine/oo0o000o;

    .line 63
    .line 64
    move-object/from16 v12, p1

    .line 65
    .line 66
    invoke-virtual {v10, v11, v0, v12, v9}, Lcom/ninja/engine/o0OoOo0O$OooO00o;->OooO00o(Lcom/ninja/engine/oo0o00$OooO00o;Lcom/ninja/engine/oo0o0O00;Ljava/nio/ByteBuffer;I)Lcom/ninja/engine/oo0o00;

    .line 67
    .line 68
    .line 69
    move-result-object v11

    .line 70
    invoke-interface {v11, v7}, Lcom/ninja/engine/oo0o00;->OooO(Landroid/graphics/Bitmap$Config;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v11}, Lcom/ninja/engine/oo0o00;->OooO0Oo()V

    .line 74
    .line 75
    .line 76
    invoke-interface {v11}, Lcom/ninja/engine/oo0o00;->OooO0OO()Landroid/graphics/Bitmap;

    .line 77
    .line 78
    .line 79
    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    if-nez v15, :cond_3

    .line 81
    .line 82
    invoke-static {v3, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_2

    .line 87
    .line 88
    new-instance v0, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-static {v4, v5}, Lcom/ninja/engine/ooo00O0;->OooO00o(J)D

    .line 97
    .line 98
    .line 99
    move-result-wide v2

    .line 100
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    :cond_2
    return-object v8

    .line 104
    :cond_3
    :try_start_1
    invoke-static {}, Lcom/ninja/engine/mE;->OooO0OO()Lcom/ninja/engine/mE;

    .line 105
    .line 106
    .line 107
    move-result-object v12

    .line 108
    new-instance v0, Lcom/ninja/engine/oo0o00O0;

    .line 109
    .line 110
    iget-object v10, v1, Lcom/ninja/engine/o0OoOo0O;->OooO00o:Landroid/content/Context;

    .line 111
    .line 112
    move-object v9, v0

    .line 113
    move/from16 v13, p2

    .line 114
    .line 115
    move/from16 v14, p3

    .line 116
    .line 117
    invoke-direct/range {v9 .. v15}, Lcom/ninja/engine/oo0o00O0;-><init>(Landroid/content/Context;Lcom/ninja/engine/oo0o00;Lcom/ninja/engine/EA;IILandroid/graphics/Bitmap;)V

    .line 118
    .line 119
    .line 120
    new-instance v7, Lcom/ninja/engine/oo0o00Oo;

    .line 121
    .line 122
    invoke-direct {v7, v0}, Lcom/ninja/engine/oo0o00Oo;-><init>(Lcom/ninja/engine/oo0o00O0;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 123
    .line 124
    .line 125
    invoke-static {v3, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_4

    .line 130
    .line 131
    new-instance v0, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-static {v4, v5}, Lcom/ninja/engine/ooo00O0;->OooO00o(J)D

    .line 140
    .line 141
    .line 142
    move-result-wide v2

    .line 143
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    :cond_4
    return-object v7

    .line 147
    :cond_5
    :goto_2
    invoke-static {v3, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_6

    .line 152
    .line 153
    new-instance v0, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-static {v4, v5}, Lcom/ninja/engine/ooo00O0;->OooO00o(J)D

    .line 162
    .line 163
    .line 164
    move-result-wide v2

    .line 165
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    :cond_6
    return-object v8

    .line 169
    :goto_3
    invoke-static {v3, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    if-eqz v3, :cond_7

    .line 174
    .line 175
    new-instance v3, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-static {v4, v5}, Lcom/ninja/engine/ooo00O0;->OooO00o(J)D

    .line 184
    .line 185
    .line 186
    move-result-wide v4

    .line 187
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    :cond_7
    throw v0
.end method

.method public OooO0Oo(Ljava/nio/ByteBuffer;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/oo0o00Oo;
    .locals 7
    .param p1    # Ljava/nio/ByteBuffer;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OoOo0O;->OooO0OO:Lcom/ninja/engine/o0OoOo0O$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OoOo0O$OooO0O0;->OooO00o(Ljava/nio/ByteBuffer;)Lcom/ninja/engine/oo0o0O0o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object v5, v0

    .line 12
    move-object v6, p4

    .line 13
    :try_start_0
    invoke-virtual/range {v1 .. v6}, Lcom/ninja/engine/o0OoOo0O;->OooO0OO(Ljava/nio/ByteBuffer;IILcom/ninja/engine/oo0o0O0o;Lcom/ninja/engine/Bc;)Lcom/ninja/engine/oo0o00Oo;

    .line 14
    .line 15
    .line 16
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    iget-object p2, p0, Lcom/ninja/engine/o0OoOo0O;->OooO0OO:Lcom/ninja/engine/o0OoOo0O$OooO0O0;

    .line 18
    .line 19
    invoke-virtual {p2, v0}, Lcom/ninja/engine/o0OoOo0O$OooO0O0;->OooO0O0(Lcom/ninja/engine/oo0o0O0o;)V

    .line 20
    .line 21
    .line 22
    return-object p1

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    iget-object p2, p0, Lcom/ninja/engine/o0OoOo0O;->OooO0OO:Lcom/ninja/engine/o0OoOo0O$OooO0O0;

    .line 25
    .line 26
    invoke-virtual {p2, v0}, Lcom/ninja/engine/o0OoOo0O$OooO0O0;->OooO0O0(Lcom/ninja/engine/oo0o0O0o;)V

    .line 27
    .line 28
    .line 29
    throw p1
.end method

.method public OooO0o(Ljava/nio/ByteBuffer;Lcom/ninja/engine/Bc;)Z
    .locals 1
    .param p1    # Ljava/nio/ByteBuffer;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0o;->OooO0O0:Lcom/ninja/engine/uc;

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Lcom/ninja/engine/Bc;->OooO0OO(Lcom/ninja/engine/uc;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    iget-object p2, p0, Lcom/ninja/engine/o0OoOo0O;->OooO0O0:Ljava/util/List;

    .line 16
    .line 17
    invoke-static {p2, p1}, Lcom/bumptech/glide/load/OooO00o;->OooO0oO(Ljava/util/List;Ljava/nio/ByteBuffer;)Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sget-object p2, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->GIF:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 22
    .line 23
    if-ne p1, p2, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    :goto_0
    return p1
.end method
