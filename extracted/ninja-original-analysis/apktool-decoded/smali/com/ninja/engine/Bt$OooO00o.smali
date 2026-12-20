.class public final Lcom/ninja/engine/Bt$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x15
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Bt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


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

.method public static OooO00o(Lcom/ninja/engine/Bt;)Landroid/util/SizeF;
    .locals 2
    .param p0    # Lcom/ninja/engine/Bt;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/SizeF;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/Bt;->OooO0O0()F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/Bt;->OooO00o()F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-direct {v0, v1, p0}, Landroid/util/SizeF;-><init>(FF)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public static OooO0O0(Landroid/util/SizeF;)Lcom/ninja/engine/Bt;
    .locals 2
    .param p0    # Landroid/util/SizeF;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/Bt;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/util/SizeF;->getWidth()F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {p0}, Landroid/util/SizeF;->getHeight()F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-direct {v0, v1, p0}, Lcom/ninja/engine/Bt;-><init>(FF)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method
