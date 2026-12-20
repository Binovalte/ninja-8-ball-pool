.class public Landroidx/constraintlayout/helper/widget/Flow;
.super Landroidx/constraintlayout/widget/OooOOOO;
.source "SourceFile"


# static fields
.field public static final Oooo:I = 0x1

.field public static final Oooo0:I = 0x0

.field public static final Oooo000:Ljava/lang/String; = "Flow"

.field public static final Oooo00O:I = 0x0

.field public static final Oooo00o:I = 0x1

.field public static final Oooo0O0:I = 0x1

.field public static final Oooo0OO:I = 0x2

.field public static final Oooo0o:I = 0x1

.field public static final Oooo0o0:I = 0x0

.field public static final Oooo0oO:I = 0x2

.field public static final Oooo0oo:I = 0x0

.field public static final OoooO:I = 0x2

.field public static final OoooO0:I = 0x0

.field public static final OoooO00:I = 0x2

.field public static final OoooO0O:I = 0x1

.field public static final OoooOO0:I = 0x3


# instance fields
.field public OooOooo:Lcom/ninja/engine/oo000oO0;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/OooOOOO;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/widget/OooOOOO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/widget/OooOOOO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method


# virtual methods
.method public OooOoO(Landroid/util/AttributeSet;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/OooOOOO;->OooOoO(Landroid/util/AttributeSet;)V

    new-instance v0, Lcom/ninja/engine/oo000oO0;

    invoke-direct {v0}, Lcom/ninja/engine/oo000oO0;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    if-eqz p1, :cond_1b

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v1, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000OOO:[I

    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1a

    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v3

    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000OOo0:I

    if-ne v3, v4, :cond_0

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OOO0(I)V

    goto/16 :goto_1

    :cond_0
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000OOoO:I

    if-ne v3, v4, :cond_1

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/JH;->o00O00OO(I)V

    goto/16 :goto_1

    :cond_1
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000o0OO:I

    if-ne v3, v4, :cond_2

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/JH;->oo00o(I)V

    goto/16 :goto_1

    :cond_2
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000o0Oo:I

    if-ne v3, v4, :cond_3

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/JH;->o00O00o0(I)V

    goto/16 :goto_1

    :cond_3
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000Oo00:I

    if-ne v3, v4, :cond_4

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/JH;->o00O00o(I)V

    goto/16 :goto_1

    :cond_4
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000Oo0O:I

    if-ne v3, v4, :cond_5

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/JH;->o00O0(I)V

    goto/16 :goto_1

    :cond_5
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000Oo0o:I

    if-ne v3, v4, :cond_6

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/JH;->o00O00oO(I)V

    goto/16 :goto_1

    :cond_6
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000Oo:I

    if-ne v3, v4, :cond_7

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/JH;->o00O00Oo(I)V

    goto/16 :goto_1

    :cond_7
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O0O0:I

    if-ne v3, v4, :cond_8

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OOOO(I)V

    goto/16 :goto_1

    :cond_8
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O00O:I

    if-ne v3, v4, :cond_9

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OO0o(I)V

    goto/16 :goto_1

    :cond_9
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O0O00:I

    if-ne v3, v4, :cond_a

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OOOO0(I)V

    goto/16 :goto_1

    :cond_a
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O0000:I

    if-ne v3, v4, :cond_b

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OO00o(I)V

    goto/16 :goto_1

    :cond_b
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O00OO:I

    if-ne v3, v4, :cond_c

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OO0oo(I)V

    goto/16 :goto_1

    :cond_c
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00oOoo:I

    if-ne v3, v4, :cond_d

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OO0O0(I)V

    goto/16 :goto_1

    :cond_d
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O00o0:I

    if-ne v3, v4, :cond_e

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OO(I)V

    goto/16 :goto_1

    :cond_e
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O000o:I

    const/high16 v5, 0x3f000000    # 0.5f

    if-ne v3, v4, :cond_f

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OO0OO(F)V

    goto/16 :goto_1

    :cond_f
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00:I

    if-ne v3, v4, :cond_10

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OO00O(F)V

    goto/16 :goto_1

    :cond_10
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oOO00O:I

    if-ne v3, v4, :cond_11

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OO0oO(F)V

    goto/16 :goto_1

    :cond_11
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0O0ooO:I

    if-ne v3, v4, :cond_12

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OO0(F)V

    goto :goto_1

    :cond_12
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O00Oo:I

    if-ne v3, v4, :cond_13

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->oo0O(F)V

    goto :goto_1

    :cond_13
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oo00o:I

    if-ne v3, v4, :cond_14

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o0o0Oo(F)V

    goto :goto_1

    :cond_14
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O000:I

    const/4 v5, 0x2

    if-ne v3, v4, :cond_15

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OO0O(I)V

    goto :goto_1

    :cond_15
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O00oO:I

    if-ne v3, v4, :cond_16

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OOO0O(I)V

    goto :goto_1

    :cond_16
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O00:I

    if-ne v3, v4, :cond_17

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OO0o0(I)V

    goto :goto_1

    :cond_17
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O0:I

    if-ne v3, v4, :cond_18

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OOO(I)V

    goto :goto_1

    :cond_18
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00O00o:I

    if-ne v3, v4, :cond_19

    iget-object v4, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    const/4 v5, -0x1

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/oo000oO0;->o00OOO00(I)V

    :cond_19
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_1a
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_1b
    iget-object p1, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    iput-object p1, p0, Landroidx/constraintlayout/widget/OooO0OO;->OooOo0O:Lcom/ninja/engine/ooO0OO0O;

    invoke-virtual {p0}, Landroidx/constraintlayout/widget/OooO0OO;->Oooo0OO()V

    return-void
.end method

.method public OooOoo0(Landroidx/constraintlayout/widget/OooO0o$OooO00o;Lcom/ninja/engine/ooO0OOO0;Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;Landroid/util/SparseArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/widget/OooO0o$OooO00o;",
            "Lcom/ninja/engine/ooO0OOO0;",
            "Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;",
            "Landroid/util/SparseArray<",
            "Lcom/ninja/engine/oO00oOO0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/constraintlayout/widget/OooO0OO;->OooOoo0(Landroidx/constraintlayout/widget/OooO0o$OooO00o;Lcom/ninja/engine/ooO0OOO0;Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;Landroid/util/SparseArray;)V

    .line 2
    .line 3
    .line 4
    instance-of p1, p2, Lcom/ninja/engine/oo000oO0;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    check-cast p2, Lcom/ninja/engine/oo000oO0;

    .line 9
    .line 10
    iget p1, p3, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OoooOoO:I

    .line 11
    .line 12
    const/4 p3, -0x1

    .line 13
    if-eq p1, p3, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oo000oO0;->o00OOO0(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public OooOooO(Lcom/ninja/engine/oO00oOO0;Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/ninja/engine/JH;->o000ooO(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo0o0(Lcom/ninja/engine/JH;II)V
    .locals 2

    .line 1
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-static {p3}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {p3}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, v0, p2, v1, p3}, Lcom/ninja/engine/JH;->o00oOoo(IIII)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/ninja/engine/JH;->o000oooO()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    invoke-virtual {p1}, Lcom/ninja/engine/JH;->o000ooo()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    invoke-virtual {p0, p2, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p1, 0x0

    .line 35
    invoke-virtual {p0, p1, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void
.end method

.method public onMeasure(II)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongCall"
        }
    .end annotation

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {p0, v0, p1, p2}, Landroidx/constraintlayout/helper/widget/Flow;->Oooo0o0(Lcom/ninja/engine/JH;II)V

    return-void
.end method

.method public setFirstHorizontalBias(F)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OO00O(F)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setFirstHorizontalStyle(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OO00o(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setFirstVerticalBias(F)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OO0(F)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setFirstVerticalStyle(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OO0O0(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setHorizontalAlign(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OO0O(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setHorizontalBias(F)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OO0OO(F)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setHorizontalGap(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OO0o0(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setHorizontalStyle(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OO0o(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setLastHorizontalBias(F)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OO0oO(F)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setLastHorizontalStyle(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OO0oo(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setLastVerticalBias(F)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->oo0O(F)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setLastVerticalStyle(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OO(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setMaxElementsWrap(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OOO00(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setOrientation(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OOO0(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setPadding(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/JH;->o00O00OO(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setPaddingBottom(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/JH;->o00O00Oo(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setPaddingLeft(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/JH;->o00O00o(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setPaddingRight(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/JH;->o00O00oO(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setPaddingTop(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/JH;->o00O0(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setVerticalAlign(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OOO0O(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setVerticalBias(F)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o0o0Oo(F)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setVerticalGap(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OOO(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setVerticalStyle(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OOOO0(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setWrapMode(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/helper/widget/Flow;->OooOooo:Lcom/ninja/engine/oo000oO0;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo000oO0;->o00OOOO(I)V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method
