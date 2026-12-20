.class public Lcom/ninja/engine/dl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ooOOOoo0;


# instance fields
.field public final OooO00o:Ljava/lang/String;

.field public final OooO0O0:Lcom/ninja/engine/o00O0O0o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o00O0O0o<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/o00O0O0o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o00O0O0o<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0Oo:Lcom/ninja/engine/o00O000o;

.field public final OooO0o0:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/ninja/engine/o00O0O0o;Lcom/ninja/engine/o00O0O0o;Lcom/ninja/engine/o00O000o;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/o00O0O0o<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;",
            "Lcom/ninja/engine/o00O0O0o<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;",
            "Lcom/ninja/engine/o00O000o;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/dl;->OooO00o:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/dl;->OooO0O0:Lcom/ninja/engine/o00O0O0o;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/dl;->OooO0OO:Lcom/ninja/engine/o00O0O0o;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/ninja/engine/dl;->OooO0Oo:Lcom/ninja/engine/o00O000o;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/ninja/engine/dl;->OooO0o0:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/k;Lcom/ninja/engine/o0OO00oo;)Lcom/ninja/engine/oO00ooO0;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/cl;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, Lcom/ninja/engine/cl;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/o0OO00oo;Lcom/ninja/engine/dl;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooO0O0()Lcom/ninja/engine/o00O000o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dl;->OooO0Oo:Lcom/ninja/engine/o00O000o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dl;->OooO00o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()Lcom/ninja/engine/o00O0O0o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o00O0O0o<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dl;->OooO0O0:Lcom/ninja/engine/o00O0O0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/dl;->OooO0o0:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o0()Lcom/ninja/engine/o00O0O0o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o00O0O0o<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/dl;->OooO0OO:Lcom/ninja/engine/o00O0O0o;

    .line 2
    .line 3
    return-object v0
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
    const-string v1, "RectangleShape{position="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/dl;->OooO0O0:Lcom/ninja/engine/o00O0O0o;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", size="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/ninja/engine/dl;->OooO0OO:Lcom/ninja/engine/o00O0O0o;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 v1, 0x7d

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method
