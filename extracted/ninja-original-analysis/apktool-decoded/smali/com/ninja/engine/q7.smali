.class public Lcom/ninja/engine/q7;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/q7$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOo:I = 0x0

.field public static final OooOo0:Ljava/lang/String; = "MotionScene"

.field public static final OooOo0O:Z = false

.field public static final OooOo0o:I = 0x8

.field public static final OooOoO:I = -0x1

.field public static final OooOoO0:I = 0x1

.field public static final OooOoOO:I = -0x2

.field public static final OooOoo:Z = false

.field public static final OooOoo0:I = -0x1

.field public static final OooOooO:I = 0x0

.field public static final OooOooo:I = 0x1

.field public static final Oooo:Ljava/lang/String; = "ViewTransition"

.field public static final Oooo0:Ljava/lang/String; = "OnSwipe"

.field public static final Oooo000:I = 0x2

.field public static final Oooo00O:Ljava/lang/String; = "MotionScene"

.field public static final Oooo00o:Ljava/lang/String; = "Transition"

.field public static final Oooo0O0:Ljava/lang/String; = "OnClick"

.field public static final Oooo0OO:Ljava/lang/String; = "StateSet"

.field public static final Oooo0o:Ljava/lang/String; = "include"

.field public static final Oooo0o0:Ljava/lang/String; = "Include"

.field public static final Oooo0oO:Ljava/lang/String; = "KeyFrameSet"

.field public static final Oooo0oo:Ljava/lang/String; = "ConstraintSet"

.field public static final OoooO:I = 0x3

.field public static final OoooO0:I = 0x1

.field public static final OoooO00:I = 0x0

.field public static final OoooO0O:I = 0x2

.field public static final OoooOO0:I = 0x4

.field public static final OoooOOO:I = 0x6

.field public static final o000oOoO:I = 0x5


# instance fields
.field public OooO:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO00o:Lcom/ninja/engine/m7;

.field public OooO0O0:Landroidx/constraintlayout/widget/OooOOO;

.field public OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

.field public OooO0Oo:Z

.field public OooO0o:Lcom/ninja/engine/q7$OooO0O0;

.field public OooO0o0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/q7$OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0oO:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/q7$OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0oo:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/constraintlayout/widget/OooO0o;",
            ">;"
        }
    .end annotation
.end field

.field public OooOO0:Landroid/util/SparseIntArray;

.field public OooOO0O:I

.field public OooOO0o:I

.field public OooOOO:Z

.field public OooOOO0:Landroid/view/MotionEvent;

.field public OooOOOO:Z

.field public OooOOOo:Lcom/ninja/engine/m7$OooO0oo;

.field public final OooOOo:Lcom/ninja/engine/iH;

.field public OooOOo0:Z

.field public OooOOoo:F

.field public OooOo00:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/m7;I)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooO0O0:Landroidx/constraintlayout/widget/OooOOO;

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/ninja/engine/q7;->OooO0Oo:Z

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooO0o:Lcom/ninja/engine/q7$OooO0O0;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooO0oO:Ljava/util/ArrayList;

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooO:Ljava/util/HashMap;

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooOO0:Landroid/util/SparseIntArray;

    const/16 v0, 0x190

    iput v0, p0, Lcom/ninja/engine/q7;->OooOO0O:I

    iput v1, p0, Lcom/ninja/engine/q7;->OooOO0o:I

    iput-boolean v1, p0, Lcom/ninja/engine/q7;->OooOOO:Z

    iput-boolean v1, p0, Lcom/ninja/engine/q7;->OooOOOO:Z

    iput-object p2, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    new-instance v0, Lcom/ninja/engine/iH;

    invoke-direct {v0, p2}, Lcom/ninja/engine/iH;-><init>(Lcom/ninja/engine/m7;)V

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooOOo:Lcom/ninja/engine/iH;

    invoke-virtual {p0, p1, p3}, Lcom/ninja/engine/q7;->OoooOOO(Landroid/content/Context;I)V

    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    sget p2, Landroidx/constraintlayout/widget/OooOO0O$OooO0O0;->o0ooOO0:I

    new-instance p3, Landroidx/constraintlayout/widget/OooO0o;

    invoke-direct {p3}, Landroidx/constraintlayout/widget/OooO0o;-><init>()V

    invoke-virtual {p1, p2, p3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO:Ljava/util/HashMap;

    sget p2, Landroidx/constraintlayout/widget/OooOO0O$OooO0O0;->o0ooOO0:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const-string p3, "motion_base"

    invoke-virtual {p1, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/m7;)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooO0O0:Landroidx/constraintlayout/widget/OooOOO;

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/ninja/engine/q7;->OooO0Oo:Z

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooO0o:Lcom/ninja/engine/q7$OooO0O0;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooO0oO:Ljava/util/ArrayList;

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooO:Ljava/util/HashMap;

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooOO0:Landroid/util/SparseIntArray;

    const/16 v0, 0x190

    iput v0, p0, Lcom/ninja/engine/q7;->OooOO0O:I

    iput v1, p0, Lcom/ninja/engine/q7;->OooOO0o:I

    iput-boolean v1, p0, Lcom/ninja/engine/q7;->OooOOO:Z

    iput-boolean v1, p0, Lcom/ninja/engine/q7;->OooOOOO:Z

    iput-object p1, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    new-instance v0, Lcom/ninja/engine/iH;

    invoke-direct {v0, p1}, Lcom/ninja/engine/iH;-><init>(Lcom/ninja/engine/m7;)V

    iput-object v0, p0, Lcom/ninja/engine/q7;->OooOOo:Lcom/ninja/engine/iH;

    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/q7;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/q7;->OooOO0o:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/q7;)Landroid/util/SparseArray;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/q7;Landroid/content/Context;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/q7;->Ooooo00(Landroid/content/Context;I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/q7;)Lcom/ninja/engine/m7;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/q7;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/q7;->OooOO0O:I

    .line 2
    .line 3
    return p0
.end method

