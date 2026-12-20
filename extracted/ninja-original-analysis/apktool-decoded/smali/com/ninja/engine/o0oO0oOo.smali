.class public Lcom/ninja/engine/o0oO0oOo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0oO0oOo$OooO00o;,
        Lcom/ninja/engine/o0oO0oOo$OooO0O0;,
        Lcom/ninja/engine/o0oO0oOo$OooO0Oo;,
        Lcom/ninja/engine/o0oO0oOo$OooO0OO;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroid/widget/AbsListView$OnScrollListener;"
    }
.end annotation


# instance fields
.field public OooO:I

.field public final OooO00o:I

.field public final OooO0O0:Lcom/ninja/engine/o0oO0oOo$OooO0Oo;

.field public final OooO0OO:Lcom/ninja/engine/Sl;

.field public final OooO0Oo:Lcom/ninja/engine/o0oO0oOo$OooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0oO0oOo$OooO00o<",
            "TT;>;"
        }
    .end annotation
.end field

.field public OooO0o:I

.field public final OooO0o0:Lcom/ninja/engine/o0oO0oOo$OooO0O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0oO0oOo$OooO0O0<",
            "TT;>;"
        }
    .end annotation
.end field

.field public OooO0oO:I

.field public OooO0oo:I

.field public OooOO0:Z


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Sl;Lcom/ninja/engine/o0oO0oOo$OooO00o;Lcom/ninja/engine/o0oO0oOo$OooO0O0;I)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Sl;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0oO0oOo$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0oO0oOo$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Sl;",
            "Lcom/ninja/engine/o0oO0oOo$OooO00o<",
            "TT;>;",
            "Lcom/ninja/engine/o0oO0oOo$OooO0O0<",
            "TT;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0oo:I

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/ninja/engine/o0oO0oOo;->OooOO0:Z

    .line 9
    .line 10
    iput-object p1, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0OO:Lcom/ninja/engine/Sl;

    .line 11
    .line 12
    iput-object p2, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0Oo:Lcom/ninja/engine/o0oO0oOo$OooO00o;

    .line 13
    .line 14
    iput-object p3, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0o0:Lcom/ninja/engine/o0oO0oOo$OooO0O0;

    .line 15
    .line 16
    iput p4, p0, Lcom/ninja/engine/o0oO0oOo;->OooO00o:I

    .line 17
    .line 18
    new-instance p1, Lcom/ninja/engine/o0oO0oOo$OooO0Oo;

    .line 19
    .line 20
    add-int/2addr p4, v0

    .line 21
    invoke-direct {p1, p4}, Lcom/ninja/engine/o0oO0oOo$OooO0Oo;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0O0:Lcom/ninja/engine/o0oO0oOo$OooO0Oo;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final OooO00o()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0O0:Lcom/ninja/engine/o0oO0oOo$OooO0Oo;

    .line 4
    .line 5
    iget-object v2, v2, Lcom/ninja/engine/o0oO0oOo$OooO0Oo;->OooO00o:Ljava/util/Queue;

    .line 6
    .line 7
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_0

    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0OO:Lcom/ninja/engine/Sl;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0O0:Lcom/ninja/engine/o0oO0oOo$OooO0Oo;

    .line 16
    .line 17
    invoke-virtual {v3, v0, v0}, Lcom/ninja/engine/o0oO0oOo$OooO0Oo;->OooO00o(II)Lcom/ninja/engine/o0oO0oOo$OooO0OO;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v2, v3}, Lcom/ninja/engine/Sl;->OooOoo(Lcom/ninja/engine/Nx;)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public final OooO0O0(II)V
    .locals 4

    .line 1
    if-ge p1, p2, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0o:I

    .line 4
    .line 5
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    move v1, v0

    .line 10
    move v0, p2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget v0, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0oO:I

    .line 13
    .line 14
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    move v1, p2

    .line 19
    :goto_0
    iget v2, p0, Lcom/ninja/engine/o0oO0oOo;->OooO:I

    .line 20
    .line 21
    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget v2, p0, Lcom/ninja/engine/o0oO0oOo;->OooO:I

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-ge p1, p2, :cond_1

    .line 37
    .line 38
    move p1, v1

    .line 39
    :goto_1
    if-ge p1, v0, :cond_2

    .line 40
    .line 41
    iget-object p2, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0Oo:Lcom/ninja/engine/o0oO0oOo$OooO00o;

    .line 42
    .line 43
    invoke-interface {p2, p1}, Lcom/ninja/engine/o0oO0oOo$OooO00o;->OooO00o(I)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    const/4 v2, 0x1

    .line 48
    invoke-virtual {p0, p2, p1, v2}, Lcom/ninja/engine/o0oO0oOo;->OooO0Oo(Ljava/util/List;IZ)V

    .line 49
    .line 50
    .line 51
    add-int/lit8 p1, p1, 0x1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    add-int/lit8 p1, v0, -0x1

    .line 55
    .line 56
    :goto_2
    if-lt p1, v1, :cond_2

    .line 57
    .line 58
    iget-object p2, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0Oo:Lcom/ninja/engine/o0oO0oOo$OooO00o;

    .line 59
    .line 60
    invoke-interface {p2, p1}, Lcom/ninja/engine/o0oO0oOo$OooO00o;->OooO00o(I)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p0, p2, p1, v3}, Lcom/ninja/engine/o0oO0oOo;->OooO0Oo(Ljava/util/List;IZ)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 p1, p1, -0x1

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_2
    iput v1, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0oO:I

    .line 71
    .line 72
    iput v0, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0o:I

    .line 73
    .line 74
    return-void
