.class public final Landroidx/appcompat/view/menu/OooO0O0;
.super Lcom/ninja/engine/g6;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooOO0;
.implements Landroid/view/View$OnKeyListener;
.implements Landroid/widget/PopupWindow$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;,
        Landroidx/appcompat/view/menu/OooO0O0$OooO0o0;
    }
.end annotation


# static fields
.field public static final OoooO:I

.field public static final OoooOO0:I = 0x0

.field public static final OoooOOO:I = 0xc8

.field public static final o000oOoO:I = 0x1


# instance fields
.field public final OooOo:Z

.field public final OooOo0:I

.field public final OooOo00:Landroid/content/Context;

.field public final OooOo0O:I

.field public final OooOo0o:I

.field public final OooOoO:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/appcompat/view/menu/OooO0o0;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOoO0:Landroid/os/Handler;

.field public final OooOoOO:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOoo:Landroid/view/View$OnAttachStateChangeListener;

.field public final OooOoo0:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

.field public final OooOooO:Lcom/ninja/engine/d6;

.field public OooOooo:I

.field public Oooo:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

.field public Oooo0:I

.field public Oooo000:I

.field public Oooo00O:Landroid/view/View;

.field public Oooo00o:Landroid/view/View;

.field public Oooo0O0:Z

.field public Oooo0OO:Z

.field public Oooo0o:I

.field public Oooo0o0:I

.field public Oooo0oO:Z

.field public Oooo0oo:Z

.field public OoooO0:Landroid/widget/PopupWindow$OnDismissListener;

.field public OoooO00:Landroid/view/ViewTreeObserver;

