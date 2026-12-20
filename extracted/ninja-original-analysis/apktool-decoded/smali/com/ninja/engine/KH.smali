.class public abstract Lcom/ninja/engine/KH;
.super Lcom/ninja/engine/VA;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/KH$OooO0Oo;,
        Lcom/ninja/engine/KH$OooO0OO;,
        Lcom/ninja/engine/KH$OooO00o;,
        Lcom/ninja/engine/KH$OooO0O0;
    }
.end annotation


# static fields
.field public static final o0OO00O:I = 0x2

.field public static final o0OOO0o:Ljava/lang/String; = "android:visibility:screenLocation"

.field public static final o0Oo0oo:I = 0x1

.field public static final o0ooOOo:Ljava/lang/String; = "android:visibility:visibility"

.field public static final o0ooOoO:Ljava/lang/String; = "android:visibility:parent"

.field public static final oo0o0Oo:[Ljava/lang/String;


# instance fields
.field public o0ooOO0:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "android:visibility:visibility"

    .line 2
    .line 3
    const-string v1, "android:visibility:parent"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/KH;->oo0o0Oo:[Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/VA;-><init>()V

    const/4 v0, 0x3

    iput v0, p0, Lcom/ninja/engine/KH;->o0ooOO0:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/VA;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x3

    iput v0, p0, Lcom/ninja/engine/KH;->o0ooOO0:I

    sget-object v0, Lcom/ninja/engine/xw;->OooO0o0:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    check-cast p2, Landroid/content/res/XmlResourceParser;

    const-string v0, "transitionVisibilityMode"

    const/4 v1, 0x0

    invoke-static {p1, p2, v0, v1, v1}, Lcom/ninja/engine/gC;->OooOO0O(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;II)I

    move-result p2

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    if-eqz p2, :cond_0

    invoke-virtual {p0, p2}, Lcom/ninja/engine/KH;->o0000Oo0(I)V

    :cond_0
    return-void
.end method

.method private o0000O0(Lcom/ninja/engine/DB;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/DB;->OooO0O0:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p1, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "android:visibility:visibility"

    .line 14
    .line 15
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    iget-object v0, p1, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 19
    .line 20
    iget-object v1, p1, Lcom/ninja/engine/DB;->OooO0O0:Landroid/view/View;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "android:visibility:parent"

    .line 27
    .line 28
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x2

    .line 32
    new-array v0, v0, [I

    .line 33
    .line 34
    iget-object v1, p1, Lcom/ninja/engine/DB;->OooO0O0:Landroid/view/View;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p1, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 40
    .line 41
    const-string v1, "android:visibility:screenLocation"

    .line 42
    .line 43
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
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
    invoke-direct {p0, p1}, Lcom/ninja/engine/KH;->o0000O0(Lcom/ninja/engine/DB;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooOo0o(Lcom/ninja/engine/DB;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/KH;->o0000O0(Lcom/ninja/engine/DB;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooOoo0(Landroid/view/ViewGroup;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;
    .locals 8
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p3}, Lcom/ninja/engine/KH;->o000OO(Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Lcom/ninja/engine/KH$OooO0Oo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO00o:Z

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    iget-object v1, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0o0:Landroid/view/ViewGroup;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget-object v1, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0o:Landroid/view/ViewGroup;

    .line 14
    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    :cond_0
    iget-boolean v1, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0O0:Z

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget v5, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0OO:I

    .line 22
    .line 23
    iget v7, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0Oo:I

    .line 24
    .line 25
    move-object v2, p0

    .line 26
    move-object v3, p1

    .line 27
    move-object v4, p2

    .line 28
    move-object v6, p3

    .line 29
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/KH;->o0000OO(Landroid/view/ViewGroup;Lcom/ninja/engine/DB;ILcom/ninja/engine/DB;I)Landroid/animation/Animator;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_1
    iget v3, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0OO:I

    .line 35
    .line 36
    iget v5, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0Oo:I

    .line 37
    .line 38
    move-object v0, p0

    .line 39
    move-object v1, p1

    .line 40
    move-object v2, p2

    .line 41
    move-object v4, p3

    .line 42
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/KH;->o0000OOo(Landroid/view/ViewGroup;Lcom/ninja/engine/DB;ILcom/ninja/engine/DB;I)Landroid/animation/Animator;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1

    .line 47
    :cond_2
    const/4 p1, 0x0

    .line 48
    return-object p1
.end method

.method public Oooooo()[Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/KH;->oo0o0Oo:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0000O(Lcom/ninja/engine/DB;)Z
    .locals 3
    .param p1    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p1, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 6
    .line 7
    const-string v2, "android:visibility:visibility"

    .line 8
    .line 9
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget-object p1, p1, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 20
    .line 21
    const-string v2, "android:visibility:parent"

    .line 22
    .line 23
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroid/view/View;

    .line 28
    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    :cond_1
    return v0
.end method

.method public o0000O0O()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/KH;->o0ooOO0:I

    .line 2
    .line 3
    return v0
.end method

.method public o0000OO(Landroid/view/ViewGroup;Lcom/ninja/engine/DB;ILcom/ninja/engine/DB;I)Landroid/animation/Animator;
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/DB;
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
    iget p3, p0, Lcom/ninja/engine/KH;->o0ooOO0:I

    .line 2
    .line 3
    const/4 p5, 0x1

    .line 4
    and-int/2addr p3, p5

    .line 5
    const/4 v0, 0x0

    .line 6
    if-ne p3, p5, :cond_2

    .line 7
    .line 8
    if-nez p4, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    if-nez p2, :cond_1

    .line 12
    .line 13
    iget-object p3, p4, Lcom/ninja/engine/DB;->OooO0O0:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {p3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    check-cast p3, Landroid/view/View;

    .line 20
    .line 21
    const/4 p5, 0x0

    .line 22
    invoke-virtual {p0, p3, p5}, Lcom/ninja/engine/VA;->o000oOoO(Landroid/view/View;Z)Lcom/ninja/engine/DB;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p0, p3, p5}, Lcom/ninja/engine/VA;->OoooooO(Landroid/view/View;Z)Lcom/ninja/engine/DB;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    invoke-virtual {p0, v1, p3}, Lcom/ninja/engine/KH;->o000OO(Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Lcom/ninja/engine/KH$OooO0Oo;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    iget-boolean p3, p3, Lcom/ninja/engine/KH$OooO0Oo;->OooO00o:Z

    .line 35
    .line 36
    if-eqz p3, :cond_1

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    iget-object p3, p4, Lcom/ninja/engine/DB;->OooO0O0:Landroid/view/View;

    .line 40
    .line 41
    invoke-virtual {p0, p1, p3, p2, p4}, Lcom/ninja/engine/KH;->o0000OO0(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1

    .line 46
    :cond_2
    :goto_0
    return-object v0
.end method

.method public o0000OO0(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;
    .locals 0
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
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public o0000OOO(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;
    .locals 0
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
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public o0000OOo(Landroid/view/ViewGroup;Lcom/ninja/engine/DB;ILcom/ninja/engine/DB;I)Landroid/animation/Animator;
    .locals 10
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/DB;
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
    iget p3, p0, Lcom/ninja/engine/KH;->o0ooOO0:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    and-int/2addr p3, v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eq p3, v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    if-nez p2, :cond_1

    .line 10
    .line 11
    return-object v1

    .line 12
    :cond_1
    iget-object p3, p2, Lcom/ninja/engine/DB;->OooO0O0:Landroid/view/View;

    .line 13
    .line 14
    if-eqz p4, :cond_2

    .line 15
    .line 16
    iget-object v2, p4, Lcom/ninja/engine/DB;->OooO0O0:Landroid/view/View;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_2
    move-object v2, v1

    .line 20
    :goto_0
    sget v3, Lcom/ninja/engine/Lj$OooO00o;->OooO0o0:I

    .line 21
    .line 22
    invoke-virtual {p3, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Landroid/view/View;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x1

    .line 30
    if-eqz v3, :cond_3

    .line 31
    .line 32
    move-object v2, v1

    .line 33
    const/4 v6, 0x1

    .line 34
    goto/16 :goto_5

    .line 35
    .line 36
    :cond_3
    if-eqz v2, :cond_7

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    if-nez v3, :cond_4

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_4
    const/4 v3, 0x4

    .line 46
    if-ne p5, v3, :cond_5

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_5
    if-ne p3, v2, :cond_6

    .line 50
    .line 51
    :goto_1
    move-object v3, v2

    .line 52
    const/4 v6, 0x0

    .line 53
    move-object v2, v1

    .line 54
    goto :goto_3

    .line 55
    :cond_6
    move-object v2, v1

    .line 56
    move-object v3, v2

    .line 57
    const/4 v6, 0x1

    .line 58
    goto :goto_3

    .line 59
    :cond_7
    :goto_2
    if-eqz v2, :cond_6

    .line 60
    .line 61
    move-object v3, v1

    .line 62
    const/4 v6, 0x0

    .line 63
    :goto_3
    if-eqz v6, :cond_9

    .line 64
    .line 65
    invoke-virtual {p3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    if-nez v6, :cond_8

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_8
    invoke-virtual {p3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    instance-of v6, v6, Landroid/view/View;

    .line 77
    .line 78
    if-eqz v6, :cond_9

    .line 79
    .line 80
    invoke-virtual {p3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    check-cast v6, Landroid/view/View;

    .line 85
    .line 86
    invoke-virtual {p0, v6, v5}, Lcom/ninja/engine/VA;->OoooooO(Landroid/view/View;Z)Lcom/ninja/engine/DB;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    invoke-virtual {p0, v6, v5}, Lcom/ninja/engine/VA;->o000oOoO(Landroid/view/View;Z)Lcom/ninja/engine/DB;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    invoke-virtual {p0, v7, v8}, Lcom/ninja/engine/KH;->o000OO(Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Lcom/ninja/engine/KH$OooO0Oo;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    iget-boolean v7, v7, Lcom/ninja/engine/KH$OooO0Oo;->OooO00o:Z

    .line 99
    .line 100
    if-nez v7, :cond_a

    .line 101
    .line 102
    invoke-static {p1, p3, v6}, Lcom/ninja/engine/CB;->OooO00o(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    :cond_9
    const/4 v6, 0x0

    .line 107
    move-object v9, v3

    .line 108
    move-object v3, v2

    .line 109
    move-object v2, v9

    .line 110
    goto :goto_5

    .line 111
    :cond_a
    invoke-virtual {v6}, Landroid/view/View;->getId()I

    .line 112
    .line 113
    .line 114
    move-result v7

    .line 115
    invoke-virtual {v6}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    if-nez v6, :cond_9

    .line 120
    .line 121
    const/4 v6, -0x1

    .line 122
    if-eq v7, v6, :cond_9

    .line 123
    .line 124
    invoke-virtual {p1, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    if-eqz v6, :cond_9

    .line 129
    .line 130
    iget-boolean v6, p0, Lcom/ninja/engine/VA;->Oooo0oo:Z

    .line 131
    .line 132
    if-eqz v6, :cond_9

    .line 133
    .line 134
    :goto_4
    move-object v2, v3

    .line 135
    const/4 v6, 0x0

    .line 136
    move-object v3, p3

    .line 137
    :goto_5
    if-eqz v3, :cond_e

    .line 138
    .line 139
    if-nez v6, :cond_b

    .line 140
    .line 141
    iget-object p5, p2, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 142
    .line 143
    const-string v1, "android:visibility:screenLocation"

    .line 144
    .line 145
    invoke-interface {p5, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p5

    .line 149
    check-cast p5, [I

    .line 150
    .line 151
    aget v1, p5, v4

    .line 152
    .line 153
    aget p5, p5, v5

    .line 154
    .line 155
    new-array v0, v0, [I

    .line 156
    .line 157
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 158
    .line 159
    .line 160
    aget v2, v0, v4

    .line 161
    .line 162
    sub-int/2addr v1, v2

    .line 163
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    sub-int/2addr v1, v2

    .line 168
    invoke-virtual {v3, v1}, Landroid/view/View;->offsetLeftAndRight(I)V

    .line 169
    .line 170
    .line 171
    aget v0, v0, v5

    .line 172
    .line 173
    sub-int/2addr p5, v0

    .line 174
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    sub-int/2addr p5, v0

    .line 179
    invoke-virtual {v3, p5}, Landroid/view/View;->offsetTopAndBottom(I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 183
    .line 184
    .line 185
    move-result-object p5

    .line 186
    invoke-virtual {p5, v3}, Landroid/view/ViewGroupOverlay;->add(Landroid/view/View;)V

    .line 187
    .line 188
    .line 189
    :cond_b
    invoke-virtual {p0, p1, v3, p2, p4}, Lcom/ninja/engine/KH;->o0000OOO(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;

    .line 190
    .line 191
    .line 192
    move-result-object p2

    .line 193
    if-nez v6, :cond_d

    .line 194
    .line 195
    if-nez p2, :cond_c

    .line 196
    .line 197
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {p1, v3}, Landroid/view/ViewGroupOverlay;->remove(Landroid/view/View;)V

    .line 202
    .line 203
    .line 204
    goto :goto_6

    .line 205
    :cond_c
    sget p4, Lcom/ninja/engine/Lj$OooO00o;->OooO0o0:I

    .line 206
    .line 207
    invoke-virtual {p3, p4, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    new-instance p4, Lcom/ninja/engine/KH$OooO0OO;

    .line 211
    .line 212
    invoke-direct {p4, p0, p1, v3, p3}, Lcom/ninja/engine/KH$OooO0OO;-><init>(Lcom/ninja/engine/KH;Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p2, p4}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p2, p4}, Landroid/animation/Animator;->addPauseListener(Landroid/animation/Animator$AnimatorPauseListener;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p0}, Lcom/ninja/engine/VA;->OoooOoO()Lcom/ninja/engine/VA;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    invoke-virtual {p1, p4}, Lcom/ninja/engine/VA;->OooO0o0(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;

    .line 226
    .line 227
    .line 228
    :cond_d
    :goto_6
    return-object p2

    .line 229
    :cond_e
    if-eqz v2, :cond_10

    .line 230
    .line 231
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 232
    .line 233
    .line 234
    move-result p3

    .line 235
    invoke-static {v2, v4}, Lcom/ninja/engine/sH;->OooO0oO(Landroid/view/View;I)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0, p1, v2, p2, p4}, Lcom/ninja/engine/KH;->o0000OOO(Landroid/view/ViewGroup;Landroid/view/View;Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Landroid/animation/Animator;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    if-eqz p1, :cond_f

    .line 243
    .line 244
    new-instance p2, Lcom/ninja/engine/KH$OooO00o;

    .line 245
    .line 246
    invoke-direct {p2, v2, p5, v5}, Lcom/ninja/engine/KH$OooO00o;-><init>(Landroid/view/View;IZ)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {p1, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p0}, Lcom/ninja/engine/VA;->OoooOoO()Lcom/ninja/engine/VA;

    .line 253
    .line 254
    .line 255
    move-result-object p3

    .line 256
    invoke-virtual {p3, p2}, Lcom/ninja/engine/VA;->OooO0o0(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;

    .line 257
    .line 258
    .line 259
    goto :goto_7

    .line 260
    :cond_f
    invoke-static {v2, p3}, Lcom/ninja/engine/sH;->OooO0oO(Landroid/view/View;I)V

    .line 261
    .line 262
    .line 263
    :goto_7
    return-object p1

    .line 264
    :cond_10
    return-object v1
.end method

.method public o0000Oo0(I)V
    .locals 1

    .line 1
    and-int/lit8 v0, p1, -0x4

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/ninja/engine/KH;->o0ooOO0:I

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v0, "Only MODE_IN and MODE_OUT flags are allowed"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public final o000OO(Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Lcom/ninja/engine/KH$OooO0Oo;
    .locals 7

    .line 1
    new-instance v0, Lcom/ninja/engine/KH$OooO0Oo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/KH$OooO0Oo;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO00o:Z

    .line 8
    .line 9
    iput-boolean v1, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0O0:Z

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, -0x1

    .line 13
    const-string v4, "android:visibility:parent"

    .line 14
    .line 15
    const-string v5, "android:visibility:visibility"

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object v6, p1, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v6, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    if-eqz v6, :cond_0

    .line 26
    .line 27
    iget-object v6, p1, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 28
    .line 29
    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    check-cast v6, Ljava/lang/Integer;

    .line 34
    .line 35
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    iput v6, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0OO:I

    .line 40
    .line 41
    iget-object v6, p1, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 42
    .line 43
    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    check-cast v6, Landroid/view/ViewGroup;

    .line 48
    .line 49
    iput-object v6, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0o0:Landroid/view/ViewGroup;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iput v3, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0OO:I

    .line 53
    .line 54
    iput-object v2, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0o0:Landroid/view/ViewGroup;

    .line 55
    .line 56
    :goto_0
    if-eqz p2, :cond_1

    .line 57
    .line 58
    iget-object v6, p2, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 59
    .line 60
    invoke-interface {v6, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    if-eqz v6, :cond_1

    .line 65
    .line 66
    iget-object v2, p2, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 67
    .line 68
    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Ljava/lang/Integer;

    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    iput v2, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0Oo:I

    .line 79
    .line 80
    iget-object v2, p2, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 81
    .line 82
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Landroid/view/ViewGroup;

    .line 87
    .line 88
    :goto_1
    iput-object v2, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0o:Landroid/view/ViewGroup;

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_1
    iput v3, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0Oo:I

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :goto_2
    const/4 v2, 0x1

    .line 95
    if-eqz p1, :cond_6

    .line 96
    .line 97
    if-eqz p2, :cond_6

    .line 98
    .line 99
    iget p1, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0OO:I

    .line 100
    .line 101
    iget p2, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0Oo:I

    .line 102
    .line 103
    if-ne p1, p2, :cond_2

    .line 104
    .line 105
    iget-object v3, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0o0:Landroid/view/ViewGroup;

    .line 106
    .line 107
    iget-object v4, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0o:Landroid/view/ViewGroup;

    .line 108
    .line 109
    if-ne v3, v4, :cond_2

    .line 110
    .line 111
    return-object v0

    .line 112
    :cond_2
    if-eq p1, p2, :cond_4

    .line 113
    .line 114
    if-nez p1, :cond_3

    .line 115
    .line 116
    :goto_3
    iput-boolean v1, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0O0:Z

    .line 117
    .line 118
    :goto_4
    iput-boolean v2, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO00o:Z

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_3
    if-nez p2, :cond_8

    .line 122
    .line 123
    :goto_5
    iput-boolean v2, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0O0:Z

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_4
    iget-object p1, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0o:Landroid/view/ViewGroup;

    .line 127
    .line 128
    if-nez p1, :cond_5

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_5
    iget-object p1, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0o0:Landroid/view/ViewGroup;

    .line 132
    .line 133
    if-nez p1, :cond_8

    .line 134
    .line 135
    goto :goto_5

    .line 136
    :cond_6
    if-nez p1, :cond_7

    .line 137
    .line 138
    iget p1, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0Oo:I

    .line 139
    .line 140
    if-nez p1, :cond_7

    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_7
    if-nez p2, :cond_8

    .line 144
    .line 145
    iget p1, v0, Lcom/ninja/engine/KH$OooO0Oo;->OooO0OO:I

    .line 146
    .line 147
    if-nez p1, :cond_8

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_8
    :goto_6
    return-object v0
.end method

.method public ooOO(Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Z
    .locals 4
    .param p1    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/DB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    if-eqz p1, :cond_1

    .line 8
    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    iget-object v1, p2, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 12
    .line 13
    const-string v2, "android:visibility:visibility"

    .line 14
    .line 15
    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget-object v3, p1, Lcom/ninja/engine/DB;->OooO00o:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v3, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eq v1, v2, :cond_1

    .line 26
    .line 27
    return v0

    .line 28
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/KH;->o000OO(Lcom/ninja/engine/DB;Lcom/ninja/engine/DB;)Lcom/ninja/engine/KH$OooO0Oo;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-boolean p2, p1, Lcom/ninja/engine/KH$OooO0Oo;->OooO00o:Z

    .line 33
    .line 34
    if-eqz p2, :cond_3

    .line 35
    .line 36
    iget p2, p1, Lcom/ninja/engine/KH$OooO0Oo;->OooO0OO:I

    .line 37
    .line 38
    if-eqz p2, :cond_2

    .line 39
    .line 40
    iget p1, p1, Lcom/ninja/engine/KH$OooO0Oo;->OooO0Oo:I

    .line 41
    .line 42
    if-nez p1, :cond_3

    .line 43
    .line 44
    :cond_2
    const/4 v0, 0x1

    .line 45
    :cond_3
    return v0
.end method
