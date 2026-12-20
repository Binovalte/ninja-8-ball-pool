.class public Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;
.super Landroid/view/ViewGroup$MarginLayoutParams;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/coordinatorlayout/widget/CoordinatorLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0oO"
.end annotation


# instance fields
.field public OooO:I

.field public OooO00o:Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

.field public OooO0O0:Z

.field public OooO0OO:I

.field public OooO0Oo:I

.field public OooO0o:I

.field public OooO0o0:I

.field public OooO0oO:I

.field public OooO0oo:I

.field public OooOO0:I

.field public OooOO0O:Landroid/view/View;

.field public OooOO0o:Landroid/view/View;

.field public OooOOO:Z

.field public OooOOO0:Z

.field public OooOOOO:Z

.field public OooOOOo:Z

.field public OooOOo:Ljava/lang/Object;

.field public final OooOOo0:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0O0:Z

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0OO:I

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0Oo:I

    const/4 p2, -0x1

    iput p2, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o0:I

    iput p2, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oO:I

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oo:I

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOo0:Landroid/graphics/Rect;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0O0:Z

    iput v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0OO:I

    iput v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0Oo:I

    const/4 v1, -0x1

    iput v1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o0:I

    iput v1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    iput v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oO:I

    iput v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oo:I

    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    iput-object v2, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOo0:Landroid/graphics/Rect;

    sget-object v2, Lcom/ninja/engine/mk$OooOO0;->OooOO0:[I

    invoke-virtual {p1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v2

    sget v3, Lcom/ninja/engine/mk$OooOO0;->OooOO0O:I

    invoke-virtual {v2, v3, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v3

    iput v3, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0OO:I

    sget v3, Lcom/ninja/engine/mk$OooOO0;->OooOO0o:I

    invoke-virtual {v2, v3, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    iput v3, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    sget v3, Lcom/ninja/engine/mk$OooOO0;->OooOOO0:I

    invoke-virtual {v2, v3, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v3

    iput v3, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0Oo:I

    sget v3, Lcom/ninja/engine/mk$OooOO0;->OooOOo0:I

    invoke-virtual {v2, v3, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    iput v1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o0:I

    sget v1, Lcom/ninja/engine/mk$OooOO0;->OooOOOo:I

    invoke-virtual {v2, v1, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v1

    iput v1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oO:I

    sget v1, Lcom/ninja/engine/mk$OooOO0;->OooOOOO:I

    invoke-virtual {v2, v1, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    iput v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oo:I

    sget v0, Lcom/ninja/engine/mk$OooOO0;->OooOOO:I

    invoke-virtual {v2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0O0:Z

    if-eqz v0, :cond_0

    sget v0, Lcom/ninja/engine/mk$OooOO0;->OooOOO:I

    invoke-virtual {v2, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, p2, v0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->Oooo(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/String;)Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    move-result-object p1

    iput-object p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO00o:Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    :cond_0
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    iget-object p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO00o:Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    if-eqz p1, :cond_1

    invoke-virtual {p1, p0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOOOO(Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;)V

    :cond_1
    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    .line 3
    invoke-direct {p0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0O0:Z

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0OO:I

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0Oo:I

    const/4 v0, -0x1

    iput v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o0:I

    iput v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oO:I

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oo:I

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOo0:Landroid/graphics/Rect;

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup$MarginLayoutParams;)V
    .locals 1

    .line 4
    invoke-direct {p0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0O0:Z

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0OO:I

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0Oo:I

    const/4 v0, -0x1

    iput v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o0:I

    iput v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oO:I

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oo:I

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOo0:Landroid/graphics/Rect;

    return-void
.end method

.method public constructor <init>(Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;)V
    .locals 1

    .line 5
    invoke-direct {p0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0O0:Z

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0OO:I

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0Oo:I

    const/4 v0, -0x1

    iput v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o0:I

    iput v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oO:I

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oo:I

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOo0:Landroid/graphics/Rect;

    return-void
.end method


# virtual methods
.method public OooO()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0o:Landroid/view/View;

    iput-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0O:Landroid/view/View;

    return-void
.end method

.method public OooO00o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0O:Landroid/view/View;

    if-nez v0, :cond_0

    iget v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooO0O0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0o:Landroid/view/View;

    if-eq p3, v0, :cond_1

    invoke-static {p1}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p0, p3, v0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOo0(Landroid/view/View;I)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO00o:Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2, p3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOOO0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO00o:Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOO0:Z

    :cond_0
    iget-boolean v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOO0:Z

    return v0
.end method

.method public OooO0Oo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/view/View;
    .locals 2

    .line 1
    iget v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0o:Landroid/view/View;

    iput-object p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0O:Landroid/view/View;

    return-object p1

    :cond_0
    iget-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0O:Landroid/view/View;

    if-eqz v0, :cond_1

    invoke-virtual {p0, p2, p1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOo0O(Landroid/view/View;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    invoke-virtual {p0, p2, p1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOOO(Landroid/view/View;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V

    :cond_2
    iget-object p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0O:Landroid/view/View;

    return-object p1
.end method

.method public OooO0o()Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO00o:Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    return-object v0
.end method

.method public OooO0o0()I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOOOoO;
    .end annotation

    .line 1
    iget v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    return v0
.end method

.method public OooO0oO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOOo:Z

    return v0
.end method

.method public OooO0oo()Landroid/graphics/Rect;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOo0:Landroid/graphics/Rect;

    return-object v0
.end method

.method public OooOO0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOO0:Z

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    iget-object v1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO00o:Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    if-eqz v1, :cond_1

    invoke-virtual {v1, p1, p2}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooO0oo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Z

    move-result p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    or-int/2addr p1, v0

    iput-boolean p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOO0:Z

    return p1
.end method

.method public OooOO0O(I)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-boolean p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOOO:Z

    return p1

    :cond_1
    iget-boolean p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOO:Z

    return p1
.end method

.method public OooOO0o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOOo:Z

    return-void
.end method

.method public OooOOO()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOO0:Z

    return-void
.end method

.method public OooOOO0(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOo00(IZ)V

    return-void
.end method

.method public final OooOOOO(Landroid/view/View;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V
    .locals 4

    .line 1
    iget v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0O:Landroid/view/View;

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    if-ne v0, p2, :cond_1

    invoke-virtual {p2}, Landroid/view/View;->isInEditMode()Z

    move-result p1

    if-eqz p1, :cond_0

    :goto_0
    iput-object v1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0o:Landroid/view/View;

    iput-object v1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0O:Landroid/view/View;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "View can not be anchored to the the parent CoordinatorLayout"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    :goto_1
    if-eq v2, p2, :cond_5

    if-eqz v2, :cond_5

    if-ne v2, p1, :cond_3

    invoke-virtual {p2}, Landroid/view/View;->isInEditMode()Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Anchor must not be a descendant of the anchored view"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    instance-of v3, v2, Landroid/view/View;

    if-eqz v3, :cond_4

    move-object v0, v2

    check-cast v0, Landroid/view/View;

    :cond_4
    invoke-interface {v2}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    goto :goto_1

    :cond_5
    iput-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0o:Landroid/view/View;

    return-void

    :cond_6
    invoke-virtual {p2}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_0

    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Could not find CoordinatorLayout descendant view with id "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    iget v2, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " to anchor view "

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public OooOOOo(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO()V

    iput p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    return-void
.end method

.method public OooOOo(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOOo:Z

    return-void
.end method

.method public OooOOo0(Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;)V
    .locals 1
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO00o:Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    if-eq v0, p1, :cond_1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOOo()V

    :cond_0
    iput-object p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO00o:Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOo:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0O0:Z

    if-eqz p1, :cond_1

    invoke-virtual {p1, p0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOOOO(Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;)V

    :cond_1
    return-void
.end method

.method public OooOOoo(Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOo0:Landroid/graphics/Rect;

    invoke-virtual {v0, p1}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    return-void
.end method

.method public final OooOo0(Landroid/view/View;I)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;

    iget p1, p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oO:I

    invoke-static {p1, p2}, Lcom/ninja/engine/oo0oo0oo;->OooO0Oo(II)I

    move-result p1

    if-eqz p1, :cond_0

    iget v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0oo:I

    invoke-static {v0, p2}, Lcom/ninja/engine/oo0oo0oo;->OooO0Oo(II)I

    move-result p2

    and-int/2addr p2, p1

    if-ne p2, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public OooOo00(IZ)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean p2, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOOO:Z

    goto :goto_0

    :cond_1
    iput-boolean p2, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOOO:Z

    :goto_0
    return-void
.end method

.method public final OooOo0O(Landroid/view/View;Landroidx/coordinatorlayout/widget/CoordinatorLayout;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0O:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v0

    iget v1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o:I

    const/4 v2, 0x0

    if-eq v0, v1, :cond_0

    return v2

    :cond_0
    iget-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0O:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    :goto_0
    if-eq v1, p2, :cond_4

    if-eqz v1, :cond_3

    if-ne v1, p1, :cond_1

    goto :goto_1

    :cond_1
    instance-of v3, v1, Landroid/view/View;

    if-eqz v3, :cond_2

    move-object v0, v1

    check-cast v0, Landroid/view/View;

    :cond_2
    invoke-interface {v1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    goto :goto_0

    :cond_3
    :goto_1
    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0o:Landroid/view/View;

    iput-object p1, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0O:Landroid/view/View;

    return v2

    :cond_4
    iput-object v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooOO0o:Landroid/view/View;

    const/4 p1, 0x1

    return p1
.end method