.field public OoooO0O:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget v0, Lcom/ninja/engine/yj$OooOO0;->OooOO0o:I

    sput v0, Landroidx/appcompat/view/menu/OooO0O0;->OoooO:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/view/View;IIZ)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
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

    invoke-direct {p0}, Lcom/ninja/engine/g6;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoO:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    new-instance v0, Landroidx/appcompat/view/menu/OooO0O0$OooO00o;

    invoke-direct {v0, p0}, Landroidx/appcompat/view/menu/OooO0O0$OooO00o;-><init>(Landroidx/appcompat/view/menu/OooO0O0;)V

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoo0:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    new-instance v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0O0;

    invoke-direct {v0, p0}, Landroidx/appcompat/view/menu/OooO0O0$OooO0O0;-><init>(Landroidx/appcompat/view/menu/OooO0O0;)V

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoo:Landroid/view/View$OnAttachStateChangeListener;

    new-instance v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;

    invoke-direct {v0, p0}, Landroidx/appcompat/view/menu/OooO0O0$OooO0OO;-><init>(Landroidx/appcompat/view/menu/OooO0O0;)V

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOooO:Lcom/ninja/engine/d6;

    const/4 v0, 0x0

    iput v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOooo:I

    iput v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo000:I

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo00:Landroid/content/Context;

    iput-object p2, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00O:Landroid/view/View;

    iput p3, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo0O:I

    iput p4, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo0o:I

    iput-boolean p5, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo:Z

    iput-boolean v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0oO:Z

    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00O()I

    move-result p2

    iput p2, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0:I

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p2

    iget p2, p2, Landroid/util/DisplayMetrics;->widthPixels:I

    div-int/lit8 p2, p2, 0x2

    sget p3, Lcom/ninja/engine/yj$OooO0o0;->OooOo:I

    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo0:I

    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoO0:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0O0;->OooO0OO()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {p0, v1}, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0(Landroidx/appcompat/view/menu/OooO0o0;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00O:Landroid/view/View;

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00o:Landroid/view/View;

    if-eqz v0, :cond_4

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OoooO00:Landroid/view/ViewTreeObserver;

    if-nez v1, :cond_2

    const/4 v1, 0x1

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iput-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OoooO00:Landroid/view/ViewTreeObserver;

    if-eqz v1, :cond_3

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoo0:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    :cond_3
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00o:Landroid/view/View;

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoo:Landroid/view/View$OnAttachStateChangeListener;

    invoke-virtual {v0, v1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    :cond_4
    return-void
.end method

.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, Landroidx/appcompat/view/menu/OooO0O0;->OooOooO(Landroidx/appcompat/view/menu/OooO0o0;)I

    move-result v0

    if-gez v0, :cond_0

    return-void

    :cond_0
    add-int/lit8 v1, v0, 0x1

    iget-object v2, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x0

    if-ge v1, v2, :cond_1

    iget-object v2, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iget-object v1, v1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v1, v3}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0o(Z)V

    :cond_1
    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iget-object v1, v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v1, p0}, Landroidx/appcompat/view/menu/OooO0o0;->OoooO(Landroidx/appcompat/view/menu/OooOO0;)V

    iget-boolean v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OoooO0O:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    iget-object v1, v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o:Lcom/ninja/engine/h6;

    invoke-virtual {v1, v2}, Lcom/ninja/engine/h6;->o00ooo(Ljava/lang/Object;)V

    iget-object v1, v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o:Lcom/ninja/engine/h6;

    invoke-virtual {v1, v3}, Lcom/ninja/engine/O0OO0OO;->OoooO(I)V

    :cond_2
    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o:Lcom/ninja/engine/h6;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->dismiss()V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_3

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    add-int/lit8 v4, v0, -0x1

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iget v1, v1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO0OO:I

    :goto_0
    iput v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0:I

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00O()I

    move-result v1

    goto :goto_0

    :goto_1
    if-nez v0, :cond_7

    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0O0;->dismiss()V

    iget-object p2, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    if-eqz p2, :cond_4

    const/4 v0, 0x1

    invoke-interface {p2, p1, v0}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V

    :cond_4
    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OoooO00:Landroid/view/ViewTreeObserver;

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result p1

    if-eqz p1, :cond_5

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OoooO00:Landroid/view/ViewTreeObserver;

    iget-object p2, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoo0:Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;

    invoke-virtual {p1, p2}, Landroid/view/ViewTreeObserver;->removeGlobalOnLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    :cond_5
    iput-object v2, p0, Landroidx/appcompat/view/menu/OooO0O0;->OoooO00:Landroid/view/ViewTreeObserver;

    :cond_6
    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00o:Landroid/view/View;

    iget-object p2, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoo:Landroid/view/View$OnAttachStateChangeListener;

    invoke-virtual {p1, p2}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OoooO0:Landroid/widget/PopupWindow$OnDismissListener;

    invoke-interface {p1}, Landroid/widget/PopupWindow$OnDismissListener;->onDismiss()V

    goto :goto_2

    :cond_7
    if-eqz p2, :cond_8

    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iget-object p1, p1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {p1, v3}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0o(Z)V

    :cond_8
    :goto_2
    return-void
.end method

