.class public Lcom/google/android/material/datepicker/OooO0o$OooO0oO;
.super Landroidx/recyclerview/widget/RecyclerView$OooOOOO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/OooO0o;->o00O0OO0()Landroidx/recyclerview/widget/RecyclerView$OooOOOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final OooO00o:Ljava/util/Calendar;

.field public final OooO0O0:Ljava/util/Calendar;

.field public final synthetic OooO0OO:Lcom/google/android/material/datepicker/OooO0o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/OooO0o;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0oO;->OooO0OO:Lcom/google/android/material/datepicker/OooO0o;

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOO;-><init>()V

    invoke-static {}, Lcom/ninja/engine/WE;->OooOo()Ljava/util/Calendar;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0oO;->OooO00o:Ljava/util/Calendar;

    invoke-static {}, Lcom/ninja/engine/WE;->OooOo()Ljava/util/Calendar;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0oO;->OooO0O0:Ljava/util/Calendar;

    return-void
.end method


# virtual methods
.method public OooO(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 19
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    move-object/from16 v0, p0

    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object v1

    instance-of v1, v1, Lcom/google/android/material/datepicker/OooOO0;

    if-eqz v1, :cond_6

    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    move-result-object v1

    instance-of v1, v1, Landroidx/recyclerview/widget/GridLayoutManager;

    if-nez v1, :cond_0

    goto/16 :goto_5

    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/datepicker/OooOO0;

    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/GridLayoutManager;

    iget-object v3, v0, Lcom/google/android/material/datepicker/OooO0o$OooO0oO;->OooO0OO:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {v3}, Lcom/google/android/material/datepicker/OooO0o;->oo00o(Lcom/google/android/material/datepicker/OooO0o;)Lcom/ninja/engine/oO0oo0;

    move-result-object v3

    invoke-interface {v3}, Lcom/ninja/engine/oO0oo0;->OooO0o0()Ljava/util/Collection;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ninja/engine/ld;

    iget-object v5, v4, Lcom/ninja/engine/ld;->OooO00o:Ljava/lang/Object;

    if-eqz v5, :cond_1

    iget-object v6, v4, Lcom/ninja/engine/ld;->OooO0O0:Ljava/lang/Object;

    if-nez v6, :cond_2

    goto :goto_0

    :cond_2
    iget-object v6, v0, Lcom/google/android/material/datepicker/OooO0o$OooO0oO;->OooO00o:Ljava/util/Calendar;

    check-cast v5, Ljava/lang/Long;

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    invoke-virtual {v6, v7, v8}, Ljava/util/Calendar;->setTimeInMillis(J)V

    iget-object v5, v0, Lcom/google/android/material/datepicker/OooO0o$OooO0oO;->OooO0O0:Ljava/util/Calendar;

    iget-object v4, v4, Lcom/ninja/engine/ld;->OooO0O0:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Long;

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    invoke-virtual {v5, v6, v7}, Ljava/util/Calendar;->setTimeInMillis(J)V

    iget-object v4, v0, Lcom/google/android/material/datepicker/OooO0o$OooO0oO;->OooO00o:Ljava/util/Calendar;

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Ljava/util/Calendar;->get(I)I

    move-result v4

    invoke-virtual {v1, v4}, Lcom/google/android/material/datepicker/OooOO0;->Oooo0o0(I)I

    move-result v4

    iget-object v6, v0, Lcom/google/android/material/datepicker/OooO0o$OooO0oO;->OooO0O0:Ljava/util/Calendar;

    invoke-virtual {v6, v5}, Ljava/util/Calendar;->get(I)I

    move-result v5

    invoke-virtual {v1, v5}, Lcom/google/android/material/datepicker/OooOO0;->Oooo0o0(I)I

    move-result v5

    invoke-virtual {v2, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo0oo(I)Landroid/view/View;

    move-result-object v6

    invoke-virtual {v2, v5}, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo0oo(I)Landroid/view/View;

    move-result-object v7

    invoke-virtual {v2}, Landroidx/recyclerview/widget/GridLayoutManager;->o00OOOo()I

    move-result v8

    div-int/2addr v4, v8

    invoke-virtual {v2}, Landroidx/recyclerview/widget/GridLayoutManager;->o00OOOo()I

    move-result v8

    div-int/2addr v5, v8

    move v8, v4

    :goto_1
    if-gt v8, v5, :cond_1

    invoke-virtual {v2}, Landroidx/recyclerview/widget/GridLayoutManager;->o00OOOo()I

    move-result v9

    mul-int v9, v9, v8

    invoke-virtual {v2, v9}, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo0oo(I)Landroid/view/View;

    move-result-object v9

    if-nez v9, :cond_3

    goto :goto_4

    :cond_3
    invoke-virtual {v9}, Landroid/view/View;->getTop()I

    move-result v10

    iget-object v11, v0, Lcom/google/android/material/datepicker/OooO0o$OooO0oO;->OooO0OO:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {v11}, Lcom/google/android/material/datepicker/OooO0o;->o00O0O00(Lcom/google/android/material/datepicker/OooO0o;)Lcom/ninja/engine/o0o000;

    move-result-object v11

    iget-object v11, v11, Lcom/ninja/engine/o0o000;->OooO0Oo:Lcom/ninja/engine/o0o0000o;

    invoke-virtual {v11}, Lcom/ninja/engine/o0o0000o;->OooO0o0()I

    move-result v11

    add-int/2addr v10, v11

    invoke-virtual {v9}, Landroid/view/View;->getBottom()I

    move-result v9

    iget-object v11, v0, Lcom/google/android/material/datepicker/OooO0o$OooO0oO;->OooO0OO:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {v11}, Lcom/google/android/material/datepicker/OooO0o;->o00O0O00(Lcom/google/android/material/datepicker/OooO0o;)Lcom/ninja/engine/o0o000;

    move-result-object v11

    iget-object v11, v11, Lcom/ninja/engine/o0o000;->OooO0Oo:Lcom/ninja/engine/o0o0000o;

    invoke-virtual {v11}, Lcom/ninja/engine/o0o0000o;->OooO0O0()I

    move-result v11

    sub-int/2addr v9, v11

    if-ne v8, v4, :cond_4

    if-eqz v6, :cond_4

    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    move-result v11

    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    move-result v12

    div-int/lit8 v12, v12, 0x2

    add-int/2addr v11, v12

    goto :goto_2

    :cond_4
    const/4 v11, 0x0

    :goto_2
    if-ne v8, v5, :cond_5

    if-eqz v7, :cond_5

    invoke-virtual {v7}, Landroid/view/View;->getLeft()I

    move-result v12

    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    move-result v13

    div-int/lit8 v13, v13, 0x2

    add-int/2addr v12, v13

    goto :goto_3

    :cond_5
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getWidth()I

    move-result v12

    :goto_3
    int-to-float v14, v11

    int-to-float v15, v10

    int-to-float v10, v12

    int-to-float v9, v9

    iget-object v11, v0, Lcom/google/android/material/datepicker/OooO0o$OooO0oO;->OooO0OO:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {v11}, Lcom/google/android/material/datepicker/OooO0o;->o00O0O00(Lcom/google/android/material/datepicker/OooO0o;)Lcom/ninja/engine/o0o000;

    move-result-object v11

    iget-object v11, v11, Lcom/ninja/engine/o0o000;->OooO0oo:Landroid/graphics/Paint;

    move-object/from16 v13, p1

    move/from16 v16, v10

    move/from16 v17, v9

    move-object/from16 v18, v11

    invoke-virtual/range {v13 .. v18}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    :goto_4
    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_6
    :goto_5
    return-void
.end method
