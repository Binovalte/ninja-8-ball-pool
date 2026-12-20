.class public abstract Landroidx/recyclerview/widget/OooOOO0$OooO;
.super Landroidx/recyclerview/widget/OooOOO0$OooO0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooOOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "OooO"
.end annotation


# instance fields
.field public OooO:I

.field public OooOO0:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    invoke-direct {p0}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;-><init>()V

    iput p2, p0, Landroidx/recyclerview/widget/OooOOO0$OooO;->OooO:I

    iput p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO;->OooOO0:I

    return-void
.end method


# virtual methods
.method public OooOO0o(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)I
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/OooOOO0$OooO;->OooOooo(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)I

    move-result v0

    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/OooOOO0$OooO;->Oooo000(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)I

    move-result p1

    invoke-static {v0, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOo0O(II)I

    move-result p1

    return p1
.end method

.method public OooOooo(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)I
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO;->OooOO0:I

    return p1
.end method

.method public Oooo000(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)I
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO;->OooO:I

    return p1
.end method

.method public Oooo00O(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO;->OooOO0:I

    return-void
.end method

.method public Oooo00o(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO;->OooO:I

    return-void
.end method
