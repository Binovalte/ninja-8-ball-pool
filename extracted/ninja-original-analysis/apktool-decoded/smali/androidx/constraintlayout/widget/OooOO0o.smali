.class public Landroidx/constraintlayout/widget/OooOO0o;
.super Landroid/view/View;
.source "SourceFile"

# interfaces
.implements Landroidx/constraintlayout/widget/OooOOO0$OooO00o;


# instance fields
.field public OooOOoo:I

.field public OooOo0:I

.field public OooOo00:Z

.field public OooOo0O:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    const/4 p1, -0x1

    iput p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOOoo:I

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo00:Z

    iput p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0O:Z

    const/16 p1, 0x8

    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/OooOO0o;->OooO0OO(Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, -0x1

    iput p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOOoo:I

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo00:Z

    iput p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0O:Z

    const/16 p1, 0x8

    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p0, p2}, Landroidx/constraintlayout/widget/OooOO0o;->OooO0OO(Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, -0x1

    iput p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOOoo:I

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo00:Z

    iput p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0O:Z

    const/16 p1, 0x8

    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p0, p2}, Landroidx/constraintlayout/widget/OooOO0o;->OooO0OO(Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, -0x1

    iput p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOOoo:I

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo00:Z

    iput p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0O:Z

    const/16 p1, 0x8

    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p0, p2}, Landroidx/constraintlayout/widget/OooOO0o;->OooO0OO(Landroid/util/AttributeSet;)V

    return-void
.end method


