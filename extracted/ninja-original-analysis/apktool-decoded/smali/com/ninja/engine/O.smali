.class public Lcom/ninja/engine/O;
.super Lcom/ninja/engine/ooooOoo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/O$OooO00o;
    }
.end annotation


# static fields
.field public static final OoooOo0:Ljava/lang/String; = "viewTransitionOnCross"

.field public static final OoooOoO:Ljava/lang/String; = "viewTransitionOnPositiveCross"

.field public static final OoooOoo:Ljava/lang/String; = "viewTransitionOnNegativeCross"

.field public static final Ooooo00:Ljava/lang/String; = "postLayout"

.field public static final Ooooo0o:Ljava/lang/String; = "triggerSlack"

.field public static final OooooO0:Ljava/lang/String; = "triggerCollisionView"

.field public static final OooooOO:Ljava/lang/String; = "triggerCollisionId"

.field public static final OooooOo:Ljava/lang/String; = "triggerID"

.field public static final Oooooo:Ljava/lang/String; = "negativeCross"

.field public static final Oooooo0:Ljava/lang/String; = "positiveCross"

.field public static final OoooooO:Ljava/lang/String; = "triggerReceiver"

.field public static final Ooooooo:Ljava/lang/String; = "CROSS"

.field public static final o00O0O:Ljava/lang/String; = "KeyTrigger"

.field public static final o0OoOo0:I = 0x5

.field public static final ooOO:Ljava/lang/String; = "KeyTrigger"


# instance fields
.field public OooOooO:F

.field public OooOooo:I

.field public Oooo:I

.field public Oooo0:Landroid/graphics/RectF;

.field public Oooo000:I

.field public Oooo00O:I

.field public Oooo00o:Landroid/graphics/RectF;

.field public Oooo0O0:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Method;",
            ">;"
        }
    .end annotation
.end field

.field public Oooo0OO:I

.field public Oooo0o:I

.field public Oooo0o0:Ljava/lang/String;

.field public Oooo0oO:Ljava/lang/String;

.field public Oooo0oo:Ljava/lang/String;

.field public OoooO:Z

.field public OoooO0:Landroid/view/View;

.field public OoooO00:I

.field public OoooO0O:Z

.field public OoooOO0:Z

.field public OoooOOO:F

.field public OoooOOo:Z

