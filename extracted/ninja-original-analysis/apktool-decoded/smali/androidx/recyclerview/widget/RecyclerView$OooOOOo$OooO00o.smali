.class public Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/recyclerview/widget/OooOoo$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/RecyclerView$OooOOOo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView$OooOOOo;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooOO0(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public OooO0O0(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OooooO0(Landroid/view/View;)I

    move-result p1

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    sub-int/2addr p1, v0

    return p1
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0o()I

    move-result v0

    return v0
.end method

.method public OooO0Oo()I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o000000()I

    move-result v0

    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00oO0O()I

    move-result v1

    sub-int/2addr v0, v1

    return v0
.end method

.method public OooO0o0(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    iget-object v1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Oooooo0(Landroid/view/View;)I

    move-result p1

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr p1, v0

    return p1
.end method
