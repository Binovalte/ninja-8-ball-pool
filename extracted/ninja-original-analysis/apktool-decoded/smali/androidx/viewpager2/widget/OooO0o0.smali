.class public final Landroidx/viewpager2/widget/OooO0o0;
.super Landroidx/recyclerview/widget/RecyclerView$OooOo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/viewpager2/widget/OooO0o0$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOOO:I = 0x0

.field public static final OooOOOO:I = 0x1

.field public static final OooOOOo:I = 0x2

.field public static final OooOOo:I = 0x4

.field public static final OooOOo0:I = 0x3

.field public static final OooOOoo:I = -0x1


# instance fields
.field public OooO:I

.field public OooO00o:Landroidx/viewpager2/widget/ViewPager2$OooOO0;

.field public final OooO0O0:Landroidx/viewpager2/widget/ViewPager2;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0OO:Landroidx/recyclerview/widget/RecyclerView;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0Oo:Landroidx/recyclerview/widget/LinearLayoutManager;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0o:I

.field public OooO0o0:I

.field public OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

.field public OooO0oo:I

.field public OooOO0:Z

.field public OooOO0O:Z

.field public OooOO0o:Z

.field public OooOOO0:Z


# direct methods
.method public constructor <init>(Landroidx/viewpager2/widget/ViewPager2;)V
    .locals 0
    .param p1    # Landroidx/viewpager2/widget/ViewPager2;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOo0;-><init>()V

    iput-object p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    iget-object p1, p1, Landroidx/viewpager2/widget/ViewPager2;->OooOoo0:Landroidx/recyclerview/widget/RecyclerView;

    iput-object p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    iput-object p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/LinearLayoutManager;

    new-instance p1, Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    invoke-direct {p1}, Landroidx/viewpager2/widget/OooO0o0$OooO00o;-><init>()V

    iput-object p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooOOo0()V

    return-void
.end method


