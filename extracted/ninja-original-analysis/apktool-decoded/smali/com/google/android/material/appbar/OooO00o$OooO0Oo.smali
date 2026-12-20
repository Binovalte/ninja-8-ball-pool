.class public Lcom/google/android/material/appbar/OooO00o$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/material/appbar/AppBarLayout$OooO0oO;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/appbar/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/appbar/OooO00o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/appbar/OooO00o;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/google/android/material/appbar/AppBarLayout;I)V
    .locals 8

    .line 1
    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    iput p2, p1, Lcom/google/android/material/appbar/OooO00o;->OoooO00:I

    iget-object p1, p1, Lcom/google/android/material/appbar/OooO00o;->OoooO0O:Lcom/ninja/engine/mJ;

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/ninja/engine/mJ;->OooOOo()I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v1, :cond_3

    iget-object v3, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    check-cast v4, Lcom/google/android/material/appbar/OooO00o$OooO0OO;

    invoke-static {v3}, Lcom/google/android/material/appbar/OooO00o;->OooOO0O(Landroid/view/View;)Lcom/ninja/engine/IG;

    move-result-object v5

    iget v6, v4, Lcom/google/android/material/appbar/OooO00o$OooO0OO;->OooO00o:I

    const/4 v7, 0x1

    if-eq v6, v7, :cond_2

    const/4 v3, 0x2

    if-eq v6, v3, :cond_1

    goto :goto_3

    :cond_1
    neg-int v3, p2

    int-to-float v3, v3

    iget v4, v4, Lcom/google/android/material/appbar/OooO00o$OooO0OO;->OooO0O0:F

    mul-float v3, v3, v4

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    :goto_2
    invoke-virtual {v5, v3}, Lcom/ninja/engine/IG;->OooOO0O(I)Z

    goto :goto_3

    :cond_2
    neg-int v4, p2

    iget-object v6, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    invoke-virtual {v6, v3}, Lcom/google/android/material/appbar/OooO00o;->OooO(Landroid/view/View;)I

    move-result v3

    invoke-static {v4, v0, v3}, Lcom/ninja/engine/B5;->OooO0o0(III)I

    move-result v3

    goto :goto_2

    :goto_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_3
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    invoke-virtual {v0}, Lcom/google/android/material/appbar/OooO00o;->OooOoOO()V

    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    iget-object v1, v0, Lcom/google/android/material/appbar/OooO00o;->Oooo00o:Landroid/graphics/drawable/Drawable;

    if-eqz v1, :cond_4

    if-lez p1, :cond_4

    invoke-static {v0}, Lcom/ninja/engine/jG;->o000Oo0(Landroid/view/View;)V

    :cond_4
    iget-object v0, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    invoke-static {v1}, Lcom/ninja/engine/jG;->Oooooo(Landroid/view/View;)I

    move-result v1

    sub-int v1, v0, v1

    sub-int/2addr v1, p1

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    invoke-virtual {p1}, Lcom/google/android/material/appbar/OooO00o;->getScrimVisibleHeightTrigger()I

    move-result p1

    sub-int/2addr v0, p1

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    iget-object p1, p1, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    int-to-float v0, v0

    int-to-float v2, v1

    div-float/2addr v0, v2

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v3, v0}, Ljava/lang/Math;->min(FF)F

    move-result v0

    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0ooo0o0;->o000OOo(F)V

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    iget-object v0, p1, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    iget p1, p1, Lcom/google/android/material/appbar/OooO00o;->OoooO00:I

    add-int/2addr p1, v1

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0ooo0o0;->o00o0O(I)V

    iget-object p1, p0, Lcom/google/android/material/appbar/OooO00o$OooO0Oo;->OooO00o:Lcom/google/android/material/appbar/OooO00o;

    iget-object p1, p1, Lcom/google/android/material/appbar/OooO00o;->OooOoo:Lcom/ninja/engine/o0ooo0o0;

    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    move-result p2

    int-to-float p2, p2

    div-float/2addr p2, v2

    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0ooo0o0;->oo0o0Oo(F)V

    return-void
.end method
