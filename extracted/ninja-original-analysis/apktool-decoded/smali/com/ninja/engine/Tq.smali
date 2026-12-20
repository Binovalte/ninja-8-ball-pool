.class public Lcom/ninja/engine/Tq;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Tq$OooO0o;,
        Lcom/ninja/engine/Tq$OooO0o0;,
        Lcom/ninja/engine/Tq$OooO;,
        Lcom/ninja/engine/Tq$OooO0oO;,
        Lcom/ninja/engine/Tq$OooO0oo;,
        Lcom/ninja/engine/Tq$OooO0O0;,
        Lcom/ninja/engine/Tq$OooO0OO;,
        Lcom/ninja/engine/Tq$OooO0Oo;,
        Lcom/ninja/engine/Tq$OooOO0;
    }
.end annotation


# static fields
.field public static final OooOO0:F = 270.0f

.field public static final OooOO0O:F = 180.0f


# instance fields
.field public OooO:Z

.field public OooO00o:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public OooO0O0:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public OooO0OO:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public OooO0Oo:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public OooO0o:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public OooO0o0:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public final OooO0oO:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/Tq$OooO0oo;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0oo:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/Tq$OooOO0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/Tq;->OooO0oO:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/Tq;->OooO0oo:Ljava/util/List;

    const/4 v0, 0x0

    invoke-virtual {p0, v0, v0}, Lcom/ninja/engine/Tq;->OooOOo0(FF)V

    return-void
.end method

.method public constructor <init>(FF)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/Tq;->OooO0oO:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/Tq;->OooO0oo:Ljava/util/List;

    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Tq;->OooOOo0(FF)V

    return-void
.end method


# virtual methods
.method public final OooO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq;->OooO0o:F

    .line 2
    .line 3
    return v0
.end method

