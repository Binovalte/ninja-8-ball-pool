.class public Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/carousel/CarouselLayoutManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final OooO00o:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

.field public final OooO0O0:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;


# direct methods
.method public constructor <init>(Lcom/google/android/material/carousel/OooO0O0$OooO0OO;Lcom/google/android/material/carousel/OooO0O0$OooO0OO;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget v0, p1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    iget v1, p2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o:F

    cmpg-float v0, v0, v1

    if-gtz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Lcom/ninja/engine/ih;->OooO00o(Z)V

    iput-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;->OooO00o:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iput-object p2, p0, Lcom/google/android/material/carousel/CarouselLayoutManager$OooO0Oo;->OooO0O0:Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    return-void
.end method
