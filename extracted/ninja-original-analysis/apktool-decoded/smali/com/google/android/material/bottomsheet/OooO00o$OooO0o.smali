.class public Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;
.super Lcom/google/android/material/bottomsheet/BottomSheetBehavior$OooO0oO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/bottomsheet/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o"
.end annotation


# instance fields
.field public final OooO00o:Ljava/lang/Boolean;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/mJ;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0OO:Landroid/view/Window;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0Oo:Z


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/ninja/engine/mJ;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$OooO0oO;-><init>()V

    iput-object p2, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0O0:Lcom/ninja/engine/mJ;

    invoke-static {p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->o0OOO0o(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object p2

    invoke-virtual {p2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->o000000O()Lcom/ninja/engine/j5;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Lcom/ninja/engine/j5;->OooOoO()Landroid/content/res/ColorStateList;

    move-result-object p2

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/jG;->Oooo0oo(Landroid/view/View;)Landroid/content/res/ColorStateList;

    move-result-object p2

    :goto_0
    if-eqz p2, :cond_1

    invoke-virtual {p2}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result p1

    :goto_1
    invoke-static {p1}, Lcom/ninja/engine/H1;->OooOOo0(I)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    :goto_2
    iput-object p1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO00o:Ljava/lang/Boolean;

    goto :goto_3

    :cond_1
    invoke-static {p1}, Lcom/ninja/engine/qH;->OooOO0(Landroid/view/View;)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    goto :goto_2

    :goto_3
    return-void
.end method

.method public synthetic constructor <init>(Landroid/view/View;Lcom/ninja/engine/mJ;Lcom/google/android/material/bottomsheet/OooO00o$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;-><init>(Landroid/view/View;Lcom/ninja/engine/mJ;)V

    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0Oo(Landroid/view/View;)V

    return-void
.end method

.method public OooO0O0(Landroid/view/View;F)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0Oo(Landroid/view/View;)V

    return-void
.end method

.method public OooO0OO(Landroid/view/View;I)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0Oo(Landroid/view/View;)V

    return-void
.end method

.method public final OooO0Oo(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0O0:Lcom/ninja/engine/mJ;

    invoke-virtual {v1}, Lcom/ninja/engine/mJ;->OooOOo()I

    move-result v1

    if-ge v0, v1, :cond_2

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0OO:Landroid/view/Window;

    if-eqz v0, :cond_1

    iget-object v1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO00o:Ljava/lang/Boolean;

    if-nez v1, :cond_0

    iget-boolean v1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0Oo:Z

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_0
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOoOo;->OooO0oO(Landroid/view/Window;Z)V

    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0O0:Lcom/ninja/engine/mJ;

    invoke-virtual {v1}, Lcom/ninja/engine/mJ;->OooOOo()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v2

    sub-int/2addr v1, v2

    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    move-result v2

    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    move-result v3

    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/view/View;->setPadding(IIII)V

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0OO:Landroid/view/Window;

    if-eqz v0, :cond_3

    iget-boolean v1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0Oo:Z

    invoke-static {v0, v1}, Lcom/ninja/engine/oOOoOo;->OooO0oO(Landroid/view/Window;Z)V

    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/view/View;->setPadding(IIII)V

    :cond_4
    :goto_1
    return-void
.end method

.method public OooO0o0(Landroid/view/Window;)V
    .locals 1
    .param p1    # Landroid/view/Window;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0OO:Landroid/view/Window;

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    iput-object p1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0OO:Landroid/view/Window;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/ninja/engine/HI;->OooO00o(Landroid/view/Window;Landroid/view/View;)Lcom/ninja/engine/QJ;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/QJ;->OooO0o()Z

    move-result p1

    iput-boolean p1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0o;->OooO0Oo:Z

    :cond_1
    return-void
.end method