.method public OooO00o(FFFFFF)V
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/Tq$OooO0o0;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Lcom/ninja/engine/Tq$OooO0o0;-><init>(FFFF)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p5}, Lcom/ninja/engine/Tq$OooO0o0;->OooO0o(Lcom/ninja/engine/Tq$OooO0o0;F)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0, p6}, Lcom/ninja/engine/Tq$OooO0o0;->OooO0oO(Lcom/ninja/engine/Tq$OooO0o0;F)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/Tq;->OooO0oO:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    new-instance v1, Lcom/ninja/engine/Tq$OooO0O0;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Lcom/ninja/engine/Tq$OooO0O0;-><init>(Lcom/ninja/engine/Tq$OooO0o0;)V

    .line 20
    .line 21
    .line 22
    add-float v0, p5, p6

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    cmpg-float p6, p6, v2

    .line 26
    .line 27
    if-gez p6, :cond_0

    .line 28
    .line 29
    const/4 p6, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p6, 0x0

    .line 32
    :goto_0
    const/high16 v2, 0x43b40000    # 360.0f

    .line 33
    .line 34
    const/high16 v3, 0x43340000    # 180.0f

    .line 35
    .line 36
    if-eqz p6, :cond_1

    .line 37
    .line 38
    add-float/2addr p5, v3

    .line 39
    rem-float/2addr p5, v2

    .line 40
    :cond_1
    if-eqz p6, :cond_2

    .line 41
    .line 42
    add-float/2addr v3, v0

    .line 43
    rem-float/2addr v3, v2

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    move v3, v0

    .line 46
    :goto_1
    invoke-virtual {p0, v1, p5, v3}, Lcom/ninja/engine/Tq;->OooO0OO(Lcom/ninja/engine/Tq$OooOO0;FF)V

    .line 47
    .line 48
    .line 49
    add-float p5, p1, p3

    .line 50
    .line 51
    const/high16 p6, 0x3f000000    # 0.5f

    .line 52
    .line 53
    mul-float p5, p5, p6

    .line 54
    .line 55
    sub-float/2addr p3, p1

    .line 56
    const/high16 p1, 0x40000000    # 2.0f

    .line 57
    .line 58
    div-float/2addr p3, p1

    .line 59
    float-to-double v0, v0

    .line 60
    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    .line 61
    .line 62
    .line 63
    move-result-wide v2

    .line 64
    invoke-static {v2, v3}, Ljava/lang/Math;->cos(D)D

    .line 65
    .line 66
    .line 67
    move-result-wide v2

    .line 68
    double-to-float v2, v2

    .line 69
    mul-float p3, p3, v2

    .line 70
    .line 71
    add-float/2addr p5, p3

    .line 72
    invoke-virtual {p0, p5}, Lcom/ninja/engine/Tq;->OooOo0(F)V

    .line 73
    .line 74
    .line 75
    add-float p3, p2, p4

    .line 76
    .line 77
    mul-float p3, p3, p6

    .line 78
    .line 79
    sub-float/2addr p4, p2

    .line 80
    div-float/2addr p4, p1

    .line 81
    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    .line 82
    .line 83
    .line 84
    move-result-wide p1

    .line 85
    invoke-static {p1, p2}, Ljava/lang/Math;->sin(D)D

    .line 86
    .line 87
    .line 88
    move-result-wide p1

    .line 89
    double-to-float p1, p1

    .line 90
    mul-float p4, p4, p1

    .line 91
    .line 92
    add-float/2addr p3, p4

    .line 93
    invoke-virtual {p0, p3}, Lcom/ninja/engine/Tq;->OooOo0O(F)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public final OooO0O0(F)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooO0oo()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    cmpl-float v0, v0, p1

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooO0oo()F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    sub-float v0, p1, v0

    .line 15
    .line 16
    const/high16 v1, 0x43b40000    # 360.0f

    .line 17
    .line 18
    add-float/2addr v0, v1

    .line 19
    rem-float/2addr v0, v1

    .line 20
    const/high16 v1, 0x43340000    # 180.0f

    .line 21
    .line 22
    cmpl-float v1, v0, v1

    .line 23
    .line 24
    if-lez v1, :cond_1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    new-instance v1, Lcom/ninja/engine/Tq$OooO0o0;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooOO0()F

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooOO0O()F

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooOO0()F

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooOO0O()F

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    invoke-direct {v1, v2, v3, v4, v5}, Lcom/ninja/engine/Tq$OooO0o0;-><init>(FFFF)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooO0oo()F

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-static {v1, v2}, Lcom/ninja/engine/Tq$OooO0o0;->OooO0o(Lcom/ninja/engine/Tq$OooO0o0;F)V

    .line 53
    .line 54
    .line 55
    invoke-static {v1, v0}, Lcom/ninja/engine/Tq$OooO0o0;->OooO0oO(Lcom/ninja/engine/Tq$OooO0o0;F)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/ninja/engine/Tq;->OooO0oo:Ljava/util/List;

    .line 59
    .line 60
    new-instance v2, Lcom/ninja/engine/Tq$OooO0O0;

    .line 61
    .line 62
    invoke-direct {v2, v1}, Lcom/ninja/engine/Tq$OooO0O0;-><init>(Lcom/ninja/engine/Tq$OooO0o0;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Tq;->OooOOoo(F)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final OooO0OO(Lcom/ninja/engine/Tq$OooOO0;FF)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/Tq;->OooO0O0(F)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/ninja/engine/Tq;->OooO0oo:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p3}, Lcom/ninja/engine/Tq;->OooOOoo(F)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OooO0Oo(Landroid/graphics/Matrix;Landroid/graphics/Path;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Tq;->OooO0oO:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    iget-object v2, p0, Lcom/ninja/engine/Tq;->OooO0oO:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lcom/ninja/engine/Tq$OooO0oo;

    .line 17
    .line 18
    invoke-virtual {v2, p1, p2}, Lcom/ninja/engine/Tq$OooO0oo;->OooO00o(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public OooO0o(Landroid/graphics/Matrix;)Lcom/ninja/engine/Tq$OooOO0;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooO()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Tq;->OooO0O0(F)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Landroid/graphics/Matrix;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    .line 11
    .line 12
    .line 13
    new-instance p1, Ljava/util/ArrayList;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/Tq;->OooO0oo:Ljava/util/List;

    .line 16
    .line 17
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lcom/ninja/engine/Tq$OooO00o;

    .line 21
    .line 22
    invoke-direct {v1, p0, p1, v0}, Lcom/ninja/engine/Tq$OooO00o;-><init>(Lcom/ninja/engine/Tq;Ljava/util/List;Landroid/graphics/Matrix;)V

    .line 23
    .line 24
    .line 25
    return-object v1
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Tq;->OooO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oO(FFFFFF)V
    .locals 8
    .annotation build Lcom/ninja/engine/am;
        value = 0x15
    .end annotation

    .line 1
    new-instance v7, Lcom/ninja/engine/Tq$OooO0o;

    .line 2
    .line 3
    move-object v0, v7

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    move v5, p5

    .line 9
    move v6, p6

    .line 10
    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/Tq$OooO0o;-><init>(FFFFFF)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/ninja/engine/Tq;->OooO0oO:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {p1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    iput-boolean p1, p0, Lcom/ninja/engine/Tq;->OooO:Z

    .line 20
    .line 21
    invoke-virtual {p0, p5}, Lcom/ninja/engine/Tq;->OooOo0(F)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p6}, Lcom/ninja/engine/Tq;->OooOo0O(F)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final OooO0oo()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq;->OooO0o0:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq;->OooO0OO:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0O()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq;->OooO0Oo:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0o()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq;->OooO00o:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOOO(FF)V
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/Tq$OooO0oO;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Tq$OooO0oO;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p1}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0OO(Lcom/ninja/engine/Tq$OooO0oO;F)F

    .line 7
    .line 8
    .line 9
    invoke-static {v0, p2}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0o0(Lcom/ninja/engine/Tq$OooO0oO;F)F

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/Tq;->OooO0oO:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    new-instance v1, Lcom/ninja/engine/Tq$OooO0Oo;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooOO0()F

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooOO0O()F

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-direct {v1, v0, v2, v3}, Lcom/ninja/engine/Tq$OooO0Oo;-><init>(Lcom/ninja/engine/Tq$OooO0oO;FF)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/ninja/engine/Tq$OooO0Oo;->OooO0OO()F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/high16 v2, 0x43870000    # 270.0f

    .line 35
    .line 36
    add-float/2addr v0, v2

    .line 37
    invoke-virtual {v1}, Lcom/ninja/engine/Tq$OooO0Oo;->OooO0OO()F

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    add-float/2addr v3, v2

    .line 42
    invoke-virtual {p0, v1, v0, v3}, Lcom/ninja/engine/Tq;->OooO0OO(Lcom/ninja/engine/Tq$OooOO0;FF)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Tq;->OooOo0(F)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lcom/ninja/engine/Tq;->OooOo0O(F)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public OooOOO0()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq;->OooO0O0:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOO(FFFF)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooOO0()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sub-float v0, p1, v0

    .line 6
    .line 7
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const v1, 0x3a83126f    # 0.001f

    .line 12
    .line 13
    .line 14
    cmpg-float v0, v0, v1

    .line 15
    .line 16
    if-gez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooOO0O()F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    sub-float v0, p2, v0

    .line 23
    .line 24
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    cmpg-float v0, v0, v1

    .line 29
    .line 30
    if-ltz v0, :cond_1

    .line 31
    .line 32
    :cond_0
    sub-float v0, p1, p3

    .line 33
    .line 34
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    cmpg-float v0, v0, v1

    .line 39
    .line 40
    if-gez v0, :cond_2

    .line 41
    .line 42
    sub-float v0, p2, p4

    .line 43
    .line 44
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    cmpg-float v0, v0, v1

    .line 49
    .line 50
    if-gez v0, :cond_2

    .line 51
    .line 52
    :cond_1
    invoke-virtual {p0, p3, p4}, Lcom/ninja/engine/Tq;->OooOOO(FF)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    new-instance v0, Lcom/ninja/engine/Tq$OooO0oO;

    .line 57
    .line 58
    invoke-direct {v0}, Lcom/ninja/engine/Tq$OooO0oO;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-static {v0, p1}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0OO(Lcom/ninja/engine/Tq$OooO0oO;F)F

    .line 62
    .line 63
    .line 64
    invoke-static {v0, p2}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0o0(Lcom/ninja/engine/Tq$OooO0oO;F)F

    .line 65
    .line 66
    .line 67
    iget-object v1, p0, Lcom/ninja/engine/Tq;->OooO0oO:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    new-instance v1, Lcom/ninja/engine/Tq$OooO0oO;

    .line 73
    .line 74
    invoke-direct {v1}, Lcom/ninja/engine/Tq$OooO0oO;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-static {v1, p3}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0OO(Lcom/ninja/engine/Tq$OooO0oO;F)F

    .line 78
    .line 79
    .line 80
    invoke-static {v1, p4}, Lcom/ninja/engine/Tq$OooO0oO;->OooO0o0(Lcom/ninja/engine/Tq$OooO0oO;F)F

    .line 81
    .line 82
    .line 83
    iget-object v2, p0, Lcom/ninja/engine/Tq;->OooO0oO:Ljava/util/List;

    .line 84
    .line 85
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    new-instance v2, Lcom/ninja/engine/Tq$OooO0OO;

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooOO0()F

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    invoke-virtual {p0}, Lcom/ninja/engine/Tq;->OooOO0O()F

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    invoke-direct {v2, v0, v1, v3, v4}, Lcom/ninja/engine/Tq$OooO0OO;-><init>(Lcom/ninja/engine/Tq$OooO0oO;Lcom/ninja/engine/Tq$OooO0oO;FF)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2}, Lcom/ninja/engine/Tq$OooO0OO;->OooO0o0()F

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    const/4 v1, 0x0

    .line 106
    cmpl-float v0, v0, v1

    .line 107
    .line 108
    if-lez v0, :cond_3

    .line 109
    .line 110
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Tq;->OooOOO(FF)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, p3, p4}, Lcom/ninja/engine/Tq;->OooOOO(FF)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_3
    invoke-virtual {v2}, Lcom/ninja/engine/Tq$OooO0OO;->OooO0Oo()F

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    const/high16 p2, 0x43870000    # 270.0f

    .line 122
    .line 123
    add-float/2addr p1, p2

    .line 124
    invoke-virtual {v2}, Lcom/ninja/engine/Tq$OooO0OO;->OooO0OO()F

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    add-float/2addr v0, p2

    .line 129
    invoke-virtual {p0, v2, p1, v0}, Lcom/ninja/engine/Tq;->OooO0OO(Lcom/ninja/engine/Tq$OooOO0;FF)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, p3}, Lcom/ninja/engine/Tq;->OooOo0(F)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, p4}, Lcom/ninja/engine/Tq;->OooOo0O(F)V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method public OooOOOo(FFFF)V
    .locals 1
    .annotation build Lcom/ninja/engine/am;
        value = 0x15
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Tq$OooO;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Tq$OooO;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p1}, Lcom/ninja/engine/Tq$OooO;->OooO0O0(Lcom/ninja/engine/Tq$OooO;F)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0, p2}, Lcom/ninja/engine/Tq$OooO;->OooO0OO(Lcom/ninja/engine/Tq$OooO;F)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, p3}, Lcom/ninja/engine/Tq$OooO;->OooO0Oo(Lcom/ninja/engine/Tq$OooO;F)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, p4}, Lcom/ninja/engine/Tq$OooO;->OooO0o0(Lcom/ninja/engine/Tq$OooO;F)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/ninja/engine/Tq;->OooO0oO:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Lcom/ninja/engine/Tq;->OooO:Z

    .line 25
    .line 26
    invoke-virtual {p0, p3}, Lcom/ninja/engine/Tq;->OooOo0(F)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p4}, Lcom/ninja/engine/Tq;->OooOo0O(F)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public OooOOo(FFFF)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Tq;->OooOo0o(F)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/ninja/engine/Tq;->OooOo(F)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Tq;->OooOo0(F)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lcom/ninja/engine/Tq;->OooOo0O(F)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p3}, Lcom/ninja/engine/Tq;->OooOOoo(F)V

    .line 14
    .line 15
    .line 16
    add-float/2addr p3, p4

    .line 17
    const/high16 p1, 0x43b40000    # 360.0f

    .line 18
    .line 19
    rem-float/2addr p3, p1

    .line 20
    invoke-virtual {p0, p3}, Lcom/ninja/engine/Tq;->OooOo00(F)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/ninja/engine/Tq;->OooO0oO:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/ninja/engine/Tq;->OooO0oo:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x0

    .line 34
    iput-boolean p1, p0, Lcom/ninja/engine/Tq;->OooO:Z

    .line 35
    .line 36
    return-void
.end method

.method public OooOOo0(FF)V
    .locals 2

    .line 1
    const/high16 v0, 0x43870000    # 270.0f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/ninja/engine/Tq;->OooOOo(FFFF)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final OooOOoo(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq;->OooO0o0:F

    .line 2
    .line 3
    return-void
.end method

.method public final OooOo(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq;->OooO0O0:F

    .line 2
    .line 3
    return-void
.end method

.method public final OooOo0(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq;->OooO0OO:F

    .line 2
    .line 3
    return-void
.end method

.method public final OooOo00(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq;->OooO0o:F

    .line 2
    .line 3
    return-void
.end method

.method public final OooOo0O(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq;->OooO0Oo:F

    .line 2
    .line 3
    return-void
.end method

.method public final OooOo0o(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq;->OooO00o:F

    .line 2
    .line 3
    return-void
.end method
