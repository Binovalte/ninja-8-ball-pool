.class public Lcom/ninja/engine/oO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oO0o$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO:Ljava/lang/String; = "TransitionLayout"


# instance fields
.field public OooO00o:Z

.field public OooO0O0:Ljava/lang/String;

.field public OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

.field public OooO0Oo:I

.field public OooO0o:Ljava/lang/String;

.field public OooO0o0:F

.field public OooO0oO:Z

.field public OooO0oo:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0o;Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ninja/engine/oO0o;->OooO00o:Z

    iget-object v0, p1, Lcom/ninja/engine/oO0o;->OooO0O0:Ljava/lang/String;

    iput-object v0, p0, Lcom/ninja/engine/oO0o;->OooO0O0:Ljava/lang/String;

    iget-object p1, p1, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    iput-object p1, p0, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    invoke-virtual {p0, p2}, Lcom/ninja/engine/oO0o;->OooOOO0(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/ninja/engine/oO0o$OooO00o;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ninja/engine/oO0o;->OooO00o:Z

    iput-object p1, p0, Lcom/ninja/engine/oO0o;->OooO0O0:Ljava/lang/String;

    iput-object p2, p0, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/ninja/engine/oO0o$OooO00o;Ljava/lang/Object;Z)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oO0o;->OooO0O0:Ljava/lang/String;

    iput-object p2, p0, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    iput-boolean p4, p0, Lcom/ninja/engine/oO0o;->OooO00o:Z

    invoke-virtual {p0, p3}, Lcom/ninja/engine/oO0o;->OooOOO0(Ljava/lang/Object;)V

    return-void
.end method

.method public static OooO00o(I)I
    .locals 1

    .line 1
    shr-int/lit8 v0, p0, 0x1f

    .line 2
    .line 3
    not-int v0, v0

    .line 4
    and-int/2addr p0, v0

    .line 5
    add-int/lit16 p0, p0, -0xff

    .line 6
    .line 7
    shr-int/lit8 v0, p0, 0x1f

    .line 8
    .line 9
    and-int/2addr p0, v0

    .line 10
    add-int/lit16 p0, p0, 0xff

    .line 11
    .line 12
    return p0
.end method

