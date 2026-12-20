.class public final Lcom/ninja/engine/o0Oo0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0Oo0o0O;
.implements Lcom/ninja/engine/o0Oo0o00;
.implements Ljava/lang/Cloneable;
.implements Ljava/nio/channels/ByteChannel;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0Oo0Oo$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooOo0:[B

.field public static final OooOo0O:I = 0xfffd


# instance fields
.field public OooOOoo:Lcom/ninja/engine/Bp;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public OooOo00:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo0:[B

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 1
        0x30t
        0x31t
        0x32t
        0x33t
        0x34t
        0x35t
        0x36t
        0x37t
        0x38t
        0x39t
        0x61t
        0x62t
        0x63t
        0x64t
        0x65t
        0x66t
    .end array-data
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


# virtual methods
.method public bridge synthetic OooO([BII)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->o0000OoO([BII)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final OooO0OO()V
    .locals 2

    .line 1
    :try_start_0
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->skip(J)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception v0

    .line 8
    new-instance v1, Ljava/lang/AssertionError;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    throw v1
.end method

.method public OooO0Oo()Lcom/ninja/engine/o0Oo0Oo;
    .locals 6

    .line 1
    new-instance v0, Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o0Oo0Oo;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-wide v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 7
    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    cmp-long v5, v1, v3

    .line 11
    .line 12
    if-nez v5, :cond_0

    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/ninja/engine/Bp;->OooO0Oo()Lcom/ninja/engine/Bp;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iput-object v1, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 22
    .line 23
    iput-object v1, v1, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 24
    .line 25
    iput-object v1, v1, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 28
    .line 29
    :goto_0
    iget-object v1, v1, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 32
    .line 33
    if-eq v1, v2, :cond_1

    .line 34
    .line 35
    iget-object v2, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 36
    .line 37
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/ninja/engine/Bp;->OooO0Oo()Lcom/ninja/engine/Bp;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v2, v3}, Lcom/ninja/engine/Bp;->OooO0OO(Lcom/ninja/engine/Bp;)Lcom/ninja/engine/Bp;

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    iget-wide v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 48
    .line 49
    iput-wide v1, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 50
    .line 51
    return-object v0
.end method

.method public OooO0o()Lcom/ninja/engine/o0Oo0Oo;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final OooO0o0()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    return-wide v2

    .line 10
    :cond_0
    iget-object v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 11
    .line 12
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 13
    .line 14
    iget v3, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 15
    .line 16
    const/16 v4, 0x2000

    .line 17
    .line 18
    if-ge v3, v4, :cond_1

    .line 19
    .line 20
    iget-boolean v4, v2, Lcom/ninja/engine/Bp;->OooO0o0:Z

    .line 21
    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    iget v2, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 25
    .line 26
    sub-int/2addr v3, v2

    .line 27
    int-to-long v2, v3

    .line 28
    sub-long/2addr v0, v2

    .line 29
    :cond_1
    return-wide v0
.end method

.method public OooO0oO()Lcom/ninja/engine/Iz;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/Iz;->OooO0Oo:Lcom/ninja/engine/Iz;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooOO0(Lcom/ninja/engine/o0Oo0Oo;JJ)Lcom/ninja/engine/o0Oo0Oo;
    .locals 8

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 4
    .line 5
    move-wide v2, p2

    .line 6
    move-wide v4, p4

    .line 7
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/eF;->OooO0O0(JJJ)V

    .line 8
    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    cmp-long v2, p4, v0

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    iget-wide v2, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 18
    .line 19
    add-long/2addr v2, p4

    .line 20
    iput-wide v2, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 21
    .line 22
    iget-object v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 23
    .line 24
    :goto_0
    iget v3, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 25
    .line 26
    iget v4, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 27
    .line 28
    sub-int v5, v3, v4

    .line 29
    .line 30
    int-to-long v5, v5

    .line 31
    cmp-long v7, p2, v5

    .line 32
    .line 33
    if-ltz v7, :cond_1

    .line 34
    .line 35
    sub-int/2addr v3, v4

    .line 36
    int-to-long v3, v3

    .line 37
    sub-long/2addr p2, v3

    .line 38
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    :goto_1
    cmp-long v3, p4, v0

    .line 42
    .line 43
    if-lez v3, :cond_3

    .line 44
    .line 45
    invoke-virtual {v2}, Lcom/ninja/engine/Bp;->OooO0Oo()Lcom/ninja/engine/Bp;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    iget v4, v3, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 50
    .line 51
    int-to-long v4, v4

    .line 52
    add-long/2addr v4, p2

    .line 53
    long-to-int p2, v4

    .line 54
    iput p2, v3, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 55
    .line 56
    long-to-int p3, p4

    .line 57
    add-int/2addr p2, p3

    .line 58
    iget p3, v3, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 59
    .line 60
    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    iput p2, v3, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 65
    .line 66
    iget-object p2, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 67
    .line 68
    if-nez p2, :cond_2

    .line 69
    .line 70
    iput-object v3, v3, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 71
    .line 72
    iput-object v3, v3, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 73
    .line 74
    iput-object v3, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_2
    iget-object p2, p2, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 78
    .line 79
    invoke-virtual {p2, v3}, Lcom/ninja/engine/Bp;->OooO0OO(Lcom/ninja/engine/Bp;)Lcom/ninja/engine/Bp;

    .line 80
    .line 81
    .line 82
    :goto_2
    iget p2, v3, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 83
    .line 84
    iget p3, v3, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 85
    .line 86
    sub-int/2addr p2, p3

    .line 87
    int-to-long p2, p2

    .line 88
    sub-long/2addr p4, p2

    .line 89
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 90
    .line 91
    move-wide p2, v0

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    return-object p0

    .line 94
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 95
    .line 96
    const-string p2, "out == null"

    .line 97
    .line 98
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p1
.end method

.method public OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V
    .locals 7

    .line 1
    if-eqz p1, :cond_7

    .line 2
    .line 3
    if-eq p1, p0, :cond_6

    .line 4
    .line 5
    iget-wide v0, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    move-wide v4, p2

    .line 10
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/eF;->OooO0O0(JJJ)V

    .line 11
    .line 12
    .line 13
    :goto_0
    const-wide/16 v0, 0x0

    .line 14
    .line 15
    cmp-long v2, p2, v0

    .line 16
    .line 17
    if-lez v2, :cond_5

    .line 18
    .line 19
    iget-object v0, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 20
    .line 21
    iget v1, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 22
    .line 23
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 24
    .line 25
    sub-int/2addr v1, v2

    .line 26
    int-to-long v1, v1

    .line 27
    cmp-long v3, p2, v1

    .line 28
    .line 29
    if-gez v3, :cond_3

    .line 30
    .line 31
    iget-object v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 32
    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    iget-object v1, v1, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    const/4 v1, 0x0

    .line 39
    :goto_1
    if-eqz v1, :cond_2

    .line 40
    .line 41
    iget-boolean v2, v1, Lcom/ninja/engine/Bp;->OooO0o0:Z

    .line 42
    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    iget v2, v1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 46
    .line 47
    int-to-long v2, v2

    .line 48
    add-long/2addr v2, p2

    .line 49
    iget-boolean v4, v1, Lcom/ninja/engine/Bp;->OooO0Oo:Z

    .line 50
    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    const/4 v4, 0x0

    .line 54
    goto :goto_2

    .line 55
    :cond_1
    iget v4, v1, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 56
    .line 57
    :goto_2
    int-to-long v4, v4

    .line 58
    sub-long/2addr v2, v4

    .line 59
    const-wide/16 v4, 0x2000

    .line 60
    .line 61
    cmp-long v6, v2, v4

    .line 62
    .line 63
    if-gtz v6, :cond_2

    .line 64
    .line 65
    long-to-int v2, p2

    .line 66
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/Bp;->OooO0oO(Lcom/ninja/engine/Bp;I)V

    .line 67
    .line 68
    .line 69
    iget-wide v0, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 70
    .line 71
    sub-long/2addr v0, p2

    .line 72
    iput-wide v0, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 73
    .line 74
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 75
    .line 76
    add-long/2addr v0, p2

    .line 77
    iput-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 78
    .line 79
    return-void

    .line 80
    :cond_2
    long-to-int v1, p2

    .line 81
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Bp;->OooO0o0(I)Lcom/ninja/engine/Bp;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 86
    .line 87
    :cond_3
    iget-object v0, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 88
    .line 89
    iget v1, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 90
    .line 91
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 92
    .line 93
    sub-int/2addr v1, v2

    .line 94
    int-to-long v1, v1

    .line 95
    invoke-virtual {v0}, Lcom/ninja/engine/Bp;->OooO0O0()Lcom/ninja/engine/Bp;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    iput-object v3, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 100
    .line 101
    iget-object v3, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 102
    .line 103
    if-nez v3, :cond_4

    .line 104
    .line 105
    iput-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 106
    .line 107
    iput-object v0, v0, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 108
    .line 109
    iput-object v0, v0, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_4
    iget-object v3, v3, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 113
    .line 114
    invoke-virtual {v3, v0}, Lcom/ninja/engine/Bp;->OooO0OO(Lcom/ninja/engine/Bp;)Lcom/ninja/engine/Bp;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {v0}, Lcom/ninja/engine/Bp;->OooO00o()V

    .line 119
    .line 120
    .line 121
    :goto_3
    iget-wide v3, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 122
    .line 123
    sub-long/2addr v3, v1

    .line 124
    iput-wide v3, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 125
    .line 126
    iget-wide v3, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 127
    .line 128
    add-long/2addr v3, v1

    .line 129
    iput-wide v3, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 130
    .line 131
    sub-long/2addr p2, v1

    .line 132
    goto :goto_0

    .line 133
    :cond_5
    return-void

    .line 134
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 135
    .line 136
    const-string p2, "source == this"

    .line 137
    .line 138
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw p1

    .line 142
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 143
    .line 144
    const-string p2, "source == null"

    .line 145
    .line 146
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    throw p1
.end method

.method public OooOOOO(JLcom/ninja/engine/o0Ooo00O;II)Z
    .locals 6

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    cmp-long v3, p1, v0

    .line 5
    .line 6
    if-ltz v3, :cond_3

    .line 7
    .line 8
    if-ltz p4, :cond_3

    .line 9
    .line 10
    if-ltz p5, :cond_3

    .line 11
    .line 12
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 13
    .line 14
    sub-long/2addr v0, p1

    .line 15
    int-to-long v3, p5

    .line 16
    cmp-long v5, v0, v3

    .line 17
    .line 18
    if-ltz v5, :cond_3

    .line 19
    .line 20
    invoke-virtual {p3}, Lcom/ninja/engine/o0Ooo00O;->OoooO0()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    sub-int/2addr v0, p4

    .line 25
    if-ge v0, p5, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    if-ge v0, p5, :cond_2

    .line 30
    .line 31
    int-to-long v3, v0

    .line 32
    add-long/2addr v3, p1

    .line 33
    invoke-virtual {p0, v3, v4}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0OO(J)B

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    add-int v3, p4, v0

    .line 38
    .line 39
    invoke-virtual {p3, v3}, Lcom/ninja/engine/o0Ooo00O;->OooOOo(I)B

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eq v1, v3, :cond_1

    .line 44
    .line 45
    return v2

    .line 46
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 p1, 0x1

    .line 50
    return p1

    .line 51
    :cond_3
    :goto_1
    return v2
.end method

.method public OooOOOo(Lcom/ninja/engine/o0Ooo00O;J)J
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/o0Ooo00O;->OoooO0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_9

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    cmp-long v2, p2, v0

    .line 12
    .line 13
    if-ltz v2, :cond_8

    .line 14
    .line 15
    iget-object v2, v6, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 16
    .line 17
    const-wide/16 v7, -0x1

    .line 18
    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    return-wide v7

    .line 22
    :cond_0
    iget-wide v3, v6, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 23
    .line 24
    sub-long v9, v3, p2

    .line 25
    .line 26
    cmp-long v5, v9, p2

    .line 27
    .line 28
    if-gez v5, :cond_1

    .line 29
    .line 30
    :goto_0
    cmp-long v0, v3, p2

    .line 31
    .line 32
    if-lez v0, :cond_3

    .line 33
    .line 34
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 35
    .line 36
    iget v0, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 37
    .line 38
    iget v1, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 39
    .line 40
    sub-int/2addr v0, v1

    .line 41
    int-to-long v0, v0

    .line 42
    sub-long/2addr v3, v0

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    :goto_1
    iget v3, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 45
    .line 46
    iget v4, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 47
    .line 48
    sub-int/2addr v3, v4

    .line 49
    int-to-long v3, v3

    .line 50
    add-long/2addr v3, v0

    .line 51
    cmp-long v5, v3, p2

    .line 52
    .line 53
    if-gez v5, :cond_2

    .line 54
    .line 55
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 56
    .line 57
    move-wide v0, v3

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    move-wide v3, v0

    .line 60
    :cond_3
    const/4 v0, 0x0

    .line 61
    move-object/from16 v9, p1

    .line 62
    .line 63
    invoke-virtual {v9, v0}, Lcom/ninja/engine/o0Ooo00O;->OooOOo(I)B

    .line 64
    .line 65
    .line 66
    move-result v10

    .line 67
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/o0Ooo00O;->OoooO0()I

    .line 68
    .line 69
    .line 70
    move-result v11

    .line 71
    iget-wide v0, v6, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 72
    .line 73
    int-to-long v12, v11

    .line 74
    sub-long/2addr v0, v12

    .line 75
    const-wide/16 v12, 0x1

    .line 76
    .line 77
    add-long/2addr v12, v0

    .line 78
    move-wide/from16 v0, p2

    .line 79
    .line 80
    move-object v14, v2

    .line 81
    move-wide v15, v3

    .line 82
    :goto_2
    cmp-long v2, v15, v12

    .line 83
    .line 84
    if-gez v2, :cond_7

    .line 85
    .line 86
    iget-object v5, v14, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 87
    .line 88
    iget v2, v14, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 89
    .line 90
    int-to-long v2, v2

    .line 91
    iget v4, v14, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 92
    .line 93
    int-to-long v7, v4

    .line 94
    add-long/2addr v7, v12

    .line 95
    sub-long/2addr v7, v15

    .line 96
    invoke-static {v2, v3, v7, v8}, Ljava/lang/Math;->min(JJ)J

    .line 97
    .line 98
    .line 99
    move-result-wide v2

    .line 100
    long-to-int v7, v2

    .line 101
    iget v2, v14, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 102
    .line 103
    int-to-long v2, v2

    .line 104
    add-long/2addr v2, v0

    .line 105
    sub-long/2addr v2, v15

    .line 106
    long-to-int v0, v2

    .line 107
    move v8, v0

    .line 108
    :goto_3
    if-ge v8, v7, :cond_6

    .line 109
    .line 110
    aget-byte v0, v5, v8

    .line 111
    .line 112
    if-ne v0, v10, :cond_4

    .line 113
    .line 114
    add-int/lit8 v2, v8, 0x1

    .line 115
    .line 116
    const/4 v4, 0x1

    .line 117
    move-object/from16 v0, p0

    .line 118
    .line 119
    move-object v1, v14

    .line 120
    move-object/from16 v3, p1

    .line 121
    .line 122
    move-object/from16 v17, v5

    .line 123
    .line 124
    move v5, v11

    .line 125
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0Oo0Oo;->Ooooo0o(Lcom/ninja/engine/Bp;ILcom/ninja/engine/o0Ooo00O;II)Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_5

    .line 130
    .line 131
    iget v0, v14, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 132
    .line 133
    sub-int/2addr v8, v0

    .line 134
    int-to-long v0, v8

    .line 135
    add-long/2addr v0, v15

    .line 136
    return-wide v0

    .line 137
    :cond_4
    move-object/from16 v17, v5

    .line 138
    .line 139
    :cond_5
    add-int/lit8 v8, v8, 0x1

    .line 140
    .line 141
    move-object/from16 v5, v17

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_6
    iget v0, v14, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 145
    .line 146
    iget v1, v14, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 147
    .line 148
    sub-int/2addr v0, v1

    .line 149
    int-to-long v0, v0

    .line 150
    add-long/2addr v15, v0

    .line 151
    iget-object v14, v14, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 152
    .line 153
    move-wide v0, v15

    .line 154
    const-wide/16 v7, -0x1

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_7
    move-wide v0, v7

    .line 158
    return-wide v0

    .line 159
    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 160
    .line 161
    const-string v1, "fromIndex < 0"

    .line 162
    .line 163
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    throw v0

    .line 167
    :cond_9
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 168
    .line 169
    const-string v1, "bytes is empty"

    .line 170
    .line 171
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    throw v0
.end method

.method public OooOOo0(J)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/eF;->OooO00o:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/o0Oo0Oo;->o00000(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final OooOOoo(Ljava/io/OutputStream;)Lcom/ninja/engine/o0Oo0Oo;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v2, 0x0

    .line 2
    .line 3
    iget-wide v4, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0Oo0Oo;->OooOoOO(Ljava/io/OutputStream;JJ)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public bridge synthetic OooOo(I)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOo0()Lcom/ninja/engine/o0Oo0o00;
    .locals 0

    .line 1
    return-object p0
.end method

.method public OooOo00(J)Lcom/ninja/engine/o0Ooo00O;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0Ooo00O;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0O0O00(J)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0Ooo00O;-><init>([B)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public bridge synthetic OooOo0O(I)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000oo0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOo0o(I)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o000Oo0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOoO(J)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0000oOo(J)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final OooOoOO(Ljava/io/OutputStream;JJ)Lcom/ninja/engine/o0Oo0Oo;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 4
    .line 5
    move-wide v2, p2

    .line 6
    move-wide v4, p4

    .line 7
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/eF;->OooO0O0(JJJ)V

    .line 8
    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    cmp-long v2, p4, v0

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    iget-object v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 18
    .line 19
    :goto_0
    iget v3, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 20
    .line 21
    iget v4, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 22
    .line 23
    sub-int v5, v3, v4

    .line 24
    .line 25
    int-to-long v5, v5

    .line 26
    cmp-long v7, p2, v5

    .line 27
    .line 28
    if-ltz v7, :cond_1

    .line 29
    .line 30
    sub-int/2addr v3, v4

    .line 31
    int-to-long v3, v3

    .line 32
    sub-long/2addr p2, v3

    .line 33
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    :goto_1
    cmp-long v3, p4, v0

    .line 37
    .line 38
    if-lez v3, :cond_2

    .line 39
    .line 40
    iget v3, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 41
    .line 42
    int-to-long v3, v3

    .line 43
    add-long/2addr v3, p2

    .line 44
    long-to-int p2, v3

    .line 45
    iget p3, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 46
    .line 47
    sub-int/2addr p3, p2

    .line 48
    int-to-long v3, p3

    .line 49
    invoke-static {v3, v4, p4, p5}, Ljava/lang/Math;->min(JJ)J

    .line 50
    .line 51
    .line 52
    move-result-wide v3

    .line 53
    long-to-int p3, v3

    .line 54
    iget-object v3, v2, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 55
    .line 56
    invoke-virtual {p1, v3, p2, p3}, Ljava/io/OutputStream;->write([BII)V

    .line 57
    .line 58
    .line 59
    int-to-long p2, p3

    .line 60
    sub-long/2addr p4, p2

    .line 61
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 62
    .line 63
    move-wide p2, v0

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    return-object p0

    .line 66
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 67
    .line 68
    const-string p2, "out == null"

    .line 69
    .line 70
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p1
.end method

.method public OooOoo(Lcom/ninja/engine/du;J)Lcom/ninja/engine/o0Oo0o00;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-lez v2, :cond_1

    .line 6
    .line 7
    invoke-interface {p1, p0, p2, p3}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-wide/16 v2, -0x1

    .line 12
    .line 13
    cmp-long v4, v0, v2

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    sub-long/2addr p2, v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 22
    .line 23
    .line 24
    throw p1

    .line 25
    :cond_1
    return-object p0
.end method

.method public final OooOoo0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo00O;
    .locals 4

    .line 1
    :try_start_0
    invoke-static {p1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 10
    .line 11
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 12
    .line 13
    iget v0, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 14
    .line 15
    sub-int/2addr v0, v2

    .line 16
    invoke-virtual {p1, v1, v2, v0}, Ljava/security/MessageDigest;->update([BII)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 20
    .line 21
    :goto_0
    iget-object v0, v0, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 24
    .line 25
    if-eq v0, v1, :cond_0

    .line 26
    .line 27
    iget-object v1, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 28
    .line 29
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 30
    .line 31
    iget v3, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 32
    .line 33
    sub-int/2addr v3, v2

    .line 34
    invoke-virtual {p1, v1, v2, v3}, Ljava/security/MessageDigest;->update([BII)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p1}, Ljava/security/MessageDigest;->digest()[B

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1}, Lcom/ninja/engine/o0Ooo00O;->Oooo0([B)Lcom/ninja/engine/o0Ooo00O;

    .line 43
    .line 44
    .line 45
    move-result-object p1
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    return-object p1

    .line 47
    :catch_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 48
    .line 49
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 50
    .line 51
    .line 52
    throw p1
.end method

.method public OooOooO()[B
    .locals 2

    .line 1
    :try_start_0
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->o0O0O00(J)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Ljava/lang/AssertionError;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method

.method public OooOooo()Lcom/ninja/engine/o0Oo0Oo;
    .locals 0

    .line 1
    return-object p0
.end method

.method public Oooo()Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->o0000OO0(B)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, -0x1

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-nez v4, :cond_1

    .line 12
    .line 13
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 14
    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    cmp-long v4, v0, v2

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->OooOOo0(J)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    return-object v0

    .line 28
    :cond_1
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->o00oO0O(J)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method

.method public Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J
    .locals 5

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    cmp-long v2, p2, v0

    .line 6
    .line 7
    if-ltz v2, :cond_2

    .line 8
    .line 9
    iget-wide v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 10
    .line 11
    cmp-long v4, v2, v0

    .line 12
    .line 13
    if-nez v4, :cond_0

    .line 14
    .line 15
    const-wide/16 p1, -0x1

    .line 16
    .line 17
    return-wide p1

    .line 18
    :cond_0
    cmp-long v0, p2, v2

    .line 19
    .line 20
    if-lez v0, :cond_1

    .line 21
    .line 22
    move-wide p2, v2

    .line 23
    :cond_1
    invoke-virtual {p1, p0, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 24
    .line 25
    .line 26
    return-wide p2

    .line 27
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v1, "byteCount < 0: "

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    const-string p2, "sink == null"

    .line 53
    .line 54
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1
.end method

.method public bridge synthetic Oooo000(I)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000oO0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Oooo00O()Z
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public bridge synthetic Oooo00o(I)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Oooo0O0()Lcom/ninja/engine/o0Oo0Oo;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final Oooo0OO(J)B
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v4, 0x1

    .line 4
    .line 5
    move-wide v2, p1

    .line 6
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/eF;->OooO0O0(JJJ)V

    .line 7
    .line 8
    .line 9
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 10
    .line 11
    sub-long v2, v0, p1

    .line 12
    .line 13
    cmp-long v4, v2, p1

    .line 14
    .line 15
    if-lez v4, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 18
    .line 19
    :goto_0
    iget v1, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 20
    .line 21
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 22
    .line 23
    sub-int/2addr v1, v2

    .line 24
    int-to-long v3, v1

    .line 25
    cmp-long v1, p1, v3

    .line 26
    .line 27
    if-gez v1, :cond_0

    .line 28
    .line 29
    iget-object v0, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 30
    .line 31
    long-to-int p2, p1

    .line 32
    add-int/2addr v2, p2

    .line 33
    aget-byte p1, v0, v2

    .line 34
    .line 35
    return p1

    .line 36
    :cond_0
    sub-long/2addr p1, v3

    .line 37
    iget-object v0, v0, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    sub-long/2addr p1, v0

    .line 41
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 42
    .line 43
    :cond_2
    iget-object v0, v0, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 44
    .line 45
    iget v1, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 46
    .line 47
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 48
    .line 49
    sub-int/2addr v1, v2

    .line 50
    int-to-long v3, v1

    .line 51
    add-long/2addr p1, v3

    .line 52
    const-wide/16 v3, 0x0

    .line 53
    .line 54
    cmp-long v1, p1, v3

    .line 55
    .line 56
    if-ltz v1, :cond_2

    .line 57
    .line 58
    iget-object v0, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 59
    .line 60
    long-to-int p2, p1

    .line 61
    add-int/2addr v2, p2

    .line 62
    aget-byte p1, v0, v2

    .line 63
    .line 64
    return p1
.end method

.method public Oooo0o(BJ)J
    .locals 6

    .line 1
    const-wide v4, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    move-object v0, p0

    .line 7
    move v1, p1

    .line 8
    move-wide v2, p2

    .line 9
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0oo(BJJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    return-wide p1
.end method

.method public Oooo0o0(Lcom/ninja/engine/o0Oo0Oo;J)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    cmp-long v2, v0, p2

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p0, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p1, p0, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Ljava/io/EOFException;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public Oooo0oO(Lcom/ninja/engine/xt;)J
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-lez v4, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p0, v0, v1}, Lcom/ninja/engine/xt;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-wide v0
.end method

.method public Oooo0oo(BJJ)J
    .locals 16

    move-object/from16 v0, p0

    const/4 v1, 0x1

    const-wide/16 v2, 0x0

    cmp-long v4, p2, v2

    if-ltz v4, :cond_9

    cmp-long v4, p4, p2

    if-ltz v4, :cond_9

    .line 1
    iget-wide v4, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    cmp-long v6, p4, v4

    if-lez v6, :cond_0

    move-wide v6, v4

    goto :goto_0

    :cond_0
    move-wide/from16 v6, p4

    :goto_0
    const-wide/16 v8, -0x1

    cmp-long v10, p2, v6

    if-nez v10, :cond_1

    return-wide v8

    :cond_1
    iget-object v10, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    if-nez v10, :cond_2

    return-wide v8

    :cond_2
    sub-long v11, v4, p2

    cmp-long v13, v11, p2

    if-gez v13, :cond_4

    :goto_1
    cmp-long v2, v4, p2

    if-lez v2, :cond_3

    iget-object v10, v10, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    iget v2, v10, Lcom/ninja/engine/Bp;->OooO0OO:I

    iget v3, v10, Lcom/ninja/engine/Bp;->OooO0O0:I

    sub-int/2addr v2, v3

    int-to-long v2, v2

    sub-long/2addr v4, v2

    goto :goto_1

    :cond_3
    :goto_2
    move-wide/from16 v2, p2

    goto :goto_4

    :cond_4
    :goto_3
    iget v4, v10, Lcom/ninja/engine/Bp;->OooO0OO:I

    iget v5, v10, Lcom/ninja/engine/Bp;->OooO0O0:I

    sub-int/2addr v4, v5

    int-to-long v4, v4

    add-long/2addr v4, v2

    cmp-long v11, v4, p2

    if-gez v11, :cond_5

    iget-object v10, v10, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    move-wide v2, v4

    goto :goto_3

    :cond_5
    move-wide v4, v2

    goto :goto_2

    :goto_4
    cmp-long v11, v4, v6

    if-gez v11, :cond_8

    iget-object v11, v10, Lcom/ninja/engine/Bp;->OooO00o:[B

    iget v12, v10, Lcom/ninja/engine/Bp;->OooO0OO:I

    int-to-long v12, v12

    iget v14, v10, Lcom/ninja/engine/Bp;->OooO0O0:I

    int-to-long v14, v14

    add-long/2addr v14, v6

    sub-long/2addr v14, v4

    invoke-static {v12, v13, v14, v15}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v12

    long-to-int v13, v12

    iget v12, v10, Lcom/ninja/engine/Bp;->OooO0O0:I

    int-to-long v14, v12

    add-long/2addr v14, v2

    sub-long/2addr v14, v4

    long-to-int v2, v14

    :goto_5
    if-ge v2, v13, :cond_7

    aget-byte v3, v11, v2

    move/from16 v12, p1

    if-ne v3, v12, :cond_6

    iget v1, v10, Lcom/ninja/engine/Bp;->OooO0O0:I

    sub-int/2addr v2, v1

    int-to-long v1, v2

    add-long/2addr v1, v4

    return-wide v1

    :cond_6
    add-int/2addr v2, v1

    goto :goto_5

    :cond_7
    move/from16 v12, p1

    iget v2, v10, Lcom/ninja/engine/Bp;->OooO0OO:I

    iget v3, v10, Lcom/ninja/engine/Bp;->OooO0O0:I

    sub-int/2addr v2, v3

    int-to-long v2, v2

    add-long/2addr v4, v2

    iget-object v10, v10, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    move-wide v2, v4

    goto :goto_4

    :cond_8
    return-wide v8

    :cond_9
    new-instance v2, Ljava/lang/IllegalArgumentException;

    iget-wide v3, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-static/range {p2 .. p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-static/range {p4 .. p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    const/4 v6, 0x3

    new-array v6, v6, [Ljava/lang/Object;

    const/4 v7, 0x0

    aput-object v3, v6, v7

    aput-object v4, v6, v1

    const/4 v1, 0x2

    aput-object v5, v6, v1

    const-string v1, "size=%s fromIndex=%s toIndex=%s"

    invoke-static {v1, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public OoooO(J)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_3

    .line 6
    .line 7
    const-wide/16 v0, 0x1

    .line 8
    .line 9
    const-wide v2, 0x7fffffffffffffffL

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmp-long v4, p1, v2

    .line 15
    .line 16
    if-nez v4, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    add-long v2, p1, v0

    .line 20
    .line 21
    :goto_0
    const/16 v5, 0xa

    .line 22
    .line 23
    const-wide/16 v6, 0x0

    .line 24
    .line 25
    move-object v4, p0

    .line 26
    move-wide v8, v2

    .line 27
    invoke-virtual/range {v4 .. v9}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0oo(BJJ)J

    .line 28
    .line 29
    .line 30
    move-result-wide v4

    .line 31
    const-wide/16 v6, -0x1

    .line 32
    .line 33
    cmp-long v8, v4, v6

    .line 34
    .line 35
    if-eqz v8, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0, v4, v5}, Lcom/ninja/engine/o0Oo0Oo;->o00oO0O(J)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->o00000oo()J

    .line 43
    .line 44
    .line 45
    move-result-wide v4

    .line 46
    cmp-long v6, v2, v4

    .line 47
    .line 48
    if-gez v6, :cond_2

    .line 49
    .line 50
    sub-long v0, v2, v0

    .line 51
    .line 52
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0OO(J)B

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    const/16 v1, 0xd

    .line 57
    .line 58
    if-ne v0, v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0, v2, v3}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0OO(J)B

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    const/16 v1, 0xa

    .line 65
    .line 66
    if-ne v0, v1, :cond_2

    .line 67
    .line 68
    invoke-virtual {p0, v2, v3}, Lcom/ninja/engine/o0Oo0Oo;->o00oO0O(J)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :cond_2
    new-instance v6, Lcom/ninja/engine/o0Oo0Oo;

    .line 74
    .line 75
    invoke-direct {v6}, Lcom/ninja/engine/o0Oo0Oo;-><init>()V

    .line 76
    .line 77
    .line 78
    const-wide/16 v0, 0x20

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->o00000oo()J

    .line 81
    .line 82
    .line 83
    move-result-wide v2

    .line 84
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 85
    .line 86
    .line 87
    move-result-wide v4

    .line 88
    const-wide/16 v2, 0x0

    .line 89
    .line 90
    move-object v0, p0

    .line 91
    move-object v1, v6

    .line 92
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0Oo0Oo;->OooOO0(Lcom/ninja/engine/o0Oo0Oo;JJ)Lcom/ninja/engine/o0Oo0Oo;

    .line 93
    .line 94
    .line 95
    new-instance v0, Ljava/io/EOFException;

    .line 96
    .line 97
    new-instance v1, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    const-string v2, "\\n not found: limit="

    .line 103
    .line 104
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->o00000oo()J

    .line 108
    .line 109
    .line 110
    move-result-wide v2

    .line 111
    invoke-static {v2, v3, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 112
    .line 113
    .line 114
    move-result-wide p1

    .line 115
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string p1, " content="

    .line 119
    .line 120
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v6}, Lcom/ninja/engine/o0Oo0Oo;->ooOO()Lcom/ninja/engine/o0Ooo00O;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p1}, Lcom/ninja/engine/o0Ooo00O;->OooOOoo()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const/16 p1, 0x2026

    .line 135
    .line 136
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-direct {v0, p1}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw v0

    .line 147
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 148
    .line 149
    new-instance v1, Ljava/lang/StringBuilder;

    .line 150
    .line 151
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 152
    .line 153
    .line 154
    const-string v2, "limit < 0: "

    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw v0
.end method

.method public OoooO0()J
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-wide v1, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 4
    .line 5
    const-wide/16 v3, 0x0

    .line 6
    .line 7
    cmp-long v5, v1, v3

    .line 8
    .line 9
    if-eqz v5, :cond_b

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const-wide/16 v5, -0x7

    .line 13
    .line 14
    move-wide v6, v5

    .line 15
    const/4 v2, 0x0

    .line 16
    move-wide v4, v3

    .line 17
    const/4 v3, 0x0

    .line 18
    :cond_0
    iget-object v8, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 19
    .line 20
    iget-object v9, v8, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 21
    .line 22
    iget v10, v8, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 23
    .line 24
    iget v11, v8, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 25
    .line 26
    :goto_0
    if-ge v10, v11, :cond_7

    .line 27
    .line 28
    aget-byte v12, v9, v10

    .line 29
    .line 30
    const/16 v13, 0x30

    .line 31
    .line 32
    if-lt v12, v13, :cond_4

    .line 33
    .line 34
    const/16 v13, 0x39

    .line 35
    .line 36
    if-gt v12, v13, :cond_4

    .line 37
    .line 38
    rsub-int/lit8 v13, v12, 0x30

    .line 39
    .line 40
    const-wide v14, -0xcccccccccccccccL

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    cmp-long v16, v4, v14

    .line 46
    .line 47
    if-ltz v16, :cond_2

    .line 48
    .line 49
    if-nez v16, :cond_1

    .line 50
    .line 51
    int-to-long v14, v13

    .line 52
    cmp-long v16, v14, v6

    .line 53
    .line 54
    if-gez v16, :cond_1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    const-wide/16 v14, 0xa

    .line 58
    .line 59
    mul-long v4, v4, v14

    .line 60
    .line 61
    int-to-long v12, v13

    .line 62
    add-long/2addr v4, v12

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    :goto_1
    new-instance v1, Lcom/ninja/engine/o0Oo0Oo;

    .line 65
    .line 66
    invoke-direct {v1}, Lcom/ninja/engine/o0Oo0Oo;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v4, v5}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0O(J)Lcom/ninja/engine/o0Oo0Oo;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1, v12}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    if-nez v2, :cond_3

    .line 78
    .line 79
    invoke-virtual {v1}, Lcom/ninja/engine/o0Oo0Oo;->readByte()B

    .line 80
    .line 81
    .line 82
    :cond_3
    new-instance v2, Ljava/lang/NumberFormatException;

    .line 83
    .line 84
    new-instance v3, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    const-string v4, "Number too large: "

    .line 90
    .line 91
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Lcom/ninja/engine/o0Oo0Oo;->o000000()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-direct {v2, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw v2

    .line 109
    :cond_4
    const/16 v13, 0x2d

    .line 110
    .line 111
    const/4 v14, 0x1

    .line 112
    if-ne v12, v13, :cond_5

    .line 113
    .line 114
    if-nez v1, :cond_5

    .line 115
    .line 116
    const-wide/16 v12, 0x1

    .line 117
    .line 118
    sub-long/2addr v6, v12

    .line 119
    const/4 v2, 0x1

    .line 120
    :goto_2
    add-int/lit8 v10, v10, 0x1

    .line 121
    .line 122
    add-int/lit8 v1, v1, 0x1

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_5
    if-eqz v1, :cond_6

    .line 126
    .line 127
    const/4 v3, 0x1

    .line 128
    goto :goto_3

    .line 129
    :cond_6
    new-instance v1, Ljava/lang/NumberFormatException;

    .line 130
    .line 131
    new-instance v2, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string v3, "Expected leading [0-9] or \'-\' character but was 0x"

    .line 137
    .line 138
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-static {v12}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-direct {v1, v2}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    throw v1

    .line 156
    :cond_7
    :goto_3
    if-ne v10, v11, :cond_8

    .line 157
    .line 158
    invoke-virtual {v8}, Lcom/ninja/engine/Bp;->OooO0O0()Lcom/ninja/engine/Bp;

    .line 159
    .line 160
    .line 161
    move-result-object v9

    .line 162
    iput-object v9, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 163
    .line 164
    invoke-static {v8}, Lcom/ninja/engine/Ep;->OooO00o(Lcom/ninja/engine/Bp;)V

    .line 165
    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_8
    iput v10, v8, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 169
    .line 170
    :goto_4
    if-nez v3, :cond_9

    .line 171
    .line 172
    iget-object v8, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 173
    .line 174
    if-nez v8, :cond_0

    .line 175
    .line 176
    :cond_9
    iget-wide v6, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 177
    .line 178
    int-to-long v8, v1

    .line 179
    sub-long/2addr v6, v8

    .line 180
    iput-wide v6, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 181
    .line 182
    if-eqz v2, :cond_a

    .line 183
    .line 184
    goto :goto_5

    .line 185
    :cond_a
    neg-long v4, v4

    .line 186
    :goto_5
    return-wide v4

    .line 187
    :cond_b
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 188
    .line 189
    const-string v2, "size == 0"

    .line 190
    .line 191
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    throw v1
.end method

.method public bridge synthetic OoooO00()Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0O0()Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final OoooO0O(Ljava/lang/String;Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/o0Ooo00O;
    .locals 3

    .line 1
    :try_start_0
    invoke-static {p1}, Ljavax/crypto/Mac;->getInstance(Ljava/lang/String;)Ljavax/crypto/Mac;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljavax/crypto/spec/SecretKeySpec;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/ninja/engine/o0Ooo00O;->OoooOoO()[B

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {v1, p2, p1}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljavax/crypto/Mac;->init(Ljava/security/Key;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p2, p1, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 22
    .line 23
    iget v1, p1, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 24
    .line 25
    iget p1, p1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 26
    .line 27
    sub-int/2addr p1, v1

    .line 28
    invoke-virtual {v0, p2, v1, p1}, Ljavax/crypto/Mac;->update([BII)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 32
    .line 33
    :goto_0
    iget-object p1, p1, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 34
    .line 35
    iget-object p2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 36
    .line 37
    if-eq p1, p2, :cond_0

    .line 38
    .line 39
    iget-object p2, p1, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 40
    .line 41
    iget v1, p1, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 42
    .line 43
    iget v2, p1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 44
    .line 45
    sub-int/2addr v2, v1

    .line 46
    invoke-virtual {v0, p2, v1, v2}, Ljavax/crypto/Mac;->update([BII)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catch_0
    move-exception p1

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    invoke-virtual {v0}, Ljavax/crypto/Mac;->doFinal()[B

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-static {p1}, Lcom/ninja/engine/o0Ooo00O;->Oooo0([B)Lcom/ninja/engine/o0Ooo00O;

    .line 57
    .line 58
    .line 59
    move-result-object p1
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    return-object p1

    .line 61
    :goto_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 62
    .line 63
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    throw p2

    .line 67
    :catch_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 68
    .line 69
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 70
    .line 71
    .line 72
    throw p1
.end method

.method public final OoooOO0(Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/o0Ooo00O;
    .locals 1

    .line 1
    const-string v0, "HmacSHA1"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->OoooO0O(Ljava/lang/String;Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/o0Ooo00O;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final OoooOOO(Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/o0Ooo00O;
    .locals 1

    .line 1
    const-string v0, "HmacSHA512"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->OoooO0O(Ljava/lang/String;Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/o0Ooo00O;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic OoooOOo(I)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000ooO(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final OoooOo0()Lcom/ninja/engine/o0Ooo00O;
    .locals 1

    .line 1
    const-string v0, "MD5"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->OooOoo0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo00O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic OoooOoo(Ljava/lang/String;)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o000Ooo(Ljava/lang/String;)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final Ooooo0o(Lcom/ninja/engine/Bp;ILcom/ninja/engine/o0Ooo00O;II)Z
    .locals 5

    .line 1
    iget v0, p1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 2
    .line 3
    iget-object v1, p1, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 4
    .line 5
    :goto_0
    if-ge p4, p5, :cond_2

    .line 6
    .line 7
    if-ne p2, v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p1, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 10
    .line 11
    iget-object p2, p1, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 12
    .line 13
    iget v0, p1, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 14
    .line 15
    iget v1, p1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 16
    .line 17
    move v4, v1

    .line 18
    move-object v1, p2

    .line 19
    move p2, v0

    .line 20
    move v0, v4

    .line 21
    :cond_0
    aget-byte v2, v1, p2

    .line 22
    .line 23
    invoke-virtual {p3, p4}, Lcom/ninja/engine/o0Ooo00O;->OooOOo(I)B

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eq v2, v3, :cond_1

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    return p1

    .line 31
    :cond_1
    add-int/lit8 p2, p2, 0x1

    .line 32
    .line 33
    add-int/lit8 p4, p4, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 p1, 0x1

    .line 37
    return p1
.end method

.method public OooooO0(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, p1}, Lcom/ninja/engine/o0Oo0Oo;->o00000(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p1

    .line 8
    :catch_0
    move-exception p1

    .line 9
    new-instance v0, Ljava/lang/AssertionError;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    throw v0
.end method

.method public OooooOO(Lcom/ninja/engine/du;)J
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    :goto_0
    const-wide/16 v2, 0x2000

    .line 6
    .line 7
    invoke-interface {p1, p0, v2, v3}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    const-wide/16 v4, -0x1

    .line 12
    .line 13
    cmp-long v6, v2, v4

    .line 14
    .line 15
    if-eqz v6, :cond_0

    .line 16
    .line 17
    add-long/2addr v0, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-wide v0

    .line 20
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    const-string v0, "source == null"

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1
.end method

.method public final OooooOo()Lcom/ninja/engine/o0Oo0Oo$OooO0OO;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0Oo0Oo$OooO0OO;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o0Oo0Oo$OooO0OO;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->Oooooo(Lcom/ninja/engine/o0Oo0Oo$OooO0OO;)Lcom/ninja/engine/o0Oo0Oo$OooO0OO;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final Oooooo(Lcom/ninja/engine/o0Oo0Oo$OooO0OO;)Lcom/ninja/engine/o0Oo0Oo$OooO0OO;
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/o0Oo0Oo$OooO0OO;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p0, p1, Lcom/ninja/engine/o0Oo0Oo$OooO0OO;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p1, Lcom/ninja/engine/o0Oo0Oo$OooO0OO;->OooOo00:Z

    .line 9
    .line 10
    return-object p1

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    const-string v0, "already attached to a buffer"

    .line 14
    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public Oooooo0()I
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_a

    .line 8
    .line 9
    invoke-virtual {p0, v2, v3}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0OO(J)B

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    and-int/lit16 v1, v0, 0x80

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    const/16 v3, 0x80

    .line 17
    .line 18
    const v4, 0xfffd

    .line 19
    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    and-int/lit8 v1, v0, 0x7f

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v5, 0x1

    .line 27
    const/4 v6, 0x0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    and-int/lit16 v1, v0, 0xe0

    .line 30
    .line 31
    const/16 v5, 0xc0

    .line 32
    .line 33
    if-ne v1, v5, :cond_1

    .line 34
    .line 35
    and-int/lit8 v1, v0, 0x1f

    .line 36
    .line 37
    const/4 v5, 0x2

    .line 38
    const/16 v6, 0x80

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    and-int/lit16 v1, v0, 0xf0

    .line 42
    .line 43
    const/16 v5, 0xe0

    .line 44
    .line 45
    if-ne v1, v5, :cond_2

    .line 46
    .line 47
    and-int/lit8 v1, v0, 0xf

    .line 48
    .line 49
    const/4 v5, 0x3

    .line 50
    const/16 v6, 0x800

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    and-int/lit16 v1, v0, 0xf8

    .line 54
    .line 55
    const/16 v5, 0xf0

    .line 56
    .line 57
    if-ne v1, v5, :cond_9

    .line 58
    .line 59
    and-int/lit8 v1, v0, 0x7

    .line 60
    .line 61
    const/4 v5, 0x4

    .line 62
    const/high16 v6, 0x10000

    .line 63
    .line 64
    :goto_0
    iget-wide v7, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 65
    .line 66
    int-to-long v9, v5

    .line 67
    cmp-long v11, v7, v9

    .line 68
    .line 69
    if-ltz v11, :cond_8

    .line 70
    .line 71
    :goto_1
    if-ge v2, v5, :cond_4

    .line 72
    .line 73
    int-to-long v7, v2

    .line 74
    invoke-virtual {p0, v7, v8}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0OO(J)B

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    and-int/lit16 v11, v0, 0xc0

    .line 79
    .line 80
    if-ne v11, v3, :cond_3

    .line 81
    .line 82
    shl-int/lit8 v1, v1, 0x6

    .line 83
    .line 84
    and-int/lit8 v0, v0, 0x3f

    .line 85
    .line 86
    or-int/2addr v1, v0

    .line 87
    add-int/lit8 v2, v2, 0x1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    invoke-virtual {p0, v7, v8}, Lcom/ninja/engine/o0Oo0Oo;->skip(J)V

    .line 91
    .line 92
    .line 93
    return v4

    .line 94
    :cond_4
    invoke-virtual {p0, v9, v10}, Lcom/ninja/engine/o0Oo0Oo;->skip(J)V

    .line 95
    .line 96
    .line 97
    const v0, 0x10ffff

    .line 98
    .line 99
    .line 100
    if-le v1, v0, :cond_5

    .line 101
    .line 102
    return v4

    .line 103
    :cond_5
    const v0, 0xd800

    .line 104
    .line 105
    .line 106
    if-lt v1, v0, :cond_6

    .line 107
    .line 108
    const v0, 0xdfff

    .line 109
    .line 110
    .line 111
    if-gt v1, v0, :cond_6

    .line 112
    .line 113
    return v4

    .line 114
    :cond_6
    if-ge v1, v6, :cond_7

    .line 115
    .line 116
    return v4

    .line 117
    :cond_7
    return v1

    .line 118
    :cond_8
    new-instance v1, Ljava/io/EOFException;

    .line 119
    .line 120
    new-instance v2, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 123
    .line 124
    .line 125
    const-string v3, "size < "

    .line 126
    .line 127
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v3, ": "

    .line 134
    .line 135
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget-wide v3, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 139
    .line 140
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v3, " (to read code point prefixed 0x"

    .line 144
    .line 145
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    const-string v0, ")"

    .line 156
    .line 157
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-direct {v1, v0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw v1

    .line 168
    :cond_9
    const-wide/16 v0, 0x1

    .line 169
    .line 170
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->skip(J)V

    .line 171
    .line 172
    .line 173
    return v4

    .line 174
    :cond_a
    new-instance v0, Ljava/io/EOFException;

    .line 175
    .line 176
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 177
    .line 178
    .line 179
    throw v0
.end method

.method public bridge synthetic Ooooooo(Ljava/lang/String;II)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->o000O0O(Ljava/lang/String;II)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->OooO0Oo()Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public close()V
    .locals 0

    .line 1
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/ninja/engine/o0Oo0Oo;

    .line 12
    .line 13
    iget-wide v3, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 14
    .line 15
    iget-wide v5, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 16
    .line 17
    cmp-long v1, v3, v5

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    return v2

    .line 22
    :cond_2
    const-wide/16 v5, 0x0

    .line 23
    .line 24
    cmp-long v1, v3, v5

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    return v0

    .line 29
    :cond_3
    iget-object v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 30
    .line 31
    iget-object p1, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 32
    .line 33
    iget v3, v1, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 34
    .line 35
    iget v4, p1, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 36
    .line 37
    :goto_0
    iget-wide v7, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 38
    .line 39
    cmp-long v9, v5, v7

    .line 40
    .line 41
    if-gez v9, :cond_8

    .line 42
    .line 43
    iget v7, v1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 44
    .line 45
    sub-int/2addr v7, v3

    .line 46
    iget v8, p1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 47
    .line 48
    sub-int/2addr v8, v4

    .line 49
    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    int-to-long v7, v7

    .line 54
    const/4 v9, 0x0

    .line 55
    :goto_1
    int-to-long v10, v9

    .line 56
    cmp-long v12, v10, v7

    .line 57
    .line 58
    if-gez v12, :cond_5

    .line 59
    .line 60
    iget-object v10, v1, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 61
    .line 62
    add-int/lit8 v11, v3, 0x1

    .line 63
    .line 64
    aget-byte v3, v10, v3

    .line 65
    .line 66
    iget-object v10, p1, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 67
    .line 68
    add-int/lit8 v12, v4, 0x1

    .line 69
    .line 70
    aget-byte v4, v10, v4

    .line 71
    .line 72
    if-eq v3, v4, :cond_4

    .line 73
    .line 74
    return v2

    .line 75
    :cond_4
    add-int/lit8 v9, v9, 0x1

    .line 76
    .line 77
    move v3, v11

    .line 78
    move v4, v12

    .line 79
    goto :goto_1

    .line 80
    :cond_5
    iget v9, v1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 81
    .line 82
    if-ne v3, v9, :cond_6

    .line 83
    .line 84
    iget-object v1, v1, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 85
    .line 86
    iget v3, v1, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 87
    .line 88
    :cond_6
    iget v9, p1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 89
    .line 90
    if-ne v4, v9, :cond_7

    .line 91
    .line 92
    iget-object p1, p1, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 93
    .line 94
    iget v4, p1, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 95
    .line 96
    :cond_7
    add-long/2addr v5, v7

    .line 97
    goto :goto_0

    .line 98
    :cond_8
    return v0
.end method

.method public flush()V
    .locals 0

    .line 1
    return-void
.end method

.method public hashCode()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v1, 0x1

    .line 8
    :cond_1
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 9
    .line 10
    iget v3, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 11
    .line 12
    :goto_0
    if-ge v2, v3, :cond_2

    .line 13
    .line 14
    mul-int/lit8 v1, v1, 0x1f

    .line 15
    .line 16
    iget-object v4, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 17
    .line 18
    aget-byte v4, v4, v2

    .line 19
    .line 20
    add-int/2addr v1, v4

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    iget-object v0, v0, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 27
    .line 28
    if-ne v0, v2, :cond_1

    .line 29
    .line 30
    return v1
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public o000(Ljava/lang/String;IILjava/nio/charset/Charset;)Lcom/ninja/engine/o0Oo0Oo;
    .locals 1

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    if-ltz p2, :cond_4

    .line 4
    .line 5
    if-lt p3, p2, :cond_3

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-gt p3, v0, :cond_2

    .line 12
    .line 13
    if-eqz p4, :cond_1

    .line 14
    .line 15
    sget-object v0, Lcom/ninja/engine/eF;->OooO00o:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {p4, v0}, Ljava/nio/charset/Charset;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->o000O0O(Ljava/lang/String;II)Lcom/ninja/engine/o0Oo0Oo;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_0
    invoke-virtual {p1, p2, p3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1, p4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    array-length p2, p1

    .line 37
    const/4 p3, 0x0

    .line 38
    invoke-virtual {p0, p1, p3, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0000OoO([BII)Lcom/ninja/engine/o0Oo0Oo;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    const-string p2, "charset == null"

    .line 46
    .line 47
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1

    .line 51
    :cond_2
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 52
    .line 53
    new-instance p4, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v0, "endIndex > string.length: "

    .line 59
    .line 60
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string p3, " > "

    .line 67
    .line 68
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p2

    .line 86
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 87
    .line 88
    new-instance p4, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v0, "endIndex < beginIndex: "

    .line 94
    .line 95
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string p3, " < "

    .line 102
    .line 103
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p1

    .line 117
    :cond_4
    new-instance p1, Ljava/lang/IllegalAccessError;

    .line 118
    .line 119
    new-instance p3, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    const-string p4, "beginIndex < 0: "

    .line 125
    .line 126
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    invoke-direct {p1, p2}, Ljava/lang/IllegalAccessError;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw p1

    .line 140
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 141
    .line 142
    const-string p2, "string == null"

    .line 143
    .line 144
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw p1
.end method

.method public final o0000()Lcom/ninja/engine/o0Ooo00O;
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/32 v2, 0x7fffffff

    .line 4
    .line 5
    .line 6
    cmp-long v4, v0, v2

    .line 7
    .line 8
    if-gtz v4, :cond_0

    .line 9
    .line 10
    long-to-int v1, v0

    .line 11
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o0Oo0Oo;->o0000O(I)Lcom/ninja/engine/o0Ooo00O;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v2, "size > Integer.MAX_VALUE: "

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-wide v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 29
    .line 30
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0
.end method

.method public o00000(JLjava/nio/charset/Charset;)Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    move-wide v4, p1

    .line 6
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/eF;->OooO0O0(JJJ)V

    .line 7
    .line 8
    .line 9
    if-eqz p3, :cond_4

    .line 10
    .line 11
    const-wide/32 v0, 0x7fffffff

    .line 12
    .line 13
    .line 14
    cmp-long v2, p1, v0

    .line 15
    .line 16
    if-gtz v2, :cond_3

    .line 17
    .line 18
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    cmp-long v2, p1, v0

    .line 21
    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    const-string p1, ""

    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 28
    .line 29
    iget v1, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 30
    .line 31
    int-to-long v2, v1

    .line 32
    add-long/2addr v2, p1

    .line 33
    iget v4, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 34
    .line 35
    int-to-long v4, v4

    .line 36
    cmp-long v6, v2, v4

    .line 37
    .line 38
    if-lez v6, :cond_1

    .line 39
    .line 40
    new-instance v0, Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0O0O00(J)[B

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {v0, p1, p3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 47
    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_1
    new-instance v2, Ljava/lang/String;

    .line 51
    .line 52
    iget-object v3, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 53
    .line 54
    long-to-int v4, p1

    .line 55
    invoke-direct {v2, v3, v1, v4, p3}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 56
    .line 57
    .line 58
    iget p3, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 59
    .line 60
    int-to-long v3, p3

    .line 61
    add-long/2addr v3, p1

    .line 62
    long-to-int p3, v3

    .line 63
    iput p3, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 64
    .line 65
    iget-wide v3, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 66
    .line 67
    sub-long/2addr v3, p1

    .line 68
    iput-wide v3, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 69
    .line 70
    iget p1, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 71
    .line 72
    if-ne p3, p1, :cond_2

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/ninja/engine/Bp;->OooO0O0()Lcom/ninja/engine/Bp;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iput-object p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 79
    .line 80
    invoke-static {v0}, Lcom/ninja/engine/Ep;->OooO00o(Lcom/ninja/engine/Bp;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    return-object v2

    .line 84
    :cond_3
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 85
    .line 86
    new-instance v0, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v1, "byteCount > Integer.MAX_VALUE: "

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-direct {p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw p3

    .line 107
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 108
    .line 109
    const-string p2, "charset == null"

    .line 110
    .line 111
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw p1
.end method

.method public o000000()Ljava/lang/String;
    .locals 3

    .line 1
    :try_start_0
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    sget-object v2, Lcom/ninja/engine/eF;->OooO00o:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/o0Oo0Oo;->o00000(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object v0

    .line 10
    :catch_0
    move-exception v0

    .line 11
    new-instance v1, Ljava/lang/AssertionError;

    .line 12
    .line 13
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    throw v1
.end method

.method public o000000O(Lcom/ninja/engine/o0Ooo00O;)J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->OooOOOo(Lcom/ninja/engine/o0Ooo00O;J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public bridge synthetic o000000o([B)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000Oo([B)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final o00000O()Lcom/ninja/engine/o0Ooo00O;
    .locals 1

    .line 1
    const-string v0, "SHA-256"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->OooOoo0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo00O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o00000O0(JLcom/ninja/engine/o0Ooo00O;)Z
    .locals 6

    .line 1
    invoke-virtual {p3}, Lcom/ninja/engine/o0Ooo00O;->OoooO0()I

    .line 2
    .line 3
    .line 4
    move-result v5

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0Oo0Oo;->OooOOOO(JLcom/ninja/engine/o0Ooo00O;II)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public o00000OO()S
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->readShort()S

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/eF;->OooO0o0(S)S

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public o00000Oo(Lcom/ninja/engine/o0Ooo00O;J)J
    .locals 11

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-ltz v2, :cond_c

    .line 6
    .line 7
    iget-object v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 8
    .line 9
    const-wide/16 v3, -0x1

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    return-wide v3

    .line 14
    :cond_0
    iget-wide v5, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 15
    .line 16
    sub-long v7, v5, p2

    .line 17
    .line 18
    cmp-long v9, v7, p2

    .line 19
    .line 20
    if-gez v9, :cond_1

    .line 21
    .line 22
    :goto_0
    cmp-long v0, v5, p2

    .line 23
    .line 24
    if-lez v0, :cond_3

    .line 25
    .line 26
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 27
    .line 28
    iget v0, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 29
    .line 30
    iget v1, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 31
    .line 32
    sub-int/2addr v0, v1

    .line 33
    int-to-long v0, v0

    .line 34
    sub-long/2addr v5, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    :goto_1
    iget v5, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 37
    .line 38
    iget v6, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 39
    .line 40
    sub-int/2addr v5, v6

    .line 41
    int-to-long v5, v5

    .line 42
    add-long/2addr v5, v0

    .line 43
    cmp-long v7, v5, p2

    .line 44
    .line 45
    if-gez v7, :cond_2

    .line 46
    .line 47
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 48
    .line 49
    move-wide v0, v5

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move-wide v5, v0

    .line 52
    :cond_3
    invoke-virtual {p1}, Lcom/ninja/engine/o0Ooo00O;->OoooO0()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    const/4 v1, 0x2

    .line 57
    const/4 v7, 0x0

    .line 58
    if-ne v0, v1, :cond_7

    .line 59
    .line 60
    invoke-virtual {p1, v7}, Lcom/ninja/engine/o0Ooo00O;->OooOOo(I)B

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    const/4 v1, 0x1

    .line 65
    invoke-virtual {p1, v1}, Lcom/ninja/engine/o0Ooo00O;->OooOOo(I)B

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    :goto_2
    iget-wide v7, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 70
    .line 71
    cmp-long v1, v5, v7

    .line 72
    .line 73
    if-gez v1, :cond_b

    .line 74
    .line 75
    iget-object v1, v2, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 76
    .line 77
    iget v7, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 78
    .line 79
    int-to-long v7, v7

    .line 80
    add-long/2addr v7, p2

    .line 81
    sub-long/2addr v7, v5

    .line 82
    long-to-int p2, v7

    .line 83
    iget p3, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 84
    .line 85
    :goto_3
    if-ge p2, p3, :cond_6

    .line 86
    .line 87
    aget-byte v7, v1, p2

    .line 88
    .line 89
    if-eq v7, v0, :cond_5

    .line 90
    .line 91
    if-ne v7, p1, :cond_4

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_4
    add-int/lit8 p2, p2, 0x1

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_5
    :goto_4
    iget p1, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 98
    .line 99
    sub-int/2addr p2, p1

    .line 100
    int-to-long p1, p2

    .line 101
    add-long/2addr p1, v5

    .line 102
    return-wide p1

    .line 103
    :cond_6
    iget p2, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 104
    .line 105
    iget p3, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 106
    .line 107
    sub-int/2addr p2, p3

    .line 108
    int-to-long p2, p2

    .line 109
    add-long/2addr v5, p2

    .line 110
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 111
    .line 112
    move-wide p2, v5

    .line 113
    goto :goto_2

    .line 114
    :cond_7
    invoke-virtual {p1}, Lcom/ninja/engine/o0Ooo00O;->OooOoo0()[B

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    :goto_5
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 119
    .line 120
    cmp-long v8, v5, v0

    .line 121
    .line 122
    if-gez v8, :cond_b

    .line 123
    .line 124
    iget-object v0, v2, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 125
    .line 126
    iget v1, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 127
    .line 128
    int-to-long v8, v1

    .line 129
    add-long/2addr v8, p2

    .line 130
    sub-long/2addr v8, v5

    .line 131
    long-to-int p2, v8

    .line 132
    iget p3, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 133
    .line 134
    :goto_6
    if-ge p2, p3, :cond_a

    .line 135
    .line 136
    aget-byte v1, v0, p2

    .line 137
    .line 138
    array-length v8, p1

    .line 139
    const/4 v9, 0x0

    .line 140
    :goto_7
    if-ge v9, v8, :cond_9

    .line 141
    .line 142
    aget-byte v10, p1, v9

    .line 143
    .line 144
    if-ne v1, v10, :cond_8

    .line 145
    .line 146
    goto :goto_4

    .line 147
    :cond_8
    add-int/lit8 v9, v9, 0x1

    .line 148
    .line 149
    goto :goto_7

    .line 150
    :cond_9
    add-int/lit8 p2, p2, 0x1

    .line 151
    .line 152
    goto :goto_6

    .line 153
    :cond_a
    iget p2, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 154
    .line 155
    iget p3, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 156
    .line 157
    sub-int/2addr p2, p3

    .line 158
    int-to-long p2, p2

    .line 159
    add-long/2addr v5, p2

    .line 160
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 161
    .line 162
    move-wide p2, v5

    .line 163
    goto :goto_5

    .line 164
    :cond_b
    return-wide v3

    .line 165
    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 166
    .line 167
    const-string p2, "fromIndex < 0"

    .line 168
    .line 169
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    throw p1
.end method

.method public o00000o0()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->readLong()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/eF;->OooO0Oo(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public o00000oO(Lcom/ninja/engine/o0Ooo00O;)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->o00000Oo(Lcom/ninja/engine/o0Ooo00O;J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final o00000oo()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final o0000O(I)Lcom/ninja/engine/o0Ooo00O;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/ninja/engine/o0Ooo00O;->OooOo:Lcom/ninja/engine/o0Ooo00O;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance v0, Lcom/ninja/engine/Fp;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/Fp;-><init>(Lcom/ninja/engine/o0Oo0Oo;I)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public o0000O0(J)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    cmp-long v2, v0, p1

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public o0000O00()Lcom/ninja/engine/o0Oo0o0O;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/Nf;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/Nf;-><init>(Lcom/ninja/engine/o0Oo0o0O;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/ninja/engine/Eb;->OooO0Oo(Lcom/ninja/engine/du;)Lcom/ninja/engine/o0Oo0o0O;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public bridge synthetic o0000O0O(J)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0O(J)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o0000OO()J
    .locals 15

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_9

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    move-wide v4, v2

    .line 11
    const/4 v1, 0x0

    .line 12
    :cond_0
    iget-object v6, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 13
    .line 14
    iget-object v7, v6, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 15
    .line 16
    iget v8, v6, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 17
    .line 18
    iget v9, v6, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 19
    .line 20
    :goto_0
    if-ge v8, v9, :cond_6

    .line 21
    .line 22
    aget-byte v10, v7, v8

    .line 23
    .line 24
    const/16 v11, 0x30

    .line 25
    .line 26
    if-lt v10, v11, :cond_1

    .line 27
    .line 28
    const/16 v11, 0x39

    .line 29
    .line 30
    if-gt v10, v11, :cond_1

    .line 31
    .line 32
    add-int/lit8 v11, v10, -0x30

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/16 v11, 0x61

    .line 36
    .line 37
    if-lt v10, v11, :cond_2

    .line 38
    .line 39
    const/16 v11, 0x66

    .line 40
    .line 41
    if-gt v10, v11, :cond_2

    .line 42
    .line 43
    add-int/lit8 v11, v10, -0x57

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const/16 v11, 0x41

    .line 47
    .line 48
    if-lt v10, v11, :cond_4

    .line 49
    .line 50
    const/16 v11, 0x46

    .line 51
    .line 52
    if-gt v10, v11, :cond_4

    .line 53
    .line 54
    add-int/lit8 v11, v10, -0x37

    .line 55
    .line 56
    :goto_1
    const-wide/high16 v12, -0x1000000000000000L    # -3.105036184601418E231

    .line 57
    .line 58
    and-long/2addr v12, v4

    .line 59
    cmp-long v14, v12, v2

    .line 60
    .line 61
    if-nez v14, :cond_3

    .line 62
    .line 63
    const/4 v10, 0x4

    .line 64
    shl-long/2addr v4, v10

    .line 65
    int-to-long v10, v11

    .line 66
    or-long/2addr v4, v10

    .line 67
    add-int/lit8 v8, v8, 0x1

    .line 68
    .line 69
    add-int/lit8 v0, v0, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    new-instance v0, Lcom/ninja/engine/o0Oo0Oo;

    .line 73
    .line 74
    invoke-direct {v0}, Lcom/ninja/engine/o0Oo0Oo;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v4, v5}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0o(J)Lcom/ninja/engine/o0Oo0Oo;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0, v10}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    new-instance v1, Ljava/lang/NumberFormatException;

    .line 86
    .line 87
    new-instance v2, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v3, "Number too large: "

    .line 93
    .line 94
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->o000000()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-direct {v1, v0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw v1

    .line 112
    :cond_4
    if-eqz v0, :cond_5

    .line 113
    .line 114
    const/4 v1, 0x1

    .line 115
    goto :goto_2

    .line 116
    :cond_5
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 117
    .line 118
    new-instance v1, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    const-string v2, "Expected leading [0-9a-fA-F] character but was 0x"

    .line 124
    .line 125
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-static {v10}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-direct {v0, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v0

    .line 143
    :cond_6
    :goto_2
    if-ne v8, v9, :cond_7

    .line 144
    .line 145
    invoke-virtual {v6}, Lcom/ninja/engine/Bp;->OooO0O0()Lcom/ninja/engine/Bp;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    iput-object v7, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 150
    .line 151
    invoke-static {v6}, Lcom/ninja/engine/Ep;->OooO00o(Lcom/ninja/engine/Bp;)V

    .line 152
    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_7
    iput v8, v6, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 156
    .line 157
    :goto_3
    if-nez v1, :cond_8

    .line 158
    .line 159
    iget-object v6, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 160
    .line 161
    if-nez v6, :cond_0

    .line 162
    .line 163
    :cond_8
    iget-wide v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 164
    .line 165
    int-to-long v6, v0

    .line 166
    sub-long/2addr v1, v6

    .line 167
    iput-wide v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 168
    .line 169
    return-wide v4

    .line 170
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 171
    .line 172
    const-string v1, "size == 0"

    .line 173
    .line 174
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    throw v0
.end method

.method public o0000OO0(B)J
    .locals 6

    .line 1
    const-wide/16 v2, 0x0

    .line 2
    .line 3
    const-wide v4, 0x7fffffffffffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move v1, p1

    .line 10
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0oo(BJJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method

.method public o0000OOO()Ljava/io/InputStream;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0Oo0Oo$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0Oo0Oo$OooO0O0;-><init>(Lcom/ninja/engine/o0Oo0Oo;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public o0000OOo(I)Lcom/ninja/engine/Bp;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p1, v0, :cond_3

    .line 3
    .line 4
    const/16 v0, 0x2000

    .line 5
    .line 6
    if-gt p1, v0, :cond_3

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/ninja/engine/Ep;->OooO0O0()Lcom/ninja/engine/Bp;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 17
    .line 18
    iput-object p1, p1, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 19
    .line 20
    iput-object p1, p1, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_0
    iget-object v1, v1, Lcom/ninja/engine/Bp;->OooO0oO:Lcom/ninja/engine/Bp;

    .line 24
    .line 25
    iget v2, v1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 26
    .line 27
    add-int/2addr v2, p1

    .line 28
    if-gt v2, v0, :cond_1

    .line 29
    .line 30
    iget-boolean p1, v1, Lcom/ninja/engine/Bp;->OooO0o0:Z

    .line 31
    .line 32
    if-nez p1, :cond_2

    .line 33
    .line 34
    :cond_1
    invoke-static {}, Lcom/ninja/engine/Ep;->OooO0O0()Lcom/ninja/engine/Bp;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {v1, p1}, Lcom/ninja/engine/Bp;->OooO0OO(Lcom/ninja/engine/Bp;)Lcom/ninja/engine/Bp;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    :cond_2
    return-object v1

    .line 43
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 46
    .line 47
    .line 48
    throw p1
.end method

.method public o0000Oo([B)Lcom/ninja/engine/o0Oo0Oo;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    array-length v1, p1

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->o0000OoO([BII)Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string v0, "source == null"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public o0000Oo0(Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/o0Oo0Oo;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lcom/ninja/engine/o0Ooo00O;->Ooooo00(Lcom/ninja/engine/o0Oo0Oo;)V

    .line 4
    .line 5
    .line 6
    return-object p0

    .line 7
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 8
    .line 9
    const-string v0, "byteString == null"

    .line 10
    .line 11
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    throw p1
.end method

.method public o0000OoO([BII)Lcom/ninja/engine/o0Oo0Oo;
    .locals 9

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    int-to-long v1, v0

    .line 5
    int-to-long v3, p2

    .line 6
    int-to-long v7, p3

    .line 7
    move-wide v5, v7

    .line 8
    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/eF;->OooO0O0(JJJ)V

    .line 9
    .line 10
    .line 11
    add-int/2addr p3, p2

    .line 12
    :goto_0
    if-ge p2, p3, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->o0000OOo(I)Lcom/ninja/engine/Bp;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sub-int v1, p3, p2

    .line 20
    .line 21
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 22
    .line 23
    rsub-int v2, v2, 0x2000

    .line 24
    .line 25
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iget-object v2, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 30
    .line 31
    iget v3, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 32
    .line 33
    invoke-static {p1, p2, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 34
    .line 35
    .line 36
    add-int/2addr p2, v1

    .line 37
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 38
    .line 39
    add-int/2addr v2, v1

    .line 40
    iput v2, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-wide p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 44
    .line 45
    add-long/2addr p1, v7

    .line 46
    iput-wide p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    const-string p2, "source == null"

    .line 52
    .line 53
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public final o0000Ooo()Lcom/ninja/engine/o0Ooo00O;
    .locals 1

    .line 1
    const-string v0, "SHA-512"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->OooOoo0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo00O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o0000o(I)Lcom/ninja/engine/o0Oo0Oo;
    .locals 7

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->o0000OOo(I)Lcom/ninja/engine/Bp;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    iget-object v2, v1, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 7
    .line 8
    iget v3, v1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 9
    .line 10
    add-int/lit8 v4, v3, 0x1

    .line 11
    .line 12
    ushr-int/lit8 v5, p1, 0x18

    .line 13
    .line 14
    and-int/lit16 v5, v5, 0xff

    .line 15
    .line 16
    int-to-byte v5, v5

    .line 17
    aput-byte v5, v2, v3

    .line 18
    .line 19
    add-int/lit8 v5, v3, 0x2

    .line 20
    .line 21
    ushr-int/lit8 v6, p1, 0x10

    .line 22
    .line 23
    and-int/lit16 v6, v6, 0xff

    .line 24
    .line 25
    int-to-byte v6, v6

    .line 26
    aput-byte v6, v2, v4

    .line 27
    .line 28
    add-int/lit8 v4, v3, 0x3

    .line 29
    .line 30
    ushr-int/lit8 v6, p1, 0x8

    .line 31
    .line 32
    and-int/lit16 v6, v6, 0xff

    .line 33
    .line 34
    int-to-byte v6, v6

    .line 35
    aput-byte v6, v2, v5

    .line 36
    .line 37
    add-int/2addr v3, v0

    .line 38
    and-int/lit16 p1, p1, 0xff

    .line 39
    .line 40
    int-to-byte p1, p1

    .line 41
    aput-byte p1, v2, v4

    .line 42
    .line 43
    iput v3, v1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 44
    .line 45
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 46
    .line 47
    const-wide/16 v2, 0x4

    .line 48
    .line 49
    add-long/2addr v0, v2

    .line 50
    iput-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 51
    .line 52
    return-object p0
.end method

.method public o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->o0000OOo(I)Lcom/ninja/engine/Bp;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 7
    .line 8
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 9
    .line 10
    add-int/lit8 v3, v2, 0x1

    .line 11
    .line 12
    iput v3, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 13
    .line 14
    int-to-byte p1, p1

    .line 15
    aput-byte p1, v1, v2

    .line 16
    .line 17
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 18
    .line 19
    const-wide/16 v2, 0x1

    .line 20
    .line 21
    add-long/2addr v0, v2

    .line 22
    iput-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 23
    .line 24
    return-object p0
.end method

.method public o0000o0O(J)Lcom/ninja/engine/o0Oo0Oo;
    .locals 11

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    const/16 p1, 0x30

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const/4 v3, 0x1

    .line 15
    if-gez v2, :cond_2

    .line 16
    .line 17
    neg-long p1, p1

    .line 18
    cmp-long v2, p1, v0

    .line 19
    .line 20
    if-gez v2, :cond_1

    .line 21
    .line 22
    const-string p1, "-9223372036854775808"

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o000Ooo(Ljava/lang/String;)Lcom/ninja/engine/o0Oo0Oo;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_1
    const/4 v2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/4 v2, 0x0

    .line 32
    :goto_0
    const-wide/32 v4, 0x5f5e100

    .line 33
    .line 34
    .line 35
    const-wide/16 v6, 0xa

    .line 36
    .line 37
    cmp-long v8, p1, v4

    .line 38
    .line 39
    if-gez v8, :cond_a

    .line 40
    .line 41
    const-wide/16 v4, 0x2710

    .line 42
    .line 43
    cmp-long v8, p1, v4

    .line 44
    .line 45
    if-gez v8, :cond_6

    .line 46
    .line 47
    const-wide/16 v4, 0x64

    .line 48
    .line 49
    cmp-long v8, p1, v4

    .line 50
    .line 51
    if-gez v8, :cond_4

    .line 52
    .line 53
    cmp-long v4, p1, v6

    .line 54
    .line 55
    if-gez v4, :cond_3

    .line 56
    .line 57
    goto/16 :goto_1

    .line 58
    .line 59
    :cond_3
    const/4 v3, 0x2

    .line 60
    goto/16 :goto_1

    .line 61
    .line 62
    :cond_4
    const-wide/16 v3, 0x3e8

    .line 63
    .line 64
    cmp-long v5, p1, v3

    .line 65
    .line 66
    if-gez v5, :cond_5

    .line 67
    .line 68
    const/4 v3, 0x3

    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :cond_5
    const/4 v3, 0x4

    .line 72
    goto/16 :goto_1

    .line 73
    .line 74
    :cond_6
    const-wide/32 v3, 0xf4240

    .line 75
    .line 76
    .line 77
    cmp-long v5, p1, v3

    .line 78
    .line 79
    if-gez v5, :cond_8

    .line 80
    .line 81
    const-wide/32 v3, 0x186a0

    .line 82
    .line 83
    .line 84
    cmp-long v5, p1, v3

    .line 85
    .line 86
    if-gez v5, :cond_7

    .line 87
    .line 88
    const/4 v3, 0x5

    .line 89
    goto/16 :goto_1

    .line 90
    .line 91
    :cond_7
    const/4 v3, 0x6

    .line 92
    goto/16 :goto_1

    .line 93
    .line 94
    :cond_8
    const-wide/32 v3, 0x989680

    .line 95
    .line 96
    .line 97
    cmp-long v5, p1, v3

    .line 98
    .line 99
    if-gez v5, :cond_9

    .line 100
    .line 101
    const/4 v3, 0x7

    .line 102
    goto/16 :goto_1

    .line 103
    .line 104
    :cond_9
    const/16 v3, 0x8

    .line 105
    .line 106
    goto/16 :goto_1

    .line 107
    .line 108
    :cond_a
    const-wide v3, 0xe8d4a51000L

    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    cmp-long v5, p1, v3

    .line 114
    .line 115
    if-gez v5, :cond_e

    .line 116
    .line 117
    const-wide v3, 0x2540be400L

    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    cmp-long v5, p1, v3

    .line 123
    .line 124
    if-gez v5, :cond_c

    .line 125
    .line 126
    const-wide/32 v3, 0x3b9aca00

    .line 127
    .line 128
    .line 129
    cmp-long v5, p1, v3

    .line 130
    .line 131
    if-gez v5, :cond_b

    .line 132
    .line 133
    const/16 v3, 0x9

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_b
    const/16 v3, 0xa

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_c
    const-wide v3, 0x174876e800L

    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    cmp-long v5, p1, v3

    .line 145
    .line 146
    if-gez v5, :cond_d

    .line 147
    .line 148
    const/16 v3, 0xb

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_d
    const/16 v3, 0xc

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_e
    const-wide v3, 0x38d7ea4c68000L

    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    cmp-long v5, p1, v3

    .line 160
    .line 161
    if-gez v5, :cond_11

    .line 162
    .line 163
    const-wide v3, 0x9184e72a000L

    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    cmp-long v5, p1, v3

    .line 169
    .line 170
    if-gez v5, :cond_f

    .line 171
    .line 172
    const/16 v3, 0xd

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_f
    const-wide v3, 0x5af3107a4000L

    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    cmp-long v5, p1, v3

    .line 181
    .line 182
    if-gez v5, :cond_10

    .line 183
    .line 184
    const/16 v3, 0xe

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_10
    const/16 v3, 0xf

    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_11
    const-wide v3, 0x16345785d8a0000L

    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    cmp-long v5, p1, v3

    .line 196
    .line 197
    if-gez v5, :cond_13

    .line 198
    .line 199
    const-wide v3, 0x2386f26fc10000L

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    cmp-long v5, p1, v3

    .line 205
    .line 206
    if-gez v5, :cond_12

    .line 207
    .line 208
    const/16 v3, 0x10

    .line 209
    .line 210
    goto :goto_1

    .line 211
    :cond_12
    const/16 v3, 0x11

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_13
    const-wide v3, 0xde0b6b3a7640000L

    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    cmp-long v5, p1, v3

    .line 220
    .line 221
    if-gez v5, :cond_14

    .line 222
    .line 223
    const/16 v3, 0x12

    .line 224
    .line 225
    goto :goto_1

    .line 226
    :cond_14
    const/16 v3, 0x13

    .line 227
    .line 228
    :goto_1
    if-eqz v2, :cond_15

    .line 229
    .line 230
    add-int/lit8 v3, v3, 0x1

    .line 231
    .line 232
    :cond_15
    invoke-virtual {p0, v3}, Lcom/ninja/engine/o0Oo0Oo;->o0000OOo(I)Lcom/ninja/engine/Bp;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    iget-object v5, v4, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 237
    .line 238
    iget v8, v4, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 239
    .line 240
    add-int/2addr v8, v3

    .line 241
    :goto_2
    cmp-long v9, p1, v0

    .line 242
    .line 243
    if-eqz v9, :cond_16

    .line 244
    .line 245
    rem-long v9, p1, v6

    .line 246
    .line 247
    long-to-int v10, v9

    .line 248
    add-int/lit8 v8, v8, -0x1

    .line 249
    .line 250
    sget-object v9, Lcom/ninja/engine/o0Oo0Oo;->OooOo0:[B

    .line 251
    .line 252
    aget-byte v9, v9, v10

    .line 253
    .line 254
    aput-byte v9, v5, v8

    .line 255
    .line 256
    div-long/2addr p1, v6

    .line 257
    goto :goto_2

    .line 258
    :cond_16
    if-eqz v2, :cond_17

    .line 259
    .line 260
    add-int/lit8 v8, v8, -0x1

    .line 261
    .line 262
    const/16 p1, 0x2d

    .line 263
    .line 264
    aput-byte p1, v5, v8

    .line 265
    .line 266
    :cond_17
    iget p1, v4, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 267
    .line 268
    add-int/2addr p1, v3

    .line 269
    iput p1, v4, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 270
    .line 271
    iget-wide p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 272
    .line 273
    int-to-long v0, v3

    .line 274
    add-long/2addr p1, v0

    .line 275
    iput-wide p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 276
    .line 277
    return-object p0
.end method

.method public o0000o0o(J)Lcom/ninja/engine/o0Oo0Oo;
    .locals 9

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    const/16 p1, 0x30

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-static {p1, p2}, Ljava/lang/Long;->highestOneBit(J)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-static {v0, v1}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x4

    .line 23
    div-int/2addr v0, v1

    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->o0000OOo(I)Lcom/ninja/engine/Bp;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object v3, v2, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 31
    .line 32
    iget v4, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 33
    .line 34
    add-int v5, v4, v0

    .line 35
    .line 36
    add-int/lit8 v5, v5, -0x1

    .line 37
    .line 38
    :goto_0
    if-lt v5, v4, :cond_1

    .line 39
    .line 40
    sget-object v6, Lcom/ninja/engine/o0Oo0Oo;->OooOo0:[B

    .line 41
    .line 42
    const-wide/16 v7, 0xf

    .line 43
    .line 44
    and-long/2addr v7, p1

    .line 45
    long-to-int v8, v7

    .line 46
    aget-byte v6, v6, v8

    .line 47
    .line 48
    aput-byte v6, v3, v5

    .line 49
    .line 50
    ushr-long/2addr p1, v1

    .line 51
    add-int/lit8 v5, v5, -0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    iget p1, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 55
    .line 56
    add-int/2addr p1, v0

    .line 57
    iput p1, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 58
    .line 59
    iget-wide p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 60
    .line 61
    int-to-long v0, v0

    .line 62
    add-long/2addr p1, v0

    .line 63
    iput-wide p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 64
    .line 65
    return-object p0
.end method

.method public bridge synthetic o0000oO(J)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0000oOO(J)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o0000oO0(I)Lcom/ninja/engine/o0Oo0Oo;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/eF;->OooO0OO(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public o0000oOO(J)Lcom/ninja/engine/o0Oo0Oo;
    .locals 11

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->o0000OOo(I)Lcom/ninja/engine/Bp;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, v1, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 8
    .line 9
    iget v3, v1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 10
    .line 11
    add-int/lit8 v4, v3, 0x1

    .line 12
    .line 13
    const/16 v5, 0x38

    .line 14
    .line 15
    ushr-long v5, p1, v5

    .line 16
    .line 17
    const-wide/16 v7, 0xff

    .line 18
    .line 19
    and-long/2addr v5, v7

    .line 20
    long-to-int v6, v5

    .line 21
    int-to-byte v5, v6

    .line 22
    aput-byte v5, v2, v3

    .line 23
    .line 24
    add-int/lit8 v5, v3, 0x2

    .line 25
    .line 26
    const/16 v6, 0x30

    .line 27
    .line 28
    ushr-long v9, p1, v6

    .line 29
    .line 30
    and-long/2addr v9, v7

    .line 31
    long-to-int v6, v9

    .line 32
    int-to-byte v6, v6

    .line 33
    aput-byte v6, v2, v4

    .line 34
    .line 35
    add-int/lit8 v4, v3, 0x3

    .line 36
    .line 37
    const/16 v6, 0x28

    .line 38
    .line 39
    ushr-long v9, p1, v6

    .line 40
    .line 41
    and-long/2addr v9, v7

    .line 42
    long-to-int v6, v9

    .line 43
    int-to-byte v6, v6

    .line 44
    aput-byte v6, v2, v5

    .line 45
    .line 46
    add-int/lit8 v5, v3, 0x4

    .line 47
    .line 48
    const/16 v6, 0x20

    .line 49
    .line 50
    ushr-long v9, p1, v6

    .line 51
    .line 52
    and-long/2addr v9, v7

    .line 53
    long-to-int v6, v9

    .line 54
    int-to-byte v6, v6

    .line 55
    aput-byte v6, v2, v4

    .line 56
    .line 57
    add-int/lit8 v4, v3, 0x5

    .line 58
    .line 59
    const/16 v6, 0x18

    .line 60
    .line 61
    ushr-long v9, p1, v6

    .line 62
    .line 63
    and-long/2addr v9, v7

    .line 64
    long-to-int v6, v9

    .line 65
    int-to-byte v6, v6

    .line 66
    aput-byte v6, v2, v5

    .line 67
    .line 68
    add-int/lit8 v5, v3, 0x6

    .line 69
    .line 70
    const/16 v6, 0x10

    .line 71
    .line 72
    ushr-long v9, p1, v6

    .line 73
    .line 74
    and-long/2addr v9, v7

    .line 75
    long-to-int v6, v9

    .line 76
    int-to-byte v6, v6

    .line 77
    aput-byte v6, v2, v4

    .line 78
    .line 79
    add-int/lit8 v4, v3, 0x7

    .line 80
    .line 81
    ushr-long v9, p1, v0

    .line 82
    .line 83
    and-long/2addr v9, v7

    .line 84
    long-to-int v6, v9

    .line 85
    int-to-byte v6, v6

    .line 86
    aput-byte v6, v2, v5

    .line 87
    .line 88
    add-int/2addr v3, v0

    .line 89
    and-long/2addr p1, v7

    .line 90
    long-to-int p2, p1

    .line 91
    int-to-byte p1, p2

    .line 92
    aput-byte p1, v2, v4

    .line 93
    .line 94
    iput v3, v1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 95
    .line 96
    iget-wide p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 97
    .line 98
    const-wide/16 v0, 0x8

    .line 99
    .line 100
    add-long/2addr p1, v0

    .line 101
    iput-wide p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 102
    .line 103
    return-object p0
.end method

.method public o0000oOo(J)Lcom/ninja/engine/o0Oo0Oo;
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/eF;->OooO0Oo(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0000oOO(J)Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public bridge synthetic o0000oo(Ljava/lang/String;IILjava/nio/charset/Charset;)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o0Oo0Oo;->o000(Ljava/lang/String;IILjava/nio/charset/Charset;)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o0000oo0(I)Lcom/ninja/engine/o0Oo0Oo;
    .locals 6

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->o0000OOo(I)Lcom/ninja/engine/Bp;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    iget-object v2, v1, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 7
    .line 8
    iget v3, v1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 9
    .line 10
    add-int/lit8 v4, v3, 0x1

    .line 11
    .line 12
    ushr-int/lit8 v5, p1, 0x8

    .line 13
    .line 14
    and-int/lit16 v5, v5, 0xff

    .line 15
    .line 16
    int-to-byte v5, v5

    .line 17
    aput-byte v5, v2, v3

    .line 18
    .line 19
    add-int/2addr v3, v0

    .line 20
    and-int/lit16 p1, p1, 0xff

    .line 21
    .line 22
    int-to-byte p1, p1

    .line 23
    aput-byte p1, v2, v4

    .line 24
    .line 25
    iput v3, v1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 26
    .line 27
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 28
    .line 29
    const-wide/16 v2, 0x2

    .line 30
    .line 31
    add-long/2addr v0, v2

    .line 32
    iput-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 33
    .line 34
    return-object p0
.end method

.method public o0000ooO(I)Lcom/ninja/engine/o0Oo0Oo;
    .locals 0

    .line 1
    int-to-short p1, p1

    .line 2
    invoke-static {p1}, Lcom/ninja/engine/eF;->OooO0o0(S)S

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000oo0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public o000O000(Ljava/lang/String;Ljava/nio/charset/Charset;)Lcom/ninja/engine/o0Oo0Oo;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, p1, v1, v0, p2}, Lcom/ninja/engine/o0Oo0Oo;->o000(Ljava/lang/String;IILjava/nio/charset/Charset;)Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public o000O0O(Ljava/lang/String;II)Lcom/ninja/engine/o0Oo0Oo;
    .locals 7

    if-eqz p1, :cond_d

    if-ltz p2, :cond_c

    if-lt p3, p2, :cond_b

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-gt p3, v0, :cond_a

    :goto_0
    if-ge p2, p3, :cond_9

    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x80

    if-ge v0, v1, :cond_2

    const/4 v2, 0x1

    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0Oo0Oo;->o0000OOo(I)Lcom/ninja/engine/Bp;

    move-result-object v2

    iget-object v3, v2, Lcom/ninja/engine/Bp;->OooO00o:[B

    iget v4, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    sub-int/2addr v4, p2

    rsub-int v5, v4, 0x2000

    invoke-static {p3, v5}, Ljava/lang/Math;->min(II)I

    move-result v5

    add-int/lit8 v6, p2, 0x1

    add-int/2addr p2, v4

    int-to-byte v0, v0

    aput-byte v0, v3, p2

    :goto_1
    if-ge v6, v5, :cond_1

    invoke-virtual {p1, v6}, Ljava/lang/String;->charAt(I)C

    move-result p2

    if-lt p2, v1, :cond_0

    goto :goto_2

    :cond_0
    add-int/lit8 v0, v6, 0x1

    add-int/2addr v6, v4

    int-to-byte p2, p2

    aput-byte p2, v3, v6

    move v6, v0

    goto :goto_1

    :cond_1
    :goto_2
    add-int/2addr v4, v6

    iget p2, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    sub-int/2addr v4, p2

    add-int/2addr p2, v4

    iput p2, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    int-to-long v2, v4

    add-long/2addr v0, v2

    iput-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    move p2, v6

    goto :goto_0

    :cond_2
    const/16 v2, 0x800

    if-ge v0, v2, :cond_3

    shr-int/lit8 v2, v0, 0x6

    or-int/lit16 v2, v2, 0xc0

    :goto_3
    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    and-int/lit8 v0, v0, 0x3f

    or-int/2addr v0, v1

    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_3
    const v2, 0xd800

    const/16 v3, 0x3f

    if-lt v0, v2, :cond_8

    const v2, 0xdfff

    if-le v0, v2, :cond_4

    goto :goto_6

    :cond_4
    add-int/lit8 v4, p2, 0x1

    if-ge v4, p3, :cond_5

    invoke-virtual {p1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v5

    goto :goto_4

    :cond_5
    const/4 v5, 0x0

    :goto_4
    const v6, 0xdbff

    if-gt v0, v6, :cond_7

    const v6, 0xdc00

    if-lt v5, v6, :cond_7

    if-le v5, v2, :cond_6

    goto :goto_5

    :cond_6
    const v2, -0xd801

    and-int/2addr v0, v2

    shl-int/lit8 v0, v0, 0xa

    const v2, -0xdc01

    and-int/2addr v2, v5

    or-int/2addr v0, v2

    const/high16 v2, 0x10000

    add-int/2addr v0, v2

    shr-int/lit8 v2, v0, 0x12

    or-int/lit16 v2, v2, 0xf0

    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    shr-int/lit8 v2, v0, 0xc

    and-int/2addr v2, v3

    or-int/2addr v2, v1

    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    shr-int/lit8 v2, v0, 0x6

    and-int/2addr v2, v3

    or-int/2addr v2, v1

    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    and-int/2addr v0, v3

    or-int/2addr v0, v1

    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    add-int/lit8 p2, p2, 0x2

    goto/16 :goto_0

    :cond_7
    :goto_5
    invoke-virtual {p0, v3}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    move p2, v4

    goto/16 :goto_0

    :cond_8
    :goto_6
    shr-int/lit8 v2, v0, 0xc

    or-int/lit16 v2, v2, 0xe0

    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    shr-int/lit8 v2, v0, 0x6

    and-int/2addr v2, v3

    or-int/2addr v2, v1

    goto :goto_3

    :cond_9
    return-object p0

    :cond_a
    new-instance p2, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "endIndex > string.length: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, " > "

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "endIndex < beginIndex: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, " < "

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "beginIndex < 0: "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_d
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "string == null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final o000O0o(Ljava/io/OutputStream;J)Lcom/ninja/engine/o0Oo0Oo;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    move-wide v4, p2

    .line 8
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/eF;->OooO0O0(JJJ)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 12
    .line 13
    :cond_0
    :goto_0
    const-wide/16 v1, 0x0

    .line 14
    .line 15
    cmp-long v3, p2, v1

    .line 16
    .line 17
    if-lez v3, :cond_1

    .line 18
    .line 19
    iget v1, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 20
    .line 21
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 22
    .line 23
    sub-int/2addr v1, v2

    .line 24
    int-to-long v1, v1

    .line 25
    invoke-static {p2, p3, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 26
    .line 27
    .line 28
    move-result-wide v1

    .line 29
    long-to-int v2, v1

    .line 30
    iget-object v1, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 31
    .line 32
    iget v3, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 33
    .line 34
    invoke-virtual {p1, v1, v3, v2}, Ljava/io/OutputStream;->write([BII)V

    .line 35
    .line 36
    .line 37
    iget v1, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 38
    .line 39
    add-int/2addr v1, v2

    .line 40
    iput v1, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 41
    .line 42
    iget-wide v3, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 43
    .line 44
    int-to-long v5, v2

    .line 45
    sub-long/2addr v3, v5

    .line 46
    iput-wide v3, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 47
    .line 48
    sub-long/2addr p2, v5

    .line 49
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 50
    .line 51
    if-ne v1, v2, :cond_0

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/ninja/engine/Bp;->OooO0O0()Lcom/ninja/engine/Bp;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iput-object v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/ninja/engine/Ep;->OooO00o(Lcom/ninja/engine/Bp;)V

    .line 60
    .line 61
    .line 62
    move-object v0, v1

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    return-object p0

    .line 65
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 66
    .line 67
    const-string p2, "out == null"

    .line 68
    .line 69
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p1
.end method

.method public o000OO()Ljava/io/OutputStream;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0Oo0Oo$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0Oo0Oo$OooO00o;-><init>(Lcom/ninja/engine/o0Oo0Oo;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public o000Oo0(I)Lcom/ninja/engine/o0Oo0Oo;
    .locals 3

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    if-ge p1, v0, :cond_0

    .line 4
    .line 5
    :goto_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    .line 8
    goto :goto_3

    .line 9
    :cond_0
    const/16 v1, 0x800

    .line 10
    .line 11
    const/16 v2, 0x3f

    .line 12
    .line 13
    if-ge p1, v1, :cond_1

    .line 14
    .line 15
    shr-int/lit8 v1, p1, 0x6

    .line 16
    .line 17
    or-int/lit16 v1, v1, 0xc0

    .line 18
    .line 19
    :goto_1
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 20
    .line 21
    .line 22
    and-int/2addr p1, v2

    .line 23
    or-int/2addr p1, v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/high16 v1, 0x10000

    .line 26
    .line 27
    if-ge p1, v1, :cond_3

    .line 28
    .line 29
    const v1, 0xd800

    .line 30
    .line 31
    .line 32
    if-lt p1, v1, :cond_2

    .line 33
    .line 34
    const v1, 0xdfff

    .line 35
    .line 36
    .line 37
    if-gt p1, v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_2
    shr-int/lit8 v1, p1, 0xc

    .line 44
    .line 45
    or-int/lit16 v1, v1, 0xe0

    .line 46
    .line 47
    :goto_2
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 48
    .line 49
    .line 50
    shr-int/lit8 v1, p1, 0x6

    .line 51
    .line 52
    and-int/2addr v1, v2

    .line 53
    or-int/2addr v1, v0

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const v1, 0x10ffff

    .line 56
    .line 57
    .line 58
    if-gt p1, v1, :cond_4

    .line 59
    .line 60
    shr-int/lit8 v1, p1, 0x12

    .line 61
    .line 62
    or-int/lit16 v1, v1, 0xf0

    .line 63
    .line 64
    invoke-virtual {p0, v1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 65
    .line 66
    .line 67
    shr-int/lit8 v1, p1, 0xc

    .line 68
    .line 69
    and-int/2addr v1, v2

    .line 70
    or-int/2addr v1, v0

    .line 71
    goto :goto_2

    .line 72
    :goto_3
    return-object p0

    .line 73
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 74
    .line 75
    new-instance v1, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v2, "Unexpected code point: "

    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw v0
.end method

.method public final o000OoO(Ljava/io/OutputStream;)Lcom/ninja/engine/o0Oo0Oo;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->o000O0o(Ljava/io/OutputStream;J)Lcom/ninja/engine/o0Oo0Oo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public o000Ooo(Ljava/lang/String;)Lcom/ninja/engine/o0Oo0Oo;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, p1, v1, v0}, Lcom/ninja/engine/o0Oo0Oo;->o000O0O(Ljava/lang/String;II)Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final o000oOoO(Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/o0Ooo00O;
    .locals 1

    .line 1
    const-string v0, "HmacSHA256"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->OoooO0O(Ljava/lang/String;Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/o0Ooo00O;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic o00O0O(Ljava/lang/String;Ljava/nio/charset/Charset;)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o000O000(Ljava/lang/String;Ljava/nio/charset/Charset;)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final o00Oo0(Ljava/io/InputStream;)Lcom/ninja/engine/o0Oo0Oo;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/ninja/engine/o0Oo0Oo;->o00ooo(Ljava/io/InputStream;JZ)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public o00Ooo(J)Z
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    cmp-long v2, v0, p1

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    return p1
.end method

.method public final o00o0O(Ljava/io/InputStream;J)Lcom/ninja/engine/o0Oo0Oo;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/ninja/engine/o0Oo0Oo;->o00ooo(Ljava/io/InputStream;JZ)V

    .line 9
    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v1, "byteCount < 0: "

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1
.end method

.method public o00oO0O(J)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    .line 5
    cmp-long v4, p1, v0

    .line 6
    .line 7
    if-lez v4, :cond_0

    .line 8
    .line 9
    sub-long v0, p1, v2

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0OO(J)B

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const/16 v5, 0xd

    .line 16
    .line 17
    if-ne v4, v5, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->OooOOo0(J)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-wide/16 v0, 0x2

    .line 24
    .line 25
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->skip(J)V

    .line 26
    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->OooOOo0(J)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, v2, v3}, Lcom/ninja/engine/o0Oo0Oo;->skip(J)V

    .line 34
    .line 35
    .line 36
    return-object p1
.end method

.method public final o00oO0o(Lcom/ninja/engine/o0Oo0Oo$OooO0OO;)Lcom/ninja/engine/o0Oo0Oo$OooO0OO;
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/o0Oo0Oo$OooO0OO;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p0, p1, Lcom/ninja/engine/o0Oo0Oo$OooO0OO;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p1, Lcom/ninja/engine/o0Oo0Oo$OooO0OO;->OooOo00:Z

    .line 9
    .line 10
    return-object p1

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    const-string v0, "already attached to a buffer"

    .line 14
    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public final o00ooo(Ljava/io/InputStream;JZ)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    :goto_0
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    cmp-long v2, p2, v0

    .line 6
    .line 7
    if-gtz v2, :cond_1

    .line 8
    .line 9
    if-eqz p4, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_1
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->o0000OOo(I)Lcom/ninja/engine/Bp;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget v1, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 19
    .line 20
    rsub-int v1, v1, 0x2000

    .line 21
    .line 22
    int-to-long v1, v1

    .line 23
    invoke-static {p2, p3, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 24
    .line 25
    .line 26
    move-result-wide v1

    .line 27
    long-to-int v2, v1

    .line 28
    iget-object v1, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 29
    .line 30
    iget v3, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 31
    .line 32
    invoke-virtual {p1, v1, v3, v2}, Ljava/io/InputStream;->read([BII)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/4 v2, -0x1

    .line 37
    if-ne v1, v2, :cond_3

    .line 38
    .line 39
    if-eqz p4, :cond_2

    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    new-instance p1, Ljava/io/EOFException;

    .line 43
    .line 44
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 45
    .line 46
    .line 47
    throw p1

    .line 48
    :cond_3
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 49
    .line 50
    add-int/2addr v2, v1

    .line 51
    iput v2, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 52
    .line 53
    iget-wide v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 54
    .line 55
    int-to-long v0, v1

    .line 56
    add-long/2addr v2, v0

    .line 57
    iput-wide v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 58
    .line 59
    sub-long/2addr p2, v0

    .line 60
    goto :goto_0

    .line 61
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 62
    .line 63
    const-string p2, "in == null"

    .line 64
    .line 65
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p1
.end method

.method public o0O0O00(J)[B
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    move-wide v4, p1

    .line 6
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/eF;->OooO0O0(JJJ)V

    .line 7
    .line 8
    .line 9
    const-wide/32 v0, 0x7fffffff

    .line 10
    .line 11
    .line 12
    cmp-long v2, p1, v0

    .line 13
    .line 14
    if-gtz v2, :cond_0

    .line 15
    .line 16
    long-to-int p2, p1

    .line 17
    new-array p1, p2, [B

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->readFully([B)V

    .line 20
    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v2, "byteCount > Integer.MAX_VALUE: "

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0
.end method

.method public o0OO00O(Lcom/ninja/engine/Ac;Z)I
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget-object v2, v1, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 6
    .line 7
    const/4 v3, -0x2

    .line 8
    if-nez v2, :cond_1

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    return v3

    .line 13
    :cond_0
    sget-object v2, Lcom/ninja/engine/o0Ooo00O;->OooOo:Lcom/ninja/engine/o0Ooo00O;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/util/AbstractList;->indexOf(Ljava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_1
    iget-object v4, v2, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 21
    .line 22
    iget v5, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 23
    .line 24
    iget v6, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 25
    .line 26
    iget-object v0, v0, Lcom/ninja/engine/Ac;->OooOo00:[I

    .line 27
    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v8, -0x1

    .line 30
    move-object v10, v2

    .line 31
    const/4 v9, 0x0

    .line 32
    const/4 v11, -0x1

    .line 33
    :goto_0
    add-int/lit8 v12, v9, 0x1

    .line 34
    .line 35
    aget v13, v0, v9

    .line 36
    .line 37
    add-int/lit8 v9, v9, 0x2

    .line 38
    .line 39
    aget v12, v0, v12

    .line 40
    .line 41
    if-eq v12, v8, :cond_2

    .line 42
    .line 43
    move v11, v12

    .line 44
    :cond_2
    if-nez v10, :cond_3

    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_3
    const/4 v12, 0x0

    .line 48
    if-gez v13, :cond_b

    .line 49
    .line 50
    mul-int/lit8 v13, v13, -0x1

    .line 51
    .line 52
    add-int v14, v9, v13

    .line 53
    .line 54
    :goto_1
    add-int/lit8 v13, v5, 0x1

    .line 55
    .line 56
    aget-byte v5, v4, v5

    .line 57
    .line 58
    and-int/lit16 v5, v5, 0xff

    .line 59
    .line 60
    add-int/lit8 v15, v9, 0x1

    .line 61
    .line 62
    aget v9, v0, v9

    .line 63
    .line 64
    if-eq v5, v9, :cond_4

    .line 65
    .line 66
    return v11

    .line 67
    :cond_4
    if-ne v15, v14, :cond_5

    .line 68
    .line 69
    const/4 v5, 0x1

    .line 70
    goto :goto_2

    .line 71
    :cond_5
    const/4 v5, 0x0

    .line 72
    :goto_2
    if-ne v13, v6, :cond_9

    .line 73
    .line 74
    iget-object v4, v10, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 75
    .line 76
    iget v6, v4, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 77
    .line 78
    iget-object v9, v4, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 79
    .line 80
    iget v10, v4, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 81
    .line 82
    if-ne v4, v2, :cond_8

    .line 83
    .line 84
    if-nez v5, :cond_7

    .line 85
    .line 86
    :goto_3
    if-eqz p2, :cond_6

    .line 87
    .line 88
    return v3

    .line 89
    :cond_6
    return v11

    .line 90
    :cond_7
    move-object v4, v9

    .line 91
    move-object v9, v12

    .line 92
    goto :goto_4

    .line 93
    :cond_8
    move-object/from16 v16, v9

    .line 94
    .line 95
    move-object v9, v4

    .line 96
    move-object/from16 v4, v16

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_9
    move-object v9, v10

    .line 100
    move v10, v6

    .line 101
    move v6, v13

    .line 102
    :goto_4
    if-eqz v5, :cond_a

    .line 103
    .line 104
    aget v5, v0, v15

    .line 105
    .line 106
    move v3, v6

    .line 107
    move v6, v10

    .line 108
    move-object v10, v9

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    move v5, v6

    .line 111
    move v6, v10

    .line 112
    move-object v10, v9

    .line 113
    move v9, v15

    .line 114
    goto :goto_1

    .line 115
    :cond_b
    add-int/lit8 v14, v5, 0x1

    .line 116
    .line 117
    aget-byte v5, v4, v5

    .line 118
    .line 119
    and-int/lit16 v5, v5, 0xff

    .line 120
    .line 121
    add-int v15, v9, v13

    .line 122
    .line 123
    :goto_5
    if-ne v9, v15, :cond_c

    .line 124
    .line 125
    return v11

    .line 126
    :cond_c
    aget v3, v0, v9

    .line 127
    .line 128
    if-ne v5, v3, :cond_10

    .line 129
    .line 130
    add-int/2addr v9, v13

    .line 131
    aget v5, v0, v9

    .line 132
    .line 133
    if-ne v14, v6, :cond_d

    .line 134
    .line 135
    iget-object v10, v10, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 136
    .line 137
    iget v3, v10, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 138
    .line 139
    iget-object v4, v10, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 140
    .line 141
    iget v6, v10, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 142
    .line 143
    if-ne v10, v2, :cond_e

    .line 144
    .line 145
    move-object v10, v12

    .line 146
    goto :goto_6

    .line 147
    :cond_d
    move v3, v14

    .line 148
    :cond_e
    :goto_6
    if-ltz v5, :cond_f

    .line 149
    .line 150
    return v5

    .line 151
    :cond_f
    neg-int v9, v5

    .line 152
    move v5, v3

    .line 153
    const/4 v3, -0x2

    .line 154
    goto :goto_0

    .line 155
    :cond_10
    add-int/lit8 v9, v9, 0x1

    .line 156
    .line 157
    const/4 v3, -0x2

    .line 158
    goto :goto_5
.end method

.method public o0OOO0o()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->readInt()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/eF;->OooO0OO(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public o0Oo0oo()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 16
    .line 17
    iget v2, v1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 18
    .line 19
    iget v1, v1, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 20
    .line 21
    sub-int/2addr v2, v1

    .line 22
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 30
    .line 31
    :goto_0
    iget-object v1, v1, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 32
    .line 33
    iget-object v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 34
    .line 35
    if-eq v1, v2, :cond_1

    .line 36
    .line 37
    iget v2, v1, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 38
    .line 39
    iget v3, v1, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 40
    .line 41
    sub-int/2addr v2, v3

    .line 42
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return-object v0
.end method

.method public bridge synthetic o0OoOo0(J)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0o(J)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0ooOO0(Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/o0Oo0o00;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000Oo0(Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o0ooOOo()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->OoooO(J)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public o0ooOoO(Lcom/ninja/engine/Ac;)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o0Oo0Oo;->o0OO00O(Lcom/ninja/engine/Ac;Z)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/4 v1, -0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    return v1

    .line 10
    :cond_0
    iget-object p1, p1, Lcom/ninja/engine/Ac;->OooOOoo:[Lcom/ninja/engine/o0Ooo00O;

    .line 11
    .line 12
    aget-object p1, p1, v0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/ninja/engine/o0Ooo00O;->OoooO0()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    int-to-long v1, p1

    .line 19
    :try_start_0
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/o0Oo0Oo;->skip(J)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    return v0

    .line 23
    :catch_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method public final oo000o()Lcom/ninja/engine/o0Oo0Oo$OooO0OO;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0Oo0Oo$OooO0OO;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o0Oo0Oo$OooO0OO;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->o00oO0o(Lcom/ninja/engine/o0Oo0Oo$OooO0OO;)Lcom/ninja/engine/o0Oo0Oo$OooO0OO;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final oo0o0Oo()Lcom/ninja/engine/o0Ooo00O;
    .locals 1

    .line 1
    const-string v0, "SHA-1"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0Oo0Oo;->OooOoo0(Ljava/lang/String;)Lcom/ninja/engine/o0Ooo00O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public ooOO()Lcom/ninja/engine/o0Ooo00O;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/o0Ooo00O;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->OooOooO()[B

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/ninja/engine/o0Ooo00O;-><init>([B)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public read(Ljava/nio/ByteBuffer;)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    if-nez v0, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result v1

    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    iget v3, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    sub-int/2addr v2, v3

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    iget-object v2, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    iget v3, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    invoke-virtual {p1, v2, v3, v1}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    iget p1, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    add-int/2addr p1, v1

    iput p1, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    iget-wide v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    int-to-long v4, v1

    sub-long/2addr v2, v4

    iput-wide v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    if-ne p1, v2, :cond_1

    invoke-virtual {v0}, Lcom/ninja/engine/Bp;->OooO0O0()Lcom/ninja/engine/Bp;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    invoke-static {v0}, Lcom/ninja/engine/Ep;->OooO00o(Lcom/ninja/engine/Bp;)V

    :cond_1
    return v1
.end method

.method public read([B)I
    .locals 2

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/ninja/engine/o0Oo0Oo;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 7

    .line 3
    array-length v0, p1

    int-to-long v1, v0

    int-to-long v3, p2

    int-to-long v5, p3

    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/eF;->OooO0O0(JJJ)V

    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    if-nez v0, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    iget v1, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    sub-int/2addr v1, v2

    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    move-result p3

    iget-object v1, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    invoke-static {v1, v2, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget p1, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    add-int/2addr p1, p3

    iput p1, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    iget-wide v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    int-to-long v3, p3

    sub-long/2addr v1, v3

    iput-wide v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    iget p2, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    if-ne p1, p2, :cond_1

    invoke-virtual {v0}, Lcom/ninja/engine/Bp;->OooO0O0()Lcom/ninja/engine/Bp;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    invoke-static {v0}, Lcom/ninja/engine/Ep;->OooO00o(Lcom/ninja/engine/Bp;)V

    :cond_1
    return p3
.end method

.method public readByte()B
    .locals 9

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_1

    .line 8
    .line 9
    iget-object v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 10
    .line 11
    iget v3, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 12
    .line 13
    iget v4, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 14
    .line 15
    iget-object v5, v2, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 16
    .line 17
    add-int/lit8 v6, v3, 0x1

    .line 18
    .line 19
    aget-byte v3, v5, v3

    .line 20
    .line 21
    const-wide/16 v7, 0x1

    .line 22
    .line 23
    sub-long/2addr v0, v7

    .line 24
    iput-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 25
    .line 26
    if-ne v6, v4, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/ninja/engine/Bp;->OooO0O0()Lcom/ninja/engine/Bp;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 33
    .line 34
    invoke-static {v2}, Lcom/ninja/engine/Ep;->OooO00o(Lcom/ninja/engine/Bp;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iput v6, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 39
    .line 40
    :goto_0
    return v3

    .line 41
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string v1, "size == 0"

    .line 44
    .line 45
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v0
.end method

.method public readFully([B)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-ge v0, v1, :cond_1

    .line 4
    .line 5
    array-length v1, p1

    .line 6
    sub-int/2addr v1, v0

    .line 7
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->read([BII)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, -0x1

    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    add-int/2addr v0, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    return-void
.end method

.method public readInt()I
    .locals 12

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v2, 0x4

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-ltz v4, :cond_2

    .line 8
    .line 9
    iget-object v4, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 10
    .line 11
    iget v5, v4, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 12
    .line 13
    iget v6, v4, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 14
    .line 15
    sub-int v7, v6, v5

    .line 16
    .line 17
    const/4 v8, 0x4

    .line 18
    if-ge v7, v8, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->readByte()B

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    and-int/lit16 v0, v0, 0xff

    .line 25
    .line 26
    shl-int/lit8 v0, v0, 0x18

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->readByte()B

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    and-int/lit16 v1, v1, 0xff

    .line 33
    .line 34
    shl-int/lit8 v1, v1, 0x10

    .line 35
    .line 36
    or-int/2addr v0, v1

    .line 37
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->readByte()B

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    and-int/lit16 v1, v1, 0xff

    .line 42
    .line 43
    shl-int/lit8 v1, v1, 0x8

    .line 44
    .line 45
    or-int/2addr v0, v1

    .line 46
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->readByte()B

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    and-int/lit16 v1, v1, 0xff

    .line 51
    .line 52
    or-int/2addr v0, v1

    .line 53
    return v0

    .line 54
    :cond_0
    iget-object v7, v4, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 55
    .line 56
    add-int/lit8 v9, v5, 0x1

    .line 57
    .line 58
    aget-byte v10, v7, v5

    .line 59
    .line 60
    and-int/lit16 v10, v10, 0xff

    .line 61
    .line 62
    shl-int/lit8 v10, v10, 0x18

    .line 63
    .line 64
    add-int/lit8 v11, v5, 0x2

    .line 65
    .line 66
    aget-byte v9, v7, v9

    .line 67
    .line 68
    and-int/lit16 v9, v9, 0xff

    .line 69
    .line 70
    shl-int/lit8 v9, v9, 0x10

    .line 71
    .line 72
    or-int/2addr v9, v10

    .line 73
    add-int/lit8 v10, v5, 0x3

    .line 74
    .line 75
    aget-byte v11, v7, v11

    .line 76
    .line 77
    and-int/lit16 v11, v11, 0xff

    .line 78
    .line 79
    shl-int/lit8 v11, v11, 0x8

    .line 80
    .line 81
    or-int/2addr v9, v11

    .line 82
    add-int/2addr v5, v8

    .line 83
    aget-byte v7, v7, v10

    .line 84
    .line 85
    and-int/lit16 v7, v7, 0xff

    .line 86
    .line 87
    or-int/2addr v7, v9

    .line 88
    sub-long/2addr v0, v2

    .line 89
    iput-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 90
    .line 91
    if-ne v5, v6, :cond_1

    .line 92
    .line 93
    invoke-virtual {v4}, Lcom/ninja/engine/Bp;->OooO0O0()Lcom/ninja/engine/Bp;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iput-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 98
    .line 99
    invoke-static {v4}, Lcom/ninja/engine/Ep;->OooO00o(Lcom/ninja/engine/Bp;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_1
    iput v5, v4, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 104
    .line 105
    :goto_0
    return v7

    .line 106
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 107
    .line 108
    new-instance v1, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v2, "size < 4: "

    .line 114
    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-wide v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 119
    .line 120
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw v0
.end method

.method public readLong()J
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-wide v1, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 4
    .line 5
    const-wide/16 v3, 0x8

    .line 6
    .line 7
    cmp-long v5, v1, v3

    .line 8
    .line 9
    if-ltz v5, :cond_2

    .line 10
    .line 11
    iget-object v5, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 12
    .line 13
    iget v6, v5, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 14
    .line 15
    iget v7, v5, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 16
    .line 17
    sub-int v8, v7, v6

    .line 18
    .line 19
    const/16 v9, 0x20

    .line 20
    .line 21
    const/16 v10, 0x8

    .line 22
    .line 23
    if-ge v8, v10, :cond_0

    .line 24
    .line 25
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/o0Oo0Oo;->readInt()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    int-to-long v1, v1

    .line 30
    const-wide v3, 0xffffffffL

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    and-long/2addr v1, v3

    .line 36
    shl-long/2addr v1, v9

    .line 37
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/o0Oo0Oo;->readInt()I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    int-to-long v5, v5

    .line 42
    and-long/2addr v3, v5

    .line 43
    or-long/2addr v1, v3

    .line 44
    return-wide v1

    .line 45
    :cond_0
    iget-object v8, v5, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 46
    .line 47
    add-int/lit8 v11, v6, 0x1

    .line 48
    .line 49
    aget-byte v12, v8, v6

    .line 50
    .line 51
    int-to-long v12, v12

    .line 52
    const-wide/16 v14, 0xff

    .line 53
    .line 54
    and-long/2addr v12, v14

    .line 55
    const/16 v16, 0x38

    .line 56
    .line 57
    shl-long v12, v12, v16

    .line 58
    .line 59
    add-int/lit8 v16, v6, 0x2

    .line 60
    .line 61
    aget-byte v11, v8, v11

    .line 62
    .line 63
    int-to-long v3, v11

    .line 64
    and-long/2addr v3, v14

    .line 65
    const/16 v11, 0x30

    .line 66
    .line 67
    shl-long/2addr v3, v11

    .line 68
    or-long/2addr v3, v12

    .line 69
    add-int/lit8 v11, v6, 0x3

    .line 70
    .line 71
    aget-byte v12, v8, v16

    .line 72
    .line 73
    int-to-long v12, v12

    .line 74
    and-long/2addr v12, v14

    .line 75
    const/16 v16, 0x28

    .line 76
    .line 77
    shl-long v12, v12, v16

    .line 78
    .line 79
    or-long/2addr v3, v12

    .line 80
    add-int/lit8 v12, v6, 0x4

    .line 81
    .line 82
    aget-byte v11, v8, v11

    .line 83
    .line 84
    int-to-long v10, v11

    .line 85
    and-long/2addr v10, v14

    .line 86
    shl-long v9, v10, v9

    .line 87
    .line 88
    or-long/2addr v3, v9

    .line 89
    add-int/lit8 v9, v6, 0x5

    .line 90
    .line 91
    aget-byte v10, v8, v12

    .line 92
    .line 93
    int-to-long v10, v10

    .line 94
    and-long/2addr v10, v14

    .line 95
    const/16 v12, 0x18

    .line 96
    .line 97
    shl-long/2addr v10, v12

    .line 98
    or-long/2addr v3, v10

    .line 99
    add-int/lit8 v10, v6, 0x6

    .line 100
    .line 101
    aget-byte v9, v8, v9

    .line 102
    .line 103
    int-to-long v11, v9

    .line 104
    and-long/2addr v11, v14

    .line 105
    const/16 v9, 0x10

    .line 106
    .line 107
    shl-long/2addr v11, v9

    .line 108
    or-long/2addr v3, v11

    .line 109
    add-int/lit8 v9, v6, 0x7

    .line 110
    .line 111
    aget-byte v10, v8, v10

    .line 112
    .line 113
    int-to-long v10, v10

    .line 114
    and-long/2addr v10, v14

    .line 115
    const/16 v12, 0x8

    .line 116
    .line 117
    shl-long/2addr v10, v12

    .line 118
    or-long/2addr v3, v10

    .line 119
    add-int/2addr v6, v12

    .line 120
    aget-byte v8, v8, v9

    .line 121
    .line 122
    int-to-long v8, v8

    .line 123
    and-long/2addr v8, v14

    .line 124
    or-long/2addr v3, v8

    .line 125
    const-wide/16 v8, 0x8

    .line 126
    .line 127
    sub-long/2addr v1, v8

    .line 128
    iput-wide v1, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 129
    .line 130
    if-ne v6, v7, :cond_1

    .line 131
    .line 132
    invoke-virtual {v5}, Lcom/ninja/engine/Bp;->OooO0O0()Lcom/ninja/engine/Bp;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    iput-object v1, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 137
    .line 138
    invoke-static {v5}, Lcom/ninja/engine/Ep;->OooO00o(Lcom/ninja/engine/Bp;)V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_1
    iput v6, v5, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 143
    .line 144
    :goto_0
    return-wide v3

    .line 145
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 146
    .line 147
    new-instance v2, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 150
    .line 151
    .line 152
    const-string v3, "size < 8: "

    .line 153
    .line 154
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    iget-wide v3, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 158
    .line 159
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw v1
.end method

.method public readShort()S
    .locals 11

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v2, 0x2

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-ltz v4, :cond_2

    .line 8
    .line 9
    iget-object v4, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 10
    .line 11
    iget v5, v4, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 12
    .line 13
    iget v6, v4, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 14
    .line 15
    sub-int v7, v6, v5

    .line 16
    .line 17
    const/4 v8, 0x2

    .line 18
    if-ge v7, v8, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->readByte()B

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    and-int/lit16 v0, v0, 0xff

    .line 25
    .line 26
    shl-int/lit8 v0, v0, 0x8

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->readByte()B

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    and-int/lit16 v1, v1, 0xff

    .line 33
    .line 34
    or-int/2addr v0, v1

    .line 35
    int-to-short v0, v0

    .line 36
    return v0

    .line 37
    :cond_0
    iget-object v7, v4, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 38
    .line 39
    add-int/lit8 v9, v5, 0x1

    .line 40
    .line 41
    aget-byte v10, v7, v5

    .line 42
    .line 43
    and-int/lit16 v10, v10, 0xff

    .line 44
    .line 45
    shl-int/lit8 v10, v10, 0x8

    .line 46
    .line 47
    add-int/2addr v5, v8

    .line 48
    aget-byte v7, v7, v9

    .line 49
    .line 50
    and-int/lit16 v7, v7, 0xff

    .line 51
    .line 52
    or-int/2addr v7, v10

    .line 53
    sub-long/2addr v0, v2

    .line 54
    iput-wide v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 55
    .line 56
    if-ne v5, v6, :cond_1

    .line 57
    .line 58
    invoke-virtual {v4}, Lcom/ninja/engine/Bp;->OooO0O0()Lcom/ninja/engine/Bp;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 63
    .line 64
    invoke-static {v4}, Lcom/ninja/engine/Ep;->OooO00o(Lcom/ninja/engine/Bp;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    iput v5, v4, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 69
    .line 70
    :goto_0
    int-to-short v0, v7

    .line 71
    return v0

    .line 72
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 73
    .line 74
    new-instance v1, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v2, "size < 2: "

    .line 80
    .line 81
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    iget-wide v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 85
    .line 86
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw v0
.end method

.method public skip(J)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-lez v2, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget v1, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 12
    .line 13
    iget v0, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 14
    .line 15
    sub-int/2addr v1, v0

    .line 16
    int-to-long v0, v1

    .line 17
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    long-to-int v1, v0

    .line 22
    iget-wide v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 23
    .line 24
    int-to-long v4, v1

    .line 25
    sub-long/2addr v2, v4

    .line 26
    iput-wide v2, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 27
    .line 28
    sub-long/2addr p1, v4

    .line 29
    iget-object v0, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 30
    .line 31
    iget v2, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 32
    .line 33
    add-int/2addr v2, v1

    .line 34
    iput v2, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 35
    .line 36
    iget v1, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 37
    .line 38
    if-ne v2, v1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/ninja/engine/Bp;->OooO0O0()Lcom/ninja/engine/Bp;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 45
    .line 46
    invoke-static {v0}, Lcom/ninja/engine/Ep;->OooO00o(Lcom/ninja/engine/Bp;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    new-instance p1, Ljava/io/EOFException;

    .line 51
    .line 52
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_2
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0Oo;->o0000()Lcom/ninja/engine/o0Ooo00O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/o0Ooo00O;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public write(Ljava/nio/ByteBuffer;)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    move v1, v0

    .line 8
    :goto_0
    if-lez v1, :cond_0

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-virtual {p0, v2}, Lcom/ninja/engine/o0Oo0Oo;->o0000OOo(I)Lcom/ninja/engine/Bp;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget v3, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 16
    .line 17
    rsub-int v3, v3, 0x2000

    .line 18
    .line 19
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    iget-object v4, v2, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 24
    .line 25
    iget v5, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 26
    .line 27
    invoke-virtual {p1, v4, v5, v3}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 28
    .line 29
    .line 30
    sub-int/2addr v1, v3

    .line 31
    iget v4, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 32
    .line 33
    add-int/2addr v4, v3

    .line 34
    iput v4, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-wide v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 38
    .line 39
    int-to-long v3, v0

    .line 40
    add-long/2addr v1, v3

    .line 41
    iput-wide v1, p0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 42
    .line 43
    return v0

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 45
    .line 46
    const-string v0, "source == null"

    .line 47
    .line 48
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p1
.end method
