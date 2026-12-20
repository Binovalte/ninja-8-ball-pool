.class public Lcom/ninja/engine/eH$OooO0Oo;
.super Lcom/ninja/engine/eH;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/eH;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/eH;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooOO0(Landroid/view/View;FJLcom/ninja/engine/ooooo00;)Z
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/wz;->OooO0oo:Z

    .line 2
    .line 3
    return p1
.end method

.method public OooOO0O(Landroid/view/View;Lcom/ninja/engine/ooooo00;FJDD)Z
    .locals 6

    .line 1
    move-object v0, p0

    .line 2
    move v1, p3

    .line 3
    move-wide v2, p4

    .line 4
    move-object v4, p1

    .line 5
    move-object v5, p2

    .line 6
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/eH;->OooO0oO(FJLandroid/view/View;Lcom/ninja/engine/ooooo00;)F

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    invoke-static {p8, p9, p6, p7}, Ljava/lang/Math;->atan2(DD)D

    .line 11
    .line 12
    .line 13
    move-result-wide p3

    .line 14
    invoke-static {p3, p4}, Ljava/lang/Math;->toDegrees(D)D

    .line 15
    .line 16
    .line 17
    move-result-wide p3

    .line 18
    double-to-float p3, p3

    .line 19
    add-float/2addr p2, p3

    .line 20
    invoke-virtual {p1, p2}, Landroid/view/View;->setRotation(F)V

    .line 21
    .line 22
    .line 23
    iget-boolean p1, p0, Lcom/ninja/engine/wz;->OooO0oo:Z

    .line 24
    .line 25
    return p1
.end method
