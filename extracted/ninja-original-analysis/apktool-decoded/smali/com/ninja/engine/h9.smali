.class public Lcom/ninja/engine/h9;
.super Lcom/ninja/engine/c9;
.source "SourceFile"


# static fields
.field public static final Oooo0:I = 0x31

.field public static final Oooo0O0:I = 0x7

.field public static final Oooo0OO:I = 0x31

.field public static final Oooo0o0:I = -0x1


# instance fields
.field public final OooOooO:I

.field public OooOooo:Landroid/view/View;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo000:Ljava/lang/Boolean;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo00O:Ljava/lang/Boolean;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo00o:Ljava/lang/Boolean;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/h9;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo0ooo:I

    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/h9;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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
    sget v0, Lcom/ninja/engine/ak$OooOOO;->oOo00O0O:I

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/ninja/engine/h9;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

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

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/h9;->Oooo000:Ljava/lang/Boolean;

    iput-object p1, p0, Lcom/ninja/engine/h9;->Oooo00O:Ljava/lang/Boolean;

    iput-object p1, p0, Lcom/ninja/engine/h9;->Oooo00o:Ljava/lang/Boolean;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget v0, Lcom/ninja/engine/ak$OooO0o;->o0o0OOoo:I

    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/h9;->OooOooO:I

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->oOOooO0:[I

    const/4 v6, 0x0

    new-array v5, v6, [I

    move-object v0, p1

    move-object v1, p2

    move v3, p3

    move v4, p4

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Ry;->OooOO0o(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Lcom/ninja/engine/Sz;

    move-result-object p2

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oOOooO0O:I

    invoke-virtual {p2, p3, v6}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    move-result p3

    if-eqz p3, :cond_0

    invoke-virtual {p0, p3}, Lcom/ninja/engine/h9;->OooOOO(I)V

    :cond_0
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oOOooO:I

    const/16 p4, 0x31

    invoke-virtual {p2, p3, p4}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/ninja/engine/h9;->setMenuGravity(I)V

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oOOooO0o:I

    invoke-virtual {p2, p3}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p3

    if-eqz p3, :cond_1

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oOOooO0o:I

    const/4 p4, -0x1

    invoke-virtual {p2, p3, p4}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/ninja/engine/h9;->setItemMinimumHeight(I)V

    :cond_1
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oOOooOOo:I

    invoke-virtual {p2, p3}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p3

    if-eqz p3, :cond_2

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oOOooOOo:I

    invoke-virtual {p2, p3, v6}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    move-result p3

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p3

    iput-object p3, p0, Lcom/ninja/engine/h9;->Oooo000:Ljava/lang/Boolean;

    :cond_2
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oOOooOO:I

    invoke-virtual {p2, p3}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p3

    if-eqz p3, :cond_3

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oOOooOO:I

    invoke-virtual {p2, p3, v6}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    move-result p3

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p3

    iput-object p3, p0, Lcom/ninja/engine/h9;->Oooo00O:Ljava/lang/Boolean;

    :cond_3
    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oOOooOOO:I

    invoke-virtual {p2, p3}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    move-result p3

    if-eqz p3, :cond_4

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oOOooOOO:I

    invoke-virtual {p2, p3, v6}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    move-result p3

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p3

    iput-object p3, p0, Lcom/ninja/engine/h9;->Oooo00o:Ljava/lang/Boolean;

    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    sget p4, Lcom/ninja/engine/ak$OooO0o;->o0O0ooOO:I

    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p3

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    sget v0, Lcom/ninja/engine/ak$OooO0o;->o0O0oo:I

    invoke-virtual {p4, v0}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    move-result p4

    invoke-static {p1}, Lcom/ninja/engine/i5;->OooO0o(Landroid/content/Context;)F

    move-result p1

    const/high16 v0, 0x3f800000    # 1.0f

    sub-float/2addr p1, v0

    const/4 v1, 0x0

    const v2, 0x3e99999a    # 0.3f

    invoke-static {v1, v0, v2, v0, p1}, Lcom/ninja/engine/o00O0oOo;->OooO0O0(FFFFF)F

    move-result p1

    invoke-virtual {p0}, Lcom/ninja/engine/c9;->getItemPaddingTop()I

    move-result v0

    invoke-static {v0, p3, p1}, Lcom/ninja/engine/o00O0oOo;->OooO0OO(IIF)I

    move-result p3

    int-to-float p3, p3

    invoke-virtual {p0}, Lcom/ninja/engine/c9;->getItemPaddingBottom()I

    move-result v0

    invoke-static {v0, p4, p1}, Lcom/ninja/engine/o00O0oOo;->OooO0OO(IIF)I

    move-result p1

    int-to-float p1, p1

    invoke-static {p3}, Ljava/lang/Math;->round(F)I

    move-result p3

    invoke-virtual {p0, p3}, Lcom/ninja/engine/c9;->setItemPaddingTop(I)V

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/c9;->setItemPaddingBottom(I)V

    invoke-virtual {p2}, Lcom/ninja/engine/Sz;->Oooo0()V

    invoke-direct {p0}, Lcom/ninja/engine/h9;->OooOOOo()V

    return-void
.end method

.method public static synthetic OooOO0(Lcom/ninja/engine/h9;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/h9;->Oooo000:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooOO0O(Lcom/ninja/engine/h9;Ljava/lang/Boolean;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/h9;->OooOo0(Ljava/lang/Boolean;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic OooOO0o(Lcom/ninja/engine/h9;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/h9;->Oooo00O:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooOOO0(Lcom/ninja/engine/h9;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/h9;->Oooo00o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method private OooOOOo()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/h9$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/h9$OooO00o;-><init>(Lcom/ninja/engine/h9;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0}, Lcom/ninja/engine/qH;->OooO0oo(Landroid/view/View;Lcom/ninja/engine/qH$OooO0Oo;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private getNavigationRailMenuView()Lcom/ninja/engine/g9;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/c9;->getMenuView()Landroidx/appcompat/view/menu/OooOO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/g9;

    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method public bridge synthetic OooO0OO(Landroid/content/Context;)Lcom/ninja/engine/a9;
    .locals 0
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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/h9;->OooOOo0(Landroid/content/Context;)Lcom/ninja/engine/g9;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOOO(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, p1, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/ninja/engine/h9;->OooOOOO(Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooOOOO(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/h9;->OooOo00()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/h9;->OooOooo:Landroid/view/View;

    .line 5
    .line 6
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 7
    .line 8
    const/4 v1, -0x2

    .line 9
    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 10
    .line 11
    .line 12
    const/16 v1, 0x31

    .line 13
    .line 14
    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 15
    .line 16
    iget v1, p0, Lcom/ninja/engine/h9;->OooOooO:I

    .line 17
    .line 18
    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p0, p1, v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final OooOOo()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/h9;->OooOooo:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public OooOOo0(Landroid/content/Context;)Lcom/ninja/engine/g9;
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
    new-instance v0, Lcom/ninja/engine/g9;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/g9;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final OooOOoo(I)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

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
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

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

.method public final OooOo0(Ljava/lang/Boolean;)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/jG;->OoooOOO(Landroid/view/View;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    :goto_0
    return p1
.end method

.method public OooOo00()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/h9;->OooOooo:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/ninja/engine/h9;->OooOooo:Landroid/view/View;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public getHeaderView()Landroid/view/View;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/h9;->OooOooo:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItemMinimumHeight()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/c9;->getMenuView()Landroidx/appcompat/view/menu/OooOO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/g9;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/g9;->getItemMinimumHeight()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getMaxItemCount()I
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    return v0
.end method

.method public getMenuGravity()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/h9;->getNavigationRailMenuView()Lcom/ninja/engine/g9;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/g9;->getMenuGravity()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public onLayout(ZIIII)V
    .locals 1

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/FrameLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/ninja/engine/h9;->getNavigationRailMenuView()Lcom/ninja/engine/g9;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0}, Lcom/ninja/engine/h9;->OooOOo()Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const/4 p3, 0x0

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    iget-object p2, p0, Lcom/ninja/engine/h9;->OooOooo:Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iget p4, p0, Lcom/ninja/engine/h9;->OooOooO:I

    .line 22
    .line 23
    add-int/2addr p2, p4

    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 25
    .line 26
    .line 27
    move-result p4

    .line 28
    if-ge p4, p2, :cond_1

    .line 29
    .line 30
    sub-int p3, p2, p4

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/g9;->OooOo0()Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-eqz p2, :cond_1

    .line 38
    .line 39
    iget p3, p0, Lcom/ninja/engine/h9;->OooOooO:I

    .line 40
    .line 41
    :cond_1
    :goto_0
    if-lez p3, :cond_2

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 48
    .line 49
    .line 50
    move-result p4

    .line 51
    add-int/2addr p4, p3

    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 53
    .line 54
    .line 55
    move-result p5

    .line 56
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    add-int/2addr v0, p3

    .line 61
    invoke-virtual {p1, p2, p4, p5, v0}, Landroid/view/View;->layout(IIII)V

    .line 62
    .line 63
    .line 64
    :cond_2
    return-void
.end method

.method public onMeasure(II)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/h9;->OooOOoo(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/ninja/engine/h9;->OooOOo()Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object v0, p0, Lcom/ninja/engine/h9;->OooOooo:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    sub-int/2addr p2, v0

    .line 25
    iget v0, p0, Lcom/ninja/engine/h9;->OooOooO:I

    .line 26
    .line 27
    sub-int/2addr p2, v0

    .line 28
    const/high16 v0, -0x80000000

    .line 29
    .line 30
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    invoke-direct {p0}, Lcom/ninja/engine/h9;->getNavigationRailMenuView()Lcom/ninja/engine/g9;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p0, v0, p1, p2}, Landroid/view/ViewGroup;->measureChild(Landroid/view/View;II)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public setItemMinimumHeight(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/c9;->getMenuView()Landroidx/appcompat/view/menu/OooOO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/g9;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/g9;->setItemMinimumHeight(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setMenuGravity(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/h9;->getNavigationRailMenuView()Lcom/ninja/engine/g9;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/g9;->setMenuGravity(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
