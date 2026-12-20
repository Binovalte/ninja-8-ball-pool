.class public Lcom/ninja/engine/o9;
.super Lcom/ninja/engine/Ro;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/p1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o9$OooO0o0;,
        Lcom/ninja/engine/o9$OooO0Oo;
    }
.end annotation


# static fields
.field public static final Oooo:[I

.field public static final OoooO0:I

.field public static final OoooO00:[I

.field public static final OoooO0O:I = 0x1


# instance fields
.field public final OooOoO:Lcom/ninja/engine/d9;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOoOO:Lcom/ninja/engine/e9;

.field public final OooOoo:I

.field public OooOoo0:Lcom/ninja/engine/o9$OooO0Oo;

.field public final OooOooO:[I

.field public OooOooo:Landroid/view/MenuInflater;

.field public Oooo0:I
    .annotation build Lcom/ninja/engine/yi;
    .end annotation
.end field

.field public Oooo000:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

.field public Oooo00O:Z

.field public Oooo00o:Z

.field public final Oooo0O0:Z

.field public final Oooo0OO:I
    .annotation build Lcom/ninja/engine/yi;
    .end annotation
.end field

.field public final Oooo0o:Lcom/ninja/engine/n5;

.field public final Oooo0o0:Lcom/ninja/engine/dr;

.field public final Oooo0oO:Lcom/ninja/engine/q1;

.field public final Oooo0oo:Lcom/ninja/engine/oOOOoo0O$OooO0o0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const v0, 0x10100a0

    .line 2
    .line 3
    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/ninja/engine/o9;->Oooo:[I

    .line 9
    .line 10
    const v0, -0x101009e

    .line 11
    .line 12
    .line 13
    filled-new-array {v0}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/ninja/engine/o9;->OoooO00:[I

    .line 18
    .line 19
    sget v0, Lcom/ninja/engine/ak$OooOOO;->o0oooO0o:I

    .line 20
    .line 21
    sput v0, Lcom/ninja/engine/o9;->OoooO0:I

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/o9;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0ooO000:I

    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/o9;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 16
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    move-object/from16 v0, p0

    move-object/from16 v7, p2

    move/from16 v8, p3

    .line 3
    sget v9, Lcom/ninja/engine/o9;->OoooO0:I

    move-object/from16 v1, p1

    invoke-static {v1, v7, v8, v9}, Lcom/ninja/engine/s5;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, v7, v8}, Lcom/ninja/engine/Ro;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance v10, Lcom/ninja/engine/e9;

    invoke-direct {v10}, Lcom/ninja/engine/e9;-><init>()V

    iput-object v10, v0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    const/4 v1, 0x2

    new-array v1, v1, [I

    iput-object v1, v0, Lcom/ninja/engine/o9;->OooOooO:[I

    const/4 v11, 0x1

    iput-boolean v11, v0, Lcom/ninja/engine/o9;->Oooo00O:Z

    iput-boolean v11, v0, Lcom/ninja/engine/o9;->Oooo00o:Z

    const/4 v12, 0x0

    iput v12, v0, Lcom/ninja/engine/o9;->Oooo0:I

    invoke-static/range {p0 .. p0}, Lcom/ninja/engine/dr;->OooO00o(Landroid/view/View;)Lcom/ninja/engine/dr;

    move-result-object v1

    iput-object v1, v0, Lcom/ninja/engine/o9;->Oooo0o0:Lcom/ninja/engine/dr;

    new-instance v1, Lcom/ninja/engine/n5;

    invoke-direct {v1, v0}, Lcom/ninja/engine/n5;-><init>(Landroid/view/View;)V

    iput-object v1, v0, Lcom/ninja/engine/o9;->Oooo0o:Lcom/ninja/engine/n5;

    new-instance v1, Lcom/ninja/engine/q1;

    invoke-direct {v1, v0}, Lcom/ninja/engine/q1;-><init>(Landroid/view/View;)V

    iput-object v1, v0, Lcom/ninja/engine/o9;->Oooo0oO:Lcom/ninja/engine/q1;

    new-instance v1, Lcom/ninja/engine/o9$OooO00o;

    invoke-direct {v1, v0}, Lcom/ninja/engine/o9$OooO00o;-><init>(Lcom/ninja/engine/o9;)V

    iput-object v1, v0, Lcom/ninja/engine/o9;->Oooo0oo:Lcom/ninja/engine/oOOOoo0O$OooO0o0;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v13

    new-instance v14, Lcom/ninja/engine/d9;

    invoke-direct {v14, v13}, Lcom/ninja/engine/d9;-><init>(Landroid/content/Context;)V

    iput-object v14, v0, Lcom/ninja/engine/o9;->OooOoO:Lcom/ninja/engine/d9;

    sget-object v3, Lcom/ninja/engine/ak$OooOOOO;->oOOooOoO:[I

    new-array v6, v12, [I

    move-object v1, v13

    move-object/from16 v2, p2

    move/from16 v4, p3

    move v5, v9

    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/Ry;->OooOO0o(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Lcom/ninja/engine/Sz;

    move-result-object v1

    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOOooo00:I

    invoke-virtual {v1, v2}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v2

    if-eqz v2, :cond_0

    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOOooo00:I

    invoke-virtual {v1, v2}, Lcom/ninja/engine/Sz;->OooO0oo(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/ninja/engine/jG;->o000OoOo(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V

    :cond_0
    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOOoooOO:I

    invoke-virtual {v1, v2, v12}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v2

    iput v2, v0, Lcom/ninja/engine/o9;->Oooo0:I

    if-nez v2, :cond_1

    const/4 v2, 0x1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, v0, Lcom/ninja/engine/o9;->Oooo0O0:Z

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget v3, Lcom/ninja/engine/ak$OooO0o;->o0oOo0O0:I

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    iput v2, v0, Lcom/ninja/engine/o9;->Oooo0OO:I

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/oOOOoOOo;->OooO0oO(Landroid/graphics/drawable/Drawable;)Landroid/content/res/ColorStateList;

    move-result-object v3

    if-eqz v2, :cond_2

    if-eqz v3, :cond_4

    :cond_2
    invoke-static {v13, v7, v8, v9}, Lcom/ninja/engine/Iq;->OooO0o0(Landroid/content/Context;Landroid/util/AttributeSet;II)Lcom/ninja/engine/Iq$OooO0O0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    move-result-object v2

    new-instance v4, Lcom/ninja/engine/j5;

    invoke-direct {v4, v2}, Lcom/ninja/engine/j5;-><init>(Lcom/ninja/engine/Iq;)V

    if-eqz v3, :cond_3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/j5;->o00o0O(Landroid/content/res/ColorStateList;)V

    :cond_3
    invoke-virtual {v4, v13}, Lcom/ninja/engine/j5;->OoooOoo(Landroid/content/Context;)V

    invoke-static {v0, v4}, Lcom/ninja/engine/jG;->o000OoOo(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V

    :cond_4
    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOOoooOo:I

    invoke-virtual {v1, v2}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v2

    if-eqz v2, :cond_5

    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOOoooOo:I

    invoke-virtual {v1, v2, v12}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v0, v2}, Lcom/ninja/engine/o9;->setElevation(F)V

    :cond_5
    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOOooo0:I

    invoke-virtual {v1, v2, v12}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    move-result v2

    invoke-virtual {v0, v2}, Landroid/view/View;->setFitsSystemWindows(Z)V

    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOOooo0o:I

    invoke-virtual {v1, v2, v12}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v2

    iput v2, v0, Lcom/ninja/engine/o9;->OooOoo:I

    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOoO0ooO:I

    invoke-virtual {v1, v2}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_6

    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOoO0ooO:I

    invoke-virtual {v1, v2}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    goto :goto_1

    :cond_6
    move-object v2, v3

    :goto_1
    sget v4, Lcom/ninja/engine/ak$OooOOOO;->oOoOO000:I

    invoke-virtual {v1, v4}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v4

    if-eqz v4, :cond_7

    sget v4, Lcom/ninja/engine/ak$OooOOOO;->oOoOO000:I

    invoke-virtual {v1, v4, v12}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v4

    goto :goto_2

    :cond_7
    const/4 v4, 0x0

    :goto_2
    const v5, 0x1010038

    if-nez v4, :cond_8

    if-nez v2, :cond_8

    invoke-direct {v0, v5}, Lcom/ninja/engine/o9;->OooOOOO(I)Landroid/content/res/ColorStateList;

    move-result-object v2

    :cond_8
    sget v6, Lcom/ninja/engine/ak$OooOOOO;->oOo000O:I

    invoke-virtual {v1, v6}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v6

    if-eqz v6, :cond_9

    sget v5, Lcom/ninja/engine/ak$OooOOOO;->oOo000O:I

    invoke-virtual {v1, v5}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object v5

    goto :goto_3

    :cond_9
    invoke-direct {v0, v5}, Lcom/ninja/engine/o9;->OooOOOO(I)Landroid/content/res/ColorStateList;

    move-result-object v5

    :goto_3
    sget v6, Lcom/ninja/engine/ak$OooOOOO;->oOo0:I

    invoke-virtual {v1, v6}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v6

    if-eqz v6, :cond_a

    sget v6, Lcom/ninja/engine/ak$OooOOOO;->oOo0:I

    invoke-virtual {v1, v6, v12}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v6

    goto :goto_4

    :cond_a
    const/4 v6, 0x0

    :goto_4
    sget v7, Lcom/ninja/engine/ak$OooOOOO;->oOo0O000:I

    invoke-virtual {v1, v7, v11}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    move-result v7

    sget v8, Lcom/ninja/engine/ak$OooOOOO;->oOo000:I

    invoke-virtual {v1, v8}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v8

    if-eqz v8, :cond_b

    sget v8, Lcom/ninja/engine/ak$OooOOOO;->oOo000:I

    invoke-virtual {v1, v8, v12}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v8

    invoke-virtual {v0, v8}, Lcom/ninja/engine/o9;->setItemIconSize(I)V

    :cond_b
    sget v8, Lcom/ninja/engine/ak$OooOOOO;->oOo0O00:I

    invoke-virtual {v1, v8}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v8

    if-eqz v8, :cond_c

    sget v8, Lcom/ninja/engine/ak$OooOOOO;->oOo0O00:I

    invoke-virtual {v1, v8}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object v8

    goto :goto_5

    :cond_c
    move-object v8, v3

    :goto_5
    if-nez v6, :cond_d

    if-nez v8, :cond_d

    const v8, 0x1010036

    invoke-direct {v0, v8}, Lcom/ninja/engine/o9;->OooOOOO(I)Landroid/content/res/ColorStateList;

    move-result-object v8

    :cond_d
    sget v9, Lcom/ninja/engine/ak$OooOOOO;->oOOoooo:I

    invoke-virtual {v1, v9}, Lcom/ninja/engine/Sz;->OooO0oo(I)Landroid/graphics/drawable/Drawable;

    move-result-object v9

    if-nez v9, :cond_e

    invoke-virtual {v0, v1}, Lcom/ninja/engine/o9;->OooOOoo(Lcom/ninja/engine/Sz;)Z

    move-result v15

    if-eqz v15, :cond_e

    invoke-virtual {v0, v1}, Lcom/ninja/engine/o9;->OooOOOo(Lcom/ninja/engine/Sz;)Landroid/graphics/drawable/Drawable;

    move-result-object v9

    sget v15, Lcom/ninja/engine/ak$OooOOOO;->oOo00O0:I

    invoke-static {v13, v1, v15}, Lcom/ninja/engine/i5;->OooO0O0(Landroid/content/Context;Lcom/ninja/engine/Sz;I)Landroid/content/res/ColorStateList;

    move-result-object v15

    if-eqz v15, :cond_e

    invoke-virtual {v0, v1, v3}, Lcom/ninja/engine/o9;->OooOOo0(Lcom/ninja/engine/Sz;Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Drawable;

    move-result-object v11

    new-instance v12, Landroid/graphics/drawable/RippleDrawable;

    invoke-static {v15}, Lcom/ninja/engine/sn;->OooO0o0(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    move-result-object v15

    invoke-direct {v12, v15, v3, v11}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v10, v12}, Lcom/ninja/engine/e9;->Oooo0o(Landroid/graphics/drawable/RippleDrawable;)V

    :cond_e
    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOOooooO:I

    invoke-virtual {v1, v3}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v3

    if-eqz v3, :cond_f

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOOooooO:I

    const/4 v11, 0x0

    invoke-virtual {v1, v3, v11}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v3

    invoke-virtual {v0, v3}, Lcom/ninja/engine/o9;->setItemHorizontalPadding(I)V

    goto :goto_6

    :cond_f
    const/4 v11, 0x0

    :goto_6
    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOo0O00O:I

    invoke-virtual {v1, v3}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v3

    if-eqz v3, :cond_10

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOo0O00O:I

    invoke-virtual {v1, v3, v11}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v3

    invoke-virtual {v0, v3}, Lcom/ninja/engine/o9;->setItemVerticalPadding(I)V

    :cond_10
    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOOoooO:I

    invoke-virtual {v1, v3, v11}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v3

    invoke-virtual {v0, v3}, Lcom/ninja/engine/o9;->setDividerInsetStart(I)V

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOOoooO0:I

    invoke-virtual {v1, v3, v11}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v3

    invoke-virtual {v0, v3}, Lcom/ninja/engine/o9;->setDividerInsetEnd(I)V

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOoO:I

    invoke-virtual {v1, v3, v11}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v3

    invoke-virtual {v0, v3}, Lcom/ninja/engine/o9;->setSubheaderInsetStart(I)V

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOoO0ooo:I

    invoke-virtual {v1, v3, v11}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v3

    invoke-virtual {v0, v3}, Lcom/ninja/engine/o9;->setSubheaderInsetEnd(I)V

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOoOO00:I

    iget-boolean v12, v0, Lcom/ninja/engine/o9;->Oooo00O:Z

    invoke-virtual {v1, v3, v12}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    move-result v3

    invoke-virtual {v0, v3}, Lcom/ninja/engine/o9;->setTopInsetScrimEnabled(Z)V

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOOooo:I

    iget-boolean v12, v0, Lcom/ninja/engine/o9;->Oooo00o:Z

    invoke-virtual {v1, v3, v12}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    move-result v3

    invoke-virtual {v0, v3}, Lcom/ninja/engine/o9;->setBottomInsetScrimEnabled(Z)V

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOo0000:I

    invoke-virtual {v1, v3, v11}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result v3

    sget v11, Lcom/ninja/engine/ak$OooOOOO;->oOo000o:I

    const/4 v12, 0x1

    invoke-virtual {v1, v11, v12}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    move-result v11

    invoke-virtual {v0, v11}, Lcom/ninja/engine/o9;->setItemMaxLines(I)V

    new-instance v11, Lcom/ninja/engine/o9$OooO0O0;

    invoke-direct {v11, v0}, Lcom/ninja/engine/o9$OooO0O0;-><init>(Lcom/ninja/engine/o9;)V

    invoke-virtual {v14, v11}, Landroidx/appcompat/view/menu/OooO0o0;->OoooOo0(Landroidx/appcompat/view/menu/OooO0o0$OooO00o;)V

    invoke-virtual {v10, v12}, Lcom/ninja/engine/e9;->Oooo0OO(I)V

    invoke-virtual {v10, v13, v14}, Lcom/ninja/engine/e9;->OooO(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;)V

    if-eqz v4, :cond_11

    invoke-virtual {v10, v4}, Lcom/ninja/engine/e9;->OoooOoo(I)V

    :cond_11
    invoke-virtual {v10, v2}, Lcom/ninja/engine/e9;->OoooOOo(Landroid/content/res/ColorStateList;)V

    invoke-virtual {v10, v5}, Lcom/ninja/engine/e9;->OoooO00(Landroid/content/res/ColorStateList;)V

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getOverScrollMode()I

    move-result v2

    invoke-virtual {v10, v2}, Lcom/ninja/engine/e9;->OoooOOO(I)V

    if-eqz v6, :cond_12

    invoke-virtual {v10, v6}, Lcom/ninja/engine/e9;->OoooO0O(I)V

    :cond_12
    invoke-virtual {v10, v7}, Lcom/ninja/engine/e9;->OoooO(Z)V

    invoke-virtual {v10, v8}, Lcom/ninja/engine/e9;->OoooOO0(Landroid/content/res/ColorStateList;)V

    invoke-virtual {v10, v9}, Lcom/ninja/engine/e9;->Oooo0o0(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v10, v3}, Lcom/ninja/engine/e9;->Oooo0oo(I)V

    invoke-virtual {v14, v10}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0O0(Landroidx/appcompat/view/menu/OooOO0;)V

    invoke-virtual {v10, v0}, Lcom/ninja/engine/e9;->OooOOO0(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/OooOO0O;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOo0oO0o:I

    invoke-virtual {v1, v2}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v2

    if-eqz v2, :cond_13

    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOo0oO0o:I

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v2

    invoke-virtual {v0, v2}, Lcom/ninja/engine/o9;->OooOo0(I)V

    goto :goto_7

    :cond_13
    const/4 v3, 0x0

    :goto_7
    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOOoooo0:I

    invoke-virtual {v1, v2}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result v2

    if-eqz v2, :cond_14

    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOOoooo0:I

    invoke-virtual {v1, v2, v3}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result v2

    invoke-virtual {v0, v2}, Lcom/ninja/engine/o9;->OooOo00(I)Landroid/view/View;

    :cond_14
    invoke-virtual {v1}, Lcom/ninja/engine/Sz;->Oooo0()V

    invoke-virtual/range {p0 .. p0}, Lcom/ninja/engine/o9;->OooOoo()V

    return-void
.end method

.method public static synthetic OooO(Lcom/ninja/engine/o9;Landroid/graphics/Canvas;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o9;->OooOo(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public static synthetic OooOO0(Lcom/ninja/engine/o9;)Lcom/ninja/engine/q1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o9;->Oooo0oO:Lcom/ninja/engine/q1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooOO0O(Lcom/ninja/engine/o9;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o9;->OooOoO0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooOO0o(Lcom/ninja/engine/o9;)[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o9;->OooOooO:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooOOO0(Lcom/ninja/engine/o9;)Lcom/ninja/engine/e9;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    return-object p0
.end method

.method private OooOOOO(I)Landroid/content/res/ColorStateList;
    .locals 7
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    new-instance v0, Landroid/util/TypedValue;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {v1, p1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 v1, 0x0

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    return-object v1

    .line 23
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget v3, v0, Landroid/util/TypedValue;->resourceId:I

    .line 28
    .line 29
    invoke-static {p1, v3}, Lcom/ninja/engine/o00o0o0O;->OooO00o(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    sget v4, Lcom/ninja/engine/yj$OooO0O0;->o00000OO:I

    .line 42
    .line 43
    invoke-virtual {v3, v4, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_1

    .line 48
    .line 49
    return-object v1

    .line 50
    :cond_1
    iget v0, v0, Landroid/util/TypedValue;->data:I

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    new-instance v3, Landroid/content/res/ColorStateList;

    .line 57
    .line 58
    sget-object v4, Lcom/ninja/engine/o9;->OoooO00:[I

    .line 59
    .line 60
    const/4 v5, 0x3

    .line 61
    new-array v5, v5, [[I

    .line 62
    .line 63
    const/4 v6, 0x0

    .line 64
    aput-object v4, v5, v6

    .line 65
    .line 66
    sget-object v6, Lcom/ninja/engine/o9;->Oooo:[I

    .line 67
    .line 68
    aput-object v6, v5, v2

    .line 69
    .line 70
    sget-object v2, Landroid/widget/FrameLayout;->EMPTY_STATE_SET:[I

    .line 71
    .line 72
    const/4 v6, 0x2

    .line 73
    aput-object v2, v5, v6

    .line 74
    .line 75
    invoke-virtual {p1, v4, v1}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    filled-new-array {p1, v0, v1}, [I

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-direct {v3, v5, p1}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 84
    .line 85
    .line 86
    return-object v3
.end method

.method private getMenuInflater()Landroid/view/MenuInflater;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOooo:Landroid/view/MenuInflater;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/Pw;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Lcom/ninja/engine/Pw;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/ninja/engine/o9;->OooOooo:Landroid/view/MenuInflater;

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOooo:Landroid/view/MenuInflater;

    .line 17
    .line 18
    return-object v0
.end method


# virtual methods
.method public OooO0OO()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o9;->OooOoo0()Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lcom/ninja/engine/oOOOoo0O;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/ninja/engine/o9;->Oooo0o:Lcom/ninja/engine/n5;

    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/ninja/engine/o1;->OooO0OO()Lcom/ninja/engine/o0O0oOO0;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 v4, 0x22

    .line 20
    .line 21
    if-ge v3, v4, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lcom/ninja/engine/oOOOoo0O$OooO0o;

    .line 27
    .line 28
    iget v0, v0, Lcom/ninja/engine/oOOOoo0O$OooO0o;->OooO00o:I

    .line 29
    .line 30
    invoke-static {v1, p0}, Lcom/ninja/engine/oOOOoo;->OooO0O0(Lcom/ninja/engine/oOOOoo0O;Landroid/view/View;)Landroid/animation/Animator$AnimatorListener;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-static {v1}, Lcom/ninja/engine/oOOOoo;->OooO0OO(Lcom/ninja/engine/oOOOoo0O;)Landroid/animation/ValueAnimator$AnimatorUpdateListener;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object v4, p0, Lcom/ninja/engine/o9;->Oooo0o:Lcom/ninja/engine/n5;

    .line 39
    .line 40
    invoke-virtual {v4, v2, v0, v3, v1}, Lcom/ninja/engine/n5;->OooO0oo(Lcom/ninja/engine/o0O0oOO0;ILandroid/animation/Animator$AnimatorListener;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    :goto_0
    invoke-virtual {v1, p0}, Lcom/ninja/engine/oOOOoo0O;->OooO0o(Landroid/view/View;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public OooO0o()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o9;->OooOoo0()Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/o9;->Oooo0o:Lcom/ninja/engine/n5;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/n5;->OooO0o()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/o9;->OooOoO0()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/o0O0oOO0;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/o0O0oOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o9;->OooOoo0()Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/ninja/engine/o9;->Oooo0o:Lcom/ninja/engine/n5;

    .line 6
    .line 7
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lcom/ninja/engine/oOOOoo0O$OooO0o;

    .line 10
    .line 11
    iget v0, v0, Lcom/ninja/engine/oOOOoo0O$OooO0o;->OooO00o:I

    .line 12
    .line 13
    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/n5;->OooOO0o(Lcom/ninja/engine/o0O0oOO0;I)V

    .line 14
    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/ninja/engine/o9;->Oooo0O0:Z

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/o9;->Oooo0o:Lcom/ninja/engine/n5;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/ninja/engine/o0O0oOO0;->OooO00o()F

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o1;->OooO00o(F)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const/4 v0, 0x0

    .line 31
    iget v1, p0, Lcom/ninja/engine/o9;->Oooo0OO:I

    .line 32
    .line 33
    invoke-static {v0, v1, p1}, Lcom/ninja/engine/o00O0oOo;->OooO0OO(IIF)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iput p1, p0, Lcom/ninja/engine/o9;->Oooo0:I

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o9;->OooOoO(II)V

    .line 48
    .line 49
    .line 50
    :cond_0
    return-void
.end method

.method public OooO0oO(Lcom/ninja/engine/o0O0oOO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0O0oOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o9;->OooOoo0()Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/o9;->Oooo0o:Lcom/ninja/engine/n5;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/ninja/engine/n5;->OooOO0(Lcom/ninja/engine/o0O0oOO0;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0oo(Lcom/ninja/engine/mJ;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->OooOO0O(Lcom/ninja/engine/mJ;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOOO(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->OooO0OO(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOOOo(Lcom/ninja/engine/Sz;)Landroid/graphics/drawable/Drawable;
    .locals 2
    .param p1    # Lcom/ninja/engine/Sz;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Lcom/ninja/engine/ak$OooOOOO;->oOo0o00:I

    .line 6
    .line 7
    invoke-static {v0, p1, v1}, Lcom/ninja/engine/i5;->OooO0O0(Landroid/content/Context;Lcom/ninja/engine/Sz;I)Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o9;->OooOOo0(Lcom/ninja/engine/Sz;Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public OooOOo(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->OooOOoo(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final OooOOo0(Lcom/ninja/engine/Sz;Landroid/content/res/ColorStateList;)Landroid/graphics/drawable/Drawable;
    .locals 9
    .param p1    # Lcom/ninja/engine/Sz;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oOo00O:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oOo00OO:I

    .line 9
    .line 10
    invoke-virtual {p1, v2, v1}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    new-instance v4, Lcom/ninja/engine/j5;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-static {v3, v0, v2}, Lcom/ninja/engine/Iq;->OooO0O0(Landroid/content/Context;II)Lcom/ninja/engine/Iq$OooO0O0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-direct {v4, v0}, Lcom/ninja/engine/j5;-><init>(Lcom/ninja/engine/Iq;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v4, p2}, Lcom/ninja/engine/j5;->o00o0O(Landroid/content/res/ColorStateList;)V

    .line 32
    .line 33
    .line 34
    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOo00oO:I

    .line 35
    .line 36
    invoke-virtual {p1, p2, v1}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOo00oo:I

    .line 41
    .line 42
    invoke-virtual {p1, p2, v1}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOo00o:I

    .line 47
    .line 48
    invoke-virtual {p1, p2, v1}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOo00Oo:I

    .line 53
    .line 54
    invoke-virtual {p1, p2, v1}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    new-instance p1, Landroid/graphics/drawable/InsetDrawable;

    .line 59
    .line 60
    move-object v3, p1

    .line 61
    invoke-direct/range {v3 .. v8}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    .line 62
    .line 63
    .line 64
    return-object p1
.end method

.method public final OooOOoo(Lcom/ninja/engine/Sz;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/Sz;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oOo00O:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oOo00OO:I

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    return p1
.end method

.method public final synthetic OooOo(Landroid/graphics/Canvas;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooOo0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/ninja/engine/e9;->Ooooo00(Z)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/ninja/engine/o9;->getMenuInflater()Landroid/view/MenuInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/ninja/engine/o9;->OooOoO:Lcom/ninja/engine/d9;

    .line 12
    .line 13
    invoke-virtual {v0, p1, v1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p1, v0}, Lcom/ninja/engine/e9;->Ooooo00(Z)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public OooOo00(I)Landroid/view/View;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->OooOooO(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooOo0O()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o9;->Oooo00o:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOo0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o9;->Oooo00O:Z

    .line 2
    .line 3
    return v0
.end method

.method public final OooOoO(II)V
    .locals 5
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/ninja/engine/oOOOoo0O;

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v0, v0, Lcom/ninja/engine/oOOOoo0O$OooO0o;

    .line 14
    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    iget v0, p0, Lcom/ninja/engine/o9;->Oooo0:I

    .line 18
    .line 19
    if-gtz v0, :cond_0

    .line 20
    .line 21
    iget-boolean v0, p0, Lcom/ninja/engine/o9;->Oooo0O0:Z

    .line 22
    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    instance-of v0, v0, Lcom/ninja/engine/j5;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lcom/ninja/engine/oOOOoo0O$OooO0o;

    .line 38
    .line 39
    iget v0, v0, Lcom/ninja/engine/oOOOoo0O$OooO0o;->OooO00o:I

    .line 40
    .line 41
    invoke-static {p0}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-static {v0, v1}, Lcom/ninja/engine/oo0oo0oo;->OooO0Oo(II)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const/4 v1, 0x3

    .line 50
    const/4 v2, 0x1

    .line 51
    if-ne v0, v1, :cond_1

    .line 52
    .line 53
    const/4 v0, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 v0, 0x0

    .line 56
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Lcom/ninja/engine/j5;

    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/ninja/engine/j5;->getShapeAppearanceModel()Lcom/ninja/engine/Iq;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v3}, Lcom/ninja/engine/Iq;->OooOo0O()Lcom/ninja/engine/Iq$OooO0O0;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    iget v4, p0, Lcom/ninja/engine/o9;->Oooo0:I

    .line 71
    .line 72
    int-to-float v4, v4

    .line 73
    invoke-virtual {v3, v4}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOOO(F)Lcom/ninja/engine/Iq$OooO0O0;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const/4 v4, 0x0

    .line 78
    if-eqz v0, :cond_2

    .line 79
    .line 80
    invoke-virtual {v3, v4}, Lcom/ninja/engine/Iq$OooO0O0;->Oooo0OO(F)Lcom/ninja/engine/Iq$OooO0O0;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3, v4}, Lcom/ninja/engine/Iq$OooO0O0;->OooOo(F)Lcom/ninja/engine/Iq$OooO0O0;

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_2
    invoke-virtual {v3, v4}, Lcom/ninja/engine/Iq$OooO0O0;->Oooo(F)Lcom/ninja/engine/Iq$OooO0O0;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v4}, Lcom/ninja/engine/Iq$OooO0O0;->OooOoo(F)Lcom/ninja/engine/Iq$OooO0O0;

    .line 91
    .line 92
    .line 93
    :goto_1
    invoke-virtual {v3}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v1, v0}, Lcom/ninja/engine/j5;->setShapeAppearanceModel(Lcom/ninja/engine/Iq;)V

    .line 98
    .line 99
    .line 100
    iget-object v1, p0, Lcom/ninja/engine/o9;->Oooo0o0:Lcom/ninja/engine/dr;

    .line 101
    .line 102
    invoke-virtual {v1, p0, v0}, Lcom/ninja/engine/dr;->OooO0oO(Landroid/view/View;Lcom/ninja/engine/Iq;)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/ninja/engine/o9;->Oooo0o0:Lcom/ninja/engine/dr;

    .line 106
    .line 107
    new-instance v1, Landroid/graphics/RectF;

    .line 108
    .line 109
    int-to-float p1, p1

    .line 110
    int-to-float p2, p2

    .line 111
    invoke-direct {v1, v4, v4, p1, p2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, p0, v1}, Lcom/ninja/engine/dr;->OooO0o(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lcom/ninja/engine/o9;->Oooo0o0:Lcom/ninja/engine/dr;

    .line 118
    .line 119
    invoke-virtual {p1, p0, v2}, Lcom/ninja/engine/dr;->OooO(Landroid/view/View;Z)V

    .line 120
    .line 121
    .line 122
    :cond_3
    return-void
.end method

.method public final OooOoO0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o9;->Oooo0O0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/ninja/engine/o9;->Oooo0:I

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/ninja/engine/o9;->Oooo0:I

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/o9;->OooOoO(II)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public OooOoOO(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->Oooo000(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOoo()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/o9$OooO0OO;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o9$OooO0OO;-><init>(Lcom/ninja/engine/o9;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/ninja/engine/o9;->Oooo000:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/ninja/engine/o9;->Oooo000:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final OooOoo0()Landroid/util/Pair;
    .locals 3
    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroid/util/Pair<",
            "Lcom/ninja/engine/oOOOoo0O;",
            "Lcom/ninja/engine/oOOOoo0O$OooO0o;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    instance-of v2, v0, Lcom/ninja/engine/oOOOoo0O;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    instance-of v2, v1, Lcom/ninja/engine/oOOOoo0O$OooO0o;

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    new-instance v2, Landroid/util/Pair;

    .line 18
    .line 19
    check-cast v0, Lcom/ninja/engine/oOOOoo0O;

    .line 20
    .line 21
    check-cast v1, Lcom/ninja/engine/oOOOoo0O$OooO0o;

    .line 22
    .line 23
    invoke-direct {v2, v0, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-object v2

    .line 27
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v1, "NavigationView back progress requires the direct parent view to be a DrawerLayout."

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 2
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->Oooo0o0:Lcom/ninja/engine/dr;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/m9;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/ninja/engine/m9;-><init>(Lcom/ninja/engine/o9;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/dr;->OooO0o0(Landroid/graphics/Canvas;Lcom/ninja/engine/o0o00ooO$OooO00o;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getBackHelper()Lcom/ninja/engine/n5;
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->Oooo0o:Lcom/ninja/engine/n5;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCheckedItem()Landroid/view/MenuItem;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOOOO()Landroidx/appcompat/view/menu/OooO0oo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getDividerInsetEnd()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOOOo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getDividerInsetStart()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOOo0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getHeaderCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOOo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemBackground()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOo00()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getItemHorizontalPadding()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOo0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemIconPadding()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOo0O()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemIconTintList()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOoO0()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getItemMaxLines()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOo0o()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemTextColor()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOo()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getItemVerticalPadding()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOoO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getMenu()Landroid/view/Menu;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoO:Lcom/ninja/engine/d9;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSubheaderInsetEnd()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOoOO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getSubheaderInsetStart()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9;->OooOoo0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/Ro;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/ninja/engine/k5;->OooO0o0(Landroid/view/View;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, Lcom/ninja/engine/oOOOoo0O;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/o9;->Oooo0oO:Lcom/ninja/engine/q1;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/ninja/engine/q1;->OooO0O0()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    check-cast v0, Lcom/ninja/engine/oOOOoo0O;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/o9;->Oooo0oo:Lcom/ninja/engine/oOOOoo0O$OooO0o0;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOoo0O;->Oooo0oo(Lcom/ninja/engine/oOOOoo0O$OooO0o0;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/ninja/engine/o9;->Oooo0oo:Lcom/ninja/engine/oOOOoo0O$OooO0o0;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOoo0O;->OooO00o(Lcom/ninja/engine/oOOOoo0O$OooO0o0;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOOOoo0O;->OooOooO(Landroid/view/View;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    iget-object v0, p0, Lcom/ninja/engine/o9;->Oooo0oO:Lcom/ninja/engine/q1;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/ninja/engine/q1;->OooO0o0()V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/Ro;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/ninja/engine/o9;->Oooo000:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    instance-of v1, v0, Lcom/ninja/engine/oOOOoo0O;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    check-cast v0, Lcom/ninja/engine/oOOOoo0O;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/ninja/engine/o9;->Oooo0oo:Lcom/ninja/engine/oOOOoo0O$OooO0o0;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOoo0O;->Oooo0oo(Lcom/ninja/engine/oOOOoo0O$OooO0o0;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public onMeasure(II)V
    .locals 3

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/high16 v1, -0x80000000

    .line 6
    .line 7
    const/high16 v2, 0x40000000    # 2.0f

    .line 8
    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget p1, p0, Lcom/ninja/engine/o9;->OooOoo:I

    .line 15
    .line 16
    :goto_0
    invoke-static {p1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iget v0, p0, Lcom/ninja/engine/o9;->OooOoo:I

    .line 26
    .line 27
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    goto :goto_0

    .line 32
    :goto_1
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o9$OooO0o0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/ninja/engine/o9$OooO0o0;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/OooOOo;->OooO00o()Landroid/os/Parcelable;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-super {p0, v0}, Landroid/widget/FrameLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoO:Lcom/ninja/engine/d9;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/ninja/engine/o9$OooO0o0;->OooOo0:Landroid/os/Bundle;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->o000oOoO(Landroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/ninja/engine/o9$OooO0o0;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Lcom/ninja/engine/o9$OooO0o0;-><init>(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, v1, Lcom/ninja/engine/o9$OooO0o0;->OooOo0:Landroid/os/Bundle;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/o9;->OooOoO:Lcom/ninja/engine/d9;

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Landroidx/appcompat/view/menu/OooO0o0;->OoooOOo(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o9;->OooOoO(II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setBottomInsetScrimEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/o9;->Oooo00o:Z

    .line 2
    .line 3
    return-void
.end method

.method public setCheckedItem(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoO:Lcom/ninja/engine/d9;

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->findItem(I)Landroid/view/MenuItem;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    check-cast p1, Landroidx/appcompat/view/menu/OooO0oo;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->Oooo00o(Landroidx/appcompat/view/menu/OooO0oo;)V

    :cond_0
    return-void
.end method

.method public setCheckedItem(Landroid/view/MenuItem;)V
    .locals 1
    .param p1    # Landroid/view/MenuItem;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoO:Lcom/ninja/engine/d9;

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result p1

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->findItem(I)Landroid/view/MenuItem;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    check-cast p1, Landroidx/appcompat/view/menu/OooO0oo;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->Oooo00o(Landroidx/appcompat/view/menu/OooO0oo;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Called setCheckedItem(MenuItem) with an item that is not in the current menu."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setDividerInsetEnd(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->Oooo0(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setDividerInsetStart(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->Oooo0O0(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setElevation(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setElevation(F)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, Lcom/ninja/engine/k5;->OooO0Oo(Landroid/view/View;F)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setForceCompatClippingEnabled(Z)V
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->Oooo0o0:Lcom/ninja/engine/dr;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/dr;->OooO0oo(Landroid/view/View;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->Oooo0o0(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemBackgroundResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/oO0O0oO;->OooOO0o(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o9;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setItemHorizontalPadding(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->Oooo0oO(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemHorizontalPaddingResource(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->Oooo0oO(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setItemIconPadding(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->Oooo0oo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemIconPaddingResource(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->Oooo0oo(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setItemIconSize(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->Oooo(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemIconTintList(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->OoooO00(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemMaxLines(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->OoooO0(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemTextAppearance(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->OoooO0O(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemTextAppearanceActiveBoldEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->OoooO(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemTextColor(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->OoooOO0(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemVerticalPadding(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->o000oOoO(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemVerticalPaddingResource(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->o000oOoO(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setNavigationItemSelectedListener(Lcom/ninja/engine/o9$OooO0Oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o9$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o9;->OooOoo0:Lcom/ninja/engine/o9$OooO0Oo;

    .line 2
    .line 3
    return-void
.end method

.method public setOverScrollMode(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setOverScrollMode(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->OoooOOO(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public setSubheaderInsetEnd(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->OoooOo0(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSubheaderInsetStart(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9;->OooOoOO:Lcom/ninja/engine/e9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9;->OoooOoO(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setTopInsetScrimEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/o9;->Oooo00O:Z

    .line 2
    .line 3
    return-void
.end method
