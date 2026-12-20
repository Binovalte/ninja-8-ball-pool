.class public final Lcom/ninja/engine/I1;
.super Landroid/transition/Transition;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x15
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/I1$OooO0oO;,
        Lcom/ninja/engine/I1$OooO0o;,
        Lcom/ninja/engine/I1$OooO0OO;,
        Lcom/ninja/engine/I1$OooO0o0;,
        Lcom/ninja/engine/I1$OooO0Oo;,
        Lcom/ninja/engine/I1$OooO0oo;
    }
.end annotation


# static fields
.field public static final OoooO:I = 0x2

.field public static final OoooO0:I = 0x0

.field public static final OoooO0O:I = 0x1

.field public static final OoooOO0:I = 0x0

.field public static final OoooOOO:I = 0x2

.field public static final OoooOOo:I = 0x3

.field public static final OoooOo0:I = 0x0

.field public static final OoooOoO:I = 0x1

.field public static final OoooOoo:I = 0x2

.field public static final Ooooo00:Ljava/lang/String; = "I1"

.field public static final Ooooo0o:Ljava/lang/String; = "materialContainerTransition:bounds"

.field public static final OooooO0:Ljava/lang/String; = "materialContainerTransition:shapeAppearance"

.field public static final OooooOO:[Ljava/lang/String;

.field public static final OooooOo:Lcom/ninja/engine/I1$OooO0oO;

.field public static final Oooooo:Lcom/ninja/engine/I1$OooO0oO;

.field public static final Oooooo0:Lcom/ninja/engine/I1$OooO0oO;

.field public static final OoooooO:Lcom/ninja/engine/I1$OooO0oO;

.field public static final Ooooooo:F = -1.0f

.field public static final o000oOoO:I = 0x1


# instance fields
.field public OooOOoo:Z

.field public OooOo:I
    .annotation build Lcom/ninja/engine/ooOOOoO;
    .end annotation
.end field

.field public OooOo0:Z

.field public OooOo00:Z

.field public OooOo0O:Z

.field public OooOo0o:I
    .annotation build Lcom/ninja/engine/ooOOOoO;
    .end annotation
.end field

.field public OooOoO:I
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation
.end field

.field public OooOoO0:I
    .annotation build Lcom/ninja/engine/ooOOOoO;
    .end annotation
.end field

.field public OooOoOO:I
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation
.end field

.field public OooOoo:I
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation
.end field

.field public OooOoo0:I
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation
.end field

.field public OooOooO:I

.field public OooOooo:I

.field public Oooo:F

.field public Oooo0:Lcom/ninja/engine/Iq;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo000:I

.field public Oooo00O:Landroid/view/View;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo00o:Landroid/view/View;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo0O0:Lcom/ninja/engine/Iq;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo0OO:Lcom/ninja/engine/I1$OooO0o;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo0o:Lcom/ninja/engine/I1$OooO0o;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo0o0:Lcom/ninja/engine/I1$OooO0o;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo0oO:Lcom/ninja/engine/I1$OooO0o;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public Oooo0oo:Z

.field public OoooO00:F


# direct methods
.method static constructor <clinit>()V
    .locals 21

    .line 1
    const-string v0, "materialContainerTransition:bounds"

    .line 2
    .line 3
    const-string v1, "materialContainerTransition:shapeAppearance"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/I1;->OooooOO:[Ljava/lang/String;

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/I1$OooO0oO;

    .line 12
    .line 13
    new-instance v2, Lcom/ninja/engine/I1$OooO0o;

    .line 14
    .line 15
    const/high16 v1, 0x3e800000    # 0.25f

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    invoke-direct {v2, v7, v1}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 19
    .line 20
    .line 21
    new-instance v3, Lcom/ninja/engine/I1$OooO0o;

    .line 22
    .line 23
    const/high16 v8, 0x3f800000    # 1.0f

    .line 24
    .line 25
    invoke-direct {v3, v7, v8}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 26
    .line 27
    .line 28
    new-instance v4, Lcom/ninja/engine/I1$OooO0o;

    .line 29
    .line 30
    invoke-direct {v4, v7, v8}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 31
    .line 32
    .line 33
    new-instance v5, Lcom/ninja/engine/I1$OooO0o;

    .line 34
    .line 35
    const/high16 v1, 0x3f400000    # 0.75f

    .line 36
    .line 37
    invoke-direct {v5, v7, v1}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 38
    .line 39
    .line 40
    const/4 v6, 0x0

    .line 41
    move-object v1, v0

    .line 42
    invoke-direct/range {v1 .. v6}, Lcom/ninja/engine/I1$OooO0oO;-><init>(Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO00o;)V

    .line 43
    .line 44
    .line 45
    sput-object v0, Lcom/ninja/engine/I1;->OooooOo:Lcom/ninja/engine/I1$OooO0oO;

    .line 46
    .line 47
    new-instance v0, Lcom/ninja/engine/I1$OooO0oO;

    .line 48
    .line 49
    new-instance v10, Lcom/ninja/engine/I1$OooO0o;

    .line 50
    .line 51
    const v1, 0x3f19999a    # 0.6f

    .line 52
    .line 53
    .line 54
    const v2, 0x3f666666    # 0.9f

    .line 55
    .line 56
    .line 57
    invoke-direct {v10, v1, v2}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 58
    .line 59
    .line 60
    new-instance v11, Lcom/ninja/engine/I1$OooO0o;

    .line 61
    .line 62
    invoke-direct {v11, v7, v8}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 63
    .line 64
    .line 65
    new-instance v12, Lcom/ninja/engine/I1$OooO0o;

    .line 66
    .line 67
    invoke-direct {v12, v7, v2}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 68
    .line 69
    .line 70
    new-instance v13, Lcom/ninja/engine/I1$OooO0o;

    .line 71
    .line 72
    const v3, 0x3e99999a    # 0.3f

    .line 73
    .line 74
    .line 75
    invoke-direct {v13, v3, v2}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 76
    .line 77
    .line 78
    const/4 v14, 0x0

    .line 79
    move-object v9, v0

    .line 80
    invoke-direct/range {v9 .. v14}, Lcom/ninja/engine/I1$OooO0oO;-><init>(Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO00o;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/ninja/engine/I1;->Oooooo0:Lcom/ninja/engine/I1$OooO0oO;

    .line 84
    .line 85
    new-instance v0, Lcom/ninja/engine/I1$OooO0oO;

    .line 86
    .line 87
    new-instance v3, Lcom/ninja/engine/I1$OooO0o;

    .line 88
    .line 89
    const v4, 0x3ecccccd    # 0.4f

    .line 90
    .line 91
    .line 92
    const v5, 0x3dcccccd    # 0.1f

    .line 93
    .line 94
    .line 95
    invoke-direct {v3, v5, v4}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 96
    .line 97
    .line 98
    new-instance v4, Lcom/ninja/engine/I1$OooO0o;

    .line 99
    .line 100
    invoke-direct {v4, v5, v8}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 101
    .line 102
    .line 103
    new-instance v6, Lcom/ninja/engine/I1$OooO0o;

    .line 104
    .line 105
    invoke-direct {v6, v5, v8}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 106
    .line 107
    .line 108
    new-instance v8, Lcom/ninja/engine/I1$OooO0o;

    .line 109
    .line 110
    invoke-direct {v8, v5, v2}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 111
    .line 112
    .line 113
    const/16 v20, 0x0

    .line 114
    .line 115
    move-object v15, v0

    .line 116
    move-object/from16 v16, v3

    .line 117
    .line 118
    move-object/from16 v17, v4

    .line 119
    .line 120
    move-object/from16 v18, v6

    .line 121
    .line 122
    move-object/from16 v19, v8

    .line 123
    .line 124
    invoke-direct/range {v15 .. v20}, Lcom/ninja/engine/I1$OooO0oO;-><init>(Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO00o;)V

    .line 125
    .line 126
    .line 127
    sput-object v0, Lcom/ninja/engine/I1;->Oooooo:Lcom/ninja/engine/I1$OooO0oO;

    .line 128
    .line 129
    new-instance v0, Lcom/ninja/engine/I1$OooO0oO;

    .line 130
    .line 131
    new-instance v10, Lcom/ninja/engine/I1$OooO0o;

    .line 132
    .line 133
    invoke-direct {v10, v1, v2}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 134
    .line 135
    .line 136
    new-instance v11, Lcom/ninja/engine/I1$OooO0o;

    .line 137
    .line 138
    invoke-direct {v11, v7, v2}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 139
    .line 140
    .line 141
    new-instance v12, Lcom/ninja/engine/I1$OooO0o;

    .line 142
    .line 143
    invoke-direct {v12, v7, v2}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 144
    .line 145
    .line 146
    new-instance v13, Lcom/ninja/engine/I1$OooO0o;

    .line 147
    .line 148
    const v1, 0x3e4ccccd    # 0.2f

    .line 149
    .line 150
    .line 151
    invoke-direct {v13, v1, v2}, Lcom/ninja/engine/I1$OooO0o;-><init>(FF)V

    .line 152
    .line 153
    .line 154
    move-object v9, v0

    .line 155
    invoke-direct/range {v9 .. v14}, Lcom/ninja/engine/I1$OooO0oO;-><init>(Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO00o;)V

    .line 156
    .line 157
    .line 158
    sput-object v0, Lcom/ninja/engine/I1;->OoooooO:Lcom/ninja/engine/I1$OooO0oO;

    .line 159
    .line 160
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/transition/Transition;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ninja/engine/I1;->OooOOoo:Z

    iput-boolean v0, p0, Lcom/ninja/engine/I1;->OooOo00:Z

    iput-boolean v0, p0, Lcom/ninja/engine/I1;->OooOo0:Z

    iput-boolean v0, p0, Lcom/ninja/engine/I1;->OooOo0O:Z

    const v1, 0x1020002

    iput v1, p0, Lcom/ninja/engine/I1;->OooOo0o:I

    const/4 v1, -0x1

    iput v1, p0, Lcom/ninja/engine/I1;->OooOo:I

    iput v1, p0, Lcom/ninja/engine/I1;->OooOoO0:I

    iput v0, p0, Lcom/ninja/engine/I1;->OooOoO:I

    iput v0, p0, Lcom/ninja/engine/I1;->OooOoOO:I

    iput v0, p0, Lcom/ninja/engine/I1;->OooOoo0:I

    const/high16 v1, 0x52000000

    iput v1, p0, Lcom/ninja/engine/I1;->OooOoo:I

    iput v0, p0, Lcom/ninja/engine/I1;->OooOooO:I

    iput v0, p0, Lcom/ninja/engine/I1;->OooOooo:I

    iput v0, p0, Lcom/ninja/engine/I1;->Oooo000:I

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-lt v1, v2, :cond_0

    const/4 v0, 0x1

    :cond_0
    iput-boolean v0, p0, Lcom/ninja/engine/I1;->Oooo0oo:Z

    const/high16 v0, -0x40800000    # -1.0f

    iput v0, p0, Lcom/ninja/engine/I1;->Oooo:F

    iput v0, p0, Lcom/ninja/engine/I1;->OoooO00:F

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Landroid/transition/Transition;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ninja/engine/I1;->OooOOoo:Z

    iput-boolean v0, p0, Lcom/ninja/engine/I1;->OooOo00:Z

    iput-boolean v0, p0, Lcom/ninja/engine/I1;->OooOo0:Z

    iput-boolean v0, p0, Lcom/ninja/engine/I1;->OooOo0O:Z

    const v1, 0x1020002

    iput v1, p0, Lcom/ninja/engine/I1;->OooOo0o:I

    const/4 v1, -0x1

    iput v1, p0, Lcom/ninja/engine/I1;->OooOo:I

    iput v1, p0, Lcom/ninja/engine/I1;->OooOoO0:I

    iput v0, p0, Lcom/ninja/engine/I1;->OooOoO:I

    iput v0, p0, Lcom/ninja/engine/I1;->OooOoOO:I

    iput v0, p0, Lcom/ninja/engine/I1;->OooOoo0:I

    const/high16 v1, 0x52000000

    iput v1, p0, Lcom/ninja/engine/I1;->OooOoo:I

    iput v0, p0, Lcom/ninja/engine/I1;->OooOooO:I

    iput v0, p0, Lcom/ninja/engine/I1;->OooOooo:I

    iput v0, p0, Lcom/ninja/engine/I1;->Oooo000:I

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    const/4 v3, 0x1

    if-lt v1, v2, :cond_0

    const/4 v0, 0x1

    :cond_0
    iput-boolean v0, p0, Lcom/ninja/engine/I1;->Oooo0oo:Z

    const/high16 v0, -0x40800000    # -1.0f

    iput v0, p0, Lcom/ninja/engine/I1;->Oooo:F

    iput v0, p0, Lcom/ninja/engine/I1;->OoooO00:F

    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/I1;->Oooo(Landroid/content/Context;Z)V

    iput-boolean v3, p0, Lcom/ninja/engine/I1;->OooOo0O:Z

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/I1;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/ninja/engine/I1;->OooOo00:Z

    .line 2
    .line 3
    return p0
.end method

.method public static OooO0o(Landroid/view/View;Landroid/graphics/RectF;Lcom/ninja/engine/Iq;)Lcom/ninja/engine/Iq;
    .locals 0
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/graphics/RectF;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-static {p0, p2}, Lcom/ninja/engine/I1;->OooOoo0(Landroid/view/View;Lcom/ninja/engine/Iq;)Lcom/ninja/engine/Iq;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/AB;->OooO0OO(Lcom/ninja/engine/Iq;Landroid/graphics/RectF;)Lcom/ninja/engine/Iq;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static OooO0o0(Landroid/view/View;Landroid/view/View;FF)Landroid/graphics/RectF;
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/AB;->OooO0oo(Landroid/view/View;)Landroid/graphics/RectF;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0, p2, p3}, Landroid/graphics/RectF;->offset(FF)V

    .line 8
    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance p1, Landroid/graphics/RectF;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    int-to-float p2, p2

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    int-to-float p0, p0

    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-direct {p1, p3, p3, p2, p0}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method

.method public static OooO0oO(Landroid/transition/TransitionValues;Landroid/view/View;ILcom/ninja/engine/Iq;)V
    .locals 2
    .param p0    # Landroid/transition/TransitionValues;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p2, v0, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 5
    .line 6
    invoke-static {p1, p2}, Lcom/ninja/engine/AB;->OooO0oO(Landroid/view/View;I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    iput-object p1, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    if-eqz p1, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget-object p1, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 17
    .line 18
    sget p2, Lcom/ninja/engine/ak$OooO0oo;->o00OO0o:I

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    instance-of p1, p1, Landroid/view/View;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    iget-object p1, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 29
    .line 30
    sget p2, Lcom/ninja/engine/ak$OooO0oo;->o00OO0o:I

    .line 31
    .line 32
    invoke-virtual {p1, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroid/view/View;

    .line 37
    .line 38
    iget-object p2, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 39
    .line 40
    sget v0, Lcom/ninja/engine/ak$OooO0oo;->o00OO0o:I

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-virtual {p2, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    :goto_1
    iget-object p1, p0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 48
    .line 49
    invoke-static {p1}, Lcom/ninja/engine/jG;->o0000OO(Landroid/view/View;)Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-nez p2, :cond_3

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-nez p2, :cond_3

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    if-eqz p2, :cond_5

    .line 66
    .line 67
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    if-nez p2, :cond_4

    .line 72
    .line 73
    invoke-static {p1}, Lcom/ninja/engine/AB;->OooO(Landroid/view/View;)Landroid/graphics/RectF;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    goto :goto_2

    .line 78
    :cond_4
    invoke-static {p1}, Lcom/ninja/engine/AB;->OooO0oo(Landroid/view/View;)Landroid/graphics/RectF;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    :goto_2
    iget-object v0, p0, Landroid/transition/TransitionValues;->values:Ljava/util/Map;

    .line 83
    .line 84
    const-string v1, "materialContainerTransition:bounds"

    .line 85
    .line 86
    invoke-interface {v0, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    iget-object p0, p0, Landroid/transition/TransitionValues;->values:Ljava/util/Map;

    .line 90
    .line 91
    const-string v0, "materialContainerTransition:shapeAppearance"

    .line 92
    .line 93
    invoke-static {p1, p2, p3}, Lcom/ninja/engine/I1;->OooO0o(Landroid/view/View;Landroid/graphics/RectF;Lcom/ninja/engine/Iq;)Lcom/ninja/engine/Iq;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-interface {p0, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    :cond_5
    return-void
.end method

.method public static OooOOO(FLandroid/view/View;)F
    .locals 1

    .line 1
    const/high16 v0, -0x40800000    # -1.0f

    .line 2
    .line 3
    cmpl-float v0, p0, v0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/jG;->OoooO(Landroid/view/View;)F

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    :goto_0
    return p0
.end method

.method public static OooOoo0(Landroid/view/View;Lcom/ninja/engine/Iq;)Lcom/ninja/engine/Iq;
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    sget p1, Lcom/ninja/engine/ak$OooO0oo;->o00OO0o:I

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    instance-of p1, p1, Lcom/ninja/engine/Iq;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    sget p1, Lcom/ninja/engine/ak$OooO0oo;->o00OO0o:I

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Lcom/ninja/engine/Iq;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, Lcom/ninja/engine/I1;->Oooo0OO(Landroid/content/Context;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/4 v1, -0x1

    .line 32
    if-eq v0, v1, :cond_2

    .line 33
    .line 34
    const/4 p0, 0x0

    .line 35
    invoke-static {p1, v0, p0}, Lcom/ninja/engine/Iq;->OooO0O0(Landroid/content/Context;II)Lcom/ninja/engine/Iq$OooO0O0;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_2
    instance-of p1, p0, Lcom/ninja/engine/cr;

    .line 45
    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    check-cast p0, Lcom/ninja/engine/cr;

    .line 49
    .line 50
    invoke-interface {p0}, Lcom/ninja/engine/cr;->getShapeAppearanceModel()Lcom/ninja/engine/Iq;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_3
    invoke-static {}, Lcom/ninja/engine/Iq;->OooO00o()Lcom/ninja/engine/Iq$OooO0O0;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0}, Lcom/ninja/engine/Iq$OooO0O0;->OooOOO0()Lcom/ninja/engine/Iq;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method public static Oooo0OO(Landroid/content/Context;)I
    .locals 2
    .annotation build Lcom/ninja/engine/ww;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->oO0ooO00:I

    .line 2
    .line 3
    filled-new-array {v0}, [I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, -0x1

    .line 13
    invoke-virtual {p0, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    .line 18
    .line 19
    .line 20
    return v0
.end method


# virtual methods
.method public OooO()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->OooOoO:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0Oo(Z)Lcom/ninja/engine/I1$OooO0oO;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/transition/Transition;->getPathMotion()Landroid/transition/PathMotion;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/transition/ArcMotion;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    instance-of v0, v0, Lcom/ninja/engine/k1;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    sget-object v0, Lcom/ninja/engine/I1;->OooooOo:Lcom/ninja/engine/I1$OooO0oO;

    .line 15
    .line 16
    sget-object v1, Lcom/ninja/engine/I1;->Oooooo0:Lcom/ninja/engine/I1$OooO0oO;

    .line 17
    .line 18
    :goto_0
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/I1;->Oooo0(ZLcom/ninja/engine/I1$OooO0oO;Lcom/ninja/engine/I1$OooO0oO;)Lcom/ninja/engine/I1$OooO0oO;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_1
    :goto_1
    sget-object v0, Lcom/ninja/engine/I1;->Oooooo:Lcom/ninja/engine/I1$OooO0oO;

    .line 24
    .line 25
    sget-object v1, Lcom/ninja/engine/I1;->OoooooO:Lcom/ninja/engine/I1$OooO0oO;

    .line 26
    .line 27
    goto :goto_0
.end method

.method public OooOO0()I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOOOoO;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->OooOo0o:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOO()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->OooOoo0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOo()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->OoooO00:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOOo0()Lcom/ninja/engine/Iq;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/I1;->Oooo0O0:Lcom/ninja/engine/Iq;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOoo()Landroid/view/View;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/I1;->Oooo00o:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo()Lcom/ninja/engine/I1$OooO0o;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/I1;->Oooo0o:Lcom/ninja/engine/I1$OooO0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->OooOooo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOo00()I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOOOoO;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->OooOoO0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOo0O()Lcom/ninja/engine/I1$OooO0o;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/I1;->Oooo0OO:Lcom/ninja/engine/I1$OooO0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOo0o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->Oooo000:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOoO()Lcom/ninja/engine/I1$OooO0o;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/I1;->Oooo0o0:Lcom/ninja/engine/I1$OooO0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoOO()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->OooOoo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOoo()Lcom/ninja/engine/I1$OooO0o;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/I1;->Oooo0oO:Lcom/ninja/engine/I1$OooO0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOooO()I
    .locals 1
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->OooOoOO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOooo()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->Oooo:F

    .line 2
    .line 3
    return v0
.end method

.method public final Oooo(Landroid/content/Context;Z)V
    .locals 2

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o0oo0O0O:I

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o00O0oOo;->OooO0O0:Landroid/animation/TimeInterpolator;

    .line 4
    .line 5
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/AB;->OooOo00(Landroid/transition/Transition;Landroid/content/Context;ILandroid/animation/TimeInterpolator;)Z

    .line 6
    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    sget p2, Lcom/ninja/engine/ak$OooO0OO;->o0oOooo0:I

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget p2, Lcom/ninja/engine/ak$OooO0OO;->o0oo00O0:I

    .line 14
    .line 15
    :goto_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/AB;->OooOOoo(Landroid/transition/Transition;Landroid/content/Context;I)Z

    .line 16
    .line 17
    .line 18
    iget-boolean p2, p0, Lcom/ninja/engine/I1;->OooOo0:Z

    .line 19
    .line 20
    if-nez p2, :cond_1

    .line 21
    .line 22
    sget p2, Lcom/ninja/engine/ak$OooO0OO;->o0oo0Oo:I

    .line 23
    .line 24
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/AB;->OooOo0(Landroid/transition/Transition;Landroid/content/Context;I)Z

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final Oooo0(ZLcom/ninja/engine/I1$OooO0oO;Lcom/ninja/engine/I1$OooO0oO;)Lcom/ninja/engine/I1$OooO0oO;
    .locals 6

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    move-object p2, p3

    .line 5
    :goto_0
    new-instance p1, Lcom/ninja/engine/I1$OooO0oO;

    .line 6
    .line 7
    iget-object p3, p0, Lcom/ninja/engine/I1;->Oooo0OO:Lcom/ninja/engine/I1$OooO0o;

    .line 8
    .line 9
    invoke-static {p2}, Lcom/ninja/engine/I1$OooO0oO;->OooO00o(Lcom/ninja/engine/I1$OooO0oO;)Lcom/ninja/engine/I1$OooO0o;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {p3, v0}, Lcom/ninja/engine/AB;->OooO0o0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    move-object v1, p3

    .line 18
    check-cast v1, Lcom/ninja/engine/I1$OooO0o;

    .line 19
    .line 20
    iget-object p3, p0, Lcom/ninja/engine/I1;->Oooo0o0:Lcom/ninja/engine/I1$OooO0o;

    .line 21
    .line 22
    invoke-static {p2}, Lcom/ninja/engine/I1$OooO0oO;->OooO0O0(Lcom/ninja/engine/I1$OooO0oO;)Lcom/ninja/engine/I1$OooO0o;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {p3, v0}, Lcom/ninja/engine/AB;->OooO0o0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    move-object v2, p3

    .line 31
    check-cast v2, Lcom/ninja/engine/I1$OooO0o;

    .line 32
    .line 33
    iget-object p3, p0, Lcom/ninja/engine/I1;->Oooo0o:Lcom/ninja/engine/I1$OooO0o;

    .line 34
    .line 35
    invoke-static {p2}, Lcom/ninja/engine/I1$OooO0oO;->OooO0OO(Lcom/ninja/engine/I1$OooO0oO;)Lcom/ninja/engine/I1$OooO0o;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {p3, v0}, Lcom/ninja/engine/AB;->OooO0o0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    move-object v3, p3

    .line 44
    check-cast v3, Lcom/ninja/engine/I1$OooO0o;

    .line 45
    .line 46
    iget-object p3, p0, Lcom/ninja/engine/I1;->Oooo0oO:Lcom/ninja/engine/I1$OooO0o;

    .line 47
    .line 48
    invoke-static {p2}, Lcom/ninja/engine/I1$OooO0oO;->OooO0Oo(Lcom/ninja/engine/I1$OooO0oO;)Lcom/ninja/engine/I1$OooO0o;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-static {p3, p2}, Lcom/ninja/engine/AB;->OooO0o0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    move-object v4, p2

    .line 57
    check-cast v4, Lcom/ninja/engine/I1$OooO0o;

    .line 58
    .line 59
    const/4 v5, 0x0

    .line 60
    move-object v0, p1

    .line 61
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/I1$OooO0oO;-><init>(Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO0o;Lcom/ninja/engine/I1$OooO00o;)V

    .line 62
    .line 63
    .line 64
    return-object p1
.end method

.method public Oooo000()Lcom/ninja/engine/Iq;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/I1;->Oooo0:Lcom/ninja/engine/Iq;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo00O()Landroid/view/View;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/I1;->Oooo00O:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo00o()I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOOOoO;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->OooOo:I

    .line 2
    .line 3
    return v0
.end method

.method public Oooo0O0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->OooOooO:I

    .line 2
    .line 3
    return v0
.end method

.method public Oooo0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/I1;->Oooo0oo:Z

    .line 2
    .line 3
    return v0
.end method

.method public Oooo0o0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/I1;->OooOOoo:Z

    .line 2
    .line 3
    return v0
.end method

.method public final Oooo0oO(Landroid/graphics/RectF;Landroid/graphics/RectF;)Z
    .locals 3
    .param p1    # Landroid/graphics/RectF;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/RectF;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v0, p0, Lcom/ninja/engine/I1;->OooOooO:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    if-eq v0, v2, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    if-ne v0, p1, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    .line 15
    new-instance p2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v0, "Invalid transition direction: "

    .line 21
    .line 22
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v0, p0, Lcom/ninja/engine/I1;->OooOooO:I

    .line 26
    .line 27
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_1
    return v2

    .line 39
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/AB;->OooO0O0(Landroid/graphics/RectF;)F

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    invoke-static {p1}, Lcom/ninja/engine/AB;->OooO0O0(Landroid/graphics/RectF;)F

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    cmpl-float p1, p2, p1

    .line 48
    .line 49
    if-lez p1, :cond_3

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    :cond_3
    return v1
.end method

.method public Oooo0oo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/I1;->OooOo00:Z

    .line 2
    .line 3
    return v0
.end method

.method public OoooO(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->OooOo0o:I

    .line 2
    .line 3
    return-void
.end method

.method public OoooO0(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->OooOoO:I

    .line 2
    .line 3
    return-void
.end method

.method public OoooO00(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->OooOoO:I

    .line 2
    .line 3
    iput p1, p0, Lcom/ninja/engine/I1;->OooOoOO:I

    .line 4
    .line 5
    iput p1, p0, Lcom/ninja/engine/I1;->OooOoo0:I

    .line 6
    .line 7
    return-void
.end method

.method public OoooO0O(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/I1;->OooOOoo:Z

    .line 2
    .line 3
    return-void
.end method

.method public OoooOO0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/I1;->Oooo0oo:Z

    .line 2
    .line 3
    return-void
.end method

.method public OoooOOO(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->OoooO00:F

    .line 2
    .line 3
    return-void
.end method

.method public OoooOOo(Lcom/ninja/engine/Iq;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/I1;->Oooo0O0:Lcom/ninja/engine/Iq;

    .line 2
    .line 3
    return-void
.end method

.method public OoooOo0(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/I1;->Oooo00o:Landroid/view/View;

    .line 2
    .line 3
    return-void
.end method

.method public OoooOoO(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->OooOoO0:I

    .line 2
    .line 3
    return-void
.end method

.method public OoooOoo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->OooOooo:I

    .line 2
    .line 3
    return-void
.end method

.method public Ooooo00(Lcom/ninja/engine/I1$OooO0o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/I1$OooO0o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/I1;->Oooo0OO:Lcom/ninja/engine/I1$OooO0o;

    .line 2
    .line 3
    return-void
.end method

.method public Ooooo0o(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->Oooo000:I

    .line 2
    .line 3
    return-void
.end method

.method public OooooO0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/I1;->OooOo00:Z

    .line 2
    .line 3
    return-void
.end method

.method public OooooOO(Lcom/ninja/engine/I1$OooO0o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/I1$OooO0o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/I1;->Oooo0o:Lcom/ninja/engine/I1$OooO0o;

    .line 2
    .line 3
    return-void
.end method

.method public OooooOo(Lcom/ninja/engine/I1$OooO0o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/I1$OooO0o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/I1;->Oooo0o0:Lcom/ninja/engine/I1$OooO0o;

    .line 2
    .line 3
    return-void
.end method

.method public Oooooo(Lcom/ninja/engine/I1$OooO0o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/I1$OooO0o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/I1;->Oooo0oO:Lcom/ninja/engine/I1$OooO0o;

    .line 2
    .line 3
    return-void
.end method

.method public Oooooo0(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->OooOoo:I

    .line 2
    .line 3
    return-void
.end method

.method public OoooooO(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->OooOoOO:I

    .line 2
    .line 3
    return-void
.end method

.method public Ooooooo(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->Oooo:F

    .line 2
    .line 3
    return-void
.end method

.method public captureEndValues(Landroid/transition/TransitionValues;)V
    .locals 3
    .param p1    # Landroid/transition/TransitionValues;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/I1;->Oooo00o:Landroid/view/View;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/I1;->OooOoO0:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/I1;->Oooo0O0:Lcom/ninja/engine/Iq;

    .line 6
    .line 7
    invoke-static {p1, v0, v1, v2}, Lcom/ninja/engine/I1;->OooO0oO(Landroid/transition/TransitionValues;Landroid/view/View;ILcom/ninja/engine/Iq;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public captureStartValues(Landroid/transition/TransitionValues;)V
    .locals 3
    .param p1    # Landroid/transition/TransitionValues;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/I1;->Oooo00O:Landroid/view/View;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/I1;->OooOo:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/I1;->Oooo0:Lcom/ninja/engine/Iq;

    .line 6
    .line 7
    invoke-static {p1, v0, v1, v2}, Lcom/ninja/engine/I1;->OooO0oO(Landroid/transition/TransitionValues;Landroid/view/View;ILcom/ninja/engine/Iq;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public createAnimator(Landroid/view/ViewGroup;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator;
    .locals 29
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/transition/TransitionValues;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/transition/TransitionValues;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v1, p3

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_6

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    goto/16 :goto_2

    .line 13
    .line 14
    :cond_0
    iget-object v3, v0, Landroid/transition/TransitionValues;->values:Ljava/util/Map;

    .line 15
    .line 16
    const-string v4, "materialContainerTransition:bounds"

    .line 17
    .line 18
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    move-object v10, v3

    .line 23
    check-cast v10, Landroid/graphics/RectF;

    .line 24
    .line 25
    iget-object v3, v0, Landroid/transition/TransitionValues;->values:Ljava/util/Map;

    .line 26
    .line 27
    const-string v5, "materialContainerTransition:shapeAppearance"

    .line 28
    .line 29
    invoke-interface {v3, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    move-object v11, v3

    .line 34
    check-cast v11, Lcom/ninja/engine/Iq;

    .line 35
    .line 36
    if-eqz v10, :cond_6

    .line 37
    .line 38
    if-nez v11, :cond_1

    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_1
    iget-object v3, v1, Landroid/transition/TransitionValues;->values:Ljava/util/Map;

    .line 43
    .line 44
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    move-object v14, v3

    .line 49
    check-cast v14, Landroid/graphics/RectF;

    .line 50
    .line 51
    iget-object v3, v1, Landroid/transition/TransitionValues;->values:Ljava/util/Map;

    .line 52
    .line 53
    invoke-interface {v3, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    move-object v15, v3

    .line 58
    check-cast v15, Lcom/ninja/engine/Iq;

    .line 59
    .line 60
    if-eqz v14, :cond_6

    .line 61
    .line 62
    if-nez v15, :cond_2

    .line 63
    .line 64
    goto/16 :goto_2

    .line 65
    .line 66
    :cond_2
    iget-object v4, v0, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 67
    .line 68
    iget-object v5, v1, Landroid/transition/TransitionValues;->view:Landroid/view/View;

    .line 69
    .line 70
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    move-object v0, v5

    .line 77
    goto :goto_0

    .line 78
    :cond_3
    move-object v0, v4

    .line 79
    :goto_0
    iget v1, v6, Lcom/ninja/engine/I1;->OooOo0o:I

    .line 80
    .line 81
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-ne v1, v3, :cond_4

    .line 86
    .line 87
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    check-cast v1, Landroid/view/View;

    .line 92
    .line 93
    move-object v2, v1

    .line 94
    move-object v1, v0

    .line 95
    goto :goto_1

    .line 96
    :cond_4
    iget v1, v6, Lcom/ninja/engine/I1;->OooOo0o:I

    .line 97
    .line 98
    invoke-static {v0, v1}, Lcom/ninja/engine/AB;->OooO0o(Landroid/view/View;I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    move-object/from16 v28, v2

    .line 103
    .line 104
    move-object v2, v1

    .line 105
    move-object/from16 v1, v28

    .line 106
    .line 107
    :goto_1
    invoke-static {v2}, Lcom/ninja/engine/AB;->OooO0oo(Landroid/view/View;)Landroid/graphics/RectF;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    iget v7, v3, Landroid/graphics/RectF;->left:F

    .line 112
    .line 113
    neg-float v7, v7

    .line 114
    iget v3, v3, Landroid/graphics/RectF;->top:F

    .line 115
    .line 116
    neg-float v3, v3

    .line 117
    invoke-static {v2, v1, v7, v3}, Lcom/ninja/engine/I1;->OooO0o0(Landroid/view/View;Landroid/view/View;FF)Landroid/graphics/RectF;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v10, v7, v3}, Landroid/graphics/RectF;->offset(FF)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v14, v7, v3}, Landroid/graphics/RectF;->offset(FF)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v6, v10, v14}, Lcom/ninja/engine/I1;->Oooo0oO(Landroid/graphics/RectF;Landroid/graphics/RectF;)Z

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    iget-boolean v7, v6, Lcom/ninja/engine/I1;->OooOo0O:Z

    .line 132
    .line 133
    if-nez v7, :cond_5

    .line 134
    .line 135
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v6, v0, v3}, Lcom/ninja/engine/I1;->Oooo(Landroid/content/Context;Z)V

    .line 140
    .line 141
    .line 142
    :cond_5
    new-instance v0, Lcom/ninja/engine/I1$OooO0OO;

    .line 143
    .line 144
    move-object v7, v0

    .line 145
    invoke-virtual/range {p0 .. p0}, Landroid/transition/Transition;->getPathMotion()Landroid/transition/PathMotion;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    iget v9, v6, Lcom/ninja/engine/I1;->Oooo:F

    .line 150
    .line 151
    invoke-static {v9, v4}, Lcom/ninja/engine/I1;->OooOOO(FLandroid/view/View;)F

    .line 152
    .line 153
    .line 154
    move-result v12

    .line 155
    iget v9, v6, Lcom/ninja/engine/I1;->OoooO00:F

    .line 156
    .line 157
    invoke-static {v9, v5}, Lcom/ninja/engine/I1;->OooOOO(FLandroid/view/View;)F

    .line 158
    .line 159
    .line 160
    move-result v16

    .line 161
    iget v9, v6, Lcom/ninja/engine/I1;->OooOoO:I

    .line 162
    .line 163
    move/from16 v17, v9

    .line 164
    .line 165
    iget v9, v6, Lcom/ninja/engine/I1;->OooOoOO:I

    .line 166
    .line 167
    move/from16 v18, v9

    .line 168
    .line 169
    iget v9, v6, Lcom/ninja/engine/I1;->OooOoo0:I

    .line 170
    .line 171
    move/from16 v19, v9

    .line 172
    .line 173
    iget v9, v6, Lcom/ninja/engine/I1;->OooOoo:I

    .line 174
    .line 175
    move/from16 v20, v9

    .line 176
    .line 177
    iget-boolean v9, v6, Lcom/ninja/engine/I1;->Oooo0oo:Z

    .line 178
    .line 179
    move/from16 v22, v9

    .line 180
    .line 181
    iget v9, v6, Lcom/ninja/engine/I1;->OooOooo:I

    .line 182
    .line 183
    invoke-static {v9, v3}, Lcom/ninja/engine/oOoo00oO;->OooO00o(IZ)Lcom/ninja/engine/oOoo00OO;

    .line 184
    .line 185
    .line 186
    move-result-object v23

    .line 187
    iget v9, v6, Lcom/ninja/engine/I1;->Oooo000:I

    .line 188
    .line 189
    invoke-static {v9, v3, v10, v14}, Lcom/ninja/engine/oOooo0;->OooO00o(IZLandroid/graphics/RectF;Landroid/graphics/RectF;)Lcom/ninja/engine/oOooo000;

    .line 190
    .line 191
    .line 192
    move-result-object v24

    .line 193
    invoke-virtual {v6, v3}, Lcom/ninja/engine/I1;->OooO0Oo(Z)Lcom/ninja/engine/I1$OooO0oO;

    .line 194
    .line 195
    .line 196
    move-result-object v25

    .line 197
    iget-boolean v9, v6, Lcom/ninja/engine/I1;->OooOOoo:Z

    .line 198
    .line 199
    move/from16 v26, v9

    .line 200
    .line 201
    const/16 v27, 0x0

    .line 202
    .line 203
    move-object v9, v4

    .line 204
    move-object v13, v5

    .line 205
    move/from16 v21, v3

    .line 206
    .line 207
    invoke-direct/range {v7 .. v27}, Lcom/ninja/engine/I1$OooO0OO;-><init>(Landroid/transition/PathMotion;Landroid/view/View;Landroid/graphics/RectF;Lcom/ninja/engine/Iq;FLandroid/view/View;Landroid/graphics/RectF;Lcom/ninja/engine/Iq;FIIIIZZLcom/ninja/engine/oOoo00OO;Lcom/ninja/engine/oOooo000;Lcom/ninja/engine/I1$OooO0oO;ZLcom/ninja/engine/I1$OooO00o;)V

    .line 208
    .line 209
    .line 210
    iget v3, v1, Landroid/graphics/RectF;->left:F

    .line 211
    .line 212
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 213
    .line 214
    .line 215
    move-result v3

    .line 216
    iget v7, v1, Landroid/graphics/RectF;->top:F

    .line 217
    .line 218
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 219
    .line 220
    .line 221
    move-result v7

    .line 222
    iget v8, v1, Landroid/graphics/RectF;->right:F

    .line 223
    .line 224
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    .line 225
    .line 226
    .line 227
    move-result v8

    .line 228
    iget v1, v1, Landroid/graphics/RectF;->bottom:F

    .line 229
    .line 230
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    invoke-virtual {v0, v3, v7, v8, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 235
    .line 236
    .line 237
    const/4 v1, 0x2

    .line 238
    new-array v1, v1, [F

    .line 239
    .line 240
    fill-array-data v1, :array_0

    .line 241
    .line 242
    .line 243
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 244
    .line 245
    .line 246
    move-result-object v7

    .line 247
    new-instance v1, Lcom/ninja/engine/I1$OooO00o;

    .line 248
    .line 249
    invoke-direct {v1, v6, v0}, Lcom/ninja/engine/I1$OooO00o;-><init>(Lcom/ninja/engine/I1;Lcom/ninja/engine/I1$OooO0OO;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v7, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 253
    .line 254
    .line 255
    new-instance v8, Lcom/ninja/engine/I1$OooO0O0;

    .line 256
    .line 257
    move-object v3, v0

    .line 258
    move-object v0, v8

    .line 259
    move-object/from16 v1, p0

    .line 260
    .line 261
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/I1$OooO0O0;-><init>(Lcom/ninja/engine/I1;Landroid/view/View;Lcom/ninja/engine/I1$OooO0OO;Landroid/view/View;Landroid/view/View;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v6, v8}, Landroid/transition/Transition;->addListener(Landroid/transition/Transition$TransitionListener;)Landroid/transition/Transition;

    .line 265
    .line 266
    .line 267
    return-object v7

    .line 268
    :cond_6
    :goto_2
    return-object v2

    .line 269
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public getTransitionProperties()[Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/I1;->OooooOO:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o000oOoO(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->OooOoo0:I

    .line 2
    .line 3
    return-void
.end method

.method public o00O0O(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->OooOo:I

    .line 2
    .line 3
    return-void
.end method

.method public o00Oo0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/I1;->OooOooO:I

    .line 2
    .line 3
    return-void
.end method

.method public o0OoOo0(Lcom/ninja/engine/Iq;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/I1;->Oooo0:Lcom/ninja/engine/Iq;

    .line 2
    .line 3
    return-void
.end method

.method public ooOO(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/I1;->Oooo00O:Landroid/view/View;

    .line 2
    .line 3
    return-void
.end method

.method public setPathMotion(Landroid/transition/PathMotion;)V
    .locals 0
    .param p1    # Landroid/transition/PathMotion;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroid/transition/Transition;->setPathMotion(Landroid/transition/PathMotion;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/ninja/engine/I1;->OooOo0:Z

    .line 6
    .line 7
    return-void
.end method