# virtual methods
.method public OooO00o(III)V
    .locals 4

    .line 1
    invoke-virtual {p0, p2}, Landroidx/constraintlayout/widget/OooOO0o;->setGuidelineBegin(I)V

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p1

    if-gtz p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p3

    instance-of p3, p3, Lcom/ninja/engine/m7;

    if-eqz p3, :cond_6

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p3

    check-cast p3, Lcom/ninja/engine/m7;

    invoke-virtual {p3}, Lcom/ninja/engine/m7;->getCurrentState()I

    move-result v0

    iget v1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0:I

    if-eqz v1, :cond_1

    move v0, v1

    :cond_1
    iget-boolean v1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo00:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    iget-boolean v1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0O:Z

    if-eqz v1, :cond_3

    invoke-virtual {p3}, Lcom/ninja/engine/m7;->getConstraintSetIds()[I

    move-result-object v1

    :goto_0
    array-length v3, v1

    if-ge v2, v3, :cond_3

    aget v3, v1, v2

    if-eq v3, v0, :cond_2

    invoke-virtual {p0, p2, p1, p3, v3}, Landroidx/constraintlayout/widget/OooOO0o;->OooO0O0(IILcom/ninja/engine/m7;I)V

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p3, v0}, Lcom/ninja/engine/m7;->oo000o(I)Landroidx/constraintlayout/widget/OooO0o;

    move-result-object v1

    invoke-virtual {v1, p1, p2}, Landroidx/constraintlayout/widget/OooO0o;->o0000o0o(II)V

    const/16 p1, 0x3e8

    invoke-virtual {p3, v0, v1, p1}, Lcom/ninja/engine/m7;->o000Ooo(ILandroidx/constraintlayout/widget/OooO0o;I)V

    goto :goto_2

    :cond_4
    iget-boolean v1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0O:Z

    if-eqz v1, :cond_5

    invoke-virtual {p3}, Lcom/ninja/engine/m7;->getConstraintSetIds()[I

    move-result-object v0

    :goto_1
    array-length v1, v0

    if-ge v2, v1, :cond_6

    aget v1, v0, v2

    invoke-virtual {p0, p2, p1, p3, v1}, Landroidx/constraintlayout/widget/OooOO0o;->OooO0O0(IILcom/ninja/engine/m7;I)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_5
    invoke-virtual {p0, p2, p1, p3, v0}, Landroidx/constraintlayout/widget/OooOO0o;->OooO0O0(IILcom/ninja/engine/m7;I)V

    :cond_6
    :goto_2
    return-void
.end method

.method public final OooO0O0(IILcom/ninja/engine/m7;I)V
    .locals 1

    .line 1
    invoke-virtual {p3, p4}, Lcom/ninja/engine/m7;->o000000o(I)Landroidx/constraintlayout/widget/OooO0o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2, p1}, Landroidx/constraintlayout/widget/OooO0o;->o0000o0o(II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p3, p4, v0}, Lcom/ninja/engine/m7;->o000O0o(ILandroidx/constraintlayout/widget/OooO0o;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final OooO0OO(Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_5

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v1, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00Oo0o0:[I

    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_4

    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v2

    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0oOO:I

    if-ne v2, v3, :cond_0

    iget v3, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOOoo:I

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOOoo:I

    goto :goto_1

    :cond_0
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00Oo0o:I

    if-ne v2, v3, :cond_1

    iget-boolean v3, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo00:Z

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    iput-boolean v2, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo00:Z

    goto :goto_1

    :cond_1
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00Oo0oo:I

    if-ne v2, v3, :cond_2

    iget v3, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0:I

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v2

    iput v2, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0:I

    goto :goto_1

    :cond_2
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o00Oo0oO:I

    if-ne v2, v3, :cond_3

    iget-boolean v3, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0O:Z

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    iput-boolean v2, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0O:Z

    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_4
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_5
    iget p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOOoo:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_6

    invoke-static {}, Landroidx/constraintlayout/widget/ConstraintLayout;->getSharedValues()Landroidx/constraintlayout/widget/OooOOO0;

    move-result-object p1

    iget v0, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOOoo:I

    invoke-virtual {p1, v0, p0}, Landroidx/constraintlayout/widget/OooOOO0;->OooO00o(ILandroidx/constraintlayout/widget/OooOOO0$OooO00o;)V

    :cond_6
    return-void
.end method

.method public OooO0Oo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo00:Z

    return v0
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 0
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingSuperCall"
        }
    .end annotation

    return-void
.end method

.method public getApplyToConstraintSetId()I
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0:I

    return v0
.end method

.method public getAttributeId()I
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOOoo:I

    return v0
.end method

.method public onMeasure(II)V
    .locals 0

    const/4 p1, 0x0

    invoke-virtual {p0, p1, p1}, Landroid/view/View;->setMeasuredDimension(II)V

    return-void
.end method

.method public setAnimateChange(Z)V
    .locals 0

    iput-boolean p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo00:Z

    return-void
.end method

.method public setApplyToConstraintSetId(I)V
    .locals 0

    iput p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOo0:I

    return-void
.end method

.method public setAttributeId(I)V
    .locals 3

    invoke-static {}, Landroidx/constraintlayout/widget/ConstraintLayout;->getSharedValues()Landroidx/constraintlayout/widget/OooOOO0;

    move-result-object v0

    iget v1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOOoo:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_0

    invoke-virtual {v0, v1, p0}, Landroidx/constraintlayout/widget/OooOOO0;->OooO0o0(ILandroidx/constraintlayout/widget/OooOOO0$OooO00o;)V

    :cond_0
    iput p1, p0, Landroidx/constraintlayout/widget/OooOO0o;->OooOOoo:I

    if-eq p1, v2, :cond_1

    invoke-virtual {v0, p1, p0}, Landroidx/constraintlayout/widget/OooOOO0;->OooO00o(ILandroidx/constraintlayout/widget/OooOOO0$OooO00o;)V

    :cond_1
    return-void
.end method

.method public setGuidelineBegin(I)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooO00o:I

    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public setGuidelineEnd(I)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooO0O0:I

    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public setGuidelinePercent(F)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;

    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$OooO0O0;->OooO0OO:F

    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public setVisibility(I)V
    .locals 0

    return-void
.end method
