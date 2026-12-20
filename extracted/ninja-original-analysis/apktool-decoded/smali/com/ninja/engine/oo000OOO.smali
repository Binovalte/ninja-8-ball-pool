.class public Lcom/ninja/engine/oo000OOO;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public OooO00o:F

.field public OooO0O0:F

.field public OooO0OO:F

.field public OooO0Oo:F


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final OooO00o()F
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo000OOO;->OooO0O0:F

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oo000OOO;->OooO0OO:F

    .line 4
    .line 5
    add-float/2addr v0, v1

    .line 6
    const/high16 v1, 0x3f000000    # 0.5f

    .line 7
    .line 8
    mul-float v0, v0, v1

    .line 9
    .line 10
    return v0
.end method

.method public final OooO0O0()F
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo000OOO;->OooO0Oo:F

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oo000OOO;->OooO00o:F

    .line 4
    .line 5
    add-float/2addr v0, v1

    .line 6
    const/high16 v1, 0x3f000000    # 0.5f

    .line 7
    .line 8
    mul-float v0, v0, v1

    .line 9
    .line 10
    return v0
.end method
