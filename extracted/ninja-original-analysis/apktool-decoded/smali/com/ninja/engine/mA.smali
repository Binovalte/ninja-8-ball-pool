.class public final Lcom/ninja/engine/mA;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/inspector/InspectionCompanion;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation build Lcom/ninja/engine/am;
    value = 0x1d
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/view/inspector/InspectionCompanion<",
        "Landroidx/appcompat/widget/Toolbar;",
        ">;"
    }
.end annotation


# instance fields
.field public OooO:I

.field public OooO00o:Z

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:I

.field public OooO0o:I

.field public OooO0o0:I

.field public OooO0oO:I

.field public OooO0oo:I

.field public OooOO0:I

.field public OooOO0O:I

.field public OooOO0o:I

.field public OooOOO:I

.field public OooOOO0:I

.field public OooOOOO:I

.field public OooOOOo:I

.field public OooOOo:I

.field public OooOOo0:I

.field public OooOOoo:I

.field public OooOo0:I

.field public OooOo00:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/mA;->OooO00o:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/appcompat/widget/Toolbar;Landroid/view/inspector/PropertyReader;)V
    .locals 2
    .param p1    # Landroidx/appcompat/widget/Toolbar;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/inspector/PropertyReader;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/mA;->OooO00o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/ninja/engine/mA;->OooO0O0:I

    .line 6
    .line 7
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getCollapseContentDescription()Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget v0, p0, Lcom/ninja/engine/mA;->OooO0OO:I

    .line 15
    .line 16
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getCollapseIcon()Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget v0, p0, Lcom/ninja/engine/mA;->OooO0Oo:I

    .line 24
    .line 25
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getContentInsetEnd()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 30
    .line 31
    .line 32
    iget v0, p0, Lcom/ninja/engine/mA;->OooO0o0:I

    .line 33
    .line 34
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getContentInsetEndWithActions()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 39
    .line 40
    .line 41
    iget v0, p0, Lcom/ninja/engine/mA;->OooO0o:I

    .line 42
    .line 43
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getContentInsetLeft()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 48
    .line 49
    .line 50
    iget v0, p0, Lcom/ninja/engine/mA;->OooO0oO:I

    .line 51
    .line 52
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getContentInsetRight()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 57
    .line 58
    .line 59
    iget v0, p0, Lcom/ninja/engine/mA;->OooO0oo:I

    .line 60
    .line 61
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getContentInsetStart()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 66
    .line 67
    .line 68
    iget v0, p0, Lcom/ninja/engine/mA;->OooO:I

    .line 69
    .line 70
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getContentInsetStartWithNavigation()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 75
    .line 76
    .line 77
    iget v0, p0, Lcom/ninja/engine/mA;->OooOO0:I

    .line 78
    .line 79
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getLogo()Landroid/graphics/drawable/Drawable;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget v0, p0, Lcom/ninja/engine/mA;->OooOO0O:I

    .line 87
    .line 88
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getLogoDescription()Ljava/lang/CharSequence;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    iget v0, p0, Lcom/ninja/engine/mA;->OooOO0o:I

    .line 96
    .line 97
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getMenu()Landroid/view/Menu;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget v0, p0, Lcom/ninja/engine/mA;->OooOOO0:I

    .line 105
    .line 106
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getNavigationContentDescription()Ljava/lang/CharSequence;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    iget v0, p0, Lcom/ninja/engine/mA;->OooOOO:I

    .line 114
    .line 115
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getNavigationIcon()Landroid/graphics/drawable/Drawable;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    iget v0, p0, Lcom/ninja/engine/mA;->OooOOOO:I

    .line 123
    .line 124
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getPopupTheme()I

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/kA;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 129
    .line 130
    .line 131
    iget v0, p0, Lcom/ninja/engine/mA;->OooOOOo:I

    .line 132
    .line 133
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getSubtitle()Ljava/lang/CharSequence;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    iget v0, p0, Lcom/ninja/engine/mA;->OooOOo0:I

    .line 141
    .line 142
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getTitle()Ljava/lang/CharSequence;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    iget v0, p0, Lcom/ninja/engine/mA;->OooOOo:I

    .line 150
    .line 151
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getTitleMarginBottom()I

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 156
    .line 157
    .line 158
    iget v0, p0, Lcom/ninja/engine/mA;->OooOOoo:I

    .line 159
    .line 160
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getTitleMarginEnd()I

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 165
    .line 166
    .line 167
    iget v0, p0, Lcom/ninja/engine/mA;->OooOo00:I

    .line 168
    .line 169
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getTitleMarginStart()I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 174
    .line 175
    .line 176
    iget v0, p0, Lcom/ninja/engine/mA;->OooOo0:I

    .line 177
    .line 178
    invoke-virtual {p1}, Landroidx/appcompat/widget/Toolbar;->getTitleMarginTop()I

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    invoke-static {p2, v0, p1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :cond_0
    invoke-static {}, Lcom/ninja/engine/o00OOOO0;->OooO00o()Landroid/view/inspector/InspectionCompanion$UninitializedPropertyMapException;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    throw p1
.end method

.method public mapProperties(Landroid/view/inspector/PropertyMapper;)V
    .locals 2
    .param p1    # Landroid/view/inspector/PropertyMapper;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const-string v0, "collapseContentDescription"

    .line 2
    .line 3
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o0OO00O:I

    .line 4
    .line 5
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, Lcom/ninja/engine/mA;->OooO0O0:I

    .line 10
    .line 11
    const-string v0, "collapseIcon"

    .line 12
    .line 13
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->oo0o0Oo:I

    .line 14
    .line 15
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Lcom/ninja/engine/mA;->OooO0OO:I

    .line 20
    .line 21
    const-string v0, "contentInsetEnd"

    .line 22
    .line 23
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o00000oo:I

    .line 24
    .line 25
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, Lcom/ninja/engine/mA;->OooO0Oo:I

    .line 30
    .line 31
    const-string v0, "contentInsetEndWithActions"

    .line 32
    .line 33
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o0000:I

    .line 34
    .line 35
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iput v0, p0, Lcom/ninja/engine/mA;->OooO0o0:I

    .line 40
    .line 41
    const-string v0, "contentInsetLeft"

    .line 42
    .line 43
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o0000O00:I

    .line 44
    .line 45
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iput v0, p0, Lcom/ninja/engine/mA;->OooO0o:I

    .line 50
    .line 51
    const-string v0, "contentInsetRight"

    .line 52
    .line 53
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o0000oo:I

    .line 54
    .line 55
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iput v0, p0, Lcom/ninja/engine/mA;->OooO0oO:I

    .line 60
    .line 61
    const-string v0, "contentInsetStart"

    .line 62
    .line 63
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o0000oO:I

    .line 64
    .line 65
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iput v0, p0, Lcom/ninja/engine/mA;->OooO0oo:I

    .line 70
    .line 71
    const-string v0, "contentInsetStartWithNavigation"

    .line 72
    .line 73
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o0000O0:I

    .line 74
    .line 75
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iput v0, p0, Lcom/ninja/engine/mA;->OooO:I

    .line 80
    .line 81
    const-string v0, "logo"

    .line 82
    .line 83
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o000oo00:I

    .line 84
    .line 85
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    iput v0, p0, Lcom/ninja/engine/mA;->OooOO0:I

    .line 90
    .line 91
    const-string v0, "logoDescription"

    .line 92
    .line 93
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o000oo0:I

    .line 94
    .line 95
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    iput v0, p0, Lcom/ninja/engine/mA;->OooOO0O:I

    .line 100
    .line 101
    const-string v0, "menu"

    .line 102
    .line 103
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o000oo:I

    .line 104
    .line 105
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iput v0, p0, Lcom/ninja/engine/mA;->OooOO0o:I

    .line 110
    .line 111
    const-string v0, "navigationContentDescription"

    .line 112
    .line 113
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o000ooO:I

    .line 114
    .line 115
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    iput v0, p0, Lcom/ninja/engine/mA;->OooOOO0:I

    .line 120
    .line 121
    const-string v0, "navigationIcon"

    .line 122
    .line 123
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o000ooOO:I

    .line 124
    .line 125
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    iput v0, p0, Lcom/ninja/engine/mA;->OooOOO:I

    .line 130
    .line 131
    const-string v0, "popupTheme"

    .line 132
    .line 133
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o00O00O:I

    .line 134
    .line 135
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/lA;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    iput v0, p0, Lcom/ninja/engine/mA;->OooOOOO:I

    .line 140
    .line 141
    const-string v0, "subtitle"

    .line 142
    .line 143
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o00O0oOO:I

    .line 144
    .line 145
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    iput v0, p0, Lcom/ninja/engine/mA;->OooOOOo:I

    .line 150
    .line 151
    const-string v0, "title"

    .line 152
    .line 153
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o00OOoo:I

    .line 154
    .line 155
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    iput v0, p0, Lcom/ninja/engine/mA;->OooOOo0:I

    .line 160
    .line 161
    const-string v0, "titleMarginBottom"

    .line 162
    .line 163
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o00OOooo:I

    .line 164
    .line 165
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    iput v0, p0, Lcom/ninja/engine/mA;->OooOOo:I

    .line 170
    .line 171
    const-string v0, "titleMarginEnd"

    .line 172
    .line 173
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o00OoOoO:I

    .line 174
    .line 175
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    iput v0, p0, Lcom/ninja/engine/mA;->OooOOoo:I

    .line 180
    .line 181
    const-string v0, "titleMarginStart"

    .line 182
    .line 183
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o00Oo000:I

    .line 184
    .line 185
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    iput v0, p0, Lcom/ninja/engine/mA;->OooOo00:I

    .line 190
    .line 191
    const-string v0, "titleMarginTop"

    .line 192
    .line 193
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o00Oo00:I

    .line 194
    .line 195
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    iput p1, p0, Lcom/ninja/engine/mA;->OooOo0:I

    .line 200
    .line 201
    const/4 p1, 0x1

    .line 202
    iput-boolean p1, p0, Lcom/ninja/engine/mA;->OooO00o:Z

    .line 203
    .line 204
    return-void
.end method

.method public bridge synthetic readProperties(Ljava/lang/Object;Landroid/view/inspector/PropertyReader;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/inspector/PropertyReader;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .line 1
    check-cast p1, Landroidx/appcompat/widget/Toolbar;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/mA;->OooO00o(Landroidx/appcompat/widget/Toolbar;Landroid/view/inspector/PropertyReader;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
