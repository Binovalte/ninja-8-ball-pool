.class public Lcom/google/android/material/sidesheet/SideSheetBehavior;
.super Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ur;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0OO;,
        Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Landroid/view/View;",
        ">",
        "Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO<",
        "TV;>;",
        "Lcom/ninja/engine/ur<",
        "Lcom/ninja/engine/at;",
        ">;"
    }
.end annotation


# static fields
.field public static final OoooO:F = 0.5f

.field public static final OoooO0:I

.field public static final OoooO0O:I = 0x1f4

.field public static final OoooOO0:F = 0.1f

.field public static final OoooOOO:I

.field public static final o000oOoO:I = -0x1


# instance fields
.field public OooOOoo:Lcom/ninja/engine/wr;

.field public final OooOo:Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/sidesheet/SideSheetBehavior<",
            "TV;>.OooO0Oo;"
        }
    .end annotation
.end field

.field public OooOo0:Lcom/ninja/engine/j5;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOo00:F

.field public OooOo0O:Landroid/content/res/ColorStateList;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOo0o:Lcom/ninja/engine/Iq;

.field public OooOoO:Z

.field public OooOoO0:F

.field public OooOoOO:I

.field public OooOoo:Lcom/ninja/engine/oG;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOoo0:I

.field public OooOooO:Z

.field public OooOooo:F

.field public final Oooo:Ljava/util/Set;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/ninja/engine/at;",
            ">;"
        }
    .end annotation
.end field

.field public Oooo0:I

.field public Oooo000:I

.field public Oooo00O:I

.field public Oooo00o:I

.field public Oooo0O0:Ljava/lang/ref/WeakReference;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "TV;>;"
        }
    .end annotation
.end field

.field public Oooo0OO:Ljava/lang/ref/WeakReference;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public Oooo0o:Landroid/view/VelocityTracker;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo0o0:I
    .annotation build Lcom/ninja/engine/ooOOOoO;
    .end annotation
.end field

.field public Oooo0oO:Lcom/ninja/engine/n5;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo0oo:I