.field public o000oOoO:F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/ooooOoo;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, 0x3dcccccd    # 0.1f

    .line 5
    .line 6
    .line 7
    iput v0, p0, Lcom/ninja/engine/O;->OooOooO:F

    .line 8
    .line 9
    sget v0, Lcom/ninja/engine/ooooOoo;->OooO0o:I

    .line 10
    .line 11
    iput v0, p0, Lcom/ninja/engine/O;->OooOooo:I

    .line 12
    .line 13
    iput v0, p0, Lcom/ninja/engine/O;->Oooo000:I

    .line 14
    .line 15
    iput v0, p0, Lcom/ninja/engine/O;->Oooo00O:I

    .line 16
    .line 17
    new-instance v0, Landroid/graphics/RectF;

    .line 18
    .line 19
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/ninja/engine/O;->Oooo00o:Landroid/graphics/RectF;

    .line 23
    .line 24
    new-instance v0, Landroid/graphics/RectF;

    .line 25
    .line 26
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/ninja/engine/O;->Oooo0:Landroid/graphics/RectF;

    .line 30
    .line 31
    new-instance v0, Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lcom/ninja/engine/O;->Oooo0O0:Ljava/util/HashMap;

    .line 37
    .line 38
    const/4 v0, -0x1

    .line 39
    iput v0, p0, Lcom/ninja/engine/O;->Oooo0OO:I

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    iput-object v0, p0, Lcom/ninja/engine/O;->Oooo0o0:Ljava/lang/String;

    .line 43
    .line 44
    sget v1, Lcom/ninja/engine/ooooOoo;->OooO0o:I

    .line 45
    .line 46
    iput v1, p0, Lcom/ninja/engine/O;->Oooo0o:I

    .line 47
    .line 48
    iput-object v0, p0, Lcom/ninja/engine/O;->Oooo0oO:Ljava/lang/String;

    .line 49
    .line 50
    iput-object v0, p0, Lcom/ninja/engine/O;->Oooo0oo:Ljava/lang/String;

    .line 51
    .line 52
    iput v1, p0, Lcom/ninja/engine/O;->Oooo:I

    .line 53
    .line 54
    iput v1, p0, Lcom/ninja/engine/O;->OoooO00:I

    .line 55
    .line 56
    iput-object v0, p0, Lcom/ninja/engine/O;->OoooO0:Landroid/view/View;

    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    iput-boolean v0, p0, Lcom/ninja/engine/O;->OoooO0O:Z

    .line 60
    .line 61
    iput-boolean v0, p0, Lcom/ninja/engine/O;->OoooO:Z

    .line 62
    .line 63
    iput-boolean v0, p0, Lcom/ninja/engine/O;->OoooOO0:Z

    .line 64
    .line 65
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 66
    .line 67
    iput v0, p0, Lcom/ninja/engine/O;->o000oOoO:F

    .line 68
    .line 69
    const/4 v0, 0x0

    .line 70
    iput-boolean v0, p0, Lcom/ninja/engine/O;->OoooOOo:Z

    .line 71
    .line 72
    const/4 v0, 0x5

    .line 73
    iput v0, p0, Lcom/ninja/engine/ooooOoo;->OooO0Oo:I

    .line 74
    .line 75
    new-instance v0, Ljava/util/HashMap;

    .line 76
    .line 77
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object v0, p0, Lcom/ninja/engine/ooooOoo;->OooO0o0:Ljava/util/HashMap;

    .line 81
    .line 82
    return-void
.end method

