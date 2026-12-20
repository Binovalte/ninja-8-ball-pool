.class public Lcom/ninja/engine/ooOOoO0O;
.super Lcom/ninja/engine/o00o0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ooOOoO0O$OooO0OO;
    }
.end annotation


# instance fields
.field public OooOo:Landroid/graphics/drawable/Drawable;

.field public OooOo0O:Lcom/ninja/engine/ooOOoO0O$OooO0OO;

.field public OooOo0o:Z

.field public OooOoO:F

.field public OooOoO0:Landroid/graphics/drawable/Drawable;

.field public OooOoOO:F

.field public OooOoo:Landroid/graphics/Path;

.field public OooOoo0:F

.field public OooOooO:Landroid/view/ViewOutlineProvider;

.field public OooOooo:Landroid/graphics/RectF;

.field public Oooo0:F

.field public Oooo000:[Landroid/graphics/drawable/Drawable;

.field public Oooo00O:Landroid/graphics/drawable/LayerDrawable;

.field public Oooo00o:F

.field public Oooo0O0:F

.field public Oooo0OO:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/o00o0;-><init>(Landroid/content/Context;)V

    new-instance v0, Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    invoke-direct {v0}, Lcom/ninja/engine/ooOOoO0O$OooO0OO;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0O:Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0o:Z

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo:Landroid/graphics/drawable/Drawable;

    iput-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO0:Landroid/graphics/drawable/Drawable;

    const/4 v1, 0x0

    iput v1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    iput v1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoOO:F

    const/high16 v1, 0x7fc00000    # Float.NaN

    iput v1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo0:F

    const/4 v2, 0x2

    new-array v2, v2, [Landroid/graphics/drawable/Drawable;

    iput-object v2, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    iput v1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00o:F

    iput v1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0:F

    iput v1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0O0:F

    iput v1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0OO:F

    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/ooOOoO0O;->OooO0o0(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/o00o0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance v0, Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    invoke-direct {v0}, Lcom/ninja/engine/ooOOoO0O$OooO0OO;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0O:Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0o:Z

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo:Landroid/graphics/drawable/Drawable;

    iput-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO0:Landroid/graphics/drawable/Drawable;

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    iput v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoOO:F

    const/high16 v0, 0x7fc00000    # Float.NaN

    iput v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo0:F

    const/4 v1, 0x2

    new-array v1, v1, [Landroid/graphics/drawable/Drawable;

    iput-object v1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    iput v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00o:F

    iput v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0:F

    iput v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0O0:F

    iput v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0OO:F

    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/ooOOoO0O;->OooO0o0(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/o00o0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p3, Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    invoke-direct {p3}, Lcom/ninja/engine/ooOOoO0O$OooO0OO;-><init>()V

    iput-object p3, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0O:Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    const/4 p3, 0x1

    iput-boolean p3, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0o:Z

    const/4 p3, 0x0

    iput-object p3, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo:Landroid/graphics/drawable/Drawable;

    iput-object p3, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO0:Landroid/graphics/drawable/Drawable;

    const/4 p3, 0x0

    iput p3, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    iput p3, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoOO:F

    const/high16 p3, 0x7fc00000    # Float.NaN

    iput p3, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo0:F

    const/4 v0, 0x2

    new-array v0, v0, [Landroid/graphics/drawable/Drawable;

    iput-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    iput p3, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00o:F

    iput p3, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0:F

    iput p3, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0O0:F

    iput p3, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0OO:F

    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/ooOOoO0O;->OooO0o0(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/ooOOoO0O;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoOO:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/ooOOoO0O;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo0:F

    .line 2
    .line 3
    return p0
.end method

.method private OooO0o()V
    .locals 11

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00o:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0:F

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0O0:F

    .line 18
    .line 19
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0OO:F

    .line 26
    .line 27
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00o:F

    .line 35
    .line 36
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/4 v1, 0x0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00o:F

    .line 46
    .line 47
    :goto_0
    iget v2, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0:F

    .line 48
    .line 49
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    iget v2, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0:F

    .line 58
    .line 59
    :goto_1
    iget v3, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0O0:F

    .line 60
    .line 61
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_3

    .line 66
    .line 67
    const/high16 v3, 0x3f800000    # 1.0f

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    iget v3, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0O0:F

    .line 71
    .line 72
    :goto_2
    iget v4, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0OO:F

    .line 73
    .line 74
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_4

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_4
    iget v1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0OO:F

    .line 82
    .line 83
    :goto_3
    new-instance v4, Landroid/graphics/Matrix;

    .line 84
    .line 85
    invoke-direct {v4}, Landroid/graphics/Matrix;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v4}, Landroid/graphics/Matrix;->reset()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    int-to-float v5, v5

    .line 100
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-virtual {v6}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    int-to-float v6, v6

    .line 109
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    int-to-float v7, v7

    .line 114
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    int-to-float v8, v8

    .line 119
    mul-float v9, v5, v8

    .line 120
    .line 121
    mul-float v10, v6, v7

    .line 122
    .line 123
    cmpg-float v9, v9, v10

    .line 124
    .line 125
    if-gez v9, :cond_5

    .line 126
    .line 127
    div-float v9, v7, v5

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_5
    div-float v9, v8, v6

    .line 131
    .line 132
    :goto_4
    mul-float v3, v3, v9

    .line 133
    .line 134
    invoke-virtual {v4, v3, v3}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 135
    .line 136
    .line 137
    mul-float v5, v5, v3

    .line 138
    .line 139
    sub-float v9, v7, v5

    .line 140
    .line 141
    mul-float v0, v0, v9

    .line 142
    .line 143
    add-float/2addr v0, v7

    .line 144
    sub-float/2addr v0, v5

    .line 145
    const/high16 v5, 0x3f000000    # 0.5f

    .line 146
    .line 147
    mul-float v0, v0, v5

    .line 148
    .line 149
    mul-float v3, v3, v6

    .line 150
    .line 151
    sub-float v6, v8, v3

    .line 152
    .line 153
    mul-float v2, v2, v6

    .line 154
    .line 155
    add-float/2addr v2, v8

    .line 156
    sub-float/2addr v2, v3

    .line 157
    mul-float v2, v2, v5

    .line 158
    .line 159
    invoke-virtual {v4, v0, v2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 160
    .line 161
    .line 162
    const/high16 v0, 0x40000000    # 2.0f

    .line 163
    .line 164
    div-float/2addr v7, v0

    .line 165
    div-float/2addr v8, v0

    .line 166
    invoke-virtual {v4, v1, v7, v8}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, v4}, Landroid/widget/ImageView;->setImageMatrix(Landroid/graphics/Matrix;)V

    .line 170
    .line 171
    .line 172
    sget-object v0, Landroid/widget/ImageView$ScaleType;->MATRIX:Landroid/widget/ImageView$ScaleType;

    .line 173
    .line 174
    invoke-virtual {p0, v0}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 175
    .line 176
    .line 177
    return-void
.end method

.method private OooO0o0(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    if-eqz p2, :cond_f

    .line 1
    sget-object v0, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOOO0:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result p2

    sget v0, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOOO:I

    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo:Landroid/graphics/drawable/Drawable;

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p2, :cond_c

    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v2

    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOOoo:I

    const/4 v4, 0x0

    if-ne v2, v3, :cond_0

    invoke-virtual {p1, v2, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    iput v2, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    goto/16 :goto_1

    :cond_0
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOoo0:I

    if-ne v2, v3, :cond_1

    invoke-virtual {p1, v2, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    invoke-virtual {p0, v2}, Lcom/ninja/engine/ooOOoO0O;->setWarmth(F)V

    goto/16 :goto_1

    :cond_1
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOoOo:I

    if-ne v2, v3, :cond_2

    invoke-virtual {p1, v2, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    invoke-virtual {p0, v2}, Lcom/ninja/engine/ooOOoO0O;->setSaturation(F)V

    goto/16 :goto_1

    :cond_2
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOOo:I

    if-ne v2, v3, :cond_3

    invoke-virtual {p1, v2, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    invoke-virtual {p0, v2}, Lcom/ninja/engine/ooOOoO0O;->setContrast(F)V

    goto/16 :goto_1

    :cond_3
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOOOo:I

    if-ne v2, v3, :cond_4

    invoke-virtual {p1, v2, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    invoke-virtual {p0, v2}, Lcom/ninja/engine/ooOOoO0O;->setBrightness(F)V

    goto :goto_1

    :cond_4
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOoO0:I

    if-ne v2, v3, :cond_5

    invoke-virtual {p1, v2, v4}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v2

    invoke-virtual {p0, v2}, Lcom/ninja/engine/ooOOoO0O;->setRound(F)V

    goto :goto_1

    :cond_5
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOoO:I

    if-ne v2, v3, :cond_6

    invoke-virtual {p1, v2, v4}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    invoke-virtual {p0, v2}, Lcom/ninja/engine/ooOOoO0O;->setRoundPercent(F)V

    goto :goto_1

    :cond_6
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOo:I

    if-ne v2, v3, :cond_7

    iget-boolean v3, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0o:Z

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v2

    invoke-direct {p0, v2}, Lcom/ninja/engine/ooOOoO0O;->setOverlay(Z)V

    goto :goto_1

    :cond_7
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOo00:I

    if-ne v2, v3, :cond_8

    iget v3, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00o:F

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    invoke-virtual {p0, v2}, Lcom/ninja/engine/ooOOoO0O;->setImagePanX(F)V

    goto :goto_1

    :cond_8
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOo0:I

    if-ne v2, v3, :cond_9

    iget v3, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0:F

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    invoke-virtual {p0, v2}, Lcom/ninja/engine/ooOOoO0O;->setImagePanY(F)V

    goto :goto_1

    :cond_9
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOo0O:I

    if-ne v2, v3, :cond_a

    iget v3, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0OO:F

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    invoke-virtual {p0, v2}, Lcom/ninja/engine/ooOOoO0O;->setImageRotate(F)V

    goto :goto_1

    :cond_a
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OOOo0o:I

    if-ne v2, v3, :cond_b

    iget v3, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0O0:F

    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v2

    invoke-virtual {p0, v2}, Lcom/ninja/engine/ooOOoO0O;->setImageZoom(F)V

    :cond_b
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_0

    :cond_c
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO0:Landroid/graphics/drawable/Drawable;

    iget-object p2, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo:Landroid/graphics/drawable/Drawable;

    if-eqz p2, :cond_e

    if-eqz p1, :cond_e

    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    iput-object p2, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO0:Landroid/graphics/drawable/Drawable;

    aput-object p2, p1, v0

    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    iget-object p2, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo:Landroid/graphics/drawable/Drawable;

    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p2

    const/4 v1, 0x1

    aput-object p2, p1, v1

    new-instance p1, Landroid/graphics/drawable/LayerDrawable;

    iget-object p2, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    invoke-direct {p1, p2}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00O:Landroid/graphics/drawable/LayerDrawable;

    invoke-virtual {p1, v1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iget p2, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    const/high16 v1, 0x437f0000    # 255.0f

    mul-float p2, p2, v1

    float-to-int p2, p2

    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    iget-boolean p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0o:Z

    if-nez p1, :cond_d

    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00O:Landroid/graphics/drawable/LayerDrawable;

    invoke-virtual {p1, v0}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    const/high16 p2, 0x3f800000    # 1.0f

    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    sub-float/2addr p2, v0

    mul-float p2, p2, v1

    float-to-int p2, p2

    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    :cond_d
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00O:Landroid/graphics/drawable/LayerDrawable;

    invoke-super {p0, p1}, Lcom/ninja/engine/o00o0;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_2

    :cond_e
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO0:Landroid/graphics/drawable/Drawable;

    if-eqz p1, :cond_f

    iget-object p2, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO0:Landroid/graphics/drawable/Drawable;

    aput-object p1, p2, v0

    :cond_f
    :goto_2
    return-void
.end method

.method private OooO0oO()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00o:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0:F

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0O0:F

    .line 18
    .line 19
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0OO:F

    .line 26
    .line 27
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    sget-object v0, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    invoke-direct {p0}, Lcom/ninja/engine/ooOOoO0O;->OooO0o()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private setOverlay(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0o:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .locals 0
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/widget/ImageView;->draw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public getBrightness()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0O:Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/ooOOoO0O$OooO0OO;->OooO0Oo:F

    .line 4
    .line 5
    return v0
.end method

.method public getContrast()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0O:Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/ooOOoO0O$OooO0OO;->OooO0o:F

    .line 4
    .line 5
    return v0
.end method

.method public getCrossfade()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    .line 2
    .line 3
    return v0
.end method

.method public getImagePanX()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00o:F

    .line 2
    .line 3
    return v0
.end method

.method public getImagePanY()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0:F

    .line 2
    .line 3
    return v0
.end method

.method public getImageRotate()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0OO:F

    .line 2
    .line 3
    return v0
.end method

.method public getImageZoom()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0O0:F

    .line 2
    .line 3
    return v0
.end method

.method public getRound()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo0:F

    .line 2
    .line 3
    return v0
.end method

.method public getRoundPercent()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoOO:F

    .line 2
    .line 3
    return v0
.end method

.method public getSaturation()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0O:Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/ooOOoO0O$OooO0OO;->OooO0o0:F

    .line 4
    .line 5
    return v0
.end method

.method public getWarmth()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0O:Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/ooOOoO0O$OooO0OO;->OooO0oO:F

    .line 4
    .line 5
    return v0
.end method

.method public layout(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/ImageView;->layout(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/ninja/engine/ooOOoO0O;->OooO0o()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setAltImageDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iget-object v2, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO0:Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    aput-object v2, v0, v1

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    aput-object p1, v0, v1

    .line 16
    .line 17
    new-instance p1, Landroid/graphics/drawable/LayerDrawable;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    invoke-direct {p1, v0}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00O:Landroid/graphics/drawable/LayerDrawable;

    .line 25
    .line 26
    invoke-super {p0, p1}, Lcom/ninja/engine/o00o0;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 27
    .line 28
    .line 29
    iget p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ooOOoO0O;->setCrossfade(F)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public setAltImageResource(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ooOOoO0O;->setAltImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setBrightness(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0O:Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/ooOOoO0O$OooO0OO;->OooO0Oo:F

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ooOOoO0O$OooO0OO;->OooO0OO(Landroid/widget/ImageView;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setContrast(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0O:Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/ooOOoO0O$OooO0OO;->OooO0o:F

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ooOOoO0O$OooO0OO;->OooO0OO(Landroid/widget/ImageView;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setCrossfade(F)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget-boolean p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0o:Z

    .line 8
    .line 9
    const/high16 v0, 0x437f0000    # 255.0f

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00O:Landroid/graphics/drawable/LayerDrawable;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p1, v1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/high16 v1, 0x3f800000    # 1.0f

    .line 21
    .line 22
    iget v2, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    .line 23
    .line 24
    sub-float/2addr v1, v2

    .line 25
    mul-float v1, v1, v0

    .line 26
    .line 27
    float-to-int v1, v1

    .line 28
    invoke-virtual {p1, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00O:Landroid/graphics/drawable/LayerDrawable;

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    invoke-virtual {p1, v1}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget v1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    .line 39
    .line 40
    mul-float v1, v1, v0

    .line 41
    .line 42
    float-to-int v0, v1

    .line 43
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00O:Landroid/graphics/drawable/LayerDrawable;

    .line 47
    .line 48
    invoke-super {p0, p1}, Lcom/ninja/engine/o00o0;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method

.method public setImageDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO0:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    aput-object p1, v0, v1

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    iget-object v1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    aput-object v1, v0, p1

    .line 22
    .line 23
    new-instance p1, Landroid/graphics/drawable/LayerDrawable;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    invoke-direct {p1, v0}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00O:Landroid/graphics/drawable/LayerDrawable;

    .line 31
    .line 32
    invoke-super {p0, p1}, Lcom/ninja/engine/o00o0;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 33
    .line 34
    .line 35
    iget p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ooOOoO0O;->setCrossfade(F)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/o00o0;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    return-void
.end method

.method public setImagePanX(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00o:F

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/ooOOoO0O;->OooO0oO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setImagePanY(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0:F

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/ooOOoO0O;->OooO0oO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setImageResource(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/o00o0o0O;->OooO0O0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO0:Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    aput-object p1, v0, v1

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    iget-object v1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo:Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    aput-object v1, v0, p1

    .line 28
    .line 29
    new-instance p1, Landroid/graphics/drawable/LayerDrawable;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo000:[Landroid/graphics/drawable/Drawable;

    .line 32
    .line 33
    invoke-direct {p1, v0}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo00O:Landroid/graphics/drawable/LayerDrawable;

    .line 37
    .line 38
    invoke-super {p0, p1}, Lcom/ninja/engine/o00o0;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 39
    .line 40
    .line 41
    iget p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoO:F

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ooOOoO0O;->setCrossfade(F)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-super {p0, p1}, Lcom/ninja/engine/o00o0;->setImageResource(I)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method

.method public setImageRotate(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0OO:F

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/ooOOoO0O;->OooO0oO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setImageZoom(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/ooOOoO0O;->Oooo0O0:F

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/ooOOoO0O;->OooO0oO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setRound(F)V
    .locals 4
    .annotation build Lcom/ninja/engine/am;
        value = 0x15
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo0:F

    .line 8
    .line 9
    iget p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoOO:F

    .line 10
    .line 11
    const/high16 v0, -0x40800000    # -1.0f

    .line 12
    .line 13
    iput v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoOO:F

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ooOOoO0O;->setRoundPercent(F)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo0:F

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x1

    .line 23
    cmpl-float v0, v0, p1

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_0
    iput p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo0:F

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    cmpl-float p1, p1, v3

    .line 34
    .line 35
    if-eqz p1, :cond_5

    .line 36
    .line 37
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo:Landroid/graphics/Path;

    .line 38
    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    new-instance p1, Landroid/graphics/Path;

    .line 42
    .line 43
    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo:Landroid/graphics/Path;

    .line 47
    .line 48
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOooo:Landroid/graphics/RectF;

    .line 49
    .line 50
    if-nez p1, :cond_3

    .line 51
    .line 52
    new-instance p1, Landroid/graphics/RectF;

    .line 53
    .line 54
    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOooo:Landroid/graphics/RectF;

    .line 58
    .line 59
    :cond_3
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOooO:Landroid/view/ViewOutlineProvider;

    .line 60
    .line 61
    if-nez p1, :cond_4

    .line 62
    .line 63
    new-instance p1, Lcom/ninja/engine/ooOOoO0O$OooO0O0;

    .line 64
    .line 65
    invoke-direct {p1, p0}, Lcom/ninja/engine/ooOOoO0O$OooO0O0;-><init>(Lcom/ninja/engine/ooOOoO0O;)V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOooO:Landroid/view/ViewOutlineProvider;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 71
    .line 72
    .line 73
    :cond_4
    invoke-virtual {p0, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    iget-object v2, p0, Lcom/ninja/engine/ooOOoO0O;->OooOooo:Landroid/graphics/RectF;

    .line 85
    .line 86
    int-to-float p1, p1

    .line 87
    int-to-float v1, v1

    .line 88
    invoke-virtual {v2, v3, v3, p1, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo:Landroid/graphics/Path;

    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/graphics/Path;->reset()V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo:Landroid/graphics/Path;

    .line 97
    .line 98
    iget-object v1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOooo:Landroid/graphics/RectF;

    .line 99
    .line 100
    iget v2, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo0:F

    .line 101
    .line 102
    sget-object v3, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 103
    .line 104
    invoke-virtual {p1, v1, v2, v2, v3}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Path$Direction;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_5
    invoke-virtual {p0, v1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 109
    .line 110
    .line 111
    :goto_1
    if-eqz v0, :cond_6

    .line 112
    .line 113
    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    .line 114
    .line 115
    .line 116
    :cond_6
    return-void
.end method

.method public setRoundPercent(F)V
    .locals 5
    .annotation build Lcom/ninja/engine/am;
        value = 0x15
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoOO:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    cmpl-float v0, v0, p1

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    iput p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoOO:F

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    cmpl-float p1, p1, v3

    .line 16
    .line 17
    if-eqz p1, :cond_4

    .line 18
    .line 19
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo:Landroid/graphics/Path;

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    new-instance p1, Landroid/graphics/Path;

    .line 24
    .line 25
    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo:Landroid/graphics/Path;

    .line 29
    .line 30
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOooo:Landroid/graphics/RectF;

    .line 31
    .line 32
    if-nez p1, :cond_2

    .line 33
    .line 34
    new-instance p1, Landroid/graphics/RectF;

    .line 35
    .line 36
    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOooo:Landroid/graphics/RectF;

    .line 40
    .line 41
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOooO:Landroid/view/ViewOutlineProvider;

    .line 42
    .line 43
    if-nez p1, :cond_3

    .line 44
    .line 45
    new-instance p1, Lcom/ninja/engine/ooOOoO0O$OooO00o;

    .line 46
    .line 47
    invoke-direct {p1, p0}, Lcom/ninja/engine/ooOOoO0O$OooO00o;-><init>(Lcom/ninja/engine/ooOOoO0O;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOooO:Landroid/view/ViewOutlineProvider;

    .line 51
    .line 52
    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    invoke-virtual {p0, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    int-to-float v2, v2

    .line 71
    iget v4, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoOO:F

    .line 72
    .line 73
    mul-float v2, v2, v4

    .line 74
    .line 75
    const/high16 v4, 0x40000000    # 2.0f

    .line 76
    .line 77
    div-float/2addr v2, v4

    .line 78
    iget-object v4, p0, Lcom/ninja/engine/ooOOoO0O;->OooOooo:Landroid/graphics/RectF;

    .line 79
    .line 80
    int-to-float p1, p1

    .line 81
    int-to-float v1, v1

    .line 82
    invoke-virtual {v4, v3, v3, p1, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo:Landroid/graphics/Path;

    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/graphics/Path;->reset()V

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOoo:Landroid/graphics/Path;

    .line 91
    .line 92
    iget-object v1, p0, Lcom/ninja/engine/ooOOoO0O;->OooOooo:Landroid/graphics/RectF;

    .line 93
    .line 94
    sget-object v3, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 95
    .line 96
    invoke-virtual {p1, v1, v2, v2, v3}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Path$Direction;)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_4
    invoke-virtual {p0, v1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 101
    .line 102
    .line 103
    :goto_1
    if-eqz v0, :cond_5

    .line 104
    .line 105
    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    .line 106
    .line 107
    .line 108
    :cond_5
    return-void
.end method

.method public setSaturation(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0O:Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/ooOOoO0O$OooO0OO;->OooO0o0:F

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ooOOoO0O$OooO0OO;->OooO0OO(Landroid/widget/ImageView;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setWarmth(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoO0O;->OooOo0O:Lcom/ninja/engine/ooOOoO0O$OooO0OO;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/ooOOoO0O$OooO0OO;->OooO0oO:F

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ooOOoO0O$OooO0OO;->OooO0OO(Landroid/widget/ImageView;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
