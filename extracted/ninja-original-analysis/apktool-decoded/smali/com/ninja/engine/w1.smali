.class public Lcom/ninja/engine/w1;
.super Landroidx/cardview/widget/CardView;
.source "SourceFile"

# interfaces
.implements Landroid/widget/Checkable;
.implements Lcom/ninja/engine/cr;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/w1$OooO00o;,
        Lcom/ninja/engine/w1$OooO0O0;
    }
.end annotation


# static fields
.field public static final Oooo:I = 0x800055

.field public static final Oooo0:[I

.field public static final Oooo00O:[I

.field public static final Oooo00o:[I

.field public static final Oooo0O0:I

.field public static final Oooo0OO:Ljava/lang/String; = "MaterialCardView"

.field public static final Oooo0o:I = 0x800033

.field public static final Oooo0o0:Ljava/lang/String; = "androidx.cardview.widget.CardView"

.field public static final Oooo0oO:I = 0x800053

.field public static final Oooo0oo:I = 0x800035


# instance fields
.field public OooOoo:Z

.field public final OooOoo0:Lcom/ninja/engine/z1;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOooO:Z

.field public OooOooo:Z

.field public Oooo000:Lcom/ninja/engine/w1$OooO0O0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const v0, 0x101009f

    .line 2
    .line 3
    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/ninja/engine/w1;->Oooo00O:[I

    .line 9
    .line 10
    const v0, 0x10100a0

    .line 11
    .line 12
    .line 13
    filled-new-array {v0}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/ninja/engine/w1;->Oooo00o:[I

    .line 18
    .line 19
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->oO0OOOoo:I

    .line 20
    .line 21
    filled-new-array {v0}, [I

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/ninja/engine/w1;->Oooo0:[I

    .line 26
    .line 27
    sget v0, Lcom/ninja/engine/ak$OooOOO;->oO0OOo0:I

    .line 28
    .line 29
    sput v0, Lcom/ninja/engine/w1;->Oooo0O0:I

    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/w1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 2
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0ooo:I

    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/w1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 3
    sget v6, Lcom/ninja/engine/w1;->Oooo0O0:I

    invoke-static {p1, p2, p3, v6}, Lcom/ninja/engine/s5;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Landroidx/cardview/widget/CardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/ninja/engine/w1;->OooOooO:Z

    iput-boolean p1, p0, Lcom/ninja/engine/w1;->OooOooo:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/w1;->OooOoo:Z

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->oOOO00:[I

    new-array v5, p1, [I

    move-object v1, p2

    move v3, p3

    move v4, v6

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object p1

    new-instance v0, Lcom/ninja/engine/z1;

    invoke-direct {v0, p0, p2, p3, v6}, Lcom/ninja/engine/z1;-><init>(Lcom/ninja/engine/w1;Landroid/util/AttributeSet;II)V

    iput-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    invoke-super {p0}, Landroidx/cardview/widget/CardView;->getCardBackgroundColor()Landroid/content/res/ColorStateList;

    move-result-object p2

    invoke-virtual {v0, p2}, Lcom/ninja/engine/z1;->Oooo0o(Landroid/content/res/ColorStateList;)V

    invoke-super {p0}, Landroidx/cardview/widget/CardView;->getContentPaddingLeft()I

    move-result p2

    invoke-super {p0}, Landroidx/cardview/widget/CardView;->getContentPaddingTop()I

    move-result p3

    invoke-super {p0}, Landroidx/cardview/widget/CardView;->getContentPaddingRight()I

    move-result v1

    invoke-super {p0}, Landroidx/cardview/widget/CardView;->getContentPaddingBottom()I

    move-result v2

    invoke-virtual {v0, p2, p3, v1, v2}, Lcom/ninja/engine/z1;->Ooooo0o(IIII)V

    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->Oooo0O0(Landroid/content/res/TypedArray;)V

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public static synthetic OooO(Lcom/ninja/engine/w1;)F
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/cardview/widget/CardView;->getRadius()F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private getBoundsAsRectF()Landroid/graphics/RectF;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/ninja/engine/z1;->OooOO0o()Lcom/ninja/engine/j5;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method


# virtual methods
.method public OooO0oo(IIII)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/ninja/engine/z1;->Ooooo0o(IIII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOO0()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOO0O()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public OooOO0O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->Oooo000()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/w1;->OooOooo:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOOO0(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/cardview/widget/CardView;->OooO0oo(IIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public getCardBackgroundColor()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOOO0()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getCardForegroundColor()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOOO()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getCardViewRadius()F
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/w1;->OooO(Lcom/ninja/engine/w1;)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getCheckedIcon()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOOOO()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getCheckedIconGravity()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOOOo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getCheckedIconMargin()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOOo0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getCheckedIconSize()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOOo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getCheckedIconTint()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOOoo()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getContentPaddingBottom()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOoo()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 8
    .line 9
    return v0
.end method

.method public getContentPaddingLeft()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOoo()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroid/graphics/Rect;->left:I

    .line 8
    .line 9
    return v0
.end method

.method public getContentPaddingRight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOoo()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroid/graphics/Rect;->right:I

    .line 8
    .line 9
    return v0
.end method

.method public getContentPaddingTop()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOoo()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 8
    .line 9
    return v0
.end method

.method public getProgress()F
    .locals 1
    .annotation build Lcom/ninja/engine/oo000OO;
        from = 0.0
        to = 1.0
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOo0o()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getRadius()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOo0()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getRippleColor()Landroid/content/res/ColorStateList;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOo()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getShapeAppearanceModel()Lcom/ninja/engine/Iq;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOoO0()Lcom/ninja/engine/Iq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getStrokeColor()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOoO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getStrokeColorStateList()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOoOO()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getStrokeWidth()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOoo0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isChecked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/w1;->OooOooO:Z

    .line 2
    .line 3
    return v0
.end method

.method public onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->Oooooo0()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOO0o()Lcom/ninja/engine/j5;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p0, v0}, Lcom/ninja/engine/k5;->OooO0o(Landroid/view/View;Lcom/ninja/engine/j5;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onCreateDrawableState(I)[I
    .locals 1

    .line 1
    add-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onCreateDrawableState(I)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/w1;->OooOO0O()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/ninja/engine/w1;->Oooo00O:[I

    .line 14
    .line 15
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/w1;->isChecked()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    sget-object v0, Lcom/ninja/engine/w1;->Oooo00o:[I

    .line 25
    .line 26
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/w1;->OooOO0o()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    sget-object v0, Lcom/ninja/engine/w1;->Oooo0:[I

    .line 36
    .line 37
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 38
    .line 39
    .line 40
    :cond_2
    return-object p1
.end method

.method public onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1
    .param p1    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.cardview.widget.CardView"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/w1;->isChecked()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setChecked(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1
    .param p1    # Landroid/view/accessibility/AccessibilityNodeInfo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "androidx.cardview.widget.CardView"

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/w1;->OooOO0O()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->isClickable()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/w1;->isChecked()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onMeasure(II)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/cardview/widget/CardView;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/z1;->Oooo0OO(II)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/w1;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/w1;->OooOoo:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOooo()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Lcom/ninja/engine/z1;->Oooo0o0(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public setBackgroundInternal(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setCardBackgroundColor(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->Oooo0o(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setCardBackgroundColor(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->Oooo0o(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setCardElevation(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/cardview/widget/CardView;->setCardElevation(F)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/ninja/engine/z1;->OoooooO()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setCardForegroundColor(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->Oooo0oO(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setCheckable(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->Oooo0oo(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setChecked(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/w1;->OooOooO:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/w1;->toggle()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setCheckedIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooO0(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setCheckedIconGravity(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/z1;->OooOOOo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eq v0, p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooO0O(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public setCheckedIconMargin(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooO(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setCheckedIconMarginResource(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p1, v0, :cond_0

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooO(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public setCheckedIconResource(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1, p1}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooO0(Landroid/graphics/drawable/Drawable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setCheckedIconSize(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooOO0(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setCheckedIconSizeResource(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooOO0(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public setCheckedIconTint(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->o000oOoO(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setClickable(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setClickable(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/ninja/engine/z1;->Oooooo0()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public setDragged(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/w1;->OooOooo:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/ninja/engine/w1;->OooOooo:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/w1;->OooOO0()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public setMaxCardElevation(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/cardview/widget/CardView;->setMaxCardElevation(F)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/ninja/engine/z1;->o0OoOo0()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setOnCheckedChangeListener(Lcom/ninja/engine/w1$OooO0O0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/w1$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/w1;->Oooo000:Lcom/ninja/engine/w1$OooO0O0;

    .line 2
    .line 3
    return-void
.end method

.method public setPreventCornerOverlap(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/cardview/widget/CardView;->setPreventCornerOverlap(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/ninja/engine/z1;->o0OoOo0()V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/z1;->Oooooo()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setProgress(F)V
    .locals 1
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooOOo(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setRadius(F)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/cardview/widget/CardView;->setRadius(F)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooOOO(F)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setRippleColor(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooOo0(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setRippleColorResource(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOOoo;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1, p1}, Lcom/ninja/engine/o00o0o0O;->OooO00o(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooOo0(Landroid/content/res/ColorStateList;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setShapeAppearanceModel(Lcom/ninja/engine/Iq;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/w1;->getBoundsAsRectF()Landroid/graphics/RectF;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Iq;->OooOo0(Landroid/graphics/RectF;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooOoO(Lcom/ninja/engine/Iq;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setStrokeColor(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/w1;->setStrokeColor(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public setStrokeColor(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->OoooOoo(Landroid/content/res/ColorStateList;)V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public setStrokeWidth(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/z1;->Ooooo00(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setUseCompatPadding(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/cardview/widget/CardView;->setUseCompatPadding(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/ninja/engine/z1;->o0OoOo0()V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/z1;->Oooooo()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public toggle()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/w1;->OooOO0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/ninja/engine/w1;->OooOooO:Z

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    xor-int/2addr v0, v1

    .line 17
    iput-boolean v0, p0, Lcom/ninja/engine/w1;->OooOooO:Z

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/ninja/engine/w1;->OooOO0()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/ninja/engine/w1;->OooOoo0:Lcom/ninja/engine/z1;

    .line 26
    .line 27
    iget-boolean v2, p0, Lcom/ninja/engine/w1;->OooOooO:Z

    .line 28
    .line 29
    invoke-virtual {v0, v2, v1}, Lcom/ninja/engine/z1;->OoooO00(ZZ)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/ninja/engine/w1;->Oooo000:Lcom/ninja/engine/w1$OooO0O0;

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    iget-boolean v1, p0, Lcom/ninja/engine/w1;->OooOooO:Z

    .line 37
    .line 38
    invoke-interface {v0, p0, v1}, Lcom/ninja/engine/w1$OooO0O0;->OooO00o(Lcom/ninja/engine/w1;Z)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method
