.class public Lcom/ninja/engine/Sk$OooO00o;
.super Ljava/io/OutputStream;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Sk;->o000OO()Ljava/io/OutputStream;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/Sk;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Sk;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Sk$OooO00o;->OooOOoo:Lcom/ninja/engine/Sk;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Sk$OooO00o;->OooOOoo:Lcom/ninja/engine/Sk;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Sk;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public flush()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Sk$OooO00o;->OooOOoo:Lcom/ninja/engine/Sk;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/ninja/engine/Sk;->OooOo0:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/Sk;->flush()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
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
    iget-object v1, p0, Lcom/ninja/engine/Sk$OooO00o;->OooOOoo:Lcom/ninja/engine/Sk;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ".outputStream()"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public write(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Sk$OooO00o;->OooOOoo:Lcom/ninja/engine/Sk;

    iget-boolean v1, v0, Lcom/ninja/engine/Sk;->OooOo0:Z

    if-nez v1, :cond_0

    iget-object v0, v0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    int-to-byte p1, p1

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0Oo;->o0000o0(I)Lcom/ninja/engine/o0Oo0Oo;

    iget-object p1, p0, Lcom/ninja/engine/Sk$OooO00o;->OooOOoo:Lcom/ninja/engine/Sk;

    invoke-virtual {p1}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    return-void

    :cond_0
    new-instance p1, Ljava/io/IOException;

    const-string v0, "closed"

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public write([BII)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/Sk$OooO00o;->OooOOoo:Lcom/ninja/engine/Sk;

    iget-boolean v1, v0, Lcom/ninja/engine/Sk;->OooOo0:Z

    if-nez v1, :cond_0

    iget-object v0, v0, Lcom/ninja/engine/Sk;->OooOOoo:Lcom/ninja/engine/o0Oo0Oo;

    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/o0Oo0Oo;->o0000OoO([BII)Lcom/ninja/engine/o0Oo0Oo;

    iget-object p1, p0, Lcom/ninja/engine/Sk$OooO00o;->OooOOoo:Lcom/ninja/engine/Sk;

    invoke-virtual {p1}, Lcom/ninja/engine/Sk;->OoooO00()Lcom/ninja/engine/o0Oo0o00;

    return-void

    :cond_0
    new-instance p1, Ljava/io/IOException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
