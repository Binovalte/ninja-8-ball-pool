.class public Lcom/ninja/engine/VF$OooO00o;
.super Ljava/io/FilterInputStream;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/VF;-><init>(Ljava/io/InputStream;Ljava/io/OutputStream;Lcom/ninja/engine/o00ooo0o;Lcom/ninja/engine/o00ooo0o;Lcom/ninja/engine/o00ooo0o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/VF;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/VF;Ljava/io/InputStream;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/VF$OooO00o;->OooOOoo:Lcom/ninja/engine/VF;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Ljava/io/FilterInputStream;-><init>(Ljava/io/InputStream;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public read()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/VF$OooO00o;->OooOOoo:Lcom/ninja/engine/VF;

    iget v1, v0, Lcom/ninja/engine/VF;->OooOoo0:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1

    iget v0, v0, Lcom/ninja/engine/VF;->OooOoO:I

    if-ge v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/io/IOException;

    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    throw v0

    :cond_1
    :goto_0
    invoke-super {p0}, Ljava/io/FilterInputStream;->read()I

    move-result v0

    iget-object v1, p0, Lcom/ninja/engine/VF$OooO00o;->OooOOoo:Lcom/ninja/engine/VF;

    iget v2, v1, Lcom/ninja/engine/VF;->OooOoO:I

    add-int/lit8 v2, v2, 0x1

    iput v2, v1, Lcom/ninja/engine/VF;->OooOoO:I

    return v0
.end method

.method public read([BII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/VF$OooO00o;->OooOOoo:Lcom/ninja/engine/VF;

    iget v1, v0, Lcom/ninja/engine/VF;->OooOoo0:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1

    iget v0, v0, Lcom/ninja/engine/VF;->OooOoO:I

    if-ge v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/io/IOException;

    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    throw p1

    :cond_1
    :goto_0
    invoke-super {p0, p1, p2, p3}, Ljava/io/FilterInputStream;->read([BII)I

    move-result p1

    if-lez p1, :cond_2

    iget-object p2, p0, Lcom/ninja/engine/VF$OooO00o;->OooOOoo:Lcom/ninja/engine/VF;

    iget p3, p2, Lcom/ninja/engine/VF;->OooOoO:I

    add-int/2addr p3, p1

    iput p3, p2, Lcom/ninja/engine/VF;->OooOoO:I

    :cond_2
    return p1
.end method

.method public skip(J)J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/VF$OooO00o;->OooOOoo:Lcom/ninja/engine/VF;

    .line 2
    .line 3
    iget v1, v0, Lcom/ninja/engine/VF;->OooOoo0:I

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    if-eq v1, v2, :cond_1

    .line 7
    .line 8
    iget v0, v0, Lcom/ninja/engine/VF;->OooOoO:I

    .line 9
    .line 10
    if-ge v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    .line 16
    .line 17
    .line 18
    throw p1

    .line 19
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2}, Ljava/io/FilterInputStream;->skip(J)J

    .line 20
    .line 21
    .line 22
    move-result-wide p1

    .line 23
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    cmp-long v2, p1, v0

    .line 26
    .line 27
    if-lez v2, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, Lcom/ninja/engine/VF$OooO00o;->OooOOoo:Lcom/ninja/engine/VF;

    .line 30
    .line 31
    iget v1, v0, Lcom/ninja/engine/VF;->OooOoO:I

    .line 32
    .line 33
    long-to-int v2, p1

    .line 34
    add-int/2addr v1, v2

    .line 35
    iput v1, v0, Lcom/ninja/engine/VF;->OooOoO:I

    .line 36
    .line 37
    :cond_2
    return-wide p1
.end method
