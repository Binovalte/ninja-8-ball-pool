.class public Lcom/ninja/engine/nd;
.super Lcom/ninja/engine/o00o0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/nd$OooO0O0;
    }
.end annotation


# static fields
.field public static final Oooo0o:I = 0x5

.field public static final Oooo0oO:I = 0x14

.field public static final Oooo0oo:I = 0x101


# instance fields
.field public OooOo:Landroid/graphics/Bitmap;

.field public OooOo0O:Landroid/graphics/Paint;

.field public OooOo0o:Landroid/graphics/Bitmap;

.field public OooOoO:Landroid/graphics/Paint;

.field public OooOoO0:I

.field public OooOoOO:Landroid/graphics/RectF;

.field public OooOoo:Landroidx/palette/graphics/Palette;

.field public OooOoo0:I

.field public OooOooO:I

.field public OooOooo:Landroid/os/AsyncTask;

.field public Oooo0:Lcom/ninja/engine/nd$OooO0O0;

.field public Oooo000:I

.field public Oooo00O:I

.field public Oooo00o:I

.field public Oooo0O0:I

.field public Oooo0OO:Landroid/graphics/drawable/Drawable;

.field public Oooo0o0:Landroidx/palette/graphics/Palette$PaletteAsyncListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/o00o0;-><init>(Landroid/content/Context;)V

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOo0O:Landroid/graphics/Paint;

    const/16 p1, 0x190

    iput p1, p0, Lcom/ninja/engine/nd;->OooOoO0:I

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOoO:Landroid/graphics/Paint;

    const/16 p1, 0x28

    iput p1, p0, Lcom/ninja/engine/nd;->OooOoo0:I

    const/4 p1, -0x1

    iput p1, p0, Lcom/ninja/engine/nd;->OooOooO:I

    const/4 p1, 0x0

    iput p1, p0, Lcom/ninja/engine/nd;->Oooo0O0:I

    new-instance p1, Lcom/ninja/engine/nd$OooO00o;

    invoke-direct {p1, p0}, Lcom/ninja/engine/nd$OooO00o;-><init>(Lcom/ninja/engine/nd;)V

    iput-object p1, p0, Lcom/ninja/engine/nd;->Oooo0o0:Landroidx/palette/graphics/Palette$PaletteAsyncListener;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/nd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/o00o0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3}, Landroid/graphics/Paint;-><init>()V

    iput-object p3, p0, Lcom/ninja/engine/nd;->OooOo0O:Landroid/graphics/Paint;

    const/16 p3, 0x190

    iput p3, p0, Lcom/ninja/engine/nd;->OooOoO0:I

    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3}, Landroid/graphics/Paint;-><init>()V

    iput-object p3, p0, Lcom/ninja/engine/nd;->OooOoO:Landroid/graphics/Paint;

    const/16 p3, 0x28

    iput p3, p0, Lcom/ninja/engine/nd;->OooOoo0:I

    const/4 p3, -0x1

    iput p3, p0, Lcom/ninja/engine/nd;->OooOooO:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/nd;->Oooo0O0:I

    new-instance v1, Lcom/ninja/engine/nd$OooO00o;

    invoke-direct {v1, p0}, Lcom/ninja/engine/nd$OooO00o;-><init>(Lcom/ninja/engine/nd;)V

    iput-object v1, p0, Lcom/ninja/engine/nd;->Oooo0o0:Landroidx/palette/graphics/Palette$PaletteAsyncListener;

    sget-object v1, Lcom/ninja/engine/ck$OooOO0o;->o00ooo0:[I

    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/ninja/engine/ck$OooOO0o;->o00oooo0:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    iput-object p2, p0, Lcom/ninja/engine/nd;->Oooo0OO:Landroid/graphics/drawable/Drawable;

    sget p2, Lcom/ninja/engine/ck$OooOO0o;->o00oooOo:I

    iget v1, p0, Lcom/ninja/engine/nd;->Oooo000:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/ninja/engine/nd;->Oooo000:I

    sget p2, Lcom/ninja/engine/ck$OooOO0o;->o00oooOO:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    iput p2, p0, Lcom/ninja/engine/nd;->OooOooO:I

    sget p2, Lcom/ninja/engine/ck$OooOO0o;->o00ooo0O:I

    const/4 p3, 0x5

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/ninja/engine/nd;->Oooo00O:I

    sget p2, Lcom/ninja/engine/ck$OooOO0o;->o00ooo0o:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/ninja/engine/nd;->Oooo00o:I

    sget p2, Lcom/ninja/engine/ck$OooOO0o;->o00oooO:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/ninja/engine/nd;->Oooo0O0:I

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0}, Lcom/ninja/engine/nd;->OooOOo0()V

    return-void
