.class public Lcom/google/android/material/bottomsheet/OooO0O0;
.super Lcom/ninja/engine/o00Ooooo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/bottomsheet/OooO0O0$OooO0O0;
    }
.end annotation


# instance fields
.field public o0000o0:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o00Ooooo;-><init>()V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ValidFragment"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/o00Ooooo;-><init>(I)V

    return-void
.end method

.method public static synthetic o00oOOo(Lcom/google/android/material/bottomsheet/OooO0O0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/OooO0O0;->o00O0o0()V

    return-void
.end method


# virtual methods
.method public o00O00o()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lcom/google/android/material/bottomsheet/OooO0O0;->o00O0o0o(Z)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0}, Lcom/ninja/engine/oOO0o0OO;->o00O00o()V

    :cond_0
    return-void
.end method

.method public o00O00o0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/google/android/material/bottomsheet/OooO0O0;->o00O0o0o(Z)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0}, Lcom/ninja/engine/oOO0o0OO;->o00O00o0()V

    :cond_0
    return-void
.end method

.method public o00O0O0o(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance p1, Lcom/google/android/material/bottomsheet/OooO00o;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->OooOOoo()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0}, Lcom/ninja/engine/oOO0o0OO;->o00O0O0()I

    move-result v1

    invoke-direct {p1, v0, v1}, Lcom/google/android/material/bottomsheet/OooO00o;-><init>(Landroid/content/Context;I)V

    return-object p1
.end method

.method public final o00O0o0()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/bottomsheet/OooO0O0;->o0000o0:Z

    if-eqz v0, :cond_0

    invoke-super {p0}, Lcom/ninja/engine/oOO0o0OO;->o00O00o()V

    goto :goto_0

    :cond_0
    invoke-super {p0}, Lcom/ninja/engine/oOO0o0OO;->o00O00o0()V

    :goto_0
    return-void
.end method

.method public final o00O0o0O(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Z)V
    .locals 2
    .param p1    # Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
            "*>;Z)V"
        }
    .end annotation

    .line 1
    iput-boolean p2, p0, Lcom/google/android/material/bottomsheet/OooO0O0;->o0000o0:Z

    invoke-virtual {p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->getState()I

    move-result p2

    const/4 v0, 0x5

    if-ne p2, v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/OooO0O0;->o00O0o0()V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0o0OO;->o00O0()Landroid/app/Dialog;

    move-result-object p2

    instance-of p2, p2, Lcom/google/android/material/bottomsheet/OooO00o;

    if-eqz p2, :cond_1

    invoke-virtual {p0}, Lcom/ninja/engine/oOO0o0OO;->o00O0()Landroid/app/Dialog;

    move-result-object p2

    check-cast p2, Lcom/google/android/material/bottomsheet/OooO00o;

    invoke-virtual {p2}, Lcom/google/android/material/bottomsheet/OooO00o;->OooOoO0()V

    :cond_1
    new-instance p2, Lcom/google/android/material/bottomsheet/OooO0O0$OooO0O0;

    const/4 v1, 0x0

    invoke-direct {p2, p0, v1}, Lcom/google/android/material/bottomsheet/OooO0O0$OooO0O0;-><init>(Lcom/google/android/material/bottomsheet/OooO0O0;Lcom/google/android/material/bottomsheet/OooO0O0$OooO00o;)V

    invoke-virtual {p1, p2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Oooooo(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$OooO0oO;)V

    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->OooO00o(I)V

    :goto_0
    return-void
.end method

.method public final o00O0o0o(Z)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0o0OO;->o00O0()Landroid/app/Dialog;

    move-result-object v0

    instance-of v1, v0, Lcom/google/android/material/bottomsheet/OooO00o;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/google/android/material/bottomsheet/OooO00o;

    invoke-virtual {v0}, Lcom/google/android/material/bottomsheet/OooO00o;->OooOo0()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->o0000O0()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/bottomsheet/OooO00o;->OooOo0O()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, v1, p1}, Lcom/google/android/material/bottomsheet/OooO0O0;->o00O0o0O(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Z)V

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
