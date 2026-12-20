.class public Lcom/google/android/material/datepicker/OooO0oo;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# static fields
.field public static final OooOoO:I

.field public static final OooOoO0:I

.field public static final OooOoOO:I = -0x1


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/T6;

.field public final OooOo:Lcom/ninja/engine/oO0oo0o0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOo0:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/oO0oo0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO0oo0<",
            "*>;"
        }
    .end annotation
.end field

.field public OooOo0O:Lcom/ninja/engine/o0o000;

.field public final OooOo0o:Lcom/google/android/material/datepicker/OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lcom/ninja/engine/WE;->OooOo()Ljava/util/Calendar;

    move-result-object v0

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Ljava/util/Calendar;->getMaximum(I)I

    move-result v0

    sput v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOoO0:I

    invoke-static {}, Lcom/ninja/engine/WE;->OooOo()Ljava/util/Calendar;

    move-result-object v0

    const/4 v1, 0x5

    invoke-virtual {v0, v1}, Ljava/util/Calendar;->getMaximum(I)I

    move-result v0

    invoke-static {}, Lcom/ninja/engine/WE;->OooOo()Ljava/util/Calendar;

    move-result-object v1

    const/4 v2, 0x7

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->getMaximum(I)I

    move-result v1

    add-int/2addr v0, v1

    add-int/lit8 v0, v0, -0x1

    sput v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOoO:I

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/T6;Lcom/ninja/engine/oO0oo0;Lcom/google/android/material/datepicker/OooO00o;Lcom/ninja/engine/oO0oo0o0;)V
    .locals 0
    .param p4    # Lcom/ninja/engine/oO0oo0o0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/T6;",
            "Lcom/ninja/engine/oO0oo0<",
            "*>;",
            "Lcom/google/android/material/datepicker/OooO00o;",
            "Lcom/ninja/engine/oO0oo0o0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOOoo:Lcom/ninja/engine/T6;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo00:Lcom/ninja/engine/oO0oo0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo0o:Lcom/google/android/material/datepicker/OooO00o;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo:Lcom/ninja/engine/oO0oo0o0;

    .line 11
    .line 12
    invoke-interface {p2}, Lcom/ninja/engine/oO0oo0;->OooOo00()Ljava/util/Collection;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo0:Ljava/util/Collection;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public OooO(I)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    add-int/2addr p1, v0

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOOoo:Lcom/ninja/engine/T6;

    iget v1, v1, Lcom/ninja/engine/T6;->OooOo0O:I

    rem-int/2addr p1, v1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooO00o(I)I
    .locals 1

    .line 1
    add-int/lit8 p1, p1, -0x1

    invoke-virtual {p0}, Lcom/google/android/material/datepicker/OooO0oo;->OooO0O0()I

    move-result v0

    add-int/2addr v0, p1

    return v0
.end method

.method public OooO0O0()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOOoo:Lcom/ninja/engine/T6;

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo0o:Lcom/google/android/material/datepicker/OooO00o;

    invoke-virtual {v1}, Lcom/google/android/material/datepicker/OooO00o;->OooOo()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/ninja/engine/T6;->OooOOo(I)I

    move-result v0

    return v0
.end method

