.class public Lcom/ninja/engine/cx;
.super Lcom/ninja/engine/ax;
.source "SourceFile"


# static fields
.field public static final o0OO00O:[[I

.field public static final o0Oo0oo:I


# instance fields
.field public o0OOO0o:Z

.field public final o0ooOO0:Lcom/ninja/engine/oOOoo00o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public o0ooOOo:Landroid/content/res/ColorStateList;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public o0ooOoO:Landroid/content/res/ColorStateList;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOOO;->oO0OooO:I

    .line 2
    .line 3
    sput v0, Lcom/ninja/engine/cx;->o0Oo0oo:I

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    new-array v0, v0, [[I

    .line 7
    .line 8
    const v1, 0x101009e

    .line 9
    .line 10
    .line 11
    const v2, 0x10100a0

    .line 12
    .line 13
    .line 14
    filled-new-array {v1, v2}, [I

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    const/4 v4, 0x0

    .line 19
    aput-object v3, v0, v4

    .line 20
    .line 21
    const v3, -0x10100a0

    .line 22
    .line 23
    .line 24
    filled-new-array {v1, v3}, [I

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v4, 0x1

    .line 29
    aput-object v1, v0, v4

    .line 30
    .line 31
    const v1, -0x101009e

    .line 32
    .line 33
    .line 34
    filled-new-array {v1, v2}, [I

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const/4 v4, 0x2

    .line 39
    aput-object v2, v0, v4

    .line 40
    .line 41
    filled-new-array {v1, v3}, [I

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const/4 v2, 0x3

    .line 46
    aput-object v1, v0, v2

    .line 47
    .line 48
    sput-object v0, Lcom/ninja/engine/cx;->o0OO00O:[[I

    .line 49
    .line 50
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
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/cx;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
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
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->oO00oOOo:I

    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/cx;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 6
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    sget v4, Lcom/ninja/engine/cx;->o0Oo0oo:I

    invoke-static {p1, p2, p3, v4}, Lcom/ninja/engine/s5;->OooO0OO(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/ax;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance p1, Lcom/ninja/engine/oOOoo00o;

    invoke-direct {p1, v0}, Lcom/ninja/engine/oOOoo00o;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lcom/ninja/engine/cx;->o0ooOO0:Lcom/ninja/engine/oOOoo00o;

    sget-object v2, Lcom/ninja/engine/ak$OooOOOO;->oo00OOOO:[I

    const/4 p1, 0x0

    new-array v5, p1, [I

    move-object v1, p2

    move v3, p3

    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Ry;->OooOO0O(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    move-result-object p2

    sget p3, Lcom/ninja/engine/ak$OooOOOO;->oo00OOOo:I

    invoke-virtual {p2, p3, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    iput-boolean p1, p0, Lcom/ninja/engine/cx;->o0OOO0o:Z

    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method private getMaterialThemeColorsThumbTintList()Landroid/content/res/ColorStateList;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/cx;->o0ooOOo:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o00OoOO:I

    .line 6
    .line 7
    invoke-static {p0, v0}, Lcom/ninja/engine/H1;->OooO0Oo(Landroid/view/View;I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sget v1, Lcom/ninja/engine/ak$OooO0OO;->o00OO0O:I

    .line 12
    .line 13
    invoke-static {p0, v1}, Lcom/ninja/engine/H1;->OooO0Oo(Landroid/view/View;I)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    sget v3, Lcom/ninja/engine/ak$OooO0o;->o0oOooo0:I

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iget-object v3, p0, Lcom/ninja/engine/cx;->o0ooOO0:Lcom/ninja/engine/oOOoo00o;

    .line 28
    .line 29
    invoke-virtual {v3}, Lcom/ninja/engine/oOOoo00o;->OooOO0o()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    invoke-static {p0}, Lcom/ninja/engine/qH;->OooOOOo(Landroid/view/View;)F

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    add-float/2addr v2, v3

    .line 40
    :cond_0
    iget-object v3, p0, Lcom/ninja/engine/cx;->o0ooOO0:Lcom/ninja/engine/oOOoo00o;

    .line 41
    .line 42
    invoke-virtual {v3, v0, v2}, Lcom/ninja/engine/oOOoo00o;->OooO0o0(IF)I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    sget-object v3, Lcom/ninja/engine/cx;->o0OO00O:[[I

    .line 47
    .line 48
    array-length v4, v3

    .line 49
    new-array v4, v4, [I

    .line 50
    .line 51
    const/high16 v5, 0x3f800000    # 1.0f

    .line 52
    .line 53
    invoke-static {v0, v1, v5}, Lcom/ninja/engine/H1;->OooOo00(IIF)I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    const/4 v6, 0x0

    .line 58
    aput v5, v4, v6

    .line 59
    .line 60
    const/4 v5, 0x1

    .line 61
    aput v2, v4, v5

    .line 62
    .line 63
    const v5, 0x3ec28f5c    # 0.38f

    .line 64
    .line 65
    .line 66
    invoke-static {v0, v1, v5}, Lcom/ninja/engine/H1;->OooOo00(IIF)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    const/4 v1, 0x2

    .line 71
    aput v0, v4, v1

    .line 72
    .line 73
    const/4 v0, 0x3

    .line 74
    aput v2, v4, v0

    .line 75
    .line 76
    new-instance v0, Landroid/content/res/ColorStateList;

    .line 77
    .line 78
    invoke-direct {v0, v3, v4}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 79
    .line 80
    .line 81
    iput-object v0, p0, Lcom/ninja/engine/cx;->o0ooOOo:Landroid/content/res/ColorStateList;

    .line 82
    .line 83
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/cx;->o0ooOOo:Landroid/content/res/ColorStateList;

    .line 84
    .line 85
    return-object v0
.end method

.method private getMaterialThemeColorsTrackTintList()Landroid/content/res/ColorStateList;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/cx;->o0ooOoO:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/ninja/engine/cx;->o0OO00O:[[I

    .line 6
    .line 7
    array-length v1, v0

    .line 8
    new-array v1, v1, [I

    .line 9
    .line 10
    sget v2, Lcom/ninja/engine/ak$OooO0OO;->o00OoOO:I

    .line 11
    .line 12
    invoke-static {p0, v2}, Lcom/ninja/engine/H1;->OooO0Oo(Landroid/view/View;I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    sget v3, Lcom/ninja/engine/ak$OooO0OO;->o00OO0O:I

    .line 17
    .line 18
    invoke-static {p0, v3}, Lcom/ninja/engine/H1;->OooO0Oo(Landroid/view/View;I)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    sget v4, Lcom/ninja/engine/ak$OooO0OO;->o00OOOoO:I

    .line 23
    .line 24
    invoke-static {p0, v4}, Lcom/ninja/engine/H1;->OooO0Oo(Landroid/view/View;I)I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    const v5, 0x3f0a3d71    # 0.54f

    .line 29
    .line 30
    .line 31
    invoke-static {v2, v3, v5}, Lcom/ninja/engine/H1;->OooOo00(IIF)I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    const/4 v6, 0x0

    .line 36
    aput v5, v1, v6

    .line 37
    .line 38
    const v5, 0x3ea3d70a    # 0.32f

    .line 39
    .line 40
    .line 41
    invoke-static {v2, v4, v5}, Lcom/ninja/engine/H1;->OooOo00(IIF)I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    const/4 v6, 0x1

    .line 46
    aput v5, v1, v6

    .line 47
    .line 48
    const/4 v5, 0x2

    .line 49
    const v6, 0x3df5c28f    # 0.12f

    .line 50
    .line 51
    .line 52
    invoke-static {v2, v3, v6}, Lcom/ninja/engine/H1;->OooOo00(IIF)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    aput v3, v1, v5

    .line 57
    .line 58
    const/4 v3, 0x3

    .line 59
    invoke-static {v2, v4, v6}, Lcom/ninja/engine/H1;->OooOo00(IIF)I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    aput v2, v1, v3

    .line 64
    .line 65
    new-instance v2, Landroid/content/res/ColorStateList;

    .line 66
    .line 67
    invoke-direct {v2, v0, v1}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 68
    .line 69
    .line 70
    iput-object v2, p0, Lcom/ninja/engine/cx;->o0ooOoO:Landroid/content/res/ColorStateList;

    .line 71
    .line 72
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/cx;->o0ooOoO:Landroid/content/res/ColorStateList;

    .line 73
    .line 74
    return-object v0
.end method


# virtual methods
.method public OooOOo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/cx;->o0OOO0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/CompoundButton;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/ninja/engine/cx;->o0OOO0o:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/ninja/engine/ax;->getThumbTintList()Landroid/content/res/ColorStateList;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/ninja/engine/cx;->getMaterialThemeColorsThumbTintList()Landroid/content/res/ColorStateList;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, Lcom/ninja/engine/ax;->setThumbTintList(Landroid/content/res/ColorStateList;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/cx;->o0OOO0o:Z

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/ninja/engine/ax;->getTrackTintList()Landroid/content/res/ColorStateList;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    invoke-direct {p0}, Lcom/ninja/engine/cx;->getMaterialThemeColorsTrackTintList()Landroid/content/res/ColorStateList;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p0, v0}, Lcom/ninja/engine/ax;->setTrackTintList(Landroid/content/res/ColorStateList;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public setUseMaterialThemeColors(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/cx;->o0OOO0o:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/ninja/engine/cx;->getMaterialThemeColorsThumbTintList()Landroid/content/res/ColorStateList;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ax;->setThumbTintList(Landroid/content/res/ColorStateList;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lcom/ninja/engine/cx;->getMaterialThemeColorsTrackTintList()Landroid/content/res/ColorStateList;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ax;->setTrackTintList(Landroid/content/res/ColorStateList;)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ax;->setThumbTintList(Landroid/content/res/ColorStateList;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :goto_1
    return-void
.end method
