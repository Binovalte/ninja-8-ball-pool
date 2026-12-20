.class public final Landroidx/appcompat/view/menu/OooOO0o;
.super Lcom/ninja/engine/g6;
.source "SourceFile"

# interfaces
.implements Landroid/widget/PopupWindow$OnDismissListener;
.implements Landroid/widget/AdapterView$OnItemClickListener;
.implements Landroidx/appcompat/view/menu/OooOO0;
.implements Landroid/view/View$OnKeyListener;


# static fields
.field public static final Oooo0oO:I


# instance fields
.field public final OooOo:I

.field public final OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

.field public final OooOo00:Landroid/content/Context;

.field public final OooOo0O:Landroidx/appcompat/view/menu/OooO0Oo;

.field public final OooOo0o:Z

.field public final OooOoO:I

.field public final OooOoO0:I

.field public final OooOoOO:Lcom/ninja/engine/h6;

.field public final OooOoo:Landroid/view/View$OnAttachStateChangeListener;

.field public final OooOoo0:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

.field public OooOooO:Landroid/widget/PopupWindow$OnDismissListener;

.field public OooOooo:Landroid/view/View;

.field public Oooo0:Z

.field public Oooo000:Landroid/view/View;

.field public Oooo00O:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

.field public Oooo00o:Landroid/view/ViewTreeObserver;

.field public Oooo0O0:Z

.field public Oooo0OO:I

.field public Oooo0o:Z

