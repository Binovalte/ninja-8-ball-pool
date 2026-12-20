.class public Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;
.super Lcom/ninja/engine/O0OO0OO;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/widget/AppCompatSpinner$OooO0oo;


# annotations
.annotation build Lcom/ninja/engine/PH;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/widget/AppCompatSpinner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0o"
.end annotation


# instance fields
.field public o00O0O:Landroid/widget/ListAdapter;

.field public final o00Oo0:Landroid/graphics/Rect;

.field public o00Ooo:I

.field public final synthetic o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

.field public ooOO:Ljava/lang/CharSequence;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/AppCompatSpinner;Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-direct {p0, p2, p3, p4}, Lcom/ninja/engine/O0OO0OO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p2, Landroid/graphics/Rect;

    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    iput-object p2, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00Oo0:Landroid/graphics/Rect;

    invoke-virtual {p0, p1}, Lcom/ninja/engine/O0OO0OO;->OoooO0O(Landroid/view/View;)V

    const/4 p2, 0x1

    invoke-virtual {p0, p2}, Lcom/ninja/engine/O0OO0OO;->OooooO0(Z)V

    const/4 p2, 0x0

    invoke-virtual {p0, p2}, Lcom/ninja/engine/O0OO0OO;->Ooooooo(I)V

    new-instance p2, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o$OooO00o;

    invoke-direct {p2, p0, p1}, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o$OooO00o;-><init>(Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;Landroidx/appcompat/widget/AppCompatSpinner;)V

    invoke-virtual {p0, p2}, Lcom/ninja/engine/O0OO0OO;->OooooOo(Landroid/widget/AdapterView$OnItemClickListener;)V

    return-void
.end method

.method public static synthetic o00o0O(Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;)V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/O0OO0OO;->OooO00o()V

    return-void
.end method


# virtual methods
.method public OooO0oO()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->ooOO:Ljava/lang/CharSequence;

    return-object v0
.end method