.end method

.method public final OooO0OO(IZ)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0oO0oOo;->OooOO0:Z

    .line 2
    .line 3
    if-eq v0, p2, :cond_0

    .line 4
    .line 5
    iput-boolean p2, p0, Lcom/ninja/engine/o0oO0oOo;->OooOO0:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/o0oO0oOo;->OooO00o()V

    .line 8
    .line 9
    .line 10
    :cond_0
    if-eqz p2, :cond_1

    .line 11
    .line 12
    iget p2, p0, Lcom/ninja/engine/o0oO0oOo;->OooO00o:I

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget p2, p0, Lcom/ninja/engine/o0oO0oOo;->OooO00o:I

    .line 16
    .line 17
    neg-int p2, p2

    .line 18
    :goto_0
    add-int/2addr p2, p1

    .line 19
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0oO0oOo;->OooO0O0(II)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final OooO0Oo(Ljava/util/List;IZ)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;IZ)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    :goto_0
    if-ge p3, v0, :cond_1

    .line 9
    .line 10
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0, v1, p2, p3}, Lcom/ninja/engine/o0oO0oOo;->OooO0o0(Ljava/lang/Object;II)V

    .line 15
    .line 16
    .line 17
    add-int/lit8 p3, p3, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 21
    .line 22
    :goto_1
    if-ltz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-virtual {p0, p3, p2, v0}, Lcom/ninja/engine/o0oO0oOo;->OooO0o0(Ljava/lang/Object;II)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v0, v0, -0x1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    return-void
.end method

.method public final OooO0o0(Ljava/lang/Object;II)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0o0:Lcom/ninja/engine/o0oO0oOo$OooO0O0;

    .line 5
    .line 6
    invoke-interface {v0, p1, p2, p3}, Lcom/ninja/engine/o0oO0oOo$OooO0O0;->OooO00o(Ljava/lang/Object;II)[I

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    iget-object p3, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0Oo:Lcom/ninja/engine/o0oO0oOo$OooO00o;

    .line 14
    .line 15
    invoke-interface {p3, p1}, Lcom/ninja/engine/o0oO0oOo$OooO00o;->OooO0O0(Ljava/lang/Object;)Lcom/ninja/engine/Ml;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_2

    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    iget-object p3, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0O0:Lcom/ninja/engine/o0oO0oOo$OooO0Oo;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    aget v0, p2, v0

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    aget p2, p2, v1

    .line 29
    .line 30
    invoke-virtual {p3, v0, p2}, Lcom/ninja/engine/o0oO0oOo$OooO0Oo;->OooO00o(II)Lcom/ninja/engine/o0oO0oOo$OooO0OO;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p1, p2}, Lcom/ninja/engine/Ml;->o000O00(Lcom/ninja/engine/Nx;)Lcom/ninja/engine/Nx;

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public onScroll(Landroid/widget/AbsListView;III)V
    .locals 0

    .line 1
    iget p1, p0, Lcom/ninja/engine/o0oO0oOo;->OooO:I

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    if-nez p4, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput p4, p0, Lcom/ninja/engine/o0oO0oOo;->OooO:I

    .line 9
    .line 10
    iget p1, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0oo:I

    .line 11
    .line 12
    if-le p2, p1, :cond_1

    .line 13
    .line 14
    add-int/2addr p3, p2

    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-virtual {p0, p3, p1}, Lcom/ninja/engine/o0oO0oOo;->OooO0OO(IZ)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    if-ge p2, p1, :cond_2

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/o0oO0oOo;->OooO0OO(IZ)V

    .line 24
    .line 25
    .line 26
    :cond_2
    :goto_0
    iput p2, p0, Lcom/ninja/engine/o0oO0oOo;->OooO0oo:I

    .line 27
    .line 28
    return-void
.end method

.method public onScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 0

    .line 1
    return-void
.end method
