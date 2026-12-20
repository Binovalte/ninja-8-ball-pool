.class public Lcom/ninja/engine/oO0OoO0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO00o(FFLcom/ninja/engine/Tq;)V
    .locals 0
    .param p3    # Lcom/ninja/engine/Tq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/Tq;FFF)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Tq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p2, p3, p1}, Lcom/ninja/engine/oO0OoO0;->OooO00o(FFLcom/ninja/engine/Tq;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/Tq;FFLandroid/graphics/RectF;Lcom/ninja/engine/oO0OoO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Tq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/graphics/RectF;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/oO0OoO00;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-interface {p5, p4}, Lcom/ninja/engine/oO0OoO00;->OooO00o(Landroid/graphics/RectF;)F

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/oO0OoO0;->OooO0O0(Lcom/ninja/engine/Tq;FFF)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
