.class public Lcom/ninja/engine/Lt;
.super Lcom/ninja/engine/o0OO0o00;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Lt$OooO0O0;,
        Lcom/ninja/engine/Lt$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/o0OO0o00<",
        "Lcom/ninja/engine/Lt;",
        "Lcom/ninja/engine/Lt$OooO00o;",
        "Lcom/ninja/engine/Lt$OooO0O0;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/Lt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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

    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/Lt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0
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

    const p3, 0x1010024

    filled-new-array {p3}, [I

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p3

    if-eqz p3, :cond_0

    const/4 p3, 0x0

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/Lt;->setValue(F)V

    :cond_0
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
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

.method public getValue()F
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO0o00;->getValues()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/lang/Float;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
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

.method public ooOO()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Lt;->getActiveThumbIndex()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    return v2

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0OO0o00;->setActiveThumbIndex(I)V

    .line 12
    .line 13
    .line 14
    return v2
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

.method public setValue(F)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x1

    .line 6
    new-array v0, v0, [Ljava/lang/Float;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aput-object p1, v0, v1

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0OO0o00;->setValues([Ljava/lang/Float;)V

    .line 12
    .line 13
    .line 14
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