.method public static OooO0o(FFF)I
    .locals 5

    .line 1
    const/high16 v0, 0x40c00000    # 6.0f

    .line 2
    .line 3
    mul-float p0, p0, v0

    .line 4
    .line 5
    float-to-int v0, p0

    .line 6
    int-to-float v1, v0

    .line 7
    sub-float/2addr p0, v1

    .line 8
    const/high16 v1, 0x437f0000    # 255.0f

    .line 9
    .line 10
    mul-float p2, p2, v1

    .line 11
    .line 12
    const/high16 v1, 0x3f800000    # 1.0f

    .line 13
    .line 14
    sub-float v2, v1, p1

    .line 15
    .line 16
    mul-float v2, v2, p2

    .line 17
    .line 18
    const/high16 v3, 0x3f000000    # 0.5f

    .line 19
    .line 20
    add-float/2addr v2, v3

    .line 21
    float-to-int v2, v2

    .line 22
    mul-float v4, p0, p1

    .line 23
    .line 24
    sub-float v4, v1, v4

    .line 25
    .line 26
    mul-float v4, v4, p2

    .line 27
    .line 28
    add-float/2addr v4, v3

    .line 29
    float-to-int v4, v4

    .line 30
    sub-float p0, v1, p0

    .line 31
    .line 32
    mul-float p0, p0, p1

    .line 33
    .line 34
    sub-float/2addr v1, p0

    .line 35
    mul-float v1, v1, p2

    .line 36
    .line 37
    add-float/2addr v1, v3

    .line 38
    float-to-int p0, v1

    .line 39
    add-float/2addr p2, v3

    .line 40
    float-to-int p1, p2

    .line 41
    const/high16 p2, -0x1000000

    .line 42
    .line 43
    if-eqz v0, :cond_5

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    if-eq v0, v1, :cond_4

    .line 47
    .line 48
    const/4 v1, 0x2

    .line 49
    if-eq v0, v1, :cond_3

    .line 50
    .line 51
    const/4 v1, 0x3

    .line 52
    if-eq v0, v1, :cond_2

    .line 53
    .line 54
    const/4 v1, 0x4

    .line 55
    if-eq v0, v1, :cond_1

    .line 56
    .line 57
    const/4 p0, 0x5

    .line 58
    if-eq v0, p0, :cond_0

    .line 59
    .line 60
    const/4 p0, 0x0

    .line 61
    return p0

    .line 62
    :cond_0
    shl-int/lit8 p0, p1, 0x10

    .line 63
    .line 64
    shl-int/lit8 p1, v2, 0x8

    .line 65
    .line 66
    add-int/2addr p0, p1

    .line 67
    add-int/2addr p0, v4

    .line 68
    or-int/2addr p0, p2

    .line 69
    return p0

    .line 70
    :cond_1
    shl-int/lit8 p0, p0, 0x10

    .line 71
    .line 72
    shl-int/lit8 v0, v2, 0x8

    .line 73
    .line 74
    add-int/2addr p0, v0

    .line 75
    add-int/2addr p0, p1

    .line 76
    or-int/2addr p0, p2

    .line 77
    return p0

    .line 78
    :cond_2
    shl-int/lit8 p0, v2, 0x10

    .line 79
    .line 80
    shl-int/lit8 v0, v4, 0x8

    .line 81
    .line 82
    add-int/2addr p0, v0

    .line 83
    add-int/2addr p0, p1

    .line 84
    or-int/2addr p0, p2

    .line 85
    return p0

    .line 86
    :cond_3
    shl-int/lit8 v0, v2, 0x10

    .line 87
    .line 88
    shl-int/lit8 p1, p1, 0x8

    .line 89
    .line 90
    add-int/2addr v0, p1

    .line 91
    add-int/2addr v0, p0

    .line 92
    or-int p0, v0, p2

    .line 93
    .line 94
    return p0

    .line 95
    :cond_4
    shl-int/lit8 p0, v4, 0x10

    .line 96
    .line 97
    shl-int/lit8 p1, p1, 0x8

    .line 98
    .line 99
    add-int/2addr p0, p1

    .line 100
    add-int/2addr p0, v2

    .line 101
    or-int/2addr p0, p2

    .line 102
    return p0

    .line 103
    :cond_5
    shl-int/lit8 p1, p1, 0x10

    .line 104
    .line 105
    shl-int/lit8 p0, p0, 0x8

    .line 106
    .line 107
    add-int/2addr p1, p0

    .line 108
    add-int/2addr p1, v2

    .line 109
    or-int p0, p1, p2

    .line 110
    .line 111
    return p0
.end method


# virtual methods
.method public OooO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0o;->OooO0oo:I

    .line 2
    .line 3
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/oO0o;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_6

    .line 3
    .line 4
    iget-object v1, p0, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    .line 5
    .line 6
    iget-object v2, p1, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x1

    .line 16
    packed-switch v1, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    return v0

    .line 20
    :pswitch_0
    iget v1, p0, Lcom/ninja/engine/oO0o;->OooO0o0:F

    .line 21
    .line 22
    iget p1, p1, Lcom/ninja/engine/oO0o;->OooO0o0:F

    .line 23
    .line 24
    cmpl-float p1, v1, p1

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    :cond_1
    return v0

    .line 30
    :pswitch_1
    iget-boolean v1, p0, Lcom/ninja/engine/oO0o;->OooO0oO:Z

    .line 31
    .line 32
    iget-boolean p1, p1, Lcom/ninja/engine/oO0o;->OooO0oO:Z

    .line 33
    .line 34
    if-ne v1, p1, :cond_2

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    :cond_2
    return v0

    .line 38
    :pswitch_2
    iget v1, p0, Lcom/ninja/engine/oO0o;->OooO0Oo:I

    .line 39
    .line 40
    iget p1, p1, Lcom/ninja/engine/oO0o;->OooO0Oo:I

    .line 41
    .line 42
    if-ne v1, p1, :cond_3

    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    :cond_3
    return v0

    .line 46
    :pswitch_3
    iget v1, p0, Lcom/ninja/engine/oO0o;->OooO0oo:I

    .line 47
    .line 48
    iget p1, p1, Lcom/ninja/engine/oO0o;->OooO0oo:I

    .line 49
    .line 50
    if-ne v1, p1, :cond_4

    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    :cond_4
    return v0

    .line 54
    :pswitch_4
    iget v1, p0, Lcom/ninja/engine/oO0o;->OooO0o0:F

    .line 55
    .line 56
    iget p1, p1, Lcom/ninja/engine/oO0o;->OooO0o0:F

    .line 57
    .line 58
    cmpl-float p1, v1, p1

    .line 59
    .line 60
    if-nez p1, :cond_5

    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    :cond_5
    return v0

    .line 64
    :pswitch_5
    iget v1, p0, Lcom/ninja/engine/oO0o;->OooO0Oo:I

    .line 65
    .line 66
    iget p1, p1, Lcom/ninja/engine/oO0o;->OooO0Oo:I

    .line 67
    .line 68
    if-ne v1, p1, :cond_6

    .line 69
    .line 70
    const/4 v0, 0x1

    .line 71
    :cond_6
    :goto_0
    return v0

    .line 72
    nop

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_5
    .end packed-switch
