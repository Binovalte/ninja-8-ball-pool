.class public Lcom/ninja/engine/LI$OooO0OO;
.super Lcom/ninja/engine/LI$OooO0o0;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x15
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/LI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/LI$OooO0OO$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0o:Landroid/view/animation/Interpolator;

.field public static final OooO0oO:Landroid/view/animation/Interpolator;

.field public static final OooO0oo:Landroid/view/animation/Interpolator;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 2
    .line 3
    const v1, 0x3f8ccccd    # 1.1f

    .line 4
    .line 5
    .line 6
    const/high16 v2, 0x3f800000    # 1.0f

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v0, v3, v1, v3, v2}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/ninja/engine/LI$OooO0OO;->OooO0o:Landroid/view/animation/Interpolator;

    .line 13
    .line 14
    new-instance v0, Lcom/ninja/engine/oOoo0Oo;

    .line 15
    .line 16
    invoke-direct {v0}, Lcom/ninja/engine/oOoo0Oo;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/ninja/engine/LI$OooO0OO;->OooO0oO:Landroid/view/animation/Interpolator;

    .line 20
    .line 21
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 22
    .line 23
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/ninja/engine/LI$OooO0OO;->OooO0oo:Landroid/view/animation/Interpolator;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(ILandroid/view/animation/Interpolator;J)V
    .locals 0
    .param p2    # Landroid/view/animation/Interpolator;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ninja/engine/LI$OooO0o0;-><init>(ILandroid/view/animation/Interpolator;J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ;)I
    .locals 4
    .param p0    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    :goto_0
    const/16 v2, 0x100

    .line 4
    .line 5
    if-gt v1, v2, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Lcom/ninja/engine/mJ;->OooO0o(I)Lcom/ninja/engine/ooOoOoOO;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p1, v1}, Lcom/ninja/engine/mJ;->OooO0o(I)Lcom/ninja/engine/ooOoOoOO;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v2, v3}, Lcom/ninja/engine/ooOoOoOO;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    or-int/2addr v0, v1

    .line 22
    :cond_0
    shl-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return v0
.end method

.method public static OooOO0(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ;I)Lcom/ninja/engine/LI$OooO00o;
    .locals 4
    .param p0    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/mJ;->OooO0o(I)Lcom/ninja/engine/ooOoOoOO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1, p2}, Lcom/ninja/engine/mJ;->OooO0o(I)Lcom/ninja/engine/ooOoOoOO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget p2, p0, Lcom/ninja/engine/ooOoOoOO;->OooO00o:I

    .line 10
    .line 11
    iget v0, p1, Lcom/ninja/engine/ooOoOoOO;->OooO00o:I

    .line 12
    .line 13
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    iget v0, p0, Lcom/ninja/engine/ooOoOoOO;->OooO0O0:I

    .line 18
    .line 19
    iget v1, p1, Lcom/ninja/engine/ooOoOoOO;->OooO0O0:I

    .line 20
    .line 21
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget v1, p0, Lcom/ninja/engine/ooOoOoOO;->OooO0OO:I

    .line 26
    .line 27
    iget v2, p1, Lcom/ninja/engine/ooOoOoOO;->OooO0OO:I

    .line 28
    .line 29
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iget v2, p0, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo:I

    .line 34
    .line 35
    iget v3, p1, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo:I

    .line 36
    .line 37
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-static {p2, v0, v1, v2}, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo(IIII)Lcom/ninja/engine/ooOoOoOO;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iget v0, p0, Lcom/ninja/engine/ooOoOoOO;->OooO00o:I

    .line 46
    .line 47
    iget v1, p1, Lcom/ninja/engine/ooOoOoOO;->OooO00o:I

    .line 48
    .line 49
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iget v1, p0, Lcom/ninja/engine/ooOoOoOO;->OooO0O0:I

    .line 54
    .line 55
    iget v2, p1, Lcom/ninja/engine/ooOoOoOO;->OooO0O0:I

    .line 56
    .line 57
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    iget v2, p0, Lcom/ninja/engine/ooOoOoOO;->OooO0OO:I

    .line 62
    .line 63
    iget v3, p1, Lcom/ninja/engine/ooOoOoOO;->OooO0OO:I

    .line 64
    .line 65
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    iget p0, p0, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo:I

    .line 70
    .line 71
    iget p1, p1, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo:I

    .line 72
    .line 73
    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    invoke-static {v0, v1, v2, p0}, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo(IIII)Lcom/ninja/engine/ooOoOoOO;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    new-instance p1, Lcom/ninja/engine/LI$OooO00o;

    .line 82
    .line 83
    invoke-direct {p1, p2, p0}, Lcom/ninja/engine/LI$OooO00o;-><init>(Lcom/ninja/engine/ooOoOoOO;Lcom/ninja/engine/ooOoOoOO;)V

    .line 84
    .line 85
    .line 86
    return-object p1
.end method

