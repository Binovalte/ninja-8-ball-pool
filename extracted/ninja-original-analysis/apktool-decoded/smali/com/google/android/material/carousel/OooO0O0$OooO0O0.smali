.class public final Lcom/google/android/material/carousel/OooO0O0$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/carousel/OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation


# static fields
.field public static final OooOO0:I = -0x1

.field public static final OooOO0O:F = 1.4E-45f


# instance fields
.field public OooO:I

.field public final OooO00o:F

.field public final OooO0O0:F

.field public final OooO0OO:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0$OooO0OO;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0Oo:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

.field public OooO0o:I

.field public OooO0o0:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

.field public OooO0oO:I

.field public OooO0oo:F


# direct methods
.method public constructor <init>(FF)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO:Ljava/util/List;

    const/4 v0, -0x1

    iput v0, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0o:I

    iput v0, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oO:I

    const/4 v1, 0x0

    iput v1, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oo:F

    iput v0, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO:I

    iput p1, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO00o:F

    iput p2, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0O0:F

    return-void
.end method

.method public static OooOO0(FFII)F
    .locals 0

    .line 1
    int-to-float p2, p2

    mul-float p2, p2, p1

    sub-float/2addr p0, p2

    int-to-float p2, p3

    mul-float p2, p2, p1

    add-float/2addr p0, p2

    return p0
.end method


# virtual methods
.method public OooO()Lcom/google/android/material/carousel/OooO0O0;
    .locals 13
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0Oo:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    if-eqz v0, :cond_1

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    new-instance v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget-object v4, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0Oo:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v4, v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    iget v5, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO00o:F

    iget v6, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0o:I

    invoke-static {v4, v5, v6, v0}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooOO0(FFII)F

    move-result v5

    iget v6, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    iget v7, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    iget v8, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    iget-boolean v9, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o0:Z

    iget v10, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o:F

    iget v11, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0oO:F

    iget v12, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0oo:F

    move-object v4, v2

    invoke-direct/range {v4 .. v12}, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;-><init>(FFFFZFFF)V

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/material/carousel/OooO0O0;

    iget v2, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO00o:F

    iget v4, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0o:I

    iget v5, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oO:I

    const/4 v6, 0x0

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, Lcom/google/android/material/carousel/OooO0O0;-><init>(FLjava/util/List;IILcom/google/android/material/carousel/OooO0O0$OooO00o;)V

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "There must be a keyline marked as focal."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public OooO00o(FFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;
    .locals 6
    .param p2    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    const/4 v4, 0x0

    const/4 v5, 0x1

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0Oo(FFFZZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move-result-object p1

    return-object p1
.end method

.method public OooO0O0(FFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;
    .locals 1
    .param p2    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO(FFFZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move-result-object p1

    return-object p1
.end method

.method public OooO0OO(FFFZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;
    .locals 6
    .param p2    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    const/4 v5, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0Oo(FFFZZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move-result-object p1

    return-object p1
.end method

.method public OooO0Oo(FFFZZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;
    .locals 8
    .param p2    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    div-float v0, p3, v0

    sub-float v1, p1, v0

    add-float/2addr v0, p1

    iget v2, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0O0:F

    cmpl-float v3, v0, v2

    if-lez v3, :cond_0

    sub-float v1, v0, p3

    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    move-result v1

    sub-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    :goto_0
    move v7, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    cmpg-float v2, v1, v0

    if-gez v2, :cond_1

    add-float v2, v1, p3

    invoke-static {v2, v0}, Ljava/lang/Math;->min(FF)F

    move-result v0

    sub-float/2addr v1, v0

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v7, 0x0

    :goto_1
    move-object v1, p0

    move v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    move v6, p5

    invoke-virtual/range {v1 .. v7}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0o0(FFFZZF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move-result-object p1

    return-object p1
.end method

.method public OooO0o(FFFZZFFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;
    .locals 12
    .param p2    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    move-object v0, p0

    const/4 v1, 0x0

    cmpg-float v1, p3, v1

    if-gtz v1, :cond_0

    return-object v0

    :cond_0
    const/4 v10, -0x1

    if-eqz p5, :cond_4

    if-nez p4, :cond_3

    iget v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO:I

    if-eq v1, v10, :cond_2

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Anchor keylines must be either the first or last keyline."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    :goto_0
    iget-object v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    iput v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO:I

    goto :goto_1

    :cond_3
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Anchor keylines cannot be focal."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    :goto_1
    new-instance v11, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    const/4 v2, 0x1

    move-object v1, v11

    move v3, p1

    move v4, p2

    move v5, p3

    move/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    invoke-direct/range {v1 .. v9}, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;-><init>(FFFFZFFF)V

    iget-object v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0Oo:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    if-eqz p4, :cond_9

    if-nez v1, :cond_5

    iput-object v11, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0Oo:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget-object v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    iput v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0o:I

    :cond_5
    iget v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oO:I

    if-eq v1, v10, :cond_7

    iget-object v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    iget v2, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oO:I

    sub-int/2addr v1, v2

    const/4 v2, 0x1

    if-gt v1, v2, :cond_6

    goto :goto_2

    :cond_6
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_7
    :goto_2
    iget-object v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0Oo:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v1, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    cmpl-float v1, p3, v1

    if-nez v1, :cond_8

    iput-object v11, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0o0:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget-object v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    iput v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oO:I

    goto :goto_4

    :cond_8
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Keylines that are marked as focal must all have the same masked item size."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_9
    if-nez v1, :cond_b

    iget v1, v11, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    iget v2, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oo:F

    cmpg-float v1, v1, v2

    if-ltz v1, :cond_a

    goto :goto_3

    :cond_a
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Keylines before the first focal keyline must be ordered by incrementing masked item size."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_b
    :goto_3
    iget-object v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0o0:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    if-eqz v1, :cond_d

    iget v1, v11, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    iget v2, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oo:F

    cmpl-float v1, v1, v2

    if-gtz v1, :cond_c

    goto :goto_4

    :cond_c
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Keylines after the last focal keyline must be ordered by decreasing masked item size."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_d
    :goto_4
    iget v1, v11, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    iput v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oo:F

    iget-object v1, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO:Ljava/util/List;

    invoke-interface {v1, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object v0
.end method

.method public OooO0o0(FFFZZF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;
    .locals 9
    .param p2    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    move v6, p6

    invoke-virtual/range {v0 .. v8}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0o(FFFZZFFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move-result-object p1

    return-object p1
.end method

.method public OooO0oO(FFFI)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;
    .locals 6
    .param p2    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    const/4 v5, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0oo(FFFIZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    move-result-object p1

    return-object p1
.end method

.method public OooO0oo(FFFIZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;
    .locals 2
    .param p2    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    if-lez p4, :cond_1

    const/4 v0, 0x0

    cmpg-float v0, p3, v0

    if-gtz v0, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-ge v0, p4, :cond_1

    int-to-float v1, v0

    mul-float v1, v1, p3

    add-float/2addr v1, p1

    invoke-virtual {p0, v1, p2, p3, p5}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0OO(FFFZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    return-object p0
.end method
