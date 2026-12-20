.class public Lcom/ninja/engine/MF$OooO0Oo;
.super Lcom/ninja/engine/MF$OooO0o0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/MF;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public OooO:F

.field public final OooO00o:Landroid/graphics/Matrix;

.field public final OooO0O0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/MF$OooO0o0;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0OO:F

.field public OooO0Oo:F

.field public OooO0o:F

.field public OooO0o0:F

.field public OooO0oO:F

.field public OooO0oo:F

.field public final OooOO0:Landroid/graphics/Matrix;

.field public OooOO0O:I

.field public OooOO0o:[I

.field public OooOOO0:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 3

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/ninja/engine/MF$OooO0o0;-><init>(Lcom/ninja/engine/MF$OooO00o;)V

    new-instance v1, Landroid/graphics/Matrix;

    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    iput-object v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO00o:Landroid/graphics/Matrix;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    const/4 v1, 0x0

    iput v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0OO:F

    iput v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo:F

    iput v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o0:F

    const/high16 v2, 0x3f800000    # 1.0f

    iput v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o:F

    iput v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oO:F

    iput v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oo:F

    iput v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO:F

    new-instance v1, Landroid/graphics/Matrix;

    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    iput-object v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0:Landroid/graphics/Matrix;

    iput-object v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOOO0:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/MF$OooO0Oo;Lcom/ninja/engine/o00ooo0o;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/MF$OooO0Oo;",
            "Lcom/ninja/engine/o00ooo0o<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/MF$OooO0o0;-><init>(Lcom/ninja/engine/MF$OooO00o;)V

    new-instance v1, Landroid/graphics/Matrix;

    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    iput-object v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO00o:Landroid/graphics/Matrix;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    const/4 v1, 0x0

    iput v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0OO:F

    iput v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo:F

    iput v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o0:F

    const/high16 v2, 0x3f800000    # 1.0f

    iput v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o:F

    iput v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oO:F

    iput v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oo:F

    iput v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO:F

    new-instance v1, Landroid/graphics/Matrix;

    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    iput-object v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0:Landroid/graphics/Matrix;

    iput-object v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOOO0:Ljava/lang/String;

    iget v0, p1, Lcom/ninja/engine/MF$OooO0Oo;->OooO0OO:F

    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0OO:F

    iget v0, p1, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo:F

    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo:F

    iget v0, p1, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o0:F

    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o0:F

    iget v0, p1, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o:F

    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o:F

    iget v0, p1, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oO:F

    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oO:F

    iget v0, p1, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oo:F

    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oo:F

    iget v0, p1, Lcom/ninja/engine/MF$OooO0Oo;->OooO:F

    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO:F

    iget-object v0, p1, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0o:[I

    iput-object v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0o:[I

    iget-object v0, p1, Lcom/ninja/engine/MF$OooO0Oo;->OooOOO0:Ljava/lang/String;

    iput-object v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOOO0:Ljava/lang/String;

    iget v2, p1, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0O:I

    iput v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0O:I

    if-eqz v0, :cond_0

    invoke-virtual {p2, v0, p0}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget-object v0, p1, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0:Landroid/graphics/Matrix;

    invoke-virtual {v1, v0}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    iget-object p1, p1, Lcom/ninja/engine/MF$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_5

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Lcom/ninja/engine/MF$OooO0Oo;

    if-eqz v2, :cond_1

    check-cast v1, Lcom/ninja/engine/MF$OooO0Oo;

    iget-object v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    new-instance v3, Lcom/ninja/engine/MF$OooO0Oo;

    invoke-direct {v3, v1, p2}, Lcom/ninja/engine/MF$OooO0Oo;-><init>(Lcom/ninja/engine/MF$OooO0Oo;Lcom/ninja/engine/o00ooo0o;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_1
    instance-of v2, v1, Lcom/ninja/engine/MF$OooO0OO;

    if-eqz v2, :cond_2

    new-instance v2, Lcom/ninja/engine/MF$OooO0OO;

    check-cast v1, Lcom/ninja/engine/MF$OooO0OO;

    invoke-direct {v2, v1}, Lcom/ninja/engine/MF$OooO0OO;-><init>(Lcom/ninja/engine/MF$OooO0OO;)V

    goto :goto_1

    :cond_2
    instance-of v2, v1, Lcom/ninja/engine/MF$OooO0O0;

    if-eqz v2, :cond_4

    new-instance v2, Lcom/ninja/engine/MF$OooO0O0;

    check-cast v1, Lcom/ninja/engine/MF$OooO0O0;

    invoke-direct {v2, v1}, Lcom/ninja/engine/MF$OooO0O0;-><init>(Lcom/ninja/engine/MF$OooO0O0;)V

    :goto_1
    iget-object v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v1, v2, Lcom/ninja/engine/MF$OooO0o;->OooO0O0:Ljava/lang/String;

    if-eqz v1, :cond_3

    invoke-virtual {p2, v1, v2}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    :goto_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Unknown object in the tree!"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    return-void
.end method


# virtual methods
.method public OooO00o()Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lcom/ninja/engine/MF$OooO0o0;

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/ninja/engine/MF$OooO0o0;->OooO00o()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return v0
.end method

.method public OooO0O0([I)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v0, v2, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lcom/ninja/engine/MF$OooO0o0;

    .line 18
    .line 19
    invoke-virtual {v2, p1}, Lcom/ninja/engine/MF$OooO0o0;->OooO0O0([I)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    or-int/2addr v1, v2

    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return v1
.end method

.method public OooO0OO(Landroid/content/res/Resources;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/o000ooo;->OooOO0O:[I

    .line 2
    .line 3
    invoke-static {p1, p3, p2, v0}, Lcom/ninja/engine/gC;->OooOOoo(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p4}, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o0(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final OooO0Oo()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Matrix;->reset()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0:Landroid/graphics/Matrix;

    .line 7
    .line 8
    iget v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo:F

    .line 9
    .line 10
    neg-float v1, v1

    .line 11
    iget v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o0:F

    .line 12
    .line 13
    neg-float v2, v2

    .line 14
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0:Landroid/graphics/Matrix;

    .line 18
    .line 19
    iget v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o:F

    .line 20
    .line 21
    iget v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oO:F

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0:Landroid/graphics/Matrix;

    .line 27
    .line 28
    iget v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0OO:F

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-virtual {v0, v1, v2, v2}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0:Landroid/graphics/Matrix;

    .line 35
    .line 36
    iget v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oo:F

    .line 37
    .line 38
    iget v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo:F

    .line 39
    .line 40
    add-float/2addr v1, v2

    .line 41
    iget v2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO:F

    .line 42
    .line 43
    iget v3, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o0:F

    .line 44
    .line 45
    add-float/2addr v2, v3

    .line 46
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final OooO0o0(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0o:[I

    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    iget v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0OO:F

    .line 6
    .line 7
    const-string v2, "rotation"

    .line 8
    .line 9
    invoke-static {p1, p2, v2, v0, v1}, Lcom/ninja/engine/gC;->OooOO0(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;IF)F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0OO:F

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iget v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo:F

    .line 17
    .line 18
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo:F

    .line 23
    .line 24
    const/4 v0, 0x2

    .line 25
    iget v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o0:F

    .line 26
    .line 27
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o0:F

    .line 32
    .line 33
    const/4 v0, 0x3

    .line 34
    iget v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o:F

    .line 35
    .line 36
    const-string v2, "scaleX"

    .line 37
    .line 38
    invoke-static {p1, p2, v2, v0, v1}, Lcom/ninja/engine/gC;->OooOO0(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;IF)F

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o:F

    .line 43
    .line 44
    const/4 v0, 0x4

    .line 45
    iget v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oO:F

    .line 46
    .line 47
    const-string v2, "scaleY"

    .line 48
    .line 49
    invoke-static {p1, p2, v2, v0, v1}, Lcom/ninja/engine/gC;->OooOO0(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;IF)F

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oO:F

    .line 54
    .line 55
    const/4 v0, 0x6

    .line 56
    iget v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oo:F

    .line 57
    .line 58
    const-string v2, "translateX"

    .line 59
    .line 60
    invoke-static {p1, p2, v2, v0, v1}, Lcom/ninja/engine/gC;->OooOO0(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;IF)F

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iput v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oo:F

    .line 65
    .line 66
    const/4 v0, 0x7

    .line 67
    iget v1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO:F

    .line 68
    .line 69
    const-string v2, "translateY"

    .line 70
    .line 71
    invoke-static {p1, p2, v2, v0, v1}, Lcom/ninja/engine/gC;->OooOO0(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;IF)F

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    iput p2, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO:F

    .line 76
    .line 77
    const/4 p2, 0x0

    .line 78
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_0

    .line 83
    .line 84
    iput-object p1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOOO0:Ljava/lang/String;

    .line 85
    .line 86
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo()V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public getGroupName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOOO0:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLocalMatrix()Landroid/graphics/Matrix;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooOO0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPivotX()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo:F

    .line 2
    .line 3
    return v0
.end method

.method public getPivotY()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o0:F

    .line 2
    .line 3
    return v0
.end method

.method public getRotation()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0OO:F

    .line 2
    .line 3
    return v0
.end method

.method public getScaleX()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o:F

    .line 2
    .line 3
    return v0
.end method

.method public getScaleY()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oO:F

    .line 2
    .line 3
    return v0
.end method

.method public getTranslateX()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oo:F

    .line 2
    .line 3
    return v0
.end method

.method public getTranslateY()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO:F

    .line 2
    .line 3
    return v0
.end method

.method public setPivotX(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setPivotY(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o0:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o0:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setRotation(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0OO:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0OO:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setScaleX(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0o:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setScaleY(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oO:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oO:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setTranslateX(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oo:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO0oo:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setTranslateY(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO:F

    .line 2
    .line 3
    cmpl-float v0, p1, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/MF$OooO0Oo;->OooO:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/MF$OooO0Oo;->OooO0Oo()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
