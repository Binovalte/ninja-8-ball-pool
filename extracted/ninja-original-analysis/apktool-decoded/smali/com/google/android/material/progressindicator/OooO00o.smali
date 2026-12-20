.class public abstract Lcom/google/android/material/progressindicator/OooO00o;
.super Landroid/widget/ProgressBar;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/progressindicator/OooO00o$OooO0o0;,
        Lcom/google/android/material/progressindicator/OooO00o$OooO0o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lcom/ninja/engine/o0OO0OoO;",
        ">",
        "Landroid/widget/ProgressBar;"
    }
.end annotation


# static fields
.field public static final Oooo:I = 0xff

.field public static final Oooo0:I = 0x2

.field public static final Oooo00O:I = 0x0

.field public static final Oooo00o:I = 0x1

.field public static final Oooo0O0:I = 0x0

.field public static final Oooo0OO:I = 0x1

.field public static final Oooo0o:I = 0x3

.field public static final Oooo0o0:I = 0x2

.field public static final Oooo0oO:I

.field public static final Oooo0oo:F = 0.2f

.field public static final OoooO00:I = 0x3e8


# instance fields
.field public OooOOoo:Lcom/ninja/engine/o0OO0OoO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TS;"
        }
    .end annotation
.end field

.field public final OooOo:I

.field public OooOo0:Z

.field public OooOo00:I

.field public OooOo0O:Z

.field public final OooOo0o:I

.field public OooOoO:Lcom/ninja/engine/o00O0oo;

.field public OooOoO0:J

.field public OooOoOO:Z

.field public final OooOoo:Ljava/lang/Runnable;

.field public OooOoo0:I

.field public final OooOooO:Ljava/lang/Runnable;

.field public final OooOooo:Lcom/ninja/engine/o0O0ooO$OooO00o;