.field public Oooo0o0:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget v0, Lcom/ninja/engine/yj$OooOO0;->OooOo00:I

    sput v0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0oO:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/View;IIZ)V
    .locals 3

    invoke-direct {p0}, Lcom/ninja/engine/g6;-><init>()V

    new-instance v0, Landroidx/appcompat/view/menu/OooOO0o$OooO00o;

    invoke-direct {v0, p0}, Landroidx/appcompat/view/menu/OooOO0o$OooO00o;-><init>(Landroidx/appcompat/view/menu/OooOO0o;)V

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoo0:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    new-instance v0, Landroidx/appcompat/view/menu/OooOO0o$OooO0O0;

    invoke-direct {v0, p0}, Landroidx/appcompat/view/menu/OooOO0o$OooO0O0;-><init>(Landroidx/appcompat/view/menu/OooOO0o;)V

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoo:Landroid/view/View$OnAttachStateChangeListener;

    const/4 v0, 0x0

    iput v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0o0:I

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo00:Landroid/content/Context;

    iput-object p2, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    iput-boolean p6, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0o:Z

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    new-instance v1, Landroidx/appcompat/view/menu/OooO0Oo;

    sget v2, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0oO:I

    invoke-direct {v1, p2, v0, p6, v2}, Landroidx/appcompat/view/menu/OooO0Oo;-><init>(Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/LayoutInflater;ZI)V

    iput-object v1, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0O:Landroidx/appcompat/view/menu/OooO0Oo;

    iput p4, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoO0:I

    iput p5, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoO:I

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p6

    invoke-virtual {p6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    div-int/lit8 v0, v0, 0x2

    sget v1, Lcom/ninja/engine/yj$OooO0o0;->OooOo:I

    invoke-virtual {p6, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p6

    invoke-static {v0, p6}, Ljava/lang/Math;->max(II)I

    move-result p6

    iput p6, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo:I

    iput-object p3, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOooo:Landroid/view/View;

    new-instance p3, Lcom/ninja/engine/h6;

    const/4 p6, 0x0

    invoke-direct {p3, p1, p6, p4, p5}, Lcom/ninja/engine/h6;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    iput-object p3, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {p2, p0, p1}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0OO(Landroidx/appcompat/view/menu/OooOO0;Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooOO0o;->OooOoo()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "StandardMenuPopup cannot be used without an anchor"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    if-eq p1, v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooOO0o;->dismiss()V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo00O:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V

    :cond_1
    return-void
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->OooO0OO()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooO0Oo(Z)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0O0:Z

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0O:Landroidx/appcompat/view/menu/OooO0Oo;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0Oo;->notifyDataSetChanged()V

    :cond_0
    return-void
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public OooO0oo(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo00O:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    return-void
.end method

.method public OooOO0(Landroid/os/Parcelable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOO0O()Landroid/widget/ListView;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->OooOO0O()Landroid/widget/ListView;

    move-result-object v0

    return-object v0
.end method

.method public OooOO0o(Landroidx/appcompat/view/menu/OooOOO0;)Z
    .locals 9

    .line 1
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0o0;->hasVisibleItems()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    new-instance v0, Landroidx/appcompat/view/menu/OooO;

    iget-object v3, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo00:Landroid/content/Context;

    iget-object v5, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo000:Landroid/view/View;

    iget-boolean v6, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0o:Z

    iget v7, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoO0:I

    iget v8, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoO:I

    move-object v2, v0

    move-object v4, p1

    invoke-direct/range {v2 .. v8}, Landroidx/appcompat/view/menu/OooO;-><init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/View;ZII)V

    iget-object v2, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo00O:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    invoke-virtual {v0, v2}, Landroidx/appcompat/view/menu/OooO;->OooO00o(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V

    invoke-static {p1}, Lcom/ninja/engine/g6;->OooOoOO(Landroidx/appcompat/view/menu/OooO0o0;)Z

    move-result v2

    invoke-virtual {v0, v2}, Landroidx/appcompat/view/menu/OooO;->OooO(Z)V

    iget-object v2, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOooO:Landroid/widget/PopupWindow$OnDismissListener;

    invoke-virtual {v0, v2}, Landroidx/appcompat/view/menu/OooO;->OooOO0O(Landroid/widget/PopupWindow$OnDismissListener;)V

    const/4 v2, 0x0

    iput-object v2, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOooO:Landroid/widget/PopupWindow$OnDismissListener;

    iget-object v2, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v2, v1}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0o(Z)V

    iget-object v2, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v2}, Lcom/ninja/engine/O0OO0OO;->OooO0Oo()I

    move-result v2

    iget-object v3, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v3}, Lcom/ninja/engine/O0OO0OO;->OooOOOO()I

    move-result v3

    iget v4, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0o0:I

    iget-object v5, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOooo:Landroid/view/View;

    invoke-virtual {v5}, Landroid/view/View;->getLayoutDirection()I

    move-result v5

    invoke-static {v4, v5}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    move-result v4

    and-int/lit8 v4, v4, 0x7

    const/4 v5, 0x5

    if-ne v4, v5, :cond_0

    iget-object v4, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOooo:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    move-result v4

    add-int/2addr v2, v4

    :cond_0
    invoke-virtual {v0, v2, v3}, Landroidx/appcompat/view/menu/OooO;->OooOOOo(II)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo00O:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0OO(Landroidx/appcompat/view/menu/OooO0o0;)Z

    :cond_1
    const/4 p1, 0x1

    return p1

    :cond_2
    return v1
.end method

.method public OooOOO()Landroid/os/Parcelable;
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public OooOOOO(Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOOoo(Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOooo:Landroid/view/View;

    return-void
.end method

.method public OooOo(Landroid/widget/PopupWindow$OnDismissListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOooO:Landroid/widget/PopupWindow$OnDismissListener;

    return-void
.end method

.method public OooOo0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0O:Landroidx/appcompat/view/menu/OooO0Oo;

    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0Oo;->OooO0o0(Z)V

    return-void
.end method

.method public OooOo0O(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0o0:I

    return-void
.end method

.method public OooOo0o(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/O0OO0OO;->OooO0o(I)V

    return-void
.end method

.method public OooOoO(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/O0OO0OO;->OooOO0o(I)V

    return-void
.end method

.method public OooOoO0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0o:Z

    return-void
.end method

.method public final OooOoo()Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooOO0o;->OooO0OO()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-boolean v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0:Z

    const/4 v2, 0x0

    if-nez v0, :cond_7

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOooo:Landroid/view/View;

    if-nez v0, :cond_1

    goto/16 :goto_1

    :cond_1
    iput-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo000:Landroid/view/View;

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0, p0}, Lcom/ninja/engine/O0OO0OO;->OooooOO(Landroid/widget/PopupWindow$OnDismissListener;)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0, p0}, Lcom/ninja/engine/O0OO0OO;->OooooOo(Landroid/widget/AdapterView$OnItemClickListener;)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/O0OO0OO;->OooooO0(Z)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo000:Landroid/view/View;

    iget-object v3, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo00o:Landroid/view/ViewTreeObserver;

    if-nez v3, :cond_2

    const/4 v3, 0x1

    goto :goto_0

    :cond_2
    const/4 v3, 0x0

    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v4

    iput-object v4, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo00o:Landroid/view/ViewTreeObserver;

    if-eqz v3, :cond_3

    iget-object v3, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoo0:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    invoke-virtual {v4, v3}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    :cond_3
    iget-object v3, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoo:Landroid/view/View$OnAttachStateChangeListener;

    invoke-virtual {v0, v3}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    iget-object v3, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v3, v0}, Lcom/ninja/engine/O0OO0OO;->OoooO0O(Landroid/view/View;)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    iget v3, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0o0:I

    invoke-virtual {v0, v3}, Lcom/ninja/engine/O0OO0OO;->OoooOOO(I)V

    iget-boolean v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0O0:Z

    const/4 v3, 0x0

    if-nez v0, :cond_4

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0O:Landroidx/appcompat/view/menu/OooO0Oo;

    iget-object v4, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo00:Landroid/content/Context;

    iget v5, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo:I

    invoke-static {v0, v3, v4, v5}, Lcom/ninja/engine/g6;->OooOOo(Landroid/widget/ListAdapter;Landroid/view/ViewGroup;Landroid/content/Context;I)I

    move-result v0

    iput v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0OO:I

    iput-boolean v1, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0O0:Z

    :cond_4
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    iget v4, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0OO:I

    invoke-virtual {v0, v4}, Lcom/ninja/engine/O0OO0OO;->OoooOO0(I)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    const/4 v4, 0x2

    invoke-virtual {v0, v4}, Lcom/ninja/engine/O0OO0OO;->OoooOoo(I)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {p0}, Lcom/ninja/engine/g6;->OooOOo0()Landroid/graphics/Rect;

    move-result-object v4

    invoke-virtual {v0, v4}, Lcom/ninja/engine/O0OO0OO;->OoooOOo(Landroid/graphics/Rect;)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->OooO00o()V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->OooOO0O()Landroid/widget/ListView;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    iget-boolean v4, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0o:Z

    if-eqz v4, :cond_6

    iget-object v4, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v4}, Landroidx/appcompat/view/menu/OooO0o0;->OooOoOO()Ljava/lang/CharSequence;

    move-result-object v4

    if-eqz v4, :cond_6

    iget-object v4, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo00:Landroid/content/Context;

    invoke-static {v4}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v4

    sget v5, Lcom/ninja/engine/yj$OooOO0;->OooOOoo:I

    invoke-virtual {v4, v5, v0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/FrameLayout;

    const v5, 0x1020016

    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    if-eqz v5, :cond_5

    iget-object v6, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v6}, Landroidx/appcompat/view/menu/OooO0o0;->OooOoOO()Ljava/lang/CharSequence;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_5
    invoke-virtual {v4, v2}, Landroid/view/View;->setEnabled(Z)V

    invoke-virtual {v0, v4, v3, v2}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;Ljava/lang/Object;Z)V

    :cond_6
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    iget-object v2, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0O:Landroidx/appcompat/view/menu/OooO0Oo;

    invoke-virtual {v0, v2}, Lcom/ninja/engine/O0OO0OO;->OooOOo0(Landroid/widget/ListAdapter;)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->OooO00o()V

    return v1

    :cond_7
    :goto_1
    return v2
.end method

.method public dismiss()V
    .locals 1

    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooOO0o;->OooO0OO()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoOO:Lcom/ninja/engine/h6;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->dismiss()V

    :cond_0
    return-void
.end method

.method public onDismiss()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo0:Z

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOo0:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->close()V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo00o:Landroid/view/ViewTreeObserver;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo000:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo00o:Landroid/view/ViewTreeObserver;

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo00o:Landroid/view/ViewTreeObserver;

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoo0:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeGlobalOnLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo00o:Landroid/view/ViewTreeObserver;

    :cond_1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->Oooo000:Landroid/view/View;

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOoo:Landroid/view/View$OnAttachStateChangeListener;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooOO0o;->OooOooO:Landroid/widget/PopupWindow$OnDismissListener;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Landroid/widget/PopupWindow$OnDismissListener;->onDismiss()V

    :cond_2
    return-void
.end method

.method public onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 0

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result p1

    const/4 p3, 0x1

    if-ne p1, p3, :cond_0

    const/16 p1, 0x52

    if-ne p2, p1, :cond_0

    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooOO0o;->dismiss()V

    return p3

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
