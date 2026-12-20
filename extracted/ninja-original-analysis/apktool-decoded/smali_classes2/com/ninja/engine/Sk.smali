.class public final Lcom/ninja/engine/Sk;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0Oo0o00;


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

.field public OooOo0:Z

.field public final OooOo00:Lcom/ninja/engine/xt;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/xt;)V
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
    iput-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iput-object p1, p0, Lcom/ninja/engine/Sk;->OooOo00:Lcom/ninja/engine/xt;

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 17
    .line 18
    const-string v0, "sink == null"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1
.end method


# virtual methods
.method public OooO([BII)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->o0000OoO([BII)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p2, "closed"

    .line 18
    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public OooO0o()Lcom/ninja/engine/o0Oo0Oo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()Lcom/ninja/engine/Iz;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOo00:Lcom/ninja/engine/xt;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/xt;->OooO0oO()Lcom/ninja/engine/Iz;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p2, "closed"

    .line 17
    .line 18
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1
.end method

.method public OooOo(I)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "closed"

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public OooOo0()Lcom/ninja/engine/o0Oo0o00;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->o00000oo()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    cmp-long v4, v0, v2

    .line 14
    .line 15
    if-lez v4, :cond_0

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/Sk;->OooOo00:Lcom/ninja/engine/xt;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 20
    .line 21
    invoke-interface {v2, v3, v0, v1}, Lcom/ninja/engine/xt;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-object p0

    .line 25
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v1, "closed"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0
.end method

.method public OooOo0O(I)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000oo0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "closed"

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public OooOo0o(I)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o000Oo0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "closed"

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public OooOoO(J)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0000oOo(J)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p2, "closed"

    .line 18
    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public OooOoo(Lcom/ninja/engine/du;J)Lcom/ninja/engine/o0Oo0o00;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-lez v2, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    invoke-interface {p1, v0, p2, p3}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    const-wide/16 v2, -0x1

    .line 14
    .line 15
    cmp-long v4, v0, v2

    .line 16
    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    sub-long/2addr p2, v0

    .line 20
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Ljava/io/EOFException;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    return-object p0
.end method

.method public Oooo000(I)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000oO0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "closed"

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public Oooo00o(I)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "closed"

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public OoooO00()Lcom/ninja/engine/o0Oo0o00;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0Oo;->OooO0o0()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    cmp-long v4, v0, v2

    .line 14
    .line 15
    if-lez v4, :cond_0

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/Sk;->OooOo00:Lcom/ninja/engine/xt;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 20
    .line 21
    invoke-interface {v2, v3, v0, v1}, Lcom/ninja/engine/xt;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-object p0

    .line 25
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v1, "closed"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0
.end method

.method public OoooOOo(I)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000ooO(I)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "closed"

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public OoooOoo(Ljava/lang/String;)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o000Ooo(Ljava/lang/String;)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "closed"

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public OooooOO(Lcom/ninja/engine/du;)J
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    const-wide/16 v3, 0x2000

    .line 8
    .line 9
    invoke-interface {p1, v2, v3, v4}, Lcom/ninja/engine/du;->Oooo0(Lcom/ninja/engine/o0Oo0Oo;J)J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    const-wide/16 v4, -0x1

    .line 14
    .line 15
    cmp-long v6, v2, v4

    .line 16
    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    add-long/2addr v0, v2

    .line 20
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-wide v0

    .line 25
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    const-string v0, "source == null"

    .line 28
    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1
.end method

.method public Ooooooo(Ljava/lang/String;II)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->o000O0O(Ljava/lang/String;II)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p2, "closed"

    .line 18
    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public close()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 7
    .line 8
    iget-wide v1, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 9
    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    cmp-long v5, v1, v3

    .line 13
    .line 14
    if-lez v5, :cond_1

    .line 15
    .line 16
    iget-object v3, p0, Lcom/ninja/engine/Sk;->OooOo00:Lcom/ninja/engine/xt;

    .line 17
    .line 18
    invoke-interface {v3, v0, v1, v2}, Lcom/ninja/engine/xt;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 25
    :goto_1
    :try_start_1
    iget-object v1, p0, Lcom/ninja/engine/Sk;->OooOo00:Lcom/ninja/engine/xt;

    .line 26
    .line 27
    invoke-interface {v1}, Lcom/ninja/engine/xt;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 28
    .line 29
    .line 30
    goto :goto_2

    .line 31
    :catchall_1
    move-exception v1

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    move-object v0, v1

    .line 35
    :cond_2
    :goto_2
    const/4 v1, 0x1

    .line 36
    iput-boolean v1, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-static {v0}, Lcom/ninja/engine/eF;->OooO0o(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    :cond_3
    return-void
.end method

.method public flush()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    iget-wide v1, v0, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 8
    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    cmp-long v5, v1, v3

    .line 12
    .line 13
    if-lez v5, :cond_0

    .line 14
    .line 15
    iget-object v3, p0, Lcom/ninja/engine/Sk;->OooOo00:Lcom/ninja/engine/xt;

    .line 16
    .line 17
    invoke-interface {v3, v0, v1, v2}, Lcom/ninja/engine/xt;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOo00:Lcom/ninja/engine/xt;

    .line 21
    .line 22
    invoke-interface {v0}, Lcom/ninja/engine/xt;->flush()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v1, "closed"

    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method

.method public o000000o([B)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000Oo([B)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "closed"

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public o0000O0O(J)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0O(J)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p2, "closed"

    .line 18
    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public o0000oO(J)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0000oOO(J)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p2, "closed"

    .line 18
    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public o0000oo(Ljava/lang/String;IILjava/nio/charset/Charset;)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/ninja/engine/o0Oo0Oo;->o000(Ljava/lang/String;IILjava/nio/charset/Charset;)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p2, "closed"

    .line 18
    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public o000OO()Ljava/io/OutputStream;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/Sk$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/Sk$OooO00o;-><init>(Lcom/ninja/engine/Sk;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public o00O0O(Ljava/lang/String;Ljava/nio/charset/Charset;)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o000O000(Ljava/lang/String;Ljava/nio/charset/Charset;)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p2, "closed"

    .line 18
    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public o0OoOo0(J)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0o(J)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p2, "closed"

    .line 18
    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public o0ooOO0(Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/o0Oo0o00;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000Oo0(Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/o0Oo0Oo;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "closed"

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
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
    iget-object v1, p0, Lcom/ninja/engine/Sk;->OooOo00:Lcom/ninja/engine/xt;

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

.method public write(Ljava/nio/ByteBuffer;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->write(Ljava/nio/ByteBuffer;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    .line 12
    .line 13
    .line 14
    return p1

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "closed"

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method