.method public final OooO0OO(Landroid/content/Context;J)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p0, p2, p3}, Lcom/google/android/material/datepicker/OooO0oo;->OooOO0o(J)Z

    move-result v3

    invoke-virtual {p0, p2, p3}, Lcom/google/android/material/datepicker/OooO0oo;->OooOO0O(J)Z

    move-result v4

    invoke-virtual {p0, p2, p3}, Lcom/google/android/material/datepicker/OooO0oo;->OooO0oO(J)Z

    move-result v5

    move-object v0, p1

    move-wide v1, p2

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oO0oo0O;->OooO0o0(Landroid/content/Context;JZZZ)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public OooO0Oo(I)Ljava/lang/Long;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/datepicker/OooO0oo;->OooO0O0()I

    move-result v0

    if-lt p1, v0, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/datepicker/OooO0oo;->OooOOO0()I

    move-result v0

    if-le p1, v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOOoo:Lcom/ninja/engine/T6;

    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/OooO0oo;->OooOOO(I)I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/ninja/engine/T6;->OooOo(I)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final OooO0o(Landroid/content/Context;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo0O:Lcom/ninja/engine/o0o000;

    if-nez v0, :cond_0

    new-instance v0, Lcom/ninja/engine/o0o000;

    invoke-direct {v0, p1}, Lcom/ninja/engine/o0o000;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo0O:Lcom/ninja/engine/o0o000;

    :cond_0
    return-void
.end method

.method public OooO0o0(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/widget/TextView;
    .locals 5
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x1

    invoke-virtual {p3}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/google/android/material/datepicker/OooO0oo;->OooO0o(Landroid/content/Context;)V

    move-object v1, p2

    check-cast v1, Landroid/widget/TextView;

    const/4 v2, 0x0

    if-nez p2, :cond_0

    invoke-virtual {p3}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    sget v1, Lcom/ninja/engine/ak$OooOO0O;->o0ooOO0:I

    invoke-virtual {p2, v1, p3, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    move-object v1, p2

    check-cast v1, Landroid/widget/TextView;

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/datepicker/OooO0oo;->OooO0O0()I

    move-result p2

    sub-int p2, p1, p2

    if-ltz p2, :cond_2

    iget-object p3, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOOoo:Lcom/ninja/engine/T6;

    iget v3, p3, Lcom/ninja/engine/T6;->OooOo0o:I

    if-lt p2, v3, :cond_1

    goto :goto_0

    :cond_1
    add-int/2addr p2, v0

    invoke-virtual {v1, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p3

    iget-object p3, p3, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-array v4, v0, [Ljava/lang/Object;

    aput-object v3, v4, v2

    const-string v3, "%d"

    invoke-static {p3, v3, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setEnabled(Z)V

    goto :goto_1

    :cond_2
    :goto_0
    const/16 p2, 0x8

    invoke-virtual {v1, p2}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setEnabled(Z)V

    const/4 p2, -0x1

    :goto_1
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/OooO0oo;->OooO0Oo(I)Ljava/lang/Long;

    move-result-object p1

    if-nez p1, :cond_3

    return-object v1

    :cond_3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {p0, v1, v2, v3, p2}, Lcom/google/android/material/datepicker/OooO0oo;->OooOOOO(Landroid/widget/TextView;JI)V

    return-object v1
.end method

.method public OooO0oO(J)Z
    .locals 4
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo00:Lcom/ninja/engine/oO0oo0;

    invoke-interface {v0}, Lcom/ninja/engine/oO0oo0;->OooO0o0()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/ld;

    iget-object v1, v1, Lcom/ninja/engine/ld;->OooO0O0:Ljava/lang/Object;

    if-eqz v1, :cond_0

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    cmp-long v3, v1, p1

    if-nez v3, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public OooO0oo(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOOoo:Lcom/ninja/engine/T6;

    iget v0, v0, Lcom/ninja/engine/T6;->OooOo0O:I

    rem-int/2addr p1, v0

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final OooOO0(J)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo00:Lcom/ninja/engine/oO0oo0;

    invoke-interface {v0}, Lcom/ninja/engine/oO0oo0;->OooOo00()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    invoke-static {p1, p2}, Lcom/ninja/engine/WE;->OooO00o(J)J

    move-result-wide v3

    invoke-static {v1, v2}, Lcom/ninja/engine/WE;->OooO00o(J)J

    move-result-wide v1

    cmp-long v5, v3, v1

    if-nez v5, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public OooOO0O(J)Z
    .locals 4
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo00:Lcom/ninja/engine/oO0oo0;

    invoke-interface {v0}, Lcom/ninja/engine/oO0oo0;->OooO0o0()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/ld;

    iget-object v1, v1, Lcom/ninja/engine/ld;->OooO00o:Ljava/lang/Object;

    if-eqz v1, :cond_0

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    cmp-long v3, v1, p1

    if-nez v3, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final OooOO0o(J)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/ninja/engine/WE;->OooOo0O()Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v0

    cmp-long v2, v0, p1

    if-nez v2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public OooOOO(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/datepicker/OooO0oo;->OooO0O0()I

    move-result v0

    sub-int/2addr p1, v0

    add-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public OooOOO0()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/datepicker/OooO0oo;->OooO0O0()I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOOoo:Lcom/ninja/engine/T6;

    iget v1, v1, Lcom/ninja/engine/T6;->OooOo0o:I

    add-int/2addr v0, v1

    add-int/lit8 v0, v0, -0x1

    return v0
.end method

.method public final OooOOOO(Landroid/widget/TextView;JI)V
    .locals 18
    .param p1    # Landroid/widget/TextView;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-wide/from16 v2, p2

    if-nez v1, :cond_0

    return-void

    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v9

    invoke-virtual {v0, v9, v2, v3}, Lcom/google/android/material/datepicker/OooO0oo;->OooO0OO(Landroid/content/Context;J)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v1, v10}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    iget-object v4, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo0o:Lcom/google/android/material/datepicker/OooO00o;

    invoke-virtual {v4}, Lcom/google/android/material/datepicker/OooO00o;->OooOO0o()Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    move-result-object v4

    invoke-interface {v4, v2, v3}, Lcom/google/android/material/datepicker/OooO00o$OooO0OO;->OooOOo0(J)Z

    move-result v11

    if-eqz v11, :cond_3

    const/4 v4, 0x1

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setEnabled(Z)V

    invoke-virtual {v0, v2, v3}, Lcom/google/android/material/datepicker/OooO0oo;->OooOO0(J)Z

    move-result v4

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setSelected(Z)V

    if-eqz v4, :cond_1

    iget-object v2, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo0O:Lcom/ninja/engine/o0o000;

    iget-object v2, v2, Lcom/ninja/engine/o0o000;->OooO0O0:Lcom/ninja/engine/o0o0000o;

    :goto_0
    move-object v12, v2

    move v13, v4

    goto :goto_1

    :cond_1
    invoke-virtual {v0, v2, v3}, Lcom/google/android/material/datepicker/OooO0oo;->OooOO0o(J)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo0O:Lcom/ninja/engine/o0o000;

    iget-object v2, v2, Lcom/ninja/engine/o0o000;->OooO0OO:Lcom/ninja/engine/o0o0000o;

    goto :goto_0

    :cond_2
    iget-object v2, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo0O:Lcom/ninja/engine/o0o000;

    iget-object v2, v2, Lcom/ninja/engine/o0o000;->OooO00o:Lcom/ninja/engine/o0o0000o;

    goto :goto_0

    :cond_3
    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setEnabled(Z)V

    iget-object v3, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo0O:Lcom/ninja/engine/o0o000;

    iget-object v3, v3, Lcom/ninja/engine/o0o000;->OooO0oO:Lcom/ninja/engine/o0o0000o;

    move-object v12, v3

    const/4 v13, 0x0

    :goto_1
    iget-object v2, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo:Lcom/ninja/engine/oO0oo0o0;

    if-eqz v2, :cond_4

    const/4 v3, -0x1

    move/from16 v14, p4

    if-eq v14, v3, :cond_4

    iget-object v3, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOOoo:Lcom/ninja/engine/T6;

    iget v15, v3, Lcom/ninja/engine/T6;->OooOo0:I

    iget v8, v3, Lcom/ninja/engine/T6;->OooOo00:I

    move-object v3, v9

    move v4, v15

    move v5, v8

    move/from16 v6, p4

    move v7, v11

    move/from16 v16, v8

    move v8, v13

    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/oO0oo0o0;->OooO00o(Landroid/content/Context;IIIZZ)Landroid/content/res/ColorStateList;

    move-result-object v8

    iget-object v2, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo:Lcom/ninja/engine/oO0oo0o0;

    move/from16 v5, v16

    move-object v14, v8

    move v8, v13

    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/oO0oo0o0;->OooOO0o(Landroid/content/Context;IIIZZ)Landroid/content/res/ColorStateList;

    move-result-object v2

    invoke-virtual {v12, v1, v14, v2}, Lcom/ninja/engine/o0o0000o;->OooO0oO(Landroid/widget/TextView;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;)V

    iget-object v2, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo:Lcom/ninja/engine/oO0oo0o0;

    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/oO0oo0o0;->OooO0oO(Landroid/content/Context;IIIZZ)Landroid/graphics/drawable/Drawable;

    move-result-object v12

    iget-object v2, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo:Lcom/ninja/engine/oO0oo0o0;

    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/oO0oo0o0;->OooO(Landroid/content/Context;IIIZZ)Landroid/graphics/drawable/Drawable;

    move-result-object v14

    iget-object v2, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo:Lcom/ninja/engine/oO0oo0o0;

    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/oO0oo0o0;->OooO0oo(Landroid/content/Context;IIIZZ)Landroid/graphics/drawable/Drawable;

    move-result-object v8

    iget-object v2, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo:Lcom/ninja/engine/oO0oo0o0;

    move-object/from16 v17, v10

    move-object v10, v8

    move v8, v13

    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/oO0oo0o0;->OooO0O0(Landroid/content/Context;IIIZZ)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v1, v12, v14, v10, v2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    iget-object v2, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo:Lcom/ninja/engine/oO0oo0o0;

    move-object/from16 v9, v17

    invoke-virtual/range {v2 .. v9}, Lcom/ninja/engine/oO0oo0o0;->OooOO0O(Landroid/content/Context;IIIZZLjava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_4
    invoke-virtual {v12, v1}, Lcom/ninja/engine/o0o0000o;->OooO0o(Landroid/widget/TextView;)V

    :goto_2
    return-void
.end method

.method public final OooOOOo(Lcom/google/android/material/datepicker/MaterialCalendarGridView;J)V
    .locals 3

    .line 1
    invoke-static {p2, p3}, Lcom/ninja/engine/T6;->OooOO0o(J)Lcom/ninja/engine/T6;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOOoo:Lcom/ninja/engine/T6;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/T6;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOOoo:Lcom/ninja/engine/T6;

    invoke-virtual {v0, p2, p3}, Lcom/ninja/engine/T6;->OooOoO0(J)I

    move-result v0

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->OooO0O0()Lcom/google/android/material/datepicker/OooO0oo;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/google/android/material/datepicker/OooO0oo;->OooO00o(I)I

    move-result v1

    invoke-virtual {p1}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    move-result v2

    sub-int/2addr v1, v2

    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/google/android/material/datepicker/OooO0oo;->OooOOOO(Landroid/widget/TextView;JI)V

    :cond_0
    return-void
.end method

.method public OooOOo(I)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/datepicker/OooO0oo;->OooO0O0()I

    move-result v0

    if-lt p1, v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/datepicker/OooO0oo;->OooOOO0()I

    move-result v0

    if-gt p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public OooOOo0(Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo0:Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    invoke-virtual {p0, p1, v1, v2}, Lcom/google/android/material/datepicker/OooO0oo;->OooOOOo(Lcom/google/android/material/datepicker/MaterialCalendarGridView;J)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo00:Lcom/ninja/engine/oO0oo0;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Lcom/ninja/engine/oO0oo0;->OooOo00()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    invoke-virtual {p0, p1, v1, v2}, Lcom/google/android/material/datepicker/OooO0oo;->OooOOOo(Lcom/google/android/material/datepicker/MaterialCalendarGridView;J)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo00:Lcom/ninja/engine/oO0oo0;

    invoke-interface {p1}, Lcom/ninja/engine/oO0oo0;->OooOo00()Ljava/util/Collection;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOo0:Ljava/util/Collection;

    :cond_2
    return-void
.end method

.method public getCount()I
    .locals 1

    sget v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOoO:I

    return v0
.end method

.method public bridge synthetic getItem(I)Ljava/lang/Object;
    .locals 0
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/OooO0oo;->OooO0Oo(I)Ljava/lang/Long;

    move-result-object p1

    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oo;->OooOOoo:Lcom/ninja/engine/T6;

    iget v0, v0, Lcom/ninja/engine/T6;->OooOo0O:I

    div-int/2addr p1, v0

    int-to-long v0, p1

    return-wide v0
.end method

.method public bridge synthetic getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 0
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/datepicker/OooO0oo;->OooO0o0(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/widget/TextView;

    move-result-object p1

    return-object p1
.end method

.method public hasStableIds()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
