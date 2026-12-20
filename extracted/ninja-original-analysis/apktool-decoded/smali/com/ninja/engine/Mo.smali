.class public Lcom/ninja/engine/Mo;
.super Lcom/ninja/engine/oOOo0o0o;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOO0o:[D

.field public static final OooOOO:[D

.field public static final OooOOO0:[D


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    new-array v1, v0, [D

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v1, Lcom/ninja/engine/Mo;->OooOO0o:[D

    .line 9
    .line 10
    new-array v1, v0, [D

    .line 11
    .line 12
    fill-array-data v1, :array_1

    .line 13
    .line 14
    .line 15
    sput-object v1, Lcom/ninja/engine/Mo;->OooOOO0:[D

    .line 16
    .line 17
    new-array v0, v0, [D

    .line 18
    .line 19
    fill-array-data v0, :array_2

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/ninja/engine/Mo;->OooOOO:[D

    .line 23
    .line 24
    return-void

    .line 25
    :array_0
    .array-data 8
        0x0
        0x4044800000000000L    # 41.0
        0x404e800000000000L    # 61.0
        0x4059400000000000L    # 101.0
        0x4060600000000000L    # 131.0
        0x4066a00000000000L    # 181.0
        0x406f600000000000L    # 251.0
        0x4072d00000000000L    # 301.0
        0x4076800000000000L    # 360.0
    .end array-data

    :array_1
    .array-data 8
        0x4032000000000000L    # 18.0
        0x402e000000000000L    # 15.0
        0x4024000000000000L    # 10.0
        0x4028000000000000L    # 12.0
        0x402e000000000000L    # 15.0
        0x4032000000000000L    # 18.0
        0x402e000000000000L    # 15.0
        0x4028000000000000L    # 12.0
        0x4028000000000000L    # 12.0
    .end array-data

    :array_2
    .array-data 8
        0x4041800000000000L    # 35.0
        0x403e000000000000L    # 30.0
        0x4034000000000000L    # 20.0
        0x4039000000000000L    # 25.0
        0x403e000000000000L    # 30.0
        0x4041800000000000L    # 35.0
        0x403e000000000000L    # 30.0
        0x4039000000000000L    # 25.0
        0x4039000000000000L    # 25.0
    .end array-data
.end method

.method public constructor <init>(Lcom/ninja/engine/ooO0O000;ZD)V
    .locals 11

    .line 1
    sget-object v2, Lcom/ninja/engine/GF;->OooOo0O:Lcom/ninja/engine/GF;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/high16 v3, 0x4069000000000000L    # 200.0

    .line 8
    .line 9
    invoke-static {v0, v1, v3, v4}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    sget-object v0, Lcom/ninja/engine/Mo;->OooOO0o:[D

    .line 14
    .line 15
    sget-object v1, Lcom/ninja/engine/Mo;->OooOOO0:[D

    .line 16
    .line 17
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/oOOo0o0o;->OooO00o(Lcom/ninja/engine/ooO0O000;[D[D)D

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    const-wide/high16 v7, 0x4038000000000000L    # 24.0

    .line 22
    .line 23
    invoke-static {v3, v4, v7, v8}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 24
    .line 25
    .line 26
    move-result-object v7

    .line 27
    sget-object v1, Lcom/ninja/engine/Mo;->OooOOO:[D

    .line 28
    .line 29
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/oOOo0o0o;->OooO00o(Lcom/ninja/engine/ooO0O000;[D[D)D

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    const-wide/high16 v3, 0x4040000000000000L    # 32.0

    .line 34
    .line 35
    invoke-static {v0, v1, v3, v4}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    const-wide/high16 v3, 0x4024000000000000L    # 10.0

    .line 44
    .line 45
    invoke-static {v0, v1, v3, v4}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 46
    .line 47
    .line 48
    move-result-object v9

    .line 49
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    const-wide/high16 v3, 0x4028000000000000L    # 12.0

    .line 54
    .line 55
    invoke-static {v0, v1, v3, v4}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 56
    .line 57
    .line 58
    move-result-object v10

    .line 59
    move-object v0, p0

    .line 60
    move-object v1, p1

    .line 61
    move v3, p2

    .line 62
    move-wide v4, p3

    .line 63
    invoke-direct/range {v0 .. v10}, Lcom/ninja/engine/oOOo0o0o;-><init>(Lcom/ninja/engine/ooO0O000;Lcom/ninja/engine/GF;ZDLcom/ninja/engine/eA;Lcom/ninja/engine/eA;Lcom/ninja/engine/eA;Lcom/ninja/engine/eA;Lcom/ninja/engine/eA;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method
