.class public Lcom/ninja/engine/Tq$OooO0o0;
.super Lcom/ninja/engine/Tq$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Tq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation


# static fields
.field public static final OooO0oo:Landroid/graphics/RectF;


# instance fields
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

.field public OooO0oO:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0oo:Landroid/graphics/RectF;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(FFFF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Tq$OooO0oo;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Tq$OooO0o0;->OooOOo0(F)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p2}, Lcom/ninja/engine/Tq$OooO0o0;->OooOo0(F)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p3}, Lcom/ninja/engine/Tq$OooO0o0;->OooOOo(F)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p4}, Lcom/ninja/engine/Tq$OooO0o0;->OooOOOo(F)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic OooO(Lcom/ninja/engine/Tq$OooO0o0;)F
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0o0;->OooOOO()F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/Tq$OooO0o0;)F
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0o0;->OooOO0O()F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/Tq$OooO0o0;)F
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0o0;->OooOOOO()F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/Tq$OooO0o0;)F
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0o0;->OooOO0o()F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic OooO0o(Lcom/ninja/engine/Tq$OooO0o0;F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Tq$OooO0o0;->OooOOoo(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/Tq$OooO0o0;)F
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0o0;->OooOO0()F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic OooO0oO(Lcom/ninja/engine/Tq$OooO0o0;F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Tq$OooO0o0;->OooOo00(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooO0oo(Lcom/ninja/engine/Tq$OooO0o0;)F
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0o0;->OooOOO0()F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public OooO00o(Landroid/graphics/Matrix;Landroid/graphics/Path;)V
    .locals 5
    .param p1    # Landroid/graphics/Matrix;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Path;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Tq$OooO0oo;->OooO00o:Landroid/graphics/Matrix;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0oo:Landroid/graphics/RectF;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0o0;->OooOO0O()F

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0o0;->OooOOOO()F

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0o0;->OooOO0o()F

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0o0;->OooOO0()F

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0o0;->OooOOO0()F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO0o0;->OooOOO()F

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-virtual {p2, v0, v1, v2, v3}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FFZ)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final OooOO0()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0o0:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooOO0O()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0O0:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooOO0o()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0Oo:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooOOO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0oO:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooOOO0()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0o:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooOOOO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0OO:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooOOOo(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0o0:F

    .line 2
    .line 3
    return-void
.end method

.method public final OooOOo(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0Oo:F

    .line 2
    .line 3
    return-void
.end method

.method public final OooOOo0(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0O0:F

    .line 2
    .line 3
    return-void
.end method

.method public final OooOOoo(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0o:F

    .line 2
    .line 3
    return-void
.end method

.method public final OooOo0(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0OO:F

    .line 2
    .line 3
    return-void
.end method

.method public final OooOo00(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq$OooO0o0;->OooO0oO:F

    .line 2
    .line 3
    return-void
.end method
