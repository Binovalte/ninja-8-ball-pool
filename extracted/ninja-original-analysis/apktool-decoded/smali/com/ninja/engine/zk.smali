.class public Lcom/ninja/engine/zk;
.super Lcom/ninja/engine/o0OO0o00;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/zk$OooO0Oo;,
        Lcom/ninja/engine/zk$OooO0OO;,
        Lcom/ninja/engine/zk$OooO0O0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/o0OO0o00<",
        "Lcom/ninja/engine/zk;",
        "Lcom/ninja/engine/zk$OooO0O0;",
        "Lcom/ninja/engine/zk$OooO0OO;",
        ">;"
    }
.end annotation


# instance fields
.field public o0000oOO:F

.field public o0000oOo:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/zk;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->oO00Oo0o:I

    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/zk;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/o0OO0o00;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->oOoOo00:[I

    sget v4, Lcom/ninja/engine/o0OO0o00;->o0000OOO:I

    const/4 v6, 0x0

    new-array v5, v6, [I

    move-object v0, p1

    move-object v1, p2

    move v3, p3

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOoOo0:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_0

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOoOo0:I

    invoke-virtual {p1, p2, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3, p2}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    move-result-object p2

    invoke-static {p2}, Lcom/ninja/engine/zk;->o00000oo(Landroid/content/res/TypedArray;)Ljava/util/List;

    move-result-object p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/zk;->setValues(Ljava/util/List;)V

    :cond_0
    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOoOo00O:I

    const/4 p3, 0x0

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/ninja/engine/zk;->o0000oOO:F

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public static o00000oo(Landroid/content/res/TypedArray;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/TypedArray;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->length()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_0

    .line 12
    .line 13
    const/high16 v2, -0x40800000    # -1.0f

    .line 14
    .line 15
    invoke-virtual {p0, v1, v2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-object v0
.end method


# virtual methods
.method public bridge synthetic OooO(Lcom/ninja/engine/o0OO0O0O;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0OO0O0O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->OooO(Lcom/ninja/engine/o0OO0O0O;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic OooO0oo(Lcom/ninja/engine/o0OO0O0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0OO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->OooO0oo(Lcom/ninja/engine/o0OO0O0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic OooOOOo()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->OooOOOo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic OooOOo0()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->OooOOo0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic Oooo0oo()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->Oooo0oo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic OoooOOo()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->OoooOOo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic dispatchHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 0
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->dispatchHoverEvent(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 0
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getAccessibilityClassName()Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getActiveThumbIndex()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getActiveThumbIndex()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getFocusedThumbIndex()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getFocusedThumbIndex()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getHaloRadius()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getHaloRadius()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getHaloTintList()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getHaloTintList()Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getLabelBehavior()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getLabelBehavior()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getMinSeparation()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/zk;->o0000oOO:F

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic getStepSize()F
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getStepSize()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getThumbElevation()F
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getThumbElevation()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getThumbHeight()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getThumbHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getThumbRadius()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getThumbRadius()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getThumbStrokeColor()Landroid/content/res/ColorStateList;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getThumbStrokeColor()Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getThumbStrokeWidth()F
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getThumbStrokeWidth()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getThumbTintList()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getThumbTintList()Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getThumbTrackGapSize()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getThumbTrackGapSize()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getThumbWidth()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getThumbWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getTickActiveRadius()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTickActiveRadius()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getTickActiveTintList()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTickActiveTintList()Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getTickInactiveRadius()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTickInactiveRadius()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getTickInactiveTintList()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTickInactiveTintList()Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getTickTintList()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTickTintList()Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getTrackActiveTintList()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTrackActiveTintList()Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getTrackHeight()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTrackHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getTrackInactiveTintList()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTrackInactiveTintList()Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getTrackInsideCornerSize()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTrackInsideCornerSize()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getTrackSidePadding()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTrackSidePadding()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getTrackStopIndicatorSize()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTrackStopIndicatorSize()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getTrackTintList()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTrackTintList()Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getTrackWidth()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getTrackWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getValueFrom()F
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getValueFrom()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic getValueTo()F
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getValueTo()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getValues()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->getValues()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o00Ooo(Lcom/ninja/engine/o0OO0O0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0OO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->o00Ooo(Lcom/ninja/engine/o0OO0O0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic o00o0O(Lcom/ninja/engine/o0OO0O0O;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0OO0O0O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->o00o0O(Lcom/ninja/engine/o0OO0O0O;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 0
    .param p2    # Landroid/view/KeyEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OO0o00;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 0
    .param p2    # Landroid/view/KeyEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OO0o00;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1
    .param p1    # Landroid/os/Parcelable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/zk$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/AbsSavedState;->getSuperState()Landroid/os/Parcelable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-super {p0, v0}, Lcom/ninja/engine/o0OO0o00;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Lcom/ninja/engine/zk$OooO0Oo;->OooO00o(Lcom/ninja/engine/zk$OooO0Oo;)F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/ninja/engine/zk;->o0000oOO:F

    .line 15
    .line 16
    invoke-static {p1}, Lcom/ninja/engine/zk$OooO0Oo;->OooO0oO(Lcom/ninja/engine/zk$OooO0Oo;)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iput p1, p0, Lcom/ninja/engine/zk;->o0000oOo:I

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setSeparationUnit(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OO0o00;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/ninja/engine/zk$OooO0Oo;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Lcom/ninja/engine/zk$OooO0Oo;-><init>(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lcom/ninja/engine/zk;->o0000oOO:F

    .line 11
    .line 12
    invoke-static {v1, v0}, Lcom/ninja/engine/zk$OooO0Oo;->OooO0O0(Lcom/ninja/engine/zk$OooO0Oo;F)F

    .line 13
    .line 14
    .line 15
    iget v0, p0, Lcom/ninja/engine/zk;->o0000oOo:I

    .line 16
    .line 17
    invoke-static {v1, v0}, Lcom/ninja/engine/zk$OooO0Oo;->OooO0oo(Lcom/ninja/engine/zk$OooO0Oo;I)I

    .line 18
    .line 19
    .line 20
    return-object v1
.end method

.method public bridge synthetic onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 0
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public setCustomThumbDrawable(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setCustomThumbDrawable(I)V

    return-void
.end method

.method public setCustomThumbDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setCustomThumbDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public varargs setCustomThumbDrawablesForValues([I)V
    .locals 0
    .param p1    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation

        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setCustomThumbDrawablesForValues([I)V

    return-void
.end method

.method public varargs setCustomThumbDrawablesForValues([Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # [Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setCustomThumbDrawablesForValues([Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public bridge synthetic setEnabled(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setEnabled(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setFocusedThumbIndex(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setFocusedThumbIndex(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setHaloRadius(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation

        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setHaloRadius(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setHaloRadiusResource(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setHaloRadiusResource(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setHaloTintList(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setHaloTintList(Landroid/content/res/ColorStateList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setLabelBehavior(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setLabelBehavior(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setLabelFormatter(Lcom/ninja/engine/O000OO0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/O000OO0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setLabelFormatter(Lcom/ninja/engine/O000OO0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setMinSeparation(F)V
    .locals 0
    .param p1    # F
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/zk;->o0000oOO:F

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput p1, p0, Lcom/ninja/engine/zk;->o0000oOo:I

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setSeparationUnit(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setMinSeparationValue(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/zk;->o0000oOO:F

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput p1, p0, Lcom/ninja/engine/zk;->o0000oOo:I

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setSeparationUnit(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public bridge synthetic setStepSize(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setStepSize(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbElevation(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbElevation(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbElevationResource(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbElevationResource(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbHeight(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation

        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbHeight(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbHeightResource(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbHeightResource(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbRadius(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation

        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbRadius(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbRadiusResource(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbRadiusResource(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbStrokeColor(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbStrokeColor(Landroid/content/res/ColorStateList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbStrokeColorResource(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOOoo;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbStrokeColorResource(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbStrokeWidth(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbStrokeWidth(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbStrokeWidthResource(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbStrokeWidthResource(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbTintList(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbTintList(Landroid/content/res/ColorStateList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbTrackGapSize(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbTrackGapSize(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbWidth(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation

        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbWidth(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setThumbWidthResource(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setThumbWidthResource(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setTickActiveRadius(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation

        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setTickActiveRadius(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setTickActiveTintList(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setTickActiveTintList(Landroid/content/res/ColorStateList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setTickInactiveRadius(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation

        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setTickInactiveRadius(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setTickInactiveTintList(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setTickInactiveTintList(Landroid/content/res/ColorStateList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setTickTintList(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setTickTintList(Landroid/content/res/ColorStateList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setTickVisible(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setTickVisible(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setTrackActiveTintList(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setTrackActiveTintList(Landroid/content/res/ColorStateList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setTrackHeight(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation

        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setTrackHeight(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setTrackInactiveTintList(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setTrackInactiveTintList(Landroid/content/res/ColorStateList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setTrackInsideCornerSize(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setTrackInsideCornerSize(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setTrackStopIndicatorSize(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setTrackStopIndicatorSize(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setTrackTintList(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setTrackTintList(Landroid/content/res/ColorStateList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setValueFrom(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setValueFrom(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setValueTo(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setValueTo(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setValues(Ljava/util/List;)V
    .locals 0
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setValues(Ljava/util/List;)V

    return-void
.end method

.method public varargs setValues([Ljava/lang/Float;)V
    .locals 0
    .param p1    # [Ljava/lang/Float;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OO0o00;->setValues([Ljava/lang/Float;)V

    return-void
.end method
