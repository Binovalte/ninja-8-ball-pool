.class public Landroidx/cardview/widget/CardView$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0o0O0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/cardview/widget/CardView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public OooO00o:Landroid/graphics/drawable/Drawable;

.field public final synthetic OooO0O0:Landroidx/cardview/widget/CardView;


# direct methods
.method public constructor <init>(Landroidx/cardview/widget/CardView;)V
    .locals 0

    iput-object p1, p0, Landroidx/cardview/widget/CardView$OooO00o;->OooO0O0:Landroidx/cardview/widget/CardView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(IIII)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/cardview/widget/CardView$OooO00o;->OooO0O0:Landroidx/cardview/widget/CardView;

    iget-object v0, v0, Landroidx/cardview/widget/CardView;->OooOo:Landroid/graphics/Rect;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v0, p0, Landroidx/cardview/widget/CardView$OooO00o;->OooO0O0:Landroidx/cardview/widget/CardView;

    iget-object v1, v0, Landroidx/cardview/widget/CardView;->OooOo0o:Landroid/graphics/Rect;

    iget v2, v1, Landroid/graphics/Rect;->left:I

    add-int/2addr p1, v2

    iget v2, v1, Landroid/graphics/Rect;->top:I

    add-int/2addr p2, v2

    iget v2, v1, Landroid/graphics/Rect;->right:I

    add-int/2addr p3, v2

    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    add-int/2addr p4, v1

    invoke-static {v0, p1, p2, p3, p4}, Landroidx/cardview/widget/CardView;->OooO0o0(Landroidx/cardview/widget/CardView;IIII)V

    return-void
.end method

.method public OooO0O0(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/cardview/widget/CardView$OooO00o;->OooO0O0:Landroidx/cardview/widget/CardView;

    iget v1, v0, Landroidx/cardview/widget/CardView;->OooOo0:I

    if-le p1, v1, :cond_0

    invoke-static {v0, p1}, Landroidx/cardview/widget/CardView;->OooO0o(Landroidx/cardview/widget/CardView;I)V

    :cond_0
    iget-object p1, p0, Landroidx/cardview/widget/CardView$OooO00o;->OooO0O0:Landroidx/cardview/widget/CardView;

    iget v0, p1, Landroidx/cardview/widget/CardView;->OooOo0O:I

    if-le p2, v0, :cond_1

    invoke-static {p1, p2}, Landroidx/cardview/widget/CardView;->OooO0oO(Landroidx/cardview/widget/CardView;I)V

    :cond_1
    return-void
.end method

.method public OooO0OO(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iput-object p1, p0, Landroidx/cardview/widget/CardView$OooO00o;->OooO00o:Landroid/graphics/drawable/Drawable;

    iget-object v0, p0, Landroidx/cardview/widget/CardView$OooO00o;->OooO0O0:Landroidx/cardview/widget/CardView;

    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public OooO0Oo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/cardview/widget/CardView$OooO00o;->OooO0O0:Landroidx/cardview/widget/CardView;

    invoke-virtual {v0}, Landroidx/cardview/widget/CardView;->getPreventCornerOverlap()Z

    move-result v0

    return v0
.end method

.method public OooO0o()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/cardview/widget/CardView$OooO00o;->OooO00o:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/cardview/widget/CardView$OooO00o;->OooO0O0:Landroidx/cardview/widget/CardView;

    invoke-virtual {v0}, Landroidx/cardview/widget/CardView;->getUseCompatPadding()Z

    move-result v0

    return v0
.end method

.method public OooO0oO()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/cardview/widget/CardView$OooO00o;->OooO0O0:Landroidx/cardview/widget/CardView;

    return-object v0
.end method
