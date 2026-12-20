.class public Lcom/ninja/engine/Pw$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Pw;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation


# static fields
.field public static final Oooo0:I = 0x0

.field public static final Oooo00O:I = 0x0

.field public static final Oooo00o:I = 0x0

.field public static final Oooo0O0:I = 0x0

.field public static final Oooo0OO:I = 0x0

.field public static final Oooo0o:Z = true

.field public static final Oooo0o0:Z = false

.field public static final Oooo0oO:Z = true


# instance fields
.field public OooO:I

.field public OooO00o:Landroid/view/Menu;

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:I

.field public OooO0o:Z

.field public OooO0o0:I

.field public OooO0oO:Z

.field public OooO0oo:Z

.field public OooOO0:I

.field public OooOO0O:Ljava/lang/CharSequence;

.field public OooOO0o:Ljava/lang/CharSequence;

.field public OooOOO:C

.field public OooOOO0:I

.field public OooOOOO:I

.field public OooOOOo:C

.field public OooOOo:I

.field public OooOOo0:I

.field public OooOOoo:Z

.field public OooOo:Ljava/lang/String;

.field public OooOo0:Z

.field public OooOo00:Z

.field public OooOo0O:I

.field public OooOo0o:I

.field public OooOoO:Ljava/lang/String;

.field public OooOoO0:Ljava/lang/String;

.field public OooOoOO:Lcom/ninja/engine/o000OO00;

.field public OooOoo:Ljava/lang/CharSequence;

.field public OooOoo0:Ljava/lang/CharSequence;

.field public OooOooO:Landroid/content/res/ColorStateList;

.field public OooOooo:Landroid/graphics/PorterDuff$Mode;

