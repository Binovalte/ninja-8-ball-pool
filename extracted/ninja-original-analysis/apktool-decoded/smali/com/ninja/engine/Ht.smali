.class public Lcom/ninja/engine/Ht;
.super Lcom/ninja/engine/KH;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Ht$OooO0oO;,
        Lcom/ninja/engine/Ht$OooO;,
        Lcom/ninja/engine/Ht$OooO0oo;,
        Lcom/ninja/engine/Ht$OooOO0;
    }
.end annotation


# static fields
.field public static final o00000:Lcom/ninja/engine/Ht$OooO0oO;

.field public static final o000000:Landroid/animation/TimeInterpolator;

.field public static final o000000O:Landroid/animation/TimeInterpolator;

.field public static final o000000o:Ljava/lang/String; = "android:slide:screenPosition"

.field public static final o00000O:Lcom/ninja/engine/Ht$OooO0oO;

.field public static final o00000O0:Lcom/ninja/engine/Ht$OooO0oO;

.field public static final o00000OO:Lcom/ninja/engine/Ht$OooO0oO;

.field public static final o00000Oo:Lcom/ninja/engine/Ht$OooO0oO;

.field public static final o00000o0:Lcom/ninja/engine/Ht$OooO0oO;


# instance fields
.field public o000OOo:I

