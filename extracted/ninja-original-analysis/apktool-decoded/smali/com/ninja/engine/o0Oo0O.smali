.class public Lcom/ninja/engine/o0Oo0O;
.super Lcom/ninja/engine/c9;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0Oo0O$OooO0O0;,
        Lcom/ninja/engine/o0Oo0O$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooOooO:I = 0x5


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/o0Oo0O;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0000oOo:I

    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/o0Oo0O;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    sget v0, Lcom/ninja/engine/ak$OooOOO;->o0ooo0o:I

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/ninja/engine/o0Oo0O;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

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

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ninja/engine/c9;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->o00o0ooo:[I

    const/4 v6, 0x0

    new-array v5, v6, [I

    move-object v0, p1

    move-object v1, p2

    move v3, p3

    move v4, p4

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Ry;->OooOO0o(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Lcom/ninja/engine/Sz;

    move-result-object p2

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o00oO000:I

    const/4 p4, 0x1

    invoke-virtual {p2, p3, p4}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    move-result p3

    invoke-virtual {p0, p3}, Lcom/ninja/engine/o0Oo0O;->setItemHorizontalTranslationEnabled(Z)V

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o00o:I

    invoke-virtual {p2, p3}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p3

    if-eqz p3, :cond_0

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o00o:I

    invoke-virtual {p2, p3, v6}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result p3

    invoke-virtual {p0, p3}, Landroid/view/View;->setMinimumHeight(I)V

    :cond_0
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o00oo000:I

    invoke-virtual {p2, p3, p4}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    move-result p3

    if-eqz p3, :cond_1

    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0O;->OooOOO()Z

    move-result p3

    if-eqz p3, :cond_1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0Oo0O;->OooOO0(Landroid/content/Context;)V

    :cond_1
    invoke-virtual {p2}, Lcom/ninja/engine/Sz;->Oooo0()V

    invoke-virtual {p0}, Lcom/ninja/engine/o0Oo0O;->OooOO0O()V

    return-void
.end method


# virtual methods
.method public OooO0OO(Landroid/content/Context;)Lcom/ninja/engine/a9;
    .locals 1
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

    .line 1
    new-instance v0, Lcom/ninja/engine/o0Oo0O0O;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0Oo0O0O;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final OooOO0(Landroid/content/Context;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Landroid/view/View;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    sget v1, Lcom/ninja/engine/ak$OooO0o0;->o000oOoO:I

    .line 7
    .line 8
    invoke-static {p1, v1}, Lcom/ninja/engine/oO0O0oO;->OooO0oO(Landroid/content/Context;I)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 13
    .line 14
    .line 15
    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget v2, Lcom/ninja/engine/ak$OooO0o;->o0000Oo0:I

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, -0x1

    .line 28
    invoke-direct {p1, v2, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final OooOO0O()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0Oo0O$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0Oo0O$OooO00o;-><init>(Lcom/ninja/engine/o0Oo0O;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0}, Lcom/ninja/engine/qH;->OooO0oo(Landroid/view/View;Lcom/ninja/engine/qH$OooO0Oo;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/c9;->getMenuView()Landroidx/appcompat/view/menu/OooOO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/o0Oo0O0O;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0O0O;->OooOo0()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final OooOOO()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final OooOOO0(I)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/high16 v2, 0x40000000    # 2.0f

    .line 10
    .line 11
    if-eq v1, v2, :cond_0

    .line 12
    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    add-int/2addr v1, v3

    .line 24
    add-int/2addr v0, v1

    .line 25
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    invoke-static {p1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    :cond_0
    return p1
.end method

.method public getMaxItemCount()I
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    return v0
.end method

.method public onMeasure(II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/o0Oo0O;->OooOOO0(I)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setItemHorizontalTranslationEnabled(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/c9;->getMenuView()Landroidx/appcompat/view/menu/OooOO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/o0Oo0O0O;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/o0Oo0O0O;->OooOo0()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eq v1, p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0Oo0O0O;->setItemHorizontalTranslationEnabled(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/c9;->getPresenter()Lcom/ninja/engine/b9;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Lcom/ninja/engine/b9;->OooO0Oo(Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public setOnNavigationItemReselectedListener(Lcom/ninja/engine/o0Oo0O$OooO0O0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0Oo0O$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setOnItemReselectedListener(Lcom/ninja/engine/c9$OooO0OO;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setOnNavigationItemSelectedListener(Lcom/ninja/engine/o0Oo0O$OooO0OO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0Oo0O$OooO0OO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setOnItemSelectedListener(Lcom/ninja/engine/c9$OooO0Oo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
