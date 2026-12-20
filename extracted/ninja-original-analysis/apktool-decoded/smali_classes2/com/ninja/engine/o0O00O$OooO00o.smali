.class public Lcom/ninja/engine/o0O00O$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/xt;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0O00O;->OooOo0(Lcom/ninja/engine/xt;)Lcom/ninja/engine/xt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/xt;

.field public final synthetic OooOo00:Lcom/ninja/engine/o0O00O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0O00O;Lcom/ninja/engine/xt;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOOoo:Lcom/ninja/engine/xt;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO0oO()Lcom/ninja/engine/Iz;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    move-wide v4, p2

    .line 6
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/eF;->OooO0O0(JJJ)V

    .line 7
    .line 8
    .line 9
    :goto_0
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    cmp-long v2, p2, v0

    .line 12
    .line 13
    if-lez v2, :cond_2

    .line 14
    .line 15
    iget-object v2, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 16
    .line 17
    :goto_1
    const-wide/32 v3, 0x10000

    .line 18
    .line 19
    .line 20
    cmp-long v5, v0, v3

    .line 21
    .line 22
    if-gez v5, :cond_1

    .line 23
    .line 24
    iget v3, v2, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 25
    .line 26
    iget v4, v2, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 27
    .line 28
    sub-int/2addr v3, v4

    .line 29
    int-to-long v3, v3

    .line 30
    add-long/2addr v0, v3

    .line 31
    cmp-long v3, v0, p2

    .line 32
    .line 33
    if-ltz v3, :cond_0

    .line 34
    .line 35
    move-wide v0, p2

    .line 36
    goto :goto_2

    .line 37
    :cond_0
    iget-object v2, v2, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    :goto_2
    iget-object v2, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/ninja/engine/o0O00O;->OooOOO()V

    .line 43
    .line 44
    .line 45
    :try_start_0
    iget-object v2, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOOoo:Lcom/ninja/engine/xt;

    .line 46
    .line 47
    invoke-interface {v2, p1, v0, v1}, Lcom/ninja/engine/xt;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    sub-long/2addr p2, v0

    .line 51
    const/4 v0, 0x1

    .line 52
    iget-object v1, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Lcom/ninja/engine/o0O00O;->OooOOOo(Z)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    goto :goto_3

    .line 60
    :catch_0
    move-exception p1

    .line 61
    :try_start_1
    iget-object p2, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 62
    .line 63
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0O00O;->OooOOOO(Ljava/io/IOException;)Ljava/io/IOException;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    :goto_3
    iget-object p2, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 69
    .line 70
    const/4 p3, 0x0

    .line 71
    invoke-virtual {p2, p3}, Lcom/ninja/engine/o0O00O;->OooOOOo(Z)V

    .line 72
    .line 73
    .line 74
    throw p1

    .line 75
    :cond_2
    return-void
.end method

.method public close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0O00O;->OooOOO()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOOoo:Lcom/ninja/engine/xt;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/ninja/engine/xt;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iget-object v1, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Lcom/ninja/engine/o0O00O;->OooOOOo(Z)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    :try_start_1
    iget-object v1, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Lcom/ninja/engine/o0O00O;->OooOOOO(Ljava/io/IOException;)Ljava/io/IOException;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-virtual {v1, v2}, Lcom/ninja/engine/o0O00O;->OooOOOo(Z)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method public flush()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0O00O;->OooOOO()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOOoo:Lcom/ninja/engine/xt;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/ninja/engine/xt;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iget-object v1, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Lcom/ninja/engine/o0O00O;->OooOOOo(Z)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    :try_start_1
    iget-object v1, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Lcom/ninja/engine/o0O00O;->OooOOOO(Ljava/io/IOException;)Ljava/io/IOException;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOo00:Lcom/ninja/engine/o0O00O;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-virtual {v1, v2}, Lcom/ninja/engine/o0O00O;->OooOOOo(Z)V

    .line 32
    .line 33
    .line 34
    throw v0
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
    const-string v1, "AsyncTimeout.sink("

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/o0O00O$OooO00o;->OooOOoo:Lcom/ninja/engine/xt;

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
