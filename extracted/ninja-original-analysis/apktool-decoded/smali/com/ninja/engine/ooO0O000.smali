.class public final Lcom/ninja/engine/ooO0O000;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# instance fields
.field public OooO00o:D

.field public OooO0O0:D

.field public OooO0OO:D

.field public OooO0Oo:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ooO0O000;->OooO(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static OooO00o(DDD)Lcom/ninja/engine/ooO0O000;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/ninja/engine/oooo000;->OooOOo(DDD)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    new-instance p1, Lcom/ninja/engine/ooO0O000;

    .line 6
    .line 7
    invoke-direct {p1, p0}, Lcom/ninja/engine/ooO0O000;-><init>(I)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public static OooO0O0(I)Lcom/ninja/engine/ooO0O000;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO0O000;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/ooO0O000;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public final OooO(I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/ninja/engine/ooO0O000;->OooO0Oo:I

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/o0o00O00;->OooO0O0(I)Lcom/ninja/engine/o0o00O00;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00O00;->OooOO0o()D

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    iput-wide v1, p0, Lcom/ninja/engine/ooO0O000;->OooO00o:D

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00O00;->OooOO0O()D

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/ninja/engine/ooO0O000;->OooO0O0:D

    .line 18
    .line 19
    invoke-static {p1}, Lcom/ninja/engine/oO000o;->OooOOOO(I)D

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    iput-wide v0, p0, Lcom/ninja/engine/ooO0O000;->OooO0OO:D

    .line 24
    .line 25
    return-void
.end method

.method public OooO0OO()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/ooO0O000;->OooO0O0:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public OooO0Oo()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/ooO0O000;->OooO00o:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public OooO0o(Lcom/ninja/engine/GH;)Lcom/ninja/engine/ooO0O000;
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O000;->OooOO0O()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/o0o00O00;->OooO0O0(I)Lcom/ninja/engine/o0o00O00;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/o0o00O00;->OooOo00(Lcom/ninja/engine/GH;[D)[D

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    aget-wide v1, p1, v0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    aget-wide v3, p1, v0

    .line 19
    .line 20
    const/4 v5, 0x2

    .line 21
    aget-wide v5, p1, v5

    .line 22
    .line 23
    sget-object v7, Lcom/ninja/engine/GH;->OooOO0O:Lcom/ninja/engine/GH;

    .line 24
    .line 25
    invoke-static/range {v1 .. v7}, Lcom/ninja/engine/o0o00O00;->OooO0oo(DDDLcom/ninja/engine/GH;)Lcom/ninja/engine/o0o00O00;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Lcom/ninja/engine/o0o00O00;->OooOO0o()D

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    invoke-virtual {v1}, Lcom/ninja/engine/o0o00O00;->OooOO0O()D

    .line 34
    .line 35
    .line 36
    move-result-wide v4

    .line 37
    aget-wide v0, p1, v0

    .line 38
    .line 39
    invoke-static {v0, v1}, Lcom/ninja/engine/oO000o;->OooOOOo(D)D

    .line 40
    .line 41
    .line 42
    move-result-wide v6

    .line 43
    invoke-static/range {v2 .. v7}, Lcom/ninja/engine/ooO0O000;->OooO00o(DDD)Lcom/ninja/engine/ooO0O000;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method public OooO0o0()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/ooO0O000;->OooO0OO:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public OooO0oO(D)V
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/ooO0O000;->OooO00o:D

    .line 2
    .line 3
    iget-wide v4, p0, Lcom/ninja/engine/ooO0O000;->OooO0OO:D

    .line 4
    .line 5
    move-wide v2, p1

    .line 6
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oooo000;->OooOOo(DDD)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ooO0O000;->OooO(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public OooO0oo(D)V
    .locals 6

    .line 1
    iget-wide v2, p0, Lcom/ninja/engine/ooO0O000;->OooO0O0:D

    .line 2
    .line 3
    iget-wide v4, p0, Lcom/ninja/engine/ooO0O000;->OooO0OO:D

    .line 4
    .line 5
    move-wide v0, p1

    .line 6
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oooo000;->OooOOo(DDD)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ooO0O000;->OooO(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public OooOO0(D)V
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/ooO0O000;->OooO00o:D

    .line 2
    .line 3
    iget-wide v2, p0, Lcom/ninja/engine/ooO0O000;->OooO0O0:D

    .line 4
    .line 5
    move-wide v4, p1

    .line 6
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oooo000;->OooOOo(DDD)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ooO0O000;->OooO(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public OooOO0O()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooO0O000;->OooO0Oo:I

    .line 2
    .line 3
    return v0
.end method