.field public o0O0O00:Lcom/ninja/engine/Ht$OooO0oO;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/Ht;->o000000:Landroid/animation/TimeInterpolator;

    .line 7
    .line 8
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/ninja/engine/Ht;->o000000O:Landroid/animation/TimeInterpolator;

    .line 14
    .line 15
    new-instance v0, Lcom/ninja/engine/Ht$OooO00o;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/ninja/engine/Ht$OooO00o;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/ninja/engine/Ht;->o00000:Lcom/ninja/engine/Ht$OooO0oO;

    .line 21
    .line 22
    new-instance v0, Lcom/ninja/engine/Ht$OooO0O0;

    .line 23
    .line 24
    invoke-direct {v0}, Lcom/ninja/engine/Ht$OooO0O0;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lcom/ninja/engine/Ht;->o00000O0:Lcom/ninja/engine/Ht$OooO0oO;

    .line 28
    .line 29
    new-instance v0, Lcom/ninja/engine/Ht$OooO0OO;

    .line 30
    .line 31
    invoke-direct {v0}, Lcom/ninja/engine/Ht$OooO0OO;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lcom/ninja/engine/Ht;->o00000O:Lcom/ninja/engine/Ht$OooO0oO;

    .line 35
    .line 36
    new-instance v0, Lcom/ninja/engine/Ht$OooO0Oo;

    .line 37
    .line 38
    invoke-direct {v0}, Lcom/ninja/engine/Ht$OooO0Oo;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lcom/ninja/engine/Ht;->o00000OO:Lcom/ninja/engine/Ht$OooO0oO;

    .line 42
    .line 43
    new-instance v0, Lcom/ninja/engine/Ht$OooO0o0;

    .line 44
    .line 45
    invoke-direct {v0}, Lcom/ninja/engine/Ht$OooO0o0;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lcom/ninja/engine/Ht;->o00000Oo:Lcom/ninja/engine/Ht$OooO0oO;

    .line 49
    .line 50
    new-instance v0, Lcom/ninja/engine/Ht$OooO0o;

    .line 51
    .line 52
    invoke-direct {v0}, Lcom/ninja/engine/Ht$OooO0o;-><init>()V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lcom/ninja/engine/Ht;->o00000o0:Lcom/ninja/engine/Ht$OooO0oO;

    .line 56
    .line 57
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/KH;-><init>()V

    sget-object v0, Lcom/ninja/engine/Ht;->o00000o0:Lcom/ninja/engine/Ht$OooO0oO;

    iput-object v0, p0, Lcom/ninja/engine/Ht;->o0O0O00:Lcom/ninja/engine/Ht$OooO0oO;

    const/16 v0, 0x50

    iput v0, p0, Lcom/ninja/engine/Ht;->o000OOo:I

    invoke-virtual {p0, v0}, Lcom/ninja/engine/Ht;->o0000OoO(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/KH;-><init>()V

    sget-object v0, Lcom/ninja/engine/Ht;->o00000o0:Lcom/ninja/engine/Ht$OooO0oO;

    iput-object v0, p0, Lcom/ninja/engine/Ht;->o0O0O00:Lcom/ninja/engine/Ht$OooO0oO;

    const/16 v0, 0x50

    iput v0, p0, Lcom/ninja/engine/Ht;->o000OOo:I

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Ht;->o0000OoO(I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/KH;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    sget-object v0, Lcom/ninja/engine/Ht;->o00000o0:Lcom/ninja/engine/Ht$OooO0oO;

    iput-object v0, p0, Lcom/ninja/engine/Ht;->o0O0O00:Lcom/ninja/engine/Ht$OooO0oO;

    const/16 v0, 0x50

    iput v0, p0, Lcom/ninja/engine/Ht;->o000OOo:I

    sget-object v1, Lcom/ninja/engine/xw;->OooO0oo:[I

    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    check-cast p2, Lorg/xmlpull/v1/XmlPullParser;

    const-string v1, "slideEdge"

    const/4 v2, 0x0

    invoke-static {p1, p2, v1, v2, v0}, Lcom/ninja/engine/gC;->OooOO0O(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;II)I

    move-result p2

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {p0, p2}, Lcom/ninja/engine/Ht;->o0000OoO(I)V

    return-void
.end method

.method private o0000O0(Lcom/ninja/engine/DB;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/DB;->OooO0O0:Landroid/view/View;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    new-array v1, v1, [I

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p1, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 10
    .line 11
    const-string v0, "android:slide:screenPosition"

    .line 12
    .line 13
    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public OooOo00(Lcom/ninja/engine/DB;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/KH;->OooOo00(Lcom/ninja/engine/DB;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/ninja/engine/Ht;->o0000O0(Lcom/ninja/engine/DB;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OooOo0o(Lcom/ninja/engine/DB;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/KH;->OooOo0o(Lcom/ninja/engine/DB;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/ninja/engine/Ht;->o0000O0(Lcom/ninja/engine/DB;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public o0000OO0(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;
    .locals 10
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    iget-object p3, p4, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 6
    .line 7
    const-string v0, "android:slide:screenPosition"

    .line 8
    .line 9
    invoke-interface {p3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    check-cast p3, [I

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getTranslationX()F

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    invoke-virtual {p2}, Landroid/view/View;->getTranslationY()F

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    iget-object v0, p0, Lcom/ninja/engine/Ht;->o0O0O00:Lcom/ninja/engine/Ht$OooO0oO;

    .line 24
    .line 25
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/Ht$OooO0oO;->OooO0O0(Landroid/view/ViewGroup;Landroid/view/View;)F

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    iget-object v0, p0, Lcom/ninja/engine/Ht;->o0O0O00:Lcom/ninja/engine/Ht$OooO0oO;

    .line 30
    .line 31
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/Ht$OooO0oO;->OooO00o(Landroid/view/ViewGroup;Landroid/view/View;)F

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    const/4 p1, 0x0

    .line 36
    aget v2, p3, p1

    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    aget v3, p3, p1

    .line 40
    .line 41
    sget-object v8, Lcom/ninja/engine/Ht;->o000000:Landroid/animation/TimeInterpolator;

    .line 42
    .line 43
    move-object v0, p2

    .line 44
    move-object v1, p4

    .line 45
    move-object v9, p0

    .line 46
    invoke-static/range {v0 .. v9}, Lcom/ninja/engine/FB;->OooO00o(Landroid/view/View;Lcom/ninja/engine/DB;IIFFFFLandroid/animation/TimeInterpolator;Lcom/ninja/engine/VA;)Landroid/animation/Animator;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

.method public o0000OOO(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;
    .locals 10
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    iget-object p4, p3, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 6
    .line 7
    const-string v0, "android:slide:screenPosition"

    .line 8
    .line 9
    invoke-interface {p4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p4

    .line 13
    check-cast p4, [I

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getTranslationX()F

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    invoke-virtual {p2}, Landroid/view/View;->getTranslationY()F

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    iget-object v0, p0, Lcom/ninja/engine/Ht;->o0O0O00:Lcom/ninja/engine/Ht$OooO0oO;

    .line 24
    .line 25
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/Ht$OooO0oO;->OooO0O0(Landroid/view/ViewGroup;Landroid/view/View;)F

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    iget-object v0, p0, Lcom/ninja/engine/Ht;->o0O0O00:Lcom/ninja/engine/Ht$OooO0oO;

    .line 30
    .line 31
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/Ht$OooO0oO;->OooO00o(Landroid/view/ViewGroup;Landroid/view/View;)F

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    const/4 p1, 0x0

    .line 36
    aget v2, p4, p1

    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    aget v3, p4, p1

    .line 40
    .line 41
    sget-object v8, Lcom/ninja/engine/Ht;->o000000O:Landroid/animation/TimeInterpolator;

    .line 42
    .line 43
    move-object v0, p2

    .line 44
    move-object v1, p3

    .line 45
    move-object v9, p0

    .line 46
    invoke-static/range {v0 .. v9}, Lcom/ninja/engine/FB;->OooO00o(Landroid/view/View;Lcom/ninja/engine/DB;IIFFFFLandroid/animation/TimeInterpolator;Lcom/ninja/engine/VA;)Landroid/animation/Animator;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

.method public o0000Oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Ht;->o000OOo:I

    .line 2
    .line 3
    return v0
.end method

.method public o0000OoO(I)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p1, v0, :cond_5

    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    if-eq p1, v0, :cond_4

    .line 6
    .line 7
    const/16 v0, 0x30

    .line 8
    .line 9
    if-eq p1, v0, :cond_3

    .line 10
    .line 11
    const/16 v0, 0x50

    .line 12
    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const v0, 0x800003

    .line 16
    .line 17
    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const v0, 0x800005

    .line 21
    .line 22
    .line 23
    if-ne p1, v0, :cond_0

    .line 24
    .line 25
    sget-object v0, Lcom/ninja/engine/Ht;->o00000Oo:Lcom/ninja/engine/Ht$OooO0oO;

    .line 26
    .line 27
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/Ht;->o0O0O00:Lcom/ninja/engine/Ht$OooO0oO;

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 31
    .line 32
    const-string v0, "Invalid slide direction"

    .line 33
    .line 34
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_1
    sget-object v0, Lcom/ninja/engine/Ht;->o00000O0:Lcom/ninja/engine/Ht$OooO0oO;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    sget-object v0, Lcom/ninja/engine/Ht;->o00000o0:Lcom/ninja/engine/Ht$OooO0oO;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    sget-object v0, Lcom/ninja/engine/Ht;->o00000O:Lcom/ninja/engine/Ht$OooO0oO;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_4
    sget-object v0, Lcom/ninja/engine/Ht;->o00000OO:Lcom/ninja/engine/Ht$OooO0oO;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_5
    sget-object v0, Lcom/ninja/engine/Ht;->o00000:Lcom/ninja/engine/Ht$OooO0oO;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :goto_1
    iput p1, p0, Lcom/ninja/engine/Ht;->o000OOo:I

    .line 54
    .line 55
    new-instance v0, Lcom/ninja/engine/Vs;

    .line 56
    .line 57
    invoke-direct {v0}, Lcom/ninja/engine/Vs;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Vs;->OooOO0O(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VA;->o0000(Lcom/ninja/engine/uB;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public o0OoOo0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
