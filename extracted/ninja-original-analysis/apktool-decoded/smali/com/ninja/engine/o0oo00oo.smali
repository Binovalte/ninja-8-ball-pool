.class public Lcom/ninja/engine/o0oo00oo;
.super Lcom/ninja/engine/oo00OOO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0oo00oo$OooO0o;,
        Lcom/ninja/engine/o0oo00oo$OooO0OO;,
        Lcom/ninja/engine/o0oo00oo$OooO0o0;,
        Lcom/ninja/engine/o0oo00oo$OooO0Oo;
    }
.end annotation


# static fields
.field public static final OooOoo:I


# instance fields
.field public OooOo:I
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation
.end field

.field public OooOo0o:I
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation
.end field

.field public final OooOoO:Lcom/ninja/engine/o0oOoooO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0oOoooO<",
            "Lcom/google/android/material/chip/Chip;",
            ">;"
        }
    .end annotation
.end field

.field public OooOoO0:Lcom/ninja/engine/o0oo00oo$OooO0o0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooOoOO:I

.field public final OooOoo0:Lcom/ninja/engine/o0oo00oo$OooO0o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOOO;->oO0OOoO:I

    .line 2
    .line 3
    sput v0, Lcom/ninja/engine/o0oo00oo;->OooOoo:I

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/o0oo00oo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 2
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o00:I

    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/o0oo00oo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 8

    .line 3
    sget v4, Lcom/ninja/engine/o0oo00oo;->OooOoo:I

    invoke-static {p1, p2, p3, v4}, Lcom/ninja/engine/s5;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/oo00OOO0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p1, Lcom/ninja/engine/o0oOoooO;

    invoke-direct {p1}, Lcom/ninja/engine/o0oOoooO;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO:Lcom/ninja/engine/o0oOoooO;

    new-instance v6, Lcom/ninja/engine/o0oo00oo$OooO0o;

    const/4 v0, 0x0

    invoke-direct {v6, p0, v0}, Lcom/ninja/engine/o0oo00oo$OooO0o;-><init>(Lcom/ninja/engine/o0oo00oo;Lcom/ninja/engine/o0oo00oo$OooO00o;)V

    iput-object v6, p0, Lcom/ninja/engine/o0oo00oo;->OooOoo0:Lcom/ninja/engine/o0oo00oo$OooO0o;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->o0O0Oo0O:[I

    const/4 v7, 0x0

    new-array v5, v7, [I

    move-object v1, p2

    move v3, p3

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object p2

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0Oo:I

    invoke-virtual {p2, p3, v7}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p3

    sget v0, Lcom/ninja/engine/ak$OooOOOO;->o0O0Oooo:I

    invoke-virtual {p2, v0, p3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0oo00oo;->setChipSpacingHorizontal(I)V

    sget v0, Lcom/ninja/engine/ak$OooOOOO;->o0O0OoO0:I

    invoke-virtual {p2, v0, p3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/ninja/engine/o0oo00oo;->setChipSpacingVertical(I)V

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0OoO:I

    invoke-virtual {p2, p3, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    invoke-virtual {p0, p3}, Lcom/ninja/engine/o0oo00oo;->setSingleLine(Z)V

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0OoOo:I

    invoke-virtual {p2, p3, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    invoke-virtual {p0, p3}, Lcom/ninja/engine/o0oo00oo;->setSingleSelection(Z)V

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oo0OOoo:I

    invoke-virtual {p2, p3, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    invoke-virtual {p0, p3}, Lcom/ninja/engine/o0oo00oo;->setSelectionRequired(Z)V

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O0Oo0o:I

    const/4 v0, -0x1

    invoke-virtual {p2, p3, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p3

    iput p3, p0, Lcom/ninja/engine/o0oo00oo;->OooOoOO:I

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    new-instance p2, Lcom/ninja/engine/o0oo00oo$OooO00o;

    invoke-direct {p2, p0}, Lcom/ninja/engine/o0oo00oo$OooO00o;-><init>(Lcom/ninja/engine/o0oo00oo;)V

    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0oOoooO;->OooOOOo(Lcom/ninja/engine/o0oOoooO$OooO0O0;)V

    invoke-super {p0, v6}, Landroid/view/ViewGroup;->setOnHierarchyChangeListener(Landroid/view/ViewGroup$OnHierarchyChangeListener;)V

    const/4 p1, 0x1

    invoke-static {p0, p1}, Lcom/ninja/engine/jG;->o000o0O(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic OooO0o(Lcom/ninja/engine/o0oo00oo;)Lcom/ninja/engine/o0oOoooO;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO:Lcom/ninja/engine/o0oOoooO;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/o0oo00oo;)Lcom/ninja/engine/o0oo00oo$OooO0o0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO0:Lcom/ninja/engine/o0oo00oo$OooO0o0;

    .line 2
    .line 3
    return-object p0
.end method

.method private getVisibleChipCount()I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v0, v2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    instance-of v2, v2, Lcom/google/android/material/chip/Chip;

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0oo00oo;->OooOO0(I)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return v1
.end method


# virtual methods
.method public OooO(Landroid/view/View;)I
    .locals 5
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/google/android/material/chip/Chip;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-ge v0, v3, :cond_3

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    instance-of v4, v3, Lcom/google/android/material/chip/Chip;

    .line 20
    .line 21
    if-eqz v4, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0oo00oo;->OooOO0(I)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_2

    .line 28
    .line 29
    check-cast v3, Lcom/google/android/material/chip/Chip;

    .line 30
    .line 31
    if-ne v3, p1, :cond_1

    .line 32
    .line 33
    return v2

    .line 34
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    return v1
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oo00OOO0;->OooO0OO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public OooO0oO(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO:Lcom/ninja/engine/o0oOoooO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0oOoooO;->OooO0o(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0oo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO:Lcom/ninja/engine/o0oOoooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0oOoooO;->OooO0oo()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOO0(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method

.method public OooOO0O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO:Lcom/ninja/engine/o0oOoooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0oOoooO;->OooOO0o()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO:Lcom/ninja/engine/o0oOoooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0oOoooO;->OooOOO0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    instance-of p1, p1, Lcom/ninja/engine/o0oo00oo$OooO0OO;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method

.method public generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oo00oo$OooO0OO;

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-direct {v0, v1, v1}, Lcom/ninja/engine/o0oo00oo$OooO0OO;-><init>(II)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oo00oo$OooO0OO;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/o0oo00oo$OooO0OO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0
.end method

.method public generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 2
    new-instance v0, Lcom/ninja/engine/o0oo00oo$OooO0OO;

    invoke-direct {v0, p1}, Lcom/ninja/engine/o0oo00oo$OooO0OO;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public getCheckedChipId()I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOOOoO;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO:Lcom/ninja/engine/o0oOoooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0oOoooO;->OooOO0O()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getCheckedChipIds()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO:Lcom/ninja/engine/o0oOoooO;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0oOoooO;->OooOO0(Landroid/view/ViewGroup;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getChipSpacingHorizontal()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOo0o:I

    .line 2
    .line 3
    return v0
.end method

.method public getChipSpacingVertical()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOo:I

    .line 2
    .line 3
    return v0
.end method

.method public onFinishInflate()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOoOO:I

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO:Lcom/ninja/engine/o0oOoooO;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/ninja/engine/o0oOoooO;->OooO0o(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 4
    .param p1    # Landroid/view/accessibility/AccessibilityNodeInfo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/ninja/engine/o0000OOO;->o000oooO(Landroid/view/accessibility/AccessibilityNodeInfo;)Lcom/ninja/engine/o0000OOO;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0}, Lcom/ninja/engine/o0oo00oo;->OooO0OO()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/ninja/engine/o0oo00oo;->getVisibleChipCount()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, -0x1

    .line 20
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/oo00OOO0;->getRowCount()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {p0}, Lcom/ninja/engine/o0oo00oo;->OooOO0o()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/4 v2, 0x2

    .line 33
    :goto_1
    const/4 v3, 0x0

    .line 34
    invoke-static {v1, v0, v3, v2}, Lcom/ninja/engine/o0000OOO$OooO0o;->OooO0oo(IIZI)Lcom/ninja/engine/o0000OOO$OooO0o;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o0000oo0(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public setChipSpacing(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oo00oo;->setChipSpacingHorizontal(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oo00oo;->setChipSpacingVertical(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setChipSpacingHorizontal(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOo0o:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/ninja/engine/o0oo00oo;->OooOo0o:I

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo00OOO0;->setItemSpacing(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setChipSpacingHorizontalResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oo00oo;->setChipSpacingHorizontal(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setChipSpacingResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oo00oo;->setChipSpacing(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setChipSpacingVertical(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOo:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/ninja/engine/o0oo00oo;->OooOo:I

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo00OOO0;->setLineSpacing(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setChipSpacingVerticalResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oo00oo;->setChipSpacingVertical(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setDividerDrawableHorizontal(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setDividerDrawableVertical(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setFlexWrap(I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setOnCheckedChangeListener(Lcom/ninja/engine/o0oo00oo$OooO0Oo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0oo00oo$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oo00oo;->setOnCheckedStateChangeListener(Lcom/ninja/engine/o0oo00oo$OooO0o0;)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0oo00oo$OooO0O0;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/o0oo00oo$OooO0O0;-><init>(Lcom/ninja/engine/o0oo00oo;Lcom/ninja/engine/o0oo00oo$OooO0Oo;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0oo00oo;->setOnCheckedStateChangeListener(Lcom/ninja/engine/o0oo00oo$OooO0o0;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setOnCheckedStateChangeListener(Lcom/ninja/engine/o0oo00oo$OooO0o0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0oo00oo$OooO0o0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO0:Lcom/ninja/engine/o0oo00oo$OooO0o0;

    .line 2
    .line 3
    return-void
.end method

.method public setOnHierarchyChangeListener(Landroid/view/ViewGroup$OnHierarchyChangeListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOoo0:Lcom/ninja/engine/o0oo00oo$OooO0o;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/o0oo00oo$OooO0o;->OooO00o(Lcom/ninja/engine/o0oo00oo$OooO0o;Landroid/view/ViewGroup$OnHierarchyChangeListener;)Landroid/view/ViewGroup$OnHierarchyChangeListener;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSelectionRequired(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO:Lcom/ninja/engine/o0oOoooO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0oOoooO;->OooOOo0(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setShowDividerHorizontal(I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setShowDividerVertical(I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setSingleLine(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0OOooO;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oo00oo;->setSingleLine(Z)V

    return-void
.end method

.method public setSingleLine(Z)V
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/ninja/engine/oo00OOO0;->setSingleLine(Z)V

    return-void
.end method

.method public setSingleSelection(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0OOooO;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oo00oo;->setSingleSelection(Z)V

    return-void
.end method

.method public setSingleSelection(Z)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo;->OooOoO:Lcom/ninja/engine/o0oOoooO;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0oOoooO;->OooOOo(Z)V

    return-void
.end method
