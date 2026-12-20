.class public Lcom/ninja/engine/oOOo0o0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO:Lcom/ninja/engine/eA;

.field public final OooO00o:I

.field public final OooO0O0:Lcom/ninja/engine/ooO0O000;

.field public final OooO0OO:Lcom/ninja/engine/GF;

.field public final OooO0Oo:Z

.field public final OooO0o:Lcom/ninja/engine/eA;

.field public final OooO0o0:D

.field public final OooO0oO:Lcom/ninja/engine/eA;

.field public final OooO0oo:Lcom/ninja/engine/eA;

.field public final OooOO0:Lcom/ninja/engine/eA;

.field public final OooOO0O:Lcom/ninja/engine/eA;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ooO0O000;Lcom/ninja/engine/GF;ZDLcom/ninja/engine/eA;Lcom/ninja/engine/eA;Lcom/ninja/engine/eA;Lcom/ninja/engine/eA;Lcom/ninja/engine/eA;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/ninja/engine/ooO0O000;->OooOO0O()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iput v0, p0, Lcom/ninja/engine/oOOo0o0o;->OooO00o:I

    .line 9
    .line 10
    iput-object p1, p0, Lcom/ninja/engine/oOOo0o0o;->OooO0O0:Lcom/ninja/engine/ooO0O000;

    .line 11
    .line 12
    iput-object p2, p0, Lcom/ninja/engine/oOOo0o0o;->OooO0OO:Lcom/ninja/engine/GF;

    .line 13
    .line 14
    iput-boolean p3, p0, Lcom/ninja/engine/oOOo0o0o;->OooO0Oo:Z

    .line 15
    .line 16
    iput-wide p4, p0, Lcom/ninja/engine/oOOo0o0o;->OooO0o0:D

    .line 17
    .line 18
    iput-object p6, p0, Lcom/ninja/engine/oOOo0o0o;->OooO0o:Lcom/ninja/engine/eA;

    .line 19
    .line 20
    iput-object p7, p0, Lcom/ninja/engine/oOOo0o0o;->OooO0oO:Lcom/ninja/engine/eA;

    .line 21
    .line 22
    iput-object p8, p0, Lcom/ninja/engine/oOOo0o0o;->OooO0oo:Lcom/ninja/engine/eA;

    .line 23
    .line 24
    iput-object p9, p0, Lcom/ninja/engine/oOOo0o0o;->OooO:Lcom/ninja/engine/eA;

    .line 25
    .line 26
    iput-object p10, p0, Lcom/ninja/engine/oOOo0o0o;->OooOO0:Lcom/ninja/engine/eA;

    .line 27
    .line 28
    const-wide/high16 p1, 0x4039000000000000L    # 25.0

    .line 29
    .line 30
    const-wide/high16 p3, 0x4055000000000000L    # 84.0

    .line 31
    .line 32
    invoke-static {p1, p2, p3, p4}, Lcom/ninja/engine/eA;->OooO0OO(DD)Lcom/ninja/engine/eA;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Lcom/ninja/engine/oOOo0o0o;->OooOO0O:Lcom/ninja/engine/eA;

    .line 37
    .line 38
    return-void
.end method

.method public static OooO00o(Lcom/ninja/engine/ooO0O000;[D[D)D
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O000;->OooO0Oo()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    array-length p0, p2

    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    if-ne p0, v2, :cond_0

    .line 9
    .line 10
    aget-wide p0, p2, v3

    .line 11
    .line 12
    :goto_0
    add-double/2addr v0, p0

    .line 13
    invoke-static {v0, v1}, Lcom/ninja/engine/z5;->OooO0oO(D)D

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    return-wide p0

    .line 18
    :cond_0
    array-length p0, p1

    .line 19
    :goto_1
    add-int/lit8 v2, p0, -0x2

    .line 20
    .line 21
    if-gt v3, v2, :cond_2

    .line 22
    .line 23
    aget-wide v4, p1, v3

    .line 24
    .line 25
    add-int/lit8 v2, v3, 0x1

    .line 26
    .line 27
    aget-wide v6, p1, v2

    .line 28
    .line 29
    cmpg-double v8, v4, v0

    .line 30
    .line 31
    if-gez v8, :cond_1

    .line 32
    .line 33
    cmpg-double v4, v0, v6

    .line 34
    .line 35
    if-gez v4, :cond_1

    .line 36
    .line 37
    aget-wide p0, p2, v3

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move v3, v2

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    return-wide v0
.end method