.method public static synthetic OooOOOO(Lcom/ninja/engine/O;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/O;->o000oOoO:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooOOOo(Lcom/ninja/engine/O;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/O;->Oooo0oO:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic OooOOo(Lcom/ninja/engine/O;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/O;->Oooo0o0:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic OooOOo0(Lcom/ninja/engine/O;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/O;->Oooo0oo:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic OooOOoo(Lcom/ninja/engine/O;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/O;->Oooo:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOo(Lcom/ninja/engine/O;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/O;->OoooOOo:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooOo0(Lcom/ninja/engine/O;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/O;->OoooO00:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOo00(Lcom/ninja/engine/O;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/O;->Oooo:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooOo0O(Lcom/ninja/engine/O;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/O;->OoooO00:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooOo0o(Lcom/ninja/engine/O;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/ninja/engine/O;->OoooOOo:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOoO(Lcom/ninja/engine/O;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/O;->Oooo0o:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic OooOoO0(Lcom/ninja/engine/O;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/O;->Oooo0o:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public OooO00o(Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/YG;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OooO0O0()Lcom/ninja/engine/ooooOoo;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/O;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/O;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/O;->OooO0OO(Lcom/ninja/engine/ooooOoo;)Lcom/ninja/engine/ooooOoo;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public OooO0OO(Lcom/ninja/engine/ooooOoo;)Lcom/ninja/engine/ooooOoo;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/ooooOoo;->OooO0OO(Lcom/ninja/engine/ooooOoo;)Lcom/ninja/engine/ooooOoo;

    .line 2
    .line 3
    .line 4
    check-cast p1, Lcom/ninja/engine/O;

    .line 5
    .line 6
    iget v0, p1, Lcom/ninja/engine/O;->Oooo0OO:I

    .line 7
    .line 8
    iput v0, p0, Lcom/ninja/engine/O;->Oooo0OO:I

    .line 9
    .line 10
    iget-object v0, p1, Lcom/ninja/engine/O;->Oooo0o0:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/ninja/engine/O;->Oooo0o0:Ljava/lang/String;

    .line 13
    .line 14
    iget v0, p1, Lcom/ninja/engine/O;->Oooo0o:I

    .line 15
    .line 16
    iput v0, p0, Lcom/ninja/engine/O;->Oooo0o:I

    .line 17
    .line 18
    iget-object v0, p1, Lcom/ninja/engine/O;->Oooo0oO:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/ninja/engine/O;->Oooo0oO:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v0, p1, Lcom/ninja/engine/O;->Oooo0oo:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/ninja/engine/O;->Oooo0oo:Ljava/lang/String;

    .line 25
    .line 26
    iget v0, p1, Lcom/ninja/engine/O;->Oooo:I

    .line 27
    .line 28
    iput v0, p0, Lcom/ninja/engine/O;->Oooo:I

    .line 29
    .line 30
    iget v0, p1, Lcom/ninja/engine/O;->OoooO00:I

    .line 31
    .line 32
    iput v0, p0, Lcom/ninja/engine/O;->OoooO00:I

    .line 33
    .line 34
    iget-object v0, p1, Lcom/ninja/engine/O;->OoooO0:Landroid/view/View;

    .line 35
    .line 36
    iput-object v0, p0, Lcom/ninja/engine/O;->OoooO0:Landroid/view/View;

    .line 37
    .line 38
    iget v0, p1, Lcom/ninja/engine/O;->OooOooO:F

    .line 39
    .line 40
    iput v0, p0, Lcom/ninja/engine/O;->OooOooO:F

    .line 41
    .line 42
    iget-boolean v0, p1, Lcom/ninja/engine/O;->OoooO0O:Z

    .line 43
    .line 44
    iput-boolean v0, p0, Lcom/ninja/engine/O;->OoooO0O:Z

    .line 45
    .line 46
    iget-boolean v0, p1, Lcom/ninja/engine/O;->OoooO:Z

    .line 47
    .line 48
    iput-boolean v0, p0, Lcom/ninja/engine/O;->OoooO:Z

    .line 49
    .line 50
    iget-boolean v0, p1, Lcom/ninja/engine/O;->OoooOO0:Z

    .line 51
    .line 52
    iput-boolean v0, p0, Lcom/ninja/engine/O;->OoooOO0:Z

    .line 53
    .line 54
    iget v0, p1, Lcom/ninja/engine/O;->o000oOoO:F

    .line 55
    .line 56
    iput v0, p0, Lcom/ninja/engine/O;->o000oOoO:F

    .line 57
    .line 58
    iget v0, p1, Lcom/ninja/engine/O;->OoooOOO:F

    .line 59
    .line 60
    iput v0, p0, Lcom/ninja/engine/O;->OoooOOO:F

    .line 61
    .line 62
    iget-boolean v0, p1, Lcom/ninja/engine/O;->OoooOOo:Z

    .line 63
    .line 64
    iput-boolean v0, p0, Lcom/ninja/engine/O;->OoooOOo:Z

    .line 65
    .line 66
    iget-object v0, p1, Lcom/ninja/engine/O;->Oooo00o:Landroid/graphics/RectF;

    .line 67
    .line 68
    iput-object v0, p0, Lcom/ninja/engine/O;->Oooo00o:Landroid/graphics/RectF;

    .line 69
    .line 70
    iget-object v0, p1, Lcom/ninja/engine/O;->Oooo0:Landroid/graphics/RectF;

    .line 71
    .line 72
    iput-object v0, p0, Lcom/ninja/engine/O;->Oooo0:Landroid/graphics/RectF;

    .line 73
    .line 74
    iget-object p1, p1, Lcom/ninja/engine/O;->Oooo0O0:Ljava/util/HashMap;

    .line 75
    .line 76
    iput-object p1, p0, Lcom/ninja/engine/O;->Oooo0O0:Ljava/util/HashMap;

    .line 77
    .line 78
    return-object p0
.end method

.method public OooO0Oo(Ljava/util/HashSet;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public OooO0o(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    sget-object v0, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0OoOO:[I

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-static {p0, p2, p1}, Lcom/ninja/engine/O$OooO00o;->OooO00o(Lcom/ninja/engine/O;Landroid/content/res/TypedArray;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooOO0(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, -0x1

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :sswitch_0
    const-string v0, "triggerReceiver"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    goto/16 :goto_0

    .line 23
    .line 24
    :cond_0
    const/16 v1, 0xb

    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :sswitch_1
    const-string v0, "postLayout"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :cond_1
    const/16 v1, 0xa

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :sswitch_2
    const-string v0, "viewTransitionOnCross"

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :cond_2
    const/16 v1, 0x9

    .line 53
    .line 54
    goto/16 :goto_0

    .line 55
    .line 56
    :sswitch_3
    const-string v0, "triggerSlack"

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_3

    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_3
    const/16 v1, 0x8

    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :sswitch_4
    const-string v0, "CROSS"

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-nez p1, :cond_4

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_4
    const/4 v1, 0x7

    .line 80
    goto :goto_0

    .line 81
    :sswitch_5
    const-string v0, "viewTransitionOnNegativeCross"

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_5

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_5
    const/4 v1, 0x6

    .line 91
    goto :goto_0

    .line 92
    :sswitch_6
    const-string v0, "triggerCollisionView"

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-nez p1, :cond_6

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_6
    const/4 v1, 0x5

    .line 102
    goto :goto_0

    .line 103
    :sswitch_7
    const-string v0, "negativeCross"

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-nez p1, :cond_7

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_7
    const/4 v1, 0x4

    .line 113
    goto :goto_0

    .line 114
    :sswitch_8
    const-string v0, "triggerID"

    .line 115
    .line 116
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-nez p1, :cond_8

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_8
    const/4 v1, 0x3

    .line 124
    goto :goto_0

    .line 125
    :sswitch_9
    const-string v0, "triggerCollisionId"

    .line 126
    .line 127
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-nez p1, :cond_9

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_9
    const/4 v1, 0x2

    .line 135
    goto :goto_0

    .line 136
    :sswitch_a
    const-string v0, "viewTransitionOnPositiveCross"

    .line 137
    .line 138
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-nez p1, :cond_a

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_a
    const/4 v1, 0x1

    .line 146
    goto :goto_0

    .line 147
    :sswitch_b
    const-string v0, "positiveCross"

    .line 148
    .line 149
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    if-nez p1, :cond_b

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_b
    const/4 v1, 0x0

    .line 157
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :pswitch_0
    invoke-virtual {p0, p2}, Lcom/ninja/engine/ooooOoo;->OooOOO(Ljava/lang/Object;)I

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    iput p1, p0, Lcom/ninja/engine/O;->Oooo0o:I

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :pswitch_1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/ooooOoo;->OooOO0o(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    iput-boolean p1, p0, Lcom/ninja/engine/O;->OoooOOo:Z

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :pswitch_2
    invoke-virtual {p0, p2}, Lcom/ninja/engine/ooooOoo;->OooOOO(Ljava/lang/Object;)I

    .line 176
    .line 177
    .line 178
    move-result p1

    .line 179
    iput p1, p0, Lcom/ninja/engine/O;->Oooo00O:I

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :pswitch_3
    invoke-virtual {p0, p2}, Lcom/ninja/engine/ooooOoo;->OooOOO0(Ljava/lang/Object;)F

    .line 183
    .line 184
    .line 185
    move-result p1

    .line 186
    iput p1, p0, Lcom/ninja/engine/O;->OooOooO:F

    .line 187
    .line 188
    goto :goto_1

    .line 189
    :pswitch_4
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    iput-object p1, p0, Lcom/ninja/engine/O;->Oooo0o0:Ljava/lang/String;

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :pswitch_5
    invoke-virtual {p0, p2}, Lcom/ninja/engine/ooooOoo;->OooOOO(Ljava/lang/Object;)I

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    iput p1, p0, Lcom/ninja/engine/O;->OooOooo:I

    .line 201
    .line 202
    goto :goto_1

    .line 203
    :pswitch_6
    check-cast p2, Landroid/view/View;

    .line 204
    .line 205
    iput-object p2, p0, Lcom/ninja/engine/O;->OoooO0:Landroid/view/View;

    .line 206
    .line 207
    goto :goto_1

    .line 208
    :pswitch_7
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    iput-object p1, p0, Lcom/ninja/engine/O;->Oooo0oO:Ljava/lang/String;

    .line 213
    .line 214
    goto :goto_1

    .line 215
    :pswitch_8
    invoke-virtual {p0, p2}, Lcom/ninja/engine/ooooOoo;->OooOOO(Ljava/lang/Object;)I

    .line 216
    .line 217
    .line 218
    move-result p1

    .line 219
    iput p1, p0, Lcom/ninja/engine/O;->Oooo:I

    .line 220
    .line 221
    goto :goto_1

    .line 222
    :pswitch_9
    invoke-virtual {p0, p2}, Lcom/ninja/engine/ooooOoo;->OooOOO(Ljava/lang/Object;)I

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    iput p1, p0, Lcom/ninja/engine/O;->OoooO00:I

    .line 227
    .line 228
    goto :goto_1

    .line 229
    :pswitch_a
    invoke-virtual {p0, p2}, Lcom/ninja/engine/ooooOoo;->OooOOO(Ljava/lang/Object;)I

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    iput p1, p0, Lcom/ninja/engine/O;->Oooo000:I

    .line 234
    .line 235
    goto :goto_1

    .line 236
    :pswitch_b
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    iput-object p1, p0, Lcom/ninja/engine/O;->Oooo0oo:Ljava/lang/String;

    .line 241
    .line 242
    :goto_1
    return-void

    .line 243
    :sswitch_data_0
    .sparse-switch
        -0x5f0e9e39 -> :sswitch_b
        -0x399a6b12 -> :sswitch_a
        -0x2ee3a4eb -> :sswitch_9
        -0x26ab2f2d -> :sswitch_8
        -0x26090af5 -> :sswitch_7
        -0x4880de1 -> :sswitch_6
        -0x94d7ce -> :sswitch_5
        0x3d6a020 -> :sswitch_4
        0x15b9acb8 -> :sswitch_3
        0x4d99e267 -> :sswitch_2
        0x538787ea -> :sswitch_1
        0x5b846bc7 -> :sswitch_0
    .end sparse-switch

    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public OooOoOO(FLandroid/view/View;)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/ninja/engine/O;->OoooO00:I

    sget v1, Lcom/ninja/engine/ooooOoo;->OooO0o:I

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq v0, v1, :cond_6

    iget-object v0, p0, Lcom/ninja/engine/O;->OoooO0:Landroid/view/View;

    if-nez v0, :cond_0

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    iget v1, p0, Lcom/ninja/engine/O;->OoooO00:I

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/O;->OoooO0:Landroid/view/View;

    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/O;->Oooo00o:Landroid/graphics/RectF;

    iget-object v1, p0, Lcom/ninja/engine/O;->OoooO0:Landroid/view/View;

    iget-boolean v4, p0, Lcom/ninja/engine/O;->OoooOOo:Z

    invoke-virtual {p0, v0, v1, v4}, Lcom/ninja/engine/O;->OooOooo(Landroid/graphics/RectF;Landroid/view/View;Z)V

    iget-object v0, p0, Lcom/ninja/engine/O;->Oooo0:Landroid/graphics/RectF;

    iget-boolean v1, p0, Lcom/ninja/engine/O;->OoooOOo:Z

    invoke-virtual {p0, v0, p2, v1}, Lcom/ninja/engine/O;->OooOooo(Landroid/graphics/RectF;Landroid/view/View;Z)V

    iget-object v0, p0, Lcom/ninja/engine/O;->Oooo00o:Landroid/graphics/RectF;

    iget-object v1, p0, Lcom/ninja/engine/O;->Oooo0:Landroid/graphics/RectF;

    invoke-virtual {v0, v1}, Landroid/graphics/RectF;->intersect(Landroid/graphics/RectF;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-boolean v0, p0, Lcom/ninja/engine/O;->OoooO0O:Z

    if-eqz v0, :cond_1

    iput-boolean v3, p0, Lcom/ninja/engine/O;->OoooO0O:Z

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iget-boolean v1, p0, Lcom/ninja/engine/O;->OoooOO0:Z

    if-eqz v1, :cond_2

    iput-boolean v3, p0, Lcom/ninja/engine/O;->OoooOO0:Z

    const/4 v1, 0x1

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    iput-boolean v2, p0, Lcom/ninja/engine/O;->OoooO:Z

    move v4, v1

    const/4 v1, 0x0

    goto/16 :goto_8

    :cond_3
    iget-boolean v0, p0, Lcom/ninja/engine/O;->OoooO0O:Z

    if-nez v0, :cond_4

    iput-boolean v2, p0, Lcom/ninja/engine/O;->OoooO0O:Z

    const/4 v0, 0x1

    goto :goto_2

    :cond_4
    const/4 v0, 0x0

    :goto_2
    iget-boolean v1, p0, Lcom/ninja/engine/O;->OoooO:Z

    if-eqz v1, :cond_5

    iput-boolean v3, p0, Lcom/ninja/engine/O;->OoooO:Z

    const/4 v1, 0x1

    goto :goto_3

    :cond_5
    const/4 v1, 0x0

    :goto_3
    iput-boolean v2, p0, Lcom/ninja/engine/O;->OoooOO0:Z

    goto/16 :goto_7

    :cond_6
    iget-boolean v0, p0, Lcom/ninja/engine/O;->OoooO0O:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_7

    iget v0, p0, Lcom/ninja/engine/O;->o000oOoO:F

    sub-float v4, p1, v0

    iget v5, p0, Lcom/ninja/engine/O;->OoooOOO:F

    sub-float/2addr v5, v0

    mul-float v4, v4, v5

    cmpg-float v0, v4, v1

    if-gez v0, :cond_8

    iput-boolean v3, p0, Lcom/ninja/engine/O;->OoooO0O:Z

    const/4 v0, 0x1

    goto :goto_4

    :cond_7
    iget v0, p0, Lcom/ninja/engine/O;->o000oOoO:F

    sub-float v0, p1, v0

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    iget v4, p0, Lcom/ninja/engine/O;->OooOooO:F

    cmpl-float v0, v0, v4

    if-lez v0, :cond_8

    iput-boolean v2, p0, Lcom/ninja/engine/O;->OoooO0O:Z

    :cond_8
    const/4 v0, 0x0

    :goto_4
    iget-boolean v4, p0, Lcom/ninja/engine/O;->OoooO:Z

    if-eqz v4, :cond_9

    iget v4, p0, Lcom/ninja/engine/O;->o000oOoO:F

    sub-float v5, p1, v4

    iget v6, p0, Lcom/ninja/engine/O;->OoooOOO:F

    sub-float/2addr v6, v4

    mul-float v6, v6, v5

    cmpg-float v4, v6, v1

    if-gez v4, :cond_a

    cmpg-float v4, v5, v1

    if-gez v4, :cond_a

    iput-boolean v3, p0, Lcom/ninja/engine/O;->OoooO:Z

    const/4 v4, 0x1

    goto :goto_5

    :cond_9
    iget v4, p0, Lcom/ninja/engine/O;->o000oOoO:F

    sub-float v4, p1, v4

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    iget v5, p0, Lcom/ninja/engine/O;->OooOooO:F

    cmpl-float v4, v4, v5

    if-lez v4, :cond_a

    iput-boolean v2, p0, Lcom/ninja/engine/O;->OoooO:Z

    :cond_a
    const/4 v4, 0x0

    :goto_5
    iget-boolean v5, p0, Lcom/ninja/engine/O;->OoooOO0:Z

    if-eqz v5, :cond_c

    iget v5, p0, Lcom/ninja/engine/O;->o000oOoO:F

    sub-float v6, p1, v5

    iget v7, p0, Lcom/ninja/engine/O;->OoooOOO:F

    sub-float/2addr v7, v5

    mul-float v7, v7, v6

    cmpg-float v5, v7, v1

    if-gez v5, :cond_b

    cmpl-float v1, v6, v1

    if-lez v1, :cond_b

    iput-boolean v3, p0, Lcom/ninja/engine/O;->OoooOO0:Z

    const/4 v1, 0x1

    goto :goto_6

    :cond_b
    const/4 v1, 0x0

    :goto_6
    move v8, v4

    move v4, v1

    move v1, v8

    goto :goto_8

    :cond_c
    iget v1, p0, Lcom/ninja/engine/O;->o000oOoO:F

    sub-float v1, p1, v1

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    iget v5, p0, Lcom/ninja/engine/O;->OooOooO:F

    cmpl-float v1, v1, v5

    if-lez v1, :cond_d

    iput-boolean v2, p0, Lcom/ninja/engine/O;->OoooOO0:Z

    :cond_d
    move v1, v4

    :goto_7
    const/4 v4, 0x0

    :goto_8
    iput p1, p0, Lcom/ninja/engine/O;->OoooOOO:F

    if-nez v1, :cond_e

    if-nez v0, :cond_e

    if-eqz v4, :cond_f

    :cond_e
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/m7;

    iget v6, p0, Lcom/ninja/engine/O;->Oooo:I

    invoke-virtual {v5, v6, v4, p1}, Lcom/ninja/engine/m7;->o000000(IZF)V

    :cond_f
    iget p1, p0, Lcom/ninja/engine/O;->Oooo0o:I

    sget v5, Lcom/ninja/engine/ooooOoo;->OooO0o:I

    if-ne p1, v5, :cond_10

    move-object p1, p2

    goto :goto_9

    :cond_10
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/m7;

    iget v5, p0, Lcom/ninja/engine/O;->Oooo0o:I

    invoke-virtual {p1, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    :goto_9
    if-eqz v1, :cond_12

    iget-object v1, p0, Lcom/ninja/engine/O;->Oooo0oO:Ljava/lang/String;

    if-eqz v1, :cond_11

    invoke-virtual {p0, v1, p1}, Lcom/ninja/engine/O;->OooOoo0(Ljava/lang/String;Landroid/view/View;)V

    :cond_11
    iget v1, p0, Lcom/ninja/engine/O;->OooOooo:I

    sget v5, Lcom/ninja/engine/ooooOoo;->OooO0o:I

    if-eq v1, v5, :cond_12

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/m7;

    iget v5, p0, Lcom/ninja/engine/O;->OooOooo:I

    new-array v6, v2, [Landroid/view/View;

    aput-object p1, v6, v3

    invoke-virtual {v1, v5, v6}, Lcom/ninja/engine/m7;->o000O0O(I[Landroid/view/View;)V

    :cond_12
    if-eqz v4, :cond_14

    iget-object v1, p0, Lcom/ninja/engine/O;->Oooo0oo:Ljava/lang/String;

    if-eqz v1, :cond_13

    invoke-virtual {p0, v1, p1}, Lcom/ninja/engine/O;->OooOoo0(Ljava/lang/String;Landroid/view/View;)V

    :cond_13
    iget v1, p0, Lcom/ninja/engine/O;->Oooo000:I

    sget v4, Lcom/ninja/engine/ooooOoo;->OooO0o:I

    if-eq v1, v4, :cond_14

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/m7;

    iget v4, p0, Lcom/ninja/engine/O;->Oooo000:I

    new-array v5, v2, [Landroid/view/View;

    aput-object p1, v5, v3

    invoke-virtual {v1, v4, v5}, Lcom/ninja/engine/m7;->o000O0O(I[Landroid/view/View;)V

    :cond_14
    if-eqz v0, :cond_16

    iget-object v0, p0, Lcom/ninja/engine/O;->Oooo0o0:Ljava/lang/String;

    if-eqz v0, :cond_15

    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/O;->OooOoo0(Ljava/lang/String;Landroid/view/View;)V

    :cond_15
    iget v0, p0, Lcom/ninja/engine/O;->Oooo00O:I

    sget v1, Lcom/ninja/engine/ooooOoo;->OooO0o:I

    if-eq v0, v1, :cond_16

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    check-cast p2, Lcom/ninja/engine/m7;

    iget v0, p0, Lcom/ninja/engine/O;->Oooo00O:I

    new-array v1, v2, [Landroid/view/View;

    aput-object p1, v1, v3

    invoke-virtual {p2, v0, v1}, Lcom/ninja/engine/m7;->o000O0O(I[Landroid/view/View;)V

    :cond_16
    return-void
.end method

.method public final OooOoo(Ljava/lang/String;Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/ooooOoo;->OooO0o0:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    :cond_2
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Ljava/lang/String;

    .line 44
    .line 45
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    if-nez v0, :cond_3

    .line 52
    .line 53
    invoke-virtual {v3, p1}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    :cond_3
    iget-object v3, p0, Lcom/ninja/engine/ooooOoo;->OooO0o0:Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Landroidx/constraintlayout/widget/OooO0O0;

    .line 66
    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    invoke-virtual {v2, p2}, Landroidx/constraintlayout/widget/OooO0O0;->OooO00o(Landroid/view/View;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    return-void
.end method

.method public final OooOoo0(Ljava/lang/String;Landroid/view/View;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const-string v0, "."

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/O;->OooOoo(Ljava/lang/String;Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/O;->Oooo0O0:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    iget-object v0, p0, Lcom/ninja/engine/O;->Oooo0O0:Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Ljava/lang/reflect/Method;

    .line 32
    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    return-void

    .line 36
    :cond_2
    move-object v0, v1

    .line 37
    :cond_3
    const-string v2, " "

    .line 38
    .line 39
    const-string v3, "\"on class "

    .line 40
    .line 41
    if-nez v0, :cond_4

    .line 42
    .line 43
    :try_start_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0, p1, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object v4, p0, Lcom/ninja/engine/O;->Oooo0O0:Ljava/util/HashMap;

    .line 52
    .line 53
    invoke-virtual {v4, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catch_0
    iget-object v0, p0, Lcom/ninja/engine/O;->Oooo0O0:Ljava/util/HashMap;

    .line 58
    .line 59
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    new-instance v0, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string v1, "Could not find method \""

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-static {p2}, Lcom/ninja/engine/oO0ooO0o;->OooOO0O(Landroid/view/View;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_4
    :goto_0
    :try_start_1
    invoke-virtual {v0, p2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :catch_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    const-string v0, "Exception in call \""

    .line 110
    .line 111
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/ninja/engine/O;->Oooo0o0:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-static {p2}, Lcom/ninja/engine/oO0ooO0o;->OooOO0O(Landroid/view/View;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    :goto_1
    return-void
.end method

.method public OooOooO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/O;->Oooo0OO:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooOooo(Landroid/graphics/RectF;Landroid/view/View;Z)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    iput v0, p1, Landroid/graphics/RectF;->top:F

    .line 7
    .line 8
    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    int-to-float v0, v0

    .line 13
    iput v0, p1, Landroid/graphics/RectF;->bottom:F

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    int-to-float v0, v0

    .line 20
    iput v0, p1, Landroid/graphics/RectF;->left:F

    .line 21
    .line 22
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    int-to-float v0, v0

    .line 27
    iput v0, p1, Landroid/graphics/RectF;->right:F

    .line 28
    .line 29
    if-eqz p3, :cond_0

    .line 30
    .line 31
    invoke-virtual {p2}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p2, p1}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/O;->OooO0O0()Lcom/ninja/engine/ooooOoo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
