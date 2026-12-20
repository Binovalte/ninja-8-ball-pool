.class public Landroidx/constraintlayout/widget/OooO00o;
.super Landroidx/constraintlayout/widget/OooO0OO;
.source "SourceFile"


# static fields
.field public static final Oooo0:I = 0x3

.field public static final Oooo000:I = 0x0

.field public static final Oooo00O:I = 0x2

.field public static final Oooo00o:I = 0x1

.field public static final Oooo0O0:I = 0x5

.field public static final Oooo0OO:I = 0x6


# instance fields
.field public OooOoo:I

.field public OooOooO:I

.field public OooOooo:Lcom/ninja/engine/o0O0oOoo;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/OooO0OO;-><init>(Landroid/content/Context;)V

    const/16 p1, 0x8

    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/widget/OooO0OO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/16 p1, 0x8

    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/widget/OooO0OO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/16 p1, 0x8

    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method


# virtual methods
.method public OooOoO(Landroid/util/AttributeSet;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/OooO0OO;->OooOoO(Landroid/util/AttributeSet;)V

    new-instance v0, Lcom/ninja/engine/o0O0oOoo;

    invoke-direct {v0}, Lcom/ninja/engine/o0O0oOoo;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0oOoo;

    if-eqz p1, :cond_4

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
    if-ge v2, v0, :cond_3

    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v3

    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000oo0:I

    if-ne v3, v4, :cond_0

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    invoke-virtual {p0, v3}, Landroidx/constraintlayout/widget/OooO00o;->setType(I)V

    goto :goto_1

    :cond_0
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000oo00:I

    if-ne v3, v4, :cond_1

    iget-object v4, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0oOoo;

    const/4 v5, 0x1

    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v3

    invoke-virtual {v4, v3}, Lcom/ninja/engine/o0O0oOoo;->o00O0000(Z)V

    goto :goto_1

    :cond_1
    sget v4, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o000oo0O:I

    if-ne v3, v4, :cond_2

    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v3

    iget-object v4, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0oOoo;

    invoke-virtual {v4, v3}, Lcom/ninja/engine/o0O0oOoo;->o00oOoo(I)V

    :cond_2
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_4
    iget-object p1, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0oOoo;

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
    instance-of p3, p2, Lcom/ninja/engine/o0O0oOoo;

    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    move-object p3, p2

    .line 9
    check-cast p3, Lcom/ninja/engine/o0O0oOoo;

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/ninja/engine/oO00oOO;

    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/ninja/engine/oO00oOO;->o00O0OO()Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iget-object p4, p1, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0o0:Landroidx/constraintlayout/widget/OooO0o$OooO0O0;

    .line 22
    .line 23
    iget p4, p4, Landroidx/constraintlayout/widget/OooO0o$OooO0O0;->Oooooo:I

    .line 24
    .line 25
    invoke-virtual {p0, p3, p4, p2}, Landroidx/constraintlayout/widget/OooO00o;->Oooo0o(Lcom/ninja/engine/oO00oOO0;IZ)V

    .line 26
    .line 27
    .line 28
    iget-object p2, p1, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0o0:Landroidx/constraintlayout/widget/OooO0o$OooO0O0;

    .line 29
    .line 30
    iget-boolean p2, p2, Landroidx/constraintlayout/widget/OooO0o$OooO0O0;->o00o0O:Z

    .line 31
    .line 32
    invoke-virtual {p3, p2}, Lcom/ninja/engine/o0O0oOoo;->o00O0000(Z)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p1, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0o0:Landroidx/constraintlayout/widget/OooO0o$OooO0O0;

    .line 36
    .line 37
    iget p1, p1, Landroidx/constraintlayout/widget/OooO0o$OooO0O0;->OoooooO:I

    .line 38
    .line 39
    invoke-virtual {p3, p1}, Lcom/ninja/engine/o0O0oOoo;->o00oOoo(I)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public OooOooO(Lcom/ninja/engine/oO00oOO0;Z)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOoo:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Landroidx/constraintlayout/widget/OooO00o;->Oooo0o(Lcom/ninja/engine/oO00oOO0;IZ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Oooo0o(Lcom/ninja/engine/oO00oOO0;IZ)V
    .locals 3

    .line 1
    iput p2, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooO:I

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    const/4 v0, 0x6

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x5

    .line 7
    if-eqz p3, :cond_1

    .line 8
    .line 9
    iget p3, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOoo:I

    .line 10
    .line 11
    if-ne p3, v2, :cond_0

    .line 12
    .line 13
    :goto_0
    iput v1, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooO:I

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_0
    if-ne p3, v0, :cond_3

    .line 17
    .line 18
    :goto_1
    iput p2, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooO:I

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_1
    iget p3, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOoo:I

    .line 22
    .line 23
    if-ne p3, v2, :cond_2

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    if-ne p3, v0, :cond_3

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_3
    :goto_2
    instance-of p2, p1, Lcom/ninja/engine/o0O0oOoo;

    .line 30
    .line 31
    if-eqz p2, :cond_4

    .line 32
    .line 33
    check-cast p1, Lcom/ninja/engine/o0O0oOoo;

    .line 34
    .line 35
    iget p2, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooO:I

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0O0oOoo;->o0O0ooO(I)V

    .line 38
    .line 39
    .line 40
    :cond_4
    return-void
.end method

.method public Oooo0o0()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0oOoo;

    invoke-virtual {v0}, Lcom/ninja/engine/o0O0oOoo;->o000ooo0()Z

    move-result v0

    return v0
.end method

.method public getAllowsGoneWidget()Z
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0oOoo;

    invoke-virtual {v0}, Lcom/ninja/engine/o0O0oOoo;->o000ooo0()Z

    move-result v0

    return v0
.end method

.method public getMargin()I
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0oOoo;

    invoke-virtual {v0}, Lcom/ninja/engine/o0O0oOoo;->o000oooO()I

    move-result v0

    return v0
.end method

.method public getType()I
    .locals 1

    iget v0, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOoo:I

    return v0
.end method

.method public setAllowsGoneWidget(Z)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0oOoo;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0O0oOoo;->o00O0000(Z)V

    return-void
.end method

.method public setDpMargin(I)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    int-to-float p1, p1

    mul-float p1, p1, v0

    const/high16 v0, 0x3f000000    # 0.5f

    add-float/2addr p1, v0

    float-to-int p1, p1

    iget-object v0, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0oOoo;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0O0oOoo;->o00oOoo(I)V

    return-void
.end method

.method public setMargin(I)V
    .locals 1

    iget-object v0, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0oOoo;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0O0oOoo;->o00oOoo(I)V

    return-void
.end method

.method public setType(I)V
    .locals 0

    iput p1, p0, Landroidx/constraintlayout/widget/OooO00o;->OooOoo:I

    return-void
.end method
