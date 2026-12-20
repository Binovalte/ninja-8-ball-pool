.class public Lcom/google/android/material/datepicker/OooO;
.super Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/datepicker/OooO$OooO0O0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
        "Lcom/google/android/material/datepicker/OooO$OooO0O0;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO0Oo:Lcom/google/android/material/datepicker/OooO00o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0o:Lcom/ninja/engine/oO0oo0o0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0o0:Lcom/ninja/engine/oO0oo0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO0oo0<",
            "*>;"
        }
    .end annotation
.end field

.field public final OooO0oO:Lcom/google/android/material/datepicker/OooO0o$OooOOO0;

.field public final OooO0oo:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/oO0oo0;Lcom/google/android/material/datepicker/OooO00o;Lcom/ninja/engine/oO0oo0o0;Lcom/google/android/material/datepicker/OooO0o$OooOOO0;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/datepicker/OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oO0oo0o0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/oO0oo0<",
            "*>;",
            "Lcom/google/android/material/datepicker/OooO00o;",
            "Lcom/ninja/engine/oO0oo0o0;",
            "Lcom/google/android/material/datepicker/OooO0o$OooOOO0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3}, Lcom/google/android/material/datepicker/OooO00o;->OooOoo0()Lcom/ninja/engine/T6;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p3}, Lcom/google/android/material/datepicker/OooO00o;->OooOOO0()Lcom/ninja/engine/T6;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p3}, Lcom/google/android/material/datepicker/OooO00o;->OooOoO()Lcom/ninja/engine/T6;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0, v2}, Lcom/ninja/engine/T6;->OooO0oo(Lcom/ninja/engine/T6;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-gtz v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v2, v1}, Lcom/ninja/engine/T6;->OooO0oo(Lcom/ninja/engine/T6;)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-gtz v0, :cond_1

    .line 27
    .line 28
    sget v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOoO0:I

    .line 29
    .line 30
    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0o;->o00O0OOo(Landroid/content/Context;)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    mul-int v0, v0, v1

    .line 35
    .line 36
    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0oO;->o00OO(Landroid/content/Context;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0o;->o00O0OOo(Landroid/content/Context;)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 p1, 0x0

    .line 48
    :goto_0
    add-int/2addr v0, p1

    .line 49
    iput v0, p0, Lcom/google/android/material/datepicker/OooO;->OooO0oo:I

    .line 50
    .line 51
    iput-object p3, p0, Lcom/google/android/material/datepicker/OooO;->OooO0Oo:Lcom/google/android/material/datepicker/OooO00o;

    .line 52
    .line 53
    iput-object p2, p0, Lcom/google/android/material/datepicker/OooO;->OooO0o0:Lcom/ninja/engine/oO0oo0;

    .line 54
    .line 55
    iput-object p4, p0, Lcom/google/android/material/datepicker/OooO;->OooO0o:Lcom/ninja/engine/oO0oo0o0;

    .line 56
    .line 57
    iput-object p5, p0, Lcom/google/android/material/datepicker/OooO;->OooO0oO:Lcom/google/android/material/datepicker/OooO0o$OooOOO0;

    .line 58
    .line 59
    const/4 p1, 0x1

    .line 60
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->Oooo00O(Z)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 65
    .line 66
    const-string p2, "currentPage cannot be after lastPage"

    .line 67
    .line 68
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p1

    .line 72
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 73
    .line 74
    const-string p2, "firstPage cannot be after currentPage"

    .line 75
    .line 76
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p1
.end method

.method public static synthetic Oooo0O0(Lcom/google/android/material/datepicker/OooO;)Lcom/google/android/material/datepicker/OooO0o$OooOOO0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/OooO;->OooO0oO:Lcom/google/android/material/datepicker/OooO0o$OooOOO0;

    return-object p0
.end method


# virtual methods
.method public OooO0oO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO;->OooO0Oo:Lcom/google/android/material/datepicker/OooO00o;

    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO00o;->OooOoO0()I

    move-result v0

    return v0
.end method

.method public OooO0oo(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO;->OooO0Oo:Lcom/google/android/material/datepicker/OooO00o;

    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO00o;->OooOoo0()Lcom/ninja/engine/T6;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ninja/engine/T6;->OooOoo0(I)Lcom/ninja/engine/T6;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/T6;->OooOoOO()J

    move-result-wide v0

    return-wide v0
.end method

.method public bridge synthetic OooOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/google/android/material/datepicker/OooO$OooO0O0;

    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/datepicker/OooO;->Oooo0oO(Lcom/google/android/material/datepicker/OooO$OooO0O0;I)V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/datepicker/OooO;->Oooo0oo(Landroid/view/ViewGroup;I)Lcom/google/android/material/datepicker/OooO$OooO0O0;

    move-result-object p1

    return-object p1
.end method

.method public Oooo0OO(I)Lcom/ninja/engine/T6;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO;->OooO0Oo:Lcom/google/android/material/datepicker/OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO00o;->OooOoo0()Lcom/ninja/engine/T6;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/T6;->OooOoo0(I)Lcom/ninja/engine/T6;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public Oooo0o(Lcom/ninja/engine/T6;)I
    .locals 1
    .param p1    # Lcom/ninja/engine/T6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO;->OooO0Oo:Lcom/google/android/material/datepicker/OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO00o;->OooOoo0()Lcom/ninja/engine/T6;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/T6;->OooOoo(Lcom/ninja/engine/T6;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public Oooo0o0(I)Ljava/lang/CharSequence;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/OooO;->Oooo0OO(I)Lcom/ninja/engine/T6;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/T6;->OooOoO()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public Oooo0oO(Lcom/google/android/material/datepicker/OooO$OooO0O0;I)V
    .locals 4
    .param p1    # Lcom/google/android/material/datepicker/OooO$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO;->OooO0Oo:Lcom/google/android/material/datepicker/OooO00o;

    invoke-virtual {v0}, Lcom/google/android/material/datepicker/OooO00o;->OooOoo0()Lcom/ninja/engine/T6;

    move-result-object v0

    invoke-virtual {v0, p2}, Lcom/ninja/engine/T6;->OooOoo0(I)Lcom/ninja/engine/T6;

    move-result-object p2

    iget-object v0, p1, Lcom/google/android/material/datepicker/OooO$OooO0O0;->Oooo0:Landroid/widget/TextView;

    invoke-virtual {p2}, Lcom/ninja/engine/T6;->OooOoO()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p1, Lcom/google/android/material/datepicker/OooO$OooO0O0;->Oooo0O0:Lcom/google/android/material/datepicker/MaterialCalendarGridView;

    sget v0, Lcom/ninja/engine/ak$OooO0oo;->o00O0o0:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/datepicker/MaterialCalendarGridView;

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->OooO0O0()Lcom/google/android/material/datepicker/OooO0oo;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->OooO0O0()Lcom/google/android/material/datepicker/OooO0oo;

    move-result-object v0

    iget-object v0, v0, Lcom/google/android/material/datepicker/OooO0oo;->OooOOoo:Lcom/ninja/engine/T6;

    invoke-virtual {p2, v0}, Lcom/ninja/engine/T6;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->OooO0O0()Lcom/google/android/material/datepicker/OooO0oo;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/google/android/material/datepicker/OooO0oo;->OooOOo0(Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/google/android/material/datepicker/OooO0oo;

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO;->OooO0o0:Lcom/ninja/engine/oO0oo0;

    iget-object v2, p0, Lcom/google/android/material/datepicker/OooO;->OooO0Oo:Lcom/google/android/material/datepicker/OooO00o;

    iget-object v3, p0, Lcom/google/android/material/datepicker/OooO;->OooO0o:Lcom/ninja/engine/oO0oo0o0;

    invoke-direct {v0, p2, v1, v2, v3}, Lcom/google/android/material/datepicker/OooO0oo;-><init>(Lcom/ninja/engine/T6;Lcom/ninja/engine/oO0oo0;Lcom/google/android/material/datepicker/OooO00o;Lcom/ninja/engine/oO0oo0o0;)V

    iget p2, p2, Lcom/ninja/engine/T6;->OooOo0O:I

    invoke-virtual {p1, p2}, Landroid/widget/GridView;->setNumColumns(I)V

    invoke-virtual {p1, v0}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->setAdapter(Landroid/widget/ListAdapter;)V

    :goto_0
    new-instance p2, Lcom/google/android/material/datepicker/OooO$OooO00o;

    invoke-direct {p2, p0, p1}, Lcom/google/android/material/datepicker/OooO$OooO00o;-><init>(Lcom/google/android/material/datepicker/OooO;Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V

    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    return-void
.end method

.method public Oooo0oo(Landroid/view/ViewGroup;I)Lcom/google/android/material/datepicker/OooO$OooO0O0;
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

    sget v0, Lcom/ninja/engine/ak$OooOO0O;->o0OO00O:I

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0oO;->o00OO(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;

    const/4 v0, -0x1

    iget v1, p0, Lcom/google/android/material/datepicker/OooO;->OooO0oo:I

    invoke-direct {p1, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$OooOOo0;-><init>(II)V

    invoke-virtual {p2, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    new-instance p1, Lcom/google/android/material/datepicker/OooO$OooO0O0;

    const/4 v0, 0x1

    invoke-direct {p1, p2, v0}, Lcom/google/android/material/datepicker/OooO$OooO0O0;-><init>(Landroid/widget/LinearLayout;Z)V

    return-object p1

    :cond_0
    new-instance p1, Lcom/google/android/material/datepicker/OooO$OooO0O0;

    invoke-direct {p1, p2, v1}, Lcom/google/android/material/datepicker/OooO$OooO0O0;-><init>(Landroid/widget/LinearLayout;Z)V

    return-object p1
.end method
