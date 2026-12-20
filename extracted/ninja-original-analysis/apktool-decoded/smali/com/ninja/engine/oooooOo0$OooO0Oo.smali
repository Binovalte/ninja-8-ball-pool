.class public Lcom/ninja/engine/oooooOo0$OooO0Oo;
.super Lcom/ninja/engine/oooooOo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oooooOo0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public OooO:Ljava/lang/String;

.field public OooOO0:I


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oooooOo0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oooooOo0$OooO0Oo;->OooO:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/mC;->OooO00o(Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lcom/ninja/engine/oooooOo0$OooO0Oo;->OooOO0:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO0oo(Lcom/ninja/engine/w7;F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oooooOo0$OooO0Oo;->OooOO0:I

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oooooOo0;->OooO00o(F)F

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-virtual {p1, v0, p2}, Lcom/ninja/engine/w7;->OooO0O0(IF)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooOO0o(Lcom/ninja/engine/w7;FDD)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oooooOo0;->OooO00o(F)F

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-static {p5, p6, p3, p4}, Ljava/lang/Math;->atan2(DD)D

    .line 6
    .line 7
    .line 8
    move-result-wide p3

    .line 9
    invoke-static {p3, p4}, Ljava/lang/Math;->toDegrees(D)D

    .line 10
    .line 11
    .line 12
    move-result-wide p3

    .line 13
    double-to-float p3, p3

    .line 14
    add-float/2addr p2, p3

    .line 15
    invoke-virtual {p1, p2}, Lcom/ninja/engine/w7;->OoooO0(F)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
