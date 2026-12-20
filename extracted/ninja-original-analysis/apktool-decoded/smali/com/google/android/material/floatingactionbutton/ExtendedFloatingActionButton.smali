.class public Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;
.super Lcom/google/android/material/button/MaterialButton;
.source "SourceFile"

# interfaces
.implements Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0O;,
        Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOOO0;,
        Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0;,
        Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOOO;,
        Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior;,
        Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;
    }
.end annotation


# static fields
.field public static final o00O0O:I = 0x1

.field public static final o00Oo0:I = 0x2

.field public static final o00Ooo:I = 0x0

.field public static final o00o0O:I = 0x1

.field public static final o00oO0O:I = 0x1

.field public static final o00oO0o:I = 0x0

.field public static final o00ooo:I = 0x2

.field public static final o0OOO0o:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/view/View;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public static final o0Oo0oo:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/view/View;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public static final o0OoOo0:I

.field public static final o0ooOO0:I = 0x2

.field public static final o0ooOOo:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/view/View;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public static final o0ooOoO:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/view/View;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public static final oo000o:I = 0x3

.field public static final ooOO:I


# instance fields
.field public OoooO:I

.field public final OoooOO0:Lcom/ninja/engine/o00OO00o;

.field public final OoooOOO:Lcom/google/android/material/floatingactionbutton/OooO0O0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OoooOOo:Lcom/google/android/material/floatingactionbutton/OooO0O0;

.field public final OoooOo0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

.field public final OoooOoO:I

.field public OoooOoo:I

.field public Ooooo00:I

.field public final Ooooo0o:Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO<",
            "Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;",
            ">;"
        }
    .end annotation
.end field

.field public OooooO0:Z

.field public OooooOO:Z

.field public OooooOo:Z

.field public Oooooo:I

.field public Oooooo0:Landroid/content/res/ColorStateList;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OoooooO:I

.field public final Ooooooo:I