.method public static OooOO0O(ILcom/ninja/engine/mJ;Lcom/ninja/engine/mJ;)Landroid/view/animation/Interpolator;
    .locals 0

    .line 1
    and-int/lit8 p0, p0, 0x8

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Lcom/ninja/engine/mJ$OooOOO0;->OooO0Oo()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-virtual {p1, p0}, Lcom/ninja/engine/mJ;->OooO0o(I)Lcom/ninja/engine/ooOoOoOO;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget p0, p0, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo:I

    .line 14
    .line 15
    invoke-static {}, Lcom/ninja/engine/mJ$OooOOO0;->OooO0Oo()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {p2, p1}, Lcom/ninja/engine/mJ;->OooO0o(I)Lcom/ninja/engine/ooOoOoOO;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget p1, p1, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo:I

    .line 24
    .line 25
    if-le p0, p1, :cond_0

    .line 26
    .line 27
    sget-object p0, Lcom/ninja/engine/LI$OooO0OO;->OooO0o:Landroid/view/animation/Interpolator;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    sget-object p0, Lcom/ninja/engine/LI$OooO0OO;->OooO0oO:Landroid/view/animation/Interpolator;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_1
    sget-object p0, Lcom/ninja/engine/LI$OooO0OO;->OooO0oo:Landroid/view/animation/Interpolator;

    .line 34
    .line 35
    return-object p0
.end method

