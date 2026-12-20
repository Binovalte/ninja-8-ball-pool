.class public final Lcom/ninja/engine/BD;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements Lcom/ninja/engine/oooo0o0o;


# annotations
.annotation build Lcom/ninja/engine/qt;
    version = "1.3"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Lcom/ninja/engine/wD;",
        ">;",
        "Lcom/ninja/engine/oooo0o0o;"
    }
.end annotation


# instance fields
.field public final OooOOoo:J

.field public final OooOo0:J

.field public OooOo00:Z

.field public OooOo0O:J


# direct methods
.method public constructor <init>(JJJ)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p3, p0, Lcom/ninja/engine/BD;->OooOOoo:J

    const-wide/16 v0, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x1

    cmp-long v4, p5, v0

    invoke-static {p1, p2, p3, p4}, Lcom/ninja/engine/P7;->OooO00o(JJ)I

    move-result v0

    if-lez v4, :cond_0

    if-gtz v0, :cond_1

    :goto_0
    const/4 v2, 0x1

    goto :goto_1

    :cond_0
    if-ltz v0, :cond_1

    goto :goto_0

    :cond_1
    :goto_1
    iput-boolean v2, p0, Lcom/ninja/engine/BD;->OooOo00:Z

    invoke-static {p5, p6}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    move-result-wide p5

    iput-wide p5, p0, Lcom/ninja/engine/BD;->OooOo0:J

    iget-boolean p5, p0, Lcom/ninja/engine/BD;->OooOo00:Z

    if-eqz p5, :cond_2

    goto :goto_2

    :cond_2
    move-wide p1, p3

    :goto_2
    iput-wide p1, p0, Lcom/ninja/engine/BD;->OooOo0O:J

    return-void
.end method

.method public synthetic constructor <init>(JJJLcom/ninja/engine/oOO000oo;)V
    .locals 0

    .line 2
    invoke-direct/range {p0 .. p6}, Lcom/ninja/engine/BD;-><init>(JJJ)V

    return-void
.end method


# virtual methods
.method public OooO00o()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/BD;->OooOo0O:J

    .line 2
    .line 3
    iget-wide v2, p0, Lcom/ninja/engine/BD;->OooOOoo:J

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_1

    .line 8
    .line 9
    iget-boolean v2, p0, Lcom/ninja/engine/BD;->OooOo00:Z

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    iput-boolean v2, p0, Lcom/ninja/engine/BD;->OooOo00:Z

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 20
    .line 21
    .line 22
    throw v0

    .line 23
    :cond_1
    iget-wide v2, p0, Lcom/ninja/engine/BD;->OooOo0:J

    .line 24
    .line 25
    add-long/2addr v2, v0

    .line 26
    invoke-static {v2, v3}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    iput-wide v2, p0, Lcom/ninja/engine/BD;->OooOo0O:J

    .line 31
    .line 32
    :goto_0
    return-wide v0
.end method

.method public hasNext()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/BD;->OooOo00:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/BD;->OooO00o()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public remove()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Operation is not supported for read-only collection"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method
