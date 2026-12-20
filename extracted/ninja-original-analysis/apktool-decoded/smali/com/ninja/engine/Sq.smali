.class public Lcom/ninja/engine/Sq;
.super Lcom/ninja/engine/o0OO00oo;
.source "SourceFile"


# instance fields
.field public final OooOooO:Lcom/ninja/engine/oO00ooOO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/k;Lcom/ninja/engine/O00O00;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/o0OO00oo;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/O00O00;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/Pq;

    .line 5
    .line 6
    invoke-virtual {p2}, Lcom/ninja/engine/O00O00;->OooOO0o()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    const/4 v1, 0x0

    .line 11
    const-string v2, "__container"

    .line 12
    .line 13
    invoke-direct {v0, v2, p2, v1}, Lcom/ninja/engine/Pq;-><init>(Ljava/lang/String;Ljava/util/List;Z)V

    .line 14
    .line 15
    .line 16
    new-instance p2, Lcom/ninja/engine/oO00ooOO;

    .line 17
    .line 18
    invoke-direct {p2, p1, p0, v0}, Lcom/ninja/engine/oO00ooOO;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/o0OO00oo;Lcom/ninja/engine/Pq;)V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, Lcom/ninja/engine/Sq;->OooOooO:Lcom/ninja/engine/oO00ooOO;

    .line 22
    .line 23
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p2, p1, v0}, Lcom/ninja/engine/oO00ooOO;->OooO0O0(Ljava/util/List;Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public OooO0OO(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/ninja/engine/o0OO00oo;->OooO0OO(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/ninja/engine/Sq;->OooOooO:Lcom/ninja/engine/oO00ooOO;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/o0OO00oo;->OooOOO0:Landroid/graphics/Matrix;

    .line 7
    .line 8
    invoke-virtual {p2, p1, v0, p3}, Lcom/ninja/engine/oO00ooOO;->OooO0OO(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooOo0(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Sq;->OooOooO:Lcom/ninja/engine/oO00ooOO;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/oO00ooOO;->OooO0o(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOooo(Lcom/ninja/engine/oooooo0;ILjava/util/List;Lcom/ninja/engine/oooooo0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooooo0;",
            "I",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oooooo0;",
            ">;",
            "Lcom/ninja/engine/oooooo0;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Sq;->OooOooO:Lcom/ninja/engine/oO00ooOO;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/ninja/engine/oO00ooOO;->OooO0oo(Lcom/ninja/engine/oooooo0;ILjava/util/List;Lcom/ninja/engine/oooooo0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
