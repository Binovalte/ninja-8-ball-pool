.class public Lcom/ninja/engine/Hy;
.super Lcom/ninja/engine/O00;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O00<",
        "Lcom/ninja/engine/oOOOOO;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ninja/engine/O0<",
            "Lcom/ninja/engine/oOOOOO;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/O00;-><init>(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO(Lcom/ninja/engine/O0;F)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Hy;->OooOOOo(Lcom/ninja/engine/O0;F)Lcom/ninja/engine/oOOOOO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOOOo(Lcom/ninja/engine/O0;F)Lcom/ninja/engine/oOOOOO;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/O0<",
            "Lcom/ninja/engine/oOOOOO;",
            ">;F)",
            "Lcom/ninja/engine/oOOOOO;"
        }
    .end annotation

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    cmpl-float p2, p2, v0

    .line 4
    .line 5
    if-nez p2, :cond_1

    .line 6
    .line 7
    iget-object p2, p1, Lcom/ninja/engine/O0;->OooO0OO:Ljava/lang/Object;

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    check-cast p2, Lcom/ninja/engine/oOOOOO;

    .line 13
    .line 14
    return-object p2

    .line 15
    :cond_1
    :goto_0
    iget-object p1, p1, Lcom/ninja/engine/O0;->OooO0O0:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, Lcom/ninja/engine/oOOOOO;

    .line 18
    .line 19
    return-object p1
.end method
