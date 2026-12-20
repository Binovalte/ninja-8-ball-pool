.class public Lcom/google/android/material/progressindicator/LinearProgressIndicator;
.super Lcom/google/android/material/progressindicator/OooO00o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/progressindicator/LinearProgressIndicator$OooO0O0;,
        Lcom/google/android/material/progressindicator/LinearProgressIndicator$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/material/progressindicator/OooO00o<",
        "Lcom/ninja/engine/O0o0ooo;",
        ">;"
    }
.end annotation


# static fields
.field public static final OoooO:I = 0x1

.field public static final OoooO0:I

.field public static final OoooO0O:I = 0x0

.field public static final OoooOO0:I = 0x0

.field public static final OoooOOO:I = 0x2

.field public static final OoooOOo:I = 0x3

.field public static final o000oOoO:I = 0x1


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget v0, Lcom/ninja/engine/ak$OooOOO;->ooOOoOoo:I

    sput v0, Lcom/google/android/material/progressindicator/LinearProgressIndicator;->OoooO0:I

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

    invoke-direct {p0, p1, v0}, Lcom/google/android/material/progressindicator/LinearProgressIndicator;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0o0000:I

    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/progressindicator/LinearProgressIndicator;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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
    .param p3    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param

    .line 3
    sget v0, Lcom/google/android/material/progressindicator/LinearProgressIndicator;->OoooO0:I

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/google/android/material/progressindicator/OooO00o;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    invoke-direct {p0}, Lcom/google/android/material/progressindicator/LinearProgressIndicator;->OooOo0()V

    return-void
.end method

