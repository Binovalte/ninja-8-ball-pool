.class public Lcom/ninja/engine/Rq;
.super Lcom/ninja/engine/o0OO00OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/o0OO00OO<",
        "Lcom/ninja/engine/Lq;",
        "Landroid/graphics/Path;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO:Lcom/ninja/engine/Lq;

.field public final OooOO0:Landroid/graphics/Path;


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ninja/engine/O0<",
            "Lcom/ninja/engine/Lq;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/o0OO00OO;-><init>(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/ninja/engine/Lq;

    .line 5
    .line 6
    invoke-direct {p1}, Lcom/ninja/engine/Lq;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/Rq;->OooO:Lcom/ninja/engine/Lq;

    .line 10
    .line 11
    new-instance p1, Landroid/graphics/Path;

    .line 12
    .line 13
    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/ninja/engine/Rq;->OooOO0:Landroid/graphics/Path;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO(Lcom/ninja/engine/O0;F)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Rq;->OooOOOo(Lcom/ninja/engine/O0;F)Landroid/graphics/Path;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOOOo(Lcom/ninja/engine/O0;F)Landroid/graphics/Path;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/O0<",
            "Lcom/ninja/engine/Lq;",
            ">;F)",
            "Landroid/graphics/Path;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/O0;->OooO0O0:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/Lq;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/ninja/engine/O0;->OooO0OO:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Lcom/ninja/engine/Lq;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/Rq;->OooO:Lcom/ninja/engine/Lq;

    .line 10
    .line 11
    invoke-virtual {v1, v0, p1, p2}, Lcom/ninja/engine/Lq;->OooO0OO(Lcom/ninja/engine/Lq;Lcom/ninja/engine/Lq;F)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/ninja/engine/Rq;->OooO:Lcom/ninja/engine/Lq;

    .line 15
    .line 16
    iget-object p2, p0, Lcom/ninja/engine/Rq;->OooOO0:Landroid/graphics/Path;

    .line 17
    .line 18
    invoke-static {p1, p2}, Lcom/ninja/engine/A6;->OooO(Lcom/ninja/engine/Lq;Landroid/graphics/Path;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/ninja/engine/Rq;->OooOO0:Landroid/graphics/Path;

    .line 22
    .line 23
    return-object p1
.end method
