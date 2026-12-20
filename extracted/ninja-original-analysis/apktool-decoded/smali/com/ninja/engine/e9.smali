.class public Lcom/ninja/engine/e9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooOO0;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/e9$OooO0oo;,
        Lcom/ninja/engine/e9$OooO0Oo;,
        Lcom/ninja/engine/e9$OooO0o;,
        Lcom/ninja/engine/e9$OooO0oO;,
        Lcom/ninja/engine/e9$OooO0o0;,
        Lcom/ninja/engine/e9$OooO0OO;,
        Lcom/ninja/engine/e9$OooO0O0;,
        Lcom/ninja/engine/e9$OooOO0;,
        Lcom/ninja/engine/e9$OooOO0O;,
        Lcom/ninja/engine/e9$OooO;,
        Lcom/ninja/engine/e9$OooOO0o;
    }
.end annotation


# static fields
.field public static final OoooOOO:I = 0x0

.field public static final OoooOOo:Ljava/lang/String; = "android:menu:list"

.field public static final OoooOo0:Ljava/lang/String; = "android:menu:adapter"

.field public static final OoooOoO:Ljava/lang/String; = "android:menu:header"


# instance fields
.field public OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

.field public OooOo:Lcom/ninja/engine/e9$OooO0OO;

.field public OooOo0:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

.field public OooOo00:Landroid/widget/LinearLayout;

.field public OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

.field public OooOo0o:I

.field public OooOoO:I

.field public OooOoO0:Landroid/view/LayoutInflater;

.field public OooOoOO:Landroid/content/res/ColorStateList;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOoo:Z

.field public OooOoo0:I

.field public OooOooO:Landroid/content/res/ColorStateList;

.field public OooOooo:Landroid/content/res/ColorStateList;

.field public Oooo:Z

.field public Oooo0:I
    .annotation build Lcom/ninja/engine/yi;
    .end annotation
.end field

.field public Oooo000:Landroid/graphics/drawable/Drawable;

.field public Oooo00O:Landroid/graphics/drawable/RippleDrawable;

.field public Oooo00o:I

.field public Oooo0O0:I

.field public Oooo0OO:I

.field public Oooo0o:I
    .annotation build Lcom/ninja/engine/yi;
    .end annotation
.end field

.field public Oooo0o0:I
    .annotation build Lcom/ninja/engine/yi;
    .end annotation
.end field

.field public Oooo0oO:I
    .annotation build Lcom/ninja/engine/yi;
    .end annotation
.end field

.field public Oooo0oo:I
    .annotation build Lcom/ninja/engine/yi;
    .end annotation
.end field

.field public OoooO:I

.field public OoooO0:I

.field public OoooO00:Z

.field public OoooO0O:I

.field public OoooOO0:I

