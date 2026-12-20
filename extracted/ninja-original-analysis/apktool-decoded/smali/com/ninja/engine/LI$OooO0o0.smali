.class public Lcom/ninja/engine/LI$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/LI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation


# instance fields
.field public final OooO00o:I

.field public OooO0O0:F

.field public final OooO0OO:Landroid/view/animation/Interpolator;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0Oo:J

.field public OooO0o0:F


# direct methods
.method public constructor <init>(ILandroid/view/animation/Interpolator;J)V
    .locals 0
    .param p2    # Landroid/view/animation/Interpolator;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO00o:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO0OO:Landroid/view/animation/Interpolator;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO0Oo:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO0o0:F

    .line 2
    .line 3
    return v0
.end method

.method public OooO0O0()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO0Oo:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public OooO0OO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO0O0:F

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO0OO:Landroid/view/animation/Interpolator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO0O0:F

    .line 6
    .line 7
    invoke-interface {v0, v1}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    iget v0, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO0O0:F

    .line 13
    .line 14
    return v0
.end method

.method public OooO0o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO00o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o0()Landroid/view/animation/Interpolator;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO0OO:Landroid/view/animation/Interpolator;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO0o0:F

    .line 2
    .line 3
    return-void
.end method

.method public OooO0oo(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/LI$OooO0o0;->OooO0O0:F

    .line 2
    .line 3
    return-void
.end method