.method public static OooOO0o(Landroid/view/View;Lcom/ninja/engine/LI$OooO0O0;)Landroid/view/View$OnApplyWindowInsetsListener;
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/LI$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/LI$OooO0OO$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/LI$OooO0OO$OooO00o;-><init>(Landroid/view/View;Lcom/ninja/engine/LI$OooO0O0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooOOO(Landroid/view/View;Lcom/ninja/engine/LI;Landroid/view/WindowInsets;Z)V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/LI$OooO0OO;->OooOOo(Landroid/view/View;)Lcom/ninja/engine/LI$OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iput-object p2, v0, Lcom/ninja/engine/LI$OooO0O0;->OooO00o:Landroid/view/WindowInsets;

    .line 9
    .line 10
    if-nez p3, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/ninja/engine/LI$OooO0O0;->OooO0OO(Lcom/ninja/engine/LI;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/ninja/engine/LI$OooO0O0;->OooO00o()I

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    if-nez p3, :cond_0

    .line 20
    .line 21
    const/4 p3, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p3, 0x0

    .line 24
    :cond_1
    :goto_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    check-cast p0, Landroid/view/ViewGroup;

    .line 29
    .line 30
    :goto_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-ge v1, v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {v0, p1, p2, p3}, Lcom/ninja/engine/LI$OooO0OO;->OooOOO(Landroid/view/View;Lcom/ninja/engine/LI;Landroid/view/WindowInsets;Z)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    return-void
.end method

.method public static OooOOO0(Landroid/view/View;Lcom/ninja/engine/LI;)V
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/LI;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/LI$OooO0OO;->OooOOo(Landroid/view/View;)Lcom/ninja/engine/LI$OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/LI$OooO0O0;->OooO0O0(Lcom/ninja/engine/LI;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/LI$OooO0O0;->OooO00o()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    check-cast p0, Landroid/view/ViewGroup;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-ge v0, v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v1, p1}, Lcom/ninja/engine/LI$OooO0OO;->OooOOO0(Landroid/view/View;Lcom/ninja/engine/LI;)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    return-void
.end method

.method public static OooOOOO(Landroid/view/View;Lcom/ninja/engine/mJ;Ljava/util/List;)V
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Lcom/ninja/engine/mJ;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/LI;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/LI$OooO0OO;->OooOOo(Landroid/view/View;)Lcom/ninja/engine/LI$OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/LI$OooO0O0;->OooO0Oo(Lcom/ninja/engine/mJ;Ljava/util/List;)Lcom/ninja/engine/mJ;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/LI$OooO0O0;->OooO00o()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    check-cast p0, Landroid/view/ViewGroup;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-ge v0, v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v1, p1, p2}, Lcom/ninja/engine/LI$OooO0OO;->OooOOOO(Landroid/view/View;Lcom/ninja/engine/mJ;Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return-void
.end method

.method public static OooOOOo(Landroid/view/View;Lcom/ninja/engine/LI;Lcom/ninja/engine/LI$OooO00o;)V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/LI$OooO0OO;->OooOOo(Landroid/view/View;)Lcom/ninja/engine/LI$OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/LI$OooO0O0;->OooO0o0(Lcom/ninja/engine/LI;Lcom/ninja/engine/LI$OooO00o;)Lcom/ninja/engine/LI$OooO00o;

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/LI$OooO0O0;->OooO00o()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    check-cast p0, Landroid/view/ViewGroup;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-ge v0, v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v1, p1, p2}, Lcom/ninja/engine/LI$OooO0OO;->OooOOOo(Landroid/view/View;Lcom/ninja/engine/LI;Lcom/ninja/engine/LI$OooO00o;)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    return-void
.end method

.method public static OooOOo(Landroid/view/View;)Lcom/ninja/engine/LI$OooO0O0;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/ok$OooO0o0;->oo000o:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    instance-of v0, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/LI$OooO0O0;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    return-object p0
.end method

.method public static OooOOo0(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/view/WindowInsets;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/ok$OooO0o0;->Ooooooo:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/View;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static OooOOoo(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ;FI)Lcom/ninja/engine/mJ;
    .locals 12
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/mJ$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/mJ$OooO0O0;-><init>(Lcom/ninja/engine/mJ;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    :goto_0
    const/16 v2, 0x100

    .line 8
    .line 9
    if-gt v1, v2, :cond_1

    .line 10
    .line 11
    and-int v2, p3, v1

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, v1}, Lcom/ninja/engine/mJ;->OooO0o(I)Lcom/ninja/engine/ooOoOoOO;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    :goto_1
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/mJ$OooO0O0;->OooO0OO(ILcom/ninja/engine/ooOoOoOO;)Lcom/ninja/engine/mJ$OooO0O0;

    .line 20
    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_0
    invoke-virtual {p0, v1}, Lcom/ninja/engine/mJ;->OooO0o(I)Lcom/ninja/engine/ooOoOoOO;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {p1, v1}, Lcom/ninja/engine/mJ;->OooO0o(I)Lcom/ninja/engine/ooOoOoOO;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    iget v4, v2, Lcom/ninja/engine/ooOoOoOO;->OooO00o:I

    .line 32
    .line 33
    iget v5, v3, Lcom/ninja/engine/ooOoOoOO;->OooO00o:I

    .line 34
    .line 35
    sub-int/2addr v4, v5

    .line 36
    int-to-float v4, v4

    .line 37
    const/high16 v5, 0x3f800000    # 1.0f

    .line 38
    .line 39
    sub-float/2addr v5, p2

    .line 40
    mul-float v4, v4, v5

    .line 41
    .line 42
    float-to-double v6, v4

    .line 43
    const-wide/high16 v8, 0x3fe0000000000000L    # 0.5

    .line 44
    .line 45
    add-double/2addr v6, v8

    .line 46
    double-to-int v4, v6

    .line 47
    iget v6, v2, Lcom/ninja/engine/ooOoOoOO;->OooO0O0:I

    .line 48
    .line 49
    iget v7, v3, Lcom/ninja/engine/ooOoOoOO;->OooO0O0:I

    .line 50
    .line 51
    sub-int/2addr v6, v7

    .line 52
    int-to-float v6, v6

    .line 53
    mul-float v6, v6, v5

    .line 54
    .line 55
    float-to-double v6, v6

    .line 56
    add-double/2addr v6, v8

    .line 57
    double-to-int v6, v6

    .line 58
    iget v7, v2, Lcom/ninja/engine/ooOoOoOO;->OooO0OO:I

    .line 59
    .line 60
    iget v10, v3, Lcom/ninja/engine/ooOoOoOO;->OooO0OO:I

    .line 61
    .line 62
    sub-int/2addr v7, v10

    .line 63
    int-to-float v7, v7

    .line 64
    mul-float v7, v7, v5

    .line 65
    .line 66
    float-to-double v10, v7

    .line 67
    add-double/2addr v10, v8

    .line 68
    double-to-int v7, v10

    .line 69
    iget v10, v2, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo:I

    .line 70
    .line 71
    iget v3, v3, Lcom/ninja/engine/ooOoOoOO;->OooO0Oo:I

    .line 72
    .line 73
    sub-int/2addr v10, v3

    .line 74
    int-to-float v3, v10

    .line 75
    mul-float v3, v3, v5

    .line 76
    .line 77
    float-to-double v10, v3

    .line 78
    add-double/2addr v10, v8

    .line 79
    double-to-int v3, v10

    .line 80
    invoke-static {v2, v4, v6, v7, v3}, Lcom/ninja/engine/mJ;->OooOoO(Lcom/ninja/engine/ooOoOoOO;IIII)Lcom/ninja/engine/ooOoOoOO;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    goto :goto_1

    .line 85
    :goto_2
    shl-int/lit8 v1, v1, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o()Lcom/ninja/engine/mJ;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0
.end method

.method public static OooOo00(Landroid/view/View;Lcom/ninja/engine/LI$OooO0O0;)V
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/LI$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    sget v0, Lcom/ninja/engine/ok$OooO0o0;->Ooooooo:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    sget p1, Lcom/ninja/engine/ok$OooO0o0;->oo000o:I

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p0, p1, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Landroid/view/View;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/LI$OooO0OO;->OooOO0o(Landroid/view/View;Lcom/ninja/engine/LI$OooO0O0;)Landroid/view/View$OnApplyWindowInsetsListener;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    sget v1, Lcom/ninja/engine/ok$OooO0o0;->oo000o:I

    .line 26
    .line 27
    invoke-virtual {p0, v1, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Landroid/view/View;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_0
    return-void
.end method
