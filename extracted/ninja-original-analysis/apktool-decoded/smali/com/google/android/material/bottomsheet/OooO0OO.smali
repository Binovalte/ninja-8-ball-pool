.class public Lcom/google/android/material/bottomsheet/OooO0OO;
.super Lcom/ninja/engine/o00o0;
.source "SourceFile"

# interfaces
.implements Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;


# static fields
.field public static final OooOooo:I


# instance fields
.field public OooOo:Z

.field public final OooOo0O:Landroid/view/accessibility/AccessibilityManager;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOo0o:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
            "*>;"
        }
    .end annotation
.end field

.field public OooOoO:Z

.field public OooOoO0:Z

.field public final OooOoOO:Ljava/lang/String;

.field public final OooOoo:Ljava/lang/String;

.field public final OooOoo0:Ljava/lang/String;

.field public final OooOooO:Lcom/google/android/material/bottomsheet/BottomSheetBehavior$OooO0oO;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget v0, Lcom/ninja/engine/ak$OooOOO;->oO00000:I

    sput v0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOooo:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/google/android/material/bottomsheet/OooO0OO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0000ooO:I

    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/bottomsheet/OooO0OO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    sget v0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOooo:I

    invoke-static {p1, p2, p3, v0}, Lcom/ninja/engine/s5;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/o00o0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget p2, Lcom/ninja/engine/ak$OooOOO0;->OooOooo:I

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOoOO:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget p2, Lcom/ninja/engine/ak$OooOOO0;->OooOooO:I

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOoo0:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget p2, Lcom/ninja/engine/ak$OooOOO0;->Oooo00O:I

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOoo:Ljava/lang/String;

    new-instance p1, Lcom/google/android/material/bottomsheet/OooO0OO$OooO00o;

    invoke-direct {p1, p0}, Lcom/google/android/material/bottomsheet/OooO0OO$OooO00o;-><init>(Lcom/google/android/material/bottomsheet/OooO0OO;)V

    iput-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOooO:Lcom/google/android/material/bottomsheet/BottomSheetBehavior$OooO0oO;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const-string p2, "accessibility"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/accessibility/AccessibilityManager;

    iput-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0O:Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOO0o()V

    new-instance p1, Lcom/google/android/material/bottomsheet/OooO0OO$OooO0O0;

    invoke-direct {p1, p0}, Lcom/google/android/material/bottomsheet/OooO0OO$OooO0O0;-><init>(Lcom/google/android/material/bottomsheet/OooO0OO;)V

    invoke-static {p0, p1}, Lcom/ninja/engine/jG;->o000OOO(Landroid/view/View;Lcom/ninja/engine/OoooOOo;)V

    return-void
.end method

.method public static OooO(Landroid/view/View;)Landroid/view/View;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    instance-of v0, p0, Landroid/view/View;

    if-eqz v0, :cond_0

    check-cast p0, Landroid/view/View;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return-object p0
.end method

