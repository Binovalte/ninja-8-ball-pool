.class public Lcom/google/android/material/datepicker/OooO0o$OooO0Oo;
.super Lcom/ninja/engine/Ot;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/OooO0o;->o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic Oooo:I

.field public final synthetic OoooO00:Lcom/google/android/material/datepicker/OooO0o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/OooO0o;Landroid/content/Context;IZI)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0Oo;->OoooO00:Lcom/google/android/material/datepicker/OooO0o;

    iput p5, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0Oo;->Oooo:I

    invoke-direct {p0, p2, p3, p4}, Lcom/ninja/engine/Ot;-><init>(Landroid/content/Context;IZ)V

    return-void
.end method


# virtual methods
.method public o000ooOO(Landroidx/recyclerview/widget/RecyclerView$OooOooO;[I)V
    .locals 2
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0Oo;->Oooo:I

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0Oo;->OoooO00:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0o;->o00O00o(Lcom/google/android/material/datepicker/OooO0o;)Landroidx/recyclerview/widget/RecyclerView;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p1

    aput p1, p2, v1

    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0Oo;->OoooO00:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0o;->o00O00o(Lcom/google/android/material/datepicker/OooO0o;)Landroidx/recyclerview/widget/RecyclerView;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p1

    aput p1, p2, v0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0Oo;->OoooO00:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0o;->o00O00o(Lcom/google/android/material/datepicker/OooO0o;)Landroidx/recyclerview/widget/RecyclerView;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    aput p1, p2, v1

    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0Oo;->OoooO00:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0o;->o00O00o(Lcom/google/android/material/datepicker/OooO0o;)Landroidx/recyclerview/widget/RecyclerView;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    aput p1, p2, v0

    :goto_0
    return-void
.end method
