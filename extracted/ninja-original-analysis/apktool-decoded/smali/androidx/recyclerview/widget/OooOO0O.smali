.class public Landroidx/recyclerview/widget/OooOO0O;
.super Landroidx/recyclerview/widget/RecyclerView$OooOOOO;
.source "SourceFile"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$OooOo00;


# annotations
.annotation build Lcom/ninja/engine/PH;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/OooOO0O$OooO0Oo;,
        Landroidx/recyclerview/widget/OooOO0O$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooOooO:I = 0x0

.field public static final OooOooo:I = 0x1

.field public static final Oooo:I = 0x4b0

.field public static final Oooo0:I = 0x2

.field public static final Oooo000:I = 0x2

.field public static final Oooo00O:I = 0x0

.field public static final Oooo00o:I = 0x1

.field public static final Oooo0O0:I = 0x0

.field public static final Oooo0OO:I = 0x1

.field public static final Oooo0o:I = 0x3

.field public static final Oooo0o0:I = 0x2

.field public static final Oooo0oO:I = 0x1f4

.field public static final Oooo0oo:I = 0x5dc

.field public static final OoooO:[I

.field public static final OoooO0:I = 0xff

.field public static final OoooO00:I = 0x1f4

.field public static final OoooO0O:[I


# instance fields
.field public final OooO:I

.field public final OooO00o:I

.field public final OooO0O0:I

.field public final OooO0OO:Landroid/graphics/drawable/StateListDrawable;

.field public final OooO0Oo:Landroid/graphics/drawable/Drawable;

.field public final OooO0o:I

.field public final OooO0o0:I

.field public final OooO0oO:Landroid/graphics/drawable/StateListDrawable;

.field public final OooO0oo:Landroid/graphics/drawable/Drawable;

.field public final OooOO0:I

.field public OooOO0O:I
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field

.field public OooOO0o:I
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field

.field public OooOOO:I
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field

.field public OooOOO0:F
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field

.field public OooOOOO:I
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field

.field public OooOOOo:F
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field

.field public OooOOo:I

.field public OooOOo0:I

.field public OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

.field public final OooOo:[I

.field public OooOo0:Z

.field public OooOo00:Z

.field public OooOo0O:I

.field public OooOo0o:I

.field public final OooOoO:Landroid/animation/ValueAnimator;

.field public final OooOoO0:[I

.field public OooOoOO:I

.field public final OooOoo:Landroidx/recyclerview/widget/RecyclerView$OooOo0;

.field public final OooOoo0:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const v0, 0x10100a7

    filled-new-array {v0}, [I

    move-result-object v0

    sput-object v0, Landroidx/recyclerview/widget/OooOO0O;->OoooO0O:[I

    const/4 v0, 0x0

    new-array v0, v0, [I

    sput-object v0, Landroidx/recyclerview/widget/OooOO0O;->OoooO:[I

    return-void
.end method

.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;Landroid/graphics/drawable/StateListDrawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/StateListDrawable;Landroid/graphics/drawable/Drawable;III)V
    .locals 3

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOO;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo0:I

    iput v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo:I

    iput-boolean v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo00:Z

    iput-boolean v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0:Z

    iput v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0O:I

    iput v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0o:I

    const/4 v1, 0x2

    new-array v2, v1, [I

    iput-object v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo:[I

    new-array v2, v1, [I

    iput-object v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoO0:[I

    new-array v1, v1, [F

    fill-array-data v1, :array_0

    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v1

    iput-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoO:Landroid/animation/ValueAnimator;

    iput v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoOO:I

    new-instance v0, Landroidx/recyclerview/widget/OooOO0O$OooO00o;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/OooOO0O$OooO00o;-><init>(Landroidx/recyclerview/widget/OooOO0O;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoo0:Ljava/lang/Runnable;

    new-instance v0, Landroidx/recyclerview/widget/OooOO0O$OooO0O0;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/OooOO0O$OooO0O0;-><init>(Landroidx/recyclerview/widget/OooOO0O;)V

    iput-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoo:Landroidx/recyclerview/widget/RecyclerView$OooOo0;

    iput-object p2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0OO:Landroid/graphics/drawable/StateListDrawable;

    iput-object p3, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0Oo:Landroid/graphics/drawable/Drawable;

    iput-object p4, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0oO:Landroid/graphics/drawable/StateListDrawable;

    iput-object p5, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0oo:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v0

    invoke-static {p6, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0o0:I

    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v0

    invoke-static {p6, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0o:I

    invoke-virtual {p4}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result p4

    invoke-static {p6, p4}, Ljava/lang/Math;->max(II)I

    move-result p4

    iput p4, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO:I

    invoke-virtual {p5}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result p4

    invoke-static {p6, p4}, Ljava/lang/Math;->max(II)I

    move-result p4

    iput p4, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOO0:I

    iput p7, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO00o:I

    iput p8, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0O0:I

    const/16 p4, 0xff

    invoke-virtual {p2, p4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    invoke-virtual {p3, p4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    new-instance p2, Landroidx/recyclerview/widget/OooOO0O$OooO0OO;

    invoke-direct {p2, p0}, Landroidx/recyclerview/widget/OooOO0O$OooO0OO;-><init>(Landroidx/recyclerview/widget/OooOO0O;)V

    invoke-virtual {v1, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    new-instance p2, Landroidx/recyclerview/widget/OooOO0O$OooO0Oo;

    invoke-direct {p2, p0}, Landroidx/recyclerview/widget/OooOO0O$OooO0Oo;-><init>(Landroidx/recyclerview/widget/OooOO0O;)V

    invoke-virtual {v1, p2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOO0O;->OooOO0o(Landroidx/recyclerview/widget/RecyclerView;)V

    return-void

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method


# virtual methods
.method public OooO00o(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V
    .locals 4
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0O:I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    move-result p1

    const/4 v0, 0x1

    const/4 v1, 0x2

    if-nez p1, :cond_4

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    invoke-virtual {p0, p1, v2}, Landroidx/recyclerview/widget/OooOO0O;->OooOoo0(FF)Z

    move-result p1

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v3

    invoke-virtual {p0, v2, v3}, Landroidx/recyclerview/widget/OooOO0O;->OooOoOO(FF)Z

    move-result v2

    if-nez p1, :cond_1

    if-eqz v2, :cond_7

    :cond_1
    if-eqz v2, :cond_2

    iput v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0o:I

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    float-to-int p1, p1

    int-to-float p1, p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOOo:F

    goto :goto_0

    :cond_2
    if-eqz p1, :cond_3

    iput v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0o:I

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    float-to-int p1, p1

    int-to-float p1, p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOO0:F

    :cond_3
    :goto_0
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/OooOO0O;->Oooo00O(I)V

    goto :goto_1

    :cond_4
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    move-result p1

    if-ne p1, v0, :cond_5

    iget p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0O:I

    if-ne p1, v1, :cond_5

    const/4 p1, 0x0

    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOO0:F

    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOOo:F

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/OooOO0O;->Oooo00O(I)V

    const/4 p1, 0x0

    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0o:I

    goto :goto_1

    :cond_5
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    move-result p1

    if-ne p1, v1, :cond_7

    iget p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0O:I

    if-ne p1, v1, :cond_7

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0O;->Oooo0()V

    iget p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0o:I

    if-ne p1, v0, :cond_6

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOO0O;->OooOo(F)V

    :cond_6
    iget p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0o:I

    if-ne p1, v1, :cond_7

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOO0O;->Oooo0OO(F)V

    :cond_7
    :goto_1
    return-void
.end method

.method public OooO0OO(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z
    .locals 5
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0O:I

    const/4 v0, 0x0

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-ne p1, v2, :cond_3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v3

    invoke-virtual {p0, p1, v3}, Landroidx/recyclerview/widget/OooOO0O;->OooOoo0(FF)Z

    move-result p1

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v4

    invoke-virtual {p0, v3, v4}, Landroidx/recyclerview/widget/OooOO0O;->OooOoOO(FF)Z

    move-result v3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    move-result v4

    if-nez v4, :cond_4

    if-nez p1, :cond_0

    if-eqz v3, :cond_4

    :cond_0
    if-eqz v3, :cond_1

    iput v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0o:I

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result p1

    float-to-int p1, p1

    int-to-float p1, p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOOo:F

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_2

    iput v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0o:I

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    float-to-int p1, p1

    int-to-float p1, p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOO0:F

    :cond_2
    :goto_0
    invoke-virtual {p0, v1}, Landroidx/recyclerview/widget/OooOO0O;->Oooo00O(I)V

    goto :goto_1

    :cond_3
    if-ne p1, v1, :cond_4

    :goto_1
    const/4 v0, 0x1

    :cond_4
    return v0
.end method

.method public OooO0o0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOO0O(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 0

    .line 1
    iget p2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo0:I

    iget-object p3, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p3}, Landroid/view/View;->getWidth()I

    move-result p3

    if-ne p2, p3, :cond_3

    iget p2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo:I

    iget-object p3, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p3}, Landroid/view/View;->getHeight()I

    move-result p3

    if-eq p2, p3, :cond_0

    goto :goto_0

    :cond_0
    iget p2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoOO:I

    if-eqz p2, :cond_2

    iget-boolean p2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo00:Z

    if-eqz p2, :cond_1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOO0O;->OooOOOo(Landroid/graphics/Canvas;)V

    :cond_1
    iget-boolean p2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0:Z

    if-eqz p2, :cond_2

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOO0O;->OooOOOO(Landroid/graphics/Canvas;)V

    :cond_2
    return-void

    :cond_3
    :goto_0
    iget-object p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo0:I

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo:I

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/OooOO0O;->Oooo00O(I)V

    return-void
.end method

.method public OooOO0o(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0O;->OooOOO()V

    :cond_1
    iput-object p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0O;->Oooo00o()V

    :cond_2
    return-void
.end method

.method public final OooOOO()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->o000O0o0(Landroidx/recyclerview/widget/RecyclerView$OooOOOO;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->o000O(Landroidx/recyclerview/widget/RecyclerView$OooOo00;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoo:Landroidx/recyclerview/widget/RecyclerView$OooOo0;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->o000OO00(Landroidx/recyclerview/widget/RecyclerView$OooOo0;)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0O;->OooOOO0()V

    return-void
.end method

.method public final OooOOO0()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoo0:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final OooOOOO(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo:I

    iget v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO:I

    sub-int/2addr v0, v1

    iget v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOOO:I

    iget v3, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOO:I

    div-int/lit8 v4, v3, 0x2

    sub-int/2addr v2, v4

    iget-object v4, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0oO:Landroid/graphics/drawable/StateListDrawable;

    const/4 v5, 0x0

    invoke-virtual {v4, v5, v5, v3, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0oo:Landroid/graphics/drawable/Drawable;

    iget v3, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo0:I

    iget v4, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOO0:I

    invoke-virtual {v1, v5, v5, v3, v4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    int-to-float v1, v0

    const/4 v3, 0x0

    invoke-virtual {p1, v3, v1}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0oo:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    int-to-float v1, v2

    invoke-virtual {p1, v1, v3}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0oO:Landroid/graphics/drawable/StateListDrawable;

    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    neg-int v1, v2

    int-to-float v1, v1

    neg-int v0, v0

    int-to-float v0, v0

    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->translate(FF)V

    return-void
.end method

.method public final OooOOOo(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo0:I

    iget v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0o0:I

    sub-int/2addr v0, v1

    iget v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOO0o:I

    iget v3, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOO0O:I

    div-int/lit8 v4, v3, 0x2

    sub-int/2addr v2, v4

    iget-object v4, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0OO:Landroid/graphics/drawable/StateListDrawable;

    const/4 v5, 0x0

    invoke-virtual {v4, v5, v5, v1, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0Oo:Landroid/graphics/drawable/Drawable;

    iget v3, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0o:I

    iget v4, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo:I

    invoke-virtual {v1, v5, v5, v3, v4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0O;->OooOoO()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0Oo:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0o0:I

    int-to-float v0, v0

    int-to-float v1, v2

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    const/high16 v0, -0x40800000    # -1.0f

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->scale(FF)V

    iget-object v3, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0OO:Landroid/graphics/drawable/StateListDrawable;

    invoke-virtual {v3, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->scale(FF)V

    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0o0:I

    :goto_0
    neg-int v0, v0

    int-to-float v0, v0

    neg-int v1, v2

    int-to-float v1, v1

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    goto :goto_1

    :cond_0
    int-to-float v1, v0

    const/4 v3, 0x0

    invoke-virtual {p1, v1, v3}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0Oo:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    int-to-float v1, v2

    invoke-virtual {p1, v3, v1}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0OO:Landroid/graphics/drawable/StateListDrawable;

    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    goto :goto_0

    :goto_1
    return-void
.end method

.method public OooOOo()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0oO:Landroid/graphics/drawable/StateListDrawable;

    return-object v0
.end method

.method public final OooOOo0()[I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoO0:[I

    iget v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0O0:I

    const/4 v2, 0x0

    aput v1, v0, v2

    iget v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo0:I

    sub-int/2addr v2, v1

    const/4 v1, 0x1

    aput v2, v0, v1

    return-object v0
.end method

.method public OooOOoo()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0oo:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public final OooOo(F)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0O;->OooOOo0()[I

    move-result-object v3

    const/4 v7, 0x0

    aget v0, v3, v7

    int-to-float v0, v0

    const/4 v1, 0x1

    aget v1, v3, v1

    int-to-float v1, v1

    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOOO:I

    int-to-float v0, v0

    sub-float/2addr v0, p1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    cmpg-float v0, v0, v1

    if-gez v0, :cond_0

    return-void

    :cond_0
    iget v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOOo:F

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->computeHorizontalScrollRange()I

    move-result v4

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->computeHorizontalScrollOffset()I

    move-result v5

    iget v6, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo0:I

    move-object v0, p0

    move v2, p1

    invoke-virtual/range {v0 .. v6}, Landroidx/recyclerview/widget/OooOO0O;->Oooo000(FF[IIII)I

    move-result v0

    if-eqz v0, :cond_1

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0, v7}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    :cond_1
    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOOo:F

    return-void
.end method

.method public OooOo0()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0OO:Landroid/graphics/drawable/StateListDrawable;

    return-object v0
.end method

.method public final OooOo00()[I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo:[I

    iget v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0O0:I

    const/4 v2, 0x0

    aput v1, v0, v2

    iget v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo:I

    sub-int/2addr v2, v1

    const/4 v1, 0x1

    aput v2, v0, v1

    return-object v0
.end method

.method public OooOo0O()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0Oo:Landroid/graphics/drawable/Drawable;

    return-object v0
.end method

.method public OooOo0o(I)V
    .locals 5
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    const/4 v0, 0x2

    const/4 v1, 0x1

    iget v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoOO:I

    if-eq v2, v1, :cond_0

    if-eq v2, v0, :cond_1

    goto :goto_0

    :cond_0
    iget-object v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoO:Landroid/animation/ValueAnimator;

    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_1
    const/4 v2, 0x3

    iput v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoOO:I

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoO:Landroid/animation/ValueAnimator;

    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Float;

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    new-array v0, v0, [F

    const/4 v4, 0x0

    aput v3, v0, v4

    const/4 v3, 0x0

    aput v3, v0, v1

    invoke-virtual {v2, v0}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoO:Landroid/animation/ValueAnimator;

    int-to-long v1, p1

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoO:Landroid/animation/ValueAnimator;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    :goto_0
    return-void
.end method

.method public final OooOoO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-static {v0}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public OooOoO0()Z
    .locals 2

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0O:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOoOO(FF)Z
    .locals 2
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo:I

    iget v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO:I

    sub-int/2addr v0, v1

    int-to-float v0, v0

    cmpl-float p2, p2, v0

    if-ltz p2, :cond_0

    iget p2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOOO:I

    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOO:I

    div-int/lit8 v1, v0, 0x2

    sub-int v1, p2, v1

    int-to-float v1, v1

    cmpl-float v1, p1, v1

    if-ltz v1, :cond_0

    div-int/lit8 v0, v0, 0x2

    add-int/2addr p2, v0

    int-to-float p2, p2

    cmpg-float p1, p1, p2

    if-gtz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public OooOoo()Z
    .locals 2
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0O:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public OooOoo0(FF)Z
    .locals 2
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0O;->OooOoO()Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0o0:I

    int-to-float v0, v0

    cmpg-float p1, p1, v0

    if-gtz p1, :cond_1

    goto :goto_0

    :cond_0
    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo0:I

    iget v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0o0:I

    sub-int/2addr v0, v1

    int-to-float v0, v0

    cmpl-float p1, p1, v0

    if-ltz p1, :cond_1

    :goto_0
    iget p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOO0o:I

    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOO0O:I

    div-int/lit8 v1, v0, 0x2

    sub-int v1, p1, v1

    int-to-float v1, v1

    cmpl-float v1, p2, v1

    if-ltz v1, :cond_1

    div-int/lit8 v0, v0, 0x2

    add-int/2addr p1, v0

    int-to-float p1, p1

    cmpg-float p1, p2, p1

    if-gtz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method

.method public OooOooO()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public final OooOooo(I)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0O;->OooOOO0()V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoo0:Ljava/lang/Runnable;

    int-to-long v2, p1

    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public Oooo0()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    iget v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoOO:I

    if-eqz v1, :cond_1

    const/4 v2, 0x3

    if-eq v1, v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoO:Landroid/animation/ValueAnimator;

    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_1
    iput v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoOO:I

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoO:Landroid/animation/ValueAnimator;

    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    const/4 v3, 0x2

    new-array v3, v3, [F

    const/4 v4, 0x0

    aput v2, v3, v4

    const/high16 v2, 0x3f800000    # 1.0f

    aput v2, v3, v0

    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoO:Landroid/animation/ValueAnimator;

    const-wide/16 v1, 0x1f4

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoO:Landroid/animation/ValueAnimator;

    const-wide/16 v1, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoO:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    :goto_0
    return-void
.end method

.method public final Oooo000(FF[IIII)I
    .locals 2

    .line 1
    const/4 v0, 0x1

    aget v0, p3, v0

    const/4 v1, 0x0

    aget p3, p3, v1

    sub-int/2addr v0, p3

    if-nez v0, :cond_0

    return v1

    :cond_0
    sub-float/2addr p2, p1

    int-to-float p1, v0

    div-float/2addr p2, p1

    sub-int/2addr p4, p6

    int-to-float p1, p4

    mul-float p2, p2, p1

    float-to-int p1, p2

    add-int/2addr p5, p1

    if-ge p5, p4, :cond_1

    if-ltz p5, :cond_1

    return p1

    :cond_1
    return v1
.end method

.method public Oooo00O(I)V
    .locals 3

    .line 1
    const/4 v0, 0x2

    if-ne p1, v0, :cond_0

    iget v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0O:I

    if-eq v1, v0, :cond_0

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0OO:Landroid/graphics/drawable/StateListDrawable;

    sget-object v2, Landroidx/recyclerview/widget/OooOO0O;->OoooO0O:[I

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0O;->OooOOO0()V

    :cond_0
    if-nez p1, :cond_1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0O;->OooOooO()V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0O;->Oooo0()V

    :goto_0
    iget v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0O:I

    if-ne v1, v0, :cond_2

    if-eq p1, v0, :cond_2

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO0OO:Landroid/graphics/drawable/StateListDrawable;

    sget-object v1, Landroidx/recyclerview/widget/OooOO0O;->OoooO:[I

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    const/16 v0, 0x4b0

    :goto_1
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/OooOO0O;->OooOooo(I)V

    goto :goto_2

    :cond_2
    const/4 v0, 0x1

    if-ne p1, v0, :cond_3

    const/16 v0, 0x5dc

    goto :goto_1

    :cond_3
    :goto_2
    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0O:I

    return-void
.end method

.method public final Oooo00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->OooOOOo(Landroidx/recyclerview/widget/RecyclerView$OooOOOO;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->OooOOoo(Landroidx/recyclerview/widget/RecyclerView$OooOo00;)V

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOoo:Landroidx/recyclerview/widget/RecyclerView$OooOo0;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->OooOo00(Landroidx/recyclerview/widget/RecyclerView$OooOo0;)V

    return-void
.end method

.method public Oooo0O0(II)V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollRange()I

    move-result v0

    iget v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo:I

    sub-int v2, v0, v1

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-lez v2, :cond_0

    iget v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO00o:I

    if-lt v1, v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo00:Z

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->computeHorizontalScrollRange()I

    move-result v2

    iget v5, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo0:I

    sub-int v6, v2, v5

    if-lez v6, :cond_1

    iget v6, p0, Landroidx/recyclerview/widget/OooOO0O;->OooO00o:I

    if-lt v5, v6, :cond_1

    const/4 v6, 0x1

    goto :goto_1

    :cond_1
    const/4 v6, 0x0

    :goto_1
    iput-boolean v6, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0:Z

    iget-boolean v7, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo00:Z

    if-nez v7, :cond_3

    if-nez v6, :cond_3

    iget p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0O:I

    if-eqz p1, :cond_2

    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/OooOO0O;->Oooo00O(I)V

    :cond_2
    return-void

    :cond_3
    const/high16 v3, 0x40000000    # 2.0f

    if-eqz v7, :cond_4

    int-to-float p2, p2

    int-to-float v6, v1

    div-float v7, v6, v3

    add-float/2addr p2, v7

    mul-float v6, v6, p2

    int-to-float p2, v0

    div-float/2addr v6, p2

    float-to-int p2, v6

    iput p2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOO0o:I

    mul-int p2, v1, v1

    div-int/2addr p2, v0

    invoke-static {v1, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    iput p2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOO0O:I

    :cond_4
    iget-boolean p2, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0:Z

    if-eqz p2, :cond_5

    int-to-float p1, p1

    int-to-float p2, v5

    div-float v0, p2, v3

    add-float/2addr p1, v0

    mul-float p2, p2, p1

    int-to-float p1, v2

    div-float/2addr p2, p1

    float-to-int p1, p2

    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOOO:I

    mul-int p1, v5, v5

    div-int/2addr p1, v2

    invoke-static {v5, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOO:I

    :cond_5
    iget p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOo0O:I

    if-eqz p1, :cond_6

    if-ne p1, v4, :cond_7

    :cond_6
    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/OooOO0O;->Oooo00O(I)V

    :cond_7
    return-void
.end method

.method public final Oooo0OO(F)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooOO0O;->OooOo00()[I

    move-result-object v3

    const/4 v7, 0x0

    aget v0, v3, v7

    int-to-float v0, v0

    const/4 v1, 0x1

    aget v1, v3, v1

    int-to-float v1, v1

    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    iget v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOO0o:I

    int-to-float v0, v0

    sub-float/2addr v0, p1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    cmpg-float v0, v0, v1

    if-gez v0, :cond_0

    return-void

    :cond_0
    iget v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOO0:F

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollRange()I

    move-result v4

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollOffset()I

    move-result v5

    iget v6, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOo:I

    move-object v0, p0

    move v2, p1

    invoke-virtual/range {v0 .. v6}, Landroidx/recyclerview/widget/OooOO0O;->Oooo000(FF[IIII)I

    move-result v0

    if-eqz v0, :cond_1

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOoo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v7, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollBy(II)V

    :cond_1
    iput p1, p0, Landroidx/recyclerview/widget/OooOO0O;->OooOOO0:F

    return-void
.end method
