.class public Lcom/ninja/engine/k9$OooOOOO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Interpolator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/k9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooOOOO"
.end annotation


# static fields
.field public static final OooO0OO:F = 1.0f


# instance fields
.field public OooO00o:Z

.field public final synthetic OooO0O0:Lcom/ninja/engine/k9;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/k9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k9$OooOOOO;->OooO0O0:Lcom/ninja/engine/k9;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/k9$OooOOOO;FZ)F
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/k9$OooOOOO;->OooO0O0(FZ)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final OooO0O0(FZ)F
    .locals 0

    .line 1
    iput-boolean p2, p0, Lcom/ninja/engine/k9$OooOOOO;->OooO00o:Z

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/k9$OooOOOO;->getInterpolation(F)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getInterpolation(F)F
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/k9$OooOOOO;->OooO00o:Z

    .line 2
    .line 3
    const-wide/high16 v1, 0x4000000000000000L    # 2.0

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
    float-to-double v3, v0

    .line 11
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->pow(DD)D

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 16
    .line 17
    sub-double/2addr v2, v0

    .line 18
    double-to-float p1, v2

    .line 19
    return p1

    .line 20
    :cond_0
    float-to-double v3, p1

    .line 21
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->pow(DD)D

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    double-to-float p1, v0

    .line 26
    return p1
.end method
