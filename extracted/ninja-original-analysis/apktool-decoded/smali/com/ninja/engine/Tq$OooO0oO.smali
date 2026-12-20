.class public Lcom/ninja/engine/Tq$OooO0oO;
.super Lcom/ninja/engine/Tq$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Tq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0oO"
.end annotation


# instance fields
.field public OooO0O0:F

.field public OooO0OO:F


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

.method public static synthetic OooO0O0(Lcom/ninja/engine/Tq$OooO0oO;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/Tq$OooO0oO;->OooO0O0:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/Tq$OooO0oO;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq$OooO0oO;->OooO0O0:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/Tq$OooO0oO;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/Tq$OooO0oO;->OooO0OO:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/Tq$OooO0oO;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Tq$OooO0oO;->OooO0OO:F

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public OooO00o(Landroid/graphics/Matrix;Landroid/graphics/Path;)V
    .locals 2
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
    iget v0, p0, Lcom/ninja/engine/Tq$OooO0oO;->OooO0O0:F

    .line 10
    .line 11
    iget v1, p0, Lcom/ninja/engine/Tq$OooO0oO;->OooO0OO:F

    .line 12
    .line 13
    invoke-virtual {p2, v0, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