.field public final Oooo000:Lcom/ninja/engine/o0O0ooO$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget v0, Lcom/ninja/engine/ak$OooOOO;->oO0oO0o0:I

    sput v0, Lcom/google/android/material/progressindicator/OooO00o;->Oooo0oO:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 7
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    sget v0, Lcom/google/android/material/progressindicator/OooO00o;->Oooo0oO:I

    invoke-static {p1, p2, p3, v0}, Lcom/ninja/engine/s5;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoO0:J

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoOO:Z

    const/4 v0, 0x4

    iput v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoo0:I

    new-instance v0, Lcom/google/android/material/progressindicator/OooO00o$OooO00o;

    invoke-direct {v0, p0}, Lcom/google/android/material/progressindicator/OooO00o$OooO00o;-><init>(Lcom/google/android/material/progressindicator/OooO00o;)V

    iput-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoo:Ljava/lang/Runnable;

    new-instance v0, Lcom/google/android/material/progressindicator/OooO00o$OooO0O0;

    invoke-direct {v0, p0}, Lcom/google/android/material/progressindicator/OooO00o$OooO0O0;-><init>(Lcom/google/android/material/progressindicator/OooO00o;)V

    iput-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOooO:Ljava/lang/Runnable;

    new-instance v0, Lcom/google/android/material/progressindicator/OooO00o$OooO0OO;

    invoke-direct {v0, p0}, Lcom/google/android/material/progressindicator/OooO00o$OooO0OO;-><init>(Lcom/google/android/material/progressindicator/OooO00o;)V

    iput-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0ooO$OooO00o;

    new-instance v0, Lcom/google/android/material/progressindicator/OooO00o$OooO0Oo;

    invoke-direct {v0, p0}, Lcom/google/android/material/progressindicator/OooO00o$OooO0Oo;-><init>(Lcom/google/android/material/progressindicator/OooO00o;)V

    iput-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->Oooo000:Lcom/ninja/engine/o0O0ooO$OooO00o;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p0, v1, p2}, Lcom/google/android/material/progressindicator/OooO00o;->OooO(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o0OO0OoO;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    sget-object v3, Lcom/ninja/engine/ak$OooOOOO;->o00o00:[I

    new-array v6, p1, [I

    move-object v2, p2

    move v4, p3

    move v5, p4

    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->o00o0:I

    const/4 p3, -0x1

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOo0o:I

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->o00o00oO:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    const/16 p3, 0x3e8

    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    move-result p2

    iput p2, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOo:I

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    new-instance p1, Lcom/ninja/engine/o00O0oo;

    invoke-direct {p1}, Lcom/ninja/engine/o00O0oo;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoO:Lcom/ninja/engine/o00O0oo;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOo0O:Z

    return-void
.end method

.method public static synthetic OooO00o(Lcom/google/android/material/progressindicator/OooO00o;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOO0o()V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/google/android/material/progressindicator/OooO00o;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOO0O()V

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/google/android/material/progressindicator/OooO00o;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoO0:J

    return-wide p1
.end method

.method public static synthetic OooO0Oo(Lcom/google/android/material/progressindicator/OooO00o;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOo00:I

    return p0
.end method

.method public static synthetic OooO0o(Lcom/google/android/material/progressindicator/OooO00o;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoOO:Z

    return p0
.end method

.method public static synthetic OooO0o0(Lcom/google/android/material/progressindicator/OooO00o;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOo0:Z

    return p0
.end method

.method public static synthetic OooO0oO(Lcom/google/android/material/progressindicator/OooO00o;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoo0:I

    return p0
.end method

.method private getCurrentDrawingDelegate()Lcom/ninja/engine/oOOOooO;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oOOOooO<",
            "TS;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/ooOo0;->OooOooO()Lcom/ninja/engine/oOOOooO;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :goto_0
    return-object v1

    .line 24
    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/ninja/engine/oOO0OO;->Oooo000()Lcom/ninja/engine/oOOOooO;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    :goto_1
    return-object v1
.end method


# virtual methods
.method public abstract OooO(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o0OO0OoO;
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/util/AttributeSet;",
            ")TS;"
        }
    .end annotation
.end method

.method public OooO0oo(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOo0O:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOOOoOo0;

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo()Z

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2, p1}, Lcom/ninja/engine/oOOOoOo0;->OooOo0o(ZZZ)Z

    return-void
.end method

.method public OooOO0()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoo:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    return-void

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOooO:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoO0:J

    sub-long/2addr v0, v2

    iget v2, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOo:I

    int-to-long v3, v2

    cmp-long v5, v0, v3

    if-ltz v5, :cond_1

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOooO:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void

    :cond_1
    iget-object v3, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOooO:Ljava/lang/Runnable;

    int-to-long v4, v2

    sub-long/2addr v4, v0

    invoke-virtual {p0, v3, v4, v5}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public final OooOO0O()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOOOoOo0;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v1, v2}, Lcom/ninja/engine/oOOOoOo0;->OooOo0o(ZZZ)Z

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOOO()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_0
    return-void
.end method

.method public final OooOO0o()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOo:I

    if-lez v0, :cond_0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoO0:J

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public final OooOOO()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public OooOOO0()Z
    .locals 3

    .line 1
    move-object v0, p0

    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    return v2

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    const/4 v1, 0x1

    if-nez v0, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getWindowVisibility()I

    move-result v0

    if-nez v0, :cond_1

    const/4 v2, 0x1

    :cond_1
    return v2

    :cond_2
    instance-of v2, v0, Landroid/view/View;

    if-nez v2, :cond_3

    return v1

    :cond_3
    check-cast v0, Landroid/view/View;

    goto :goto_0
.end method

.method public final OooOOOO()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/ooOo0;->OooOoo()Lcom/ninja/engine/ooOo00oo;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0ooO$OooO00o;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/ooOo00oo;->OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/progressindicator/OooO00o;->Oooo000:Lcom/ninja/engine/o0O0ooO$OooO00o;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0OO;->OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V

    :cond_1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/progressindicator/OooO00o;->Oooo000:Lcom/ninja/engine/o0O0ooO$OooO00o;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/ooOo0;->OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V

    :cond_2
    return-void
.end method

.method public OooOOOo(IZ)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object v0

    if-eqz v0, :cond_3

    iput p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOo00:I

    iput-boolean p2, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOo0:Z

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoOO:Z

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoO:Lcom/ninja/engine/o00O0oo;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/ninja/engine/o00O0oo;->OooO00o(Landroid/content/ContentResolver;)F

    move-result p1

    const/4 p2, 0x0

    cmpl-float p1, p1, p2

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/ooOo0;->OooOoo()Lcom/ninja/engine/ooOo00oo;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/ooOo00oo;->OooO0o()V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOooo:Lcom/ninja/engine/o0O0ooO$OooO00o;

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0O0ooO$OooO00o;->OooO0O0(Landroid/graphics/drawable/Drawable;)V

    goto :goto_1

    :cond_2
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object p1

    if-eqz p1, :cond_3

    if-nez p2, :cond_3

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/oOO0OO;->jumpToCurrentState()V

    :cond_3
    :goto_1
    return-void
.end method

.method public final OooOOo()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/progressindicator/OooO00o;->Oooo000:Lcom/ninja/engine/o0O0ooO$OooO00o;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/ooOo0;->OooO0O0(Lcom/ninja/engine/o0O0ooO$OooO00o;)Z

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/ooOo0;->OooOoo()Lcom/ninja/engine/ooOo00oo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/ooOo00oo;->OooOO0()V

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/progressindicator/OooO00o;->Oooo000:Lcom/ninja/engine/o0O0ooO$OooO00o;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0OO;->OooO0O0(Lcom/ninja/engine/o0O0ooO$OooO00o;)Z

    :cond_1
    return-void
.end method

.method public OooOOo0()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOo0o:I

    if-lez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoo:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoo:Ljava/lang/Runnable;

    iget v1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOo0o:I

    int-to-long v1, v1

    invoke-virtual {p0, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoo:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    :goto_0
    return-void
.end method

.method public OooOOoo()Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/jG;->o0000oo(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getWindowVisibility()I

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOOO0()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getCurrentDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object v0

    :goto_0
    return-object v0
.end method

.method public getHideAnimationBehavior()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iget v0, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0o:I

    return v0
.end method

.method public bridge synthetic getIndeterminateDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object v0

    return-object v0
.end method

.method public getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/ooOo0<",
            "TS;>;"
        }
    .end annotation

    .line 2
    invoke-super {p0}, Landroid/widget/ProgressBar;->getIndeterminateDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/ooOo0;

    return-object v0
.end method

.method public getIndicatorColor()[I
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iget-object v0, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0OO:[I

    return-object v0
.end method

.method public getIndicatorTrackGapSize()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iget v0, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0oO:I

    return v0
.end method

.method public bridge synthetic getProgressDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object v0

    return-object v0
.end method

.method public getProgressDrawable()Lcom/ninja/engine/oOO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oOO0OO<",
            "TS;>;"
        }
    .end annotation

    .line 2
    invoke-super {p0}, Landroid/widget/ProgressBar;->getProgressDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0OO;

    return-object v0
.end method

.method public getShowAnimationBehavior()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iget v0, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0o0:I

    return v0
.end method

.method public getTrackColor()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iget v0, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0Oo:I

    return v0
.end method

.method public getTrackCornerRadius()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iget v0, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0O0:I

    return v0
.end method

.method public getTrackThickness()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iget v0, v0, Lcom/ninja/engine/o0OO0OoO;->OooO00o:I

    return v0
.end method

.method public invalidate()V
    .locals 1

    invoke-super {p0}, Landroid/widget/ProgressBar;->invalidate()V

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_0
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, Landroid/widget/ProgressBar;->onAttachedToWindow()V

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOOOO()V

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOO0o()V

    :cond_0
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOooO:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoo:Ljava/lang/Runnable;

    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOOOoOo0;

    invoke-virtual {v0}, Lcom/ninja/engine/oOOOoOo0;->OooOOO0()Z

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOOo()V

    invoke-super {p0}, Landroid/widget/ProgressBar;->onDetachedFromWindow()V

    return-void
.end method

.method public declared-synchronized onDraw(Landroid/graphics/Canvas;)V
    .locals 5
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    monitor-enter p0

    :try_start_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v1

    if-eqz v1, :cond_3

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result v3

    add-int/2addr v2, v3

    sub-int/2addr v1, v2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v4

    add-int/2addr v3, v4

    sub-int/2addr v2, v3

    const/4 v3, 0x0

    invoke-virtual {p1, v3, v3, v1, v2}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    :cond_3
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :goto_1
    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized onMeasure(II)V
    .locals 2

    monitor-enter p0

    :try_start_0
    invoke-direct {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getCurrentDrawingDelegate()Lcom/ninja/engine/oOOOooO;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOooO;->OooO0o()I

    move-result v1

    if-gez v1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    move-result v1

    invoke-static {v1, p1}, Landroid/view/View;->getDefaultSize(II)I

    move-result p1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOooO;->OooO0o()I

    move-result p1

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v1

    add-int/2addr p1, v1

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result v1

    add-int/2addr p1, v1

    :goto_0
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOooO;->OooO0o0()I

    move-result v1

    if-gez v1, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    move-result v0

    invoke-static {v0, p2}, Landroid/view/View;->getDefaultSize(II)I

    move-result p2

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOooO;->OooO0o0()I

    move-result p2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v0

    add-int/2addr p2, v0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v0

    add-int/2addr p2, v0

    :goto_1
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :goto_2
    monitor-exit p0

    throw p1
.end method

.method public onVisibilityChanged(Landroid/view/View;I)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-super {p0, p1, p2}, Landroid/widget/ProgressBar;->onVisibilityChanged(Landroid/view/View;I)V

    if-nez p2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/progressindicator/OooO00o;->OooO0oo(Z)V

    return-void
.end method

.method public onWindowVisibilityChanged(I)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->onWindowVisibilityChanged(I)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lcom/google/android/material/progressindicator/OooO00o;->OooO0oo(Z)V

    return-void
.end method

.method public setAnimatorDurationScaleProvider(Lcom/ninja/engine/o00O0oo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o00O0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoO:Lcom/ninja/engine/o00O0oo;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object p1, v0, Lcom/ninja/engine/oOOOoOo0;->OooOo0:Lcom/ninja/engine/o00O0oo;

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object p1, v0, Lcom/ninja/engine/oOOOoOo0;->OooOo0:Lcom/ninja/engine/o00O0oo;

    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public setHideAnimationBehavior(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iput p1, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0o:I

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    return-void
.end method

.method public declared-synchronized setIndeterminate(Z)V
    .locals 2

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne p1, v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOOOoOo0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/ninja/engine/oOOOoOo0;->OooOOO0()Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getCurrentDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/oOOOoOo0;

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo()Z

    move-result v1

    invoke-virtual {p1, v1, v0, v0}, Lcom/ninja/engine/oOOOoOo0;->OooOo0o(ZZZ)Z

    :cond_2
    instance-of v1, p1, Lcom/ninja/engine/ooOo0;

    if-eqz v1, :cond_3

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo()Z

    move-result v1

    if-eqz v1, :cond_3

    check-cast p1, Lcom/ninja/engine/ooOo0;

    invoke-virtual {p1}, Lcom/ninja/engine/ooOo0;->OooOoo()Lcom/ninja/engine/ooOo00oo;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/ooOo00oo;->OooO()V

    :cond_3
    iput-boolean v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoOO:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :goto_1
    monitor-exit p0

    throw p1
.end method

.method public setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    if-nez p1, :cond_0

    const/4 p1, 0x0

    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_0
    instance-of v0, p1, Lcom/ninja/engine/ooOo0;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, Lcom/ninja/engine/oOOOoOo0;

    invoke-virtual {v0}, Lcom/ninja/engine/oOOOoOo0;->OooOOO0()Z

    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot set framework drawable as indeterminate drawable."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public varargs setIndicatorColor([I)V
    .locals 3
    .param p1    # [I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    array-length v0, p1

    if-nez v0, :cond_0

    const/4 p1, 0x1

    new-array p1, p1, [I

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget v1, Lcom/ninja/engine/ak$OooO0OO;->o00Oo0O:I

    const/4 v2, -0x1

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/H1;->OooO0O0(Landroid/content/Context;II)I

    move-result v0

    const/4 v1, 0x0

    aput v0, p1, v1

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndicatorColor()[I

    move-result-object v0

    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([I[I)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iput-object p1, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0OO:[I

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/ooOo0;->OooOoo()Lcom/ninja/engine/ooOo00oo;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ninja/engine/ooOo00oo;->OooO0OO()V

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    :cond_1
    return-void
.end method

.method public setIndicatorTrackGapSize(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iget v1, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0oO:I

    if-eq v1, p1, :cond_0

    iput p1, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0oO:I

    invoke-virtual {v0}, Lcom/ninja/engine/o0OO0OoO;->OooO0o0()V

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    :cond_0
    return-void
.end method

.method public declared-synchronized setProgress(I)V
    .locals 1

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    const/4 v0, 0x0

    :try_start_1
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOOOo(IZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public setProgressDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    if-nez p1, :cond_0

    const/4 p1, 0x0

    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setProgressDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_0
    instance-of v0, p1, Lcom/ninja/engine/oOO0OO;

    if-eqz v0, :cond_1

    check-cast p1, Lcom/ninja/engine/oOO0OO;

    invoke-virtual {p1}, Lcom/ninja/engine/oOO0OO;->OooOOO0()Z

    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setProgressDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getProgress()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->getMax()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v0, v1

    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOO0OO;->Oooo0OO(F)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot set framework drawable as progress drawable."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setShowAnimationBehavior(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iput p1, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0o0:I

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    return-void
.end method

.method public setTrackColor(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iget v1, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0Oo:I

    if-eq v1, p1, :cond_0

    iput p1, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0Oo:I

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    :cond_0
    return-void
.end method

.method public setTrackCornerRadius(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iget v1, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0O0:I

    if-eq v1, p1, :cond_0

    iget v1, v0, Lcom/ninja/engine/o0OO0OoO;->OooO00o:I

    div-int/lit8 v1, v1, 0x2

    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, v0, Lcom/ninja/engine/o0OO0OoO;->OooO0O0:I

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    :cond_0
    return-void
.end method

.method public setTrackThickness(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    iget v1, v0, Lcom/ninja/engine/o0OO0OoO;->OooO00o:I

    if-eq v1, p1, :cond_0

    iput p1, v0, Lcom/ninja/engine/o0OO0OoO;->OooO00o:I

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_0
    return-void
.end method

.method public setVisibilityAfterHide(I)V
    .locals 1

    if-eqz p1, :cond_1

    const/4 v0, 0x4

    if-eq p1, v0, :cond_1

    const/16 v0, 0x8

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "The component\'s visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iput p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOoo0:I

    return-void
.end method