.field public final o000oOoO:Lcom/google/android/material/floatingactionbutton/OooO0O0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget v0, Lcom/ninja/engine/ak$OooOOO;->oO0o0000:I

    sput v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o0OoOo0:I

    new-instance v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o;

    const-string v1, "width"

    const-class v2, Ljava/lang/Float;

    invoke-direct {v0, v2, v1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o0ooOOo:Landroid/util/Property;

    new-instance v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0oO;

    const-string v1, "height"

    invoke-direct {v0, v2, v1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0oO;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o0ooOoO:Landroid/util/Property;

    new-instance v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0oo;

    const-string v1, "paddingStart"

    invoke-direct {v0, v2, v1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0oo;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o0OOO0o:Landroid/util/Property;

    new-instance v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO;

    const-string v1, "paddingEnd"

    invoke-direct {v0, v2, v1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o0Oo0oo:Landroid/util/Property;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0O0Oo:I

    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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

    .line 3
    move-object/from16 v0, p0

    move-object/from16 v7, p2

    move/from16 v8, p3

    sget v9, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o0OoOo0:I

    move-object/from16 v1, p1

    invoke-static {v1, v7, v8, v9}, Lcom/ninja/engine/s5;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, v7, v8}, Lcom/google/android/material/button/MaterialButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v10, 0x0

    iput v10, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooO:I

    new-instance v1, Lcom/ninja/engine/o00OO00o;

    invoke-direct {v1}, Lcom/ninja/engine/o00OO00o;-><init>()V

    iput-object v1, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOO0:Lcom/ninja/engine/o00OO00o;

    new-instance v11, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOOO0;

    invoke-direct {v11, v0, v1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOOO0;-><init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/ninja/engine/o00OO00o;)V

    iput-object v11, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOo:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    new-instance v12, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0O;

    invoke-direct {v12, v0, v1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0O;-><init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/ninja/engine/o00OO00o;)V

    iput-object v12, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOo0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    const/4 v13, 0x1

    iput-boolean v13, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooO0:Z

    iput-boolean v10, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooOO:Z

    iput-boolean v10, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooOo:Z

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v14

    new-instance v1, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior;

    invoke-direct {v1, v14, v7}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    iput-object v1, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Ooooo0o:Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    sget-object v3, Lcom/ninja/engine/ak$OooOOOO;->oO000oOO:[I

    new-array v6, v10, [I

    move-object v1, v14

    move-object/from16 v2, p2

    move/from16 v4, p3

    move v5, v9

    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object v1

    sget v2, Lcom/ninja/engine/ak$OooOOOO;->oO0O0OoO:I

    invoke-static {v14, v1, v2}, Lcom/ninja/engine/s7;->OooO0OO(Landroid/content/Context;Landroid/content/res/TypedArray;I)Lcom/ninja/engine/s7;

    move-result-object v2

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oO0Oo0Oo:I

    invoke-static {v14, v1, v3}, Lcom/ninja/engine/s7;->OooO0OO(Landroid/content/Context;Landroid/content/res/TypedArray;I)Lcom/ninja/engine/s7;

    move-result-object v3

    sget v4, Lcom/ninja/engine/ak$OooOOOO;->oO000oo0:I

    invoke-static {v14, v1, v4}, Lcom/ninja/engine/s7;->OooO0OO(Landroid/content/Context;Landroid/content/res/TypedArray;I)Lcom/ninja/engine/s7;

    move-result-object v4

    sget v5, Lcom/ninja/engine/ak$OooOOOO;->ooOOooOo:I

    invoke-static {v14, v1, v5}, Lcom/ninja/engine/s7;->OooO0OO(Landroid/content/Context;Landroid/content/res/TypedArray;I)Lcom/ninja/engine/s7;

    move-result-object v5

    sget v6, Lcom/ninja/engine/ak$OooOOOO;->oO0Ooo0o:I

    const/4 v15, -0x1

    invoke-virtual {v1, v6, v15}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v6

    iput v6, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOoO:I

    sget v6, Lcom/ninja/engine/ak$OooOOOO;->oO000oo:I

    invoke-virtual {v1, v6, v13}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v6

    iput v6, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Ooooooo:I

    invoke-static/range {p0 .. p0}, Lcom/ninja/engine/jG;->o00Oo0(Landroid/view/View;)I

    move-result v15

    iput v15, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOoo:I

    invoke-static/range {p0 .. p0}, Lcom/ninja/engine/jG;->o00O0O(Landroid/view/View;)I

    move-result v15

    iput v15, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Ooooo00:I

    new-instance v15, Lcom/ninja/engine/o00OO00o;

    invoke-direct {v15}, Lcom/ninja/engine/o00OO00o;-><init>()V

    new-instance v10, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0;

    invoke-virtual {v0, v6}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo00O(I)Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOOO;

    move-result-object v6

    invoke-direct {v10, v0, v15, v6, v13}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0;-><init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/ninja/engine/o00OO00o;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOOO;Z)V

    iput-object v10, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    new-instance v6, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0;

    new-instance v13, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO00o;

    invoke-direct {v13, v0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO00o;-><init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)V

    const/4 v7, 0x0

    invoke-direct {v6, v0, v15, v13, v7}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0;-><init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/ninja/engine/o00OO00o;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOOO;Z)V

    iput-object v6, v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o000oOoO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {v11, v2}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooOO0(Lcom/ninja/engine/s7;)V

    invoke-interface {v12, v3}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooOO0(Lcom/ninja/engine/s7;)V

    invoke-interface {v10, v4}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooOO0(Lcom/ninja/engine/s7;)V

    invoke-interface {v6, v5}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooOO0(Lcom/ninja/engine/s7;)V

    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    sget-object v1, Lcom/ninja/engine/Iq;->OooOOO0:Lcom/ninja/engine/oO0OoO00;

    move-object/from16 v2, p2

    invoke-static {v14, v2, v8, v9, v1}, Lcom/ninja/engine/Iq;->OooO0oO(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/ninja/engine/oO0OoO00;)Lcom/ninja/engine/Iq$OooO0O0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/android/material/button/MaterialButton;->setShapeAppearanceModel(Lcom/ninja/engine/Iq;)V

    invoke-virtual/range {p0 .. p0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooO0()V

    return-void
.end method

.method public static synthetic OooOOO(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOoo:I

    return p0
.end method

.method public static synthetic OooOOOO(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Ooooo00:I

    return p0
.end method

.method public static synthetic OooOOOo(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooooO:I

    return p0
.end method

.method public static synthetic OooOOo(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooooo:I

    return p0
.end method

.method public static synthetic OooOOo0(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooooO:I

    return p1
.end method

.method public static synthetic OooOOoo(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooooo:I

    return p1
.end method

.method public static synthetic OooOo(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooO:I

    return p1
.end method

.method public static synthetic OooOo0(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooO0:Z

    return p0
.end method

.method public static synthetic OooOo00(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0o(ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V

    return-void
.end method

.method public static synthetic OooOo0O(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooO0:Z

    return p1
.end method

.method public static synthetic OooOo0o(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooOO:Z

    return p1
.end method

.method public static synthetic OooOoO(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0OO()Z

    move-result p0

    return p0
.end method

.method public static synthetic OooOoO0(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0o0()Z

    move-result p0

    return p0
.end method

.method private Oooo0OO()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    iget v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooO:I

    if-ne v0, v2, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1

    :cond_1
    iget v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooO:I

    const/4 v3, 0x2

    if-eq v0, v3, :cond_2

    const/4 v1, 0x1

    :cond_2
    return v1
.end method

.method private Oooo0o0()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    iget v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooO:I

    const/4 v3, 0x2

    if-ne v0, v3, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1

    :cond_1
    iget v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooO:I

    if-eq v0, v2, :cond_2

    const/4 v1, 0x1

    :cond_2
    return v1
.end method


# virtual methods
.method public OooOoOO(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1
    .param p1    # Landroid/animation/Animator$AnimatorListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO(Landroid/animation/Animator$AnimatorListener;)V

    return-void
.end method

.method public OooOoo(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1
    .param p1    # Landroid/animation/Animator$AnimatorListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOo:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO(Landroid/animation/Animator$AnimatorListener;)V

    return-void
.end method

.method public OooOoo0(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1
    .param p1    # Landroid/animation/Animator$AnimatorListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOo0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO(Landroid/animation/Animator$AnimatorListener;)V

    return-void
.end method

.method public OooOooO(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1
    .param p1    # Landroid/animation/Animator$AnimatorListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o000oOoO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO(Landroid/animation/Animator$AnimatorListener;)V

    return-void
.end method

.method public OooOooo()V
    .locals 2

    .line 1
    const/4 v0, 0x3

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0o(ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V

    return-void
.end method

.method public Oooo(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1
    .param p1    # Landroid/animation/Animator$AnimatorListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOo:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0oo(Landroid/animation/Animator$AnimatorListener;)V

    return-void
.end method

.method public Oooo0(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V
    .locals 1
    .param p1    # Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x1

    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0o(ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V

    return-void
.end method

.method public Oooo000(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V
    .locals 1
    .param p1    # Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x3

    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0o(ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V

    return-void
.end method

.method public final Oooo00O(I)Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOOO;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0O0;

    invoke-direct {v0, p0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0O0;-><init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)V

    new-instance v1, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0OO;

    invoke-direct {v1, p0, v0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0OO;-><init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOOO;)V

    new-instance v2, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0Oo;

    invoke-direct {v2, p0, v1, v0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0Oo;-><init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOOO;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOOO;)V

    const/4 v3, 0x1

    if-eq p1, v3, :cond_1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    return-object v2

    :cond_0
    return-object v1

    :cond_1
    return-object v0
.end method

.method public Oooo00o()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0o(ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V

    return-void
.end method

.method public final Oooo0O0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooO0:Z

    return v0
.end method

.method public final Oooo0o(ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V
    .locals 3
    .param p2    # Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x2

    if-eqz p1, :cond_3

    const/4 v1, 0x1

    if-eq p1, v1, :cond_2

    if-eq p1, v0, :cond_1

    const/4 v1, 0x3

    if-ne p1, v1, :cond_0

    iget-object v1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    goto :goto_0

    :cond_0
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unknown strategy type: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_1
    iget-object v1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o000oOoO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    goto :goto_0

    :cond_2
    iget-object v1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOo0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    goto :goto_0

    :cond_3
    iget-object v1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOo:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    :goto_0
    invoke-interface {v1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0oO()Z

    move-result v2

    if-eqz v2, :cond_4

    return-void

    :cond_4
    invoke-virtual {p0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooO0O()Z

    move-result v2

    if-nez v2, :cond_5

    invoke-interface {v1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0o0()V

    invoke-interface {v1, p2}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooOOO0(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V

    return-void

    :cond_5
    if-ne p1, v0, :cond_7

    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    if-eqz p1, :cond_6

    iget v0, p1, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooooo:I

    iget p1, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    :goto_1
    iput p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooooO:I

    goto :goto_2

    :cond_6
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    iput p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooooo:I

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p1

    goto :goto_1

    :cond_7
    :goto_2
    const/4 p1, 0x0

    invoke-virtual {p0, p1, p1}, Landroid/view/View;->measure(II)V

    invoke-interface {v1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooOO0O()Landroid/animation/AnimatorSet;

    move-result-object p1

    new-instance v0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;

    invoke-direct {v0, p0, v1, p2}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;-><init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/google/android/material/floatingactionbutton/OooO0O0;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V

    invoke-virtual {p1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    invoke-interface {v1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooOO0o()Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/animation/Animator$AnimatorListener;

    invoke-virtual {p1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    goto :goto_3

    :cond_8
    invoke-virtual {p1}, Landroid/animation/Animator;->start()V

    return-void
.end method

.method public Oooo0oO(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1
    .param p1    # Landroid/animation/Animator$AnimatorListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0oo(Landroid/animation/Animator$AnimatorListener;)V

    return-void
.end method

.method public Oooo0oo(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1
    .param p1    # Landroid/animation/Animator$AnimatorListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOo0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0oo(Landroid/animation/Animator$AnimatorListener;)V

    return-void
.end method

.method public OoooO()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0o(ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V

    return-void
.end method

.method public final OoooO0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getTextColors()Landroid/content/res/ColorStateList;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooooo0:Landroid/content/res/ColorStateList;

    return-void
.end method

.method public OoooO00(Landroid/animation/Animator$AnimatorListener;)V
    .locals 1
    .param p1    # Landroid/animation/Animator$AnimatorListener;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o000oOoO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0oo(Landroid/animation/Animator$AnimatorListener;)V

    return-void
.end method

.method public final OoooO0O()Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/jG;->o0000OO(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-direct {p0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0o0()Z

    move-result v0

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooOo:Z

    if-eqz v0, :cond_1

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OoooOO0(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V
    .locals 1
    .param p1    # Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0o(ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V

    return-void
.end method

.method public OoooOOO(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V
    .locals 1
    .param p1    # Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x2

    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0o(ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V

    return-void
.end method

.method public OoooOOo(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/widget/Button;->setTextColor(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public getBehavior()Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO<",
            "Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Ooooo0o:Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    return-object v0
.end method

.method public getCollapsedPadding()I
    .locals 2

    invoke-virtual {p0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->getCollapsedSize()I

    move-result v0

    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->getIconSize()I

    move-result v1

    sub-int/2addr v0, v1

    div-int/lit8 v0, v0, 0x2

    return v0
.end method

.method public getCollapsedSize()I
    .locals 2
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    iget v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOoO:I

    if-gez v0, :cond_0

    invoke-static {p0}, Lcom/ninja/engine/jG;->o00Oo0(Landroid/view/View;)I

    move-result v0

    invoke-static {p0}, Lcom/ninja/engine/jG;->o00O0O(Landroid/view/View;)I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    mul-int/lit8 v0, v0, 0x2

    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->getIconSize()I

    move-result v1

    add-int/2addr v0, v1

    :cond_0
    return v0
.end method

.method public getExtendMotionSpec()Lcom/ninja/engine/s7;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0o()Lcom/ninja/engine/s7;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getHideMotionSpec()Lcom/ninja/engine/s7;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOo0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0o()Lcom/ninja/engine/s7;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getShowMotionSpec()Lcom/ninja/engine/s7;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOo:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0o()Lcom/ninja/engine/s7;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getShrinkMotionSpec()Lcom/ninja/engine/s7;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o000oOoO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0o()Lcom/ninja/engine/s7;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o000oOoO()V
    .locals 2

    .line 1
    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0o(ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V

    return-void
.end method

.method public onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, Lcom/google/android/material/button/MaterialButton;->onAttachedToWindow()V

    iget-boolean v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooO0:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->getIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooO0:Z

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o000oOoO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {v0}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0o0()V

    :cond_0
    return-void
.end method

.method public setAnimateShowBeforeLayout(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooOo:Z

    return-void
.end method

.method public setExtendMotionSpec(Lcom/ninja/engine/s7;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/s7;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooOO0(Lcom/ninja/engine/s7;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setExtendMotionSpecResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00OO000;
        .end annotation
    .end param

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/s7;->OooO0Oo(Landroid/content/Context;I)Lcom/ninja/engine/s7;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->setExtendMotionSpec(Lcom/ninja/engine/s7;)V

    return-void
.end method

.method public setExtended(Z)V
    .locals 1

    iget-boolean v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooO0:Z

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    if-eqz p1, :cond_1

    iget-object p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o000oOoO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    :goto_0
    invoke-interface {p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0oO()Z

    move-result v0

    if-eqz v0, :cond_2

    return-void

    :cond_2
    invoke-interface {p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0o0()V

    return-void
.end method

.method public setHideMotionSpec(Lcom/ninja/engine/s7;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/s7;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOo0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooOO0(Lcom/ninja/engine/s7;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setHideMotionSpecResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00OO000;
        .end annotation
    .end param

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/s7;->OooO0Oo(Landroid/content/Context;I)Lcom/ninja/engine/s7;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->setHideMotionSpec(Lcom/ninja/engine/s7;)V

    return-void
.end method

.method public setPadding(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/Button;->setPadding(IIII)V

    iget-boolean p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooO0:Z

    if-eqz p1, :cond_0

    iget-boolean p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooOO:Z

    if-nez p1, :cond_0

    invoke-static {p0}, Lcom/ninja/engine/jG;->o00Oo0(Landroid/view/View;)I

    move-result p1

    iput p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOoo:I

    invoke-static {p0}, Lcom/ninja/engine/jG;->o00O0O(Landroid/view/View;)I

    move-result p1

    iput p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Ooooo00:I

    :cond_0
    return-void
.end method

.method public setPaddingRelative(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/Button;->setPaddingRelative(IIII)V

    iget-boolean p2, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooO0:Z

    if-eqz p2, :cond_0

    iget-boolean p2, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OooooOO:Z

    if-nez p2, :cond_0

    iput p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOoo:I

    iput p3, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Ooooo00:I

    :cond_0
    return-void
.end method

.method public setShowMotionSpec(Lcom/ninja/engine/s7;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/s7;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooOOo:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooOO0(Lcom/ninja/engine/s7;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setShowMotionSpecResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00OO000;
        .end annotation
    .end param

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/s7;->OooO0Oo(Landroid/content/Context;I)Lcom/ninja/engine/s7;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->setShowMotionSpec(Lcom/ninja/engine/s7;)V

    return-void
.end method

.method public setShrinkMotionSpec(Lcom/ninja/engine/s7;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/s7;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->o000oOoO:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooOO0(Lcom/ninja/engine/s7;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setShrinkMotionSpecResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00OO000;
        .end annotation
    .end param

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/s7;->OooO0Oo(Landroid/content/Context;I)Lcom/ninja/engine/s7;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->setShrinkMotionSpec(Lcom/ninja/engine/s7;)V

    return-void
.end method

.method public setTextColor(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/Button;->setTextColor(I)V

    invoke-virtual {p0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooO0()V

    return-void
.end method

.method public setTextColor(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-super {p0, p1}, Landroid/widget/Button;->setTextColor(Landroid/content/res/ColorStateList;)V

    invoke-virtual {p0}, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->OoooO0()V

    return-void
.end method
