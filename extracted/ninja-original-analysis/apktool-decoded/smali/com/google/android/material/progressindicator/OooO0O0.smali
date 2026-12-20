.class public Lcom/google/android/material/progressindicator/OooO0O0;
.super Lcom/google/android/material/progressindicator/OooO00o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/progressindicator/OooO0O0$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/material/progressindicator/OooO00o<",
        "Lcom/ninja/engine/o0oo0OOo;",
        ">;"
    }
.end annotation


# static fields
.field public static final OoooO:I = 0x1

.field public static final OoooO0:I

.field public static final OoooO0O:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget v0, Lcom/ninja/engine/ak$OooOOO;->oO0Oo0o:I

    sput v0, Lcom/google/android/material/progressindicator/OooO0O0;->OoooO0:I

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

    invoke-direct {p0, p1, v0}, Lcom/google/android/material/progressindicator/OooO0O0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o00O0O0O:I

    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/progressindicator/OooO0O0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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
    sget v0, Lcom/google/android/material/progressindicator/OooO0O0;->OoooO0:I

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/google/android/material/progressindicator/OooO00o;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO0O0;->OooOo0()V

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
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/progressindicator/OooO0O0;->OooOo00(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o0oo0OOo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final OooOo0()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oo0O;

    iget-object v1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v1, Lcom/ninja/engine/o0oo0OOo;

    invoke-direct {v0, v1}, Lcom/ninja/engine/o0oo0O;-><init>(Lcom/ninja/engine/o0oo0OOo;)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v2, Lcom/ninja/engine/o0oo0OOo;

    invoke-static {v1, v2, v0}, Lcom/ninja/engine/ooOo0;->OooOoO(Landroid/content/Context;Lcom/ninja/engine/o0oo0OOo;Lcom/ninja/engine/o0oo0O;)Lcom/ninja/engine/ooOo0;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/google/android/material/progressindicator/OooO00o;->setIndeterminateDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v2, Lcom/ninja/engine/o0oo0OOo;

    invoke-static {v1, v2, v0}, Lcom/ninja/engine/oOO0OO;->OooOoo(Landroid/content/Context;Lcom/ninja/engine/o0oo0OOo;Lcom/ninja/engine/o0oo0O;)Lcom/ninja/engine/oOO0OO;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/google/android/material/progressindicator/OooO00o;->setProgressDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public OooOo00(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/ninja/engine/o0oo0OOo;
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
    new-instance v0, Lcom/ninja/engine/o0oo0OOo;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/o0oo0OOo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getIndicatorDirection()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v0, Lcom/ninja/engine/o0oo0OOo;

    iget v0, v0, Lcom/ninja/engine/o0oo0OOo;->OooOO0:I

    return v0
.end method

.method public getIndicatorInset()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v0, Lcom/ninja/engine/o0oo0OOo;

    iget v0, v0, Lcom/ninja/engine/o0oo0OOo;->OooO:I

    return v0
.end method

.method public getIndicatorSize()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v0, Lcom/ninja/engine/o0oo0OOo;

    iget v0, v0, Lcom/ninja/engine/o0oo0OOo;->OooO0oo:I

    return v0
.end method

.method public setIndicatorDirection(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast v0, Lcom/ninja/engine/o0oo0OOo;

    iput p1, v0, Lcom/ninja/engine/o0oo0OOo;->OooOO0:I

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    return-void
.end method

.method public setIndicatorInset(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    move-object v1, v0

    check-cast v1, Lcom/ninja/engine/o0oo0OOo;

    iget v1, v1, Lcom/ninja/engine/o0oo0OOo;->OooO:I

    if-eq v1, p1, :cond_0

    check-cast v0, Lcom/ninja/engine/o0oo0OOo;

    iput p1, v0, Lcom/ninja/engine/o0oo0OOo;->OooO:I

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    :cond_0
    return-void
.end method

.method public setIndicatorSize(I)V
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->getTrackThickness()I

    move-result v0

    mul-int/lit8 v0, v0, 0x2

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iget-object v0, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    move-object v1, v0

    check-cast v1, Lcom/ninja/engine/o0oo0OOo;

    iget v1, v1, Lcom/ninja/engine/o0oo0OOo;->OooO0oo:I

    if-eq v1, p1, :cond_0

    move-object v1, v0

    check-cast v1, Lcom/ninja/engine/o0oo0OOo;

    iput p1, v1, Lcom/ninja/engine/o0oo0OOo;->OooO0oo:I

    check-cast v0, Lcom/ninja/engine/o0oo0OOo;

    invoke-virtual {v0}, Lcom/ninja/engine/o0OO0OoO;->OooO0o0()V

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/OooO00o;->invalidate()V

    :cond_0
    return-void
.end method

.method public setTrackThickness(I)V
    .locals 0

    invoke-super {p0, p1}, Lcom/google/android/material/progressindicator/OooO00o;->setTrackThickness(I)V

    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0OoO;

    check-cast p1, Lcom/ninja/engine/o0oo0OOo;

    invoke-virtual {p1}, Lcom/ninja/engine/o0OO0OoO;->OooO0o0()V

    return-void
.end method
