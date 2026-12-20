.class public Lcom/ninja/engine/ZG;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public OooO00o:F

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:I

.field public OooO0o0:I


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
.method public OooO00o(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/ninja/engine/ZG;->OooO0O0:I

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/ninja/engine/ZG;->OooO0OO:I

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lcom/ninja/engine/ZG;->OooO0Oo:I

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/ninja/engine/ZG;->OooO0o0:I

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getRotation()F

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput p1, p0, Lcom/ninja/engine/ZG;->OooO00o:F

    .line 30
    .line 31
    return-void
.end method

.method public OooO0O0()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/ZG;->OooO0o0:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/ZG;->OooO0OO:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public OooO0OO()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/ZG;->OooO0Oo:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/ZG;->OooO0O0:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method
