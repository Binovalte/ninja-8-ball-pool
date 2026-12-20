.class public Lcom/ninja/engine/ooOO00O0;
.super Lcom/ninja/engine/EI;
.source "SourceFile"


# static fields
.field public static OooOO0O:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lcom/ninja/engine/ooOO00O0;->OooOO0O:[I

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO00oOO0;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/EI;-><init>(Lcom/ninja/engine/oO00oOO0;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/oOO0O0o0$OooO00o;->OooOo0O:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 7
    .line 8
    iput-object v0, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0o0:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 11
    .line 12
    sget-object v0, Lcom/ninja/engine/oOO0O0o0$OooO00o;->OooOo0o:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 13
    .line 14
    iput-object v0, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0o0:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput p1, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oOO0O0OO;)V
    .locals 16

    move-object/from16 v8, p0

    .line 1
    sget-object v0, Lcom/ninja/engine/ooOO00O0$OooO00o;->OooO00o:[I

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooOO0:Lcom/ninja/engine/EI$OooO0O0;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x2

    const/4 v2, 0x3

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eq v0, v9, :cond_2

    if-eq v0, v1, :cond_1

    if-eq v0, v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v1, v0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    move-object/from16 v3, p1

    invoke-virtual {v8, v3, v1, v0, v10}, Lcom/ninja/engine/EI;->OooOOo0(Lcom/ninja/engine/oOO0O0OO;Lcom/ninja/engine/oOo00ooO;Lcom/ninja/engine/oOo00ooO;I)V

    return-void

    :cond_1
    move-object/from16 v3, p1

    invoke-virtual/range {p0 .. p1}, Lcom/ninja/engine/EI;->OooOOo(Lcom/ninja/engine/oOO0O0OO;)V

    goto :goto_0

    :cond_2
    move-object/from16 v3, p1

    invoke-virtual/range {p0 .. p1}, Lcom/ninja/engine/EI;->OooOOoo(Lcom/ninja/engine/oOO0O0OO;)V

    :goto_0
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    const/high16 v11, 0x3f000000    # 0.5f

    if-nez v0, :cond_21

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v3, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v0, v3, :cond_21

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget v3, v0, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    if-eq v3, v1, :cond_20

    if-eq v3, v2, :cond_3

    goto/16 :goto_11

    :cond_3
    iget v1, v0, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    const/4 v3, -0x1

    if-eqz v1, :cond_7

    if-ne v1, v2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoo0()I

    move-result v0

    if-eq v0, v3, :cond_5

    if-eqz v0, :cond_6

    if-eq v0, v9, :cond_5

    const/4 v0, 0x0

    goto :goto_2

    :cond_5
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v1, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    int-to-float v1, v1

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result v0

    mul-float v1, v1, v0

    :goto_1
    add-float/2addr v1, v11

    float-to-int v0, v1

    goto :goto_2

    :cond_6
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v1, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    int-to-float v1, v1

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result v0

    div-float/2addr v1, v0

    goto :goto_1

    :goto_2
    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v1, v0}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    goto/16 :goto_11

    :cond_7
    :goto_3
    iget-object v1, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v12, v1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v13, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, v0, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    iget-object v1, v1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v1, :cond_8

    const/4 v1, 0x1

    goto :goto_4

    :cond_8
    const/4 v1, 0x0

    :goto_4
    iget-object v2, v0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object v2, v2, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v2, :cond_9

    const/4 v2, 0x1

    goto :goto_5

    :cond_9
    const/4 v2, 0x0

    :goto_5
    iget-object v4, v0, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    iget-object v4, v4, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v4, :cond_a

    const/4 v4, 0x1

    goto :goto_6

    :cond_a
    const/4 v4, 0x0

    :goto_6
    iget-object v5, v0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    iget-object v5, v5, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v5, :cond_b

    const/4 v5, 0x1

    goto :goto_7

    :cond_b
    const/4 v5, 0x0

    :goto_7
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoo0()I

    move-result v14

    if-eqz v1, :cond_14

    if-eqz v2, :cond_14

    if-eqz v4, :cond_14

    if-eqz v5, :cond_14

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result v15

    iget-boolean v0, v12, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz v0, :cond_e

    iget-boolean v0, v13, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz v0, :cond_e

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-eqz v1, :cond_d

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-nez v1, :cond_c

    goto :goto_8

    :cond_c
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int v2, v0, v1

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    sub-int v3, v0, v1

    iget v0, v12, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget v1, v12, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int v4, v0, v1

    iget v0, v13, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget v1, v13, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    sub-int v5, v0, v1

    sget-object v1, Lcom/ninja/engine/ooOO00O0;->OooOO0O:[I

    move-object/from16 v0, p0

    move v6, v15

    move v7, v14

    invoke-virtual/range {v0 .. v7}, Lcom/ninja/engine/ooOO00O0;->OooOo0([IIIIIFI)V

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    sget-object v1, Lcom/ninja/engine/ooOO00O0;->OooOO0O:[I

    aget v1, v1, v10

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    sget-object v1, Lcom/ninja/engine/ooOO00O0;->OooOO0O:[I

    aget v1, v1, v9

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    :cond_d
    :goto_8
    return-void

    :cond_e
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz v1, :cond_11

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v2, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz v2, :cond_11

    iget-boolean v2, v12, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-eqz v2, :cond_10

    iget-boolean v2, v13, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-nez v2, :cond_f

    goto :goto_9

    :cond_f
    iget v2, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v2, v0

    iget v0, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    sub-int v3, v0, v1

    iget-object v0, v12, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget v1, v12, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int v4, v0, v1

    iget-object v0, v13, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget v1, v13, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    sub-int v5, v0, v1

    sget-object v1, Lcom/ninja/engine/ooOO00O0;->OooOO0O:[I

    move-object/from16 v0, p0

    move v6, v15

    move v7, v14

    invoke-virtual/range {v0 .. v7}, Lcom/ninja/engine/ooOO00O0;->OooOo0([IIIIIFI)V

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    sget-object v1, Lcom/ninja/engine/ooOO00O0;->OooOO0O:[I

    aget v1, v1, v10

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    sget-object v1, Lcom/ninja/engine/ooOO00O0;->OooOO0O:[I

    aget v1, v1, v9

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    goto :goto_a

    :cond_10
    :goto_9
    return-void

    :cond_11
    :goto_a
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-eqz v1, :cond_13

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-eqz v1, :cond_13

    iget-boolean v1, v12, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-eqz v1, :cond_13

    iget-boolean v1, v13, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-nez v1, :cond_12

    goto :goto_c

    :cond_12
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int v2, v0, v1

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    sub-int v3, v0, v1

    iget-object v0, v12, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget v1, v12, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int v4, v0, v1

    iget-object v0, v13, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget v1, v13, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    sub-int v5, v0, v1

    sget-object v1, Lcom/ninja/engine/ooOO00O0;->OooOO0O:[I

    move-object/from16 v0, p0

    move v6, v15

    move v7, v14

    invoke-virtual/range {v0 .. v7}, Lcom/ninja/engine/ooOO00O0;->OooOo0([IIIIIFI)V

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    sget-object v1, Lcom/ninja/engine/ooOO00O0;->OooOO0O:[I

    aget v1, v1, v10

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    sget-object v1, Lcom/ninja/engine/ooOO00O0;->OooOO0O:[I

    aget v1, v1, v9

    :goto_b
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    goto/16 :goto_11

    :cond_13
    :goto_c
    return-void

    :cond_14
    if-eqz v1, :cond_1a

    if-eqz v4, :cond_1a

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-eqz v0, :cond_19

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-nez v0, :cond_15

    goto :goto_e

    :cond_15
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result v0

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOO0O0o0;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v2, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v1, v2

    iget-object v2, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/oOO0O0o0;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v4, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v4, v4, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    sub-int/2addr v2, v4

    if-eq v14, v3, :cond_18

    if-eqz v14, :cond_18

    if-eq v14, v9, :cond_16

    goto/16 :goto_11

    :cond_16
    sub-int/2addr v2, v1

    invoke-virtual {v8, v2, v10}, Lcom/ninja/engine/EI;->OooO0oO(II)I

    move-result v1

    int-to-float v2, v1

    div-float/2addr v2, v0

    add-float/2addr v2, v11

    float-to-int v2, v2

    invoke-virtual {v8, v2, v9}, Lcom/ninja/engine/EI;->OooO0oO(II)I

    move-result v3

    if-eq v2, v3, :cond_17

    int-to-float v1, v3

    mul-float v1, v1, v0

    :goto_d
    add-float/2addr v1, v11

    float-to-int v1, v1

    :cond_17
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v0, v3}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    goto/16 :goto_11

    :cond_18
    sub-int/2addr v2, v1

    invoke-virtual {v8, v2, v10}, Lcom/ninja/engine/EI;->OooO0oO(II)I

    move-result v1

    int-to-float v2, v1

    mul-float v2, v2, v0

    add-float/2addr v2, v11

    float-to-int v2, v2

    invoke-virtual {v8, v2, v9}, Lcom/ninja/engine/EI;->OooO0oO(II)I

    move-result v3

    if-eq v2, v3, :cond_17

    int-to-float v1, v3

    div-float/2addr v1, v0

    goto :goto_d

    :cond_19
    :goto_e
    return-void

    :cond_1a
    if-eqz v2, :cond_21

    if-eqz v5, :cond_21

    iget-boolean v0, v12, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-eqz v0, :cond_1f

    iget-boolean v0, v13, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-nez v0, :cond_1b

    goto :goto_10

    :cond_1b
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result v0

    iget-object v1, v12, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOO0O0o0;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget v2, v12, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v1, v2

    iget-object v2, v13, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/oOO0O0o0;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget v4, v13, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    sub-int/2addr v2, v4

    if-eq v14, v3, :cond_1e

    if-eqz v14, :cond_1c

    if-eq v14, v9, :cond_1e

    goto :goto_11

    :cond_1c
    sub-int/2addr v2, v1

    invoke-virtual {v8, v2, v9}, Lcom/ninja/engine/EI;->OooO0oO(II)I

    move-result v1

    int-to-float v2, v1

    mul-float v2, v2, v0

    add-float/2addr v2, v11

    float-to-int v2, v2

    invoke-virtual {v8, v2, v10}, Lcom/ninja/engine/EI;->OooO0oO(II)I

    move-result v3

    if-eq v2, v3, :cond_1d

    int-to-float v1, v3

    div-float/2addr v1, v0

    :goto_f
    add-float/2addr v1, v11

    float-to-int v1, v1

    :cond_1d
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v0, v3}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    goto/16 :goto_b

    :cond_1e
    sub-int/2addr v2, v1

    invoke-virtual {v8, v2, v9}, Lcom/ninja/engine/EI;->OooO0oO(II)I

    move-result v1

    int-to-float v2, v1

    div-float/2addr v2, v0

    add-float/2addr v2, v11

    float-to-int v2, v2

    invoke-virtual {v8, v2, v10}, Lcom/ninja/engine/EI;->OooO0oO(II)I

    move-result v3

    if-eq v2, v3, :cond_1d

    int-to-float v1, v3

    mul-float v1, v1, v0

    goto :goto_f

    :cond_1f
    :goto_10
    return-void

    :cond_20
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    move-result-object v0

    if-eqz v0, :cond_21

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz v1, :cond_21

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget v1, v1, Lcom/ninja/engine/oO00oOO0;->OooOoo0:F

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    int-to-float v0, v0

    mul-float v0, v0, v1

    add-float/2addr v0, v11

    float-to-int v0, v0

    goto/16 :goto_2

    :cond_21
    :goto_11
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-eqz v1, :cond_29

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v2, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-nez v2, :cond_22

    goto/16 :goto_12

    :cond_22
    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz v0, :cond_23

    iget-boolean v0, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz v0, :cond_23

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz v0, :cond_23

    return-void

    :cond_23
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v0, :cond_24

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v0, v1, :cond_24

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget v1, v0, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    if-nez v1, :cond_24

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o0O0O00()Z

    move-result v0

    if-nez v0, :cond_24

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOO0O0o0;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v2, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v3, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v0, v3

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v3, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v3, v3, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v1, v3

    sub-int v3, v1, v0

    invoke-virtual {v2, v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v0, v3}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    return-void

    :cond_24
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v0, :cond_26

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v0, v1, :cond_26

    iget v0, v8, Lcom/ninja/engine/EI;->OooO00o:I

    if-ne v0, v9, :cond_26

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_26

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_26

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOO0O0o0;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v2, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v0, v2

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v2, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v1, v2

    sub-int/2addr v1, v0

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v0, v0, Lcom/ninja/engine/oOO0oO0O;->OooOOO0:I

    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget v2, v1, Lcom/ninja/engine/oO00oOO0;->OooOoOO:I

    iget v1, v1, Lcom/ninja/engine/oO00oOO0;->OooOoO:I

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    if-lez v2, :cond_25

    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    :cond_25
    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v1, v0}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    :cond_26
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v0, :cond_27

    return-void

    :cond_27
    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/oOO0O0o0;

    iget v2, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v3, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v3, v3, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v2, v3

    iget v3, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v4, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v4, v4, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v3, v4

    iget-object v4, v8, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v4}, Lcom/ninja/engine/oO00oOO0;->OooOooo()F

    move-result v4

    if-ne v0, v1, :cond_28

    iget v2, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget v3, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    const/high16 v4, 0x3f000000    # 0.5f

    :cond_28
    sub-int/2addr v3, v2

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    sub-int/2addr v3, v0

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    int-to-float v1, v2

    add-float/2addr v1, v11

    int-to-float v2, v3

    mul-float v2, v2, v4

    add-float/2addr v1, v2

    float-to-int v1, v1

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object v0, v8, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, v8, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v2, v8, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    add-int/2addr v1, v2

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    :cond_29
    :goto_12
    return-void
.end method

.method public OooO0Oo()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 17
    .line 18
    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 19
    .line 20
    if-nez v0, :cond_3

    .line 21
    .line 22
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 29
    .line 30
    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 31
    .line 32
    if-eq v0, v1, :cond_5

    .line 33
    .line 34
    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 35
    .line 36
    if-ne v0, v1, :cond_2

    .line 37
    .line 38
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    sget-object v3, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 51
    .line 52
    if-eq v2, v3, :cond_1

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    if-ne v2, v1, :cond_2

    .line 59
    .line 60
    :cond_1
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 65
    .line 66
    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 67
    .line 68
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    sub-int/2addr v1, v2

    .line 73
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 74
    .line 75
    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    sub-int/2addr v1, v2

    .line 82
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 83
    .line 84
    iget-object v3, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 85
    .line 86
    iget-object v3, v3, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 87
    .line 88
    iget-object v4, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 89
    .line 90
    iget-object v4, v4, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 91
    .line 92
    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    invoke-virtual {p0, v2, v3, v4}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 97
    .line 98
    .line 99
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 100
    .line 101
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 102
    .line 103
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 104
    .line 105
    iget-object v3, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 106
    .line 107
    iget-object v3, v3, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 108
    .line 109
    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    neg-int v3, v3

    .line 114
    invoke-virtual {p0, v2, v0, v3}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 124
    .line 125
    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 126
    .line 127
    if-ne v0, v1, :cond_5

    .line 128
    .line 129
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 130
    .line 131
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 132
    .line 133
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->o00O0O()I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 142
    .line 143
    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 144
    .line 145
    if-ne v0, v1, :cond_5

    .line 146
    .line 147
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 148
    .line 149
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    if-eqz v0, :cond_5

    .line 154
    .line 155
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    sget-object v3, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 160
    .line 161
    if-eq v2, v3, :cond_4

    .line 162
    .line 163
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->Oooo00o()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    if-ne v2, v1, :cond_5

    .line 168
    .line 169
    :cond_4
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 170
    .line 171
    iget-object v2, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 172
    .line 173
    iget-object v2, v2, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 174
    .line 175
    iget-object v3, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 176
    .line 177
    iget-object v3, v3, Lcom/ninja/engine/oO00oOO0;->OoooO00:Lcom/ninja/engine/oOo00ooO;

    .line 178
    .line 179
    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    invoke-virtual {p0, v1, v2, v3}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 184
    .line 185
    .line 186
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 187
    .line 188
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 189
    .line 190
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 191
    .line 192
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 193
    .line 194
    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooO0O:Lcom/ninja/engine/oOo00ooO;

    .line 195
    .line 196
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    neg-int v2, v2

    .line 201
    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :cond_5
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 206
    .line 207
    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 208
    .line 209
    const/4 v2, 0x0

    .line 210
    const/4 v3, 0x1

    .line 211
    if-eqz v1, :cond_c

    .line 212
    .line 213
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 214
    .line 215
    iget-boolean v4, v1, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    .line 216
    .line 217
    if-eqz v4, :cond_c

    .line 218
    .line 219
    iget-object v0, v1, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 220
    .line 221
    aget-object v4, v0, v2

    .line 222
    .line 223
    iget-object v5, v4, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 224
    .line 225
    if-eqz v5, :cond_9

    .line 226
    .line 227
    aget-object v6, v0, v3

    .line 228
    .line 229
    iget-object v6, v6, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 230
    .line 231
    if-eqz v6, :cond_9

    .line 232
    .line 233
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->o0O0O00()Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_6

    .line 238
    .line 239
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 240
    .line 241
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 242
    .line 243
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 244
    .line 245
    aget-object v1, v1, v2

    .line 246
    .line 247
    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 248
    .line 249
    .line 250
    move-result v1

    .line 251
    iput v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 252
    .line 253
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 254
    .line 255
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 256
    .line 257
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 258
    .line 259
    aget-object v1, v1, v3

    .line 260
    .line 261
    :goto_1
    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    neg-int v1, v1

    .line 266
    iput v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 267
    .line 268
    goto/16 :goto_9

    .line 269
    .line 270
    :cond_6
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 271
    .line 272
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 273
    .line 274
    aget-object v0, v0, v2

    .line 275
    .line 276
    invoke-virtual {p0, v0}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    if-eqz v0, :cond_7

    .line 281
    .line 282
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 283
    .line 284
    iget-object v4, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 285
    .line 286
    iget-object v4, v4, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 287
    .line 288
    aget-object v2, v4, v2

    .line 289
    .line 290
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 295
    .line 296
    .line 297
    :cond_7
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 298
    .line 299
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 300
    .line 301
    aget-object v0, v0, v3

    .line 302
    .line 303
    invoke-virtual {p0, v0}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    if-eqz v0, :cond_8

    .line 308
    .line 309
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 310
    .line 311
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 312
    .line 313
    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 314
    .line 315
    aget-object v2, v2, v3

    .line 316
    .line 317
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 318
    .line 319
    .line 320
    move-result v2

    .line 321
    neg-int v2, v2

    .line 322
    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 323
    .line 324
    .line 325
    :cond_8
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 326
    .line 327
    iput-boolean v3, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0O0:Z

    .line 328
    .line 329
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 330
    .line 331
    iput-boolean v3, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0O0:Z

    .line 332
    .line 333
    goto/16 :goto_9

    .line 334
    .line 335
    :cond_9
    if-eqz v5, :cond_a

    .line 336
    .line 337
    invoke-virtual {p0, v4}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    if-eqz v0, :cond_1a

    .line 342
    .line 343
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 344
    .line 345
    iget-object v3, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 346
    .line 347
    iget-object v3, v3, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 348
    .line 349
    aget-object v2, v3, v2

    .line 350
    .line 351
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 352
    .line 353
    .line 354
    move-result v2

    .line 355
    goto :goto_2

    .line 356
    :cond_a
    aget-object v0, v0, v3

    .line 357
    .line 358
    iget-object v2, v0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 359
    .line 360
    if-eqz v2, :cond_b

    .line 361
    .line 362
    invoke-virtual {p0, v0}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    if-eqz v0, :cond_1a

    .line 367
    .line 368
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 369
    .line 370
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 371
    .line 372
    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 373
    .line 374
    aget-object v2, v2, v3

    .line 375
    .line 376
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 377
    .line 378
    .line 379
    move-result v2

    .line 380
    neg-int v2, v2

    .line 381
    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 382
    .line 383
    .line 384
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 385
    .line 386
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 387
    .line 388
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 389
    .line 390
    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 391
    .line 392
    neg-int v2, v2

    .line 393
    goto :goto_3

    .line 394
    :cond_b
    instance-of v0, v1, Lcom/ninja/engine/ooO0OO0O;

    .line 395
    .line 396
    if-nez v0, :cond_1a

    .line 397
    .line 398
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    if-eqz v0, :cond_1a

    .line 403
    .line 404
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 405
    .line 406
    sget-object v1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOoO0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 407
    .line 408
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 413
    .line 414
    if-nez v0, :cond_1a

    .line 415
    .line 416
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 417
    .line 418
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 423
    .line 424
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 425
    .line 426
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 427
    .line 428
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 429
    .line 430
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00Ooo()I

    .line 431
    .line 432
    .line 433
    move-result v2

    .line 434
    :goto_2
    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 435
    .line 436
    .line 437
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 438
    .line 439
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 440
    .line 441
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 442
    .line 443
    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 444
    .line 445
    :goto_3
    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 446
    .line 447
    .line 448
    goto/16 :goto_9

    .line 449
    .line 450
    :cond_c
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 451
    .line 452
    sget-object v4, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 453
    .line 454
    if-ne v1, v4, :cond_13

    .line 455
    .line 456
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 457
    .line 458
    iget v4, v1, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    .line 459
    .line 460
    const/4 v5, 0x2

    .line 461
    if-eq v4, v5, :cond_11

    .line 462
    .line 463
    const/4 v5, 0x3

    .line 464
    if-eq v4, v5, :cond_d

    .line 465
    .line 466
    goto/16 :goto_7

    .line 467
    .line 468
    :cond_d
    iget v4, v1, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    .line 469
    .line 470
    if-ne v4, v5, :cond_10

    .line 471
    .line 472
    iget-object v4, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 473
    .line 474
    iput-object p0, v4, Lcom/ninja/engine/oOO0O0o0;->OooO00o:Lcom/ninja/engine/oOO0O0OO;

    .line 475
    .line 476
    iget-object v4, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 477
    .line 478
    iput-object p0, v4, Lcom/ninja/engine/oOO0O0o0;->OooO00o:Lcom/ninja/engine/oOO0O0OO;

    .line 479
    .line 480
    iget-object v4, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 481
    .line 482
    iget-object v5, v4, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 483
    .line 484
    iput-object p0, v5, Lcom/ninja/engine/oOO0O0o0;->OooO00o:Lcom/ninja/engine/oOO0O0OO;

    .line 485
    .line 486
    iget-object v4, v4, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 487
    .line 488
    iput-object p0, v4, Lcom/ninja/engine/oOO0O0o0;->OooO00o:Lcom/ninja/engine/oOO0O0OO;

    .line 489
    .line 490
    iput-object p0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO00o:Lcom/ninja/engine/oOO0O0OO;

    .line 491
    .line 492
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->o000000()Z

    .line 493
    .line 494
    .line 495
    move-result v0

    .line 496
    if-eqz v0, :cond_e

    .line 497
    .line 498
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 499
    .line 500
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 501
    .line 502
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 503
    .line 504
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 505
    .line 506
    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 507
    .line 508
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 512
    .line 513
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 514
    .line 515
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 516
    .line 517
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 518
    .line 519
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 520
    .line 521
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 525
    .line 526
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 527
    .line 528
    iget-object v1, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 529
    .line 530
    iput-object p0, v1, Lcom/ninja/engine/oOO0O0o0;->OooO00o:Lcom/ninja/engine/oOO0O0OO;

    .line 531
    .line 532
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 533
    .line 534
    iget-object v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 535
    .line 536
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 537
    .line 538
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 539
    .line 540
    .line 541
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 542
    .line 543
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 544
    .line 545
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 546
    .line 547
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 548
    .line 549
    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 550
    .line 551
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 555
    .line 556
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 557
    .line 558
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 559
    .line 560
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 561
    .line 562
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 563
    .line 564
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 565
    .line 566
    .line 567
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 568
    .line 569
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 570
    .line 571
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 572
    .line 573
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 574
    .line 575
    :goto_4
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 576
    .line 577
    :goto_5
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    goto/16 :goto_7

    .line 581
    .line 582
    :cond_e
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 583
    .line 584
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o0O0O00()Z

    .line 585
    .line 586
    .line 587
    move-result v0

    .line 588
    if-eqz v0, :cond_f

    .line 589
    .line 590
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 591
    .line 592
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 593
    .line 594
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 595
    .line 596
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 597
    .line 598
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 599
    .line 600
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 601
    .line 602
    .line 603
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 604
    .line 605
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 606
    .line 607
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 608
    .line 609
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 610
    .line 611
    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 612
    .line 613
    goto :goto_5

    .line 614
    :cond_f
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 615
    .line 616
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 617
    .line 618
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 619
    .line 620
    :goto_6
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 621
    .line 622
    goto :goto_4

    .line 623
    :cond_10
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 624
    .line 625
    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 626
    .line 627
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 628
    .line 629
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 630
    .line 631
    .line 632
    iget-object v0, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 633
    .line 634
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 635
    .line 636
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 637
    .line 638
    .line 639
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 640
    .line 641
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 642
    .line 643
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 644
    .line 645
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 646
    .line 647
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 648
    .line 649
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 650
    .line 651
    .line 652
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 653
    .line 654
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 655
    .line 656
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 657
    .line 658
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 659
    .line 660
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 661
    .line 662
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 663
    .line 664
    .line 665
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 666
    .line 667
    iput-boolean v3, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0O0:Z

    .line 668
    .line 669
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 670
    .line 671
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 672
    .line 673
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 674
    .line 675
    .line 676
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 677
    .line 678
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 679
    .line 680
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 681
    .line 682
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 683
    .line 684
    .line 685
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 686
    .line 687
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 688
    .line 689
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 690
    .line 691
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 692
    .line 693
    .line 694
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 695
    .line 696
    goto :goto_6

    .line 697
    :cond_11
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 698
    .line 699
    .line 700
    move-result-object v0

    .line 701
    if-nez v0, :cond_12

    .line 702
    .line 703
    goto :goto_7

    .line 704
    :cond_12
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 705
    .line 706
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 707
    .line 708
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 709
    .line 710
    iget-object v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 711
    .line 712
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 713
    .line 714
    .line 715
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 716
    .line 717
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 718
    .line 719
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 720
    .line 721
    .line 722
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 723
    .line 724
    iput-boolean v3, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0O0:Z

    .line 725
    .line 726
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 727
    .line 728
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 729
    .line 730
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 731
    .line 732
    .line 733
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 734
    .line 735
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 736
    .line 737
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 738
    .line 739
    goto/16 :goto_5

    .line 740
    .line 741
    :cond_13
    :goto_7
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 742
    .line 743
    iget-object v1, v0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 744
    .line 745
    aget-object v4, v1, v2

    .line 746
    .line 747
    iget-object v5, v4, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 748
    .line 749
    if-eqz v5, :cond_17

    .line 750
    .line 751
    aget-object v6, v1, v3

    .line 752
    .line 753
    iget-object v6, v6, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 754
    .line 755
    if-eqz v6, :cond_17

    .line 756
    .line 757
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o0O0O00()Z

    .line 758
    .line 759
    .line 760
    move-result v0

    .line 761
    if-eqz v0, :cond_14

    .line 762
    .line 763
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 764
    .line 765
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 766
    .line 767
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 768
    .line 769
    aget-object v1, v1, v2

    .line 770
    .line 771
    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 772
    .line 773
    .line 774
    move-result v1

    .line 775
    iput v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 776
    .line 777
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 778
    .line 779
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 780
    .line 781
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 782
    .line 783
    aget-object v1, v1, v3

    .line 784
    .line 785
    goto/16 :goto_1

    .line 786
    .line 787
    :cond_14
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 788
    .line 789
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 790
    .line 791
    aget-object v0, v0, v2

    .line 792
    .line 793
    invoke-virtual {p0, v0}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    .line 794
    .line 795
    .line 796
    move-result-object v0

    .line 797
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 798
    .line 799
    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 800
    .line 801
    aget-object v1, v1, v3

    .line 802
    .line 803
    invoke-virtual {p0, v1}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    .line 804
    .line 805
    .line 806
    move-result-object v1

    .line 807
    if-eqz v0, :cond_15

    .line 808
    .line 809
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOO0O0o0;->OooO0O0(Lcom/ninja/engine/oOO0O0OO;)V

    .line 810
    .line 811
    .line 812
    :cond_15
    if-eqz v1, :cond_16

    .line 813
    .line 814
    invoke-virtual {v1, p0}, Lcom/ninja/engine/oOO0O0o0;->OooO0O0(Lcom/ninja/engine/oOO0O0OO;)V

    .line 815
    .line 816
    .line 817
    :cond_16
    sget-object v0, Lcom/ninja/engine/EI$OooO0O0;->OooOo0O:Lcom/ninja/engine/EI$OooO0O0;

    .line 818
    .line 819
    iput-object v0, p0, Lcom/ninja/engine/EI;->OooOO0:Lcom/ninja/engine/EI$OooO0O0;

    .line 820
    .line 821
    goto :goto_9

    .line 822
    :cond_17
    if-eqz v5, :cond_18

    .line 823
    .line 824
    invoke-virtual {p0, v4}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    .line 825
    .line 826
    .line 827
    move-result-object v0

    .line 828
    if-eqz v0, :cond_1a

    .line 829
    .line 830
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 831
    .line 832
    iget-object v4, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 833
    .line 834
    iget-object v4, v4, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 835
    .line 836
    aget-object v2, v4, v2

    .line 837
    .line 838
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 839
    .line 840
    .line 841
    move-result v2

    .line 842
    goto :goto_8

    .line 843
    :cond_18
    aget-object v1, v1, v3

    .line 844
    .line 845
    iget-object v2, v1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 846
    .line 847
    if-eqz v2, :cond_19

    .line 848
    .line 849
    invoke-virtual {p0, v1}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    .line 850
    .line 851
    .line 852
    move-result-object v0

    .line 853
    if-eqz v0, :cond_1a

    .line 854
    .line 855
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 856
    .line 857
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 858
    .line 859
    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    .line 860
    .line 861
    aget-object v2, v2, v3

    .line 862
    .line 863
    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 864
    .line 865
    .line 866
    move-result v2

    .line 867
    neg-int v2, v2

    .line 868
    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 869
    .line 870
    .line 871
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 872
    .line 873
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 874
    .line 875
    const/4 v2, -0x1

    .line 876
    iget-object v3, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 877
    .line 878
    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/ninja/engine/EI;->OooO0OO(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;ILcom/ninja/engine/oOO0oO0O;)V

    .line 879
    .line 880
    .line 881
    goto :goto_9

    .line 882
    :cond_19
    instance-of v1, v0, Lcom/ninja/engine/ooO0OO0O;

    .line 883
    .line 884
    if-nez v1, :cond_1a

    .line 885
    .line 886
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 887
    .line 888
    .line 889
    move-result-object v0

    .line 890
    if-eqz v0, :cond_1a

    .line 891
    .line 892
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 893
    .line 894
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 895
    .line 896
    .line 897
    move-result-object v0

    .line 898
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 899
    .line 900
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 901
    .line 902
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 903
    .line 904
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 905
    .line 906
    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00Ooo()I

    .line 907
    .line 908
    .line 909
    move-result v2

    .line 910
    :goto_8
    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    .line 911
    .line 912
    .line 913
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 914
    .line 915
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 916
    .line 917
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 918
    .line 919
    invoke-virtual {p0, v0, v1, v3, v2}, Lcom/ninja/engine/EI;->OooO0OO(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;ILcom/ninja/engine/oOO0oO0O;)V

    .line 920
    .line 921
    .line 922
    :cond_1a
    :goto_9
    return-void
.end method

.method public OooO0o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/EI;->OooO0OO:Lcom/ninja/engine/Cn;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0OO()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0OO()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0OO()V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Lcom/ninja/engine/EI;->OooO0oO:Z

    .line 21
    .line 22
    return-void
.end method

.method public OooO0o0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 8
    .line 9
    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO00oOO0;->o000oOoo(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public OooOOO()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/EI;->OooO0oO:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 5
    .line 6
    invoke-virtual {v1}, Lcom/ninja/engine/oOO0O0o0;->OooO0OO()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 10
    .line 11
    iput-boolean v0, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/ninja/engine/oOO0O0o0;->OooO0OO()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 19
    .line 20
    iput-boolean v0, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 21
    .line 22
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 23
    .line 24
    iput-boolean v0, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 25
    .line 26
    return-void
.end method

.method public OooOOOo()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 9
    .line 10
    iget v0, v0, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_1
    return v2
.end method

.method public final OooOo0([IIIIIFI)V
    .locals 2

    .line 1
    sub-int/2addr p3, p2

    .line 2
    sub-int/2addr p5, p4

    .line 3
    const/4 p2, -0x1

    .line 4
    const/4 p4, 0x0

    .line 5
    const/high16 v0, 0x3f000000    # 0.5f

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p7, p2, :cond_2

    .line 9
    .line 10
    if-eqz p7, :cond_1

    .line 11
    .line 12
    if-eq p7, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    int-to-float p2, p3

    .line 16
    mul-float p2, p2, p6

    .line 17
    .line 18
    add-float/2addr p2, v0

    .line 19
    float-to-int p2, p2

    .line 20
    aput p3, p1, p4

    .line 21
    .line 22
    aput p2, p1, v1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    int-to-float p2, p5

    .line 26
    mul-float p2, p2, p6

    .line 27
    .line 28
    add-float/2addr p2, v0

    .line 29
    float-to-int p2, p2

    .line 30
    aput p2, p1, p4

    .line 31
    .line 32
    aput p5, p1, v1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    int-to-float p2, p5

    .line 36
    mul-float p2, p2, p6

    .line 37
    .line 38
    add-float/2addr p2, v0

    .line 39
    float-to-int p2, p2

    .line 40
    int-to-float p7, p3

    .line 41
    div-float/2addr p7, p6

    .line 42
    add-float/2addr p7, v0

    .line 43
    float-to-int p6, p7

    .line 44
    if-gt p2, p3, :cond_3

    .line 45
    .line 46
    aput p2, p1, p4

    .line 47
    .line 48
    aput p5, p1, v1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    if-gt p6, p5, :cond_4

    .line 52
    .line 53
    aput p3, p1, p4

    .line 54
    .line 55
    aput p6, p1, v1

    .line 56
    .line 57
    :cond_4
    :goto_0
    return-void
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
    const-string v1, "HorizontalRun "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method