.method public OooO0OO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    if-lez v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iget-object v0, v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o:Lcom/ninja/engine/h6;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->OooO0OO()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public OooO0Oo(Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o()Landroid/widget/ListView;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/g6;->OooOoo0(Landroid/widget/ListAdapter;)Landroidx/appcompat/view/menu/OooO0Oo;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0Oo;->notifyDataSetChanged()V

    goto :goto_0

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
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    return-void
.end method

.method public OooOO0(Landroid/os/Parcelable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOO0O()Landroid/widget/ListView;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o()Landroid/widget/ListView;

    move-result-object v0

    :goto_0
    return-object v0
.end method

.method public OooOO0o(Landroidx/appcompat/view/menu/OooOOO0;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iget-object v3, v1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    if-ne p1, v3, :cond_0

    invoke-virtual {v1}, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o()Landroid/widget/ListView;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    return v2

    :cond_1
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0o0;->hasVisibleItems()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p0, p1}, Landroidx/appcompat/view/menu/OooO0O0;->OooOOOO(Landroidx/appcompat/view/menu/OooO0o0;)V

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    if-eqz v0, :cond_2

    invoke-interface {v0, p1}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0OO(Landroidx/appcompat/view/menu/OooO0o0;)Z

    :cond_2
    return v2

    :cond_3
    const/4 p1, 0x0

    return p1
.end method

.method public OooOOO()Landroid/os/Parcelable;
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public OooOOOO(Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo00:Landroid/content/Context;

    invoke-virtual {p1, p0, v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0OO(Landroidx/appcompat/view/menu/OooOO0;Landroid/content/Context;)V

    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0O0;->OooO0OO()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0(Landroidx/appcompat/view/menu/OooO0o0;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoO:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_0
    return-void
.end method

.method public OooOOOo()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public OooOOoo(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00O:Landroid/view/View;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00O:Landroid/view/View;

    iget v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOooo:I

    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    move-result p1

    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oo0oo;->OooO0Oo(II)I

    move-result p1

    iput p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo000:I

    :cond_0
    return-void
.end method

.method public OooOo(Landroid/widget/PopupWindow$OnDismissListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OoooO0:Landroid/widget/PopupWindow$OnDismissListener;

    return-void
.end method

.method public OooOo0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0oO:Z

    return-void
.end method

.method public OooOo0O(I)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOooo:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOooo:I

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00O:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    move-result v0

    invoke-static {p1, v0}, Lcom/ninja/engine/oo0oo0oo;->OooO0Oo(II)I

    move-result p1

    iput p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo000:I

    :cond_0
    return-void
.end method

.method public OooOo0o(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0O0:Z

    iput p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0o0:I

    return-void
.end method

.method public OooOoO(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0OO:Z

    iput p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0o:I

    return-void
.end method

.method public OooOoO0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0oo:Z

    return-void
.end method

.method public final OooOoo()Lcom/ninja/engine/h6;
    .locals 5

    .line 1
    new-instance v0, Lcom/ninja/engine/h6;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo00:Landroid/content/Context;

    .line 4
    .line 5
    iget v2, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo0O:I

    .line 6
    .line 7
    iget v3, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo0o:I

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v4, v2, v3}, Lcom/ninja/engine/h6;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOooO:Lcom/ninja/engine/d6;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/ninja/engine/h6;->oo000o(Lcom/ninja/engine/d6;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p0}, Lcom/ninja/engine/O0OO0OO;->OooooOo(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Lcom/ninja/engine/O0OO0OO;->OooooOO(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00O:Landroid/view/View;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/ninja/engine/O0OO0OO;->OoooO0O(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    iget v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo000:I

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/ninja/engine/O0OO0OO;->OoooOOO(I)V

    .line 32
    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    invoke-virtual {v0, v1}, Lcom/ninja/engine/O0OO0OO;->OooooO0(Z)V

    .line 36
    .line 37
    .line 38
    const/4 v1, 0x2

    .line 39
    invoke-virtual {v0, v1}, Lcom/ninja/engine/O0OO0OO;->OoooOoo(I)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method

.method public final OooOooO(Landroidx/appcompat/view/menu/OooO0o0;)I
    .locals 3
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    iget-object v2, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iget-object v2, v2, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    if-ne p1, v2, :cond_0

    return v1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, -0x1

    return p1
.end method

.method public final OooOooo(Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/view/menu/OooO0o0;)Landroid/view/MenuItem;
    .locals 4
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0o0;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    invoke-virtual {p1, v1}, Landroidx/appcompat/view/menu/OooO0o0;->getItem(I)Landroid/view/MenuItem;

    move-result-object v2

    invoke-interface {v2}, Landroid/view/MenuItem;->hasSubMenu()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Landroid/view/MenuItem;->getSubMenu()Landroid/view/SubMenu;

    move-result-object v3

    if-ne p2, v3, :cond_0

    return-object v2

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final Oooo0(Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 14
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo00:Landroid/content/Context;

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    new-instance v1, Landroidx/appcompat/view/menu/OooO0Oo;

    iget-boolean v2, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo:Z

    sget v3, Landroidx/appcompat/view/menu/OooO0O0;->OoooO:I

    invoke-direct {v1, p1, v0, v2, v3}, Landroidx/appcompat/view/menu/OooO0Oo;-><init>(Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/LayoutInflater;ZI)V

    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0O0;->OooO0OO()Z

    move-result v2

    const/4 v3, 0x1

    if-nez v2, :cond_0

    iget-boolean v2, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0oO:Z

    if-eqz v2, :cond_0

    invoke-virtual {v1, v3}, Landroidx/appcompat/view/menu/OooO0Oo;->OooO0o0(Z)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0O0;->OooO0OO()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {p1}, Lcom/ninja/engine/g6;->OooOoOO(Landroidx/appcompat/view/menu/OooO0o0;)Z

    move-result v2

    invoke-virtual {v1, v2}, Landroidx/appcompat/view/menu/OooO0Oo;->OooO0o0(Z)V

    :cond_1
    :goto_0
    iget-object v2, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo00:Landroid/content/Context;

    iget v4, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOo0:I

    const/4 v5, 0x0

    invoke-static {v1, v5, v2, v4}, Lcom/ninja/engine/g6;->OooOOo(Landroid/widget/ListAdapter;Landroid/view/ViewGroup;Landroid/content/Context;I)I

    move-result v2

    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0O0;->OooOoo()Lcom/ninja/engine/h6;

    move-result-object v4

    invoke-virtual {v4, v1}, Lcom/ninja/engine/O0OO0OO;->OooOOo0(Landroid/widget/ListAdapter;)V

    invoke-virtual {v4, v2}, Lcom/ninja/engine/O0OO0OO;->OoooOO0(I)V

    iget v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo000:I

    invoke-virtual {v4, v1}, Lcom/ninja/engine/O0OO0OO;->OoooOOO(I)V

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-lez v1, :cond_2

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v6

    sub-int/2addr v6, v3

    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    invoke-virtual {p0, v1, p1}, Landroidx/appcompat/view/menu/OooO0O0;->Oooo000(Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;Landroidx/appcompat/view/menu/OooO0o0;)Landroid/view/View;

    move-result-object v6

    goto :goto_1

    :cond_2
    move-object v1, v5

    move-object v6, v1

    :goto_1
    const/4 v7, 0x0

    if-eqz v6, :cond_9

    invoke-virtual {v4, v7}, Lcom/ninja/engine/h6;->o00oO0o(Z)V

    invoke-virtual {v4, v5}, Lcom/ninja/engine/h6;->o00o0O(Ljava/lang/Object;)V

    invoke-virtual {p0, v2}, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00o(I)I

    move-result v8

    if-ne v8, v3, :cond_3

    const/4 v9, 0x1

    goto :goto_2

    :cond_3
    const/4 v9, 0x0

    :goto_2
    iput v8, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0:I

    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v10, 0x1a

    const/4 v11, 0x5

    if-lt v8, v10, :cond_4

    invoke-virtual {v4, v6}, Lcom/ninja/engine/O0OO0OO;->OoooO0O(Landroid/view/View;)V

    const/4 v8, 0x0

    const/4 v12, 0x0

    goto :goto_3

    :cond_4
    const/4 v8, 0x2

    new-array v10, v8, [I

    iget-object v12, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00O:Landroid/view/View;

    invoke-virtual {v12, v10}, Landroid/view/View;->getLocationOnScreen([I)V

    new-array v8, v8, [I

    invoke-virtual {v6, v8}, Landroid/view/View;->getLocationOnScreen([I)V

    iget v12, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo000:I

    and-int/lit8 v12, v12, 0x7

    if-ne v12, v11, :cond_5

    aget v12, v10, v7

    iget-object v13, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00O:Landroid/view/View;

    invoke-virtual {v13}, Landroid/view/View;->getWidth()I

    move-result v13

    add-int/2addr v12, v13

    aput v12, v10, v7

    aget v12, v8, v7

    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    move-result v13

    add-int/2addr v12, v13

    aput v12, v8, v7

    :cond_5
    aget v12, v8, v7

    aget v13, v10, v7

    sub-int/2addr v12, v13

    aget v8, v8, v3

    aget v10, v10, v3

    sub-int/2addr v8, v10

    :goto_3
    iget v10, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo000:I

    and-int/2addr v10, v11

    if-ne v10, v11, :cond_8

    if-eqz v9, :cond_6

    :goto_4
    add-int/2addr v12, v2

    goto :goto_5

    :cond_6
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    move-result v2

    :cond_7
    sub-int/2addr v12, v2

    goto :goto_5

    :cond_8
    if-eqz v9, :cond_7

    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    move-result v2

    goto :goto_4

    :goto_5
    invoke-virtual {v4, v12}, Lcom/ninja/engine/O0OO0OO;->OooO0o(I)V

    invoke-virtual {v4, v3}, Lcom/ninja/engine/O0OO0OO;->Oooooo(Z)V

    invoke-virtual {v4, v8}, Lcom/ninja/engine/O0OO0OO;->OooOO0o(I)V

    goto :goto_6

    :cond_9
    iget-boolean v2, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0O0:Z

    if-eqz v2, :cond_a

    iget v2, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0o0:I

    invoke-virtual {v4, v2}, Lcom/ninja/engine/O0OO0OO;->OooO0o(I)V

    :cond_a
    iget-boolean v2, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0OO:Z

    if-eqz v2, :cond_b

    iget v2, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0o:I

    invoke-virtual {v4, v2}, Lcom/ninja/engine/O0OO0OO;->OooOO0o(I)V

    :cond_b
    invoke-virtual {p0}, Lcom/ninja/engine/g6;->OooOOo0()Landroid/graphics/Rect;

    move-result-object v2

    invoke-virtual {v4, v2}, Lcom/ninja/engine/O0OO0OO;->OoooOOo(Landroid/graphics/Rect;)V

    :goto_6
    new-instance v2, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iget v3, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0:I

    invoke-direct {v2, v4, p1, v3}, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;-><init>(Lcom/ninja/engine/h6;Landroidx/appcompat/view/menu/OooO0o0;I)V

    iget-object v3, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4}, Lcom/ninja/engine/O0OO0OO;->OooO00o()V

    invoke-virtual {v4}, Lcom/ninja/engine/O0OO0OO;->OooOO0O()Landroid/widget/ListView;

    move-result-object v2

    invoke-virtual {v2, p0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    if-nez v1, :cond_c

    iget-boolean v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0oo:Z

    if-eqz v1, :cond_c

    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0o0;->OooOoOO()Ljava/lang/CharSequence;

    move-result-object v1

    if-eqz v1, :cond_c

    sget v1, Lcom/ninja/engine/yj$OooOO0;->OooOOoo:I

    invoke-virtual {v0, v1, v2, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout;

    const v1, 0x1020016

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {v0, v7}, Landroid/view/View;->setEnabled(Z)V

    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0o0;->OooOoOO()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v2, v0, v5, v7}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;Ljava/lang/Object;Z)V

    invoke-virtual {v4}, Lcom/ninja/engine/O0OO0OO;->OooO00o()V

    :cond_c
    return-void
.end method

.method public final Oooo000(Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;Landroidx/appcompat/view/menu/OooO0o0;)Landroid/view/View;
    .locals 7
    .param p1    # Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p1, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {p0, v0, p2}, Landroidx/appcompat/view/menu/OooO0O0;->OooOooo(Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/view/menu/OooO0o0;)Landroid/view/MenuItem;

    move-result-object p2

    const/4 v0, 0x0

    if-nez p2, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o()Landroid/widget/ListView;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v1

    instance-of v2, v1, Landroid/widget/HeaderViewListAdapter;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    check-cast v1, Landroid/widget/HeaderViewListAdapter;

    invoke-virtual {v1}, Landroid/widget/HeaderViewListAdapter;->getHeadersCount()I

    move-result v2

    invoke-virtual {v1}, Landroid/widget/HeaderViewListAdapter;->getWrappedAdapter()Landroid/widget/ListAdapter;

    move-result-object v1

    check-cast v1, Landroidx/appcompat/view/menu/OooO0Oo;

    goto :goto_0

    :cond_1
    check-cast v1, Landroidx/appcompat/view/menu/OooO0Oo;

    const/4 v2, 0x0

    :goto_0
    invoke-virtual {v1}, Landroidx/appcompat/view/menu/OooO0Oo;->getCount()I

    move-result v4

    :goto_1
    const/4 v5, -0x1

    if-ge v3, v4, :cond_3

    invoke-virtual {v1, v3}, Landroidx/appcompat/view/menu/OooO0Oo;->OooO0Oo(I)Landroidx/appcompat/view/menu/OooO0oo;

    move-result-object v6

    if-ne p2, v6, :cond_2

    goto :goto_2

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_3
    const/4 v3, -0x1

    :goto_2
    if-ne v3, v5, :cond_4

    return-object v0

    :cond_4
    add-int/2addr v3, v2

    invoke-virtual {p1}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    move-result p2

    sub-int/2addr v3, p2

    if-ltz v3, :cond_6

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p2

    if-lt v3, p2, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_6
    :goto_3
    return-object v0
.end method

.method public final Oooo00O()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00O:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    const/4 v1, 0x0

    :cond_0
    return v1
.end method

.method public final Oooo00o(I)I
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o()Landroid/widget/ListView;

    move-result-object v0

    const/4 v1, 0x2

    new-array v1, v1, [I

    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    iget-object v4, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo00o:Landroid/view/View;

    invoke-virtual {v4, v3}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    iget v4, p0, Landroidx/appcompat/view/menu/OooO0O0;->Oooo0:I

    const/4 v5, 0x0

    if-ne v4, v2, :cond_1

    aget v1, v1, v5

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    add-int/2addr v1, v0

    add-int/2addr v1, p1

    iget p1, v3, Landroid/graphics/Rect;->right:I

    if-le v1, p1, :cond_0

    return v5

    :cond_0
    return v2

    :cond_1
    aget v0, v1, v5

    sub-int/2addr v0, p1

    if-gez v0, :cond_2

    return v2

    :cond_2
    return v5
.end method

.method public dismiss()V
    .locals 4

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_1

    iget-object v1, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    new-array v2, v0, [Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    invoke-interface {v1, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_1

    aget-object v2, v1, v0

    iget-object v3, v2, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o:Lcom/ninja/engine/h6;

    invoke-virtual {v3}, Lcom/ninja/engine/O0OO0OO;->OooO0OO()Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v2, v2, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o:Lcom/ninja/engine/h6;

    invoke-virtual {v2}, Lcom/ninja/engine/O0OO0OO;->dismiss()V

    :cond_0
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public onDismiss()V
    .locals 5

    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    iget-object v3, p0, Landroidx/appcompat/view/menu/OooO0O0;->OooOoOO:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;

    iget-object v4, v3, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o:Lcom/ninja/engine/h6;

    invoke-virtual {v4}, Lcom/ninja/engine/O0OO0OO;->OooO0OO()Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_1
    if-eqz v3, :cond_2

    iget-object v0, v3, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    invoke-virtual {v0, v1}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0o(Z)V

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

    invoke-virtual {p0}, Landroidx/appcompat/view/menu/OooO0O0;->dismiss()V

    return p3

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