.field public final OoooO00:Lcom/ninja/engine/oG$OooO0OO;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget v0, Lcom/ninja/engine/ak$OooOOO0;->o000oOoo:I

    sput v0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooO0:I

    sget v0, Lcom/ninja/engine/ak$OooOOO;->oO00oOo:I

    sput v0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooOOO:I

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;-><init>()V

    new-instance v0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;

    invoke-direct {v0, p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;-><init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;)V

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo:Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoO:Z

    const/4 v0, 0x5

    iput v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    iput v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo0:I

    const v0, 0x3dcccccd    # 0.1f

    iput v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOooo:F

    const/4 v0, -0x1

    iput v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o0:I

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo:Ljava/util/Set;

    new-instance v0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO00o;

    invoke-direct {v0, p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO00o;-><init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;)V

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooO00:Lcom/ninja/engine/oG$OooO0OO;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1, p2}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance v0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;

    invoke-direct {v0, p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;-><init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;)V

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo:Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoO:Z

    const/4 v1, 0x5

    iput v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    iput v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo0:I

    const v1, 0x3dcccccd    # 0.1f

    iput v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOooo:F

    const/4 v1, -0x1

    iput v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o0:I

    new-instance v2, Ljava/util/LinkedHashSet;

    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v2, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo:Ljava/util/Set;

    new-instance v2, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO00o;

    invoke-direct {v2, p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO00o;-><init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;)V

    iput-object v2, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooO00:Lcom/ninja/engine/oG$OooO0OO;

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->oOooOO00:[I

    invoke-virtual {p1, p2, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v2

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOooOO:I

    invoke-virtual {v2, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_0

    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOooOO:I

    invoke-static {p1, v2, v3}, Lcom/ninja/engine/i5;->OooO00o(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object v3

    iput-object v3, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0O:Landroid/content/res/ColorStateList;

    :cond_0
    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oOooOOOo:I

    invoke-virtual {v2, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v3, 0x0

    sget v4, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooOOO:I

    invoke-static {p1, p2, v3, v4}, Lcom/ninja/engine/Iq;->OooO0o0(Landroid/content/Context;Landroid/util/AttributeSet;II)Lcom/ninja/engine/Iq$OooO0O0;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    move-result-object p2

    iput-object p2, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0o:Lcom/ninja/engine/Iq;

    :cond_1
    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOooOOO:I

    invoke-virtual {v2, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_2

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOooOOO:I

    invoke-virtual {v2, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000O0(I)V

    :cond_2
    invoke-direct {p0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooooOo(Landroid/content/Context;)V

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOooOO0o:I

    const/high16 v1, -0x40800000    # -1.0f

    invoke-virtual {v2, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoO0:F

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->oOooOOO0:I

    invoke-virtual {v2, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    invoke-virtual {p0, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000O0O(Z)V

    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo00:F

    return-void
.end method

.method public static synthetic Oooo(Lcom/google/android/material/sidesheet/SideSheetBehavior;Landroid/view/ViewGroup$MarginLayoutParams;ILandroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00000o0(Landroid/view/ViewGroup$MarginLayoutParams;ILandroid/view/View;Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method public static synthetic Oooo0oO(Lcom/google/android/material/sidesheet/SideSheetBehavior;ILandroid/view/View;Lcom/ninja/engine/o0000o$OooO00o;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00000Oo(ILandroid/view/View;Lcom/ninja/engine/o0000o$OooO00o;)Z

    move-result p0

    return p0
.end method

.method public static synthetic Oooo0oo(Lcom/google/android/material/sidesheet/SideSheetBehavior;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000Ooo(I)V

    return-void
.end method

.method public static synthetic OoooO(Lcom/google/android/material/sidesheet/SideSheetBehavior;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooooo0(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic OoooO0(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    return-object p0
.end method

.method public static synthetic OoooO00(Lcom/google/android/material/sidesheet/SideSheetBehavior;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    return p0
.end method

.method public static synthetic OoooO0O(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Lcom/ninja/engine/wr;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OoooOO0(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoO:Z

    return p0
.end method

.method public static synthetic OoooOOO(Lcom/google/android/material/sidesheet/SideSheetBehavior;Landroid/view/View;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000OoO(Landroid/view/View;IZ)V

    return-void
.end method

.method public static synthetic OoooOOo(Lcom/google/android/material/sidesheet/SideSheetBehavior;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo000:I

    return p0
.end method

.method public static synthetic OoooOo0(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Lcom/ninja/engine/oG;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo:Lcom/ninja/engine/oG;

    .line 2
    .line 3
    return-object p0
.end method

.method private OooooOO(I)Lcom/ninja/engine/o0000o;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/Xs;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/Xs;-><init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private OooooOo(Landroid/content/Context;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0o:Lcom/ninja/engine/Iq;

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Lcom/ninja/engine/j5;

    iget-object v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0o:Lcom/ninja/engine/Iq;

    invoke-direct {v0, v1}, Lcom/ninja/engine/j5;-><init>(Lcom/ninja/engine/Iq;)V

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0:Lcom/ninja/engine/j5;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->OoooOoo(Landroid/content/Context;)V

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0O:Landroid/content/res/ColorStateList;

    if-eqz v0, :cond_1

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0:Lcom/ninja/engine/j5;

    invoke-virtual {p1, v0}, Lcom/ninja/engine/j5;->o00o0O(Landroid/content/res/ColorStateList;)V

    goto :goto_0

    :cond_1
    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    const v1, 0x1010031

    const/4 v2, 0x1

    invoke-virtual {p1, v1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0:Lcom/ninja/engine/j5;

    iget v0, v0, Landroid/util/TypedValue;->data:I

    invoke-virtual {p1, v0}, Lcom/ninja/engine/j5;->setTint(I)V

    :goto_0
    return-void
.end method

.method public static Ooooooo(Landroid/view/View;)Lcom/google/android/material/sidesheet/SideSheetBehavior;
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Landroid/view/View;",
            ">(TV;)",
            "Lcom/google/android/material/sidesheet/SideSheetBehavior<",
            "TV;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p0

    instance-of v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;

    if-eqz v0, :cond_1

    check-cast p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;

    invoke-virtual {p0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o()Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    move-result-object p0

    instance-of v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;

    if-eqz v0, :cond_0

    check-cast p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "The view is not associated with SideSheetBehavior"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "The view is not a child of CoordinatorLayout"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private o0000(Landroid/view/View;Lcom/ninja/engine/o0000OOO$OooO00o;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;",
            "Lcom/ninja/engine/o0000OOO$OooO00o;",
            "I)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p3}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooooOO(I)Lcom/ninja/engine/o0000o;

    .line 3
    .line 4
    .line 5
    move-result-object p3

    .line 6
    invoke-static {p1, p2, v0, p3}, Lcom/ninja/engine/jG;->o000O0o0(Landroid/view/View;Lcom/ninja/engine/o0000OOO$OooO00o;Ljava/lang/CharSequence;Lcom/ninja/engine/o0000o;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private o0000O(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/ninja/engine/wr;->OooOO0()I

    move-result v0

    if-eq v0, p1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    const/4 v0, 0x0

    if-nez p1, :cond_3

    new-instance p1, Lcom/ninja/engine/pn;

    invoke-direct {p1, p0}, Lcom/ninja/engine/pn;-><init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;)V

    iput-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0o:Lcom/ninja/engine/Iq;

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o000000()Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0o:Lcom/ninja/engine/Iq;

    invoke-virtual {p1}, Lcom/ninja/engine/Iq;->OooOo0O()Lcom/ninja/engine/Iq$OooO0O0;

    move-result-object p1

    invoke-virtual {p1, v0}, Lcom/ninja/engine/Iq$OooO0O0;->Oooo(F)Lcom/ninja/engine/Iq$OooO0O0;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/ninja/engine/Iq$OooO0O0;->OooOoo(F)Lcom/ninja/engine/Iq$OooO0O0;

    invoke-virtual {p1}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000o0o(Lcom/ninja/engine/Iq;)V

    :cond_2
    return-void

    :cond_3
    const/4 v1, 0x1

    if-ne p1, v1, :cond_5

    new-instance p1, Lcom/ninja/engine/O00ooo0O;

    invoke-direct {p1, p0}, Lcom/ninja/engine/O00ooo0O;-><init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;)V

    iput-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0o:Lcom/ninja/engine/Iq;

    if-eqz p1, :cond_4

    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o000OOo()Z

    move-result p1

    if-nez p1, :cond_4

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0o:Lcom/ninja/engine/Iq;

    invoke-virtual {p1}, Lcom/ninja/engine/Iq;->OooOo0O()Lcom/ninja/engine/Iq$OooO0O0;

    move-result-object p1

    invoke-virtual {p1, v0}, Lcom/ninja/engine/Iq$OooO0O0;->Oooo0OO(F)Lcom/ninja/engine/Iq$OooO0O0;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/ninja/engine/Iq$OooO0O0;->OooOo(F)Lcom/ninja/engine/Iq$OooO0O0;

    invoke-virtual {p1}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000o0o(Lcom/ninja/engine/Iq;)V

    :cond_4
    return-void

    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Invalid sheet edge position value: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ". Must be "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 p1, 0x0

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " or "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "."

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private o0000OOO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo:Lcom/ninja/engine/oG;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoO:Z

    const/4 v1, 0x1

    if-nez v0, :cond_1

    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :cond_1
    :goto_0
    return v1
.end method

.method private o0000OoO(Landroid/view/View;IZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00000OO(Landroid/view/View;IZ)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x2

    invoke-virtual {p0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000OO(I)V

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo:Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;

    invoke-virtual {p1, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0O0(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000OO(I)V

    :goto_0
    return-void
.end method

.method private o0000o0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-nez v0, :cond_1

    return-void

    :cond_1
    const/high16 v1, 0x40000

    invoke-static {v0, v1}, Lcom/ninja/engine/jG;->o000O0Oo(Landroid/view/View;I)V

    const/high16 v1, 0x100000

    invoke-static {v0, v1}, Lcom/ninja/engine/jG;->o000O0Oo(Landroid/view/View;I)V

    iget v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    const/4 v2, 0x5

    if-eq v1, v2, :cond_2

    sget-object v1, Lcom/ninja/engine/o0000OOO$OooO00o;->OooOoO:Lcom/ninja/engine/o0000OOO$OooO00o;

    invoke-direct {p0, v0, v1, v2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000(Landroid/view/View;Lcom/ninja/engine/o0000OOO$OooO00o;I)V

    :cond_2
    iget v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    const/4 v2, 0x3

    if-eq v1, v2, :cond_3

    sget-object v1, Lcom/ninja/engine/o0000OOO$OooO00o;->OooOo:Lcom/ninja/engine/o0000OOO$OooO00o;

    invoke-direct {p0, v0, v1, v2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000(Landroid/view/View;Lcom/ninja/engine/o0000OOO$OooO00o;I)V

    :cond_3
    return-void
.end method

.method private o0000oo(Landroid/view/View;Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;",
            "Ljava/lang/Runnable;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00000O(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    :goto_0
    return-void
.end method

.method public static synthetic o000oOoO(Lcom/google/android/material/sidesheet/SideSheetBehavior;Landroid/view/View;FF)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Ooooo0o(Landroid/view/View;FF)I

    move-result p0

    return p0
.end method

.method private ooOO(IIII)I
    .locals 0

    .line 1
    invoke-static {p1, p2, p4}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result p1

    const/4 p2, -0x1

    if-ne p3, p2, :cond_0

    return p1

    :cond_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result p2

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p1

    const/high16 p4, 0x40000000    # 2.0f

    if-eq p2, p4, :cond_2

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p1, p3}, Ljava/lang/Math;->min(II)I

    move-result p3

    :goto_0
    const/high16 p1, -0x80000000

    invoke-static {p3, p1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    return p1

    :cond_2
    invoke-static {p1, p3}, Ljava/lang/Math;->min(II)I

    move-result p1

    invoke-static {p1, p4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    return p1
.end method


# virtual methods
.method public OooO00o(I)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    if-eq p1, v0, :cond_3

    const/4 v1, 0x2

    if-ne p1, v1, :cond_0

    goto :goto_2

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    new-instance v1, Lcom/ninja/engine/Ws;

    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/Ws;-><init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;I)V

    invoke-direct {p0, v0, v1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000oo(Landroid/view/View;Ljava/lang/Runnable;)V

    goto :goto_1

    :cond_2
    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000OO(I)V

    :goto_1
    return-void

    :cond_3
    :goto_2
    new-instance v1, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "STATE_"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-ne p1, v0, :cond_4

    const-string p1, "DRAGGING"

    goto :goto_3

    :cond_4
    const-string p1, "SETTLING"

    :goto_3
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " should not be set externally."

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public bridge synthetic OooO0O0(Lcom/ninja/engine/vr;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/vr;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/at;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooOoO(Lcom/ninja/engine/at;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0OO()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0oO:Lcom/ninja/engine/n5;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/o1;->OooO0OO()Lcom/ninja/engine/o0O0oOO0;

    move-result-object v0

    if-eqz v0, :cond_2

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x22

    if-ge v1, v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0oO:Lcom/ninja/engine/n5;

    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00ooo()I

    move-result v2

    new-instance v3, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0O0;

    invoke-direct {v3, p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0O0;-><init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;)V

    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00Oo0()Landroid/animation/ValueAnimator$AnimatorUpdateListener;

    move-result-object v4

    invoke-virtual {v1, v0, v2, v3, v4}, Lcom/ninja/engine/n5;->OooO0oo(Lcom/ninja/engine/o0O0oOO0;ILandroid/animation/Animator$AnimatorListener;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    return-void

    :cond_2
    :goto_0
    const/4 v0, 0x5

    invoke-virtual {p0, v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooO00o(I)V

    return-void
.end method

.method public bridge synthetic OooO0Oo(Lcom/ninja/engine/vr;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/vr;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/at;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00000oo(Lcom/ninja/engine/at;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0oO:Lcom/ninja/engine/n5;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/n5;->OooO0o()V

    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/o0O0oOO0;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/o0O0oOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0oO:Lcom/ninja/engine/n5;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00ooo()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/ninja/engine/n5;->OooOO0o(Lcom/ninja/engine/o0O0oOO0;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000o0O()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public OooO0oO(Lcom/ninja/engine/o0O0oOO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0O0oOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0oO:Lcom/ninja/engine/n5;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/ninja/engine/n5;->OooOO0(Lcom/ninja/engine/o0O0oOO0;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooOOOO(Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;)V
    .locals 0
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOOOO(Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    iput-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo:Lcom/ninja/engine/oG;

    iput-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0oO:Lcom/ninja/engine/n5;

    return-void
.end method

.method public OooOOo()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->OooOOo()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo:Lcom/ninja/engine/oG;

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0oO:Lcom/ninja/engine/n5;

    return-void
.end method

.method public OooOOoo(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/MotionEvent;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000Oo0(Landroid/view/View;)Z

    move-result p1

    const/4 p2, 0x1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    iput-boolean p2, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOooO:Z

    return v0

    :cond_0
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    if-nez p1, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000O00()V

    :cond_1
    iget-object v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o:Landroid/view/VelocityTracker;

    if-nez v1, :cond_2

    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    move-result-object v1

    iput-object v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o:Landroid/view/VelocityTracker;

    :cond_2
    iget-object v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o:Landroid/view/VelocityTracker;

    invoke-virtual {v1, p3}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    if-eqz p1, :cond_4

    if-eq p1, p2, :cond_3

    const/4 v1, 0x3

    if-eq p1, v1, :cond_3

    goto :goto_0

    :cond_3
    iget-boolean p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOooO:Z

    if-eqz p1, :cond_5

    iput-boolean v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOooO:Z

    return v0

    :cond_4
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    float-to-int p1, p1

    iput p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0oo:I

    :cond_5
    :goto_0
    iget-boolean p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOooO:Z

    if-nez p1, :cond_6

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo:Lcom/ninja/engine/oG;

    if-eqz p1, :cond_6

    invoke-virtual {p1, p3}, Lcom/ninja/engine/oG;->OoooOOO(Landroid/view/MotionEvent;)Z

    move-result p1

    if-eqz p1, :cond_6

    goto :goto_1

    :cond_6
    const/4 p2, 0x0

    :goto_1
    return p2
.end method

.method public OooOo0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;IIII)Z
    .locals 3
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;IIII)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    move-result v1

    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    move-result v2

    add-int/2addr v1, v2

    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    add-int/2addr v1, v2

    iget v2, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    add-int/2addr v1, v2

    add-int/2addr v1, p4

    iget p4, v0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    const/4 v2, -0x1

    invoke-direct {p0, p3, v1, v2, p4}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->ooOO(IIII)I

    move-result p3

    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    move-result p4

    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    move-result p1

    add-int/2addr p4, p1

    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    add-int/2addr p4, p1

    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    add-int/2addr p4, p1

    add-int/2addr p4, p6

    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    invoke-direct {p0, p5, p4, v2, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->ooOO(IIII)I

    move-result p1

    invoke-virtual {p2, p3, p1}, Landroid/view/View;->measure(II)V

    const/4 p1, 0x1

    return p1
.end method

.method public OooOo00(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z
    .locals 4
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;I)Z"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/jG;->OoooOOO(Landroid/view/View;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-static {p2}, Lcom/ninja/engine/jG;->OoooOOO(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p2, v1}, Landroid/view/View;->setFitsSystemWindows(Z)V

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    if-nez v0, :cond_5

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    new-instance v0, Lcom/ninja/engine/n5;

    invoke-direct {v0, p2}, Lcom/ninja/engine/n5;-><init>(Landroid/view/View;)V

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0oO:Lcom/ninja/engine/n5;

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0:Lcom/ninja/engine/j5;

    if-eqz v0, :cond_2

    invoke-static {p2, v0}, Lcom/ninja/engine/jG;->o000OoOo(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0:Lcom/ninja/engine/j5;

    iget v2, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoO0:F

    const/high16 v3, -0x40800000    # -1.0f

    cmpl-float v3, v2, v3

    if-nez v3, :cond_1

    invoke-static {p2}, Lcom/ninja/engine/jG;->OoooO(Landroid/view/View;)F

    move-result v2

    :cond_1
    invoke-virtual {v0, v2}, Lcom/ninja/engine/j5;->o00Ooo(F)V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0O:Landroid/content/res/ColorStateList;

    if-eqz v0, :cond_3

    invoke-static {p2, v0}, Lcom/ninja/engine/jG;->o000Ooo0(Landroid/view/View;Landroid/content/res/ColorStateList;)V

    :cond_3
    :goto_0
    invoke-virtual {p0, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000o(Landroid/view/View;)V

    invoke-direct {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000o0()V

    invoke-static {p2}, Lcom/ninja/engine/jG;->OoooOOo(Landroid/view/View;)I

    move-result v0

    if-nez v0, :cond_4

    invoke-static {p2, v1}, Lcom/ninja/engine/jG;->o000o0O(Landroid/view/View;I)V

    :cond_4
    invoke-virtual {p0, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooooo(Landroid/view/View;)V

    :cond_5
    invoke-virtual {p0, p2, p3}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000OO0(Landroid/view/View;I)V

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo:Lcom/ninja/engine/oG;

    if-nez v0, :cond_6

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooO00:Lcom/ninja/engine/oG$OooO0OO;

    invoke-static {p1, v0}, Lcom/ninja/engine/oG;->OooOOo0(Landroid/view/ViewGroup;Lcom/ninja/engine/oG$OooO0OO;)Lcom/ninja/engine/oG;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo:Lcom/ninja/engine/oG;

    :cond_6
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {v0, p2}, Lcom/ninja/engine/wr;->OooO0oo(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p1, p2, p3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->Oooo0oO(Landroid/view/View;I)V

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p3

    iput p3, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo00O:I

    iget-object p3, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {p3, p1}, Lcom/ninja/engine/wr;->OooO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)I

    move-result p3

    iput p3, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo00o:I

    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    move-result p3

    iput p3, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo000:I

    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p3

    check-cast p3, Landroid/view/ViewGroup$MarginLayoutParams;

    if-eqz p3, :cond_7

    iget-object v2, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {v2, p3}, Lcom/ninja/engine/wr;->OooO00o(Landroid/view/ViewGroup$MarginLayoutParams;)I

    move-result p3

    goto :goto_1

    :cond_7
    const/4 p3, 0x0

    :goto_1
    iput p3, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0:I

    invoke-virtual {p0, v0, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooOoo(ILandroid/view/View;)I

    move-result p3

    invoke-static {p2, p3}, Lcom/ninja/engine/jG;->o0000oO0(Landroid/view/View;I)V

    invoke-virtual {p0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00000oO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo:Ljava/util/Set;

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_8
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_9

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/ninja/engine/vr;

    instance-of v0, p3, Lcom/ninja/engine/at;

    if-eqz v0, :cond_8

    check-cast p3, Lcom/ninja/engine/at;

    invoke-virtual {p3, p2}, Lcom/ninja/engine/at;->OooO0OO(Landroid/view/View;)V

    goto :goto_2

    :cond_9
    return v1
.end method

.method public Oooo000(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V
    .locals 1
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/os/Parcelable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/os/Parcelable;",
            ")V"
        }
    .end annotation

    .line 1
    check-cast p3, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0OO;

    invoke-virtual {p3}, Lcom/ninja/engine/OooOOo;->OooO00o()Landroid/os/Parcelable;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p3}, Lcom/ninja/engine/OooOOo;->OooO00o()Landroid/os/Parcelable;

    move-result-object v0

    invoke-super {p0, p1, p2, v0}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->Oooo000(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V

    :cond_0
    iget p1, p3, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0OO;->OooOo0:I

    const/4 p2, 0x1

    if-eq p1, p2, :cond_1

    const/4 p2, 0x2

    if-ne p1, p2, :cond_2

    :cond_1
    const/4 p1, 0x5

    :cond_2
    iput p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    iput p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo0:I

    return-void
.end method

.method public Oooo00O(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable;
    .locals 1
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;)",
            "Landroid/os/Parcelable;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0OO;

    invoke-super {p0, p1, p2}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;->Oooo00O(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable;

    move-result-object p1

    invoke-direct {v0, p1, p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0OO;-><init>(Landroid/os/Parcelable;Lcom/google/android/material/sidesheet/SideSheetBehavior;)V

    return-object v0
.end method

.method public Oooo0o0(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/coordinatorlayout/widget/CoordinatorLayout;",
            "TV;",
            "Landroid/view/MotionEvent;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->isShown()Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    if-nez p1, :cond_1

    return v1

    :cond_1
    invoke-direct {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000OOO()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo:Lcom/ninja/engine/oG;

    invoke-virtual {v0, p3}, Lcom/ninja/engine/oG;->Oooo0o(Landroid/view/MotionEvent;)V

    :cond_2
    if-nez p1, :cond_3

    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000O00()V

    :cond_3
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o:Landroid/view/VelocityTracker;

    if-nez v0, :cond_4

    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o:Landroid/view/VelocityTracker;

    :cond_4
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o:Landroid/view/VelocityTracker;

    invoke-virtual {v0, p3}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    invoke-direct {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000OOO()Z

    move-result v0

    if-eqz v0, :cond_5

    const/4 v0, 0x2

    if-ne p1, v0, :cond_5

    iget-boolean p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOooO:Z

    if-nez p1, :cond_5

    invoke-virtual {p0, p3}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00000(Landroid/view/MotionEvent;)Z

    move-result p1

    if-eqz p1, :cond_5

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo:Lcom/ninja/engine/oG;

    invoke-virtual {p3}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v0

    invoke-virtual {p3, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result p3

    invoke-virtual {p1, p2, p3}, Lcom/ninja/engine/oG;->OooO0Oo(Landroid/view/View;I)V

    :cond_5
    iget-boolean p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOooO:Z

    xor-int/2addr p1, v1

    return p1
.end method

.method public OoooOoO(Lcom/ninja/engine/at;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/at;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OoooOoo(ILandroid/view/View;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITV;)I"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 p1, 0x3

    if-eq v0, p1, :cond_1

    const/4 p1, 0x5

    if-ne v0, p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {p1}, Lcom/ninja/engine/wr;->OooO0o0()I

    move-result p1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Unexpected value: "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    const/4 p1, 0x0

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {v0, p2}, Lcom/ninja/engine/wr;->OooO0oo(Landroid/view/View;)I

    move-result p2

    sub-int/2addr p1, p2

    :goto_0
    return p1
.end method

.method public final Ooooo00(FF)F
    .locals 0

    .line 1
    sub-float/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    return p1
.end method

.method public final Ooooo0o(Landroid/view/View;FF)I
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00000O0(F)Z

    move-result v0

    const/4 v1, 0x3

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000OOo(Landroid/view/View;F)Z

    move-result v0

    const/4 v2, 0x5

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {v0, p2, p3}, Lcom/ninja/engine/wr;->OooOOO0(FF)Z

    move-result p2

    if-nez p2, :cond_1

    iget-object p2, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {p2, p1}, Lcom/ninja/engine/wr;->OooOO0o(Landroid/view/View;)Z

    move-result p1

    if-eqz p1, :cond_4

    :cond_1
    const/4 v1, 0x5

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    cmpl-float v0, p2, v0

    if-eqz v0, :cond_3

    invoke-static {p2, p3}, Lcom/ninja/engine/zr;->OooO00o(FF)Z

    move-result p2

    if-nez p2, :cond_1

    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result p1

    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00o0O()I

    move-result p2

    sub-int p2, p1, p2

    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    move-result p2

    iget-object p3, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {p3}, Lcom/ninja/engine/wr;->OooO0o0()I

    move-result p3

    sub-int/2addr p1, p3

    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result p1

    if-ge p2, p1, :cond_1

    :cond_4
    :goto_0
    return v1
.end method

.method public final OooooO0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0OO:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->clear()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0OO:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public final Oooooo(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/jG;->Oooo0O0(Landroid/view/View;)Ljava/lang/CharSequence;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooO0:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/ninja/engine/jG;->o000Oo00(Landroid/view/View;Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public final Oooooo0(Landroid/view/View;I)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {v0, p2}, Lcom/ninja/engine/wr;->OooO0O0(I)F

    move-result p2

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/vr;

    invoke-interface {v1, p1, p2}, Lcom/ninja/engine/vr;->OooO0O0(Landroid/view/View;F)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public OoooooO()V
    .locals 1

    .line 1
    const/4 v0, 0x3

    invoke-virtual {p0, v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooO00o(I)V

    return-void
.end method

.method public getState()I
    .locals 1

    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    return v0
.end method

.method public final o00000(Landroid/view/MotionEvent;)Z
    .locals 2
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000OOO()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0oo:I

    int-to-float v0, v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Ooooo00(FF)F

    move-result p1

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo:Lcom/ninja/engine/oG;

    invoke-virtual {v0}, Lcom/ninja/engine/oG;->OooOooo()I

    move-result v0

    int-to-float v0, v0

    cmpl-float p1, p1, v0

    if-lez p1, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method

.method public final o000000()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->oo0o0Oo()Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public o000000O()V
    .locals 1

    .line 1
    const/4 v0, 0x5

    invoke-virtual {p0, v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooO00o(I)V

    return-void
.end method

.method public o000000o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoO:Z

    return v0
.end method

.method public final o00000O(Landroid/view/View;)Z
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroid/view/ViewParent;->isLayoutRequested()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p1}, Lcom/ninja/engine/jG;->o0000oo(Landroid/view/View;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final o00000O0(F)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/wr;->OooOO0O(F)Z

    move-result p1

    return p1
.end method

.method public final o00000OO(Landroid/view/View;IZ)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p2}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0ooOOo(I)I

    move-result p2

    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0OO00O()Lcom/ninja/engine/oG;

    move-result-object v0

    if-eqz v0, :cond_1

    if-eqz p3, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result p1

    invoke-virtual {v0, p2, p1}, Lcom/ninja/engine/oG;->o000oOoO(II)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result p3

    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/oG;->OoooOOo(Landroid/view/View;II)Z

    move-result p1

    if-eqz p1, :cond_1

    :goto_0
    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method

.method public final synthetic o00000Oo(ILandroid/view/View;Lcom/ninja/engine/o0000o$OooO00o;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooO00o(I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    return p1
.end method

.method public final synthetic o00000o0(Landroid/view/ViewGroup$MarginLayoutParams;ILandroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    const/4 v1, 0x0

    invoke-virtual {p4}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    move-result p4

    invoke-static {p2, v1, p4}, Lcom/ninja/engine/o00O0oOo;->OooO0OO(IIF)I

    move-result p2

    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/wr;->OooOOOO(Landroid/view/ViewGroup$MarginLayoutParams;I)V

    invoke-virtual {p3}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public final o00000oO(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V
    .locals 2
    .param p1    # Landroidx/coordinatorlayout/widget/CoordinatorLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0OO:Ljava/lang/ref/WeakReference;

    if-nez v0, :cond_0

    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o0:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0OO:Ljava/lang/ref/WeakReference;

    :cond_0
    return-void
.end method

.method public o00000oo(Lcom/ninja/engine/at;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/at;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0000O0(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o0:I

    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooooO0()V

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    const/4 v1, -0x1

    if-eq p1, v1, :cond_0

    invoke-static {v0}, Lcom/ninja/engine/jG;->o0000OO(Landroid/view/View;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    :cond_0
    return-void
.end method

.method public final o0000O00()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o:Landroid/view/VelocityTracker;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o:Landroid/view/VelocityTracker;

    :cond_0
    return-void
.end method

.method public o0000O0O(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoO:Z

    return-void
.end method

.method public o0000OO(I)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    iput p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    const/4 v0, 0x3

    if-eq p1, v0, :cond_1

    const/4 v0, 0x5

    if-ne p1, v0, :cond_2

    :cond_1
    iput p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo0:I

    :cond_2
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    if-nez v0, :cond_3

    return-void

    :cond_3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-nez v0, :cond_4

    return-void

    :cond_4
    invoke-virtual {p0, v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000o(Landroid/view/View;)V

    iget-object v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/vr;

    invoke-interface {v2, v0, p1}, Lcom/ninja/engine/vr;->OooO00o(Landroid/view/View;I)V

    goto :goto_0

    :cond_5
    invoke-direct {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000o0()V

    return-void
.end method

.method public final o0000OO0(Landroid/view/View;I)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;I)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    check-cast p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;

    iget p1, p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0OO:I

    invoke-static {p1, p2}, Lcom/ninja/engine/oo0oo0oo;->OooO0Oo(II)I

    move-result p1

    const/4 p2, 0x3

    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-direct {p0, p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000O(I)V

    return-void
.end method

.method public o0000OOo(Landroid/view/View;F)Z
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/wr;->OooOOO(Landroid/view/View;F)Z

    move-result p1

    return p1
.end method

.method public o0000Oo()Z
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public final o0000Oo0(Landroid/view/View;)Z
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->isShown()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p1}, Lcom/ninja/engine/jG;->Oooo0O0(Landroid/view/View;)Ljava/lang/CharSequence;

    move-result-object p1

    if-eqz p1, :cond_1

    :cond_0
    iget-boolean p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoO:Z

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final synthetic o0000Ooo(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-direct {p0, v0, p1, v1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000OoO(Landroid/view/View;IZ)V

    :cond_0
    return-void
.end method

.method public final o0000o(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoOO:I

    const/4 v1, 0x5

    if-ne v0, v1, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result v1

    if-eq v1, v0, :cond_1

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_1
    return-void
.end method

.method public final o0000o0O()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00Ooo()Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_1

    return-void

    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    check-cast v2, Landroid/view/ViewGroup$MarginLayoutParams;

    if-nez v2, :cond_2

    return-void

    :cond_2
    iget v3, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo000:I

    int-to-float v3, v3

    invoke-virtual {v0}, Landroid/view/View;->getScaleX()F

    move-result v0

    mul-float v3, v3, v0

    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0:I

    int-to-float v0, v0

    add-float/2addr v3, v0

    float-to-int v0, v3

    iget-object v3, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {v3, v2, v0}, Lcom/ninja/engine/wr;->OooOOOO(Landroid/view/ViewGroup$MarginLayoutParams;I)V

    invoke-virtual {v1}, Landroid/view/View;->requestLayout()V

    :cond_3
    :goto_0
    return-void
.end method

.method public final o0000o0o(Lcom/ninja/engine/Iq;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo0:Lcom/ninja/engine/j5;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->setShapeAppearanceModel(Lcom/ninja/engine/Iq;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public o0000oO(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const/4 v0, -0x1

    iput v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o0:I

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooooO0()V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0OO:Ljava/lang/ref/WeakReference;

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    invoke-static {p1}, Lcom/ninja/engine/jG;->o0000OO(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    :cond_1
    :goto_0
    return-void
.end method

.method public o000OO(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOooo:F

    return-void
.end method

.method public final o000OOo()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->oo0o0Oo()Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public o00O0O()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo000:I

    return v0
.end method

.method public final o00Oo0()Landroid/animation/ValueAnimator$AnimatorUpdateListener;
    .locals 4
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00Ooo()Landroid/view/View;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    check-cast v2, Landroid/view/ViewGroup$MarginLayoutParams;

    if-nez v2, :cond_1

    return-object v1

    :cond_1
    iget-object v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {v1, v2}, Lcom/ninja/engine/wr;->OooO0OO(Landroid/view/ViewGroup$MarginLayoutParams;)I

    move-result v1

    new-instance v3, Lcom/ninja/engine/Ys;

    invoke-direct {v3, p0, v2, v1, v0}, Lcom/ninja/engine/Ys;-><init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;Landroid/view/ViewGroup$MarginLayoutParams;ILandroid/view/View;)V

    return-object v3
.end method

.method public o00Ooo()Landroid/view/View;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0OO:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public o00o0O()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {v0}, Lcom/ninja/engine/wr;->OooO0Oo()I

    move-result v0

    return v0
.end method

.method public o00oO0O()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0:I

    return v0
.end method

.method public o00oO0o()F
    .locals 1

    .line 1
    const/high16 v0, 0x3f000000    # 0.5f

    return v0
.end method

.method public final o00ooo()I
    .locals 2
    .annotation build Lcom/ninja/engine/oo0oo;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    const/4 v1, 0x5

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/ninja/engine/wr;->OooOO0()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x3

    :cond_1
    :goto_0
    return v1
.end method

.method public o0O0O00()F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o:Landroid/view/VelocityTracker;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/16 v1, 0x3e8

    iget v2, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOo00:F

    invoke-virtual {v0, v1, v2}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0o:Landroid/view/VelocityTracker;

    invoke-virtual {v0}, Landroid/view/VelocityTracker;->getXVelocity()F

    move-result v0

    return v0
.end method

.method public o0OO00O()Lcom/ninja/engine/oG;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo:Lcom/ninja/engine/oG;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0OOO0o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo00O:I

    return v0
.end method

.method public o0Oo0oo()I
    .locals 1

    .line 1
    const/16 v0, 0x1f4

    return v0
.end method

.method public o0OoOo0()Lcom/ninja/engine/n5;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0oO:Lcom/ninja/engine/n5;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0ooOO0()I
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOoo0:I

    return v0
.end method

.method public o0ooOOo(I)I
    .locals 3

    .line 1
    const/4 v0, 0x3

    if-eq p1, v0, :cond_1

    const/4 v0, 0x5

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOOoo:Lcom/ninja/engine/wr;

    invoke-virtual {p1}, Lcom/ninja/engine/wr;->OooO0o0()I

    move-result p1

    return p1

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Invalid state to get outer edge offset: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o00o0O()I

    move-result p1

    return p1
.end method

.method public o0ooOoO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo00o:I

    return v0
.end method

.method public oo000o()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OooOooo:F

    return v0
.end method

.method public final oo0o0Oo()Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Oooo0O0:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    instance-of v1, v1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method
