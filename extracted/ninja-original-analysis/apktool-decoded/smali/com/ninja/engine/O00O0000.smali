.class public Lcom/ninja/engine/O00O0000;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

.field public static final OooO0O0:Lcom/ninja/engine/oooOOoo0$OooO00o;

.field public static final OooO0OO:Lcom/ninja/engine/oooOOoo0$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 23

    .line 1
    const-string v21, "cl"

    .line 2
    .line 3
    const-string v22, "hd"

    .line 4
    .line 5
    const-string v0, "nm"

    .line 6
    .line 7
    const-string v1, "ind"

    .line 8
    .line 9
    const-string v2, "refId"

    .line 10
    .line 11
    const-string v3, "ty"

    .line 12
    .line 13
    const-string v4, "parent"

    .line 14
    .line 15
    const-string v5, "sw"

    .line 16
    .line 17
    const-string v6, "sh"

    .line 18
    .line 19
    const-string v7, "sc"

    .line 20
    .line 21
    const-string v8, "ks"

    .line 22
    .line 23
    const-string v9, "tt"

    .line 24
    .line 25
    const-string v10, "masksProperties"

    .line 26
    .line 27
    const-string v11, "shapes"

    .line 28
    .line 29
    const-string v12, "t"

    .line 30
    .line 31
    const-string v13, "ef"

    .line 32
    .line 33
    const-string v14, "sr"

    .line 34
    .line 35
    const-string v15, "st"

    .line 36
    .line 37
    const-string v16, "w"

    .line 38
    .line 39
    const-string v17, "h"

    .line 40
    .line 41
    const-string v18, "ip"

    .line 42
    .line 43
    const-string v19, "op"

    .line 44
    .line 45
    const-string v20, "tm"

    .line 46
    .line 47
    filled-new-array/range {v0 .. v22}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0}, Lcom/ninja/engine/oooOOoo0$OooO00o;->OooO00o([Ljava/lang/String;)Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/ninja/engine/O00O0000;->OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 56
    .line 57
    const-string v0, "d"

    .line 58
    .line 59
    const-string v1, "a"

    .line 60
    .line 61
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Lcom/ninja/engine/oooOOoo0$OooO00o;->OooO00o([Ljava/lang/String;)Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, Lcom/ninja/engine/O00O0000;->OooO0O0:Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 70
    .line 71
    const-string v0, "nm"

    .line 72
    .line 73
    filled-new-array {v0}, [Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-static {v0}, Lcom/ninja/engine/oooOOoo0$OooO00o;->OooO00o([Ljava/lang/String;)Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Lcom/ninja/engine/O00O0000;->OooO0OO:Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 82
    .line 83
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/O00O00;
    .locals 38
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    .line 1
    sget-object v1, Lcom/ninja/engine/O00O00$OooO0O0;->OooOOoo:Lcom/ninja/engine/O00O00$OooO0O0;

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0OO()V

    const-string v2, "UNSET"

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const-wide/16 v11, -0x1

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    const/4 v14, 0x0

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v15

    move-object/from16 v31, v1

    move-object v9, v2

    move-object/from16 v20, v3

    move-object/from16 v21, v20

    move-object/from16 v29, v21

    move-object/from16 v30, v29

    move-object/from16 v32, v30

    move-wide/from16 v16, v4

    move-wide/from16 v18, v11

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/high16 v25, 0x3f800000    # 1.0f

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v33, 0x0

    move-object/from16 v11, v32

    move-object v12, v11

    :cond_0
    :goto_0
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v3

    if-eqz v3, :cond_f

    sget-object v3, Lcom/ninja/engine/O00O0000;->OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

    invoke-virtual {v0, v3}, Lcom/ninja/engine/oooOOoo0;->Oooo0O0(Lcom/ninja/engine/oooOOoo0$OooO00o;)I

    move-result v3

    const/4 v4, 0x1

    packed-switch v3, :pswitch_data_0

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->Oooo0OO()V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OoooO0O()V

    goto :goto_0

    :pswitch_0
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0O()Z

    move-result v33

    goto :goto_0

    :pswitch_1
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOoo()Ljava/lang/String;

    move-result-object v11

    goto :goto_0

    :pswitch_2
    invoke-static {v0, v7, v6}, Lcom/ninja/engine/o00O0OO0;->OooO0o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;Z)Lcom/ninja/engine/o00O000o;

    move-result-object v32

    goto :goto_0

    :pswitch_3
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0o()D

    move-result-wide v2

    double-to-float v2, v2

    goto :goto_0

    :pswitch_4
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0o()D

    move-result-wide v3

    double-to-float v1, v3

    goto :goto_0

    :pswitch_5
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    move-result v3

    int-to-float v3, v3

    invoke-static {}, Lcom/ninja/engine/jF;->OooO0o0()F

    move-result v4

    mul-float v3, v3, v4

    float-to-int v3, v3

    move/from16 v28, v3

    goto :goto_0

    :pswitch_6
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    move-result v3

    int-to-float v3, v3

    invoke-static {}, Lcom/ninja/engine/jF;->OooO0o0()F

    move-result v4

    mul-float v3, v3, v4

    float-to-int v3, v3

    move/from16 v27, v3

    goto :goto_0

    :pswitch_7
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0o()D

    move-result-wide v3

    double-to-float v3, v3

    move/from16 v26, v3

    goto :goto_0

    :pswitch_8
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0o()D

    move-result-wide v3

    double-to-float v3, v3

    move/from16 v25, v3

    goto :goto_0

    :pswitch_9
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0O0()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0OO()V

    :goto_2
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v4

    if-eqz v4, :cond_2

    sget-object v4, Lcom/ninja/engine/O00O0000;->OooO0OO:Lcom/ninja/engine/oooOOoo0$OooO00o;

    invoke-virtual {v0, v4}, Lcom/ninja/engine/oooOOoo0;->Oooo0O0(Lcom/ninja/engine/oooOOoo0$OooO00o;)I

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->Oooo0OO()V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OoooO0O()V

    goto :goto_2

    :cond_1
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOoo()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0o0()V

    goto :goto_1

    :cond_3
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0Oo()V

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Lottie doesn\'t support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :goto_3
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v7, v3}, Lcom/ninja/engine/e;->OooO00o(Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_a
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0OO()V

    :goto_4
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v3

    if-eqz v3, :cond_8

    sget-object v3, Lcom/ninja/engine/O00O0000;->OooO0O0:Lcom/ninja/engine/oooOOoo0$OooO00o;

    invoke-virtual {v0, v3}, Lcom/ninja/engine/oooOOoo0;->Oooo0O0(Lcom/ninja/engine/oooOOoo0$OooO00o;)I

    move-result v3

    if-eqz v3, :cond_7

    if-eq v3, v4, :cond_4

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->Oooo0OO()V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OoooO0O()V

    goto :goto_4

    :cond_4
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0O0()V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/o00O0O00;->OooO00o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O0;

    move-result-object v3

    move-object/from16 v30, v3

    :cond_5
    :goto_5
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OoooO0O()V

    goto :goto_5

    :cond_6
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0Oo()V

    goto :goto_4

    :cond_7
    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/o00O0OO0;->OooO0Oo(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/oo00o;

    move-result-object v29

    goto :goto_4

    :cond_8
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0o0()V

    goto/16 :goto_0

    :pswitch_b
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0O0()V

    :cond_9
    :goto_6
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/oO0O0O0o;->OooO00o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/ooOOOoo0;

    move-result-object v3

    if-eqz v3, :cond_9

    invoke-interface {v8, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_a
    :goto_7
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0Oo()V

    goto/16 :goto_0

    :pswitch_c
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0O0()V

    :goto_8
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/Z0;->OooO00o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/V0;

    move-result-object v3

    invoke-interface {v10, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_b
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v3

    invoke-virtual {v7, v3}, Lcom/ninja/engine/e;->OooOo00(I)V

    goto :goto_7

    :pswitch_d
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    move-result v3

    invoke-static {}, Lcom/ninja/engine/O00O00$OooO0O0;->values()[Lcom/ninja/engine/O00O00$OooO0O0;

    move-result-object v5

    array-length v5, v5

    if-lt v3, v5, :cond_c

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Unsupported matte type: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    goto/16 :goto_3

    :cond_c
    invoke-static {}, Lcom/ninja/engine/O00O00$OooO0O0;->values()[Lcom/ninja/engine/O00O00$OooO0O0;

    move-result-object v5

    aget-object v31, v5, v3

    sget-object v3, Lcom/ninja/engine/O00O0000$OooO00o;->OooO00o:[I

    invoke-virtual/range {v31 .. v31}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v3, v3, v5

    if-eq v3, v4, :cond_e

    const/4 v5, 0x2

    if-eq v3, v5, :cond_d

    goto :goto_a

    :cond_d
    const-string v3, "Unsupported matte type: Luma Inverted"

    :goto_9
    invoke-virtual {v7, v3}, Lcom/ninja/engine/e;->OooO00o(Ljava/lang/String;)V

    goto :goto_a

    :cond_e
    const-string v3, "Unsupported matte type: Luma"

    goto :goto_9

    :goto_a
    invoke-virtual {v7, v4}, Lcom/ninja/engine/e;->OooOo00(I)V

    goto/16 :goto_0

    :pswitch_e
    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/o00O0O0O;->OooO0oO(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O0O0;

    move-result-object v21

    goto/16 :goto_0

    :pswitch_f
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOoo()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v24

    goto/16 :goto_0

    :pswitch_10
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    move-result v3

    int-to-float v3, v3

    invoke-static {}, Lcom/ninja/engine/jF;->OooO0o0()F

    move-result v4

    mul-float v3, v3, v4

    float-to-int v3, v3

    move/from16 v23, v3

    goto/16 :goto_0

    :pswitch_11
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    move-result v3

    int-to-float v3, v3

    invoke-static {}, Lcom/ninja/engine/jF;->OooO0o0()F

    move-result v4

    mul-float v3, v3, v4

    float-to-int v3, v3

    move/from16 v22, v3

    goto/16 :goto_0

    :pswitch_12
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    move-result v3

    int-to-long v3, v3

    move-wide/from16 v18, v3

    goto/16 :goto_0

    :pswitch_13
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    move-result v3

    sget-object v12, Lcom/ninja/engine/O00O00$OooO00o;->OooOoO0:Lcom/ninja/engine/O00O00$OooO00o;

    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    if-ge v3, v4, :cond_0

    invoke-static {}, Lcom/ninja/engine/O00O00$OooO00o;->values()[Lcom/ninja/engine/O00O00$OooO00o;

    move-result-object v4

    aget-object v12, v4, v3

    goto/16 :goto_0

    :pswitch_14
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOoo()Ljava/lang/String;

    move-result-object v20

    goto/16 :goto_0

    :pswitch_15
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    move-result v3

    int-to-long v3, v3

    move-wide/from16 v16, v3

    goto/16 :goto_0

    :pswitch_16
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOoo()Ljava/lang/String;

    move-result-object v9

    goto/16 :goto_0

    :cond_f
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0o0()V

    div-float v34, v1, v25

    div-float v35, v2, v25

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    cmpl-float v0, v34, v14

    if-lez v0, :cond_10

    new-instance v5, Lcom/ninja/engine/O0;

    invoke-static/range {v34 .. v34}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v36

    const/4 v4, 0x0

    const/16 v37, 0x0

    move-object v0, v5

    move-object/from16 v1, p1

    move-object v2, v15

    move-object v3, v15

    move-object v14, v5

    move/from16 v5, v37

    move-object/from16 v37, v10

    move-object v10, v6

    move-object/from16 v6, v36

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/O0;-><init>(Lcom/ninja/engine/e;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    invoke-interface {v10, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_b
    const/4 v0, 0x0

    goto :goto_c

    :cond_10
    move-object/from16 v37, v10

    move-object v10, v6

    goto :goto_b

    :goto_c
    cmpl-float v0, v35, v0

    if-lez v0, :cond_11

    goto :goto_d

    :cond_11
    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/e;->OooO0o()F

    move-result v0

    move/from16 v35, v0

    :goto_d
    new-instance v14, Lcom/ninja/engine/O0;

    invoke-static/range {v35 .. v35}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    const/4 v4, 0x0

    move-object v0, v14

    move-object/from16 v1, p1

    move-object v2, v13

    move-object v3, v13

    move/from16 v5, v34

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/O0;-><init>(Lcom/ninja/engine/e;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    invoke-interface {v10, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance v13, Lcom/ninja/engine/O0;

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    move-object v0, v13

    move-object v2, v15

    move-object v3, v15

    move/from16 v5, v35

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/O0;-><init>(Lcom/ninja/engine/e;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    invoke-interface {v10, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const-string v0, ".ai"

    invoke-virtual {v9, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_12

    const-string v0, "ai"

    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_13

    :cond_12
    const-string v0, "Convert your Illustrator layers to shape layers."

    invoke-virtual {v7, v0}, Lcom/ninja/engine/e;->OooO00o(Ljava/lang/String;)V

    :cond_13
    new-instance v34, Lcom/ninja/engine/O00O00;

    move-object/from16 v0, v34

    move-object v1, v8

    move-object/from16 v2, p1

    move-object v3, v9

    move-wide/from16 v4, v16

    move-object v6, v12

    move-wide/from16 v7, v18

    move-object/from16 v9, v20

    move-object/from16 v35, v10

    move-object/from16 v10, v37

    move-object/from16 v11, v21

    move/from16 v12, v22

    move/from16 v13, v23

    move/from16 v14, v24

    move/from16 v15, v25

    move/from16 v16, v26

    move/from16 v17, v27

    move/from16 v18, v28

    move-object/from16 v19, v29

    move-object/from16 v20, v30

    move-object/from16 v21, v35

    move-object/from16 v22, v31

    move-object/from16 v23, v32

    move/from16 v24, v33

    invoke-direct/range {v0 .. v24}, Lcom/ninja/engine/O00O00;-><init>(Ljava/util/List;Lcom/ninja/engine/e;Ljava/lang/String;JLcom/ninja/engine/O00O00$OooO00o;JLjava/lang/String;Ljava/util/List;Lcom/ninja/engine/o00O0O0;IIIFFIILcom/ninja/engine/oo00o;Lcom/ninja/engine/o00O0;Ljava/util/List;Lcom/ninja/engine/O00O00$OooO0O0;Lcom/ninja/engine/o00O000o;Z)V

    return-object v34

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static OooO0O0(Lcom/ninja/engine/e;)Lcom/ninja/engine/O00O00;
    .locals 26

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/e;->OooO0O0()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    new-instance v25, Lcom/ninja/engine/O00O00;

    .line 8
    .line 9
    move-object/from16 v0, v25

    .line 10
    .line 11
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget-object v6, Lcom/ninja/engine/O00O00$OooO00o;->OooOOoo:Lcom/ninja/engine/O00O00$OooO00o;

    .line 16
    .line 17
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v10

    .line 21
    new-instance v4, Lcom/ninja/engine/o00O0O0;

    .line 22
    .line 23
    move-object v11, v4

    .line 24
    invoke-direct {v4}, Lcom/ninja/engine/o00O0O0;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    .line 28
    .line 29
    .line 30
    move-result v17

    .line 31
    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    .line 32
    .line 33
    .line 34
    move-result v18

    .line 35
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v21

    .line 39
    sget-object v22, Lcom/ninja/engine/O00O00$OooO0O0;->OooOOoo:Lcom/ninja/engine/O00O00$OooO0O0;

    .line 40
    .line 41
    const/16 v23, 0x0

    .line 42
    .line 43
    const/16 v24, 0x0

    .line 44
    .line 45
    const-string v3, "__container"

    .line 46
    .line 47
    const-wide/16 v4, -0x1

    .line 48
    .line 49
    const-wide/16 v7, -0x1

    .line 50
    .line 51
    const/4 v9, 0x0

    .line 52
    const/4 v12, 0x0

    .line 53
    const/4 v13, 0x0

    .line 54
    const/4 v14, 0x0

    .line 55
    const/4 v15, 0x0

    .line 56
    const/16 v16, 0x0

    .line 57
    .line 58
    const/16 v19, 0x0

    .line 59
    .line 60
    const/16 v20, 0x0

    .line 61
    .line 62
    invoke-direct/range {v0 .. v24}, Lcom/ninja/engine/O00O00;-><init>(Ljava/util/List;Lcom/ninja/engine/e;Ljava/lang/String;JLcom/ninja/engine/O00O00$OooO00o;JLjava/lang/String;Ljava/util/List;Lcom/ninja/engine/o00O0O0;IIIFFIILcom/ninja/engine/oo00o;Lcom/ninja/engine/o00O0;Ljava/util/List;Lcom/ninja/engine/O00O00$OooO0O0;Lcom/ninja/engine/o00O000o;Z)V

    .line 63
    .line 64
    .line 65
    return-object v25
.end method