.method public static synthetic OooO0O0(Lcom/google/android/material/bottomsheet/OooO0OO;Landroid/view/View;Lcom/ninja/engine/o0000o$OooO00o;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOO0(Landroid/view/View;Lcom/ninja/engine/o0000o$OooO00o;)Z

    move-result p0

    return p0
.end method

.method public static synthetic OooO0Oo(Lcom/google/android/material/bottomsheet/OooO0OO;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOO0O(I)V

    return-void
.end method

.method public static synthetic OooO0o0(Lcom/google/android/material/bottomsheet/OooO0OO;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/OooO0OO;->OooO0oO()Z

    move-result p0

    return p0
.end method

.method private setBottomSheetBehavior(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V
    .locals 2
    .param p1    # Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
            "*>;)V"
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0o:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOooO:Lcom/google/android/material/bottomsheet/BottomSheetBehavior$OooO0oO;

    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->o0000OO(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$OooO0oO;)V

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0o:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->o0000OoO(Landroid/view/View;)V

    :cond_0
    iput-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0o:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    if-eqz p1, :cond_1

    invoke-virtual {p1, p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->o0000OoO(Landroid/view/View;)V

    iget-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0o:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    invoke-virtual {p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->getState()I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOO0O(I)V

    iget-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0o:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOooO:Lcom/google/android/material/bottomsheet/BottomSheetBehavior$OooO0oO;

    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Oooooo(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$OooO0oO;)V

    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOO0o()V

    return-void
.end method


# virtual methods
.method public final OooO0o(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0O:Landroid/view/accessibility/AccessibilityManager;

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/16 v0, 0x4000

    invoke-static {v0}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0O:Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityManager;->sendAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    return-void
.end method

.method public final OooO0oO()Z
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOoO0:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOoo:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lcom/google/android/material/bottomsheet/OooO0OO;->OooO0o(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0o:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    invoke-virtual {v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->o0000oo()Z

    move-result v0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0o:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    invoke-virtual {v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->o000O0oO()Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v1, 0x1

    :cond_1
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0o:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    invoke-virtual {v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->getState()I

    move-result v0

    const/4 v3, 0x6

    const/4 v4, 0x3

    const/4 v5, 0x4

    if-ne v0, v5, :cond_3

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v3, 0x3

    goto :goto_1

    :cond_3
    if-ne v0, v4, :cond_5

    if-eqz v1, :cond_4

    goto :goto_1

    :cond_4
    const/4 v3, 0x4

    goto :goto_1

    :cond_5
    iget-boolean v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOoO:Z

    if-eqz v0, :cond_6

    goto :goto_0

    :cond_6
    const/4 v4, 0x4

    :goto_0
    move v3, v4

    :goto_1
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0o:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    invoke-virtual {v0, v3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->OooO00o(I)V

    return v2
.end method

.method public final OooO0oo()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior<",
            "*>;"
        }
    .end annotation

    .line 1
    move-object v0, p0

    :cond_0
    invoke-static {v0}, Lcom/google/android/material/bottomsheet/OooO0OO;->OooO(Landroid/view/View;)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    instance-of v2, v1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;

    if-eqz v2, :cond_0

    check-cast v1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;

    invoke-virtual {v1}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0oO;->OooO0o()Landroidx/coordinatorlayout/widget/CoordinatorLayout$OooO0OO;

    move-result-object v1

    instance-of v2, v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    if-eqz v2, :cond_0

    check-cast v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    return-object v1

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final synthetic OooOO0(Landroid/view/View;Lcom/ninja/engine/o0000o$OooO00o;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/OooO0OO;->OooO0oO()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final OooOO0O(I)V
    .locals 2

    .line 1
    const/4 v0, 0x4

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    :goto_0
    iput-boolean p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOoO:Z

    goto :goto_1

    :cond_0
    const/4 v0, 0x3

    if-ne p1, v0, :cond_1

    const/4 p1, 0x0

    goto :goto_0

    :cond_1
    :goto_1
    sget-object p1, Lcom/ninja/engine/o0000OOO$OooO00o;->OooOO0:Lcom/ninja/engine/o0000OOO$OooO00o;

    iget-boolean v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOoO:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOoOO:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOoo0:Ljava/lang/String;

    :goto_2
    new-instance v1, Lcom/ninja/engine/o0ooOOOO;

    invoke-direct {v1, p0}, Lcom/ninja/engine/o0ooOOOO;-><init>(Lcom/google/android/material/bottomsheet/OooO0OO;)V

    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/jG;->o000O0o0(Landroid/view/View;Lcom/ninja/engine/o0000OOO$OooO00o;Ljava/lang/CharSequence;Lcom/ninja/engine/o0000o;)V

    return-void
.end method

.method public final OooOO0o()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0o:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOoO0:Z

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0o:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x2

    :goto_1
    invoke-static {p0, v1}, Lcom/ninja/engine/jG;->o000o0O(Landroid/view/View;I)V

    iget-boolean v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOoO0:Z

    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    return-void
.end method

.method public onAccessibilityStateChanged(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo:Z

    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOO0o()V

    return-void
.end method

.method public onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, Landroid/widget/ImageView;->onAttachedToWindow()V

    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/OooO0OO;->OooO0oo()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/google/android/material/bottomsheet/OooO0OO;->setBottomSheetBehavior(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0O:Landroid/view/accessibility/AccessibilityManager;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Landroid/view/accessibility/AccessibilityManager;->addAccessibilityStateChangeListener(Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;)Z

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0O:Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/google/android/material/bottomsheet/OooO0OO;->onAccessibilityStateChanged(Z)V

    :cond_0
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/bottomsheet/OooO0OO;->OooOo0O:Landroid/view/accessibility/AccessibilityManager;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Landroid/view/accessibility/AccessibilityManager;->removeAccessibilityStateChangeListener(Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;)Z

    :cond_0
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/google/android/material/bottomsheet/OooO0OO;->setBottomSheetBehavior(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V

    invoke-super {p0}, Landroid/widget/ImageView;->onDetachedFromWindow()V

    return-void
.end method
