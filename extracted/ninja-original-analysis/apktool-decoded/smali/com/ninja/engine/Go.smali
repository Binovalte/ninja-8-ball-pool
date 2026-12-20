.class public Lcom/ninja/engine/Go;
.super Lcom/ninja/engine/oOOo0o0o;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ooO0O000;ZD)V
    .locals 15

    .line 1
    sget-object v2, Lcom/ninja/engine/GF;->OooOo:Lcom/ninja/engine/GF;

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ooO0O000;->OooO0OO()D

    .line 8
    .line 9
    .line 10
    move-result-wide v3

    .line 11
    invoke-static {v0, v1, v3, v4}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 12
    .line 13
    .line 14
    move-result-object v6

    .line 15
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ooO0O000;->OooO0OO()D

    .line 20
    .line 21
    .line 22
    move-result-wide v3

    .line 23
    const-wide/high16 v7, 0x4040000000000000L    # 32.0

    .line 24
    .line 25
    sub-double/2addr v3, v7

    .line 26
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ooO0O000;->OooO0OO()D

    .line 27
    .line 28
    .line 29
    move-result-wide v7

    .line 30
    const-wide/high16 v9, 0x3fe0000000000000L    # 0.5

    .line 31
    .line 32
    mul-double v7, v7, v9

    .line 33
    .line 34
    invoke-static {v3, v4, v7, v8}, Ljava/lang/Math;->max(DD)D

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    invoke-static {v0, v1, v3, v4}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    new-instance v0, Lcom/ninja/engine/ly;

    .line 43
    .line 44
    move-object/from16 v1, p1

    .line 45
    .line 46
    invoke-direct {v0, v1}, Lcom/ninja/engine/ly;-><init>(Lcom/ninja/engine/ooO0O000;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/ninja/engine/ly;->OooO0o0()Lcom/ninja/engine/ooO0O000;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0}, Lcom/ninja/engine/oOO0ooo;->OooO00o(Lcom/ninja/engine/ooO0O000;)Lcom/ninja/engine/ooO0O000;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0}, Lcom/ninja/engine/eA;->OooO0O0(Lcom/ninja/engine/ooO0O000;)Lcom/ninja/engine/eA;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 62
    .line 63
    .line 64
    move-result-wide v3

    .line 65
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ooO0O000;->OooO0OO()D

    .line 66
    .line 67
    .line 68
    move-result-wide v9

    .line 69
    const-wide/high16 v11, 0x4020000000000000L    # 8.0

    .line 70
    .line 71
    div-double/2addr v9, v11

    .line 72
    invoke-static {v3, v4, v9, v10}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 77
    .line 78
    .line 79
    move-result-wide v3

    .line 80
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ooO0O000;->OooO0OO()D

    .line 81
    .line 82
    .line 83
    move-result-wide v13

    .line 84
    div-double/2addr v13, v11

    .line 85
    const-wide/high16 v10, 0x4010000000000000L    # 4.0

    .line 86
    .line 87
    add-double/2addr v13, v10

    .line 88
    invoke-static {v3, v4, v13, v14}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    move-object v0, p0

    .line 93
    move/from16 v3, p2

    .line 94
    .line 95
    move-wide/from16 v4, p3

    .line 96
    .line 97
    invoke-direct/range {v0 .. v10}, Lcom/ninja/engine/oOOo0o0o;-><init>(Lcom/ninja/engine/ooO0O000;Lcom/ninja/engine/GF;ZDLcom/ninja/engine/eA;Lcom/ninja/engine/eA;Lcom/ninja/engine/eA;Lcom/ninja/engine/eA;Lcom/ninja/engine/eA;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method
