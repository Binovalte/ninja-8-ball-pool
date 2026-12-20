.class public Lcom/ninja/engine/Tq$OooO;
.super Lcom/ninja/engine/Tq$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Tq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO"
.end annotation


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

.field public OooO0o0:F
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Tq$OooO0oo;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private OooO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq$OooO;->OooO0o0:F

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/Tq$OooO;F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Tq$OooO;->OooOO0(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/Tq$OooO;F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Tq$OooO;->OooOO0O(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/Tq$OooO;F)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/Tq$OooO;->OooOO0o(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/Tq$OooO;F)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/Tq$OooO;->OooOOO0(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private OooO0oo()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq$OooO;->OooO0Oo:F

    .line 2
    .line 3
    return v0
.end method

.method private OooOO0o(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq$OooO;->OooO0Oo:F

    .line 2
    .line 3
    return-void
.end method

.method private OooOOO0(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq$OooO;->OooO0o0:F

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/graphics/Matrix;Landroid/graphics/Path;)V
    .locals 4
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
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO;->OooO0o()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/Tq$OooO;->OooO0oO()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {p0}, Lcom/ninja/engine/Tq$OooO;->OooO0oo()F

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-direct {p0}, Lcom/ninja/engine/Tq$OooO;->OooO()F

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-virtual {p2, v0, v1, v2, v3}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final OooO0o()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq$OooO;->OooO0O0:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0oO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Tq$OooO;->OooO0OO:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooOO0(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq$OooO;->OooO0O0:F

    .line 2
    .line 3
    return-void
.end method

.method public final OooOO0O(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq$OooO;->OooO0OO:F

    .line 2
    .line 3
    return-void
.end method
