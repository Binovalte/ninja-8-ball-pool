.class public Lcom/google/android/material/datepicker/OooO0o$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/material/datepicker/OooO0o$OooOOO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/OooO0o;->o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/datepicker/OooO0o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/OooO0o;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0o0;->OooO00o:Lcom/google/android/material/datepicker/OooO0o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0o0;->OooO00o:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {v0}, Lcom/google/android/material/datepicker/OooO0o;->o00O00oO(Lcom/google/android/material/datepicker/OooO0o;)Lcom/google/android/material/datepicker/OooO00o;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO00o;->OooOO0o()Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lcom/google/android/material/datepicker/OooO00o$OooO0OO;->OooOOo0(J)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0o0;->OooO00o:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {v0}, Lcom/google/android/material/datepicker/OooO0o;->oo00o(Lcom/google/android/material/datepicker/OooO0o;)Lcom/ninja/engine/oO0oo0;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/oO0oo0;->OooOo0O(J)V

    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0o0;->OooO00o:Lcom/google/android/material/datepicker/OooO0o;

    iget-object p1, p1, Lcom/ninja/engine/ag;->o000000:Ljava/util/LinkedHashSet;

    invoke-virtual {p1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/ninja/engine/Zb;

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0o0;->OooO00o:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {v0}, Lcom/google/android/material/datepicker/OooO0o;->oo00o(Lcom/google/android/material/datepicker/OooO0o;)Lcom/ninja/engine/oO0oo0;

    move-result-object v0

    invoke-interface {v0}, Lcom/ninja/engine/oO0oo0;->OooOo0()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p2, v0}, Lcom/ninja/engine/Zb;->OooO0O0(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0o0;->OooO00o:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0o;->o00O00o(Lcom/google/android/material/datepicker/OooO0o;)Landroidx/recyclerview/widget/RecyclerView;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOOO0()V

    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0o0;->OooO00o:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0o;->o00O0(Lcom/google/android/material/datepicker/OooO0o;)Landroidx/recyclerview/widget/RecyclerView;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0o0;->OooO00o:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0o;->o00O0(Lcom/google/android/material/datepicker/OooO0o;)Landroidx/recyclerview/widget/RecyclerView;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOOO0()V

    :cond_1
    return-void
.end method