.method private OooOo0()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/o0O00OOo;

    iget-object v1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v1, Lcom/ninja/engine/O0o0ooo;

    invoke-direct {v0, v1}, Lcom/ninja/engine/o0O00OOo;-><init>(Lcom/ninja/engine/O0o0ooo;)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v2, Lcom/ninja/engine/O0o0ooo;

    invoke-static {v1, v2, v0}, Lcom/ninja/engine/ooOo0;->OooOoo0(Landroid/content/Context;Lcom/ninja/engine/O0o0ooo;Lcom/ninja/engine/o0O00OOo;)Lcom/ninja/engine/ooOo0;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/google/android/material/progressindicator/OooO00o;->setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v2, Lcom/ninja/engine/O0o0ooo;

    invoke-static {v1, v2, v0}, Lcom/ninja/engine/oOO0OO;->OooOooo(Landroid/content/Context;Lcom/ninja/engine/O0o0ooo;Lcom/ninja/engine/o0O00OOo;)Lcom/ninja/engine/oOO0OO;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/google/android/material/progressindicator/OooO00o;->setProgressDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic OooO(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o0OO0OoO;
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/progressindicator/LinearProgressIndicator;->OooOo00(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/O0o0ooo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOOOo(IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    if-eqz v0, :cond_0

    check-cast v0, Lcom/ninja/engine/O0o0ooo;

    iget v0, v0, Lcom/ninja/engine/O0o0ooo;->OooO0oo:I

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-super {p0, p1, p2}, Lcom/google/android/material/progressindicator/OooO00o;->OooOOOo(IZ)V

    return-void
.end method

.method public OooOo00(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/O0o0ooo;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/O0o0ooo;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/O0o0ooo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getIndeterminateAnimationType()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v0, Lcom/ninja/engine/O0o0ooo;

    iget v0, v0, Lcom/ninja/engine/O0o0ooo;->OooO0oo:I

    return v0
.end method

.method public getIndicatorDirection()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v0, Lcom/ninja/engine/O0o0ooo;

    iget v0, v0, Lcom/ninja/engine/O0o0ooo;->OooO:I

    return v0
.end method

.method public getTrackStopIndicatorSize()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v0, Lcom/ninja/engine/O0o0ooo;

    iget v0, v0, Lcom/ninja/engine/O0o0ooo;->OooOO0O:I

    return v0
.end method

.method public onLayout(ZIIII)V
    .locals 0

    invoke-super/range {p0 .. p5}, Landroid/widget/ProgressBar;->onLayout(ZIIII)V

    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    move-object p2, p1

    check-cast p2, Lcom/ninja/engine/O0o0ooo;

    check-cast p1, Lcom/ninja/engine/O0o0ooo;

    iget p1, p1, Lcom/ninja/engine/O0o0ooo;->OooO:I

    const/4 p3, 0x1

    if-eq p1, p3, :cond_2

    invoke-static {p0}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    move-result p1

    if-ne p1, p3, :cond_0

    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast p1, Lcom/ninja/engine/O0o0ooo;

    iget p1, p1, Lcom/ninja/engine/O0o0ooo;->OooO:I

    const/4 p4, 0x2

    if-eq p1, p4, :cond_2

    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast p1, Lcom/ninja/engine/O0o0ooo;

    iget p1, p1, Lcom/ninja/engine/O0o0ooo;->OooO:I

    const/4 p4, 0x3

    if-ne p1, p4, :cond_1

    goto :goto_0

    :cond_1
    const/4 p3, 0x0

    :cond_2
    :goto_0
    iput-boolean p3, p2, Lcom/ninja/engine/O0o0ooo;->OooOO0:Z

    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result p3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result p4

    add-int/2addr p3, p4

    sub-int/2addr p1, p3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result p3

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result p4

    add-int/2addr p3, p4

    sub-int/2addr p2, p3

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object p3

    const/4 p4, 0x0

    if-eqz p3, :cond_0

    invoke-virtual {p3, p4, p4, p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getProgressDrawable()Lcom/ninja/engine/oOO0OO;

    move-result-object p3

    if-eqz p3, :cond_1

    invoke-virtual {p3, p4, p4, p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    :cond_1
    return-void
.end method

.method public setIndeterminateAnimationType(I)V
    .locals 3

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v0, Lcom/ninja/engine/O0o0ooo;

    iget v0, v0, Lcom/ninja/engine/O0o0ooo;->OooO0oo:I

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroid/widget/ProgressBar;->isIndeterminate()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    move-object v1, v0

    check-cast v1, Lcom/ninja/engine/O0o0ooo;

    iput p1, v1, Lcom/ninja/engine/O0o0ooo;->OooO0oo:I

    check-cast v0, Lcom/ninja/engine/O0o0ooo;

    invoke-virtual {v0}, Lcom/ninja/engine/O0o0ooo;->OooO0o0()V

    if-nez p1, :cond_3

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object p1

    new-instance v0, Lcom/ninja/engine/O0o0o;

    iget-object v1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v1, Lcom/ninja/engine/O0o0ooo;

    invoke-direct {v0, v1}, Lcom/ninja/engine/O0o0o;-><init>(Lcom/ninja/engine/O0o0ooo;)V

    :goto_1
    invoke-virtual {p1, v0}, Lcom/ninja/engine/ooOo0;->Oooo00O(Lcom/ninja/engine/ooOo00oo;)V

    goto :goto_2

    :cond_3
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getIndeterminateDrawable()Lcom/ninja/engine/ooOo0;

    move-result-object p1

    new-instance v0, Lcom/ninja/engine/O0O0O0;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v2, Lcom/ninja/engine/O0o0ooo;

    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/O0O0O0;-><init>(Landroid/content/Context;Lcom/ninja/engine/O0o0ooo;)V

    goto :goto_1

    :goto_2
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    return-void
.end method

.method public varargs setIndicatorColor([I)V
    .locals 0
    .param p1    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-super {p0, p1}, Lcom/google/android/material/progressindicator/OooO00o;->setIndicatorColor([I)V

    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast p1, Lcom/ninja/engine/O0o0ooo;

    invoke-virtual {p1}, Lcom/ninja/engine/O0o0ooo;->OooO0o0()V

    return-void
.end method

.method public setIndicatorDirection(I)V
    .locals 4

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    move-object v1, v0

    check-cast v1, Lcom/ninja/engine/O0o0ooo;

    iput p1, v1, Lcom/ninja/engine/O0o0ooo;->OooO:I

    check-cast v0, Lcom/ninja/engine/O0o0ooo;

    const/4 v1, 0x1

    if-eq p1, v1, :cond_2

    invoke-static {p0}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    move-result v2

    if-ne v2, v1, :cond_0

    iget-object v2, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v2, Lcom/ninja/engine/O0o0ooo;

    iget v2, v2, Lcom/ninja/engine/O0o0ooo;->OooO:I

    const/4 v3, 0x2

    if-eq v2, v3, :cond_2

    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    move-result v2

    if-nez v2, :cond_1

    const/4 v2, 0x3

    if-ne p1, v2, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :cond_2
    :goto_0
    iput-boolean v1, v0, Lcom/ninja/engine/O0o0ooo;->OooOO0:Z

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    return-void
.end method

.method public setTrackCornerRadius(I)V
    .locals 0

    invoke-super {p0, p1}, Lcom/google/android/material/progressindicator/OooO00o;->setTrackCornerRadius(I)V

    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast p1, Lcom/ninja/engine/O0o0ooo;

    invoke-virtual {p1}, Lcom/ninja/engine/O0o0ooo;->OooO0o0()V

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    return-void
.end method

.method public setTrackStopIndicatorSize(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    move-object v1, v0

    check-cast v1, Lcom/ninja/engine/O0o0ooo;

    iget v1, v1, Lcom/ninja/engine/O0o0ooo;->OooOO0O:I

    if-eq v1, p1, :cond_0

    move-object v1, v0

    check-cast v1, Lcom/ninja/engine/O0o0ooo;

    check-cast v0, Lcom/ninja/engine/O0o0ooo;

    iget v0, v0, Lcom/ninja/engine/o0OO0OoO;->OooO00o:I

    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, v1, Lcom/ninja/engine/O0o0ooo;->OooOO0O:I

    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast p1, Lcom/ninja/engine/O0o0ooo;

    invoke-virtual {p1}, Lcom/ninja/engine/O0o0ooo;->OooO0o0()V

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    :cond_0
    return-void
.end method
