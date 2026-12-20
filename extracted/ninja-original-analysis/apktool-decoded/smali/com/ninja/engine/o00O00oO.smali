.class public Lcom/ninja/engine/o00O00oO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o00O0O0o;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/o00O0O0o<",
        "Landroid/graphics/PointF;",
        "Landroid/graphics/PointF;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/o00O000o;

.field public final OooO0O0:Lcom/ninja/engine/o00O000o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/o00O000o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o00O00oO;->OooO00o:Lcom/ninja/engine/o00O000o;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/o00O00oO;->OooO0O0:Lcom/ninja/engine/o00O000o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/o0OO00OO;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0OO00OO<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Bu;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o00O00oO;->OooO00o:Lcom/ninja/engine/o00O000o;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/ninja/engine/o00O000o;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/ninja/engine/o00O00oO;->OooO0O0:Lcom/ninja/engine/o00O000o;

    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/ninja/engine/o00O000o;->OooO00o()Lcom/ninja/engine/o0OO00OO;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/Bu;-><init>(Lcom/ninja/engine/o0OO00OO;Lcom/ninja/engine/o0OO00OO;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public OooO0O0()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ninja/engine/O0<",
            "Landroid/graphics/PointF;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Cannot call getKeyframes on AnimatableSplitDimensionPathValue."

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00O00oO;->OooO00o:Lcom/ninja/engine/o00O000o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00O000o;->OooO0OO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o00O00oO;->OooO0O0:Lcom/ninja/engine/o00O000o;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/o00O000o;->OooO0OO()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method
