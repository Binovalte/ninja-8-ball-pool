.class public final Lcom/ninja/engine/o0o0o00O;
.super Lcom/ninja/engine/o00ooo0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/o00ooo0o<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field public OooOoO0:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o00ooo0o;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooOO0(Lcom/ninja/engine/gt;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/gt<",
            "+TK;+TV;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/ninja/engine/o0o0o00O;->OooOoO0:I

    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/ninja/engine/gt;->OooOO0(Lcom/ninja/engine/gt;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OooOO0O(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TV;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/ninja/engine/o0o0o00O;->OooOoO0:I

    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/ninja/engine/gt;->OooOO0O(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public OooOO0o(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITV;)TV;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/ninja/engine/o0o0o00O;->OooOoO0:I

    .line 3
    .line 4
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/gt;->OooOO0o(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public clear()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/ninja/engine/o0o0o00O;->OooOoO0:I

    .line 3
    .line 4
    invoke-super {p0}, Lcom/ninja/engine/gt;->clear()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0o0o00O;->OooOoO0:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lcom/ninja/engine/gt;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, Lcom/ninja/engine/o0o0o00O;->OooOoO0:I

    .line 10
    .line 11
    :cond_0
    iget v0, p0, Lcom/ninja/engine/o0o0o00O;->OooOoO0:I

    .line 12
    .line 13
    return v0
.end method

.method public put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/ninja/engine/o0o0o00O;->OooOoO0:I

    .line 3
    .line 4
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method
