.class public final Lcom/google/android/material/carousel/OooO0O0$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/carousel/OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO00o:F

.field public final OooO0O0:F

.field public final OooO0OO:F

.field public final OooO0Oo:F

.field public final OooO0o:F

.field public final OooO0o0:Z

.field public final OooO0oO:F

.field public final OooO0oo:F


# direct methods
.method public constructor <init>(FFFF)V
    .locals 9

    .line 1
    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v8}, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;-><init>(FFFFZFFF)V

    return-void
.end method

.method public constructor <init>(FFFFZFFF)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    iput p2, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    iput p3, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    iput p4, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    iput-boolean p5, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o0:Z

    iput p6, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o:F

    iput p7, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0oO:F

    iput p8, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0oo:F

    return-void
.end method

.method public static OooO00o(Lcom/google/android/material/carousel/OooO0O0$OooO0OO;Lcom/google/android/material/carousel/OooO0O0$OooO0OO;F)Lcom/google/android/material/carousel/OooO0O0$OooO0OO;
    .locals 5
    .param p2    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v1, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    iget v2, p1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    invoke-static {v1, v2, p2}, Lcom/ninja/engine/o00O0oOo;->OooO00o(FFF)F

    move-result v1

    iget v2, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    iget v3, p1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    invoke-static {v2, v3, p2}, Lcom/ninja/engine/o00O0oOo;->OooO00o(FFF)F

    move-result v2

    iget v3, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    iget v4, p1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    invoke-static {v3, v4, p2}, Lcom/ninja/engine/o00O0oOo;->OooO00o(FFF)F

    move-result v3

    iget p0, p0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    iget p1, p1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o00O0oOo;->OooO00o(FFF)F

    move-result p0

    invoke-direct {v0, v1, v2, v3, p0}, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;-><init>(FFFF)V

    return-object v0
.end method
