.class public Lcom/ninja/engine/o0o0OOo0;
.super Lcom/ninja/engine/EI;
.source "SourceFile"


# instance fields
.field public OooOO0O:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/EI;",
            ">;"
        }
    .end annotation
.end field

.field public OooOO0o:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00oOO0;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/EI;-><init>(Lcom/ninja/engine/oO00oOO0;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput p2, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0OOo0;->OooOo0()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oOO0O0OO;)V
    .locals 26

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz v1, :cond_56

    iget-object v1, v0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v1, :cond_0

    goto/16 :goto_37

    :cond_0
    iget-object v1, v0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    move-result-object v1

    instance-of v2, v1, Lcom/ninja/engine/oO00oOO;

    if-eqz v2, :cond_1

    check-cast v1, Lcom/ninja/engine/oO00oOO;

    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO;->o00O0OO()Z

    move-result v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    iget-object v2, v0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v4, v0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v4, v4, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    sub-int/2addr v2, v4

    iget-object v4, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_1
    const/4 v6, -0x1

    const/16 v7, 0x8

    if-ge v5, v4, :cond_2

    iget-object v8, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/ninja/engine/EI;

    iget-object v8, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v8}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    move-result v8

    if-ne v8, v7, :cond_3

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_2
    const/4 v5, -0x1

    :cond_3
    add-int/lit8 v8, v4, -0x1

    move v9, v8

    :goto_2
    if-ltz v9, :cond_5

    iget-object v10, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/ninja/engine/EI;

    iget-object v10, v10, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v10}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    move-result v10

    if-ne v10, v7, :cond_4

    add-int/lit8 v9, v9, -0x1

    goto :goto_2

    :cond_4
    move v6, v9

    :cond_5
    const/4 v9, 0x0

    :goto_3
    const/4 v11, 0x2

    if-ge v9, v11, :cond_14

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    :goto_4
    if-ge v13, v4, :cond_11

    iget-object v3, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/EI;

    iget-object v11, v3, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    move-result v11

    if-ne v11, v7, :cond_6

    goto/16 :goto_a

    :cond_6
    add-int/lit8 v16, v16, 0x1

    if-lez v13, :cond_7

    if-lt v13, v5, :cond_7

    iget-object v11, v3, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v11, v11, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v14, v11

    :cond_7
    iget-object v11, v3, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v7, v11, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v10, v3, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v12, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v10, v12, :cond_8

    const/4 v10, 0x1

    goto :goto_5

    :cond_8
    const/4 v10, 0x0

    :goto_5
    if-eqz v10, :cond_b

    iget v11, v0, Lcom/ninja/engine/EI;->OooO0o:I

    if-nez v11, :cond_9

    iget-object v12, v3, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v12, v12, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v12, v12, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v12, v12, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v12, :cond_9

    return-void

    :cond_9
    const/4 v12, 0x1

    if-ne v11, v12, :cond_a

    iget-object v11, v3, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v11, v11, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v11, v11, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v11, v11, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v11, :cond_a

    return-void

    :cond_a
    move/from16 v19, v7

    goto :goto_7

    :cond_b
    move/from16 v19, v7

    const/4 v12, 0x1

    iget v7, v3, Lcom/ninja/engine/EI;->OooO00o:I

    if-ne v7, v12, :cond_c

    if-nez v9, :cond_c

    iget v7, v11, Lcom/ninja/engine/oOO0oO0O;->OooOOO0:I

    add-int/lit8 v15, v15, 0x1

    :goto_6
    const/4 v10, 0x1

    goto :goto_8

    :cond_c
    iget-boolean v7, v11, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz v7, :cond_d

    move/from16 v7, v19

    goto :goto_6

    :cond_d
    :goto_7
    move/from16 v7, v19

    :goto_8
    if-nez v10, :cond_e

    add-int/lit8 v15, v15, 0x1

    iget-object v7, v3, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v7, v7, Lcom/ninja/engine/oO00oOO0;->o00000oO:[F

    iget v10, v0, Lcom/ninja/engine/EI;->OooO0o:I

    aget v7, v7, v10

    const/4 v10, 0x0

    cmpl-float v11, v7, v10

    if-ltz v11, :cond_f

    add-float v17, v17, v7

    goto :goto_9

    :cond_e
    add-int/2addr v14, v7

    :cond_f
    :goto_9
    if-ge v13, v8, :cond_10

    if-ge v13, v6, :cond_10

    iget-object v3, v3, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v3, v3, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    neg-int v3, v3

    add-int/2addr v14, v3

    :cond_10
    :goto_a
    add-int/lit8 v13, v13, 0x1

    const/16 v7, 0x8

    const/4 v11, 0x2

    goto/16 :goto_4

    :cond_11
    if-lt v14, v2, :cond_13

    if-nez v15, :cond_12

    goto :goto_b

    :cond_12
    add-int/lit8 v9, v9, 0x1

    const/16 v7, 0x8

    goto/16 :goto_3

    :cond_13
    :goto_b
    move/from16 v3, v16

    goto :goto_c

    :cond_14
    const/4 v3, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    :goto_c
    iget-object v7, v0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v7, v7, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    if-eqz v1, :cond_15

    iget-object v7, v0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v7, v7, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    :cond_15
    const/high16 v9, 0x3f000000    # 0.5f

    if-le v14, v2, :cond_17

    const/high16 v10, 0x40000000    # 2.0f

    sub-int v11, v14, v2

    int-to-float v11, v11

    div-float/2addr v11, v10

    add-float/2addr v11, v9

    float-to-int v10, v11

    if-eqz v1, :cond_16

    add-int/2addr v7, v10

    goto :goto_d

    :cond_16
    sub-int/2addr v7, v10

    :cond_17
    :goto_d
    if-lez v15, :cond_26

    sub-int v10, v2, v14

    int-to-float v10, v10

    int-to-float v11, v15

    div-float v11, v10, v11

    add-float/2addr v11, v9

    float-to-int v11, v11

    const/4 v12, 0x0

    const/4 v13, 0x0

    :goto_e
    if-ge v12, v4, :cond_1f

    iget-object v9, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/ninja/engine/EI;

    move/from16 v19, v11

    iget-object v11, v9, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v11}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    move-result v11

    move/from16 v20, v14

    const/16 v14, 0x8

    if-ne v11, v14, :cond_19

    :cond_18
    move/from16 v23, v1

    move/from16 v24, v3

    move/from16 v21, v7

    move/from16 v22, v10

    goto/16 :goto_12

    :cond_19
    iget-object v11, v9, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v14, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v11, v14, :cond_18

    iget-object v11, v9, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v14, v11, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v14, :cond_18

    const/4 v14, 0x0

    cmpl-float v18, v17, v14

    if-lez v18, :cond_1a

    iget-object v14, v9, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v14, v14, Lcom/ninja/engine/oO00oOO0;->o00000oO:[F

    move/from16 v21, v7

    iget v7, v0, Lcom/ninja/engine/EI;->OooO0o:I

    aget v7, v14, v7

    mul-float v7, v7, v10

    div-float v7, v7, v17

    const/high16 v14, 0x3f000000    # 0.5f

    add-float/2addr v7, v14

    float-to-int v7, v7

    goto :goto_f

    :cond_1a
    move/from16 v21, v7

    move/from16 v7, v19

    :goto_f
    iget v14, v0, Lcom/ninja/engine/EI;->OooO0o:I

    if-nez v14, :cond_1b

    iget-object v14, v9, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    move/from16 v22, v10

    iget v10, v14, Lcom/ninja/engine/oO00oOO0;->OooOoOO:I

    iget v14, v14, Lcom/ninja/engine/oO00oOO0;->OooOoO:I

    move/from16 v23, v1

    goto :goto_10

    :cond_1b
    move/from16 v22, v10

    iget-object v10, v9, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget v14, v10, Lcom/ninja/engine/oO00oOO0;->OooOooO:I

    iget v10, v10, Lcom/ninja/engine/oO00oOO0;->OooOoo:I

    move/from16 v23, v1

    move/from16 v25, v14

    move v14, v10

    move/from16 v10, v25

    :goto_10
    iget v1, v9, Lcom/ninja/engine/EI;->OooO00o:I

    move/from16 v24, v3

    const/4 v3, 0x1

    if-ne v1, v3, :cond_1c

    iget v1, v11, Lcom/ninja/engine/oOO0oO0O;->OooOOO0:I

    invoke-static {v7, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    goto :goto_11

    :cond_1c
    move v1, v7

    :goto_11
    invoke-static {v14, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    if-lez v10, :cond_1d

    invoke-static {v10, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    :cond_1d
    if-eq v1, v7, :cond_1e

    add-int/lit8 v13, v13, 0x1

    move v7, v1

    :cond_1e
    iget-object v1, v9, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v1, v7}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    :goto_12
    add-int/lit8 v12, v12, 0x1

    move/from16 v11, v19

    move/from16 v14, v20

    move/from16 v7, v21

    move/from16 v10, v22

    move/from16 v1, v23

    move/from16 v3, v24

    const/high16 v9, 0x3f000000    # 0.5f

    goto/16 :goto_e

    :cond_1f
    move/from16 v23, v1

    move/from16 v24, v3

    move/from16 v21, v7

    move/from16 v20, v14

    if-lez v13, :cond_23

    sub-int/2addr v15, v13

    const/4 v1, 0x0

    const/4 v14, 0x0

    :goto_13
    if-ge v1, v4, :cond_24

    iget-object v3, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/EI;

    iget-object v7, v3, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v7}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    move-result v7

    const/16 v9, 0x8

    if-ne v7, v9, :cond_20

    goto :goto_14

    :cond_20
    if-lez v1, :cond_21

    if-lt v1, v5, :cond_21

    iget-object v7, v3, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v7, v7, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v14, v7

    :cond_21
    iget-object v7, v3, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v7, v7, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    add-int/2addr v14, v7

    if-ge v1, v8, :cond_22

    if-ge v1, v6, :cond_22

    iget-object v3, v3, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v3, v3, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    neg-int v3, v3

    add-int/2addr v14, v3

    :cond_22
    :goto_14
    add-int/lit8 v1, v1, 0x1

    goto :goto_13

    :cond_23
    move/from16 v14, v20

    :cond_24
    iget v1, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0o:I

    const/4 v3, 0x2

    if-ne v1, v3, :cond_25

    if-nez v13, :cond_25

    const/4 v1, 0x0

    iput v1, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0o:I

    goto :goto_15

    :cond_25
    const/4 v1, 0x0

    goto :goto_15

    :cond_26
    move/from16 v23, v1

    move/from16 v24, v3

    move/from16 v21, v7

    move/from16 v20, v14

    const/4 v1, 0x0

    const/4 v3, 0x2

    :goto_15
    if-le v14, v2, :cond_27

    iput v3, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0o:I

    :cond_27
    if-lez v24, :cond_28

    if-nez v15, :cond_28

    if-ne v5, v6, :cond_28

    iput v3, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0o:I

    :cond_28
    iget v3, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0o:I

    const/4 v7, 0x1

    move/from16 v9, v24

    if-ne v3, v7, :cond_38

    if-le v9, v7, :cond_29

    sub-int/2addr v2, v14

    add-int/lit8 v3, v9, -0x1

    div-int/2addr v2, v3

    goto :goto_16

    :cond_29
    if-ne v9, v7, :cond_2a

    sub-int/2addr v2, v14

    const/4 v3, 0x2

    div-int/2addr v2, v3

    goto :goto_16

    :cond_2a
    const/4 v2, 0x0

    :goto_16
    if-lez v15, :cond_2b

    const/4 v2, 0x0

    :cond_2b
    move/from16 v7, v21

    const/4 v3, 0x0

    :goto_17
    if-ge v3, v4, :cond_56

    if-eqz v23, :cond_2c

    add-int/lit8 v1, v3, 0x1

    sub-int v1, v4, v1

    goto :goto_18

    :cond_2c
    move v1, v3

    :goto_18
    iget-object v9, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/EI;

    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v9}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    move-result v9

    const/16 v10, 0x8

    if-ne v9, v10, :cond_2d

    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v9, v7}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v1, v7}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    goto :goto_20

    :cond_2d
    if-lez v3, :cond_2f

    if-eqz v23, :cond_2e

    sub-int/2addr v7, v2

    goto :goto_19

    :cond_2e
    add-int/2addr v7, v2

    :cond_2f
    :goto_19
    if-lez v3, :cond_31

    if-lt v3, v5, :cond_31

    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v9, v9, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    if-eqz v23, :cond_30

    sub-int/2addr v7, v9

    goto :goto_1a

    :cond_30
    add-int/2addr v7, v9

    :cond_31
    :goto_1a
    if-eqz v23, :cond_32

    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    :goto_1b
    invoke-virtual {v9, v7}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    goto :goto_1c

    :cond_32
    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    goto :goto_1b

    :goto_1c
    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v10, v9, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v11, v1, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v12, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v11, v12, :cond_33

    iget v11, v1, Lcom/ninja/engine/EI;->OooO00o:I

    const/4 v12, 0x1

    if-ne v11, v12, :cond_33

    iget v10, v9, Lcom/ninja/engine/oOO0oO0O;->OooOOO0:I

    :cond_33
    if-eqz v23, :cond_34

    sub-int/2addr v7, v10

    goto :goto_1d

    :cond_34
    add-int/2addr v7, v10

    :goto_1d
    if-eqz v23, :cond_35

    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    :goto_1e
    invoke-virtual {v9, v7}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    const/4 v9, 0x1

    goto :goto_1f

    :cond_35
    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    goto :goto_1e

    :goto_1f
    iput-boolean v9, v1, Lcom/ninja/engine/EI;->OooO0oO:Z

    if-ge v3, v8, :cond_37

    if-ge v3, v6, :cond_37

    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    neg-int v1, v1

    if-eqz v23, :cond_36

    sub-int/2addr v7, v1

    goto :goto_20

    :cond_36
    add-int/2addr v7, v1

    :cond_37
    :goto_20
    add-int/lit8 v3, v3, 0x1

    goto :goto_17

    :cond_38
    if-nez v3, :cond_45

    sub-int/2addr v2, v14

    const/4 v3, 0x1

    add-int/lit8 v7, v9, 0x1

    div-int/2addr v2, v7

    if-lez v15, :cond_39

    const/4 v2, 0x0

    :cond_39
    move/from16 v7, v21

    const/4 v3, 0x0

    :goto_21
    if-ge v3, v4, :cond_56

    if-eqz v23, :cond_3a

    add-int/lit8 v1, v3, 0x1

    sub-int v1, v4, v1

    goto :goto_22

    :cond_3a
    move v1, v3

    :goto_22
    iget-object v9, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/EI;

    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v9}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    move-result v9

    const/16 v10, 0x8

    if-ne v9, v10, :cond_3b

    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v9, v7}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v1, v7}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    goto :goto_2a

    :cond_3b
    if-eqz v23, :cond_3c

    sub-int/2addr v7, v2

    goto :goto_23

    :cond_3c
    add-int/2addr v7, v2

    :goto_23
    if-lez v3, :cond_3e

    if-lt v3, v5, :cond_3e

    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v9, v9, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    if-eqz v23, :cond_3d

    sub-int/2addr v7, v9

    goto :goto_24

    :cond_3d
    add-int/2addr v7, v9

    :cond_3e
    :goto_24
    if-eqz v23, :cond_3f

    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    :goto_25
    invoke-virtual {v9, v7}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    goto :goto_26

    :cond_3f
    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    goto :goto_25

    :goto_26
    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v10, v9, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v11, v1, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v12, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v11, v12, :cond_40

    iget v11, v1, Lcom/ninja/engine/EI;->OooO00o:I

    const/4 v12, 0x1

    if-ne v11, v12, :cond_40

    iget v9, v9, Lcom/ninja/engine/oOO0oO0O;->OooOOO0:I

    invoke-static {v10, v9}, Ljava/lang/Math;->min(II)I

    move-result v10

    :cond_40
    if-eqz v23, :cond_41

    sub-int/2addr v7, v10

    goto :goto_27

    :cond_41
    add-int/2addr v7, v10

    :goto_27
    if-eqz v23, :cond_42

    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    :goto_28
    invoke-virtual {v9, v7}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    goto :goto_29

    :cond_42
    iget-object v9, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    goto :goto_28

    :goto_29
    if-ge v3, v8, :cond_44

    if-ge v3, v6, :cond_44

    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    neg-int v1, v1

    if-eqz v23, :cond_43

    sub-int/2addr v7, v1

    goto :goto_2a

    :cond_43
    add-int/2addr v7, v1

    :cond_44
    :goto_2a
    add-int/lit8 v3, v3, 0x1

    goto :goto_21

    :cond_45
    const/4 v7, 0x2

    if-ne v3, v7, :cond_56

    iget v3, v0, Lcom/ninja/engine/EI;->OooO0o:I

    if-nez v3, :cond_46

    iget-object v3, v0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v3}, Lcom/ninja/engine/oO00oOO0;->OooOooo()F

    move-result v3

    goto :goto_2b

    :cond_46
    iget-object v3, v0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v3}, Lcom/ninja/engine/oO00oOO0;->Oooooo0()F

    move-result v3

    :goto_2b
    if-eqz v23, :cond_47

    const/high16 v7, 0x3f800000    # 1.0f

    sub-float v3, v7, v3

    :cond_47
    sub-int/2addr v2, v14

    int-to-float v2, v2

    mul-float v2, v2, v3

    const/high16 v3, 0x3f000000    # 0.5f

    add-float/2addr v2, v3

    float-to-int v2, v2

    if-ltz v2, :cond_48

    if-lez v15, :cond_49

    :cond_48
    const/4 v2, 0x0

    :cond_49
    if-eqz v23, :cond_4a

    sub-int v7, v21, v2

    goto :goto_2c

    :cond_4a
    add-int v7, v21, v2

    :goto_2c
    const/4 v3, 0x0

    :goto_2d
    if-ge v3, v4, :cond_56

    if-eqz v23, :cond_4b

    add-int/lit8 v1, v3, 0x1

    sub-int v1, v4, v1

    goto :goto_2e

    :cond_4b
    move v1, v3

    :goto_2e
    iget-object v2, v0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/EI;

    iget-object v2, v1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    move-result v2

    const/16 v9, 0x8

    if-ne v2, v9, :cond_4c

    iget-object v2, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v2, v7}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v1, v7}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    const/4 v12, 0x1

    goto :goto_36

    :cond_4c
    if-lez v3, :cond_4e

    if-lt v3, v5, :cond_4e

    iget-object v2, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    if-eqz v23, :cond_4d

    sub-int/2addr v7, v2

    goto :goto_2f

    :cond_4d
    add-int/2addr v7, v2

    :cond_4e
    :goto_2f
    if-eqz v23, :cond_4f

    iget-object v2, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    :goto_30
    invoke-virtual {v2, v7}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    goto :goto_31

    :cond_4f
    iget-object v2, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    goto :goto_30

    :goto_31
    iget-object v2, v1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v10, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v11, v1, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v12, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v11, v12, :cond_50

    iget v11, v1, Lcom/ninja/engine/EI;->OooO00o:I

    const/4 v12, 0x1

    if-ne v11, v12, :cond_51

    iget v10, v2, Lcom/ninja/engine/oOO0oO0O;->OooOOO0:I

    goto :goto_32

    :cond_50
    const/4 v12, 0x1

    :cond_51
    :goto_32
    if-eqz v23, :cond_52

    sub-int/2addr v7, v10

    goto :goto_33

    :cond_52
    add-int/2addr v7, v10

    :goto_33
    if-eqz v23, :cond_53

    iget-object v2, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    :goto_34
    invoke-virtual {v2, v7}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    goto :goto_35

    :cond_53
    iget-object v2, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    goto :goto_34

    :goto_35
    if-ge v3, v8, :cond_55

    if-ge v3, v6, :cond_55

    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    neg-int v1, v1

    if-eqz v23, :cond_54

    sub-int/2addr v7, v1

    goto :goto_36

    :cond_54
    add-int/2addr v7, v1

    :cond_55
    :goto_36
    add-int/lit8 v3, v3, 0x1

    goto :goto_2d

    :cond_56
    :goto_37
    return-void
