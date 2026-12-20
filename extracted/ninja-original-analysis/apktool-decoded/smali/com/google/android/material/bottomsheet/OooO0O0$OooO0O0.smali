.class public Lcom/google/android/material/bottomsheet/OooO0O0$OooO0O0;
.super Lcom/google/android/material/bottomsheet/BottomSheetBehavior$OooO0oO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/bottomsheet/OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/bottomsheet/OooO0O0;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomsheet/OooO0O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0O0$OooO0O0;->OooO00o:Lcom/google/android/material/bottomsheet/OooO0O0;

    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$OooO0oO;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/android/material/bottomsheet/OooO0O0;Lcom/google/android/material/bottomsheet/OooO0O0$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/google/android/material/bottomsheet/OooO0O0$OooO0O0;-><init>(Lcom/google/android/material/bottomsheet/OooO0O0;)V

    return-void
.end method


# virtual methods
.method public OooO0O0(Landroid/view/View;F)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooO0OO(Landroid/view/View;I)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x5

    if-ne p2, p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0O0$OooO0O0;->OooO00o:Lcom/google/android/material/bottomsheet/OooO0O0;

    invoke-static {p1}, Lcom/google/android/material/bottomsheet/OooO0O0;->o00oOOo(Lcom/google/android/material/bottomsheet/OooO0O0;)V

    :cond_0
    return-void
.end method
