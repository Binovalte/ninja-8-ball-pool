.class public Lcom/ninja/engine/l9$OooO0oO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Interpolator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/l9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0oO"
.end annotation


# instance fields
.field public OooO00o:F

.field public OooO0O0:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/l9$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/l9$OooO0oO;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/l9$OooO0oO;->OooO00o:F

    .line 2
    .line 3
    return v0
.end method

.method public OooO0O0(FZ)F
    .locals 0

    .line 1
    iput-boolean p2, p0, Lcom/ninja/engine/l9$OooO0oO;->OooO0O0:Z

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/l9$OooO0oO;->getInterpolation(F)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0OO(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/l9$OooO0oO;->OooO00o:F

    .line 2
    .line 3
    return-void
.end method

.method public getInterpolation(F)F
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/l9$OooO0oO;->OooO0O0:Z

    .line 2
    .line 3
    const/high16 v1, 0x40000000    # 2.0f

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/high16 v0, 0x3f800000    # 1.0f

    .line 8
    .line 9
    sub-float/2addr v0, p1

    .line 10
    float-to-double v2, v0

    .line 11
    iget p1, p0, Lcom/ninja/engine/l9$OooO0oO;->OooO00o:F

    .line 12
    .line 13
    mul-float p1, p1, v1

    .line 14
    .line 15
    float-to-double v0, p1

    .line 16
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->pow(DD)D

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 21
    .line 22
    sub-double/2addr v2, v0

    .line 23
    double-to-float p1, v2

    .line 24
    return p1

    .line 25
    :cond_0
    float-to-double v2, p1

    .line 26
    iget p1, p0, Lcom/ninja/engine/l9$OooO0oO;->OooO00o:F

    .line 27
    .line 28
    mul-float p1, p1, v1

    .line 29
    .line 30
    float-to-double v0, p1

    .line 31
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->pow(DD)D

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    double-to-float p1, v0

    .line 36
    return p1
.end method
