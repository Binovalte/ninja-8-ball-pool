.class public final Lcom/ninja/engine/Tk;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0Oo0o0O;


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

.field public OooOo0:Z

.field public final OooOo00:Lcom/ninja/engine/du;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/du;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/o0Oo0Oo;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/ninja/engine/o0Oo0Oo;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iput-object p1, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 17
    .line 18
    const-string v0, "source == null"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1
.end method


# virtual methods
.method public OooO0o()Lcom/ninja/engine/o0Oo0Oo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()Lcom/ninja/engine/Iz;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/du;->OooO0oO()Lcom/ninja/engine/Iz;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOOO(JLcom/ninja/engine/o0Ooo00O;II)Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Tk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_5

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    cmp-long v3, p1, v0

    .line 9
    .line 10
    if-ltz v3, :cond_4

    .line 11
    .line 12
    if-ltz p4, :cond_4

    .line 13
    .line 14
    if-ltz p5, :cond_4

    .line 15
    .line 16
    invoke-virtual {p3}, Lcom/ninja/engine/o0Ooo00O;->OoooO0()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    sub-int/2addr v0, p4

    .line 21
    if-ge v0, p5, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    if-ge v0, p5, :cond_3

    .line 26
    .line 27
    int-to-long v3, v0

    .line 28
    add-long/2addr v3, p1

    .line 29
    const-wide/16 v5, 0x1

    .line 30
    .line 31
    add-long/2addr v5, v3

    .line 32
    invoke-virtual {p0, v5, v6}, Lcom/ninja/engine/Tk;->o00Ooo(J)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    return v2

    .line 39
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 40
    .line 41
    invoke-virtual {v1, v3, v4}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0OO(J)B

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    add-int v3, p4, v0

    .line 46
    .line 47
    invoke-virtual {p3, v3}, Lcom/ninja/engine/o0Ooo00O;->OooOOo(I)B

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eq v1, v3, :cond_2

    .line 52
    .line 53
    return v2

    .line 54
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    const/4 p1, 0x1

    .line 58
    return p1

    .line 59
    :cond_4
    :goto_1
    return v2

    .line 60
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string p2, "closed"

    .line 63
    .line 64
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p1
.end method

