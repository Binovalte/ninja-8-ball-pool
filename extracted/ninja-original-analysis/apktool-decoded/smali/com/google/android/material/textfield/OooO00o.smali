.class public Lcom/google/android/material/textfield/OooO00o;
.super Landroid/widget/LinearLayout;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ViewConstructor"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/textfield/OooO00o$OooO0Oo;
    }
.end annotation


# instance fields
.field public final OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

.field public OooOo:Landroid/view/View$OnLongClickListener;

.field public final OooOo0:Lcom/google/android/material/internal/CheckableImageButton;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOo00:Landroid/widget/FrameLayout;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOo0O:Landroid/content/res/ColorStateList;

.field public OooOo0o:Landroid/graphics/PorterDuff$Mode;

.field public final OooOoO:Lcom/google/android/material/textfield/OooO00o$OooO0Oo;

.field public final OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOoOO:I

.field public OooOoo:Landroid/content/res/ColorStateList;

.field public final OooOoo0:Ljava/util/LinkedHashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashSet<",
            "Lcom/google/android/material/textfield/TextInputLayout$OooO;",
            ">;"
        }
    .end annotation
.end field

.field public OooOooO:Landroid/graphics/PorterDuff$Mode;

.field public OooOooo:I

.field public final Oooo0:Landroid/widget/TextView;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public Oooo000:Landroid/widget/ImageView$ScaleType;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public Oooo00O:Landroid/view/View$OnLongClickListener;

.field public Oooo00o:Ljava/lang/CharSequence;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo0O0:Z

.field public Oooo0OO:Landroid/widget/EditText;

.field public Oooo0o:Lcom/ninja/engine/OoooOoO$OooO0o0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final Oooo0o0:Landroid/view/accessibility/AccessibilityManager;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final Oooo0oO:Landroid/text/TextWatcher;

.field public final Oooo0oo:Lcom/google/android/material/textfield/TextInputLayout$OooO0oo;


