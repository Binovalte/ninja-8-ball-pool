.class public final Lcom/ninja/engine/Oo0OoOO$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Oo0OoOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation


# instance fields
.field public OooO00o:J

.field public OooO0O0:I

.field public OooO0OO:J

.field public OooO0Oo:I

.field public OooO0o:F

.field public OooO0o0:J

.field public OooO0oO:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0Oo(J)Lcom/ninja/engine/Oo0OoOO$OooO0OO;

    const/16 p1, 0x66

    iput p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0O0:I

    const-wide p1, 0x7fffffffffffffffL

    iput-wide p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0OO:J

    const p1, 0x7fffffff

    iput p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0Oo:I

    const-wide/16 p1, -0x1

    iput-wide p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0o0:J

    const/4 p1, 0x0

    iput p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0o:F

    const-wide/16 p1, 0x0

    iput-wide p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0oO:J

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/Oo0OoOO;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/Oo0OoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-wide v0, p1, Lcom/ninja/engine/Oo0OoOO;->OooO0O0:J

    iput-wide v0, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO00o:J

    iget v0, p1, Lcom/ninja/engine/Oo0OoOO;->OooO00o:I

    iput v0, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0O0:I

    iget-wide v0, p1, Lcom/ninja/engine/Oo0OoOO;->OooO0Oo:J

    iput-wide v0, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0OO:J

    iget v0, p1, Lcom/ninja/engine/Oo0OoOO;->OooO0o0:I

    iput v0, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0Oo:I

    iget-wide v0, p1, Lcom/ninja/engine/Oo0OoOO;->OooO0OO:J

    iput-wide v0, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0o0:J

    iget v0, p1, Lcom/ninja/engine/Oo0OoOO;->OooO0o:F

    iput v0, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0o:F

    iget-wide v0, p1, Lcom/ninja/engine/Oo0OoOO;->OooO0oO:J

    iput-wide v0, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0oO:J

    return-void
.end method


# virtual methods
.method public OooO(I)Lcom/ninja/engine/Oo0OoOO$OooO0OO;
    .locals 4
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/16 v2, 0x68

    .line 4
    .line 5
    if-eq p1, v2, :cond_1

    .line 6
    .line 7
    const/16 v2, 0x66

    .line 8
    .line 9
    if-eq p1, v2, :cond_1

    .line 10
    .line 11
    const/16 v2, 0x64

    .line 12
    .line 13
    if-ne p1, v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v2, 0x0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 19
    :goto_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    new-array v0, v0, [Ljava/lang/Object;

    .line 24
    .line 25
    aput-object v3, v0, v1

    .line 26
    .line 27
    const-string v1, "quality must be a defined QUALITY constant, not %d"

    .line 28
    .line 29
    invoke-static {v2, v1, v0}, Lcom/ninja/engine/ih;->OooO0OO(ZLjava/lang/String;[Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iput p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0O0:I

    .line 33
    .line 34
    return-object p0
.end method

.method public OooO00o()Lcom/ninja/engine/Oo0OoOO;
    .locals 14
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO00o:J

    .line 2
    .line 3
    const-wide v2, 0x7fffffffffffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-nez v4, :cond_1

    .line 11
    .line 12
    iget-wide v0, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0o0:J

    .line 13
    .line 14
    const-wide/16 v2, -0x1

    .line 15
    .line 16
    cmp-long v4, v0, v2

    .line 17
    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 24
    :goto_1
    const-string v1, "passive location requests must have an explicit minimum update interval"

    .line 25
    .line 26
    invoke-static {v0, v1}, Lcom/ninja/engine/ih;->OooOOOO(ZLjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lcom/ninja/engine/Oo0OoOO;

    .line 30
    .line 31
    iget-wide v3, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO00o:J

    .line 32
    .line 33
    iget v5, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0O0:I

    .line 34
    .line 35
    iget-wide v6, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0OO:J

    .line 36
    .line 37
    iget v8, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0Oo:I

    .line 38
    .line 39
    iget-wide v1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0o0:J

    .line 40
    .line 41
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 42
    .line 43
    .line 44
    move-result-wide v9

    .line 45
    iget v11, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0o:F

    .line 46
    .line 47
    iget-wide v12, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0oO:J

    .line 48
    .line 49
    move-object v2, v0

    .line 50
    invoke-direct/range {v2 .. v13}, Lcom/ninja/engine/Oo0OoOO;-><init>(JIJIJFJ)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method

.method public OooO0O0()Lcom/ninja/engine/Oo0OoOO$OooO0OO;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0o0:J

    .line 4
    .line 5
    return-object p0
.end method

.method public OooO0OO(J)Lcom/ninja/engine/Oo0OoOO$OooO0OO;
    .locals 7
    .param p1    # J
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x1L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const-wide v4, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    const-string v6, "durationMillis"

    .line 7
    .line 8
    const-wide/16 v2, 0x1

    .line 9
    .line 10
    move-wide v0, p1

    .line 11
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/ih;->OooO0oo(JJJLjava/lang/String;)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    iput-wide p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0OO:J

    .line 16
    .line 17
    return-object p0
.end method

.method public OooO0Oo(J)Lcom/ninja/engine/Oo0OoOO$OooO0OO;
    .locals 7
    .param p1    # J
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const-wide v4, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    const-string v6, "intervalMillis"

    .line 7
    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    move-wide v0, p1

    .line 11
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/ih;->OooO0oo(JJJLjava/lang/String;)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    iput-wide p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO00o:J

    .line 16
    .line 17
    return-object p0
.end method

.method public OooO0o(I)Lcom/ninja/engine/Oo0OoOO$OooO0OO;
    .locals 3
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x1L
            to = 0x7fffffffL
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    const-string v1, "maxUpdates"

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {p1, v2, v0, v1}, Lcom/ninja/engine/ih;->OooO0oO(IIILjava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iput p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0Oo:I

    .line 12
    .line 13
    return-object p0
.end method

.method public OooO0o0(J)Lcom/ninja/engine/Oo0OoOO$OooO0OO;
    .locals 7
    .param p1    # J
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0oO:J

    .line 2
    .line 3
    const-wide v4, 0x7fffffffffffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    const-string v6, "maxUpdateDelayMillis"

    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    move-wide v0, p1

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/ih;->OooO0oo(JJJLjava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    iput-wide p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0oO:J

    .line 18
    .line 19
    return-object p0
.end method

.method public OooO0oO(F)Lcom/ninja/engine/Oo0OoOO$OooO0OO;
    .locals 3
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 3.4028234663852886E38
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0o:F

    .line 2
    .line 3
    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 4
    .line 5
    .line 6
    const-string v1, "minUpdateDistanceMeters"

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-static {p1, v2, v0, v1}, Lcom/ninja/engine/ih;->OooO0o(FFFLjava/lang/String;)F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0o:F

    .line 14
    .line 15
    return-object p0
.end method

.method public OooO0oo(J)Lcom/ninja/engine/Oo0OoOO$OooO0OO;
    .locals 7
    .param p1    # J
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const-wide v4, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    const-string v6, "minUpdateIntervalMillis"

    .line 7
    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    move-wide v0, p1

    .line 11
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/ih;->OooO0oo(JJJLjava/lang/String;)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    iput-wide p1, p0, Lcom/ninja/engine/Oo0OoOO$OooO0OO;->OooO0o0:J

    .line 16
    .line 17
    return-object p0
.end method