.end method

.method public static synthetic OooO(Lcom/ninja/engine/nd;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/nd;->Oooo00O:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/nd;)Landroidx/palette/graphics/Palette;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/nd;Landroidx/palette/graphics/Palette;)Landroidx/palette/graphics/Palette;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic OooO0o(Lcom/ninja/engine/nd;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/nd;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0oO(Lcom/ninja/engine/nd;)Lcom/ninja/engine/nd$OooO0O0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0oo(Lcom/ninja/engine/nd;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/nd;->Oooo00O:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOO0(Lcom/ninja/engine/nd;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/nd;->Oooo00o:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOO0O(Lcom/ninja/engine/nd;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/nd;->Oooo00o:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooOO0o(Lcom/ninja/engine/nd;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/nd;->Oooo000:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOOO(Lcom/ninja/engine/nd;)Landroid/graphics/Paint;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/nd;->OooOoO:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooOOO0(Lcom/ninja/engine/nd;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/nd;->Oooo000:I

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public final OooOOOO(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-lez v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-gtz v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 24
    .line 25
    invoke-static {v0, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    iget v3, p0, Lcom/ninja/engine/nd;->OooOoo0:I

    .line 34
    .line 35
    mul-int/lit8 v3, v3, 0x2

    .line 36
    .line 37
    sub-int/2addr v2, v3

    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    iget v4, p0, Lcom/ninja/engine/nd;->OooOoo0:I

    .line 43
    .line 44
    mul-int/lit8 v4, v4, 0x2

    .line 45
    .line 46
    sub-int/2addr v3, v4

    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-static {p1, v2, v3, v4}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-instance v2, Landroid/graphics/Canvas;

    .line 53
    .line 54
    invoke-direct {v2, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 55
    .line 56
    .line 57
    new-instance v3, Landroid/graphics/RectF;

    .line 58
    .line 59
    iget v4, p0, Lcom/ninja/engine/nd;->OooOoo0:I

    .line 60
    .line 61
    int-to-float v5, v4

    .line 62
    int-to-float v4, v4

    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    iget v7, p0, Lcom/ninja/engine/nd;->OooOoo0:I

    .line 68
    .line 69
    sub-int/2addr v6, v7

    .line 70
    int-to-float v6, v6

    .line 71
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    iget v8, p0, Lcom/ninja/engine/nd;->OooOoo0:I

    .line 76
    .line 77
    sub-int/2addr v7, v8

    .line 78
    int-to-float v7, v7

    .line 79
    invoke-direct {v3, v5, v4, v6, v7}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 80
    .line 81
    .line 82
    int-to-float p2, p2

    .line 83
    iget-object v4, p0, Lcom/ninja/engine/nd;->OooOo0O:Landroid/graphics/Paint;

    .line 84
    .line 85
    invoke-virtual {v2, v3, p2, p2, v4}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 86
    .line 87
    .line 88
    iget-object p2, p0, Lcom/ninja/engine/nd;->OooOo0O:Landroid/graphics/Paint;

    .line 89
    .line 90
    new-instance v3, Landroid/graphics/PorterDuffXfermode;

    .line 91
    .line 92
    sget-object v4, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 93
    .line 94
    invoke-direct {v3, v4}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 98
    .line 99
    .line 100
    iget p2, p0, Lcom/ninja/engine/nd;->OooOoo0:I

    .line 101
    .line 102
    int-to-float v3, p2

    .line 103
    int-to-float p2, p2

    .line 104
    iget-object v4, p0, Lcom/ninja/engine/nd;->OooOo0O:Landroid/graphics/Paint;

    .line 105
    .line 106
    invoke-virtual {v2, p1, v3, p2, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 107
    .line 108
    .line 109
    iget-object p1, p0, Lcom/ninja/engine/nd;->OooOo0O:Landroid/graphics/Paint;

    .line 110
    .line 111
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 112
    .line 113
    .line 114
    return-object v0

    .line 115
    :cond_1
    :goto_0
    return-object v1
.end method

.method public final OooOOOo(Landroid/graphics/drawable/Drawable;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 13
    .line 14
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Landroid/graphics/Canvas;

    .line 19
    .line 20
    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-virtual {p1, v4, v4, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/ninja/engine/nd;->OooOo0o:Landroid/graphics/Bitmap;

    .line 39
    .line 40
    return-void
.end method

.method public final OooOOo(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, Landroidx/palette/graphics/Palette;->from(Landroid/graphics/Bitmap;)Landroidx/palette/graphics/Palette$Builder;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/ninja/engine/nd;->Oooo0o0:Landroidx/palette/graphics/Palette$PaletteAsyncListener;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroidx/palette/graphics/Palette$Builder;->generate(Landroidx/palette/graphics/Palette$PaletteAsyncListener;)Landroid/os/AsyncTask;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOooo:Landroid/os/AsyncTask;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final OooOOo0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOo0O:Landroid/graphics/Paint;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOo0O:Landroid/graphics/Paint;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0, v1, v0}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lcom/ninja/engine/nd;->OooOoO:Landroid/graphics/Paint;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lcom/ninja/engine/nd;->OooOoO:Landroid/graphics/Paint;

    .line 22
    .line 23
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/ninja/engine/nd;->OooOoO:Landroid/graphics/Paint;

    .line 27
    .line 28
    iget v2, p0, Lcom/ninja/engine/nd;->Oooo000:I

    .line 29
    .line 30
    int-to-float v2, v2

    .line 31
    const/high16 v3, 0x40a00000    # 5.0f

    .line 32
    .line 33
    const v4, -0x333334

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2, v3, v3, v4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 37
    .line 38
    .line 39
    new-instance v1, Lcom/ninja/engine/nd$OooO0O0;

    .line 40
    .line 41
    invoke-direct {v1, p0, v0}, Lcom/ninja/engine/nd$OooO0O0;-><init>(Lcom/ninja/engine/nd;Lcom/ninja/engine/nd$OooO00o;)V

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 45
    .line 46
    iget-object v0, p0, Lcom/ninja/engine/nd;->Oooo0OO:Landroid/graphics/drawable/Drawable;

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0, v0}, Lcom/ninja/engine/nd;->OooOOOo(Landroid/graphics/drawable/Drawable;)V

    .line 51
    .line 52
    .line 53
    iget v0, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 54
    .line 55
    const/4 v1, -0x1

    .line 56
    if-eq v0, v1, :cond_0

    .line 57
    .line 58
    iget-object v0, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 59
    .line 60
    const/16 v1, 0x101

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOo0o:Landroid/graphics/Bitmap;

    .line 67
    .line 68
    invoke-virtual {p0, v0}, Lcom/ninja/engine/nd;->OooOOo(Landroid/graphics/Bitmap;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    :goto_0
    return-void
.end method

.method public final OooOOoo(II)I
    .locals 2

    .line 1
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/high16 v1, 0x40000000    # 2.0f

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    if-nez v0, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOo:Landroid/graphics/Bitmap;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 p2, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_2
    const/high16 p2, -0x80000000

    .line 24
    .line 25
    if-ne v0, p2, :cond_3

    .line 26
    .line 27
    iget p2, p0, Lcom/ninja/engine/nd;->OooOoO0:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_3
    move p2, p1

    .line 31
    :goto_0
    if-ge p2, p1, :cond_4

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_4
    move p1, p2

    .line 35
    :goto_1
    return p1
.end method

.method public OooOo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getLightVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getLightVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 25
    .line 26
    const/16 v1, 0x101

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public OooOo0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDarkVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDarkVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 25
    .line 26
    const/16 v1, 0x101

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public OooOo00()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDarkMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDarkMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 25
    .line 26
    const/16 v1, 0x101

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public OooOo0O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDominantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDominantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 25
    .line 26
    const/16 v1, 0x101

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public OooOo0o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getLightMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getLightMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 25
    .line 26
    const/16 v1, 0x101

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public OooOoO(II)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/nd;->Oooo00O:I

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/nd;->Oooo00o:I

    .line 4
    .line 5
    iget-object p1, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 6
    .line 7
    const/16 p2, 0x101

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public OooOoO0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 25
    .line 26
    const/16 v1, 0x101

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public OooOoOO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 25
    .line 26
    const/16 v1, 0x101

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public getDarkMutedColor()[I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDarkMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDarkMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getTitleTextColor()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette;->getDarkMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette$Swatch;->getBodyTextColor()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iget-object v2, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 33
    .line 34
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette;->getDarkMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    filled-new-array {v0, v1, v2}, [I

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 48
    return-object v0
.end method

.method public getDarkVibrantColor()[I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDarkVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDarkVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getTitleTextColor()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette;->getDarkVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette$Swatch;->getBodyTextColor()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iget-object v2, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 33
    .line 34
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette;->getDarkVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    filled-new-array {v0, v1, v2}, [I

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 48
    return-object v0
.end method

.method public getDominantColor()[I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDominantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDominantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getTitleTextColor()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette;->getDominantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette$Swatch;->getBodyTextColor()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iget-object v2, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 33
    .line 34
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette;->getDominantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    filled-new-array {v0, v1, v2}, [I

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 48
    return-object v0
.end method

.method public getLightMutedColor()[I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getLightMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getLightMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getTitleTextColor()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette;->getLightMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette$Swatch;->getBodyTextColor()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iget-object v2, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 33
    .line 34
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette;->getLightMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    filled-new-array {v0, v1, v2}, [I

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 48
    return-object v0
.end method

.method public getLightVibrantColor()[I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getLightVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getLightVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getTitleTextColor()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette;->getLightVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette$Swatch;->getBodyTextColor()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iget-object v2, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 33
    .line 34
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette;->getLightVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    filled-new-array {v0, v1, v2}, [I

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 48
    return-object v0
.end method

.method public getMutedColor()[I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getTitleTextColor()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette;->getMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette$Swatch;->getBodyTextColor()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iget-object v2, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 33
    .line 34
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette;->getMutedSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    filled-new-array {v0, v1, v2}, [I

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 48
    return-object v0
.end method

.method public getRoundedRadius()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/nd;->Oooo0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public getShadowColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 2
    .line 3
    return v0
.end method

.method public getShadowRadius()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/nd;->Oooo000:I

    .line 2
    .line 3
    return v0
.end method

.method public getVibrantColor()[I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getTitleTextColor()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette;->getVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroidx/palette/graphics/Palette$Swatch;->getBodyTextColor()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iget-object v2, p0, Lcom/ninja/engine/nd;->OooOoo:Landroidx/palette/graphics/Palette;

    .line 33
    .line 34
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette;->getVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    filled-new-array {v0, v1, v2}, [I

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 48
    return-object v0
.end method

.method public onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/ImageView;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOo:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOoOO:Landroid/graphics/RectF;

    .line 6
    .line 7
    iget v1, p0, Lcom/ninja/engine/nd;->Oooo0O0:I

    .line 8
    .line 9
    int-to-float v2, v1

    .line 10
    int-to-float v1, v1

    .line 11
    iget-object v3, p0, Lcom/ninja/engine/nd;->OooOoO:Landroid/graphics/Paint;

    .line 12
    .line 13
    invoke-virtual {p1, v0, v2, v1, v3}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOo:Landroid/graphics/Bitmap;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {p1, v0, v2, v2, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget p1, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 24
    .line 25
    const/4 v0, -0x1

    .line 26
    if-eq p1, v0, :cond_1

    .line 27
    .line 28
    iget-object p1, p0, Lcom/ninja/engine/nd;->OooOooo:Landroid/os/AsyncTask;

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p1, v0}, Landroid/os/AsyncTask;->cancel(Z)Z

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public onMeasure(II)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/nd;->OooOoO0:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/2addr v0, v1

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    add-int/2addr v0, v1

    .line 13
    iget v1, p0, Lcom/ninja/engine/nd;->OooOoO0:I

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    add-int/2addr v1, v2

    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    add-int/2addr v1, v2

    .line 25
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/nd;->OooOOoo(II)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-virtual {p0, v1, p2}, Lcom/ninja/engine/nd;->OooOOoo(II)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/ImageView;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Landroid/graphics/RectF;

    .line 5
    .line 6
    iget p2, p0, Lcom/ninja/engine/nd;->OooOoo0:I

    .line 7
    .line 8
    int-to-float p3, p2

    .line 9
    int-to-float p2, p2

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result p4

    .line 14
    iget v0, p0, Lcom/ninja/engine/nd;->OooOoo0:I

    .line 15
    .line 16
    sub-int/2addr p4, v0

    .line 17
    int-to-float p4, p4

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget v1, p0, Lcom/ninja/engine/nd;->OooOoo0:I

    .line 23
    .line 24
    sub-int/2addr v0, v1

    .line 25
    int-to-float v0, v0

    .line 26
    invoke-direct {p1, p3, p2, p4, v0}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOoOO:Landroid/graphics/RectF;

    .line 30
    .line 31
    iget-object p1, p0, Lcom/ninja/engine/nd;->OooOo:Landroid/graphics/Bitmap;

    .line 32
    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    iget-object p1, p0, Lcom/ninja/engine/nd;->OooOo0o:Landroid/graphics/Bitmap;

    .line 36
    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    iget p2, p0, Lcom/ninja/engine/nd;->Oooo0O0:I

    .line 40
    .line 41
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/nd;->OooOOOO(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOo:Landroid/graphics/Bitmap;

    .line 46
    .line 47
    iget-object p1, p0, Lcom/ninja/engine/nd;->OooOo0o:Landroid/graphics/Bitmap;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lcom/ninja/engine/nd;->OooOOo(Landroid/graphics/Bitmap;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    return-void
.end method

.method public setImageBitmap(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    :try_start_0
    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOo0o:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/nd;->Oooo0O0:I

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/nd;->OooOOOO(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/ninja/engine/nd;->OooOo:Landroid/graphics/Bitmap;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/ninja/engine/nd;->OooOOo(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public setImageDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/nd;->OooOOOo(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/nd;->OooOo0o:Landroid/graphics/Bitmap;

    .line 5
    .line 6
    iget v0, p0, Lcom/ninja/engine/nd;->Oooo0O0:I

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/nd;->OooOOOO(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOo:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    iget-object p1, p0, Lcom/ninja/engine/nd;->OooOo0o:Landroid/graphics/Bitmap;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/ninja/engine/nd;->OooOOo(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception p1

    .line 21
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public setImageResource(I)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOo0o:Landroid/graphics/Bitmap;

    .line 10
    .line 11
    iget v0, p0, Lcom/ninja/engine/nd;->Oooo0O0:I

    .line 12
    .line 13
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/nd;->OooOOOO(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOo:Landroid/graphics/Bitmap;

    .line 18
    .line 19
    iget-object p1, p0, Lcom/ninja/engine/nd;->OooOo0o:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/ninja/engine/nd;->OooOOo(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception p1

    .line 26
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public setImageURI(Landroid/net/Uri;)V
    .locals 1
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p1}, Landroid/provider/MediaStore$Images$Media;->getBitmap(Landroid/content/ContentResolver;Landroid/net/Uri;)Landroid/graphics/Bitmap;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOo0o:Landroid/graphics/Bitmap;

    .line 14
    .line 15
    iget v0, p0, Lcom/ninja/engine/nd;->Oooo0O0:I

    .line 16
    .line 17
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/nd;->OooOOOO(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOo:Landroid/graphics/Bitmap;

    .line 22
    .line 23
    iget-object p1, p0, Lcom/ninja/engine/nd;->OooOo0o:Landroid/graphics/Bitmap;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/ninja/engine/nd;->OooOOo(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception p1

    .line 30
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public setRoundedRadius(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/nd;->OooOo0o:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Lcom/ninja/engine/nd;->Oooo0O0:I

    .line 7
    .line 8
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/nd;->OooOOOO(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/ninja/engine/nd;->OooOo:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    iget-object p1, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 15
    .line 16
    const/16 v0, 0x101

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public setShadowColor(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/ninja/engine/nd;->OooOooO:I

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 4
    .line 5
    const/16 v0, 0x101

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setShadowRadius(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/ninja/engine/nd;->Oooo000:I

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/nd;->Oooo0:Lcom/ninja/engine/nd$OooO0O0;

    .line 4
    .line 5
    const/16 v0, 0x101

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method
