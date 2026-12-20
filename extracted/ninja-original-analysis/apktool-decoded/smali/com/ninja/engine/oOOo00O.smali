.class public Lcom/ninja/engine/oOOo00O;
.super Lcom/ninja/engine/oOo00O0;
.source "SourceFile"


# static fields
.field public static final OooOOoo:Z
    .annotation build Lcom/ninja/engine/o0oo0000;
        api = 0x15
    .end annotation
.end field

.field public static final OooOo0:I = 0x43

.field public static final OooOo00:I = 0x32


# instance fields
.field public final OooO:Landroid/view/View$OnClickListener;

.field public final OooO0o:I

.field public final OooO0o0:I

.field public final OooO0oO:Landroid/animation/TimeInterpolator;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0oo:Landroid/widget/AutoCompleteTextView;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooOO0:Landroid/view/View$OnFocusChangeListener;

.field public final OooOO0O:Lcom/ninja/engine/OoooOoO$OooO0o0;

.field public OooOO0o:Z

.field public OooOOO:Z

.field public OooOOO0:Z

.field public OooOOOO:J

.field public OooOOOo:Landroid/view/accessibility/AccessibilityManager;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOOo:Landroid/animation/ValueAnimator;

.field public OooOOo0:Landroid/animation/ValueAnimator;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/ninja/engine/oOOo00O;->OooOOoo:Z

    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/textfield/OooO00o;)V
    .locals 3
    .param p1    # Lcom/google/android/material/textfield/OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oOo00O0;-><init>(Lcom/google/android/material/textfield/OooO00o;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/oOOo000O;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOOo000O;-><init>(Lcom/ninja/engine/oOOo00O;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO:Landroid/view/View$OnClickListener;

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/oOOo000o;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOOo000o;-><init>(Lcom/ninja/engine/oOOo00O;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooOO0:Landroid/view/View$OnFocusChangeListener;

    .line 17
    .line 18
    new-instance v0, Lcom/ninja/engine/oOOo00;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOOo00;-><init>(Lcom/ninja/engine/oOOo00O;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooOO0O:Lcom/ninja/engine/OoooOoO$OooO0o0;

    .line 24
    .line 25
    const-wide v0, 0x7fffffffffffffffL

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    iput-wide v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOOO:J

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sget v1, Lcom/ninja/engine/ak$OooO0OO;->o0oo00Oo:I

    .line 37
    .line 38
    const/16 v2, 0x43

    .line 39
    .line 40
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/v7;->OooO0o(Landroid/content/Context;II)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iput v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0o:I

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sget v1, Lcom/ninja/engine/ak$OooO0OO;->o0oo00Oo:I

    .line 51
    .line 52
    const/16 v2, 0x32

    .line 53
    .line 54
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/v7;->OooO0o(Landroid/content/Context;II)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iput v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0o0:I

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo0o:I

    .line 65
    .line 66
    sget-object v1, Lcom/ninja/engine/o00O0oOo;->OooO00o:Landroid/animation/TimeInterpolator;

    .line 67
    .line 68
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/v7;->OooO0oO(Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Landroid/animation/TimeInterpolator;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Lcom/ninja/engine/oOOo00O;->OooO0oO:Landroid/animation/TimeInterpolator;

    .line 73
    .line 74
    return-void
.end method

.method public static synthetic OooOo(Lcom/ninja/engine/oOOo00O;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOo00O;->Oooo0(Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method public static synthetic OooOo0O(Lcom/ninja/engine/oOOo00O;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo00O;->Oooo00o()V

    return-void
.end method

.method public static synthetic OooOo0o(Lcom/ninja/engine/oOOo00O;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOo00O;->Oooo0o0(Z)V

    return-void
.end method

.method public static synthetic OooOoO(Lcom/ninja/engine/oOOo00O;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOOo00O;->Oooo0o(Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result p0

    return p0
.end method

.method public static synthetic OooOoO0(Lcom/ninja/engine/oOOo00O;Landroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/oOOo00O;->Oooo0OO(Landroid/view/View;Z)V

    return-void
.end method

.method public static synthetic OooOoOO(Lcom/ninja/engine/oOOo00O;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo00O;->Oooo0oO()V

    return-void
.end method

.method public static synthetic OooOoo(Lcom/ninja/engine/oOOo00O;)Landroid/animation/ValueAnimator;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOOo00O;->OooOOo:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooOoo0(Lcom/ninja/engine/oOOo00O;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oOOo00O;->Oooo0O0(Landroid/view/View;)V

    return-void
.end method

.method public static OooOooO(Landroid/widget/EditText;)Landroid/widget/AutoCompleteTextView;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    instance-of v0, p0, Landroid/widget/AutoCompleteTextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Landroid/widget/AutoCompleteTextView;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    .line 9
    .line 10
    const-string v0, "EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used."

    .line 11
    .line 12
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
.end method

.method private Oooo000()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0o:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    new-array v2, v1, [F

    .line 5
    .line 6
    fill-array-data v2, :array_0

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0, v2}, Lcom/ninja/engine/oOOo00O;->OooOooo(I[F)Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOo:Landroid/animation/ValueAnimator;

    .line 14
    .line 15
    iget v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0o0:I

    .line 16
    .line 17
    new-array v1, v1, [F

    .line 18
    .line 19
    fill-array-data v1, :array_1

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/oOOo00O;->OooOooo(I[F)Landroid/animation/ValueAnimator;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOo0:Landroid/animation/ValueAnimator;

    .line 27
    .line 28
    new-instance v1, Lcom/ninja/engine/oOOo00O$OooO00o;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/ninja/engine/oOOo00O$OooO00o;-><init>(Lcom/ninja/engine/oOOo00O;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    :array_1
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method private synthetic Oooo0O0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo00O;->OoooO00()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic Oooo0OO(Landroid/view/View;Z)V
    .locals 0

    .line 1
    iput-boolean p2, p0, Lcom/ninja/engine/oOOo00O;->OooOO0o:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/oOo00O0;->OooOOo()V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOo00O;->Oooo0oo(Z)V

    .line 10
    .line 11
    .line 12
    iput-boolean p1, p0, Lcom/ninja/engine/oOOo00O;->OooOOO0:Z

    .line 13
    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public OooO(I)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    return p1
.end method

.method public OooO00o(Landroid/text/Editable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O;->OooOOOo:Landroid/view/accessibility/AccessibilityManager;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/ninja/engine/oOOoOoO;->OooO00o(Landroid/widget/EditText;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/ninja/engine/oOo00O0;->OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->hasFocus()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/widget/AutoCompleteTextView;->dismissDropDown()V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 31
    .line 32
    new-instance v0, Lcom/ninja/engine/oOOo00O0;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOOo00O0;-><init>(Lcom/ninja/engine/oOOo00O;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOOO0;->o000oOoO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo()I
    .locals 1

    .line 1
    sget-boolean v0, Lcom/ninja/engine/oOOo00O;->OooOOoo:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget v0, Lcom/ninja/engine/ak$OooO0oO;->o000Ooo0:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget v0, Lcom/ninja/engine/ak$OooO0oO;->o000OooO:I

    .line 9
    .line 10
    :goto_0
    return v0
.end method

.method public OooO0o()Landroid/view/View$OnClickListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()Landroid/view/View$OnFocusChangeListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooOO0:Landroid/view/View$OnFocusChangeListener;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oo()Lcom/ninja/engine/OoooOoO$OooO0o0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooOO0O:Lcom/ninja/engine/OoooOoO$OooO0o0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public OooOO0O()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOOo00O;->OooOO0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public OooOOO(Landroid/widget/EditText;)V
    .locals 2
    .param p1    # Landroid/widget/EditText;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/oOOo00O;->OooOooO(Landroid/widget/EditText;)Landroid/widget/AutoCompleteTextView;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo00O;->Oooo()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oOo00O0;->OooO00o:Lcom/google/android/material/textfield/TextInputLayout;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lcom/google/android/material/textfield/TextInputLayout;->setErrorIconDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, Lcom/ninja/engine/oOOoOoO;->OooO00o(Landroid/widget/EditText;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O;->OooOOOo:Landroid/view/accessibility/AccessibilityManager;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget-object p1, p0, Lcom/ninja/engine/oOo00O0;->OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;

    .line 31
    .line 32
    const/4 v0, 0x2

    .line 33
    invoke-static {p1, v0}, Lcom/ninja/engine/jG;->o000o0O(Landroid/view/View;I)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/oOo00O0;->OooO00o:Lcom/google/android/material/textfield/TextInputLayout;

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    invoke-virtual {p1, v0}, Lcom/google/android/material/textfield/TextInputLayout;->setEndIconVisible(Z)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public OooOOO0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 0
    .param p2    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/oOOoOoO;->OooO00o(Landroid/widget/EditText;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const-class p1, Landroid/widget/Spinner;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o0000oOO(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p2}, Lcom/ninja/engine/o0000OOO;->o00000OO()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o000O0o0(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public OooOOOo(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 2
    .param p2    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O;->OooOOOo:Landroid/view/accessibility/AccessibilityManager;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_4

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/ninja/engine/oOOoOoO;->OooO00o(Landroid/widget/EditText;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    const v0, 0x8000

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    if-eq p1, v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const/16 v0, 0x8

    .line 33
    .line 34
    if-ne p1, v0, :cond_2

    .line 35
    .line 36
    :cond_1
    iget-boolean p1, p0, Lcom/ninja/engine/oOOo00O;->OooOOO:Z

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/widget/AutoCompleteTextView;->isPopupShowing()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-nez p1, :cond_2

    .line 47
    .line 48
    const/4 p1, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 p1, 0x0

    .line 51
    :goto_0
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    if-eq p2, v1, :cond_3

    .line 56
    .line 57
    if-eqz p1, :cond_4

    .line 58
    .line 59
    :cond_3
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo00O;->OoooO00()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo00O;->OoooO0()V

    .line 63
    .line 64
    .line 65
    :cond_4
    :goto_1
    return-void
.end method

.method public OooOOoo()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oOOo00O;->Oooo000()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/oOo00O0;->OooO0OO:Landroid/content/Context;

    .line 5
    .line 6
    const-string v1, "accessibility"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/view/accessibility/AccessibilityManager;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOOo:Landroid/view/accessibility/AccessibilityManager;

    .line 15
    .line 16
    return-void
.end method

.method public OooOo0()V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 7
    .line 8
    .line 9
    sget-boolean v0, Lcom/ninja/engine/oOOo00O;->OooOOoo:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/widget/AutoCompleteTextView;->setOnDismissListener(Landroid/widget/AutoCompleteTextView$OnDismissListener;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public OooOo00()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final varargs OooOooo(I[F)Landroid/animation/ValueAnimator;
    .locals 2

    .line 1
    invoke-static {p2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oO:Landroid/animation/TimeInterpolator;

    .line 6
    .line 7
    invoke-virtual {p2, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 8
    .line 9
    .line 10
    int-to-long v0, p1

    .line 11
    invoke-virtual {p2, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/ninja/engine/oOOOoooo;

    .line 15
    .line 16
    invoke-direct {p1, p0}, Lcom/ninja/engine/oOOOoooo;-><init>(Lcom/ninja/engine/oOOo00O;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, p1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 20
    .line 21
    .line 22
    return-object p2
.end method

.method public final Oooo()V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/oOOo0000;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/ninja/engine/oOOo0000;-><init>(Lcom/ninja/engine/oOOo00O;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 9
    .line 10
    .line 11
    sget-boolean v0, Lcom/ninja/engine/oOOo00O;->OooOOoo:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 16
    .line 17
    new-instance v1, Lcom/ninja/engine/oOOo000;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/ninja/engine/oOOo000;-><init>(Lcom/ninja/engine/oOOo00O;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/widget/AutoCompleteTextView;->setOnDismissListener(Landroid/widget/AutoCompleteTextView$OnDismissListener;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-virtual {v0, v1}, Landroid/widget/AutoCompleteTextView;->setThreshold(I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final synthetic Oooo0(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oOo00O0;->OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final Oooo00O()Z
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/ninja/engine/oOOo00O;->OooOOOO:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    cmp-long v4, v0, v2

    .line 11
    .line 12
    if-ltz v4, :cond_1

    .line 13
    .line 14
    const-wide/16 v2, 0x12c

    .line 15
    .line 16
    cmp-long v4, v0, v2

    .line 17
    .line 18
    if-lez v4, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 24
    :goto_1
    return v0
.end method

.method public final synthetic Oooo00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AutoCompleteTextView;->isPopupShowing()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oOOo00O;->Oooo0oo(Z)V

    .line 8
    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOO0:Z

    .line 11
    .line 12
    return-void
.end method

.method public final synthetic Oooo0o(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p2, 0x1

    .line 6
    const/4 v0, 0x0

    .line 7
    if-ne p1, p2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo00O;->Oooo00O()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iput-boolean v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOO0:Z

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo00O;->OoooO00()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo00O;->OoooO0()V

    .line 21
    .line 22
    .line 23
    :cond_1
    return v0
.end method

.method public final synthetic Oooo0o0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/oOOoOoO;->OooO00o(Landroid/widget/EditText;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oOo00O0;->OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x1

    .line 18
    :goto_0
    invoke-static {v0, p1}, Lcom/ninja/engine/jG;->o000o0O(Landroid/view/View;I)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public final synthetic Oooo0oO()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo00O;->OoooO0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oOOo00O;->Oooo0oo(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final Oooo0oo(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOO:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/ninja/engine/oOOo00O;->OooOOO:Z

    .line 6
    .line 7
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O;->OooOOo:Landroid/animation/ValueAnimator;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O;->OooOOo0:Landroid/animation/ValueAnimator;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final OoooO0()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOO0:Z

    .line 3
    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    iput-wide v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOOO:J

    .line 9
    .line 10
    return-void
.end method

.method public final OoooO00()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOOo00O;->Oooo00O()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iput-boolean v1, p0, Lcom/ninja/engine/oOOo00O;->OooOOO0:Z

    .line 14
    .line 15
    :cond_1
    iget-boolean v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOO0:Z

    .line 16
    .line 17
    if-nez v0, :cond_4

    .line 18
    .line 19
    sget-boolean v0, Lcom/ninja/engine/oOOo00O;->OooOOoo:Z

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-boolean v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOO:Z

    .line 24
    .line 25
    xor-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oOOo00O;->Oooo0oo(Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    iget-boolean v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOO:Z

    .line 32
    .line 33
    xor-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    iput-boolean v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOO:Z

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/ninja/engine/oOo00O0;->OooOOo()V

    .line 38
    .line 39
    .line 40
    :goto_0
    iget-boolean v0, p0, Lcom/ninja/engine/oOOo00O;->OooOOO:Z

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/widget/AutoCompleteTextView;->showDropDown()V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/oOOo00O;->OooO0oo:Landroid/widget/AutoCompleteTextView;

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/widget/AutoCompleteTextView;->dismissDropDown()V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_4
    iput-boolean v1, p0, Lcom/ninja/engine/oOOo00O;->OooOOO0:Z

    .line 62
    .line 63
    :goto_1
    return-void
.end method
