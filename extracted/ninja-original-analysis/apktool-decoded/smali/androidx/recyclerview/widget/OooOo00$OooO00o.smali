.class public Landroidx/recyclerview/widget/OooOo00$OooO00o;
.super Landroidx/recyclerview/widget/OooOo00;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/recyclerview/widget/OooOo00;->OooO00o(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)Landroidx/recyclerview/widget/OooOo00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroidx/recyclerview/widget/OooOo00;-><init>(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;Landroidx/recyclerview/widget/OooOo00$OooO00o;)V

    return-void
.end method


# virtual methods
.method public OooO()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000()I

    move-result v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0O()I

    move-result v1

    sub-int/2addr v0, v1

    return v0
.end method

.method public OooO0Oo(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Oooooo0(Landroid/view/View;)I

    move-result p1

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr p1, v0

    return p1
.end method

.method public OooO0o(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooooOO(Landroid/view/View;)I

    move-result p1

    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    add-int/2addr p1, v1

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr p1, v0

    return p1
.end method

.method public OooO0o0(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooooOo(Landroid/view/View;)I

    move-result p1

    iget v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    add-int/2addr p1, v1

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr p1, v0

    return p1
.end method

.method public OooO0oO(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooooO0(Landroid/view/View;)I

    move-result p1

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    sub-int/2addr p1, v0

    return p1
.end method

.method public OooO0oo()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000()I

    move-result v0

    return v0
.end method

.method public OooOO0()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0O()I

    move-result v0

    return v0
.end method

.method public OooOO0o()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000O()I

    move-result v0

    return v0
.end method

.method public OooOOO()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0o()I

    move-result v0

    return v0
.end method

.method public OooOOO0()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0OoOo0()I

    move-result v0

    return v0
.end method

.method public OooOOOO()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000()I

    move-result v0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0o()I

    move-result v1

    sub-int/2addr v0, v1

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0O()I

    move-result v1

    sub-int/2addr v0, v1

    return v0
.end method

.method public OooOOo(Landroid/view/View;)I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    const/4 v1, 0x1

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOo00;->OooO0OO:Landroid/graphics/Rect;

    invoke-virtual {v0, p1, v1, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OOo(Landroid/view/View;ZLandroid/graphics/Rect;)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOo00;->OooO0OO:Landroid/graphics/Rect;

    iget p1, p1, Landroid/graphics/Rect;->left:I

    return p1
.end method

.method public OooOOo0(Landroid/view/View;)I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    const/4 v1, 0x1

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOo00;->OooO0OO:Landroid/graphics/Rect;

    invoke-virtual {v0, p1, v1, v2}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000OOo(Landroid/view/View;ZLandroid/graphics/Rect;)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOo00;->OooO0OO:Landroid/graphics/Rect;

    iget p1, p1, Landroid/graphics/Rect;->right:I

    return p1
.end method

.method public OooOOoo(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->offsetLeftAndRight(I)V

    return-void
.end method

.method public OooOo00(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOo00;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0000OO0(I)V

    return-void
.end method