.method public static OooOoOO(Landroid/content/Context;ILorg/xmlpull/v1/XmlPullParser;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, ".("

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/oO0ooO0o;->OooO(Landroid/content/Context;I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string p0, ".xml:"

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p0, ") \""

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string p0, "\""

    .line 43
    .line 44
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method

.method public static oo000o(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, ""

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const/16 v0, 0x2f

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-gez v0, :cond_1

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/m7;I)Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/q7;->OoooOO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/q7;->OooO0Oo:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_a

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/ninja/engine/q7$OooO0O0;

    .line 31
    .line 32
    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooOOo(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_3

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    iget-object v3, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 40
    .line 41
    const/4 v4, 0x2

    .line 42
    if-ne v3, v2, :cond_4

    .line 43
    .line 44
    invoke-virtual {v3, v4}, Lcom/ninja/engine/q7$OooO0O0;->Oooo0o0(I)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_4

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_4
    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    const/4 v5, 0x1

    .line 56
    if-ne p2, v3, :cond_7

    .line 57
    .line 58
    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooOOo(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    const/4 v6, 0x4

    .line 63
    if-eq v3, v6, :cond_5

    .line 64
    .line 65
    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooOOo(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-ne v3, v4, :cond_7

    .line 70
    .line 71
    :cond_5
    sget-object p2, Lcom/ninja/engine/m7$OooOO0o;->OooOo0O:Lcom/ninja/engine/m7$OooOO0o;

    .line 72
    .line 73
    invoke-virtual {p1, p2}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v2}, Lcom/ninja/engine/m7;->setTransition(Lcom/ninja/engine/q7$OooO0O0;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooOOo(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-ne v0, v6, :cond_6

    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/ninja/engine/m7;->o0000o()V

    .line 86
    .line 87
    .line 88
    sget-object p2, Lcom/ninja/engine/m7$OooOO0o;->OooOo00:Lcom/ninja/engine/m7$OooOO0o;

    .line 89
    .line 90
    invoke-virtual {p1, p2}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 91
    .line 92
    .line 93
    sget-object p2, Lcom/ninja/engine/m7$OooOO0o;->OooOo0:Lcom/ninja/engine/m7$OooOO0o;

    .line 94
    .line 95
    invoke-virtual {p1, p2}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Lcom/ninja/engine/m7;->setProgress(F)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v5}, Lcom/ninja/engine/m7;->o0Oo0oo(Z)V

    .line 105
    .line 106
    .line 107
    sget-object v0, Lcom/ninja/engine/m7$OooOO0o;->OooOo00:Lcom/ninja/engine/m7$OooOO0o;

    .line 108
    .line 109
    invoke-virtual {p1, v0}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 110
    .line 111
    .line 112
    sget-object v0, Lcom/ninja/engine/m7$OooOO0o;->OooOo0:Lcom/ninja/engine/m7$OooOO0o;

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, p2}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/ninja/engine/m7;->o0000O0O()V

    .line 121
    .line 122
    .line 123
    :goto_1
    return v5

    .line 124
    :cond_7
    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooO00o(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-ne p2, v3, :cond_2

    .line 129
    .line 130
    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooOOo(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    const/4 v4, 0x3

    .line 135
    if-eq v3, v4, :cond_8

    .line 136
    .line 137
    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooOOo(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-ne v3, v5, :cond_2

    .line 142
    .line 143
    :cond_8
    sget-object p2, Lcom/ninja/engine/m7$OooOO0o;->OooOo0O:Lcom/ninja/engine/m7$OooOO0o;

    .line 144
    .line 145
    invoke-virtual {p1, p2}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1, v2}, Lcom/ninja/engine/m7;->setTransition(Lcom/ninja/engine/q7$OooO0O0;)V

    .line 149
    .line 150
    .line 151
    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooOOo(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-ne v0, v4, :cond_9

    .line 156
    .line 157
    invoke-virtual {p1}, Lcom/ninja/engine/m7;->o0000oOO()V

    .line 158
    .line 159
    .line 160
    sget-object p2, Lcom/ninja/engine/m7$OooOO0o;->OooOo00:Lcom/ninja/engine/m7$OooOO0o;

    .line 161
    .line 162
    invoke-virtual {p1, p2}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 163
    .line 164
    .line 165
    sget-object p2, Lcom/ninja/engine/m7$OooOO0o;->OooOo0:Lcom/ninja/engine/m7$OooOO0o;

    .line 166
    .line 167
    invoke-virtual {p1, p2}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 168
    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_9
    const/4 v0, 0x0

    .line 172
    invoke-virtual {p1, v0}, Lcom/ninja/engine/m7;->setProgress(F)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1, v5}, Lcom/ninja/engine/m7;->o0Oo0oo(Z)V

    .line 176
    .line 177
    .line 178
    sget-object v0, Lcom/ninja/engine/m7$OooOO0o;->OooOo00:Lcom/ninja/engine/m7$OooOO0o;

    .line 179
    .line 180
    invoke-virtual {p1, v0}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 181
    .line 182
    .line 183
    sget-object v0, Lcom/ninja/engine/m7$OooOO0o;->OooOo0:Lcom/ninja/engine/m7$OooOO0o;

    .line 184
    .line 185
    invoke-virtual {p1, v0}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, p2}, Lcom/ninja/engine/m7;->setState(Lcom/ninja/engine/m7$OooOO0o;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1}, Lcom/ninja/engine/m7;->o0000O0O()V

    .line 192
    .line 193
    .line 194
    :goto_2
    return v5

    .line 195
    :cond_a
    return v1
.end method

.method public OooO0o(Lcom/ninja/engine/m7;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/ninja/engine/q7$OooO0O0;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-lez v2, :cond_0

    .line 28
    .line 29
    invoke-static {v1}, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Lcom/ninja/engine/q7$OooO0O0$OooO00o;

    .line 48
    .line 49
    invoke-virtual {v2, p1}, Lcom/ninja/engine/q7$OooO0O0$OooO00o;->OooO0OO(Lcom/ninja/engine/m7;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0oO:Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lcom/ninja/engine/q7$OooO0O0;

    .line 70
    .line 71
    invoke-static {v1}, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-lez v2, :cond_2

    .line 80
    .line 81
    invoke-static {v1}, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_2

    .line 94
    .line 95
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Lcom/ninja/engine/q7$OooO0O0$OooO00o;

    .line 100
    .line 101
    invoke-virtual {v2, p1}, Lcom/ninja/engine/q7$OooO0O0$OooO00o;->OooO0OO(Lcom/ninja/engine/m7;)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_5

    .line 116
    .line 117
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Lcom/ninja/engine/q7$OooO0O0;

    .line 122
    .line 123
    invoke-static {v1}, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-lez v2, :cond_4

    .line 132
    .line 133
    invoke-static {v1}, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_4

    .line 146
    .line 147
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, Lcom/ninja/engine/q7$OooO0O0$OooO00o;

    .line 152
    .line 153
    invoke-virtual {v3, p1, p2, v1}, Lcom/ninja/engine/q7$OooO0O0$OooO00o;->OooO00o(Lcom/ninja/engine/m7;ILcom/ninja/engine/q7$OooO0O0;)V

    .line 154
    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_5
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0oO:Ljava/util/ArrayList;

    .line 158
    .line 159
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-eqz v1, :cond_7

    .line 168
    .line 169
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    check-cast v1, Lcom/ninja/engine/q7$OooO0O0;

    .line 174
    .line 175
    invoke-static {v1}, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    if-lez v2, :cond_6

    .line 184
    .line 185
    invoke-static {v1}, Lcom/ninja/engine/q7$OooO0O0;->OooOOOo(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    if-eqz v3, :cond_6

    .line 198
    .line 199
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    check-cast v3, Lcom/ninja/engine/q7$OooO0O0$OooO00o;

    .line 204
    .line 205
    invoke-virtual {v3, p1, p2, v1}, Lcom/ninja/engine/q7$OooO0O0$OooO00o;->OooO00o(Lcom/ninja/engine/m7;ILcom/ninja/engine/q7$OooO0O0;)V

    .line 206
    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_7
    return-void
.end method

.method public OooO0oO(Lcom/ninja/engine/q7$OooO0O0;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/q7;->OooOo0o(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v1, v0, p1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public OooO0oo(ILcom/ninja/engine/Z6;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooOOo:Lcom/ninja/engine/iH;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/iH;->OooO0o0(ILcom/ninja/engine/Z6;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooOO0(IFFLandroid/view/MotionEvent;)Lcom/ninja/engine/q7$OooO0O0;
    .locals 16

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    move/from16 v3, p3

    const/4 v4, -0x1

    if-eq v1, v4, :cond_7

    .line 1
    invoke-virtual/range {p0 .. p1}, Lcom/ninja/engine/q7;->OoooO0(I)Ljava/util/List;

    move-result-object v4

    new-instance v5, Landroid/graphics/RectF;

    invoke-direct {v5}, Landroid/graphics/RectF;-><init>()V

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v6, 0x0

    const/4 v7, 0x0

    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/ninja/engine/q7$OooO0O0;

    invoke-static {v8}, Lcom/ninja/engine/q7$OooO0O0;->OooOOo0(Lcom/ninja/engine/q7$OooO0O0;)Z

    move-result v9

    if-eqz v9, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v8}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    move-result-object v9

    if-eqz v9, :cond_0

    invoke-static {v8}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    move-result-object v9

    iget-boolean v10, v0, Lcom/ninja/engine/q7;->OooOOo0:Z

    invoke-virtual {v9, v10}, Lcom/ninja/engine/vA;->OooOooO(Z)V

    invoke-static {v8}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    move-result-object v9

    iget-object v10, v0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    invoke-virtual {v9, v10, v5}, Lcom/ninja/engine/vA;->OooOOo(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    move-result-object v9

    if-eqz v9, :cond_2

    if-eqz p4, :cond_2

    invoke-virtual/range {p4 .. p4}, Landroid/view/MotionEvent;->getX()F

    move-result v10

    invoke-virtual/range {p4 .. p4}, Landroid/view/MotionEvent;->getY()F

    move-result v11

    invoke-virtual {v9, v10, v11}, Landroid/graphics/RectF;->contains(FF)Z

    move-result v9

    if-nez v9, :cond_2

    goto :goto_0

    :cond_2
    invoke-static {v8}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    move-result-object v9

    iget-object v10, v0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    invoke-virtual {v9, v10, v5}, Lcom/ninja/engine/vA;->OooO0oO(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    move-result-object v9

    if-eqz v9, :cond_3

    if-eqz p4, :cond_3

    invoke-virtual/range {p4 .. p4}, Landroid/view/MotionEvent;->getX()F

    move-result v10

    invoke-virtual/range {p4 .. p4}, Landroid/view/MotionEvent;->getY()F

    move-result v11

    invoke-virtual {v9, v10, v11}, Landroid/graphics/RectF;->contains(FF)Z

    move-result v9

    if-nez v9, :cond_3

    goto :goto_0

    :cond_3
    invoke-static {v8}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    move-result-object v9

    invoke-virtual {v9, v2, v3}, Lcom/ninja/engine/vA;->OooO00o(FF)F

    move-result v9

    invoke-static {v8}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    move-result-object v10

    iget-boolean v10, v10, Lcom/ninja/engine/vA;->OooOO0o:Z

    if-eqz v10, :cond_4

    if-eqz p4, :cond_4

    invoke-virtual/range {p4 .. p4}, Landroid/view/MotionEvent;->getX()F

    move-result v9

    invoke-static {v8}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    move-result-object v10

    iget v10, v10, Lcom/ninja/engine/vA;->OooO:F

    sub-float/2addr v9, v10

    invoke-virtual/range {p4 .. p4}, Landroid/view/MotionEvent;->getY()F

    move-result v10

    invoke-static {v8}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    move-result-object v11

    iget v11, v11, Lcom/ninja/engine/vA;->OooOO0:F

    sub-float/2addr v10, v11

    add-float v11, v2, v9

    add-float v12, v3, v10

    float-to-double v12, v12

    float-to-double v14, v11

    invoke-static {v12, v13, v14, v15}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v11

    float-to-double v13, v9

    float-to-double v9, v10

    invoke-static {v13, v14, v9, v10}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v9

    sub-double/2addr v11, v9

    double-to-float v9, v11

    const/high16 v10, 0x41200000    # 10.0f

    mul-float v9, v9, v10

    :cond_4
    invoke-static {v8}, Lcom/ninja/engine/q7$OooO0O0;->OooO00o(Lcom/ninja/engine/q7$OooO0O0;)I

    move-result v10

    if-ne v10, v1, :cond_5

    const/high16 v10, -0x40800000    # -1.0f

    :goto_1
    mul-float v9, v9, v10

    goto :goto_2

    :cond_5
    const v10, 0x3f8ccccd    # 1.1f

    goto :goto_1

    :goto_2
    cmpl-float v10, v9, v6

    if-lez v10, :cond_0

    move-object v7, v8

    move v6, v9

    goto/16 :goto_0

    :cond_6
    return-object v7

    :cond_7
    iget-object v1, v0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    return-object v1
.end method

.method public OooOO0O(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/q7;->OooO0Oo:Z

    .line 2
    .line 3
    return-void
.end method

.method public OooOO0o(IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooOOo:Lcom/ninja/engine/iH;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/iH;->OooO0o(IZ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOOO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/vA;->OooO0o0()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public OooOOO0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0O(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, -0x1

    .line 11
    :goto_0
    return v0
.end method

.method public OooOOOO(I)Landroidx/constraintlayout/widget/OooO0o;
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, p1, v0, v0}, Lcom/ninja/engine/q7;->OooOOOo(III)Landroidx/constraintlayout/widget/OooO0o;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public OooOOOo(III)Landroidx/constraintlayout/widget/OooO0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0O0:Landroidx/constraintlayout/widget/OooOOO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, p3}, Landroidx/constraintlayout/widget/OooOOO;->OooO0o0(III)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 p3, -0x1

    .line 10
    if-eq p2, p3, :cond_0

    .line 11
    .line 12
    move p1, p2

    .line 13
    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 14
    .line 15
    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-nez p2, :cond_1

    .line 20
    .line 21
    new-instance p2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string p3, "Warning could not find ConstraintSet id/"

    .line 27
    .line 28
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object p3, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    .line 32
    .line 33
    invoke-virtual {p3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-static {p3, p1}, Lcom/ninja/engine/oO0ooO0o;->OooO(Landroid/content/Context;I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p1, " In MotionScene"

    .line 45
    .line 46
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 50
    .line 51
    const/4 p2, 0x0

    .line 52
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    :goto_0
    check-cast p1, Landroidx/constraintlayout/widget/OooO0o;

    .line 61
    .line 62
    return-object p1

    .line 63
    :cond_1
    iget-object p2, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    goto :goto_0
.end method

.method public OooOOo()[I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-array v1, v0, [I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v0, :cond_0

    .line 11
    .line 12
    iget-object v3, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 13
    .line 14
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    aput v3, v1, v2

    .line 19
    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-object v1
.end method

.method public OooOOo0(Landroid/content/Context;Ljava/lang/String;)Landroidx/constraintlayout/widget/OooO0o;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroidx/constraintlayout/widget/OooO0o;

    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 p1, 0x0

    .line 43
    return-object p1
.end method

.method public OooOOoo()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/q7$OooO0O0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo()Landroid/view/animation/Interpolator;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooO0oO(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x2

    .line 8
    if-eq v0, v1, :cond_7

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    if-eq v0, v1, :cond_6

    .line 12
    .line 13
    if-eqz v0, :cond_5

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-eq v0, v1, :cond_4

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq v0, v1, :cond_3

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    if-eq v0, v1, :cond_2

    .line 23
    .line 24
    const/4 v1, 0x5

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    const/4 v1, 0x6

    .line 28
    if-eq v0, v1, :cond_0

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    return-object v0

    .line 32
    :cond_0
    new-instance v0, Landroid/view/animation/AnticipateInterpolator;

    .line 33
    .line 34
    invoke-direct {v0}, Landroid/view/animation/AnticipateInterpolator;-><init>()V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_1
    new-instance v0, Landroid/view/animation/OvershootInterpolator;

    .line 39
    .line 40
    invoke-direct {v0}, Landroid/view/animation/OvershootInterpolator;-><init>()V

    .line 41
    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_2
    new-instance v0, Landroid/view/animation/BounceInterpolator;

    .line 45
    .line 46
    invoke-direct {v0}, Landroid/view/animation/BounceInterpolator;-><init>()V

    .line 47
    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_3
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 51
    .line 52
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 53
    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_4
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    .line 57
    .line 58
    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_5
    new-instance v0, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 63
    .line 64
    invoke-direct {v0}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 65
    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_6
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 69
    .line 70
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooO0oo(Lcom/ninja/engine/q7$OooO0O0;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {v0}, Lcom/ninja/engine/oOOoO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOoO;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v1, Lcom/ninja/engine/q7$OooO00o;

    .line 79
    .line 80
    invoke-direct {v1, p0, v0}, Lcom/ninja/engine/q7$OooO00o;-><init>(Lcom/ninja/engine/q7;Lcom/ninja/engine/oOOoO;)V

    .line 81
    .line 82
    .line 83
    return-object v1

    .line 84
    :cond_7
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 91
    .line 92
    invoke-static {v1}, Lcom/ninja/engine/q7$OooO0O0;->OooO(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    invoke-static {v0, v1}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    return-object v0
.end method

.method public OooOo0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooO00o(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OooOo00()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget v0, p0, Lcom/ninja/engine/q7;->OooOO0O:I

    .line 11
    .line 12
    return v0
.end method

.method public final OooOo0O(Landroid/content/Context;Ljava/lang/String;)I
    .locals 5

    .line 1
    const-string v0, "/"

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, -0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/16 v0, 0x2f

    .line 12
    .line 13
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    add-int/2addr v0, v1

    .line 18
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const-string v4, "id"

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v3, v0, v4, p1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p1, -0x1

    .line 38
    :goto_0
    if-ne p1, v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-le v0, v1, :cond_1

    .line 45
    .line 46
    invoke-virtual {p2, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    :cond_1
    return p1
.end method

.method public final OooOo0o(Lcom/ninja/engine/q7$OooO0O0;)I
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/q7$OooO0O0;->OooOOOO(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p1, v0, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/ninja/engine/q7$OooO0O0;

    .line 24
    .line 25
    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooOOOO(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-ne v2, p1, :cond_0

    .line 30
    .line 31
    return v1

    .line 32
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return v0

    .line 36
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 37
    .line 38
    const-string v0, "The transition must have an id"

    .line 39
    .line 40
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1
.end method

.method public OooOoO(Lcom/ninja/engine/Z6;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0o:Lcom/ninja/engine/q7$OooO0O0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooO0o(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/ninja/engine/oooooOO;

    .line 28
    .line 29
    invoke-virtual {v1, p1}, Lcom/ninja/engine/oooooOO;->OooO0O0(Lcom/ninja/engine/Z6;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void

    .line 34
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooO0o(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Lcom/ninja/engine/oooooOO;

    .line 53
    .line 54
    invoke-virtual {v1, p1}, Lcom/ninja/engine/oooooOO;->OooO0O0(Lcom/ninja/engine/Z6;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    return-void
.end method

.method public OooOoO0(Landroid/content/Context;III)Lcom/ninja/engine/ooooOoo;
    .locals 6

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/q7$OooO0O0;->OooO0o(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_4

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/ninja/engine/oooooOO;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/ninja/engine/oooooOO;->OooO0o0()Ljava/util/Set;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-ne p3, v4, :cond_2

    .line 52
    .line 53
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    invoke-virtual {v1, v3}, Lcom/ninja/engine/oooooOO;->OooO0Oo(I)Ljava/util/ArrayList;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    :cond_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    check-cast v4, Lcom/ninja/engine/ooooOoo;

    .line 76
    .line 77
    iget v5, v4, Lcom/ninja/engine/ooooOoo;->OooO00o:I

    .line 78
    .line 79
    if-ne v5, p4, :cond_3

    .line 80
    .line 81
    iget v5, v4, Lcom/ninja/engine/ooooOoo;->OooO0Oo:I

    .line 82
    .line 83
    if-ne v5, p2, :cond_3

    .line 84
    .line 85
    return-object v4

    .line 86
    :cond_4
    return-object v0
.end method

.method public OooOoo()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/vA;->OooO()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public varargs OooOoo0([Ljava/lang/String;)[I
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-array v1, v0, [I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    if-ge v2, v0, :cond_1

    .line 12
    .line 13
    iget-object v4, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 14
    .line 15
    invoke-virtual {v4, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    check-cast v4, Landroidx/constraintlayout/widget/OooO0o;

    .line 20
    .line 21
    iget-object v5, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 22
    .line 23
    invoke-virtual {v5, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    invoke-virtual {v4, p1}, Landroidx/constraintlayout/widget/OooO0o;->o0O0O00([Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-eqz v6, :cond_0

    .line 32
    .line 33
    invoke-virtual {v4}, Landroidx/constraintlayout/widget/OooO0o;->o00oO0o()[Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    add-int/lit8 v4, v3, 0x1

    .line 37
    .line 38
    aput v5, v1, v3

    .line 39
    .line 40
    move v3, v4

    .line 41
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-static {v1, v3}, Ljava/util/Arrays;->copyOf([II)[I

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method public OooOooO()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/vA;->OooOO0()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public OooOooo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/vA;->OooOO0O()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public Oooo(I)Lcom/ninja/engine/q7$OooO0O0;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/ninja/engine/q7$OooO0O0;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/ninja/engine/q7$OooO0O0;->OooOOOO(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-ne v2, p1, :cond_0

    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    return-object p1
.end method

.method public Oooo0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/vA;->OooOOO0()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public Oooo000(Landroid/view/View;I)F
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public Oooo00O(FF)F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/vA;->OooOO0o(FF)F

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public final Oooo00o(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0O0:Landroidx/constraintlayout/widget/OooOOO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    invoke-virtual {v0, p1, v1, v1}, Landroidx/constraintlayout/widget/OooOOO;->OooO0o0(III)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    return p1
.end method

.method public Oooo0O0()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/vA;->OooOOO()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public Oooo0OO()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/vA;->OooOOOO()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public Oooo0o()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/vA;->OooOOo0()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public Oooo0o0()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/vA;->OooOOOo()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method public Oooo0oO()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOOO0(Lcom/ninja/engine/q7$OooO0O0;)F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public Oooo0oo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public OoooO(Landroid/view/View;I)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooO0o(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_3

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lcom/ninja/engine/oooooOO;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-virtual {v2, v3}, Lcom/ninja/engine/oooooOO;->OooO0Oo(I)Ljava/util/ArrayList;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_1

    .line 44
    .line 45
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Lcom/ninja/engine/ooooOoo;

    .line 50
    .line 51
    iget v3, v3, Lcom/ninja/engine/ooooOoo;->OooO00o:I

    .line 52
    .line 53
    if-ne v3, p2, :cond_2

    .line 54
    .line 55
    const/4 p1, 0x1

    .line 56
    return p1

    .line 57
    :cond_3
    return v1
.end method

.method public OoooO0(I)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/ninja/engine/q7$OooO0O0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/q7;->Oooo00o(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/ninja/engine/q7$OooO0O0;

    .line 27
    .line 28
    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eq v3, p1, :cond_1

    .line 33
    .line 34
    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooO00o(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-ne v3, p1, :cond_0

    .line 39
    .line 40
    :cond_1
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-object v0
.end method

.method public OoooO00(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/ninja/engine/q7$OooO0O0;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-ne v1, p1, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x1

    .line 28
    return p1
.end method

.method public final OoooO0O(I)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooOO0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseIntArray;->get(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooOO0:Landroid/util/SparseIntArray;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/util/SparseIntArray;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    :goto_0
    if-lez v0, :cond_2

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v0, p1, :cond_0

    .line 17
    .line 18
    return v2

    .line 19
    :cond_0
    add-int/lit8 v3, v1, -0x1

    .line 20
    .line 21
    if-gez v1, :cond_1

    .line 22
    .line 23
    return v2

    .line 24
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooOO0:Landroid/util/SparseIntArray;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Landroid/util/SparseIntArray;->get(I)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    move v1, v3

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    const/4 p1, 0x0

    .line 33
    return p1
.end method

.method public final OoooOO0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooOOOo:Lcom/ninja/engine/m7$OooO0oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public final OoooOOO(Landroid/content/Context;I)V
    .locals 8

    .line 1
    const-string v0, "Error parsing resource: "

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p2}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object v1

    :try_start_0
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v2

    const/4 v3, 0x0

    :goto_0
    const/4 v4, 0x1

    if-eq v2, v4, :cond_6

    const/4 v5, 0x2

    if-eq v2, v5, :cond_0

    goto/16 :goto_4

    :cond_0
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v6

    const/4 v7, -0x1

    sparse-switch v6, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v4, "include"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v4, 0x6

    goto :goto_2

    :sswitch_1
    const-string v4, "StateSet"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v4, 0x4

    goto :goto_2

    :sswitch_2
    const-string v4, "MotionScene"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v4, 0x0

    goto :goto_2

    :sswitch_3
    const-string v4, "OnSwipe"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v4, 0x2

    goto :goto_2

    :sswitch_4
    const-string v4, "OnClick"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v4, 0x3

    goto :goto_2

    :sswitch_5
    const-string v5, "Transition"

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_2

    :sswitch_6
    const-string v4, "ViewTransition"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/16 v4, 0x9

    goto :goto_2

    :sswitch_7
    const-string v4, "Include"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v4, 0x7

    goto :goto_2

    :sswitch_8
    const-string v4, "KeyFrameSet"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/16 v4, 0x8

    goto :goto_2

    :sswitch_9
    const-string v4, "ConstraintSet"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v4, 0x5

    goto :goto_2

    :cond_1
    :goto_1
    const/4 v4, -0x1

    :goto_2
    packed-switch v4, :pswitch_data_0

    goto/16 :goto_4

    :pswitch_0
    new-instance v2, Lcom/ninja/engine/gH;

    invoke-direct {v2, p1, v1}, Lcom/ninja/engine/gH;-><init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    iget-object v4, p0, Lcom/ninja/engine/q7;->OooOOo:Lcom/ninja/engine/iH;

    invoke-virtual {v4, v2}, Lcom/ninja/engine/iH;->OooO0O0(Lcom/ninja/engine/gH;)V

    goto/16 :goto_4

    :pswitch_1
    new-instance v2, Lcom/ninja/engine/oooooOO;

    invoke-direct {v2, p1, v1}, Lcom/ninja/engine/oooooOO;-><init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    if-eqz v3, :cond_5

    invoke-static {v3}, Lcom/ninja/engine/q7$OooO0O0;->OooO0o(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    :pswitch_2
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/q7;->Ooooo0o(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    goto/16 :goto_4

    :pswitch_3
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/q7;->OoooOoo(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)I

    goto/16 :goto_4

    :pswitch_4
    new-instance v2, Landroidx/constraintlayout/widget/OooOOO;

    invoke-direct {v2, p1, v1}, Landroidx/constraintlayout/widget/OooOOO;-><init>(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    iput-object v2, p0, Lcom/ninja/engine/q7;->OooO0O0:Landroidx/constraintlayout/widget/OooOOO;

    goto/16 :goto_4

    :pswitch_5
    if-eqz v3, :cond_5

    iget-object v2, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    invoke-virtual {v2}, Landroid/view/View;->isInEditMode()Z

    move-result v2

    if-nez v2, :cond_5

    invoke-virtual {v3, p1, v1}, Lcom/ninja/engine/q7$OooO0O0;->OooOo0O(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    goto/16 :goto_4

    :pswitch_6
    if-nez v3, :cond_2

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, p2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    move-result v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, " OnSwipe ("

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ".xml:"

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ")"

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_2
    if-eqz v3, :cond_5

    new-instance v2, Lcom/ninja/engine/vA;

    iget-object v4, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    invoke-direct {v2, p1, v4, v1}, Lcom/ninja/engine/vA;-><init>(Landroid/content/Context;Lcom/ninja/engine/m7;Lorg/xmlpull/v1/XmlPullParser;)V

    invoke-static {v3, v2}, Lcom/ninja/engine/q7$OooO0O0;->OooOOO(Lcom/ninja/engine/q7$OooO0O0;Lcom/ninja/engine/vA;)Lcom/ninja/engine/vA;

    goto :goto_4

    :pswitch_7
    iget-object v2, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    new-instance v3, Lcom/ninja/engine/q7$OooO0O0;

    invoke-direct {v3, p0, p1, v1}, Lcom/ninja/engine/q7$OooO0O0;-><init>(Lcom/ninja/engine/q7;Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    if-nez v2, :cond_3

    invoke-static {v3}, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0(Lcom/ninja/engine/q7$OooO0O0;)Z

    move-result v2

    if-nez v2, :cond_3

    iput-object v3, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    invoke-static {v3}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    move-result-object v2

    if-eqz v2, :cond_3

    iget-object v2, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    invoke-static {v2}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    move-result-object v2

    iget-boolean v4, p0, Lcom/ninja/engine/q7;->OooOOo0:Z

    invoke-virtual {v2, v4}, Lcom/ninja/engine/vA;->OooOooO(Z)V

    :cond_3
    invoke-static {v3}, Lcom/ninja/engine/q7$OooO0O0;->OooO0o0(Lcom/ninja/engine/q7$OooO0O0;)Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-static {v3}, Lcom/ninja/engine/q7$OooO0O0;->OooO00o(Lcom/ninja/engine/q7$OooO0O0;)I

    move-result v2

    if-ne v2, v7, :cond_4

    iput-object v3, p0, Lcom/ninja/engine/q7;->OooO0o:Lcom/ninja/engine/q7$OooO0O0;

    goto :goto_3

    :cond_4
    iget-object v2, p0, Lcom/ninja/engine/q7;->OooO0oO:Ljava/util/ArrayList;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_3
    iget-object v2, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_4

    :pswitch_8
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/q7;->OooooO0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    :cond_5
    :goto_4
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v2
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_0

    :catch_0
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    :goto_5
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    goto :goto_6

    :catch_1
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    goto :goto_5

    :cond_6
    :goto_6
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x50764adb -> :sswitch_9
        -0x49df9cec -> :sswitch_8
        -0x28fe1378 -> :sswitch_7
        0x3b205fa -> :sswitch_6
        0x100d4975 -> :sswitch_5
        0x12a432c9 -> :sswitch_4
        0x138aac7b -> :sswitch_3
        0x2f487256 -> :sswitch_2
        0x526c4e31 -> :sswitch_1
        0x73c954a8 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public OoooOOo(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Integer;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public OoooOo0(I)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ljava/lang/Integer;

    .line 28
    .line 29
    if-nez v2, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-ne v2, p1, :cond_0

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Ljava/lang/String;

    .line 43
    .line 44
    return-object p1

    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    return-object p1
.end method

.method public OoooOoO(ZIIII)V
    .locals 0

    .line 1
    return-void
.end method

.method public final OoooOoo(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)I
    .locals 13

    .line 1
    new-instance v0, Landroidx/constraintlayout/widget/OooO0o;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/constraintlayout/widget/OooO0o;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/widget/OooO0o;->o0000OoO(Z)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeCount()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, -0x1

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, -0x1

    .line 17
    const/4 v6, -0x1

    .line 18
    :goto_0
    const/4 v7, 0x1

    .line 19
    if-ge v4, v2, :cond_9

    .line 20
    .line 21
    invoke-interface {p2, v4}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v8

    .line 25
    invoke-interface {p2, v4}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v9

    .line 29
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 30
    .line 31
    .line 32
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result v10

    .line 36
    const/4 v11, 0x3

    .line 37
    const/4 v12, 0x2

    .line 38
    sparse-switch v10, :sswitch_data_0

    .line 39
    .line 40
    .line 41
    :goto_1
    const/4 v8, -0x1

    .line 42
    goto :goto_2

    .line 43
    :sswitch_0
    const-string v10, "stateLabels"

    .line 44
    .line 45
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    if-nez v8, :cond_0

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    const/4 v8, 0x3

    .line 53
    goto :goto_2

    .line 54
    :sswitch_1
    const-string v10, "id"

    .line 55
    .line 56
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    if-nez v8, :cond_1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    const/4 v8, 0x2

    .line 64
    goto :goto_2

    .line 65
    :sswitch_2
    const-string v10, "constraintRotate"

    .line 66
    .line 67
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    if-nez v8, :cond_2

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    const/4 v8, 0x1

    .line 75
    goto :goto_2

    .line 76
    :sswitch_3
    const-string v10, "deriveConstraintsFrom"

    .line 77
    .line 78
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    if-nez v8, :cond_3

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    const/4 v8, 0x0

    .line 86
    :goto_2
    packed-switch v8, :pswitch_data_0

    .line 87
    .line 88
    .line 89
    goto/16 :goto_5

    .line 90
    .line 91
    :pswitch_0
    invoke-virtual {v0, v9}, Landroidx/constraintlayout/widget/OooO0o;->o000O00(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    goto/16 :goto_5

    .line 95
    .line 96
    :pswitch_1
    invoke-virtual {p0, p1, v9}, Lcom/ninja/engine/q7;->OooOo0O(Landroid/content/Context;Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    iget-object v7, p0, Lcom/ninja/engine/q7;->OooO:Ljava/util/HashMap;

    .line 101
    .line 102
    invoke-static {v9}, Lcom/ninja/engine/q7;->oo000o(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    invoke-virtual {v7, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    invoke-static {p1, v5}, Lcom/ninja/engine/oO0ooO0o;->OooO(Landroid/content/Context;I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    iput-object v7, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0O0:Ljava/lang/String;

    .line 118
    .line 119
    goto/16 :goto_5

    .line 120
    .line 121
    :pswitch_2
    :try_start_0
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    iput v8, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    .line 127
    goto/16 :goto_5

    .line 128
    .line 129
    :catch_0
    nop

    .line 130
    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    .line 131
    .line 132
    .line 133
    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    const/4 v10, 0x4

    .line 138
    sparse-switch v8, :sswitch_data_1

    .line 139
    .line 140
    .line 141
    :goto_3
    const/4 v8, -0x1

    .line 142
    goto :goto_4

    .line 143
    :sswitch_4
    const-string v8, "x_right"

    .line 144
    .line 145
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v8

    .line 149
    if-nez v8, :cond_4

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_4
    const/4 v8, 0x4

    .line 153
    goto :goto_4

    .line 154
    :sswitch_5
    const-string v8, "right"

    .line 155
    .line 156
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v8

    .line 160
    if-nez v8, :cond_5

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_5
    const/4 v8, 0x3

    .line 164
    goto :goto_4

    .line 165
    :sswitch_6
    const-string v8, "none"

    .line 166
    .line 167
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v8

    .line 171
    if-nez v8, :cond_6

    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_6
    const/4 v8, 0x2

    .line 175
    goto :goto_4

    .line 176
    :sswitch_7
    const-string v8, "left"

    .line 177
    .line 178
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v8

    .line 182
    if-nez v8, :cond_7

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_7
    const/4 v8, 0x1

    .line 186
    goto :goto_4

    .line 187
    :sswitch_8
    const-string v8, "x_left"

    .line 188
    .line 189
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v8

    .line 193
    if-nez v8, :cond_8

    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_8
    const/4 v8, 0x0

    .line 197
    :goto_4
    packed-switch v8, :pswitch_data_1

    .line 198
    .line 199
    .line 200
    goto :goto_5

    .line 201
    :pswitch_3
    iput v11, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I

    .line 202
    .line 203
    goto :goto_5

    .line 204
    :pswitch_4
    iput v7, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I

    .line 205
    .line 206
    goto :goto_5

    .line 207
    :pswitch_5
    iput v1, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I

    .line 208
    .line 209
    goto :goto_5

    .line 210
    :pswitch_6
    iput v12, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I

    .line 211
    .line 212
    goto :goto_5

    .line 213
    :pswitch_7
    iput v10, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0o0:I

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :pswitch_8
    invoke-virtual {p0, p1, v9}, Lcom/ninja/engine/q7;->OooOo0O(Landroid/content/Context;Ljava/lang/String;)I

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    :goto_5
    add-int/lit8 v4, v4, 0x1

    .line 221
    .line 222
    goto/16 :goto_0

    .line 223
    .line 224
    :cond_9
    if-eq v5, v3, :cond_c

    .line 225
    .line 226
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    .line 227
    .line 228
    iget v1, v1, Lcom/ninja/engine/m7;->o0ooOoO:I

    .line 229
    .line 230
    if-eqz v1, :cond_a

    .line 231
    .line 232
    invoke-virtual {v0, v7}, Landroidx/constraintlayout/widget/OooO0o;->o000OO00(Z)V

    .line 233
    .line 234
    .line 235
    :cond_a
    invoke-virtual {v0, p1, p2}, Landroidx/constraintlayout/widget/OooO0o;->o0OO00O(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V

    .line 236
    .line 237
    .line 238
    if-eq v6, v3, :cond_b

    .line 239
    .line 240
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooOO0:Landroid/util/SparseIntArray;

    .line 241
    .line 242
    invoke-virtual {p1, v5, v6}, Landroid/util/SparseIntArray;->put(II)V

    .line 243
    .line 244
    .line 245
    :cond_b
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 246
    .line 247
    invoke-virtual {p1, v5, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    :cond_c
    return v5

    .line 251
    :sswitch_data_0
    .sparse-switch
        -0x59328327 -> :sswitch_3
        -0x44bbba68 -> :sswitch_2
        0xd1b -> :sswitch_1
        0x3a049ff0 -> :sswitch_0
    .end sparse-switch

    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x2dcd1c92 -> :sswitch_8
        0x32a007 -> :sswitch_7
        0x33af38 -> :sswitch_6
        0x677c21c -> :sswitch_5
        0x747feb95 -> :sswitch_4
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch
.end method

.method public final Ooooo00(Landroid/content/Context;I)I
    .locals 5

    .line 1
    const-string v0, "Error parsing resource: "

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p2}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :try_start_0
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    :goto_0
    const/4 v3, 0x1

    .line 16
    if-eq v2, v3, :cond_1

    .line 17
    .line 18
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const/4 v4, 0x2

    .line 23
    if-ne v4, v2, :cond_0

    .line 24
    .line 25
    const-string v2, "ConstraintSet"

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/q7;->OoooOoo(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    return p1

    .line 38
    :cond_0
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 39
    .line 40
    .line 41
    move-result v2
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    goto :goto_0

    .line 43
    :catch_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    :goto_1
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :catch_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    :goto_2
    const/4 p1, -0x1

    .line 62
    return p1
.end method

.method public final Ooooo0o(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 4

    .line 1
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    sget-object v0, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO000Oo0:[I

    .line 6
    .line 7
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    if-ge v1, v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->oO000Oo:I

    .line 23
    .line 24
    if-ne v2, v3, :cond_0

    .line 25
    .line 26
    const/4 v3, -0x1

    .line 27
    invoke-virtual {p2, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {p0, p1, v2}, Lcom/ninja/engine/q7;->Ooooo00(Landroid/content/Context;I)I

    .line 32
    .line 33
    .line 34
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final OooooO0(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 4

    .line 1
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    sget-object v0, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0oo00OO:[I

    .line 6
    .line 7
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    const/4 v0, 0x0

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    if-ge v1, p2, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0oo00Oo:I

    .line 24
    .line 25
    if-ne v2, v3, :cond_0

    .line 26
    .line 27
    iget v3, p0, Lcom/ninja/engine/q7;->OooOO0O:I

    .line 28
    .line 29
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    iput v2, p0, Lcom/ninja/engine/q7;->OooOO0O:I

    .line 34
    .line 35
    const/16 v3, 0x8

    .line 36
    .line 37
    if-ge v2, v3, :cond_1

    .line 38
    .line 39
    iput v3, p0, Lcom/ninja/engine/q7;->OooOO0O:I

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    sget v3, Landroidx/constraintlayout/widget/OooOO0O$OooO0OO;->o0oo00o0:I

    .line 43
    .line 44
    if-ne v2, v3, :cond_1

    .line 45
    .line 46
    invoke-virtual {p1, v2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    iput v2, p0, Lcom/ninja/engine/q7;->OooOO0o:I

    .line 51
    .line 52
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public OooooOO(FF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/vA;->OooOo0o(FF)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public OooooOo(FF)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/vA;->OooOo(FF)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final Oooooo(ILcom/ninja/engine/m7;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/constraintlayout/widget/OooO0o;

    .line 8
    .line 9
    iget-object v1, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0O0:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v1, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0OO:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooOO0:Landroid/util/SparseIntArray;

    .line 14
    .line 15
    invoke-virtual {v1, p1}, Landroid/util/SparseIntArray;->get(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-lez p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/q7;->Oooooo(ILcom/ninja/engine/m7;)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 25
    .line 26
    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Landroidx/constraintlayout/widget/OooO0o;

    .line 31
    .line 32
    if-nez p2, :cond_0

    .line 33
    .line 34
    new-instance p2, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v0, "ERROR! invalid deriveConstraintsFrom: @id/"

    .line 40
    .line 41
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    .line 45
    .line 46
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {v0, p1}, Lcom/ninja/engine/oO0ooO0o;->OooO(Landroid/content/Context;I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    iget-object v1, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0OO:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v1, "/"

    .line 69
    .line 70
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget-object v1, p2, Landroidx/constraintlayout/widget/OooO0o;->OooO0OO:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iput-object p1, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0OO:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v0, p2}, Landroidx/constraintlayout/widget/OooO0o;->o0000Ooo(Landroidx/constraintlayout/widget/OooO0o;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    iget-object v1, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0OO:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v1, "  layout"

    .line 99
    .line 100
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iput-object p1, v0, Landroidx/constraintlayout/widget/OooO0o;->OooO0OO:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {v0, p2}, Landroidx/constraintlayout/widget/OooO0o;->o00000o0(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 110
    .line 111
    .line 112
    :goto_0
    invoke-virtual {v0, v0}, Landroidx/constraintlayout/widget/OooO0o;->OooOOo0(Landroidx/constraintlayout/widget/OooO0o;)V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public Oooooo0(Landroid/view/MotionEvent;ILcom/ninja/engine/m7;)V
    .locals 12

    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooOOOo:Lcom/ninja/engine/m7$OooO0oo;

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/ninja/engine/m7;->o0000O0()Lcom/ninja/engine/m7$OooO0oo;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iput-object v1, p0, Lcom/ninja/engine/q7;->OooOOOo:Lcom/ninja/engine/m7$OooO0oo;

    .line 17
    .line 18
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooOOOo:Lcom/ninja/engine/m7$OooO0oo;

    .line 19
    .line 20
    invoke-interface {v1, p1}, Lcom/ninja/engine/m7$OooO0oo;->OooO0o0(Landroid/view/MotionEvent;)V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    const/4 v2, -0x1

    .line 25
    const/4 v3, 0x1

    .line 26
    if-eq p2, v2, :cond_b

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    const/4 v5, 0x0

    .line 33
    if-eqz v4, :cond_7

    .line 34
    .line 35
    const/4 v6, 0x2

    .line 36
    if-eq v4, v6, :cond_1

    .line 37
    .line 38
    goto/16 :goto_1

    .line 39
    .line 40
    :cond_1
    iget-boolean v4, p0, Lcom/ninja/engine/q7;->OooOOO:Z

    .line 41
    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    iget v6, p0, Lcom/ninja/engine/q7;->OooOo00:F

    .line 51
    .line 52
    sub-float/2addr v4, v6

    .line 53
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    iget v7, p0, Lcom/ninja/engine/q7;->OooOOoo:F

    .line 58
    .line 59
    sub-float/2addr v6, v7

    .line 60
    float-to-double v7, v6

    .line 61
    const-wide/16 v9, 0x0

    .line 62
    .line 63
    cmpl-double v11, v7, v9

    .line 64
    .line 65
    if-nez v11, :cond_3

    .line 66
    .line 67
    float-to-double v7, v4

    .line 68
    cmpl-double v11, v7, v9

    .line 69
    .line 70
    if-eqz v11, :cond_4

    .line 71
    .line 72
    :cond_3
    iget-object v7, p0, Lcom/ninja/engine/q7;->OooOOO0:Landroid/view/MotionEvent;

    .line 73
    .line 74
    if-nez v7, :cond_5

    .line 75
    .line 76
    :cond_4
    return-void

    .line 77
    :cond_5
    invoke-virtual {p0, p2, v6, v4, v7}, Lcom/ninja/engine/q7;->OooOO0(IFFLandroid/view/MotionEvent;)Lcom/ninja/engine/q7$OooO0O0;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    if-eqz v4, :cond_b

    .line 82
    .line 83
    invoke-virtual {p3, v4}, Lcom/ninja/engine/m7;->setTransition(Lcom/ninja/engine/q7$OooO0O0;)V

    .line 84
    .line 85
    .line 86
    iget-object v4, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 87
    .line 88
    invoke-static {v4}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    iget-object v6, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    .line 93
    .line 94
    invoke-virtual {v4, v6, v0}, Lcom/ninja/engine/vA;->OooOOo(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    if-eqz v0, :cond_6

    .line 99
    .line 100
    iget-object v4, p0, Lcom/ninja/engine/q7;->OooOOO0:Landroid/view/MotionEvent;

    .line 101
    .line 102
    invoke-virtual {v4}, Landroid/view/MotionEvent;->getX()F

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    iget-object v6, p0, Lcom/ninja/engine/q7;->OooOOO0:Landroid/view/MotionEvent;

    .line 107
    .line 108
    invoke-virtual {v6}, Landroid/view/MotionEvent;->getY()F

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    invoke-virtual {v0, v4, v6}, Landroid/graphics/RectF;->contains(FF)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-nez v0, :cond_6

    .line 117
    .line 118
    const/4 v5, 0x1

    .line 119
    :cond_6
    iput-boolean v5, p0, Lcom/ninja/engine/q7;->OooOOOO:Z

    .line 120
    .line 121
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 122
    .line 123
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iget v4, p0, Lcom/ninja/engine/q7;->OooOOoo:F

    .line 128
    .line 129
    iget v5, p0, Lcom/ninja/engine/q7;->OooOo00:F

    .line 130
    .line 131
    invoke-virtual {v0, v4, v5}, Lcom/ninja/engine/vA;->Oooo00O(FF)V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    iput p2, p0, Lcom/ninja/engine/q7;->OooOOoo:F

    .line 140
    .line 141
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 142
    .line 143
    .line 144
    move-result p2

    .line 145
    iput p2, p0, Lcom/ninja/engine/q7;->OooOo00:F

    .line 146
    .line 147
    iput-object p1, p0, Lcom/ninja/engine/q7;->OooOOO0:Landroid/view/MotionEvent;

    .line 148
    .line 149
    iput-boolean v5, p0, Lcom/ninja/engine/q7;->OooOOO:Z

    .line 150
    .line 151
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 152
    .line 153
    invoke-static {p1}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    if-eqz p1, :cond_a

    .line 158
    .line 159
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 160
    .line 161
    invoke-static {p1}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    iget-object p2, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    .line 166
    .line 167
    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/vA;->OooO0oO(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    if-eqz p1, :cond_8

    .line 172
    .line 173
    iget-object p2, p0, Lcom/ninja/engine/q7;->OooOOO0:Landroid/view/MotionEvent;

    .line 174
    .line 175
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 176
    .line 177
    .line 178
    move-result p2

    .line 179
    iget-object p3, p0, Lcom/ninja/engine/q7;->OooOOO0:Landroid/view/MotionEvent;

    .line 180
    .line 181
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getY()F

    .line 182
    .line 183
    .line 184
    move-result p3

    .line 185
    invoke-virtual {p1, p2, p3}, Landroid/graphics/RectF;->contains(FF)Z

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    if-nez p1, :cond_8

    .line 190
    .line 191
    iput-object v1, p0, Lcom/ninja/engine/q7;->OooOOO0:Landroid/view/MotionEvent;

    .line 192
    .line 193
    iput-boolean v3, p0, Lcom/ninja/engine/q7;->OooOOO:Z

    .line 194
    .line 195
    return-void

    .line 196
    :cond_8
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 197
    .line 198
    invoke-static {p1}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    iget-object p2, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    .line 203
    .line 204
    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/vA;->OooOOo(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    if-eqz p1, :cond_9

    .line 209
    .line 210
    iget-object p2, p0, Lcom/ninja/engine/q7;->OooOOO0:Landroid/view/MotionEvent;

    .line 211
    .line 212
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 213
    .line 214
    .line 215
    move-result p2

    .line 216
    iget-object p3, p0, Lcom/ninja/engine/q7;->OooOOO0:Landroid/view/MotionEvent;

    .line 217
    .line 218
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getY()F

    .line 219
    .line 220
    .line 221
    move-result p3

    .line 222
    invoke-virtual {p1, p2, p3}, Landroid/graphics/RectF;->contains(FF)Z

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    if-nez p1, :cond_9

    .line 227
    .line 228
    iput-boolean v3, p0, Lcom/ninja/engine/q7;->OooOOOO:Z

    .line 229
    .line 230
    goto :goto_0

    .line 231
    :cond_9
    iput-boolean v5, p0, Lcom/ninja/engine/q7;->OooOOOO:Z

    .line 232
    .line 233
    :goto_0
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 234
    .line 235
    invoke-static {p1}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    iget p2, p0, Lcom/ninja/engine/q7;->OooOOoo:F

    .line 240
    .line 241
    iget p3, p0, Lcom/ninja/engine/q7;->OooOo00:F

    .line 242
    .line 243
    invoke-virtual {p1, p2, p3}, Lcom/ninja/engine/vA;->OooOoOO(FF)V

    .line 244
    .line 245
    .line 246
    :cond_a
    return-void

    .line 247
    :cond_b
    :goto_1
    iget-boolean v0, p0, Lcom/ninja/engine/q7;->OooOOO:Z

    .line 248
    .line 249
    if-eqz v0, :cond_c

    .line 250
    .line 251
    return-void

    .line 252
    :cond_c
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 253
    .line 254
    if-eqz v0, :cond_d

    .line 255
    .line 256
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    if-eqz v0, :cond_d

    .line 261
    .line 262
    iget-boolean v0, p0, Lcom/ninja/engine/q7;->OooOOOO:Z

    .line 263
    .line 264
    if-nez v0, :cond_d

    .line 265
    .line 266
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 267
    .line 268
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    iget-object v4, p0, Lcom/ninja/engine/q7;->OooOOOo:Lcom/ninja/engine/m7$OooO0oo;

    .line 273
    .line 274
    invoke-virtual {v0, p1, v4, p2, p0}, Lcom/ninja/engine/vA;->OooOo0(Landroid/view/MotionEvent;Lcom/ninja/engine/m7$OooO0oo;ILcom/ninja/engine/q7;)V

    .line 275
    .line 276
    .line 277
    :cond_d
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 278
    .line 279
    .line 280
    move-result p2

    .line 281
    iput p2, p0, Lcom/ninja/engine/q7;->OooOOoo:F

    .line 282
    .line 283
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 284
    .line 285
    .line 286
    move-result p2

    .line 287
    iput p2, p0, Lcom/ninja/engine/q7;->OooOo00:F

    .line 288
    .line 289
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 290
    .line 291
    .line 292
    move-result p1

    .line 293
    if-ne p1, v3, :cond_e

    .line 294
    .line 295
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooOOOo:Lcom/ninja/engine/m7$OooO0oo;

    .line 296
    .line 297
    if-eqz p1, :cond_e

    .line 298
    .line 299
    invoke-interface {p1}, Lcom/ninja/engine/m7$OooO0oo;->OooO00o()V

    .line 300
    .line 301
    .line 302
    iput-object v1, p0, Lcom/ninja/engine/q7;->OooOOOo:Lcom/ninja/engine/m7$OooO0oo;

    .line 303
    .line 304
    iget p1, p3, Lcom/ninja/engine/m7;->OooooOO:I

    .line 305
    .line 306
    if-eq p1, v2, :cond_e

    .line 307
    .line 308
    invoke-virtual {p0, p3, p1}, Lcom/ninja/engine/q7;->OooO(Lcom/ninja/engine/m7;I)Z

    .line 309
    .line 310
    .line 311
    :cond_e
    return-void
.end method

.method public OoooooO(Lcom/ninja/engine/m7;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {p0, v1}, Lcom/ninja/engine/q7;->OoooO0O(I)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-virtual {p0, v1, p1}, Lcom/ninja/engine/q7;->Oooooo(ILcom/ninja/engine/m7;)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
.end method

.method public Ooooooo(Lcom/ninja/engine/q7$OooO0O0;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/q7;->OooOo0o(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public o000oOoO(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooOOo:Lcom/ninja/engine/iH;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/iH;->OooO0oo(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public o00O0O(Landroid/view/View;ILjava/lang/String;Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object p3, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {p3}, Lcom/ninja/engine/q7$OooO0O0;->OooO0o(Lcom/ninja/engine/q7$OooO0O0;)Ljava/util/ArrayList;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    invoke-virtual {p3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    :cond_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/ninja/engine/oooooOO;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oooooOO;->OooO0Oo(I)Ljava/util/ArrayList;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lcom/ninja/engine/ooooOoo;

    .line 49
    .line 50
    iget v1, v1, Lcom/ninja/engine/ooooOoo;->OooO00o:I

    .line 51
    .line 52
    if-ne v1, p2, :cond_2

    .line 53
    .line 54
    if-eqz p4, :cond_2

    .line 55
    .line 56
    move-object v1, p4

    .line 57
    check-cast v1, Ljava/lang/Float;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    return-void
.end method

.method public o00Oo0(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/q7;->OooOOo0:Z

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-boolean v0, p0, Lcom/ninja/engine/q7;->OooOOo0:Z

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lcom/ninja/engine/vA;->OooOooO(Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public o00Ooo(II)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0O0:Landroidx/constraintlayout/widget/OooOOO;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    invoke-virtual {v0, p1, v1, v1}, Landroidx/constraintlayout/widget/OooOOO;->OooO0o0(III)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, p1

    .line 14
    :goto_0
    iget-object v2, p0, Lcom/ninja/engine/q7;->OooO0O0:Landroidx/constraintlayout/widget/OooOOO;

    .line 15
    .line 16
    invoke-virtual {v2, p2, v1, v1}, Landroidx/constraintlayout/widget/OooOOO;->OooO0o0(III)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eq v2, v1, :cond_1

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_1
    :goto_1
    move v2, p2

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    move v0, p1

    .line 26
    goto :goto_1

    .line 27
    :goto_2
    iget-object v3, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 28
    .line 29
    if-eqz v3, :cond_3

    .line 30
    .line 31
    invoke-static {v3}, Lcom/ninja/engine/q7$OooO0O0;->OooO00o(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-ne v3, p2, :cond_3

    .line 36
    .line 37
    iget-object v3, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 38
    .line 39
    invoke-static {v3}, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-ne v3, p1, :cond_3

    .line 44
    .line 45
    return-void

    .line 46
    :cond_3
    iget-object v3, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    :cond_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_8

    .line 57
    .line 58
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    check-cast v4, Lcom/ninja/engine/q7$OooO0O0;

    .line 63
    .line 64
    invoke-static {v4}, Lcom/ninja/engine/q7$OooO0O0;->OooO00o(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    if-ne v5, v2, :cond_5

    .line 69
    .line 70
    invoke-static {v4}, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eq v5, v0, :cond_6

    .line 75
    .line 76
    :cond_5
    invoke-static {v4}, Lcom/ninja/engine/q7$OooO0O0;->OooO00o(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-ne v5, p2, :cond_4

    .line 81
    .line 82
    invoke-static {v4}, Lcom/ninja/engine/q7$OooO0O0;->OooO0OO(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    if-ne v5, p1, :cond_4

    .line 87
    .line 88
    :cond_6
    iput-object v4, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 89
    .line 90
    if-eqz v4, :cond_7

    .line 91
    .line 92
    invoke-static {v4}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-eqz p1, :cond_7

    .line 97
    .line 98
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iget-boolean p2, p0, Lcom/ninja/engine/q7;->OooOOo0:Z

    .line 105
    .line 106
    invoke-virtual {p1, p2}, Lcom/ninja/engine/vA;->OooOooO(Z)V

    .line 107
    .line 108
    .line 109
    :cond_7
    return-void

    .line 110
    :cond_8
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0o:Lcom/ninja/engine/q7$OooO0O0;

    .line 111
    .line 112
    iget-object v3, p0, Lcom/ninja/engine/q7;->OooO0oO:Ljava/util/ArrayList;

    .line 113
    .line 114
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    :cond_9
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-eqz v4, :cond_a

    .line 123
    .line 124
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    check-cast v4, Lcom/ninja/engine/q7$OooO0O0;

    .line 129
    .line 130
    invoke-static {v4}, Lcom/ninja/engine/q7$OooO0O0;->OooO00o(Lcom/ninja/engine/q7$OooO0O0;)I

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    if-ne v5, p2, :cond_9

    .line 135
    .line 136
    move-object p1, v4

    .line 137
    goto :goto_3

    .line 138
    :cond_a
    new-instance p2, Lcom/ninja/engine/q7$OooO0O0;

    .line 139
    .line 140
    invoke-direct {p2, p0, p1}, Lcom/ninja/engine/q7$OooO0O0;-><init>(Lcom/ninja/engine/q7;Lcom/ninja/engine/q7$OooO0O0;)V

    .line 141
    .line 142
    .line 143
    invoke-static {p2, v0}, Lcom/ninja/engine/q7$OooO0O0;->OooO0Oo(Lcom/ninja/engine/q7$OooO0O0;I)I

    .line 144
    .line 145
    .line 146
    invoke-static {p2, v2}, Lcom/ninja/engine/q7$OooO0O0;->OooO0O0(Lcom/ninja/engine/q7$OooO0O0;I)I

    .line 147
    .line 148
    .line 149
    if-eq v0, v1, :cond_b

    .line 150
    .line 151
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 152
    .line 153
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    :cond_b
    iput-object p2, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 157
    .line 158
    return-void
.end method

.method public o00o0O(Lcom/ninja/engine/q7$OooO0O0;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-boolean v0, p0, Lcom/ninja/engine/q7;->OooOOo0:Z

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lcom/ninja/engine/vA;->OooOooO(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public o00oO0O(Lcom/ninja/engine/m7;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO00o:Lcom/ninja/engine/m7;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p1, Lcom/ninja/engine/m7;->OoooOoO:Lcom/ninja/engine/q7;

    .line 6
    .line 7
    if-ne p1, p0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method

.method public o00oO0o()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0o0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lcom/ninja/engine/q7$OooO0O0;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    return v2

    .line 27
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    const/4 v2, 0x0

    .line 39
    :goto_0
    return v2
.end method

.method public o00ooo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/q7$OooO0O0;->OooOO0o(Lcom/ninja/engine/q7$OooO0O0;)Lcom/ninja/engine/vA;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/vA;->Oooo00o()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public o0OoOo0(ILandroidx/constraintlayout/widget/OooO0o;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0oo:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public varargs o0ooOO0(I[Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooOOo:Lcom/ninja/engine/iH;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/iH;->OooOOO0(I[Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public ooOO(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q7;->OooO0OO:Lcom/ninja/engine/q7$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/q7$OooO0O0;->Oooo0oo(I)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iput p1, p0, Lcom/ninja/engine/q7;->OooOO0O:I

    .line 10
    .line 11
    :goto_0
    return-void
.end method
