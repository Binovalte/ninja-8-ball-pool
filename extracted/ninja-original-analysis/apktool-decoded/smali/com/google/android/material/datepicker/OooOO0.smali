.class public Lcom/google/android/material/datepicker/OooOO0;
.super Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/datepicker/OooOO0$OooO0O0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
        "Lcom/google/android/material/datepicker/OooOO0$OooO0O0;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/datepicker/OooO0o<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/OooO0o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/datepicker/OooO0o<",
            "*>;)V"
        }
    .end annotation

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooOO0;->OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;

    return-void
.end method

.method public static synthetic Oooo0O0(Lcom/google/android/material/datepicker/OooOO0;)Lcom/google/android/material/datepicker/OooO0o;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/OooOO0;->OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;

    return-object p0
.end method


# virtual methods
.method public OooO0oO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooOO0;->OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;

    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO0o;->oo0o0O0()Lcom/google/android/material/datepicker/OooO00o;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO00o;->OooOooO()I

    move-result v0

    return v0
.end method

.method public bridge synthetic OooOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/google/android/material/datepicker/OooOO0$OooO0O0;

    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/datepicker/OooOO0;->Oooo0oO(Lcom/google/android/material/datepicker/OooOO0$OooO0O0;I)V

    return-void
.end method

.method public bridge synthetic OooOoO(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
    .locals 0
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/datepicker/OooOO0;->Oooo0oo(Landroid/view/ViewGroup;I)Lcom/google/android/material/datepicker/OooOO0$OooO0O0;

    move-result-object p1

    return-object p1
.end method

.method public final Oooo0OO(I)Landroid/view/View$OnClickListener;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/material/datepicker/OooOO0$OooO00o;

    invoke-direct {v0, p0, p1}, Lcom/google/android/material/datepicker/OooOO0$OooO00o;-><init>(Lcom/google/android/material/datepicker/OooOO0;I)V

    return-object v0
.end method

.method public Oooo0o(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooOO0;->OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;

    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO0o;->oo0o0O0()Lcom/google/android/material/datepicker/OooO00o;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO00o;->OooOoo0()Lcom/ninja/engine/T6;

    move-result-object v0

    iget v0, v0, Lcom/ninja/engine/T6;->OooOo0:I

    add-int/2addr v0, p1

    return v0
.end method

.method public Oooo0o0(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooOO0;->OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;

    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO0o;->oo0o0O0()Lcom/google/android/material/datepicker/OooO00o;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO00o;->OooOoo0()Lcom/ninja/engine/T6;

    move-result-object v0

    iget v0, v0, Lcom/ninja/engine/T6;->OooOo0:I

    sub-int/2addr p1, v0

    return p1
.end method

.method public Oooo0oO(Lcom/google/android/material/datepicker/OooOO0$OooO0O0;I)V
    .locals 7
    .param p1    # Lcom/google/android/material/datepicker/OooOO0$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p2}, Lcom/google/android/material/datepicker/OooOO0;->Oooo0o(I)I

    move-result p2

    iget-object v0, p1, Lcom/google/android/material/datepicker/OooOO0$OooO0O0;->Oooo0:Landroid/widget/TextView;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object v2, v4, v5

    const-string v2, "%d"

    invoke-static {v1, v2, v4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p1, Lcom/google/android/material/datepicker/OooOO0$OooO0O0;->Oooo0:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, p2}, Lcom/ninja/engine/oO0oo0O;->OooOO0O(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooOO0;->OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;

    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO0o;->o00O0OO()Lcom/ninja/engine/o0o000;

    move-result-object v0

    invoke-static {}, Lcom/ninja/engine/WE;->OooOo0O()Ljava/util/Calendar;

    move-result-object v1

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v2

    if-ne v2, p2, :cond_0

    iget-object v2, v0, Lcom/ninja/engine/o0o000;->OooO0o:Lcom/ninja/engine/o0o0000o;

    goto :goto_0

    :cond_0
    iget-object v2, v0, Lcom/ninja/engine/o0o000;->OooO0Oo:Lcom/ninja/engine/o0o0000o;

    :goto_0
    iget-object v4, p0, Lcom/google/android/material/datepicker/OooOO0;->OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;

    invoke-virtual {v4}, Lcom/google/android/material/datepicker/OooO0o;->o00O00Oo()Lcom/ninja/engine/oO0oo0;

    move-result-object v4

    invoke-interface {v4}, Lcom/ninja/engine/oO0oo0;->OooOo00()Ljava/util/Collection;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_1
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Long;

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    invoke-virtual {v1, v5, v6}, Ljava/util/Calendar;->setTimeInMillis(J)V

    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    move-result v5

    if-ne v5, p2, :cond_1

    iget-object v2, v0, Lcom/ninja/engine/o0o000;->OooO0o0:Lcom/ninja/engine/o0o0000o;

    goto :goto_1

    :cond_2
    iget-object v0, p1, Lcom/google/android/material/datepicker/OooOO0$OooO0O0;->Oooo0:Landroid/widget/TextView;

    invoke-virtual {v2, v0}, Lcom/ninja/engine/o0o0000o;->OooO0o(Landroid/widget/TextView;)V

    iget-object p1, p1, Lcom/google/android/material/datepicker/OooOO0$OooO0O0;->Oooo0:Landroid/widget/TextView;

    invoke-virtual {p0, p2}, Lcom/google/android/material/datepicker/OooOO0;->Oooo0OO(I)Landroid/view/View$OnClickListener;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public Oooo0oo(Landroid/view/ViewGroup;I)Lcom/google/android/material/datepicker/OooOO0$OooO0O0;
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    sget v0, Lcom/ninja/engine/ak$OooOO0O;->o000000:I

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    new-instance p2, Lcom/google/android/material/datepicker/OooOO0$OooO0O0;

    invoke-direct {p2, p1}, Lcom/google/android/material/datepicker/OooOO0$OooO0O0;-><init>(Landroid/widget/TextView;)V

    return-object p2
.end method
