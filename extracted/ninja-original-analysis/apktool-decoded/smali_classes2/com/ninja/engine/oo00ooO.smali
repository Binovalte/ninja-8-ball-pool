.class public Lcom/ninja/engine/oo00ooO;
.super Lcom/ninja/engine/Iz;
.source "SourceFile"


# instance fields
.field public OooO0o0:Lcom/ninja/engine/Iz;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Iz;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Iz;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/oo00ooO;->OooO0o0:Lcom/ninja/engine/Iz;

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string v0, "delegate == null"

    .line 12
    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1
.end method


# virtual methods
.method public OooO(JLjava/util/concurrent/TimeUnit;)Lcom/ninja/engine/Iz;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00ooO;->OooO0o0:Lcom/ninja/engine/Iz;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/Iz;->OooO(JLjava/util/concurrent/TimeUnit;)Lcom/ninja/engine/Iz;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO00o()Lcom/ninja/engine/Iz;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00ooO;->OooO0o0:Lcom/ninja/engine/Iz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Iz;->OooO00o()Lcom/ninja/engine/Iz;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0O0()Lcom/ninja/engine/Iz;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00ooO;->OooO0o0:Lcom/ninja/engine/Iz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Iz;->OooO0O0()Lcom/ninja/engine/Iz;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0Oo()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00ooO;->OooO0o0:Lcom/ninja/engine/Iz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Iz;->OooO0Oo()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public OooO0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00ooO;->OooO0o0:Lcom/ninja/engine/Iz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Iz;->OooO0o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0o0(J)Lcom/ninja/engine/Iz;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00ooO;->OooO0o0:Lcom/ninja/engine/Iz;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/Iz;->OooO0o0(J)Lcom/ninja/engine/Iz;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0oo()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00ooO;->OooO0o0:Lcom/ninja/engine/Iz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Iz;->OooO0oo()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00ooO;->OooO0o0:Lcom/ninja/engine/Iz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Iz;->OooOO0()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final OooOO0o()Lcom/ninja/engine/Iz;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00ooO;->OooO0o0:Lcom/ninja/engine/Iz;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooOOO0(Lcom/ninja/engine/Iz;)Lcom/ninja/engine/oo00ooO;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/ninja/engine/oo00ooO;->OooO0o0:Lcom/ninja/engine/Iz;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "delegate == null"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method