.field public final o000oOoO:Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/ninja/engine/e9;->OooOoO:I

    .line 6
    .line 7
    iput v0, p0, Lcom/ninja/engine/e9;->OooOoo0:I

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/ninja/engine/e9;->OooOoo:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lcom/ninja/engine/e9;->OoooO00:Z

    .line 13
    .line 14
    const/4 v0, -0x1

    .line 15
    iput v0, p0, Lcom/ninja/engine/e9;->OoooOO0:I

    .line 16
    .line 17
    new-instance v0, Lcom/ninja/engine/e9$OooO00o;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lcom/ninja/engine/e9$OooO00o;-><init>(Lcom/ninja/engine/e9;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/ninja/engine/e9;->o000oOoO:Landroid/view/View$OnClickListener;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/e9;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/e9;->OoooO0:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public OooO(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/ninja/engine/e9;->OooOoO0:Landroid/view/LayoutInflater;

    .line 6
    .line 7
    iput-object p2, p0, Lcom/ninja/engine/e9;->OooOo0O:Landroidx/appcompat/view/menu/OooO0o0;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget p2, Lcom/ninja/engine/ak$OooO0o;->o000O00O:I

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iput p1, p0, Lcom/ninja/engine/e9;->OoooO:I

    .line 20
    .line 21
    return-void
.end method

.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOo0:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OooO0OO(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOo00:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p1, v0, v0, v0, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public OooO0Oo(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/e9;->OooOo:Lcom/ninja/engine/e9$OooO0OO;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/e9$OooO0OO;->OoooOOo()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OooO0o(Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/view/menu/OooO0oo;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OooO0oO(Landroidx/appcompat/view/menu/OooO0o0;Landroidx/appcompat/view/menu/OooO0oo;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooO0oo(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/e9;->OooOo0:Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    .line 2
    .line 3
    return-void
.end method

.method public OooOO0(Landroid/os/Parcelable;)V
    .locals 2

    .line 1
    instance-of v0, p1, Landroid/os/Bundle;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    check-cast p1, Landroid/os/Bundle;

    .line 6
    .line 7
    const-string v0, "android:menu:list"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    const-string v0, "android:menu:adapter"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v1, p0, Lcom/ninja/engine/e9;->OooOo:Lcom/ninja/engine/e9$OooO0OO;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Lcom/ninja/engine/e9$OooO0OO;->OoooO(Landroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    const-string v0, "android:menu:header"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOo00:Landroid/widget/LinearLayout;

    .line 42
    .line 43
    invoke-virtual {v0, p1}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    return-void
.end method

.method public OooOO0O(Lcom/ninja/engine/mJ;)V
    .locals 4
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/mJ;->OooOOo()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/ninja/engine/e9;->OoooO0O:I

    .line 6
    .line 7
    if-eq v1, v0, :cond_0

    .line 8
    .line 9
    iput v0, p0, Lcom/ninja/engine/e9;->OoooO0O:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/e9;->Ooooo0o()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/ninja/engine/mJ;->OooOOOO()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-virtual {v0, v3, v1, v3, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOo00:Landroid/widget/LinearLayout;

    .line 29
    .line 30
    invoke-static {v0, p1}, Lcom/ninja/engine/jG;->OooOOOo(Landroid/view/View;Lcom/ninja/engine/mJ;)Lcom/ninja/engine/mJ;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public OooOO0o(Landroidx/appcompat/view/menu/OooOOO0;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooOOO()Landroid/os/Parcelable;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    new-instance v1, Landroid/util/SparseArray;

    .line 11
    .line 12
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Landroid/view/View;->saveHierarchyState(Landroid/util/SparseArray;)V

    .line 18
    .line 19
    .line 20
    const-string v2, "android:menu:list"

    .line 21
    .line 22
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/e9;->OooOo:Lcom/ninja/engine/e9$OooO0OO;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    const-string v2, "android:menu:adapter"

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/ninja/engine/e9$OooO0OO;->Oooo0o()Landroid/os/Bundle;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/e9;->OooOo00:Landroid/widget/LinearLayout;

    .line 39
    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    new-instance v1, Landroid/util/SparseArray;

    .line 43
    .line 44
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Lcom/ninja/engine/e9;->OooOo00:Landroid/widget/LinearLayout;

    .line 48
    .line 49
    invoke-virtual {v2, v1}, Landroid/view/View;->saveHierarchyState(Landroid/util/SparseArray;)V

    .line 50
    .line 51
    .line 52
    const-string v2, "android:menu:header"

    .line 53
    .line 54
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-object v0
.end method

.method public OooOOO0(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/OooOO0O;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOoO0:Landroid/view/LayoutInflater;

    .line 6
    .line 7
    sget v1, Lcom/ninja/engine/ak$OooOO0O;->Oooo0oo:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/google/android/material/internal/NavigationMenuView;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 17
    .line 18
    new-instance v0, Lcom/ninja/engine/e9$OooO0oo;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 21
    .line 22
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/e9$OooO0oo;-><init>(Lcom/ninja/engine/e9;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAccessibilityDelegateCompat(Landroidx/recyclerview/widget/OooOo0O;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/ninja/engine/e9;->OooOo:Lcom/ninja/engine/e9$OooO0OO;

    .line 29
    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    new-instance p1, Lcom/ninja/engine/e9$OooO0OO;

    .line 33
    .line 34
    invoke-direct {p1, p0}, Lcom/ninja/engine/e9$OooO0OO;-><init>(Lcom/ninja/engine/e9;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/ninja/engine/e9;->OooOo:Lcom/ninja/engine/e9$OooO0OO;

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->Oooo00O(Z)V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget p1, p0, Lcom/ninja/engine/e9;->OoooOO0:I

    .line 44
    .line 45
    const/4 v0, -0x1

    .line 46
    if-eq p1, v0, :cond_1

    .line 47
    .line 48
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Landroid/view/View;->setOverScrollMode(I)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/e9;->OooOoO0:Landroid/view/LayoutInflater;

    .line 54
    .line 55
    sget v0, Lcom/ninja/engine/ak$OooOO0O;->Oooo0o0:I

    .line 56
    .line 57
    iget-object v1, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 58
    .line 59
    invoke-virtual {p1, v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Landroid/widget/LinearLayout;

    .line 64
    .line 65
    iput-object p1, p0, Lcom/ninja/engine/e9;->OooOo00:Landroid/widget/LinearLayout;

    .line 66
    .line 67
    const/4 v0, 0x2

    .line 68
    invoke-static {p1, v0}, Lcom/ninja/engine/jG;->o000o0O(Landroid/view/View;I)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 72
    .line 73
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOo:Lcom/ninja/engine/e9$OooO0OO;

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$OooO0oo;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 79
    .line 80
    return-object p1
.end method

.method public OooOOOO()Landroidx/appcompat/view/menu/OooO0oo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOo:Lcom/ninja/engine/e9$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/e9$OooO0OO;->Oooo0oO()Landroidx/appcompat/view/menu/OooO0oo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOOo()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/e9;->Oooo0o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOo00:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOOo0()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/e9;->Oooo0o0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOoo(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOo00:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooOo()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOooO:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/e9;->Oooo00o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOo00()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->Oooo000:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo0O()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/e9;->Oooo0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOo0o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/e9;->OoooO0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOoO()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/e9;->Oooo0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOoO0()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOooo:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoOO()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/e9;->Oooo0oo:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooOoo()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/e9;->OooOOo()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooOoo0()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/e9;->Oooo0oO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOooO(I)Landroid/view/View;
    .locals 3
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOoO0:Landroid/view/LayoutInflater;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/e9;->OooOo00:Landroid/widget/LinearLayout;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, p1, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0OO(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-object p1
.end method

.method public OooOooo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/e9;->OoooO00:Z

    .line 2
    .line 3
    return v0
.end method

.method public Oooo(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iget v0, p0, Lcom/ninja/engine/e9;->Oooo0OO:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/ninja/engine/e9;->Oooo0OO:I

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lcom/ninja/engine/e9;->Oooo:Z

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public Oooo0(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/e9;->Oooo0o:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Oooo000(Landroid/view/View;)V
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOo00:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/e9;->OooOoo()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 13
    .line 14
    iget v0, p0, Lcom/ninja/engine/e9;->OoooO0O:I

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-virtual {p1, v2, v0, v2, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public Oooo00O(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/e9;->OoooO00:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/ninja/engine/e9;->OoooO00:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/e9;->Ooooo0o()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public Oooo00o(Landroidx/appcompat/view/menu/OooO0oo;)V
    .locals 1
    .param p1    # Landroidx/appcompat/view/menu/OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOo:Lcom/ninja/engine/e9$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9$OooO0OO;->o000oOoO(Landroidx/appcompat/view/menu/OooO0oo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo0O0(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/e9;->Oooo0o0:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Oooo0OO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/e9;->OooOo0o:I

    .line 2
    .line 3
    return-void
.end method

.method public Oooo0o(Landroid/graphics/drawable/RippleDrawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/RippleDrawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/e9;->Oooo00O:Landroid/graphics/drawable/RippleDrawable;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Oooo0o0(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/e9;->Oooo000:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Oooo0oO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/e9;->Oooo00o:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Oooo0oo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/e9;->Oooo0O0:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OoooO(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/e9;->OooOoo:Z

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OoooO0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/e9;->OoooO0:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OoooO00(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/e9;->OooOooo:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OoooO0O(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/e9;->OooOoo0:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OoooOO0(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/e9;->OooOooO:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OoooOOO(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/ninja/engine/e9;->OoooOO0:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/view/View;->setOverScrollMode(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public OoooOOo(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/e9;->OooOoOO:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OoooOo0(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/e9;->Oooo0oo:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OoooOoO(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/e9;->Oooo0oO:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OoooOoo(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/e9;->OooOoO:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Ooooo00(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/e9;->OooOo:Lcom/ninja/engine/e9$OooO0OO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/e9$OooO0OO;->OoooOOO(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final Ooooo0o()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/e9;->OooOoo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/ninja/engine/e9;->OoooO00:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget v0, p0, Lcom/ninja/engine/e9;->OoooO0O:I

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/e9;->OooOOoo:Lcom/google/android/material/internal/NavigationMenuView;

    .line 17
    .line 18
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    invoke-virtual {v2, v1, v0, v1, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/e9;->OooOo0o:I

    .line 2
    .line 3
    return v0
.end method

.method public o000oOoO(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/e9;->Oooo0:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e9;->OooO0Oo(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