# direct methods
.method public constructor <init>(Lcom/google/android/material/textfield/TextInputLayout;Lcom/ninja/engine/Sz;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoOO:I

    .line 10
    .line 11
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo0:Ljava/util/LinkedHashSet;

    .line 17
    .line 18
    new-instance v1, Lcom/google/android/material/textfield/OooO00o$OooO00o;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/google/android/material/textfield/OooO00o$OooO00o;-><init>(Lcom/google/android/material/textfield/OooO00o;)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0oO:Landroid/text/TextWatcher;

    .line 24
    .line 25
    new-instance v1, Lcom/google/android/material/textfield/OooO00o$OooO0O0;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lcom/google/android/material/textfield/OooO00o$OooO0O0;-><init>(Lcom/google/android/material/textfield/OooO00o;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0oo:Lcom/google/android/material/textfield/TextInputLayout$OooO0oo;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const-string v3, "accessibility"

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Landroid/view/accessibility/AccessibilityManager;

    .line 43
    .line 44
    iput-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0o0:Landroid/view/accessibility/AccessibilityManager;

    .line 45
    .line 46
    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    .line 47
    .line 48
    const/16 v2, 0x8

    .line 49
    .line 50
    invoke-virtual {p0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 54
    .line 55
    .line 56
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 57
    .line 58
    const v3, 0x800005

    .line 59
    .line 60
    .line 61
    const/4 v4, -0x2

    .line 62
    const/4 v5, -0x1

    .line 63
    invoke-direct {v0, v4, v5, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 67
    .line 68
    .line 69
    new-instance v0, Landroid/widget/FrameLayout;

    .line 70
    .line 71
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-direct {v0, v3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo00:Landroid/widget/FrameLayout;

    .line 79
    .line 80
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 84
    .line 85
    invoke-direct {v2, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    sget v3, Lcom/ninja/engine/ak$OooO0oo;->o00ooOo0:I

    .line 100
    .line 101
    invoke-virtual {p0, p0, v2, v3}, Lcom/google/android/material/textfield/OooO00o;->OooOO0O(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;I)Lcom/google/android/material/internal/CheckableImageButton;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    iput-object v3, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 106
    .line 107
    sget v4, Lcom/ninja/engine/ak$OooO0oo;->o00ooOOo:I

    .line 108
    .line 109
    invoke-virtual {p0, v0, v2, v4}, Lcom/google/android/material/textfield/OooO00o;->OooOO0O(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;I)Lcom/google/android/material/internal/CheckableImageButton;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    iput-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 114
    .line 115
    new-instance v4, Lcom/google/android/material/textfield/OooO00o$OooO0Oo;

    .line 116
    .line 117
    invoke-direct {v4, p0, p2}, Lcom/google/android/material/textfield/OooO00o$OooO0Oo;-><init>(Lcom/google/android/material/textfield/OooO00o;Lcom/ninja/engine/Sz;)V

    .line 118
    .line 119
    .line 120
    iput-object v4, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO:Lcom/google/android/material/textfield/OooO00o$OooO0Oo;

    .line 121
    .line 122
    new-instance v4, Lcom/ninja/engine/o00oO000;

    .line 123
    .line 124
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    invoke-direct {v4, v5}, Lcom/ninja/engine/o00oO000;-><init>(Landroid/content/Context;)V

    .line 129
    .line 130
    .line 131
    iput-object v4, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    .line 132
    .line 133
    invoke-virtual {p0, p2}, Lcom/google/android/material/textfield/OooO00o;->OooOooo(Lcom/ninja/engine/Sz;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, p2}, Lcom/google/android/material/textfield/OooO00o;->OooOooO(Lcom/ninja/engine/Sz;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, p2}, Lcom/google/android/material/textfield/OooO00o;->Oooo000(Lcom/ninja/engine/Sz;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, v1}, Lcom/google/android/material/textfield/TextInputLayout;->OooO(Lcom/google/android/material/textfield/TextInputLayout$OooO0oo;)V

    .line 155
    .line 156
    .line 157
    new-instance p1, Lcom/google/android/material/textfield/OooO00o$OooO0OO;

    .line 158
    .line 159
    invoke-direct {p1, p0}, Lcom/google/android/material/textfield/OooO00o$OooO0OO;-><init>(Lcom/google/android/material/textfield/OooO00o;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, p1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 163
    .line 164
    .line 165
    return-void
.end method

.method public static synthetic OooO00o(Lcom/google/android/material/textfield/OooO00o;)Landroid/widget/EditText;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0OO:Landroid/widget/EditText;

    return-object p0
.end method

.method public static synthetic OooO0O0(Lcom/google/android/material/textfield/OooO00o;Landroid/widget/EditText;)Landroid/widget/EditText;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0OO:Landroid/widget/EditText;

    return-object p1
.end method

.method public static synthetic OooO0OO(Lcom/google/android/material/textfield/OooO00o;)Landroid/text/TextWatcher;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0oO:Landroid/text/TextWatcher;

    return-object p0
.end method

.method public static synthetic OooO0Oo(Lcom/google/android/material/textfield/OooO00o;Lcom/ninja/engine/oOo00O0;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/OooO00o;->o00O0O(Lcom/ninja/engine/oOo00O0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooO0o(Lcom/google/android/material/textfield/OooO00o;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OoooO0()V

    return-void
.end method

.method public static synthetic OooO0o0(Lcom/google/android/material/textfield/OooO00o;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooO0oo()V

    return-void
.end method


# virtual methods
.method public OooO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->performClick()Z

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    return-void
.end method

.method public OooO0oO(Lcom/google/android/material/textfield/TextInputLayout$OooO;)V
    .locals 1
    .param p1    # Lcom/google/android/material/textfield/TextInputLayout$OooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo0:Ljava/util/LinkedHashSet;

    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final OooO0oo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0o:Lcom/ninja/engine/OoooOoO$OooO0o0;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0o0:Landroid/view/accessibility/AccessibilityManager;

    if-eqz v0, :cond_0

    invoke-static {p0}, Lcom/ninja/engine/jG;->o0000oo(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0o0:Landroid/view/accessibility/AccessibilityManager;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0o:Lcom/ninja/engine/OoooOoO$OooO0o0;

    invoke-static {v0, v1}, Lcom/ninja/engine/OoooOoO;->OooO0O0(Landroid/view/accessibility/AccessibilityManager;Lcom/ninja/engine/OoooOoO$OooO0o0;)Z

    :cond_0
    return-void
.end method

.method public OooOO0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo0:Ljava/util/LinkedHashSet;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->clear()V

    return-void
.end method

.method public final OooOO0O(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;I)Lcom/google/android/material/internal/CheckableImageButton;
    .locals 2
    .param p3    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOO0O;->OoooO00:I

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {p1, p3}, Landroid/view/View;->setId(I)V

    invoke-static {p1}, Lcom/ninja/engine/ooOOOO0o;->OooO0o0(Lcom/google/android/material/internal/CheckableImageButton;)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Lcom/ninja/engine/i5;->OooOO0(Landroid/content/Context;)Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p2

    check-cast p2, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-static {p2, v1}, Lcom/ninja/engine/Q0;->OooO0oo(Landroid/view/ViewGroup$MarginLayoutParams;I)V

    :cond_0
    return-object p1
.end method

.method public final OooOO0o(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo0:Ljava/util/LinkedHashSet;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/textfield/TextInputLayout$OooO;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-interface {v1, v2, p1}, Lcom/google/android/material/textfield/TextInputLayout$OooO;->OooO00o(Lcom/google/android/material/textfield/TextInputLayout;I)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public OooOOO()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public OooOOO0()Lcom/google/android/material/internal/CheckableImageButton;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0O0()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooOoo()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public OooOOOO()Lcom/ninja/engine/oOo00O0;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO:Lcom/google/android/material/textfield/OooO00o$OooO0Oo;

    .line 2
    .line 3
    iget v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoOO:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/google/android/material/textfield/OooO00o$OooO0Oo;->OooO0OO(I)Lcom/ninja/engine/oOo00O0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooOOOo()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method public OooOOo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoOO:I

    return v0
.end method

.method public OooOOo0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooo:I

    return v0
.end method

.method public OooOOoo()Landroid/widget/ImageView$ScaleType;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo000:Landroid/widget/ImageView$ScaleType;

    return-object v0
.end method

.method public OooOo()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method public OooOo0()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method

.method public OooOo00()Lcom/google/android/material/internal/CheckableImageButton;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    return-object v0
.end method

.method public final OooOo0O(Lcom/ninja/engine/oOo00O0;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO:Lcom/google/android/material/textfield/OooO00o$OooO0Oo;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/material/textfield/OooO00o$OooO0Oo;->OooO00o(Lcom/google/android/material/textfield/OooO00o$OooO0Oo;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00O0;->OooO0Oo()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :cond_0
    return v0
.end method

.method public OooOo0o()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public OooOoO()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getTextColors()Landroid/content/res/ColorStateList;

    move-result-object v0

    return-object v0
.end method

.method public OooOoO0()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo00o:Ljava/lang/CharSequence;

    return-object v0
.end method

.method public OooOoOO()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0O0()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup$MarginLayoutParams;

    invoke-static {v1}, Lcom/ninja/engine/Q0;->OooO0OO(Landroid/view/ViewGroup$MarginLayoutParams;)I

    move-result v1

    add-int/2addr v0, v1

    :goto_1
    invoke-static {p0}, Lcom/ninja/engine/jG;->o00O0O(Landroid/view/View;)I

    move-result v1

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    invoke-static {v2}, Lcom/ninja/engine/jG;->o00O0O(Landroid/view/View;)I

    move-result v2

    add-int/2addr v1, v2

    add-int/2addr v1, v0

    return v1
.end method

.method public OooOoo()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoOO:I

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooOoo0()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    return-object v0
.end method

.method public final OooOooO(Lcom/ninja/engine/Sz;)V
    .locals 5

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OOo0:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, -0x1

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0Ooo:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget v3, Lcom/ninja/engine/ak$OooOOOO;->oo0Ooo:I

    .line 24
    .line 25
    invoke-static {v0, p1, v3}, Lcom/ninja/engine/i5;->OooO0O0(Landroid/content/Context;Lcom/ninja/engine/Sz;I)Landroid/content/res/ColorStateList;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo:Landroid/content/res/ColorStateList;

    .line 30
    .line 31
    :cond_0
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OoO:I

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OoO:I

    .line 40
    .line 41
    invoke-virtual {p1, v0, v2}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    invoke-static {v0, v1}, Lcom/ninja/engine/qH;->OooOo0(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooO:Landroid/graphics/PorterDuff$Mode;

    .line 50
    .line 51
    :cond_1
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OO00:I

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    const/4 v3, 0x0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OO00:I

    .line 61
    .line 62
    invoke-virtual {p1, v0, v3}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->OoooOoO(I)V

    .line 67
    .line 68
    .line 69
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OoOO0:I

    .line 70
    .line 71
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OoOO0:I

    .line 78
    .line 79
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOo(I)Ljava/lang/CharSequence;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->o000oOoO(Ljava/lang/CharSequence;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0O0ooo:I

    .line 87
    .line 88
    const/4 v1, 0x1

    .line 89
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->OoooO(Z)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_3
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OOo0:I

    .line 98
    .line 99
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_6

    .line 104
    .line 105
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OOo0o:I

    .line 106
    .line 107
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_4

    .line 112
    .line 113
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    sget v4, Lcom/ninja/engine/ak$OooOOOO;->oo0OOo0o:I

    .line 118
    .line 119
    invoke-static {v0, p1, v4}, Lcom/ninja/engine/i5;->OooO0O0(Landroid/content/Context;Lcom/ninja/engine/Sz;I)Landroid/content/res/ColorStateList;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    iput-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo:Landroid/content/res/ColorStateList;

    .line 124
    .line 125
    :cond_4
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OOo:I

    .line 126
    .line 127
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_5

    .line 132
    .line 133
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OOo:I

    .line 134
    .line 135
    invoke-virtual {p1, v0, v2}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    invoke-static {v0, v1}, Lcom/ninja/engine/qH;->OooOo0(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iput-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooO:Landroid/graphics/PorterDuff$Mode;

    .line 144
    .line 145
    :cond_5
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OOo0:I

    .line 146
    .line 147
    invoke-virtual {p1, v0, v3}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->OoooOoO(I)V

    .line 152
    .line 153
    .line 154
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OOOoo:I

    .line 155
    .line 156
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOo(I)Ljava/lang/CharSequence;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->o000oOoO(Ljava/lang/CharSequence;)V

    .line 161
    .line 162
    .line 163
    :cond_6
    :goto_0
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OO000:I

    .line 164
    .line 165
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    sget v3, Lcom/ninja/engine/ak$OooO0o;->oO0Oo:I

    .line 170
    .line 171
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/Sz;->OooO0oO(II)I

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->OoooOo0(I)V

    .line 180
    .line 181
    .line 182
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0Oo0:I

    .line 183
    .line 184
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-eqz v0, :cond_7

    .line 189
    .line 190
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0Oo0:I

    .line 191
    .line 192
    invoke-virtual {p1, v0, v2}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    invoke-static {p1}, Lcom/ninja/engine/ooOOOO0o;->OooO0O0(I)Landroid/widget/ImageView$ScaleType;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/OooO00o;->Ooooo0o(Landroid/widget/ImageView$ScaleType;)V

    .line 201
    .line 202
    .line 203
    :cond_7
    return-void
.end method

.method public final OooOooo(Lcom/ninja/engine/Sz;)V
    .locals 2

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OO0O0:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget v1, Lcom/ninja/engine/ak$OooOOOO;->oo0OO0O0:I

    .line 14
    .line 15
    invoke-static {v0, p1, v1}, Lcom/ninja/engine/i5;->OooO0O0(Landroid/content/Context;Lcom/ninja/engine/Sz;I)Landroid/content/res/ColorStateList;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0O:Landroid/content/res/ColorStateList;

    .line 20
    .line 21
    :cond_0
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OO0O:I

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OO0O:I

    .line 30
    .line 31
    const/4 v1, -0x1

    .line 32
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-static {v0, v1}, Lcom/ninja/engine/qH;->OooOo0(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0o:Landroid/graphics/PorterDuff$Mode;

    .line 42
    .line 43
    :cond_1
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OOo0O:I

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OOo0O:I

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooO0oo(I)Landroid/graphics/drawable/Drawable;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/OooO00o;->Oooooo(Landroid/graphics/drawable/Drawable;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sget v1, Lcom/ninja/engine/ak$OooOOO0;->OoooOO0:I

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p1, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 76
    .line 77
    const/4 v0, 0x2

    .line 78
    invoke-static {p1, v0}, Lcom/ninja/engine/jG;->o000o0O(Landroid/view/View;I)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 82
    .line 83
    const/4 v0, 0x0

    .line 84
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 88
    .line 89
    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/CheckableImageButton;->setPressable(Z)V

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public Oooo(Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooOOOO()Lcom/ninja/engine/oOo00O0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/oOo00O0;->OooOO0o()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v1}, Lcom/google/android/material/internal/CheckableImageButton;->isChecked()Z

    move-result v1

    invoke-virtual {v0}, Lcom/ninja/engine/oOo00O0;->OooOOO0()Z

    move-result v3

    if-eq v1, v3, :cond_0

    iget-object v3, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    xor-int/2addr v1, v2

    invoke-virtual {v3, v1}, Lcom/google/android/material/internal/CheckableImageButton;->setChecked(Z)V

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00O0;->OooOO0()Z

    move-result v3

    if-eqz v3, :cond_1

    iget-object v3, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v3}, Landroid/view/View;->isActivated()Z

    move-result v3

    invoke-virtual {v0}, Lcom/ninja/engine/oOo00O0;->OooOO0O()Z

    move-result v0

    if-eq v3, v0, :cond_1

    xor-int/lit8 v0, v3, 0x1

    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->OoooO0O(Z)V

    goto :goto_1

    :cond_1
    move v2, v1

    :goto_1
    if-nez p1, :cond_2

    if-eqz v2, :cond_3

    :cond_2
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0oO()V

    :cond_3
    return-void
.end method

.method public Oooo0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo00:Landroid/widget/FrameLayout;

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final Oooo000(Lcom/ninja/engine/Sz;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    .line 9
    .line 10
    sget v1, Lcom/ninja/engine/ak$OooO0oo;->o00ooo0o:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    .line 16
    .line 17
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 18
    .line 19
    const/4 v2, -0x2

    .line 20
    const/high16 v3, 0x42a00000    # 80.0f

    .line 21
    .line 22
    invoke-direct {v1, v2, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    invoke-static {v0, v1}, Lcom/ninja/engine/jG;->o000OOoO(Landroid/view/View;I)V

    .line 32
    .line 33
    .line 34
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OoO00:I

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->o0ooOOo(I)V

    .line 42
    .line 43
    .line 44
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OoO0:I

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0OoO0:I

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->o0ooOoO(Landroid/content/res/ColorStateList;)V

    .line 59
    .line 60
    .line 61
    :cond_0
    sget v0, Lcom/ninja/engine/ak$OooOOOO;->oo0Oo:I

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOo(I)Ljava/lang/CharSequence;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/OooO00o;->o0ooOO0(Ljava/lang/CharSequence;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public Oooo00O()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Lcom/google/android/material/internal/CheckableImageButton;->OooO00o()Z

    move-result v0

    return v0
.end method

.method public Oooo00o()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooOoo()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Lcom/google/android/material/internal/CheckableImageButton;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public Oooo0O0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public Oooo0OO()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoOO:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public Oooo0o()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->o000OOo()V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0oo()V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0oO()V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooOOOO()Lcom/ninja/engine/oOo00O0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/oOo00O0;->OooOo00()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->o0OOO0o()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->o0OO00O(Z)V

    :cond_0
    return-void
.end method

.method public Oooo0o0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0O0:Z

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->o000000O()V

    return-void
.end method

.method public Oooo0oO()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo:Landroid/content/res/ColorStateList;

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/ooOOOO0o;->OooO0Oo(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public Oooo0oo()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0O:Landroid/content/res/ColorStateList;

    invoke-static {v0, v1, v2}, Lcom/ninja/engine/ooOOOO0o;->OooO0Oo(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public OoooO(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0, p1}, Lcom/google/android/material/internal/CheckableImageButton;->setCheckable(Z)V

    return-void
.end method

.method public final OoooO0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0o:Lcom/ninja/engine/OoooOoO$OooO0o0;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0o0:Landroid/view/accessibility/AccessibilityManager;

    if-eqz v1, :cond_0

    invoke-static {v1, v0}, Lcom/ninja/engine/OoooOoO;->OooO0oo(Landroid/view/accessibility/AccessibilityManager;Lcom/ninja/engine/OoooOoO$OooO0o0;)Z

    :cond_0
    return-void
.end method

.method public OoooO00(Lcom/google/android/material/textfield/TextInputLayout$OooO;)V
    .locals 1
    .param p1    # Lcom/google/android/material/textfield/TextInputLayout$OooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo0:Ljava/util/LinkedHashSet;

    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public OoooO0O(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0, p1}, Landroid/view/View;->setActivated(Z)V

    return-void
.end method

.method public OoooOO0(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/OooO00o;->o000oOoO(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public OoooOOO(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/OooO00o;->OoooOOo(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public OoooOOo(Landroid/graphics/drawable/Drawable;)V
    .locals 3
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00o00o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo:Landroid/content/res/ColorStateList;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooO:Landroid/graphics/PorterDuff$Mode;

    invoke-static {p1, v0, v1, v2}, Lcom/ninja/engine/ooOOOO0o;->OooO00o(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0oO()V

    :cond_0
    return-void
.end method

.method public OoooOo0(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    if-ltz p1, :cond_1

    iget v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooo:I

    if-eq p1, v0, :cond_0

    iput p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooo:I

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-static {v0, p1}, Lcom/ninja/engine/ooOOOO0o;->OooO0oO(Lcom/google/android/material/internal/CheckableImageButton;I)V

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-static {v0, p1}, Lcom/ninja/engine/ooOOOO0o;->OooO0oO(Lcom/google/android/material/internal/CheckableImageButton;I)V

    :cond_0
    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "endIconSize cannot be less than 0"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public OoooOoO(I)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoOO:I

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooOOOO()Lcom/ninja/engine/oOo00O0;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->o0Oo0oo(Lcom/ninja/engine/oOo00O0;)V

    iget v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoOO:I

    iput p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoOO:I

    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->OooOO0o(I)V

    const/4 v0, 0x1

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p0, v1}, Lcom/google/android/material/textfield/OooO00o;->OooooOo(Z)V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooOOOO()Lcom/ninja/engine/oOo00O0;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/google/android/material/textfield/OooO00o;->OooOo0O(Lcom/ninja/engine/oOo00O0;)I

    move-result v2

    invoke-virtual {p0, v2}, Lcom/google/android/material/textfield/OooO00o;->OoooOOO(I)V

    invoke-virtual {v1}, Lcom/ninja/engine/oOo00O0;->OooO0OO()I

    move-result v2

    invoke-virtual {p0, v2}, Lcom/google/android/material/textfield/OooO00o;->OoooOO0(I)V

    invoke-virtual {v1}, Lcom/ninja/engine/oOo00O0;->OooOO0o()Z

    move-result v2

    invoke-virtual {p0, v2}, Lcom/google/android/material/textfield/OooO00o;->OoooO(Z)V

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-virtual {v2}, Lcom/google/android/material/textfield/TextInputLayout;->getBoxBackgroundMode()I

    move-result v2

    invoke-virtual {v1, v2}, Lcom/ninja/engine/oOo00O0;->OooO(I)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {p0, v1}, Lcom/google/android/material/textfield/OooO00o;->o0OOO0o(Lcom/ninja/engine/oOo00O0;)V

    invoke-virtual {v1}, Lcom/ninja/engine/oOo00O0;->OooO0o()Landroid/view/View$OnClickListener;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/OooO00o;->OoooOoo(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0OO:Landroid/widget/EditText;

    if-eqz p1, :cond_2

    invoke-virtual {v1, p1}, Lcom/ninja/engine/oOo00O0;->OooOOO(Landroid/widget/EditText;)V

    invoke-virtual {p0, v1}, Lcom/google/android/material/textfield/OooO00o;->o00O0O(Lcom/ninja/engine/oOo00O0;)V

    :cond_2
    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo:Landroid/content/res/ColorStateList;

    iget-object v3, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooO:Landroid/graphics/PorterDuff$Mode;

    invoke-static {p1, v1, v2, v3}, Lcom/ninja/engine/ooOOOO0o;->OooO00o(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {p0, v0}, Lcom/google/android/material/textfield/OooO00o;->Oooo(Z)V

    return-void

    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "The current box background mode "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-virtual {v2}, Lcom/google/android/material/textfield/TextInputLayout;->getBoxBackgroundMode()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " is not supported by the end icon mode "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public OoooOoo(Landroid/view/View$OnClickListener;)V
    .locals 2
    .param p1    # Landroid/view/View$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo00O:Landroid/view/View$OnLongClickListener;

    invoke-static {v0, p1, v1}, Lcom/ninja/engine/ooOOOO0o;->OooO0oo(Lcom/google/android/material/internal/CheckableImageButton;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;)V

    return-void
.end method

.method public Ooooo00(Landroid/view/View$OnLongClickListener;)V
    .locals 1
    .param p1    # Landroid/view/View$OnLongClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo00O:Landroid/view/View$OnLongClickListener;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-static {v0, p1}, Lcom/ninja/engine/ooOOOO0o;->OooO(Lcom/google/android/material/internal/CheckableImageButton;Landroid/view/View$OnLongClickListener;)V

    return-void
.end method

.method public Ooooo0o(Landroid/widget/ImageView$ScaleType;)V
    .locals 1
    .param p1    # Landroid/widget/ImageView$ScaleType;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo000:Landroid/widget/ImageView$ScaleType;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-static {v0, p1}, Lcom/ninja/engine/ooOOOO0o;->OooOO0(Lcom/google/android/material/internal/CheckableImageButton;Landroid/widget/ImageView$ScaleType;)V

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-static {v0, p1}, Lcom/ninja/engine/ooOOOO0o;->OooOO0(Lcom/google/android/material/internal/CheckableImageButton;Landroid/widget/ImageView$ScaleType;)V

    return-void
.end method

.method public OooooO0(Landroid/content/res/ColorStateList;)V
    .locals 3
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo:Landroid/content/res/ColorStateList;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo:Landroid/content/res/ColorStateList;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooO:Landroid/graphics/PorterDuff$Mode;

    invoke-static {v0, v1, p1, v2}, Lcom/ninja/engine/ooOOOO0o;->OooO00o(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)V

    :cond_0
    return-void
.end method

.method public OooooOO(Landroid/graphics/PorterDuff$Mode;)V
    .locals 3
    .param p1    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooO:Landroid/graphics/PorterDuff$Mode;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooO:Landroid/graphics/PorterDuff$Mode;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo:Landroid/content/res/ColorStateList;

    invoke-static {v0, v1, v2, p1}, Lcom/ninja/engine/ooOOOO0o;->OooO00o(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)V

    :cond_0
    return-void
.end method

.method public OooooOo(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0()Z

    move-result v0

    if-eq v0, p1, :cond_1

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/16 p1, 0x8

    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->o0O0O00()V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->o000000()V

    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-virtual {p1}, Lcom/google/android/material/textfield/TextInputLayout;->o00000O()Z

    :cond_1
    return-void
.end method

.method public Oooooo(Landroid/graphics/drawable/Drawable;)V
    .locals 3
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00o00o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->o000OOo()V

    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0O:Landroid/content/res/ColorStateList;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0o:Landroid/graphics/PorterDuff$Mode;

    invoke-static {p1, v0, v1, v2}, Lcom/ninja/engine/ooOOOO0o;->OooO00o(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)V

    return-void
.end method

.method public Oooooo0(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/OooO00o;->Oooooo(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0oo()V

    return-void
.end method

.method public OoooooO(Landroid/view/View$OnClickListener;)V
    .locals 2
    .param p1    # Landroid/view/View$OnClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo:Landroid/view/View$OnLongClickListener;

    invoke-static {v0, p1, v1}, Lcom/ninja/engine/ooOOOO0o;->OooO0oo(Lcom/google/android/material/internal/CheckableImageButton;Landroid/view/View$OnClickListener;Landroid/view/View$OnLongClickListener;)V

    return-void
.end method

.method public Ooooooo(Landroid/view/View$OnLongClickListener;)V
    .locals 1
    .param p1    # Landroid/view/View$OnLongClickListener;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo:Landroid/view/View$OnLongClickListener;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-static {v0, p1}, Lcom/ninja/engine/ooOOOO0o;->OooO(Lcom/google/android/material/internal/CheckableImageButton;Landroid/view/View$OnLongClickListener;)V

    return-void
.end method

.method public o000000()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v0, v0, Lcom/google/android/material/textfield/TextInputLayout;->OooOo0O:Landroid/widget/EditText;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0O0()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v0, v0, Lcom/google/android/material/textfield/TextInputLayout;->OooOo0O:Landroid/widget/EditText;

    invoke-static {v0}, Lcom/ninja/engine/jG;->o00O0O(Landroid/view/View;)I

    move-result v0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v0, 0x0

    :goto_1
    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget v3, Lcom/ninja/engine/ak$OooO0o;->o0Oo0O:I

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    iget-object v3, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v3, v3, Lcom/google/android/material/textfield/TextInputLayout;->OooOo0O:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/view/View;->getPaddingTop()I

    move-result v3

    iget-object v4, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v4, v4, Lcom/google/android/material/textfield/TextInputLayout;->OooOo0O:Landroid/widget/EditText;

    invoke-virtual {v4}, Landroid/view/View;->getPaddingBottom()I

    move-result v4

    invoke-static {v1, v2, v3, v0, v4}, Lcom/ninja/engine/jG;->o000ooO(Landroid/view/View;IIII)V

    return-void
.end method

.method public final o000000O()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo00o:Ljava/lang/CharSequence;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-boolean v1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0O0:Z

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/16 v1, 0x8

    :goto_0
    if-eq v0, v1, :cond_2

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooOOOO()Lcom/ninja/engine/oOo00O0;

    move-result-object v0

    if-nez v1, :cond_1

    const/4 v2, 0x1

    :cond_1
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oOo00O0;->OooOOo0(Z)V

    :cond_2
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->o0O0O00()V

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->o00000O()Z

    return-void
.end method

.method public final o000OOo()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooOo0()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->OoooO()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->o0OOO0o()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    const/16 v1, 0x8

    :goto_1
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->o0O0O00()V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->o000000()V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooOoo()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->o00000O()Z

    :cond_2
    return-void
.end method

.method public o000oOoO(Ljava/lang/CharSequence;)V
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooOOO()Ljava/lang/CharSequence;

    move-result-object v0

    if-eq v0, p1, :cond_0

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    :cond_0
    return-void
.end method

.method public final o00O0O(Lcom/ninja/engine/oOo00O0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0OO:Landroid/widget/EditText;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00O0;->OooO0o0()Landroid/view/View$OnFocusChangeListener;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0OO:Landroid/widget/EditText;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00O0;->OooO0o0()Landroid/view/View$OnFocusChangeListener;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00O0;->OooO0oO()Landroid/view/View$OnFocusChangeListener;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00O0;->OooO0oO()Landroid/view/View$OnFocusChangeListener;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method public o00Oo0(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/OooO00o;->o00Ooo(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public o00Ooo(Ljava/lang/CharSequence;)V
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public o00o0O(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/OooO00o;->o00ooo(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public o00oO0O(Landroid/graphics/PorterDuff$Mode;)V
    .locals 3
    .param p1    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooO:Landroid/graphics/PorterDuff$Mode;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo:Landroid/content/res/ColorStateList;

    invoke-static {v0, v1, v2, p1}, Lcom/ninja/engine/ooOOOO0o;->OooO00o(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)V

    return-void
.end method

.method public o00oO0o(Landroid/content/res/ColorStateList;)V
    .locals 3
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo:Landroid/content/res/ColorStateList;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooO:Landroid/graphics/PorterDuff$Mode;

    invoke-static {v0, v1, p1, v2}, Lcom/ninja/engine/ooOOOO0o;->OooO00o(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)V

    return-void
.end method

.method public o00ooo(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00o00o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public final o0O0O00()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo00:Landroid/widget/FrameLayout;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    move-result v1

    const/16 v2, 0x8

    const/4 v3, 0x0

    if-nez v1, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0O0()Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/16 v1, 0x8

    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo00o:Ljava/lang/CharSequence;

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0O0:Z

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    const/16 v0, 0x8

    :goto_1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0()Z

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->Oooo0O0()Z

    move-result v1

    if-nez v1, :cond_2

    if-nez v0, :cond_3

    :cond_2
    const/4 v2, 0x0

    :cond_3
    invoke-virtual {p0, v2}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public final o0OO00O(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooOOOo()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooOOOo()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/oOOOOoO;->OooOOo(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->getErrorCurrentTextColors()I

    move-result v0

    invoke-static {p1, v0}, Lcom/ninja/engine/oOOOOoO;->OooOOO(Landroid/graphics/drawable/Drawable;I)V

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00o00o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoo:Landroid/content/res/ColorStateList;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOooO:Landroid/graphics/PorterDuff$Mode;

    invoke-static {p1, v0, v1, v2}, Lcom/ninja/engine/ooOOOO0o;->OooO00o(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)V

    :goto_0
    return-void
.end method

.method public final o0OOO0o(Lcom/ninja/engine/oOo00O0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOo00O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00O0;->OooOOoo()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00O0;->OooO0oo()Lcom/ninja/engine/OoooOoO$OooO0o0;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0o:Lcom/ninja/engine/OoooOoO$OooO0o0;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OooO0oo()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final o0Oo0oo(Lcom/ninja/engine/oOo00O0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->OoooO0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0o:Lcom/ninja/engine/OoooOoO$OooO0o0;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00O0;->OooOo0()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public o0OoOo0(Landroid/content/res/ColorStateList;)V
    .locals 3
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0O:Landroid/content/res/ColorStateList;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0O:Landroid/content/res/ColorStateList;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0o:Landroid/graphics/PorterDuff$Mode;

    invoke-static {v0, v1, p1, v2}, Lcom/ninja/engine/ooOOOO0o;->OooO00o(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)V

    :cond_0
    return-void
.end method

.method public o0ooOO0(Ljava/lang/CharSequence;)V
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    move-object v0, p1

    :goto_0
    iput-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo00o:Ljava/lang/CharSequence;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Lcom/google/android/material/textfield/OooO00o;->o000000O()V

    return-void
.end method

.method public o0ooOOo(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    invoke-static {v0, p1}, Lcom/ninja/engine/Ny;->OooOooO(Landroid/widget/TextView;I)V

    return-void
.end method

.method public o0ooOoO(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->Oooo0:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    return-void
.end method

.method public oo000o(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    iget v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoOO:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/android/material/textfield/OooO00o;->OoooOoO(I)V

    goto :goto_0

    :cond_0
    if-nez p1, :cond_1

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lcom/google/android/material/textfield/OooO00o;->OoooOoO(I)V

    :cond_1
    :goto_0
    return-void
.end method

.method public oo0o0Oo(Z)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoOO:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->performClick()Z

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOoO0:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {p1}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    :cond_0
    return-void
.end method

.method public ooOO(Landroid/graphics/PorterDuff$Mode;)V
    .locals 3
    .param p1    # Landroid/graphics/PorterDuff$Mode;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0o:Landroid/graphics/PorterDuff$Mode;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0o:Landroid/graphics/PorterDuff$Mode;

    iget-object v0, p0, Lcom/google/android/material/textfield/OooO00o;->OooOOoo:Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v1, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0:Lcom/google/android/material/internal/CheckableImageButton;

    iget-object v2, p0, Lcom/google/android/material/textfield/OooO00o;->OooOo0O:Landroid/content/res/ColorStateList;

    invoke-static {v0, v1, v2, p1}, Lcom/ninja/engine/ooOOOO0o;->OooO00o(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/internal/CheckableImageButton;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)V

    :cond_0
    return-void
.end method
