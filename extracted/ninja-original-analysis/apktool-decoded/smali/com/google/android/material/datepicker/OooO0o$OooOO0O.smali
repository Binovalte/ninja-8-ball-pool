.class public Lcom/google/android/material/datepicker/OooO0o$OooOO0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/OooO0o;->o00O0O0o(Landroid/view/View;Lcom/google/android/material/datepicker/OooO;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/google/android/material/datepicker/OooO;

.field public final synthetic OooOo00:Lcom/google/android/material/datepicker/OooO0o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/OooO0o;Lcom/google/android/material/datepicker/OooO;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooOO0O;->OooOo00:Lcom/google/android/material/datepicker/OooO0o;

    iput-object p2, p0, Lcom/google/android/material/datepicker/OooO0o$OooOO0O;->OooOOoo:Lcom/google/android/material/datepicker/OooO;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooOO0O;->OooOo00:Lcom/google/android/material/datepicker/OooO0o;

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/OooO0o;->oo0oOO0()Landroidx/recyclerview/widget/LinearLayoutManager;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->oOO00O()I

    move-result p1

    add-int/lit8 p1, p1, 0x1

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0o$OooOO0O;->OooOo00:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {v0}, Lcom/google/android/material/datepicker/OooO0o;->o00O00o(Lcom/google/android/material/datepicker/OooO0o;)Landroidx/recyclerview/widget/RecyclerView;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    move-result v0

    if-ge p1, v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0o$OooOO0O;->OooOo00:Lcom/google/android/material/datepicker/OooO0o;

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO0o$OooOO0O;->OooOOoo:Lcom/google/android/material/datepicker/OooO;

    invoke-virtual {v1, p1}, Lcom/google/android/material/datepicker/OooO;->Oooo0OO(I)Lcom/ninja/engine/T6;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/OooO0o;->o00O0o00(Lcom/ninja/engine/T6;)V

    :cond_0
    return-void
.end method
