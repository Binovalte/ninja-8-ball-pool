.class public final Lcom/ninja/engine/o0OOooo0;
.super Lcom/ninja/engine/yh;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/yh<",
        "[Z>;"
    }
.end annotation


# instance fields
.field public final OooO0Oo:[Z
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/yh;-><init>(I)V

    .line 2
    .line 3
    .line 4
    new-array p1, p1, [Z

    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/o0OOooo0;->OooO0Oo:[Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO([Z)I
    .locals 1
    .param p1    # [Z
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length p1, p1

    .line 7
    return p1
.end method

.method public bridge synthetic OooO0OO(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, [Z

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OOooo0;->OooO([Z)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final OooO0oo(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOooo0;->OooO0Oo:[Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/yh;->OooO0O0()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v2, v1, 0x1

    .line 8
    .line 9
    invoke-virtual {p0, v2}, Lcom/ninja/engine/yh;->OooO0o0(I)V

    .line 10
    .line 11
    .line 12
    aput-boolean p1, v0, v1

    .line 13
    .line 14
    return-void
.end method

.method public final OooOO0()[Z
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOooo0;->OooO0Oo:[Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/yh;->OooO0o()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    new-array v1, v1, [Z

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/yh;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, [Z

    .line 14
    .line 15
    return-object v0
.end method
