.class public Lcom/google/android/material/timepicker/OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/material/timepicker/TimePickerView$OooO0o;
.implements Lcom/ninja/engine/Bz;


# instance fields
.field public final OooOOoo:Landroid/widget/LinearLayout;

.field public final OooOo:Lcom/google/android/material/timepicker/ChipTextInputComboView;

.field public final OooOo0:Landroid/text/TextWatcher;

.field public final OooOo00:Lcom/ninja/engine/zz;

.field public final OooOo0O:Landroid/text/TextWatcher;

.field public final OooOo0o:Lcom/google/android/material/timepicker/ChipTextInputComboView;

.field public final OooOoO:Landroid/widget/EditText;

.field public final OooOoO0:Lcom/google/android/material/timepicker/OooO0Oo;

.field public final OooOoOO:Landroid/widget/EditText;

.field public OooOoo0:Lcom/google/android/material/button/MaterialButtonToggleGroup;


# direct methods
.method public constructor <init>(Landroid/widget/LinearLayout;Lcom/ninja/engine/zz;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/android/material/timepicker/OooO0o0$OooO00o;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/google/android/material/timepicker/OooO0o0$OooO00o;-><init>(Lcom/google/android/material/timepicker/OooO0o0;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo0:Landroid/text/TextWatcher;

    .line 10
    .line 11
    new-instance v0, Lcom/google/android/material/timepicker/OooO0o0$OooO0O0;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/google/android/material/timepicker/OooO0o0$OooO0O0;-><init>(Lcom/google/android/material/timepicker/OooO0o0;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo0O:Landroid/text/TextWatcher;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOOoo:Landroid/widget/LinearLayout;

    .line 19
    .line 20
    iput-object p2, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo00:Lcom/ninja/engine/zz;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget v1, Lcom/ninja/engine/ak$OooO0oo;->o00O0O0o:I

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 33
    .line 34
    iput-object v1, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo0o:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 35
    .line 36
    sget v2, Lcom/ninja/engine/ak$OooO0oo;->o00O0O00:I

    .line 37
    .line 38
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 43
    .line 44
    iput-object v2, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 45
    .line 46
    sget v3, Lcom/ninja/engine/ak$OooO0oo;->o00O0O0O:I

    .line 47
    .line 48
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Landroid/widget/TextView;

    .line 53
    .line 54
    sget v4, Lcom/ninja/engine/ak$OooO0oo;->o00O0O0O:I

    .line 55
    .line 56
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Landroid/widget/TextView;

    .line 61
    .line 62
    sget v5, Lcom/ninja/engine/ak$OooOOO0;->o00000OO:I

    .line 63
    .line 64
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 69
    .line 70
    .line 71
    sget v3, Lcom/ninja/engine/ak$OooOOO0;->o00000O:I

    .line 72
    .line 73
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 78
    .line 79
    .line 80
    sget v0, Lcom/ninja/engine/ak$OooO0oo;->o00o0ooo:I

    .line 81
    .line 82
    const/16 v3, 0xc

    .line 83
    .line 84
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-virtual {v1, v0, v3}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setTag(ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    sget v0, Lcom/ninja/engine/ak$OooO0oo;->o00o0ooo:I

    .line 92
    .line 93
    const/16 v3, 0xa

    .line 94
    .line 95
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {v2, v0, v3}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setTag(ILjava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iget v0, p2, Lcom/ninja/engine/zz;->OooOo0:I

    .line 103
    .line 104
    if-nez v0, :cond_0

    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0o0;->OooOOO()V

    .line 107
    .line 108
    .line 109
    :cond_0
    new-instance v0, Lcom/google/android/material/timepicker/OooO0o0$OooO0OO;

    .line 110
    .line 111
    invoke-direct {v0, p0}, Lcom/google/android/material/timepicker/OooO0o0$OooO0OO;-><init>(Lcom/google/android/material/timepicker/OooO0o0;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p2}, Lcom/ninja/engine/zz;->OooO()Lcom/ninja/engine/F5;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {v2, v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->OooO0OO(Landroid/text/InputFilter;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p2}, Lcom/ninja/engine/zz;->OooOO0O()Lcom/ninja/engine/F5;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v1, v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->OooO0OO(Landroid/text/InputFilter;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->OooO0o()Lcom/google/android/material/textfield/TextInputLayout;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->getEditText()Landroid/widget/EditText;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOoO:Landroid/widget/EditText;

    .line 143
    .line 144
    invoke-virtual {v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->OooO0o()Lcom/google/android/material/textfield/TextInputLayout;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0}, Lcom/google/android/material/textfield/TextInputLayout;->getEditText()Landroid/widget/EditText;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOoOO:Landroid/widget/EditText;

    .line 153
    .line 154
    new-instance v0, Lcom/google/android/material/timepicker/OooO0Oo;

    .line 155
    .line 156
    invoke-direct {v0, v2, v1, p2}, Lcom/google/android/material/timepicker/OooO0Oo;-><init>(Lcom/google/android/material/timepicker/ChipTextInputComboView;Lcom/google/android/material/timepicker/ChipTextInputComboView;Lcom/ninja/engine/zz;)V

    .line 157
    .line 158
    .line 159
    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOoO0:Lcom/google/android/material/timepicker/OooO0Oo;

    .line 160
    .line 161
    new-instance v0, Lcom/google/android/material/timepicker/OooO0o0$OooO0Oo;

    .line 162
    .line 163
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    sget v4, Lcom/ninja/engine/ak$OooOOO0;->o0ooOO0:I

    .line 168
    .line 169
    invoke-direct {v0, p0, v3, v4, p2}, Lcom/google/android/material/timepicker/OooO0o0$OooO0Oo;-><init>(Lcom/google/android/material/timepicker/OooO0o0;Landroid/content/Context;ILcom/ninja/engine/zz;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v2, v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->OooO0oO(Lcom/ninja/engine/OoooOOo;)V

    .line 173
    .line 174
    .line 175
    new-instance v0, Lcom/google/android/material/timepicker/OooO0o0$OooO0o0;

    .line 176
    .line 177
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    sget v2, Lcom/ninja/engine/ak$OooOOO0;->o0ooOoO:I

    .line 182
    .line 183
    invoke-direct {v0, p0, p1, v2, p2}, Lcom/google/android/material/timepicker/OooO0o0$OooO0o0;-><init>(Lcom/google/android/material/timepicker/OooO0o0;Landroid/content/Context;ILcom/ninja/engine/zz;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v1, v0}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->OooO0oO(Lcom/ninja/engine/OoooOOo;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0o0;->initialize()V

    .line 190
    .line 191
    .line 192
    return-void
.end method

.method public static synthetic OooO0OO(Lcom/google/android/material/timepicker/OooO0o0;Lcom/google/android/material/button/MaterialButtonToggleGroup;IZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/material/timepicker/OooO0o0;->OooO(Lcom/google/android/material/button/MaterialButtonToggleGroup;IZ)V

    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/google/android/material/timepicker/OooO0o0;)Lcom/ninja/engine/zz;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo00:Lcom/ninja/engine/zz;

    .line 2
    .line 3
    return-object p0
.end method

.method public static OooOO0o(Landroid/widget/EditText;I)V
    .locals 5
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x1

    const-class v1, Landroid/widget/TextView;

    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "mCursorDrawableRes"

    invoke-virtual {v1, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v3, p0}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result v3

    const-string v4, "mEditor"

    invoke-virtual {v1, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v1, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v4, "mCursorDrawable"

    invoke-virtual {v1, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-static {v2, v3}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    sget-object v3, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {v2, p1, v3}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    const/4 p1, 0x2

    new-array p1, p1, [Landroid/graphics/drawable/Drawable;

    const/4 v3, 0x0

    aput-object v2, p1, v3

    aput-object v2, p1, v0

    invoke-virtual {v1, p0, p1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-void
.end method


# virtual methods
.method public final synthetic OooO(Lcom/google/android/material/button/MaterialButtonToggleGroup;IZ)V
    .locals 0

    .line 1
    if-nez p3, :cond_0

    return-void

    :cond_0
    sget p1, Lcom/ninja/engine/ak$OooO0oo;->oo00o:I

    if-ne p2, p1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    iget-object p2, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo00:Lcom/ninja/engine/zz;

    invoke-virtual {p2, p1}, Lcom/ninja/engine/zz;->OooOoO0(I)V

    return-void
.end method

.method public OooO00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOOoo:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo00:Lcom/ninja/engine/zz;

    iget v0, v0, Lcom/ninja/engine/zz;->OooOo:I

    invoke-virtual {p0, v0}, Lcom/google/android/material/timepicker/OooO0o0;->OooO0o(I)V

    return-void
.end method

.method public OooO0O0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo00:Lcom/ninja/engine/zz;

    invoke-virtual {p0, v0}, Lcom/google/android/material/timepicker/OooO0o0;->OooOOO0(Lcom/ninja/engine/zz;)V

    return-void
.end method

.method public OooO0o(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo00:Lcom/ninja/engine/zz;

    iput p1, v0, Lcom/ninja/engine/zz;->OooOo:I

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo0o:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    const/16 v1, 0xc

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne p1, v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    const/16 v1, 0xa

    if-ne p1, v1, :cond_1

    const/4 v2, 0x1

    :cond_1
    invoke-virtual {v0, v2}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0o0;->OooOOOO()V

    return-void
.end method

.method public final OooO0o0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOoO:Landroid/widget/EditText;

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo0O:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOoOO:Landroid/widget/EditText;

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo0:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    return-void
.end method

.method public OooO0oO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOOoo:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getFocusedChild()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/ninja/engine/qH;->OooOOo(Landroid/view/View;Z)V

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOOoo:Landroid/widget/LinearLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method

.method public OooO0oo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo0o:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    return-void
.end method

.method public final OooOO0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOoO:Landroid/widget/EditText;

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo0O:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOoOO:Landroid/widget/EditText;

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo0:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    return-void
.end method

.method public OooOO0O()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo0o:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo00:Lcom/ninja/engine/zz;

    iget v1, v1, Lcom/ninja/engine/zz;->OooOo:I

    const/16 v2, 0xc

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0, v1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo00:Lcom/ninja/engine/zz;

    iget v1, v1, Lcom/ninja/engine/zz;->OooOo:I

    const/16 v2, 0xa

    if-ne v1, v2, :cond_1

    const/4 v3, 0x1

    :cond_1
    invoke-virtual {v0, v3}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->setChecked(Z)V

    return-void
.end method

.method public final OooOOO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOOoo:Landroid/widget/LinearLayout;

    sget v1, Lcom/ninja/engine/ak$OooO0oo;->o00O0:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/button/MaterialButtonToggleGroup;

    iput-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOoo0:Lcom/google/android/material/button/MaterialButtonToggleGroup;

    new-instance v1, Lcom/ninja/engine/Cz;

    invoke-direct {v1, p0}, Lcom/ninja/engine/Cz;-><init>(Lcom/google/android/material/timepicker/OooO0o0;)V

    invoke-virtual {v0, v1}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->OooO0O0(Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0Oo;)V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOoo0:Lcom/google/android/material/button/MaterialButtonToggleGroup;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0o0;->OooOOOO()V

    return-void
.end method

.method public final OooOOO0(Lcom/ninja/engine/zz;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0o0;->OooOO0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOOoo:Landroid/widget/LinearLayout;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 15
    .line 16
    iget v1, p1, Lcom/ninja/engine/zz;->OooOo0o:I

    .line 17
    .line 18
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x1

    .line 23
    new-array v3, v2, [Ljava/lang/Object;

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    aput-object v1, v3, v4

    .line 27
    .line 28
    const-string v1, "%02d"

    .line 29
    .line 30
    invoke-static {v0, v1, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {p1}, Lcom/ninja/engine/zz;->OooO0oo()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-array v2, v2, [Ljava/lang/Object;

    .line 43
    .line 44
    aput-object p1, v2, v4

    .line 45
    .line 46
    invoke-static {v0, v1, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo0o:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 51
    .line 52
    invoke-virtual {v0, v3}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->OooOO0(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo:Lcom/google/android/material/timepicker/ChipTextInputComboView;

    .line 56
    .line 57
    invoke-virtual {v0, p1}, Lcom/google/android/material/timepicker/ChipTextInputComboView;->OooOO0(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0o0;->OooO0o0()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0o0;->OooOOOO()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final OooOOOO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOoo0:Lcom/google/android/material/button/MaterialButtonToggleGroup;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo00:Lcom/ninja/engine/zz;

    iget v1, v1, Lcom/ninja/engine/zz;->OooOoO0:I

    if-nez v1, :cond_1

    sget v1, Lcom/ninja/engine/ak$OooO0oo;->o00O00oO:I

    goto :goto_0

    :cond_1
    sget v1, Lcom/ninja/engine/ak$OooO0oo;->oo00o:I

    :goto_0
    invoke-virtual {v0, v1}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->OooO0o0(I)V

    return-void
.end method

.method public initialize()V
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/material/timepicker/OooO0o0;->OooO0o0()V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOo00:Lcom/ninja/engine/zz;

    invoke-virtual {p0, v0}, Lcom/google/android/material/timepicker/OooO0o0;->OooOOO0(Lcom/ninja/engine/zz;)V

    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0o0;->OooOoO0:Lcom/google/android/material/timepicker/OooO0Oo;

    invoke-virtual {v0}, Lcom/google/android/material/timepicker/OooO0Oo;->OooO00o()V

    return-void
.end method
