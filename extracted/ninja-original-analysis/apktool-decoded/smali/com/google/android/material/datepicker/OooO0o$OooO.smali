.class public Lcom/google/android/material/datepicker/OooO0o$OooO;
.super Landroidx/recyclerview/widget/RecyclerView$OooOo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/OooO0o;->o00O0O0o(Landroid/view/View;Lcom/google/android/material/datepicker/OooO;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/datepicker/OooO;

.field public final synthetic OooO0O0:Lcom/google/android/material/button/MaterialButton;

.field public final synthetic OooO0OO:Lcom/google/android/material/datepicker/OooO0o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/OooO0o;Lcom/google/android/material/datepicker/OooO;Lcom/google/android/material/button/MaterialButton;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO;->OooO0OO:Lcom/google/android/material/datepicker/OooO0o;

    iput-object p2, p0, Lcom/google/android/material/datepicker/OooO0o$OooO;->OooO00o:Lcom/google/android/material/datepicker/OooO;

    iput-object p3, p0, Lcom/google/android/material/datepicker/OooO0o$OooO;->OooO0O0:Lcom/google/android/material/button/MaterialButton;

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOo0;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    if-nez p2, :cond_0

    iget-object p2, p0, Lcom/google/android/material/datepicker/OooO0o$OooO;->OooO0O0:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public OooO0O0(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO;->OooO0OO:Lcom/google/android/material/datepicker/OooO0o;

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/OooO0o;->oo0oOO0()Landroidx/recyclerview/widget/LinearLayoutManager;

    move-result-object p1

    if-gez p2, :cond_0

    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->oOO00O()I

    move-result p1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->o00O00o0()I

    move-result p1

    :goto_0
    iget-object p2, p0, Lcom/google/android/material/datepicker/OooO0o$OooO;->OooO0OO:Lcom/google/android/material/datepicker/OooO0o;

    iget-object p3, p0, Lcom/google/android/material/datepicker/OooO0o$OooO;->OooO00o:Lcom/google/android/material/datepicker/OooO;

    invoke-virtual {p3, p1}, Lcom/google/android/material/datepicker/OooO;->Oooo0OO(I)Lcom/ninja/engine/T6;

    move-result-object p3

    invoke-static {p2, p3}, Lcom/google/android/material/datepicker/OooO0o;->o00O0O0O(Lcom/google/android/material/datepicker/OooO0o;Lcom/ninja/engine/T6;)Lcom/ninja/engine/T6;

    iget-object p2, p0, Lcom/google/android/material/datepicker/OooO0o$OooO;->OooO0O0:Lcom/google/android/material/button/MaterialButton;

    iget-object p3, p0, Lcom/google/android/material/datepicker/OooO0o$OooO;->OooO00o:Lcom/google/android/material/datepicker/OooO;

    invoke-virtual {p3, p1}, Lcom/google/android/material/datepicker/OooO;->Oooo0o0(I)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method
