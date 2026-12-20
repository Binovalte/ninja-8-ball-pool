.class public Lcom/ninja/engine/O1;
.super Landroidx/recyclerview/widget/RecyclerView$OooOOOO;
.source "SourceFile"


# static fields
.field public static final OooO:I = 0x0

.field public static final OooOO0:I = 0x1

.field public static final OooOO0O:I


# instance fields
.field public OooO00o:Landroid/graphics/drawable/Drawable;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0O0:I

.field public OooO0OO:I
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation
.end field

.field public OooO0Oo:I

.field public OooO0o:I

.field public OooO0o0:I

.field public OooO0oO:Z

.field public final OooO0oo:Landroid/graphics/Rect;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOOO;->oO0oO00:I

    .line 2
    .line 3
    sput v0, Lcom/ninja/engine/O1;->OooOO0O:I

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0, p2}, Lcom/ninja/engine/O1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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

    .line 2
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0o0OO0o:I

    invoke-direct {p0, p1, p2, v0, p3}, Lcom/ninja/engine/O1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 7
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOOOO;-><init>()V

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/O1;->OooO0oo:Landroid/graphics/Rect;

    sget-object v3, Lcom/ninja/engine/ak$OooOOOO;->oOOOO0OO:[I

    sget v5, Lcom/ninja/engine/O1;->OooOO0O:I

    const/4 v0, 0x0

    new-array v6, v0, [I

    move-object v1, p1

    move-object v2, p2

    move v4, p3

    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object p2

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oOOOO000:I

    invoke-static {p1, p2, p3}, Lcom/ninja/engine/i5;->OooO00o(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result p3

    iput p3, p0, Lcom/ninja/engine/O1;->OooO0OO:I

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oOOOO00O:I

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    sget v1, Lcom/ninja/engine/ak$OooO0o;->o0OOooO:I

    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    invoke-virtual {p2, p3, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/O1;->OooO0O0:I

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOOoo00:I

    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/O1;->OooO0o0:I

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOOO00:I

    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/O1;->OooO0o:I

    sget p1, Lcom/ninja/engine/ak$OooOOOO;->oOOOO00o:I

    const/4 p3, 0x1

    invoke-virtual {p2, p1, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    iput-boolean p1, p0, Lcom/ninja/engine/O1;->OooO0oO:Z

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    new-instance p1, Landroid/graphics/drawable/ShapeDrawable;

    invoke-direct {p1}, Landroid/graphics/drawable/ShapeDrawable;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/O1;->OooO00o:Landroid/graphics/drawable/Drawable;

    iget p1, p0, Lcom/ninja/engine/O1;->OooO0OO:I

    invoke-virtual {p0, p1}, Lcom/ninja/engine/O1;->OooOo00(I)V

    invoke-virtual {p0, p4}, Lcom/ninja/engine/O1;->OooOoo(I)V

    return-void
.end method


# virtual methods
.method public OooO(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget p3, p0, Lcom/ninja/engine/O1;->OooO0Oo:I

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    if-ne p3, v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/O1;->OooOOO0(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/O1;->OooOO0o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method public OooO0oO(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$OooOooO;)V
    .locals 0
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroidx/recyclerview/widget/RecyclerView$OooOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p4, 0x0

    .line 2
    invoke-virtual {p1, p4, p4, p4, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, p3, p2}, Lcom/ninja/engine/O1;->OooOooo(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_2

    .line 10
    .line 11
    iget p2, p0, Lcom/ninja/engine/O1;->OooO0Oo:I

    .line 12
    .line 13
    const/4 p4, 0x1

    .line 14
    if-ne p2, p4, :cond_0

    .line 15
    .line 16
    iget p2, p0, Lcom/ninja/engine/O1;->OooO0O0:I

    .line 17
    .line 18
    iput p2, p1, Landroid/graphics/Rect;->bottom:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {p3}, Lcom/ninja/engine/qH;->OooOOoo(Landroid/view/View;)Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_1

    .line 26
    .line 27
    iget p2, p0, Lcom/ninja/engine/O1;->OooO0O0:I

    .line 28
    .line 29
    iput p2, p1, Landroid/graphics/Rect;->left:I

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget p2, p0, Lcom/ninja/engine/O1;->OooO0O0:I

    .line 33
    .line 34
    iput p2, p1, Landroid/graphics/Rect;->right:I

    .line 35
    .line 36
    :cond_2
    :goto_0
    return-void
.end method

.method public final OooOO0o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 9
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getClipToPadding()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/view/View;->getPaddingTop()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {p2}, Landroid/view/View;->getPaddingBottom()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    sub-int/2addr v2, v3

    .line 24
    invoke-virtual {p2}, Landroid/view/View;->getPaddingLeft()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    invoke-virtual {p2}, Landroid/view/View;->getPaddingRight()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    sub-int/2addr v4, v5

    .line 37
    invoke-virtual {p1, v3, v0, v4, v2}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/4 v0, 0x0

    .line 46
    :goto_0
    iget v3, p0, Lcom/ninja/engine/O1;->OooO0o0:I

    .line 47
    .line 48
    add-int/2addr v0, v3

    .line 49
    iget v3, p0, Lcom/ninja/engine/O1;->OooO0o:I

    .line 50
    .line 51
    sub-int/2addr v2, v3

    .line 52
    invoke-static {p2}, Lcom/ninja/engine/qH;->OooOOoo(Landroid/view/View;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    :goto_1
    if-ge v1, v4, :cond_3

    .line 61
    .line 62
    invoke-virtual {p2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {p0, p2, v5}, Lcom/ninja/engine/O1;->OooOooo(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-eqz v6, :cond_2

    .line 71
    .line 72
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    iget-object v7, p0, Lcom/ninja/engine/O1;->OooO0oo:Landroid/graphics/Rect;

    .line 77
    .line 78
    invoke-virtual {v6, v5, v7}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Ooooo0o(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5}, Landroid/view/View;->getTranslationX()F

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    iget-object v7, p0, Lcom/ninja/engine/O1;->OooO0oo:Landroid/graphics/Rect;

    .line 90
    .line 91
    if-eqz v3, :cond_1

    .line 92
    .line 93
    iget v7, v7, Landroid/graphics/Rect;->left:I

    .line 94
    .line 95
    add-int/2addr v7, v6

    .line 96
    iget v6, p0, Lcom/ninja/engine/O1;->OooO0O0:I

    .line 97
    .line 98
    add-int/2addr v6, v7

    .line 99
    goto :goto_2

    .line 100
    :cond_1
    iget v7, v7, Landroid/graphics/Rect;->right:I

    .line 101
    .line 102
    add-int/2addr v6, v7

    .line 103
    iget v7, p0, Lcom/ninja/engine/O1;->OooO0O0:I

    .line 104
    .line 105
    sub-int v7, v6, v7

    .line 106
    .line 107
    :goto_2
    iget-object v8, p0, Lcom/ninja/engine/O1;->OooO00o:Landroid/graphics/drawable/Drawable;

    .line 108
    .line 109
    invoke-virtual {v8, v7, v0, v6, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v5}, Landroid/view/View;->getAlpha()F

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    const/high16 v6, 0x437f0000    # 255.0f

    .line 117
    .line 118
    mul-float v5, v5, v6

    .line 119
    .line 120
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    iget-object v6, p0, Lcom/ninja/engine/O1;->OooO00o:Landroid/graphics/drawable/Drawable;

    .line 125
    .line 126
    invoke-virtual {v6, v5}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 127
    .line 128
    .line 129
    iget-object v5, p0, Lcom/ninja/engine/O1;->OooO00o:Landroid/graphics/drawable/Drawable;

    .line 130
    .line 131
    invoke-virtual {v5, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 132
    .line 133
    .line 134
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_3
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 138
    .line 139
    .line 140
    return-void
.end method

.method public OooOOO()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/O1;->OooO0OO:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooOOO0(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 8
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getClipToPadding()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/view/View;->getPaddingLeft()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {p2}, Landroid/view/View;->getPaddingRight()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    sub-int/2addr v2, v3

    .line 24
    invoke-virtual {p2}, Landroid/view/View;->getPaddingTop()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    invoke-virtual {p2}, Landroid/view/View;->getPaddingBottom()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    sub-int/2addr v4, v5

    .line 37
    invoke-virtual {p1, v0, v3, v2, v4}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/4 v0, 0x0

    .line 46
    :goto_0
    invoke-static {p2}, Lcom/ninja/engine/qH;->OooOOoo(Landroid/view/View;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_1

    .line 51
    .line 52
    iget v4, p0, Lcom/ninja/engine/O1;->OooO0o:I

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    iget v4, p0, Lcom/ninja/engine/O1;->OooO0o0:I

    .line 56
    .line 57
    :goto_1
    add-int/2addr v0, v4

    .line 58
    if-eqz v3, :cond_2

    .line 59
    .line 60
    iget v3, p0, Lcom/ninja/engine/O1;->OooO0o0:I

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    iget v3, p0, Lcom/ninja/engine/O1;->OooO0o:I

    .line 64
    .line 65
    :goto_2
    sub-int/2addr v2, v3

    .line 66
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    :goto_3
    if-ge v1, v3, :cond_4

    .line 71
    .line 72
    invoke-virtual {p2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {p0, p2, v4}, Lcom/ninja/engine/O1;->OooOooo(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)Z

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-eqz v5, :cond_3

    .line 81
    .line 82
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$OooOOOo;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    iget-object v6, p0, Lcom/ninja/engine/O1;->OooO0oo:Landroid/graphics/Rect;

    .line 87
    .line 88
    invoke-virtual {v5, v4, v6}, Landroidx/recyclerview/widget/RecyclerView$OooOOOo;->Ooooo0o(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 89
    .line 90
    .line 91
    iget-object v5, p0, Lcom/ninja/engine/O1;->OooO0oo:Landroid/graphics/Rect;

    .line 92
    .line 93
    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    .line 94
    .line 95
    invoke-virtual {v4}, Landroid/view/View;->getTranslationY()F

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    add-int/2addr v5, v6

    .line 104
    iget v6, p0, Lcom/ninja/engine/O1;->OooO0O0:I

    .line 105
    .line 106
    sub-int v6, v5, v6

    .line 107
    .line 108
    iget-object v7, p0, Lcom/ninja/engine/O1;->OooO00o:Landroid/graphics/drawable/Drawable;

    .line 109
    .line 110
    invoke-virtual {v7, v0, v6, v2, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v4}, Landroid/view/View;->getAlpha()F

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    const/high16 v5, 0x437f0000    # 255.0f

    .line 118
    .line 119
    mul-float v4, v4, v5

    .line 120
    .line 121
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    iget-object v5, p0, Lcom/ninja/engine/O1;->OooO00o:Landroid/graphics/drawable/Drawable;

    .line 126
    .line 127
    invoke-virtual {v5, v4}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 128
    .line 129
    .line 130
    iget-object v4, p0, Lcom/ninja/engine/O1;->OooO00o:Landroid/graphics/drawable/Drawable;

    .line 131
    .line 132
    invoke-virtual {v4, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 133
    .line 134
    .line 135
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_4
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 139
    .line 140
    .line 141
    return-void
.end method

.method public OooOOOO()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/O1;->OooO0o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOo()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/O1;->OooO0o0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/O1;->OooO0Oo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOo0()I
    .locals 1
    .annotation build Lcom/ninja/engine/yi;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/O1;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOoo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/O1;->OooO0oO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOo(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/O1;->OooO0o0:I

    .line 2
    .line 3
    return-void
.end method

.method public OooOo0(Landroid/content/Context;I)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOOOOoo;
        .end annotation
    .end param

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/oO0O0oO;->OooO0oO(Landroid/content/Context;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/ninja/engine/O1;->OooOo00(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOo00(I)V
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/O1;->OooO0OO:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/O1;->OooO00o:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/oOOOOoO;->OooOOo(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/ninja/engine/O1;->OooO00o:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    invoke-static {v0, p1}, Lcom/ninja/engine/oOOOOoO;->OooOOO(Landroid/graphics/drawable/Drawable;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public OooOo0O(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/O1;->OooO0o:I

    .line 2
    .line 3
    return-void
.end method

.method public OooOo0o(Landroid/content/Context;I)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/O1;->OooOo0O(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OooOoO(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/O1;->OooO0O0:I

    .line 2
    .line 3
    return-void
.end method

.method public OooOoO0(Landroid/content/Context;I)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/O1;->OooOo(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OooOoOO(Landroid/content/Context;I)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/O1;->OooOoO(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OooOoo(I)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "Invalid orientation: "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p1, ". It should be either HORIZONTAL or VERTICAL"

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0

    .line 35
    :cond_1
    :goto_0
    iput p1, p0, Lcom/ninja/engine/O1;->OooO0Oo:I

    .line 36
    .line 37
    return-void
.end method

.method public OooOoo0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/O1;->OooO0oO:Z

    .line 2
    .line 3
    return-void
.end method

.method public OooOooO(ILandroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z
    .locals 0
    .param p2    # Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final OooOooo(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)Z
    .locals 4
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->o0ooOO0(Landroid/view/View;)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$OooO0oo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooO0oO()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    sub-int/2addr v2, v1

    .line 18
    if-ne p2, v2, :cond_0

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v2, 0x0

    .line 23
    :goto_0
    const/4 v3, -0x1

    .line 24
    if-eq p2, v3, :cond_2

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    iget-boolean v2, p0, Lcom/ninja/engine/O1;->OooO0oO:Z

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    :cond_1
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/O1;->OooOooO(ILandroidx/recyclerview/widget/RecyclerView$OooO0oo;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    :cond_2
    return v0
.end method
