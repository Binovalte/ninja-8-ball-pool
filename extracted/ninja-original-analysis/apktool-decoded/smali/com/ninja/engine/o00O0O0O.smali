.class public Lcom/ninja/engine/o00O0O0O;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

.field public static final OooO0O0:Lcom/ninja/engine/oooOOoo0$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const-string v8, "sk"

    .line 2
    .line 3
    const-string v9, "sa"

    .line 4
    .line 5
    const-string v0, "a"

    .line 6
    .line 7
    const-string v1, "p"

    .line 8
    .line 9
    const-string v2, "s"

    .line 10
    .line 11
    const-string v3, "rz"

    .line 12
    .line 13
    const-string v4, "r"

    .line 14
    .line 15
    const-string v5, "o"

    .line 16
    .line 17
    const-string v6, "so"

    .line 18
    .line 19
    const-string v7, "eo"

    .line 20
    .line 21
    filled-new-array/range {v0 .. v9}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lcom/ninja/engine/oooOOoo0$OooO00o;->OooO00o([Ljava/lang/String;)Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lcom/ninja/engine/o00O0O0O;->OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 30
    .line 31
    const-string v0, "k"

    .line 32
    .line 33
    filled-new-array {v0}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Lcom/ninja/engine/oooOOoo0$OooO00o;->OooO00o([Ljava/lang/String;)Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/ninja/engine/o00O0O0O;->OooO0O0:Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 42
    .line 43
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

.method public static OooO00o(Lcom/ninja/engine/oOO00O;)Z
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/oOO00O;->OooO0OO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/oOO00O;->OooO0O0()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/ninja/engine/O0;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/ninja/engine/O0;->OooO0O0:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Landroid/graphics/PointF;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p0, v0, v0}, Landroid/graphics/PointF;->equals(FF)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    :cond_0
    const/4 v1, 0x1

    .line 32
    :cond_1
    return v1
.end method

.method public static OooO0O0(Lcom/ninja/engine/o00O0O0o;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o00O0O0o<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;)Z"
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    instance-of v0, p0, Lcom/ninja/engine/o00O00oO;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-interface {p0}, Lcom/ninja/engine/o00O0O0o;->OooO0OO()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/ninja/engine/o00O0O0o;->OooO0O0()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/ninja/engine/O0;

    .line 23
    .line 24
    iget-object p0, p0, Lcom/ninja/engine/O0;->OooO0O0:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, Landroid/graphics/PointF;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p0, v0, v0}, Landroid/graphics/PointF;->equals(FF)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    :cond_0
    const/4 v1, 0x1

    .line 36
    :cond_1
    return v1
.end method

.method public static OooO0OO(Lcom/ninja/engine/o00O000o;)Z
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/o00O000o;->OooO0OO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/o00O000o;->OooO0O0()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/ninja/engine/O0;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/ninja/engine/O0;->OooO0O0:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Ljava/lang/Float;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    const/4 v0, 0x0

    .line 29
    cmpl-float p0, p0, v0

    .line 30
    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    :cond_0
    const/4 v1, 0x1

    .line 34
    :cond_1
    return v1
.end method

.method public static OooO0Oo(Lcom/ninja/engine/o00O00o0;)Z
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/o00O00o0;->OooO0OO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/o00O00o0;->OooO0O0()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/ninja/engine/O0;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/ninja/engine/O0;->OooO0O0:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lcom/ninja/engine/so;

    .line 23
    .line 24
    const/high16 v0, 0x3f800000    # 1.0f

    .line 25
    .line 26
    invoke-virtual {p0, v0, v0}, Lcom/ninja/engine/so;->OooO00o(FF)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    :cond_0
    const/4 v1, 0x1

    .line 33
    :cond_1
    return v1
.end method

.method public static OooO0o(Lcom/ninja/engine/o00O000o;)Z
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/o00O000o;->OooO0OO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/o00O000o;->OooO0O0()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/ninja/engine/O0;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/ninja/engine/O0;->OooO0O0:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Ljava/lang/Float;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    const/4 v0, 0x0

    .line 29
    cmpl-float p0, p0, v0

    .line 30
    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    :cond_0
    const/4 v1, 0x1

    .line 34
    :cond_1
    return v1
.end method

