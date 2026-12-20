.class public final Lcom/ninja/engine/o0OOOo0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0OOOo0o$OooO00o;,
        Lcom/ninja/engine/o0OOOo0o$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOoOO:Ljava/lang/String; = "PreFillRunner"
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field

.field public static final OooOoo:J = 0x20L

.field public static final OooOoo0:Lcom/ninja/engine/o0OOOo0o$OooO00o;

.field public static final OooOooO:J = 0x28L

.field public static final OooOooo:I = 0x4

.field public static final Oooo000:J


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/o0OOOo0;

.field public final OooOo:Landroid/os/Handler;

.field public final OooOo0:Lcom/ninja/engine/Gg;

.field public final OooOo00:Lcom/ninja/engine/T5;

.field public final OooOo0O:Lcom/ninja/engine/o0OOOo0o$OooO00o;

.field public final OooOo0o:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/ninja/engine/Hg;",
            ">;"
        }
    .end annotation
.end field

.field public OooOoO:Z

.field public OooOoO0:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/o0OOOo0o$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o0OOOo0o$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/o0OOOo0o;->OooOoo0:Lcom/ninja/engine/o0OOOo0o$OooO00o;

    .line 7
    .line 8
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    const-wide/16 v1, 0x1

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    sput-wide v0, Lcom/ninja/engine/o0OOOo0o;->Oooo000:J

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/T5;Lcom/ninja/engine/Gg;)V
    .locals 6

    .line 1
    sget-object v4, Lcom/ninja/engine/o0OOOo0o;->OooOoo0:Lcom/ninja/engine/o0OOOo0o$OooO00o;

    new-instance v5, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {v5, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/o0OOOo0o;-><init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/T5;Lcom/ninja/engine/Gg;Lcom/ninja/engine/o0OOOo0o$OooO00o;Landroid/os/Handler;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/T5;Lcom/ninja/engine/Gg;Lcom/ninja/engine/o0OOOo0o$OooO00o;Landroid/os/Handler;)V
    .locals 2
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo0o:Ljava/util/Set;

    const-wide/16 v0, 0x28

    iput-wide v0, p0, Lcom/ninja/engine/o0OOOo0o;->OooOoO0:J

    iput-object p1, p0, Lcom/ninja/engine/o0OOOo0o;->OooOOoo:Lcom/ninja/engine/o0OOOo0;

    iput-object p2, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo00:Lcom/ninja/engine/T5;

    iput-object p3, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo0:Lcom/ninja/engine/Gg;

    iput-object p4, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo0O:Lcom/ninja/engine/o0OOOo0o$OooO00o;

    iput-object p5, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public OooO00o()Z
    .locals 10
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo0O:Lcom/ninja/engine/o0OOOo0o$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOOo0o$OooO00o;->OooO00o()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    :cond_0
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo0:Lcom/ninja/engine/Gg;

    .line 8
    .line 9
    invoke-virtual {v2}, Lcom/ninja/engine/Gg;->OooO0O0()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_3

    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0OOOo0o;->OooO0o0(J)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_3

    .line 20
    .line 21
    iget-object v2, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo0:Lcom/ninja/engine/Gg;

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/ninja/engine/Gg;->OooO0OO()Lcom/ninja/engine/Hg;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iget-object v3, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo0o:Ljava/util/Set;

    .line 28
    .line 29
    invoke-interface {v3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    iget-object v3, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo0o:Ljava/util/Set;

    .line 36
    .line 37
    invoke-interface {v3, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    iget-object v3, p0, Lcom/ninja/engine/o0OOOo0o;->OooOOoo:Lcom/ninja/engine/o0OOOo0;

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/ninja/engine/Hg;->OooO0Oo()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-virtual {v2}, Lcom/ninja/engine/Hg;->OooO0O0()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    invoke-virtual {v2}, Lcom/ninja/engine/Hg;->OooO00o()Landroid/graphics/Bitmap$Config;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-interface {v3, v4, v5, v6}, Lcom/ninja/engine/o0OOOo0;->OooO0oO(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-virtual {v2}, Lcom/ninja/engine/Hg;->OooO0Oo()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    invoke-virtual {v2}, Lcom/ninja/engine/Hg;->OooO0O0()I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    invoke-virtual {v2}, Lcom/ninja/engine/Hg;->OooO00o()Landroid/graphics/Bitmap$Config;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-static {v3, v4, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    :goto_1
    invoke-static {v3}, Lcom/ninja/engine/dF;->OooO(Landroid/graphics/Bitmap;)I

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    invoke-virtual {p0}, Lcom/ninja/engine/o0OOOo0o;->OooO0OO()J

    .line 80
    .line 81
    .line 82
    move-result-wide v5

    .line 83
    int-to-long v7, v4

    .line 84
    cmp-long v9, v5, v7

    .line 85
    .line 86
    if-ltz v9, :cond_2

    .line 87
    .line 88
    new-instance v5, Lcom/ninja/engine/o0OOOo0o$OooO0O0;

    .line 89
    .line 90
    invoke-direct {v5}, Lcom/ninja/engine/o0OOOo0o$OooO0O0;-><init>()V

    .line 91
    .line 92
    .line 93
    iget-object v6, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo00:Lcom/ninja/engine/T5;

    .line 94
    .line 95
    iget-object v7, p0, Lcom/ninja/engine/o0OOOo0o;->OooOOoo:Lcom/ninja/engine/o0OOOo0;

    .line 96
    .line 97
    invoke-static {v3, v7}, Lcom/ninja/engine/o0OOOoO0;->OooO0o0(Landroid/graphics/Bitmap;Lcom/ninja/engine/o0OOOo0;)Lcom/ninja/engine/o0OOOoO0;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-interface {v6, v5, v3}, Lcom/ninja/engine/T5;->OooO0o(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_2
    iget-object v5, p0, Lcom/ninja/engine/o0OOOo0o;->OooOOoo:Lcom/ninja/engine/o0OOOo0;

    .line 106
    .line 107
    invoke-interface {v5, v3}, Lcom/ninja/engine/o0OOOo0;->OooO0Oo(Landroid/graphics/Bitmap;)V

    .line 108
    .line 109
    .line 110
    :goto_2
    const-string v3, "PreFillRunner"

    .line 111
    .line 112
    const/4 v5, 0x3

    .line 113
    invoke-static {v3, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    if-eqz v3, :cond_0

    .line 118
    .line 119
    new-instance v3, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    const-string v5, "allocated ["

    .line 125
    .line 126
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2}, Lcom/ninja/engine/Hg;->OooO0Oo()I

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v5, "x"

    .line 137
    .line 138
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2}, Lcom/ninja/engine/Hg;->OooO0O0()I

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string v5, "] "

    .line 149
    .line 150
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2}, Lcom/ninja/engine/Hg;->OooO00o()Landroid/graphics/Bitmap$Config;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    const-string v2, " size: "

    .line 161
    .line 162
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_3
    iget-boolean v0, p0, Lcom/ninja/engine/o0OOOo0o;->OooOoO:Z

    .line 171
    .line 172
    if-nez v0, :cond_4

    .line 173
    .line 174
    iget-object v0, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo0:Lcom/ninja/engine/Gg;

    .line 175
    .line 176
    invoke-virtual {v0}, Lcom/ninja/engine/Gg;->OooO0O0()Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-nez v0, :cond_4

    .line 181
    .line 182
    const/4 v0, 0x1

    .line 183
    goto :goto_3

    .line 184
    :cond_4
    const/4 v0, 0x0

    .line 185
    :goto_3
    return v0
.end method

.method public OooO0O0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/o0OOOo0o;->OooOoO:Z

    .line 3
    .line 4
    return-void
.end method

.method public final OooO0OO()J
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo00:Lcom/ninja/engine/T5;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/T5;->OooO0o0()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object v2, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo00:Lcom/ninja/engine/T5;

    .line 8
    .line 9
    invoke-interface {v2}, Lcom/ninja/engine/T5;->OooO0Oo()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    sub-long/2addr v0, v2

    .line 14
    return-wide v0
.end method

.method public final OooO0Oo()J
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0OOOo0o;->OooOoO0:J

    .line 2
    .line 3
    const-wide/16 v2, 0x4

    .line 4
    .line 5
    mul-long v2, v2, v0

    .line 6
    .line 7
    sget-wide v4, Lcom/ninja/engine/o0OOOo0o;->Oooo000:J

    .line 8
    .line 9
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    iput-wide v2, p0, Lcom/ninja/engine/o0OOOo0o;->OooOoO0:J

    .line 14
    .line 15
    return-wide v0
.end method

.method public final OooO0o0(J)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo0O:Lcom/ninja/engine/o0OOOo0o$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOOo0o$OooO00o;->OooO00o()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sub-long/2addr v0, p1

    .line 8
    const-wide/16 p1, 0x20

    .line 9
    .line 10
    cmp-long v2, v0, p1

    .line 11
    .line 12
    if-ltz v2, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    return p1
.end method

.method public run()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OOOo0o;->OooO00o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o0OOOo0o;->OooOo:Landroid/os/Handler;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/o0OOOo0o;->OooO0Oo()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
