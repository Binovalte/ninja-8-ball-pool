.class public Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/FA;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/bottomappbar/BottomAppBar;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/FA<",
        "Lcom/google/android/material/floatingactionbutton/FloatingActionButton;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/bottomappbar/BottomAppBar;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomappbar/BottomAppBar;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO00o:Lcom/google/android/material/bottomappbar/BottomAppBar;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO0OO(Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)V

    return-void
.end method

.method public bridge synthetic OooO0O0(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO0Oo(Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)V

    return-void
.end method

.method public OooO0OO(Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)V
    .locals 3
    .param p1    # Lcom/google/android/material/floatingactionbutton/FloatingActionButton;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO00o:Lcom/google/android/material/bottomappbar/BottomAppBar;

    invoke-static {v0}, Lcom/google/android/material/bottomappbar/BottomAppBar;->o00000(Lcom/google/android/material/bottomappbar/BottomAppBar;)Lcom/ninja/engine/j5;

    move-result-object v0

    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO00o:Lcom/google/android/material/bottomappbar/BottomAppBar;

    invoke-static {v1}, Lcom/google/android/material/bottomappbar/BottomAppBar;->o000000o(Lcom/google/android/material/bottomappbar/BottomAppBar;)I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getScaleY()F

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->o00ooo(F)V

    return-void
.end method

.method public OooO0Oo(Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)V
    .locals 3
    .param p1    # Lcom/google/android/material/floatingactionbutton/FloatingActionButton;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO00o:Lcom/google/android/material/bottomappbar/BottomAppBar;

    invoke-static {v0}, Lcom/google/android/material/bottomappbar/BottomAppBar;->o000000o(Lcom/google/android/material/bottomappbar/BottomAppBar;)I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTranslationX()F

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO00o:Lcom/google/android/material/bottomappbar/BottomAppBar;

    invoke-static {v1}, Lcom/google/android/material/bottomappbar/BottomAppBar;->o00000O0(Lcom/google/android/material/bottomappbar/BottomAppBar;)Lcom/ninja/engine/o0Oo0O00;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ninja/engine/o0Oo0O00;->OooOOOO()F

    move-result v1

    cmpl-float v1, v1, v0

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO00o:Lcom/google/android/material/bottomappbar/BottomAppBar;

    invoke-static {v1}, Lcom/google/android/material/bottomappbar/BottomAppBar;->o00000O0(Lcom/google/android/material/bottomappbar/BottomAppBar;)Lcom/ninja/engine/o0Oo0O00;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/ninja/engine/o0Oo0O00;->OooOo0O(F)V

    iget-object v0, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO00o:Lcom/google/android/material/bottomappbar/BottomAppBar;

    invoke-static {v0}, Lcom/google/android/material/bottomappbar/BottomAppBar;->o00000(Lcom/google/android/material/bottomappbar/BottomAppBar;)Lcom/ninja/engine/j5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/j5;->invalidateSelf()V

    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    move-result v0

    neg-float v0, v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    move-result v0

    iget-object v2, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO00o:Lcom/google/android/material/bottomappbar/BottomAppBar;

    invoke-static {v2}, Lcom/google/android/material/bottomappbar/BottomAppBar;->o00000O0(Lcom/google/android/material/bottomappbar/BottomAppBar;)Lcom/ninja/engine/o0Oo0O00;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ninja/engine/o0Oo0O00;->OooO0o()F

    move-result v2

    cmpl-float v2, v2, v0

    if-eqz v2, :cond_2

    iget-object v2, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO00o:Lcom/google/android/material/bottomappbar/BottomAppBar;

    invoke-static {v2}, Lcom/google/android/material/bottomappbar/BottomAppBar;->o00000O0(Lcom/google/android/material/bottomappbar/BottomAppBar;)Lcom/ninja/engine/o0Oo0O00;

    move-result-object v2

    invoke-virtual {v2, v0}, Lcom/ninja/engine/o0Oo0O00;->OooOOOo(F)V

    iget-object v0, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO00o:Lcom/google/android/material/bottomappbar/BottomAppBar;

    invoke-static {v0}, Lcom/google/android/material/bottomappbar/BottomAppBar;->o00000(Lcom/google/android/material/bottomappbar/BottomAppBar;)Lcom/ninja/engine/j5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/j5;->invalidateSelf()V

    :cond_2
    iget-object v0, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0O0;->OooO00o:Lcom/google/android/material/bottomappbar/BottomAppBar;

    invoke-static {v0}, Lcom/google/android/material/bottomappbar/BottomAppBar;->o00000(Lcom/google/android/material/bottomappbar/BottomAppBar;)Lcom/ninja/engine/j5;

    move-result-object v0

    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result v2

    if-nez v2, :cond_3

    invoke-virtual {p1}, Landroid/view/View;->getScaleY()F

    move-result v1

    :cond_3
    invoke-virtual {v0, v1}, Lcom/ninja/engine/j5;->o00ooo(F)V

    return-void
.end method
