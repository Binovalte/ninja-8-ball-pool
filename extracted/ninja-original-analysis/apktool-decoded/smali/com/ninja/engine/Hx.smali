.class public final Lcom/ninja/engine/Hx;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Hx$OooO00o;,
        Lcom/ninja/engine/Hx$OooO0Oo;,
        Lcom/ninja/engine/Hx$OooO0OO;,
        Lcom/ninja/engine/Hx$OooO0O0;
    }
.end annotation


# instance fields
.field public OooO:Lcom/ninja/engine/Gx$OooO0o;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO00o:Lcom/ninja/engine/Gx;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Landroidx/viewpager2/widget/ViewPager2;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0OO:Z

.field public final OooO0Oo:Z

.field public OooO0o:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "*>;"
        }
    .end annotation
.end field

.field public final OooO0o0:Lcom/ninja/engine/Hx$OooO0O0;

.field public OooO0oO:Z

.field public OooO0oo:Lcom/ninja/engine/Hx$OooO0OO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOO0:Landroidx/recyclerview/widget/RecyclerView$OooOO0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Gx;Landroidx/viewpager2/widget/ViewPager2;Lcom/ninja/engine/Hx$OooO0O0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Gx;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/viewpager2/widget/ViewPager2;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/Hx$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, v0, p3}, Lcom/ninja/engine/Hx;-><init>(Lcom/ninja/engine/Gx;Landroidx/viewpager2/widget/ViewPager2;ZLcom/ninja/engine/Hx$OooO0O0;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/Gx;Landroidx/viewpager2/widget/ViewPager2;ZLcom/ninja/engine/Hx$OooO0O0;)V
    .locals 6
    .param p1    # Lcom/ninja/engine/Gx;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/viewpager2/widget/ViewPager2;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Hx$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v4, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v5, p4

    .line 2
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/Hx;-><init>(Lcom/ninja/engine/Gx;Landroidx/viewpager2/widget/ViewPager2;ZZLcom/ninja/engine/Hx$OooO0O0;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/Gx;Landroidx/viewpager2/widget/ViewPager2;ZZLcom/ninja/engine/Hx$OooO0O0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Gx;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/viewpager2/widget/ViewPager2;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/Hx$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/Hx;->OooO00o:Lcom/ninja/engine/Gx;

    iput-object p2, p0, Lcom/ninja/engine/Hx;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    iput-boolean p3, p0, Lcom/ninja/engine/Hx;->OooO0OO:Z

    iput-boolean p4, p0, Lcom/ninja/engine/Hx;->OooO0Oo:Z

    iput-object p5, p0, Lcom/ninja/engine/Hx;->OooO0o0:Lcom/ninja/engine/Hx$OooO0O0;

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Hx;->OooO0oO:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Hx;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/ninja/engine/Hx;->OooO0o:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lcom/ninja/engine/Hx;->OooO0oO:Z

    .line 17
    .line 18
    new-instance v1, Lcom/ninja/engine/Hx$OooO0OO;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/ninja/engine/Hx;->OooO00o:Lcom/ninja/engine/Gx;

    .line 21
    .line 22
    invoke-direct {v1, v2}, Lcom/ninja/engine/Hx$OooO0OO;-><init>(Lcom/ninja/engine/Gx;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lcom/ninja/engine/Hx;->OooO0oo:Lcom/ninja/engine/Hx$OooO0OO;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/ninja/engine/Hx;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    .line 28
    .line 29
    invoke-virtual {v2, v1}, Landroidx/viewpager2/widget/ViewPager2;->OooOOO(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V

    .line 30
    .line 31
    .line 32
    new-instance v1, Lcom/ninja/engine/Hx$OooO0Oo;

    .line 33
    .line 34
    iget-object v2, p0, Lcom/ninja/engine/Hx;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    .line 35
    .line 36
    iget-boolean v3, p0, Lcom/ninja/engine/Hx;->OooO0Oo:Z

    .line 37
    .line 38
    invoke-direct {v1, v2, v3}, Lcom/ninja/engine/Hx$OooO0Oo;-><init>(Landroidx/viewpager2/widget/ViewPager2;Z)V

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, Lcom/ninja/engine/Hx;->OooO:Lcom/ninja/engine/Gx$OooO0o;

    .line 42
    .line 43
    iget-object v2, p0, Lcom/ninja/engine/Hx;->OooO00o:Lcom/ninja/engine/Gx;

    .line 44
    .line 45
    invoke-virtual {v2, v1}, Lcom/ninja/engine/Gx;->OooO0oo(Lcom/ninja/engine/Gx$OooO0o;)V

    .line 46
    .line 47
    .line 48
    iget-boolean v1, p0, Lcom/ninja/engine/Hx;->OooO0OO:Z

    .line 49
    .line 50
    if-eqz v1, :cond_0

    .line 51
    .line 52
    new-instance v1, Lcom/ninja/engine/Hx$OooO00o;

    .line 53
    .line 54
    invoke-direct {v1, p0}, Lcom/ninja/engine/Hx$OooO00o;-><init>(Lcom/ninja/engine/Hx;)V

    .line 55
    .line 56
    .line 57
    iput-object v1, p0, Lcom/ninja/engine/Hx;->OooOO0:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    .line 58
    .line 59
    iget-object v2, p0, Lcom/ninja/engine/Hx;->OooO0o:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    .line 60
    .line 61
    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$OooOO0;)V

    .line 62
    .line 63
    .line 64
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/Hx;->OooO0Oo()V

    .line 65
    .line 66
    .line 67
    iget-object v1, p0, Lcom/ninja/engine/Hx;->OooO00o:Lcom/ninja/engine/Gx;

    .line 68
    .line 69
    iget-object v2, p0, Lcom/ninja/engine/Hx;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    .line 70
    .line 71
    invoke-virtual {v2}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    const/4 v3, 0x0

    .line 76
    invoke-virtual {v1, v2, v3, v0}, Lcom/ninja/engine/Gx;->OoooOO0(IFZ)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 81
    .line 82
    const-string v1, "TabLayoutMediator attached before ViewPager2 has an adapter"

    .line 83
    .line 84
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw v0

    .line 88
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 89
    .line 90
    const-string v1, "TabLayoutMediator is already attached"

    .line 91
    .line 92
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw v0
.end method

.method public OooO0O0()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Hx;->OooO0OO:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/Hx;->OooO0o:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v2, p0, Lcom/ninja/engine/Hx;->OooOO0:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->Oooo0(Landroidx/recyclerview/widget/RecyclerView$OooOO0;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/ninja/engine/Hx;->OooOO0:Landroidx/recyclerview/widget/RecyclerView$OooOO0;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Hx;->OooO00o:Lcom/ninja/engine/Gx;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/ninja/engine/Hx;->OooO:Lcom/ninja/engine/Gx$OooO0o;

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Lcom/ninja/engine/Gx;->Oooo0oO(Lcom/ninja/engine/Gx$OooO0o;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/Hx;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/ninja/engine/Hx;->OooO0oo:Lcom/ninja/engine/Hx$OooO0OO;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Landroidx/viewpager2/widget/ViewPager2;->OooOo(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lcom/ninja/engine/Hx;->OooO:Lcom/ninja/engine/Gx$OooO0o;

    .line 32
    .line 33
    iput-object v1, p0, Lcom/ninja/engine/Hx;->OooO0oo:Lcom/ninja/engine/Hx$OooO0OO;

    .line 34
    .line 35
    iput-object v1, p0, Lcom/ninja/engine/Hx;->OooO0o:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    iput-boolean v0, p0, Lcom/ninja/engine/Hx;->OooO0oO:Z

    .line 39
    .line 40
    return-void
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Hx;->OooO0oO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Hx;->OooO00o:Lcom/ninja/engine/Gx;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Gx;->Oooo0o0()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/Hx;->OooO0o:Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v0, :cond_0

    .line 17
    .line 18
    iget-object v3, p0, Lcom/ninja/engine/Hx;->OooO00o:Lcom/ninja/engine/Gx;

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/ninja/engine/Gx;->Oooo0()Lcom/ninja/engine/Gx$OooO;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iget-object v4, p0, Lcom/ninja/engine/Hx;->OooO0o0:Lcom/ninja/engine/Hx$OooO0O0;

    .line 25
    .line 26
    invoke-interface {v4, v3, v2}, Lcom/ninja/engine/Hx$OooO0O0;->OooO00o(Lcom/ninja/engine/Gx$OooO;I)V

    .line 27
    .line 28
    .line 29
    iget-object v4, p0, Lcom/ninja/engine/Hx;->OooO00o:Lcom/ninja/engine/Gx;

    .line 30
    .line 31
    invoke-virtual {v4, v3, v1}, Lcom/ninja/engine/Gx;->OooOO0o(Lcom/ninja/engine/Gx$OooO;Z)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    if-lez v0, :cond_1

    .line 38
    .line 39
    iget-object v0, p0, Lcom/ninja/engine/Hx;->OooO00o:Lcom/ninja/engine/Gx;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/ninja/engine/Gx;->getTabCount()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    add-int/lit8 v0, v0, -0x1

    .line 46
    .line 47
    iget-object v1, p0, Lcom/ninja/engine/Hx;->OooO0O0:Landroidx/viewpager2/widget/ViewPager2;

    .line 48
    .line 49
    invoke-virtual {v1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    iget-object v1, p0, Lcom/ninja/engine/Hx;->OooO00o:Lcom/ninja/engine/Gx;

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/ninja/engine/Gx;->getSelectedTabPosition()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eq v0, v1, :cond_1

    .line 64
    .line 65
    iget-object v1, p0, Lcom/ninja/engine/Hx;->OooO00o:Lcom/ninja/engine/Gx;

    .line 66
    .line 67
    invoke-virtual {v1, v0}, Lcom/ninja/engine/Gx;->OooOooO(I)Lcom/ninja/engine/Gx$OooO;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v1, v0}, Lcom/ninja/engine/Gx;->OoooO0(Lcom/ninja/engine/Gx$OooO;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    return-void
.end method
