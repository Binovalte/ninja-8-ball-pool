.class public final Lcom/ninja/engine/Oo0OoOO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Oo0OoOO$OooO0O0;,
        Lcom/ninja/engine/Oo0OoOO$OooO00o;,
        Lcom/ninja/engine/Oo0OoOO$OooO0OO;,
        Lcom/ninja/engine/Oo0OoOO$OooO0Oo;
    }
.end annotation


# static fields
.field public static final OooO:I = 0x64

.field public static final OooO0oo:J = 0x7fffffffffffffffL

.field public static final OooOO0:I = 0x66

.field public static final OooOO0O:I = 0x68

.field public static final OooOO0o:J = -0x1L


# instance fields
.field public final OooO00o:I

.field public final OooO0O0:J

.field public final OooO0OO:J

.field public final OooO0Oo:J

.field public final OooO0o:F

.field public final OooO0o0:I

.field public final OooO0oO:J


# direct methods
.method public constructor <init>(JIJIJFJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0O0:J

    .line 5
    .line 6
    iput p3, p0, Lcom/ninja/engine/Oo0OoOO;->OooO00o:I

    .line 7
    .line 8
    iput-wide p7, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0OO:J

    .line 9
    .line 10
    iput-wide p4, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0Oo:J

    .line 11
    .line 12
    iput p6, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0o0:I

    .line 13
    .line 14
    iput p9, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0o:F

    .line 15
    .line 16
    iput-wide p10, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0oO:J

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public OooO(Ljava/lang/String;)Landroid/location/LocationRequest;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/Oo0OoOO;->OooO0oo()Landroid/location/LocationRequest;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO00o(Lcom/ninja/engine/Oo0OoOO;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Landroid/location/LocationRequest;

    .line 17
    .line 18
    return-object p1
.end method

.method public OooO00o()J
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoOooO;
        from = 0x1L
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0Oo:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public OooO0O0()J
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoOooO;
        from = 0x0L
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0O0:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public OooO0OO()J
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoOooO;
        from = 0x0L
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0oO:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public OooO0Oo()I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoOooO;
        from = 0x1L
        to = 0x7fffffffL
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0o0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o()J
    .locals 5
    .annotation build Lcom/ninja/engine/ooOoOooO;
        from = 0x0L
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0OO:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    iget-wide v0, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0O0:J

    .line 10
    .line 11
    :cond_0
    return-wide v0
.end method

.method public OooO0o0()F
    .locals 1
    .annotation build Lcom/ninja/engine/oo000OO;
        from = 0.0
        to = 3.4028234663852886E38
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0o:F

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Oo0OoOO;->OooO00o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oo()Landroid/location/LocationRequest;
    .locals 1
    .annotation build Lcom/ninja/engine/am;
        value = 0x1f
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/Oo0OoOO$OooO0O0;->OooO00o(Lcom/ninja/engine/Oo0OoOO;)Landroid/location/LocationRequest;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/ninja/engine/Oo0OoOO;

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
    check-cast p1, Lcom/ninja/engine/Oo0OoOO;

    .line 12
    .line 13
    iget v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO00o:I

    .line 14
    .line 15
    iget v3, p1, Lcom/ninja/engine/Oo0OoOO;->OooO00o:I

    .line 16
    .line 17
    if-ne v1, v3, :cond_2

    .line 18
    .line 19
    iget-wide v3, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0O0:J

    .line 20
    .line 21
    iget-wide v5, p1, Lcom/ninja/engine/Oo0OoOO;->OooO0O0:J

    .line 22
    .line 23
    cmp-long v1, v3, v5

    .line 24
    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    iget-wide v3, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0OO:J

    .line 28
    .line 29
    iget-wide v5, p1, Lcom/ninja/engine/Oo0OoOO;->OooO0OO:J

    .line 30
    .line 31
    cmp-long v1, v3, v5

    .line 32
    .line 33
    if-nez v1, :cond_2

    .line 34
    .line 35
    iget-wide v3, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0Oo:J

    .line 36
    .line 37
    iget-wide v5, p1, Lcom/ninja/engine/Oo0OoOO;->OooO0Oo:J

    .line 38
    .line 39
    cmp-long v1, v3, v5

    .line 40
    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    iget v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0o0:I

    .line 44
    .line 45
    iget v3, p1, Lcom/ninja/engine/Oo0OoOO;->OooO0o0:I

    .line 46
    .line 47
    if-ne v1, v3, :cond_2

    .line 48
    .line 49
    iget v1, p1, Lcom/ninja/engine/Oo0OoOO;->OooO0o:F

    .line 50
    .line 51
    iget v3, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0o:F

    .line 52
    .line 53
    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_2

    .line 58
    .line 59
    iget-wide v3, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0oO:J

    .line 60
    .line 61
    iget-wide v5, p1, Lcom/ninja/engine/Oo0OoOO;->OooO0oO:J

    .line 62
    .line 63
    cmp-long p1, v3, v5

    .line 64
    .line 65
    if-nez p1, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const/4 v0, 0x0

    .line 69
    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 6

    .line 1
    iget v0, p0, Lcom/ninja/engine/Oo0OoOO;->OooO00o:I

    .line 2
    .line 3
    mul-int/lit8 v0, v0, 0x1f

    .line 4
    .line 5
    iget-wide v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0O0:J

    .line 6
    .line 7
    const/16 v3, 0x20

    .line 8
    .line 9
    ushr-long v4, v1, v3

    .line 10
    .line 11
    xor-long/2addr v1, v4

    .line 12
    long-to-int v2, v1

    .line 13
    add-int/2addr v0, v2

    .line 14
    mul-int/lit8 v0, v0, 0x1f

    .line 15
    .line 16
    iget-wide v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0OO:J

    .line 17
    .line 18
    ushr-long v3, v1, v3

    .line 19
    .line 20
    xor-long/2addr v1, v3

    .line 21
    long-to-int v2, v1

    .line 22
    add-int/2addr v0, v2

    .line 23
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 6
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Request["

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-wide v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0O0:J

    .line 12
    .line 13
    const-wide v3, 0x7fffffffffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    cmp-long v5, v1, v3

    .line 19
    .line 20
    if-eqz v5, :cond_3

    .line 21
    .line 22
    const-string v1, "@"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-wide v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0O0:J

    .line 28
    .line 29
    invoke-static {v1, v2, v0}, Lcom/ninja/engine/Gz;->OooO0o0(JLjava/lang/StringBuilder;)V

    .line 30
    .line 31
    .line 32
    iget v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO00o:I

    .line 33
    .line 34
    const/16 v2, 0x64

    .line 35
    .line 36
    if-eq v1, v2, :cond_2

    .line 37
    .line 38
    const/16 v2, 0x66

    .line 39
    .line 40
    if-eq v1, v2, :cond_1

    .line 41
    .line 42
    const/16 v2, 0x68

    .line 43
    .line 44
    if-eq v1, v2, :cond_0

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    const-string v1, " LOW_POWER"

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const-string v1, " BALANCED"

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const-string v1, " HIGH_ACCURACY"

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    const-string v1, "PASSIVE"

    .line 57
    .line 58
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    :goto_1
    iget-wide v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0Oo:J

    .line 62
    .line 63
    cmp-long v5, v1, v3

    .line 64
    .line 65
    if-eqz v5, :cond_4

    .line 66
    .line 67
    const-string v1, ", duration="

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-wide v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0Oo:J

    .line 73
    .line 74
    invoke-static {v1, v2, v0}, Lcom/ninja/engine/Gz;->OooO0o0(JLjava/lang/StringBuilder;)V

    .line 75
    .line 76
    .line 77
    :cond_4
    iget v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0o0:I

    .line 78
    .line 79
    const v2, 0x7fffffff

    .line 80
    .line 81
    .line 82
    if-eq v1, v2, :cond_5

    .line 83
    .line 84
    const-string v1, ", maxUpdates="

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    iget v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0o0:I

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    :cond_5
    iget-wide v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0OO:J

    .line 95
    .line 96
    const-wide/16 v3, -0x1

    .line 97
    .line 98
    cmp-long v5, v1, v3

    .line 99
    .line 100
    if-eqz v5, :cond_6

    .line 101
    .line 102
    iget-wide v3, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0O0:J

    .line 103
    .line 104
    cmp-long v5, v1, v3

    .line 105
    .line 106
    if-gez v5, :cond_6

    .line 107
    .line 108
    const-string v1, ", minUpdateInterval="

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    iget-wide v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0OO:J

    .line 114
    .line 115
    invoke-static {v1, v2, v0}, Lcom/ninja/engine/Gz;->OooO0o0(JLjava/lang/StringBuilder;)V

    .line 116
    .line 117
    .line 118
    :cond_6
    iget v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0o:F

    .line 119
    .line 120
    float-to-double v1, v1

    .line 121
    const-wide/16 v3, 0x0

    .line 122
    .line 123
    cmpl-double v5, v1, v3

    .line 124
    .line 125
    if-lez v5, :cond_7

    .line 126
    .line 127
    const-string v1, ", minUpdateDistance="

    .line 128
    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    iget v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0o:F

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    :cond_7
    iget-wide v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0oO:J

    .line 138
    .line 139
    const-wide/16 v3, 0x2

    .line 140
    .line 141
    div-long/2addr v1, v3

    .line 142
    iget-wide v3, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0O0:J

    .line 143
    .line 144
    cmp-long v5, v1, v3

    .line 145
    .line 146
    if-lez v5, :cond_8

    .line 147
    .line 148
    const-string v1, ", maxUpdateDelay="

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    iget-wide v1, p0, Lcom/ninja/engine/Oo0OoOO;->OooO0oO:J

    .line 154
    .line 155
    invoke-static {v1, v2, v0}, Lcom/ninja/engine/Gz;->OooO0o0(JLjava/lang/StringBuilder;)V

    .line 156
    .line 157
    .line 158
    :cond_8
    const/16 v1, 0x5d

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    return-object v0
.end method