.method public static OooO0o0(Lcom/ninja/engine/o00O000o;)Z
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/o00O000o;->OooO0OO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/o00O000o;->OooO0O0()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/ninja/engine/O0;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/ninja/engine/O0;->OooO0O0:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Ljava/lang/Float;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    const/4 v0, 0x0

    .line 29
    cmpl-float p0, p0, v0

    .line 30
    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    :cond_0
    const/4 v1, 0x1

    .line 34
    :cond_1
    return v1
.end method

.method public static OooO0oO(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O0O0;
    .locals 27
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v8, p1

    .line 1
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOoOO()Lcom/ninja/engine/oooOOoo0$OooO0O0;

    move-result-object v1

    sget-object v2, Lcom/ninja/engine/oooOOoo0$OooO0O0;->OooOo0:Lcom/ninja/engine/oooOOoo0$OooO0O0;

    const/4 v9, 0x0

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    const/4 v10, 0x1

    goto :goto_0

    :cond_0
    const/4 v10, 0x0

    :goto_0
    if-eqz v10, :cond_1

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0OO()V

    :cond_1
    const/4 v1, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v2

    if-eqz v2, :cond_6

    sget-object v2, Lcom/ninja/engine/o00O0O0O;->OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

    invoke-virtual {v0, v2}, Lcom/ninja/engine/oooOOoo0;->Oooo0O0(Lcom/ninja/engine/oooOOoo0$OooO00o;)I

    move-result v2

    packed-switch v2, :pswitch_data_0

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->Oooo0OO()V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OoooO0O()V

    goto :goto_1

    :pswitch_0
    invoke-static {v0, v8, v9}, Lcom/ninja/engine/o00O0OO0;->OooO0o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;Z)Lcom/ninja/engine/o00O000o;

    move-result-object v16

    goto :goto_1

    :pswitch_1
    invoke-static {v0, v8, v9}, Lcom/ninja/engine/o00O0OO0;->OooO0o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;Z)Lcom/ninja/engine/o00O000o;

    move-result-object v15

    goto :goto_1

    :pswitch_2
    invoke-static {v0, v8, v9}, Lcom/ninja/engine/o00O0OO0;->OooO0o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;Z)Lcom/ninja/engine/o00O000o;

    move-result-object v24

    goto :goto_1

    :pswitch_3
    invoke-static {v0, v8, v9}, Lcom/ninja/engine/o00O0OO0;->OooO0o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;Z)Lcom/ninja/engine/o00O000o;

    move-result-object v23

    goto :goto_1

    :pswitch_4
    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/o00O0OO0;->OooO0oo(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O00O;

    move-result-object v22

    goto :goto_1

    :pswitch_5
    const-string v1, "Lottie doesn\'t support 3D layers."

    invoke-virtual {v8, v1}, Lcom/ninja/engine/e;->OooO00o(Ljava/lang/String;)V

    :pswitch_6
    invoke-static {v0, v8, v9}, Lcom/ninja/engine/o00O0OO0;->OooO0o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;Z)Lcom/ninja/engine/o00O000o;

    move-result-object v17

    invoke-virtual/range {v17 .. v17}, Lcom/ninja/engine/o00O000o;->OooO0O0()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    invoke-virtual/range {v17 .. v17}, Lcom/ninja/engine/o00O000o;->OooO0O0()Ljava/util/List;

    move-result-object v7

    new-instance v6, Lcom/ninja/engine/O0;

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/e;->OooO0o()F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v18

    const/4 v5, 0x0

    const/16 v19, 0x0

    move-object v1, v6

    move-object/from16 v2, p1

    move-object v11, v6

    move/from16 v6, v19

    move-object v9, v7

    move-object/from16 v7, v18

    invoke-direct/range {v1 .. v7}, Lcom/ninja/engine/O0;-><init>(Lcom/ninja/engine/e;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    invoke-interface {v9, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    const/4 v2, 0x0

    goto :goto_2

    :cond_3
    invoke-virtual/range {v17 .. v17}, Lcom/ninja/engine/o00O000o;->OooO0O0()Ljava/util/List;

    move-result-object v1

    const/4 v3, 0x0

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/O0;

    iget-object v1, v1, Lcom/ninja/engine/O0;->OooO0O0:Ljava/lang/Object;

    if-nez v1, :cond_2

    invoke-virtual/range {v17 .. v17}, Lcom/ninja/engine/o00O000o;->OooO0O0()Ljava/util/List;

    move-result-object v9

    new-instance v11, Lcom/ninja/engine/O0;

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/e;->OooO0o()F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v1, v11

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v7}, Lcom/ninja/engine/O0;-><init>(Lcom/ninja/engine/e;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    const/4 v2, 0x0

    invoke-interface {v9, v2, v11}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :goto_2
    move-object/from16 v1, v17

    :goto_3
    const/4 v9, 0x0

    goto/16 :goto_1

    :pswitch_7
    const/4 v2, 0x0

    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/o00O0OO0;->OooOO0(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O00o0;

    move-result-object v14

    goto :goto_3

    :pswitch_8
    const/4 v2, 0x0

    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/o00O00OO;->OooO0O0(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O0O0o;

    move-result-object v13

    goto :goto_3

    :pswitch_9
    const/4 v2, 0x0

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0OO()V

    :goto_4
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v3

    if-eqz v3, :cond_5

    sget-object v3, Lcom/ninja/engine/o00O0O0O;->OooO0O0:Lcom/ninja/engine/oooOOoo0$OooO00o;

    invoke-virtual {v0, v3}, Lcom/ninja/engine/oooOOoo0;->Oooo0O0(Lcom/ninja/engine/oooOOoo0$OooO00o;)I

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->Oooo0OO()V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OoooO0O()V

    goto :goto_4

    :cond_4
    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/o00O00OO;->OooO00o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/oOO00O;

    move-result-object v12

    goto :goto_4

    :cond_5
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0o0()V

    goto :goto_3

    :cond_6
    if-eqz v10, :cond_7

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0o0()V

    :cond_7
    invoke-static {v12}, Lcom/ninja/engine/o00O0O0O;->OooO00o(Lcom/ninja/engine/oOO00O;)Z

    move-result v0

    if-eqz v0, :cond_8

    const/16 v18, 0x0

    goto :goto_5

    :cond_8
    move-object/from16 v18, v12

    :goto_5
    invoke-static {v13}, Lcom/ninja/engine/o00O0O0O;->OooO0O0(Lcom/ninja/engine/o00O0O0o;)Z

    move-result v0

    if-eqz v0, :cond_9

    const/16 v19, 0x0

    goto :goto_6

    :cond_9
    move-object/from16 v19, v13

    :goto_6
    invoke-static {v1}, Lcom/ninja/engine/o00O0O0O;->OooO0OO(Lcom/ninja/engine/o00O000o;)Z

    move-result v0

    if-eqz v0, :cond_a

    const/16 v21, 0x0

    goto :goto_7

    :cond_a
    move-object/from16 v21, v1

    :goto_7
    invoke-static {v14}, Lcom/ninja/engine/o00O0O0O;->OooO0Oo(Lcom/ninja/engine/o00O00o0;)Z

    move-result v0

    if-eqz v0, :cond_b

    const/4 v14, 0x0

    :cond_b
    invoke-static {v15}, Lcom/ninja/engine/o00O0O0O;->OooO0o(Lcom/ninja/engine/o00O000o;)Z

    move-result v0

    if-eqz v0, :cond_c

    const/16 v25, 0x0

    goto :goto_8

    :cond_c
    move-object/from16 v25, v15

    :goto_8
    invoke-static/range {v16 .. v16}, Lcom/ninja/engine/o00O0O0O;->OooO0o0(Lcom/ninja/engine/o00O000o;)Z

    move-result v0

    if-eqz v0, :cond_d

    const/16 v26, 0x0

    goto :goto_9

    :cond_d
    move-object/from16 v26, v16

    :goto_9
    new-instance v0, Lcom/ninja/engine/o00O0O0;

    move-object/from16 v17, v0

    move-object/from16 v20, v14

    invoke-direct/range {v17 .. v26}, Lcom/ninja/engine/o00O0O0;-><init>(Lcom/ninja/engine/oOO00O;Lcom/ninja/engine/o00O0O0o;Lcom/ninja/engine/o00O00o0;Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/o00O00O;Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/o00O000o;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_5
        :pswitch_6
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
