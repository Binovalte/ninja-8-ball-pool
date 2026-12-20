.class public Lcom/google/android/material/bottomsheet/OooO00o$OooO0OO;
.super Lcom/ninja/engine/OoooOOo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/bottomsheet/OooO00o;->OooOooO(ILandroid/view/View;Landroid/view/ViewGroup$LayoutParams;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0Oo:Lcom/google/android/material/bottomsheet/OooO00o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomsheet/OooO00o;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0OO;->OooO0Oo:Lcom/google/android/material/bottomsheet/OooO00o;

    invoke-direct {p0}, Lcom/ninja/engine/OoooOOo;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 0
    .param p2    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/OoooOOo;->OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0OO;->OooO0Oo:Lcom/google/android/material/bottomsheet/OooO00o;

    .line 5
    .line 6
    iget-boolean p1, p1, Lcom/google/android/material/bottomsheet/OooO00o;->OooOoo:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/high16 p1, 0x100000

    .line 11
    .line 12
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->OooO00o(I)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    :goto_0
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o000Ooo(Z)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    goto :goto_0

    .line 22
    :goto_1
    return-void
.end method

.method public OooOO0(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 2

    .line 1
    const/high16 v0, 0x100000

    if-ne p2, v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0OO;->OooO0Oo:Lcom/google/android/material/bottomsheet/OooO00o;

    iget-boolean v1, v0, Lcom/google/android/material/bottomsheet/OooO00o;->OooOoo:Z

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/bottomsheet/OooO00o;->cancel()V

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-super {p0, p1, p2, p3}, Lcom/ninja/engine/OoooOOo;->OooOO0(Landroid/view/View;ILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method
