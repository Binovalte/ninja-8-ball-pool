.class public Lcom/ninja/engine/O9;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# static fields
.field public static final o00000oo:J = 0x12c0L


# instance fields
.field public o00000:Landroid/widget/LinearLayout;

.field public o000000:Landroidx/cardview/widget/CardView;

.field public o000000O:Landroidx/viewpager2/widget/ViewPager2;

.field public o000000o:Landroid/widget/LinearLayout;

.field public o00000O:Lcom/ninja/engine/E9;

.field public o00000O0:Landroid/widget/TextView;

.field public final o00000OO:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final o00000Oo:Landroid/os/Handler;

.field public o00000o0:Ljava/lang/Runnable;

.field public o00000oO:Ljava/lang/String;

.field public o0000Ooo:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/O9;->o00000OO:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Landroid/os/Handler;

    .line 12
    .line 13
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/ninja/engine/O9;->o00000Oo:Landroid/os/Handler;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p0, Lcom/ninja/engine/O9;->o0000Ooo:Z

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic o00O0(Lcom/ninja/engine/O9;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/O9;->o00O0OOo(Ljava/lang/String;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic o00O00OO(Lcom/ninja/engine/O9;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/O9;->o00O0o0O(I)V

    return-void
.end method

.method public static synthetic o00O00Oo(Lcom/ninja/engine/O9;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/O9;->o00O0o00(Landroid/content/DialogInterface;)V

    return-void
.end method

.method public static synthetic o00O00o(Lcom/ninja/engine/O9;Lcom/android/volley/VolleyError;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/O9;->oo0oOO0(Lcom/android/volley/VolleyError;)V

    return-void
.end method

.method public static synthetic o00O00o0(Landroid/app/Dialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/O9;->o00O0Ooo(Landroid/app/Dialog;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic o00O00oO(Landroid/app/Dialog;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/O9;->o00O0OoO(Landroid/app/Dialog;I)V

    return-void
.end method

.method public static bridge synthetic o00O0O0(Lcom/ninja/engine/O9;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0o()V

    return-void
.end method

.method public static synthetic o00O0O00(Lcom/ninja/engine/O9;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0Oo()V

    return-void
.end method

.method public static bridge synthetic o00O0O0O(Lcom/ninja/engine/O9;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/O9;->o00O0oo(I)V

    return-void
.end method

.method public static synthetic o00O0OoO(Landroid/app/Dialog;I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o00O0Ooo(Landroid/app/Dialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static o00O0oOO(Ljava/util/List;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    new-instance p0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const/16 v2, 0x3a

    .line 47
    .line 48
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :cond_2
    :goto_1
    const-string p0, ""

    .line 69
    .line 70
    return-object p0
.end method

.method public static synthetic o00oOOo(Landroid/app/Dialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic oOO00O(Lcom/ninja/engine/O9;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/O9;->o00O0Oo0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic oo00o(Landroid/app/Dialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/O9;->o00oOOo(Landroid/app/Dialog;Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1
    .param p1    # Landroid/view/LayoutInflater;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget p3, Lcom/ninja/engine/Yi$OooO0oO;->OooOOOo:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    sget p2, Lcom/ninja/engine/Yi$OooO0o;->o000000O:I

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Landroidx/cardview/widget/CardView;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/ninja/engine/O9;->o000000:Landroidx/cardview/widget/CardView;

    .line 17
    .line 18
    sget p2, Lcom/ninja/engine/Yi$OooO0o;->o000000:I

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Landroidx/viewpager2/widget/ViewPager2;

    .line 25
    .line 26
    iput-object p2, p0, Lcom/ninja/engine/O9;->o000000O:Landroidx/viewpager2/widget/ViewPager2;

    .line 27
    .line 28
    sget p2, Lcom/ninja/engine/Yi$OooO0o;->o00000O0:I

    .line 29
    .line 30
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Landroid/widget/LinearLayout;

    .line 35
    .line 36
    iput-object p2, p0, Lcom/ninja/engine/O9;->o000000o:Landroid/widget/LinearLayout;

    .line 37
    .line 38
    sget p2, Lcom/ninja/engine/Yi$OooO0o;->o00000Oo:I

    .line 39
    .line 40
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p2, Landroid/widget/LinearLayout;

    .line 45
    .line 46
    iput-object p2, p0, Lcom/ninja/engine/O9;->o00000:Landroid/widget/LinearLayout;

    .line 47
    .line 48
    sget p2, Lcom/ninja/engine/Yi$OooO0o;->o00000O:I

    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    check-cast p2, Landroid/widget/TextView;

    .line 55
    .line 56
    iput-object p2, p0, Lcom/ninja/engine/O9;->o00000O0:Landroid/widget/TextView;

    .line 57
    .line 58
    new-instance p2, Lcom/ninja/engine/E9;

    .line 59
    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000OoOO()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    invoke-direct {p2, p3}, Lcom/ninja/engine/E9;-><init>(Landroid/content/Context;)V

    .line 65
    .line 66
    .line 67
    iput-object p2, p0, Lcom/ninja/engine/O9;->o00000O:Lcom/ninja/engine/E9;

    .line 68
    .line 69
    new-instance p3, Lcom/ninja/engine/I9;

    .line 70
    .line 71
    invoke-direct {p3, p0}, Lcom/ninja/engine/I9;-><init>(Lcom/ninja/engine/O9;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, p3}, Lcom/ninja/engine/E9;->Oooo0oo(Lcom/ninja/engine/E9$OooO0O0;)V

    .line 75
    .line 76
    .line 77
    iget-object p2, p0, Lcom/ninja/engine/O9;->o000000O:Landroidx/viewpager2/widget/ViewPager2;

    .line 78
    .line 79
    iget-object p3, p0, Lcom/ninja/engine/O9;->o00000O:Lcom/ninja/engine/E9;

    .line 80
    .line 81
    invoke-virtual {p2, p3}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    .line 82
    .line 83
    .line 84
    iget-object p2, p0, Lcom/ninja/engine/O9;->o000000O:Landroidx/viewpager2/widget/ViewPager2;

    .line 85
    .line 86
    new-instance p3, Lcom/ninja/engine/O9$OooO00o;

    .line 87
    .line 88
    invoke-direct {p3, p0}, Lcom/ninja/engine/O9$OooO00o;-><init>(Lcom/ninja/engine/O9;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, p3}, Landroidx/viewpager2/widget/ViewPager2;->OooOOO(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V

    .line 92
    .line 93
    .line 94
    new-instance p2, Lcom/ninja/engine/J9;

    .line 95
    .line 96
    invoke-direct {p2, p0}, Lcom/ninja/engine/J9;-><init>(Lcom/ninja/engine/O9;)V

    .line 97
    .line 98
    .line 99
    iput-object p2, p0, Lcom/ninja/engine/O9;->o00000o0:Ljava/lang/Runnable;

    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0OOO()V

    .line 102
    .line 103
    .line 104
    return-object p1
.end method

.method public o00000oo()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->o00000oo()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oo0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public o0000OO0()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->o0000OO0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oo0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public o0000Oo()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->o0000Oo()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->oo000o()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oOo()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public o0000oo(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->o0000oo(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oo0()V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oOo()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0o0()V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public final o00O0O0o(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iput-boolean v1, p0, Lcom/ninja/engine/O9;->o0000Ooo:Z

    .line 16
    .line 17
    iget-object p1, p0, Lcom/ninja/engine/O9;->o000000:Landroidx/cardview/widget/CardView;

    .line 18
    .line 19
    const/16 v0, 0x8

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Lcom/ninja/engine/O9;->o0000Ooo:Z

    .line 27
    .line 28
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000OO:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000OO:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/ninja/engine/O9;->o000000:Landroidx/cardview/widget/CardView;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000O:Lcom/ninja/engine/E9;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Lcom/ninja/engine/E9;->Oooo0oO(Ljava/util/List;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-virtual {p0, p1}, Lcom/ninja/engine/O9;->oo0o0O0(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v1}, Lcom/ninja/engine/O9;->o00O0oo(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oOo()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final o00O0OO(F)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->OoooO0O()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    mul-float v0, v0, p1

    .line 12
    .line 13
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public final o00O0OO0(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000:Landroid/widget/LinearLayout;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000OoOO()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Ljava/lang/String;

    .line 36
    .line 37
    sget v3, Lcom/ninja/engine/Yi$OooO0oO;->OooOo0o:I

    .line 38
    .line 39
    iget-object v4, p0, Lcom/ninja/engine/O9;->o00000:Landroid/widget/LinearLayout;

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    invoke-virtual {v0, v3, v4, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    sget v4, Lcom/ninja/engine/Yi$OooO0o;->o00000OO:I

    .line 47
    .line 48
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Landroid/widget/TextView;

    .line 53
    .line 54
    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    new-instance v4, Lcom/ninja/engine/F9;

    .line 58
    .line 59
    invoke-direct {v4, p0, v2}, Lcom/ninja/engine/F9;-><init>(Lcom/ninja/engine/O9;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    iget-object v2, p0, Lcom/ninja/engine/O9;->o00000:Landroid/widget/LinearLayout;

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    invoke-static {p1}, Lcom/ninja/engine/O9;->o00O0oOO(Ljava/util/List;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iput-object p1, p0, Lcom/ninja/engine/O9;->o00000oO:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->oo000o()Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-nez p1, :cond_2

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0o0()V

    .line 84
    .line 85
    .line 86
    :cond_2
    return-void
.end method

.method public final o00O0OOO()V
    .locals 10

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {v1}, Lcom/ninja/engine/MainActivity;->getURL(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Lcom/ninja/engine/encryption/EncryptorInstance;->TextDecryptor(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    invoke-static {v1}, Lcom/ninja/engine/MainActivity;->getApplicationInfo(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Lcom/ninja/engine/encryption/EncryptorInstance;->TextDecryptor(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {}, Lcom/ninja/engine/MainActivity;->generateTokenKey()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Lcom/android/volley/toolbox/Volley;->newRequestQueue(Landroid/content/Context;)Lcom/android/volley/RequestQueue;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    new-instance v9, Lcom/ninja/engine/O9$OooO0O0;

    .line 47
    .line 48
    new-instance v1, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v2, "/upload/alert-feed.php"

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    new-instance v5, Lcom/ninja/engine/G9;

    .line 66
    .line 67
    invoke-direct {v5, p0, v7, v0}, Lcom/ninja/engine/G9;-><init>(Lcom/ninja/engine/O9;Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    new-instance v6, Lcom/ninja/engine/H9;

    .line 71
    .line 72
    invoke-direct {v6, p0}, Lcom/ninja/engine/H9;-><init>(Lcom/ninja/engine/O9;)V

    .line 73
    .line 74
    .line 75
    const/4 v3, 0x1

    .line 76
    move-object v1, v9

    .line 77
    move-object v2, p0

    .line 78
    invoke-direct/range {v1 .. v7}, Lcom/ninja/engine/O9$OooO0O0;-><init>(Lcom/ninja/engine/O9;ILjava/lang/String;Lcom/android/volley/Response$Listener;Lcom/android/volley/Response$ErrorListener;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v8, v9}, Lcom/android/volley/RequestQueue;->add(Lcom/android/volley/Request;)Lcom/android/volley/Request;

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final synthetic o00O0OOo(Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/O9;->o00O0o0o(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic o00O0Oo()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000O:Lcom/ninja/engine/E9;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/E9;->OooO0oO()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-le v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v2, p0, Lcom/ninja/engine/O9;->o000000O:Landroidx/viewpager2/widget/ViewPager2;

    .line 11
    .line 12
    invoke-virtual {v2}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v1

    .line 17
    rem-int/2addr v2, v0

    .line 18
    iget-object v0, p0, Lcom/ninja/engine/O9;->o000000O:Landroidx/viewpager2/widget/ViewPager2;

    .line 19
    .line 20
    invoke-virtual {v0, v2, v1}, Landroidx/viewpager2/widget/ViewPager2;->OooOOoo(IZ)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000Oo:Landroid/os/Handler;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/O9;->o00000o0:Ljava/lang/Runnable;

    .line 26
    .line 27
    const-wide/16 v2, 0x12c0

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final synthetic o00O0Oo0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    .line 2
    .line 3
    invoke-static {p3, p1}, Lcom/ninja/engine/encryption/EncryptorInstance;->decryptOpenSSL256bit(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-virtual {v0, p1}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    check-cast p3, Lorg/json/JSONObject;

    .line 16
    .line 17
    const-string v0, "result"

    .line 18
    .line 19
    invoke-virtual {p3, v0, p1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/16 v1, 0x9

    .line 24
    .line 25
    if-eq v0, v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oO()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p2, "/"

    .line 40
    .line 41
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p2, "assets_base"

    .line 45
    .line 46
    const-string v1, "upload/assets/"

    .line 47
    .line 48
    invoke-virtual {p3, p2, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    const-string v0, "media"

    .line 60
    .line 61
    invoke-virtual {p3, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    new-instance v1, Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    .line 70
    const-string v2, ""

    .line 71
    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    :goto_0
    :try_start_1
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    if-ge v3, v4, :cond_2

    .line 80
    .line 81
    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    const-string v5, "filename"

    .line 86
    .line 87
    invoke-virtual {v4, v5, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    if-nez v5, :cond_1

    .line 96
    .line 97
    new-instance v5, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_2
    invoke-virtual {p0, v1}, Lcom/ninja/engine/O9;->o00O0O0o(Ljava/util/List;)V

    .line 119
    .line 120
    .line 121
    const-string p2, "messages"

    .line 122
    .line 123
    invoke-virtual {p3, p2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    new-instance p3, Ljava/util/ArrayList;

    .line 128
    .line 129
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 130
    .line 131
    .line 132
    if-eqz p2, :cond_4

    .line 133
    .line 134
    :goto_1
    invoke-virtual {p2}, Lorg/json/JSONArray;->length()I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-ge p1, v0, :cond_4

    .line 139
    .line 140
    invoke-virtual {p2, p1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    const-string v1, "body"

    .line 145
    .line 146
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-nez v1, :cond_3

    .line 159
    .line 160
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    :cond_3
    add-int/lit8 p1, p1, 0x1

    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_4
    invoke-virtual {p0, p3}, Lcom/ninja/engine/O9;->o00O0OO0(Ljava/util/List;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oO()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 170
    .line 171
    .line 172
    goto :goto_2

    .line 173
    :catch_0
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oO()V

    .line 174
    .line 175
    .line 176
    :goto_2
    return-void
.end method

.method public final o00O0o()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/O9;->o0000Ooo:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oo0()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000Oo:Landroid/os/Handler;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/O9;->o00000o0:Ljava/lang/Runnable;

    .line 12
    .line 13
    const-wide/16 v2, 0x12c0

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final o00O0o0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000oO:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    sget-object v0, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    .line 7
    .line 8
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "news_read_signature"

    .line 13
    .line 14
    iget-object v2, p0, Lcom/ninja/engine/O9;->o00000oO:Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final synthetic o00O0o00(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->oo000o()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oOo()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final o00O0o0O(I)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000OO:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto/16 :goto_0

    .line 16
    .line 17
    :cond_0
    new-instance v0, Landroid/app/Dialog;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000OoOO()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const v2, 0x1030011

    .line 24
    .line 25
    .line 26
    invoke-direct {v0, v1, v2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000OoOO()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sget v2, Lcom/ninja/engine/Yi$OooO0oO;->OooO0Oo:I

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    sget v2, Lcom/ninja/engine/Yi$OooO0o;->o000Oo0o:I

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Landroidx/viewpager2/widget/ViewPager2;

    .line 51
    .line 52
    sget v3, Lcom/ninja/engine/Yi$OooO0o;->o000Oo0O:I

    .line 53
    .line 54
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Landroid/widget/TextView;

    .line 59
    .line 60
    new-instance v4, Lcom/ninja/engine/E9;

    .line 61
    .line 62
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000OoOO()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    const/4 v6, 0x1

    .line 67
    invoke-direct {v4, v5, v6}, Lcom/ninja/engine/E9;-><init>(Landroid/content/Context;Z)V

    .line 68
    .line 69
    .line 70
    new-instance v5, Lcom/ninja/engine/L9;

    .line 71
    .line 72
    invoke-direct {v5, v0}, Lcom/ninja/engine/L9;-><init>(Landroid/app/Dialog;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4, v5}, Lcom/ninja/engine/E9;->Oooo0oo(Lcom/ninja/engine/E9$OooO0O0;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, v4}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    .line 79
    .line 80
    .line 81
    iget-object v5, p0, Lcom/ninja/engine/O9;->o00000OO:Ljava/util/List;

    .line 82
    .line 83
    invoke-virtual {v4, v5}, Lcom/ninja/engine/E9;->Oooo0oO(Ljava/util/List;)V

    .line 84
    .line 85
    .line 86
    iget-object v4, p0, Lcom/ninja/engine/O9;->o00000OO:Ljava/util/List;

    .line 87
    .line 88
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    add-int/lit8 v5, v4, -0x1

    .line 93
    .line 94
    invoke-static {p1, v5}, Ljava/lang/Math;->min(II)I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    const/4 v5, 0x0

    .line 99
    invoke-static {v5, p1}, Ljava/lang/Math;->max(II)I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    invoke-virtual {v2, p1, v5}, Landroidx/viewpager2/widget/ViewPager2;->OooOOoo(IZ)V

    .line 104
    .line 105
    .line 106
    if-le v4, v6, :cond_1

    .line 107
    .line 108
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    new-instance v7, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    add-int/2addr p1, v6

    .line 117
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string p1, " / "

    .line 121
    .line 122
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 133
    .line 134
    .line 135
    new-instance p1, Lcom/ninja/engine/O9$OooO0OO;

    .line 136
    .line 137
    invoke-direct {p1, p0, v3, v4}, Lcom/ninja/engine/O9$OooO0OO;-><init>(Lcom/ninja/engine/O9;Landroid/widget/TextView;I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2, p1}, Landroidx/viewpager2/widget/ViewPager2;->OooOOO(Landroidx/viewpager2/widget/ViewPager2$OooOO0;)V

    .line 141
    .line 142
    .line 143
    :cond_1
    sget p1, Lcom/ninja/engine/Yi$OooO0o;->OooOooO:I

    .line 144
    .line 145
    invoke-virtual {v1, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    new-instance v2, Lcom/ninja/engine/M9;

    .line 150
    .line 151
    invoke-direct {v2, v0}, Lcom/ninja/engine/M9;-><init>(Landroid/app/Dialog;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    if-eqz p1, :cond_2

    .line 165
    .line 166
    const/4 v1, -0x1

    .line 167
    invoke-virtual {p1, v1, v1}, Landroid/view/Window;->setLayout(II)V

    .line 168
    .line 169
    .line 170
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    .line 171
    .line 172
    invoke-direct {v1, v5}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 176
    .line 177
    .line 178
    :cond_2
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oo0()V

    .line 179
    .line 180
    .line 181
    new-instance p1, Lcom/ninja/engine/N9;

    .line 182
    .line 183
    invoke-direct {p1, p0}, Lcom/ninja/engine/N9;-><init>(Lcom/ninja/engine/O9;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, p1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 190
    .line 191
    .line 192
    :cond_3
    :goto_0
    return-void
.end method

.method public final o00O0o0o(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Landroid/app/Dialog;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000OoOO()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const v2, 0x1030011

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, v1, v2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000OoOO()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    sget v2, Lcom/ninja/engine/Yi$OooO0oO;->OooO0oo:I

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    sget v2, Lcom/ninja/engine/Yi$OooO0o;->o000000o:I

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Landroid/widget/TextView;

    .line 50
    .line 51
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    sget p1, Lcom/ninja/engine/Yi$OooO0o;->o00000:I

    .line 55
    .line 56
    invoke-virtual {v1, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    new-instance v2, Lcom/ninja/engine/K9;

    .line 61
    .line 62
    invoke-direct {v2, v0}, Lcom/ninja/engine/K9;-><init>(Landroid/app/Dialog;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    const/4 v1, -0x1

    .line 78
    invoke-virtual {p1, v1, v1}, Landroid/view/Window;->setLayout(II)V

    .line 79
    .line 80
    .line 81
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    .line 82
    .line 83
    const/4 v2, 0x0

    .line 84
    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 88
    .line 89
    .line 90
    :cond_1
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 91
    .line 92
    .line 93
    :cond_2
    :goto_0
    return-void
.end method

.method public final o00O0oO()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000:Landroid/widget/LinearLayout;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/O9;->o00000O0:Landroid/widget/TextView;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/ninja/engine/O9;->o0000Ooo:Z

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    const/16 v1, 0x8

    .line 30
    .line 31
    :goto_1
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final o00O0oOo()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oo0()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/ninja/engine/O9;->o0000Ooo:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000O:Lcom/ninja/engine/E9;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/E9;->OooO0oO()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-le v0, v1, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000Oo:Landroid/os/Handler;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/O9;->o00000o0:Ljava/lang/Runnable;

    .line 20
    .line 21
    const-wide/16 v2, 0x12c0

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final o00O0oo(I)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/O9;->o000000o:Landroid/widget/LinearLayout;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/O9;->o000000o:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 21
    .line 22
    if-ne v0, p1, :cond_0

    .line 23
    .line 24
    const/high16 v3, 0x41900000    # 18.0f

    .line 25
    .line 26
    invoke-virtual {p0, v3}, Lcom/ninja/engine/O9;->o00O0OO(F)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 31
    .line 32
    sget v3, Lcom/ninja/engine/Yi$OooO0o0;->OooO0oo:I

    .line 33
    .line 34
    :goto_1
    invoke-virtual {v1, v3}, Landroid/view/View;->setBackgroundResource(I)V

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_0
    const/high16 v3, 0x40c00000    # 6.0f

    .line 39
    .line 40
    invoke-virtual {p0, v3}, Lcom/ninja/engine/O9;->o00O0OO(F)I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 45
    .line 46
    sget v3, Lcom/ninja/engine/Yi$OooO0o0;->OooO:I

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :goto_2
    invoke-virtual {v1, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    return-void
.end method

.method public final o00O0oo0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O9;->o00000Oo:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/O9;->o00000o0:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final oo0o0O0(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O9;->o000000o:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-gt p1, v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const/high16 v0, 0x40c00000    # 6.0f

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/ninja/engine/O9;->o00O0OO(F)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/high16 v1, 0x40400000    # 3.0f

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/ninja/engine/O9;->o00O0OO(F)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    :goto_0
    if-ge v3, p1, :cond_1

    .line 25
    .line 26
    new-instance v4, Landroid/view/View;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->o000OoOO()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-direct {v4, v5}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    .line 36
    .line 37
    invoke-direct {v5, v0, v0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v5, v1, v2, v1, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 44
    .line 45
    .line 46
    sget v5, Lcom/ninja/engine/Yi$OooO0o0;->OooO:I

    .line 47
    .line 48
    invoke-virtual {v4, v5}, Landroid/view/View;->setBackgroundResource(I)V

    .line 49
    .line 50
    .line 51
    iget-object v5, p0, Lcom/ninja/engine/O9;->o000000o:Landroid/widget/LinearLayout;

    .line 52
    .line 53
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v3, v3, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    return-void
.end method

.method public final synthetic oo0oOO0(Lcom/android/volley/VolleyError;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/O9;->o00O0oO()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
