.class public Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/RecyclerView$OooOoo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# static fields
.field public static final OooO0oo:I = -0x80000000


# instance fields
.field public OooO00o:I

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:I

.field public OooO0o:Z

.field public OooO0o0:Landroid/view/animation/Interpolator;

.field public OooO0oO:I


# direct methods
.method public constructor <init>(II)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    const/high16 v0, -0x80000000

    const/4 v1, 0x0

    invoke-direct {p0, p1, p2, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;-><init>(IIILandroid/view/animation/Interpolator;)V

    return-void
.end method

.method public constructor <init>(III)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 2
    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;-><init>(IIILandroid/view/animation/Interpolator;)V

    return-void
.end method

.method public constructor <init>(IIILandroid/view/animation/Interpolator;)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .param p4    # Landroid/view/animation/Interpolator;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0Oo:I

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o:Z

    iput v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0oO:I

    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO00o:I

    iput p2, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0O0:I

    iput p3, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0OO:I

    iput-object p4, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o0:Landroid/view/animation/Interpolator;

    return-void
.end method


# virtual methods
.method public OooO(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o:Z

    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO00o:I

    return-void
.end method

.method public OooO00o()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0OO:I

    return v0
.end method

.method public OooO0O0()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO00o:I

    return v0
.end method

.method public OooO0OO()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0O0:I

    return v0
.end method

.method public OooO0Oo()Landroid/view/animation/Interpolator;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o0:Landroid/view/animation/Interpolator;

    return-object v0
.end method

.method public OooO0o(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0Oo:I

    return-void
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0Oo:I

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooO0oO(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 5

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0Oo:I

    const/4 v1, 0x0

    if-ltz v0, :cond_0

    const/4 v2, -0x1

    iput v2, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0Oo:I

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->o0000O(I)V

    iput-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o:Z

    return-void

    :cond_0
    iget-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooOOO0()V

    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView;->o0ooOOo:Landroidx/recyclerview/widget/RecyclerView$Oooo00O;

    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO00o:I

    iget v2, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0O0:I

    iget v3, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0OO:I

    iget-object v4, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o0:Landroid/view/animation/Interpolator;

    invoke-virtual {p1, v0, v2, v3, v4}, Landroidx/recyclerview/widget/RecyclerView$Oooo00O;->OooO0o0(IIILandroid/view/animation/Interpolator;)V

    iget p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0oO:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0oO:I

    iput-boolean v1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o:Z

    goto :goto_0

    :cond_1
    iput v1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0oO:I

    :goto_0
    return-void
.end method

.method public OooO0oo(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o:Z

    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0OO:I

    return-void
.end method

.method public OooOO0(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o:Z

    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0O0:I

    return-void
.end method

.method public OooOO0O(Landroid/view/animation/Interpolator;)V
    .locals 1
    .param p1    # Landroid/view/animation/Interpolator;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o:Z

    iput-object p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o0:Landroid/view/animation/Interpolator;

    return-void
.end method

.method public OooOO0o(IIILandroid/view/animation/Interpolator;)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .param p4    # Landroid/view/animation/Interpolator;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO00o:I

    iput p2, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0O0:I

    iput p3, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0OO:I

    iput-object p4, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o0:Landroid/view/animation/Interpolator;

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o:Z

    return-void
.end method

.method public final OooOOO0()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0o0:Landroid/view/animation/Interpolator;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0OO:I

    if-lt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "If you provide an interpolator, you must set a positive duration"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    iget v0, p0, Landroidx/recyclerview/widget/RecyclerView$OooOoo$OooO00o;->OooO0OO:I

    if-lt v0, v1, :cond_2

    return-void

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Scroll duration must be a positive number"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
