.class public Lcom/ninja/engine/oOOoo00o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO0o:F = 4.5f

.field public static final OooO0oO:F = 2.0f

.field public static final OooO0oo:I


# instance fields
.field public final OooO00o:Z

.field public final OooO0O0:I

.field public final OooO0OO:I

.field public final OooO0Oo:I

.field public final OooO0o0:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide v0, 0x4014666666666667L    # 5.1000000000000005

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    long-to-int v1, v0

    .line 11
    sput v1, Lcom/ninja/engine/oOOoo00o;->OooO0oo:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 8
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0O000oo:I

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Lcom/ninja/engine/m1;->OooO0O0(Landroid/content/Context;IZ)Z

    move-result v3

    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0ooOoOO:I

    invoke-static {p1, v0, v1}, Lcom/ninja/engine/H1;->OooO0O0(Landroid/content/Context;II)I

    move-result v4

    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0O000o:I

    invoke-static {p1, v0, v1}, Lcom/ninja/engine/H1;->OooO0O0(Landroid/content/Context;II)I

    move-result v5

    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o00OoOO:I

    invoke-static {p1, v0, v1}, Lcom/ninja/engine/H1;->OooO0O0(Landroid/content/Context;II)I

    move-result v6

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget v7, p1, Landroid/util/DisplayMetrics;->density:F

    move-object v2, p0

    invoke-direct/range {v2 .. v7}, Lcom/ninja/engine/oOOoo00o;-><init>(ZIIIF)V

    return-void
.end method

.method public constructor <init>(ZIIIF)V
    .locals 0
    .param p2    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/ninja/engine/oOOoo00o;->OooO00o:Z

    iput p2, p0, Lcom/ninja/engine/oOOoo00o;->OooO0O0:I

    iput p3, p0, Lcom/ninja/engine/oOOoo00o;->OooO0OO:I

    iput p4, p0, Lcom/ninja/engine/oOOoo00o;->OooO0Oo:I

    iput p5, p0, Lcom/ninja/engine/oOOoo00o;->OooO0o0:F

    return-void
.end method


# virtual methods
.method public OooO(Landroid/view/View;)F
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/qH;->OooOOOo(Landroid/view/View;)F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public OooO00o(F)I
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOoo00o;->OooO0O0(F)F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/high16 v0, 0x437f0000    # 255.0f

    .line 6
    .line 7
    mul-float p1, p1, v0

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public OooO0O0(F)F
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOoo00o;->OooO0o0:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v2, v0, v1

    .line 5
    .line 6
    if-lez v2, :cond_1

    .line 7
    .line 8
    cmpg-float v2, p1, v1

    .line 9
    .line 10
    if-gtz v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    div-float/2addr p1, v0

    .line 14
    float-to-double v0, p1

    .line 15
    invoke-static {v0, v1}, Ljava/lang/Math;->log1p(D)D

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    double-to-float p1, v0

    .line 20
    const/high16 v0, 0x40900000    # 4.5f

    .line 21
    .line 22
    mul-float p1, p1, v0

    .line 23
    .line 24
    const/high16 v0, 0x40000000    # 2.0f

    .line 25
    .line 26
    add-float/2addr p1, v0

    .line 27
    const/high16 v0, 0x42c80000    # 100.0f

    .line 28
    .line 29
    div-float/2addr p1, v0

    .line 30
    const/high16 v0, 0x3f800000    # 1.0f

    .line 31
    .line 32
    invoke-static {p1, v0}, Ljava/lang/Math;->min(FF)F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    return p1

    .line 37
    :cond_1
    :goto_0
    return v1
.end method

.method public OooO0OO(IF)I
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oOOoo00o;->OooO0O0(F)F

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0xff

    .line 10
    .line 11
    invoke-static {p1, v1}, Lcom/ninja/engine/oO000o0o;->OooOooO(II)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iget v1, p0, Lcom/ninja/engine/oOOoo00o;->OooO0O0:I

    .line 16
    .line 17
    invoke-static {p1, v1, p2}, Lcom/ninja/engine/H1;->OooOo00(IIF)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v1, 0x0

    .line 22
    cmpl-float p2, p2, v1

    .line 23
    .line 24
    if-lez p2, :cond_0

    .line 25
    .line 26
    iget p2, p0, Lcom/ninja/engine/oOOoo00o;->OooO0OO:I

    .line 27
    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    sget v1, Lcom/ninja/engine/oOOoo00o;->OooO0oo:I

    .line 31
    .line 32
    invoke-static {p2, v1}, Lcom/ninja/engine/oO000o0o;->OooOooO(II)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    invoke-static {p1, p2}, Lcom/ninja/engine/H1;->OooOOoo(II)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    :cond_0
    invoke-static {p1, v0}, Lcom/ninja/engine/oO000o0o;->OooOooO(II)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    return p1
.end method

.method public OooO0Oo(IFLandroid/view/View;)I
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p3    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-virtual {p0, p3}, Lcom/ninja/engine/oOOoo00o;->OooO(Landroid/view/View;)F

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    add-float/2addr p2, p3

    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOOoo00o;->OooO0OO(IF)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public OooO0o(IFLandroid/view/View;)I
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p3    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-virtual {p0, p3}, Lcom/ninja/engine/oOOoo00o;->OooO(Landroid/view/View;)F

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    add-float/2addr p2, p3

    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOOoo00o;->OooO0o0(IF)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public OooO0o0(IF)I
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOOoo00o;->OooO00o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOoo00o;->OooOOO0(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOOoo00o;->OooO0OO(IF)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    :cond_0
    return p1
.end method

.method public OooO0oO(F)I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOoo00o;->OooO0Oo:I

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/oOOoo00o;->OooO0o0(IF)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0oo(FLandroid/view/View;)I
    .locals 0
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oOOoo00o;->OooO(Landroid/view/View;)F

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    add-float/2addr p1, p2

    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOoo00o;->OooO0oO(F)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public OooOO0()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOoo00o;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0O()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOoo00o;->OooO0Oo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOOoo00o;->OooO00o:Z

    .line 2
    .line 3
    return v0
.end method

.method public final OooOOO0(I)Z
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    const/16 v0, 0xff

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/oO000o0o;->OooOooO(II)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget v0, p0, Lcom/ninja/engine/oOOoo00o;->OooO0Oo:I

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method
