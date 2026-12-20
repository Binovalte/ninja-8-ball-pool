.class public Landroidx/recyclerview/widget/OooOOo$OooO00o;
.super Landroidx/recyclerview/widget/RecyclerView$OooOO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooOOo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/recyclerview/widget/OooOOo;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooOOo;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOO0;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    move-result v1

    iput v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0o0:I

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0Oo:Landroidx/recyclerview/widget/OooOOo$OooO0O0;

    invoke-interface {v1, v0}, Landroidx/recyclerview/widget/OooOOo$OooO0O0;->OooO0o(Landroidx/recyclerview/widget/OooOOo;)V

    return-void
.end method

.method public OooO0O0(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0Oo:Landroidx/recyclerview/widget/OooOOo$OooO0O0;

    const/4 v2, 0x0

    invoke-interface {v1, v0, p1, p2, v2}, Landroidx/recyclerview/widget/OooOOo$OooO0O0;->OooO0O0(Landroidx/recyclerview/widget/OooOOo;IILjava/lang/Object;)V

    return-void
.end method

.method public OooO0OO(IILjava/lang/Object;)V
    .locals 2
    .param p3    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0Oo:Landroidx/recyclerview/widget/OooOOo$OooO0O0;

    invoke-interface {v1, v0, p1, p2, p3}, Landroidx/recyclerview/widget/OooOOo$OooO0O0;->OooO0O0(Landroidx/recyclerview/widget/OooOOo;IILjava/lang/Object;)V

    return-void
.end method

.method public OooO0Oo(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0o0:I

    add-int/2addr v1, p2

    iput v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0o0:I

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0Oo:Landroidx/recyclerview/widget/OooOOo$OooO0O0;

    invoke-interface {v1, v0, p1, p2}, Landroidx/recyclerview/widget/OooOOo$OooO0O0;->OooO0Oo(Landroidx/recyclerview/widget/OooOOo;II)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget p2, p1, Landroidx/recyclerview/widget/OooOOo;->OooO0o0:I

    if-lez p2, :cond_0

    iget-object p1, p1, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOO0()Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    move-result-object p1

    sget-object p2, Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;->OooOo00:Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    if-ne p1, p2, :cond_0

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget-object p2, p1, Landroidx/recyclerview/widget/OooOOo;->OooO0Oo:Landroidx/recyclerview/widget/OooOOo$OooO0O0;

    invoke-interface {p2, p1}, Landroidx/recyclerview/widget/OooOOo$OooO0O0;->OooO00o(Landroidx/recyclerview/widget/OooOOo;)V

    :cond_0
    return-void
.end method

.method public OooO0o(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0o0:I

    sub-int/2addr v1, p2

    iput v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0o0:I

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0Oo:Landroidx/recyclerview/widget/OooOOo$OooO0O0;

    invoke-interface {v1, v0, p1, p2}, Landroidx/recyclerview/widget/OooOOo$OooO0O0;->OooO0oO(Landroidx/recyclerview/widget/OooOOo;II)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget p2, p1, Landroidx/recyclerview/widget/OooOOo;->OooO0o0:I

    const/4 v0, 0x1

    if-ge p2, v0, :cond_0

    iget-object p1, p1, Landroidx/recyclerview/widget/OooOOo;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOO0()Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    move-result-object p1

    sget-object p2, Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;->OooOo00:Landroidx/recyclerview/widget/RecyclerView$OooO0oo$OooO00o;

    if-ne p1, p2, :cond_0

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget-object p2, p1, Landroidx/recyclerview/widget/OooOOo;->OooO0Oo:Landroidx/recyclerview/widget/OooOOo$OooO0O0;

    invoke-interface {p2, p1}, Landroidx/recyclerview/widget/OooOOo$OooO0O0;->OooO00o(Landroidx/recyclerview/widget/OooOOo;)V

    :cond_0
    return-void
.end method

.method public OooO0o0(III)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    if-ne p3, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string p3, "moving more than 1 item is not supported in RecyclerView"

    invoke-static {v0, p3}, Lcom/ninja/engine/ih;->OooO0O0(ZLjava/lang/Object;)V

    iget-object p3, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget-object v0, p3, Landroidx/recyclerview/widget/OooOOo;->OooO0Oo:Landroidx/recyclerview/widget/OooOOo$OooO0O0;

    invoke-interface {v0, p3, p1, p2}, Landroidx/recyclerview/widget/OooOOo$OooO0O0;->OooO0o0(Landroidx/recyclerview/widget/OooOOo;II)V

    return-void
.end method

.method public OooO0oO()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOo;

    iget-object v1, v0, Landroidx/recyclerview/widget/OooOOo;->OooO0Oo:Landroidx/recyclerview/widget/OooOOo$OooO0O0;

    invoke-interface {v1, v0}, Landroidx/recyclerview/widget/OooOOo$OooO0O0;->OooO00o(Landroidx/recyclerview/widget/OooOOo;)V

    return-void
.end method
