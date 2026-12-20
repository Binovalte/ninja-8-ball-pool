.class public Lcom/google/android/material/chip/Chip;
.super Lcom/ninja/engine/o00Oo0Oo;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/material/chip/OooO00o$OooO00o;
.implements Lcom/ninja/engine/cr;
.implements Lcom/ninja/engine/F1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/chip/Chip$OooO0OO;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/o00Oo0Oo;",
        "Lcom/google/android/material/chip/OooO00o$OooO00o;",
        "Lcom/ninja/engine/cr;",
        "Lcom/ninja/engine/F1<",
        "Lcom/google/android/material/chip/Chip;",
        ">;"
    }
.end annotation


# static fields
.field public static final Oooo:Ljava/lang/String; = "Chip"

.field public static final OoooO:Landroid/graphics/Rect;

.field public static final OoooO0:I = 0x0

.field public static final OoooO00:I

.field public static final OoooO0O:I = 0x1

.field public static final OoooOO0:[I

.field public static final OoooOOO:Ljava/lang/String; = "http://schemas.android.com/apk/res/android"

.field public static final OoooOOo:I = 0x30

.field public static final OoooOo0:Ljava/lang/String; = "android.widget.Button"

.field public static final OoooOoO:Ljava/lang/String; = "android.widget.RadioButton"

.field public static final OoooOoo:Ljava/lang/String; = "android.view.View"

.field public static final o000oOoO:[I


# instance fields
.field public OooOo:Landroid/graphics/drawable/InsetDrawable;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOo0o:Lcom/google/android/material/chip/OooO00o;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOoO:Landroid/view/View$OnClickListener;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOoO0:Landroid/graphics/drawable/RippleDrawable;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOoOO:Landroid/widget/CompoundButton$OnCheckedChangeListener;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOoo:Z

.field public OooOoo0:Lcom/ninja/engine/F1$OooO00o;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/F1$OooO00o<",
            "Lcom/google/android/material/chip/Chip;",
            ">;"
        }
    .end annotation
.end field

.field public OooOooO:Z

.field public OooOooo:Z

.field public Oooo0:I
    .annotation build Lcom/ninja/engine/oOO0oO00;
        unit = 0x1
    .end annotation
.end field

.field public Oooo000:Z

.field public Oooo00O:Z

.field public Oooo00o:I

.field public Oooo0O0:Ljava/lang/CharSequence;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final Oooo0OO:Lcom/google/android/material/chip/Chip$OooO0OO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final Oooo0o:Landroid/graphics/Rect;

.field public Oooo0o0:Z

.field public final Oooo0oO:Landroid/graphics/RectF;

.field public final Oooo0oo:Lcom/ninja/engine/ry;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget v0, Lcom/ninja/engine/ak$OooOOO;->oO0Oo00:I

    sput v0, Lcom/google/android/material/chip/Chip;->OoooO00:I

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    sput-object v0, Lcom/google/android/material/chip/Chip;->OoooO:Landroid/graphics/Rect;

    const v0, 0x10100a1

    filled-new-array {v0}, [I

    move-result-object v0

    sput-object v0, Lcom/google/android/material/chip/Chip;->OoooOO0:[I

    const v0, 0x101009f

    filled-new-array {v0}, [I

    move-result-object v0

    sput-object v0, Lcom/google/android/material/chip/Chip;->o000oOoO:[I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/google/android/material/chip/Chip;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 2
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o00O0:I

    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/chip/Chip;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 3
    sget v4, Lcom/google/android/material/chip/Chip;->OoooO00:I

    invoke-static {p1, p2, p3, v4}, Lcom/ninja/engine/s5;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/o00Oo0Oo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/chip/Chip;->Oooo0o:Landroid/graphics/Rect;

    new-instance p1, Landroid/graphics/RectF;

    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/chip/Chip;->Oooo0oO:Landroid/graphics/RectF;

    new-instance p1, Lcom/google/android/material/chip/Chip$OooO00o;

    invoke-direct {p1, p0}, Lcom/google/android/material/chip/Chip$OooO00o;-><init>(Lcom/google/android/material/chip/Chip;)V

    iput-object p1, p0, Lcom/google/android/material/chip/Chip;->Oooo0oo:Lcom/ninja/engine/ry;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p2}, Lcom/google/android/material/chip/Chip;->Oooo0(Landroid/util/AttributeSet;)V

    invoke-static {p1, p2, p3, v4}, Lcom/google/android/material/chip/OooO00o;->o0000Oo0(Landroid/content/Context;Landroid/util/AttributeSet;II)Lcom/google/android/material/chip/OooO00o;

    move-result-object v6

    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/chip/Chip;->OooOOOO(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    invoke-virtual {p0, v6}, Lcom/google/android/material/chip/Chip;->setChipDrawable(Lcom/google/android/material/chip/OooO00o;)V

    invoke-static {p0}, Lcom/ninja/engine/jG;->OoooO(Landroid/view/View;)F

    move-result v0

    invoke-virtual {v6, v0}, Lcom/ninja/engine/j5;->o00Ooo(F)V

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->o0OoOoOo:[I

    const/4 v0, 0x0

    new-array v5, v0, [I

    move-object v0, p1

    move-object v1, p2

    move v3, p3

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object p2

    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x17

    if-ge p3, v0, :cond_0

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O000o0:I

    invoke-static {p1, p2, p3}, Lcom/ninja/engine/i5;->OooO00o(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    :cond_0
    sget p1, Lcom/ninja/engine/ak$OooOOOO;->o0O0OOo:I

    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p1

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    new-instance p2, Lcom/google/android/material/chip/Chip$OooO0OO;

    invoke-direct {p2, p0, p0}, Lcom/google/android/material/chip/Chip$OooO0OO;-><init>(Lcom/google/android/material/chip/Chip;Lcom/google/android/material/chip/Chip;)V

    iput-object p2, p0, Lcom/google/android/material/chip/Chip;->Oooo0OO:Lcom/google/android/material/chip/Chip$OooO0OO;

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOooO()V

    if-nez p1, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOOOo()V

    :cond_1
    iget-boolean p1, p0, Lcom/google/android/material/chip/Chip;->OooOoo:Z

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->setChecked(Z)V

    invoke-virtual {v6}, Lcom/google/android/material/chip/OooO00o;->o000Ooo0()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v6}, Lcom/google/android/material/chip/OooO00o;->o000OOoO()Landroid/text/TextUtils$TruncateAt;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Oooo00o()V

    iget-object p1, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {p1}, Lcom/google/android/material/chip/OooO00o;->o00OOooo()Z

    move-result p1

    if-nez p1, :cond_2

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->setLines(I)V

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setHorizontallyScrolling(Z)V

    :cond_2
    const p1, 0x800013

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->setGravity(I)V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Oooo00O()V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOoo0()Z

    move-result p1

    if-eqz p1, :cond_3

    iget p1, p0, Lcom/google/android/material/chip/Chip;->Oooo0:I

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setMinHeight(I)V

    :cond_3
    invoke-static {p0}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    move-result p1

    iput p1, p0, Lcom/google/android/material/chip/Chip;->Oooo00o:I

    new-instance p1, Lcom/ninja/engine/o0oo00oO;

    invoke-direct {p1, p0}, Lcom/ninja/engine/o0oo00oO;-><init>(Lcom/google/android/material/chip/Chip;)V

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    return-void
.end method

.method public static synthetic OooO()Landroid/graphics/Rect;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/material/chip/Chip;->OoooO:Landroid/graphics/Rect;

    return-object v0
.end method

.method public static synthetic OooO0O0(Lcom/google/android/material/chip/Chip;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/chip/Chip;->OooOoO0(Landroid/widget/CompoundButton;Z)V

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/google/android/material/chip/Chip;)Lcom/google/android/material/chip/OooO00o;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    return-object p0
.end method

.method public static synthetic OooO0Oo(Lcom/google/android/material/chip/Chip;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOOO()Z

    move-result p0

    return p0
.end method

.method public static synthetic OooO0o(Lcom/google/android/material/chip/Chip;)Landroid/view/View$OnClickListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/chip/Chip;->OooOoO:Landroid/view/View$OnClickListener;

    return-object p0
.end method

.method public static synthetic OooO0o0(Lcom/google/android/material/chip/Chip;)Landroid/graphics/RectF;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/chip/Chip;->getCloseIconTouchBounds()Landroid/graphics/RectF;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic OooO0oO(Lcom/google/android/material/chip/Chip;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/chip/Chip;->Oooo000:Z

    return p1
.end method

.method public static synthetic OooO0oo(Lcom/google/android/material/chip/Chip;)Landroid/graphics/Rect;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/chip/Chip;->getCloseIconTouchBoundsInt()Landroid/graphics/Rect;

    move-result-object p0

    return-object p0
.end method

.method private Oooo0(Landroid/util/AttributeSet;)V
    .locals 3
    .param p1    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_0

    return-void

    :cond_0
    const-string v0, "background"

    const-string v1, "http://schemas.android.com/apk/res/android"

    invoke-interface {p1, v1, v0}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    const-string v0, "drawableLeft"

    invoke-interface {p1, v1, v0}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_5

    const-string v0, "drawableStart"

    invoke-interface {p1, v1, v0}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    const-string v0, "drawableEnd"

    invoke-interface {p1, v1, v0}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "Please set end drawable using R.attr#closeIcon."

    if-nez v0, :cond_3

    const-string v0, "drawableRight"

    invoke-interface {p1, v1, v0}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    const-string v0, "singleLine"

    const/4 v2, 0x1

    invoke-interface {p1, v1, v0, v2}, Landroid/util/AttributeSet;->getAttributeBooleanValue(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "lines"

    invoke-interface {p1, v1, v0, v2}, Landroid/util/AttributeSet;->getAttributeIntValue(Ljava/lang/String;Ljava/lang/String;I)I

    move-result v0

    if-ne v0, v2, :cond_1

    const-string v0, "minLines"

    invoke-interface {p1, v1, v0, v2}, Landroid/util/AttributeSet;->getAttributeIntValue(Ljava/lang/String;Ljava/lang/String;I)I

    move-result v0

    if-ne v0, v2, :cond_1

    const-string v0, "maxLines"

    invoke-interface {p1, v1, v0, v2}, Landroid/util/AttributeSet;->getAttributeIntValue(Ljava/lang/String;Ljava/lang/String;I)I

    move-result v0

    if-ne v0, v2, :cond_1

    const-string v0, "gravity"

    const v2, 0x800013

    invoke-interface {p1, v1, v0, v2}, Landroid/util/AttributeSet;->getAttributeIntValue(Ljava/lang/String;Ljava/lang/String;I)I

    return-void

    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Chip does not support multi-line text"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Please set start drawable using R.attr#chipIcon."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Please set left drawable using R.attr#chipIcon."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private getCloseIconTouchBounds()Landroid/graphics/RectF;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0oO:Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/graphics/RectF;->setEmpty()V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOOO()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOoO:Landroid/view/View$OnClickListener;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->Oooo0oO:Landroid/graphics/RectF;

    invoke-virtual {v0, v1}, Lcom/google/android/material/chip/OooO00o;->o000OO0o(Landroid/graphics/RectF;)V

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0oO:Landroid/graphics/RectF;

    return-object v0
.end method

.method private getCloseIconTouchBoundsInt()Landroid/graphics/Rect;
    .locals 5
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    invoke-direct {p0}, Lcom/google/android/material/chip/Chip;->getCloseIconTouchBounds()Landroid/graphics/RectF;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->Oooo0o:Landroid/graphics/Rect;

    iget v2, v0, Landroid/graphics/RectF;->left:F

    float-to-int v2, v2

    iget v3, v0, Landroid/graphics/RectF;->top:F

    float-to-int v3, v3

    iget v4, v0, Landroid/graphics/RectF;->right:F

    float-to-int v4, v4

    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    float-to-int v0, v0

    invoke-virtual {v1, v2, v3, v4, v0}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0o:Landroid/graphics/Rect;

    return-object v0
.end method

.method private getTextAppearance()Lcom/ninja/engine/py;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000OooO()Lcom/ninja/engine/py;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method private setCloseIconHovered(Z)V
    .locals 1

    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->OooOooo:Z

    if-eq v0, p1, :cond_0

    iput-boolean p1, p0, Lcom/google/android/material/chip/Chip;->OooOooo:Z

    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    :cond_0
    return-void
.end method

.method private setCloseIconPressed(Z)V
    .locals 1

    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->OooOooO:Z

    if-eq v0, p1, :cond_0

    iput-boolean p1, p0, Lcom/google/android/material/chip/Chip;->OooOooO:Z

    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    :cond_0
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0:I

    invoke-virtual {p0, v0}, Lcom/google/android/material/chip/Chip;->OooOO0o(I)Z

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    return-void
.end method

.method public final OooOO0(Lcom/google/android/material/chip/OooO00o;)V
    .locals 0
    .param p1    # Lcom/google/android/material/chip/OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1, p0}, Lcom/google/android/material/chip/OooO00o;->o00OO00O(Lcom/google/android/material/chip/OooO00o$OooO00o;)V

    return-void
.end method

.method public final OooOO0O()[I
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    move-result v0

    iget-boolean v1, p0, Lcom/google/android/material/chip/Chip;->Oooo000:Z

    if-eqz v1, :cond_0

    add-int/lit8 v0, v0, 0x1

    :cond_0
    iget-boolean v1, p0, Lcom/google/android/material/chip/Chip;->OooOooo:Z

    if-eqz v1, :cond_1

    add-int/lit8 v0, v0, 0x1

    :cond_1
    iget-boolean v1, p0, Lcom/google/android/material/chip/Chip;->OooOooO:Z

    if-eqz v1, :cond_2

    add-int/lit8 v0, v0, 0x1

    :cond_2
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result v1

    if-eqz v1, :cond_3

    add-int/lit8 v0, v0, 0x1

    :cond_3
    new-array v0, v0, [I

    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    const v1, 0x101009e

    aput v1, v0, v2

    const/4 v2, 0x1

    :cond_4
    iget-boolean v1, p0, Lcom/google/android/material/chip/Chip;->Oooo000:Z

    if-eqz v1, :cond_5

    const v1, 0x101009c

    aput v1, v0, v2

    add-int/lit8 v2, v2, 0x1

    :cond_5
    iget-boolean v1, p0, Lcom/google/android/material/chip/Chip;->OooOooo:Z

    if-eqz v1, :cond_6

    const v1, 0x1010367

    aput v1, v0, v2

    add-int/lit8 v2, v2, 0x1

    :cond_6
    iget-boolean v1, p0, Lcom/google/android/material/chip/Chip;->OooOooO:Z

    if-eqz v1, :cond_7

    const v1, 0x10100a7

    aput v1, v0, v2

    add-int/lit8 v2, v2, 0x1

    :cond_7
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result v1

    if-eqz v1, :cond_8

    const v1, 0x10100a1

    aput v1, v0, v2

    :cond_8
    return-object v0
.end method

.method public OooOO0o(I)Z
    .locals 5
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/google/android/material/chip/Chip;->Oooo0:I

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOoo0()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    iget-object p1, p0, Lcom/google/android/material/chip/Chip;->OooOo:Landroid/graphics/drawable/InsetDrawable;

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOoOO()V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOooo()V

    :goto_0
    return v1

    :cond_1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->getIntrinsicHeight()I

    move-result v0

    sub-int v0, p1, v0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iget-object v2, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {v2}, Lcom/google/android/material/chip/OooO00o;->getIntrinsicWidth()I

    move-result v2

    sub-int v2, p1, v2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    if-gtz v2, :cond_3

    if-gtz v0, :cond_3

    iget-object p1, p0, Lcom/google/android/material/chip/Chip;->OooOo:Landroid/graphics/drawable/InsetDrawable;

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOoOO()V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOooo()V

    :goto_1
    return v1

    :cond_3
    if-lez v2, :cond_4

    div-int/lit8 v2, v2, 0x2

    goto :goto_2

    :cond_4
    const/4 v2, 0x0

    :goto_2
    if-lez v0, :cond_5

    div-int/lit8 v1, v0, 0x2

    :cond_5
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo:Landroid/graphics/drawable/InsetDrawable;

    const/4 v3, 0x1

    if-eqz v0, :cond_6

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iget-object v4, p0, Lcom/google/android/material/chip/Chip;->OooOo:Landroid/graphics/drawable/InsetDrawable;

    invoke-virtual {v4, v0}, Landroid/graphics/drawable/InsetDrawable;->getPadding(Landroid/graphics/Rect;)Z

    iget v4, v0, Landroid/graphics/Rect;->top:I

    if-ne v4, v1, :cond_6

    iget v4, v0, Landroid/graphics/Rect;->bottom:I

    if-ne v4, v1, :cond_6

    iget v4, v0, Landroid/graphics/Rect;->left:I

    if-ne v4, v2, :cond_6

    iget v0, v0, Landroid/graphics/Rect;->right:I

    if-ne v0, v2, :cond_6

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOooo()V

    return v3

    :cond_6
    invoke-virtual {p0}, Landroid/widget/TextView;->getMinHeight()I

    move-result v0

    if-eq v0, p1, :cond_7

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setMinHeight(I)V

    :cond_7
    invoke-virtual {p0}, Landroid/widget/TextView;->getMinWidth()I

    move-result v0

    if-eq v0, p1, :cond_8

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setMinWidth(I)V

    :cond_8
    invoke-virtual {p0, v2, v1, v2, v1}, Lcom/google/android/material/chip/Chip;->OooOOo0(IIII)V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOooo()V

    return v3
.end method

.method public final OooOOO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O0O0()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final OooOOO0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->getBackgroundDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->OooOo:Landroid/graphics/drawable/InsetDrawable;

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->OooOo:Landroid/graphics/drawable/InsetDrawable;

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    :cond_0
    return-void
.end method

.method public final OooOOOO(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->o0OoOoOo:[I

    sget v4, Lcom/google/android/material/chip/Chip;->OoooO00:I

    const/4 v6, 0x0

    new-array v5, v6, [I

    move-object v0, p1

    move-object v1, p2

    move v3, p3

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/ninja/engine/ak$OooOOOO;->o0O0OO0O:I

    invoke-virtual {p1, p2, v6}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lcom/google/android/material/chip/Chip;->Oooo00O:Z

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    const/16 p3, 0x30

    invoke-static {p2, p3}, Lcom/ninja/engine/qH;->OooO(Landroid/content/Context;I)F

    move-result p2

    float-to-double p2, p2

    invoke-static {p2, p3}, Ljava/lang/Math;->ceil(D)D

    move-result-wide p2

    double-to-float p2, p2

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->o0O00o:I

    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    float-to-double p2, p2

    invoke-static {p2, p3}, Ljava/lang/Math;->ceil(D)D

    move-result-wide p2

    double-to-int p2, p2

    iput p2, p0, Lcom/google/android/material/chip/Chip;->Oooo0:I

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public final OooOOOo()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/material/chip/Chip$OooO0O0;

    invoke-direct {v0, p0}, Lcom/google/android/material/chip/Chip$OooO0O0;-><init>(Lcom/google/android/material/chip/Chip;)V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    return-void
.end method

.method public OooOOo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->oooo00o()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final OooOOo0(IIII)V
    .locals 7

    .line 1
    new-instance v6, Landroid/graphics/drawable/InsetDrawable;

    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    move-object v0, v6

    move v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    invoke-direct/range {v0 .. v5}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    iput-object v6, p0, Lcom/google/android/material/chip/Chip;->OooOo:Landroid/graphics/drawable/InsetDrawable;

    return-void
.end method

.method public OooOOoo()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOo00()Z

    move-result v0

    return v0
.end method

.method public OooOo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000o0oO()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOo0()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOo0O()Z

    move-result v0

    return v0
.end method

.method public OooOo00()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000o0O()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOo0O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000o0Oo()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOo0o()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOo()Z

    move-result v0

    return v0
.end method

.method public OooOoO()Z
    .locals 3
    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/view/View;->playSoundEffect(I)V

    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->OooOoO:Landroid/view/View$OnClickListener;

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    invoke-interface {v1, p0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    const/4 v0, 0x1

    :cond_0
    iget-boolean v1, p0, Lcom/google/android/material/chip/Chip;->Oooo0o0:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->Oooo0OO:Lcom/google/android/material/chip/Chip$OooO0OO;

    invoke-virtual {v1, v2, v2}, Lcom/ninja/engine/oOoOoO;->OoooOo0(II)Z

    :cond_1
    return v0
.end method

.method public final synthetic OooOoO0(Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOoo0:Lcom/ninja/engine/F1$OooO00o;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0, p2}, Lcom/ninja/engine/F1$OooO00o;->OooO00o(Ljava/lang/Object;Z)V

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOoOO:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2}, Landroid/widget/CompoundButton$OnCheckedChangeListener;->onCheckedChanged(Landroid/widget/CompoundButton;Z)V

    :cond_1
    return-void
.end method

.method public final OooOoOO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo:Landroid/graphics/drawable/InsetDrawable;

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo:Landroid/graphics/drawable/InsetDrawable;

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setMinWidth(I)V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->getChipMinHeight()F

    move-result v0

    float-to-int v0, v0

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setMinHeight(I)V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOooo()V

    :cond_0
    return-void
.end method

.method public final OooOoo(Lcom/google/android/material/chip/OooO00o;)V
    .locals 1
    .param p1    # Lcom/google/android/material/chip/OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/google/android/material/chip/OooO00o;->o00OO00O(Lcom/google/android/material/chip/OooO00o$OooO00o;)V

    :cond_0
    return-void
.end method

.method public OooOoo0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->Oooo00O:Z

    return v0
.end method

.method public final OooOooO()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOOO()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOo()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOoO:Landroid/view/View$OnClickListener;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0OO:Lcom/google/android/material/chip/Chip$OooO0OO;

    invoke-static {p0, v0}, Lcom/ninja/engine/jG;->o000OOO(Landroid/view/View;Lcom/ninja/engine/OoooOOo;)V

    const/4 v0, 0x1

    :goto_0
    iput-boolean v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0o0:Z

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    invoke-static {p0, v0}, Lcom/ninja/engine/jG;->o000OOO(Landroid/view/View;Lcom/ninja/engine/OoooOOo;)V

    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    return-void
.end method

.method public final OooOooo()V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/ninja/engine/sn;->OooO00o:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Oooo000()V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/google/android/material/chip/OooO00o;->o00OOooO(Z)V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->getBackgroundDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/ninja/engine/jG;->o000OoOo(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Oooo00O()V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOOO0()V

    :goto_0
    return-void
.end method

.method public final Oooo000()V
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/drawable/RippleDrawable;

    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {v1}, Lcom/google/android/material/chip/OooO00o;->o000OoOO()Landroid/content/res/ColorStateList;

    move-result-object v1

    invoke-static {v1}, Lcom/ninja/engine/sn;->OooO0o0(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList;

    move-result-object v1

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->getBackgroundDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v2

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    iput-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOoO0:Landroid/graphics/drawable/RippleDrawable;

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/google/android/material/chip/OooO00o;->o00OOooO(Z)V

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOoO0:Landroid/graphics/drawable/RippleDrawable;

    invoke-static {p0, v0}, Lcom/ninja/engine/jG;->o000OoOo(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Oooo00O()V

    return-void
.end method

.method public final Oooo00O()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O0o()F

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {v1}, Lcom/google/android/material/chip/OooO00o;->o000Oooo()F

    move-result v1

    add-float/2addr v0, v1

    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {v1}, Lcom/google/android/material/chip/OooO00o;->o0000O()F

    move-result v1

    add-float/2addr v0, v1

    float-to-int v0, v0

    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {v1}, Lcom/google/android/material/chip/OooO00o;->o000O00O()F

    move-result v1

    iget-object v2, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {v2}, Lcom/google/android/material/chip/OooO00o;->o000o000()F

    move-result v2

    add-float/2addr v1, v2

    iget-object v2, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {v2}, Lcom/google/android/material/chip/OooO00o;->o0000oO()F

    move-result v2

    add-float/2addr v1, v2

    float-to-int v1, v1

    iget-object v2, p0, Lcom/google/android/material/chip/Chip;->OooOo:Landroid/graphics/drawable/InsetDrawable;

    if-eqz v2, :cond_1

    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    iget-object v3, p0, Lcom/google/android/material/chip/Chip;->OooOo:Landroid/graphics/drawable/InsetDrawable;

    invoke-virtual {v3, v2}, Landroid/graphics/drawable/InsetDrawable;->getPadding(Landroid/graphics/Rect;)Z

    iget v3, v2, Landroid/graphics/Rect;->left:I

    add-int/2addr v1, v3

    iget v2, v2, Landroid/graphics/Rect;->right:I

    add-int/2addr v0, v2

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v3

    invoke-static {p0, v1, v2, v0, v3}, Lcom/ninja/engine/jG;->o000ooO(Landroid/view/View;IIII)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final Oooo00o()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getState()[I

    move-result-object v1

    iput-object v1, v0, Landroid/text/TextPaint;->drawableState:[I

    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/chip/Chip;->getTextAppearance()Lcom/ninja/engine/py;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    iget-object v3, p0, Lcom/google/android/material/chip/Chip;->Oooo0oo:Lcom/ninja/engine/ry;

    invoke-virtual {v1, v2, v0, v3}, Lcom/ninja/engine/py;->OooOOO(Landroid/content/Context;Landroid/text/TextPaint;Lcom/ninja/engine/ry;)V

    :cond_1
    return-void
.end method

.method public dispatchHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 1
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0o0:Z

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->dispatchHoverEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0OO:Lcom/google/android/material/chip/Chip$OooO0OO;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOoOoO;->OooOo0O(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->dispatchHoverEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 2

    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0o0:Z

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0OO:Lcom/google/android/material/chip/Chip$OooO0OO;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOoOoO;->OooOo0o(Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0OO:Lcom/google/android/material/chip/Chip$OooO0OO;

    invoke-virtual {v0}, Lcom/ninja/engine/oOoOoO;->OooOoo0()I

    move-result v0

    const/high16 v1, -0x80000000

    if-eq v0, v1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public drawableStateChanged()V
    .locals 2

    invoke-super {p0}, Lcom/ninja/engine/o00Oo0Oo;->drawableStateChanged()V

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000o0o()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOO0O()[I

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/android/material/chip/OooO00o;->o00O0oo0([I)Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_1
    return-void
.end method

.method public getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0O0:Ljava/lang/CharSequence;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0O0:Ljava/lang/CharSequence;

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOOo()Z

    move-result v0

    const-string v1, "android.widget.Button"

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v2, v0, Lcom/ninja/engine/o0oo00oo;

    if-eqz v2, :cond_1

    check-cast v0, Lcom/ninja/engine/o0oo00oo;

    invoke-virtual {v0}, Lcom/ninja/engine/o0oo00oo;->OooOO0o()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "android.widget.RadioButton"

    return-object v0

    :cond_1
    return-object v1

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->isClickable()Z

    move-result v0

    if-eqz v0, :cond_3

    return-object v1

    :cond_3
    const-string v0, "android.view.View"

    return-object v0
.end method

.method public getBackgroundDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo:Landroid/graphics/drawable/InsetDrawable;

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    :cond_0
    return-object v0
.end method

.method public getCheckedIcon()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o0000ooO()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getCheckedIconTint()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000()Landroid/content/res/ColorStateList;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getChipBackgroundColor()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O000()Landroid/content/res/ColorStateList;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getChipCornerRadius()F
    .locals 2

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000OoO()F

    move-result v0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    move-result v1

    :cond_0
    return v1
.end method

.method public getChipDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    return-object v0
.end method

.method public getChipEndPadding()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O0o()F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getChipIcon()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000Ooo()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getChipIconSize()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O0O()F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getChipIconTint()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000Oo0()Landroid/content/res/ColorStateList;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getChipMinHeight()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O00()F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getChipStartPadding()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O00O()F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getChipStrokeColor()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O0()Landroid/content/res/ColorStateList;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getChipStrokeWidth()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O0Oo()F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getChipText()Ljava/lang/CharSequence;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public getCloseIcon()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O0O0()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getCloseIconContentDescription()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O0o0()Ljava/lang/CharSequence;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getCloseIconEndPadding()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O0oO()F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getCloseIconSize()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O0oo()F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getCloseIconStartPadding()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000O()F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getCloseIconTint()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o0OoO0o()Landroid/content/res/ColorStateList;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getEllipsize()Landroid/text/TextUtils$TruncateAt;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000OOoO()Landroid/text/TextUtils$TruncateAt;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getFocusedRect(Landroid/graphics/Rect;)V
    .locals 2
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0o0:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0OO:Lcom/google/android/material/chip/Chip$OooO0OO;

    invoke-virtual {v0}, Lcom/ninja/engine/oOoOoO;->OooOoo0()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0OO:Lcom/google/android/material/chip/Chip$OooO0OO;

    invoke-virtual {v0}, Lcom/ninja/engine/oOoOoO;->OooOo()I

    move-result v0

    if-ne v0, v1, :cond_1

    :cond_0
    invoke-direct {p0}, Lcom/google/android/material/chip/Chip;->getCloseIconTouchBoundsInt()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    goto :goto_0

    :cond_1
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->getFocusedRect(Landroid/graphics/Rect;)V

    :goto_0
    return-void
.end method

.method public getHideMotionSpec()Lcom/ninja/engine/s7;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000Oo00()Lcom/ninja/engine/s7;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public getIconEndPadding()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000Oo0O()F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getIconStartPadding()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000Oo0o()F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getRippleColor()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000OoOO()Landroid/content/res/ColorStateList;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getShapeAppearanceModel()Lcom/ninja/engine/Iq;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/j5;->getShapeAppearanceModel()Lcom/ninja/engine/Iq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getShowMotionSpec()Lcom/ninja/engine/s7;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000OoOo()Lcom/ninja/engine/s7;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public getTextEndPadding()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000Oooo()F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public getTextStartPadding()F
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o000o000()F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, Landroid/widget/CheckBox;->onAttachedToWindow()V

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-static {p0, v0}, Lcom/ninja/engine/k5;->OooO0o(Landroid/view/View;Lcom/ninja/engine/j5;)V

    return-void
.end method

.method public onCreateDrawableState(I)[I
    .locals 1

    add-int/lit8 p1, p1, 0x2

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->onCreateDrawableState(I)[I

    move-result-object p1

    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/google/android/material/chip/Chip;->OoooOO0:[I

    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOOo()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lcom/google/android/material/chip/Chip;->o000oOoO:[I

    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    :cond_1
    return-object p1
.end method

.method public onFocusChanged(ZILandroid/graphics/Rect;)V
    .locals 1

    invoke-super {p0, p1, p2, p3}, Landroid/widget/CheckBox;->onFocusChanged(ZILandroid/graphics/Rect;)V

    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0o0:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->Oooo0OO:Lcom/google/android/material/chip/Chip$OooO0OO;

    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/oOoOoO;->Oooo0o(ZILandroid/graphics/Rect;)V

    :cond_0
    return-void
.end method

.method public onHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 3
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x7

    if-eq v0, v1, :cond_1

    const/16 v1, 0xa

    if-eq v0, v1, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-direct {p0, v0}, Lcom/google/android/material/chip/Chip;->setCloseIconHovered(Z)V

    goto :goto_1

    :cond_1
    invoke-direct {p0}, Lcom/google/android/material/chip/Chip;->getCloseIconTouchBounds()Landroid/graphics/RectF;

    move-result-object v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    invoke-virtual {v0, v1, v2}, Landroid/graphics/RectF;->contains(FF)Z

    move-result v0

    goto :goto_0

    :goto_1
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->onHoverEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 8
    .param p1    # Landroid/view/accessibility/AccessibilityNodeInfo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->getAccessibilityClassName()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOOo()Z

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    invoke-virtual {p0}, Landroid/view/View;->isClickable()Z

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v0, v0, Lcom/ninja/engine/o0oo00oo;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/o0oo00oo;

    invoke-static {p1}, Lcom/ninja/engine/o0000OOO;->o000oooO(Landroid/view/accessibility/AccessibilityNodeInfo;)Lcom/ninja/engine/o0000OOO;

    move-result-object p1

    invoke-virtual {v0}, Lcom/ninja/engine/o0oo00oo;->OooO0OO()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0oo00oo;->OooO(Landroid/view/View;)I

    move-result v1

    move v4, v1

    goto :goto_0

    :cond_0
    const/4 v1, -0x1

    const/4 v4, -0x1

    :goto_0
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo00OOO0;->OooO0O0(Landroid/view/View;)I

    move-result v2

    const/4 v6, 0x0

    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result v7

    const/4 v3, 0x1

    const/4 v5, 0x1

    invoke-static/range {v2 .. v7}, Lcom/ninja/engine/o0000OOO$OooO0oO;->OooOO0(IIIIZZ)Lcom/ninja/engine/o0000OOO$OooO0oO;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o0000ooO(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public onResolvePointerIcon(Landroid/view/MotionEvent;I)Landroid/view/PointerIcon;
    .locals 3
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Landroid/annotation/TargetApi;
        value = 0x18
    .end annotation

    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    invoke-direct {p0}, Lcom/google/android/material/chip/Chip;->getCloseIconTouchBounds()Landroid/graphics/RectF;

    move-result-object v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    invoke-virtual {v0, v1, v2}, Landroid/graphics/RectF;->contains(FF)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const/16 p2, 0x3ea

    invoke-static {p1, p2}, Lcom/ninja/engine/o0oo00o;->OooO00o(Landroid/content/Context;I)Landroid/view/PointerIcon;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-super {p0, p1, p2}, Landroid/widget/CheckBox;->onResolvePointerIcon(Landroid/view/MotionEvent;I)Landroid/view/PointerIcon;

    move-result-object p1

    return-object p1
.end method

.method public onRtlPropertiesChanged(I)V
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0x11
    .end annotation

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->onRtlPropertiesChanged(I)V

    iget v0, p0, Lcom/google/android/material/chip/Chip;->Oooo00o:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/google/android/material/chip/Chip;->Oooo00o:I

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Oooo00O()V

    :cond_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    invoke-direct {p0}, Lcom/google/android/material/chip/Chip;->getCloseIconTouchBounds()Landroid/graphics/RectF;

    move-result-object v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v3

    invoke-virtual {v1, v2, v3}, Landroid/graphics/RectF;->contains(FF)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v0, :cond_4

    if-eq v0, v2, :cond_2

    const/4 v4, 0x2

    if-eq v0, v4, :cond_0

    const/4 v1, 0x3

    if-eq v0, v1, :cond_3

    goto :goto_2

    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->OooOooO:Z

    if-eqz v0, :cond_5

    if-nez v1, :cond_1

    invoke-direct {p0, v3}, Lcom/google/android/material/chip/Chip;->setCloseIconPressed(Z)V

    :cond_1
    :goto_0
    const/4 v0, 0x1

    goto :goto_3

    :cond_2
    iget-boolean v0, p0, Lcom/google/android/material/chip/Chip;->OooOooO:Z

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOoO()Z

    const/4 v0, 0x1

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    :goto_1
    invoke-direct {p0, v3}, Lcom/google/android/material/chip/Chip;->setCloseIconPressed(Z)V

    goto :goto_3

    :cond_4
    if-eqz v1, :cond_5

    invoke-direct {p0, v2}, Lcom/google/android/material/chip/Chip;->setCloseIconPressed(Z)V

    goto :goto_0

    :cond_5
    :goto_2
    const/4 v0, 0x0

    :goto_3
    if-nez v0, :cond_7

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    if-eqz p1, :cond_6

    goto :goto_4

    :cond_6
    const/4 v2, 0x0

    :cond_7
    :goto_4
    return v2
.end method

.method public setAccessibilityClassName(Ljava/lang/CharSequence;)V
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iput-object p1, p0, Lcom/google/android/material/chip/Chip;->Oooo0O0:Ljava/lang/CharSequence;

    return-void
.end method

.method public setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->getBackgroundDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eq p1, v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOoO0:Landroid/graphics/drawable/RippleDrawable;

    if-eq p1, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :goto_0
    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 0

    return-void
.end method

.method public setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->getBackgroundDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eq p1, v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOoO0:Landroid/graphics/drawable/RippleDrawable;

    if-eq p1, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/o00Oo0Oo;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    :goto_0
    return-void
.end method

.method public setBackgroundResource(I)V
    .locals 0

    return-void
.end method

.method public setBackgroundTintList(Landroid/content/res/ColorStateList;)V
    .locals 0
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    return-void
.end method

.method public setBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 0
    .param p1    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    return-void
.end method

.method public setCheckable(Z)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o000ooO0(Z)V

    :cond_0
    return-void
.end method

.method public setCheckableResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0OOooO;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o000ooO(I)V

    :cond_0
    return-void
.end method

.method public setChecked(Z)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-nez v0, :cond_0

    iput-boolean p1, p0, Lcom/google/android/material/chip/Chip;->OooOoo:Z

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->oooo00o()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setChecked(Z)V

    :cond_1
    :goto_0
    return-void
.end method

.method public setCheckedIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o000ooOO(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    return-void
.end method

.method public setCheckedIconEnabled(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->setCheckedIconVisible(Z)V

    return-void
.end method

.method public setCheckedIconEnabledResource(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0OOooO;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->setCheckedIconVisible(I)V

    return-void
.end method

.method public setCheckedIconResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o000oooO(I)V

    :cond_0
    return-void
.end method

.method public setCheckedIconTint(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o000oooo(Landroid/content/res/ColorStateList;)V

    :cond_0
    return-void
.end method

.method public setCheckedIconTintResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOOoo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00(I)V

    :cond_0
    return-void
.end method

.method public setCheckedIconVisible(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0OOooO;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0000(I)V

    :cond_0
    return-void
.end method

.method public setCheckedIconVisible(Z)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o0O0ooO(Z)V

    :cond_0
    return-void
.end method

.method public setChipBackgroundColor(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00oOoo(Landroid/content/res/ColorStateList;)V

    :cond_0
    return-void
.end method

.method public setChipBackgroundColorResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOOoo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O000(I)V

    :cond_0
    return-void
.end method

.method public setChipCornerRadius(F)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O000o(F)V

    :cond_0
    return-void
.end method

.method public setChipCornerRadiusResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O00(I)V

    :cond_0
    return-void
.end method

.method public setChipDrawable(Lcom/google/android/material/chip/OooO00o;)V
    .locals 1
    .param p1    # Lcom/google/android/material/chip/OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eq v0, p1, :cond_0

    invoke-virtual {p0, v0}, Lcom/google/android/material/chip/Chip;->OooOoo(Lcom/google/android/material/chip/OooO00o;)V

    iput-object p1, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/google/android/material/chip/OooO00o;->o00OO(Z)V

    iget-object p1, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->OooOO0(Lcom/google/android/material/chip/OooO00o;)V

    iget p1, p0, Lcom/google/android/material/chip/Chip;->Oooo0:I

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->OooOO0o(I)Z

    :cond_0
    return-void
.end method

.method public setChipEndPadding(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O00O(F)V

    :cond_0
    return-void
.end method

.method public setChipEndPaddingResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->oOO00O(I)V

    :cond_0
    return-void
.end method

.method public setChipIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O00OO(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    return-void
.end method

.method public setChipIconEnabled(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->setChipIconVisible(Z)V

    return-void
.end method

.method public setChipIconEnabledResource(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0OOooO;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->setChipIconVisible(I)V

    return-void
.end method

.method public setChipIconResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O00o(I)V

    :cond_0
    return-void
.end method

.method public setChipIconSize(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O00oO(F)V

    :cond_0
    return-void
.end method

.method public setChipIconSizeResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->oo00o(I)V

    :cond_0
    return-void
.end method

.method public setChipIconTint(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0(Landroid/content/res/ColorStateList;)V

    :cond_0
    return-void
.end method

.method public setChipIconTintResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOOoo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0O00(I)V

    :cond_0
    return-void
.end method

.method public setChipIconVisible(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0OOooO;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0O0(I)V

    :cond_0
    return-void
.end method

.method public setChipIconVisible(Z)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0O0O(Z)V

    :cond_0
    return-void
.end method

.method public setChipMinHeight(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0O0o(F)V

    :cond_0
    return-void
.end method

.method public setChipMinHeightResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0OO0(I)V

    :cond_0
    return-void
.end method

.method public setChipStartPadding(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->oo0o0O0(F)V

    :cond_0
    return-void
.end method

.method public setChipStartPaddingResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0OO(I)V

    :cond_0
    return-void
.end method

.method public setChipStrokeColor(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0OOO(Landroid/content/res/ColorStateList;)V

    :cond_0
    return-void
.end method

.method public setChipStrokeColorResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOOoo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0OOo(I)V

    :cond_0
    return-void
.end method

.method public setChipStrokeWidth(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0Oo0(F)V

    :cond_0
    return-void
.end method

.method public setChipStrokeWidthResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->oo0oOO0(I)V

    :cond_0
    return-void
.end method

.method public setChipText(Ljava/lang/CharSequence;)V
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setChipTextResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setCloseIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0OoO(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOooO()V

    return-void
.end method

.method public setCloseIconContentDescription(Ljava/lang/CharSequence;)V
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0Ooo(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public setCloseIconEnabled(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->setCloseIconVisible(Z)V

    return-void
.end method

.method public setCloseIconEnabledResource(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0OOooO;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->setCloseIconVisible(I)V

    return-void
.end method

.method public setCloseIconEndPadding(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0o0(F)V

    :cond_0
    return-void
.end method

.method public setCloseIconEndPaddingResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0o0O(I)V

    :cond_0
    return-void
.end method

.method public setCloseIconResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0o0o(I)V

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOooO()V

    return-void
.end method

.method public setCloseIconSize(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0o(F)V

    :cond_0
    return-void
.end method

.method public setCloseIconSizeResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0oO(I)V

    :cond_0
    return-void
.end method

.method public setCloseIconStartPadding(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0oOO(F)V

    :cond_0
    return-void
.end method

.method public setCloseIconStartPaddingResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0oOo(I)V

    :cond_0
    return-void
.end method

.method public setCloseIconTint(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0oo(Landroid/content/res/ColorStateList;)V

    :cond_0
    return-void
.end method

.method public setCloseIconTintResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOOoo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00O0ooo(I)V

    :cond_0
    return-void
.end method

.method public setCloseIconVisible(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0OOooO;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->setCloseIconVisible(Z)V

    return-void
.end method

.method public setCloseIconVisible(Z)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OO000(Z)V

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOooO()V

    return-void
.end method

.method public setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    if-nez p1, :cond_1

    if-nez p3, :cond_0

    invoke-super {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o00Oo0Oo;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set end drawable using R.attr#closeIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set start drawable using R.attr#chipIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x11
    .end annotation

    if-nez p1, :cond_1

    if-nez p3, :cond_0

    invoke-super {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o00Oo0Oo;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set end drawable using R.attr#closeIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set start drawable using R.attr#chipIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setCompoundDrawablesRelativeWithIntrinsicBounds(IIII)V
    .locals 0

    .line 1
    if-nez p1, :cond_1

    if-nez p3, :cond_0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/CheckBox;->setCompoundDrawablesRelativeWithIntrinsicBounds(IIII)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set end drawable using R.attr#closeIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set start drawable using R.attr#chipIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    if-nez p1, :cond_1

    if-nez p3, :cond_0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/CheckBox;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set end drawable using R.attr#closeIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set start drawable using R.attr#chipIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setCompoundDrawablesWithIntrinsicBounds(IIII)V
    .locals 0

    .line 1
    if-nez p1, :cond_1

    if-nez p3, :cond_0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/CheckBox;->setCompoundDrawablesWithIntrinsicBounds(IIII)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set end drawable using R.attr#closeIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set start drawable using R.attr#chipIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    if-nez p1, :cond_1

    if-nez p3, :cond_0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/CheckBox;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set right drawable using R.attr#closeIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Please set left drawable using R.attr#chipIcon."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setElevation(F)V
    .locals 1
    .annotation build Lcom/ninja/engine/am;
        value = 0x15
    .end annotation

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setElevation(F)V

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->o00Ooo(F)V

    :cond_0
    return-void
.end method

.method public setEllipsize(Landroid/text/TextUtils$TruncateAt;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-nez v0, :cond_0

    return-void

    :cond_0
    sget-object v0, Landroid/text/TextUtils$TruncateAt;->MARQUEE:Landroid/text/TextUtils$TruncateAt;

    if-eq p1, v0, :cond_2

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OO00o(Landroid/text/TextUtils$TruncateAt;)V

    :cond_1
    return-void

    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Text within a chip are not allowed to scroll."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setEnsureMinTouchTargetSize(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/google/android/material/chip/Chip;->Oooo00O:Z

    iget p1, p0, Lcom/google/android/material/chip/Chip;->Oooo0:I

    invoke-virtual {p0, p1}, Lcom/google/android/material/chip/Chip;->OooOO0o(I)Z

    return-void
.end method

.method public setGravity(I)V
    .locals 1

    const v0, 0x800013

    if-eq p1, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setGravity(I)V

    :goto_0
    return-void
.end method

.method public setHideMotionSpec(Lcom/ninja/engine/s7;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/s7;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OO0(Lcom/ninja/engine/s7;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setHideMotionSpecResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00OO000;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OO0O0(I)V

    :cond_0
    return-void
.end method

.method public setIconEndPadding(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OO0O(F)V

    :cond_0
    return-void
.end method

.method public setIconEndPaddingResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OO0OO(I)V

    :cond_0
    return-void
.end method

.method public setIconStartPadding(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OO0o0(F)V

    :cond_0
    return-void
.end method

.method public setIconStartPaddingResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OO0o(I)V

    :cond_0
    return-void
.end method

.method public setInternalOnCheckedChangeListener(Lcom/ninja/engine/F1$OooO00o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/F1$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/F1$OooO00o<",
            "Lcom/google/android/material/chip/Chip;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/google/android/material/chip/Chip;->OooOoo0:Lcom/ninja/engine/F1$OooO00o;

    .line 2
    .line 3
    return-void
.end method

.method public setLayoutDirection(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setLayoutDirection(I)V

    return-void
.end method

.method public setLines(I)V
    .locals 1

    const/4 v0, 0x1

    if-gt p1, v0, :cond_0

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setLines(I)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Chip does not support multi-line text"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setMaxLines(I)V
    .locals 1

    const/4 v0, 0x1

    if-gt p1, v0, :cond_0

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setMaxLines(I)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Chip does not support multi-line text"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setMaxWidth(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setMaxWidth(I)V

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OO0oO(I)V

    :cond_0
    return-void
.end method

.method public setMinLines(I)V
    .locals 1

    const/4 v0, 0x1

    if-gt p1, v0, :cond_0

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setMinLines(I)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Chip does not support multi-line text"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V
    .locals 0
    .param p1    # Landroid/widget/CompoundButton$OnCheckedChangeListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iput-object p1, p0, Lcom/google/android/material/chip/Chip;->OooOoOO:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    return-void
.end method

.method public setOnCloseIconClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/chip/Chip;->OooOoO:Landroid/view/View$OnClickListener;

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->OooOooO()V

    return-void
.end method

.method public setRippleColor(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OO0oo(Landroid/content/res/ColorStateList;)V

    :cond_0
    iget-object p1, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {p1}, Lcom/google/android/material/chip/OooO00o;->o000o00O()Z

    move-result p1

    if-nez p1, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Oooo000()V

    :cond_1
    return-void
.end method

.method public setRippleColorResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOOoo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->oo0O(I)V

    iget-object p1, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    invoke-virtual {p1}, Lcom/google/android/material/chip/OooO00o;->o000o00O()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Oooo000()V

    :cond_0
    return-void
.end method

.method public setShapeAppearanceModel(Lcom/ninja/engine/Iq;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/j5;->setShapeAppearanceModel(Lcom/ninja/engine/Iq;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setShowMotionSpec(Lcom/ninja/engine/s7;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/s7;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OOO00(Lcom/ninja/engine/s7;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setShowMotionSpecResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00OO000;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OOO0(I)V

    :cond_0
    return-void
.end method

.method public setSingleLine(Z)V
    .locals 1

    if-eqz p1, :cond_0

    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setSingleLine(Z)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Chip does not support multi-line text"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-nez v0, :cond_0

    return-void

    :cond_0
    if-nez p1, :cond_1

    const-string p1, ""

    :cond_1
    invoke-virtual {v0}, Lcom/google/android/material/chip/OooO00o;->o00OOooo()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    goto :goto_0

    :cond_2
    move-object v0, p1

    :goto_0
    invoke-super {p0, v0, p2}, Landroid/widget/CheckBox;->setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V

    iget-object p2, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz p2, :cond_3

    invoke-virtual {p2, p1}, Lcom/google/android/material/chip/OooO00o;->o00OOO0O(Ljava/lang/CharSequence;)V

    :cond_3
    return-void
.end method

.method public setTextAppearance(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/CheckBox;->setTextAppearance(I)V

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OOO(I)V

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Oooo00o()V

    return-void
.end method

.method public setTextAppearance(Landroid/content/Context;I)V
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Landroid/widget/CheckBox;->setTextAppearance(Landroid/content/Context;I)V

    iget-object p1, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz p1, :cond_0

    invoke-virtual {p1, p2}, Lcom/google/android/material/chip/OooO00o;->o00OOO(I)V

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Oooo00o()V

    return-void
.end method

.method public setTextAppearance(Lcom/ninja/engine/py;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/py;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o0o0Oo(Lcom/ninja/engine/py;)V

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Oooo00o()V

    return-void
.end method

.method public setTextAppearanceResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lcom/google/android/material/chip/Chip;->setTextAppearance(Landroid/content/Context;I)V

    return-void
.end method

.method public setTextEndPadding(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OOOOo(F)V

    :cond_0
    return-void
.end method

.method public setTextEndPaddingResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->oOooo0o(I)V

    :cond_0
    return-void
.end method

.method public setTextSize(IF)V
    .locals 2

    invoke-super {p0, p1, p2}, Landroid/widget/CheckBox;->setTextSize(IF)V

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    invoke-static {p1, p2, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result p1

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OOOo(F)V

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/chip/Chip;->Oooo00o()V

    return-void
.end method

.method public setTextStartPadding(F)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OOOoO(F)V

    :cond_0
    return-void
.end method

.method public setTextStartPaddingResource(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/google/android/material/chip/Chip;->OooOo0o:Lcom/google/android/material/chip/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/google/android/material/chip/OooO00o;->o00OOoo(I)V

    :cond_0
    return-void
.end method
