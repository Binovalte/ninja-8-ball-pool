.class public Lcom/ninja/engine/j1;
.super Landroidx/appcompat/app/OooO00o$OooO00o;
.source "SourceFile"


# static fields
.field public static final OooO0o:I
    .annotation build Lcom/ninja/engine/ww;
    .end annotation
.end field

.field public static final OooO0o0:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field

.field public static final OooO0oO:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field


# instance fields
.field public OooO0OO:Landroid/graphics/drawable/Drawable;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0Oo:Landroid/graphics/Rect;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->Oooo:I

    .line 2
    .line 3
    sput v0, Lcom/ninja/engine/j1;->OooO0o0:I

    .line 4
    .line 5
    sget v0, Lcom/ninja/engine/ak$OooOOO;->o00o0OOo:I

    .line 6
    .line 7
    sput v0, Lcom/ninja/engine/j1;->OooO0o:I

    .line 8
    .line 9
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0o00o0O:I

    .line 10
    .line 11
    sput v0, Lcom/ninja/engine/j1;->OooO0oO:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/j1;-><init>(Landroid/content/Context;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-static {p1}, Lcom/ninja/engine/j1;->Oooo(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v0

    invoke-static {p1, p2}, Lcom/ninja/engine/j1;->OoooO0O(Landroid/content/Context;I)I

    move-result p1

    invoke-direct {p0, v0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;-><init>(Landroid/content/Context;I)V

    invoke-virtual {p0}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0O0()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p2

    sget v0, Lcom/ninja/engine/j1;->OooO0o0:I

    sget v1, Lcom/ninja/engine/j1;->OooO0o:I

    invoke-static {p1, v0, v1}, Lcom/ninja/engine/M1;->OooO00o(Landroid/content/Context;II)Landroid/graphics/Rect;

    move-result-object v2

    iput-object v2, p0, Lcom/ninja/engine/j1;->OooO0Oo:Landroid/graphics/Rect;

    sget v2, Lcom/ninja/engine/ak$OooO0OO;->o00OoOO:I

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v3

    invoke-static {p1, v2, v3}, Lcom/ninja/engine/H1;->OooO0OO(Landroid/content/Context;ILjava/lang/String;)I

    move-result v2

    sget-object v3, Lcom/ninja/engine/ak$OooOOOO;->ooooO0oo:[I

    const/4 v4, 0x0

    invoke-virtual {p1, v4, v3, v0, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v3

    sget v5, Lcom/ninja/engine/ak$OooOOOO;->oOO0:I

    invoke-virtual {v3, v5, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v2

    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    new-instance v3, Lcom/ninja/engine/j5;

    invoke-direct {v3, p1, v4, v0, v1}, Lcom/ninja/engine/j5;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    invoke-virtual {v3, p1}, Lcom/ninja/engine/j5;->OoooOoo(Landroid/content/Context;)V

    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {v3, p1}, Lcom/ninja/engine/j5;->o00o0O(Landroid/content/res/ColorStateList;)V

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1c

    if-lt p1, v0, :cond_0

    new-instance p1, Landroid/util/TypedValue;

    invoke-direct {p1}, Landroid/util/TypedValue;-><init>()V

    const v0, 0x1010571

    const/4 v1, 0x1

    invoke-virtual {p2, v0, p1, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    invoke-virtual {p0}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0O0()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/util/TypedValue;->getDimension(Landroid/util/DisplayMetrics;)F

    move-result p2

    iget p1, p1, Landroid/util/TypedValue;->type:I

    const/4 v0, 0x5

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    cmpl-float p1, p2, p1

    if-ltz p1, :cond_0

    invoke-virtual {v3, p2}, Lcom/ninja/engine/j5;->ooOO(F)V

    :cond_0
    iput-object v3, p0, Lcom/ninja/engine/j1;->OooO0OO:Landroid/graphics/drawable/Drawable;

    return-void
.end method

.method public static Oooo(Landroid/content/Context;)Landroid/content/Context;
    .locals 4
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/j1;->OoooO0(Landroid/content/Context;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget v1, Lcom/ninja/engine/j1;->OooO0o0:I

    .line 6
    .line 7
    sget v2, Lcom/ninja/engine/j1;->OooO0o:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-static {p0, v3, v1, v2}, Lcom/ninja/engine/s5;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance v1, Lcom/ninja/engine/oOo00OOo;

    .line 18
    .line 19
    invoke-direct {v1, p0, v0}, Lcom/ninja/engine/oOo00OOo;-><init>(Landroid/content/Context;I)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method

.method public static OoooO0(Landroid/content/Context;)I
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Lcom/ninja/engine/j1;->OooO0oO:I

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/m1;->OooO00o(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    iget p0, p0, Landroid/util/TypedValue;->data:I

    .line 12
    .line 13
    return p0
.end method

.method public static OoooO0O(Landroid/content/Context;I)I
    .locals 0
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/j1;->OoooO0(Landroid/content/Context;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    :cond_0
    return p1
.end method


# virtual methods
.method public bridge synthetic OooO(I)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->OooooOO(I)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooO00o()Landroidx/appcompat/app/OooO00o;
    .locals 5
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o()Landroidx/appcompat/app/OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-object v3, p0, Lcom/ninja/engine/j1;->OooO0OO:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    instance-of v4, v3, Lcom/ninja/engine/j5;

    .line 16
    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    check-cast v3, Lcom/ninja/engine/j5;

    .line 20
    .line 21
    invoke-static {v2}, Lcom/ninja/engine/jG;->OoooO(Landroid/view/View;)F

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    invoke-virtual {v3, v4}, Lcom/ninja/engine/j5;->o00Ooo(F)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v3, p0, Lcom/ninja/engine/j1;->OooO0OO:Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    iget-object v4, p0, Lcom/ninja/engine/j1;->OooO0Oo:Landroid/graphics/Rect;

    .line 31
    .line 32
    invoke-static {v3, v4}, Lcom/ninja/engine/M1;->OooO0O0(Landroid/graphics/drawable/Drawable;Landroid/graphics/Rect;)Landroid/graphics/drawable/InsetDrawable;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v1, v3}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 37
    .line 38
    .line 39
    new-instance v1, Lcom/ninja/engine/ooOoO0oo;

    .line 40
    .line 41
    iget-object v3, p0, Lcom/ninja/engine/j1;->OooO0Oo:Landroid/graphics/Rect;

    .line 42
    .line 43
    invoke-direct {v1, v0, v3}, Lcom/ninja/engine/ooOoO0oo;-><init>(Landroid/app/Dialog;Landroid/graphics/Rect;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 47
    .line 48
    .line 49
    return-object v0
.end method

.method public bridge synthetic OooO0OO(Landroid/widget/ListAdapter;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/widget/ListAdapter;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/j1;->OoooO(Landroid/widget/ListAdapter;Landroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0Oo(Z)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->OoooOoO(Z)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0o(Landroid/view/View;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->Ooooo00(Landroid/view/View;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0o0(Landroid/database/Cursor;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/database/Cursor;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/j1;->OoooOoo(Landroid/database/Cursor;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0oO(I)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->Ooooo0o(I)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0oo(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->OooooO0(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOO0O(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00oooo;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/j1;->OooooOo(ILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOO0o([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # [Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/j1;->Oooooo0([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOOO(Ljava/lang/CharSequence;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->OoooooO(Ljava/lang/CharSequence;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOOO0(I)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->Oooooo(I)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOOOO(I[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00oooo;
        .end annotation
    .end param
    .param p2    # [Z
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/content/DialogInterface$OnMultiChoiceClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/j1;->Ooooooo(I[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOOOo(Landroid/database/Cursor;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/database/Cursor;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/content/DialogInterface$OnMultiChoiceClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/j1;->o0OoOo0(Landroid/database/Cursor;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOOo(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/j1;->o00O0O(ILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOOo0([Ljava/lang/CharSequence;[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # [Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # [Z
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/content/DialogInterface$OnMultiChoiceClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/j1;->ooOO([Ljava/lang/CharSequence;[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOOoo(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/j1;->o00Oo0(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOo(Landroid/content/DialogInterface$OnCancelListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/content/DialogInterface$OnCancelListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->o00oO0o(Landroid/content/DialogInterface$OnCancelListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOo0(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/j1;->o00o0O(ILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOo00(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->o00Ooo(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOo0O(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/j1;->o00ooo(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOo0o(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->oo000o(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOoO(Landroid/widget/AdapterView$OnItemSelectedListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/widget/AdapterView$OnItemSelectedListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->o0ooOO0(Landroid/widget/AdapterView$OnItemSelectedListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOoO0(Landroid/content/DialogInterface$OnDismissListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/content/DialogInterface$OnDismissListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->o00oO0O(Landroid/content/DialogInterface$OnDismissListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOoOO(Landroid/content/DialogInterface$OnKeyListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/content/DialogInterface$OnKeyListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->o0ooOOo(Landroid/content/DialogInterface$OnKeyListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOoo(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/j1;->o0OOO0o(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOoo0(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/j1;->o0ooOoO(ILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOooO(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->o0Oo0oo(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo0([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # [Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/j1;->o000OOo([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo000(IILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00oooo;
        .end annotation
    .end param
    .param p3    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/j1;->o0OO00O(IILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo00O(Landroid/database/Cursor;ILjava/lang/String;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/database/Cursor;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/j1;->oo0o0Oo(Landroid/database/Cursor;ILjava/lang/String;Landroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo00o(Landroid/widget/ListAdapter;ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/widget/ListAdapter;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/j1;->o0O0O00(Landroid/widget/ListAdapter;ILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo0O0(I)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->o000000(I)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo0OO(Ljava/lang/CharSequence;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->o000000O(Ljava/lang/CharSequence;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo0o(Landroid/view/View;)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->o00000(Landroid/view/View;)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo0o0(I)Landroidx/appcompat/app/OooO00o$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/j1;->o000000o(I)Lcom/ninja/engine/j1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OoooO(Landroid/widget/ListAdapter;Landroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/widget/ListAdapter;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0OO(Landroid/widget/ListAdapter;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public OoooO00()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/j1;->OooO0OO:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public OoooOO0(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/j1;->OooO0OO:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public OoooOOO(I)Lcom/ninja/engine/j1;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0O0()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/content/res/Configuration;->getLayoutDirection()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/j1;->OooO0Oo:Landroid/graphics/Rect;

    .line 21
    .line 22
    iput p1, v0, Landroid/graphics/Rect;->left:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/j1;->OooO0Oo:Landroid/graphics/Rect;

    .line 26
    .line 27
    iput p1, v0, Landroid/graphics/Rect;->right:I

    .line 28
    .line 29
    :goto_0
    return-object p0
.end method

.method public OoooOOo(I)Lcom/ninja/engine/j1;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0O0()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/content/res/Configuration;->getLayoutDirection()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/j1;->OooO0Oo:Landroid/graphics/Rect;

    .line 21
    .line 22
    iput p1, v0, Landroid/graphics/Rect;->right:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/j1;->OooO0Oo:Landroid/graphics/Rect;

    .line 26
    .line 27
    iput p1, v0, Landroid/graphics/Rect;->left:I

    .line 28
    .line 29
    :goto_0
    return-object p0
.end method

.method public OoooOo0(I)Lcom/ninja/engine/j1;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/j1;->OooO0Oo:Landroid/graphics/Rect;

    .line 2
    .line 3
    iput p1, v0, Landroid/graphics/Rect;->top:I

    .line 4
    .line 5
    return-object p0
.end method

.method public OoooOoO(Z)Lcom/ninja/engine/j1;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0Oo(Z)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public OoooOoo(Landroid/database/Cursor;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/database/Cursor;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0o0(Landroid/database/Cursor;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public Ooooo00(Landroid/view/View;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0o(Landroid/view/View;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public Ooooo0o(I)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0oO(I)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public OooooO0(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO0oo(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public OooooOO(I)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO(I)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public OooooOo(ILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00oooo;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOO0O(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public Oooooo(I)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOOO0(I)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public Oooooo0([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # [Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOO0o([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public OoooooO(Ljava/lang/CharSequence;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOOO(Ljava/lang/CharSequence;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public Ooooooo(I[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00oooo;
        .end annotation
    .end param
    .param p2    # [Z
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/content/DialogInterface$OnMultiChoiceClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOOOO(I[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00000(Landroid/view/View;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->Oooo0o(Landroid/view/View;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000000(I)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->Oooo0O0(I)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000000O(Ljava/lang/CharSequence;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->Oooo0OO(Ljava/lang/CharSequence;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000000o(I)Lcom/ninja/engine/j1;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->Oooo0o0(I)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000OOo([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # [Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/appcompat/app/OooO00o$OooO00o;->Oooo0([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000oOoO(I)Lcom/ninja/engine/j1;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/j1;->OooO0Oo:Landroid/graphics/Rect;

    .line 2
    .line 3
    iput p1, v0, Landroid/graphics/Rect;->bottom:I

    .line 4
    .line 5
    return-object p0
.end method

.method public o00O0O(ILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOOo(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00Oo0(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOOoo(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00Ooo(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOo00(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00o0O(ILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOo0(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00oO0O(Landroid/content/DialogInterface$OnDismissListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/content/DialogInterface$OnDismissListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOoO0(Landroid/content/DialogInterface$OnDismissListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00oO0o(Landroid/content/DialogInterface$OnCancelListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/content/DialogInterface$OnCancelListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOo(Landroid/content/DialogInterface$OnCancelListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00ooo(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOo0O(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o0O0O00(Landroid/widget/ListAdapter;ILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/widget/ListAdapter;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/appcompat/app/OooO00o$OooO00o;->Oooo00o(Landroid/widget/ListAdapter;ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o0OO00O(IILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00oooo;
        .end annotation
    .end param
    .param p3    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/appcompat/app/OooO00o$OooO00o;->Oooo000(IILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o0OOO0o(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOoo(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o0Oo0oo(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOooO(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o0OoOo0(Landroid/database/Cursor;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/database/Cursor;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/content/DialogInterface$OnMultiChoiceClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOOOo(Landroid/database/Cursor;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o0ooOO0(Landroid/widget/AdapterView$OnItemSelectedListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/widget/AdapterView$OnItemSelectedListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOoO(Landroid/widget/AdapterView$OnItemSelectedListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o0ooOOo(Landroid/content/DialogInterface$OnKeyListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/content/DialogInterface$OnKeyListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOoOO(Landroid/content/DialogInterface$OnKeyListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public o0ooOoO(ILandroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .param p2    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOoo0(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public oo000o(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOo0o(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public oo0o0Oo(Landroid/database/Cursor;ILjava/lang/String;Landroid/content/DialogInterface$OnClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # Landroid/database/Cursor;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/content/DialogInterface$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/appcompat/app/OooO00o$OooO00o;->Oooo00O(Landroid/database/Cursor;ILjava/lang/String;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method

.method public ooOO([Ljava/lang/CharSequence;[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/ninja/engine/j1;
    .locals 0
    .param p1    # [Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # [Z
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/content/DialogInterface$OnMultiChoiceClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooOOo0([Ljava/lang/CharSequence;[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/j1;

    .line 6
    .line 7
    return-object p1
.end method
