.class public Landroidx/appcompat/widget/OooO0o0;
.super Landroid/widget/HorizontalScrollView;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/appcompat/widget/OooO0o0$OooO0o0;,
        Landroidx/appcompat/widget/OooO0o0$OooO0O0;,
        Landroidx/appcompat/widget/OooO0o0$OooO0Oo;,
        Landroidx/appcompat/widget/OooO0o0$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooOooO:Ljava/lang/String; = "ScrollingTabContainerView"

.field public static final OooOooo:Landroid/view/animation/Interpolator;

.field public static final Oooo000:I = 0xc8


# instance fields
.field public OooOOoo:Ljava/lang/Runnable;

.field public OooOo:I

.field public OooOo0:Landroidx/appcompat/widget/OooO0Oo;

.field public OooOo00:Landroidx/appcompat/widget/OooO0o0$OooO0OO;

.field public OooOo0O:Landroid/widget/Spinner;

.field public OooOo0o:Z

.field public OooOoO:I

.field public OooOoO0:I

.field public OooOoOO:I

.field public final OooOoo:Landroidx/appcompat/widget/OooO0o0$OooO0o0;

.field public OooOoo0:Landroid/view/ViewPropertyAnimator;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    sput-object v0, Landroidx/appcompat/widget/OooO0o0;->OooOooo:Landroid/view/animation/Interpolator;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-direct {p0, p1}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    new-instance v0, Landroidx/appcompat/widget/OooO0o0$OooO0o0;

    invoke-direct {v0, p0}, Landroidx/appcompat/widget/OooO0o0$OooO0o0;-><init>(Landroidx/appcompat/widget/OooO0o0;)V

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOoo:Landroidx/appcompat/widget/OooO0o0$OooO0o0;

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    invoke-static {p1}, Lcom/ninja/engine/o000O0oO;->OooO0O0(Landroid/content/Context;)Lcom/ninja/engine/o000O0oO;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/o000O0oO;->OooO0o()I

    move-result v0

    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/OooO0o0;->setContentHeight(I)V

    invoke-virtual {p1}, Lcom/ninja/engine/o000O0oO;->OooO0o0()I

    move-result p1

    iput p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOoO0:I

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0o0;->OooO0o()Landroidx/appcompat/widget/OooO0Oo;

    move-result-object p1

    iput-object p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, -0x2

    const/4 v2, -0x1

    invoke-direct {v0, v1, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p0, p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method


# virtual methods
.method public final OooO()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0o0;->OooO0oo()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0o0;->OooO0o0()Landroid/widget/Spinner;

    move-result-object v0

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    :cond_1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    const/4 v2, -0x2

    const/4 v3, -0x1

    invoke-direct {v1, v2, v3}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    invoke-virtual {v0}, Landroid/widget/AbsSpinner;->getAdapter()Landroid/widget/SpinnerAdapter;

    move-result-object v0

    if-nez v0, :cond_2

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    new-instance v1, Landroidx/appcompat/widget/OooO0o0$OooO0O0;

    invoke-direct {v1, p0}, Landroidx/appcompat/widget/OooO0o0$OooO0O0;-><init>(Landroidx/appcompat/widget/OooO0o0;)V

    invoke-virtual {v0, v1}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    :cond_2
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOOoo:Ljava/lang/Runnable;

    if-eqz v0, :cond_3

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOOoo:Ljava/lang/Runnable;

    :cond_3
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    iget v1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOoOO:I

    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setSelection(I)V

    return-void
.end method

.method public OooO00o(Lcom/ninja/engine/o000OO0O$OooO0o;IZ)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/appcompat/widget/OooO0o0;->OooO0oO(Lcom/ninja/engine/o000OO0O$OooO0o;Z)Landroidx/appcompat/widget/OooO0o0$OooO0Oo;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    .line 7
    .line 8
    new-instance v2, Landroidx/appcompat/widget/OooO0Oo$OooO0O0;

    .line 9
    .line 10
    const/4 v3, -0x1

    .line 11
    const/high16 v4, 0x3f800000    # 1.0f

    .line 12
    .line 13
    invoke-direct {v2, v0, v3, v4}, Landroidx/appcompat/widget/OooO0Oo$OooO0O0;-><init>(IIF)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1, p2, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 17
    .line 18
    .line 19
    iget-object p2, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    .line 20
    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2}, Landroid/widget/AbsSpinner;->getAdapter()Landroid/widget/SpinnerAdapter;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Landroidx/appcompat/widget/OooO0o0$OooO0O0;

    .line 28
    .line 29
    invoke-virtual {p2}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 30
    .line 31
    .line 32
    :cond_0
    if-eqz p3, :cond_1

    .line 33
    .line 34
    const/4 p2, 0x1

    .line 35
    invoke-virtual {p1, p2}, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->setSelected(Z)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-boolean p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0o:Z

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/o000OO0O$OooO0o;Z)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/appcompat/widget/OooO0o0;->OooO0oO(Lcom/ninja/engine/o000OO0O$OooO0o;Z)Landroidx/appcompat/widget/OooO0o0$OooO0Oo;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    .line 7
    .line 8
    new-instance v2, Landroidx/appcompat/widget/OooO0Oo$OooO0O0;

    .line 9
    .line 10
    const/4 v3, -0x1

    .line 11
    const/high16 v4, 0x3f800000    # 1.0f

    .line 12
    .line 13
    invoke-direct {v2, v0, v3, v4}, Landroidx/appcompat/widget/OooO0Oo$OooO0O0;-><init>(IIF)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/widget/AbsSpinner;->getAdapter()Landroid/widget/SpinnerAdapter;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroidx/appcompat/widget/OooO0o0$OooO0O0;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 30
    .line 31
    .line 32
    :cond_0
    if-eqz p2, :cond_1

    .line 33
    .line 34
    const/4 p2, 0x1

    .line 35
    invoke-virtual {p1, p2}, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->setSelected(Z)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-boolean p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0o:Z

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void
.end method