.field public final synthetic Oooo000:Lcom/ninja/engine/Pw;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Pw;Landroid/view/Menu;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x10
        }
        names = {
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Pw$OooO0O0;->Oooo000:Lcom/ninja/engine/Pw;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOooO:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOooo:Landroid/graphics/PorterDuff$Mode;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO00o:Landroid/view/Menu;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/Pw$OooO0O0;->OooO0oo()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final OooO(Landroid/view/MenuItem;)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOoo:Z

    .line 2
    .line 3
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-boolean v1, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOo00:Z

    .line 8
    .line 9
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-boolean v1, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOo0:Z

    .line 14
    .line 15
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget v1, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOo:I

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x1

    .line 23
    if-lt v1, v3, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v1, 0x0

    .line 28
    :goto_0
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setCheckable(Z)Landroid/view/MenuItem;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOO0o:Ljava/lang/CharSequence;

    .line 33
    .line 34
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setTitleCondensed(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget v1, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOO0:I

    .line 39
    .line 40
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setIcon(I)Landroid/view/MenuItem;

    .line 41
    .line 42
    .line 43
    iget v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOo0O:I

    .line 44
    .line 45
    if-ltz v0, :cond_1

    .line 46
    .line 47
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOoO:Ljava/lang/String;

    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->Oooo000:Lcom/ninja/engine/Pw;

    .line 55
    .line 56
    iget-object v0, v0, Lcom/ninja/engine/Pw;->OooO0OO:Landroid/content/Context;

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/content/Context;->isRestricted()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_2

    .line 63
    .line 64
    new-instance v0, Lcom/ninja/engine/Pw$OooO00o;

    .line 65
    .line 66
    iget-object v1, p0, Lcom/ninja/engine/Pw$OooO0O0;->Oooo000:Lcom/ninja/engine/Pw;

    .line 67
    .line 68
    invoke-virtual {v1}, Lcom/ninja/engine/Pw;->OooO0O0()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iget-object v4, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOoO:Ljava/lang/String;

    .line 73
    .line 74
    invoke-direct {v0, v1, v4}, Lcom/ninja/engine/Pw$OooO00o;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 82
    .line 83
    const-string v0, "The android:onClick attribute cannot be used within a restricted context"

    .line 84
    .line 85
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p1

    .line 89
    :cond_3
    :goto_1
    iget v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOo:I

    .line 90
    .line 91
    const/4 v1, 0x2

    .line 92
    if-lt v0, v1, :cond_5

    .line 93
    .line 94
    instance-of v0, p1, Landroidx/appcompat/view/menu/OooO0oo;

    .line 95
    .line 96
    if-eqz v0, :cond_4

    .line 97
    .line 98
    move-object v0, p1

    .line 99
    check-cast v0, Landroidx/appcompat/view/menu/OooO0oo;

    .line 100
    .line 101
    invoke-virtual {v0, v3}, Landroidx/appcompat/view/menu/OooO0oo;->OooOo0o(Z)V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_4
    instance-of v0, p1, Lcom/ninja/engine/e6;

    .line 106
    .line 107
    if-eqz v0, :cond_5

    .line 108
    .line 109
    move-object v0, p1

    .line 110
    check-cast v0, Lcom/ninja/engine/e6;

    .line 111
    .line 112
    invoke-virtual {v0, v3}, Lcom/ninja/engine/e6;->OooOO0(Z)V

    .line 113
    .line 114
    .line 115
    :cond_5
    :goto_2
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOo:Ljava/lang/String;

    .line 116
    .line 117
    if-eqz v0, :cond_6

    .line 118
    .line 119
    sget-object v1, Lcom/ninja/engine/Pw;->OooOO0:[Ljava/lang/Class;

    .line 120
    .line 121
    iget-object v2, p0, Lcom/ninja/engine/Pw$OooO0O0;->Oooo000:Lcom/ninja/engine/Pw;

    .line 122
    .line 123
    iget-object v2, v2, Lcom/ninja/engine/Pw;->OooO00o:[Ljava/lang/Object;

    .line 124
    .line 125
    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/Pw$OooO0O0;->OooO0o0(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Landroid/view/View;

    .line 130
    .line 131
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setActionView(Landroid/view/View;)Landroid/view/MenuItem;

    .line 132
    .line 133
    .line 134
    const/4 v2, 0x1

    .line 135
    :cond_6
    iget v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOo0o:I

    .line 136
    .line 137
    if-lez v0, :cond_7

    .line 138
    .line 139
    if-nez v2, :cond_7

    .line 140
    .line 141
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setActionView(I)Landroid/view/MenuItem;

    .line 142
    .line 143
    .line 144
    :cond_7
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOoOO:Lcom/ninja/engine/o000OO00;

    .line 145
    .line 146
    if-eqz v0, :cond_8

    .line 147
    .line 148
    invoke-static {p1, v0}, Lcom/ninja/engine/c6;->OooOO0o(Landroid/view/MenuItem;Lcom/ninja/engine/o000OO00;)Landroid/view/MenuItem;

    .line 149
    .line 150
    .line 151
    :cond_8
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOoo0:Ljava/lang/CharSequence;

    .line 152
    .line 153
    invoke-static {p1, v0}, Lcom/ninja/engine/c6;->OooOOOo(Landroid/view/MenuItem;Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOoo:Ljava/lang/CharSequence;

    .line 157
    .line 158
    invoke-static {p1, v0}, Lcom/ninja/engine/c6;->OooOo0o(Landroid/view/MenuItem;Ljava/lang/CharSequence;)V

    .line 159
    .line 160
    .line 161
    iget-char v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOO:C

    .line 162
    .line 163
    iget v1, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOOO:I

    .line 164
    .line 165
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/c6;->OooOOOO(Landroid/view/MenuItem;CI)V

    .line 166
    .line 167
    .line 168
    iget-char v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOOo:C

    .line 169
    .line 170
    iget v1, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOo0:I

    .line 171
    .line 172
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/c6;->OooOOoo(Landroid/view/MenuItem;CI)V

    .line 173
    .line 174
    .line 175
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOooo:Landroid/graphics/PorterDuff$Mode;

    .line 176
    .line 177
    if-eqz v0, :cond_9

    .line 178
    .line 179
    invoke-static {p1, v0}, Lcom/ninja/engine/c6;->OooOOo(Landroid/view/MenuItem;Landroid/graphics/PorterDuff$Mode;)V

    .line 180
    .line 181
    .line 182
    :cond_9
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOooO:Landroid/content/res/ColorStateList;

    .line 183
    .line 184
    if-eqz v0, :cond_a

    .line 185
    .line 186
    invoke-static {p1, v0}, Lcom/ninja/engine/c6;->OooOOo0(Landroid/view/MenuItem;Landroid/content/res/ColorStateList;)V

    .line 187
    .line 188
    .line 189
    :cond_a
    return-void
.end method

.method public OooO00o()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0oo:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO00o:Landroid/view/Menu;

    .line 5
    .line 6
    iget v1, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0O0:I

    .line 7
    .line 8
    iget v2, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO:I

    .line 9
    .line 10
    iget v3, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOO0:I

    .line 11
    .line 12
    iget-object v4, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOO0O:Ljava/lang/CharSequence;

    .line 13
    .line 14
    invoke-interface {v0, v1, v2, v3, v4}, Landroid/view/Menu;->add(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Pw$OooO0O0;->OooO(Landroid/view/MenuItem;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public OooO0O0()Landroid/view/SubMenu;
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0oo:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO00o:Landroid/view/Menu;

    .line 5
    .line 6
    iget v1, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0O0:I

    .line 7
    .line 8
    iget v2, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO:I

    .line 9
    .line 10
    iget v3, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOO0:I

    .line 11
    .line 12
    iget-object v4, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOO0O:Ljava/lang/CharSequence;

    .line 13
    .line 14
    invoke-interface {v0, v1, v2, v3, v4}, Landroid/view/Menu;->addSubMenu(IIILjava/lang/CharSequence;)Landroid/view/SubMenu;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Landroid/view/SubMenu;->getItem()Landroid/view/MenuItem;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p0, v1}, Lcom/ninja/engine/Pw$OooO0O0;->OooO(Landroid/view/MenuItem;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final OooO0OO(Ljava/lang/String;)C
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public OooO0Oo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0oo:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o(Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->Oooo000:Lcom/ninja/engine/Pw;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/Pw;->OooO0OO:Landroid/content/Context;

    .line 4
    .line 5
    sget-object v1, Lcom/ninja/engine/yj$OooOOO0;->o00OoOO0:[I

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00OoOOO:I

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0O0:I

    .line 19
    .line 20
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00OoOo0:I

    .line 21
    .line 22
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0OO:I

    .line 27
    .line 28
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00OoOo:I

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0Oo:I

    .line 35
    .line 36
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00OoOoo:I

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0o0:I

    .line 43
    .line 44
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00OoOOo:I

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iput-boolean v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0o:Z

    .line 52
    .line 53
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00OoOO:I

    .line 54
    .line 55
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iput-boolean v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0oO:Z

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final OooO0o0(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Class<",
            "*>;[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->Oooo000:Lcom/ninja/engine/Pw;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/Pw;->OooO0OO:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {p1, v1, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p2, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    return-object p1

    .line 27
    :catch_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string p3, "Cannot instantiate class: "

    .line 33
    .line 34
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    return-object p1
.end method

.method public OooO0oO(Landroid/util/AttributeSet;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->Oooo000:Lcom/ninja/engine/Pw;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/Pw;->OooO0OO:Landroid/content/Context;

    .line 4
    .line 5
    sget-object v1, Lcom/ninja/engine/yj$OooOOO0;->o00Ooo00:[I

    .line 6
    .line 7
    invoke-static {v0, p1, v1}, Lcom/ninja/engine/Sz;->Oooo000(Landroid/content/Context;Landroid/util/AttributeSet;[I)Lcom/ninja/engine/Sz;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00Ooo0o:I

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO:I

    .line 19
    .line 20
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00OooOO:I

    .line 21
    .line 22
    iget v2, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0OO:I

    .line 23
    .line 24
    invoke-virtual {p1, v0, v2}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    sget v2, Lcom/ninja/engine/yj$OooOOO0;->o00OooOo:I

    .line 29
    .line 30
    iget v3, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0Oo:I

    .line 31
    .line 32
    invoke-virtual {p1, v2, v3}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    const/high16 v3, -0x10000

    .line 37
    .line 38
    and-int/2addr v0, v3

    .line 39
    const v3, 0xffff

    .line 40
    .line 41
    .line 42
    and-int/2addr v2, v3

    .line 43
    or-int/2addr v0, v2

    .line 44
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOO0:I

    .line 45
    .line 46
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o0O00o0:I

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOo(I)Ljava/lang/CharSequence;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOO0O:Ljava/lang/CharSequence;

    .line 53
    .line 54
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00OoooO:I

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOo(I)Ljava/lang/CharSequence;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOO0o:Ljava/lang/CharSequence;

    .line 61
    .line 62
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00Ooo0:I

    .line 63
    .line 64
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOO0:I

    .line 69
    .line 70
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00Ooooo:I

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOo0o(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Pw$OooO0O0;->OooO0OO(Ljava/lang/String;)C

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    iput-char v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOO:C

    .line 81
    .line 82
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o00O0:I

    .line 83
    .line 84
    const/16 v2, 0x1000

    .line 85
    .line 86
    invoke-virtual {p1, v0, v2}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOOO:I

    .line 91
    .line 92
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o0000:I

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOo0o(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Pw$OooO0O0;->OooO0OO(Ljava/lang/String;)C

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    iput-char v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOOo:C

    .line 103
    .line 104
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o00oO:I

    .line 105
    .line 106
    invoke-virtual {p1, v0, v2}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOo0:I

    .line 111
    .line 112
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o000:I

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_0

    .line 119
    .line 120
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o000:I

    .line 121
    .line 122
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    :goto_0
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOo:I

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_0
    iget v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0o0:I

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :goto_1
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00OooO0:I

    .line 133
    .line 134
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    iput-boolean v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOOoo:Z

    .line 139
    .line 140
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00OooO:I

    .line 141
    .line 142
    iget-boolean v2, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0o:Z

    .line 143
    .line 144
    invoke-virtual {p1, v0, v2}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    iput-boolean v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOo00:Z

    .line 149
    .line 150
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00Ooo0O:I

    .line 151
    .line 152
    iget-boolean v2, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0oO:Z

    .line 153
    .line 154
    invoke-virtual {p1, v0, v2}, Lcom/ninja/engine/Sz;->OooO00o(IZ)Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    iput-boolean v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOo0:Z

    .line 159
    .line 160
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o00oo:I

    .line 161
    .line 162
    const/4 v2, -0x1

    .line 163
    invoke-virtual {p1, v0, v2}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOo0O:I

    .line 168
    .line 169
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o000O:I

    .line 170
    .line 171
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOo0o(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    iput-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOoO:Ljava/lang/String;

    .line 176
    .line 177
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o000o:I

    .line 178
    .line 179
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/Sz;->OooOo0(II)I

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOo0o:I

    .line 184
    .line 185
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o00:I

    .line 186
    .line 187
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOo0o(I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    iput-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOo:Ljava/lang/String;

    .line 192
    .line 193
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->oo00oO:I

    .line 194
    .line 195
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOo0o(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    iput-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOoO0:Ljava/lang/String;

    .line 200
    .line 201
    const/4 v3, 0x0

    .line 202
    if-eqz v0, :cond_1

    .line 203
    .line 204
    iget v4, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOo0o:I

    .line 205
    .line 206
    if-nez v4, :cond_1

    .line 207
    .line 208
    iget-object v4, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOo:Ljava/lang/String;

    .line 209
    .line 210
    if-nez v4, :cond_1

    .line 211
    .line 212
    sget-object v4, Lcom/ninja/engine/Pw;->OooOO0O:[Ljava/lang/Class;

    .line 213
    .line 214
    iget-object v5, p0, Lcom/ninja/engine/Pw$OooO0O0;->Oooo000:Lcom/ninja/engine/Pw;

    .line 215
    .line 216
    iget-object v5, v5, Lcom/ninja/engine/Pw;->OooO0O0:[Ljava/lang/Object;

    .line 217
    .line 218
    invoke-virtual {p0, v0, v4, v5}, Lcom/ninja/engine/Pw$OooO0O0;->OooO0o0(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    check-cast v0, Lcom/ninja/engine/o000OO00;

    .line 223
    .line 224
    iput-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOoOO:Lcom/ninja/engine/o000OO00;

    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_1
    iput-object v3, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOoOO:Lcom/ninja/engine/o000OO00;

    .line 228
    .line 229
    :goto_2
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o00Oo:I

    .line 230
    .line 231
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOo(I)Ljava/lang/CharSequence;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    iput-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOoo0:Ljava/lang/CharSequence;

    .line 236
    .line 237
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o0:I

    .line 238
    .line 239
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOo(I)Ljava/lang/CharSequence;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    iput-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOoo:Ljava/lang/CharSequence;

    .line 244
    .line 245
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o00o:I

    .line 246
    .line 247
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    if-eqz v0, :cond_2

    .line 252
    .line 253
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o00o:I

    .line 254
    .line 255
    invoke-virtual {p1, v0, v2}, Lcom/ninja/engine/Sz;->OooOOOO(II)I

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    iget-object v2, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOooo:Landroid/graphics/PorterDuff$Mode;

    .line 260
    .line 261
    invoke-static {v0, v2}, Lcom/ninja/engine/oOOOoOO;->OooO0o0(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    iput-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOooo:Landroid/graphics/PorterDuff$Mode;

    .line 266
    .line 267
    goto :goto_3

    .line 268
    :cond_2
    iput-object v3, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOooo:Landroid/graphics/PorterDuff$Mode;

    .line 269
    .line 270
    :goto_3
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o00o0:I

    .line 271
    .line 272
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    if-eqz v0, :cond_3

    .line 277
    .line 278
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o00o00o0:I

    .line 279
    .line 280
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Sz;->OooO0Oo(I)Landroid/content/res/ColorStateList;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    iput-object v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOooO:Landroid/content/res/ColorStateList;

    .line 285
    .line 286
    goto :goto_4

    .line 287
    :cond_3
    iput-object v3, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooOooO:Landroid/content/res/ColorStateList;

    .line 288
    .line 289
    :goto_4
    invoke-virtual {p1}, Lcom/ninja/engine/Sz;->Oooo0()V

    .line 290
    .line 291
    .line 292
    iput-boolean v1, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0oo:Z

    .line 293
    .line 294
    return-void
.end method

.method public OooO0oo()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0O0:I

    .line 3
    .line 4
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0OO:I

    .line 5
    .line 6
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0Oo:I

    .line 7
    .line 8
    iput v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0o0:I

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0o:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/ninja/engine/Pw$OooO0O0;->OooO0oO:Z

    .line 14
    .line 15
    return-void
.end method
