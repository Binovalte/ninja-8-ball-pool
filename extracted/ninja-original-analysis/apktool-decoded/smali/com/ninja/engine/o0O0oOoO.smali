.class public Lcom/ninja/engine/o0O0oOoO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/oOoOo0;
.end annotation


# static fields
.field public static final OooO00o:Z

.field public static final OooO0O0:Ljava/lang/String; = "BadgeUtils"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-boolean v0, Lcom/ninja/engine/o0O0oOoO;->OooO00o:Z

    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO(Landroid/view/View;)V
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/ninja/engine/jG;->o00000OO(Landroid/view/View;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lcom/ninja/engine/o0O0oOoO$OooO0Oo;

    .line 14
    .line 15
    invoke-static {p0}, Lcom/ninja/engine/o0O0oOo;->OooO00o(Landroid/view/View;)Landroid/view/View$AccessibilityDelegate;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Lcom/ninja/engine/o0O0oOoO$OooO0Oo;-><init>(Landroid/view/View$AccessibilityDelegate;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    invoke-static {p0, v0}, Lcom/ninja/engine/jG;->o000OOO(Landroid/view/View;Lcom/ninja/engine/OoooOOo;)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    goto :goto_0

    .line 28
    :goto_1
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/o0O0oOoO;->OooO0O0(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO0O0(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;)V
    .locals 2
    .param p0    # Lcom/ninja/engine/o0O0oo00;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/ninja/engine/jG;->o00000OO(Landroid/view/View;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lcom/ninja/engine/o0O0oOoO$OooO0O0;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/ninja/engine/o0O0oOo;->OooO00o(Landroid/view/View;)Landroid/view/View$AccessibilityDelegate;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1, p0}, Lcom/ninja/engine/o0O0oOoO$OooO0O0;-><init>(Landroid/view/View$AccessibilityDelegate;Lcom/ninja/engine/o0O0oo00;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    invoke-static {p1, v0}, Lcom/ninja/engine/jG;->o000OOO(Landroid/view/View;Lcom/ninja/engine/OoooOOo;)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0O0oOoO$OooO0OO;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0O0oOoO$OooO0OO;-><init>(Lcom/ninja/engine/o0O0oo00;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :goto_1
    return-void
.end method

.method public static OooO0OO(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;)V
    .locals 1
    .param p0    # Lcom/ninja/engine/o0O0oo00;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/o0O0oOoO;->OooO0Oo(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static OooO0Oo(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;Landroid/widget/FrameLayout;)V
    .locals 0
    .param p0    # Lcom/ninja/engine/o0O0oo00;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/widget/FrameLayout;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o0O0oOoO;->OooOOO0(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOOoo()Landroid/widget/FrameLayout;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOOoo()Landroid/widget/FrameLayout;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1, p0}, Landroid/widget/FrameLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-boolean p2, Lcom/ninja/engine/o0O0oOoO;->OooO00o:Z

    .line 19
    .line 20
    if-nez p2, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/view/View;->getOverlay()Landroid/view/ViewOverlay;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1, p0}, Landroid/view/ViewOverlay;->add(Landroid/graphics/drawable/Drawable;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void

    .line 30
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 31
    .line 32
    const-string p1, "Trying to reference null customBadgeParent"

    .line 33
    .line 34
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0
.end method

.method public static OooO0o(Lcom/ninja/engine/o0O0oo00;Landroidx/appcompat/widget/Toolbar;ILandroid/widget/FrameLayout;)V
    .locals 1
    .param p0    # Lcom/ninja/engine/o0O0oo00;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroidx/appcompat/widget/Toolbar;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .param p3    # Landroid/widget/FrameLayout;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/o0O0oOoO$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0, p3}, Lcom/ninja/engine/o0O0oOoO$OooO00o;-><init>(Landroidx/appcompat/widget/Toolbar;ILcom/ninja/engine/o0O0oo00;Landroid/widget/FrameLayout;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static OooO0o0(Lcom/ninja/engine/o0O0oo00;Landroidx/appcompat/widget/Toolbar;I)V
    .locals 1
    .param p0    # Lcom/ninja/engine/o0O0oo00;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroidx/appcompat/widget/Toolbar;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, v0}, Lcom/ninja/engine/o0O0oOoO;->OooO0o(Lcom/ninja/engine/o0O0oo00;Landroidx/appcompat/widget/Toolbar;ILandroid/widget/FrameLayout;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static OooO0oO(Landroid/content/Context;Lcom/ninja/engine/wd;)Landroid/util/SparseArray;
    .locals 4
    .param p1    # Lcom/ninja/engine/wd;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/wd;",
            ")",
            "Landroid/util/SparseArray<",
            "Lcom/ninja/engine/o0O0oo00;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Landroid/util/SparseArray;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    invoke-static {p0, v3}, Lcom/ninja/engine/o0O0oo00;->OooO0oo(Landroid/content/Context;Lcom/ninja/engine/oo0oOOo$OooO00o;)Lcom/ninja/engine/o0O0oo00;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    const/4 v3, 0x0

    .line 35
    :goto_1
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return-object v0
.end method

.method public static OooO0oo(Landroid/util/SparseArray;)Lcom/ninja/engine/wd;
    .locals 4
    .param p0    # Landroid/util/SparseArray;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/ninja/engine/o0O0oo00;",
            ">;)",
            "Lcom/ninja/engine/wd;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/wd;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/wd;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {p0, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Lcom/ninja/engine/o0O0oo00;

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/ninja/engine/o0O0oo00;->Oooo00O()Lcom/ninja/engine/oo0oOOo$OooO00o;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const/4 v3, 0x0

    .line 31
    :goto_1
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return-object v0
.end method

.method public static OooOO0(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;)V
    .locals 1
    .param p0    # Lcom/ninja/engine/o0O0oo00;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-boolean v0, Lcom/ninja/engine/o0O0oOoO;->OooO00o:Z

    .line 5
    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOOoo()Landroid/widget/FrameLayout;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getOverlay()Landroid/view/ViewOverlay;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1, p0}, Landroid/view/ViewOverlay;->remove(Landroid/graphics/drawable/Drawable;)V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oo00;->OooOOoo()Landroid/widget/FrameLayout;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-virtual {p0, p1}, Landroid/widget/FrameLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 29
    .line 30
    .line 31
    :goto_1
    return-void
.end method

.method public static OooOO0O(Lcom/ninja/engine/o0O0oo00;Landroidx/appcompat/widget/Toolbar;I)V
    .locals 0
    .param p0    # Lcom/ninja/engine/o0O0oo00;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p1    # Landroidx/appcompat/widget/Toolbar;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {p1, p2}, Lcom/ninja/engine/oA;->OooO00o(Landroidx/appcompat/widget/Toolbar;I)Landroidx/appcompat/view/menu/ActionMenuItemView;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-static {p0}, Lcom/ninja/engine/o0O0oOoO;->OooOO0o(Lcom/ninja/engine/o0O0oo00;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p0, p1}, Lcom/ninja/engine/o0O0oOoO;->OooOO0(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, Lcom/ninja/engine/o0O0oOoO;->OooO(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string p1, "Trying to remove badge from a null menuItemView: "

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public static OooOO0o(Lcom/ninja/engine/o0O0oo00;)V
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0O0oo00;->Oooooo(I)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0O0oo00;->OoooooO(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static OooOOO(Lcom/ninja/engine/o0O0oo00;Landroid/content/res/Resources;)V
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0o;->o0Oo0o0O:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0O0oo00;->Oooooo(I)V

    .line 8
    .line 9
    .line 10
    sget v0, Lcom/ninja/engine/ak$OooO0o;->o0Oo0o0o:I

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O0oo00;->OoooooO(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static OooOOO0(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;Landroid/widget/FrameLayout;)V
    .locals 1
    .param p0    # Lcom/ninja/engine/o0O0oo00;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/widget/FrameLayout;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0O0oo00;->o0000(Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static OooOOOO(Landroid/graphics/Rect;FFFF)V
    .locals 2
    .param p0    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sub-float v0, p1, p3

    .line 2
    .line 3
    float-to-int v0, v0

    .line 4
    sub-float v1, p2, p4

    .line 5
    .line 6
    float-to-int v1, v1

    .line 7
    add-float/2addr p1, p3

    .line 8
    float-to-int p1, p1

    .line 9
    add-float/2addr p2, p4

    .line 10
    float-to-int p2, p2

    .line 11
    invoke-virtual {p0, v0, v1, p1, p2}, Landroid/graphics/Rect;->set(IIII)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