.method public OooOO0(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->ooOO:Ljava/lang/CharSequence;

    return-void
.end method

.method public OooOOO(II)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/O0OO0OO;->OooO0OO()Z

    move-result v0

    invoke-virtual {p0}, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00ooo()V

    const/4 v1, 0x2

    invoke-virtual {p0, v1}, Lcom/ninja/engine/O0OO0OO;->OoooOoo(I)V

    invoke-super {p0}, Lcom/ninja/engine/O0OO0OO;->OooO00o()V

    invoke-virtual {p0}, Lcom/ninja/engine/O0OO0OO;->OooOO0O()Landroid/widget/ListView;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/widget/AbsListView;->setChoiceMode(I)V

    invoke-virtual {v1, p1}, Landroid/view/View;->setTextDirection(I)V

    invoke-virtual {v1, p2}, Landroid/view/View;->setTextAlignment(I)V

    iget-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {p1}, Landroid/widget/AdapterView;->getSelectedItemPosition()I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/O0OO0OO;->ooOO(I)V

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p1

    if-eqz p1, :cond_1

    new-instance p2, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o$OooO0O0;

    invoke-direct {p2, p0}, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o$OooO0O0;-><init>(Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;)V

    invoke-virtual {p1, p2}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    new-instance p1, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o$OooO0OO;

    invoke-direct {p1, p0, p2}, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o$OooO0OO;-><init>(Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    invoke-virtual {p0, p1}, Lcom/ninja/engine/O0OO0OO;->OooooOO(Landroid/widget/PopupWindow$OnDismissListener;)V

    :cond_1
    return-void
.end method

.method public OooOOO0(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00Ooo:I

    return-void
.end method

.method public OooOOOo()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00Ooo:I

    return v0
.end method

.method public OooOOo0(Landroid/widget/ListAdapter;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/O0OO0OO;->OooOOo0(Landroid/widget/ListAdapter;)V

    iput-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00O0O:Landroid/widget/ListAdapter;

    return-void
.end method

.method public o00ooo()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/O0OO0OO;->OooO()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    iget-object v1, v1, Landroidx/appcompat/widget/AppCompatSpinner;->OooOoO:Landroid/graphics/Rect;

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-static {v0}, Lcom/ninja/engine/rH;->OooO0O0(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    iget-object v0, v0, Landroidx/appcompat/widget/AppCompatSpinner;->OooOoO:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->right:I

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    iget-object v0, v0, Landroidx/appcompat/widget/AppCompatSpinner;->OooOoO:Landroid/graphics/Rect;

    iget v0, v0, Landroid/graphics/Rect;->left:I

    neg-int v0, v0

    goto :goto_0

    :cond_1
    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    iget-object v0, v0, Landroidx/appcompat/widget/AppCompatSpinner;->OooOoO:Landroid/graphics/Rect;

    const/4 v1, 0x0

    iput v1, v0, Landroid/graphics/Rect;->right:I

    iput v1, v0, Landroid/graphics/Rect;->left:I

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    move-result v1

    iget-object v2, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    move-result v2

    iget-object v3, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v3

    iget-object v4, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    iget v5, v4, Landroidx/appcompat/widget/AppCompatSpinner;->OooOoO0:I

    const/4 v6, -0x2

    if-ne v5, v6, :cond_3

    iget-object v5, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00O0O:Landroid/widget/ListAdapter;

    check-cast v5, Landroid/widget/SpinnerAdapter;

    invoke-virtual {p0}, Lcom/ninja/engine/O0OO0OO;->OooO()Landroid/graphics/drawable/Drawable;

    move-result-object v6

    invoke-virtual {v4, v5, v6}, Landroidx/appcompat/widget/AppCompatSpinner;->OooO00o(Landroid/widget/SpinnerAdapter;Landroid/graphics/drawable/Drawable;)I

    move-result v4

    iget-object v5, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v5

    iget v5, v5, Landroid/util/DisplayMetrics;->widthPixels:I

    iget-object v6, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    iget-object v6, v6, Landroidx/appcompat/widget/AppCompatSpinner;->OooOoO:Landroid/graphics/Rect;

    iget v7, v6, Landroid/graphics/Rect;->left:I

    sub-int/2addr v5, v7

    iget v6, v6, Landroid/graphics/Rect;->right:I

    sub-int/2addr v5, v6

    if-le v4, v5, :cond_2

    move v4, v5

    :cond_2
    sub-int v5, v3, v1

    sub-int/2addr v5, v2

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v4

    :goto_1
    invoke-virtual {p0, v4}, Lcom/ninja/engine/O0OO0OO;->OoooOO0(I)V

    goto :goto_2

    :cond_3
    const/4 v4, -0x1

    if-ne v5, v4, :cond_4

    sub-int v4, v3, v1

    sub-int/2addr v4, v2

    goto :goto_1

    :cond_4
    invoke-virtual {p0, v5}, Lcom/ninja/engine/O0OO0OO;->OoooOO0(I)V

    :goto_2
    iget-object v4, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00o0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-static {v4}, Lcom/ninja/engine/rH;->OooO0O0(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_5

    sub-int/2addr v3, v2

    invoke-virtual {p0}, Lcom/ninja/engine/O0OO0OO;->Oooo00o()I

    move-result v1

    sub-int/2addr v3, v1

    invoke-virtual {p0}, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->OooOOOo()I

    move-result v1

    sub-int/2addr v3, v1

    add-int/2addr v0, v3

    goto :goto_3

    :cond_5
    invoke-virtual {p0}, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->OooOOOo()I

    move-result v2

    add-int/2addr v1, v2

    add-int/2addr v0, v1

    :goto_3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/O0OO0OO;->OooO0o(I)V

    return-void
.end method

.method public oo000o(Landroid/view/View;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;->o00Oo0:Landroid/graphics/Rect;

    invoke-virtual {p1, v0}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method
