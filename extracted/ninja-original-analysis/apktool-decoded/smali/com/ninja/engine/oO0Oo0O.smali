.class public final Lcom/ninja/engine/oO0Oo0O;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/eA;

.field public OooO0O0:Lcom/ninja/engine/eA;

.field public OooO0OO:Lcom/ninja/engine/eA;

.field public OooO0Oo:Lcom/ninja/engine/eA;

.field public OooO0o:Lcom/ninja/engine/eA;

.field public OooO0o0:Lcom/ninja/engine/eA;


# direct methods
.method public constructor <init>(IZ)V
    .locals 10

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/ninja/engine/ooO0O000;->OooO0O0(I)Lcom/ninja/engine/ooO0O000;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0O000;->OooO0OO()D

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    const-wide/high16 v4, 0x4020000000000000L    # 8.0

    .line 17
    .line 18
    const-wide/high16 v6, 0x4010000000000000L    # 4.0

    .line 19
    .line 20
    const-wide/high16 v8, 0x404e000000000000L    # 60.0

    .line 21
    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/ninja/engine/oO0Oo0O;->OooO00o:Lcom/ninja/engine/eA;

    .line 29
    .line 30
    const-wide/high16 p1, 0x4008000000000000L    # 3.0

    .line 31
    .line 32
    div-double p1, v2, p1

    .line 33
    .line 34
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/ninja/engine/oO0Oo0O;->OooO0O0:Lcom/ninja/engine/eA;

    .line 39
    .line 40
    add-double/2addr v8, v0

    .line 41
    const-wide/high16 p1, 0x4000000000000000L    # 2.0

    .line 42
    .line 43
    div-double p1, v2, p1

    .line 44
    .line 45
    invoke-static {v8, v9, p1, p2}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/ninja/engine/oO0Oo0O;->OooO0OO:Lcom/ninja/engine/eA;

    .line 50
    .line 51
    const-wide/high16 p1, 0x4028000000000000L    # 12.0

    .line 52
    .line 53
    div-double p1, v2, p1

    .line 54
    .line 55
    invoke-static {p1, p2, v6, v7}, Ljava/lang/Math;->min(DD)D

    .line 56
    .line 57
    .line 58
    move-result-wide p1

    .line 59
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p1, p0, Lcom/ninja/engine/oO0Oo0O;->OooO0Oo:Lcom/ninja/engine/eA;

    .line 64
    .line 65
    const-wide/high16 p1, 0x4018000000000000L    # 6.0

    .line 66
    .line 67
    div-double/2addr v2, p1

    .line 68
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(DD)D

    .line 69
    .line 70
    .line 71
    move-result-wide p1

    .line 72
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/oO0Oo0O;->OooO0o0:Lcom/ninja/engine/eA;

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_0
    const-wide/high16 p1, 0x4048000000000000L    # 48.0

    .line 80
    .line 81
    invoke-static {p1, p2, v2, v3}, Ljava/lang/Math;->max(DD)D

    .line 82
    .line 83
    .line 84
    move-result-wide p1

    .line 85
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput-object p1, p0, Lcom/ninja/engine/oO0Oo0O;->OooO00o:Lcom/ninja/engine/eA;

    .line 90
    .line 91
    const-wide/high16 p1, 0x4030000000000000L    # 16.0

    .line 92
    .line 93
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    iput-object p1, p0, Lcom/ninja/engine/oO0Oo0O;->OooO0O0:Lcom/ninja/engine/eA;

    .line 98
    .line 99
    add-double/2addr v8, v0

    .line 100
    const-wide/high16 p1, 0x4038000000000000L    # 24.0

    .line 101
    .line 102
    invoke-static {v8, v9, p1, p2}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    iput-object p1, p0, Lcom/ninja/engine/oO0Oo0O;->OooO0OO:Lcom/ninja/engine/eA;

    .line 107
    .line 108
    invoke-static {v0, v1, v6, v7}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    iput-object p1, p0, Lcom/ninja/engine/oO0Oo0O;->OooO0Oo:Lcom/ninja/engine/eA;

    .line 113
    .line 114
    invoke-static {v0, v1, v4, v5}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    goto :goto_0

    .line 119
    :goto_1
    const-wide/high16 p1, 0x4039000000000000L    # 25.0

    .line 120
    .line 121
    const-wide/high16 v0, 0x4055000000000000L    # 84.0

    .line 122
    .line 123
    invoke-static {p1, p2, v0, v1}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iput-object p1, p0, Lcom/ninja/engine/oO0Oo0O;->OooO0o:Lcom/ninja/engine/eA;

    .line 128
    .line 129
    return-void
.end method

.method public static OooO00o(I)Lcom/ninja/engine/oO0Oo0O;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0Oo0O;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/oO0Oo0O;-><init>(IZ)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static OooO0O0(I)Lcom/ninja/engine/oO0Oo0O;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0Oo0O;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/oO0Oo0O;-><init>(IZ)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