.method public OooOOOo(Lcom/ninja/engine/o0Ooo00O;J)J
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Tk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->OooOOOo(Lcom/ninja/engine/o0Ooo00O;J)J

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
    return-wide v0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 19
    .line 20
    iget-wide v4, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 21
    .line 22
    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 23
    .line 24
    const-wide/16 v6, 0x2000

    .line 25
    .line 26
    invoke-interface {v1, v0, v6, v7}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    cmp-long v6, v0, v2

    .line 31
    .line 32
    if-nez v6, :cond_1

    .line 33
    .line 34
    return-wide v2

    .line 35
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/o0Ooo00O;->OoooO0()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    int-to-long v0, v0

    .line 40
    sub-long/2addr v4, v0

    .line 41
    const-wide/16 v0, 0x1

    .line 42
    .line 43
    add-long/2addr v4, v0

    .line 44
    invoke-static {p2, p3, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 45
    .line 46
    .line 47
    move-result-wide p2

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p2, "closed"

    .line 52
    .line 53
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public OooOOo0(J)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->OooOOo0(J)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public OooOo00(J)Lcom/ninja/engine/o0Ooo00O;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->OooOo00(J)Lcom/ninja/engine/o0Ooo00O;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public OooOooO()[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->OooooOO(Lcom/ninja/engine/du;)J

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->OooOooO()[B

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public OooOooo()Lcom/ninja/engine/o0Oo0Oo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo()Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Tk;->o0000OO0(B)J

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
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 14
    .line 15
    iget-wide v0, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 16
    .line 17
    const-wide/16 v2, 0x0

    .line 18
    .line 19
    cmp-long v4, v0, v2

    .line 20
    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->OooOOo0(J)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    return-object v0

    .line 30
    :cond_1
    iget-object v2, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 31
    .line 32
    invoke-virtual {v2, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->o00oO0O(J)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method

.method public Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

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
    iget-boolean v2, p0, Lcom/ninja/engine/Tk;->OooOo0:Z

    .line 10
    .line 11
    if-nez v2, :cond_1

    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 14
    .line 15
    iget-wide v3, v2, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 16
    .line 17
    cmp-long v5, v3, v0

    .line 18
    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 22
    .line 23
    const-wide/16 v3, 0x2000

    .line 24
    .line 25
    invoke-interface {v0, v2, v3, v4}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    const-wide/16 v2, -0x1

    .line 30
    .line 31
    cmp-long v4, v0, v2

    .line 32
    .line 33
    if-nez v4, :cond_0

    .line 34
    .line 35
    return-wide v2

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 37
    .line 38
    iget-wide v0, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 39
    .line 40
    invoke-static {p2, p3, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 41
    .line 42
    .line 43
    move-result-wide p2

    .line 44
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 45
    .line 46
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 47
    .line 48
    .line 49
    move-result-wide p1

    .line 50
    return-wide p1

    .line 51
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p2, "closed"

    .line 54
    .line 55
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v1, "byteCount < 0: "

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p1

    .line 82
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 83
    .line 84
    const-string p2, "sink == null"

    .line 85
    .line 86
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p1
.end method

.method public Oooo00O()Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Tk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->Oooo00O()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 16
    .line 17
    const-wide/16 v2, 0x2000

    .line 18
    .line 19
    invoke-interface {v0, v1, v2, v3}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    const-wide/16 v2, -0x1

    .line 24
    .line 25
    cmp-long v4, v0, v2

    .line 26
    .line 27
    if-nez v4, :cond_0

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    :goto_0
    return v0

    .line 33
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string v1, "closed"

    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0
.end method

.method public Oooo0o(BJ)J
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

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
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/Tk;->Oooo0oo(BJJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    return-wide p1
.end method

.method public Oooo0o0(Lcom/ninja/engine/o0Oo0Oo;J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p2, p3}, Lcom/ninja/engine/Tk;->o0000O0(J)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0o0(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :catch_0
    move-exception p2

    .line 11
    iget-object p3, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 12
    .line 13
    invoke-virtual {p1, p3}, Lcom/ninja/engine/o0Oo0Oo;->OooooOO(Lcom/ninja/engine/du;)J

    .line 14
    .line 15
    .line 16
    throw p2
.end method

.method public Oooo0oO(Lcom/ninja/engine/xt;)J
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    move-wide v2, v0

    .line 6
    :cond_0
    :goto_0
    iget-object v4, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 7
    .line 8
    iget-object v5, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 9
    .line 10
    const-wide/16 v6, 0x2000

    .line 11
    .line 12
    invoke-interface {v4, v5, v6, v7}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 13
    .line 14
    .line 15
    move-result-wide v4

    .line 16
    const-wide/16 v6, -0x1

    .line 17
    .line 18
    cmp-long v8, v4, v6

    .line 19
    .line 20
    iget-object v4, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 21
    .line 22
    if-eqz v8, :cond_1

    .line 23
    .line 24
    invoke-virtual {v4}, Lcom/ninja/engine/o0Oo0Oo;->OooO0o0()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    cmp-long v6, v4, v0

    .line 29
    .line 30
    if-lez v6, :cond_0

    .line 31
    .line 32
    add-long/2addr v2, v4

    .line 33
    iget-object v6, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 34
    .line 35
    invoke-interface {p1, v6, v4, v5}, Lcom/ninja/engine/xt;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {v4}, Lcom/ninja/engine/o0Oo0Oo;->o00000oo()J

    .line 40
    .line 41
    .line 42
    move-result-wide v4

    .line 43
    cmp-long v6, v4, v0

    .line 44
    .line 45
    if-lez v6, :cond_2

    .line 46
    .line 47
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->o00000oo()J

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    add-long/2addr v2, v0

    .line 54
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->o00000oo()J

    .line 57
    .line 58
    .line 59
    move-result-wide v4

    .line 60
    invoke-interface {p1, v0, v4, v5}, Lcom/ninja/engine/xt;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-wide v2

    .line 64
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 65
    .line 66
    const-string v0, "sink == null"

    .line 67
    .line 68
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p1
.end method

.method public Oooo0oo(BJJ)J
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Tk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    cmp-long v2, p2, v0

    .line 8
    .line 9
    if-ltz v2, :cond_3

    .line 10
    .line 11
    cmp-long v0, p4, p2

    .line 12
    .line 13
    if-ltz v0, :cond_3

    .line 14
    .line 15
    :goto_0
    const-wide/16 v7, -0x1

    .line 16
    .line 17
    cmp-long v0, p2, p4

    .line 18
    .line 19
    if-gez v0, :cond_2

    .line 20
    .line 21
    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 22
    .line 23
    move v2, p1

    .line 24
    move-wide v3, p2

    .line 25
    move-wide v5, p4

    .line 26
    invoke-virtual/range {v1 .. v6}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0oo(BJJ)J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    cmp-long v2, v0, v7

    .line 31
    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    return-wide v0

    .line 35
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 36
    .line 37
    iget-wide v1, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 38
    .line 39
    cmp-long v3, v1, p4

    .line 40
    .line 41
    if-gez v3, :cond_2

    .line 42
    .line 43
    iget-object v3, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 44
    .line 45
    const-wide/16 v4, 0x2000

    .line 46
    .line 47
    invoke-interface {v3, v0, v4, v5}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 48
    .line 49
    .line 50
    move-result-wide v3

    .line 51
    cmp-long v0, v3, v7

    .line 52
    .line 53
    if-nez v0, :cond_1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    invoke-static {p2, p3, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 57
    .line 58
    .line 59
    move-result-wide p2

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    :goto_1
    return-wide v7

    .line 62
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 63
    .line 64
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    const/4 p4, 0x2

    .line 73
    new-array p4, p4, [Ljava/lang/Object;

    .line 74
    .line 75
    const/4 p5, 0x0

    .line 76
    aput-object p2, p4, p5

    .line 77
    .line 78
    const/4 p2, 0x1

    .line 79
    aput-object p3, p4, p2

    .line 80
    .line 81
    const-string p2, "fromIndex=%s toIndex=%s"

    .line 82
    .line 83
    invoke-static {p2, p4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p1

    .line 91
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 92
    .line 93
    const-string p2, "closed"

    .line 94
    .line 95
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw p1
.end method

.method public OoooO(J)Ljava/lang/String;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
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
    move-wide v4, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    add-long v4, p1, v0

    .line 21
    .line 22
    :goto_0
    const/16 v7, 0xa

    .line 23
    .line 24
    const-wide/16 v8, 0x0

    .line 25
    .line 26
    move-object v6, p0

    .line 27
    move-wide v10, v4

    .line 28
    invoke-virtual/range {v6 .. v11}, Lcom/ninja/engine/Tk;->Oooo0oo(BJJ)J

    .line 29
    .line 30
    .line 31
    move-result-wide v6

    .line 32
    const-wide/16 v8, -0x1

    .line 33
    .line 34
    cmp-long v10, v6, v8

    .line 35
    .line 36
    if-eqz v10, :cond_1

    .line 37
    .line 38
    iget-object p1, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 39
    .line 40
    invoke-virtual {p1, v6, v7}, Lcom/ninja/engine/o0Oo0Oo;->o00oO0O(J)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_1
    cmp-long v6, v4, v2

    .line 46
    .line 47
    if-gez v6, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0, v4, v5}, Lcom/ninja/engine/Tk;->o00Ooo(J)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    iget-object v2, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 56
    .line 57
    sub-long v6, v4, v0

    .line 58
    .line 59
    invoke-virtual {v2, v6, v7}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0OO(J)B

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    const/16 v3, 0xd

    .line 64
    .line 65
    if-ne v2, v3, :cond_2

    .line 66
    .line 67
    add-long/2addr v0, v4

    .line 68
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->o00Ooo(J)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 75
    .line 76
    invoke-virtual {v0, v4, v5}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0OO(J)B

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    const/16 v1, 0xa

    .line 81
    .line 82
    if-ne v0, v1, :cond_2

    .line 83
    .line 84
    iget-object p1, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 85
    .line 86
    invoke-virtual {p1, v4, v5}, Lcom/ninja/engine/o0Oo0Oo;->o00oO0O(J)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    return-object p1

    .line 91
    :cond_2
    new-instance v6, Lcom/ninja/engine/o0Oo0Oo;

    .line 92
    .line 93
    invoke-direct {v6}, Lcom/ninja/engine/o0Oo0Oo;-><init>()V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 97
    .line 98
    const-wide/16 v1, 0x20

    .line 99
    .line 100
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->o00000oo()J

    .line 101
    .line 102
    .line 103
    move-result-wide v3

    .line 104
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 105
    .line 106
    .line 107
    move-result-wide v4

    .line 108
    const-wide/16 v2, 0x0

    .line 109
    .line 110
    move-object v1, v6

    .line 111
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/o0Oo0Oo;->OooOO0(Lcom/ninja/engine/o0Oo0Oo;JJ)Lcom/ninja/engine/o0Oo0Oo;

    .line 112
    .line 113
    .line 114
    new-instance v0, Ljava/io/EOFException;

    .line 115
    .line 116
    new-instance v1, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    const-string v2, "\\n not found: limit="

    .line 122
    .line 123
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    iget-object v2, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 127
    .line 128
    invoke-virtual {v2}, Lcom/ninja/engine/o0Oo0Oo;->o00000oo()J

    .line 129
    .line 130
    .line 131
    move-result-wide v2

    .line 132
    invoke-static {v2, v3, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 133
    .line 134
    .line 135
    move-result-wide p1

    .line 136
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string p1, " content="

    .line 140
    .line 141
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v6}, Lcom/ninja/engine/o0Oo0Oo;->ooOO()Lcom/ninja/engine/o0Ooo00O;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {p1}, Lcom/ninja/engine/o0Ooo00O;->OooOOoo()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    const/16 p1, 0x2026

    .line 156
    .line 157
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-direct {v0, p1}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw v0

    .line 168
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 169
    .line 170
    new-instance v1, Ljava/lang/StringBuilder;

    .line 171
    .line 172
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 173
    .line 174
    .line 175
    const-string v2, "limit < 0: "

    .line 176
    .line 177
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw v0
.end method

.method public OoooO0()J
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const-wide/16 v1, 0x1

    .line 3
    .line 4
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    add-int/lit8 v3, v2, 0x1

    .line 10
    .line 11
    int-to-long v4, v3

    .line 12
    invoke-virtual {p0, v4, v5}, Lcom/ninja/engine/Tk;->o00Ooo(J)Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-eqz v4, :cond_4

    .line 17
    .line 18
    iget-object v4, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 19
    .line 20
    int-to-long v5, v2

    .line 21
    invoke-virtual {v4, v5, v6}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0OO(J)B

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    const/16 v5, 0x30

    .line 26
    .line 27
    if-lt v4, v5, :cond_0

    .line 28
    .line 29
    const/16 v5, 0x39

    .line 30
    .line 31
    if-le v4, v5, :cond_1

    .line 32
    .line 33
    :cond_0
    if-nez v2, :cond_2

    .line 34
    .line 35
    const/16 v5, 0x2d

    .line 36
    .line 37
    if-eq v4, v5, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v2, v3

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    :goto_1
    if-eqz v2, :cond_3

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_3
    new-instance v2, Ljava/lang/NumberFormatException;

    .line 46
    .line 47
    invoke-static {v4}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    new-array v0, v0, [Ljava/lang/Object;

    .line 52
    .line 53
    aput-object v3, v0, v1

    .line 54
    .line 55
    const-string v1, "Expected leading [0-9] or \'-\' character but was %#x"

    .line 56
    .line 57
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-direct {v2, v0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v2

    .line 65
    :cond_4
    :goto_2
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->OoooO0()J

    .line 68
    .line 69
    .line 70
    move-result-wide v0

    .line 71
    return-wide v0
.end method

.method public OooooO0(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->OooooOO(Lcom/ninja/engine/du;)J

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->OooooO0(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string v0, "charset == null"

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1
.end method

.method public Oooooo0()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x1

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0OO(J)B

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    and-int/lit16 v1, v0, 0xe0

    .line 15
    .line 16
    const/16 v2, 0xc0

    .line 17
    .line 18
    if-ne v1, v2, :cond_0

    .line 19
    .line 20
    const-wide/16 v0, 0x2

    .line 21
    .line 22
    :goto_0
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    and-int/lit16 v1, v0, 0xf0

    .line 27
    .line 28
    const/16 v2, 0xe0

    .line 29
    .line 30
    if-ne v1, v2, :cond_1

    .line 31
    .line 32
    const-wide/16 v0, 0x3

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    and-int/lit16 v0, v0, 0xf8

    .line 36
    .line 37
    const/16 v1, 0xf0

    .line 38
    .line 39
    if-ne v0, v1, :cond_2

    .line 40
    .line 41
    const-wide/16 v0, 0x4

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->Oooooo0()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    return v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Tk;->OooOo0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/Tk;->OooOo0:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/ninja/engine/du;->close()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->OooO0OO()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Tk;->OooOo0:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method

.method public o00000(JLjava/nio/charset/Charset;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 2
    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->o00000(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    .line 15
    const-string p2, "charset == null"

    .line 16
    .line 17
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public o000000()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->OooooOO(Lcom/ninja/engine/du;)J

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->o000000()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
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
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/Tk;->OooOOOo(Lcom/ninja/engine/o0Ooo00O;J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public o00000O0(JLcom/ninja/engine/o0Ooo00O;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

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
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/Tk;->OooOOOO(JLcom/ninja/engine/o0Ooo00O;II)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public o00000OO()S
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x2

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->o00000OO()S

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public o00000Oo(Lcom/ninja/engine/o0Ooo00O;J)J
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Tk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->o00000Oo(Lcom/ninja/engine/o0Ooo00O;J)J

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
    return-wide v0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 19
    .line 20
    iget-wide v4, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 21
    .line 22
    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 23
    .line 24
    const-wide/16 v6, 0x2000

    .line 25
    .line 26
    invoke-interface {v1, v0, v6, v7}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    cmp-long v6, v0, v2

    .line 31
    .line 32
    if-nez v6, :cond_1

    .line 33
    .line 34
    return-wide v2

    .line 35
    :cond_1
    invoke-static {p2, p3, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 36
    .line 37
    .line 38
    move-result-wide p2

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p2, "closed"

    .line 43
    .line 44
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p1
.end method

.method public o00000o0()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->o00000o0()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public o00000oO(Lcom/ninja/engine/o0Ooo00O;)J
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
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/Tk;->o00000Oo(Lcom/ninja/engine/o0Ooo00O;J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public o0000O0(J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Tk;->o00Ooo(J)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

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

.method public o0000OO()J
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const-wide/16 v1, 0x1

    .line 3
    .line 4
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    add-int/lit8 v3, v2, 0x1

    .line 10
    .line 11
    int-to-long v4, v3

    .line 12
    invoke-virtual {p0, v4, v5}, Lcom/ninja/engine/Tk;->o00Ooo(J)Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-eqz v4, :cond_5

    .line 17
    .line 18
    iget-object v4, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 19
    .line 20
    int-to-long v5, v2

    .line 21
    invoke-virtual {v4, v5, v6}, Lcom/ninja/engine/o0Oo0Oo;->Oooo0OO(J)B

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    const/16 v5, 0x30

    .line 26
    .line 27
    if-lt v4, v5, :cond_0

    .line 28
    .line 29
    const/16 v5, 0x39

    .line 30
    .line 31
    if-le v4, v5, :cond_2

    .line 32
    .line 33
    :cond_0
    const/16 v5, 0x61

    .line 34
    .line 35
    if-lt v4, v5, :cond_1

    .line 36
    .line 37
    const/16 v5, 0x66

    .line 38
    .line 39
    if-le v4, v5, :cond_2

    .line 40
    .line 41
    :cond_1
    const/16 v5, 0x41

    .line 42
    .line 43
    if-lt v4, v5, :cond_3

    .line 44
    .line 45
    const/16 v5, 0x46

    .line 46
    .line 47
    if-le v4, v5, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move v2, v3

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    :goto_1
    if-eqz v2, :cond_4

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_4
    new-instance v2, Ljava/lang/NumberFormatException;

    .line 56
    .line 57
    invoke-static {v4}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    new-array v0, v0, [Ljava/lang/Object;

    .line 62
    .line 63
    aput-object v3, v0, v1

    .line 64
    .line 65
    const-string v1, "Expected leading [0-9a-fA-F] character but was %#x"

    .line 66
    .line 67
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-direct {v2, v0}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw v2

    .line 75
    :cond_5
    :goto_2
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->o0000OO()J

    .line 78
    .line 79
    .line 80
    move-result-wide v0

    .line 81
    return-wide v0
.end method

.method public o0000OO0(B)J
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
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/Tk;->Oooo0oo(BJJ)J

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
    new-instance v0, Lcom/ninja/engine/Tk$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/Tk$OooO00o;-><init>(Lcom/ninja/engine/Tk;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public o00Ooo(J)Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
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
    iget-boolean v0, p0, Lcom/ninja/engine/Tk;->OooOo0:Z

    .line 8
    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 12
    .line 13
    iget-wide v1, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 14
    .line 15
    cmp-long v3, v1, p1

    .line 16
    .line 17
    if-gez v3, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 20
    .line 21
    const-wide/16 v2, 0x2000

    .line 22
    .line 23
    invoke-interface {v1, v0, v2, v3}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    const-wide/16 v2, -0x1

    .line 28
    .line 29
    cmp-long v4, v0, v2

    .line 30
    .line 31
    if-nez v4, :cond_0

    .line 32
    .line 33
    const/4 p1, 0x0

    .line 34
    return p1

    .line 35
    :cond_1
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string p2, "closed"

    .line 40
    .line 41
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1

    .line 45
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 46
    .line 47
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v2, "byteCount < 0: "

    .line 53
    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v0
.end method

.method public o0O0O00(J)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0O0O00(J)[B

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public o0OOO0o()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x4

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->o0OOO0o()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public o0ooOOo()Ljava/lang/String;
    .locals 2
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
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->OoooO(J)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public o0ooOoO(Lcom/ninja/engine/Ac;)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Tk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/o0Oo0Oo;->o0OO00O(Lcom/ninja/engine/Ac;Z)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, -0x1

    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    const/4 v2, -0x2

    .line 17
    if-ne v0, v2, :cond_2

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 22
    .line 23
    const-wide/16 v3, 0x2000

    .line 24
    .line 25
    invoke-interface {v0, v2, v3, v4}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    const-wide/16 v4, -0x1

    .line 30
    .line 31
    cmp-long v0, v2, v4

    .line 32
    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    iget-object p1, p1, Lcom/ninja/engine/Ac;->OooOOoo:[Lcom/ninja/engine/o0Ooo00O;

    .line 37
    .line 38
    aget-object p1, p1, v0

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/ninja/engine/o0Ooo00O;->OoooO0()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 45
    .line 46
    int-to-long v2, p1

    .line 47
    invoke-virtual {v1, v2, v3}, Lcom/ninja/engine/o0Oo0Oo;->skip(J)V

    .line 48
    .line 49
    .line 50
    return v0

    .line 51
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string v0, "closed"

    .line 54
    .line 55
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1
.end method

.method public ooOO()Lcom/ninja/engine/o0Ooo00O;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->OooooOO(Lcom/ninja/engine/du;)J

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->ooOO()Lcom/ninja/engine/o0Ooo00O;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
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
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    iget-wide v1, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-nez v5, :cond_0

    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    const-wide/16 v2, 0x2000

    invoke-interface {v1, v0, v2, v3}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    move-result-wide v0

    const-wide/16 v2, -0x1

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->read(Ljava/nio/ByteBuffer;)I

    move-result p1

    return p1
.end method

.method public read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/ninja/engine/Tk;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    array-length v0, p1

    int-to-long v1, v0

    int-to-long v3, p2

    int-to-long v7, p3

    move-wide v5, v7

    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/eF;->OooO0O0(JJJ)V

    iget-object p3, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    iget-wide v0, p3, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    const-wide/16 v1, 0x2000

    invoke-interface {v0, p3, v1, v2}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    move-result-wide v0

    const-wide/16 v2, -0x1

    cmp-long p3, v0, v2

    if-nez p3, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    iget-object p3, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    iget-wide v0, p3, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    invoke-static {v7, v8, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    long-to-int p3, v0

    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->read([BII)I

    move-result p1

    return p1
.end method

.method public readByte()B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x1

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->readByte()B

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public readFully([B)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    array-length v0, p1

    .line 2
    int-to-long v0, v0

    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->o0000O0(J)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->readFully([B)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catch_0
    move-exception v0

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 15
    .line 16
    iget-wide v3, v2, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 17
    .line 18
    const-wide/16 v5, 0x0

    .line 19
    .line 20
    cmp-long v7, v3, v5

    .line 21
    .line 22
    if-lez v7, :cond_1

    .line 23
    .line 24
    long-to-int v4, v3

    .line 25
    invoke-virtual {v2, p1, v1, v4}, Lcom/ninja/engine/o0Oo0Oo;->read([BII)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, -0x1

    .line 30
    if-eq v2, v3, :cond_0

    .line 31
    .line 32
    add-int/2addr v1, v2

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :cond_1
    throw v0
.end method

.method public readInt()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x4

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->readInt()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public readLong()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->readLong()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public readShort()S
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x2

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/Tk;->o0000O0(J)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->readShort()S

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public skip(J)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Tk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    :goto_0
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    cmp-long v2, p1, v0

    .line 8
    .line 9
    if-lez v2, :cond_2

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 12
    .line 13
    iget-wide v3, v2, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 14
    .line 15
    cmp-long v5, v3, v0

    .line 16
    .line 17
    if-nez v5, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 20
    .line 21
    const-wide/16 v3, 0x2000

    .line 22
    .line 23
    invoke-interface {v0, v2, v3, v4}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    const-wide/16 v2, -0x1

    .line 28
    .line 29
    cmp-long v4, v0, v2

    .line 30
    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :cond_1
    :goto_1
    iget-object v0, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->o00000oo()J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    iget-object v2, p0, Lcom/ninja/engine/Tk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 51
    .line 52
    invoke-virtual {v2, v0, v1}, Lcom/ninja/engine/o0Oo0Oo;->skip(J)V

    .line 53
    .line 54
    .line 55
    sub-long/2addr p1, v0

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    return-void

    .line 58
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string p2, "closed"

    .line 61
    .line 62
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "buffer("

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/Tk;->OooOo00:Lcom/ninja/engine/du;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ")"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method
