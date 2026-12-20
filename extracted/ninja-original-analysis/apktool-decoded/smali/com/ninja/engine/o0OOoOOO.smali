.class public Lcom/ninja/engine/o0OOoOOO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(IID)I
    .locals 18

    .line 1
    invoke-static/range {p0 .. p0}, Lcom/ninja/engine/o0o00O00;->OooO0O0(I)Lcom/ninja/engine/o0o00O00;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static/range {p1 .. p1}, Lcom/ninja/engine/o0o00O00;->OooO0O0(I)Lcom/ninja/engine/o0o00O00;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00O00;->OooOOO()D

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00O00;->OooO()D

    .line 14
    .line 15
    .line 16
    move-result-wide v4

    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00O00;->OooOO0()D

    .line 18
    .line 19
    .line 20
    move-result-wide v6

    .line 21
    invoke-virtual {v1}, Lcom/ninja/engine/o0o00O00;->OooOOO()D

    .line 22
    .line 23
    .line 24
    move-result-wide v8

    .line 25
    invoke-virtual {v1}, Lcom/ninja/engine/o0o00O00;->OooO()D

    .line 26
    .line 27
    .line 28
    move-result-wide v10

    .line 29
    invoke-virtual {v1}, Lcom/ninja/engine/o0o00O00;->OooOO0()D

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    sub-double/2addr v8, v2

    .line 34
    mul-double v8, v8, p2

    .line 35
    .line 36
    add-double v12, v2, v8

    .line 37
    .line 38
    sub-double/2addr v10, v4

    .line 39
    mul-double v10, v10, p2

    .line 40
    .line 41
    add-double v14, v4, v10

    .line 42
    .line 43
    sub-double/2addr v0, v6

    .line 44
    mul-double v0, v0, p2

    .line 45
    .line 46
    add-double v16, v6, v0

    .line 47
    .line 48
    invoke-static/range {v12 .. v17}, Lcom/ninja/engine/o0o00O00;->OooO0o(DDD)Lcom/ninja/engine/o0o00O00;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00O00;->OooOOo()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    return v0
.end method

.method public static OooO0O0(II)I
    .locals 10

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/ooO0O000;->OooO0O0(I)Lcom/ninja/engine/ooO0O000;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/ooO0O000;->OooO0O0(I)Lcom/ninja/engine/ooO0O000;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/z5;->OooO0OO(DD)D

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    .line 22
    .line 23
    mul-double v0, v0, v2

    .line 24
    .line 25
    const-wide/high16 v2, 0x402e000000000000L    # 15.0

    .line 26
    .line 27
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(DD)D

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 36
    .line 37
    .line 38
    move-result-wide v4

    .line 39
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 40
    .line 41
    .line 42
    move-result-wide v6

    .line 43
    invoke-static {v4, v5, v6, v7}, Lcom/ninja/engine/z5;->OooO0o(DD)D

    .line 44
    .line 45
    .line 46
    move-result-wide v4

    .line 47
    mul-double v0, v0, v4

    .line 48
    .line 49
    add-double/2addr v2, v0

    .line 50
    invoke-static {v2, v3}, Lcom/ninja/engine/z5;->OooO0oO(D)D

    .line 51
    .line 52
    .line 53
    move-result-wide v4

    .line 54
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O000;->OooO0OO()D

    .line 55
    .line 56
    .line 57
    move-result-wide v6

    .line 58
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O000;->OooO0o0()D

    .line 59
    .line 60
    .line 61
    move-result-wide v8

    .line 62
    invoke-static/range {v4 .. v9}, Lcom/ninja/engine/ooO0O000;->OooO00o(DDD)Lcom/ninja/engine/ooO0O000;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O000;->OooOO0O()I

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    return p0
.end method

.method public static OooO0OO(IID)I
    .locals 6

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/o0OOoOOO;->OooO00o(IID)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/o0o00O00;->OooO0O0(I)Lcom/ninja/engine/o0o00O00;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p0}, Lcom/ninja/engine/o0o00O00;->OooO0O0(I)Lcom/ninja/engine/o0o00O00;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1}, Lcom/ninja/engine/o0o00O00;->OooOO0o()D

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    invoke-virtual {p2}, Lcom/ninja/engine/o0o00O00;->OooOO0O()D

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    invoke-static {p0}, Lcom/ninja/engine/oO000o;->OooOOOO(I)D

    .line 22
    .line 23
    .line 24
    move-result-wide v4

    .line 25
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/ooO0O000;->OooO00o(DDD)Lcom/ninja/engine/ooO0O000;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O000;->OooOO0O()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method
