.class public abstract Lcom/ninja/engine/c9;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/c9$OooO0o0;,
        Lcom/ninja/engine/c9$OooO0OO;,
        Lcom/ninja/engine/c9$OooO0Oo;,
        Lcom/ninja/engine/c9$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOoO:I = 0x0

.field public static final OooOoO0:I = -0x1

.field public static final OooOoOO:I = 0x1

.field public static final OooOoo:I = 0x1

.field public static final OooOoo0:I = 0x2


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/Z8;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOo:Lcom/ninja/engine/c9$OooO0OO;

.field public final OooOo0:Lcom/ninja/engine/b9;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/a9;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOo0O:Landroid/view/MenuInflater;

.field public OooOo0o:Lcom/ninja/engine/c9$OooO0Oo;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 7
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    invoke-static {p1, p2, p3, p4}, Lcom/ninja/engine/s5;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p1, Lcom/ninja/engine/b9;

    invoke-direct {p1}, Lcom/ninja/engine/b9;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/c9;->OooOo0:Lcom/ninja/engine/b9;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->oOOoOoo0:[I

    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0oO:I

    sget v1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0Oo:I

    filled-new-array {v0, v1}, [I

    move-result-object v5

    move-object v0, v6

    move-object v1, p2

    move v3, p3

    move v4, p4

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Ry;->OooOO0o(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Lcom/ninja/engine/Sz;

    move-result-object v0

    new-instance v1, Lcom/ninja/engine/Z8;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {p0}, Lcom/ninja/engine/c9;->getMaxItemCount()I

    move-result v3

    invoke-direct {v1, v6, v2, v3}, Lcom/ninja/engine/Z8;-><init>(Landroid/content/Context;Ljava/lang/Class;I)V

    iput-object v1, p0, Lcom/ninja/engine/c9;->OooOOoo:Lcom/ninja/engine/Z8;

    invoke-virtual {p0, v6}, Lcom/ninja/engine/c9;->OooO0OO(Landroid/content/Context;)Lcom/ninja/engine/a9;

    move-result-object v2

    iput-object v2, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    invoke-virtual {p1, v2}, Lcom/ninja/engine/b9;->OooO0OO(Lcom/ninja/engine/a9;)V

    const/4 v3, 0x1

    invoke-virtual {p1, v3}, Lcom/ninja/engine/b9;->OooO00o(I)V

    invoke-virtual {v2, p1}, Lcom/ninja/engine/a9;->setPresenter(Lcom/ninja/engine/b9;)V

    invoke-virtual {v1, p1}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0O0(Landroidx/appcompat/view/menu/OooOO0;)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {p1, v4, v1}, Lcom/ninja/engine/b9;->OooO(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;)V

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0:I

    invoke-virtual {v0, p1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p1

    if-eqz p1, :cond_0

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0:I

    invoke-virtual {v0, p1}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    :goto_0
    invoke-virtual {v2, p1}, Lcom/ninja/engine/a9;->setIconTintList(Landroid/content/res/ColorStateList;)V

    goto :goto_1

    :cond_0
    const p1, 0x1010038

    invoke-virtual {v2, p1}, Lcom/ninja/engine/a9;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    goto :goto_0

    :goto_1
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo00o:I

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    sget v5, Lcom/ninja/engine/ak$OooO0o;->oO0OO:I

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v4

    invoke-virtual {v0, p1, v4}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setItemIconSize(I)V

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0oO:I

    invoke-virtual {v0, p1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p1

    const/4 v4, 0x0

    if-eqz p1, :cond_1

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0oO:I

    invoke-virtual {v0, p1, v4}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setItemTextAppearanceInactive(I)V

    :cond_1
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0Oo:I

    invoke-virtual {v0, p1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p1

    if-eqz p1, :cond_2

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0Oo:I

    invoke-virtual {v0, p1, v4}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setItemTextAppearanceActive(I)V

    :cond_2
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0o:I

    invoke-virtual {v0, p1, v3}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setItemTextAppearanceActiveBoldEnabled(Z)V

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0oo:I

    invoke-virtual {v0, p1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p1

    if-eqz p1, :cond_3

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0oo:I

    invoke-virtual {v0, p1}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setItemTextColor(Landroid/content/res/ColorStateList;)V

    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/oOOOoOOo;->OooO0oO(Landroid/graphics/drawable/Drawable;)Landroid/content/res/ColorStateList;

    move-result-object v5

    if-eqz p1, :cond_4

    if-eqz v5, :cond_6

    :cond_4
    invoke-static {v6, p2, p3, p4}, Lcom/ninja/engine/Iq;->OooO0o0(Landroid/content/Context;Landroid/util/AttributeSet;II)Lcom/ninja/engine/Iq$OooO0O0;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    move-result-object p1

    new-instance p2, Lcom/ninja/engine/j5;

    invoke-direct {p2, p1}, Lcom/ninja/engine/j5;-><init>(Lcom/ninja/engine/Iq;)V

    if-eqz v5, :cond_5

    invoke-virtual {p2, v5}, Lcom/ninja/engine/j5;->o00o0O(Landroid/content/res/ColorStateList;)V

    :cond_5
    invoke-virtual {p2, v6}, Lcom/ninja/engine/j5;->OoooOoo(Landroid/content/Context;)V

    invoke-static {p0, p2}, Lcom/ninja/engine/jG;->o000OoOo(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V

    :cond_6
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0O:I

    invoke-virtual {v0, p1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p1

    if-eqz p1, :cond_7

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0O:I

    invoke-virtual {v0, p1, v4}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setItemPaddingTop(I)V

    :cond_7
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0O0:I

    invoke-virtual {v0, p1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p1

    if-eqz p1, :cond_8

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0O0:I

    invoke-virtual {v0, p1, v4}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setItemPaddingBottom(I)V

    :cond_8
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoOoo:I

    invoke-virtual {v0, p1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p1

    if-eqz p1, :cond_9

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoOoo:I

    invoke-virtual {v0, p1, v4}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setActiveIndicatorLabelPadding(I)V

    :cond_9
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo000:I

    invoke-virtual {v0, p1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p1

    if-eqz p1, :cond_a

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo000:I

    invoke-virtual {v0, p1, v4}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result p1

    int-to-float p1, p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setElevation(F)V

    :cond_a
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoOooO:I

    invoke-static {v6, v0, p1}, Lcom/ninja/engine/i5;->OooO0O0(Landroid/content/Context;Lcom/ninja/engine/Sz;I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    invoke-static {p2, p1}, Lcom/ninja/engine/oOOOOoO;->OooOOOO(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;)V

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo:I

    const/4 p2, -0x1

    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/Sz;->OooOOOo(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setLabelVisibilityMode(I)V

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo00O:I

    invoke-virtual {v0, p1, v4}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result p1

    if-eqz p1, :cond_b

    invoke-virtual {v2, p1}, Lcom/ninja/engine/a9;->setItemBackgroundRes(I)V

    goto :goto_2

    :cond_b
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo0OO:I

    invoke-static {v6, v0, p1}, Lcom/ninja/engine/i5;->OooO0O0(Landroid/content/Context;Lcom/ninja/engine/Sz;I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setItemRippleColor(Landroid/content/res/ColorStateList;)V

    :goto_2
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOoo00:I

    invoke-virtual {v0, p1, v4}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result p1

    if-eqz p1, :cond_c

    invoke-virtual {p0, v3}, Lcom/ninja/engine/c9;->setItemActiveIndicatorEnabled(Z)V

    sget-object p2, Lcom/ninja/engine/ak$OooOOOO;->oOOoOo0O:[I

    invoke-virtual {v6, p1, p2}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOOoOo:I

    invoke-virtual {p1, p2, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/c9;->setItemActiveIndicatorWidth(I)V

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOOoOo0o:I

    invoke-virtual {p1, p2, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/c9;->setItemActiveIndicatorHeight(I)V

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOOoOoO:I

    invoke-virtual {p1, p2, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/c9;->setItemActiveIndicatorMarginHorizontal(I)V

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOOoOoO0:I

    invoke-static {v6, p1, p2}, Lcom/ninja/engine/i5;->OooO00o(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/c9;->setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOOoOoOo:I

    invoke-virtual {p1, p2, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    invoke-static {v6, p2, v4}, Lcom/ninja/engine/Iq;->OooO0O0(Landroid/content/Context;II)Lcom/ninja/engine/Iq$OooO0O0;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    move-result-object p2

    invoke-virtual {p0, p2}, Lcom/ninja/engine/c9;->setItemActiveIndicatorShapeAppearance(Lcom/ninja/engine/Iq;)V

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_c
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOooO00:I

    invoke-virtual {v0, p1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p1

    if-eqz p1, :cond_d

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOooO00:I

    invoke-virtual {v0, p1, v4}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->OooO0o(I)V

    :cond_d
    invoke-virtual {v0}, Lcom/ninja/engine/Sz;->Oooo0()V

    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance p1, Lcom/ninja/engine/c9$OooO00o;

    invoke-direct {p1, p0}, Lcom/ninja/engine/c9$OooO00o;-><init>(Lcom/ninja/engine/c9;)V

    invoke-virtual {v1, p1}, Landroidx/appcompat/view/menu/OooO0o0;->OoooOo0(Landroidx/appcompat/view/menu/OooO0o0$OooO00o;)V

    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/c9;)Lcom/ninja/engine/c9$OooO0OO;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/c9;->OooOo:Lcom/ninja/engine/c9$OooO0OO;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/c9;)Lcom/ninja/engine/c9$OooO0Oo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/c9;->OooOo0o:Lcom/ninja/engine/c9$OooO0Oo;

    .line 2
    .line 3
    return-object p0
.end method

.method private getMenuInflater()Landroid/view/MenuInflater;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo0O:Landroid/view/MenuInflater;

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
    iput-object v0, p0, Lcom/ninja/engine/c9;->OooOo0O:Landroid/view/MenuInflater;

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo0O:Landroid/view/MenuInflater;

    .line 17
    .line 18
    return-object v0
.end method


# virtual methods
.method public OooO(ILandroid/view/View$OnTouchListener;)V
    .locals 1
    .param p2    # Landroid/view/View$OnTouchListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/a9;->OooOOo0(ILandroid/view/View$OnTouchListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public abstract OooO0OO(Landroid/content/Context;)Lcom/ninja/engine/a9;
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end method

.method public OooO0Oo(I)Lcom/ninja/engine/o0O0oo00;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->OooO(I)Lcom/ninja/engine/o0O0oo00;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0o(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo0:Lcom/ninja/engine/b9;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/ninja/engine/b9;->OooOO0O(Z)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/ninja/engine/c9;->getMenuInflater()Landroid/view/MenuInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v2, p0, Lcom/ninja/engine/c9;->OooOOoo:Lcom/ninja/engine/Z8;

    .line 12
    .line 13
    invoke-virtual {v0, p1, v2}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/ninja/engine/c9;->OooOo0:Lcom/ninja/engine/b9;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p1, v0}, Lcom/ninja/engine/b9;->OooOO0O(Z)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/ninja/engine/c9;->OooOo0:Lcom/ninja/engine/b9;

    .line 23
    .line 24
    invoke-virtual {p1, v1}, Lcom/ninja/engine/b9;->OooO0Oo(Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public OooO0o0(I)Lcom/ninja/engine/o0O0oo00;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->OooOO0(I)Lcom/ninja/engine/o0O0oo00;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0oO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemActiveIndicatorEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0oo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->OooOOO(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getActiveIndicatorLabelPadding()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getActiveIndicatorLabelPadding()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemActiveIndicatorColor()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemActiveIndicatorColor()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getItemActiveIndicatorHeight()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemActiveIndicatorHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemActiveIndicatorMarginHorizontal()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemActiveIndicatorMarginHorizontal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemActiveIndicatorShapeAppearance()Lcom/ninja/engine/Iq;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemActiveIndicatorShapeAppearance()Lcom/ninja/engine/Iq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getItemActiveIndicatorWidth()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemActiveIndicatorWidth()I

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
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemBackground()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getItemBackgroundResource()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOOOo00;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemBackgroundRes()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemIconSize()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemIconSize()I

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
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getIconTintList()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getItemPaddingBottom()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemPaddingBottom()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemPaddingTop()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemPaddingTop()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemRippleColor()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemRippleColor()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getItemTextAppearanceActive()I
    .locals 1
    .annotation build Lcom/ninja/engine/ww;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemTextAppearanceActive()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemTextAppearanceInactive()I
    .locals 1
    .annotation build Lcom/ninja/engine/ww;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemTextAppearanceInactive()I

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
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getItemTextColor()Landroid/content/res/ColorStateList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getLabelVisibilityMode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getLabelVisibilityMode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public abstract getMaxItemCount()I
.end method

.method public getMenu()Landroid/view/Menu;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOOoo:Lcom/ninja/engine/Z8;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMenuView()Landroidx/appcompat/view/menu/OooOO0O;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPresenter()Lcom/ninja/engine/b9;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo0:Lcom/ninja/engine/b9;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSelectedItemId()I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOOOoO;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getSelectedItemId()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/ninja/engine/k5;->OooO0o0(Landroid/view/View;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1
    .param p1    # Landroid/os/Parcelable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/c9$OooO0o0;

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
    check-cast p1, Lcom/ninja/engine/c9$OooO0o0;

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
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOOoo:Lcom/ninja/engine/Z8;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/ninja/engine/c9$OooO0o0;->OooOo0:Landroid/os/Bundle;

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
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/ninja/engine/c9$OooO0o0;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Lcom/ninja/engine/c9$OooO0o0;-><init>(Landroid/os/Parcelable;)V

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
    iput-object v0, v1, Lcom/ninja/engine/c9$OooO0o0;->OooOo0:Landroid/os/Bundle;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/c9;->OooOOoo:Lcom/ninja/engine/Z8;

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Landroidx/appcompat/view/menu/OooO0o0;->OoooOOo(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method

.method public setActiveIndicatorLabelPadding(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setActiveIndicatorLabelPadding(I)V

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

.method public setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemActiveIndicatorColor(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemActiveIndicatorEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemActiveIndicatorEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemActiveIndicatorHeight(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemActiveIndicatorHeight(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemActiveIndicatorMarginHorizontal(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemActiveIndicatorMarginHorizontal(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemActiveIndicatorShapeAppearance(Lcom/ninja/engine/Iq;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemActiveIndicatorShapeAppearance(Lcom/ninja/engine/Iq;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemActiveIndicatorWidth(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemActiveIndicatorWidth(I)V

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
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemBackground(Landroid/graphics/drawable/Drawable;)V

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
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemBackgroundRes(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemIconSize(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemIconSize(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemIconSizeRes(I)V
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
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setItemIconSize(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setItemIconTintList(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setIconTintList(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemPaddingBottom(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemPaddingBottom(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemPaddingTop(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemPaddingTop(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemRippleColor(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemRippleColor(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemTextAppearanceActive(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemTextAppearanceActive(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemTextAppearanceActiveBoldEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemTextAppearanceActiveBoldEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setItemTextAppearanceInactive(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemTextAppearanceInactive(I)V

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
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setItemTextColor(Landroid/content/res/ColorStateList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setLabelVisibilityMode(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/a9;->getLabelVisibilityMode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eq v0, p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOo00:Lcom/ninja/engine/a9;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/a9;->setLabelVisibilityMode(I)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/ninja/engine/c9;->OooOo0:Lcom/ninja/engine/b9;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Lcom/ninja/engine/b9;->OooO0Oo(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public setOnItemReselectedListener(Lcom/ninja/engine/c9$OooO0OO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/c9$OooO0OO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/c9;->OooOo:Lcom/ninja/engine/c9$OooO0OO;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemSelectedListener(Lcom/ninja/engine/c9$OooO0Oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/c9$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/c9;->OooOo0o:Lcom/ninja/engine/c9$OooO0Oo;

    .line 2
    .line 3
    return-void
.end method

.method public setSelectedItemId(I)V
    .locals 3
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOOoo:Lcom/ninja/engine/Z8;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->findItem(I)Landroid/view/MenuItem;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/c9;->OooOOoo:Lcom/ninja/engine/Z8;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/c9;->OooOo0:Lcom/ninja/engine/b9;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v0, p1, v1, v2}, Landroidx/appcompat/view/menu/OooO0o0;->OoooO00(Landroid/view/MenuItem;Landroidx/appcompat/view/menu/OooOO0;I)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
