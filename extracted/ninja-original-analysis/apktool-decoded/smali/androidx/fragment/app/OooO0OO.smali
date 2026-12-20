.class public Landroidx/fragment/app/OooO0OO;
.super Landroidx/fragment/app/OooOO0O;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/OooO0OO$OooOOO0;,
        Landroidx/fragment/app/OooO0OO$OooOO0O;,
        Landroidx/fragment/app/OooO0OO$OooOO0o;
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;)V
    .locals 0
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-direct {p0, p1}, Landroidx/fragment/app/OooOO0O;-><init>(Landroid/view/ViewGroup;)V

    return-void
.end method


# virtual methods
.method public OooO0o(Ljava/util/List;Z)V
    .locals 12
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/OooOO0O$OooO0o0;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    move-object v8, v1

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v9, 0x2

    const/4 v3, 0x1

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {v2}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v4

    iget-object v4, v4, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    invoke-static {v4}, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooO0o0(Landroid/view/View;)Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    move-result-object v4

    sget-object v5, Landroidx/fragment/app/OooO0OO$OooO00o;->OooO00o:[I

    invoke-virtual {v2}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    aget v5, v5, v6

    if-eq v5, v3, :cond_2

    if-eq v5, v9, :cond_2

    const/4 v3, 0x3

    if-eq v5, v3, :cond_2

    const/4 v3, 0x4

    if-eq v5, v3, :cond_1

    goto :goto_0

    :cond_1
    sget-object v3, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    if-eq v4, v3, :cond_0

    move-object v8, v2

    goto :goto_0

    :cond_2
    sget-object v3, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    if-ne v4, v3, :cond_0

    if-nez v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_3
    invoke-static {v9}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v0

    const-string v10, " to "

    if-eqz v0, :cond_4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Executing operations from "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {p0, p1}, Landroidx/fragment/app/OooO0OO;->OooOoO0(Ljava/util/List;)V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/OooOO0O$OooO0o0;

    new-instance v5, Lcom/ninja/engine/o0o00oo0;

    invoke-direct {v5}, Lcom/ninja/engine/o0o00oo0;-><init>()V

    invoke-virtual {v2, v5}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooOO0(Lcom/ninja/engine/o0o00oo0;)V

    new-instance v6, Landroidx/fragment/app/OooO0OO$OooOO0O;

    invoke-direct {v6, v2, v5, p2}, Landroidx/fragment/app/OooO0OO$OooOO0O;-><init>(Landroidx/fragment/app/OooOO0O$OooO0o0;Lcom/ninja/engine/o0o00oo0;Z)V

    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance v5, Lcom/ninja/engine/o0o00oo0;

    invoke-direct {v5}, Lcom/ninja/engine/o0o00oo0;-><init>()V

    invoke-virtual {v2, v5}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooOO0(Lcom/ninja/engine/o0o00oo0;)V

    new-instance v6, Landroidx/fragment/app/OooO0OO$OooOOO0;

    const/4 v7, 0x0

    if-eqz p2, :cond_5

    if-ne v2, v1, :cond_6

    :goto_2
    const/4 v7, 0x1

    goto :goto_3

    :cond_5
    if-ne v2, v8, :cond_6

    goto :goto_2

    :cond_6
    :goto_3
    invoke-direct {v6, v2, v5, p2, v7}, Landroidx/fragment/app/OooO0OO$OooOOO0;-><init>(Landroidx/fragment/app/OooOO0O$OooO0o0;Lcom/ninja/engine/o0o00oo0;ZZ)V

    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance v5, Landroidx/fragment/app/OooO0OO$OooO0O0;

    invoke-direct {v5, p0, v11, v2}, Landroidx/fragment/app/OooO0OO$OooO0O0;-><init>(Landroidx/fragment/app/OooO0OO;Ljava/util/List;Landroidx/fragment/app/OooOO0O$OooO0o0;)V

    invoke-virtual {v2, v5}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO00o(Ljava/lang/Runnable;)V

    goto :goto_1

    :cond_7
    move-object v2, p0

    move-object v3, v4

    move-object v4, v11

    move v5, p2

    move-object v6, v1

    move-object v7, v8

    invoke-virtual/range {v2 .. v7}, Landroidx/fragment/app/OooO0OO;->OooOo(Ljava/util/List;Ljava/util/List;ZLandroidx/fragment/app/OooOO0O$OooO0o0;Landroidx/fragment/app/OooOO0O$OooO0o0;)Ljava/util/Map;

    move-result-object p1

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p1, p2}, Ljava/util/Map;->containsValue(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {p0, v0, v11, p2, p1}, Landroidx/fragment/app/OooO0OO;->OooOo0o(Ljava/util/List;Ljava/util/List;ZLjava/util/Map;)V

    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {p0, p2}, Landroidx/fragment/app/OooO0OO;->OooOOoo(Landroidx/fragment/app/OooOO0O$OooO0o0;)V

    goto :goto_4

    :cond_8
    invoke-interface {v11}, Ljava/util/List;->clear()V

    invoke-static {v9}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result p1

    if-eqz p1, :cond_9

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "Completed executing operations from "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_9
    return-void
.end method

.method public OooOOoo(Landroidx/fragment/app/OooOO0O$OooO0o0;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/OooOO0O$OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v0

    iget-object v0, v0, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    invoke-virtual {p1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooO0OO(Landroid/view/View;)V

    return-void
.end method

.method public final OooOo(Ljava/util/List;Ljava/util/List;ZLandroidx/fragment/app/OooOO0O$OooO0o0;Landroidx/fragment/app/OooOO0O$OooO0o0;)Ljava/util/Map;
    .locals 32
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroidx/fragment/app/OooOO0O$OooO0o0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p5    # Landroidx/fragment/app/OooOO0O$OooO0o0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/OooO0OO$OooOOO0;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/fragment/app/OooOO0O$OooO0o0;",
            ">;Z",
            "Landroidx/fragment/app/OooOO0O$OooO0o0;",
            "Landroidx/fragment/app/OooOO0O$OooO0o0;",
            ")",
            "Ljava/util/Map<",
            "Landroidx/fragment/app/OooOO0O$OooO0o0;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v6, p0

    move/from16 v7, p3

    move-object/from16 v8, p4

    move-object/from16 v9, p5

    new-instance v10, Ljava/util/HashMap;

    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v15, 0x0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/OooO0OO$OooOOO0;

    invoke-virtual {v1}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0Oo()Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0o0()Lcom/ninja/engine/oo0O0o0O;

    move-result-object v2

    if-nez v15, :cond_2

    move-object v15, v2

    goto :goto_0

    :cond_2
    if-eqz v2, :cond_0

    if-ne v15, v2, :cond_3

    goto :goto_0

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Mixing framework transitions and AndroidX transitions is not allowed. Fragment "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " returned Transition "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0oo()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " which uses a different Transition  type than other Fragments."

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    if-nez v15, :cond_6

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/OooO0OO$OooOOO0;

    invoke-virtual {v1}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;

    move-result-object v2

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v10, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o()V

    goto :goto_1

    :cond_5
    return-object v10

    :cond_6
    new-instance v14, Landroid/view/View;

    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/OooOO0O;->OooOOO0()Landroid/view/ViewGroup;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {v14, v0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    new-instance v13, Landroid/graphics/Rect;

    invoke-direct {v13}, Landroid/graphics/Rect;-><init>()V

    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    new-instance v4, Lcom/ninja/engine/o00ooo0o;

    invoke-direct {v4}, Lcom/ninja/engine/o00ooo0o;-><init>()V

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v20

    const/4 v0, 0x0

    const/4 v2, 0x0

    const/16 v21, 0x0

    :goto_2
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/16 v22, 0x2

    if-eqz v1, :cond_1b

    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/OooO0OO$OooOOO0;

    invoke-virtual {v1}, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO()Z

    move-result v16

    if-eqz v16, :cond_1a

    if-eqz v8, :cond_1a

    if-eqz v9, :cond_1a

    invoke-virtual {v1}, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0oO()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/ninja/engine/oo0O0o0O;->OooO0o(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/ninja/engine/oo0O0o0O;->OooOo0o(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual/range {p5 .. p5}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->OoooOOo()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual/range {p4 .. p4}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Landroidx/fragment/app/Fragment;->OoooOOo()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual/range {p4 .. p4}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Landroidx/fragment/app/Fragment;->OoooOo0()Ljava/util/ArrayList;

    move-result-object v11

    move-object/from16 v16, v1

    move-object/from16 v18, v2

    const/4 v1, 0x0

    :goto_3
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v1, v2, :cond_8

    invoke-virtual {v11, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v2

    move-object/from16 v19, v11

    const/4 v11, -0x1

    if-eq v2, v11, :cond_7

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    invoke-virtual {v0, v2, v11}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_7
    add-int/lit8 v1, v1, 0x1

    move-object/from16 v11, v19

    goto :goto_3

    :cond_8
    invoke-virtual/range {p5 .. p5}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->OoooOo0()Ljava/util/ArrayList;

    move-result-object v11

    invoke-virtual/range {p4 .. p4}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v1

    if-nez v7, :cond_9

    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->OooOoOO()Lcom/ninja/engine/jr;

    move-result-object v1

    invoke-virtual/range {p5 .. p5}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->OooOo0o()Lcom/ninja/engine/jr;

    move-result-object v2

    goto :goto_4

    :cond_9
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->OooOo0o()Lcom/ninja/engine/jr;

    move-result-object v1

    invoke-virtual/range {p5 .. p5}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->OooOoOO()Lcom/ninja/engine/jr;

    move-result-object v2

    :goto_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    move-object/from16 v24, v10

    const/4 v10, 0x0

    :goto_5
    if-ge v10, v3, :cond_a

    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v19

    move/from16 v25, v3

    move-object/from16 v3, v19

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v26, v14

    move-object/from16 v14, v19

    check-cast v14, Ljava/lang/String;

    invoke-virtual {v4, v3, v14}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v10, v10, 0x1

    move/from16 v3, v25

    move-object/from16 v14, v26

    goto :goto_5

    :cond_a
    move-object/from16 v26, v14

    invoke-static/range {v22 .. v22}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v3

    if-eqz v3, :cond_c

    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    const-string v14, "Name: "

    if-eqz v10, :cond_b

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    move-object/from16 v19, v3

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v3, v19

    goto :goto_6

    :cond_b
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    move-object/from16 v19, v3

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v3, v19

    goto :goto_7

    :cond_c
    new-instance v10, Lcom/ninja/engine/o00ooo0o;

    invoke-direct {v10}, Lcom/ninja/engine/o00ooo0o;-><init>()V

    invoke-virtual/range {p4 .. p4}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v3

    iget-object v3, v3, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    invoke-virtual {v6, v10, v3}, Landroidx/fragment/app/OooO0OO;->OooOo0(Ljava/util/Map;Landroid/view/View;)V

    invoke-virtual {v10, v0}, Lcom/ninja/engine/o00ooo0o;->OooOOo0(Ljava/util/Collection;)Z

    if-eqz v1, :cond_11

    invoke-static/range {v22 .. v22}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v3

    if-eqz v3, :cond_d

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "Executing exit callback for operation "

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_d
    invoke-virtual {v1, v0, v10}, Lcom/ninja/engine/jr;->OooO0Oo(Ljava/util/List;Ljava/util/Map;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v3, 0x1

    sub-int/2addr v1, v3

    :goto_8
    if-ltz v1, :cond_10

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v10, v3}, Lcom/ninja/engine/o00ooo0o;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Landroid/view/View;

    if-nez v14, :cond_e

    invoke-virtual {v4, v3}, Lcom/ninja/engine/o00ooo0o;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v19, v0

    goto :goto_9

    :cond_e
    move-object/from16 v19, v0

    invoke-static {v14}, Lcom/ninja/engine/jG;->oo0o0Oo(Landroid/view/View;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    invoke-virtual {v4, v3}, Lcom/ninja/engine/o00ooo0o;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v14}, Lcom/ninja/engine/jG;->oo0o0Oo(Landroid/view/View;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3, v0}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_f
    :goto_9
    add-int/lit8 v1, v1, -0x1

    move-object/from16 v0, v19

    goto :goto_8

    :cond_10
    move-object/from16 v19, v0

    goto :goto_a

    :cond_11
    move-object/from16 v19, v0

    invoke-virtual {v10}, Lcom/ninja/engine/o00ooo0o;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-virtual {v4, v0}, Lcom/ninja/engine/o00ooo0o;->OooOOo0(Ljava/util/Collection;)Z

    :goto_a
    new-instance v14, Lcom/ninja/engine/o00ooo0o;

    invoke-direct {v14}, Lcom/ninja/engine/o00ooo0o;-><init>()V

    invoke-virtual/range {p5 .. p5}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v0

    iget-object v0, v0, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    invoke-virtual {v6, v14, v0}, Landroidx/fragment/app/OooO0OO;->OooOo0(Ljava/util/Map;Landroid/view/View;)V

    invoke-virtual {v14, v11}, Lcom/ninja/engine/o00ooo0o;->OooOOo0(Ljava/util/Collection;)Z

    invoke-virtual {v4}, Lcom/ninja/engine/o00ooo0o;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-virtual {v14, v0}, Lcom/ninja/engine/o00ooo0o;->OooOOo0(Ljava/util/Collection;)Z

    if-eqz v2, :cond_15

    invoke-static/range {v22 .. v22}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v0

    if-eqz v0, :cond_12

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Executing enter callback for operation "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_12
    invoke-virtual {v2, v11, v14}, Lcom/ninja/engine/jr;->OooO0Oo(Ljava/util/List;Ljava/util/Map;)V

    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    :goto_b
    if-ltz v0, :cond_16

    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v14, v1}, Lcom/ninja/engine/o00ooo0o;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    if-nez v2, :cond_13

    invoke-static {v4, v1}, Lcom/ninja/engine/oo0O0o00;->OooO0O0(Lcom/ninja/engine/o00ooo0o;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_14

    invoke-virtual {v4, v1}, Lcom/ninja/engine/o00ooo0o;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_c

    :cond_13
    invoke-static {v2}, Lcom/ninja/engine/jG;->oo0o0Oo(Landroid/view/View;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_14

    invoke-static {v4, v1}, Lcom/ninja/engine/oo0O0o00;->OooO0O0(Lcom/ninja/engine/o00ooo0o;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_14

    invoke-static {v2}, Lcom/ninja/engine/jG;->oo0o0Oo(Landroid/view/View;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v1, v2}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_14
    :goto_c
    add-int/lit8 v0, v0, -0x1

    goto :goto_b

    :cond_15
    invoke-static {v4, v14}, Lcom/ninja/engine/oo0O0o00;->OooO0Oo(Lcom/ninja/engine/o00ooo0o;Lcom/ninja/engine/o00ooo0o;)V

    :cond_16
    invoke-virtual {v4}, Lcom/ninja/engine/o00ooo0o;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-virtual {v6, v10, v0}, Landroidx/fragment/app/OooO0OO;->OooOo0O(Lcom/ninja/engine/o00ooo0o;Ljava/util/Collection;)V

    invoke-virtual {v4}, Lcom/ninja/engine/o00ooo0o;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-virtual {v6, v14, v0}, Landroidx/fragment/app/OooO0OO;->OooOo0O(Lcom/ninja/engine/o00ooo0o;Ljava/util/Collection;)V

    invoke-virtual {v4}, Lcom/ninja/engine/gt;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_17

    invoke-virtual {v12}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    move-object/from16 v25, v4

    move-object v1, v5

    move-object v5, v6

    move-object v3, v8

    move-object v4, v12

    move-object v8, v13

    move-object v11, v15

    move-object/from16 v2, v18

    move-object/from16 v10, v24

    const/4 v0, 0x0

    const/4 v6, 0x0

    move-object v15, v9

    move-object/from16 v9, v26

    goto/16 :goto_f

    :cond_17
    invoke-virtual/range {p5 .. p5}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v0

    invoke-virtual/range {p4 .. p4}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v1

    const/4 v3, 0x1

    invoke-static {v0, v1, v7, v10, v3}, Lcom/ninja/engine/oo0O0o00;->OooO00o(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;ZLcom/ninja/engine/o00ooo0o;Z)V

    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/OooOO0O;->OooOOO0()Landroid/view/ViewGroup;

    move-result-object v2

    new-instance v1, Landroidx/fragment/app/OooO0OO$OooO0oO;

    move-object/from16 v22, v19

    move-object v0, v1

    move-object v9, v1

    move-object/from16 v7, v16

    move-object/from16 v1, p0

    move-object v8, v2

    move-object/from16 v27, v18

    move-object/from16 v2, p5

    const/4 v6, 0x0

    const/16 v23, 0x1

    move-object/from16 v3, p4

    move-object/from16 v25, v4

    move/from16 v4, p3

    move-object/from16 v28, v5

    move-object v5, v14

    invoke-direct/range {v0 .. v5}, Landroidx/fragment/app/OooO0OO$OooO0oO;-><init>(Landroidx/fragment/app/OooO0OO;Landroidx/fragment/app/OooOO0O$OooO0o0;Landroidx/fragment/app/OooOO0O$OooO0o0;ZLcom/ninja/engine/o00ooo0o;)V

    invoke-static {v8, v9}, Lcom/ninja/engine/gc;->OooO00o(Landroid/view/View;Ljava/lang/Runnable;)Lcom/ninja/engine/gc;

    invoke-virtual {v10}, Lcom/ninja/engine/o00ooo0o;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-virtual {v12, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual/range {v22 .. v22}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_18

    move-object/from16 v0, v22

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v10, v0}, Lcom/ninja/engine/o00ooo0o;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Landroid/view/View;

    invoke-virtual {v15, v7, v2}, Lcom/ninja/engine/oo0O0o0O;->OooOOo(Ljava/lang/Object;Landroid/view/View;)V

    goto :goto_d

    :cond_18
    move-object/from16 v2, v27

    :goto_d
    invoke-virtual {v14}, Lcom/ninja/engine/o00ooo0o;->values()Ljava/util/Collection;

    move-result-object v0

    move-object/from16 v1, v28

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_19

    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v14, v0}, Lcom/ninja/engine/o00ooo0o;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_19

    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/OooOO0O;->OooOOO0()Landroid/view/ViewGroup;

    move-result-object v3

    new-instance v4, Landroidx/fragment/app/OooO0OO$OooO0oo;

    move-object/from16 v5, p0

    invoke-direct {v4, v5, v15, v0, v13}, Landroidx/fragment/app/OooO0OO$OooO0oo;-><init>(Landroidx/fragment/app/OooO0OO;Lcom/ninja/engine/oo0O0o0O;Landroid/view/View;Landroid/graphics/Rect;)V

    invoke-static {v3, v4}, Lcom/ninja/engine/gc;->OooO00o(Landroid/view/View;Ljava/lang/Runnable;)Lcom/ninja/engine/gc;

    move-object/from16 v0, v26

    const/16 v21, 0x1

    goto :goto_e

    :cond_19
    move-object/from16 v5, p0

    move-object/from16 v0, v26

    :goto_e
    invoke-virtual {v15, v7, v0, v12}, Lcom/ninja/engine/oo0O0o0O;->OooOo0(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/4 v14, 0x0

    const/4 v3, 0x0

    move-object v4, v12

    move-object v12, v15

    move-object v8, v13

    move-object v13, v7

    move-object v9, v0

    move-object v11, v15

    move-object v15, v3

    move-object/from16 v18, v7

    move-object/from16 v19, v1

    invoke-virtual/range {v12 .. v19}, Lcom/ninja/engine/oo0O0o0O;->OooOOOo(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v3, p4

    move-object/from16 v10, v24

    invoke-interface {v10, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v15, p5

    invoke-interface {v10, v15, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v0, v7

    goto :goto_f

    :cond_1a
    move-object/from16 v27, v2

    move-object/from16 v25, v4

    move-object v1, v5

    move-object v5, v6

    move-object v3, v8

    move-object v4, v12

    move-object v8, v13

    move-object v11, v15

    const/4 v6, 0x0

    move-object v15, v9

    move-object v9, v14

    move-object/from16 v2, v27

    :goto_f
    move/from16 v7, p3

    move-object v12, v4

    move-object v6, v5

    move-object v13, v8

    move-object v14, v9

    move-object v9, v15

    move-object/from16 v4, v25

    move-object v5, v1

    move-object v8, v3

    move-object v15, v11

    goto/16 :goto_2

    :cond_1b
    move-object/from16 v27, v2

    move-object/from16 v25, v4

    move-object v1, v5

    move-object v5, v6

    move-object v3, v8

    move-object v4, v12

    move-object v8, v13

    move-object v11, v15

    const/4 v6, 0x0

    const/16 v23, 0x1

    move-object v15, v9

    move-object v9, v14

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    const/4 v13, 0x0

    const/4 v14, 0x0

    :goto_10
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_28

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object/from16 v20, v12

    check-cast v20, Landroidx/fragment/app/OooO0OO$OooOOO0;

    invoke-virtual/range {v20 .. v20}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0Oo()Z

    move-result v12

    if-eqz v12, :cond_1c

    invoke-virtual/range {v20 .. v20}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;

    move-result-object v12

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v10, v12, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual/range {v20 .. v20}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o()V

    const/4 v6, 0x0

    goto :goto_10

    :cond_1c
    invoke-virtual/range {v20 .. v20}, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0oo()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v11, v6}, Lcom/ninja/engine/oo0O0o0O;->OooO0o(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual/range {v20 .. v20}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;

    move-result-object v12

    if-eqz v0, :cond_1e

    if-eq v12, v3, :cond_1d

    if-ne v12, v15, :cond_1e

    :cond_1d
    const/16 v16, 0x1

    goto :goto_11

    :cond_1e
    const/16 v16, 0x0

    :goto_11
    if-nez v6, :cond_20

    if-nez v16, :cond_1f

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v10, v12, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual/range {v20 .. v20}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o()V

    :cond_1f
    move-object/from16 v12, p2

    move-object/from16 v31, v1

    move-object/from16 v30, v4

    move-object/from16 p3, v7

    move-object/from16 v28, v9

    move-object v6, v13

    move-object v1, v15

    move-object/from16 v7, v27

    const/4 v13, 0x0

    goto/16 :goto_15

    :cond_20
    move-object/from16 p3, v7

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    move-object/from16 v17, v13

    invoke-virtual {v12}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v13

    iget-object v13, v13, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    invoke-virtual {v5, v7, v13}, Landroidx/fragment/app/OooO0OO;->OooOo00(Ljava/util/ArrayList;Landroid/view/View;)V

    if-eqz v16, :cond_22

    if-ne v12, v3, :cond_21

    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    goto :goto_12

    :cond_21
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    :cond_22
    :goto_12
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_23

    invoke-virtual {v11, v6, v9}, Lcom/ninja/engine/oo0O0o0O;->OooO00o(Ljava/lang/Object;Landroid/view/View;)V

    move-object/from16 v31, v1

    move-object/from16 v30, v4

    move-object/from16 v28, v9

    move-object v13, v12

    move-object v4, v14

    move-object v1, v15

    move-object/from16 v9, v17

    move-object/from16 v12, p2

    goto :goto_13

    :cond_23
    invoke-virtual {v11, v6, v7}, Lcom/ninja/engine/oo0O0o0O;->OooO0O0(Ljava/lang/Object;Ljava/util/ArrayList;)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v16, 0x0

    const/16 v26, 0x0

    move-object v13, v12

    move-object v12, v11

    move-object/from16 v28, v9

    move-object/from16 v29, v13

    move-object/from16 v9, v17

    move-object v13, v6

    move-object/from16 v30, v4

    move-object v4, v14

    move-object v14, v6

    move-object/from16 v31, v1

    move-object v1, v15

    move-object v15, v7

    move-object/from16 v17, v26

    invoke-virtual/range {v12 .. v19}, Lcom/ninja/engine/oo0O0o0O;->OooOOOo(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V

    invoke-virtual/range {v29 .. v29}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    move-result-object v12

    sget-object v13, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOo0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    if-ne v12, v13, :cond_24

    move-object/from16 v12, p2

    move-object/from16 v13, v29

    invoke-interface {v12, v13}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v13}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v15

    iget-object v15, v15, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v13}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v15

    iget-object v15, v15, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    invoke-virtual {v11, v6, v15, v14}, Lcom/ninja/engine/oo0O0o0O;->OooOOOO(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V

    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/OooOO0O;->OooOOO0()Landroid/view/ViewGroup;

    move-result-object v14

    new-instance v15, Landroidx/fragment/app/OooO0OO$OooO;

    invoke-direct {v15, v5, v7}, Landroidx/fragment/app/OooO0OO$OooO;-><init>(Landroidx/fragment/app/OooO0OO;Ljava/util/ArrayList;)V

    invoke-static {v14, v15}, Lcom/ninja/engine/gc;->OooO00o(Landroid/view/View;Ljava/lang/Runnable;)Lcom/ninja/engine/gc;

    goto :goto_13

    :cond_24
    move-object/from16 v12, p2

    move-object/from16 v13, v29

    :goto_13
    invoke-virtual {v13}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    move-result-object v14

    sget-object v15, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    if-ne v14, v15, :cond_26

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    if-eqz v21, :cond_25

    invoke-virtual {v11, v6, v8}, Lcom/ninja/engine/oo0O0o0O;->OooOOo0(Ljava/lang/Object;Landroid/graphics/Rect;)V

    :cond_25
    move-object/from16 v7, v27

    goto :goto_14

    :cond_26
    move-object/from16 v7, v27

    invoke-virtual {v11, v6, v7}, Lcom/ninja/engine/oo0O0o0O;->OooOOo(Ljava/lang/Object;Landroid/view/View;)V

    :goto_14
    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v10, v13, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual/range {v20 .. v20}, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooOO0()Z

    move-result v13

    if-eqz v13, :cond_27

    const/4 v13, 0x0

    invoke-virtual {v11, v4, v6, v13}, Lcom/ninja/engine/oo0O0o0O;->OooOO0O(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v14, v4

    move-object v6, v9

    goto :goto_15

    :cond_27
    const/4 v13, 0x0

    invoke-virtual {v11, v9, v6, v13}, Lcom/ninja/engine/oo0O0o0O;->OooOO0O(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object v14, v4

    :goto_15
    move-object v15, v1

    move-object v13, v6

    move-object/from16 v27, v7

    move-object/from16 v9, v28

    move-object/from16 v4, v30

    move-object/from16 v1, v31

    const/4 v6, 0x0

    move-object/from16 v7, p3

    goto/16 :goto_10

    :cond_28
    move-object/from16 v31, v1

    move-object/from16 v30, v4

    move-object v9, v13

    move-object v4, v14

    move-object v1, v15

    invoke-virtual {v11, v4, v9, v0}, Lcom/ninja/engine/oo0O0o0O;->OooOO0(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_29

    return-object v10

    :cond_29
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_2a
    :goto_16
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_31

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/fragment/app/OooO0OO$OooOOO0;

    invoke-virtual {v7}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0Oo()Z

    move-result v8

    if-eqz v8, :cond_2b

    goto :goto_16

    :cond_2b
    invoke-virtual {v7}, Landroidx/fragment/app/OooO0OO$OooOOO0;->OooO0oo()Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v7}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;

    move-result-object v9

    if-eqz v0, :cond_2d

    if-eq v9, v3, :cond_2c

    if-ne v9, v1, :cond_2d

    :cond_2c
    const/4 v12, 0x1

    goto :goto_17

    :cond_2d
    const/4 v12, 0x0

    :goto_17
    if-nez v8, :cond_2e

    if-eqz v12, :cond_2a

    :cond_2e
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/OooOO0O;->OooOOO0()Landroid/view/ViewGroup;

    move-result-object v8

    invoke-static {v8}, Lcom/ninja/engine/jG;->o0000OO(Landroid/view/View;)Z

    move-result v8

    if-nez v8, :cond_30

    invoke-static/range {v22 .. v22}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v8

    if-eqz v8, :cond_2f

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "SpecialEffectsController: Container "

    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/OooOO0O;->OooOOO0()Landroid/view/ViewGroup;

    move-result-object v12

    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v12, " has not been laid out. Completing operation "

    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_2f
    invoke-virtual {v7}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o()V

    goto :goto_16

    :cond_30
    invoke-virtual {v7}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;

    move-result-object v8

    invoke-virtual {v8}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v8

    invoke-virtual {v7}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0OO()Lcom/ninja/engine/o0o00oo0;

    move-result-object v12

    new-instance v13, Landroidx/fragment/app/OooO0OO$OooOO0;

    invoke-direct {v13, v5, v7, v9}, Landroidx/fragment/app/OooO0OO$OooOO0;-><init>(Landroidx/fragment/app/OooO0OO;Landroidx/fragment/app/OooO0OO$OooOOO0;Landroidx/fragment/app/OooOO0O$OooO0o0;)V

    invoke-virtual {v11, v8, v4, v12, v13}, Lcom/ninja/engine/oo0O0o0O;->OooOOoo(Landroidx/fragment/app/Fragment;Ljava/lang/Object;Lcom/ninja/engine/o0o00oo0;Ljava/lang/Runnable;)V

    goto :goto_16

    :cond_31
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/OooOO0O;->OooOOO0()Landroid/view/ViewGroup;

    move-result-object v1

    invoke-static {v1}, Lcom/ninja/engine/jG;->o0000OO(Landroid/view/View;)Z

    move-result v1

    if-nez v1, :cond_32

    return-object v10

    :cond_32
    const/4 v1, 0x4

    invoke-static {v2, v1}, Lcom/ninja/engine/oo0O0o00;->OooO0o0(Ljava/util/ArrayList;I)V

    move-object/from16 v1, v31

    invoke-virtual {v11, v1}, Lcom/ninja/engine/oo0O0o0O;->OooOO0o(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    move-result-object v16

    invoke-static/range {v22 .. v22}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v3

    if-eqz v3, :cond_34

    invoke-virtual/range {v30 .. v30}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_18
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    const-string v7, " Name: "

    const-string v8, "View: "

    if-eqz v6, :cond_33

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/view/View;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v6}, Lcom/ninja/engine/jG;->oo0o0Oo(Landroid/view/View;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_18

    :cond_33
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_19
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_34

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/view/View;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v6}, Lcom/ninja/engine/jG;->oo0o0Oo(Landroid/view/View;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_19

    :cond_34
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/OooOO0O;->OooOOO0()Landroid/view/ViewGroup;

    move-result-object v3

    invoke-virtual {v11, v3, v4}, Lcom/ninja/engine/oo0O0o0O;->OooO0OO(Landroid/view/ViewGroup;Ljava/lang/Object;)V

    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/OooOO0O;->OooOOO0()Landroid/view/ViewGroup;

    move-result-object v13

    move-object v12, v11

    move-object/from16 v14, v30

    move-object v15, v1

    move-object/from16 v17, v25

    invoke-virtual/range {v12 .. v17}, Lcom/ninja/engine/oo0O0o0O;->OooOo00(Landroid/view/View;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/Map;)V

    const/4 v3, 0x0

    invoke-static {v2, v3}, Lcom/ninja/engine/oo0O0o00;->OooO0o0(Ljava/util/ArrayList;I)V

    move-object/from16 v2, v30

    invoke-virtual {v11, v0, v2, v1}, Lcom/ninja/engine/oo0O0o0O;->OooOo0O(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    return-object v10
.end method

.method public OooOo0(Ljava/util/Map;Landroid/view/View;)V
    .locals 4
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroid/view/View;",
            ">;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/ninja/engine/jG;->oo0o0Oo(Landroid/view/View;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    instance-of v0, p2, Landroid/view/ViewGroup;

    if-eqz v0, :cond_2

    check-cast p2, Landroid/view/ViewGroup;

    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_2

    invoke-virtual {p2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    move-result v3

    if-nez v3, :cond_1

    invoke-virtual {p0, p1, v2}, Landroidx/fragment/app/OooO0OO;->OooOo0(Ljava/util/Map;Landroid/view/View;)V

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public OooOo00(Ljava/util/ArrayList;Landroid/view/View;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Landroid/view/ViewGroup;

    if-eqz v0, :cond_2

    move-object v0, p2

    check-cast v0, Landroid/view/ViewGroup;

    invoke-static {v0}, Lcom/ninja/engine/pG;->OooO0OO(Landroid/view/ViewGroup;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p2

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p2, :cond_3

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    move-result v3

    if-nez v3, :cond_1

    invoke-virtual {p0, p1, v2}, Landroidx/fragment/app/OooO0OO;->OooOo00(Ljava/util/ArrayList;Landroid/view/View;)V

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    :goto_1
    return-void
.end method

.method public OooOo0O(Lcom/ninja/engine/o00ooo0o;Ljava/util/Collection;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o00ooo0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/Collection;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o00ooo0o<",
            "Ljava/lang/String;",
            "Landroid/view/View;",
            ">;",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/o00ooo0o;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/util/Map$Entry;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/view/View;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/ninja/engine/jG;->oo0o0Oo(Landroid/view/View;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {p2, v0}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return-void
.end method

.method public final OooOo0o(Ljava/util/List;Ljava/util/List;ZLjava/util/Map;)V
    .locals 19
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Ljava/util/Map;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/OooO0OO$OooOO0O;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/fragment/app/OooOO0O$OooO0o0;",
            ">;Z",
            "Ljava/util/Map<",
            "Landroidx/fragment/app/OooOO0O$OooO0o0;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/OooOO0O;->OooOOO0()Landroid/view/ViewGroup;

    move-result-object v7

    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v8

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v10

    const/4 v6, 0x0

    :goto_0
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const-string v12, " has started."

    const/4 v13, 0x2

    if-eqz v0, :cond_8

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v14, v0

    check-cast v14, Landroidx/fragment/app/OooO0OO$OooOO0O;

    invoke-virtual {v14}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0Oo()Z

    move-result v0

    if-eqz v0, :cond_0

    :goto_1
    invoke-virtual {v14}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o()V

    :goto_2
    move-object/from16 v4, p4

    goto :goto_0

    :cond_0
    invoke-virtual {v14, v8}, Landroidx/fragment/app/OooO0OO$OooOO0O;->OooO0o0(Landroid/content/Context;)Landroidx/fragment/app/OooO0Oo$OooO00o;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object v15, v0, Landroidx/fragment/app/OooO0Oo$OooO00o;->OooO0O0:Landroid/animation/Animator;

    if-nez v15, :cond_2

    invoke-virtual {v9, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    invoke-virtual {v14}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    move-object/from16 v4, p4

    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-static {v13}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Ignoring Animator set on "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " as this Fragment was involved in a Transition."

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_3
    invoke-virtual {v14}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o()V

    goto :goto_0

    :cond_4
    invoke-virtual {v5}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    move-result-object v1

    sget-object v2, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOo0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    const/16 v16, 0x1

    if-ne v1, v2, :cond_5

    const/4 v6, 0x1

    goto :goto_3

    :cond_5
    const/4 v6, 0x0

    :goto_3
    move-object/from16 v3, p2

    if-eqz v6, :cond_6

    invoke-interface {v3, v5}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    :cond_6
    iget-object v2, v0, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    invoke-virtual {v7, v2}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    new-instance v1, Landroidx/fragment/app/OooO0OO$OooO0OO;

    move-object v0, v1

    move-object v11, v1

    move-object/from16 v1, p0

    move-object/from16 v17, v2

    move-object v2, v7

    move-object/from16 v3, v17

    move v4, v6

    move-object v6, v5

    move-object/from16 v18, v6

    move-object v6, v14

    invoke-direct/range {v0 .. v6}, Landroidx/fragment/app/OooO0OO$OooO0OO;-><init>(Landroidx/fragment/app/OooO0OO;Landroid/view/ViewGroup;Landroid/view/View;ZLandroidx/fragment/app/OooOO0O$OooO0o0;Landroidx/fragment/app/OooO0OO$OooOO0O;)V

    invoke-virtual {v15, v11}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    move-object/from16 v0, v17

    invoke-virtual {v15, v0}, Landroid/animation/Animator;->setTarget(Ljava/lang/Object;)V

    invoke-virtual {v15}, Landroid/animation/Animator;->start()V

    invoke-static {v13}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Animator from operation "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v18

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_4

    :cond_7
    move-object/from16 v1, v18

    :goto_4
    invoke-virtual {v14}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0OO()Lcom/ninja/engine/o0o00oo0;

    move-result-object v0

    new-instance v2, Landroidx/fragment/app/OooO0OO$OooO0Oo;

    move-object/from16 v11, p0

    invoke-direct {v2, v11, v15, v1}, Landroidx/fragment/app/OooO0OO$OooO0Oo;-><init>(Landroidx/fragment/app/OooO0OO;Landroid/animation/Animator;Landroidx/fragment/app/OooOO0O$OooO0o0;)V

    invoke-virtual {v0, v2}, Lcom/ninja/engine/o0o00oo0;->OooO0Oo(Lcom/ninja/engine/o0o00oo0$OooO00o;)V

    const/4 v6, 0x1

    goto/16 :goto_0

    :cond_8
    move-object/from16 v11, p0

    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_5
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    check-cast v10, Landroidx/fragment/app/OooO0OO$OooOO0O;

    invoke-virtual {v10}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;

    move-result-object v14

    invoke-virtual {v14}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v0

    const-string v1, "Ignoring Animation set on "

    if-eqz p3, :cond_a

    invoke-static {v13}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v2

    if-eqz v2, :cond_9

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " as Animations cannot run alongside Transitions."

    :goto_6
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_9
    invoke-virtual {v10}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o()V

    goto :goto_5

    :cond_a
    if-eqz v6, :cond_b

    invoke-static {v13}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v2

    if-eqz v2, :cond_9

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " as Animations cannot run alongside Animators."

    goto :goto_6

    :cond_b
    iget-object v15, v0, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    invoke-virtual {v10, v8}, Landroidx/fragment/app/OooO0OO$OooOO0O;->OooO0o0(Landroid/content/Context;)Landroidx/fragment/app/OooO0Oo$OooO00o;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/OooO0Oo$OooO00o;

    iget-object v0, v0, Landroidx/fragment/app/OooO0Oo$OooO00o;->OooO00o:Landroid/view/animation/Animation;

    invoke-static {v0}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/animation/Animation;

    invoke-virtual {v14}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    move-result-object v1

    sget-object v2, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    if-eq v1, v2, :cond_c

    invoke-virtual {v15, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    invoke-virtual {v10}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o()V

    move/from16 v16, v6

    const/4 v6, 0x2

    goto :goto_7

    :cond_c
    invoke-virtual {v7, v15}, Landroid/view/ViewGroup;->startViewTransition(Landroid/view/View;)V

    new-instance v5, Landroidx/fragment/app/OooO0Oo$OooO0O0;

    invoke-direct {v5, v0, v7, v15}, Landroidx/fragment/app/OooO0Oo$OooO0O0;-><init>(Landroid/view/animation/Animation;Landroid/view/ViewGroup;Landroid/view/View;)V

    new-instance v4, Landroidx/fragment/app/OooO0OO$OooO0o0;

    move-object v0, v4

    move-object/from16 v1, p0

    move-object v2, v14

    move-object v3, v7

    move-object v13, v4

    move-object v4, v15

    move/from16 v16, v6

    move-object v6, v5

    move-object v5, v10

    invoke-direct/range {v0 .. v5}, Landroidx/fragment/app/OooO0OO$OooO0o0;-><init>(Landroidx/fragment/app/OooO0OO;Landroidx/fragment/app/OooOO0O$OooO0o0;Landroid/view/ViewGroup;Landroid/view/View;Landroidx/fragment/app/OooO0OO$OooOO0O;)V

    invoke-virtual {v6, v13}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    invoke-virtual {v15, v6}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    const/4 v6, 0x2

    invoke-static {v6}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v0

    if-eqz v0, :cond_d

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Animation from operation "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_d
    :goto_7
    invoke-virtual {v10}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0OO()Lcom/ninja/engine/o0o00oo0;

    move-result-object v13

    new-instance v5, Landroidx/fragment/app/OooO0OO$OooO0o;

    move-object v0, v5

    move-object/from16 v1, p0

    move-object v2, v15

    move-object v3, v7

    move-object v4, v10

    move-object v10, v5

    move-object v5, v14

    invoke-direct/range {v0 .. v5}, Landroidx/fragment/app/OooO0OO$OooO0o;-><init>(Landroidx/fragment/app/OooO0OO;Landroid/view/View;Landroid/view/ViewGroup;Landroidx/fragment/app/OooO0OO$OooOO0O;Landroidx/fragment/app/OooOO0O$OooO0o0;)V

    invoke-virtual {v13, v10}, Lcom/ninja/engine/o0o00oo0;->OooO0Oo(Lcom/ninja/engine/o0o00oo0$OooO00o;)V

    move/from16 v6, v16

    const/4 v13, 0x2

    goto/16 :goto_5

    :cond_e
    return-void
.end method

.method public final OooOoO0(Ljava/util/List;)V
    .locals 4
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/OooOO0O$OooO0o0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {v0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v0

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {v1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v2

    iget-object v2, v2, Landroidx/fragment/app/Fragment;->OooooO0:Landroidx/fragment/app/Fragment$OooOO0;

    iget-object v3, v0, Landroidx/fragment/app/Fragment;->OooooO0:Landroidx/fragment/app/Fragment$OooOO0;

    iget v3, v3, Landroidx/fragment/app/Fragment$OooOO0;->OooO0OO:I

    iput v3, v2, Landroidx/fragment/app/Fragment$OooOO0;->OooO0OO:I

    invoke-virtual {v1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v2

    iget-object v2, v2, Landroidx/fragment/app/Fragment;->OooooO0:Landroidx/fragment/app/Fragment$OooOO0;

    iget-object v3, v0, Landroidx/fragment/app/Fragment;->OooooO0:Landroidx/fragment/app/Fragment$OooOO0;

    iget v3, v3, Landroidx/fragment/app/Fragment$OooOO0;->OooO0Oo:I

    iput v3, v2, Landroidx/fragment/app/Fragment$OooOO0;->OooO0Oo:I

    invoke-virtual {v1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v2

    iget-object v2, v2, Landroidx/fragment/app/Fragment;->OooooO0:Landroidx/fragment/app/Fragment$OooOO0;

    iget-object v3, v0, Landroidx/fragment/app/Fragment;->OooooO0:Landroidx/fragment/app/Fragment$OooOO0;

    iget v3, v3, Landroidx/fragment/app/Fragment$OooOO0;->OooO0o0:I

    iput v3, v2, Landroidx/fragment/app/Fragment$OooOO0;->OooO0o0:I

    invoke-virtual {v1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v1

    iget-object v1, v1, Landroidx/fragment/app/Fragment;->OooooO0:Landroidx/fragment/app/Fragment$OooOO0;

    iget-object v2, v0, Landroidx/fragment/app/Fragment;->OooooO0:Landroidx/fragment/app/Fragment$OooOO0;

    iget v2, v2, Landroidx/fragment/app/Fragment$OooOO0;->OooO0o:I

    iput v2, v1, Landroidx/fragment/app/Fragment$OooOO0;->OooO0o:I

    goto :goto_0

    :cond_0
    return-void
.end method
