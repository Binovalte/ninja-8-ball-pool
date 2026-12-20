.class public Lcom/ninja/engine/oo0oo0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

.field public static final OooO0O0:Lcom/ninja/engine/oooOOoo0$OooO00o;

.field public static final OooO0OO:Lcom/ninja/engine/oooOOoo0$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    const-string v10, "hd"

    .line 2
    .line 3
    const-string v11, "d"

    .line 4
    .line 5
    const-string v0, "nm"

    .line 6
    .line 7
    const-string v1, "g"

    .line 8
    .line 9
    const-string v2, "o"

    .line 10
    .line 11
    const-string v3, "t"

    .line 12
    .line 13
    const-string v4, "s"

    .line 14
    .line 15
    const-string v5, "e"

    .line 16
    .line 17
    const-string v6, "w"

    .line 18
    .line 19
    const-string v7, "lc"

    .line 20
    .line 21
    const-string v8, "lj"

    .line 22
    .line 23
    const-string v9, "ml"

    .line 24
    .line 25
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lcom/ninja/engine/oooOOoo0$OooO00o;->OooO00o([Ljava/lang/String;)Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lcom/ninja/engine/oo0oo0OO;->OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 34
    .line 35
    const-string v0, "p"

    .line 36
    .line 37
    const-string v1, "k"

    .line 38
    .line 39
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, Lcom/ninja/engine/oooOOoo0$OooO00o;->OooO00o([Ljava/lang/String;)Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/ninja/engine/oo0oo0OO;->OooO0O0:Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 48
    .line 49
    const-string v0, "n"

    .line 50
    .line 51
    const-string v1, "v"

    .line 52
    .line 53
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0}, Lcom/ninja/engine/oooOOoo0$OooO00o;->OooO00o([Ljava/lang/String;)Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Lcom/ninja/engine/oo0oo0OO;->OooO0OO:Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 62
    .line 63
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

.method public static OooO00o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/oo0oo0;
    .locals 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    const/4 v3, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    :goto_0
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v17

    if-eqz v17, :cond_c

    sget-object v2, Lcom/ninja/engine/oo0oo0OO;->OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

    invoke-virtual {v0, v2}, Lcom/ninja/engine/oooOOoo0;->Oooo0O0(Lcom/ninja/engine/oooOOoo0$OooO00o;)I

    move-result v2

    packed-switch v2, :pswitch_data_0

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->Oooo0OO()V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OoooO0O()V

    goto :goto_0

    :pswitch_0
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0O0()V

    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0OO()V

    const/4 v2, 0x0

    const/16 v18, 0x0

    :goto_2
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v19

    if-eqz v19, :cond_2

    sget-object v4, Lcom/ninja/engine/oo0oo0OO;->OooO0OO:Lcom/ninja/engine/oooOOoo0$OooO00o;

    invoke-virtual {v0, v4}, Lcom/ninja/engine/oooOOoo0;->Oooo0O0(Lcom/ninja/engine/oooOOoo0$OooO00o;)I

    move-result v4

    move-object/from16 v20, v14

    if-eqz v4, :cond_1

    const/4 v14, 0x1

    if-eq v4, v14, :cond_0

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->Oooo0OO()V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OoooO0O()V

    :goto_3
    move-object/from16 v14, v20

    goto :goto_2

    :cond_0
    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/o00O0OO0;->OooO0o0(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O000o;

    move-result-object v18

    goto :goto_3

    :cond_1
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOoo()Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_2
    move-object/from16 v20, v14

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0o0()V

    const-string v4, "o"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    move-object/from16 v14, v18

    const/4 v2, 0x1

    goto :goto_1

    :cond_3
    const-string v4, "d"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    const-string v4, "g"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    :cond_4
    const/4 v2, 0x1

    goto :goto_4

    :cond_5
    const/4 v2, 0x1

    goto :goto_5

    :goto_4
    invoke-virtual {v1, v2}, Lcom/ninja/engine/e;->OooOo0o(Z)V

    move-object/from16 v4, v18

    invoke-interface {v11, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_5
    move-object/from16 v14, v20

    goto :goto_1

    :cond_6
    move-object/from16 v20, v14

    const/4 v2, 0x1

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0Oo()V

    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v4

    if-ne v4, v2, :cond_7

    const/4 v2, 0x0

    invoke-interface {v11, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v11, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_7
    const/4 v2, 0x0

    :goto_6
    move-object/from16 v14, v20

    goto/16 :goto_0

    :pswitch_1
    const/4 v2, 0x0

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0O()Z

    move-result v15

    goto/16 :goto_0

    :pswitch_2
    move-object v4, v3

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0o()D

    move-result-wide v2

    double-to-float v13, v2

    :goto_7
    move-object v3, v4

    goto/16 :goto_0

    :pswitch_3
    move-object v4, v3

    invoke-static {}, Lcom/ninja/engine/Xq$OooO0OO;->values()[Lcom/ninja/engine/Xq$OooO0OO;

    move-result-object v2

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    move-result v3

    const/4 v12, 0x1

    sub-int/2addr v3, v12

    aget-object v12, v2, v3

    goto :goto_7

    :pswitch_4
    move-object v4, v3

    const/4 v2, 0x1

    invoke-static {}, Lcom/ninja/engine/Xq$OooO0O0;->values()[Lcom/ninja/engine/Xq$OooO0O0;

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    move-result v10

    sub-int/2addr v10, v2

    aget-object v10, v3, v10

    goto :goto_7

    :pswitch_5
    move-object v4, v3

    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/o00O0OO0;->OooO0o0(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O000o;

    move-result-object v9

    goto/16 :goto_0

    :pswitch_6
    move-object v4, v3

    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/o00O0OO0;->OooO(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O00Oo;

    move-result-object v8

    goto/16 :goto_0

    :pswitch_7
    move-object v4, v3

    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/o00O0OO0;->OooO(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O00Oo;

    move-result-object v7

    goto/16 :goto_0

    :pswitch_8
    move-object v4, v3

    const/4 v2, 0x1

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    move-result v3

    if-ne v3, v2, :cond_8

    sget-object v2, Lcom/ninja/engine/oo0oo0Oo;->OooOOoo:Lcom/ninja/engine/oo0oo0Oo;

    :goto_8
    move-object v5, v2

    goto :goto_7

    :cond_8
    sget-object v2, Lcom/ninja/engine/oo0oo0Oo;->OooOo00:Lcom/ninja/engine/oo0oo0Oo;

    goto :goto_8

    :pswitch_9
    move-object v4, v3

    invoke-static/range {p0 .. p1}, Lcom/ninja/engine/o00O0OO0;->OooO0oo(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O00O;

    move-result-object v16

    goto/16 :goto_0

    :pswitch_a
    move-object v4, v3

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0OO()V

    const/4 v2, -0x1

    :goto_9
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    move-result v3

    if-eqz v3, :cond_b

    sget-object v3, Lcom/ninja/engine/oo0oo0OO;->OooO0O0:Lcom/ninja/engine/oooOOoo0$OooO00o;

    invoke-virtual {v0, v3}, Lcom/ninja/engine/oooOOoo0;->Oooo0O0(Lcom/ninja/engine/oooOOoo0$OooO00o;)I

    move-result v3

    move-object/from16 v18, v6

    const/4 v6, 0x1

    if-eqz v3, :cond_a

    if-eq v3, v6, :cond_9

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->Oooo0OO()V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OoooO0O()V

    :goto_a
    move-object/from16 v6, v18

    goto :goto_9

    :cond_9
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/o00O0OO0;->OooO0oO(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;I)Lcom/ninja/engine/o00O00;

    move-result-object v3

    move-object v6, v3

    goto :goto_9

    :cond_a
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    move-result v2

    goto :goto_a

    :cond_b
    move-object/from16 v18, v6

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooO0o0()V

    goto :goto_7

    :pswitch_b
    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/oooOOoo0;->OooOOoo()Ljava/lang/String;

    move-result-object v3

    goto/16 :goto_0

    :cond_c
    move-object v4, v3

    if-nez v16, :cond_d

    new-instance v0, Lcom/ninja/engine/o00O00O;

    new-instance v1, Lcom/ninja/engine/O0;

    const/16 v2, 0x64

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/ninja/engine/O0;-><init>(Ljava/lang/Object;)V

    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/ninja/engine/o00O00O;-><init>(Ljava/util/List;)V

    move-object/from16 v16, v0

    :cond_d
    new-instance v17, Lcom/ninja/engine/oo0oo0;

    move-object/from16 v0, v17

    move-object v1, v4

    move-object v2, v5

    move-object v3, v6

    move-object/from16 v4, v16

    move-object v5, v7

    move-object v6, v8

    move-object v7, v9

    move-object v8, v10

    move-object v9, v12

    move v10, v13

    move-object v12, v14

    move v13, v15

    invoke-direct/range {v0 .. v13}, Lcom/ninja/engine/oo0oo0;-><init>(Ljava/lang/String;Lcom/ninja/engine/oo0oo0Oo;Lcom/ninja/engine/o00O00;Lcom/ninja/engine/o00O00O;Lcom/ninja/engine/o00O00Oo;Lcom/ninja/engine/o00O00Oo;Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/Xq$OooO0O0;Lcom/ninja/engine/Xq$OooO0OO;FLjava/util/List;Lcom/ninja/engine/o00O000o;Z)V

    return-object v17

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