.end method

.method public OooO0OO()Lcom/ninja/engine/oO0o$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 11
    .line 12
    return v0

    .line 13
    :pswitch_0
    iget v0, p0, Lcom/ninja/engine/oO0o;->OooO0o0:F

    .line 14
    .line 15
    return v0

    .line 16
    :pswitch_1
    iget-boolean v0, p0, Lcom/ninja/engine/oO0o;->OooO0oO:Z

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/high16 v0, 0x3f800000    # 1.0f

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    return v0

    .line 25
    :pswitch_2
    new-instance v0, Ljava/lang/RuntimeException;

    .line 26
    .line 27
    const-string v1, "Cannot interpolate String"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :pswitch_3
    new-instance v0, Ljava/lang/RuntimeException;

    .line 34
    .line 35
    const-string v1, "Color does not have a single color to interpolate"

    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :pswitch_4
    iget v0, p0, Lcom/ninja/engine/oO0o;->OooO0o0:F

    .line 42
    .line 43
    return v0

    .line 44
    :pswitch_5
    iget v0, p0, Lcom/ninja/engine/oO0o;->OooO0Oo:I

    .line 45
    .line 46
    int-to-float v0, v0

    .line 47
    return v0

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public OooO0o0([F)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    goto :goto_1

    .line 12
    :pswitch_0
    iget v0, p0, Lcom/ninja/engine/oO0o;->OooO0o0:F

    .line 13
    .line 14
    aput v0, p1, v1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :pswitch_1
    iget-boolean v0, p0, Lcom/ninja/engine/oO0o;->OooO0oO:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/high16 v0, 0x3f800000    # 1.0f

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    aput v0, p1, v1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :pswitch_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 29
    .line 30
    const-string v0, "Color does not have a single color to interpolate"

    .line 31
    .line 32
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :pswitch_3
    iget v0, p0, Lcom/ninja/engine/oO0o;->OooO0oo:I

    .line 37
    .line 38
    shr-int/lit8 v2, v0, 0x18

    .line 39
    .line 40
    and-int/lit16 v2, v2, 0xff

    .line 41
    .line 42
    shr-int/lit8 v3, v0, 0x10

    .line 43
    .line 44
    and-int/lit16 v3, v3, 0xff

    .line 45
    .line 46
    shr-int/lit8 v4, v0, 0x8

    .line 47
    .line 48
    and-int/lit16 v4, v4, 0xff

    .line 49
    .line 50
    and-int/lit16 v0, v0, 0xff

    .line 51
    .line 52
    int-to-float v3, v3

    .line 53
    const/high16 v5, 0x437f0000    # 255.0f

    .line 54
    .line 55
    div-float/2addr v3, v5

    .line 56
    float-to-double v6, v3

    .line 57
    const-wide v8, 0x400199999999999aL    # 2.2

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 63
    .line 64
    .line 65
    move-result-wide v6

    .line 66
    double-to-float v3, v6

    .line 67
    int-to-float v4, v4

    .line 68
    div-float/2addr v4, v5

    .line 69
    float-to-double v6, v4

    .line 70
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 71
    .line 72
    .line 73
    move-result-wide v6

    .line 74
    double-to-float v4, v6

    .line 75
    int-to-float v0, v0

    .line 76
    div-float/2addr v0, v5

    .line 77
    float-to-double v6, v0

    .line 78
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 79
    .line 80
    .line 81
    move-result-wide v6

    .line 82
    double-to-float v0, v6

    .line 83
    aput v3, p1, v1

    .line 84
    .line 85
    const/4 v1, 0x1

    .line 86
    aput v4, p1, v1

    .line 87
    .line 88
    const/4 v1, 0x2

    .line 89
    aput v0, p1, v1

    .line 90
    .line 91
    int-to-float v0, v2

    .line 92
    div-float/2addr v0, v5

    .line 93
    const/4 v1, 0x3

    .line 94
    aput v0, p1, v1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :pswitch_4
    iget v0, p0, Lcom/ninja/engine/oO0o;->OooO0o0:F

    .line 98
    .line 99
    aput v0, p1, v1

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :pswitch_5
    iget v0, p0, Lcom/ninja/engine/oO0o;->OooO0Oo:I

    .line 103
    .line 104
    int-to-float v0, v0

    .line 105
    aput v0, p1, v1

    .line 106
    .line 107
    :goto_1
    return-void

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public OooO0oO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x4

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x5

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x7

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0
.end method

.method public OooO0oo()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x4

    .line 16
    return v0
.end method

.method public OooOO0(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0o;->OooO0o0:F

    .line 2
    .line 3
    return-void
.end method

.method public OooOO0O(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO0o;->OooO0Oo:I

    .line 2
    .line 3
    return-void
.end method

.method public OooOO0o(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0o;->OooO0o:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public OooOOO([F)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    goto :goto_2

    .line 13
    :pswitch_0
    aget p1, p1, v2

    .line 14
    .line 15
    :goto_0
    iput p1, p0, Lcom/ninja/engine/oO0o;->OooO0o0:F

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :pswitch_1
    aget p1, p1, v2

    .line 19
    .line 20
    float-to-double v3, p1

    .line 21
    const-wide/high16 v5, 0x3fe0000000000000L    # 0.5

    .line 22
    .line 23
    cmpl-double p1, v3, v5

    .line 24
    .line 25
    if-lez p1, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const/4 v1, 0x0

    .line 29
    :goto_1
    iput-boolean v1, p0, Lcom/ninja/engine/oO0o;->OooO0oO:Z

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :pswitch_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 33
    .line 34
    const-string v0, "Color does not have a single color to interpolate"

    .line 35
    .line 36
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :pswitch_3
    aget v0, p1, v2

    .line 41
    .line 42
    aget v1, p1, v1

    .line 43
    .line 44
    const/4 v2, 0x2

    .line 45
    aget v2, p1, v2

    .line 46
    .line 47
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/oO0o;->OooO0o(FFF)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iput v0, p0, Lcom/ninja/engine/oO0o;->OooO0oo:I

    .line 52
    .line 53
    const v1, 0xffffff

    .line 54
    .line 55
    .line 56
    and-int/2addr v0, v1

    .line 57
    const/4 v1, 0x3

    .line 58
    aget p1, p1, v1

    .line 59
    .line 60
    const/high16 v1, 0x437f0000    # 255.0f

    .line 61
    .line 62
    mul-float p1, p1, v1

    .line 63
    .line 64
    float-to-int p1, p1

    .line 65
    invoke-static {p1}, Lcom/ninja/engine/oO0o;->OooO00o(I)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    shl-int/lit8 p1, p1, 0x18

    .line 70
    .line 71
    or-int/2addr p1, v0

    .line 72
    iput p1, p0, Lcom/ninja/engine/oO0o;->OooO0oo:I

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :pswitch_4
    aget p1, p1, v2

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :pswitch_5
    aget p1, p1, v2

    .line 79
    .line 80
    float-to-int p1, p1

    .line 81
    iput p1, p0, Lcom/ninja/engine/oO0o;->OooO0Oo:I

    .line 82
    .line 83
    :goto_2
    return-void

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_5
    .end packed-switch
.end method

.method public OooOOO0(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o;->OooO0OO:Lcom/ninja/engine/oO0o$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :pswitch_0
    check-cast p1, Ljava/lang/Float;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lcom/ninja/engine/oO0o;->OooO0o0:F

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iput-boolean p1, p0, Lcom/ninja/engine/oO0o;->OooO0oO:Z

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :pswitch_2
    check-cast p1, Ljava/lang/String;

    .line 30
    .line 31
    iput-object p1, p0, Lcom/ninja/engine/oO0o;->OooO0o:Ljava/lang/String;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :pswitch_3
    check-cast p1, Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iput p1, p0, Lcom/ninja/engine/oO0o;->OooO0oo:I

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iput p1, p0, Lcom/ninja/engine/oO0o;->OooO0Oo:I

    .line 50
    .line 51
    :goto_0
    return-void

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_4
    .end packed-switch
.end method
