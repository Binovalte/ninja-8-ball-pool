.class public Lcom/google/android/material/carousel/OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO0oo:I = -0x1


# instance fields
.field public final OooO00o:Lcom/google/android/material/carousel/OooO0O0;

.field public final OooO0O0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0OO:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0Oo:[F

.field public final OooO0o:F

.field public final OooO0o0:[F

.field public final OooO0oO:F


# direct methods
.method public constructor <init>(Lcom/google/android/material/carousel/OooO0O0;Ljava/util/List;Ljava/util/List;)V
    .locals 3
    .param p1    # Lcom/google/android/material/carousel/OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/carousel/OooO0O0;",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0;",
            ">;",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO00o:Lcom/google/android/material/carousel/OooO0O0;

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0O0:Ljava/util/List;

    invoke-static {p3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0OO:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v0

    iget v0, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v2

    iget v2, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    sub-float/2addr v0, v2

    iput v0, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0o:F

    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooOO0()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object p1

    iget p1, p1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result v2

    sub-int/2addr v2, v1

    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v2}, Lcom/google/android/material/carousel/OooO0O0;->OooOO0()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v2

    iget v2, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    sub-float/2addr p1, v2

    iput p1, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0oO:F

    invoke-static {v0, p2, v1}, Lcom/google/android/material/carousel/OooO0OO;->OooOOO0(FLjava/util/List;Z)[F

    move-result-object p2

    iput-object p2, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0Oo:[F

    const/4 p2, 0x0

    invoke-static {p1, p3, p2}, Lcom/google/android/material/carousel/OooO0OO;->OooOOO0(FLjava/util/List;Z)[F

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0o0:[F

    return-void
.end method

.method public static OooO0O0(Lcom/google/android/material/carousel/OooO0O0;F)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO()I

    move-result v0

    :goto_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v1, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    cmpl-float v1, p1, v1

    if-nez v1, :cond_0

    return v0

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    add-int/lit8 p0, p0, -0x1

    return p0
.end method

.method public static OooO0OO(Lcom/google/android/material/carousel/OooO0O0;)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget-boolean v1, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o0:Z

    if-nez v1, :cond_0

    return v0

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, -0x1

    return p0
.end method

.method public static OooO0Oo(Lcom/google/android/material/carousel/OooO0O0;F)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v1, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    cmpl-float v1, p1, v1

    if-nez v1, :cond_0

    return v0

    :cond_0
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static OooO0o(Lcom/ninja/engine/o0o0O0OO;Lcom/google/android/material/carousel/OooO0O0;FFF)Lcom/google/android/material/carousel/OooO0OO;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/material/carousel/OooO0OO;

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/material/carousel/OooO0OO;->OooOOOo(Lcom/ninja/engine/o0o0O0OO;Lcom/google/android/material/carousel/OooO0O0;FF)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    invoke-static {p0, p1, p2, p4}, Lcom/google/android/material/carousel/OooO0OO;->OooOOO(Lcom/ninja/engine/o0o0O0OO;Lcom/google/android/material/carousel/OooO0O0;FF)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-direct {v0, p1, p3, p0}, Lcom/google/android/material/carousel/OooO0OO;-><init>(Lcom/google/android/material/carousel/OooO0O0;Ljava/util/List;Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public static OooO0o0(Lcom/google/android/material/carousel/OooO0O0;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget-boolean v1, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o0:Z

    if-nez v1, :cond_0

    return v0

    :cond_0
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_1
    const/4 p0, -0x1

    return p0
.end method

.method public static OooOOO(Lcom/ninja/engine/o0o0O0OO;Lcom/google/android/material/carousel/OooO0O0;FF)Ljava/util/List;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0o0O0OO;",
            "Lcom/google/android/material/carousel/OooO0O0;",
            "FF)",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p1

    move/from16 v1, p2

    move/from16 v2, p3

    .line 1
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-static/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0OO;->OooO0o0(Lcom/google/android/material/carousel/OooO0O0;)I

    move-result v11

    invoke-interface/range {p0 .. p0}, Lcom/ninja/engine/o0o0O0OO;->OooO0oO()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface/range {p0 .. p0}, Lcom/ninja/engine/o0o0O0OO;->OooO00o()I

    move-result v4

    :goto_0
    int-to-float v4, v4

    move v12, v4

    goto :goto_1

    :cond_0
    invoke-interface/range {p0 .. p0}, Lcom/ninja/engine/o0o0O0OO;->OooO0O0()I

    move-result v4

    goto :goto_0

    :goto_1
    invoke-static/range {p0 .. p1}, Lcom/google/android/material/carousel/OooO0OO;->OooOOo(Lcom/ninja/engine/o0o0O0OO;Lcom/google/android/material/carousel/OooO0O0;)Z

    move-result v4

    const/4 v14, 0x0

    if-nez v4, :cond_6

    const/4 v4, -0x1

    if-ne v11, v4, :cond_1

    goto/16 :goto_4

    :cond_1
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO()I

    move-result v4

    sub-int v15, v11, v4

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v4

    iget v4, v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v5

    iget v5, v5, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    const/high16 v6, 0x40000000    # 2.0f

    div-float/2addr v5, v6

    sub-float v16, v4, v5

    if-gtz v15, :cond_2

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v4

    iget v4, v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o:F

    cmpl-float v4, v4, v14

    if-lez v4, :cond_2

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v1

    iget v1, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o:F

    sub-float v1, v16, v1

    invoke-static {v0, v1, v12}, Lcom/google/android/material/carousel/OooO0OO;->OooOo0O(Lcom/google/android/material/carousel/OooO0O0;FF)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object v3

    :cond_2
    const/4 v4, 0x0

    const/4 v10, 0x0

    :goto_2
    if-ge v10, v15, :cond_5

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    add-int/lit8 v5, v5, -0x1

    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/material/carousel/OooO0O0;

    sub-int v6, v11, v10

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v7, v7, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o:F

    add-float v17, v4, v7

    add-int/lit8 v6, v6, 0x1

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v6, v4, :cond_3

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v4, v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    invoke-static {v5, v4}, Lcom/google/android/material/carousel/OooO0OO;->OooO0Oo(Lcom/google/android/material/carousel/OooO0O0;F)I

    move-result v4

    add-int/lit8 v4, v4, 0x1

    move v6, v4

    goto :goto_3

    :cond_3
    const/4 v6, 0x0

    :goto_3
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0()I

    move-result v4

    add-int/2addr v4, v10

    add-int/lit8 v8, v4, 0x1

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO()I

    move-result v4

    add-int/2addr v4, v10

    add-int/lit8 v9, v4, 0x1

    sub-float v7, v16, v17

    move-object v4, v5

    move v5, v11

    move v13, v10

    move v10, v12

    invoke-static/range {v4 .. v10}, Lcom/google/android/material/carousel/OooO0OO;->OooOo00(Lcom/google/android/material/carousel/OooO0O0;IIFIIF)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v4

    add-int/lit8 v5, v15, -0x1

    if-ne v13, v5, :cond_4

    cmpl-float v5, v2, v14

    if-lez v5, :cond_4

    const/4 v5, 0x0

    invoke-static {v4, v2, v12, v5, v1}, Lcom/google/android/material/carousel/OooO0OO;->OooOo0(Lcom/google/android/material/carousel/OooO0O0;FFZF)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v4

    :cond_4
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v10, v13, 0x1

    move/from16 v4, v17

    goto :goto_2

    :cond_5
    return-object v3

    :cond_6
    :goto_4
    cmpl-float v4, v2, v14

    if-lez v4, :cond_7

    const/4 v4, 0x0

    invoke-static {v0, v2, v12, v4, v1}, Lcom/google/android/material/carousel/OooO0OO;->OooOo0(Lcom/google/android/material/carousel/OooO0O0;FFZF)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_7
    return-object v3
.end method

.method public static OooOOO0(FLjava/util/List;Z)[F
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0;",
            ">;Z)[F"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    new-array v1, v0, [F

    const/4 v2, 0x1

    :goto_0
    if-ge v2, v0, :cond_2

    add-int/lit8 v3, v2, -0x1

    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/google/android/material/carousel/OooO0O0;

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/material/carousel/OooO0O0;

    if-eqz p2, :cond_0

    invoke-virtual {v5}, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v5

    iget v5, v5, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    invoke-virtual {v4}, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v4

    iget v4, v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    sub-float/2addr v5, v4

    goto :goto_1

    :cond_0
    invoke-virtual {v4}, Lcom/google/android/material/carousel/OooO0O0;->OooOO0()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v4

    iget v4, v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    invoke-virtual {v5}, Lcom/google/android/material/carousel/OooO0O0;->OooOO0()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v5

    iget v5, v5, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    sub-float v5, v4, v5

    :goto_1
    div-float/2addr v5, p0

    add-int/lit8 v4, v0, -0x1

    if-ne v2, v4, :cond_1

    const/high16 v3, 0x3f800000    # 1.0f

    goto :goto_2

    :cond_1
    aget v3, v1, v3

    add-float/2addr v3, v5

    :goto_2
    aput v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-object v1
.end method

.method public static OooOOOO(Ljava/util/List;F[F)[F
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0;",
            ">;F[F)[F"
        }
    .end annotation

    .line 1
    const/4 v0, 0x3

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    const/4 v1, 0x0

    aget v2, p2, v1

    const/4 v3, 0x1

    const/4 v4, 0x1

    :goto_0
    const/4 v5, 0x0

    if-ge v4, p0, :cond_1

    aget v6, p2, v4

    cmpg-float v7, p1, v6

    if-gtz v7, :cond_0

    add-int/lit8 p0, v4, -0x1

    const/high16 p2, 0x3f800000    # 1.0f

    invoke-static {v5, p2, v2, v6, p1}, Lcom/ninja/engine/o00O0oOo;->OooO0O0(FFFFF)F

    move-result p1

    int-to-float p0, p0

    int-to-float p2, v4

    new-array v0, v0, [F

    aput p1, v0, v1

    aput p0, v0, v3

    const/4 p0, 0x2

    aput p2, v0, p0

    return-object v0

    :cond_0
    add-int/2addr v4, v3

    move v2, v6

    goto :goto_0

    :cond_1
    new-array p0, v0, [F

    fill-array-data p0, :array_0

    return-object p0

    :array_0
    .array-data 4
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public static OooOOOo(Lcom/ninja/engine/o0o0O0OO;Lcom/google/android/material/carousel/OooO0O0;FF)Ljava/util/List;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0o0O0OO;",
            "Lcom/google/android/material/carousel/OooO0O0;",
            "FF)",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p1

    move/from16 v1, p2

    move/from16 v2, p3

    .line 1
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-static/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0OO;->OooO0OO(Lcom/google/android/material/carousel/OooO0O0;)I

    move-result v11

    invoke-interface/range {p0 .. p0}, Lcom/ninja/engine/o0o0O0OO;->OooO0oO()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface/range {p0 .. p0}, Lcom/ninja/engine/o0o0O0OO;->OooO00o()I

    move-result v4

    :goto_0
    int-to-float v4, v4

    move v12, v4

    goto :goto_1

    :cond_0
    invoke-interface/range {p0 .. p0}, Lcom/ninja/engine/o0o0O0OO;->OooO0O0()I

    move-result v4

    goto :goto_0

    :goto_1
    invoke-static/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0OO;->OooOOo0(Lcom/google/android/material/carousel/OooO0O0;)Z

    move-result v4

    const/4 v13, 0x0

    const/4 v14, 0x1

    if-nez v4, :cond_6

    const/4 v4, -0x1

    if-ne v11, v4, :cond_1

    goto/16 :goto_4

    :cond_1
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0()I

    move-result v4

    sub-int v15, v4, v11

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v4

    iget v4, v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v5

    iget v5, v5, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    const/high16 v6, 0x40000000    # 2.0f

    div-float/2addr v5, v6

    sub-float v16, v4, v5

    if-gtz v15, :cond_2

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO00o()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v4

    iget v4, v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o:F

    cmpl-float v4, v4, v13

    if-lez v4, :cond_2

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO00o()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v1

    iget v1, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o:F

    add-float v1, v16, v1

    invoke-static {v0, v1, v12}, Lcom/google/android/material/carousel/OooO0OO;->OooOo0O(Lcom/google/android/material/carousel/OooO0O0;FF)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object v3

    :cond_2
    const/4 v4, 0x0

    const/4 v4, 0x0

    const/4 v10, 0x0

    :goto_2
    if-ge v10, v15, :cond_5

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    sub-int/2addr v5, v14

    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/material/carousel/OooO0O0;

    add-int v6, v11, v10

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    sub-int/2addr v7, v14

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v8

    invoke-interface {v8, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v8, v8, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o:F

    add-float v17, v4, v8

    sub-int/2addr v6, v14

    if-ltz v6, :cond_3

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v4, v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    invoke-static {v5, v4}, Lcom/google/android/material/carousel/OooO0OO;->OooO0O0(Lcom/google/android/material/carousel/OooO0O0;F)I

    move-result v4

    sub-int/2addr v4, v14

    move v6, v4

    goto :goto_3

    :cond_3
    move v6, v7

    :goto_3
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0()I

    move-result v4

    sub-int/2addr v4, v10

    add-int/lit8 v8, v4, -0x1

    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO()I

    move-result v4

    sub-int/2addr v4, v10

    add-int/lit8 v9, v4, -0x1

    add-float v7, v16, v17

    move-object v4, v5

    move v5, v11

    move v14, v10

    move v10, v12

    invoke-static/range {v4 .. v10}, Lcom/google/android/material/carousel/OooO0OO;->OooOo00(Lcom/google/android/material/carousel/OooO0O0;IIFIIF)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v4

    add-int/lit8 v5, v15, -0x1

    if-ne v14, v5, :cond_4

    cmpl-float v5, v2, v13

    if-lez v5, :cond_4

    const/4 v5, 0x1

    invoke-static {v4, v2, v12, v5, v1}, Lcom/google/android/material/carousel/OooO0OO;->OooOo0(Lcom/google/android/material/carousel/OooO0O0;FFZF)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v4

    :cond_4
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v10, v14, 0x1

    move/from16 v4, v17

    const/4 v14, 0x1

    goto :goto_2

    :cond_5
    return-object v3

    :cond_6
    :goto_4
    cmpl-float v4, v2, v13

    if-lez v4, :cond_7

    const/4 v4, 0x1

    invoke-static {v0, v2, v12, v4, v1}, Lcom/google/android/material/carousel/OooO0OO;->OooOo0(Lcom/google/android/material/carousel/OooO0O0;FFZF)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_7
    return-object v3
.end method

.method public static OooOOo(Lcom/ninja/engine/o0o0O0OO;Lcom/google/android/material/carousel/OooO0O0;)Z
    .locals 3

    .line 1
    invoke-interface {p0}, Lcom/ninja/engine/o0o0O0OO;->OooO0O0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p0}, Lcom/ninja/engine/o0o0O0OO;->OooO0oO()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lcom/ninja/engine/o0o0O0OO;->OooO00o()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    :cond_0
    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget p0, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget v1, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    .line 26
    .line 27
    const/high16 v2, 0x40000000    # 2.0f

    .line 28
    .line 29
    div-float/2addr v1, v2

    .line 30
    add-float/2addr p0, v1

    .line 31
    int-to-float v0, v0

    .line 32
    cmpg-float p0, p0, v0

    .line 33
    .line 34
    if-gtz p0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooOO0O()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-ne p0, p1, :cond_1

    .line 45
    .line 46
    const/4 p0, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/4 p0, 0x0

    .line 49
    :goto_0
    return p0
.end method

.method public static OooOOo0(Lcom/google/android/material/carousel/OooO0O0;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO00o()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v0

    iget v0, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO00o()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v1

    iget v1, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    const/high16 v2, 0x40000000    # 2.0f

    div-float/2addr v1, v2

    sub-float/2addr v0, v1

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-ltz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO00o()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v0

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0Oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object p0

    if-ne v0, p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static OooOOoo(Ljava/util/List;F[F)Lcom/google/android/material/carousel/OooO0O0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0;",
            ">;F[F)",
            "Lcom/google/android/material/carousel/OooO0O0;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/material/carousel/OooO0OO;->OooOOOO(Ljava/util/List;F[F)[F

    move-result-object p1

    const/4 p2, 0x1

    aget p2, p1, p2

    float-to-int p2, p2

    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/google/android/material/carousel/OooO0O0;

    const/4 v0, 0x2

    aget v0, p1, v0

    float-to-int v0, v0

    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/google/android/material/carousel/OooO0O0;

    const/4 v0, 0x0

    aget p1, p1, v0

    invoke-static {p2, p0, p1}, Lcom/google/android/material/carousel/OooO0O0;->OooOOO0(Lcom/google/android/material/carousel/OooO0O0;Lcom/google/android/material/carousel/OooO0O0;F)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p0

    return-object p0
.end method

.method public static OooOo0(Lcom/google/android/material/carousel/OooO0O0;FFZF)Lcom/google/android/material/carousel/OooO0O0;
    .locals 18

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-virtual/range {p0 .. p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v1, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    invoke-virtual/range {p0 .. p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v2

    move/from16 v3, p2

    invoke-direct {v1, v2, v3}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;-><init>(FF)V

    invoke-virtual/range {p0 .. p0}, Lcom/google/android/material/carousel/OooO0O0;->OooOO0o()I

    move-result v2

    int-to-float v2, v2

    div-float v11, p1, v2

    const/4 v12, 0x0

    if-eqz p3, :cond_0

    move/from16 v2, p1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const/4 v13, 0x0

    move v14, v2

    const/4 v15, 0x0

    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-ge v15, v2, :cond_5

    invoke-interface {v0, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget-boolean v3, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o0:Z

    if-eqz v3, :cond_1

    iget v3, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    iget v4, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    iget v5, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    const/4 v7, 0x1

    iget v8, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o:F

    const/4 v6, 0x0

    move-object v2, v1

    invoke-virtual/range {v2 .. v8}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0o0(FFFZZF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    goto :goto_5

    :cond_1
    invoke-virtual/range {p0 .. p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0()I

    move-result v3

    if-lt v15, v3, :cond_2

    invoke-virtual/range {p0 .. p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO()I

    move-result v3

    if-gt v15, v3, :cond_2

    const/4 v3, 0x1

    const/4 v6, 0x1

    goto :goto_2

    :cond_2
    const/4 v6, 0x0

    :goto_2
    iget v3, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    sub-float v10, v3, v11

    invoke-virtual/range {p0 .. p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v3

    move/from16 v9, p4

    invoke-static {v10, v3, v9}, Lcom/ninja/engine/oO0Oo;->OooO0O0(FFF)F

    move-result v4

    const/high16 v3, 0x40000000    # 2.0f

    div-float v3, v10, v3

    add-float/2addr v3, v14

    iget v5, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    sub-float v5, v3, v5

    iget v8, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o:F

    if-eqz p3, :cond_3

    move/from16 v16, v5

    goto :goto_3

    :cond_3
    const/16 v16, 0x0

    :goto_3
    if-eqz p3, :cond_4

    const/16 v17, 0x0

    goto :goto_4

    :cond_4
    move/from16 v17, v5

    :goto_4
    const/4 v7, 0x0

    move-object v2, v1

    move v5, v10

    move/from16 v9, v16

    move/from16 v16, v10

    move/from16 v10, v17

    invoke-virtual/range {v2 .. v10}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0o(FFFZZFFF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    add-float v14, v14, v16

    :goto_5
    add-int/lit8 v15, v15, 0x1

    goto :goto_1

    :cond_5
    invoke-virtual {v1}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v0

    return-object v0
.end method

.method public static OooOo00(Lcom/google/android/material/carousel/OooO0O0;IIFIIF)Lcom/google/android/material/carousel/OooO0O0;
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    invoke-interface {v0, p2, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    new-instance p1, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result p0

    invoke-direct {p1, p0, p6}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;-><init>(FF)V

    const/4 p0, 0x0

    const/4 p2, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p6

    if-ge p2, p6, :cond_1

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p6

    check-cast p6, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v4, p6, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    const/high16 v1, 0x40000000    # 2.0f

    div-float v1, v4, v1

    add-float v2, p3, v1

    if-lt p2, p4, :cond_0

    if-gt p2, p5, :cond_0

    const/4 v1, 0x1

    const/4 v5, 0x1

    goto :goto_1

    :cond_0
    const/4 v5, 0x0

    :goto_1
    iget v3, p6, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    iget-boolean v6, p6, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o0:Z

    iget v7, p6, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o:F

    move-object v1, p1

    invoke-virtual/range {v1 .. v7}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0o0(FFFZZF)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    iget p6, p6, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    add-float/2addr p3, p6

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p0

    return-object p0
.end method

.method public static OooOo0O(Lcom/google/android/material/carousel/OooO0O0;FF)Lcom/google/android/material/carousel/OooO0O0;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0()I

    move-result v4

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO()I

    move-result v5

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v0, p0

    move v3, p1

    move v6, p2

    invoke-static/range {v0 .. v6}, Lcom/google/android/material/carousel/OooO0OO;->OooOo00(Lcom/google/android/material/carousel/OooO0O0;IIFIIF)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public OooO(IIIZ)Ljava/util/Map;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIIZ)",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/google/android/material/carousel/OooO0O0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO00o:Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {v0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    const/4 v5, -0x1

    const/4 v6, 0x1

    if-ge v3, p1, :cond_4

    if-eqz p4, :cond_0

    sub-int v7, p1, v3

    sub-int/2addr v7, v6

    goto :goto_1

    :cond_0
    move v7, v3

    :goto_1
    int-to-float v8, v7

    mul-float v8, v8, v0

    if-eqz p4, :cond_1

    goto :goto_2

    :cond_1
    const/4 v5, 0x1

    :goto_2
    int-to-float v5, v5

    mul-float v8, v8, v5

    int-to-float v5, p3

    iget v9, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0oO:F

    sub-float/2addr v5, v9

    cmpl-float v5, v8, v5

    if-gtz v5, :cond_2

    iget-object v5, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0OO:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    sub-int v5, p1, v5

    if-lt v3, v5, :cond_3

    :cond_2
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iget-object v7, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0OO:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v8

    sub-int/2addr v8, v6

    invoke-static {v4, v2, v8}, Lcom/ninja/engine/B5;->OooO0o0(III)I

    move-result v6

    invoke-interface {v7, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/google/android/material/carousel/OooO0O0;

    invoke-interface {v1, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v4, v4, 0x1

    :cond_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_4
    add-int/lit8 p3, p1, -0x1

    const/4 v3, 0x0

    :goto_3
    if-ltz p3, :cond_9

    if-eqz p4, :cond_5

    sub-int v4, p1, p3

    sub-int/2addr v4, v6

    goto :goto_4

    :cond_5
    move v4, p3

    :goto_4
    int-to-float v7, v4

    mul-float v7, v7, v0

    if-eqz p4, :cond_6

    const/4 v8, -0x1

    goto :goto_5

    :cond_6
    const/4 v8, 0x1

    :goto_5
    int-to-float v8, v8

    mul-float v7, v7, v8

    int-to-float v8, p2

    iget v9, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0o:F

    add-float/2addr v8, v9

    cmpg-float v7, v7, v8

    if-ltz v7, :cond_7

    iget-object v7, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0O0:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    if-ge p3, v7, :cond_8

    :cond_7
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget-object v7, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0O0:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v8

    sub-int/2addr v8, v6

    invoke-static {v3, v2, v8}, Lcom/ninja/engine/B5;->OooO0o0(III)I

    move-result v8

    invoke-interface {v7, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/google/android/material/carousel/OooO0O0;

    invoke-interface {v1, v4, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    :cond_8
    add-int/lit8 p3, p3, -0x1

    goto :goto_3

    :cond_9
    return-object v1
.end method

.method public final OooO00o(Ljava/util/List;F[F)Lcom/google/android/material/carousel/OooO0O0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0;",
            ">;F[F)",
            "Lcom/google/android/material/carousel/OooO0O0;"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2, p3}, Lcom/google/android/material/carousel/OooO0OO;->OooOOOO(Ljava/util/List;F[F)[F

    move-result-object p2

    const/4 p3, 0x0

    aget p3, p2, p3

    const/high16 v0, 0x3f000000    # 0.5f

    cmpl-float p3, p3, v0

    if-ltz p3, :cond_0

    const/4 p3, 0x2

    aget p2, p2, p3

    :goto_0
    float-to-int p2, p2

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/carousel/OooO0O0;

    return-object p1

    :cond_0
    const/4 p3, 0x1

    aget p2, p2, p3

    goto :goto_0
.end method

.method public OooO0oO()Lcom/google/android/material/carousel/OooO0O0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO00o:Lcom/google/android/material/carousel/OooO0O0;

    return-object v0
.end method

.method public OooO0oo()Lcom/google/android/material/carousel/OooO0O0;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0OO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/carousel/OooO0O0;

    return-object v0
.end method

.method public OooOO0(FFF)Lcom/google/android/material/carousel/OooO0O0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/google/android/material/carousel/OooO0OO;->OooOO0O(FFFZ)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p1

    return-object p1
.end method

.method public OooOO0O(FFFZ)Lcom/google/android/material/carousel/OooO0O0;
    .locals 5

    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0o:F

    add-float/2addr v0, p2

    iget v1, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0oO:F

    sub-float v1, p3, v1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0OO;->OooOO0o()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/google/android/material/carousel/OooO0O0;->OooO00o()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v2

    iget v2, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0oO:F

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0OO;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v3

    iget v3, v3, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0oo:F

    iget v4, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0o:F

    cmpl-float v4, v4, v2

    if-nez v4, :cond_0

    add-float/2addr v0, v2

    :cond_0
    iget v2, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0oO:F

    cmpl-float v2, v2, v3

    if-nez v2, :cond_1

    sub-float/2addr v1, v3

    :cond_1
    const/4 v2, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    cmpg-float v4, p1, v0

    if-gez v4, :cond_2

    invoke-static {v3, v2, p2, v0, p1}, Lcom/ninja/engine/o00O0oOo;->OooO0O0(FFFFF)F

    move-result p1

    iget-object p2, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0O0:Ljava/util/List;

    iget-object p3, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0Oo:[F

    goto :goto_0

    :cond_2
    cmpl-float p2, p1, v1

    if-lez p2, :cond_4

    invoke-static {v2, v3, v1, p3, p1}, Lcom/ninja/engine/o00O0oOo;->OooO0O0(FFFFF)F

    move-result p1

    iget-object p2, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0OO:Ljava/util/List;

    iget-object p3, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0o0:[F

    :goto_0
    if-eqz p4, :cond_3

    invoke-virtual {p0, p2, p1, p3}, Lcom/google/android/material/carousel/OooO0OO;->OooO00o(Ljava/util/List;F[F)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p1

    return-object p1

    :cond_3
    invoke-static {p2, p1, p3}, Lcom/google/android/material/carousel/OooO0OO;->OooOOoo(Ljava/util/List;F[F)Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p1

    return-object p1

    :cond_4
    iget-object p1, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO00o:Lcom/google/android/material/carousel/OooO0O0;

    return-object p1
.end method

.method public OooOO0o()Lcom/google/android/material/carousel/OooO0O0;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0OO;->OooO0O0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/carousel/OooO0O0;

    return-object v0
.end method