# virtual methods
.method public OooO()Z
    .locals 2

    .line 1
    iget v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public OooO00o(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 4
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0:I

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ne p1, v1, :cond_0

    iget p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o:I

    if-eq p1, v1, :cond_1

    :cond_0
    if-ne p2, v1, :cond_1

    invoke-virtual {p0, v0}, Landroidx/viewpager2/widget/OooO0o0;->OooOOoo(Z)V

    return-void

    :cond_1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooOO0o()Z

    move-result p1

    const/4 v2, 0x2

    if-eqz p1, :cond_3

    if-ne p2, v2, :cond_3

    iget-boolean p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOO0O:Z

    if-eqz p1, :cond_2

    invoke-virtual {p0, v2}, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0(I)V

    iput-boolean v1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOO0:Z

    :cond_2
    return-void

    :cond_3
    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooOO0o()Z

    move-result p1

    const/4 v1, -0x1

    if-eqz p1, :cond_6

    if-nez p2, :cond_6

    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooOo00()V

    iget-boolean p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOO0O:Z

    if-nez p1, :cond_4

    iget-object p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    iget p1, p1, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o:I

    if-eq p1, v1, :cond_5

    const/4 v3, 0x0

    invoke-virtual {p0, p1, v3, v0}, Landroidx/viewpager2/widget/OooO0o0;->OooO0OO(IFI)V

    goto :goto_0

    :cond_4
    iget-object p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    iget v3, p1, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO0OO:I

    if-nez v3, :cond_6

    iget v3, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oo:I

    iget p1, p1, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o:I

    if-eq v3, p1, :cond_5

    invoke-virtual {p0, p1}, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo(I)V

    :cond_5
    :goto_0
    invoke-virtual {p0, v0}, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0(I)V

    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooOOo0()V

    :cond_6
    iget p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0:I

    if-ne p1, v2, :cond_9

    if-nez p2, :cond_9

    iget-boolean p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOO0o:Z

    if-eqz p1, :cond_9

    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooOo00()V

    iget-object p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    iget p2, p1, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO0OO:I

    if-nez p2, :cond_9

    iget p2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO:I

    iget p1, p1, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o:I

    if-eq p2, p1, :cond_8

    if-ne p1, v1, :cond_7

    const/4 p1, 0x0

    :cond_7
    invoke-virtual {p0, p1}, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo(I)V

    :cond_8
    invoke-virtual {p0, v0}, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0(I)V

    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooOOo0()V

    :cond_9
    return-void
.end method

.method public OooO0O0(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 3
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOO0O:Z

    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooOo00()V

    iget-boolean v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOO0:Z

    const/4 v1, -0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    iput-boolean v2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOO0:Z

    if-gtz p3, :cond_1

    if-nez p3, :cond_2

    if-gez p2, :cond_0

    const/4 p2, 0x1

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    iget-object p3, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {p3}, Landroidx/viewpager2/widget/ViewPager2;->OooOO0O()Z

    move-result p3

    if-ne p2, p3, :cond_2

    :cond_1
    iget-object p2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    iget p3, p2, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO0OO:I

    if-eqz p3, :cond_2

    iget p2, p2, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o:I

    add-int/2addr p2, p1

    goto :goto_1

    :cond_2
    iget-object p2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    iget p2, p2, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o:I

    :goto_1
    iput p2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO:I

    iget p3, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oo:I

    if-eq p3, p2, :cond_5

    goto :goto_2

    :cond_3
    iget p2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0:I

    if-nez p2, :cond_5

    iget-object p2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    iget p2, p2, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o:I

    if-ne p2, v1, :cond_4

    const/4 p2, 0x0

    :cond_4
    :goto_2
    invoke-virtual {p0, p2}, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo(I)V

    :cond_5
    iget-object p2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    iget p3, p2, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o:I

    if-ne p3, v1, :cond_6

    const/4 p3, 0x0

    :cond_6
    iget v0, p2, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO0O0:F

    iget p2, p2, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO0OO:I

    invoke-virtual {p0, p3, v0, p2}, Landroidx/viewpager2/widget/OooO0o0;->OooO0OO(IFI)V

    iget-object p2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    iget p3, p2, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o:I

    iget v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO:I

    if-eq p3, v0, :cond_7

    if-ne v0, v1, :cond_8

    :cond_7
    iget p2, p2, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO0OO:I

    if-nez p2, :cond_8

    iget p2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o:I

    if-eq p2, p1, :cond_8

    invoke-virtual {p0, v2}, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0(I)V

    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooOOo0()V

    :cond_8
    return-void
.end method

.method public final OooO0OO(IFI)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO00o:Landroidx/viewpager2/widget/ViewPager2$OooOO0;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2, p3}, Landroidx/viewpager2/widget/ViewPager2$OooOO0;->OooO0O0(IFI)V

    :cond_0
    return-void
.end method

.method public final OooO0Oo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO00o:Landroidx/viewpager2/widget/ViewPager2$OooOO0;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Landroidx/viewpager2/widget/ViewPager2$OooOO0;->OooO0OO(I)V

    :cond_0
    return-void
.end method

.method public final OooO0o()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->oOO00O()I

    move-result v0

    return v0
.end method

.method public final OooO0o0(I)V
    .locals 2

    .line 1
    iget v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0:I

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    iget v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o:I

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o:I

    if-ne v0, p1, :cond_1

    return-void

    :cond_1
    iput p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o:I

    iget-object v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO00o:Landroidx/viewpager2/widget/ViewPager2$OooOO0;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Landroidx/viewpager2/widget/ViewPager2$OooOO0;->OooO00o(I)V

    :cond_2
    return-void
.end method

.method public OooO0oO()D
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooOo00()V

    iget-object v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    iget v1, v0, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o:I

    int-to-double v1, v1

    iget v0, v0, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO0O0:F

    float-to-double v3, v0

    add-double/2addr v1, v3

    return-wide v1
.end method

.method public OooO0oo()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o:I

    return v0
.end method

.method public OooOO0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOOO0:Z

    return v0
.end method

.method public OooOO0O()Z
    .locals 1

    .line 1
    iget v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final OooOO0o()Z
    .locals 3

    .line 1
    iget v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v2, 0x4

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :cond_1
    :goto_0
    return v1
.end method

.method public OooOOO()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOO0o:Z

    return-void
.end method

.method public OooOOO0()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    iput v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0:I

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroidx/viewpager2/widget/OooO0o0;->OooOOoo(Z)V

    return-void
.end method

.method public OooOOOO()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooO()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOOO0:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOOO0:Z

    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooOo00()V

    iget-object v1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    iget v2, v1, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO0OO:I

    if-nez v2, :cond_2

    iget v1, v1, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o:I

    iget v2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oo:I

    if-eq v1, v2, :cond_1

    invoke-virtual {p0, v1}, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo(I)V

    :cond_1
    invoke-virtual {p0, v0}, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0(I)V

    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooOOo0()V

    goto :goto_0

    :cond_2
    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0(I)V

    :goto_0
    return-void
.end method

.method public OooOOOo(IZ)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    if-eqz p2, :cond_0

    const/4 p2, 0x2

    goto :goto_0

    :cond_0
    const/4 p2, 0x3

    :goto_0
    iput p2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0:I

    const/4 p2, 0x0

    iput-boolean p2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOOO0:Z

    iget v1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO:I

    if-eq v1, p1, :cond_1

    const/4 p2, 0x1

    :cond_1
    iput p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO:I

    invoke-virtual {p0, v0}, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0(I)V

    if-eqz p2, :cond_2

    invoke-virtual {p0, p1}, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo(I)V

    :cond_2
    return-void
.end method

.method public OooOOo(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO00o:Landroidx/viewpager2/widget/ViewPager2$OooOO0;

    return-void
.end method

.method public final OooOOo0()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0:I

    iput v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o:I

    iget-object v1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    invoke-virtual {v1}, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o()V

    const/4 v1, -0x1

    iput v1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oo:I

    iput v1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO:I

    iput-boolean v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOO0:Z

    iput-boolean v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOO0O:Z

    iput-boolean v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOOO0:Z

    iput-boolean v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOO0o:Z

    return-void
.end method

.method public final OooOOoo(Z)V
    .locals 2

    .line 1
    iput-boolean p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooOOO0:Z

    const/4 v0, 0x1

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    :goto_0
    iput p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0:I

    iget p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO:I

    const/4 v1, -0x1

    if-eq p1, v1, :cond_1

    iput p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oo:I

    iput v1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO:I

    goto :goto_1

    :cond_1
    iget p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oo:I

    if-ne p1, v1, :cond_2

    invoke-virtual {p0}, Landroidx/viewpager2/widget/OooO0o0;->OooO0o()I

    move-result p1

    iput p1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oo:I

    :cond_2
    :goto_1
    invoke-virtual {p0, v0}, Landroidx/viewpager2/widget/OooO0o0;->OooO0o0(I)V

    return-void
.end method

.method public final OooOo00()V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0oO:Landroidx/viewpager2/widget/OooO0o0$OooO00o;

    iget-object v1, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->oOO00O()I

    move-result v1

    iput v1, v0, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o:I

    const/4 v2, -0x1

    if-ne v1, v2, :cond_0

    invoke-virtual {v0}, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o()V

    return-void

    :cond_0
    iget-object v2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->Oooo0oo(I)Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-virtual {v0}, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO00o()V

    return-void

    :cond_1
    iget-object v2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o00Oo0(Landroid/view/View;)I

    move-result v2

    iget-object v3, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v3, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0Oo0oo(Landroid/view/View;)I

    move-result v3

    iget-object v4, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v4, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->o0O0O00(Landroid/view/View;)I

    move-result v4

    iget-object v5, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v5, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->OoooO(Landroid/view/View;)I

    move-result v5

    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v6

    instance-of v7, v6, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz v7, :cond_2

    check-cast v6, Landroid/view/ViewGroup$MarginLayoutParams;

    iget v7, v6, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    add-int/2addr v2, v7

    iget v7, v6, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr v3, v7

    iget v7, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    add-int/2addr v4, v7

    iget v6, v6, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr v5, v6

    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v6

    add-int/2addr v6, v4

    add-int/2addr v6, v5

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v5

    add-int/2addr v5, v2

    add-int/2addr v5, v3

    iget-object v3, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O0OOO()I

    move-result v3

    if-nez v3, :cond_4

    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    move-result v1

    sub-int/2addr v1, v2

    iget-object v2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    move-result v2

    sub-int/2addr v1, v2

    iget-object v2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v2}, Landroidx/viewpager2/widget/ViewPager2;->OooOO0O()Z

    move-result v2

    if-eqz v2, :cond_3

    neg-int v1, v1

    :cond_3
    move v6, v5

    goto :goto_0

    :cond_4
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v1

    sub-int/2addr v1, v4

    iget-object v2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0OO:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    move-result v2

    sub-int/2addr v1, v2

    :goto_0
    neg-int v1, v1

    iput v1, v0, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO0OO:I

    if-gez v1, :cond_6

    new-instance v1, Lcom/ninja/engine/o00O0OO;

    iget-object v2, p0, Landroidx/viewpager2/widget/OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v1, v2}, Lcom/ninja/engine/o00O0OO;-><init>(Landroidx/recyclerview/widget/LinearLayoutManager;)V

    invoke-virtual {v1}, Lcom/ninja/engine/o00O0OO;->OooO0Oo()Z

    move-result v1

    if-eqz v1, :cond_5

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    new-instance v1, Ljava/lang/IllegalStateException;

    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    iget v0, v0, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO0OO:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    const-string v0, "Page can only be offset by a positive amount, not by %d"

    invoke-static {v2, v0, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_6
    if-nez v6, :cond_7

    const/4 v1, 0x0

    goto :goto_1

    :cond_7
    int-to-float v1, v1

    int-to-float v2, v6

    div-float/2addr v1, v2

    :goto_1
    iput v1, v0, Landroidx/viewpager2/widget/OooO0o0$OooO00o;->OooO0O0:F

    return-void
.end method