.end method

.method public OooO0Oo()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/ninja/engine/EI;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/ninja/engine/EI;->OooO0Oo()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x1

    .line 30
    if-ge v0, v1, :cond_1

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    iget-object v2, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Lcom/ninja/engine/EI;

    .line 41
    .line 42
    iget-object v2, v2, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 43
    .line 44
    iget-object v4, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 45
    .line 46
    sub-int/2addr v0, v1

    .line 47
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lcom/ninja/engine/EI;

    .line 52
    .line 53
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 54
    .line 55
    iget v4, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 56
    .line 57
    if-nez v4, :cond_5

    .line 58
    .line 59
    iget-object v1, v2, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 60
    .line 61
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 62
    .line 63
    invoke-virtual {p0, v1, v3}, Lcom/ninja/engine/EI;->OooO(Lcom/ninja/engine/oOo00ooO;I)Lcom/ninja/engine/oOO0O0o0;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0OOo0;->OooOo0O()Lcom/ninja/engine/oO00oOO0;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    if-eqz v4, :cond_2

    .line 76
    .line 77
    iget-object v1, v4, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 78
    .line 79
    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    :cond_2
    if-eqz v2, :cond_3

    .line 84
    .line 85
    iget-object v4, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 86
    .line 87
    invoke-virtual {p0, v4, v2, v1}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 88
    .line 89
    .line 90
    :cond_3
    invoke-virtual {p0, v0, v3}, Lcom/ninja/engine/EI;->OooO(Lcom/ninja/engine/oOo00ooO;I)Lcom/ninja/engine/oOO0O0o0;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0OOo0;->OooOo0o()Lcom/ninja/engine/oO00oOO0;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    if-eqz v2, :cond_4

    .line 103
    .line 104
    iget-object v0, v2, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 105
    .line 106
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    :cond_4
    if-eqz v1, :cond_9

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_5
    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 114
    .line 115
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 116
    .line 117
    invoke-virtual {p0, v2, v1}, Lcom/ninja/engine/EI;->OooO(Lcom/ninja/engine/oOo00ooO;I)Lcom/ninja/engine/oOO0O0o0;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0OOo0;->OooOo0O()Lcom/ninja/engine/oO00oOO0;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    if-eqz v4, :cond_6

    .line 130
    .line 131
    iget-object v2, v4, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    .line 132
    .line 133
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    :cond_6
    if-eqz v3, :cond_7

    .line 138
    .line 139
    iget-object v4, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 140
    .line 141
    invoke-virtual {p0, v4, v3, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 142
    .line 143
    .line 144
    :cond_7
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/EI;->OooO(Lcom/ninja/engine/oOo00ooO;I)Lcom/ninja/engine/oOO0O0o0;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0OOo0;->OooOo0o()Lcom/ninja/engine/oO00oOO0;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    if-eqz v2, :cond_8

    .line 157
    .line 158
    iget-object v0, v2, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    .line 159
    .line 160
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    :cond_8
    if-eqz v1, :cond_9

    .line 165
    .line 166
    :goto_1
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 167
    .line 168
    neg-int v0, v0

    .line 169
    invoke-virtual {p0, v2, v1, v0}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 170
    .line 171
    .line 172
    :cond_9
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 173
    .line 174
    iput-object p0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO00o:Lcom/ninja/engine/oOO0O0OO;

    .line 175
    .line 176
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 177
    .line 178
    iput-object p0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO00o:Lcom/ninja/engine/oOO0O0OO;

    .line 179
    .line 180
    return-void
.end method

.method public OooO0o()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/EI;->OooO0OO:Lcom/ninja/engine/Cn;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/ninja/engine/EI;

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/ninja/engine/EI;->OooO0o()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public OooO0o0()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/EI;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/ninja/engine/EI;->OooO0o0()V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public OooOO0()J
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v0, :cond_0

    .line 11
    .line 12
    iget-object v4, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    check-cast v4, Lcom/ninja/engine/EI;

    .line 19
    .line 20
    iget-object v5, v4, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 21
    .line 22
    iget v5, v5, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 23
    .line 24
    int-to-long v5, v5

    .line 25
    add-long/2addr v1, v5

    .line 26
    invoke-virtual {v4}, Lcom/ninja/engine/EI;->OooOO0()J

    .line 27
    .line 28
    .line 29
    move-result-wide v5

    .line 30
    add-long/2addr v1, v5

    .line 31
    iget-object v4, v4, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 32
    .line 33
    iget v4, v4, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 34
    .line 35
    int-to-long v4, v4

    .line 36
    add-long/2addr v1, v4

    .line 37
    add-int/lit8 v3, v3, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-wide v1
.end method

.method public OooOOO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 7
    .line 8
    iput-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 9
    .line 10
    return-void
.end method

.method public OooOOOo()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    .line 11
    iget-object v3, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lcom/ninja/engine/EI;

    .line 18
    .line 19
    invoke-virtual {v3}, Lcom/ninja/engine/EI;->OooOOOo()Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    return v1

    .line 26
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x1

    .line 30
    return v0
.end method

.method public final OooOo0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 2
    .line 3
    :goto_0
    iget v1, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO00oOO0;->o000oOoO(I)Lcom/ninja/engine/oO00oOO0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    move-object v4, v1

    .line 10
    move-object v1, v0

    .line 11
    move-object v0, v4

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iput-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 18
    .line 19
    iget v2, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oO00oOO0;->OoooOoo(I)Lcom/ninja/engine/EI;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    iget v0, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO00oOO0;->OoooO0(I)Lcom/ninja/engine/oO00oOO0;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :goto_1
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object v1, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 37
    .line 38
    iget v2, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oO00oOO0;->OoooOoo(I)Lcom/ninja/engine/EI;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    iget v1, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO00oOO0;->OoooO0(I)Lcom/ninja/engine/oO00oOO0;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    :cond_2
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    const/4 v2, 0x1

    .line 65
    if-eqz v1, :cond_4

    .line 66
    .line 67
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Lcom/ninja/engine/EI;

    .line 72
    .line 73
    iget v3, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 74
    .line 75
    if-nez v3, :cond_3

    .line 76
    .line 77
    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 78
    .line 79
    iput-object p0, v1, Lcom/ninja/engine/oO00oOO0;->OooO0OO:Lcom/ninja/engine/o0o0OOo0;

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_3
    if-ne v3, v2, :cond_2

    .line 83
    .line 84
    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 85
    .line 86
    iput-object p0, v1, Lcom/ninja/engine/oO00oOO0;->OooO0Oo:Lcom/ninja/engine/o0o0OOo0;

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    iget v0, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 90
    .line 91
    if-nez v0, :cond_5

    .line 92
    .line 93
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Lcom/ninja/engine/oO00oOO;

    .line 100
    .line 101
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO;->o00O0OO()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_5

    .line 106
    .line 107
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-le v0, v2, :cond_5

    .line 114
    .line 115
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    sub-int/2addr v1, v2

    .line 122
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Lcom/ninja/engine/EI;

    .line 127
    .line 128
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 129
    .line 130
    iput-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 131
    .line 132
    :cond_5
    iget v0, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 133
    .line 134
    if-nez v0, :cond_6

    .line 135
    .line 136
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 137
    .line 138
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->Oooo00O()I

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    goto :goto_3

    .line 143
    :cond_6
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 144
    .line 145
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooooO()I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    :goto_3
    iput v0, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0o:I

    .line 150
    .line 151
    return-void
.end method

.method public final OooOo0O()Lcom/ninja/engine/oO00oOO0;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/EI;

    .line 17
    .line 18
    iget-object v2, v1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/16 v3, 0x8

    .line 25
    .line 26
    if-eq v2, v3, :cond_0

    .line 27
    .line 28
    iget-object v0, v1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    return-object v0
.end method

.method public final OooOo0o()Lcom/ninja/engine/oO00oOO0;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    :goto_0
    if-ltz v0, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/ninja/engine/EI;

    .line 18
    .line 19
    iget-object v2, v1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->ooOO()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/16 v3, 0x8

    .line 26
    .line 27
    if-eq v2, v3, :cond_0

    .line 28
    .line 29
    iget-object v0, v1, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v0, 0x0

    .line 36
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ChainRun "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const-string v1, "horizontal : "

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v1, "vertical : "

    .line 16
    .line 17
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/ninja/engine/o0o0OOo0;->OooOO0O:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lcom/ninja/engine/EI;

    .line 37
    .line 38
    const-string v3, "<"

    .line 39
    .line 40
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v2, "> "

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    return-object v0
.end method