.method public OooO0OO(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOOoo:Ljava/lang/Runnable;

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_0
    new-instance v0, Landroidx/appcompat/widget/OooO0o0$OooO00o;

    invoke-direct {v0, p0, p1}, Landroidx/appcompat/widget/OooO0o0$OooO00o;-><init>(Landroidx/appcompat/widget/OooO0o0;Landroid/view/View;)V

    iput-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOOoo:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public OooO0Oo(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOoo0:Landroid/view/ViewPropertyAnimator;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    :cond_0
    const-wide/16 v0, 0xc8

    const/4 v2, 0x0

    if-nez p1, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {p0, v2}, Landroid/view/View;->setAlpha(F)V

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    :goto_0
    invoke-virtual {v2, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    sget-object v0, Landroidx/appcompat/widget/OooO0o0;->OooOooo:Landroid/view/animation/Interpolator;

    invoke-virtual {v2, v0}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOoo:Landroidx/appcompat/widget/OooO0o0$OooO0o0;

    invoke-virtual {v0, v2, p1}, Landroidx/appcompat/widget/OooO0o0$OooO0o0;->OooO00o(Landroid/view/ViewPropertyAnimator;I)Landroidx/appcompat/widget/OooO0o0$OooO0o0;

    move-result-object p1

    invoke-virtual {v2, p1}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->start()V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v2

    goto :goto_0

    :goto_1
    return-void
.end method

.method public final OooO0o()Landroidx/appcompat/widget/OooO0Oo;
    .locals 4

    .line 1
    new-instance v0, Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    sget v3, Lcom/ninja/engine/yj$OooO0O0;->OooO0oO:I

    invoke-direct {v0, v1, v2, v3}, Landroidx/appcompat/widget/OooO0Oo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/OooO0Oo;->setMeasureWithLargestChildEnabled(Z)V

    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/OooO0Oo;->setGravity(I)V

    new-instance v1, Landroidx/appcompat/widget/OooO0Oo$OooO0O0;

    const/4 v2, -0x2

    const/4 v3, -0x1

    invoke-direct {v1, v2, v3}, Landroidx/appcompat/widget/OooO0Oo$OooO0O0;-><init>(II)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public final OooO0o0()Landroid/widget/Spinner;
    .locals 4

    .line 1
    new-instance v0, Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    sget v3, Lcom/ninja/engine/yj$OooO0O0;->OooOOO0:I

    invoke-direct {v0, v1, v2, v3}, Landroidx/appcompat/widget/AppCompatSpinner;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance v1, Landroidx/appcompat/widget/OooO0Oo$OooO0O0;

    const/4 v2, -0x2

    const/4 v3, -0x1

    invoke-direct {v1, v2, v3}, Landroidx/appcompat/widget/OooO0Oo$OooO0O0;-><init>(II)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {v0, p0}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    return-object v0
.end method

.method public OooO0oO(Lcom/ninja/engine/o000OO0O$OooO0o;Z)Landroidx/appcompat/widget/OooO0o0$OooO0Oo;
    .locals 2

    .line 1
    new-instance v0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, p0, v1, p1, p2}, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;-><init>(Landroidx/appcompat/widget/OooO0o0;Landroid/content/Context;Lcom/ninja/engine/o000OO0O$OooO0o;Z)V

    .line 8
    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Landroid/widget/AbsListView$LayoutParams;

    .line 17
    .line 18
    const/4 p2, -0x1

    .line 19
    iget v1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOoO:I

    .line 20
    .line 21
    invoke-direct {p1, p2, v1}, Landroid/widget/AbsListView$LayoutParams;-><init>(II)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x1

    .line 29
    invoke-virtual {v0, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo00:Landroidx/appcompat/widget/OooO0o0$OooO0OO;

    .line 33
    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    new-instance p1, Landroidx/appcompat/widget/OooO0o0$OooO0OO;

    .line 37
    .line 38
    invoke-direct {p1, p0}, Landroidx/appcompat/widget/OooO0o0$OooO0OO;-><init>(Landroidx/appcompat/widget/OooO0o0;)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo00:Landroidx/appcompat/widget/OooO0o0$OooO0OO;

    .line 42
    .line 43
    :cond_1
    iget-object p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo00:Landroidx/appcompat/widget/OooO0o0$OooO0OO;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    return-object v0
.end method

.method public final OooO0oo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-ne v0, p0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final OooOO0()Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0o0;->OooO0oo()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    new-instance v2, Landroid/view/ViewGroup$LayoutParams;

    const/4 v3, -0x2

    const/4 v4, -0x1

    invoke-direct {v2, v3, v4}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p0, v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    invoke-virtual {v0}, Landroid/widget/AdapterView;->getSelectedItemPosition()I

    move-result v0

    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/OooO0o0;->setTabSelected(I)V

    return v1
.end method

.method public OooOO0O()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/widget/AbsSpinner;->getAdapter()Landroid/widget/SpinnerAdapter;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/widget/OooO0o0$OooO0O0;

    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    :cond_0
    iget-boolean v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0o:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_1
    return-void
.end method

.method public OooOO0o(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeViewAt(I)V

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/widget/AbsSpinner;->getAdapter()Landroid/widget/SpinnerAdapter;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/widget/OooO0o0$OooO0O0;

    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    :cond_0
    iget-boolean p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0o:Z

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_1
    return-void
.end method

.method public OooOOO0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;

    invoke-virtual {p1}, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooO0OO()V

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/widget/AbsSpinner;->getAdapter()Landroid/widget/SpinnerAdapter;

    move-result-object p1

    check-cast p1, Landroidx/appcompat/widget/OooO0o0$OooO0O0;

    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    :cond_0
    iget-boolean p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0o:Z

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_1
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, Landroid/widget/HorizontalScrollView;->onAttachedToWindow()V

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOOoo:Ljava/lang/Runnable;

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/widget/HorizontalScrollView;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/o000O0oO;->OooO0O0(Landroid/content/Context;)Lcom/ninja/engine/o000O0oO;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/o000O0oO;->OooO0o()I

    move-result v0

    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/OooO0o0;->setContentHeight(I)V

    invoke-virtual {p1}, Lcom/ninja/engine/o000O0oO;->OooO0o0()I

    move-result p1

    iput p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOoO0:I

    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    invoke-super {p0}, Landroid/widget/HorizontalScrollView;->onDetachedFromWindow()V

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOOoo:Ljava/lang/Runnable;

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    check-cast p2, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;

    invoke-virtual {p2}, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooO0O0()Lcom/ninja/engine/o000OO0O$OooO0o;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/o000OO0O$OooO0o;->OooO0oO()V

    return-void
.end method

.method public onMeasure(II)V
    .locals 5

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result p2

    const/4 v0, 0x0

    const/4 v1, 0x1

    const/high16 v2, 0x40000000    # 2.0f

    if-ne p2, v2, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    invoke-virtual {p0, v3}, Landroid/widget/HorizontalScrollView;->setFillViewport(Z)V

    iget-object v4, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    if-le v4, v1, :cond_3

    if-eq p2, v2, :cond_1

    const/high16 v1, -0x80000000

    if-ne p2, v1, :cond_3

    :cond_1
    const/4 p2, 0x2

    if-le v4, p2, :cond_2

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    int-to-float p2, p2

    const v1, 0x3ecccccd    # 0.4f

    mul-float p2, p2, v1

    float-to-int p2, p2

    iput p2, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo:I

    goto :goto_1

    :cond_2
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v1

    div-int/2addr v1, p2

    iput v1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo:I

    :goto_1
    iget p2, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo:I

    iget v1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOoO0:I

    invoke-static {p2, v1}, Ljava/lang/Math;->min(II)I

    move-result p2

    :goto_2
    iput p2, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo:I

    goto :goto_3

    :cond_3
    const/4 p2, -0x1

    goto :goto_2

    :goto_3
    iget p2, p0, Landroidx/appcompat/widget/OooO0o0;->OooOoO:I

    invoke-static {p2, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    if-nez v3, :cond_4

    iget-boolean v1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0o:Z

    if-eqz v1, :cond_4

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {v1, v0, p2}, Landroid/view/View;->measure(II)V

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v0

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v1

    if-le v0, v1, :cond_4

    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0o0;->OooO()V

    goto :goto_4

    :cond_4
    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0o0;->OooOO0()Z

    :goto_4
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v0

    invoke-super {p0, p1, p2}, Landroid/widget/HorizontalScrollView;->onMeasure(II)V

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    move-result p1

    if-eqz v3, :cond_5

    if-eq v0, p1, :cond_5

    iget p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOoOO:I

    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/OooO0o0;->setTabSelected(I)V

    :cond_5
    return-void
.end method

.method public onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;)V"
        }
    .end annotation

    return-void
.end method

.method public setAllowCollapse(Z)V
    .locals 0

    iput-boolean p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0o:Z

    return-void
.end method

.method public setContentHeight(I)V
    .locals 0

    iput p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOoO:I

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setTabSelected(I)V
    .locals 5

    iput p1, p0, Landroidx/appcompat/widget/OooO0o0;->OooOoOO:I

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_2

    iget-object v3, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0:Landroidx/appcompat/widget/OooO0Oo;

    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    if-ne v2, p1, :cond_0

    const/4 v4, 0x1

    goto :goto_1

    :cond_0
    const/4 v4, 0x0

    :goto_1
    invoke-virtual {v3, v4}, Landroid/view/View;->setSelected(Z)V

    if-eqz v4, :cond_1

    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/OooO0o0;->OooO0OO(I)V

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0;->OooOo0O:Landroid/widget/Spinner;

    if-eqz v0, :cond_3

    if-ltz p1, :cond_3

    invoke-virtual {v0, p1}, Landroid/widget/AdapterView;->setSelection(I)V

    :cond_3
    return-void
.end method
