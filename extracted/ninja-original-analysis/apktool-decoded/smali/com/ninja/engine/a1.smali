.class public interface abstract Lcom/ninja/engine/a1;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract getMaskRectF()Landroid/graphics/RectF;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end method

.method public abstract getMaskXPercentage()F
    .annotation build Lcom/ninja/engine/oo000OO;
        from = 0.0
        to = 1.0
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract setMaskRectF(Landroid/graphics/RectF;)V
    .param p1    # Landroid/graphics/RectF;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
.end method

.method public abstract setMaskXPercentage(F)V
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract setOnMaskChangedListener(Lcom/ninja/engine/Rb;)V
    .param p1    # Lcom/ninja/engine/Rb;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
.end method
